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
import com.cgsl.neura.bean.MasterPatientSourceTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class PatientSourceDBAction extends DispatchAction {	
	PatientSourceDAO dao     				=   new PatientSourceDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PatientSourceDBAction.class);
	SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
	
	/**
	 * Save patient Source.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPatientSourceTbl bean	=  	(MasterPatientSourceTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterPatientSourceTbl> list	=  	dao.checkAvailable(bean);
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setGeneratedDate(resultdate);
			bean.setUpdatedBy(null);
			bean.setUpdatedDate(null);	
			if(list.size() == 0) {
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Patient Source Created Successfully With Code: "+bean.getPatientSourceCode().toUpperCase());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Patient Source Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search Patient Source.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterPatientSourceTbl> list			=	new ArrayList<MasterPatientSourceTbl>();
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
			
			for(MasterPatientSourceTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPatientSourceId()));
				row.add(new JsonPrimitive(l.getPatientSourceCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getPatientSourceDesc().toUpperCase()));
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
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
	 * Display Patient Source.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String patientSourceId					=	 request.getParameter("patientSourceId");
		if(patientSourceId != null && patientSourceId != "") {
			ArrayList<MasterPatientSourceTbl> list	=	dao.display(Integer.parseInt(patientSourceId));
			Iterator<MasterPatientSourceTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterPatientSourceTbl vo			=	(MasterPatientSourceTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Patient Source.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterPatientSourceTbl patientSourceBean			=	(MasterPatientSourceTbl)form;
		TokenProcessor tp									=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList								=	new ArrayList();
			ArrayList newList								=	new ArrayList();
			String patientSourceId                     		=   request.getParameter("patientSourceId");
			String patientSourceDescription               	=   request.getParameter("patientSourceDesc");
			String patientSourceDescriptionFromTable		= "";
			MasterPatientSourceTbl masterPatientSourceTbl =(MasterPatientSourceTbl)util.getObject("MasterPatientSourceTbl", "patientSourceId", patientSourceId, 0, 0l);
			if(masterPatientSourceTbl!=null) {    //sohaib
				patientSourceBean.setGeneratedBy(masterPatientSourceTbl.getGeneratedBy());
				patientSourceBean.setGeneratedDate(masterPatientSourceTbl.getGeneratedDate());
			
				
			}
			patientSourceBean.setPatientSourceId(Integer.parseInt(patientSourceId));
			// Added by Anil Kumar to restrict duplicates
			MasterPatientSourceTbl patientSourceDesc =(MasterPatientSourceTbl)util.getObjectIgnoreCase("MasterPatientSourceTbl", "patientSourceDesc", patientSourceDescription, 0, 0l);
			if(patientSourceDesc!=null) {
				patientSourceDescriptionFromTable= patientSourceDesc.getPatientSourceDesc();
			}
			if(!patientSourceDescriptionFromTable.equalsIgnoreCase(patientSourceDescription)) {
			String document_ID                      =   patientSourceBean.getPatientSourceCode();  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterPatientSourceTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterPatientSourceTbl",bean,hibernateMetadata);	
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			patientSourceBean.setUpdatedBy(genBy);
			patientSourceBean.setUpdatedDate(resultdate);
			boolean isUpdate 						=	util.update(patientSourceBean);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterPatientSourceTbl",bean1,hibernateMetadata);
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
						//UserProfilesTbl user=null;
						audit.setUserProfilesTbl(user);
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
					util.updateAudit(audit,updateList,request,"master_patient_source_tbl");
					
				}
				
				request.setAttribute("status","Patient Source Updated successfully with ID : "+ patientSourceBean.getPatientSourceCode().toUpperCase());
			}
		}else {
			request.setAttribute("status","Patient Source Description Already Exist With :" + patientSourceDescription);
		 }
		}else{ 
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the Patient Source.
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