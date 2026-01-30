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
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CathLabRequestDetailsTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EndoscopyRequestDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class EndoScopyRequestDBAction extends DispatchAction {	
	Utility util 				= 	Utility.getInstance();
	EndoScopyRequestDAO requestDao		=	new EndoScopyRequestDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(EndoScopyRequestDBAction.class);
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	public ActionForward saveEndoRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			HttpSession session				=	request.getSession(false);
			if(tp.isTokenValid(request,true)) {
				EndoscopyRequestDetailsTbl requestvo	=	(EndoscopyRequestDetailsTbl)form;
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
				PatientDetailsTbl   pat         =   null;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat         =   new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				requestvo.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl episode	=	 null;
				if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(request.getParameter("episodeID"));
				}
				requestvo.setEpisodeDetailsTbl(episode);
				if(request.getParameter("bookingType")!=null && !request.getParameter("bookingType").equals("")){
					String bookingType				=	request.getParameter("bookingType");
					requestvo.setBookingType(bookingType);
				}
				/*if(request.getParameter("serviceGroup")!=null && !request.getParameter("serviceGroup").equals("")){
					String serviceGroup				=	request.getParameter("serviceGroup");//By Akshat
					MasterBillHeadsTbl billHead		=	new MasterBillHeadsTbl();
					billHead.setBillHeadsCode(serviceGroup);
					//billHead.setBillHeadsId(Long.parseLong(serviceGroup));
					requestvo.setMasterBillHeadsTbl(billHead);
				}*/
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
				EmpDetailsTbl surgeon1  			= null;
				if(request.getParameter("surgeonNameS1")!=null && !request.getParameter("surgeonNameS1").equals("")){
					String surgeonName1				=	request.getParameter("surgeonNameS1");
					surgeon1  			= 	new EmpDetailsTbl();
					surgeon1.setEmployeeId(Long.parseLong(surgeonName1));
				}
				requestvo.setEmpDetailsTblAddSurgeon1(surgeon1);
				EmpDetailsTbl surgeon2  			= null;
				if(request.getParameter("surgeonNameS2")!=null && !request.getParameter("surgeonNameS2").equals("")){
					String surgeonName2				=	request.getParameter("surgeonNameS2");
					surgeon2  			= 	new EmpDetailsTbl();
					surgeon2.setEmployeeId(Long.parseLong(surgeonName2));
				}
				requestvo.setEmpDetailsTblAddSurgeon2(surgeon2);
				if(request.getParameter("anesthetist")!=null && !request.getParameter("anesthetist").equals("")){
					String anesthetistName	   =	request.getParameter("anesthetist");
					EmpDetailsTbl anesthetist  = 	new EmpDetailsTbl();
					anesthetist.setEmployeeId(Long.parseLong(anesthetistName));
					requestvo.setEmpDetailsTblByAnesthesiologistId(anesthetist);
				}
				String diagnosis	=	"";
				if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
					diagnosis			=	request.getParameter("diagnosis").toString();
				}
				requestvo.setDiagnosis(diagnosis);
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
							stime = ("0"+i+":"+ti[1]+":00").toString();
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
							stime = ("0"+i+":"+ti[1]+":00").toString();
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
				String anesthesiaMethod	=	"";
				if(request.getParameter("anesthesiaMethod")!=null && !request.getParameter("anesthesiaMethod").equals("")){
					anesthesiaMethod			=	request.getParameter("anesthesiaMethod").toString();
				}
				requestvo.setAnesthesiaMethodId(anesthesiaMethod);
				String comments		=	"";
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments					=	request.getParameter("comments").toString();
				}
				requestvo.setComments(comments);
				String specialInstruments	=	"";
				if(request.getParameter("specialInstruments")!=null && !request.getParameter("specialInstruments").equals("")){
					specialInstruments		=	request.getParameter("specialInstruments").toString();	
				}
				requestvo.setSpecialInstrumentRequired(specialInstruments);
				if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
					String eti[] = request.getParameter("endTime").split(":");
					String etime	=	"";
					if(eti[0].length()<2){
						etime = ("0"+Integer.parseInt(eti[0])+":"+eti[1]+":00").toString();
					}
					if(etime!=null && !etime.equals("")){
						requestvo.setEstimatedTime(etime);
					}else{
						requestvo.setEstimatedTime(request.getParameter("endTime"));
					}
					
				}
				requestvo.setStatus("Booked");
				count				=	requestDao.checkRequestDetails(requestvo);
				if(count>0) {			
					request.setAttribute("status","Record Already exists");
				} else {
					//String id = util.getCurrentRunningNumber(2374,year,user.getMasterServiceEntityTbl().getServiceEntityId());//for production and QC only
				//	String id = util.getCurrentRunningNumber(2385,year,user.getMasterServiceEntityTbl().getServiceEntityId());//for development only
					String id = util.getCurrentRunningNumber(2716,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					 requestvo.setEndoRequestId(id);
					 requestvo.setGeneratedBy(genBy);
					 requestvo.setGeneratedDate(new java.util.Date(System.currentTimeMillis()));
					boolean flag	=	requestDao.saveOtRequest(requestvo);
					if(flag	==	true){
						//util.updateCurrentRunningNumber(2374,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);//for production and QC only
					//	util.updateCurrentRunningNumber(2385,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);//for development only
						util.updateCurrentRunningNumber(2716,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("status","Saved Successfully "+requestvo.getEndoRequestId());	
					}else{
						request.setAttribute("status","Failed to save");
					}
				}
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);	
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
		Collection<EndoscopyRequestDetailsTbl> list	=	new ArrayList<EndoscopyRequestDetailsTbl>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf2 = new SimpleDateFormat("hh:mm a");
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
		EntityWithPageCount ep	=	requestDao.searchEndoSchedule(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(EndoscopyRequestDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				//OT Request Id
				if(l.getEndoRequestId() !=null){
					row.add(new JsonPrimitive(l.getEndoRequestId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Patient Name
				if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName() != null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName() != null && !l.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getLastName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getLastName()!=null && !l.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//age
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getDob()!=null){
					row.add(new JsonPrimitive(util.convertDatetoAge(sdf.format(l.getPatientDetailsTbl().getDob()))));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Patient Id
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getPatientId()!=null){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//EpisodeId
				if(l.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Doctor name
				if(l.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(util.getDoctorFullName(l.getEmpDetailsTbl())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Procedure name
				if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReqDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getReqDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReqTime()!=null && l.getEstimatedTime()!=null){
					Date reqTime = sdf1.parse(l.getReqTime());
					Date estTime  = sdf1.parse(l.getEstimatedTime());
					
					row.add(new JsonPrimitive(sdf2.format(reqTime)+"-"+sdf2.format(estTime)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDiagnosis()!=null){
					row.add(new JsonPrimitive(l.getDiagnosis()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getComments()!=null){
					row.add(new JsonPrimitive(l.getComments()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getStatus()!=null){
					row.add(new JsonPrimitive(l.getStatus()));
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
		
		EndoscopyRequestDetailsTbl bean         =	  	new EndoscopyRequestDetailsTbl();		
		String otreqId  				 = 		request.getParameter("otreqId");
		
		bean							 =		requestDao.getDiaplayEndoRequest(otreqId);
		request.setAttribute("requestVO",bean);		
		//OtShedulingTbl otRequestDetailsTbl
		boolean schFlag					 =		false;
		//boolean schFlag					 =		requestDao.checkScheduling(otreqId);
		if(schFlag){
			request.setAttribute("disableUpdate","disableUpdate");
		}
		request.setAttribute("saveDisable","saveDisable");
		return mapping.findForward("display");		
	}
	public ActionForward updateEndoRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				EndoscopyRequestDetailsTbl requestvo	=	(EndoscopyRequestDetailsTbl)form; 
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
				int count						=	0;	
				if(request.getParameter("otRequestId")!=null && !request.getParameter("otRequestId").equals("")){
					String otRequestId				=	request.getParameter("otRequestId");
					requestvo.setEndoRequestId(otRequestId);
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
				EpisodeDetailsTbl episode	=	 null;
				if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(request.getParameter("episodeID"));
				}
				requestvo.setEpisodeDetailsTbl(episode);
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
				EmpDetailsTbl surgeon1  			= null;
				if(request.getParameter("surgeonNameS1")!=null && !request.getParameter("surgeonNameS1").equals("")){
					String surgeonName1				=	request.getParameter("surgeonNameS1");
					surgeon1  			= 	new EmpDetailsTbl();
					surgeon1.setEmployeeId(Long.parseLong(surgeonName1));
				}
				requestvo.setEmpDetailsTblAddSurgeon1(surgeon1);
				EmpDetailsTbl surgeon2  			= null;
				if(request.getParameter("surgeonNameS2")!=null && !request.getParameter("surgeonNameS2").equals("")){
					String surgeonName2				=	request.getParameter("surgeonNameS2");
					surgeon2  			= 	new EmpDetailsTbl();
					surgeon2.setEmployeeId(Long.parseLong(surgeonName2));
				}
				requestvo.setEmpDetailsTblAddSurgeon2(surgeon2);
				if(request.getParameter("anesthetist")!=null && !request.getParameter("anesthetist").equals("")){
					String anesthetistName	   		=	request.getParameter("anesthetist");//By Akshat
					EmpDetailsTbl anesthetist  		= 	new EmpDetailsTbl();
					anesthetist.setEmployeeId(Long.parseLong(anesthetistName));
					requestvo.setEmpDetailsTblByAnesthesiologistId(anesthetist);
				}
				String diagnosis	=	"";
				if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
					diagnosis				=	request.getParameter("diagnosis").toString();
				}
				requestvo.setDiagnosis(diagnosis);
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
							stime = ("0"+i+":"+ti[1]+":00").toString();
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
							stime = ("0"+i+":"+ti[1]+":00").toString();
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
				String anesthesiaMethod	=	"";
				if(request.getParameter("anesthesiaMethod")!=null && !request.getParameter("anesthesiaMethod").equals("")){
					anesthesiaMethod			=	request.getParameter("anesthesiaMethod").toString();
				}
				requestvo.setAnesthesiaMethodId(anesthesiaMethod);
				String comments	=	"";
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments					=	request.getParameter("comments").toString();
				}
				requestvo.setComments(comments);
				String specialInstruments	=	"";
				if(request.getParameter("specialInstruments")!=null && !request.getParameter("specialInstruments").equals("")){
					specialInstruments		=	request.getParameter("specialInstruments").toString();	
				}
				requestvo.setSpecialInstrumentRequired(specialInstruments);	
				if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
					String eti[] = request.getParameter("endTime").split(":");
					String etime	=	"";
					if(eti[0].length()<2){
						etime = ("0"+Integer.parseInt(eti[0])+":"+eti[1]+":00").toString();
					}
					if(etime!=null && !etime.equals("")){
						requestvo.setEstimatedTime(etime);
					}else{
						requestvo.setEstimatedTime(request.getParameter("endTime"));
					}
				}
				requestvo.setStatus("Booked");	
				requestvo.setGeneratedBy(genBy);
				requestvo.setGeneratedDate(new java.util.Date(System.currentTimeMillis()));
				boolean flag	=	util.update(requestvo);
				if(flag	==	true){			   			
					request.setAttribute("status"," Record Updated Successfully "+requestvo.getEndoRequestId());				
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
	
	/*
	public ActionForward changeRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		ArrayList list=new ArrayList();
		String s="";
		OTRequestVO requestvo=(OTRequestVO)form;
		String id=request.getParameter("otRequestId");
		requestvo.setOtRequestId(id);
		String s3=request.getParameter("hour");
		String s1=request.getParameter("min");
		String s2=s3.concat(":")+s1;
		requestvo.setEstimatedTime(s2);
		
	
		String pStartTime = requestvo.getProcedureTime();
		String timeArr[] = pStartTime.split(" ");
		if(timeArr[1].equalsIgnoreCase("pm")){
			String ti[] = timeArr[0].split(":");
			int i = Integer.parseInt(ti[0])+12;
			String stime = ""+i+":"+ti[1]+":00";
			
			requestvo.setProcedureTime(stime); 
		}
		else{
			String ti[] = timeArr[0].split(":");
			String stime = ""+ti[0]+":"+ti[1]+":00";
			
			requestvo.setProcedureTime(stime); 
		}

		String username="";
		HttpSession userSession=request.getSession(false);
		if(userSession.getAttribute("LoginUser")!=null){
		  username=userSession.getAttribute("LoginUser").toString();
		  requestvo.setGeneratedBy(username);
		}

//		Start Before Update
		ArrayList oldList=new ArrayList();
		ArrayList newList=new ArrayList();
		String documentID=id;
			 
		oldList = util.getValuesByTableName("tbl_ot_request_details","OT_Request_ID",documentID);

//		End Before Update	---  	Calling update method Start
		requestDao.updateRequest(requestvo);

//		Ending update method   ---  	 Start After Update			
		newList = util.getValuesByTableName("tbl_ot_request_details","OT_Request_ID",documentID);
		ArrayList updateList=new ArrayList();
		String header="";
		int length=0;

		if(oldList.size()>=newList.size())
			length=oldList.size();
		if(oldList.size()<newList.size())
			length=newList.size();
		for(int j=0;j<length;j++){
			ArrayList oldtableList=(ArrayList)oldList.get(j);
			ArrayList newtableList=(ArrayList)newList.get(j);
			for(int k=0;k<newtableList.size();k++){
				header="'OTRQ','"+documentID+"','"+util.getCurrentDate()+"','"+util.getCurrentTime()+"','"+requestvo.getGeneratedBy()+"'";
				if(oldtableList.get(0).equals(newtableList.get(0))){
					if(!oldtableList.get(k).equals(newtableList.get(k))){
						String spliting[]=String.valueOf(newtableList.get(k)).split("#");
						System.out.print("Not Equal Header"+String.valueOf(newtableList.get(k)));
                              
						String detailDesc=(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
						updateList.add(detailDesc);
					}
				}
				else{
					String detailDesc=(oldtableList.get(k)).toString()+"#delete#"+documentID+"#Delete";	 
					updateList.add(detailDesc);
				}
			}
		}
		if(updateList.size()>0)
			util.updateAudit(header,updateList);
//					 End After Update	
		
		s="U";
		request.setAttribute("status",s);
		
		return mapping.findForward("success");
	}	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		resetDetails(request);
		return mapping.findForward("success");
	}
	private void resetDetails(HttpServletRequest request) {	
		request.setAttribute("requestVO", null);
		request.setAttribute("searchVO",null);
	}*/
	public ActionForward searchEndoWl(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		JQueryDataTableParamModel param = DataTablesParamUtility.getParam(request);

		for (int i = 0; i < param.iColumns; i++) {
		    String columnSearch = request.getParameter("sSearch_" + i);
		    
		    if (columnSearch != null && !columnSearch.isEmpty()) {
		    	// Replace '|' with ',' and remove special characters except space, ',', '@', ';', ':', '?', '&', '!'
		    	columnSearch = columnSearch.replaceAll("\\|", ",").replaceAll("[^a-zA-Z0-9 ,@;:?&!()/]", "");

		    	// Remove '(' symbol from the first index if it exists
		    	if (columnSearch.length() > 0 && columnSearch.charAt(0) == '(') {
		    	    columnSearch = columnSearch.substring(1);
		    	}

		    	// Remove ')' symbol from the last index if it exists
		    	if (columnSearch.length() > 0 && columnSearch.charAt(columnSearch.length() - 1) == ')') {
		    	    columnSearch = columnSearch.substring(0, columnSearch.length() - 1);
		    	}


		    	// Check if param.sSearch already has a value
		    	if (param.sSearch != null && !param.sSearch.isEmpty()) {
		    	    param.sSearch += "," + columnSearch; // Append with a space separator
		    	} else {
		    	    param.sSearch = columnSearch; // Assign the new value if empty
		    	}

		    }
		}
		
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	requestDao.searchEndoWl(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				//OT Request Id
				if(l.length>0 && l[0] !=null){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Patient Name
				if(l.length>1 && l[1] !=null){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Age
				if(l.length>2 && l[2] !=null){
					String age	=	util.convertDatetoAge(sdf.format((Date)l[2]));
					int age3=0;
					int age4=0;
					int age5=0;
					if(age.contains("Yrs")){
						String age2[]= age.split("Yrs");
						age3=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age3+"Y"));
					}else if(age.contains("Yr")){
						String age2[]= age.split("Yr");
						age3=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age3+"Y"));
					}else if(age.contains("Mons")){
						String age2[]= age.split("Mons");
						age4=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age4+"M"));
					}else if(age.contains("Mon")){
						String age2[]= age.split("Mon");
						age4=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age4+"M"));
					}else if(age.contains("Days")){
						String age2[]= age.split("Days");
						age5=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age5+"D"));
					}else if(age.contains("Day")){
						String age2[]= age.split("Day");
						age5=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age5+"D"));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}	
				/*row.add(new JsonPrimitive(util.convertDatetoAge(sdf.format(l[2]))));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				//gender
				if(l.length>3 && l[3] !=null){
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Patient Id
				if(l.length>4 && l[4] !=null){
					row.add(new JsonPrimitive(l[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Encounter Id
				if(l.length>5 && l[5] !=null){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//doctor Name
				if(l.length>6 && l[6] !=null){
					row.add(new JsonPrimitive(l[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//procedure name
				if(l.length>7 && l[7] !=null){
					row.add(new JsonPrimitive(l[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//time
				Date time=null;
				if(l.length>8 && l[8] !=null){
					Date createdDate = sdf1.parse(l[8].toString());
					row.add(new JsonPrimitive(sdf1.format(createdDate)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//diagnosis
				String diag="";
				if(l.length>9 && l[9] !=null){
					diag = l[9].toString();
					if(diag.contains("<") || diag.contains(">")) {
						diag = diag.replace("<"," ").replace(">", " ");
					}
					row.add(new JsonPrimitive(diag));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//remarks
				String remarks="";
				if(l.length>10 && l[10] !=null){
					remarks = l[9].toString();
					if(remarks.contains("<") || remarks.contains(">")) {
						remarks = remarks.replace("<"," ").replace(">", " ");
					}
					row.add(new JsonPrimitive(remarks));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//status
				if(l.length>11 && l[11] !=null){
					row.add(new JsonPrimitive(l[11].toString()));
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
	
	public ActionForward statusUpdate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String id = (request.getParameter("id"));
			
			String action = request.getParameter("value");
			//HttpSession	session					=	request.getSession(false);
			//UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(id!=null && action!=null){
				boolean flag = updateEndoStatusSample(id, action);
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print("success");
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		return mapping.findForward(null);
	}
	
	/**
	 * to Update Bed Details
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateEndoStatusSample(String endoid,String status) {
		
		boolean flag 					= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 		=	new java.util.Date(serverTime);
			session.beginTransaction();
			hqlQuery 						= 	" update EndoscopyRequestDetailsTbl l set l.status ='"+status+"' where l.endoRequestId='"+endoid+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
}
