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

import com.cgsl.neura.bean.MasterIndicatorsTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class IndicatorsDBAction extends DispatchAction{

	IndicatorsDAO dao     				=   new IndicatorsDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(IndicatorsDBAction.class);
	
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
		
		MasterIndicatorsTbl bean			=  	(MasterIndicatorsTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterIndicatorsTbl> list	=  	dao.checkAvailable(bean);
			bean.setIndicatorCode(bean.getIndicatorCode().toUpperCase());
			bean.setIndicatorDesc(bean.getIndicatorDesc().toUpperCase());
			if(list.size() == 0) {
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
	        request.setAttribute("status","Indicators Created Successfully With Indicators Code: "+bean.getIndicatorCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Indicators Group Already Exist");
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
		
		Collection<MasterIndicatorsTbl> list		=	new ArrayList<MasterIndicatorsTbl>();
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
			
			for(MasterIndicatorsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getIndicatorId()!=null){
					row.add(new JsonPrimitive(l.getIndicatorId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIndicatorCode()!=null && !l.getIndicatorCode().equals("")){
					row.add(new JsonPrimitive(l.getIndicatorCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIndicatorDesc()!=null && !l.getIndicatorDesc().equals("")){
					row.add(new JsonPrimitive(l.getIndicatorDesc().toUpperCase()));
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
		
		MasterIndicatorsTbl bean			=  	(MasterIndicatorsTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		bean.setIndicatorCode(bean.getIndicatorCode().toUpperCase());
		bean.setIndicatorDesc(bean.getIndicatorDesc().toUpperCase());
		if(tp.isTokenValid(request,true)) {
			
			ArrayList<MasterIndicatorsTbl> list	=  	dao.checkAvailable(bean);
			
			if(list.size() == 0) {
				boolean saveFlag			=	util.update(bean);
				
				if(saveFlag) {
					
					request.setAttribute("status","Indicators Updated Successfully With Indicators Code: "+bean.getIndicatorCode());
					return mapping.findForward("success");
				}
			} else {
				
				request.setAttribute("status","Indicators Group Already Exist:"+bean.getIndicatorCode());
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
		
		String indicatorsId						=	 request.getParameter("indicatorId");
		
		if(indicatorsId != null && indicatorsId != "") {
			ArrayList<MasterIndicatorsTbl> list	=	dao.display(Integer.parseInt(indicatorsId));
			Iterator<MasterIndicatorsTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterIndicatorsTbl vo			=	(MasterIndicatorsTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
}
