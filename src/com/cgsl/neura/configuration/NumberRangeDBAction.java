package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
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

import com.cgsl.neura.bean.MasterDocumentTypeTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.NumberRangesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class NumberRangeDBAction extends DispatchAction {	
	NumberRangeDAO dao     					=   new NumberRangeDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(NumberRangeDBAction.class);

	/**
	 * To Save NumberRange.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				NumberRangesTbl bean			=  	(NumberRangesTbl) form;
				ArrayList<NumberRangesTbl> list	=  	dao.checkAvailableNumberRange(bean);
				MasterDocumentTypeTbl doc		=	new MasterDocumentTypeTbl();
				MasterServiceEntityTbl service	=	new MasterServiceEntityTbl();
				
				if(request.getParameter("docType") != null && request.getParameter("docType") != "") {
					doc.setDocumentTypeId(Integer.parseInt(request.getParameter("docType")));
			    	bean.setMasterDocumentTypeTbl(doc);
				} if(request.getParameter("serEnty") != null && request.getParameter("serEnty") != "") {
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serEnty")));
			    	bean.setMasterServiceEntityTbl(service); 
			    }
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				Date date=new Date();
				Calendar cal = Calendar.getInstance();
		    	cal.getTime();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	bean.setGeneratedBy(genBy);
				if(list!=null && list.size() >0) {
					request.setAttribute("status"," NumberRanges Prefix Already Exist");
					request.setAttribute("formBean",bean);
				}else {
					boolean saveFlag			=	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","NumberRanges Created Successfully with Prefix : "+bean.getPrefix());
						return mapping.findForward("success");
					}else {
						request.setAttribute("status","Failed To Create");
					}
				}
			} else {
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			
			log.error(e);
		}	
		return mapping.findForward("failure");
	}
	
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				NumberRangesTbl bean			=  	(NumberRangesTbl) form;
				MasterDocumentTypeTbl doc		=	new MasterDocumentTypeTbl();
				MasterServiceEntityTbl service	=	new MasterServiceEntityTbl();
				
				if(request.getParameter("numberRangesId") != null && !request.getParameter("numberRangesId").equals("")) {
					bean.setNumberRangesId(Integer.parseInt(request.getParameter("numberRangesId")));
				}
				if(request.getParameter("docType") != null && !request.getParameter("docType").equals("")) {
					doc.setDocumentTypeId(Integer.parseInt(request.getParameter("docType")));
					bean.setMasterDocumentTypeTbl(doc);
				}
				if(request.getParameter("serEnty") != null && !request.getParameter("serEnty").equals("")) {
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serEnty")));
					bean.setMasterServiceEntityTbl(service); 
				}
				ArrayList<NumberRangesTbl> list	=  	dao.checkAvailableNumberRange(bean);
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				Date date=new Date();
				Calendar cal = Calendar.getInstance();
		    	cal.getTime();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	bean.setGeneratedBy(genBy);
		    	if(list!=null && list.size() >0) {
		    		request.setAttribute("status"," Please Do not Give Running Numbers For Current No.");
					request.setAttribute("formBean",bean);
		    	} else {
		    		boolean updateFlag			=	util.update(bean);
		    		if(updateFlag) {
		    			request.setAttribute("status","NumberRanges Updated Successfully with Prefix : "+bean.getPrefix());
		    			return mapping.findForward("success");
		    		}else {
		    			request.setAttribute("status"," Failed To Update Number Ranges");
		    		}
		    	}
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			
			log.error(e);
		}	
		return mapping.findForward("failure");
	}

	/**
	 * To Search Location.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<NumberRangesTbl> list	=	new ArrayList<NumberRangesTbl>();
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
			
			for(NumberRangesTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getNumberRangesId()));
				if(l.getMasterDocumentTypeTbl()!=null && l.getMasterDocumentTypeTbl().getDocumentTypeId()!=null){
					row.add(new JsonPrimitive(l.getMasterDocumentTypeTbl().getDocumentTypeId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterServiceEntityTbl()!=null && l.getMasterServiceEntityTbl().getServiceEntityId()!=null){
					row.add(new JsonPrimitive(l.getMasterServiceEntityTbl().getServiceEntityId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(l.getPrefix()));
				row.add(new JsonPrimitive(l.getFromNo()));
				row.add(new JsonPrimitive(l.getToNo()));
				row.add(new JsonPrimitive(l.getCurrentNo()));
				row.add(new JsonPrimitive(l.getYear()));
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
		
		String numberRangesId					=	 request.getParameter("numberRangesId");
		if(numberRangesId != null && !numberRangesId.equals("")) {
			ArrayList<NumberRangesTbl> rangList	=	dao.displayNumberRanges(Integer.parseInt(numberRangesId));
			Iterator<NumberRangesTbl> it		=	rangList.iterator();
			while(it.hasNext()) {
				NumberRangesTbl vo				=	(NumberRangesTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}

	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	
}