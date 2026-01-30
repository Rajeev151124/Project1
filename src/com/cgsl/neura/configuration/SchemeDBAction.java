package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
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
import com.cgsl.neura.bean.MasterApplicabilityTbl;
import com.cgsl.neura.bean.MasterCardTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterSchemeDetailsTbl;
import com.cgsl.neura.bean.MasterSchemeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class SchemeDBAction extends DispatchAction {	
	
	SchemeDAO dao     						=    new SchemeDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(SchemeDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * Save scheme.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeTbl bean				=  	(MasterSchemeTbl) form;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterSchemeTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Scheme Created Successfully With Code: "+bean.getSchemeCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Scheme Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search scheme.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSchemeTbl> list				=	new ArrayList<MasterSchemeTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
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
			
			for(MasterSchemeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getSchemeId()));
				row.add(new JsonPrimitive(l.getSchemeCode()));
				row.add(new JsonPrimitive(l.getSchemeDesc()));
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
			e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	/**
	 * Display scheme.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String schemeId									=	 request.getParameter("schemeId");
		if(schemeId != null && schemeId != "") {
			ArrayList<MasterSchemeTbl> list				=	dao.display(Integer.parseInt(schemeId));
			Iterator<MasterSchemeTbl> it				=	list.iterator();
			while(it.hasNext()) {
				MasterSchemeTbl vo						=	(MasterSchemeTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the scheme.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterSchemeTbl schemeBean					=	(MasterSchemeTbl)form;
		TokenProcessor tp							=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String schemeId           				=   request.getParameter("schemeId");
			schemeBean.setSchemeId(Integer.parseInt(schemeId));
			String document_ID                      =   schemeBean.getSchemeCode();  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterSchemeTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterSchemeTbl",bean,hibernateMetadata);	
			boolean isUpdate 						=	util.update(schemeBean);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterSchemeTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				AuditHeaderConfigTbl  audit 		=  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(document_ID);
						UserProfilesTbl user=null;
						HttpSession userSession							=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						audit.setGeneratedDate(resultdate);	
						if(oldtableList.get(0).equals(newtableList.get(0))) {						
							if(!oldtableList.get(k).equals(newtableList.get(k))) {							
								String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
								String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+document_ID+"#Update";	 
								updateList.add(detailDesc);
							}
						}else {						
							String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
							updateList.add(detailDesc);
						}
					}
				}					
				if(updateList.size()>0) {
					util.updateAudit(audit,updateList,request,"master_scheme_tbl");
				}
				request.setAttribute("status","Scheme Updated successfully with ID : "+ schemeBean.getSchemeCode());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the scheme.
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
	
//	MasterSchemeDetailsDBAction Starts Here
	
	public ActionForward saveSchemeRateTypeAssignment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeDetailsTbl bean		=  	(MasterSchemeDetailsTbl) form;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("schemeTblLength"));
				boolean saveFlag 					=	false;
				MasterSchemeTbl mst 			=	null;
				
				for(int i=1;i<=totRows;i++) {
					if(request.getParameter("schemeId") != null && request.getParameter("schemeId") != "") {
						mst 			=	new MasterSchemeTbl();
						mst.setSchemeId(Integer.parseInt(request.getParameter("schemeId")));
						bean.setMasterSchemeTbl(mst);
					}
					if(request.getParameter("applicabilityId") != null && request.getParameter("applicabilityId") != "") {
						MasterApplicabilityTbl	mat				=	new MasterApplicabilityTbl();
						mat.setApplicabilityId(Integer.parseInt(request.getParameter("applicabilityId")));
						bean.setMasterApplicabilityTbl(mat);
					}
					if(request.getParameter("cardId") != null && request.getParameter("cardId") != "") {
						MasterCardTbl mct	=	new MasterCardTbl();
						mct.setCardId(Integer.parseInt(request.getParameter("cardId")));
						bean.setMasterCardTbl(mct);
					}
					if(request.getParameter("rateTypeId"+i) != null && request.getParameter("rateTypeId"+i) != "") {
						MasterRateTypeTbl mrt			=	new MasterRateTypeTbl();
						mrt.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId"+i)));
						bean.setMasterRateTypeTbl(mrt);
					}
					if(request.getParameter("fromDate") != null && request.getParameter("fromDate") != "") {
						bean.setValidityFrom(formatter.parse(request.getParameter("fromDate")));
					}
					if(request.getParameter("toDate") != null && request.getParameter("toDate") != "") {
						bean.setValidityTo(formatter.parse(request.getParameter("toDate")));
					}
					
					ArrayList<MasterSchemeDetailsTbl> plist	=  	dao.checkAvailableSchemeDetails(bean);
					if(plist.size() == 0) {
						saveFlag						=	util.save(bean);
					}else{
						request.setAttribute("status","Scheme Details Already Exist");
					}
				}
				if(saveFlag) {
					request.setAttribute("status","Scheme Details Created Successfully");
				} else {
					request.setAttribute("status","Failed To Create Scheme Details");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchSchemeRateTypeAssignment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSchemeDetailsTbl> list			=	new ArrayList<MasterSchemeDetailsTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSchemeRateTypeAssignment(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterSchemeDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getSchemeDetailsId()));
				if(l.getMasterSchemeTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterSchemeTbl().getSchemeDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterApplicabilityTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterApplicabilityTbl().getApplicabilityDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterCardTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterCardTbl().getCardDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterRateTypeTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterRateTypeTbl().getRateTypeDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityFrom()!= null) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityTo()!= null) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityTo())));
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
	 * Display scheme details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displaySchemeRateTypeAssignment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterSchemeDetailsTbl bean		=	new MasterSchemeDetailsTbl();
			String schemeDetailsId									=	 request.getParameter("schemeDetailsId");
			if(schemeDetailsId != null && !schemeDetailsId.equals("")) {
				bean	=	(MasterSchemeDetailsTbl)util.getObject("MasterSchemeDetailsTbl", "schemeDetailsId", schemeDetailsId, 0, 0);
			}
			request.setAttribute("formBean", bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the scheme details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	
	public ActionForward updateSchemeRateTypeAssignment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeDetailsTbl bean		=  	(MasterSchemeDetailsTbl) form;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("schemeTblLength"));
				boolean updateFlag 					=	false;
				MasterSchemeTbl mst 			=	null;
				
				for(int i=1;i<=totRows;i++) {
					if(request.getParameter("schemeDetailsId") != null && request.getParameter("schemeDetailsId") != "") {
						bean.setSchemeDetailsId(Integer.parseInt(request.getParameter("schemeDetailsId")));
					}
					if(request.getParameter("schemeId") != null && request.getParameter("schemeId") != "") {
						mst 			=	new MasterSchemeTbl();
						mst.setSchemeId(Integer.parseInt(request.getParameter("schemeId")));
						bean.setMasterSchemeTbl(mst);
					}
					if(request.getParameter("applicabilityId") != null && request.getParameter("applicabilityId") != "") {
						MasterApplicabilityTbl	mat				=	new MasterApplicabilityTbl();
						mat.setApplicabilityId(Integer.parseInt(request.getParameter("applicabilityId")));
						bean.setMasterApplicabilityTbl(mat);
					}
					if(request.getParameter("cardId") != null && request.getParameter("cardId") != "") {
						MasterCardTbl mct	=	new MasterCardTbl();
						mct.setCardId(Integer.parseInt(request.getParameter("cardId")));
						bean.setMasterCardTbl(mct);
					}
					if(request.getParameter("rateTypeId"+i) != null && request.getParameter("rateTypeId"+i) != "") {
						MasterRateTypeTbl mrt			=	new MasterRateTypeTbl();
						mrt.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId"+i)));
						bean.setMasterRateTypeTbl(mrt);
					}
					if(request.getParameter("fromDate") != null && request.getParameter("fromDate") != "") {
						bean.setValidityFrom(formatter.parse(request.getParameter("fromDate")));
					}
					if(request.getParameter("toDate") != null && request.getParameter("toDate") != "") {
						bean.setValidityTo(formatter.parse(request.getParameter("toDate")));
					}
					updateFlag						=	util.update(bean);
				}
				if(updateFlag) {
					request.setAttribute("status","Scheme Details Updated Successfully");
				} else {
					request.setAttribute("status","Failed To Update Scheme Details");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}