package com.cgsl.neura.configuration;

import java.io.PrintWriter;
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
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.ConditionRecordsPurchaseTbl;
import com.cgsl.neura.bean.ConditionRecordsServiceTbl;
import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.MasterCategoryTbl;
import com.cgsl.neura.bean.MasterConditionTypesTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterPayerPlanTbl;
import com.cgsl.neura.bean.MasterPricingTypeTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes","unchecked"})
public class PricingProcedureDBAction extends DispatchAction {
	PricingProcedureDAO dao     			=   new PricingProcedureDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(ConditionTypesDBAction.class);
	//Methods for Pricing conditional records
	/**
     * To Save Condition Types.
     * @return Action Forward object.
     */
	public ActionForward savePriceConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ConditionRecordsServiceTbl bean		=  	(ConditionRecordsServiceTbl) form;
			int totRows							=	0;
			boolean saveFlag 					=	false;
			MasterPricingTypeTbl mpt 			=	new MasterPricingTypeTbl();
			if(request.getParameter("pricingTypeId") != null && request.getParameter("pricingTypeId") != "") {
				mpt.setPricingTypeId(Integer.parseInt(request.getParameter("pricingTypeId")));
				bean.setMasterPricingTypeTbl(mpt);
			}
			MasterPayerPlanTbl	mpp				=	new MasterPayerPlanTbl();
			if(request.getParameter("payerPlanId") != null && request.getParameter("payerPlanId") != "") {
				mpp.setPayerPlanId(Integer.parseInt(request.getParameter("payerPlanId")));
				bean.setMasterPayerPlanTbl(mpp);
			}
			MasterServiceMaterialGroupTbl smg	=	new MasterServiceMaterialGroupTbl();
			if(request.getParameter("serviceGroupId") != null && request.getParameter("serviceGroupId") != "") {
				smg.setServiceMaterialGroupId(Integer.parseInt(request.getParameter("serviceGroupId")));
				bean.setMasterServiceMaterialGroupTbl(smg);
			}
			MasterDepartmentTbl dept			=	new MasterDepartmentTbl();
			if(request.getParameter("departmentId") != null && request.getParameter("departmentId") != "") {
				dept.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				bean.setMasterDepartmentTbl(dept);
			}
			MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
			if(request.getParameter("serviceId") != null && request.getParameter("serviceId") != "") {
				msh.setMaterialServiceId(Integer.parseInt(request.getParameter("serviceId")));
				bean.setMasterMaterialServiceHeaderTbl(msh);
			}
			MasterCategoryTbl category			=	 new MasterCategoryTbl();
			if(request.getParameter("categoryId") != null && request.getParameter("categoryId") != "") {
				category.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
				bean.setMasterCategoryTbl(category);
			}else{
				bean.setMasterCategoryTbl(null);
			}
			MasterAccountKeyTbl	mak				=	new MasterAccountKeyTbl();
			if(request.getParameter("accountKey") != null && request.getParameter("accountKey") != "") {
				mak.setAccountKeyId(Integer.parseInt(request.getParameter("accountKey")));
				bean.setMasterAccountKeyTbl(mak);
			}
			MasterConditionTypesTbl mct			=	 new MasterConditionTypesTbl();
			if(request.getParameter("conditionTypesId1") != null && request.getParameter("conditionTypesId1") != "") {
				mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId1")));
				bean.setMasterConditionTypesTbl(mct);
			}
			
			if(request.getParameter("from1") != null && request.getParameter("from1") != "") {
				bean.setCFrom(Integer.parseInt(request.getParameter("from1")));
			}
			if(request.getParameter("to1") != null && request.getParameter("to1") != "") {
				bean.setCTo(Integer.parseInt(request.getParameter("to1")));
			}
			if(request.getParameter("priceAmt") != null && request.getParameter("priceAmt") != "") {
				bean.setPrice(Double.parseDouble(request.getParameter("priceAmt")));
			}
			if(request.getParameter("minAmt") != null && request.getParameter("minAmt") != "") {
				bean.setMinAmount(Double.parseDouble(request.getParameter("minAmt")));
			}
			if(request.getParameter("baseAmt") != null && request.getParameter("baseAmt") != "") {
				bean.setBaseAmount(Double.parseDouble(request.getParameter("baseAmt")));
			}
			bean.setRate(0.00);
			bean.setRateAmount(0.00);
			ArrayList<ConditionRecordsServiceTbl> list	=  	dao.checkAvailablePriceConditions(bean);
			if(list.size() == 0) {
				saveFlag						=	util.save(bean);
			}
			totRows								=	Integer.parseInt(request.getParameter("priceTblLength"));
			for(int i=2;i<=totRows;i++) {
				ConditionRecordsServiceTbl bean1=	new ConditionRecordsServiceTbl();
				bean1.setMasterPricingTypeTbl(bean.getMasterPricingTypeTbl());
				bean1.setMasterPayerPlanTbl(bean.getMasterPayerPlanTbl());
				bean1.setMasterServiceMaterialGroupTbl(bean.getMasterServiceMaterialGroupTbl());
				bean1.setMasterDepartmentTbl(bean.getMasterDepartmentTbl());
				bean1.setMasterMaterialServiceHeaderTbl(bean.getMasterMaterialServiceHeaderTbl());
				bean1.setMasterAccountKeyTbl(bean.getMasterAccountKeyTbl());
				if(request.getParameter("conditionTypesId"+i) != null && request.getParameter("conditionTypesId"+i) != "") {
					mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId"+i)));
					bean1.setMasterConditionTypesTbl(mct);
				}
				if(request.getParameter("from"+i) != null && request.getParameter("from"+i) != "") {
					bean1.setCFrom(Integer.parseInt(request.getParameter("from"+i)));
				}
				if(request.getParameter("to"+i) != null && request.getParameter("to"+i) != "") {
					bean1.setCTo(Integer.parseInt(request.getParameter("to"+i)));
				}
				if(request.getParameter("rate"+i) != null && request.getParameter("rate"+i) != "") {
					bean1.setRate(Double.parseDouble(request.getParameter("rate"+i)));
				}
				if(request.getParameter("rateAmt"+i) != null && request.getParameter("rateAmt"+i) != "") {
					bean1.setRateAmount(Double.parseDouble(request.getParameter("rateAmt"+i)));
				}
				bean1.setPrice(0.00);
				bean1.setMinAmount(0.00);
				bean1.setBaseAmount(0.00);
				ArrayList<ConditionRecordsServiceTbl> plist	=  	dao.checkAvailablePriceConditions(bean1);
				if(plist.size() == 0) {
					saveFlag						=	util.save(bean1);
				}
			}
			if(saveFlag) {
				request.setAttribute("status","Price Conditions Created Successfully");
				return mapping.findForward("success");
			} else {
				request.setAttribute("status","Price Conditions Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
     * To Search Price Conditions.
     * @return Action Forward object.
     */
	public ActionForward searchPriceConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<ConditionRecordsServiceTbl> list	=	new ArrayList<ConditionRecordsServiceTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(ConditionRecordsServiceTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getConditionRecordsServiceId()));
				if(c.getMasterMaterialServiceHeaderTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()));
					row.add(new JsonPrimitive(c.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				} else {
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterPayerPlanTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterPayerPlanTbl().getPayerPlanId()));
					row.add(new JsonPrimitive(c.getMasterPayerPlanTbl().getPayerPlan()));
				} else {
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterServiceMaterialGroupTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()));
					row.add(new JsonPrimitive(c.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupDesc()));
				} else {
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterConditionTypesTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterConditionTypesTbl().getConditionTypesId()));
					row.add(new JsonPrimitive(c.getMasterConditionTypesTbl().getConditionTypesName()));
				} else {
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterCategoryTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterCategoryTbl().getCategoryId()));
					row.add(new JsonPrimitive(c.getMasterCategoryTbl().getCategoryDesc()));
				} else {
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	
	/**
     * To Display Condition Types Details.
     * @return Action Forward object.
     */
	public ActionForward displayPriceConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String serviceId					=	 request.getParameter("serviceId");
		String payerPlanId					=	 request.getParameter("payerPlanId");
		String serviceGroupId				=	 request.getParameter("serviceGroupId");
		int categoryId					=	 0;
		if(request.getParameter("categoryId")!=null && !request.getParameter("categoryId").equalsIgnoreCase("")){
			categoryId						=	Integer.parseInt(request.getParameter("categoryId"));
		}
		if(serviceId != null && serviceId != "") {
			ArrayList<ConditionRecordsServiceTbl> list	=	dao.displayPriceConditions(Integer.parseInt(serviceId),Integer.parseInt(payerPlanId),Integer.parseInt(serviceGroupId),categoryId);
			request.setAttribute("priceConditionList", list);
			request.setAttribute("buttonText","update");
		}
		return mapping.findForward("display");
	}
	
	/**
     * To Update the Condition Types.
     * @return Action Forward object.
     */
	public ActionForward updatePriceConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ConditionRecordsServiceTbl bean		=	(ConditionRecordsServiceTbl) form;
			int totRows							=	0;
			if(request.getParameter("priceConditionsId1") != null && request.getParameter("priceConditionsId1") != "") {
				bean.setConditionRecordsServiceId(Integer.parseInt(request.getParameter("priceConditionsId1")));
			}
			MasterPricingTypeTbl mpt 			=	new MasterPricingTypeTbl();
			if(request.getParameter("pricingTypeId") != null && request.getParameter("pricingTypeId") != "") {
				mpt.setPricingTypeId(Integer.parseInt(request.getParameter("pricingTypeId")));
				bean.setMasterPricingTypeTbl(mpt);
			}
			MasterPayerPlanTbl	mpp				=	new MasterPayerPlanTbl();
			if(request.getParameter("payerPlanId") != null && request.getParameter("payerPlanId") != "") {
				mpp.setPayerPlanId(Integer.parseInt(request.getParameter("payerPlanId")));
				bean.setMasterPayerPlanTbl(mpp);
			}
			MasterServiceMaterialGroupTbl smg	=	new MasterServiceMaterialGroupTbl();
			if(request.getParameter("serviceGroupId") != null && request.getParameter("serviceGroupId") != "") {
				smg.setServiceMaterialGroupId(Integer.parseInt(request.getParameter("serviceGroupId")));
				bean.setMasterServiceMaterialGroupTbl(smg);
			}
			MasterDepartmentTbl dept			=	new MasterDepartmentTbl();
			if(request.getParameter("departmentId") != null && request.getParameter("departmentId") != "") {
				dept.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				bean.setMasterDepartmentTbl(dept);
			}
			MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
			if(request.getParameter("serviceId") != null && request.getParameter("serviceId") != "") {
				msh.setMaterialServiceId(Integer.parseInt(request.getParameter("serviceId")));
				bean.setMasterMaterialServiceHeaderTbl(msh);
			}
			MasterCategoryTbl category			=	 new MasterCategoryTbl();
			if(request.getParameter("categoryId") != null && request.getParameter("categoryId") != "") {
				category.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
				bean.setMasterCategoryTbl(category);
			}else{
				bean.setMasterCategoryTbl(null);
			}
			MasterAccountKeyTbl	mak				=	new MasterAccountKeyTbl();
			if(request.getParameter("accountKey") != null && request.getParameter("accountKey") != "") {
				mak.setAccountKeyId(Integer.parseInt(request.getParameter("accountKey")));
				bean.setMasterAccountKeyTbl(mak);
			}
			MasterConditionTypesTbl mct			=	 new MasterConditionTypesTbl();
			if(request.getParameter("conditionTypesId1") != null && request.getParameter("conditionTypesId1") != "") {
				mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId1")));
				bean.setMasterConditionTypesTbl(mct);
			}
			if(request.getParameter("from1") != null && request.getParameter("from1") != "") {
				bean.setCFrom(Integer.parseInt(request.getParameter("from1")));
			}
			if(request.getParameter("to1") != null && request.getParameter("to1") != "") {
				bean.setCTo(Integer.parseInt(request.getParameter("to1")));
			}
			if(request.getParameter("priceAmt") != null && request.getParameter("priceAmt") != "") {
				bean.setPrice(Double.parseDouble(request.getParameter("priceAmt")));
			}
			if(request.getParameter("minAmt") != null && request.getParameter("minAmt") != "") {
				bean.setMinAmount(Double.parseDouble(request.getParameter("minAmt")));
			}
			if(request.getParameter("baseAmt") != null && request.getParameter("baseAmt") != "") {
				bean.setBaseAmount(Double.parseDouble(request.getParameter("baseAmt")));
			}
			bean.setRate(0.00);
			bean.setRateAmount(0.00);
			ArrayList<ConditionRecordsServiceTbl> list	=  	dao.checkAvailablePriceConditionsForUpdate(bean);
			ArrayList oldList					=	new ArrayList();
			HttpSession	session					=	request.getSession(false);
			ArrayList newList					=	new ArrayList();
			Integer documentId					=	bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId();
			boolean isUpdateMul					=	false;  
			if(list.size() == 0) {
			    Object[] obj					=	dao.getPriceConditionsDetailsAudit(documentId);
			    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(ConditionRecordsServiceTbl.class);
			    oldList 						= 	util.getValuesByTableName("ConditionRecordsServiceTbl",obj,hibernateMetadata);
			    boolean isUpdate       			= 	util.update(bean);
			    totRows							=	Integer.parseInt(request.getParameter("priceTblLength"));
				for(int i=2;i<=totRows;i++) {
					ConditionRecordsServiceTbl bean1	=	new ConditionRecordsServiceTbl();
					bean1.setMasterPricingTypeTbl(bean.getMasterPricingTypeTbl());
					bean1.setMasterPayerPlanTbl(bean.getMasterPayerPlanTbl());
					bean1.setMasterServiceMaterialGroupTbl(bean.getMasterServiceMaterialGroupTbl());
					bean1.setMasterDepartmentTbl(bean.getMasterDepartmentTbl());
					bean1.setMasterMaterialServiceHeaderTbl(bean.getMasterMaterialServiceHeaderTbl());
					bean1.setMasterAccountKeyTbl(bean.getMasterAccountKeyTbl());
					if(request.getParameter("priceConditionsId"+i) != null && request.getParameter("priceConditionsId"+i) != "") {
						bean1.setConditionRecordsServiceId(Integer.parseInt(request.getParameter("priceConditionsId"+i)));
					}
					if(request.getParameter("conditionTypesId"+i) != null && request.getParameter("conditionTypesId"+i) != "") {
						mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId"+i)));
						bean1.setMasterConditionTypesTbl(mct);
					}
					if(request.getParameter("from"+i) != null && request.getParameter("from"+i) != "") {
						bean1.setCFrom(Integer.parseInt(request.getParameter("from"+i)));
					}
					if(request.getParameter("to"+i) != null && request.getParameter("to"+i) != "") {
						bean1.setCTo(Integer.parseInt(request.getParameter("to"+i)));
					}
					if(request.getParameter("rate"+i) != null && request.getParameter("rate"+i) != "") {
						bean1.setRate(Double.parseDouble(request.getParameter("rate"+i)));
					}
					if(request.getParameter("rateAmt"+i) != null && request.getParameter("rateAmt"+i) != "") {
						bean1.setRateAmount(Double.parseDouble(request.getParameter("rateAmt"+i)));
					}
					bean1.setPrice(0.00);
					bean1.setMinAmount(0.00);
					bean1.setBaseAmount(0.00);
					if(bean1.getConditionRecordsServiceId()!=null){
						list=dao.checkAvailablePriceConditionsForUpdate(bean1);
					}else{
						list=dao.checkAvailablePriceConditions(bean1);
					}
					if(list.size()==0){
						isUpdateMul					= 	util.update(bean1);
					}
				}
			    if(isUpdate || isUpdateMul) {
			    	Object[] obj1				=	dao.getPriceConditionsDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("ConditionRecordsServiceTbl",obj1,hibernateMetadata);
			    	ArrayList updateList		=	new ArrayList();			
					int length					=	0;
					if(oldList.size() >= newList.size()) {
						length					=	oldList.size();
					} if(oldList.size() < newList.size()) {
						length					=	newList.size();
					}
					AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList	=	(ArrayList) oldList.get(j);
						ArrayList newtableList	=	(ArrayList) newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(documentId.toString());
							UserProfilesTbl user=	null;
							if(session.getAttribute("LoginUser") != null) {
								user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							}
							audit.setUserProfilesTbl(user);
							long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
							Date resultDate 	= 	new Date(serverTime);
							audit.setGeneratedDate(resultDate);	
							if(oldtableList.get(0).equals(newtableList.get(0))) {						
								if(!oldtableList.get(k).equals(newtableList.get(k))) {
									String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";
									updateList.add(detailDesc);
								}
							} else {
								String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	
								updateList.add(detailDesc);
							}
						}
					}
					if(updateList.size() > 0) {
						util.updateAudit(audit,updateList,request,"condition_records_service_tbl");
					}
					request.setAttribute("status","Price Conditions Updated Succesfully");	
				}
			} else {
		    	request.setAttribute("status","Price Conditions Already Exist");
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("failure");
			} 
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Reset the Pricing Conditions Details.
     * @return Action Forward object.
     */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	//Methods for Purchase conditional records 
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward savePurchaseConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ConditionRecordsPurchaseTbl bean		=  	(ConditionRecordsPurchaseTbl) form;
				int totRows							=	0;
				boolean saveFlag 					=	false;
				MasterPricingTypeTbl mpt 			=	new MasterPricingTypeTbl();
				if(request.getParameter("pricingTypeId") != null && request.getParameter("pricingTypeId") != "") {
					mpt.setPricingTypeId(Integer.parseInt(request.getParameter("pricingTypeId")));
					bean.setMasterPricingTypeTbl(mpt);
				}
				MasterPayerPlanTbl	mpp				=	new MasterPayerPlanTbl();
				if(request.getParameter("payerPlanId") != null && request.getParameter("payerPlanId") != "") {
					mpp.setPayerPlanId(Integer.parseInt(request.getParameter("payerPlanId")));
					bean.setMasterPayerPlanTbl(mpp);
				}
				MasterConditionTypesTbl mct			=	 new MasterConditionTypesTbl();
				if(request.getParameter("conditionTypesId1") != null && request.getParameter("conditionTypesId1") != "") {
					mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId1")));
					bean.setMasterConditionTypesTbl(mct);
				}
				if(request.getParameter("from1") != null && request.getParameter("from1") != "") {
					bean.setCFrom(Integer.parseInt(request.getParameter("from1")));
				}
				if(request.getParameter("to1") != null && request.getParameter("to1") != "") {
					bean.setCTo(Integer.parseInt(request.getParameter("to1")));
				}
				ArrayList<ConditionRecordsPurchaseTbl> list	=  	dao.checkAvailablePurchaseConditions(bean);
				if(list.size() == 0) {
					saveFlag						=	util.save(bean);
				}
				totRows								=	Integer.parseInt(request.getParameter("purchaseTblLength"));
				for(int i=2;i<=totRows;i++) {
					ConditionRecordsPurchaseTbl bean1=	new ConditionRecordsPurchaseTbl();
					bean1.setMasterPricingTypeTbl(bean.getMasterPricingTypeTbl());
					bean1.setMasterPayerPlanTbl(bean.getMasterPayerPlanTbl());
					if(request.getParameter("conditionTypesId"+i) != null && request.getParameter("conditionTypesId"+i) != "") {
						mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId"+i)));
						bean1.setMasterConditionTypesTbl(mct);
					}
					if(request.getParameter("from"+i) != null && request.getParameter("from"+i) != "") {
						bean1.setCFrom(Integer.parseInt(request.getParameter("from"+i)));
					}
					if(request.getParameter("to"+i) != null && request.getParameter("to"+i) != "") {
						bean1.setCTo(Integer.parseInt(request.getParameter("to"+i)));
					}
					ArrayList<ConditionRecordsPurchaseTbl> plist	=  	dao.checkAvailablePurchaseConditions(bean1);
					if(plist.size() == 0) {
						saveFlag						=	util.save(bean1);
					}
				}
				if(saveFlag) {
					request.setAttribute("status","Purchase Conditions Created Successfully");
					return mapping.findForward("success");
				} else {
					request.setAttribute("status","Purchase Conditions Already Exist");
					return mapping.findForward("failure");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchPurchaseConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<ConditionRecordsPurchaseTbl> list	=	new ArrayList<ConditionRecordsPurchaseTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPurchase(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(ConditionRecordsPurchaseTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getConditionRecordsPurchaseId()));
				if(c.getMasterPricingTypeTbl()!=null){
					row.add(new JsonPrimitive(c.getMasterPricingTypeTbl().getPricingTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterPayerPlanTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterPayerPlanTbl().getPayerPlanId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterPayerPlanTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterPayerPlanTbl().getPayerPlan()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterConditionTypesTbl() != null) {
					row.add(new JsonPrimitive(c.getMasterConditionTypesTbl().getConditionTypesName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward displayPurchaseConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String payerPlanId					=	 request.getParameter("payerPlanId");
			if(payerPlanId != null && payerPlanId != "") {
				ArrayList<ConditionRecordsPurchaseTbl> list	=	dao.displayPurchaseConditions(Integer.parseInt(payerPlanId));
				request.setAttribute("purchaseConditionList", list);
				request.setAttribute("buttonText","update");
			}
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("display");
	}
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updatePurchaseConditions(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ConditionRecordsPurchaseTbl bean		=	(ConditionRecordsPurchaseTbl) form;
				int totRows							=	0;
				if(request.getParameter("conditionRecordsPurchaseId1") != null && request.getParameter("conditionRecordsPurchaseId1") != "") {
					bean.setConditionRecordsPurchaseId(Integer.parseInt(request.getParameter("conditionRecordsPurchaseId1")));
				}
				MasterPricingTypeTbl mpt 			=	new MasterPricingTypeTbl();
				if(request.getParameter("pricingTypeId") != null && request.getParameter("pricingTypeId") != "") {
					mpt.setPricingTypeId(Integer.parseInt(request.getParameter("pricingTypeId")));
					bean.setMasterPricingTypeTbl(mpt);
				}
				MasterPayerPlanTbl	mpp				=	new MasterPayerPlanTbl();
				if(request.getParameter("payerPlanId") != null && request.getParameter("payerPlanId") != "") {
					mpp.setPayerPlanId(Integer.parseInt(request.getParameter("payerPlanId")));
					bean.setMasterPayerPlanTbl(mpp);
				}
				MasterConditionTypesTbl mct			=	 new MasterConditionTypesTbl();
				if(request.getParameter("conditionTypesId1") != null && request.getParameter("conditionTypesId1") != "") {
					mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId1")));
					bean.setMasterConditionTypesTbl(mct);
				}
				if(request.getParameter("from1") != null && request.getParameter("from1") != "") {
					bean.setCFrom(Integer.parseInt(request.getParameter("from1")));
				}
				if(request.getParameter("to1") != null && request.getParameter("to1") != "") {
					bean.setCTo(Integer.parseInt(request.getParameter("to1")));
				}
				ArrayList<ConditionRecordsPurchaseTbl> list	=  	dao.checkAvailablePurchaseConditionsForUpdate(bean);
				ArrayList oldList					=	new ArrayList();
				HttpSession	session					=	request.getSession(false);
				ArrayList newList					=	new ArrayList();
				Integer documentId					=	bean.getMasterPayerPlanTbl().getPayerPlanId();
				boolean isUpdateMul					=	false;  
				if(list.size() == 0) {
				    Object[] obj					=	dao.getPurchaseConditionsDetailsAudit(documentId);
				    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(ConditionRecordsPurchaseTbl.class);
				    oldList 						= 	util.getValuesByTableName("ConditionRecordsPurchaseTbl",obj,hibernateMetadata);
				    boolean isUpdate       			= 	util.update(bean);
				    if(request.getParameter("purchaseTblLength")!=null && !request.getParameter("purchaseTblLength").equals("")){
				    	 totRows							=	Integer.parseInt(request.getParameter("purchaseTblLength"));
				    }
				    
				   for(int i=2;i<=totRows;i++) {
						ConditionRecordsPurchaseTbl bean1	=	new ConditionRecordsPurchaseTbl();
						bean1.setMasterPricingTypeTbl(bean.getMasterPricingTypeTbl());
						bean1.setMasterPayerPlanTbl(bean.getMasterPayerPlanTbl());
						if(request.getParameter("conditionRecordsPurchaseId"+i) != null && request.getParameter("conditionRecordsPurchaseId"+i) != "") {
							bean1.setConditionRecordsPurchaseId(Integer.parseInt(request.getParameter("conditionRecordsPurchaseId"+i)));
						}
						if(request.getParameter("conditionTypesId"+i) != null && request.getParameter("conditionTypesId"+i) != "") {
							mct.setConditionTypesId(Integer.parseInt(request.getParameter("conditionTypesId"+i)));
							bean1.setMasterConditionTypesTbl(mct);
						}
						if(request.getParameter("from"+i) != null && request.getParameter("from"+i) != "") {
							bean1.setCFrom(Integer.parseInt(request.getParameter("from"+i)));
						}
						if(request.getParameter("to"+i) != null && request.getParameter("to"+i) != "") {
							bean1.setCTo(Integer.parseInt(request.getParameter("to"+i)));
						}
						if(bean1.getConditionRecordsPurchaseId()!=null){
							list=dao.checkAvailablePurchaseConditionsForUpdate(bean1);
						}else{
							list=dao.checkAvailablePurchaseConditions(bean1);
						}
						if(list.size()==0){
							isUpdateMul					= 	util.update(bean1);
						}
					}
				    if(isUpdate || isUpdateMul) {
				    	Object[] obj1				=	dao.getPurchaseConditionsDetailsAudit(documentId);
				    	newList 					= 	util.getValuesByTableName("ConditionRecordsPurchaseTbl",obj1,hibernateMetadata);
				    	ArrayList updateList		=	new ArrayList();			
						int length					=	0;
						if(oldList.size() >= newList.size()) {
							length					=	oldList.size();
						} if(oldList.size() < newList.size()) {
							length					=	newList.size();
						}
						AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList	=	(ArrayList) oldList.get(j);
							ArrayList newtableList	=	(ArrayList) newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentId.toString());
								UserProfilesTbl user=	null;
								if(session.getAttribute("LoginUser") != null) {
									user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
								Date resultDate 	= 	new Date(serverTime);
								audit.setGeneratedDate(resultDate);	
								if(oldtableList.get(0).equals(newtableList.get(0))) {						
									if(!oldtableList.get(k).equals(newtableList.get(k))) {
										String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
										String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";
										updateList.add(detailDesc);
									}
								} else {
									String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	
									updateList.add(detailDesc);
								}
							}
						}
						if(updateList.size() > 0) {
							util.updateAudit(audit,updateList,request,"condition_records_purchase_tbl");
						}
						request.setAttribute("status","Purchase Conditions Updated Succesfully");	
					}
				} else {
			    	request.setAttribute("status","Purchase Conditions Already Exist");
					request.setAttribute("formBean",bean);
					request.setAttribute("buttonText","update");
					return mapping.findForward("failure");
			    } 
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			request.setAttribute("status","Failed to Update");
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
}