package com.cgsl.neura.inventory;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MaterialTransferHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferIssueHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferIssueItemTbl;
import com.cgsl.neura.bean.MaterialTransferItemTbl;
import com.cgsl.neura.bean.MaterialTransferReturnHeaderTbl;
import com.cgsl.neura.bean.MaterialTransferReturnItemTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.StockReturnHeaderTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class StoreToStoreDBAction extends DispatchAction {
	StoreToStoreDAO  dao  		= 	new StoreToStoreDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(StoreToStoreDBAction.class);
	DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward transferIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
		    MaterialTransferHeaderTbl materialheader	= 	new MaterialTransferHeaderTbl();
			MasterStoreTbl masterstoretbl          		=  	null;
			MasterStoreTbl masterstoretbl1           	=  	null;
			MaterialTransferItemTbl materialitem        =   null;
			ArrayList<MaterialTransferItemTbl> transferItemList = null;
			MsMatServiceHeaderSpTbl msserviceheadersp   =   new MsMatServiceHeaderSpTbl();
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			int countrows=Integer.parseInt(request.getParameter("matTblLength"));
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				masterstoretbl = new MasterStoreTbl();
				masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
				 materialheader.setMasterFromStoreTblByFromSubStoreId(masterstoretbl); //materialheader.setMasterFromStoreTbl(masterfrom);
			}
			if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
				SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				String dateTime = request.getParameter("date")+" "+ request.getParameter("time");
				materialheader.setGeneratedTime(sd.parse(dateTime));
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				masterstoretbl1 = new MasterStoreTbl();
				masterstoretbl1.setStoreId(Integer.parseInt(request.getParameter("toStore")));
				materialheader.setMasterFromStoreTblByToSubStoreId(masterstoretbl1);           //materialheader .setMasterFromStoreTbl(masterfrom1);
			}
			if(request.getParameter("transferRemarks")!=null && !request.getParameter("transferRemarks").equals("")){
				materialheader.setRemarks(request.getParameter("transferRemarks"));
			}
			materialheader.setCancelledFlag("0");
			materialheader.setStatus("pending");
			materialheader.setTostoreStatus("pending");
			materialheader.setGeneratedBy(genBy);
			materialheader.setGeneratedDate(new Date(System.currentTimeMillis()));
			//boolean save 			= 	util.save(materialheader);
			// Long	transferHeaderId	=	materialheader.getTransferHeaderId();
			Long maxtransferHeaderId=0l;
			Long transferHeaderId1 =0l;
			boolean save = false;
			synchronized (this) {
				maxtransferHeaderId	= util.getMaxIdForIndent("MaterialTransferHeaderTbl","transferHeaderId");
				boolean update  = false;
			    if(maxtransferHeaderId!=0) {
			    	transferHeaderId1 = maxtransferHeaderId+1;
			    	materialheader.setTransferHeaderId(transferHeaderId1);
			    	save 			= 	util.save(materialheader);
			    }
			}
		    if(save){
		    	transferItemList =new ArrayList<MaterialTransferItemTbl>();
				for(int i=1;i<=countrows;i++){
					materialitem=new MaterialTransferItemTbl();
					if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
						if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
							msserviceheadersp.setMaterialServiceSpId(request.getParameter("materialName"+i));
							materialitem.setMsMatServiceHeaderSpTbl(msserviceheadersp);
							
						}
						if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
							materialitem.setDescription(request.getParameter("materialDesc"+i));
						}
						if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
							materialitem.setUom(request.getParameter("UOM"+i));
						}
						if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
							materialitem.setQtyOnHand(Long.parseLong(request.getParameter("quantOnHand"+i)));
						}
						if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
							materialitem.setQty(Long.parseLong(request.getParameter("reqdQuant"+i)));
							materialitem.setIssueQty(0l);
						}
						materialitem.setMaterialTransferHeaderTbl(materialheader);
						materialitem.setStatus("pending");
						materialitem.setApproveFlag("0");
						materialitem.setAcceptFlag("0");
						transferItemList.add(materialitem);
					}	
				 }
				//save  =  util.save(transferItemList);
				String id = dao.saveFromStoreToStore(transferItemList);
				String[] ids = null;
				if(id.contains("")) {
					ids = id.split("#");
					id = ids[0];
				}
				if(save && id!=null && !id.equals("")){
					request.setAttribute("status", "Indent Raised with Indent Number :"+String.valueOf(transferHeaderId1));
				}else{
					request.setAttribute("status", "Failed To Raise Indent");
				}
				response.getWriter().print(String.valueOf(transferHeaderId1));
			    response.setContentType("text/html");
		        PrintWriter out 				= 	response.getWriter();
		        out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }
		   }	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchTransferWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Integer loginUserStoreCode = 0;
			Integer userId = 0;
			if(user.getMasterStoreTbl()!=null){
			loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
			}
			if(user!=null && user.getUserId()!=null){
				userId=user.getUserId();
			}
			Date fromDate				=	null;
			Date toDate					=	null;
			String fromStore 			=	"";
			String toStore 				=	"";
			Long transferID 			=	0l;
			String status 				= 	"";
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
				
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore = request.getParameter("fromStore");
				
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStore = request.getParameter("toStore");
				
			}
			if(request.getParameter("transferID")!=null && !request.getParameter("transferID").equals("")){
				transferID = Long.parseLong(request.getParameter("transferID"));
				
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status = request.getParameter("status");
				
			}
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			
			EntityWithPageCount ep	=	dao.TransferWL(fromDate, toDate,fromStore,toStore,transferID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode,userId);
			list					=	ep.getObjects();
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
				JsonObject jsonResponse = 	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					
					//transfr ID
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//From Store
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//To Store
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//indent by By
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//issue By // Transfer By
					if(ed[4]!=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Date&Time
					if(ed[5]!=null && !ed[5].equals("")){
						row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//Status
					if(ed[6]!=null && !ed[6].equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Tostore Status
					if(ed[8]!=null && !ed[8].equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Remarks
					if(ed[7]!=null && !ed[7].equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out 	= 	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()) {
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }	
			} catch (JsonIOException e) {
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	
	//Dharani
	public ActionForward searchTransferApproveWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer loginUserStoreCode = 0;
		Integer userId = 0;
		if(user.getMasterStoreTbl()!=null){
			loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
		}
		if(user!=null && user.getUserId()!=null){
			userId=user.getUserId();
		}
		Date fromDate			=	null;
		Date toDate				=	null;
		String fromStore 		=	"";
		String toStore 			=	"";
		Long transferID 		=	0l;
		String status 			=	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
		}
		if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
			toStore = request.getParameter("toStore");
		}
		if(request.getParameter("transferID")!=null && !request.getParameter("transferID").equals("")){
			transferID = Long.parseLong(request.getParameter("transferID"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.TransferApproveWL(fromDate, toDate,fromStore,toStore,transferID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode,userId);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				
				//transfr ID
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//From Store
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To Store
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Transfer By
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Date&Time
				if(ed[4]!=null && !ed[4].equals("")){
					row.add(new JsonPrimitive(sdf.format((Date)ed[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Status
				if(ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Tostore Status
				if(ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Remarks
				if(ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//pallavi
	public ActionForward displayTransferIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String transferHeaderId						=	 request.getParameter("transferHeaderId");
		HttpSession userSession	=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		ArrayList<MaterialTransferItemTbl> list		=	null;
		ArrayList<DrugsVo> itemsList	=	new ArrayList<DrugsVo>();
		ArrayList<DrugsVo> itemsList1	=	new ArrayList<DrugsVo>();
		if(transferHeaderId != null && !transferHeaderId.equals("")) {
			list	=	dao.displayTransferIndent(Long.parseLong(transferHeaderId));   
		}
		
		if(list!=null && list.size()>0){
			for(MaterialTransferItemTbl d:list){
				itemsList = util.getDrugsInStoreForBatchNumbers(d.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),user.getMasterLocationTbl().getLocationCode(),d.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId().toString(),"",d.getTransferItemId(),(d.getQty()-d.getIssueQty()));
				if(itemsList.size()>0) {
					itemsList1.addAll(itemsList);
				}
				
			}
	}
		
		request.setAttribute("itemBean1", list);
		request.setAttribute("itemsList", itemsList1);
		return mapping.findForward("displayissueStore");
	}
	
	public ActionForward getTransferIndentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String transferHeaderId						=	 request.getParameter("transferHeaderId");
		ArrayList<MaterialTransferItemTbl> list		=	null;
		if(transferHeaderId != null && !transferHeaderId.equals("")) {
			list	=	dao.displayTransferIndent(Long.parseLong(transferHeaderId));   
		}
		request.setAttribute("itemBean1", list);
		request.setAttribute("buttonText","Approved");
		return mapping.findForward("displayissueStore");
	}
	
	public ActionForward issueTransferIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			ArrayList<MaterialTransferItemTbl>	list				=	new ArrayList<MaterialTransferItemTbl>();
			ArrayList<MaterialTransferIssueItemTbl> issueItemList	=	new ArrayList<MaterialTransferIssueItemTbl>();
			MaterialTransferIssueHeaderTbl issueHeaderBean	=	null;
			MaterialTransferIssueItemTbl	issueitemBean	=	null;
			MaterialTransferHeaderTbl trnsfrbean	=   null;
			MaterialTransferItemTbl materialitem	=	null;
			MsMatServiceHeaderSpTbl msserviceheadersp= null;
			MasterUomTbl uomBean					=	null;
			long Quantity							=	0l;
			long issuedQty							= 	0l;
			String toStoreId						=	"";
			String transferHeaderId					=	"";
			int countrows							=	0;
			String	rectId							=   "";
			String EmpCode   =   "";
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			String genBy				=	user.getUserName()+"-";
			Date date	=	new Date(System.currentTimeMillis());
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
			if(request.getParameter("transferHeaderId")!=null && !request.getParameter("transferHeaderId").equals("")){
				transferHeaderId		=	request.getParameter("transferHeaderId");
				trnsfrbean		= (MaterialTransferHeaderTbl) util.getObject("MaterialTransferHeaderTbl", "transferHeaderId", "", 0, Long.parseLong(request.getParameter("transferHeaderId")));
				issueHeaderBean	= (MaterialTransferIssueHeaderTbl) util.getObject("MaterialTransferIssueHeaderTbl", "materialTransferHeaderTbl.transferHeaderId", "", 0, Long.parseLong(request.getParameter("transferHeaderId")));	
				if(issueHeaderBean==null){
					issueHeaderBean	=	new MaterialTransferIssueHeaderTbl();
					issueHeaderBean.setMaterialTransferHeaderTbl(trnsfrbean);
					issueHeaderBean.setMasterStoreTblByFromStoreId(trnsfrbean.getMasterFromStoreTblByFromSubStoreId());
					issueHeaderBean.setMasterStoreTblByToStoreId(trnsfrbean.getMasterFromStoreTblByToSubStoreId());
					issueHeaderBean.setGeneratedBy(genBy);
					issueHeaderBean.setGeneratedDate(date);
					issueHeaderBean.setGeneratedTime(date);
				}
			}
			if(request.getParameter("transferRemarks")!=null && !request.getParameter("transferRemarks").equals("")){
				trnsfrbean.setRemarks(request.getParameter("transferRemarks"));
			}
			if(trnsfrbean!=null && trnsfrbean.getStatus()!=null && trnsfrbean.getStatus().trim().equalsIgnoreCase("Issued") ){
				request.setAttribute("status","Its already issued by some other person.");
			}else{
				if(request.getParameter("loginUserBy")!=null && !request.getParameter("loginUserBy").equals("")){
					//trnsfrbean.setLoginBy(request.getParameter("loginUserBy"));
					trnsfrbean.setLoginBy(genBy);
				}
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
					long issueQty						=	0l;
					for(int i=1;i<=countrows;i++){
						issueQty =	0l;
						Quantity = 0l;
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							if(request.getParameter("Quantity"+i)!=null && !request.getParameter("Quantity"+i).equals("")){
								Quantity = Long.parseLong(request.getParameter("Quantity"+i));
							}
							issueitemBean	=	new MaterialTransferIssueItemTbl();
							if(request.getParameter("transferItemId"+i)!=null && !request.getParameter("transferItemId"+i).equals("")){
								materialitem = (MaterialTransferItemTbl)util.getObjectWithTwoConditions("MaterialTransferItemTbl", "transferItemId", request.getParameter("transferItemId"+i), "", "");
								issueitemBean.setMaterialTransferItemTbl(materialitem);
							}
							if(request.getParameter("materialID"+i)!=null && !request.getParameter("materialID"+i).equals("")){
								msserviceheadersp	=	new MsMatServiceHeaderSpTbl();
								msserviceheadersp.setMaterialServiceSpId(request.getParameter("materialID"+i));
								issueitemBean.setMsMatServiceHeaderSpTbl(msserviceheadersp);
							}
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								issueitemBean.setMaterialDesc(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								uomBean		=	new MasterUomTbl();
								uomBean.setUomId(Integer.parseInt(request.getParameter("uom"+i)));
							}
							issueitemBean.setMasterUomTbl(uomBean);
							if(request.getParameter("issueQuantity"+i)!=null && !request.getParameter("issueQuantity"+i).equals("")){
								if(materialitem.getIssueQty()!=null){
									issueQty = materialitem.getIssueQty();
								}else{
									issueQty = 0;
								}
		 						issueitemBean.setIssuedQty(Long.parseLong(request.getParameter("issueQuantity"+i)));
		 						issueitemBean.setApprovedQty(0l);
		 						issueitemBean.setIssueFlag("1");
		 						issueitemBean.setAknowledgeFlag("0");
		 						issueitemBean.setDisApproveFlag((byte)0);
		 						
		 						materialitem.setIssueQty(issueQty+Long.parseLong(request.getParameter("issueQuantity"+i)));
								issuedQty = Long.parseLong(request.getParameter("issueQuantity"+i));
								
							}
							if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
							    String batchWithexpDate = request.getParameter("batchNo"+i);
							    String batchWithExpDate[] = batchWithexpDate.split(",");
							    String batchNo = batchWithExpDate[0].toString();
							    String expDate = batchWithExpDate[1].toString();
							    String QtyOnHand = batchWithExpDate[2].toString();
							    String mrp = batchWithExpDate[3].toString();
							    
							    materialitem.setMrp(Double.parseDouble(mrp));
							    materialitem.setBatchNo(batchNo);
							    if(!expDate.equalsIgnoreCase(""))
							    materialitem.setExpiryDate(expiryDate.parse(expDate));
							    
							    issueitemBean.setBatchNo(batchNo);
							    issueitemBean.setQtyOnHand(Long.parseLong(QtyOnHand));
							    issueitemBean.setMrp(Double.parseDouble(mrp));
							    if(!expDate.equalsIgnoreCase(""))
							    issueitemBean.setExpiryDate(expiryDate.parse(expDate));
							}
							if(request.getParameter("mfgDate"+i)!=null && !request.getParameter("mfgDate"+i).equals("")){
								String mfgDate = request.getParameter("mfgDate"+i);
								materialitem.setMfgDate(expiryDate.parse(mfgDate));
								issueitemBean.setMfgDate(expiryDate.parse(mfgDate));
							}
							if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
								toStoreId		=	request.getParameter("toStore");
								materialitem.setStore(request.getParameter("toStore"));
							}
							if(request.getParameter("plant")!=null && !request.getParameter("plant").equals("")){
								materialitem.setPlant(request.getParameter("plant"));
								issueitemBean.setPlant(request.getParameter("plant"));
							}
							if(Quantity == (issueQty+issuedQty)){
								materialitem.setApproveFlag("1");
								
							}else{
								materialitem.setApproveFlag("0");
							}
							issueitemBean.setIssuedBy(genBy);
							issueitemBean.setIssueDate(date);
							list.add(materialitem);
							issueItemList.add(issueitemBean);
						}
					}
				}
				//Commented old logic and added new logic with transactionMgmt concept
				if(issueItemList!=null && issueItemList.size()>0){
					String msg = dao.issueIndentForStoreToStoreTransfer(list,issueItemList,issueHeaderBean,trnsfrbean,toStoreId);
					if(msg.equalsIgnoreCase("Success")){
						request.setAttribute("status","Successfully Issue Indent Details Saved");
						rectId	=	dao.printForMaterialIssue(transferHeaderId,request,EmpCode);
						request.setAttribute("indentIssueId", rectId);
					}else{
						request.setAttribute("status","Fail To Save");
					}
					list.clear();
					issueItemList.clear();
				}else{
					request.setAttribute("status","No data to save");
				}
				
			}//ELSE
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("displayissueStore");
	}
	//shravani
	public ActionForward disapproveTransferIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			MaterialTransferHeaderTbl trnsfrbean		=   null;
			int totRows = 0;
			String cancelledReason = "";
			boolean cancelFlag = false;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("transferHeaderId")!=null && !request.getParameter("transferHeaderId").equals("")){
				trnsfrbean		= (MaterialTransferHeaderTbl) util.getObject("MaterialTransferHeaderTbl", "transferHeaderId", "", 0, Long.parseLong(request.getParameter("transferHeaderId")));
				
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")) {
					totRows = Integer.parseInt(request.getParameter("matTblLength"));
				}
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")) {
					cancelledReason = request.getParameter("remarks");
				}
				trnsfrbean.setCancelledFlag("1");
				trnsfrbean.setApprovedBy(genBy);
				trnsfrbean.setCancelledBy(genBy);
				trnsfrbean.setCancelReason(cancelledReason);
				 util.update(trnsfrbean);
				if(totRows>0){
					for(int i=1;i<=totRows;i++) {
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							if(request.getParameter("transferItemId"+i)!=null && !request.getParameter("transferItemId"+i).equals("")){
								MaterialTransferItemTbl trnsfrItemTbl = (MaterialTransferItemTbl)util.getObjectWithTwoConditions("MaterialTransferItemTbl", "transferItemId", request.getParameter("transferItemId"+i), "", "");
								trnsfrItemTbl.setCancelledReason(cancelledReason);
								trnsfrItemTbl.setDeleteFlag("1");
								trnsfrItemTbl.setCancelledDate(new java.util.Date(System.currentTimeMillis()));
								trnsfrItemTbl.setCancelledBy(genBy);
								cancelFlag = util.update(trnsfrItemTbl);
							}
						}
					}
				}
				if(cancelFlag){
					request.setAttribute("status","Successfully  Disapproved and Updated");
				}else{
					request.setAttribute("status","Transaction Failed");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	//pallavi
	public ActionForward displayStoreTransferIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String transferHeaderId						=	 request.getParameter("transferHeaderId");
		ArrayList<MaterialTransferIssueItemTbl> list		=	null;
		if(transferHeaderId != null && !transferHeaderId.equals("")) {
			list	=	dao.displayStoreTransferIndent(Long.parseLong(transferHeaderId));   
		}
		request.setAttribute("itemBean1", list);
		return mapping.findForward("display1");
	}
	
	//pallavi
	public ActionForward acknowledgeTransferIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		ArrayList<MaterialTransferIssueItemTbl> issueBeanlist	=	new ArrayList<MaterialTransferIssueItemTbl>();
		long issuedQty							= 	0l;
		String fromStoreId						=	"";
		String genBy							=	"";
		Date genDate							=	new Date(System.currentTimeMillis());
		HttpSession session						=	request.getSession(false);
		UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		genBy = user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
		try{
			MaterialTransferHeaderTbl materialheader	= 	new MaterialTransferHeaderTbl();
			MaterialTransferIssueHeaderTbl issueHeaderBean	=	null;
			MaterialTransferIssueItemTbl	issueitemBean	=	null;
			MaterialTransferHeaderTbl trnsfrbean	=   null;
			int tableLength							= 	0;
			if(request.getParameter("transferHeaderId")!=null && !request.getParameter("transferHeaderId").equals("")){
				issueHeaderBean = (MaterialTransferIssueHeaderTbl) util.getObject("MaterialTransferIssueHeaderTbl", "materialTransferHeaderTbl.transferHeaderId", "", 0, Long.parseLong(request.getParameter("transferHeaderId")));
			}
			if(issueHeaderBean!=null && issueHeaderBean.getMaterialTransferHeaderTbl()!=null){
				trnsfrbean = issueHeaderBean.getMaterialTransferHeaderTbl();
			}
			if(request.getParameter("transferRemarks")!=null && !request.getParameter("transferRemarks").equals("")){
				trnsfrbean.setRemarks(request.getParameter("transferRemarks"));
			}
			if(trnsfrbean!=null && trnsfrbean.getTostoreStatus()!=null && trnsfrbean.getTostoreStatus().trim().equalsIgnoreCase("Acknowledged")){
				request.setAttribute("status","Its already acknowledged by some other person.");
			}else{
				if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
					fromStoreId			=	request.getParameter("fromStore");
				}
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("matTblLength"));
					for(int i=1; i<=tableLength; i++) {
						if(request.getParameter("checkbox"+i)!=null && request.getParameter("checkbox"+i).equals("on")){//Only checked
							
							issuedQty = 0l;
							if(request.getParameter("transferIssueItemId"+i)!=null && !request.getParameter("transferIssueItemId"+i).equals("")){
								issueitemBean = (MaterialTransferIssueItemTbl)util.getObjectWithTwoConditions("MaterialTransferIssueItemTbl", "transferIssueItemId", request.getParameter("transferIssueItemId"+i), "aknowledgeFlag", "0");
								if(issueitemBean!=null && issueitemBean.getMaterialTransferItemTbl()!=null ){
									if(request.getParameter("issueQuantity"+i)!=null && !request.getParameter("issueQuantity"+i).equals("")){
										issuedQty = Long.parseLong(request.getParameter("issueQuantity"+i));
										issueitemBean.setApprovedQty(issuedQty);
									}
									issueitemBean.setAknowledgeFlag("1");
									issueitemBean.setApprovedBy(genBy);
									issueitemBean.setApproveDate(genDate);
									issueBeanlist.add(issueitemBean);
								}
							}
						}
					}
				}
				String msg = dao.acknowledgeIndentForStoreToStoreTransfer(issueBeanlist,issueHeaderBean,genBy,genDate,fromStoreId,user.getMasterServiceEntityTbl().getServiceEntityId(),user.getMasterLocationTbl().getLocationId(),request);
				if(msg.equalsIgnoreCase("success")){
					 request.setAttribute("status","Successfully Acknowledged.");
				}else{
					request.setAttribute("status","Failed to Acknowledge");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public Long getIssueQty(long itemsId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select i.issueQty from MaterialTransferItemTbl i WHERE i.transferItemId='"+itemsId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
		//Modify by Sandeep
		public ActionForward disapproveIndentTransfer(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			try{
				Date serverDate = new Date(System.currentTimeMillis());
				HttpSession session = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
				String 	transferStr						=	"";
				String toStoreId						=	"";
				String transferHeaderId					=	"";
				MaterialTransferIssueItemTbl materialIssueItem	=	null;
				ArrayList<MaterialTransferIssueItemTbl> list =	null;
				int tableLength							= 	0;
				if(request.getParameter("transferHeaderId")!=null && !request.getParameter("transferHeaderId").equals("")){
					transferHeaderId = request.getParameter("transferHeaderId");
				}
				if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
					toStoreId		=	request.getParameter("toStore");
				}
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("matTblLength"));
					list = new ArrayList<MaterialTransferIssueItemTbl>();
					for(int i=1; i<=tableLength; i++) {
						if(request.getParameter("checkbox"+i)!=null && request.getParameter("checkbox"+i).equals("on")){
							if(request.getParameter("transferIssueItemId"+i)!=null && !request.getParameter("transferIssueItemId"+i).equals("")){//Only checked
								materialIssueItem = (MaterialTransferIssueItemTbl)dao.getObjectWithTwoConditions("MaterialTransferIssueItemTbl", "transferIssueItemId", request.getParameter("transferIssueItemId"+i), "NVL(disApproveFlag,0)", "0");
								materialIssueItem.setDisApproveFlag((byte)1);
								materialIssueItem.setDisApproveBy(genBy);
								materialIssueItem.setDisApproveDate(serverDate);
								if(request.getParameter("disapproveReason")!=null && !request.getParameter("disapproveReason").equals("")) {
									materialIssueItem.setDisApproveReason(request.getParameter("disapproveReason"));
								}
								list.add(materialIssueItem);
							}
						}
					}
				}
				if(list!=null && list.size()>0){
					transferStr = dao.disApproveStoreToStoreTransfer(toStoreId,transferHeaderId,list);
					if(transferStr.equalsIgnoreCase("Success")){
						 request.setAttribute("status","Disapproved Successfully");
					}else{
						 request.setAttribute("status","Problem in Disapprove.");
					}
				}else{
					request.setAttribute("status","No Items find to Disapprove.");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
			}
			return mapping.findForward("success");
		}
		//added by shravani
		public ActionForward searchReturnForSubstore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Integer loginUserStoreCode	=	0;
			Integer userId = 0;
			if(user.getMasterStoreTbl()!=null){
				loginUserStoreCode          = user.getMasterStoreTbl().getStoreId();
			}
			if(user!=null && user.getUserId()!=null){
				userId=user.getUserId();
			}
			Date fromDate				=	null;
			Date toDate					=	null;
			Long returnID 				=	0l;
			String status 				= 	"";
			
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
				
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
				
			}
			if(request.getParameter("returnID")!=null && !request.getParameter("returnID").equals("")){
				returnID = Long.parseLong(request.getParameter("returnID"));
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status = request.getParameter("status");
			}
			Collection<Object[]> list		=	new ArrayList<Object[]>();
			JQueryDataTableParamModel param = 	DataTablesParamUtility.getParam(request);
			String sEcho 					= 	param.sEcho;
			long pageNo						=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchReturnForSubstore(fromDate,toDate,request.getParameter("fromStore"),request.getParameter("toStore"),returnID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode,userId);
			list					=	ep.getObjects();
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
				JsonObject jsonResponse = 	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					//return Id
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//return by
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//approved By
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from store
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to store
					if(ed[4]!=null&& !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//  date & time
					if(ed[5]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//remarks by SubStore
					if(ed[6] !=null&& !ed[6].equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//remarks by mainstore
					if(ed[7] !=null&& !ed[7].equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//status
					if(ed[8]!= null && !ed[8].equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//substore Status
					if(ed[9]!= null && !ed[9].equals("")){
						row.add(new JsonPrimitive(ed[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out 	= 	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()) {
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }	
			} catch (JsonIOException e) {
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
		public ActionForward getReturnsReceiveDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				StockReturnHeaderTbl sRetHeadbean             	=	new StockReturnHeaderTbl();
				ArrayList<StockReturnItemTbl> list				=	null;
				String returnHeaderId 							= 	"";
				String fromStore 								= 	"";
				String toStore 									= 	"";
				if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
					fromStore = request.getParameter("fromStore");
				}
				if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
					toStore = request.getParameter("toStore");
				}
				if(request.getParameter("returnHeaderId")!=null && !request.getParameter("returnHeaderId").equals("")){
					returnHeaderId = request.getParameter("returnHeaderId");
					if(returnHeaderId != null && !returnHeaderId.equals("")) {
						list	=	dao.getReturnsReceiveDetails(Long.parseLong(returnHeaderId));
					}
				}
				request.setAttribute("returnIndentBean", sRetHeadbean);
				request.setAttribute("returnBeanList", list);
				request.setAttribute("fromStoreDesc",fromStore);
				request.setAttribute("toStoreDesc",toStore);
				request.setAttribute("buttontext", "Accepted");
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("returndisplay");
		}
		public Long getTotalIssuedQty(long itemId){
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Long ihbean=0l;
			try {
				session.beginTransaction();
				ihbean								=	(Long)session.createQuery("select sum(s.issuedQty) from MaterialTransferIssueItemTbl s where s.materialTransferIssueHeaderTbl.transferIssueHeaderId="+itemId+" group by (s.materialTransferIssueHeaderTbl.transferIssueHeaderId)").uniqueResult();
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return ihbean;
		}
		public Long getTotaAcknowledgedQty(long itemId){
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Long ihbean=0l;
			try {
				session.beginTransaction();
				ihbean								=	(Long)session.createQuery("select sum(s.approvedQty) from MaterialTransferIssueItemTbl s where s.materialTransferIssueHeaderTbl.transferIssueHeaderId="+itemId+" group by (s.materialTransferIssueHeaderTbl.transferIssueHeaderId)").uniqueResult();
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return ihbean;
		}
		public Long getTotalOrderedQty(long itemId){
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Long ihbean=0l;
			try {
				session.beginTransaction();
				ihbean								=	(Long)session.createQuery("select sum(s.qty) from MaterialTransferItemTbl s where s.materialTransferHeaderTbl.transferHeaderId="+itemId+" group by (s.materialTransferHeaderTbl.transferHeaderId)").uniqueResult();
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return ihbean;
		}
		public ActionForward returnStoreToStore(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			try{
				int totRows = 0;
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				Date genDate = new Date(System.currentTimeMillis());
				MaterialTransferReturnHeaderTbl bean = null;
				MaterialTransferReturnItemTbl  itemBean = null;
				MasterStoreTbl masterstoretbl = null;
				MsMatServiceHeaderSpTbl msMat = null;
				MaterialTransferIssueItemTbl issueItem = null;
				ArrayList<MaterialTransferReturnItemTbl> returnItemList = null;
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("") && Integer.parseInt(request.getParameter("matTblLength"))>0){
					totRows = Integer.parseInt(request.getParameter("matTblLength"));
					bean = new MaterialTransferReturnHeaderTbl();
					returnItemList = new ArrayList<MaterialTransferReturnItemTbl>();
					if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
						masterstoretbl = new MasterStoreTbl();
						masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
					}
					bean.setMasterStoreTblByFromStoreId(masterstoretbl);
					if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
						masterstoretbl = new MasterStoreTbl();
						masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("toStore")));
					}
					bean.setMasterStoreTblByToStoreId(masterstoretbl);
					if(request.getParameter("returnRemarks")!=null && !request.getParameter("returnRemarks").equals("")){
						bean.setRemarks(request.getParameter("returnRemarks"));
					}
					bean.setStatus("Request Raised");
					bean.setGeneratedBy(genBy);
					bean.setGeneratedDate(genDate);
					for (int i = 1; i <= totRows; i++) {
						//if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							itemBean = new MaterialTransferReturnItemTbl();
							itemBean.setMaterialTransferReturnHeaderTbl(bean);
							if(request.getParameter("materialId"+i)!=null && !request.getParameter("materialId"+i).equals("")){
								msMat = new MsMatServiceHeaderSpTbl();
								msMat.setMaterialServiceSpId(request.getParameter("materialId"+i));
							}
							itemBean.setMsMatServiceHeaderSpTbl(msMat);
							if(request.getParameter("issueItemId"+i)!=null && !request.getParameter("issueItemId"+i).equals("")){
								issueItem = new MaterialTransferIssueItemTbl();
								issueItem.setTransferIssueItemId(Long.parseLong(request.getParameter("issueItemId"+i)));
							}
							itemBean.setMaterialTransferIssueItemTbl(issueItem);
							if(request.getParameter("returnQty"+i)!=null && !request.getParameter("returnQty"+i).equals("")){
								itemBean.setReturnRequestQty(Long.parseLong(request.getParameter("returnQty"+i)));
								itemBean.setReturnApprovalQty(0l);
							}
							if(request.getParameter("qtyOnHand"+i)!=null && !request.getParameter("qtyOnHand"+i).equals("")){
								itemBean.setQtyOnHand(Long.parseLong(request.getParameter("qtyOnHand"+i)));
							}
							itemBean.setIsApproved((byte)0);
							itemBean.setIsDisApproved((byte)0);
							returnItemList.add(itemBean);
						//}
					}
					String id = dao.saveReturnStoreToStore(bean,returnItemList);
					String[] ids = null;
					if(id.contains("")) {
						ids = id.split("#");
						id = ids[0];
					}
					Session session1 = HibernateUtil.getSessionFactory().openSession();
					try {
						SimpleDateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
						MaterialTransferReturnHeaderTbl hdr = (MaterialTransferReturnHeaderTbl)util.getObject("MaterialTransferReturnHeaderTbl", "transferReturnHeaderId", "", 0, Long.parseLong(id));
						MaterialTransferReturnItemTbl beanbean = (MaterialTransferReturnItemTbl)util.getObject("MaterialTransferReturnItemTbl", "transferReturnItemId", "", 0, Long.parseLong(ids[1]));
						int fromStoreId = hdr.getMasterStoreTblByFromStoreId().getStoreId();
						session1.beginTransaction();
						InventoryBatchTbl fromInv = (InventoryBatchTbl)session1.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+beanbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and inv.batchNo='"+beanbean.getMaterialTransferIssueItemTbl().getBatchNo()+"' and inv.masterStoreTbl.storeId="+fromStoreId+" and inv.expDate='"+dateFormatter.format(beanbean.getMaterialTransferIssueItemTbl().getExpiryDate())+"' ").setMaxResults(1).uniqueResult();
						session1.getTransaction().commit();
						if(fromInv!=null && fromInv.getQuantity() >= beanbean.getReturnRequestQty().intValue()){
							fromInv.setQuantity(fromInv.getQuantity() - beanbean.getReturnRequestQty().intValue());
						}
					}catch(Exception e){
						session1.getTransaction().rollback();
					}finally{
						if(session1!=null && session1.isOpen()){
							session1.close();
						}
					}
					if(id!=null && !id.equals("")){
						dao.printForMaterialReturn(id,request);
						request.setAttribute("returnMaterialPrintId", id);
						request.setAttribute("status","Return request raised successfully.");
					}else{
						request.setAttribute("status","Return request failed.");
					}
				}else{
					request.setAttribute("status","Items not found to return.");
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Return request failed.");
				log.error(e);
			}
			return mapping.findForward("success");
		}
		
		public ActionForward searchReturnStoreToStore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			String status				=	request.getParameter("status");
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Integer loginUserStoreCode = 0;
			if(user.getMasterStoreTbl()!=null){
				loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
			}
			Date fromDate				=	null;
			Date toDate					=	null;
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			/*String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}*/
			
			EntityWithPageCount ep	=	dao.searchReturnStoreToStore(fromDate, toDate,status,loginUserStoreCode);
			list					=	ep.getObjects();
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
				JsonObject jsonResponse = 	new JsonObject();			
				//jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				if(list!=null && list.size()>0){
					request.setAttribute("storeToStoreList", list);
				}
				/*for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					
					//return Header id 
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from store
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to store
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//status
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Requested By 
					if(ed[4]!=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Requested Date/Time
					if(ed[5]!=null && !ed[5].equals("")){
						row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					
					data.add(row);
					
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out 	= 	response.getWriter();
			    out.flush();*/
			    if(!response.isCommitted()) {
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }	
			} catch (JsonIOException e) {
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
		
		public ActionForward printForMaterialReturn(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			try{
				if(request.getParameter("returnHeaderId")!=null && !request.getParameter("returnHeaderId").equals("")){
					dao.printForMaterialReturn(request.getParameter("returnHeaderId"), request);
					request.setAttribute("returnMaterialPrintId", request.getParameter("returnHeaderId"));
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed.");
				log.error(e);
			}
			return mapping.findForward("success");
		}
		public ActionForward displayReturnTransfer(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			String returnHeaderId = "";
			if(request.getParameter("returnHeaderId")!=null && !request.getParameter("returnHeaderId").equals("")){
				returnHeaderId = request.getParameter("returnHeaderId");
				ArrayList<MaterialTransferReturnItemTbl> list = dao.displayReturnTransfer(Long.parseLong(returnHeaderId)); ;
				request.setAttribute("returnItemBean", list);
			}
			return mapping.findForward("displayReturnStoreToStore");
		}
		public ActionForward approveReturnStoreToStore(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			ArrayList<MaterialTransferReturnItemTbl> returnItemlist	=	new ArrayList<MaterialTransferReturnItemTbl>();
			String genBy							=	"";
			Date genDate							=	new Date(System.currentTimeMillis());
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			genBy = user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
			String approvedRemarks = "";
			MaterialTransferReturnHeaderTbl hdr = null;
			MaterialTransferReturnItemTbl item = null;
			try{
				int tableLength = 0;
				int checkedTblLen = 0;
				if(request.getParameter("transferReturnHeaderId")!=null && !request.getParameter("transferReturnHeaderId").equals("")){
					hdr = (MaterialTransferReturnHeaderTbl)util.getObject("MaterialTransferReturnHeaderTbl", "transferReturnHeaderId", "", 0, Long.parseLong(request.getParameter("transferReturnHeaderId")));
					if(hdr!=null && hdr.getStatus()!=null && hdr.getStatus().equalsIgnoreCase("Approved")){
						request.setAttribute("status","Its already approved by some other person.");
					}else{
						if(request.getParameter("approvedRemarks")!=null && !request.getParameter("approvedRemarks").equals("")){
							approvedRemarks = request.getParameter("approvedRemarks");
						}
						if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
							tableLength = Integer.parseInt(request.getParameter("matTblLength"));
							long returnQty = 0;
							for(int i=1; i<=tableLength; i++) {
								item = null;
								//if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){//Only checked
									checkedTblLen++;
									if(request.getParameter("transferReturnItemId"+i)!=null && !request.getParameter("transferReturnItemId"+i).equals("")){
										item = (MaterialTransferReturnItemTbl)util.getObject("MaterialTransferReturnItemTbl", "transferReturnItemId", "", 0, Long.parseLong(request.getParameter("transferReturnItemId"+i))); 
										if(request.getParameter("returnQty"+i)!=null && !request.getParameter("returnQty"+i).equals("")){
											returnQty = Long.parseLong(request.getParameter("returnQty"+i));
										}
										if(item!=null){
											item.setReturnApprovalQty(returnQty);
											item.setApprovedBy(genBy);
											item.setApprovedDate(genDate);
											item.setIsApproved((byte)1);
											item.setApprovedRemarks(approvedRemarks);
											returnItemlist.add(item);
										}
									}
								//}
							}
							String msg = dao.approveReturnForStoreToStoreTransfer(returnItemlist,hdr,tableLength,checkedTblLen);
							if(msg.equalsIgnoreCase("success")){
								dao.printForMaterialReturn(hdr.getTransferReturnHeaderId().toString(),request);
								request.setAttribute("returnMaterialPrintId", hdr.getTransferReturnHeaderId().toString());
								request.setAttribute("status","Successfully Approved.");
							}else if(msg.equalsIgnoreCase("No Rows Found")){
								request.setAttribute("status","There are no rows to approve, Please check in Inventory.");
							}else{
								request.setAttribute("status","Failed to Acknowledge");
							}
						}
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Approve");
				log.error(e);
			}
			return mapping.findForward("success");
		}
		public ActionForward searchTransferApproveStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: searchTransferApproveStatus Method :-----");
		
			try {
  				SimpleDateFormat sdf 	= 	new SimpleDateFormat("dd/MM/yyyy");
  				String materialId		=	request.getParameter("material");
  				String fromStore 		=	"";
  				String toStore 			=	"";
  				String twoColumns = "";
  			    if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
  					fromStore = request.getParameter("fromStore");
  				}
  				if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
  					toStore = request.getParameter("toStore");
  				}
  				ArrayList<Object[]> list	=	new ArrayList<Object[]>();
  				list					=		dao.getIndentMaterialApproveStatus(fromStore,toStore);
  				JsonArray ccArray		 		= 	new JsonArray();
  				JsonObject ccRow				=	null;
  				if(list!=null){
  					for(Object[] ccObj:list){
  						ccRow			=	new JsonObject();
  						if(ccObj.length>0 &&  ccObj[0]!=null){
  							ccRow.addProperty("status",ccObj[0].toString());
  							System.out.println("---------status--------"+ccObj[0].toString());
  						}else{
  							ccRow.addProperty("status","");
  						}
  						if(ccObj.length>1 &&  ccObj[1]!=null){
  							ccRow.addProperty("toStoreStatus",ccObj[1].toString());
  							System.out.println("--------toStoreStatus--------"+ccObj[1].toString());
  						}else{
  							ccRow.addProperty("toStoreStatus","");
  						}
  								ccArray.add(ccRow);
  					}
  					list.clear();
  				}
  				response.setContentType("text/html");
  				response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
  			    PrintWriter out 				= 	response.getWriter();
  			    out.flush();
  			    if(!response.isCommitted()){
  			    	return mapping.findForward("success");
  			    } else {
  			    	return null;
  			    }	
  			} catch (JsonIOException e) {
  				util.printStackTraceMessage(e);
  				log.error(e);
  				response.setContentType("text/html");
  				response.getWriter().print(e.getMessage());
  				return mapping.findForward("failure");
  			}
			
			
			
		}
}