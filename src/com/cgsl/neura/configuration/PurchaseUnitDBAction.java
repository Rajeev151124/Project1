package com.cgsl.neura.configuration;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.PurchaseUnitAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class PurchaseUnitDBAction extends DispatchAction {
	PurchaseUnitDAO dao= new PurchaseUnitDAO();
	Utility util= Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterPurchaseUnitTbl bean	=	(MasterPurchaseUnitTbl)form;
				bean.setPurchaseUnitId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				bean.setPurchaseUnitCode(bean.getPurchaseUnitCode().toUpperCase());
				bean.setPurchaseUnitDesc(bean.getPurchaseUnitDesc().toUpperCase());
				boolean flag 			    = 	dao.checkAvailability(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Purchase Unit created successfully with Code : "+bean.getPurchaseUnitCode());
					}else{
						request.setAttribute("status","Failed To Create Purchase Unit");
					}
				 }else{
					request.setAttribute("status","Purchase Unit Code/Description Already Exist");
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
		
		request.setAttribute("PurchaseUnitFormBean",null);
		request.setAttribute("PurchaseUnitFormBean",null);
		return mapping.findForward("success");
	}
	
public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	
	
	Collection<MasterPurchaseUnitTbl> mval_list			=	new ArrayList<MasterPurchaseUnitTbl>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
	mval_list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	
	try {
		JsonObject jsonResponse = new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		
		for(MasterPurchaseUnitTbl l : mval_list){
			JsonArray row = new JsonArray();
			row.add(new JsonPrimitive(l.getPurchaseUnitId()));
			if(l.getPurchaseUnitCode()!=null){
				row.add(new JsonPrimitive(l.getPurchaseUnitCode().toUpperCase()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getPurchaseUnitDesc()!=null){
				row.add(new JsonPrimitive(l.getPurchaseUnitDesc().toUpperCase()));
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
	    PrintWriter out = response.getWriter();
	    out.flush();
	    if(!response.isCommitted())
	    	return mapping.findForward("success");
	    else
	    	return null;
	} catch (JsonIOException e) {
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	
	MasterPurchaseUnitTbl mvco			=	(MasterPurchaseUnitTbl)form;
	String accass_Id					=	request.getParameter("purchaseUnitId");
	ArrayList arrayList =util.tableDetails("MasterPurchaseUnitTbl", "purchaseUnitId",accass_Id );
		
	         Iterator it				=	arrayList.iterator();
	while(it.hasNext()) {
		           mvco			 	    =	(MasterPurchaseUnitTbl)it.next();
	}
	request.setAttribute("PurchaseUnitFormBean", mvco);
	request.setAttribute("buttonText",new String("update"));						
	return mapping.findForward("display");
}

	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		 MasterPurchaseUnitTbl bean	=	(MasterPurchaseUnitTbl)form;
		 try{
		 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("purchaseUnitId") != null && !request.getParameter("purchaseUnitId").equals("")) {
					bean.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnitId")));
				}
				bean.setPurchaseUnitCode(bean.getPurchaseUnitCode().toUpperCase());
				bean.setPurchaseUnitDesc(bean.getPurchaseUnitDesc().toUpperCase());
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
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Purchase Unit Updated Successfully With Purchase unit code: "+bean.getPurchaseUnitCode());
					}else{
						request.setAttribute("status","Purchase Unit Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Purchase Unit Already Exist");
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
	
/**** purchaseUnit Assignment *****************/
	
	public ActionForward savePurUnitToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		boolean flag						=	false;
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				PurchaseUnitAssignmentTbl bean	= 	(PurchaseUnitAssignmentTbl) form;
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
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
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
				MasterPurchaseUnitTbl pu        =   new MasterPurchaseUnitTbl();
				if(request.getParameter("serviceEntityId")!= null && request.getParameter("serviceEntityId")!= "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				}
				if(request.getParameter("purchaseUnitId")!= null && request.getParameter("purchaseUnitId")!= "") {
					pu.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnitId")));
					bean.setMasterPurchaseUnitTbl(pu);
				}
				boolean saveFlag=dao.checkAvailability(bean);
				if(saveFlag){
					request.setAttribute("status","Location Already Assigned To Purchase Unit");							
					request.setAttribute("formBean",bean);	
					return mapping.findForward("success");
				}else{
					String values[] 				=	request.getParameterValues("locationId");
					if(values.length > 0 && flag == false) {
					   	for(int i=0;i<values.length;i++) {
					   		loc.setLocationId(Integer.parseInt(values[i]));
					   		bean.setMasterLocationTbl(loc);
					   		bean.setGeneratedBy(genBy);
					   		bean.setGeneratedDate(resultdate);
							bean.setUpdatedBy(null);
							bean.setUpdatedDate(null);
							util.save(bean);
						}
						request.setAttribute("status","PurchaseUnit Assigned to Location Sucessfully");	
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			request.setAttribute("status","Failed to assign Locations");	
		}
	    return mapping.findForward("success");
	}
	/**
	 * To Search purchaseUnit to Service Entity Assignment.
	 * @return Action Forward object.
	 */
	public ActionForward searchPurUnitToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			PurchaseUnitAssignmentTbl bean	= 	(PurchaseUnitAssignmentTbl) form;
			MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
			MasterPurchaseUnitTbl pu        =   new MasterPurchaseUnitTbl();
			if(request.getParameter("serviceEntityId")!= null && request.getParameter("serviceEntityId")!= "") {
				se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				bean.setMasterServiceEntityTbl(se);
			}
			if(request.getParameter("purchaseUnitId")!= null && request.getParameter("purchaseUnitId")!= "") {
				pu.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnitId")));
				bean.setMasterPurchaseUnitTbl(pu);
			}
			String listOfLocations			=	dao.searchLocToSeAssign(bean);
			if(!listOfLocations.equals("")) {
				request.setAttribute("listOfLocations",listOfLocations);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Locations are not Assigned for this ServiceEntity");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update Location to Service Entity Assignment.
	 * @return Action Forward object.
	 */
	public ActionForward updatePurUnitToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PurchaseUnitAssignmentTbl bean	=	(PurchaseUnitAssignmentTbl) form;
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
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
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
				MasterPurchaseUnitTbl pu        =   new MasterPurchaseUnitTbl();
				if(request.getParameter("tempServiceEntityId")!= null && request.getParameter("tempServiceEntityId")!= "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("tempServiceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				}
				if(request.getParameter("tempPurchaseUnitId")!= null && request.getParameter("tempPurchaseUnitId")!= "") {
					pu.setPurchaseUnitId(Integer.parseInt(request.getParameter("tempPurchaseUnitId")));
					bean.setMasterPurchaseUnitTbl(pu);
				}
				String values[] 				= 	request.getParameterValues("locationId");
				dao.deleteLocToSeAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							loc.setLocationId(Integer.parseInt(values[i]));
							bean.setMasterLocationTbl(loc);
							//bean.setGeneratedBy(genBy);
							bean.setUpdatedBy(genBy);
							bean.setUpdatedDate(resultdate);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Purchase Unit to Location");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Locations");
		}
		return mapping.findForward("success");
	}
}
