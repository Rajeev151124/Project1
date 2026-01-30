package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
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
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class OTRequestDBAction extends DispatchAction {	
	Utility util 				= 	Utility.getInstance();
	OTRequestDAO requestDao		=	new OTRequestDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(OTRequestDBAction.class);
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");
	public ActionForward saveOTRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			HttpSession session				=	request.getSession(false);
			if(tp.isTokenValid(request,true)) {
				OtRequestDetailsTbl requestvo	=	(OtRequestDetailsTbl)form;
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				int year 						= 	Calendar.getInstance().get(Calendar.YEAR);			
				int count						=	0;	
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					String patientId				=	request.getParameter("patientId");
					PatientDetailsTbl   pat         =   new PatientDetailsTbl();
					pat.setPatientId(patientId);
					requestvo.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("bookingType")!=null && !request.getParameter("bookingType").equals("")){
					String bookingType				=	request.getParameter("bookingType");
					requestvo.setBookingType(bookingType);
				}
				if(request.getParameter("requestedDepartment")!=null && !request.getParameter("requestedDepartment").equals("")){
					String requestedDepartment		=	request.getParameter("requestedDepartment");
					MasterDepartmentTbl dept 		= 	new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(requestedDepartment));
					requestvo.setMasterDepartmentTblByReqDepartmentId(dept);
				}
				MasterBillHeadsTbl billHead	= null;
				if(request.getParameter("serviceGroup")!=null && !request.getParameter("serviceGroup").equals("")){
					billHead		=	new MasterBillHeadsTbl();
					billHead.setBillHeadsId(Long.parseLong(request.getParameter("serviceGroup")));
				}
				requestvo.setMasterBillHeadsTbl(billHead);
				if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
					String department				=	request.getParameter("department");
					MasterDepartmentTbl dept1		=	new MasterDepartmentTbl();
					dept1.setDeptId(Integer.parseInt(department));
					requestvo.setMasterDepartmentTblByDepartmentId(dept1);
				}
				if(request.getParameter("service")!=null && !request.getParameter("service").equals("")){
					MsMatServiceHeaderSpTbl serv 	= new MsMatServiceHeaderSpTbl();
					String service					=	request.getParameter("service"); 
					serv.setMaterialServiceSpId(service);
					requestvo.setMsMatServiceHeaderSpTbl(serv);
				}
				if(request.getParameter("surgeonName")!=null && !request.getParameter("surgeonName").equals("")){
					String surgeonName				=	request.getParameter("surgeonName");
					EmpDetailsTbl surgeon  			= 	new EmpDetailsTbl();
					surgeon.setEmployeeId(Long.parseLong(surgeonName));
					requestvo.setEmpDetailsTbl(surgeon);
				}
				if(request.getParameter("anesthetist")!=null && !request.getParameter("anesthetist").equals("")){
					String anesthetistName	   =	request.getParameter("anesthetist");//By Akshat
					EmpDetailsTbl anesthetist  = 	new EmpDetailsTbl();
					anesthetist.setEmployeeId(Long.parseLong(anesthetistName));
					requestvo.setEmpDetailsTblByAnesthesiologistId(anesthetist);
				}
				if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
//					String diagnosis			=	request.getParameter("diagnosis");//By Akshat
//					requestvo.setDiagnosis(diagnosis);
					String diagnosis =request.getParameter("diagnosis"); //ashok
                    String newcom=diagnosis.replaceAll("\n", "");
                    requestvo.setDiagnosis(newcom);
				}else {
					requestvo.setDiagnosis("");
				}
				if(request.getParameter("activityArea")!=null && !request.getParameter("activityArea").equals("")){
					String activityArea				=	request.getParameter("activityArea");
					MasterActivityAreaTbl activity  =   new MasterActivityAreaTbl();
					activity.setActivityAreaId(Integer.parseInt(activityArea));
					requestvo.setMasterActivityAreaTbl(activity);
				}
				if(request.getParameter("procedureDate")!=null && !request.getParameter("procedureDate").equals("")){
					String procedureDate			=	request.getParameter("procedureDate"); 
					SimpleDateFormat formatter 	 	= 	new SimpleDateFormat("dd/MM/yyyy");	
					requestvo.setReqDate(formatter.parse(procedureDate));
				}
				if(request.getParameter("procedureTime")!=null && !request.getParameter("procedureTime").equals("")){
					String procedureTime			=	request.getParameter("procedureTime");
					//Modified By Akshat
					String timeArr[]  = procedureTime.split(" ");//By Akshat
					if(timeArr[1].equalsIgnoreCase("pm")) {
						String ti[] = timeArr[0].split(":");
						int i	=	0;
						String stime	=	"";
						if(Integer.parseInt(ti[0])==12){
							i = Integer.parseInt(ti[0]);
							stime = (i+":"+ti[1]+":00").toString();
						}else{
							i = Integer.parseInt(ti[0])+12;
							stime = (i+":"+ti[1]+":00").toString();
						}
						requestvo.setReqTime(stime); 
					}else {
						String ti[] = timeArr[0].split(":");
						int i	=	0;
						String stime	=	"";
						if(Integer.parseInt(ti[0])==12){
							i	=	Integer.parseInt(ti[0])-12;
							stime = (i+":"+ti[1]+":00").toString();
						}else{
							if(Integer.parseInt(ti[0])<10){
								stime = ("0"+Integer.parseInt(ti[0])+":"+ti[1]+":00").toString();
							}else{
								stime = (ti[0]+":"+ti[1]+":00").toString();
							}
						}
						requestvo.setReqTime(stime); 
					}
				}
				if(request.getParameter("anesthesiaMethod")!=null && !request.getParameter("anesthesiaMethod").equals("")){
					String anesthesiaMethod			=	request.getParameter("anesthesiaMethod");
					requestvo.setAnesthesiaMethodId(anesthesiaMethod);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
//					String comments					=	request.getParameter("comments");
//					requestvo.setComments(comments);
					String comments =request.getParameter("comments"); //ashok
                    String newcom=comments.replaceAll("\n", "");
                    requestvo.setComments(newcom);
				}
				if(request.getParameter("specialInstruments")!=null && !request.getParameter("specialInstruments").equals("")){
//					String specialInstruments		=	request.getParameter("specialInstruments");	
//					requestvo.setSpecialInstrumentRequired(specialInstruments);
					String specialInstruments =request.getParameter("specialInstruments"); //ashok
                    String newcom=specialInstruments.replaceAll("\n", "");
                    requestvo.setSpecialInstrumentRequired(newcom);
				}else{
					requestvo.setSpecialInstrumentRequired("");
				}
				if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
					
					requestvo.setEstimatedTime(request.getParameter("endTime"));//by Akshat
				}
				requestvo.setStatus("Pending");
				
				count				=	requestDao.checkRequestDetails(requestvo);
				
				if(count>0) {			
					request.setAttribute("status","Record Already exists");
				} else {
					 String id = util.getCurrentRunningNumber(1037,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					 requestvo.setOtRequestId(id);
					 requestvo.setGeneratedBy(genBy);
					boolean flag	=	requestDao.saveOtRequest(requestvo);
					if(flag	==	true){
					   util.updateCurrentRunningNumber(1037,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);				
						request.setAttribute("status","Saved Successfully "+requestvo.getOtRequestId());				
					} else{
						request.setAttribute("status","Failed to save");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			log.error(e);	
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<OtRequestDetailsTbl> list	=	new ArrayList<OtRequestDetailsTbl>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	requestDao.searchOTSchedule(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(OtRequestDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				//OT Request Id
				if(l.getOtRequestId()!=null){
					row.add(new JsonPrimitive(l.getOtRequestId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Patient Id
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getPatientId()!=null){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				
//				if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMasterTitleTbl()!=null) {
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
//				}else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName() != null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
//				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName() != null && !l.getPatientDetailsTbl().getMiddleName().equals("")) {
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()));
//				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getLastName()));
//				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
//				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("")){
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
//				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("")){
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()));
//				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getLastName()!=null && !l.getPatientDetailsTbl().getLastName().equals("")){
//					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getLastName()));
//				} else {
//					row.add(new JsonPrimitive(""));
//				}
				//Patient Name
				String patname="";
				if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMasterTitleTbl()!=null && !l.getPatientDetailsTbl().getMasterTitleTbl().equals("")){
					patname=l.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("")){
					patname=patname+" "+l.getPatientDetailsTbl().getFirstName();
				}
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("")){
					patname=patname+" "+l.getPatientDetailsTbl().getMiddleName();
				}
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getLastName()!=null && !l.getPatientDetailsTbl().getLastName().equals("")){
					patname=patname+" "+l.getPatientDetailsTbl().getLastName();
				}
				row.add(new JsonPrimitive(patname));
				
				if(l.getMasterDepartmentTblByReqDepartmentId()!=null && l.getMasterDepartmentTblByReqDepartmentId().getDepartmentDesc()!=null){
					row.add(new JsonPrimitive(l.getMasterDepartmentTblByReqDepartmentId().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				String emps="";
				if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					emps=l.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getFirstName()!=null){
					emps=emps+" "+l.getEmpDetailsTbl().getFirstName();
				}
				if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getMiddleName()!=null){
					emps=emps+" "+l.getEmpDetailsTbl().getMiddleName();
				}
				if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getLastName()!=null){
					emps=emps+" "+l.getEmpDetailsTbl().getLastName();
				}
				row.add(new JsonPrimitive(emps));
				
				if(l.getReqDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getReqDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReqTime()!=null && l.getEstimatedTime()!=null){
					Date reqTime = sdfDate2.parse(l.getReqTime());
					Date estTime = sdfDate2.parse(l.getEstimatedTime());
					row.add(new JsonPrimitive(sdfDate2.format(reqTime) +"-"+ sdfDate2.format(estTime)));//Added By Ashok to show time in HH:MM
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
		    if(!response.isCommitted()){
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	*/
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		OtRequestDetailsTbl bean         =	  	new OtRequestDetailsTbl();		
		String otreqId  				 = 		request.getParameter("otreqId");
		bean							 =		requestDao.getDiaplayOtRequest(otreqId);
		request.setAttribute("requestVO",bean);		
		boolean schFlag					 =		requestDao.checkScheduling(otreqId);
		if(schFlag){
			request.setAttribute("disableUpdate","disableUpdate");
		}
		request.setAttribute("saveDisable","saveDisable");
		return mapping.findForward("display");		
	}
	public ActionForward updateOTRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				OtRequestDetailsTbl requestvo	=	(OtRequestDetailsTbl)form; 
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("otRequestId")!=null && !request.getParameter("otRequestId").equals("")){
					String otRequestId				=	request.getParameter("otRequestId");
					requestvo.setOtRequestId(otRequestId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					String patientId				=	request.getParameter("patientId");
					PatientDetailsTbl   pat         =   new PatientDetailsTbl();
					pat.setPatientId(patientId);
					requestvo.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("bookingType")!=null && !request.getParameter("bookingType").equals("")){
					String bookingType				=	request.getParameter("bookingType");
					requestvo.setBookingType(bookingType);
				}
				if(request.getParameter("requestedDepartment")!=null && !request.getParameter("requestedDepartment").equals("")){
					String requestedDepartment		=	request.getParameter("requestedDepartment");
					MasterDepartmentTbl dept 		= 	new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(requestedDepartment));
					requestvo.setMasterDepartmentTblByReqDepartmentId(dept);
				}
				if(request.getParameter("serviceGroup")!=null && !request.getParameter("serviceGroup").equals("")){
					String serviceGroup				=	request.getParameter("serviceGroup");//By Akshat
					MasterBillHeadsTbl billHead		=	new MasterBillHeadsTbl();
					billHead.setBillHeadsId(Long.parseLong(serviceGroup));
					requestvo.setMasterBillHeadsTbl(billHead);
				}
				if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
					String department				=	request.getParameter("department");
					MasterDepartmentTbl dept1		=	new MasterDepartmentTbl();
					dept1.setDeptId(Integer.parseInt(department));
					requestvo.setMasterDepartmentTblByDepartmentId(dept1);
				}
				if(request.getParameter("service")!=null && !request.getParameter("service").equals("")){
					MsMatServiceHeaderSpTbl serv 	= 	new MsMatServiceHeaderSpTbl();
					String service					=	request.getParameter("service"); 
					serv.setMaterialServiceSpId(service);
					requestvo.setMsMatServiceHeaderSpTbl(serv);
				}
				if(request.getParameter("surgeonName")!=null && !request.getParameter("surgeonName").equals("")){
					String surgeonName				=	request.getParameter("surgeonName");
					EmpDetailsTbl surgeon  			= 	new EmpDetailsTbl();
					surgeon.setEmployeeId(Long.parseLong(surgeonName));
					requestvo.setEmpDetailsTbl(surgeon);
				}
				if(request.getParameter("anesthetist")!=null && !request.getParameter("anesthetist").equals("")){
					String anesthetistName	   		=	request.getParameter("anesthetist");//By Akshat
					EmpDetailsTbl anesthetist  		= 	new EmpDetailsTbl();
					anesthetist.setEmployeeId(Long.parseLong(anesthetistName));
					requestvo.setEmpDetailsTblByAnesthesiologistId(anesthetist);
				}
				if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
//					String diagnosis				=	request.getParameter("diagnosis");//By Akshat
//					requestvo.setDiagnosis(diagnosis);
					String diagnosis =request.getParameter("diagnosis"); //ashok
                    String newcom=diagnosis.replaceAll("\n", "");
                    requestvo.setDiagnosis(newcom);
				}else {
					requestvo.setDiagnosis("");
				}
				if(request.getParameter("activityArea")!=null && !request.getParameter("activityArea").equals("")){
					String activityArea				=	request.getParameter("activityArea");
					MasterActivityAreaTbl activity  =   new MasterActivityAreaTbl();
					activity.setActivityAreaId(Integer.parseInt(activityArea));
					requestvo.setMasterActivityAreaTbl(activity);
				}
				if(request.getParameter("procedureDate")!=null && !request.getParameter("procedureDate").equals("")){
					String procedureDate			=	request.getParameter("procedureDate"); 
					SimpleDateFormat formatter 	 	= 	new SimpleDateFormat("dd/MM/yyyy");	
					requestvo.setReqDate(formatter.parse(procedureDate));
				}
				if(request.getParameter("procedureTime")!=null && !request.getParameter("procedureTime").equals("")){
					String procedureTime			=	request.getParameter("procedureTime");
					String timeArr[]  = procedureTime.split(" ");//By Akshat
					if(timeArr[1].equalsIgnoreCase("pm")) {
						String ti[] = timeArr[0].split(":");
						int i	=	0;
						String stime	=	"";
						if(Integer.parseInt(ti[0])==12){
							i = Integer.parseInt(ti[0]);
							stime = (i+":"+ti[1]+":00").toString();
						}else{
							i = Integer.parseInt(ti[0])+12;
							stime = (i+":"+ti[1]+":00").toString();
						}
						requestvo.setReqTime(stime); 
					}else {
						String ti[] = timeArr[0].split(":");
						int i	=	0;
						String stime	=	"";
						if(Integer.parseInt(ti[0])==12){
							i	=	Integer.parseInt(ti[0])-12;
							stime = (i+":"+ti[1]+":00").toString();
						}else{
							stime = (ti[0]+":"+ti[1]+":00").toString();
						}
						requestvo.setReqTime(stime); 
					}
				}
				if(request.getParameter("anesthesiaMethod")!=null && !request.getParameter("anesthesiaMethod").equals("")){
					String anesthesiaMethod			=	request.getParameter("anesthesiaMethod");
					requestvo.setAnesthesiaMethodId(anesthesiaMethod);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
//					String comments					=	request.getParameter("comments");
//					requestvo.setComments(comments);
					String comments =request.getParameter("comments"); //ashok
                    String newcom=comments.replaceAll("\n", "");
                    requestvo.setComments(newcom);
				}
				if(request.getParameter("specialInstruments")!=null && !request.getParameter("specialInstruments").equals("")){
//					String specialInstruments		=	request.getParameter("specialInstruments");	
//					requestvo.setSpecialInstrumentRequired(specialInstruments);
					String specialInstruments =request.getParameter("specialInstruments"); //ashok
                    String newcom=specialInstruments.replaceAll("\n", "");
                    requestvo.setSpecialInstrumentRequired(newcom);
				}else {
					requestvo.setSpecialInstrumentRequired("");	
				}
				if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
					requestvo.setEstimatedTime(request.getParameter("endTime"));//by Akshat
				}
				requestvo.setStatus("Pending");	
				requestvo.setGeneratedBy(genBy);
				requestvo.setUpdatedBy(genBy);
				boolean flag	=	util.update(requestvo);
				if(flag	==	true){			   			
					request.setAttribute("status"," Record Updated Successfully "+requestvo.getOtRequestId());				
				} else{
					request.setAttribute("status","Failed to Update");
				}		
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
	
}
