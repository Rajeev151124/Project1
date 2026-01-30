package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterSterilizationTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class SterilizationDBAction extends DispatchAction{
	SterilizationDAO dao     				=   new SterilizationDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(SterilizationDBAction.class);
	
	/**
	 * Save sterilization.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSterilizationTbl bean			=  	(MasterSterilizationTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterSterilizationTbl> list	=  	dao.checkAvailable(bean);
			
			if(list.size() == 0) {
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
					
					
	        request.setAttribute("status","Sterilization Created Successfully With Sterilization Code: "+bean.getSterlCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Sterilization Group Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	/**
	 * Search Sterilization.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSterilizationTbl> list		=	new ArrayList<MasterSterilizationTbl>();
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
			
			for(MasterSterilizationTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getSterlId()!=null){
					row.add(new JsonPrimitive(l.getSterlId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSterlCode()!=null && !l.getSterlCode().equals("")){
					row.add(new JsonPrimitive(l.getSterlCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSterlDesc()!=null && !l.getSterlDesc().equals("")){
					row.add(new JsonPrimitive(l.getSterlDesc()));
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
	 * Update the Sterilization.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSterilizationTbl bean			=  	(MasterSterilizationTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterSterilizationTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				boolean saveFlag			=	util.update(bean);
				if(saveFlag) {
					
					
					request.setAttribute("status","Sterilization Updated Successfully With Sterilization Code: "+bean.getSterlCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Sterilization Group Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("resubmit");
		}
	}

	/**
	 * Display Sterilization.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String sterilizationId						=	 request.getParameter("sterilizationId");
		if(sterilizationId != null && sterilizationId != "") {
			ArrayList<MasterSterilizationTbl> list	=	dao.display(Integer.parseInt(sterilizationId));
			Iterator<MasterSterilizationTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterSterilizationTbl vo			=	(MasterSterilizationTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
}
