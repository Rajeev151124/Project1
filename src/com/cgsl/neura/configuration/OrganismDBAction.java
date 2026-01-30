package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterOrganismTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class OrganismDBAction extends DispatchAction {
	OrganismDAO dao							=	new OrganismDAO();	
	Utility util 							= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	org.apache.log4j.Logger log	            =	Logger.getLogger(OrganismDBAction.class);
		
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterOrganismTbl bean	=	(MasterOrganismTbl)form;
				bean.setOrganismId(null);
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
					bean.setOrganismCode(bean.getOrganismCode().toUpperCase());
					bean.setOrganismDesc(bean.getOrganismDesc().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Organism created successfully with Code : "+bean.getOrganismCode());
					}else{
						request.setAttribute("status","Failed To Create Organism");
					}
				 }else{
					request.setAttribute("status","Organism Code/Description Already Exist");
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
		
		Collection<MasterOrganismTbl> list	 =	new ArrayList<MasterOrganismTbl>();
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
			
			for(MasterOrganismTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				row.add(new JsonPrimitive(l.getOrganismId()));
				
				if(l.getOrganismCode()!=null){
					row.add(new JsonPrimitive(l.getOrganismCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getOrganismDesc()!=null){
					row.add(new JsonPrimitive(l.getOrganismDesc()));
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
		
		MasterOrganismTbl bean	=  null;
		if(request.getParameter("organismId")	 != null && !request.getParameter("organismId").equals("")) {
			 bean	=	(MasterOrganismTbl) util.getObject("MasterOrganismTbl","organismId", "", Integer.parseInt(request.getParameter("organismId")), 0);
		}
		request.setAttribute("organismBean", bean);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterOrganismTbl bean			   =  	(MasterOrganismTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("organismId") != null && !request.getParameter("organismId").equals("")) {
					bean.setOrganismId(Long.parseLong(request.getParameter("organismId")));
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
					bean.setOrganismCode(bean.getOrganismCode().toUpperCase());
					bean.setOrganismDesc(bean.getOrganismDesc().toUpperCase());
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Organism Updated Successfully With OrganismCode: "+bean.getOrganismCode());
					}else{
						request.setAttribute("status","Organism Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Organism Already Exist");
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
