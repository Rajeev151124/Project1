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

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterStatustypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * @author Govindaraju v
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class StatusTypesDBAction extends DispatchAction {
	StatusTypesDAO  statusdao=new StatusTypesDAO();
	Utility util= Utility.getInstance();
	SimpleDateFormat sdf	                =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterStatustypeTbl bean			=  	(MasterStatustypeTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) { 
				bean.setStatusId(null);
				boolean flag	=  	statusdao.getSaveStatusType(bean);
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
					bean.setStatusCode(bean.getStatusCode().toUpperCase());
					bean.setStatusDesc(bean.getStatusDesc().toUpperCase());
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Statustype Created Successfully With StatusCode: "+bean.getStatusCode());
					}else{
						request.setAttribute("status","Statustype Failed TO Create");
					}
				} else {

					request.setAttribute("status","Statustype Group Already Exist");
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
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("FormBean",null);
		request.setAttribute("FormBean",null);
		return mapping.findForward("success");
	}

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterStatustypeTbl statustypebean=(MasterStatustypeTbl)form;
		String statusTypesid=request.getParameter("statusId");	
		ArrayList arrayList =util.tableDetails("MasterStatustypeTbl", "statusId",statusTypesid );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			statustypebean				=	(MasterStatustypeTbl)it.next();
		}
		request.setAttribute("FormBean", statustypebean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("statustype"); 
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterStatustypeTbl bean			=  	(MasterStatustypeTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("statusId") != null && !request.getParameter("statusId").equals("")) {
					bean.setStatusId(Integer.parseInt(request.getParameter("statusId")));
				}
				boolean flag	=  	statusdao.getSaveStatusType(bean);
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
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Statustype Updated Successfully With StatusCode: "+bean.getStatusCode());
					}else{
						request.setAttribute("status","Statustype Failed TO Update");
					}
				} else {
					request.setAttribute("status","Statustype Group Already Exist");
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

 public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
	Collection<MasterStatustypeTbl> list		=	new ArrayList<MasterStatustypeTbl>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	statusdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
		
		for(MasterStatustypeTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			row.add(new JsonPrimitive(l.getStatusId()));
			if(l.getStatusCode()!=null){
				row.add(new JsonPrimitive(l.getStatusCode()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getStatusDesc()!=null){
				row.add(new JsonPrimitive(l.getStatusDesc()));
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

 }