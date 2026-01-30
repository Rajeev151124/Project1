package com.cgsl.neura.medicalRecordTracking;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;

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

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.FileAvailableLocationTbl;
import com.cgsl.neura.bean.FileTrackingTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterFileLocationTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class MedicalRecordTrackingDBAction extends DispatchAction{
	org.apache.log4j.Logger log	=	Logger.getLogger(MedicalRecordTrackingDBAction.class);
	Utility util		=	Utility.getInstance();
	MedicalRecordTrackingDAO   dao = new MedicalRecordTrackingDAO();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveFileRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {	
		log.info("-----: saveRequest Method :-----"+LoginUserInfo.getUserInfo(request));
		FileTrackingTbl fileTrack = null;
		MasterFileLocationTbl mflocation = null;
		MasterFileLocationTbl mflocation2 = null;
		PatientDetailsTbl pat		     =	null;
		MasterDepartmentTbl department   =  null;
		EmpDetailsTbl 	doctor	=	null;
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		String fileCurrentloc = null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				date				=	new Date();
				cal 			= 	Calendar.getInstance();
				fileTrack = new FileTrackingTbl();
				mflocation = new MasterFileLocationTbl();
				mflocation2 = new MasterFileLocationTbl();
				 pat				=	new PatientDetailsTbl();
				 department		=   new MasterDepartmentTbl();
				 doctor			= new EmpDetailsTbl();
				 fileCurrentloc =   request.getParameter("fileAvailableLoc");
				 /*new start*/
				 String patientId	=	request.getParameter("patientId");
				 Integer requestedByLocation	=	Integer.parseInt(request.getParameter("requestedByLocation"));
				 Integer fileAvailableLocId		=  Integer.parseInt(request.getParameter("fileAvailableLocId"));
				 String status 	=  dao.getRecentStausofPatient(patientId,requestedByLocation,fileAvailableLocId);
				if(status!=null && (status.equals("request") ||  status.equals("issued")) ){
					request.setAttribute("status","File Request Already sent to "+fileCurrentloc+" ");	
				}else{
				 /*new end*/
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					fileTrack.setPatientDetailsTbl(pat);
				}if(request.getParameter("requestedByLocation")!=null && !request.getParameter("requestedByLocation").equals("")){
					mflocation.setFileLocationId(Integer.parseInt(request.getParameter("requestedByLocation")));
					fileTrack.setMasterFileLocationTblFromLocation(mflocation);
				}
				if(request.getParameter("fileAvailableLocId")!=null && !request.getParameter("fileAvailableLocId").equals("")){
					mflocation2.setFileLocationId(Integer.parseInt(request.getParameter("fileAvailableLocId")));
					fileTrack.setMasterFileLocationTblToLocation(mflocation2);
				}
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					department.setDeptId(Integer.parseInt(request.getParameter("deptId")));
					fileTrack.setMasterDepartmentTbl(department);
					
				}if(request.getParameter("consultingDoctor")!=null && !request.getParameter("consultingDoctor").equals("")){
					doctor.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					fileTrack.setEmpDetailsTbl(doctor);
				}
				if(request.getParameter("purpose")!=null && !request.getParameter("purpose").equals("")){
					fileTrack.setReason(request.getParameter("purpose"));
				}
				fileTrack.setStatus("request");
				HttpSession userSession	=	request.getSession(false);
				user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				genBy				=	user.getUserName()+"-";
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
				fileTrack.setFromGeneratedBy(genBy);
				fileTrack.setFromGeneratedDate(date);
				fileTrack.setFromGeneratedTime(cal.getTime());
				FileAvailableLocationTbl test = (FileAvailableLocationTbl)util.getObject("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId, 0, 0l);
                  if(test!=null && !test.equals("")){
                	  test.setTransferCheck("1");
                	  util.update(test);
                  }
				if(fileTrack!=null && !fileTrack.equals("")){
					util.save(fileTrack);
				}
				request.setAttribute("status","File Request sent to "+fileCurrentloc+" Successfully");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
		}finally{
			fileTrack = null;
			mflocation = null;
			pat		     =	null;
			department   =  null;
			doctor	=	null;
			user				=	null;
			genBy			=	"";
			date				=	null;
			cal 			= 	null;
		}
		
		return mapping.findForward("success");

	}
	
	
	public ActionForward searchForSecretaryWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchForSecretaryWL :-------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		//Integer locationId      = 	Integer.parseInt(request.getParameter("fileLocation"));
		Integer locationId		= 	0;
		if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
			locationId		= 	user.getMasterFileLocationTbl().getFileLocationId();
		}
		//Integer locationId      = 8;
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		String docName = "";
		Collection<FileTrackingTbl> list	=	new ArrayList<FileTrackingTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchWLForSecretary(fromDate, toDate,locationId, user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords=0; // total number of records (unfiltered)
		int iTotalDisplayRecords=0; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
		/*	JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);*/
			if(list!=null && list.size()>0){
				for (FileTrackingTbl ftrack : list) {
					//JsonArray row 	= 	new JsonArray();
					Integer fileAvailLocId =  dao.fileCurrentLocation(ftrack.getPatientDetailsTbl().getPatientId());
				//	if(fileAvailLocId!=null && !fileAvailLocId.equals(locationId) && (ftrack.getStatus().equals("issued") || ftrack.getStatus().equals("returned to MRD"))){
					if(fileAvailLocId!=null && !fileAvailLocId.equals(locationId) && (ftrack.getStatus().equals("returned to MRD") || ftrack.getStatus().equals("accepted") || ftrack.getStatus().equals("accepted and transfered"))){
						//
					}else{
						//iTotalRecords = iTotalRecords + 1;
						//iTotalDisplayRecords = iTotalDisplayRecords + 1;
						JsonArray row 	= 	new JsonArray();
					if(ftrack.getFileTrackingId()!=null && !ftrack.getFileTrackingId().equals("")){
						row.add(new JsonPrimitive(ftrack.getFileTrackingId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient id
					if(ftrack.getPatientDetailsTbl()!=null && ftrack.getPatientDetailsTbl().getPatientId()!=null && !ftrack.getPatientDetailsTbl().getPatientId().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient name
					if(ftrack.getPatientDetailsTbl()!=null &&ftrack.getPatientDetailsTbl().getFirstName()!=null && !ftrack.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getFirstName()+" "+ftrack.getPatientDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location id
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblFromLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location desc
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblFromLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to location id
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblToLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to location desc
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblToLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from gen by
					if(ftrack.getFromGeneratedBy()!=null && !ftrack.getFromGeneratedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getFromGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen by
					if(ftrack.getToGeneratedBy()!=null && !ftrack.getToGeneratedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//status
					/*if(ftrack.getStatus()!=null && !ftrack.getStatus().equals("")){
						if(locationId!=null &&  ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && locationId.equals(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId())){
							if(ftrack.getStatus().toString().equals("request")){
							row.add(new JsonPrimitive("requested by me"));
						   }else{
								row.add(new JsonPrimitive(ftrack.getStatus()));
							}
						}else{
							if(ftrack.getStatus().toString().equals("request")){
								row.add(new JsonPrimitive("requested by other"));
							 }else{
									row.add(new JsonPrimitive(ftrack.getStatus()));
							}
						}
					}else{
						row.add(new JsonPrimitive(""));
					}*/
					if(ftrack.getStatus()!=null && !ftrack.getStatus().equals("")){

						if(locationId!=null &&  ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && locationId.equals(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()) && ftrack.getStatus().toString().equals("request")){
						
							row.add(new JsonPrimitive("requested by me"));
					
						}else if(fileAvailLocId!=null && fileAvailLocId.equals(locationId) && locationId!=null &&  ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getFileLocationId()!=null && locationId.equals(ftrack.getMasterFileLocationTblToLocation().getFileLocationId()) && ftrack.getStatus().toString().equals("issued")){
							
								   row.add(new JsonPrimitive("issued by me")); 
							   
						}else{
							if(ftrack.getStatus().toString().equals("request")){
								row.add(new JsonPrimitive("requested by other"));
							 }else if(ftrack.getStatus().toString().equals("issued")){
									row.add(new JsonPrimitive("issued by other"));
							 }else{
									row.add(new JsonPrimitive(ftrack.getStatus()));
							}
						}
						
					}else{
						row.add(new JsonPrimitive(""));
					}
					//emp id
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getEmployeeId()!=null && !ftrack.getEmpDetailsTbl().getEmployeeId().equals("")){
						row.add(new JsonPrimitive(ftrack.getEmpDetailsTbl().getEmployeeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//first last middle name emp
					String genBy				=	"";
					
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getFirstName()!=null){
						genBy				=	ftrack.getEmpDetailsTbl().getFirstName();
					}
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getMiddleName()!=null){
						genBy				=	genBy+" "+ftrack.getEmpDetailsTbl().getMiddleName();
					}
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getLastName()!=null){
						genBy				=	genBy+" "+ftrack.getEmpDetailsTbl().getLastName();
					}
					
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getFirstName()!=null && !ftrack.getEmpDetailsTbl().getFirstName().equals("")){
							 row.add(new JsonPrimitive(genBy));
						}else{
							row.add(new JsonPrimitive(""));
						}
					
					/*if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getFirstName()!=null && !ftrack.getEmpDetailsTbl().getFirstName().equals("")){
						 row.add(new JsonPrimitive(ftrack.getEmpDetailsTbl().getFirstName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					*/
					//from gen time
					if(ftrack.getFromGeneratedTime()!=null && !ftrack.getFromGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getFromGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen time
					if(ftrack.getToGeneratedTime()!=null && !ftrack.getToGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}if(ftrack.getToGeneratedTime()!=null && !ftrack.getToGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					}
				}
				
			}
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchForSecretaryWL1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchForSecretaryWL1 :-------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Integer locationId		= 	0;
		ArrayList<FileTrackingTbl> list		= new ArrayList<FileTrackingTbl>();
		if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
			locationId		= 	user.getMasterFileLocationTbl().getFileLocationId();
		}
		ArrayList finalList = new ArrayList();
		Date fromDate			=	null;
		Date toDate				=	null;String reportCategory	=	"";
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}if(request.getParameter("reportCategory")!=null){
    		reportCategory=request.getParameter("reportCategory").trim();
    	}
		try{
		if(reportCategory.equals("IssuedByOther")){
			 list	=	dao.searchWLForSecretary1(fromDate, toDate,locationId);
		}
		if(reportCategory.equals("Accepted")){
			 list	=	dao.searchWLForSecretary1(fromDate, toDate,locationId);
		}
		request.setAttribute("reportCategory", reportCategory);
		request.setAttribute("secretaryList", list);
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		}catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
		return mapping.findForward("success");
		 
	}
	public enum ReportCategory {
		IssuedByOther,
		Accepted
	}
	public ActionForward fileIssue(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
	
			String fileTrackingId ="";
			String status="";
			String patientId = "";
			FileTrackingTbl fileTrack = null;
			//FileAvailableLocationTbl fileAvailable = null;
			UserProfilesTbl user				=	null;
			String genBy			=	"";
			Date date				=	null;
			Calendar cal 			= 	null;
			Integer fileAvailableLocation = 0;
			MasterFileLocationTbl mflocation = new MasterFileLocationTbl();
			HttpSession session		=	request.getSession(false);
			user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Integer locationId		= 	user.getMasterFileLocationTbl().getFileLocationId();
		
		try{
			date				=	new Date();
			cal 			= 	Calendar.getInstance();
			boolean saveflag	=	false;
			boolean saveflagAvailable	=	false;
			if(request.getParameter("fileTrackingId")!=null && !request.getParameter("fileTrackingId").equals("")){
				fileTrackingId = request.getParameter("fileTrackingId");
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId  =  request.getParameter("patientId");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status  =  request.getParameter("status");
			}
			Integer fileAvailLocId =  dao.fileCurrentLocation(patientId);
			boolean availFlag = true;
			if(fileAvailLocId!=null ){
				availFlag = true;
			}else{
				availFlag = false;
			}
			//fileAvailable = (FileAvailableLocationTbl)util.getObjectWithTwoConditions("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId,"","");
			if(availFlag==false || fileAvailLocId.equals(locationId)){
			fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
			//saveflag  =  dao.updateStatusToIssued(fileTrackingId,patientId,status);
		/*	fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();
			if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
				mflocation.setFileLocationId(fileAvailableLocation);
				fileAvailable.setMasterFileLocationTbl(mflocation);
			}*/
			
			fileTrack.setStatus("issued");
			//HttpSession userSession	=	request.getSession(false);
			//user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			genBy				=	user.getUserName()+"-";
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
			fileTrack.setToGeneratedBy(genBy);
			fileTrack.setToGeneratedDate(date);
			fileTrack.setToGeneratedTime(cal.getTime());
			/*fileAvailable.setGeneratedBy(genBy);
			fileAvailable.setGeneratedDate(cal.getTime());
			
			saveflagAvailable=util.update(fileAvailable);*/
			//if(saveflagAvailable){
			FileAvailableLocationTbl test = (FileAvailableLocationTbl)util.getObject("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId, 0, 0l);
            if(test!=null && !test.equals("")){
          	  test.setTransferCheck("1");
          	  util.update(test);
            }
			saveflag =  util.update(fileTrack);
			//}
			if(saveflag){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
			}
			}else{
				response.setContentType("text/html");
				response.getWriter().print("notIssued");
				PrintWriter out 	= 	response.getWriter();
				out.flush();
				
				if(!response.isCommitted()) {
					return mapping.findForward("success");
				} else {
					return null;
				}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}	
	
		request.setAttribute("status","Successfully updated");
		return mapping.findForward("success");
	}
	
	/*accept file start*/
	public ActionForward fileAccept(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		String fileTrackingId ="";
		String status="";
		String patientId = "";
		FileTrackingTbl fileTrack = null;
		FileAvailableLocationTbl fileAvailable = null;
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		Integer fileAvailableLocation = 0;
		MasterFileLocationTbl mflocation = new MasterFileLocationTbl();
		PatientDetailsTbl pat				=	new PatientDetailsTbl();
		try{
		date				=	new Date();
		cal 			= 	Calendar.getInstance();
		boolean saveflag	=	false;
		boolean updateFlag = false;
		//boolean saveflagAvailable	=	false;
		//boolean fileAvailableFlag 	= 	false;
		//boolean flag            = true;
		if(request.getParameter("fileTrackingId")!=null && !request.getParameter("fileTrackingId").equals("")){
			fileTrackingId = request.getParameter("fileTrackingId");
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId  =  request.getParameter("patientId");
			pat.setPatientId(request.getParameter("patientId"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status  =  request.getParameter("status");
		}
		HttpSession userSession	=	request.getSession(false);
		user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		genBy				=	user.getUserName()+"-";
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
		synchronized (this) {
			fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
			fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();
			FileAvailableLocationTbl test = (FileAvailableLocationTbl)util.getObject("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId, 0, 0l);
			if(test!=null){
				if(test.getTransferCheck()!=null) {//when two users at a time accept the same rec then this condtn is required
					if(test.getTransferCheck().equals("1")){
		          /*fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
					fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();*/
					if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
						mflocation.setFileLocationId(fileAvailableLocation);
						test.setMasterFileLocationTbl(mflocation);
				   }
					test.setTransferCheck("0");
					test.setGeneratedBy(genBy);
					test.setGeneratedDate(cal.getTime());
					test.setPatientDetailsTbl(pat);
					saveflag = util.update(test);
				}
			}
			}else{
				fileAvailable = new FileAvailableLocationTbl();
	          /*fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
				fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();*/
				if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
					mflocation.setFileLocationId(fileAvailableLocation);
					fileAvailable.setMasterFileLocationTbl(mflocation);
				}
				
				fileAvailable.setGeneratedBy(genBy);
				fileAvailable.setGeneratedDate(cal.getTime());
				fileAvailable.setPatientDetailsTbl(pat);
				//fileAvailable.setTransferFlag((byte)1);
				saveflag = util.save(fileAvailable);
			}
			if(saveflag){
				fileTrack.setStatus("accepted");
				fileTrack.setAcceptedBy(genBy);
				fileTrack.setAcceptedDate(date);
				fileTrack.setAcceptedTime(cal.getTime());
				updateFlag= util.update(fileTrack);
			}
		//fileAvailable = (FileAvailableLocationTbl)util.getObjectWithTwoConditions("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId,"","");
		/*if(fileAvailable==null || fileAvailable.equals("")){
			 
			fileAvailableFlag =true;
		}*/
		//flag=dao.checkFileLocationAvalabilty(patientId);
		//fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
		//saveflag  =  dao.updateStatusToIssued(fileTrackingId,patientId,status);
		/*fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();
		if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
			mflocation.setFileLocationId(fileAvailableLocation);
			fileAvailable.setMasterFileLocationTbl(mflocation);
		}*/
		
		/*fileTrack.setStatus("accepted");
		HttpSession userSession	=	request.getSession(false);
		user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		genBy				=	user.getUserName()+"-";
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
		fileTrack.setAcceptedBy(genBy);
		fileTrack.setAcceptedDate(date);
		fileTrack.setAcceptedTime(cal.getTime());*/
		/*fileAvailable.setGeneratedBy(genBy);
		fileAvailable.setGeneratedDate(cal.getTime());*/
	
		/*if(fileAvailableFlag){
			if(pat!=null && !pat.equals("")){
				fileAvailable.setPatientDetailsTbl(pat);
			}
			if(flag && avail==0){
			saveflagAvailable=util.save(fileAvailable);	
			avail=1;
			}	
			else{
				request.setAttribute("status", "For this patient medical record is accepted already");
			}
		}*//*else{
			saveflagAvailable=util.update(fileAvailable);
		}*/
		
		/*if(saveflagAvailable){
		saveflag =  util.update(fileTrack);
		}*/
		if(saveflag && updateFlag){
				response.setContentType("text/html");
				response.getWriter().print("success");
				PrintWriter out 	= 	response.getWriter();
				out.flush();
				if(!response.isCommitted()) {
					return mapping.findForward("success");
				} else {
					return null;
				}
		}else{
			response.setContentType("text/html"); 
			response.getWriter().print("Already Accepted");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		}
	
		
	}
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		request.setAttribute("status", "Failed to updated");
		return mapping.findForward("failure");
	}	

	
}
	/*accept file end*/
/*public ActionForward fileAcceptBatchWise(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		String fileTrackingId ="";
		String patientId = "";
		FileTrackingTbl fileTrack = null;
		FileAvailableLocationTbl fileAvailable = null;
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		Integer fileAvailableLocation = 0;
		MasterFileLocationTbl mflocation = new MasterFileLocationTbl();
		PatientDetailsTbl pat				=	new PatientDetailsTbl();
		String[] splited = null;
		String str="";
	try{
		date				=	new Date();
		cal 			= 	Calendar.getInstance();
		boolean saveflag	=	false;
		boolean saveflagAvailable	=	false;
		boolean fileAvailableFlag 	= 	false;
		if(request.getParameter("fileNo")!=null && !request.getParameter("fileNo").equals("")){
			fileTrackingId = request.getParameter("fileNo");
			 splited = fileTrackingId.split(",");
		}
		for(String st:splited){
		FileTrackingTbl ftt=(FileTrackingTbl)util.getObject("FileTrackingTbl", "fileTrackingId", st, 0, 0l);
		if(ftt!=null){
			 patientId=ftt.getPatientDetailsTbl().getPatientId();
			 pat.setPatientId(patientId);
		}
		fileAvailable = (FileAvailableLocationTbl)util.getObjectWithTwoConditions("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId,"","");
		if(fileAvailable==null || fileAvailable.equals("")){
			fileAvailable = new FileAvailableLocationTbl(); 
			fileAvailableFlag =true;
		}
		fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", st, "patientDetailsTbl.patientId", patientId);
		fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();
		if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
			mflocation.setFileLocationId(fileAvailableLocation);
			fileAvailable.setMasterFileLocationTbl(mflocation);
		}
		
		fileTrack.setStatus("accepted");
		HttpSession userSession	=	request.getSession(false);
		user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		genBy				=	user.getUserName()+"-";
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
		fileTrack.setAcceptedBy(genBy);
		fileTrack.setAcceptedDate(date);
		fileTrack.setAcceptedTime(cal.getTime());
		fileAvailable.setGeneratedBy(genBy);
		fileAvailable.setGeneratedDate(cal.getTime());
		if(fileAvailableFlag){
			if(pat!=null && !pat.equals("")){
				fileAvailable.setPatientDetailsTbl(pat);
			}
			saveflagAvailable=util.save(fileAvailable);	
		}else{
			saveflagAvailable=util.update(fileAvailable);
		}
		if(saveflagAvailable){
		saveflag =  util.update(fileTrack);
		}
		}
		if(saveflag){
			 str="File Successfully Accepted";
			    response.setContentType("text/html");
			
				response.getWriter().print(str);
			    PrintWriter out 				= 	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }	
			} else{
				  response.setContentType("text/html");
					str="Failed to Accept";
					response.getWriter().print(str);
				    PrintWriter out 				= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()){
				    	return mapping.findForward("failure");
				    } else {
				    	return null;
				    }	
			}
	
	}catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}

}*/
public ActionForward fileAcceptBatchWise(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception  {
		
		String fileTrackingId ="";
		String patientId = "";
		String status="";
		FileTrackingTbl fileTrack = null;
		FileAvailableLocationTbl fileAvailable = null;
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		Integer fileAvailableLocation = 0;
		MasterFileLocationTbl mflocation = new MasterFileLocationTbl();
		PatientDetailsTbl pat				=	new PatientDetailsTbl();
		String[] splited = null;
		String str="";
		String strmsg="";
		String success="";
		String s1="";
		String fail="";
		String f1="";
		int j=0;
		int i=0;
		String successval="";
		String failvalue="";
	try{
		date				=	new Date();
		cal 			= 	Calendar.getInstance();
		boolean saveflag	=	false;
		boolean updateFlag	=	false;
		//boolean saveflagAvailable	=	false;
	//	boolean fileAvailableFlag 	= 	false;
		if(request.getParameter("fileNo")!=null && !request.getParameter("fileNo").equals("")){
			fileTrackingId = request.getParameter("fileNo");
			 splited = fileTrackingId.split(",");
		}
		for(String st:splited){
			
		FileTrackingTbl ftt=(FileTrackingTbl)util.getObject("FileTrackingTbl", "fileTrackingId", st, 0, 0l);
		if(ftt!=null){
			 patientId=ftt.getPatientDetailsTbl().getPatientId();
			 pat.setPatientId(patientId);
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status  =  request.getParameter("status");
		}
		HttpSession userSession	=	request.getSession(false);
		user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		genBy				=	user.getUserName()+"-";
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
		synchronized (this) {
			fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", st, "patientDetailsTbl.patientId", patientId);

			//fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
			fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();
			FileAvailableLocationTbl test = (FileAvailableLocationTbl)util.getObject("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId, 0, 0l);
			
			if(test!=null){
				if(test.getTransferCheck()!=null) {//when two users at a time accept the same rec then this condtn is required
					if(test.getTransferCheck().equals("1")){
		          /*fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
					fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();*/
					if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
						mflocation.setFileLocationId(fileAvailableLocation);
						test.setMasterFileLocationTbl(mflocation);
				   }
					test.setTransferCheck("0");
					test.setGeneratedBy(genBy);
					test.setGeneratedDate(cal.getTime());
					test.setPatientDetailsTbl(pat);
					saveflag = util.update(test);
				}
			}
			}else{
				fileAvailable = new FileAvailableLocationTbl();
	          /*fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
				fileAvailableLocation = fileTrack.getMasterFileLocationTblFromLocation().getFileLocationId();*/
				if(fileAvailableLocation!=0 && fileAvailableLocation!=null && !fileAvailableLocation.equals("")){
					mflocation.setFileLocationId(fileAvailableLocation);
					fileAvailable.setMasterFileLocationTbl(mflocation);
				}
				
				fileAvailable.setGeneratedBy(genBy);
				fileAvailable.setGeneratedDate(cal.getTime());
				fileAvailable.setPatientDetailsTbl(pat);
				//fileAvailable.setTransferFlag((byte)1);
				saveflag = util.save(fileAvailable);
			}
			if(saveflag){
			successval	=successval+st+",";
				fileTrack.setStatus("accepted");
				fileTrack.setAcceptedBy(genBy);
				fileTrack.setAcceptedDate(date);
				fileTrack.setAcceptedTime(cal.getTime());
				updateFlag= util.update(fileTrack);
			}
			if(saveflag && updateFlag){
				
				if(i==0){
				strmsg="success";
				}
			    success	=strmsg+""+successval;
			    		//s1=success+"("+patientId+")";
			    i++;
				
		}else{
			 failvalue=failvalue+st+",";
			if(j==0){
			 strmsg="Already Accepted";
			}
			 fail=strmsg+""+failvalue;
			// f1=fail+"("+patientId+")";
			 j++;
		}
		}
		//str=success+"\n"+fail;
	}
		//return null;
		str=success+"\n"+fail;
			response.setContentType("text/html");
			response.getWriter().print(str);
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
	

	}	
	
	catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}

}
	public ActionForward cancelFileRequest (ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		String fileTrackingId ="";
		String cancelReason="";
		String patientId = "";
		FileTrackingTbl fileTrack = null;
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		try{
			date				=	new Date();
			cal 			= 	Calendar.getInstance();
			boolean saveflag	=	false;
			if(request.getParameter("fileTrackingId")!=null && !request.getParameter("fileTrackingId").equals("")){
				fileTrackingId = request.getParameter("fileTrackingId");
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId  =  request.getParameter("patientId");
			}
			if(request.getParameter("cancelReason")!=null && !request.getParameter("cancelReason").equals("")){
				cancelReason  =  request.getParameter("cancelReason");
			}
			fileTrack = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
			//saveflag  =  dao.updateStatusToIssued(fileTrackingId,patientId,status);
			
			fileTrack.setStatus("cancelled");
			fileTrack.setCancelledRemarks(cancelReason);
			HttpSession userSession	=	request.getSession(false);
			user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			genBy				=	user.getUserName()+"-";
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
			fileTrack.setCancelledBy(genBy);
			fileTrack.setCancelledDate(date);
			fileTrack.setCancelledTime(cal.getTime());
			
			saveflag =  util.update(fileTrack);
			if(saveflag){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	

	public ActionForward returnToMrd(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {	
		log.info("-----: returnToMrd Method :-----"+LoginUserInfo.getUserInfo(request));
		FileTrackingTbl fileTrack = null;
		FileTrackingTbl fileTrack2 = null;
		FileAvailableLocationTbl fileAvailable = null;
		MasterFileLocationTbl mflocation = null;
		MasterFileLocationTbl mflocation2 = null;
		PatientDetailsTbl pat		     =	null;
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		Integer fileAvailableLocation = 0;
		String fileTrackingId = "";
		String patientId = "";
		try{
				date				=	new Date();
				cal 			= 	Calendar.getInstance();
				boolean saveflagAvailable	=	false;
				boolean saveflag	=	false;
				fileTrack = new FileTrackingTbl();
				fileTrack2 = new FileTrackingTbl();
				mflocation = new MasterFileLocationTbl();
				mflocation2 = new MasterFileLocationTbl();
				 pat				=	new PatientDetailsTbl();
				 fileAvailable = (FileAvailableLocationTbl)util.getObjectWithTwoConditions("FileAvailableLocationTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"),"","");
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					fileTrack.setPatientDetailsTbl(pat);
					patientId = request.getParameter("patientId");

				}
				if(request.getParameter("fileTrackingId")!=null && !request.getParameter("fileTrackingId").equals("")){
					fileTrackingId = request.getParameter("fileTrackingId");
				}
					mflocation.setFileLocationId(50);
					fileTrack.setMasterFileLocationTblFromLocation(mflocation);
					fileAvailable.setMasterFileLocationTbl(mflocation);
				if(request.getParameter("fromLocationId")!=null && !request.getParameter("fromLocationId").equals("")){
					mflocation2.setFileLocationId(Integer.parseInt(request.getParameter("fromLocationId")));
					fileTrack.setMasterFileLocationTblToLocation(mflocation2);
				}
				fileTrack.setStatus("returned to MRD");
				if(request.getParameter("currentStatus")!=null && !request.getParameter("currentStatus").equals("")){
					if(request.getParameter("currentStatus").equals("accepted")){
						fileTrack2 = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
						fileTrack2.setStatus("accepted and transfered");
						util.update(fileTrack2);
					}
				 }
				HttpSession userSession	=	request.getSession(false);
				user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				genBy				=	user.getUserName()+"-";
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
				fileTrack.setToGeneratedBy(genBy);
				fileTrack.setToGeneratedDate(date);
				fileTrack.setToGeneratedTime(cal.getTime());
				fileTrack.setFromGeneratedBy(genBy);
				fileTrack.setFromGeneratedDate(date);
				fileTrack.setFromGeneratedTime(cal.getTime());
				fileAvailable.setGeneratedBy(genBy);
				fileAvailable.setGeneratedDate(cal.getTime());
				saveflagAvailable=util.update(fileAvailable);
				if(saveflagAvailable){
				if(fileTrack!=null && !fileTrack.equals("")){
					saveflag = util.save(fileTrack);
				
				}
				if(saveflag){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
			    }
				}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
		}finally{
			fileTrack = null;
			mflocation = null;
			pat		     =	null;
			user				=	null;
			genBy			=	"";
			date				=	null;
			cal 			= 	null;
		}
		
		return mapping.findForward("success");

	}
	
	public ActionForward fileTransferToOtherLocation(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {	
		log.info("-----: fileTransferToOtherLocation Method :-----"+LoginUserInfo.getUserInfo(request));
		FileTrackingTbl fileTrack = null;
		FileTrackingTbl fileTrack2 = null;
		//FileAvailableLocationTbl fileAvailable = null;
		MasterFileLocationTbl mflocation = null;
		MasterFileLocationTbl mflocation2 = null;
		PatientDetailsTbl pat		     =	null;
		EmpDetailsTbl edt                =  null;
		edt=new EmpDetailsTbl();
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		Integer fileAvailableLocation = 0;
		String fileTrackingId = "";
		String patientId ="";
		try{
				date				=	new Date();
				cal 			= 	Calendar.getInstance();
				boolean saveflagAvailable	=	false;
				boolean saveflag	=	false;
				fileTrack = new FileTrackingTbl();
				fileTrack2 = new FileTrackingTbl();
				
				mflocation = new MasterFileLocationTbl();
				mflocation2 = new MasterFileLocationTbl();
				 pat				=	new PatientDetailsTbl();
					HttpSession userSession	=	request.getSession(false);
					user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					genBy				=	user.getUserName()+"-";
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
				if(request.getParameter("fileTrackingId")!=null && !request.getParameter("fileTrackingId").equals("")){
					patientId = request.getParameter("patientId");
				}
				if(request.getParameter("fileTrackingId")!=null && !request.getParameter("fileTrackingId").equals("")){
						fileTrackingId = request.getParameter("fileTrackingId");
				}
				 if(request.getParameter("currentStatus")!=null && !request.getParameter("currentStatus").equals("")){
					if(request.getParameter("currentStatus").equals("issued by me")){
						fileTrack2 = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
						fileTrack2.setStatus("issueCancelled");
						fileTrack2.setCancelledBy(genBy);
						fileTrack2.setCancelledDate(date);
						fileTrack2.setCancelledTime(cal.getTime());
						util.update(fileTrack2);
					}if(request.getParameter("currentStatus").equals("accepted")){
						fileTrack2 = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", fileTrackingId, "patientDetailsTbl.patientId", patientId);
						fileTrack2.setStatus("accepted and transfered");
						FileAvailableLocationTbl test = (FileAvailableLocationTbl)util.getObject("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId, 0, 0l);
                        if(test!=null){
                        test.setTransferCheck("1");
                          util.update(test);
                        }
						util.update(fileTrack2);
					}
				 }
				 Long docId=0l;
				 FileTrackingTbl ft=(FileTrackingTbl)util.getObject("FileTrackingTbl", "fileTrackingId", fileTrackingId, 0, 0l);
				 if(ft.getEmpDetailsTbl()!=null && !ft.getEmpDetailsTbl().equals("")){
					 docId=ft.getEmpDetailsTbl().getEmployeeId();
				 }
				 if(docId!=null && !docId.equals("") && docId!=0){
					 edt.setEmployeeId(docId);
					 fileTrack.setEmpDetailsTbl(edt);
				 }
				// fileAvailable = (FileAvailableLocationTbl)util.getObjectWithTwoConditions("FileAvailableLocationTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"),"","");					
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					fileTrack.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("currentStatus")!=null && !request.getParameter("currentStatus").equals("") && request.getParameter("currentStatus").equals("issued by me")){
				if(request.getParameter("toLocationId")!=null && !request.getParameter("toLocationId").equals("")){
					mflocation2.setFileLocationId(Integer.parseInt(request.getParameter("toLocationId")));
					fileTrack.setMasterFileLocationTblToLocation(mflocation2);
				}
				}else{
					if(request.getParameter("fromLocationId")!=null && !request.getParameter("fromLocationId").equals("")){
						mflocation2.setFileLocationId(Integer.parseInt(request.getParameter("fromLocationId")));
						fileTrack.setMasterFileLocationTblToLocation(mflocation2);
					}	
				}
				if(request.getParameter("transferLocation")!=null && !request.getParameter("transferLocation").equals("")){
					mflocation.setFileLocationId(Integer.parseInt(request.getParameter("transferLocation")));
					fileTrack.setMasterFileLocationTblFromLocation(mflocation);
					//fileAvailable.setMasterFileLocationTbl(mflocation);
				}
				fileTrack.setStatus("issued");

				fileTrack.setToGeneratedBy(genBy);
				fileTrack.setToGeneratedDate(date);
				fileTrack.setToGeneratedTime(cal.getTime());
				fileTrack.setFromGeneratedBy(genBy);
				fileTrack.setFromGeneratedDate(date);
				fileTrack.setFromGeneratedTime(cal.getTime());
				//fileAvailable.setGeneratedBy(genBy);
				//fileAvailable.setGeneratedDate(cal.getTime());
				//saveflagAvailable=util.update(fileAvailable);
				//if(saveflagAvailable){
				if(fileTrack!=null && !fileTrack.equals("")){
					saveflag = util.save(fileTrack);
				}
				if(saveflag){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
			   // }
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
		}finally{
			fileTrack = null;
			mflocation = null;
			pat		     =	null;
			user				=	null;
			genBy			=	"";
			date				=	null;
			cal 			= 	null;
		}
		
		return mapping.findForward("success");

	}
	public ActionForward transferToOtherLocationInBatchWise(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {	
		log.info("-----: transferToOtherLocationInBatchWise Method :-----"+LoginUserInfo.getUserInfo(request));
		FileTrackingTbl fileTrack = null;
		FileTrackingTbl fileTrack2 = null;
		MasterFileLocationTbl mflocation = null;
		MasterFileLocationTbl mflocation2 = null;
		PatientDetailsTbl pat		     =	null;
		EmpDetailsTbl edt                =  null;
		edt=new EmpDetailsTbl();
		UserProfilesTbl user				=	null;
		String genBy			=	"";
		Date date				=	null;
		Calendar cal 			= 	null;
		String fileTrackingId = "";
		String patientId ="";
		String[] splited = null;
		String status="";
		String transferLocation="";
		String str="";
		try{
				date				=	new Date();
				cal 			= 	Calendar.getInstance();
				boolean saveflag	=	false;
				fileTrack = new FileTrackingTbl();
				fileTrack2 = new FileTrackingTbl();
				
				mflocation = new MasterFileLocationTbl();
				mflocation2 = new MasterFileLocationTbl();
				 pat				=	new PatientDetailsTbl();
					HttpSession userSession	=	request.getSession(false);
					user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					genBy				=	user.getUserName()+"-";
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
				
				if(request.getParameter("fileTrackingNumber")!=null && !request.getParameter("fileTrackingNumber").equals("")){
						fileTrackingId = request.getParameter("fileTrackingNumber");
						 splited = fileTrackingId.split(",");
				}
				transferLocation="50";
				for(String st:splited){
					FileTrackingTbl ftt=(FileTrackingTbl)util.getObject("FileTrackingTbl", "fileTrackingId", st, 0, 0l);
					if(ftt!=null){
						 patientId=ftt.getPatientDetailsTbl().getPatientId();
						 pat.setPatientId(patientId);
						 status=ftt.getStatus();
					}
				 if(status!=null && !status.equals("")){
					if(status.equals("accepted")){
						fileTrack2 = (FileTrackingTbl)util.getObjectWithTwoConditions("FileTrackingTbl", "fileTrackingId", st, "patientDetailsTbl.patientId", patientId);
						fileTrack2.setStatus("accepted and transfered");
						util.update(fileTrack2);
						FileAvailableLocationTbl test = (FileAvailableLocationTbl)util.getObject("FileAvailableLocationTbl", "patientDetailsTbl.patientId", patientId, 0, 0l);
                        if(test!=null){
                        test.setTransferCheck("1");
                          util.update(test);
                        }
					}
				 }
				 Long docId=0l;
				 FileTrackingTbl ft=(FileTrackingTbl)util.getObject("FileTrackingTbl", "fileTrackingId", st, 0, 0l);
				 if(ft.getEmpDetailsTbl()!=null && !ft.getEmpDetailsTbl().equals("")){
					 docId=ft.getEmpDetailsTbl().getEmployeeId();
				 }
				 if(docId!=null && !docId.equals("") && docId!=0){
					 edt.setEmployeeId(docId);
					 fileTrack.setEmpDetailsTbl(edt);
				 }
				if(patientId!=null && !patientId.equals("")){
					pat.setPatientId(patientId);
					fileTrack.setPatientDetailsTbl(pat);
				}
				if(status!=null && !status.equals("") && status.equals("issued by me")){
				if(request.getParameter("toLocationId")!=null && !request.getParameter("toLocationId").equals("")){
						mflocation2.setFileLocationId(Integer.parseInt(request.getParameter("toLocationId")));
						fileTrack.setMasterFileLocationTblToLocation(mflocation2);
					}	
				}else{
					if(request.getParameter("fromLocationId")!=null && !request.getParameter("fromLocationId").equals("")){
						mflocation2.setFileLocationId(Integer.parseInt(request.getParameter("fromLocationId")));
						fileTrack.setMasterFileLocationTblToLocation(mflocation2);
					}	
				}
				if(transferLocation!=null && !(transferLocation).equals("")){
					mflocation.setFileLocationId(Integer.parseInt(transferLocation));
					fileTrack.setMasterFileLocationTblFromLocation(mflocation);
				}
				fileTrack.setStatus("issued");

				fileTrack.setToGeneratedBy(genBy);
				fileTrack.setToGeneratedDate(date);
				fileTrack.setToGeneratedTime(cal.getTime());
				fileTrack.setFromGeneratedBy(genBy);
				fileTrack.setFromGeneratedDate(date);
				fileTrack.setFromGeneratedTime(cal.getTime());
				if(fileTrack!=null && !fileTrack.equals("")){
					saveflag = util.save(fileTrack);
				}
				}
				if(saveflag){
					 str="Successfully Transferred";
					    response.setContentType("text/html");
					
						response.getWriter().print(str);
					    PrintWriter out 				= 	response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
					    	return mapping.findForward("success");
					    } else {
					    	return null;
					    }	
					} else{
						  response.setContentType("text/html");
							str="Failed to transfer";
							response.getWriter().print(str);
						    PrintWriter out 				= 	response.getWriter();
						    out.flush();
						    if(!response.isCommitted()){
						    	return mapping.findForward("failure");
						    } else {
						    	return null;
						    }	
					}
			
			}catch (JsonIOException e) {
						util.printStackTraceMessage(e);
						log.error(e);
						response.setContentType("text/html");
						response.getWriter().print(e.getMessage());
						return mapping.findForward("failure");
					}
		finally{
			fileTrack = null;
			mflocation = null;
			pat		     =	null;
			user				=	null;
			genBy			=	"";
			date				=	null;
			cal 			= 	null;
		}

		}
		
		
	public ActionForward searchForMRDWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchForMRDWL :-------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		//Integer locationId      = 	Integer.parseInt(request.getParameter("fileLocation"));
		//Integer locationId		= 	user.getMasterFileLocationTbl().getFileLocationId();
		Integer locationId      = 50;
		Date fromDate			=	null;
		Date toDate				=	null;
		String patientId="";
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		if(patientId!=null && patientId.equals("")){
			patientId=request.getParameter("patientId");
		}
		Collection<FileTrackingTbl> list	=	new ArrayList<FileTrackingTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchWLForMRD(fromDate, toDate,patientId,locationId, user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for (FileTrackingTbl ftrack : list) {
					//JsonArray row 	= 	new JsonArray();
					Integer fileAvailLocId =  dao.fileCurrentLocation(ftrack.getPatientDetailsTbl().getPatientId());
					//if(fileAvailLocId!=null && !fileAvailLocId.equals(locationId) && (ftrack.getStatus().equals("issued") || ftrack.getStatus().equals("returned to MRD"))){
					if(fileAvailLocId!=null && !fileAvailLocId.equals(locationId) && (ftrack.getStatus().equals("accepted") || ftrack.getStatus().equals("returned to MRD"))){
						//
					}else{
						JsonArray row 	= 	new JsonArray();
					if(ftrack.getFileTrackingId()!=null && !ftrack.getFileTrackingId().equals("")){
						row.add(new JsonPrimitive(ftrack.getFileTrackingId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient id
					if(ftrack.getPatientDetailsTbl()!=null && ftrack.getPatientDetailsTbl().getPatientId()!=null && !ftrack.getPatientDetailsTbl().getPatientId().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient name
					if(ftrack.getPatientDetailsTbl()!=null &&ftrack.getPatientDetailsTbl().getFirstName()!=null && !ftrack.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getFirstName()+" "+ftrack.getPatientDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location id
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblFromLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location desc
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblFromLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to location id
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblToLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to location desc
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblToLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from gen by
					if(ftrack.getFromGeneratedBy()!=null && !ftrack.getFromGeneratedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getFromGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen by
					if(ftrack.getToGeneratedBy()!=null && !ftrack.getToGeneratedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//status
					if(ftrack.getStatus()!=null && !ftrack.getStatus().equals("")){

						if(locationId!=null &&  ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && locationId.equals(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()) && ftrack.getStatus().toString().equals("request")){
						
							row.add(new JsonPrimitive("requested by me"));
					
						}else if(locationId!=null &&  ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getFileLocationId()!=null && locationId.equals(ftrack.getMasterFileLocationTblToLocation().getFileLocationId()) && ftrack.getStatus().toString().equals("issued")){
							
								   row.add(new JsonPrimitive("issued by me")); 
							   
						}else{
							if(ftrack.getStatus().toString().equals("request")){
								row.add(new JsonPrimitive("requested by other"));
							 }else if(ftrack.getStatus().toString().equals("issued")){
									row.add(new JsonPrimitive("issued by other"));
							 }else{
									row.add(new JsonPrimitive(ftrack.getStatus()));
							}
						}
						
					}else{
						row.add(new JsonPrimitive(""));
					}
					//emp id
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getEmployeeId()!=null && !ftrack.getEmpDetailsTbl().getEmployeeId().equals("")){
						row.add(new JsonPrimitive(ftrack.getEmpDetailsTbl().getEmployeeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//first name emp
                    String genBy				=	"";
					
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getFirstName()!=null){
						genBy				=	ftrack.getEmpDetailsTbl().getFirstName();
					}
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getMiddleName()!=null){
						genBy				=	genBy+" "+ftrack.getEmpDetailsTbl().getMiddleName();
					}
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getLastName()!=null){
						genBy				=	genBy+" "+ftrack.getEmpDetailsTbl().getLastName();
					}
					
					if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getFirstName()!=null && !ftrack.getEmpDetailsTbl().getFirstName().equals("")){
							 row.add(new JsonPrimitive(genBy));
						}else{
							row.add(new JsonPrimitive(""));
						}
				/*	if(ftrack.getEmpDetailsTbl()!=null && ftrack.getEmpDetailsTbl().getFirstName()!=null && !ftrack.getEmpDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ftrack.getEmpDetailsTbl().getFirstName()));
					}else{
						row.add(new JsonPrimitive(""));
					}*/
					//from gen time
					if(ftrack.getFromGeneratedTime()!=null && !ftrack.getFromGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getFromGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen time
					if(ftrack.getToGeneratedTime()!=null && !ftrack.getToGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					}
				}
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchFileTrackingForPatient(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchForMRDWL :-------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String patientId 		= 	request.getParameter("patientId");
		Integer locationId      = 50;
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		
		Collection<FileTrackingTbl> list	=	new ArrayList<FileTrackingTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFileTrackingForPatient(patientId, user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for (FileTrackingTbl ftrack : list) {
					//JsonArray row 	= 	new JsonArray();
				//	Integer fileAvailLocId =  dao.fileCurrentLocation(ftrack.getPatientDetailsTbl().getPatientId());
					JsonArray row 	= 	new JsonArray();
					if(ftrack.getFileTrackingId()!=null && !ftrack.getFileTrackingId().equals("")){
						row.add(new JsonPrimitive(ftrack.getFileTrackingId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient id
					if(ftrack.getPatientDetailsTbl()!=null && ftrack.getPatientDetailsTbl().getPatientId()!=null && !ftrack.getPatientDetailsTbl().getPatientId().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient name
					if(ftrack.getPatientDetailsTbl()!=null &&ftrack.getPatientDetailsTbl().getFirstName()!=null && !ftrack.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getFirstName()+" "+ftrack.getPatientDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}


					//to location id
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblToLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to location desc
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblToLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location id
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblFromLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location desc
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblFromLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//reason
					if(ftrack.getReason()!=null && !ftrack.getReason().equals("")){
						row.add(new JsonPrimitive(ftrack.getReason()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen by
					if(ftrack.getToGeneratedBy()!=null && !ftrack.getToGeneratedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen time
					if(ftrack.getToGeneratedTime()!=null && !ftrack.getToGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//accepted by
					if(ftrack.getAcceptedBy()!=null && !ftrack.getAcceptedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getAcceptedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen time
					if(ftrack.getAcceptedTime()!=null && !ftrack.getAcceptedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getAcceptedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
			
					data.add(row);
				
				}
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//Report
	/*
	public ActionForward searchFileTrackingReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchForMRDWL :-------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		//String patientId 		= 	request.getParameter("patientId");
		Integer locationId      = 50;
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		
		Collection<FileTrackingTbl> list	=	new ArrayList<FileTrackingTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFileTrackingReport(fromDate, toDate,user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int serialNo =0;
			if(list!=null && list.size()>0){
				for (FileTrackingTbl ftrack : list) {
					//JsonArray row 	= 	new JsonArray();
				//	Integer fileAvailLocId =  dao.fileCurrentLocation(ftrack.getPatientDetailsTbl().getPatientId());
					JsonArray row 	= 	new JsonArray();
					if(ftrack.getFileTrackingId()!=null && !ftrack.getFileTrackingId().equals("")){
						row.add(new JsonPrimitive(ftrack.getFileTrackingId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					serialNo = serialNo+1;
					row.add(new JsonPrimitive(serialNo));
					//patient id
					if(ftrack.getPatientDetailsTbl()!=null && ftrack.getPatientDetailsTbl().getPatientId()!=null && !ftrack.getPatientDetailsTbl().getPatientId().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient name
					if(ftrack.getPatientDetailsTbl()!=null &&ftrack.getPatientDetailsTbl().getFirstName()!=null && !ftrack.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ftrack.getPatientDetailsTbl().getFirstName()+" "+ftrack.getPatientDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen time
					if(ftrack.getToGeneratedTime()!=null && !ftrack.getToGeneratedTime().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedTime().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}

					//to location id
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblToLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to location desc
					if(ftrack.getMasterFileLocationTblToLocation()!=null && ftrack.getMasterFileLocationTblToLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblToLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblToLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location id
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()!=null && !ftrack.getMasterFileLocationTblFromLocation().getFileLocationId().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getFileLocationId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from location desc
					if(ftrack.getMasterFileLocationTblFromLocation()!=null && ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()!=null && !ftrack.getMasterFileLocationTblFromLocation().getLocationDesc().equals("")){
						row.add(new JsonPrimitive(ftrack.getMasterFileLocationTblFromLocation().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//reason
					if(ftrack.getReason()!=null && !ftrack.getReason().equals("")){
						row.add(new JsonPrimitive(ftrack.getReason()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to gen by
					if(ftrack.getToGeneratedBy()!=null && !ftrack.getToGeneratedBy().equals("")){
						row.add(new JsonPrimitive(ftrack.getToGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
			
					data.add(row);
				
				}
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}*/
	public ActionForward searchFileTrackingReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchFileTrackingReport :-------"+LoginUserInfo.getUserInfo(request));
	//	HttpSession session		=	request.getSession(false);
	//	UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		try{
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		ArrayList FileTrackingReportList = null;
		FileTrackingReportList  =	dao.searchFileTrackingReport(fromDate, toDate);
		request.setAttribute("FileTrackingReportList", FileTrackingReportList);
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
