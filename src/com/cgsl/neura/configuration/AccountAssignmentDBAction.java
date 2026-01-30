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

import com.cgsl.neura.bean.MasterAccountAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class AccountAssignmentDBAction extends DispatchAction {
	
	AccountAssignmentDAO dao					=	new AccountAssignmentDAO();
	Utility   util 								= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterAccountAssignmentTbl bean			=  	(MasterAccountAssignmentTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				bean.setAccountAssignmentId(null);
				boolean flag	=  	dao.checkAACodeAvailability(bean);
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				bean.setGeneratedBy(genBy);
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);	
				if(flag) {
					bean.setAccountAssignmentCode(bean.getAccountAssignmentCode().toUpperCase());
					bean.setAccountAssignmentDesc(bean.getAccountAssignmentDesc().toUpperCase());
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Account Assignment Created Successfully With AccountAssignment Code: "+bean.getAccountAssignmentCode());
					}else{
						request.setAttribute("status","Account Assignment Failed TO Create");
					}
				} else {

					request.setAttribute("status","Account Assignment Group Already Exist");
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
		
		request.setAttribute("aaBean",null);
		request.setAttribute("AccountAssignmentForm",null);
		return mapping.findForward("success");
	}
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		Collection<MasterAccountAssignmentTbl> list		=	new ArrayList<MasterAccountAssignmentTbl>();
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
			
			for(MasterAccountAssignmentTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getAccountAssignmentId()));
				if(l.getAccountAssignmentCode()!=null){
					row.add(new JsonPrimitive(l.getAccountAssignmentCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAccountAssignmentDesc()!=null){
					row.add(new JsonPrimitive(l.getAccountAssignmentDesc().toUpperCase()));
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
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterAccountAssignmentTbl maavo			=	(MasterAccountAssignmentTbl)form;
		String accass_Id								=	request.getParameter("accassId");
		ArrayList arrayList =util.tableDetails("MasterAccountAssignmentTbl", "accountAssignmentId",accass_Id );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			maavo				=	(MasterAccountAssignmentTbl)it.next();
		}
		request.setAttribute("aaBean", maavo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		
		try{
			MasterAccountAssignmentTbl bean			=  	(MasterAccountAssignmentTbl) form;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean flag	=  	dao.checkAACodeAvailability(bean);
				
				if(flag) {			
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					bean.setAccountAssignmentCode(bean.getAccountAssignmentCode().toUpperCase());
					bean.setAccountAssignmentDesc(bean.getAccountAssignmentDesc().toUpperCase());
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					boolean updateFlag			=	util.update(bean);
					
					
					if(updateFlag) {
						request.setAttribute("status","Account Assignment Updated successfully with code : "+ bean.getAccountAssignmentCode());
					}else{
						request.setAttribute("status","Account Assignment Failed TO Update");
					}
				} else {
					request.setAttribute("status","Account Assignment Group Already Exist");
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