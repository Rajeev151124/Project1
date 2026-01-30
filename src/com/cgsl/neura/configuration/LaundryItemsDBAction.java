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

import com.cgsl.neura.bean.MasterLaundryItemTbl;
import com.cgsl.neura.bean.MasterLaundrySetTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class LaundryItemsDBAction extends DispatchAction {
	
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(LaundryItemsDBAction.class);
	LaundryItemsDAO dao						=new LaundryItemsDAO();
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		MasterLaundryItemTbl bean			=  	(MasterLaundryItemTbl) form;
	    String setId = request.getParameter("setId");
	    
	    MasterLaundrySetTbl masterset = new MasterLaundrySetTbl();
	    masterset.setSetId(Long.parseLong(setId));
	    bean.setMasterLaundrySetTbl(masterset);
		TokenProcessor tp			=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status"," Item Created Successfully ");
					}else {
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

	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterLaundryItemTbl> list		=	new ArrayList<MasterLaundryItemTbl>();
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
			
			for(MasterLaundryItemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getItemId()!=null){
					row.add(new JsonPrimitive(l.getItemId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getItemDesc()!=null && !l.getItemDesc().equals("")){
					row.add(new JsonPrimitive(l.getItemDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getQuantity()!=null){
					row.add(new JsonPrimitive(l.getQuantity()));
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
	
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		String itemId						=	 request.getParameter("itemId");
		if(itemId != null && itemId != "") {
			ArrayList<MasterLaundryItemTbl> list	=	dao.display(Long.parseLong(itemId));
			Iterator<MasterLaundryItemTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterLaundryItemTbl vo			=	(MasterLaundryItemTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterLaundryItemTbl bean			=  	(MasterLaundryItemTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterLaundryItemTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				boolean saveFlag			=	util.update(bean);
				if(saveFlag) {
					request.setAttribute("status","Material Updated Successfully With  Code: "+bean.getItemDesc());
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
	

	

}
