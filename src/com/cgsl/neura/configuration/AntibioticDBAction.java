package com.cgsl.neura.configuration;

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

import com.cgsl.neura.bean.MasterAntibioticsTbl;
import com.cgsl.neura.bean.MasterOrganismTbl;
import com.cgsl.neura.bean.OrgmsAntibioticsCnfgTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class AntibioticDBAction extends DispatchAction{
	AntibioticDAO dao					    =	new AntibioticDAO();	
	Utility util 							= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	org.apache.log4j.Logger log	            =	Logger.getLogger(AntibioticDBAction.class);

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterAntibioticsTbl bean	=	(MasterAntibioticsTbl)form;
				bean.setAntibioticsId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				boolean flag 			    = 	dao.checkAvailability(bean);
				if(flag) {
					bean.setAntibioticsCode(bean.getAntibioticsCode().toUpperCase());
					bean.setAntibioticsDesc(bean.getAntibioticsDesc().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Antibiotics created successfully with Code : "+bean.getAntibioticsCode());
					}else{
						request.setAttribute("status","Failed To Create Antibiotics");
					}
				 }else{
					request.setAttribute("status","Antibiotics Code/Description Already Exist");
				 }	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		return mapping.findForward("success");
	}
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterAntibioticsTbl> list	 =	new ArrayList<MasterAntibioticsTbl>();
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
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
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterAntibioticsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				row.add(new JsonPrimitive(l.getAntibioticsId()));
				if(l.getAntibioticsCode()!=null){
					row.add(new JsonPrimitive(l.getAntibioticsCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAntibioticsDesc()!=null){
					row.add(new JsonPrimitive(l.getAntibioticsDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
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
				if(l.getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterAntibioticsTbl bean	=  null;
		if(request.getParameter("antibioticsId")	 != null && !request.getParameter("antibioticsId").equals("")) {
			 bean	=	(MasterAntibioticsTbl) util.getObject("MasterAntibioticsTbl","antibioticsId", "",0, Long.parseLong(request.getParameter("antibioticsId")));
		}
		request.setAttribute("buttonText","update");
		request.setAttribute("antiBean", bean);
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterAntibioticsTbl bean			   =  	(MasterAntibioticsTbl) form;
			 TokenProcessor tp				       =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("antibioticsId") != null && !request.getParameter("antibioticsId").equals("")) {
					bean.setAntibioticsId(Long.parseLong(request.getParameter("antibioticsId")));
				}
				boolean flag	=  	dao.checkAvailability(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					bean.setAntibioticsCode(bean.getAntibioticsCode().toUpperCase());
					bean.setAntibioticsDesc(bean.getAntibioticsDesc().toUpperCase());
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Antibiotics Updated Successfully With Code: "+bean.getAntibioticsCode());
					}else{
						request.setAttribute("status","Antibiotics Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Antibiotics Already Exist");
				} 
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			     }
		}catch(Exception e){
              util.printStackTraceMessage(e);
              log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward saveOrgToAntiAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				OrgmsAntibioticsCnfgTbl bean 	    = 	(OrgmsAntibioticsCnfgTbl) form;
				MasterAntibioticsTbl anti 			=	new MasterAntibioticsTbl();
				MasterOrganismTbl org 			    = 	new MasterOrganismTbl();
				if(request.getParameter("organismId") != null && !request.getParameter("organismId").equals("")) {
					org.setOrganismId(Long.parseLong(request.getParameter("organismId")));
					bean.setMasterOrganismTbl(org);
				}
				boolean flag 								= 	dao.checkAssignRecordAvailability(bean);
				if(!flag){
					String values[] 				=	request.getParameterValues("antibioticsId");
					if(values!=null && !values.equals("")){
					   if(values.length > 0) {
					   	  for(int i=0;i<values.length;i++) {
					   		 anti.setAntibioticsId(Long.parseLong(values[i]));
					   		 bean.setMasterAntibioticsTbl(anti);
							 util.save(bean);
						  } 
						  request.setAttribute("status","Organism Assigned to Antibiotics Sucessfully");	
						  request.setAttribute("formBean",bean);
					    }  
					}
			   }else{
				      request.setAttribute("status","Organism Already Assigned To Antibiotics");	
					  request.setAttribute("formBean",bean);
			   }
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Failed to assign Divisions");	
		}
	    return mapping.findForward("success");
	}
	/**
	 * To Search Organism to Antibiotics Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchOrgToAntiAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			OrgmsAntibioticsCnfgTbl bean  = 	(OrgmsAntibioticsCnfgTbl) form;
			MasterOrganismTbl org 			= 	new MasterOrganismTbl();
			if(request.getParameter("organismId") != null && request.getParameter("organismId") != "") {
				org.setOrganismId(Long.parseLong(request.getParameter("organismId")));
				bean.setMasterOrganismTbl(org);
			}
			String listOfAntibiotics 			=	dao.searchOrgToAntiAssign(bean);
			if(!listOfAntibiotics.equals("")) {
				request.setAttribute("listOfDivisions",listOfAntibiotics);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Antibiotics are not Assigned for this Organism");	
			}
			request.setAttribute("formBean",bean);
			request.setAttribute("search","Y");
		} catch (Exception e) {
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	/**
	 * To Update Organism to Antibiotics Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateOrgToAntiAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				OrgmsAntibioticsCnfgTbl bean	=	(OrgmsAntibioticsCnfgTbl) form;
				MasterOrganismTbl org 			= 	new MasterOrganismTbl();
				MasterAntibioticsTbl anti 			=	new MasterAntibioticsTbl();
				if(request.getParameter("organismId") != null && request.getParameter("organismId") != "") {
					org.setOrganismId(Long.parseLong(request.getParameter("organismId")));
					bean.setMasterOrganismTbl(org);
				}
				String values[] 				= 	request.getParameterValues("antibioticsId");
				dao.deleteOrgToAntiAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							anti.setAntibioticsId(Long.parseLong(values[i]));
							bean.setMasterAntibioticsTbl(anti);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Antibiotic to Organism");
				request.setAttribute("formBean",bean);	
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Antibiotics");
		}
		return mapping.findForward("success");
	}


}
