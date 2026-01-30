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

import com.cgsl.neura.bean.MasterCanteenCustomerTbl;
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
public class CanteenCustomerDBAction  extends DispatchAction { 
	CanteenCustomerDAO dao     				=   new CanteenCustomerDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(CanteenCustomerDBAction.class);
	TokenProcessor tp		=	TokenProcessor.getInstance();

public ActionForward save(ActionMapping mapping,ActionForm form, 
		HttpServletRequest request, HttpServletResponse response)
				throws Exception {
	HttpSession session			=	request.getSession(false);
	UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String genBy				=	user.getUserName();
	long serverTime            =    System.currentTimeMillis(); // Get current server time.
	Date generatedDateTime = new java.util.Date(serverTime);
	//generatedDateTime =new Date();
	boolean check               =   true;
	MasterCanteenCustomerTbl mstrEduTbl = new MasterCanteenCustomerTbl();
	try {
		if(tp.isTokenValid(request,true)) {
		 if(request.getParameter("customerCode")!=null && !request.getParameter("customerCode").equals("")){
			 check			=	dao.checkRecordAvailability(request.getParameter("customerCode"));
		}	
		if(check) {
			 if(request.getParameter("customerCode")!=null && !request.getParameter("customerCode").equalsIgnoreCase("")) {
				 mstrEduTbl.setCustomerCode(request.getParameter("customerCode"));
				} 
			 if(request.getParameter("custmorName")!=null && !request.getParameter("custmorName").equalsIgnoreCase("")) {
				 mstrEduTbl.setCustmorName(request.getParameter("custmorName"));
				} 
			 if(request.getParameter("mobileNumber")!=null && !request.getParameter("mobileNumber").equalsIgnoreCase("")) {
					mstrEduTbl.setMobileNumber(request.getParameter("mobileNumber"));
				}
			 if(request.getParameter("emailId")!=null && !request.getParameter("emailId").equalsIgnoreCase("")) {
					mstrEduTbl.setEmailId(request.getParameter("emailId"));
				}
			 if(request.getParameter("address")!=null && !request.getParameter("address").equalsIgnoreCase("")) {
					mstrEduTbl.setAddress(request.getParameter("address"));
				}
			 if(request.getParameter("isActive")!= null && request.getParameter("isActive").equalsIgnoreCase("checked")) {
				 mstrEduTbl.setIsActive((byte)1);
         } else {
        	 mstrEduTbl.setIsActive((byte)0);
         }
				 mstrEduTbl.setGeneratedBy(genBy);
				 mstrEduTbl.setGeneratedDateTime(generatedDateTime);
				boolean flag = util.save(mstrEduTbl);
		 if(flag){
			      request.setAttribute("status","Details Created Successfully with Code : "+mstrEduTbl.getCustomerId());
		        }
		}else {
        	request.setAttribute("status","Already Exists");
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
	Collection<MasterCanteenCustomerTbl> list				=	new ArrayList<MasterCanteenCustomerTbl>();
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
	list					=	ep.getObjects();
	int iTotalRecords;
	int iTotalDisplayRecords; 
	JsonArray data 			= 	new JsonArray(); 
	iTotalRecords 			= 	ep.getPageCount();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	try {
		JsonObject jsonResponse 		= 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		
		for(MasterCanteenCustomerTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			//customerId
			if(l.getCustomerId()!=null && !l.getCustomerId().equals("")){
				row.add(new JsonPrimitive(l.getCustomerId().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//customerCode
			if(l.getCustomerCode()!=null && !l.getCustomerCode().equals("")){
				row.add(new JsonPrimitive(l.getCustomerCode().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//custmorName
			if(l.getCustmorName()!=null && !l.getCustmorName().equals("")){
				row.add(new JsonPrimitive(l.getCustmorName().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//mobileNumber
			if(l.getMobileNumber()!=null && !l.getMobileNumber().equals("")){
				row.add(new JsonPrimitive(l.getMobileNumber().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//emailId
			if(l.getEmailId()!=null && !l.getEmailId().equals("")){
				row.add(new JsonPrimitive(l.getEmailId().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//address
			if(l.getAddress()!=null && !l.getAddress().equals("")){
				row.add(new JsonPrimitive(l.getAddress().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//isActive
			if(l.getIsActive()==1){
				row.add(new JsonPrimitive("Active"));
			}else{
				row.add(new JsonPrimitive("InActive"));
			}
			//generatedBy	
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
					//generatedDateTime	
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
	String customerId								=	 request.getParameter("customerId");	
	if(customerId != null && customerId != "") {
		ArrayList<MasterCanteenCustomerTbl> list			=	dao.display(Integer.parseInt(customerId));
		//System.out.println("--------------list size ibn dispaly------"+list.size());
		Iterator<MasterCanteenCustomerTbl> it				=	list.iterator();
		while(it.hasNext()) {
			MasterCanteenCustomerTbl vo						=	(MasterCanteenCustomerTbl) it.next();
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
	MasterCanteenCustomerTbl  mstrEduTbl = new MasterCanteenCustomerTbl ();
	java.util.Date updatedDateTime = null;
	updatedDateTime =new Date();
	
	try {
		if(tp.isTokenValid(request,true)) {
		 if(request.getParameter("customerId")!=null && !request.getParameter("customerId").equals("")){			    	
			  mstrEduTbl 	= (MasterCanteenCustomerTbl)util.getObjectWithTwoConditions("MasterCanteenCustomerTbl", "customerId", request.getParameter("customerId"), "", "");   
		  }
		if(request.getParameter("customerCode")!=null && !request.getParameter("customerCode").equalsIgnoreCase("")) {
			 mstrEduTbl.setCustomerCode(request.getParameter("customerCode"));
			} 
		 if(request.getParameter("custmorName")!=null && !request.getParameter("custmorName").equalsIgnoreCase("")) {
			 mstrEduTbl.setCustmorName(request.getParameter("custmorName"));
			} 
		 if(request.getParameter("mobileNumber")!=null && !request.getParameter("mobileNumber").equalsIgnoreCase("")) {
				mstrEduTbl.setMobileNumber(request.getParameter("mobileNumber"));
			}
		 if(request.getParameter("emailId")!=null && !request.getParameter("emailId").equalsIgnoreCase("")) {
				mstrEduTbl.setEmailId(request.getParameter("emailId"));
			}
		 if(request.getParameter("address")!=null && !request.getParameter("address").equalsIgnoreCase("")) {
				mstrEduTbl.setAddress(request.getParameter("address"));
			}
		 if(request.getParameter("isActive")!= null && request.getParameter("isActive").equalsIgnoreCase("checked")) {
			 mstrEduTbl.setIsActive((byte)1);
		 } else {
    	 mstrEduTbl.setIsActive((byte)0);
     }
			mstrEduTbl.setUpdatedBy(updatedBy);
			mstrEduTbl.setUpdatedDateTime(updatedDateTime);
			boolean flag = util.update(mstrEduTbl);
	        if(flag){
			      request.setAttribute("status","Details updated  Successfully with Code : "+mstrEduTbl.getCustomerId());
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
