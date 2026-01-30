package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterPatientSchemeTbl;
import com.cgsl.neura.bean.MasterSchemeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class PatientSchemeDBAction extends DispatchAction {
	PatientSchemeDAO dao     				=    new PatientSchemeDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(PatientSchemeDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPatientSchemeTbl bean			=  	(MasterPatientSchemeTbl) form;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		PatientDetailsTbl patDet			=	null;
		MasterSchemeTbl	mst					=	null;
		try{
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("patientSchemeId") != null && !request.getParameter("patientSchemeId").equals("")) {
					bean.setPatientSchemeId(Integer.parseInt(request.getParameter("patientSchemeId")));
				}
				if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
					patDet	=	new PatientDetailsTbl();
					patDet.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(patDet);
				}
				if(request.getParameter("SchemeId") != null && !request.getParameter("SchemeId").equals("")) {
					mst				=	new MasterSchemeTbl();
					mst.setSchemeId(Integer.parseInt(request.getParameter("SchemeId")));
					bean.setMasterSchemeTbl(mst);
				}
				if(request.getParameter("cardNumber") != null && !request.getParameter("cardNumber").equals("")) {
					bean.setCardNo(Integer.parseInt(request.getParameter("cardNumber")));
				}
				if(request.getParameter("fromDate") != null && request.getParameter("fromDate") != "") {
					bean.setValidityFrom(formatter.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && request.getParameter("toDate") != "") {
					bean.setValidityTo(formatter.parse(request.getParameter("toDate")));
				}
				ArrayList<MasterPatientSchemeTbl> list	=  	dao.checkAvailable(bean);
				if(list.size() == 0) {
					boolean saveFlag			=	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","Patient Scheme Created Successfully With Id: "+bean.getPatientSchemeId());
						return mapping.findForward("success");
					}
				} else {
					request.setAttribute("status","Patient Scheme Already Exist");
				}
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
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
		
		Collection<MasterPatientSchemeTbl> list			=	new ArrayList<MasterPatientSchemeTbl>();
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
			
			for(MasterPatientSchemeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPatientSchemeId()));
				if(l.getPatientDetailsTbl()!= null) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getFirstName()!=null){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterSchemeTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterSchemeTbl().getSchemeDesc()));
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
	 * Display scheme.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterPatientSchemeTbl bean		 =	 new MasterPatientSchemeTbl();
			String patientSchemeId			 =	 request.getParameter("patientSchemeId");
			if(patientSchemeId != null && !patientSchemeId.equals("")) {
				bean	=	(MasterPatientSchemeTbl)util.getObject("MasterPatientSchemeTbl", "patientSchemeId", patientSchemeId, 0, 0);
			}
			request.setAttribute("formBean", bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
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
		
		MasterPatientSchemeTbl bean			=  	(MasterPatientSchemeTbl) form;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("patientSchemeId") != null && !request.getParameter("patientSchemeId").equals("")) {
					bean.setPatientSchemeId(Integer.parseInt(request.getParameter("patientSchemeId")));
				}
				if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
					PatientDetailsTbl patDet	=	new PatientDetailsTbl();
					patDet.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(patDet);
				}
				if(request.getParameter("SchemeId") != null && !request.getParameter("SchemeId").equals("")) {
					MasterSchemeTbl	mst				=	new MasterSchemeTbl();
					mst.setSchemeId(Integer.parseInt(request.getParameter("SchemeId")));
					bean.setMasterSchemeTbl(mst);
				}
				if(request.getParameter("cardNumber") != null && !request.getParameter("cardNumber").equals("")) {
					bean.setCardNo(Integer.parseInt(request.getParameter("cardNumber")));
				}
				if(request.getParameter("fromDate") != null && request.getParameter("fromDate") != "") {
					bean.setValidityFrom(formatter.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && request.getParameter("toDate") != "") {
					bean.setValidityTo(formatter.parse(request.getParameter("toDate")));
				}
				ArrayList<MasterPatientSchemeTbl> list	=  	dao.checkAvailableUpdate(bean);
				if(list.size() == 0) {
					boolean updateFlag			=	util.update(bean);
					if(updateFlag) {
						request.setAttribute("status","Patient Scheme Updated Successfully With Id: "+bean.getPatientSchemeId());
						return mapping.findForward("success");
					}
				} else {
					request.setAttribute("status","Patient Scheme Already Exist");
				}
				return mapping.findForward("failure");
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
