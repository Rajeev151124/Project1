 package com.cgsl.neura.hr;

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

import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hrBean.MasterHrEducationTypeTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


@SuppressWarnings({"unchecked"})
public class EducationTypeDBAction extends DispatchAction { 
	
	EducationTypeDAO dao     				=   new EducationTypeDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(EducationTypeDBAction.class);

public ActionForward save(ActionMapping mapping,ActionForm form, 
		HttpServletRequest request, HttpServletResponse response)
				throws Exception {
	boolean check               =   true;
	MasterHrEducationTypeTbl mstrEduTbl = new MasterHrEducationTypeTbl();
	try {
		 if(request.getParameter("eduCode")!=null && !request.getParameter("eduCode").equals("")){
			 check			=	dao.checkRecordAvailability(request.getParameter("eduCode"));
		}	
		if(check) {
			 if(request.getParameter("eduCode")!=null && !request.getParameter("eduCode").equalsIgnoreCase("")) {
				 mstrEduTbl.setEduCode(request.getParameter("eduCode"));
				} if(request.getParameter("eduDesc")!=null && !request.getParameter("eduDesc").equalsIgnoreCase("")) {
					mstrEduTbl.setEduDesc(request.getParameter("eduDesc"));
				}				
				boolean flag = util.save(mstrEduTbl);
		 if(flag){
			      request.setAttribute("status", "Educational Details Created Successfully ");
		        }
		}else {
        	request.setAttribute("status","Already Exists");
        }
	}catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		return mapping.findForward("failure");
	}
	return mapping.findForward("success");
}


	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterHrEducationTypeTbl> list		=	new ArrayList<MasterHrEducationTypeTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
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
			
			for(MasterHrEducationTypeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getEduId()));
				row.add(new JsonPrimitive(l.getEduCode()));
				row.add(new JsonPrimitive(l.getEduDesc()));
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
				
		String edcId								=	 request.getParameter("eduTypeId");	
		if(edcId != null && edcId != "") {
			ArrayList<MasterHrEducationTypeTbl> list			=	dao.display(Integer.parseInt(edcId));
			
			Iterator<MasterHrEducationTypeTbl> it				=	list.iterator();
			while(it.hasNext()) {
				MasterHrEducationTypeTbl vo						=	(MasterHrEducationTypeTbl) it.next();
				
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	
	public ActionForward update(ActionMapping mapping,ActionForm form, 
			HttpServletRequest request, HttpServletResponse response)
					throws Exception {
		MasterHrEducationTypeTbl mstrEduTbl = new MasterHrEducationTypeTbl();
		try {
			  if(request.getParameter("eduTypeId")!=null && !request.getParameter("eduTypeId").equals("")){			    	
				  mstrEduTbl 	= (MasterHrEducationTypeTbl)util.getObjectWithTwoConditions("MasterHrEducationTypeTbl", "eduId", request.getParameter("eduTypeId"), "", "");   
			  }
		      if(request.getParameter("eduCode")!=null && !request.getParameter("eduCode").equalsIgnoreCase("")) {
				 mstrEduTbl.setEduCode(request.getParameter("eduCode"));
			   } 
		      if(request.getParameter("eduDesc")!=null && !request.getParameter("eduDesc").equalsIgnoreCase("")) {
					mstrEduTbl.setEduDesc(request.getParameter("eduDesc"));
			  }
					
					boolean flag = util.update(mstrEduTbl);
			        if(flag){
				      request.setAttribute("status", "Educational Details Updated Successfully ");
			        }
			
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}

	
}
