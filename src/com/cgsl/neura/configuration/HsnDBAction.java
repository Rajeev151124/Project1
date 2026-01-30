package com.cgsl.neura.configuration;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import  org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class HsnDBAction extends DispatchAction  {
	
	    HsnDAO dao     				=   new HsnDAO();
		Utility	util							=	new Utility();
		org.apache.log4j.Logger log				=	Logger.getLogger(HsnDBAction.class);
	
		
		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			try{
				TokenProcessor tp			=	TokenProcessor.getInstance();
				MasterHsnGroupTbl bean	=	(MasterHsnGroupTbl) form;
				if(tp.isTokenValid(request,true)) {
					HttpSession userSession		=	request.getSession(false);
					bean.setHsnGrpId(null);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 	=	new java.util.Date(serverTime);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					bean.setUpdatedBy(null);
					bean.setUpdatedDateTime(null);
					boolean flag	=  	dao.checkAvailable(bean);
					bean.setHsnGrpCode(bean.getHsnGrpCode().toUpperCase());
					bean.setHsnGrpDesc(bean.getHsnGrpDesc().toUpperCase());
					if(flag) {
						boolean saveFlag					=	util.save(bean);
						if(saveFlag) {
							request.setAttribute("status","Hsn Group created successfully With Code: "+bean.getHsnGrpCode());
						}else {
							request.setAttribute("status","Hsn Group Failed TO Create");
						}
					} else {
						request.setAttribute("status","Hsn Group Already Exist");
					}
					
				}else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
			}catch(Exception e){
				e.printStackTrace();
			}
			return mapping.findForward("success");	
		}
		
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterHsnGroupTbl> list			=	new ArrayList<MasterHsnGroupTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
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
			
			for(MasterHsnGroupTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getHsnGrpId()));
				row.add(new JsonPrimitive(l.getHsnGrpCode().toUpperCase()));
				
				if(l.getHsnGrpDesc()!=null){
					row.add(new JsonPrimitive(l.getHsnGrpDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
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
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String hsnGrpId					=	 request.getParameter("hsnGrpId");
		if(hsnGrpId != null && hsnGrpId != "") {
			ArrayList<MasterHsnGroupTbl> list	=	dao.display(Integer.parseInt(hsnGrpId));
			Iterator<MasterHsnGroupTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterHsnGroupTbl vo			=	(MasterHsnGroupTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
		SimpleDateFormat sdft		=	new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		
		MasterHsnGroupTbl methodTbl = new MasterHsnGroupTbl();
				
		try {
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			 if(request.getParameter("hsnGrpId")!=null && !request.getParameter("hsnGrpId").equals("")){			    	
				  methodTbl 	= (MasterHsnGroupTbl)util.getObjectWithTwoConditions("MasterHsnGroupTbl", "hsnGrpId", request.getParameter("hsnGrpId"), "", "");   
			  }
			if(request.getParameter("hsnGrpCode")!=null && !request.getParameter("hsnGrpCode").equalsIgnoreCase("")) {
		    	  methodTbl.setHsnGrpCode(request.getParameter("hsnGrpCode"));
			  }
		      if(request.getParameter("hsnGrpDesc")!=null && !request.getParameter("hsnGrpDesc").equalsIgnoreCase("")) {
		    	  methodTbl.setHsnGrpDesc(request.getParameter("hsnGrpDesc"));
			  }
		
		      if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
		    	  methodTbl.setGeneratedBy(request.getParameter("genBy"));
				}		    
		      if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
		    	  methodTbl.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
				}
		      methodTbl.setHsnGrpCode(methodTbl.getHsnGrpCode().toUpperCase());
		      methodTbl.setHsnGrpDesc(methodTbl.getHsnGrpDesc().toUpperCase());
		      methodTbl.setUpdatedBy(genBy);
		      methodTbl.setUpdatedDateTime(resultdate);
		      boolean flag	=  	dao.checkAvailable(methodTbl);
				 if(flag) {
					 boolean Updateflag =  util.update(methodTbl);
					 if(Updateflag) {
					 request.setAttribute("status","Hsn Group Updated successfully with ID : "+ methodTbl.getHsnGrpCode());						
					} else {
						request.setAttribute("status","Hsn Group Failed TO Update");
					}
				 }else {
					 request.setAttribute("status","Hsn Group Already Exist");
				 }
				 return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (JsonIOException e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
}
	