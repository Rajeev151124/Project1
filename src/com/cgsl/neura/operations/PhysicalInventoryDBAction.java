package com.cgsl.neura.operations;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterAccountTypeTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStockTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MmfiTransHeaderPostTbl;
import com.cgsl.neura.bean.MmfiTransItemPostTbl;
import com.cgsl.neura.bean.PhysicalInventoryHeaderTbl;
import com.cgsl.neura.bean.PhysicalInventoryLineItemsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class PhysicalInventoryDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(PhysicalInventoryDBAction.class);
	Utility util						=	Utility.getInstance();
	PhysicalInventoryDAO dao			=	new PhysicalInventoryDAO();
	GoodsDAO  goodsdao                  =   new GoodsDAO();
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");				
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				PhysicalInventoryHeaderTbl bean			=	new PhysicalInventoryHeaderTbl();	
				MasterLocationTbl curr					=	null;
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					curr					=	new MasterLocationTbl();
					curr.setLocationId(Integer.parseInt(request.getParameter("locationId")));					
				}	
				bean.setMasterLocationTbl(curr);
				MasterStoreTbl ser				=	null;
				if(request.getParameter("stores")!=null && !request.getParameter("stores").equals("")) {
					ser				=	new MasterStoreTbl();
					ser.setStoreId(Integer.parseInt(request.getParameter("stores")));					
				}
				bean.setMasterStoreTbl(ser);
				if(request.getParameter("docDate")!=null && !request.getParameter("docDate").equals("")) {
					bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
					
					
				}			
				if(request.getParameter("planDate")!=null && !request.getParameter("planDate").equals("")) {
					bean.setPlannedDate(sdf.parse(request.getParameter("planDate")));
				}				
				bean.setCountDate(null);
				
				if(request.getParameter("postingBlock") != null) {					
					bean.setPostingBlock((short) 1);
				}else {
					bean.setPostingBlock((short) 0);
				}			
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(user.getUserName());			
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
					String id							=	"";
					int year 							= 	Calendar.getInstance().get(Calendar.YEAR);					
						id								=	util.getCurrentRunningNumber(2180, year, user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")) {
							bean.setPhysicalInventoryId(id);
							saveFlag					=	util.save(bean);									
							if(saveFlag){
								util.updateCurrentRunningNumber(2180, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
								int length							=	0;
								if(request.getParameter("tablelength")!=null) {
									length							=	Integer.parseInt(request.getParameter("tablelength"));									
								}								
							  if(length!=0){								 
								for(int loop=1;loop<=length;loop++) {									
									PhysicalInventoryLineItemsTbl line          =   new PhysicalInventoryLineItemsTbl();									
										line.setPhysicalInventoryHeaderTbl(bean);										
										MasterAccountTypeTbl acc 		 =   null;
										if(request.getParameter("accountType"+loop) != null && !request.getParameter("accountType"+loop).equalsIgnoreCase("")) {
											acc 				=   new MasterAccountTypeTbl();
											acc.setAccountTypeId(Integer.parseInt(request.getParameter("accountType"+loop)));										
										}
										MsMatServiceHeaderSpTbl mat = null;
										if(request.getParameter("materialId"+loop) != null && !request.getParameter("materialId"+loop).equalsIgnoreCase("")) {
											mat  = new MsMatServiceHeaderSpTbl();
											mat.setMaterialServiceSpId(request.getParameter("materialId"+loop));											
										}										
										line.setMsMatServiceHeaderSpTbl(mat);
										MasterStockTbl stock = new MasterStockTbl();	
										stock.setStockId(1);
										line.setMasterStockTbl(stock);
										if(request.getParameter("quantity"+loop) != "" && request.getParameter("quantity"+loop) != null) {
											line.setQuantity(Double.parseDouble(request.getParameter("quantity"+loop)));
										}
										line.setPhysicalQuantity(0.00);
										line.setBatch(request.getParameter("batchNo"+loop));
										line.setGeneratedDate(new Date());									
										line.setGeneratedBy(user.getUserName());
										saveLineFlag	=	util.save(line);
								}
							 }							
							if(saveFlag && saveLineFlag) {
								request.setAttribute("status","Document ID "+bean.getPhysicalInventoryId()+" Succesfully Saved!");
							}else{
								request.setAttribute("status","Invoice failed to generate");
							}
						}else{
							request.setAttribute("status","Failed to generate ID for Invoice");
						}					
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	public ActionForward saveCount(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			int saveFlag							    =	0;
			int saveLineFlag						    =	0;
			TokenProcessor tp							=	TokenProcessor.getInstance();
			SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");	
			SimpleDateFormat dateFormat  				=   new SimpleDateFormat("yyyy-MM-dd");
			int period						=	0;
			int pyear						=	0;
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);					
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				PhysicalInventoryHeaderTbl bean			=	new PhysicalInventoryHeaderTbl();					
				if(request.getParameter("physicalInv")!=null && !request.getParameter("physicalInv").equals("")) {					
					bean.setPhysicalInventoryId(request.getParameter("physicalInv"));					
				}	
				Date countDate  = null;
				String s        = "";
				if(request.getParameter("cntDate")!= null && !request.getParameter("cntDate").equals("")) {		
					countDate  	=  sdf.parse(request.getParameter("cntDate"));	
					s   		=  dateFormat.format(countDate);
				}
				String locId = "";
				if(request.getParameter("locId") != null && !request.getParameter("locId").equals("")) {					
					locId  = 		request.getParameter("locId");		
				}
				saveFlag					   =	dao.updateInventoryCount(bean,s);									
				if(saveFlag == 1) {							
					int length			   =	0;
					if(request.getParameter("tablelength")!=null) {
						length						=	Integer.parseInt(request.getParameter("tablelength"));									
					}
					Integer valuationID             =	0;
					if(length!=0) {								 
						for(int loop=1;loop<=length;loop++) {									
							PhysicalInventoryLineItemsTbl line          =   new PhysicalInventoryLineItemsTbl();									
							line.setPhysicalInventoryHeaderTbl(bean);									
							if(request.getParameter("phyItemId"+loop) != null && !request.getParameter("phyItemId"+loop).equalsIgnoreCase("")) {										
								line.setPhysicalInventoryLineItemsId(Integer.parseInt(request.getParameter("phyItemId"+loop)));											
							}	
							if(request.getParameter("zc") != null) {					
								line.setPhysicalQuantity(0.00);
							}else {
								if(request.getParameter("phyQty"+loop) != "" && request.getParameter("phyQty"+loop) != null) {
									line.setPhysicalQuantity(Double.parseDouble(request.getParameter("phyQty"+loop)));
								}
							}								
							double qty    = 0.00;
							if(request.getParameter("qty"+loop) != "" && request.getParameter("qty"+loop) != null) {
								qty = Double.parseDouble(request.getParameter("qty"+loop));
							}
							String matId  = "";
							if(request.getParameter("matId"+loop) != "" && request.getParameter("matId"+loop) != null) {
								matId = request.getParameter("matId"+loop);
							}
							String batch  = "";
							if(request.getParameter("batchNo"+loop) != "" && request.getParameter("batchNo"+loop) != null) {
								batch = request.getParameter("batchNo"+loop);
							}
							 valuationID                     =     goodsdao.getValuationClassID(matId);
							 MasterMmfiIntegrationTbl   mmfi =     goodsdao.getMasterMmfi(locId,1078,valuationID,"2182");
							  ArrayList list   ;
							  if(mmfi!=null) {
								  if(mmfi.getMasterGlAccountTblByCreditGlAccountId()!=null){
									  list  =	util.getOpenClosePeriodStatus(user, mmfi.getMasterGlAccountTblByDebitGlAccountId().getMasterAccountTypeTbl().getAccountTypeId(), null);
									  if(list!=null && list.size()>0){
										  Iterator itf					=	list.iterator();
											while(itf.hasNext()) {
												Object[] obj				=	(Object[])itf.next();
												period						=	Integer.parseInt(obj[0].toString());
												pyear						=	Integer.parseInt(obj[1].toString());
											}
									  }else{
										  request.setAttribute("mess","MMFI integration not done ");
										  return mapping.findForward("success");
									  }
								  }
							  } 
							double Camt 				=	0.00;
							double Damt 				=	0.00;	
							double phyQty               =   0.00;
							double movingPrice          =   0.00;							
							if(line.getPhysicalQuantity() != null) {	
								phyQty         				=   line.getPhysicalQuantity();
								saveLineFlag	=	dao.updateLineItem(line);
								if(saveLineFlag == 1) {
									ArrayList invList = dao.getInventoryIdFromBatch(matId,batch);
									for(int i=0;i<invList.size();i++) {
										String invId   = String.valueOf(invList.get(i));
										if(i==0) {
											dao.updateInventoryQuantity(invId,phyQty);
										}else {
											dao.updateInventoryQuantity(invId,0);
										}
									}
								}
								
								movingPrice     =  util.getMovingPrice(Integer.parseInt(matId));								 															
								MmfiTransHeaderPostTbl  mtp     =   new MmfiTransHeaderPostTbl();
								MmfiTransItemPostTbl  mItem     =   new MmfiTransItemPostTbl();
								mtp.setDocumentId(bean.getPhysicalInventoryId());														
								mtp.setDocumentDate(new Date());
								mtp.setPostingDate(new Date());
								mtp.setPeriod(period);
								mtp.setFiscalYear(pyear);
								MasterCurrencyTbl curr     = new MasterCurrencyTbl();
								curr.setCurrencyId(mmfi.getMasterServiceEntityTbl().getMasterCurrencyTbl().getCurrencyId());
								mtp.setMasterCurrencyTbl(curr);
								MasterServiceEntityTbl ser = new MasterServiceEntityTbl();
								ser.setServiceEntityId(mmfi.getMasterServiceEntityTbl().getServiceEntityId());
								mtp.setMasterServiceEntityTbl(ser);														
								mtp.setGeneratedBy(user.getUserName());
								mtp.setGeneratedDate(new Date());
								util.save(mtp);
																														
								mItem.setMmfiTransHeaderPostTbl(mtp);
								if(phyQty > qty ) {
									double orQty           = 0.00;	
									orQty = phyQty-qty;										
									Damt  =   orQty*movingPrice;
									mItem.setPostingKey("Debit");
									if(mmfi.getMasterGlAccountTblByDebitGlAccountId()!=null) {
									 	mItem.setMasterGlAccountTbl(mmfi.getMasterGlAccountTblByDebitGlAccountId());
									}
									mItem.setAmount(Damt);
								}else if(phyQty < qty ) {
									double orQty           = 0.00;	
									orQty =   qty-phyQty;										
									Camt  =   orQty*movingPrice;
									mItem.setPostingKey("Credit");
									if(mmfi.getMasterGlAccountTblByCreditGlAccountId()!=null) {
										mItem.setMasterGlAccountTbl(mmfi.getMasterGlAccountTblByCreditGlAccountId());
									}
									mItem.setAmount(Camt);
								}
								mItem.setGeneratedBy(user.getUserName());
								mItem.setGeneratedDate(new Date());
								mItem.setMasterServiceEntityTbl(ser);
								mItem.setMasterCurrencyTbl(curr);																														
								util.save(mItem);
							}								
						  }
					    }
					}							
					if(saveFlag == 1 && saveLineFlag == 1) {
						request.setAttribute("status","Inventory Count Succesfully Saved!");
					}else {
						request.setAttribute("status","Inventory Count failed to generate");
					}
					
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Collection<PhysicalInventoryLineItemsTbl> list	=	new ArrayList<PhysicalInventoryLineItemsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart == 0) {
			pageNo				=	1;
		}else {
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchInventoryCount(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();	
		
		try {
			JsonObject jsonResponse 							= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(PhysicalInventoryLineItemsTbl l : list) {
				JsonArray row 					= 			new JsonArray();
				row.add(new JsonPrimitive(l.getPhysicalInventoryHeaderTbl().getPhysicalInventoryId()));
				row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));				
				row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));					
				if(l.getBatch() != "" && l.getBatch() != null) {
					row.add(new JsonPrimitive(l.getBatch()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getPhysicalInventoryHeaderTbl().getMasterLocationTbl() != null) {
					row.add(new JsonPrimitive(l.getPhysicalInventoryHeaderTbl().getMasterLocationTbl().getLocationDesc()));	
				}				
				if(l.getPhysicalInventoryHeaderTbl().getMasterStoreTbl() != null) {
					row.add(new JsonPrimitive(l.getPhysicalInventoryHeaderTbl().getMasterStoreTbl().getStoreDesc()));	
				}else {
					row.add(new JsonPrimitive(""));	
				}
				if(l.getPhysicalInventoryHeaderTbl().getCountDate() != null) {
					String date = util.convertDateFormat(l.getPhysicalInventoryHeaderTbl().getCountDate());
					row.add(new JsonPrimitive(date));	
				}else {
					row.add(new JsonPrimitive(""));	
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 									= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchPhysical(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Collection<PhysicalInventoryLineItemsTbl> list	=	new ArrayList<PhysicalInventoryLineItemsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart == 0) {
			pageNo				=	1;
		}else {
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchInventoryCount(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();	
		
		try {
			JsonObject jsonResponse 							= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(PhysicalInventoryLineItemsTbl l : list) {
				JsonArray row 					= 			new JsonArray();
				row.add(new JsonPrimitive(l.getPhysicalInventoryHeaderTbl().getPhysicalInventoryId()));
				row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));				
				row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));					
				if(l.getBatch() != "" && l.getBatch() != null) {
					row.add(new JsonPrimitive(l.getBatch()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getPhysicalInventoryHeaderTbl().getMasterLocationTbl() != null) {
					row.add(new JsonPrimitive(l.getPhysicalInventoryHeaderTbl().getMasterLocationTbl().getLocationDesc()));	
				}				
				if(l.getPhysicalInventoryHeaderTbl().getMasterStoreTbl() != null) {
					row.add(new JsonPrimitive(l.getPhysicalInventoryHeaderTbl().getMasterStoreTbl().getStoreDesc()));	
				}else {
					row.add(new JsonPrimitive(""));	
				}
				if(l.getPhysicalInventoryHeaderTbl().getCountDate() != null) {
					String date = util.convertDateFormat(l.getPhysicalInventoryHeaderTbl().getCountDate());
					row.add(new JsonPrimitive(date));	
				}else {
					row.add(new JsonPrimitive(""));	
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 									= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
}
