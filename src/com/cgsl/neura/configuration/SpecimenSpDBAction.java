
package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterSpecimenSpTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
	
@SuppressWarnings({"unchecked"})
public class SpecimenSpDBAction extends DispatchAction {	
	org.apache.log4j.Logger log				=	Logger.getLogger(SpecimenSpDBAction.class);
	SpecimenSpDAO dao     					=   new SpecimenSpDAO();
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf	                =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	 /** 
	  * Save Rate.
	  * @param mapping
	  * @param form
	  * @param request
	  * @param response
	  * @return
	  * @throws Exception bean.setUpdatedBy(null);
	  **/

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			MasterSpecimenSpTbl bean			=  	(MasterSpecimenSpTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) { 
				bean.setSpecimenSpId(null);
				boolean flag	=  	dao.checkAvailable(bean);
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				bean.setGeneratedBy(genBy);
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDatetime(null);	
				if(flag) {
					bean.setSpecimenSpCode(bean.getSpecimenSpCode().toUpperCase());
					bean.setSpecimenSpDesc(bean.getSpecimenSpDesc().toUpperCase());
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status","SpecimenSp Created Successfully With SpecimenSpCode: "+bean.getSpecimenSpCode());
					}else{
						request.setAttribute("status","SpecimenSp Failed TO Create");
					}
				} else {

					request.setAttribute("status","SpecimenSp Group Already Exist");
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
	

	/* * Search Rate.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	*/
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSpecimenSpTbl> list		=	new ArrayList<MasterSpecimenSpTbl>();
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
			
			for(MasterSpecimenSpTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getSpecimenSpId()));
				if(l.getSpecimenSpCode()!=null){
					row.add(new JsonPrimitive(l.getSpecimenSpCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSpecimenSpDesc()!=null){
					row.add(new JsonPrimitive(l.getSpecimenSpDesc().toUpperCase()));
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
				if(l.getUpdatedDatetime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDatetime())));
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}


	/* * Display Container Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception*/
	
		public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			MasterSpecimenSpTbl bean	=  null;
			if(request.getParameter("specimenSpId")	 != null && !request.getParameter("specimenSpId").equals("")) {
			bean	=	(MasterSpecimenSpTbl) util.getObject("MasterSpecimenSpTbl","specimenSpId", "", Integer.parseInt(request.getParameter("specimenSpId")), 0);
			}
			request.setAttribute("specimenSpBean", bean);
			request.setAttribute("buttonText","update");
			return mapping.findForward("display");
		}			
		
	
	/* * Update the Rate.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception*/
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterSpecimenSpTbl bean			=  	(MasterSpecimenSpTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("specimenSpId") != null && !request.getParameter("specimenSpId").equals("")) {
					bean.setSpecimenSpId(Long.parseLong(request.getParameter("specimenSpId")));
				}
				boolean flag	=  	dao.checkAvailable(bean);
				if(flag) {			
					HttpSession userSession					=	request.getSession(false);
					UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDatetime(resultdate);
					
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					bean.setSpecimenSpCode(bean.getSpecimenSpCode().toUpperCase());
					bean.setSpecimenSpDesc(bean.getSpecimenSpDesc().toUpperCase());
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Specimen SP Updated Successfully With specimenSpCode: "+bean.getSpecimenSpCode());
					}else{
						request.setAttribute("status","Specimen Sp Failed TO Update");
					}
				} else {
					request.setAttribute("status","Specimen Sp Group Already Exist");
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


	/* * To Reset the rate.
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
