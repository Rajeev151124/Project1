package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.DiabeticChartTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.LabResultTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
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
@SuppressWarnings({"unchecked","rawtypes"})

public class NursingDiabeticDBAction extends DispatchAction {	
	Utility util 				= 	Utility.getInstance(); 
	NursingDiabeticDAO 		dao	=	new NursingDiabeticDAO();
	org.apache.log4j.Logger	log	=	Logger.getLogger(NursingNotesDBAction.class);
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			ArrayList fetchlist 		= 	null;
			DiabeticChartTbl fetchbean	=	(DiabeticChartTbl)form;	
			PatientDetailsTbl pat		=	null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat		=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				fetchbean.setPatientDetailsTbl(pat);
			}
			boolean emgflag		=	dao.getEmergencyPatient(fetchbean);
			if(emgflag==true) {
				fetchlist		=	dao.getFetchDiabeticDetails(fetchbean);		
				if(fetchlist!=null && fetchlist.size()>0) {
					request.setAttribute("searchdiabeticlist", fetchlist);
					request.setAttribute("searchlist", fetchlist);						
						request.setAttribute("Banner","NursingDiabeticChart");
						HttpSession sess = request.getSession(true);
						sess.setAttribute("BannerList",0);
					Iterator it	=	fetchlist.iterator();
					while(it.hasNext()) {
						DiabeticChartTbl NDiabeticVO	=	(DiabeticChartTbl)it.next();
						request.setAttribute("Nursinglist", NDiabeticVO);
						request.setAttribute("nursediabeticbean", fetchbean);
						request.setAttribute("DiabeticFetchList", fetchlist);
						return mapping.findForward("success");
					}				
				}else {
					request.setAttribute("status","Lab Test Not Performed/Episode Staus Closed");
					return mapping.findForward("success");
				}
			} else {	
				boolean diabeticflag	=	false;
				diabeticflag			=	dao.getNursingAssessmentDoneOrNot(fetchbean);
				if(diabeticflag) {			
					fetchlist			=	dao.getFetchDiabeticDetails(fetchbean);	
					if(fetchlist!=null && fetchlist.size()>0)	{
						request.setAttribute("searchdiabeticlist", fetchlist);
						request.setAttribute("searchlist", fetchlist);						
							request.setAttribute("Banner","NursingDiabeticChart");
							javax.servlet.http.HttpSession sess = request.getSession(true);
							sess.setAttribute("BannerList",0);
						Iterator it	=	fetchlist.iterator();
						while(it.hasNext()) {
							DiabeticChartTbl NDiabeticVO	=	(DiabeticChartTbl)it.next();
							request.setAttribute("Nursinglist", NDiabeticVO);
							request.setAttribute("nursediabeticbean", fetchbean);
							request.setAttribute("DiabeticFetchList", fetchlist);
							return mapping.findForward("success");
						}				
					}else {
						request.setAttribute("status","Lab Test Not Performed");
						return mapping.findForward("success");
					}
				}else {
					request.setAttribute("status","Nurse Assessment Not Performed");	
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");		
	}   
	
		/**
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return patients list
		 * @throws Exception
		 */
		public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			Collection<DiabeticChartTbl> list	    =	new ArrayList<DiabeticChartTbl>();
			DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
			String fromDate1						=	request.getParameter("fromDate1");
			String toDate1							=	request.getParameter("toDate1");
			Date fromDate							=	null;
			Date toDate								=	null;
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
			EntityWithPageCount ep	=	dao.searchDC(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				
				for(DiabeticChartTbl l : list) {
					JsonArray row 				= 	new JsonArray();
					row.add(new JsonPrimitive(l.getDiabeticChartId()));
					if(l.getPatientDetailsTbl()!=null){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName()!=null  && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName()!=null   && !l.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
					}else if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") ){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()));
					}else if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getLastName()!=null   && !l.getPatientDetailsTbl().getLastName().equals("") ){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getLastName()));
					}else if(l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName()!=null   && !l.getPatientDetailsTbl().getLastName().equals("") ){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
					}else if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
					}else if(l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()));
					}else if(l.getPatientDetailsTbl().getLastName()!=null && !l.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(l.getPatientDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getEpisodeDetailsTbl()!=null){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getMasterDepartmentTbl()!=null){
						row.add(new JsonPrimitive(l.getMasterDepartmentTbl().getDepartmentDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getBloodSugar()!=null){
						row.add(new JsonPrimitive(l.getBloodSugar()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getInsulinOrdered()!=null){
						row.add(new JsonPrimitive(l.getInsulinOrdered()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getDoseOrdered()!=null){
						row.add(new JsonPrimitive(l.getDoseOrdered()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getCreatedDate()!=null){
						String date=util.convertDateFormat(l.getCreatedDate());
						row.add(new JsonPrimitive(date));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getCreatedTime()!=null){
						row.add(new JsonPrimitive(timeFormatter.format(l.getCreatedTime())));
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
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
		
		public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				
				DiabeticChartTbl dvo	=	(DiabeticChartTbl)form;
				String diabeticChartId							=	request.getParameter("diabeticChartId");
				ArrayList arrayList 	=	util.tableDetails("DiabeticChartTbl", "diabeticChartId",diabeticChartId );
				Iterator it				=	arrayList.iterator();
				while(it.hasNext()) {
					dvo					=	(DiabeticChartTbl)it.next();
				}
				request.setAttribute("Nursinglist", dvo);
				request.setAttribute("buttonText",new String("update"));	
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("display");
		}

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {		
		
		try {  
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DiabeticChartTbl nursebean=(DiabeticChartTbl)form;		
				NurseActivityTbl diabeticbean=new NurseActivityTbl();
				PatientDetailsTbl pat		=	new PatientDetailsTbl();
				EpisodeDetailsTbl episode 	=	new EpisodeDetailsTbl();
				MasterDepartmentTbl dept 	= 	new MasterDepartmentTbl();
				MasterWardTbl ward 			= 	new  MasterWardTbl();
				MasterBedTbl bed 			= 	new MasterBedTbl();
				EmpDetailsTbl empnurseId 	=	new EmpDetailsTbl();
				EmpDetailsTbl consultingid 	=	new EmpDetailsTbl();
				EmpDetailsTbl doctorOrderid = 	new EmpDetailsTbl();
				LabResultTbl labResultTbl 	=	new LabResultTbl();
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					nursebean.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
					nursebean.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("consultantID")!=null && !request.getParameter("consultantID").equals("")){
					consultingid.setEmployeeId(Long.parseLong(request.getParameter("consultantID")));
					nursebean.setEmpDetailsTblByConsultantId(consultingid);
				}
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId").toString()));
					nursebean.setMasterDepartmentTbl(dept);
				}
				if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
					ward.setWardId(Integer.parseInt(request.getParameter("wardID").toString()));
					nursebean.setMasterWardTbl(ward);
				}
				if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
					bed.setBedId(Integer.parseInt(request.getParameter("bedID").toString()));
					nursebean.setMasterBedTbl(bed);
				}
				if(request.getParameter("doctorOrdered")!=null && !request.getParameter("doctorOrdered").equals("")){
					doctorOrderid.setEmployeeId(Long.parseLong(request.getParameter("doctorOrdered")));
					nursebean.setEmpDetailsTblByDoctorOrderedId(doctorOrderid);
				}
				if(request.getParameter("labreultID")!=null && !request.getParameter("labreultID").equals("")){
					labResultTbl.setResultId(request.getParameter("labreultID"));
					nursebean.setLabResultTbl(labResultTbl);
				}
				boolean diabeticflag=false;
				diabeticflag=dao.getNursingAssessmentDoneOrNot(nursebean);
				if(diabeticflag){
					HttpSession session1			=	request.getSession(false);
					int year = Calendar.getInstance().get(Calendar.YEAR);
					UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
					Date date	 =	new Date();
					Calendar cal = Calendar.getInstance();
					cal.getTime();
					nursebean.setCreatedDate(date);
					nursebean.setCreatedTime(cal.getTime());
					nursebean.setCreatedBy(genBy);
					empnurseId.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
					nursebean.setEmpDetailsTblByNurseId(empnurseId);
					String id = util.getCurrentRunningNumber(1038,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && id!="") {
						nursebean.setDiabeticChartId(id);
					}
					boolean saveflag = util.save(nursebean);	
					if(saveflag){
						util.updateCurrentRunningNumber(1038,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						EmpDetailsTbl emp = new EmpDetailsTbl();
						emp.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//this is nurse id
						diabeticbean.setEmpDetailsTbl(emp);
						if(request.getParameter("processName")!=null){
							diabeticbean.setNurseAtivityName(request.getParameter("processName"));
						}
						diabeticbean.setProcessId(id);
						util.save(diabeticbean);
						request.setAttribute("status", "Diabetic Chart created successfully ");
					}else{
						request.setAttribute("status", "Failed To Create Diabetic Chart");
					}
				} else	{
					request.setAttribute("diabeticStatus","Nurse Assessment Not Performed");	
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}	
		return mapping.findForward("success");									
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {		
		
		try {  
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DiabeticChartTbl nursebean	=	(DiabeticChartTbl)form;		
				PatientDetailsTbl pat		=	null;
				EpisodeDetailsTbl episode 	= 	null;
				MasterDepartmentTbl dept 	= 	null;
				MasterWardTbl ward 			=	null;
				MasterBedTbl bed 			=	null;
				EmpDetailsTbl empnurseId 	= 	new EmpDetailsTbl();
				EmpDetailsTbl consultingid 	= 	null;
				EmpDetailsTbl doctorOrderid = 	null;
				LabResultTbl labResultTbl 	=	null;
				SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");	
				DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
				
				if(request.getParameter("diabeticChartId")!=null && !request.getParameter("diabeticChartId").equals("")){
					nursebean.setDiabeticChartId(request.getParameter("diabeticChartId"));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat		=	new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
					nursebean.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode 	= 	new EpisodeDetailsTbl();
					episode.setEpisodeId(request.getParameter("episodeId"));
					nursebean.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("consultantID")!=null && !request.getParameter("consultantID").equals("")){
					consultingid 	= 	new EmpDetailsTbl();
					consultingid.setEmployeeId(Long.parseLong(request.getParameter("consultantID")));
					nursebean.setEmpDetailsTblByConsultantId(consultingid);
				}
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					dept 	= 	new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId").toString()));
					nursebean.setMasterDepartmentTbl(dept);
				}
				if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
					ward 			=	new  MasterWardTbl();
					ward.setWardId(Integer.parseInt(request.getParameter("wardID").toString()));
					nursebean.setMasterWardTbl(ward);
				}
				if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
					bed 			=	new MasterBedTbl();
					bed.setBedId(Integer.parseInt(request.getParameter("bedID").toString()));
					nursebean.setMasterBedTbl(bed);
				}
				if(request.getParameter("doctorOrdered")!=null && !request.getParameter("doctorOrdered").equals("")){
					doctorOrderid = new EmpDetailsTbl();
					doctorOrderid.setEmployeeId(Long.parseLong(request.getParameter("doctorOrdered")));
					nursebean.setEmpDetailsTblByDoctorOrderedId(doctorOrderid);
				}
				if(request.getParameter("createdDate1")!=null && !request.getParameter("createdDate1").equals("")){
					nursebean.setCreatedDate(sdf.parse(request.getParameter("createdDate1")));
				}
				if(request.getParameter("createdTime1")!=null && !request.getParameter("createdTime1").equals("")){
					nursebean.setCreatedTime(timeFormatter.parse(request.getParameter("createdTime1")));
				}
				if(request.getParameter("labreultID")!=null && !request.getParameter("labreultID").equals("")){
					labResultTbl 	=	new LabResultTbl();
					labResultTbl.setResultId(request.getParameter("labreultID"));
					nursebean.setLabResultTbl(labResultTbl);
				}
				HttpSession session1	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
				nursebean.setCreatedBy(genBy);
				empnurseId.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
				nursebean.setEmpDetailsTblByNurseId(empnurseId);
				boolean flag			=	dao.checkUpdateStatus(nursebean);
				if(flag){
					request.setAttribute("status", "Diabetic Chart Record already exist ");
					request.setAttribute("Nursinglist",nursebean);
				}else {
					Boolean updateFlag	= 	util.update(nursebean);
					if(updateFlag==true){
						request.setAttribute("status", "Diabetic Chart Updated Successfully ");
					}else {
						request.setAttribute("status", " Failed to Update Diabetic Chart");
						request.setAttribute("Nursinglist",nursebean);
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}	
		return mapping.findForward("success");									
	}

}//End Class.



