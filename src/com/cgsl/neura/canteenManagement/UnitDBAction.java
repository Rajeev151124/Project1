 package com.cgsl.neura.canteenManagement;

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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterDietGrpTbl;
import com.cgsl.neura.bean.MasterUnitTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hr.EducationTypeDBAction;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


@SuppressWarnings({"unchecked"})
public class UnitDBAction  extends DispatchAction { 
	
	UnitDAO dao     				=   new UnitDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(EducationTypeDBAction.class);
	TokenProcessor tp		=	TokenProcessor.getInstance();

public ActionForward save(ActionMapping mapping,ActionForm form, 
		HttpServletRequest request, HttpServletResponse response)
				throws Exception {
	HttpSession session			=	request.getSession(false);
	UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String genBy				=	user.getUserName();
	java.util.Date generatedDateTime = null;
	generatedDateTime = new Date();
	boolean check               =   true;
	MasterUnitTbl mstrEduTbl = new MasterUnitTbl();
	try {
		if(tp.isTokenValid(request,true)) {
		 if(request.getParameter("unitCode")!=null && !request.getParameter("unitCode").equals("") && request.getParameter("unitDesc")!=null && !request.getParameter("unitDesc").equalsIgnoreCase("")){
			 check			=	dao.checkRecordAvailability(request.getParameter("unitCode"),request.getParameter("unitDesc"));
		}	
		if(check) {
			 if(request.getParameter("unitCode")!=null && !request.getParameter("unitCode").equalsIgnoreCase("")) {
				 mstrEduTbl.setUnitCode(request.getParameter("unitCode"));
				} if(request.getParameter("unitDesc")!=null && !request.getParameter("unitDesc").equalsIgnoreCase("")) {
					mstrEduTbl.setUnitDesc(request.getParameter("unitDesc"));
				}				
				 mstrEduTbl.setGeneratedBy(genBy);
				 mstrEduTbl.setGeneratedDateTime(generatedDateTime);
				boolean flag = util.save(mstrEduTbl);
		 if(flag){
			      request.setAttribute("status","Details Created Successfully with Code : "+mstrEduTbl.getUnitId());
		        }
		}else {
        	request.setAttribute("status","Unit Code/Description Already Exists");
        }}
	}catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		return mapping.findForward("failure");
	}
	return mapping.findForward("success");
}

//search
public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
	Collection<MasterUnitTbl> list				=	new ArrayList<MasterUnitTbl>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	String sEcho 									= 	param.sEcho;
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
		
		for(MasterUnitTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			if(l.getUnitId()!=null && !l.getUnitId().equals("")){
				row.add(new JsonPrimitive(l.getUnitId().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getUnitCode()!=null && !l.getUnitCode().equals("")){
				row.add(new JsonPrimitive(l.getUnitCode().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getUnitDesc()!=null && !l.getUnitDesc().equals("")){
				row.add(new JsonPrimitive(l.getUnitDesc().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
				row.add(new JsonPrimitive(l.getGeneratedBy().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedDateTime()!=null && !l.getGeneratedDateTime().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getGeneratedDateTime())));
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


//display
public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	//log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));		
	String unitId								=	 request.getParameter("unitId");	
	if(unitId != null && unitId != "") {
		ArrayList<MasterUnitTbl> list			=	dao.display(Integer.parseInt(unitId));
		//System.out.println("--------------list size ibn dispaly------"+list.size());
		Iterator<MasterUnitTbl> it				=	list.iterator();
		while(it.hasNext()) {
			MasterUnitTbl vo						=	(MasterUnitTbl) it.next();
			request.setAttribute("formBean", vo);
			request.setAttribute("buttonText","update");
		}
	}
	return mapping.findForward("display");
}

//update
public ActionForward update(ActionMapping mapping,ActionForm form, 
		HttpServletRequest request, HttpServletResponse response)
				throws Exception {
	HttpSession session			=	request.getSession(false);
	UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String updatedBy 			= user.getUserName();;
	boolean check               =   true;
	MasterUnitTbl mstrEduTbl = new MasterUnitTbl();
	java.util.Date updatedDateTime = null;
	updatedDateTime =new Date();
	
	try {
		if(tp.isTokenValid(request,true)) {
		  if(request.getParameter("unitId")!=null && !request.getParameter("unitId").equals("")){			    	
			  mstrEduTbl 	= (MasterUnitTbl)util.getObjectWithTwoConditions("MasterUnitTbl", "unitId", request.getParameter("unitId"), "", "");   
		  }
	      if(request.getParameter("unitCode")!=null && !request.getParameter("unitCode").equalsIgnoreCase("")) {
			 mstrEduTbl.setUnitCode(request.getParameter("unitCode"));
		   } 
	      if(request.getParameter("unitDesc")!=null && !request.getParameter("unitDesc").equalsIgnoreCase("")) {
				mstrEduTbl.setUnitDesc(request.getParameter("unitDesc"));
		  }
			mstrEduTbl.setUpdatedBy(updatedBy);
			mstrEduTbl.setUpdatedDateTime(updatedDateTime);
				boolean flag = util.update(mstrEduTbl);
		        if(flag){
			      request.setAttribute("status","Details Updated Successfully with Code : "+mstrEduTbl.getUnitId());
		        }else{
		        	request.setAttribute("status", "Details  failes to Update ");
		        }
	}}catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		return mapping.findForward("failure");
	}
	return mapping.findForward("success");
}

}
