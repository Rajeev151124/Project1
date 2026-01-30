package com.cgsl.neura.operations;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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

import com.cgsl.neura.bean.AccoutPaybleTbl;
import com.cgsl.neura.bean.MasterAccountTypeTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MmfiTransHeaderPostTbl;
import com.cgsl.neura.bean.MmfiTransItemPostTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.VendorAdvanceHeaderTbl;
import com.cgsl.neura.bean.VendorAdvanceLineItemsTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class VendorAdvanceDBAction  extends DispatchAction {	
	org.apache.log4j.Logger log			=	Logger.getLogger(VendorAdvanceDBAction.class);  /*changed Rk*/
	Utility util						=	Utility.getInstance();
	VendorAdvanceDAO dao				=	new VendorAdvanceDAO();
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				VendorAdvanceHeaderTbl bean				=	(VendorAdvanceHeaderTbl) form;	
				MasterCurrencyTbl curr					=	new MasterCurrencyTbl();
				MasterServiceEntityTbl ser				=	null;
				MasterTransactionTypesTbl tran1         =   null;	
				
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					ser				=	new MasterServiceEntityTbl();
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				}	
				bean.setMasterServiceEntityTbl(ser);
				if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
					curr.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
					bean.setMasterCurrencyTbl(curr);
				}	
				if(request.getParameter("docDate")!=null && !request.getParameter("docDate").equals("")){
					bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
				}
				if(request.getParameter("valueDate1")!=null && !request.getParameter("valueDate1").equals("")){
					bean.setValueDate(sdf.parse(request.getParameter("valueDate1")));
				}
				if(request.getParameter("postDate")!=null && !request.getParameter("postDate").equals("")){
					bean.setPostingDate(sdf.parse(request.getParameter("postDate")));
				}
				if(request.getParameter("reference")!=null && !request.getParameter("reference").equals("")){
					bean.setReference(request.getParameter("reference"));
				}
				if(request.getParameter("transactionTypeID")!=null && !request.getParameter("transactionTypeID").equals("")){	
					tran1         =   new MasterTransactionTypesTbl();
					tran1.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeID")));
				}
				bean.setMasterTransactionTypesTbl(tran1);
				MasterGlAccountTbl glah	=	null;
				if(request.getParameter("account")!=null && !request.getParameter("account").equals("")){
					glah				=	new MasterGlAccountTbl();
					glah.setGlAccountId(Long.parseLong(request.getParameter("account")));
				}
				
				bean.setMasterGlAccountTbl(glah);
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(user.getUserName());	
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
				String id							=	"";
				if(id!=null && !id.equals("")){   
					if(request.getParameter("period")!=null && !request.getParameter("period").equals("")){
							bean.setPeriod(Integer.parseInt(request.getParameter("period")));
					}
					if(request.getParameter("fiscalyear")!=null && !request.getParameter("fiscalyear").equals("")){
						bean.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));
					}
					bean.setVendorAdvanceHeaderId(id);
					saveFlag					=	util.save(bean);
						if(saveFlag){
							int length							=	0;
							if(request.getParameter("tablelength")!=null){
								length							=	Integer.parseInt(request.getParameter("tablelength"));									
							}
							MmfiTransHeaderPostTbl  mtp    =   new MmfiTransHeaderPostTbl();
							mtp.setDocumentId(id);														
							mtp.setDocumentDate(bean.getDocumentDate());
							mtp.setPostingDate(bean.getPostingDate());
							mtp.setPeriod(Integer.parseInt(request.getParameter("period")));
							mtp.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));									
							mtp.setMasterCurrencyTbl(curr);									
							mtp.setMasterServiceEntityTbl(ser);														
							mtp.setGeneratedBy(user.getUserName());
							mtp.setGeneratedDate(new Date());
							util.save(mtp);
							Double extralineAmount	=	0.0;
							 long glId = 0;
							for(int loop=1;loop<=length;loop++) {
								MasterAccountTypeTbl acc 			=   null;
								MasterVendorTbl vend				=	null;	
								MasterProfitCenterTbl  profit       =   null;
								MasterCostCenterTbl cost			=   null;
								VendorAdvanceLineItemsTbl line     =   new VendorAdvanceLineItemsTbl();									
								line.setVendorAdvanceHeaderTbl(bean);
								if(request.getParameter("postingKey"+loop)!=null && !request.getParameter("postingKey"+loop).equals("")){
									line.setPostingKey(request.getParameter("postingKey"+loop));
								}
								if(request.getParameter("accountType"+loop)!=null && !request.getParameter("accountType"+loop).equals("")){
									acc 				=   new MasterAccountTypeTbl();
									acc.setAccountTypeId(Integer.parseInt(request.getParameter("accountType"+loop)));
								}										
								line.setMasterAccountTypeTbl(acc);		
								if(request.getParameter("vendorId"+loop)!=null && !request.getParameter("vendorId"+loop).equals("")){
									vend					=	new MasterVendorTbl();
									vend.setVendorId(request.getParameter("vendorId"+loop));
									 glId    =  util.getReconIdFromVendorId(vend.getVendorId());
								}
								line.setMasterVendorTbl(vend);
								if(request.getParameter("amount"+loop)!=null && !request.getParameter("amount"+loop).equals("")){
									line.setAmount(Double.parseDouble(request.getParameter("amount"+loop))); 
									extralineAmount	= extralineAmount	+ Double.parseDouble(request.getParameter("amount"+loop));
								}
								if(request.getParameter("costCenterId"+loop)!=null && !request.getParameter("costCenterId"+loop).equals("")){
									cost				=	new MasterCostCenterTbl();
									cost.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId"+loop)));
								}
								line.setMasterCostCenterTbl(cost);
								if(request.getParameter("profitCenterId"+loop)!=null && !request.getParameter("profitCenterId"+loop).equals("")){
									profit           =   new MasterProfitCenterTbl();
									profit.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenterId"+loop)));
								}
								line.setMasterProfitCenterTbl(profit);										
								line.setGeneratedDate(new Date());									
								line.setGeneratedBy(user.getUserName());
								saveLineFlag	=	util.save(line);	
								MmfiTransItemPostTbl  mItem    =   new MmfiTransItemPostTbl();
								/*** -------------- setting values to mmfiTransaction posting table -------------- */
								mItem.setMmfiTransHeaderPostTbl(mtp);
								mItem.setPostingKey(request.getParameter("postingKey"+loop));		
								MasterGlAccountTbl  glc = null;
								if(glId != 0) {
									glc = new MasterGlAccountTbl();
									glc.setGlAccountId(glId);
								}
								mItem.setMasterGlAccountTbl(glc);												
								mItem.setAmount(Double.parseDouble(request.getParameter("amount"+loop)));
								mItem.setGeneratedBy(user.getUserName());
								mItem.setGeneratedDate(new Date());
								mItem.setMasterServiceEntityTbl(ser);
								mItem.setMasterCurrencyTbl(curr);
								mItem.setMasterProfitCenterTbl(profit);
								mItem.setMasterCostCenterTbl(cost);	
								mItem.setMasterGlAccountTblRecon(bean.getMasterGlAccountTbl());
								util.save(mItem);
								if(loop==length){
									MmfiTransItemPostTbl  mItem1    =   new MmfiTransItemPostTbl();
									/*** -----------for credit of vendor------------ */
									mItem1.setMmfiTransHeaderPostTbl(mtp);
									mItem1.setPostingKey("Credit");												
									mItem1.setMasterGlAccountTbl(bean.getMasterGlAccountTbl());												
									mItem1.setAmount(extralineAmount);
									mItem1.setGeneratedBy(user.getUserName());
									mItem1.setGeneratedDate(new Date());
									mItem1.setMasterServiceEntityTbl(ser);
									mItem1.setMasterCurrencyTbl(curr);
									mItem1.setMasterProfitCenterTbl(profit);
									mItem1.setMasterCostCenterTbl(cost);	
									util.save(mItem1);	
								}
								//Extra new table saving
								AccoutPaybleTbl  gla    =   new AccoutPaybleTbl();
								gla.setDocumentNo(id);
								gla.setFisicalYear(bean.getFiscalYear());
								gla.setPostingPeriod(bean.getPeriod());												
								gla.setDocumentDate(bean.getDocumentDate());
								gla.setPostingDate(bean.getPostingDate());
								gla.setReferenceNo(bean.getReference());
								gla.setReconAccountId(bean.getMasterGlAccountTbl().getGlAccountId().toString());
								gla.setTotalAmount(Double.parseDouble(request.getParameter("amount"+loop)));
								gla.setGeneratedBy(user.getUserName());
								gla.setGeneratedDate(new Date());
								gla.setMasterServiceEntityTbl(ser);
								gla.setMasterTransactionTypesTbl(tran1);
								gla.setMasterProfitCenterTbl(profit);
								gla.setSpecialGlIndicator(bean.getSpecialGlAccountIndicator());
								gla.setMasterCostCenterTbl(cost);									
								gla.setMasterGlAccountTbl(glc);
								gla.setMasterVendorTbl(vend);
								util.save(gla);
							}
						if(saveFlag && saveLineFlag) {
							request.setAttribute("status","success");
							request.setAttribute("DOCUMENTID", bean.getVendorAdvanceHeaderId());
						}else{
							request.setAttribute("status","Invoice failed to generate");
						}
					}else{
						request.setAttribute("status","Failed to generate ID for Invoice");
					}					
				}else{
					request.setAttribute("status","Failed to generate ID for Invoice");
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
	

	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<VendorAdvanceHeaderTbl> list	=	new ArrayList<VendorAdvanceHeaderTbl>();
		String fromDate1							=	request.getParameter("fromDate");
		String toDate1								=	request.getParameter("toDate");
		Date fromDate								=	null;
		Date toDate									=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();
			JsonArray row 					=	null;
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(VendorAdvanceHeaderTbl l : list) {
				row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getVendorAdvanceHeaderId()));
				if(l.getMasterServiceEntityTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterServiceEntityTbl().getServiceEntityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterTransactionTypesTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterTransactionTypesTbl().getTransactionTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPostingDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getPostingDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPeriod()!=null){
					row.add(new JsonPrimitive(l.getPeriod()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFiscalYear()!=null){
					row.add(new JsonPrimitive(l.getFiscalYear()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterCurrencyTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterCurrencyTbl().getCurrencyDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			boolean flag 		= false;
			boolean checkFlag	=	false;
			String vendhrId		=	request.getParameter("invoiceId");	
			ArrayList list		=	dao.displayVendorAdvDetails(vendhrId);			
			request.setAttribute("vendorAdvList",list);			
			flag = util.getFlagfromTable("documentNo", "clearFlag", "AccoutPaybleTbl", vendhrId);
			
			if(!flag){
				request.setAttribute("Enable","enabled");
			}
			checkFlag = util.getFlagfromTable("vendorAdvanceHeaderId", "reversibleFlag", "VendorAdvanceHeaderTbl", vendhrId);
			if(!checkFlag){
				request.setAttribute("canVal","cancel");
			}else{
				request.setAttribute("canVal","");
			}
			request.setAttribute("buttonText","update");
			ArrayList<MmfiTransItemPostTbl> listMMFI	=	util.tableDetails("MmfiTransItemPostTbl", "mmfiTransHeaderPostTbl.documentId", vendhrId);
			request.setAttribute("mmfiList",listMMFI);	
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward cancel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("VendorAdvanceHeaderTbl", "masterReversibleReasonTbl.reversibleReasonId", request.getParameter("reversibleReasonId"), "reversibleFlag", "1", "vendorAdvanceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Vendor Advance Cancelled");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward revert(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("VendorAdvanceHeaderTbl", "masterReversibleReasonTbl.reversibleReasonId", request.getParameter("reversibleReasonId"), "reversibleFlag", "0", "vendorAdvanceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Vendor Advance Reverted Successfully ");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("VendorAdvanceHeaderTbl", "text", request.getParameter("text"), "", "", "vendorAdvanceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Vendor Advance Updated Successfully");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
}
