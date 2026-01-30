package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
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
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterConditionTypesTbl;
import com.cgsl.neura.bean.MasterPricingTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class ConditionTypesDBAction extends DispatchAction {
	ConditionTypesDAO dao     				=   new ConditionTypesDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(ConditionTypesDBAction.class);

	/**
	 * To Save Condition Types.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveConditionTypes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterConditionTypesTbl bean		=  	(MasterConditionTypesTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterPricingTypeTbl mpt 			=	new MasterPricingTypeTbl();
			if(request.getParameter("pricingTypeId") != null && request.getParameter("pricingTypeId") != "") {
				mpt.setPricingTypeId(Integer.parseInt(request.getParameter("pricingTypeId")));
				bean.setMasterPricingTypeTbl(mpt);
			}
			ArrayList<MasterConditionTypesTbl> list	=  	dao.checkAvailableConditionTypes(bean);
			if(list.size() == 0) {
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Condition Types Created Successfully with Id : "+bean.getConditionTypesId());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Condition Types Id/Description Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("failure");
	}
	
	/**
	 * To Search Condition Types.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchConditionTypes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterConditionTypesTbl> list	=	new ArrayList<MasterConditionTypesTbl>();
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
			
			for(MasterConditionTypesTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getConditionTypesId()));
				row.add(new JsonPrimitive(c.getConditionTypesName()));
				if(c.getMasterPricingTypeTbl()!=null){
					row.add(new JsonPrimitive(c.getMasterPricingTypeTbl().getPricingTypeDesc()));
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
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayConditionTypes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String conditionTypesId				=	 request.getParameter("conditionTypesId");
		if(conditionTypesId != null && conditionTypesId != ""){
			ArrayList<MasterConditionTypesTbl> list	=	dao.displayConditionTypes(Integer.parseInt(conditionTypesId));
			Iterator<MasterConditionTypesTbl> it	=	list.iterator();
			while(it.hasNext()) {
				MasterConditionTypesTbl vo	=	(MasterConditionTypesTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * To Update the Condition Types.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateConditionTypes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterConditionTypesTbl bean		=	(MasterConditionTypesTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterPricingTypeTbl mpt 			=	new MasterPricingTypeTbl();
			if(request.getParameter("pricingTypeId") != null && request.getParameter("pricingTypeId") != "") {
				mpt.setPricingTypeId(Integer.parseInt(request.getParameter("pricingTypeId")));
				bean.setMasterPricingTypeTbl(mpt);
			}
			ArrayList<MasterConditionTypesTbl> list	=  	dao.checkAvailableConditionTypes(bean);
			ArrayList oldList					=	new ArrayList();
			HttpSession	session					=	request.getSession(false);
			ArrayList newList					=	new ArrayList();
			Integer documentId					=	bean.getConditionTypesId();	
			if(list.size() == 0) {
				Object[] obj					=	dao.getConditionTypesDetailsAudit(documentId);
			    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterConditionTypesTbl.class);
			    oldList 						= 	util.getValuesByTableName("MasterConditionTypesTbl",obj,hibernateMetadata);		
			    boolean isUpdate       			= 	util.update(bean);
			    if(isUpdate) {
			    	Object[] obj1				=	dao.getConditionTypesDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("MasterConditionTypesTbl",obj1,hibernateMetadata);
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
						util.updateAudit(audit,updateList,request,"master_condition_types_tbl");
					}
					request.setAttribute("status","Condition Types Updated succesfully with Id : "+bean.getConditionTypesId());	
			    }
			} else {
		    	request.setAttribute("status","Condition Types Description Already Exist");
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
	 * To Reset the Condition Types Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	
}