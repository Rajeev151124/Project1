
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

import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.TemplateEditorTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class TemplateEditorDBAction extends DispatchAction {	
	org.apache.log4j.Logger log				=	Logger.getLogger(TemplateEditorDBAction.class);
	TemplateEditorDAO dao     					=   new TemplateEditorDAO();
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
			boolean flag = false;
			TemplateEditorTbl bean			=  	(TemplateEditorTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) { 
				bean.setTempedId(null);
				MsMatServiceHeaderSpTbl mmsh= null;
				if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
					mmsh = new MsMatServiceHeaderSpTbl();
					mmsh.setMaterialServiceSpId(request.getParameter("serviceId"));
					bean.setMsMatServiceHeaderSpTbl(mmsh);
				}	
				
				MasterMaterialGroupSpTbl mmg= null;
				if(request.getParameter("matGrpId")!=null && !request.getParameter("matGrpId").equals("")){
					mmg = new MasterMaterialGroupSpTbl();
					mmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrpId")));
					bean.setMasterMaterialGroupSpTbl(mmg);
				}
				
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
					if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
						bean.setEditorData(request.getParameter("editorData"));
					}
					
					flag	=  	dao.checkAvailable(request.getParameter("serviceId"));
					
					if(flag) {
						boolean saveFlag			=	util.save(bean);
						
						if(saveFlag) {
							request.setAttribute("status","Template Data Successfully Saved For Service: "+request.getParameter("serviceName"));
						}else{
							request.setAttribute("status","Saving Failed");
						}
					} else {
	
						request.setAttribute("status","Template Already Exist For This Service: "+request.getParameter("serviceName"));
					}
					return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			//e.printStackTrace();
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
		
		Collection<TemplateEditorTbl> list		=	new ArrayList<TemplateEditorTbl>();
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
			
			for(TemplateEditorTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getTempedId()));
				if(l.getServiceName()!=null){
					row.add(new JsonPrimitive(l.getServiceName().toUpperCase()));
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
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedTime())));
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
	
	//Gopi
	public ActionForward searchCardio(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<TemplateEditorTbl> list		=	new ArrayList<TemplateEditorTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCardio(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(TemplateEditorTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getTempedId()));
				if(l.getServiceName()!=null){
					row.add(new JsonPrimitive(l.getServiceName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getUpdatedDatetime()!=null){
					row.add(new JsonPrimitive(sdft.format(l.getUpdatedDatetime())));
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
    
	
	public ActionForward searchNuclearMed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<TemplateEditorTbl> list		=	new ArrayList<TemplateEditorTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchNucMed(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(TemplateEditorTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getTempedId()));
				if(l.getServiceName()!=null){
					row.add(new JsonPrimitive(l.getServiceName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdft.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDatetime()!=null){
					row.add(new JsonPrimitive(sdft.format(l.getUpdatedDatetime())));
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

	/* * Display radiology service.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception*/
	
		public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			TemplateEditorTbl bean	=  null;
			if(request.getParameter("tempedId")	 != null && !request.getParameter("tempedId").equals("")) {
			bean	=	(TemplateEditorTbl) util.getObject("TemplateEditorTbl","tempedId", "", Integer.parseInt(request.getParameter("tempedId")), 0);
			}
			request.setAttribute("tempBean", bean);
			request.setAttribute("buttonText","update");
			return mapping.findForward("display");
		}			
		
		/* * Display NM service.
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return
		 * @throws Exception*/
		
			public ActionForward displayNM(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
				TemplateEditorTbl bean	=  null;
				if(request.getParameter("tempedId")	 != null && !request.getParameter("tempedId").equals("")) {
				bean	=	(TemplateEditorTbl) util.getObject("TemplateEditorTbl","tempedId", "", Integer.parseInt(request.getParameter("tempedId")), 0);
				}
				request.setAttribute("tempBean", bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("displayNM");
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
			TemplateEditorTbl bean			=  	(TemplateEditorTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MsMatServiceHeaderSpTbl mmsh= null;
				if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")) {
					mmsh = new MsMatServiceHeaderSpTbl();
					mmsh.setMaterialServiceSpId(request.getParameter("serviceId"));
					bean.setMsMatServiceHeaderSpTbl(mmsh);
				}
				 
				MasterMaterialGroupSpTbl mmg= null;
				if(request.getParameter("matGrpId")!=null && !request.getParameter("matGrpId").equals("")){
					mmg = new MasterMaterialGroupSpTbl();
					mmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrpId")));
					bean.setMasterMaterialGroupSpTbl(mmg);
				}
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
					if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
						bean.setEditorData(request.getParameter("editorData"));
					}
					
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Template editor updated successfully for Service:"+bean.getServiceName());
					}else{
						request.setAttribute("status","Failed to update");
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
	
}
