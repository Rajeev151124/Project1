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

import com.cgsl.neura.bean.MasterLaundrySetTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class LaundrySetDBAction extends DispatchAction{

	LaundrySetDAO dao     						=   new LaundrySetDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(LaundrySetDBAction.class);
	
	/**
	 * Save set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		 MasterLaundrySetTbl bean			=  	( MasterLaundrySetTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				ArrayList< MasterLaundrySetTbl> list	=  	dao.checkAvailable(bean);
				if(list.size() == 0) {
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Set Material Created Successfully With  Code: "+bean.getSetCode());
					}
				} else {
					request.setAttribute("status","Material Group Already Exist");
				}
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




public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	MasterLaundrySetTbl bean			=  	(MasterLaundrySetTbl) form;
	TokenProcessor tp			=	TokenProcessor.getInstance();
	if(tp.isTokenValid(request,true)) {
		ArrayList<MasterLaundrySetTbl> list	=  	dao.checkAvailable(bean);
		if(list.size() == 0) {
			boolean saveFlag			=	util.update(bean);
			if(saveFlag) {
				request.setAttribute("status","Material Updated Successfully With  Code: "+bean.getSetCode());
				return mapping.findForward("success");
			}
		} else {
			request.setAttribute("status","Material Group Already Exist");
		}
		return mapping.findForward("failure");
	}else{
		request.setAttribute("status","resubmit");
		return mapping.findForward("resubmit");
	}
}


public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	String setId						=	 request.getParameter("setId");
	if(setId != null && setId != "") {
		ArrayList<MasterLaundrySetTbl> list	=	dao.display(Long.parseLong(setId));
		Iterator<MasterLaundrySetTbl> it		=	list.iterator();
		while(it.hasNext()) {
			MasterLaundrySetTbl vo			=	(MasterLaundrySetTbl) it.next();
			request.setAttribute("formBean", vo);
			request.setAttribute("buttonText","update");
		}
	}
	return mapping.findForward("display");
}


public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	return mapping.findForward("success");
}


public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	Collection<MasterLaundrySetTbl> list		=	new ArrayList<MasterLaundrySetTbl>();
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
		
		for(MasterLaundrySetTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			if(l.getSetId()!=null){
				row.add(new JsonPrimitive(l.getSetId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getSetCode()!=null && !l.getSetCode().equals("")){
				row.add(new JsonPrimitive(l.getSetCode().toUpperCase()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getSetDesc()!=null && !l.getSetDesc().equals("")){
				row.add(new JsonPrimitive(l.getSetDesc().toUpperCase()));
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

}
