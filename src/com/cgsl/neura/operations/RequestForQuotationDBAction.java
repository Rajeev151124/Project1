package com.cgsl.neura.operations;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterAccountAssignmentTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.MasterItemCategoryTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
/*import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;*/
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
/*import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;*/
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.RequestForQuotationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;



/**
 * Jan 9, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class RequestForQuotationDBAction extends DispatchAction {
	org.apache.log4j.Logger log					=	Logger.getLogger(RequestForQuotationDBAction.class);
	RequestForQuotationDAO dao 					=	new RequestForQuotationDAO(); 
	Utility util 								= 	Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward savewithoutPR(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		HttpSession session						=	request.getSession(false);
		UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		boolean flag							=	false;
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				RequestForQuotationTbl bean 		= 	(RequestForQuotationTbl) form;
				SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
				MasterVendorTbl vendor				=	new MasterVendorTbl();
				MasterServiceEntityTbl ser			=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp			=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur			=	new MasterPurchaseUnitTbl();
				String s=request.getParameter("wrt_PR");
				request.setAttribute("Quotation",s);
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("buyGrp")!=null && !request.getParameter("buyGrp").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyGrp")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("collNo")!=null && !request.getParameter("collNo").equals("")){
					bean.setCollectiveNo(request.getParameter("collNo"));
				}else{
					bean.setCollectiveNo("");
				}
				if(request.getParameter("deadDate")!=null && !request.getParameter("deadDate").equals("")){
					bean.setDeadlineDate(sdf.parse(request.getParameter("deadDate")));
				}
				bean.setTransactionId("Direct");
				bean.setGeneratedDate(new Date());
				bean.setGeneratedTime(new Date());
				bean.setGeneratedBy(genBy);
				int totRows								=	0;
				if (!request.getParameter("tablelength").equals("")) {
					totRows 							= 	Integer.parseInt(request.getParameter("tablelength"));
				}
				String id								=	"";
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				if(totRows!=0){
					id									=	util.getCurrentRunningNumber(1059, year, user.getMasterServiceEntityTbl().getServiceEntityId());
					bean.setRfqId(id);
					boolean saveFlag					=	util.save(bean);
					if(saveFlag){
						util.updateCurrentRunningNumber(1059, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for (int i = 1; i <= totRows; i++) {
							RequestForQuotationItemTbl lbean			=	new RequestForQuotationItemTbl();
							MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
							MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
							MsMatServiceHeaderSpTbl matService			=	new MsMatServiceHeaderSpTbl();
							MasterUomTbl uom							=	new MasterUomTbl();
							MasterLocationTbl loc						=	new MasterLocationTbl();
							MasterStoreTbl store						=	new MasterStoreTbl();
							MasterMaterialGroupSpTbl matSerGrp		=	new MasterMaterialGroupSpTbl();
							if (request.getParameter("line"+i)!= null) {	
								lbean.setLineItemNo(i);
								if(request.getParameter("acctAssgn"+i)!=null && !request.getParameter("acctAssgn"+i).equals("")){
									acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn"+i)));
									lbean.setMasterAccountAssignmentTbl(acc);
								}
								if(request.getParameter("itemCat"+i)!=null && !request.getParameter("itemCat"+i).equals("")){
									item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat"+i)));
									lbean.setMasterItemCategoryTbl(item);
								}
								if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
									matService.setMaterialServiceSpId(request.getParameter("matId"+i));
									lbean.setMsMatServiceHeaderSpTbl(matService);
								}
								if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
									lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									lbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
								}
								if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
									uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
									lbean.setMasterUomTbl(uom);
								}
								if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equals("")){
									lbean.setDeliveryDate(sdf.parse(request.getParameter("delDate"+i)));
								}
								if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
									matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
									lbean.setMasterMaterialGroupSpTbl(matSerGrp);
								}
								if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
									loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
									lbean.setMasterLocationTbl(loc);
								}
								if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
									store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
									lbean.setMasterStoreTbl(store);
								}
								lbean.setRequestForQuotationTbl(bean);
								lbean.setIsUpdate(false);
								flag					=	util.save(lbean);
							}	
						}
					}
				}
				if(flag)
					request.setAttribute("status","RfqId "+id+" successfully Saved");
				else
					request.setAttribute("status","Error in Saving!");

			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Error in Saving!");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward fetch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		try{
			ArrayList list 							= 	new ArrayList();
			ArrayList rList							=	new ArrayList();
			RequestForQuotationTbl reqBean 			= 	(RequestForQuotationTbl) form;
			reqBean.setDocumentId(request.getParameter("documentId"));
			rList 									= 	dao.selectPurchaserequestDetails(reqBean);
			Iterator it								=	rList.iterator();
			RequestForQuotationTbl rbean			=	new RequestForQuotationTbl();
			while (it.hasNext()){
				PurchaseRequistionItemTbl purchase	=	(PurchaseRequistionItemTbl)it.next();
				RequestForQuotationItemTbl lbean 	= 	new RequestForQuotationItemTbl();
				lbean.setLineItemNo(purchase.getLineItemNo());
				lbean.setMasterAccountAssignmentTbl(purchase.getMasterAccountAssignmentTbl());
				lbean.setMasterItemCategoryTbl(purchase.getMasterItemCategoryTbl());
				lbean.setMsMatServiceHeaderSpTbl(purchase.getMsMatServiceHeaderSpTbl());
				lbean.setMaterialServiceDesc(purchase.getServiceMaterialDesc());
				lbean.setMasterUomTbl(purchase.getMasterUomTbl());
				lbean.setDeliveryDate(purchase.getDeliveryDate());
				lbean.setMasterMaterialGroupSpTbl(purchase.getMasterMaterialGroupSpTbl());
				lbean.setMasterLocationTbl(purchase.getMasterLocationTbl());
				lbean.setMasterStoreTbl(purchase.getMasterStoreTbl());
				rbean.setMasterPurchaseUnitTbl(purchase.getMasterPurchaseUnitTbl());
				rbean.setMasterBuyingGroupTbl(purchase.getMasterBuyingGroupTbl());
				rbean.setMasterVendorTbl(purchase.getMasterVendorTbl());
				list.add(lbean);
			}
			Enumeration e 							= 	request.getParameterNames();
			request.setAttribute("name", e);
			if (list.size() > 0 && rbean!=null) {
				request.setAttribute("bean",rbean);
				request.setAttribute("list", list);
			} else {
				request.setAttribute("status", "No Record Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward savewithPR(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String id								=	"";
				HttpSession session 					= 	request.getSession(false);
				RequestForQuotationTbl bean 			= 	(RequestForQuotationTbl) form;
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				MasterVendorTbl vendor					=	new MasterVendorTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp				=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur				=	new MasterPurchaseUnitTbl();
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				String s								=	request.getParameter("wrt_PR");
				request.setAttribute("Quotation",s);
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("buyGrp")!=null && !request.getParameter("buyGrp").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyGrp")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("collNo")!=null && !request.getParameter("collNo").equals("")){
					bean.setCollectiveNo(request.getParameter("collNo"));
				}else{
					bean.setCollectiveNo("");
				}
				if(request.getParameter("deadDate")!=null && !request.getParameter("deadDate").equals("")){
					bean.setDeadlineDate(sdf.parse(request.getParameter("deadDate")));
				}
				if(request.getParameter("documentId")!=null && !request.getParameter("documentId").equals("")){
					bean.setDocumentId(request.getParameter("documentId"));
				}
				bean.setTransactionId("PR");
				bean.setGeneratedDate(new Date());
				bean.setGeneratedTime(new Date());
				bean.setGeneratedBy(genBy);
				int length								=	0;
				if(request.getParameter("prTableLength")!=null || !request.getParameter("prTableLength").equals("")){
					length								=	Integer.parseInt(request.getParameter("prTableLength"));
				}
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				boolean flag							=	false;	
				if(length!=0){
					id									=	util.getCurrentRunningNumber(1059, year, user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && id!=""){
						bean.setRfqId(id);
						boolean saveFlag				=	util.save(bean);
						util.updateCurrentRunningNumber(1059, year, user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						if(saveFlag){
							for(int i=1;i<=length;i++){
								RequestForQuotationItemTbl lbean			=	new RequestForQuotationItemTbl();
								MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
								MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
								MsMatServiceHeaderSpTbl matService			=	new MsMatServiceHeaderSpTbl();
								MasterUomTbl uom							=	new MasterUomTbl();
								MasterLocationTbl loc						=	new MasterLocationTbl();
								MasterStoreTbl store						=	new MasterStoreTbl();
								MasterMaterialGroupSpTbl matSerGrp		=	new MasterMaterialGroupSpTbl();
								if (request.getParameter("line"+i)!= null) {	
									lbean.setLineItemNo(i);
									if(request.getParameter("acctAssgn"+i)!=null && !request.getParameter("acctAssgn"+i).equals("")){
										acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn"+i)));
										lbean.setMasterAccountAssignmentTbl(acc);
									}
									if(request.getParameter("itemCat"+i)!=null && !request.getParameter("itemCat"+i).equals("")){
										item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat"+i)));
										lbean.setMasterItemCategoryTbl(item);
									}
									if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
										matService.setMaterialServiceSpId(request.getParameter("matId"+i));
										lbean.setMsMatServiceHeaderSpTbl(matService);
									}
									if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
										lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
									}
									if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
										lbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
									}
									if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
										uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
										lbean.setMasterUomTbl(uom);
									}
									if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equals("")){
										lbean.setDeliveryDate(sdf.parse(request.getParameter("delDate"+i)));
									}
									if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
										matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
										lbean.setMasterMaterialGroupSpTbl(matSerGrp);
									}
									if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
										loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
										lbean.setMasterLocationTbl(loc);
									}
									if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
										store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
										lbean.setMasterStoreTbl(store);
									}
									lbean.setRequestForQuotationTbl(bean);
									lbean.setIsUpdate(false);
									flag				=	util.save(lbean);
								}	
							}
						}
					}
				}
				if(flag){
					request.setAttribute("status","RfqId "+id+" successfully Saved");
				}else{
					request.setAttribute("status","Error in Saving!");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Error in Saving!");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchRequestForQuotation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<RequestForQuotationItemTbl> list	=	new ArrayList<RequestForQuotationItemTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRFQ(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 				= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			@SuppressWarnings("unused")
			DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
			for(RequestForQuotationItemTbl l : list) {
				JsonArray row 						= 	new JsonArray();
				row.add(new JsonPrimitive(l.getRequestForQuotationTbl().getRfqId()));
				if(l.getRequestForQuotationTbl().getGeneratedDate()!=null){
					String date						=	util.convertDateFormat(l.getRequestForQuotationTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsMatServiceHeaderSpTbl()!=null && !l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(l.getMaterialServiceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRequestForQuotationTbl().getMasterVendorTbl()!=null){
					row.add(new JsonPrimitive(l.getRequestForQuotationTbl().getMasterVendorTbl().getVendorDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl() !=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterStoreTbl()  !=null){
					row.add(new JsonPrimitive(l.getMasterStoreTbl().getStoreDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRequestForQuotationTbl().getCollectiveNo()  !=null){
					row.add(new JsonPrimitive(l.getRequestForQuotationTbl().getCollectiveNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 						= 	response.getWriter();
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward displayRfq(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		try{
			ArrayList rfqList 							= 	new ArrayList();
			RequestForQuotationTbl bean 			= 	(RequestForQuotationTbl) form;
			ArrayList list 							=	new ArrayList();
			list									=	dao.validRFQ(bean.getRfqId());
			if(list.size() > 0){
				rfqList 								= 	dao.rfqForDisplay(bean);
				Iterator it 							= 	rfqList.iterator();
				RequestForQuotationTbl rbean			=	null;
				while(it.hasNext()){
					RequestForQuotationItemTbl rfqItem	=	(RequestForQuotationItemTbl)it.next();
					rbean 								= 	rfqItem.getRequestForQuotationTbl();
				}
				request.setAttribute("bean",rbean);
				Enumeration e 							= 	request.getParameterNames();
				request.setAttribute("name", e);
				if (rfqList.size() > 0) {
					request.setAttribute("list", rfqList);
				} else {
					request.setAttribute("status", "No Record Found");
				}
			} else {
				request.setAttribute("status","RFQ Number is Not Valid");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateRfq(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String id								=	"";
				RequestForQuotationTbl bean 			= 	(RequestForQuotationTbl) form;
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat tsdf					=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				MasterVendorTbl vendor					=	new MasterVendorTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp				=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur				=	new MasterPurchaseUnitTbl();
				if(request.getParameter("rfqId")!=null && !request.getParameter("rfqId").equals("")){
					bean.setRfqId(request.getParameter("rfqId"));
				}
				if(request.getParameter("documentId")!=null && !request.getParameter("documentId").equals("")){
					bean.setDocumentId(request.getParameter("documentId"));
				}
				if(request.getParameter("transactionId")!=null && !request.getParameter("transactionId").equals("")){
					bean.setTransactionId(request.getParameter("transactionId"));
				}
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("buyGrp")!=null && !request.getParameter("buyGrp").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyGrp")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("collNo")!=null && !request.getParameter("collNo").equals("")){
					bean.setCollectiveNo(request.getParameter("collNo"));
				}else{
					bean.setCollectiveNo("");
				}
				if(request.getParameter("deadDate")!=null && !request.getParameter("deadDate").equals("")){
					bean.setDeadlineDate(sdf.parse(request.getParameter("deadDate")));
				}
				if(request.getParameter("rfqDate")!=null && !request.getParameter("rfqDate").equals("")){
					bean.setGeneratedDate(sdf.parse(request.getParameter("rfqDate")));
				}
				if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
					bean.setGeneratedTime(tsdf.parse(request.getParameter("time")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				
				int length								=	0;
				if(request.getParameter("tablelength")!=null || !request.getParameter("tablelength").equals("")){
					length=Integer.parseInt(request.getParameter("tablelength"));
				}
				boolean flag							=	false;	
				if(length!=0){
					boolean updateFlag					=	util.update(bean);
					if(updateFlag){
						for(int i=1;i<=length;i++){
							RequestForQuotationItemTbl lbean			=	new RequestForQuotationItemTbl();
							MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
							MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
							MsMatServiceHeaderSpTbl matService			=	new MsMatServiceHeaderSpTbl();
							MasterUomTbl uom							=	new MasterUomTbl();
							MasterLocationTbl loc						=	new MasterLocationTbl();
							MasterStoreTbl store						=	new MasterStoreTbl();
							MasterMaterialGroupSpTbl matSerGrp		=	new MasterMaterialGroupSpTbl();
							if (request.getParameter("line"+i)!= null) {	
								if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equals("")){
									lbean.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
								}
								if(request.getParameter("acctAssgn"+i)!=null && !request.getParameter("acctAssgn"+i).equals("")){
									acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn"+i)));
									lbean.setMasterAccountAssignmentTbl(acc);
								}
								if(request.getParameter("itemCat"+i)!=null && !request.getParameter("itemCat"+i).equals("")){
									item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat"+i)));
									lbean.setMasterItemCategoryTbl(item);
								}
								if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
									matService.setMaterialServiceSpId(request.getParameter("matId"+i));
									lbean.setMsMatServiceHeaderSpTbl(matService);
								}
								if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
									lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									lbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
								}
								if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
									uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
									lbean.setMasterUomTbl(uom);
								}
								if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equals("")){
									lbean.setDeliveryDate(sdf.parse(request.getParameter("delDate"+i)));
								}
								if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
									matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
									lbean.setMasterMaterialGroupSpTbl(matSerGrp);
								}
								if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
									loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
									lbean.setMasterLocationTbl(loc);
								}
								if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
									store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
									lbean.setMasterStoreTbl(store);
								}
								lbean.setRequestForQuotationTbl(bean);
								if(lbean.getLineItemNo()!=null){
									lbean.setIsUpdate(false);
									flag=util.update(lbean);
								}else{
									ArrayList rfqItemList	=	dao.rfqForDisplay(bean);
									lbean.setLineItemNo(rfqItemList.size()+1);
									lbean.setIsUpdate(false);
									flag					=	util.save(lbean);
								}
							}	
						}
					}
				}
				if(flag){
					request.setAttribute("status","RfqId "+id+" successfully Updated");
				}else{
					request.setAttribute("status","Error in Updating!");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Error in Updating!");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return reset
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		try{
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}