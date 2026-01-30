package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DivisionLocationAssignmentTbl;
import com.cgsl.neura.bean.LocationSeAssignmentTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDivisionTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterCampLocationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class LocationDBAction extends DispatchAction {	
	LocationDAO dao     					=   new LocationDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(LocationDBAction.class);
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	

	/**
	 * To Save Location.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				MasterLocationTbl bean			=  	(MasterLocationTbl) form;
				boolean flag	=  	dao.     checkAvailableLocation(bean);
				MasterCountryTbl cntry  		=	new MasterCountryTbl();
				MasterStateTbl state  			=	new MasterStateTbl();
				MasterLanguageTbl lang  		=	new MasterLanguageTbl();
				HttpSession session			=	request.getSession(false);
                UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDatetime(null);	
				if(request.getParameter("countryId") != null && request.getParameter("countryId") != "") {
			    	cntry.setCountryId(Integer.parseInt(request.getParameter("countryId")));
			    	bean.setMasterCountryTbl(cntry);
				} if(request.getParameter("stateId") != null && request.getParameter("stateId") != "") {
			    	state.setStateId(Integer.parseInt(request.getParameter("stateId")));
			    	bean.setMasterStateTbl(state);
			    } if(request.getParameter("languageId") != null && request.getParameter("languageId") != "") {
			    	lang.setLanguageId(Integer.parseInt(request.getParameter("languageId")));
			    	bean.setMasterLanguageTbl(lang);
				}
				if(flag) {
					bean.setLocationCode(bean.getLocationCode().toUpperCase());
					bean.setLocationDesc(bean.getLocationDesc().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Location successfully with Code : "+bean.getLocationCode());
					}else{
						request.setAttribute("status","Failed To Create Location ");
					}
				 }else{
					request.setAttribute("status","Location /Description Already Exist");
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
	/**
	 * To Search Location.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterLocationTbl> list		=	new ArrayList<MasterLocationTbl>();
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
		List<MasterLocationTbl> locations 	= 	new LinkedList<MasterLocationTbl>();
		for(MasterLocationTbl l : list) {
			if(	l.getLocationCode().toLowerCase().contains(param.sSearch.toLowerCase())
				|| l.getLocationDesc().toLowerCase().contains(param.sSearch.toLowerCase())
				|| (l.getMasterStateTbl() != null && l.getMasterStateTbl().getStateDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (l.getMasterCountryTbl() != null && l.getMasterCountryTbl().getCountryDesc().toLowerCase().contains(param.sSearch.toLowerCase())) ) {
				locations.add(l); // add location that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	locations.size(); // number of locations that match search criterion should be returned
		final int sortColumnIndex 			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(locations, new Comparator<MasterLocationTbl>() {
			//@Override
			public int compare(MasterLocationTbl loc1, MasterLocationTbl loc2) {	
				switch(sortColumnIndex) {
					case 1:
						return loc1.getLocationCode().compareTo(loc2.getLocationCode()) * sortDirection;
					case 2:
						return loc1.getLocationDesc().compareTo(loc2.getLocationDesc()) * sortDirection;
					case 3:
						return loc1.getMasterStateTbl().getStateDesc().compareTo(loc2.getMasterStateTbl().getStateDesc()) * sortDirection;
					case 4:
						return loc1.getMasterCountryTbl().getCountryDesc().compareTo(loc2.getMasterCountryTbl().getCountryDesc()) * sortDirection;	
				}
				return 0;
			}
		});
		if(locations.size() < param.iDisplayStart + param.iDisplayLength) {
			locations 						= 	locations.subList(param.iDisplayStart, locations.size());
		} else {
			locations 						= 	locations.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MasterLocationTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getLocationId() != null && !l.getLocationId().equals("")) {
					row.add(new JsonPrimitive(l.getLocationId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getLocationCode() != null && !l.getLocationCode().equals("")) {
					row.add(new JsonPrimitive(l.getLocationCode().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getLocationDesc() != null && !l.getLocationDesc().equals("")) {
					row.add(new JsonPrimitive(l.getLocationDesc().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterStateTbl() != null) {
					if(l.getMasterStateTbl().getStateDesc() != null && !(l.getMasterStateTbl().getStateDesc()).equals("")) {
						row.add(new JsonPrimitive(l.getMasterStateTbl().getStateDesc().toUpperCase()));
					} else {
						row.add(new JsonPrimitive(""));
					}
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterCountryTbl() != null) {
					if(l.getMasterCountryTbl().getCountryDesc() != null && !(l.getMasterCountryTbl().getCountryDesc()).equals("")) {
						row.add(new JsonPrimitive(l.getMasterCountryTbl().getCountryDesc().toUpperCase()));
					} else {
						row.add(new JsonPrimitive(""));
					}
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy() != null && !l.getGeneratedBy().equals("")) {
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy() != null && !l.getUpdatedBy().equals("")) {
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getUpdatedDatetime() != null) {
					row.add(new JsonPrimitive(sdft.format(l.getUpdatedDatetime())));
				} else {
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

	/**
	 * To Display Location Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String locationId					=	 request.getParameter("locationId");
		if(locationId != null && locationId != "") {
			ArrayList<MasterLocationTbl> locList=	dao.displayLocation(Integer.parseInt(locationId));
			Iterator<MasterLocationTbl> it	=	locList.iterator();
			while(it.hasNext()) {
				MasterLocationTbl vo		=	(MasterLocationTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}

	/**
	 * To Update the Location.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterLocationTbl bean			   =  	(MasterLocationTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					bean.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				}
				boolean flag	=  	dao.checkAvailableLocation(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setLocationCode(bean.getLocationCode().toUpperCase());
					bean.setLocationDesc(bean.getLocationDesc().toUpperCase());
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDatetime(resultdate);
					MasterCountryTbl country  			=	new MasterCountryTbl();
					MasterStateTbl state  				=	new MasterStateTbl();
					MasterLanguageTbl lang  			=	new MasterLanguageTbl();
				    if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					    bean.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				      }
					if(request.getParameter("countryId") != null && request.getParameter("countryId") != "") {
				    	country.setCountryId(Integer.parseInt(request.getParameter("countryId")));
				    	bean.setMasterCountryTbl(country);
					} if(request.getParameter("stateId") != null && request.getParameter("stateId") != "") {
				    	state.setStateId(Integer.parseInt(request.getParameter("stateId")));
				    	bean.setMasterStateTbl(state);
				    } if(request.getParameter("languageId") != null && request.getParameter("languageId") != "") {
				    	lang.setLanguageId(Integer.parseInt(request.getParameter("languageId")));
				    	bean.setMasterLanguageTbl(lang);
					}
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
						request.setAttribute("status","Location Updated succesfully with Code : "+bean.getLocationCode());
					}else{
						request.setAttribute("status","Unit Of Measure Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Unit Of Measure Already Exist");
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

	/**
	 * To Reset the Location Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	
	// Location to Service Entity assignment Methods
	
	/**
	 * To Save Location to Service Entity Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveLocToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy					=	user.getUserName()+"-";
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
				
				LocationSeAssignmentTbl bean	= 	(LocationSeAssignmentTbl) form;
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
				if(request.getParameter("serviceEntityId") != null && request.getParameter("serviceEntityId") != "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				}
				String values[] 				=	request.getParameterValues("locationId");
				if(values.length > 0 ) {
				   	for(int i=0;i<values.length;i++) {
				   		loc.setLocationId(Integer.parseInt(values[i]));
				   		bean.setMasterLocationTbl(loc);
				   		bean.setGeneratedBy(genBy);
				   		bean.setUpdatedBy(null);
				   		bean.setUpdatedTime(null);
						util.save(bean);
					}
					request.setAttribute("status","Location Already Assigned to Service Entity.");	
					request.setAttribute("formBean",bean);
				}	
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Locations");	
		}
	    return mapping.findForward("success");
	}

	/**
	 * To Search Location to Service Entity Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchLocToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			LocationSeAssignmentTbl bean	= 	(LocationSeAssignmentTbl) form;
			MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
			if(request.getParameter("serviceEntityId") != null && request.getParameter("serviceEntityId") != "") {
				se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				bean.setMasterServiceEntityTbl(se);
			}
			String listOfLocations			=	dao.searchLocToSeAssign(bean);
			if(!listOfLocations.equals("")) {
				request.setAttribute("listOfLocations",listOfLocations);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Locations are not Assigned for this Service Entity");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update Location to Service Entity Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateLocToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				String genBy					=	user.getUserName()+"-";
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
				LocationSeAssignmentTbl bean	=	(LocationSeAssignmentTbl) form;
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
				if(request.getParameter("serviceEntityId") != null && request.getParameter("serviceEntityId") != "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(se);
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
							bean.setUpdatedTime(resultdate);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Locations to Service Entity");
				request.setAttribute("formBean",bean);	
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Locations");
		}
		return mapping.findForward("success");
	}
	
	// Division to Location assignment Methods

	/**
	 * To Save Division to Location Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveDivToLocAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				DivisionLocationAssignmentTbl bean 	= 	(DivisionLocationAssignmentTbl) form;
				MasterDivisionTbl div 			=	new MasterDivisionTbl();
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				if(request.getParameter("locationId") != null && request.getParameter("locationId") != "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				String values[] 				=	request.getParameterValues("divisionId");
				if(values.length > 0) {
				   	for(int i=0;i<values.length;i++) {
				   		div.setDivisionId(Integer.parseInt(values[i]));
				   		bean.setMasterDivisionTbl(div);
						util.save(bean);
					}
					request.setAttribute("status","Division Assigned to Location Sucessfully");	
					request.setAttribute("formBean",bean);
				}	
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Divisions");	
		}
	    return mapping.findForward("success");
	}

	/**
	 * To Search Division to Location Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchDivToLocAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			DivisionLocationAssignmentTbl bean  = 	(DivisionLocationAssignmentTbl) form;
			MasterLocationTbl loc 			= 	new MasterLocationTbl();
			if(request.getParameter("locationId") != null && request.getParameter("locationId") != "") {
				loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				bean.setMasterLocationTbl(loc);
			}
			String listOfDivisions 			=	dao.searchDivToLocAssign(bean);
			if(!listOfDivisions.equals("")) {
				request.setAttribute("listOfDivisions",listOfDivisions);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Divisions are not Assigned for this Location");	
			}
			request.setAttribute("formBean",bean);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
	 * To Update Division to Location Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateDivToLocAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				DivisionLocationAssignmentTbl bean	=	(DivisionLocationAssignmentTbl) form;
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterDivisionTbl div 			=	new MasterDivisionTbl();
				if(request.getParameter("locationId") != null && request.getParameter("locationId") != "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				String values[] 				= 	request.getParameterValues("divisionId");
				dao.deleteDivToLocAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							div.setDivisionId(Integer.parseInt(values[i]));
							bean.setMasterDivisionTbl(div);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Divisions to Location");
				request.setAttribute("formBean",bean);	
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Divisions");
		}
		return mapping.findForward("success");
	}
	public ActionForward saveCampLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		MasterCampLocationTbl bean	=  	null;
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		TokenProcessor tp			=	TokenProcessor.getInstance();
		String genBy				=	user.getUserName()+"-";
		long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	    =	new java.util.Date(serverTime);
		
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		if(tp.isTokenValid(request,true)) {
			bean = new MasterCampLocationTbl();
			if(request.getParameter("campLocationCode")!=null && !request.getParameter("campLocationCode").equals("")){
				bean.setCampCode(request.getParameter("campLocationCode"));
			}else{
				bean.setCampCode("");
			}
			if(request.getParameter("campLocationDesc")!=null && !request.getParameter("campLocationDesc").equals("")){
				bean.setCampDescription(request.getParameter("campLocationDesc"));
			}else{
				bean.setCampDescription("");
			}
			bean.setGeneratedDate(resultdate);
			bean.setGeneratedBy(genBy);
			bean.setUpdatedBy(null);
			bean.setUpdatedDate(null);
			ArrayList<MasterCampLocationTbl> list	=  	dao.checkAvailableCampLoc(bean);
			if(list.size() == 0) {
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Camp Location Created Successfully");
					return mapping.findForward("success");
				}else{
					request.setAttribute("status","Failed to Create Camp Location");
					return mapping.findForward("success");
				}
	          }else{
				request.setAttribute("status","Camp Location Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
public ActionForward updateCampLocation(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);

		TokenProcessor tp			=	TokenProcessor.getInstance();
		MasterCampLocationTbl mdct  = new MasterCampLocationTbl();
				
		try {
			
			if(tp.isTokenValid(request,true)) {
			  if(request.getParameter("campId")!=null && !request.getParameter("campId").equals("")){			    	
				  mdct 	= (MasterCampLocationTbl)util.getObject("MasterCampLocationTbl", "campId", request.getParameter("campId"), 0, 0l);   
			  }
			 if(mdct!=null){
		        if(request.getParameter("campLocationDesc")!=null && !request.getParameter("campLocationDesc").equalsIgnoreCase("")) {
		    	  mdct.setCampDescription(request.getParameter("campLocationDesc"));
			    }
		          mdct.setUpdatedBy(genBy);
			      mdct.setUpdatedDate(resultdate);
				
			      ArrayList<MasterCampLocationTbl> list	=  	dao.checkAvailableCampLoc(mdct);
					if(list.size() == 0) {
					    boolean saveFlag					=	util.update(mdct);
						if(saveFlag) {
							request.setAttribute("status","Camp Location Updated Successfully");
							return mapping.findForward("success");
						}else{
							request.setAttribute("status","Failed To Update Camp Location");
							return mapping.findForward("success");
						}
			         }else{
						request.setAttribute("status","Camp Location Already Exist");
					}  
			 }
		      
		} else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
				}
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
public ActionForward displayCampLoc(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	String campId					=	 request.getParameter("campId");
	if(campId != null && campId != "") {
		ArrayList<MasterCampLocationTbl> list	=	dao.displayCampLoc(Integer.parseInt(campId));
		Iterator<MasterCampLocationTbl> it		=	list.iterator();
		while(it.hasNext()) {
			MasterCampLocationTbl vo			=	(MasterCampLocationTbl) it.next();
			request.setAttribute("formBean", vo);
			request.setAttribute("buttonText","update");
		}
	}
	return mapping.findForward("display");
}  
public ActionForward searchCampLoc(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	Collection<MasterCampLocationTbl> list			=	new ArrayList<MasterCampLocationTbl>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	String sEcho 									= 	param.sEcho;
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	long pageNo										=	0;
	if(param.iDisplayStart==0){
		pageNo										=	1;
	}else{
		pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchCampLoc(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho, null);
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
		int i=1;
		for(MasterCampLocationTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			row.add(new JsonPrimitive(i));//sno

			if(l.getCampId()!=null){
				row.add(new JsonPrimitive(l.getCampId()));//id
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getCampCode()!=null){
				row.add(new JsonPrimitive(l.getCampCode()));//code
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getCampDescription()!=null){
				row.add(new JsonPrimitive(l.getCampDescription()));//gen date
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedDate()!=null){
				row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));//gen date
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedBy()!=null){
				row.add(new JsonPrimitive(l.getGeneratedBy()));//gen by
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getUpdatedDate()!=null){
				row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));//update date
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getUpdatedBy()!=null){
				row.add(new JsonPrimitive(l.getUpdatedBy()));//update by
			}else{
				row.add(new JsonPrimitive(""));
			}
			data.add(row);
			i++;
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
	
}