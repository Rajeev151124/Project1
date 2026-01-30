package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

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
import org.hibernate.Session;
import org.tempuri.IService1;
import org.tempuri.Service1Locator;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterVisitTypeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.ReasonAppointmentBookingTbl;
import com.cgsl.neura.bean.RosterDetailedTbl;
import com.cgsl.neura.bean.RsnReschAppointTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.bean.TemporaryPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Nov 12, 2012
 * @author Jayasree.Y
 * @version Akshat
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class BookScheduleDBAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(BookScheduleDBAction.class);
    BookScheduleDAO dao						=	new BookScheduleDAO();
    Utility util							=	Utility.getInstance();
    public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection  list	=	new ArrayList();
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
		EntityWithPageCount ep	=	dao.searchSchedule(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords;
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
			SimpleDateFormat sdf1 = new SimpleDateFormat("hh:mm a");
			
			Iterator al = list.iterator();
			while(al.hasNext()){
				JsonArray row 				= 	new JsonArray();
				Object[] bean = (Object[])al.next();
				if(bean[0]!= null && bean[0]!=""){
					String rosterid = bean[0].toString();
					row.add(new JsonPrimitive(rosterid));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[1]!= null && bean[1]!=""){
					String deptdesc = bean[1].toString();
					row.add(new JsonPrimitive(deptdesc));		
						
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[2]!= null && bean[2]!=""){
					String docname = bean[2].toString();
					row.add(new JsonPrimitive(docname));
						
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[3]!= null && bean[3]!=""){
					Date d  = (Date) bean[3];
					row.add(new JsonPrimitive(util.convertDateFormat(d)));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				
				if(bean[4]!= null && bean[4]!=""){
					Character leave = (Character) bean[4];
					row.add(new JsonPrimitive(leave));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[5]!= null && bean[5]!=""){
					Date fromtime  = (Date) bean[5];
					row.add(new JsonPrimitive(sdf1.format(fromtime)));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
					
				if(bean[6]!= null && bean[6]!=""){
					Date totime  = (Date) bean[6];
					row.add(new JsonPrimitive(sdf1.format(totime)));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
					
				if(bean[7]!= null && bean[7]!=""){
					//Integer pat = ((BigInteger) bean[7]).intValue();
					row.add(new JsonPrimitive(bean[7].toString()));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
						
				
				if(bean[8]!= null && bean[8]!=""){
					//BigInteger day = (BigInteger) bean[8];
					row.add(new JsonPrimitive( bean[8].toString()));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				
				if(bean[9]!= null && bean[9]!=""){
					String day = (String) bean[9];
					row.add(new JsonPrimitive(day));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				String Date10 ="";
				String Date11 ="";
				String Date12 ="";
				String Date13 ="";
				String Date14 ="";
				String Date15 ="";
				
				if(bean[10]!=null && bean[11]!=null ) {
				  Date10 = sdf1.format(bean[10]);
				  Date11 = sdf1.format(bean[11]);
				}if(bean[12]!=null && bean[13]!=null) {
				   Date12 = sdf1.format(bean[12]);
				   Date13 = sdf1.format(bean[13]);
				}if(bean[14]!=null && bean[14]!=null) {
				  Date14 = sdf1.format(bean[14]);
				  Date15 = sdf1.format(bean[15]);
				}
				if(bean[10]!= null && bean[10]!="" && bean[11]!= null && bean[11]!="" && bean[12]!= null && bean[12]!="" && bean[13]!= null && bean[13]!="" && bean[14]!= null && bean[14]!="" && bean[15]!= null && bean[15]!="" && bean[16]!= null && bean[16]!="" && bean[17]!= null && bean[17]!="" ){
					row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11])+"\n"+sdf1.format(bean[12]) +" - "+sdf1.format(bean[13]) +"\n"+sdf1.format(bean[14]) +" - "+sdf1.format(bean[15])+"\n" +bean[16] +" - "+bean[17])));	
				}else if(bean[10]!= null && bean[10]!="" && bean[11]!= null && bean[11]!="" && bean[12]!= null && bean[12]!="" && bean[13]!= null && bean[13]!="" && bean[14]!= null && bean[14]!="" && bean[15]!= null) {
					if(bean[16]!= null && bean[16]!="" && !bean[16].equals("") && bean[17]!= null && bean[17]!="" && !bean[17].equals("") && bean[13]!=bean[16] && bean[14]!=bean[17]) {
					row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11])+"\n"+sdf1.format(bean[12]) +" - "+sdf1.format(bean[13])+"\n"+sdf1.format(bean[14]) + " - "+sdf1.format(bean[15]) +"\n" +bean[16] +" - "+bean[17]   )));
					}else {
						row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11])+"\n"+sdf1.format(bean[12]) +" - "+sdf1.format(bean[13]) +"\n"+sdf1.format(bean[14]) +" - "+sdf1.format(bean[15]))));
					}
				 } else if(bean[10]!= null && bean[10]!="" && bean[11]!= null && bean[11]!=""  && bean[12]!= null && bean[12]!="" && bean[13]!= null && bean[13]!=""  ) {
					 if(bean[16]!= null && bean[16]!="" && !bean[16].equals("") && bean[17]!= null && bean[17]!="" && !bean[17].equals("") && bean[13]!=bean[16] && bean[14]!=bean[17] ) {
					row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11]) +"\n"+sdf1.format(bean[12]) +" - "+sdf1.format(bean[13]) +"\n" +bean[16] +" - "+bean[17]  )));
					 }else {
						 row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11]) +"\n"+sdf1.format(bean[12]) +" - "+sdf1.format(bean[13]) ))); 
					 }
				}else if(bean[10]!= null && bean[10]!="" && bean[11]!= null && bean[11]!="")  {
					
					if(bean[16]!= null && bean[16]!="" && !bean[16].equals("") && bean[17]!= null && bean[17]!="" && !bean[17].equals("") && !Date10.equals(bean[16]) && !Date11.equals(bean[17])  ) {
					row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11]) +"\n" +bean[16] +" - "+bean[17]  )));
					}else if(bean[10]!="" && bean[11]!="") {
						row.add(new JsonPrimitive(String.valueOf(sdf1.format(bean[10]) +" - "+ sdf1.format(bean[11]))));
					}else {
						row.add(new JsonPrimitive(""));	
					}
				}else if(bean[16]!= null && !bean[16].equals("") && bean[16]!=""  && bean[17]!= null && bean[17]!=""  && !bean[17].equals("")) {
					if(Date10!=null && Date11!=null) {
					if(!Date10.equals(bean[16]) && !Date11.equals(bean[17]) ) {
					row.add(new JsonPrimitive(String.valueOf(bean[16]+" - "+ bean[17])));
					}else {
						row.add(new JsonPrimitive(""));
					}
					}else if(Date12!=null && Date13!=null) {
						if(!Date12.equals(bean[16]) && !Date13.equals(bean[17])) {
						row.add(new JsonPrimitive(String.valueOf(bean[16]+" - "+ bean[17])));	
						}else {
							row.add(new JsonPrimitive(""));
						}
					}else if(Date14!=null && Date15!=null){
						if(!Date14.equals(bean[16]) && !Date15.equals(bean[17])) {
						row.add(new JsonPrimitive(String.valueOf(bean[16]+" - "+ bean[17])));
						}else {
							row.add(new JsonPrimitive(""));
						}
					}else {
						row.add(new JsonPrimitive(String.valueOf(bean[16]+" - "+ bean[17])));
					}
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(bean[18]!= null && bean[18]!=""){
					row.add(new JsonPrimitive(bean[18].toString()));	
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
			util.printStackTraceMessage(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}    

    public ActionForward searchPreviousEncounter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		String patId=request.getParameter("patientId");
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPreviousEncounters(patId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			int i	=	iTotalRecords;
			for(EpisodeDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i--));
				//episode id
				if(l.getEpisodeId()!=null){
					row.add(new JsonPrimitive(l.getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//emp details fisrt name
				if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getFirstName()!=null && !l.getEmpDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(l.getEmpDetailsTbl().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//gen date
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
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
			util.printStackTraceMessage(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}    

    public ActionForward displayDate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		 HttpSession activity	=	request.getSession(false);
		 try{
			 ArrayList slot			=	new ArrayList();		
			 ArrayList timeList		=	new ArrayList();
			 ArrayList timeList1	=	new ArrayList();
			 ArrayList breakSlots	=	new ArrayList();
			 ArrayList leaveSlots	=	new ArrayList();
			 RosterDetailedTbl vo 	=	new RosterDetailedTbl();
			 RosterDAO rDao    		=   new RosterDAO();	
			 vo 		      		=	rDao.getRosterDetails(request.getParameter("rosName"));	
			 request.setAttribute("activityArea1",vo);
			 activity.setAttribute("activityArea1",vo);
			 activity.setAttribute("requestList",vo);	
			 SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			 SimpleDateFormat sdf3 	=	new SimpleDateFormat("hh:mm a");
			 String recfromdate				= "";
		 	 String rectodate				= "";
		 	 String isForceBook				= "";
		 	 String slotDate=request.getParameter("slotDate");
		 	 String slotFromTime ="";
		 	String slotToTime   = "";
		 	 if(request.getParameter("slotFromTime")!=null) {
		 		slotFromTime = request.getParameter("slotFromTime");
		 	 }
		 	 if(request.getParameter("slotFrmTime1")!=null) {
		 		slotFromTime = request.getParameter("slotFrmTime1");
		 	 }
			 if(request.getParameter("slotToTime")!=null) {
				 slotToTime = request.getParameter("slotToTime");	 
			 }
			 if(request.getParameter("slotToTime1")!=null) {
				 slotToTime	 = request.getParameter("slotToTime1");
			 }
		 	 request.getParameter("slotToTime");
		 	 request.setAttribute("sloDate123",slotDate);
		 	 request.setAttribute("slotFromTime",slotFromTime);
		 	 request.setAttribute("slotToTime",slotToTime);
		 	 request.setAttribute("rosName",request.getParameter("rosName"));
		 	 if(request.getParameter("clinicalNeuroNote")==null) {
		 		request.setAttribute("bookScheduled", request.getParameter("bookScheduled"));
		 	 }
		 	 
		 	if(vo !=null && vo.getRosterHeaderTbl()!=null && vo.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null ){
				
  				timeList=dao.scheduleTimeDetailsforGeneralSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),vo.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId(),vo.getRosterHeaderTbl().getRosterId());
  				timeList1=dao.scheduleTimeDetailsforSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),vo.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId());
  			}else if(vo !=null && vo.getRosterHeaderTbl()!=null && vo.getRosterHeaderTbl().getEmpDetailsTbl()!=null ){
  				timeList=dao.scheduleTimeDetailsforGeneralSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),0,vo.getRosterHeaderTbl().getRosterId());
  				timeList1=dao.scheduleTimeDetailsforSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),0);
  				
  			}
			Iterator it1 = timeList.iterator();		        
			while(it1.hasNext()){
				RosterDetailedTbl bookvo= (RosterDetailedTbl)it1.next();
				int i=Integer.parseInt(bookvo.getRosterHeaderTbl().getMaxPatients().toString());
				SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
				String frTime = sdf.format(bookvo.getFromTime());
				String tTime = sdf.format(bookvo.getToTime());
				recfromdate=slotDate+" "+frTime;
			 	rectodate=slotDate+" "+tTime; 
			 	Date fromDateTime=sdf1.parse(recfromdate);
			 	Date toDateTime=sdf1.parse(rectodate);
			 	slot.add(sdf3.format(fromDateTime));
			 	
		 		while(fromDateTime.before(toDateTime)){
		 			Calendar cal=Calendar.getInstance();
		 			cal.setTime(fromDateTime);
		 			cal.add(cal.MINUTE, i);
		 			fromDateTime=cal.getTime();
		 			if(fromDateTime.before(toDateTime) || fromDateTime.equals(toDateTime))
		 				slot.add(sdf3.format(fromDateTime));
		 		}
		 		//For break timings...
		 		String b1FrmTime="",b2FrmTime="",b3FrmTime="";
		 		String b1ToTime="",b2ToTime="",b3ToTime="";
		 		
		 		
		 		if(bookvo.getBreak1FromTime()!=null && !bookvo.getBreak1FromTime().equals("") && bookvo.getBreak1ToTime()!=null && !bookvo.getBreak1ToTime().equals("")){
		 			b1FrmTime				=	sdf.format(bookvo.getBreak1FromTime());
		 			b1FrmTime				=	slotDate+" "+b1FrmTime;
		 			Date b1FromDateTime		=	sdf1.parse(b1FrmTime);
		 			
		 			b1ToTime				=	sdf.format(bookvo.getBreak1ToTime());
		 			b1ToTime				=	slotDate+" "+b1ToTime;
		 			Date b1ToDateTime		=	sdf1.parse(b1ToTime);
		 			breakSlots.add("1");
		 			breakSlots.add(sdf3.format(b1FromDateTime));
			 		while(b1FromDateTime.before(b1ToDateTime)){
			 			Calendar cal=Calendar.getInstance();
			 			cal.setTime(b1FromDateTime);
			 			cal.add(cal.MINUTE, i);
			 			b1FromDateTime=cal.getTime();
			 			if(b1FromDateTime.before(b1ToDateTime) || b1FromDateTime.equals(b1ToDateTime)){
			 				breakSlots.add(sdf3.format(b1FromDateTime));
			 			}	
			 		}
		 		}
		 		
		 		
		 		
		 		if(bookvo.getBreak2FromTime()!=null && !bookvo.getBreak2FromTime().equals("") && bookvo.getBreak2ToTime()!=null && !bookvo.getBreak2ToTime().equals("")){
		 			b2FrmTime				=	sdf.format(bookvo.getBreak2FromTime());
		 			b2FrmTime				=	slotDate+" "+b2FrmTime;
		 			Date b2FromDateTime		=	sdf1.parse(b2FrmTime);
		 			
		 			b2ToTime				=	sdf.format(bookvo.getBreak2ToTime());
		 			b2ToTime				=	slotDate+" "+b2ToTime;
		 			Date b2ToDateTime		=	sdf1.parse(b2ToTime);
		 			breakSlots.add("2");
		 			breakSlots.add(sdf3.format(b2FromDateTime));
			 		while(b2FromDateTime.before(b2ToDateTime)){
			 			Calendar cal=Calendar.getInstance();
			 			cal.setTime(b2FromDateTime);
			 			cal.add(cal.MINUTE, i);
			 			b2FromDateTime=cal.getTime();
			 			if(b2FromDateTime.before(b2ToDateTime) || b2FromDateTime.equals(b2ToDateTime)){
			 				breakSlots.add(sdf3.format(b2FromDateTime));
			 			}	
			 		}
		 		}
		 		if(bookvo.getBreak3FromTime()!=null && !bookvo.getBreak3FromTime().equals("") && bookvo.getBreak3ToTime()!=null && !bookvo.getBreak3ToTime().equals("")){
		 			b3FrmTime				=	sdf.format(bookvo.getBreak3FromTime());
		 			b3FrmTime				=	slotDate+" "+b3FrmTime;
		 			Date b3FromDateTime		=	sdf1.parse(b3FrmTime);
		 			
		 			b3ToTime				=	sdf.format(bookvo.getBreak3ToTime());
		 			b3ToTime				=	slotDate+" "+b3ToTime;
		 			Date b3ToDateTime		=	sdf1.parse(b3ToTime);
		 			breakSlots.add("3");
		 			breakSlots.add(sdf3.format(b3FromDateTime));
			 		while(b3FromDateTime.before(b3ToDateTime)){
			 			Calendar cal=Calendar.getInstance();
			 			cal.setTime(b3FromDateTime);
			 			cal.add(cal.MINUTE, i);
			 			b3FromDateTime=cal.getTime();
			 			if(b3FromDateTime.before(b3ToDateTime) || b3FromDateTime.equals(b3ToDateTime)){
			 				breakSlots.add(sdf3.format(b3FromDateTime));
			 			}	
			 		}
		 		}
				isForceBook	=	bookvo.getIsForceBookAllowed();
				//For Leave Slots
				if(bookvo.getPlFromTime()!=null && !bookvo.getPlFromTime().equals("") && bookvo.getPlToTime()!=null && !bookvo.getPlToTime().equals("")){
					String leaveFTime		=	slotDate+" "+bookvo.getPlFromTime();
		 			Date leaveFrmDateTime	=	sdf1.parse(leaveFTime);
		 			String leaveTTime		=	slotDate+" "+bookvo.getPlToTime();
		 			Date leaveToDateTime	=	sdf1.parse(leaveTTime);
		 			leaveSlots.add(sdf3.format(leaveFrmDateTime));
			 		while(leaveFrmDateTime.before(leaveToDateTime)){
			 			Calendar cal=Calendar.getInstance();
			 			cal.setTime(leaveFrmDateTime);
			 			cal.add(cal.MINUTE, i);
			 			leaveFrmDateTime=cal.getTime();
			 			if(leaveFrmDateTime.before(leaveToDateTime) || leaveFrmDateTime.equals(leaveToDateTime)){
			 				leaveSlots.add(sdf3.format(leaveFrmDateTime));
			 			}	
			 		}
			 		request.setAttribute("leaveSlots",leaveSlots);
		 		}
			}
			request.setAttribute("slots1",slot);
			activity.setAttribute("slots1",slot);
			request.setAttribute("breakSlots",breakSlots);
			activity.setAttribute("breakSlots",breakSlots);
			request.setAttribute("forceBookAllowed", isForceBook);
			activity.setAttribute("checkTimeList1",timeList1);
			
		 }catch(Exception e){
			 util.printStackTraceMessage(e);
			 log.error(e);
		 }
		return mapping.findForward("success");
    }
    
    public void displayDate(HttpServletRequest request,HttpServletResponse response,String slotDate )throws IOException, ServletException {
  		 HttpSession activity	=	request.getSession(false);
  		 try{
  			 ArrayList slot			=	new ArrayList();		
  			 ArrayList timeList		=	new ArrayList();
  			 ArrayList timeList1	=	new ArrayList();
  			 ArrayList breakSlots	=	new ArrayList();
  			 ArrayList leaveSlots	=	new ArrayList();
  			 RosterDetailedTbl vo 	=	new RosterDetailedTbl();
  			 RosterDAO rDao    		=   new RosterDAO();	
  			 vo 		      		=	rDao.getRosterDetails(request.getParameter("rosNameGovi"));	
  			 request.setAttribute("activityArea1",vo);
  			 activity.setAttribute("activityArea1",vo);
  			 activity.setAttribute("requestList",vo);	
  			 SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
  			 SimpleDateFormat sdf3 	=	new SimpleDateFormat("hh:mm a");
  			 String recfromdate				= "";
  		 	 String rectodate				= "";
  		 	 String isForceBook				= "";
  			request.setAttribute("sloDate123",slotDate);
  			request.setAttribute("rosName",request.getParameter("rosNameGovi"));
  			 if(request.getParameter("clinicalNeuroNote")==null) {
 		 		request.setAttribute("bookScheduled", request.getParameter("bookScheduleVar"));
 		 	 }
  			if(vo !=null && vo.getRosterHeaderTbl()!=null && vo.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null ){
  				timeList=dao.scheduleTimeDetailsforGeneralSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),vo.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId(),vo.getRosterHeaderTbl().getRosterId());
  				timeList1=dao.scheduleTimeDetailsforSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),vo.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId());
  			}else if(vo !=null && vo.getRosterHeaderTbl()!=null && vo.getRosterHeaderTbl().getEmpDetailsTbl()!=null ){
  				timeList=dao.scheduleTimeDetailsforGeneralSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),0,vo.getRosterHeaderTbl().getRosterId());
  				timeList1=dao.scheduleTimeDetailsforSchedule(slotDate,vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),0);
  			}
  			Iterator it1 = timeList.iterator();		        
  			while(it1.hasNext()){
  				RosterDetailedTbl bookvo= (RosterDetailedTbl)it1.next();
  				int i=Integer.parseInt(bookvo.getRosterHeaderTbl().getMaxPatients().toString());
  				SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
  				
  				String frTime = sdf.format(bookvo.getFromTime());
  				String tTime = sdf.format(bookvo.getToTime());
  				recfromdate=slotDate+" "+frTime;
  			 	rectodate=slotDate+" "+tTime; 
  			 	Date fromDateTime=sdf1.parse(recfromdate);
  			 	Date toDateTime=sdf1.parse(rectodate);
  			 	slot.add(sdf3.format(fromDateTime));
  		 		while(fromDateTime.before(toDateTime)){
  		 			Calendar cal=Calendar.getInstance();
  		 			cal.setTime(fromDateTime);
  		 			cal.add(cal.MINUTE, i);
  		 			fromDateTime=cal.getTime();
  		 			if(fromDateTime.before(toDateTime) || fromDateTime.equals(toDateTime))
  		 				slot.add(sdf3.format(fromDateTime));
  		 		}
  		 		
  		 		//For break timings...
  		 		String b1FrmTime="",b2FrmTime="",b3FrmTime="";
  		 		String b1ToTime="",b2ToTime="",b3ToTime="";
  		 		
  		 		
  		 		if(bookvo.getBreak1FromTime()!=null && !bookvo.getBreak1FromTime().equals("") && bookvo.getBreak1ToTime()!=null && !bookvo.getBreak1ToTime().equals("")){
  		 			b1FrmTime				=	sdf.format(bookvo.getBreak1FromTime());
  		 			b1FrmTime				=	slotDate+" "+b1FrmTime;
  		 			Date b1FromDateTime		=	sdf1.parse(b1FrmTime);
  		 			
  		 			b1ToTime				=	sdf.format(bookvo.getBreak1ToTime());
  		 			b1ToTime				=	slotDate+" "+b1ToTime;
  		 			Date b1ToDateTime		=	sdf1.parse(b1ToTime);
  		 			breakSlots.add("1");
  		 			breakSlots.add(sdf3.format(b1FromDateTime));
  			 		while(b1FromDateTime.before(b1ToDateTime)){
  			 			Calendar cal=Calendar.getInstance();
  			 			cal.setTime(b1FromDateTime);
  			 			cal.add(cal.MINUTE, i);
  			 			b1FromDateTime=cal.getTime();
  			 			if(b1FromDateTime.before(b1ToDateTime) || b1FromDateTime.equals(b1ToDateTime)){
  			 				breakSlots.add(sdf3.format(b1FromDateTime));
  			 			}	
  			 		}
  		 		}
  		 		if(bookvo.getBreak2FromTime()!=null && !bookvo.getBreak2FromTime().equals("") && bookvo.getBreak2ToTime()!=null && !bookvo.getBreak2ToTime().equals("")){
  		 			b2FrmTime				=	sdf.format(bookvo.getBreak2FromTime());
  		 			b2FrmTime				=	slotDate+" "+b2FrmTime;
  		 			Date b2FromDateTime		=	sdf1.parse(b2FrmTime);
  		 			
  		 			b2ToTime				=	sdf.format(bookvo.getBreak2ToTime());
  		 			b2ToTime				=	slotDate+" "+b2ToTime;
  		 			Date b2ToDateTime		=	sdf1.parse(b2ToTime);
  		 			breakSlots.add("2");
  		 			breakSlots.add(sdf3.format(b2FromDateTime));
  			 		while(b2FromDateTime.before(b2ToDateTime)){
  			 			Calendar cal=Calendar.getInstance();
  			 			cal.setTime(b2FromDateTime);
  			 			cal.add(cal.MINUTE, i);
  			 			b2FromDateTime=cal.getTime();
  			 			if(b2FromDateTime.before(b2ToDateTime) || b2FromDateTime.equals(b2ToDateTime)){
  			 				breakSlots.add(sdf3.format(b2FromDateTime));
  			 			}	
  			 		}
  		 		}
  		 		if(bookvo.getBreak3FromTime()!=null && !bookvo.getBreak3FromTime().equals("") && bookvo.getBreak3ToTime()!=null && !bookvo.getBreak3ToTime().equals("")){
  		 			b3FrmTime				=	sdf.format(bookvo.getBreak3FromTime());
  		 			b3FrmTime				=	slotDate+" "+b3FrmTime;
  		 			Date b3FromDateTime		=	sdf1.parse(b3FrmTime);
  		 			
  		 			b3ToTime				=	sdf.format(bookvo.getBreak3ToTime());
  		 			b3ToTime				=	slotDate+" "+b3ToTime;
  		 			Date b3ToDateTime		=	sdf1.parse(b3ToTime);
  		 			breakSlots.add("3");
  		 			breakSlots.add(sdf3.format(b3FromDateTime));
  			 		while(b3FromDateTime.before(b3ToDateTime)){
  			 			Calendar cal=Calendar.getInstance();
  			 			cal.setTime(b3FromDateTime);
  			 			cal.add(cal.MINUTE, i);
  			 			b3FromDateTime=cal.getTime();
  			 			if(b3FromDateTime.before(b3ToDateTime) || b3FromDateTime.equals(b3ToDateTime)){
  			 				breakSlots.add(sdf3.format(b3FromDateTime));
  			 			}	
  			 		}
  		 		}
  				isForceBook	=	bookvo.getIsForceBookAllowed();
  				//For Leave Slots
  				if(bookvo.getPlFromTime()!=null && !bookvo.getPlFromTime().equals("") && bookvo.getPlToTime()!=null && !bookvo.getPlToTime().equals("")){
  					String leaveFTime		=	slotDate+" "+bookvo.getPlFromTime();
  		 			Date leaveFrmDateTime	=	sdf1.parse(leaveFTime);
  		 			
  		 			String leaveTTime		=	slotDate+" "+bookvo.getPlToTime();
  		 			Date leaveToDateTime	=	sdf1.parse(leaveTTime);
  		 			leaveSlots.add(sdf3.format(leaveFrmDateTime));
  			 		while(leaveFrmDateTime.before(leaveToDateTime)){
  			 			Calendar cal=Calendar.getInstance();
  			 			cal.setTime(leaveFrmDateTime);
  			 			cal.add(cal.MINUTE, i);
  			 			leaveFrmDateTime=cal.getTime();
  			 			if(leaveFrmDateTime.before(leaveToDateTime) || leaveFrmDateTime.equals(leaveToDateTime)){
  			 				leaveSlots.add(sdf3.format(leaveFrmDateTime));
  			 			}	
  			 		}
  			 		request.setAttribute("leaveSlots",leaveSlots);
  		 		}
  			}
  			request.setAttribute("slots1",slot);
  			activity.setAttribute("slots1",slot);
  			request.setAttribute("breakSlots",breakSlots);
  			activity.setAttribute("breakSlots",breakSlots);
  			request.setAttribute("forceBookAllowed", isForceBook);
  			activity.setAttribute("checkTimeList1",timeList1);
  			
  		 }catch(Exception e){
  			util.printStackTraceMessage(e);
  			log.error(e);
  		 }
      }
	public ActionForward bookGeneralScheduling(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{			
			HttpSession session	=	request.getSession(false);		
			int count			=	0;
			String fromTime	=	"",toTime	=	"",mobile="",fromSMSTime="",toSMSTime="";
			ShedulingDetailsTbl otVO		=	new ShedulingDetailsTbl();
			TokenProcessor tp					=	TokenProcessor.getInstance();
			ReasonAppointmentBookingTbl rsn	=	null;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			boolean reqValidationFlag = false;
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
			otVO.setGeneratedBy(genBy);		
			String res	=	request.getParameter("resorceid");
			String act	=	request.getParameter("actiid");
			PatientDetailsTbl patient 	= 	null;
			TemporaryPatientTbl	temp	=	null;
			String patientId="";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient = new PatientDetailsTbl();
				patient.setPatientId(request.getParameter("patientId"));
				patientId = request.getParameter("patientId");
				PatientDetailsTbl pdt = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0l);
				  if(pdt!=null && pdt.getMobile()!=null) {
					  mobile = pdt.getMobile();
				  }
				  reqValidationFlag = true;
			} else {
				temp	=	new TemporaryPatientTbl();
				if(request.getParameter("tempPatientId")!=null && !request.getParameter("tempPatientId").equals("")){
					temp = (TemporaryPatientTbl)util.getObject("TemporaryPatientTbl","tempPatientId",request.getParameter("tempPatientId"),0,0l);
					if(temp.getTempMobileNo()!=null)
					mobile= temp.getTempMobileNo();
					 reqValidationFlag = true;
				}else{
					temp	=	new TemporaryPatientTbl();
					if(request.getParameter("tempName")!=null && !request.getParameter("tempName").equals("")){
						temp.setTempPatientName(request.getParameter("tempName"));
					}
					if(request.getParameter("tempMobileNo")!=null && !request.getParameter("tempMobileNo").equals("")){
						temp.setTempMobileNo(request.getParameter("tempMobileNo"));
						mobile= request.getParameter("tempMobileNo");
					}
					if(request.getParameter("tempContactNo")!=null && !request.getParameter("tempContactNo").equals("")){
						temp.setTempContactNo(request.getParameter("tempContactNo"));
					}
					if(request.getParameter("estimatedAge")!=null && !request.getParameter("estimatedAge").equals("")){
						temp.setEstimatedAge(request.getParameter("estimatedAge"));
					}
					MasterGenderTbl gender	=	null;
					if(request.getParameter("tempGender")!=null && !request.getParameter("tempGender").equals("")){
						gender	=	new MasterGenderTbl();
						gender.setGenderId(Integer.parseInt(request.getParameter("tempGender")));
						temp.setMasterGenderTbl(gender);
					}
					if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
						temp.setTempDob(util.convertStringToDateFormat(request.getParameter("dateOfBirth")));
					}
					int year = Calendar.getInstance().get(Calendar.YEAR);
					Date date=new Date();
					Calendar cal = Calendar.getInstance();
					cal.getTime();
					temp.setTempGeneratedDate(date);
					temp.setTempGeneratedBy(user.getUserName());
					temp.setConvertedFlag((byte)0);
				    synchronized (this) {
						boolean tempsaveFlag	=	false;
						String id 	=	 util.getCurrentRunningNumberForTempPatRegistration(2201,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(tp.isTokenValid(request,true)) {
							if(id!=null && !id.equals("")) {
								temp.setTempPatientId(id);
								tempsaveFlag	=	dao.save(temp);
							}
						
							if(tempsaveFlag){
								util.updateCurrentRunningNumberForTempPatient(2201,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							}else{
								 request.setAttribute("status","Failed To Create");
							}
						}/*else {
							return mapping.findForward("success");
						}*/
						 reqValidationFlag = true;
				    }
				}
				
			}
			String deptId			=	request.getParameter("dept");			
			String sDate			=	request.getParameter("slotDate");
			String bookSchedule 	=  request.getParameter("bookScheduleVar");
			SimpleDateFormat sdf	= 	new SimpleDateFormat("dd/MM/yyyy");	
			SimpleDateFormat sdf1	= 	new SimpleDateFormat("dd-MM-yyyy");		
			EmpDetailsTbl emp   	= 	new EmpDetailsTbl();
			MasterActivityAreaTbl masterAct 	= 	null;
			MasterDepartmentTbl dept = null;
			String ampm="",toAmPm="";
			emp.setEmployeeId(Long.parseLong(res));
			otVO.setEmpDetailsTbl(emp);
			
			if(act!=null && !act.equals("")){
				masterAct	=	new MasterActivityAreaTbl();
				masterAct.setActivityAreaId(Integer.parseInt(act));
			}otVO.setMasterActivityAreaTbl(masterAct);
			
			if(deptId!=null && !deptId.equals("")){
				dept	=	new MasterDepartmentTbl();
				dept.setDeptId(Integer.parseInt(deptId));
			}otVO.setMasterDepartmentTbl(dept);
			
			MasterVisitTypeTbl visit	=	null;
			if(request.getParameter("visitId") != null && !request.getParameter("visitId").equals("")) {
				visit 		=	 new MasterVisitTypeTbl();
				visit.setVisitTypeId(Integer.parseInt(request.getParameter("visitId")));
			}otVO.setMasterVisitTypeTbl(visit);
			
			otVO.setShedulingDate((Date)sdf.parse(sDate));
			otVO.setShedulingStatus("Booked");
			//patient.setPatientId(pat);
			otVO.setPatientDetailsTbl(patient);
			otVO.setTemporaryPatientTbl(temp);
			if(session.getAttribute("slots1")!=null) {
					
				ArrayList list	=	(ArrayList)session.getAttribute("slots1");
				int size 		= 	list.size();
				String cb[] 	= 	new String[size]; 
				ArrayList listofToTimes 	= 	new ArrayList();	
				//  Getting from time
				for(int i=0;i<size;i++) {
					cb[i]="cb"+i;
					
					if(request.getParameter(cb[i])!=null){
						String sa[]=request.getParameter(cb[i]).split("to");
						String farr[]=sa[0].split(" ");
						if(farr[1].equalsIgnoreCase("am")){							
							//fromTime = farr[0];
							ampm = "AM";
							String s[]= farr[0].split(":");
							int ft;String ft1="";
							if(Integer.parseInt(s[0])==12){
								ft = Integer.parseInt(s[0])-12;
								ft1 = s[0];
							}else{
								ft = Integer.parseInt(s[0]);
								ft1 = s[0];
							}
							if(ft<10) {
								fromTime = ("0"+ft)+":"+s[1];	
							}else {
								fromTime = ft+":"+s[1];	
							}
							
							//fromSMSTime = fromTime+" "+ampm;
							fromSMSTime = s[0]+":"+s[1]+" "+ampm;
						} else {
							ampm = "PM";
							String s[]= farr[0].split(":");
							int ft;String ft1="";
							if(Integer.parseInt(s[0])==12){
								ft = Integer.parseInt(s[0]);
								ft1 = s[0];
							}else{
								ft = Integer.parseInt(s[0])+12;
								ft1 = s[0];
							}
							fromTime = ft+":"+s[1];	
							fromSMSTime =  ft1+":"+s[1]+" "+ampm;
						}
						otVO.setFromTime(fromTime);
						otVO.setAmpm(fromSMSTime);
						break;
					}
				}		
				//  Getting to time			
				for(int i=0;i<size;i++){
					cb[i]="cb"+i;
					if(request.getParameter(cb[i])!=null){
						String sa[]=request.getParameter(cb[i]).split("to");
						listofToTimes.add(sa[1]);
					}
				}
				if(listofToTimes.size()!=0){
					String tarr[]=listofToTimes.get(listofToTimes.size()-1).toString().split(" ");
					if(tarr[1].equalsIgnoreCase("am")){					
						//toTime = tarr[0];
						toAmPm = "AM";
						String s[]= tarr[0].split(":");
						int tt;String tt1="";
						if(Integer.parseInt(s[0])==12){
							tt =Integer.parseInt(s[0])-12;
							tt1= s[0];
						}
						else{
							tt = Integer.parseInt(s[0]);
							tt1=s[0];
						}
						if(tt<10) {
						  toTime = ("0"+tt)+":"+s[1];
						}else {
							toTime = tt+":"+s[1];
						}
						//toSMSTime = toTime+" "+toAmPm;
						toSMSTime = s[0]+":"+s[1]+" "+toAmPm;
					}else{
						toAmPm = "PM";
						String s[]= tarr[0].split(":");
						int tt;String tt1="";
						if(Integer.parseInt(s[0])==12){
							tt =Integer.parseInt(s[0]);
							tt1= s[0];
						}
						else{
							tt = Integer.parseInt(s[0])+12;
							tt1=s[0];
						}
						toTime = tt+":"+s[1];
						toSMSTime = tt1+":"+s[1]+" "+toAmPm;
					}
					otVO.setToTime(toTime);
					otVO.setToampm(toSMSTime);	
				}		
			}
		count	=	dao.checkScheduleDetails(otVO);
		//started by spandana(fix for force booking validation)
		String isForceBookAllowed = (String)request.getParameter("isForceBookAllowed");
		int countForForceBooking	=	dao.checkScheduleDetailsForForceBooking(otVO);
		//ended by spandana
		String s="";
		if(count>0){
			 request.setAttribute("status",s);
		}else if(isForceBookAllowed != null && !isForceBookAllowed.equals("") && isForceBookAllowed.equals("0") && countForForceBooking > 0){
			 s="Force booking is not allowed";
			 request.setAttribute("status",s);
		}else if(isForceBookAllowed != null && !isForceBookAllowed.equals("") && isForceBookAllowed.equals("1") && countForForceBooking >= 2){
			 s="Force booking is not allowed for more than 2 records";
			//ended by spandana
			 request.setAttribute("status",s);
		}else {						
			otVO.setShedulingStatus("Booked");			
			Date date				=	new Date();				
			Calendar cal 			= 	Calendar.getInstance();
			otVO.setGeneratedDate(date);
			otVO.setGeneratedTime(cal.getTime());
			if(request.getParameter("bookReason")!=null && !request.getParameter("bookReason").equals("")){
				rsn	=	new ReasonAppointmentBookingTbl();
				rsn.setReasonAppointmentBookingId(Integer.parseInt(request.getParameter("bookReason")));
				otVO.setReasonAppointmentBookingTbl(rsn);
			}
			boolean flag	=	false;
			synchronized (this) {
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);	
				String id = util.getCurrentRunningNumberForSheduling(1025,year,user.getMasterServiceEntityTbl().getServiceEntityId());		
				if(id!=null && !id.equals("")) {
					otVO.setShedulingId(id);
					//if(tp.isTokenValid(request,true)) {
					if(reqValidationFlag) {
						flag	=	dao.save(otVO);
					}else {
						displayDate(request, response,sDate);
						return mapping.findForward("success");			

					}
					if(flag) {
						util.updateCurrentRunningNumberForSheduling(1025,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					}
				}
			}
			
			if(flag) {
				s	= otVO.getShedulingId();
				ShedulingDetailsTbl smsObj 	=	(ShedulingDetailsTbl)util.getObject("ShedulingDetailsTbl", "shedulingId", s, 0, 0);
				String	fullName="",doctorName="",message="",tempName="";
				if(smsObj!=null) {
				 if(smsObj.getPatientDetailsTbl()!=null) {
				    fullName= util.getPatientName2(smsObj.getPatientDetailsTbl());
				 }
				 if(smsObj.getEmpDetailsTbl()!=null && smsObj.getEmpDetailsTbl().getFirstName()!=null && smsObj.getEmpDetailsTbl().getLastName()!=null){
					doctorName =smsObj.getEmpDetailsTbl().getFirstName()+" "+smsObj.getEmpDetailsTbl().getLastName();
				 }
				 if(smsObj.getTemporaryPatientTbl()!=null && smsObj.getTemporaryPatientTbl().getTempPatientName()!=null) {
					 tempName =  smsObj.getTemporaryPatientTbl().getTempPatientName();
				 }
				 if(smsObj.getTemporaryPatientTbl()!=null && smsObj.getTemporaryPatientTbl().getTempPatientId()!=null){
						message = "Dear "+tempName+", your appointment on "+sdf1.format(smsObj.getShedulingDate())+" "+smsObj.getAmpm()+" with Dr. "+doctorName+" is confirmed. Kindly be in the hospital 5 minutes before appointment scheduled - Crane Global Solutions Limited. -CGSL";
						util.smsMethod(mobile, message);
				 }else {
						message  = "Dear "+fullName+", your appointment on "+sdf1.format(smsObj.getShedulingDate())+" "+smsObj.getAmpm()+" with Dr. "+doctorName+" is confirmed. Kindly be in the hospital 5 minutes before appointment scheduled - Crane Global Solutions Limited. -CGSL";
		                util.smsMethod(mobile, message);
				}
				}
				request.setAttribute("status","Scheduling Id Successfully created with ID : "+s);
		     } else {
				 s="Failed To Schedule";
				 request.setAttribute("status",s);
			 }
		}
		displayDate(request, response,sDate);
		
			/*}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		*/ 
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");			
	}
	public ActionForward bookGeneralREScheduling(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{			
			HttpSession session	=	request.getSession(false);			
			String fromTime		=	"",toTime	=	"",fromSMSTime="",toSMSTime="";
			String	patTempID	=	"",mobile="";		
			ShedulingDetailsTbl otVO		=	new ShedulingDetailsTbl();
			RsnReschAppointTbl	rsnRsch		=	null;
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
			otVO.setGeneratedBy(genBy);		
			String res	=	request.getParameter("resorceid");
			String act	=	request.getParameter("actiid");
			PatientDetailsTbl patient 	= 	null;
			TemporaryPatientTbl	temp	=	null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient = new PatientDetailsTbl();
				patient.setPatientId(request.getParameter("patientId"));
				patTempID	=	request.getParameter("patientId");
				if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equals("")){
					mobile	=	request.getParameter("mobile");
				}
			}else {
				temp	=	new TemporaryPatientTbl();
				if(request.getParameter("tempPatientId")!=null && !request.getParameter("tempPatientId").equals("")){
					temp.setTempPatientId(request.getParameter("tempPatientId"));
					patTempID	=	request.getParameter("tempPatientId");
				}if(request.getParameter("tempMobileNo")!=null && !request.getParameter("tempMobileNo").equals("")){
					temp.setTempMobileNo(request.getParameter("tempMobileNo"));
					mobile	=	request.getParameter("tempMobileNo");
				}
			}
			String deptId			=	request.getParameter("dept");			
			String sDate			=	request.getParameter("slotDate");
			SimpleDateFormat sdf	= 	new SimpleDateFormat("dd/MM/yyyy");		
			SimpleDateFormat sdf1	= 	new SimpleDateFormat("dd-MM-yyyy");	
			EmpDetailsTbl emp   	= 	new EmpDetailsTbl();
			MasterActivityAreaTbl masterAct 	= 	null;
			MasterDepartmentTbl dept = null;
			String ampm="",toAmPm="";
			emp.setEmployeeId(Long.parseLong(res));
			otVO.setEmpDetailsTbl(emp);
			
			if(act!=null && !act.equals("")){
				masterAct	=	new MasterActivityAreaTbl();
				masterAct.setActivityAreaId(Integer.parseInt(act));
			}otVO.setMasterActivityAreaTbl(masterAct);
			
			if(deptId!=null && !deptId.equals("")){
				dept	=	new MasterDepartmentTbl();
				dept.setDeptId(Integer.parseInt(deptId));
			}otVO.setMasterDepartmentTbl(dept);
			
			MasterVisitTypeTbl visit	=	null;
			if(request.getParameter("visitId") != null && !request.getParameter("visitId").equals("")) {
				visit 		=	 new MasterVisitTypeTbl();
				visit.setVisitTypeId(Integer.parseInt(request.getParameter("visitId")));
			}otVO.setMasterVisitTypeTbl(visit);
			
			otVO.setShedulingDate((Date)sdf.parse(sDate));
			otVO.setShedulingStatus("Booked");
			otVO.setPatientDetailsTbl(patient);
			otVO.setTemporaryPatientTbl(temp);
			
			if(session.getAttribute("slots1")!=null) {
					
				ArrayList list	=	(ArrayList)session.getAttribute("slots1");
				int size 		= 	list.size();
				String cb[] 	= 	new String[size]; 
				ArrayList listofToTimes 	= 	new ArrayList();	
				//  Getting from time
				for(int i=0;i<size;i++) {
					cb[i]="cb"+i;
					
					if(request.getParameter(cb[i])!=null){
						String sa[]=request.getParameter(cb[i]).split("to");
						String farr[]=sa[0].split(" ");
						if(farr[1].equalsIgnoreCase("am")){							
							//fromTime = farr[0];
							ampm = "AM";
							String s[]= farr[0].split(":");
							int ft;String ft1="";
							if(Integer.parseInt(s[0])==12){
								ft=Integer.parseInt(s[0])-12;
								ft1=s[0];
							}else{
								ft = Integer.parseInt(s[0]);
								ft1=s[0];
							}
							if(ft<10) {
								fromTime = ("0"+ft)+":"+s[1];	
							}else {
								fromTime = ft+":"+s[1];	
							}
							//fromSMSTime = fromTime+" "+ampm;
							fromSMSTime = s[0]+":"+s[1]+" "+ampm;
						} else {
							ampm = "PM";
							String s[]= farr[0].split(":");
							int ft;String ft1="";
							if(Integer.parseInt(s[0])==12){
								ft=Integer.parseInt(s[0]);
								ft1=s[0];
							}else{
								ft = Integer.parseInt(s[0])+12;
								ft1=s[0];
							}
							fromTime = ft+":"+s[1];	
							fromSMSTime = ft1+":"+s[1]+" "+ampm;
						}
						otVO.setFromTime(fromTime);
						otVO.setAmpm(fromSMSTime);
						break;
					}
				}		
				//  Getting to time			
				for(int i=0;i<size;i++){
					cb[i]="cb"+i;
					if(request.getParameter(cb[i])!=null){
						String sa[]=request.getParameter(cb[i]).split("to");
						listofToTimes.add(sa[1]);
					}
				}
				if(listofToTimes.size()!=0){
					String tarr[]=listofToTimes.get(listofToTimes.size()-1).toString().split(" ");
					if(tarr[1].equalsIgnoreCase("am")){					
						//toTime = tarr[0];
						toAmPm = "AM";
						String s[]= tarr[0].split(":");
						int tt;String tt1="";
						if(Integer.parseInt(s[0])==12){
							tt = Integer.parseInt(s[0])-12;
							tt1=s[0];
						}else{
							tt = Integer.parseInt(s[0]);
							tt1=s[0];
						}
						if(tt<10) {
							toTime = ("0"+tt)+":"+s[1];	
						}else {
							toTime = tt+":"+s[1];	
						}
						//toSMSTime = toTime+" "+toAmPm;
						toSMSTime = s[0]+":"+s[1]+" "+toAmPm;	
					}else{
						toAmPm = "PM";
						String s[]= tarr[0].split(":");
						int tt;String tt1="";
						if(Integer.parseInt(s[0])==12){
							tt = Integer.parseInt(s[0]);
							tt1=s[0];
						}else{
							tt = Integer.parseInt(s[0])+12;
							tt1=s[0];
						}
						toTime = tt+":"+s[1];	
						toSMSTime = tt1+":"+s[1]+" "+toAmPm;			
					}
					otVO.setToTime(toTime);
					otVO.setToampm(toSMSTime);	
				}		
			}
			String schedulingIDreSchedule	=	"";
			if(request.getParameter("oldDate")!=null && !request.getParameter("oldDate").equals("")){
				sDate	=	request.getParameter("oldDate");
			}
			schedulingIDreSchedule	=	dao.getScheduleIdUsingPatOrTempId(patTempID,sDate);
			if(schedulingIDreSchedule!=null && !schedulingIDreSchedule.equals("")){
				otVO.setShedulingStatus("Re-Scheduled");			
				if(request.getParameter("reSchReason")!=null && !request.getParameter("reSchReason").equals("")){
					rsnRsch	=	new RsnReschAppointTbl();
					rsnRsch.setRsnReschAppointId(Integer.parseInt(request.getParameter("reSchReason")));
					otVO.setRsnReschAppointTbl(rsnRsch);
				}
				Date date				=	new Date();				
    			Calendar cal 			= 	Calendar.getInstance();
    			otVO.setGeneratedDate(date);
    			otVO.setGeneratedTime(cal.getTime());	
    			String isForceBookAllowed = (String)request.getParameter("isForceBookAllowed");
				int countForForceBooking	=	dao.checkScheduleDetailsForForceBooking(otVO);
				if(isForceBookAllowed != null && !isForceBookAllowed.equals("") && isForceBookAllowed.equals("0") && countForForceBooking > 0){
					 request.setAttribute("status","Force booking is not allowed");
					 displayDate(request, response,sDate);
					 return mapping.findForward("failure");
				}else if(isForceBookAllowed != null && !isForceBookAllowed.equals("") && isForceBookAllowed.equals("1") && countForForceBooking >= 2){
					 request.setAttribute("status","Force booking is not allowed for more than 2 records");
					 displayDate(request, response,sDate);
					 return mapping.findForward("failure");
				}
    			
    			boolean flag	=	false;
    			EpisodeDetailsTbl epd =null;
    			epd=(EpisodeDetailsTbl)util.getObjectWithFourConditions("EpisodeDetailsTbl", "patientDetailsTbl.patientId", patTempID,
    					"shedulingDetailsTbl.shedulingId", schedulingIDreSchedule, "status", "open", "episodeType", "opd");
    			if(epd!=null) {
		    			synchronized (this) {
		    				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);	
		    				String id = util.getCurrentRunningNumberForSheduling(1025,year,user.getMasterServiceEntityTbl().getServiceEntityId());		
		    				if(id!=null && !id.equals("")) {
		    					otVO.setShedulingId(id);
		    					flag	=	dao.save(otVO);
		    					if(flag) {
		    						util.updateCurrentRunningNumberForSheduling(1025,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
		    					}
		    				}
		    			}
    			}else {
    				otVO.setShedulingId(schedulingIDreSchedule);
    				flag	=	util.update(otVO);
    			}
    			if(flag){
    				ShedulingDetailsTbl smsObj 	=	(ShedulingDetailsTbl)util.getObject("ShedulingDetailsTbl", "shedulingId", otVO.getShedulingId(), 0, 0);
    				String doctorName="",fullName="";
    				if(smsObj.getEmpDetailsTbl()!=null && smsObj.getEmpDetailsTbl().getFirstName()!=null && smsObj.getEmpDetailsTbl().getLastName()!=null){
    					doctorName =smsObj.getEmpDetailsTbl().getFirstName()+" "+smsObj.getEmpDetailsTbl().getLastName();
    				 }
    				if(smsObj.getPatientDetailsTbl()!=null) {
    				    fullName= util.getPatientName2(smsObj.getPatientDetailsTbl());
    				 }
    				if(smsObj.getTemporaryPatientTbl()!=null && smsObj.getTemporaryPatientTbl().getTempPatientId()!=null){   
        				String msg = "Dear "+smsObj.getTemporaryPatientTbl().getTempPatientName()+", your appointment with Dr. "+doctorName+" is rescheduled to "+sdf1.format(smsObj.getShedulingDate())+" "+smsObj.getAmpm()+" - Crane Global Solutions Limited. -CGSL";
						if(smsObj.getTemporaryPatientTbl().getTempMobileNo()!=null && !smsObj.getTemporaryPatientTbl().getTempMobileNo().equals("")){
							util.smsMethod(smsObj.getTemporaryPatientTbl().getTempMobileNo(), msg);
						}
					}else{
        				String msg = "Dear "+fullName+", your appointment with Dr. "+doctorName+" is rescheduled to "+sdf1.format(smsObj.getShedulingDate())+" "+smsObj.getAmpm()+" - Crane Global Solutions Limited. -CGSL";
						if(smsObj.getPatientDetailsTbl()!=null && smsObj.getPatientDetailsTbl().getMobile()!=null && !smsObj.getPatientDetailsTbl().getMobile().equals("")){
							util.smsMethod(smsObj.getPatientDetailsTbl().getMobile(), msg);
						}
					}
    				request.setAttribute("status","Successfully ReSchedule Updated with ID : "+schedulingIDreSchedule);
    			}else{
    				request.setAttribute("status","Failed To Re-Schedule");
    			}
			}else{
				request.setAttribute("status","Please Book Slot First");
			}
			displayDate(request, response,request.getParameter("slotDate"));
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");			
	}
	public ActionForward cancelSlot(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	try{
    		HttpSession session		=	request.getSession(false);
    		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String cancedBy			=	util.getDoctorFullName(user.getEmpDetailsTbl());
    		String id				=	request.getParameter("cancellationId");
    		String remarks			=	request.getParameter("reasonForCancellation");
    		UtilityDAO utilityDao=UtilityDAO.getInstance();
    		String currentDate= utilityDao.getCurrentServerDate();
    		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aaa");
    		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
    		java.util.Date resultdate 			=	new java.util.Date(serverTime);
    		String todayTime=sdf.format(resultdate);
    		DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    		DateFormat df1 = new SimpleDateFormat("dd-MM-yyyy");
    		DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aaa");
    		ShedulingDetailsTbl sdt =(ShedulingDetailsTbl)util.getObject("ShedulingDetailsTbl","shedulingId",id,0,0);
    		if(id!=null && !id.equals("") && remarks!=null && !remarks.equals("") ){
    			sdt.setShedulingStatus("Cancel");
    			sdt.setGeneratedBy(cancedBy);
    			sdt.setGeneratedDate(df.parse(currentDate));
    			sdt.setGeneratedTime(df2.parse(todayTime));
    			sdt.setReasonForCancellation(remarks);
    		    util.update(sdt);
    		}
    		String message="",fullName="",doctorName="",mobile="",tempName="",tempMobile="";
    		if(mobile!=null){
    			if(sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getPatientId()!=null) {
    				mobile = util.getPatientMobileFromPatientId(sdt.getPatientDetailsTbl().getPatientId());
    			}
			}
    		if(tempMobile!=null) {
    			if(sdt.getTemporaryPatientTbl()!=null && sdt.getTemporaryPatientTbl().getTempPatientId()!=null) {
    				tempMobile = util.getTempPatientMobileFromPatientId(sdt.getTemporaryPatientTbl().getTempPatientId());
    			}
    		}
    		if(sdt.getTemporaryPatientTbl()!=null && sdt.getTemporaryPatientTbl().getTempPatientName()!=null) {
    			tempName = sdt.getTemporaryPatientTbl().getTempPatientName();
    		}
    		if(sdt!=null && sdt.getPatientDetailsTbl()!=null) {
       		 fullName= util.getPatientName2(sdt.getPatientDetailsTbl());
       		}
			 if(sdt.getEmpDetailsTbl()!=null && sdt.getEmpDetailsTbl().getFirstName()!=null && sdt.getEmpDetailsTbl().getLastName()!=null){
					doctorName =sdt.getEmpDetailsTbl().getFirstName()+" "+sdt.getEmpDetailsTbl().getLastName();
			 }
    		 if(sdt!=null){
					if(sdt.getTemporaryPatientTbl()!=null && sdt.getTemporaryPatientTbl().getTempPatientId()!=null){
						message  =	"Dear "+tempName+", your appointment with Dr. "+doctorName+" scheduled on "+df1.format(sdt.getShedulingDate())+" "+sdt.getAmpm()+" is cancelled - Crane Global Solutions Limited. -CGSL";
						util.smsMethod(tempMobile, message);
					}else if(sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getPatientId()!=null){
						message  =	"Dear "+fullName+", your appointment with Dr. "+doctorName+" scheduled on "+df1.format(sdt.getShedulingDate())+" "+sdt.getAmpm()+" is cancelled - Crane Global Solutions Limited. -CGSL";
						util.smsMethod(mobile, message);
					}
					
				}
    		String slotDate	=	request.getParameter("slotDate");
    		 
    		displayDate(request, response, slotDate);
    		
    	}catch(Exception e){
    		util.printStackTraceMessage(e);
    		log.error(e);
    	}
		return mapping.findForward("success");
	}   
	
	public ActionForward doctorStatuswithdate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	try{
    		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
    		SimpleDateFormat sdf2 = new SimpleDateFormat("MM/dd/yyyy");
    		String t1	=	"";
    		String t2	=	"";
    		
    		String date	=	"";
    		String empCode=	"";
    		
    		if(request.getParameter("date")!=null){
    			date	=	sdf2.format(sdf1.parse(request.getParameter("date")));
    		}
    		if(request.getParameter("empCode")!=null){
    			empCode	=	request.getParameter("empCode");
    		}
    		if(request.getParameter("time1")!=null && request.getParameter("time2")!=null ){
    			t1	=	date+" "+request.getParameter("time1");
    			t2	=	date+" "+request.getParameter("time2");
    		}
    		Service1Locator loc	=	new Service1Locator();
    		IService1 ser		=	loc.getBasicHttpBinding_IService1();
    		String status 	=	ser.getDoctorStatuswithdatestring(empCode,t1,t2);
    		response.getWriter().print(status);
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	} 
	
	//added by Srikar for Previous Consultation
	  public ActionForward searchPreviousEncounter2(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
			String patId=request.getParameter("patientId");
			
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchPreviousEncounters2(patId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				for(EpisodeServiceRenderedTbl l : list) {
					JsonArray row 				= 	new JsonArray();
					//episode id
					if(l!=null) {
					
					if(l.getEpisodeDetailsTbl().getEpisodeId()!=null){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//emp details fisrt name
					
					String Name= util.getDoctorFullName(l.getEpisodeDetailsTbl().getEmpDetailsTbl());
					if(l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					   row.add(new JsonPrimitive(Name));
				   } else{
					   row.add(new JsonPrimitive(""));
				   }
					//gen date
					if(l.getMasterDepartmentTbl()!=null && l.getMasterDepartmentTbl().getDepartmentDesc()!=null){
						row.add(new JsonPrimitive(l.getMasterDepartmentTbl().getDepartmentDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					if(l.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getEpisodeDetailsTbl().getStatus()!=null){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getEpisodeDetailsTbl().getEpisodeType()!=null){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getGeneratedDate()!=null && l.getServicePrice()==0){
		     			row.add(new JsonPrimitive("-"));
					}else{
						row.add(new JsonPrimitive((sdf.format(l.getGeneratedDate()))));
					}
					data.add(row);
					}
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
				util.printStackTraceMessage(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
// Anil kumar. 
	  
	  public ActionForward digitalScreanSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection list = new ArrayList();
		JsonArray antibArray = new JsonArray();
	        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
	        SimpleDateFormat sdf1 = new SimpleDateFormat("hh:mm a");
	        long countValuesforGeneral = 0;
	      JsonObject digitalScreanSearch = null;
		list = dao.digitalScreanSearch();
		try {
			Iterator al = list.iterator();
			while (al.hasNext()) {
				digitalScreanSearch = new JsonObject();
				Object[] bean = (Object[]) al.next();
				Integer len = bean.length;
				digitalScreanSearch.addProperty("rosterId", String.valueOf(bean[0]));
				digitalScreanSearch.addProperty("departmentDesc", String.valueOf(bean[1]));
				if(bean[4]!=null) {
					digitalScreanSearch.addProperty("firstName", String.valueOf(bean[2]));
				}
				if(bean[4]!=null) {
					digitalScreanSearch.addProperty("middleName", String.valueOf(bean[3]));
				}
				if(bean[4]!=null) {
					digitalScreanSearch.addProperty("lastName", String.valueOf(bean[4]));
				}
				digitalScreanSearch.addProperty("qualification", String.valueOf(bean[5]));
				digitalScreanSearch.addProperty("rosterDate", String.valueOf(bean[6]));
				String doctTimings  = "";
				String break1 		=   "";
				String break2 		=   "";
				String break3 		=   "";
				String partlbreak   =  "";
				
				if(bean[8]!=null  && bean[9]!=null) {
					doctTimings = String.valueOf(sdf1.format(bean[8]) +" - " + sdf1.format(bean[9]));
				}
				if(bean[14]!=null  && bean[15]!=null) { //break1 fromtime
					break1 = String.valueOf(sdf1.format(bean[14]) +" - " + sdf1.format(bean[15]));
				}
				if(bean[16]!=null  && bean[17]!=null) {
					break2 = String.valueOf(sdf1.format(bean[16]) +" - " + sdf1.format(bean[17]));
				}
				if(bean[18]!=null  && bean[19]!=null) { 
					break3 = String.valueOf(sdf1.format(bean[18]) +" - " + sdf1.format(bean[19]));
				}
				if(bean[20]!=null  && bean[21]!=null) { 
					partlbreak = String.valueOf(bean[20] +" - " + bean[21]);
				}
				
				if(!doctTimings.equals("")) {
					doctTimings=doctTimings;
				}
				if(!break1.equals("")) {
					doctTimings = String.valueOf(sdf1.format(bean[8]) +" - " + sdf1.format(bean[14]));
				} 
				if(!break2.equals("")) {
					doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[15]) +" - " + sdf1.format(bean[16]));
				} 
				if(!break3.equals("")) {
					doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[18]));
				}
				
				if(!break1.equals("")) {
					if(!break2.equals("") && !break3.equals("") && bean[19] !=null && !(bean[19].equals(bean[9])) ) {
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
					}else if((!break2.equals("") || !break3.equals("")) && (bean[19]!=null && !(bean[19].equals(bean[9])))) {
						if(!break2.equals("")) {
							doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[9]));
						}else {
							doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
						}
						//doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
					}else if(bean[19]!=null && !(bean[19].equals(bean[9]))){
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[15]) +" - " + sdf1.format(bean[9]));
					}else {
						doctTimings = doctTimings;
					}
				}else if(!break2.equals("")) {
					//doctTimings = doctTimings+"@"+String.valueOf(sdf.format(bean[17]) +" - " + sdf1.format(bean[9]));
					if(!break3.equals("") &&  (bean[19]!=null && !(bean[19].equals(bean[9])))) {
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
					}else if(bean[19]!=null && !(bean[19].equals(bean[9]))){
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[9]));
					}else {
						doctTimings = doctTimings;	
					}
				}else if(!break3.equals("")&& !(bean[19]!=null && bean[19].equals(bean[9]))) {
					doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
				}else {
					doctTimings = doctTimings;	
				}
				
				//digitalScreanSearch.addProperty("rosterTimings", String.valueOf(sdf.format(bean[8])+" - "+sdf.format(bean[9]))); 
				digitalScreanSearch.addProperty("rosterTimings",doctTimings);
				digitalScreanSearch.addProperty("maxPatients", String.valueOf(bean[10]));
				digitalScreanSearch.addProperty("dayId", String.valueOf(bean[11]));
				digitalScreanSearch.addProperty("roomNo", String.valueOf(bean[12]));
				countValuesforGeneral = getMaxPatienteIdCountForGeneral(Long.parseLong(bean[13].toString()));
				digitalScreanSearch.addProperty("patientCountforGeneral", countValuesforGeneral);
				antibArray.add(digitalScreanSearch);
			}

			response.setContentType("text/html");
			response.getWriter().print("{\"digitalScreanSearch\":" + antibArray.toString() + "}");
			PrintWriter out = response.getWriter();
			out.flush();
			if (!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			log.error(e);
			util.printStackTraceMessage(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}    
   
	  public long getMaxPatienteIdCountForGeneral(long employeeId) {
		  Date currentDate = new Date();
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
			String formattedDate = dateFormat.format(currentDate);
			 long id  = 0L;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				id = (Long)session.createQuery("select count(*) from EpisodeServiceRenderedTbl esrt where esrt.empDetailsTblOnBehalfOrderBy.employeeId="+employeeId+" and esrt.deleteFlag='1' and esrt.episodeDetailsTbl.generatedDate='"+formattedDate+"' ").uniqueResult();
				session.getTransaction().commit();
			}
			catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return id;
		}
	  
// fetcing the data for the specility  
  public ActionForward digitalScreanForSpecility(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection list = new ArrayList();
		JsonArray antibArray = new JsonArray();
		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf1 = new SimpleDateFormat("hh:mm a");
		Date currentDate = new Date();
		String formattedTime = sdf.format(currentDate);
		Date currrentTime = sdf.parse(formattedTime);
		long countValues = 0;
		JsonObject digitalScreanSearch = null;
		list = dao.digitalScreanForSpecilitySearch();
		try {
			Iterator al = list.iterator();
			while (al.hasNext()) {
				digitalScreanSearch = new JsonObject();
				Object[] bean = (Object[]) al.next();
				Integer len = bean.length;
				String FromTime = sdf.format(bean[8]);
				String ToTime = sdf.format(bean[9]);
				Date doctorFromTime = sdf.parse(FromTime);
				Date doctorToTime = sdf.parse(ToTime);
				long fromdiference = doctorFromTime.getTime() - currrentTime.getTime();
				long todiference = doctorToTime.getTime() - currrentTime.getTime();
				//if(doctorFromTime.before(currrentTime) && doctorToTime.after(currrentTime) ) {
				if(currrentTime.after(doctorFromTime) && currrentTime.before(doctorToTime) || ((doctorFromTime.compareTo(currrentTime)==0)|| (doctorToTime.compareTo(currrentTime)==0))) {
					digitalScreanSearch.addProperty("rosterId", String.valueOf(bean[0]));
					if(bean[14]!=null) {
						digitalScreanSearch.addProperty("doctordetails", String.valueOf(bean[14]));
					}
					if(bean[2]!=null) {
						digitalScreanSearch.addProperty("firstName", String.valueOf(bean[2]));
					}
					if(bean[3]!=null) {
						digitalScreanSearch.addProperty("middleName", String.valueOf(bean[3]));
					}
					if(bean[3]!=null) {
						digitalScreanSearch.addProperty("lastName", String.valueOf(bean[4]));
					}
					digitalScreanSearch.addProperty("qualification", String.valueOf(bean[5]));
					digitalScreanSearch.addProperty("rosterDate", String.valueOf(bean[6]));
					digitalScreanSearch.addProperty("rosterTimings",String.valueOf(sdf1.format(bean[8]) +" - " + sdf1.format(bean[9])));
					//digitalScreanSearch.addProperty("rosterTimings",doctTimings);
					digitalScreanSearch.addProperty("maxPatients", String.valueOf(bean[10]));
					digitalScreanSearch.addProperty("dayId", String.valueOf(bean[11]));
					digitalScreanSearch.addProperty("roomNo", String.valueOf(bean[12]));
					countValues = getMaxPatienteIdCount(Long.parseLong(bean[13].toString()));
					digitalScreanSearch.addProperty("patientCount", countValues);
					antibArray.add(digitalScreanSearch);
				}
			}

			response.setContentType("text/html");
			response.getWriter().print("{\"digitalScreenForSpacilitySearch\":" + antibArray.toString() + "}");
			PrintWriter out = response.getWriter();
			out.flush();
			if (!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			log.error(e);
			util.printStackTraceMessage(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
  
  public long getMaxPatienteIdCount(long employeeId) {
	  Date currentDate = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
		String formattedDate = dateFormat.format(currentDate);
		 long id  = 0L;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//id = (Long)session.createQuery("select count(*) from EpisodeDetailsTbl esrt where esrt.empDetailsTbl.employeeId="+employeeId+"  and esrt.generatedDate='"+formattedDate+"' and esrt.episodeType='opd' ").uniqueResult();
			id = (Long)session.createQuery("select count(*) from EpisodeServiceRenderedTbl esrt where esrt.empDetailsTblOnBehalfOrderBy.employeeId="+employeeId+" and esrt.deleteFlag='1'  and esrt.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'    and esrt.episodeDetailsTbl.generatedDate='"+formattedDate+"' and esrt.episodeDetailsTbl.episodeType='opd' ").uniqueResult();
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return id;
	}
	  //Added by Anil Kumar for bulk scheduling.
  public ActionForward cancelBulkSlots(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {                
      log.info("***************cancelBulkSlots**************");
      try{
              HttpSession session                =        request.getSession(false);
              UserProfilesTbl user        =        (UserProfilesTbl)session.getAttribute("LoginDetails");
                  String cancedBy                        =        util.getDoctorFullName(user.getEmpDetailsTbl());
              String cancelIds                                =        request.getParameter("bulckcancellids");
              String remarks                        =        request.getParameter("reasonForCancellation");
              UtilityDAO utilityDao=UtilityDAO.getInstance();
              String currentDate= utilityDao.getCurrentServerDate();
              SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aaa");
              long serverTime                                         =        System.currentTimeMillis(); // Get current server time.
              java.util.Date resultdate                         =        new java.util.Date(serverTime);
              String todayTime=sdf.format(resultdate);
              DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
              DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aaa");
              boolean flag=false;
              String message="",fullName="",doctorName="",mobile="",tempName="",tempMobile="";
              if(cancelIds!=null && !cancelIds.equals("") && remarks!=null && !remarks.equals("") ){
                      String[] cancelIdArray = cancelIds.split(",");
                          for (String cancelId : cancelIdArray) {
                                  ShedulingDetailsTbl sdt = (ShedulingDetailsTbl)util.getObject("ShedulingDetailsTbl", "shedulingId", cancelId, 0, 0);
                                  sdt.setShedulingStatus("Cancel");
                                  sdt.setGeneratedBy(cancedBy);
                                  sdt.setGeneratedDate(resultdate);
                                  sdt.setGeneratedTime(df2.parse(todayTime));
                                  sdt.setReasonForCancellation(remarks);
                                  flag = util.update(sdt);
                                  if(flag) {
                                	  if(mobile!=null){
                              			if(sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getPatientId()!=null) {
                              				mobile = util.getPatientMobileFromPatientId(sdt.getPatientDetailsTbl().getPatientId());
                              			}
                          			}
                              		if(tempMobile!=null) {
                              			if(sdt.getTemporaryPatientTbl()!=null && sdt.getTemporaryPatientTbl().getTempPatientId()!=null) {
                              				tempMobile = util.getTempPatientMobileFromPatientId(sdt.getTemporaryPatientTbl().getTempPatientId());
                              			}
                              		}
                              		if(sdt.getTemporaryPatientTbl()!=null && sdt.getTemporaryPatientTbl().getTempPatientName()!=null) {
                              			tempName = sdt.getTemporaryPatientTbl().getTempPatientName();
                              		}
                              		if(sdt!=null && sdt.getPatientDetailsTbl()!=null) {
                                 		 fullName= util.getPatientName2(sdt.getPatientDetailsTbl());
                                 		}
                          			 if(sdt.getEmpDetailsTbl()!=null && sdt.getEmpDetailsTbl().getFirstName()!=null && sdt.getEmpDetailsTbl().getLastName()!=null){
                          					doctorName =sdt.getEmpDetailsTbl().getFirstName()+" "+sdt.getEmpDetailsTbl().getLastName();
                          			 }
                          			 if(sdt!=null){
                     					if(sdt.getTemporaryPatientTbl()!=null && sdt.getTemporaryPatientTbl().getTempPatientId()!=null){
                     						message  =	"Dear "+tempName+", your appointment with Dr. "+doctorName+" scheduled on "+df.format(sdt.getShedulingDate())+" "+sdt.getAmpm()+" is cancelled - Crane Global Solutions Limited. -CGSL";
                     						util.smsMethod(tempMobile, message);
                     					}else if(sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getPatientId()!=null){
                     						message  =	"Dear "+fullName+", your appointment with Dr. "+doctorName+" scheduled on "+df.format(sdt.getShedulingDate())+" "+sdt.getAmpm()+" is cancelled - Crane Global Solutions Limited. -CGSL";
                     						util.smsMethod(mobile, message);
                     					}
                     					
                     				}
                                  }
                          }
                      
              }
              String slotDate        =        request.getParameter("slotDate");
            displayDate(request, response, slotDate);
       	}catch(Exception e){
              util.printStackTraceMessage(e);
              log.error(e);
      }
          return mapping.findForward("success");
  }
 
  //commented by varshini
//fetcing the data for the specility  
/* public ActionForward digitalScreanForSpecility(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection list = new ArrayList();
		JsonArray antibArray = new JsonArray();
		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf1 = new SimpleDateFormat("hh:mm a");
		long countValues = 0;
		JsonObject digitalScreanSearch = null;
		list = dao.digitalScreanForSpecilitySearch();
		try {
			Iterator al = list.iterator();
			while (al.hasNext()) {
				digitalScreanSearch = new JsonObject();
				Object[] bean = (Object[]) al.next();
				Integer len = bean.length;
				digitalScreanSearch.addProperty("rosterId", String.valueOf(bean[0]));
				digitalScreanSearch.addProperty("departmentDesc", String.valueOf(bean[1]));
				if(bean[2]!=null) {
					digitalScreanSearch.addProperty("firstName", String.valueOf(bean[2]));
				}
				if(bean[3]!=null) {
					digitalScreanSearch.addProperty("middleName", String.valueOf(bean[3]));
				}
				if(bean[3]!=null) {
					digitalScreanSearch.addProperty("lastName", String.valueOf(bean[4]));
				}
				digitalScreanSearch.addProperty("qualification", String.valueOf(bean[5]));
				digitalScreanSearch.addProperty("rosterDate", String.valueOf(bean[6]));
				
				//rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time
				
				String doctTimings  = "";
				String break1 		=   "";
				String break2 		=   "";
				String break3 		=   "";
				String partlbreak   =  "";
				
				if(bean[8]!=null  && bean[9]!=null) {
					doctTimings = String.valueOf(sdf1.format(bean[8]) +" - " + sdf1.format(bean[9]));
				}
				if(bean[14]!=null  && bean[15]!=null) { //break1 fromtime
					break1 = String.valueOf(sdf1.format(bean[14]) +" - " + sdf1.format(bean[15]));
				}
				if(bean[16]!=null  && bean[17]!=null) {
					break2 = String.valueOf(sdf1.format(bean[16]) +" - " + sdf1.format(bean[17]));
				}
				if(bean[18]!=null  && bean[19]!=null) { 
					break3 = String.valueOf(sdf1.format(bean[18]) +" - " + sdf1.format(bean[19]));
				}
				if(bean[20]!=null  && bean[21]!=null) { 
					partlbreak = String.valueOf(bean[20] +" - " + bean[21]);
				}
				
				if(!doctTimings.equals("")) {
					doctTimings=doctTimings;
				}
				if(!break1.equals("") && bean[8]!=null   && bean[14]!=null) {
					doctTimings = String.valueOf(sdf1.format(bean[8]) +" - " + sdf1.format(bean[14]));
				} 
				if(!break2.equals("") && bean[15]!=null   && bean[16]!=null) {
					doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[15]) +" - " + sdf1.format(bean[16]));
				} 
				if(!break3.equals("") && bean[17]!=null   && bean[18]!=null) {
					doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[18]));
				}
				
				if(!break1.equals("")) {
					if(!break2.equals("") && !break3.equals("") && bean[19] !=null && bean[19].equals(bean[9]) ) {
						doctTimings = doctTimings;
					//}else if((!break2.equals("") || !break3.equals("")) && (bean[19]!=null && !(bean[19].equals(bean[9])))) {
					}else if((!break2.equals("") && (!break3.equals("")) && (bean[19]!=null && !(bean[19].equals(bean[9]))))) {
						if(!break2.equals("") && !break3.equals("")) {
							//doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[9]));
							doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
						}else if(!break2.equals("")) {
							doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[16]) +" - " + sdf1.format(bean[9]));
						}else {
							doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[15]) +" - " + sdf1.format(bean[9]));
						}
						//doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
					}else if(!break2.equals("") && bean[17] !=null && bean[17].equals(bean[9])) {
						doctTimings = doctTimings;
					}else if(!break2.equals("")) {
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[9]));
					}else if(bean[15] !=null && bean[15].equals(bean[9])) {
						doctTimings = doctTimings;
					}else {
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[15]) +" - " + sdf1.format(bean[9]));
					}
				}else if(!break2.equals("")) {
					//doctTimings = doctTimings+"@"+String.valueOf(sdf.format(bean[17]) +" - " + sdf1.format(bean[9]));
					if(!break3.equals("") &&  (bean[19]!=null && !(bean[19].equals(bean[9])))) {
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
					}else if(bean[19]!=null && !(bean[19].equals(bean[9]))){
						doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[17]) +" - " + sdf1.format(bean[9]));
					}else {
						doctTimings = doctTimings +"@"+String.valueOf(sdf1.format(bean[16]) +" - " + sdf1.format(bean[9]));;	
					}
				}else if(!break3.equals("") && !(bean[19]!=null && bean[19].equals(bean[9]))) {
					doctTimings = doctTimings+"@"+String.valueOf(sdf1.format(bean[19]) +" - " + sdf1.format(bean[9]));
				}else {
					doctTimings = doctTimings;	
				}*/
				
				/*if(!partlbreak.equals("")) {  //20 and 21
					if(!break1.equals(partlbreak)) {
						doctTimings=doctTimings+"@"+partlbreak;
					}else if(!break2.equals(partlbreak)) {
						doctTimings=doctTimings+"@"+partlbreak;
					}else if(!break3.equals(partlbreak)) {
						doctTimings=doctTimings+"@"+partlbreak;
					}else {
						doctTimings=doctTimings+"@"+partlbreak;
					}
				}*/
				//digitalScreanSearch.addProperty("rosterTimings",String.valueOf(sdf.format(bean[8]) +" - " + sdf.format(bean[9])));
			/*	digitalScreanSearch.addProperty("rosterTimings",doctTimings);
				digitalScreanSearch.addProperty("maxPatients", String.valueOf(bean[10]));
				digitalScreanSearch.addProperty("dayId", String.valueOf(bean[11]));
				digitalScreanSearch.addProperty("roomNo", String.valueOf(bean[12]));
				countValues = getMaxPatienteIdCount(Long.parseLong(bean[13].toString()));
				digitalScreanSearch.addProperty("patientCount", countValues);
				antibArray.add(digitalScreanSearch);
			}

			response.setContentType("text/html");
			response.getWriter().print("{\"digitalScreenForSpacilitySearch\":" + antibArray.toString() + "}");
			PrintWriter out = response.getWriter();
			out.flush();
			if (!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			log.error(e);
			util.printStackTraceMessage(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
  
	  
}
  }
*/
}
