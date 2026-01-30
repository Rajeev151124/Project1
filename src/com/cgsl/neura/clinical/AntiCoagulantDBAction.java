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

import com.cgsl.neura.bean.AntiCoagulantChartTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterTestTbl;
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
@SuppressWarnings({"rawtypes","unchecked"})

public class AntiCoagulantDBAction extends DispatchAction {
	org.apache.log4j.Logger log 	=	Logger.getLogger(AntiCoagulantDBAction.class);
	Utility util 					= 	Utility.getInstance(); 
	AntiCoagulantDAO dao			=	new AntiCoagulantDAO();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list 				= 	new ArrayList();
		AntiCoagulantChartTbl bean	=	(AntiCoagulantChartTbl)form;
		PatientDetailsTbl pat = new PatientDetailsTbl();
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
		}
		list	=	dao.selectFromDb(bean);
		if(list!=null && list.size()!=0) {
			Iterator it=list.iterator();
			while(it.hasNext()) {
				AntiCoagulantChartTbl list1=(AntiCoagulantChartTbl)it.next();
				request.setAttribute("FormBean", list1);
			}
		} else {
			request.setAttribute("status"," No Records Found ");
		}
		return mapping.findForward("success");
	}

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception	{		
		
		try {  
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AntiCoagulantChartTbl bean=(AntiCoagulantChartTbl)form;		
				NurseActivityTbl nurseActbean=new NurseActivityTbl();
				PatientDetailsTbl pat	=	null;
				EpisodeDetailsTbl episode = null;
				MasterDepartmentTbl dept = null;
				MasterWardTbl ward = null;
				MasterBedTbl bed = null;
				EmpDetailsTbl empnurseId = new EmpDetailsTbl();
				EmpDetailsTbl consultingid = null;
				EmpDetailsTbl doctorOrderid = null;
				MasterTestTbl test = null;
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(request.getParameter("episodeID"));
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("consultantID")!=null && !request.getParameter("consultantID").equals("")){
					consultingid = new EmpDetailsTbl();
					consultingid.setEmployeeId(Long.parseLong(request.getParameter("consultantID")));
				}
				bean.setEmpDetailsTblByConsultantId(consultingid);
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					dept = new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId").toString()));
				}
				bean.setMasterDepartmentTbl(dept);
				if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
					ward = new  MasterWardTbl();
					ward.setWardId(Integer.parseInt(request.getParameter("wardID").toString()));
				}
				bean.setMasterWardTbl(ward);
				if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
					bed = new MasterBedTbl();
					bed.setBedId(Integer.parseInt(request.getParameter("bedID").toString()));
				}
				bean.setMasterBedTbl(bed);
				if(request.getParameter("doctorOrdered")!=null && !request.getParameter("doctorOrdered").equals("")){
					doctorOrderid = new EmpDetailsTbl();
					doctorOrderid.setEmployeeId(Long.parseLong(request.getParameter("doctorOrdered")));
				}
				bean.setEmpDetailsTblByDoctorOrderedId(doctorOrderid);
				if(request.getParameter("testId")!=null && !request.getParameter("testId").equals("")){
					test = new MasterTestTbl();
					test.setTestId(Integer.parseInt(request.getParameter("testId").toString()));
				}
				bean.setMasterTestTbl(test);
				boolean flag	=	dao.getCheckAvailabilityStauts(bean);
				if(flag==false){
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
					Date date=new Date();
					Calendar cal = Calendar.getInstance();
					cal.getTime();
					bean.setCreatedDate(date);
					bean.setCreatedTime(cal.getTime());
					bean.setCreatedBy(genBy);
					empnurseId.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
					bean.setEmpDetailsTblByNurseId(empnurseId);
					String id = util.getCurrentRunningNumber(1040,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && id!="") {
						bean.setAntiCoagulantChartId(id);
						
					}
					boolean saveflag = util.save(bean);	
					if(saveflag){
						util.updateCurrentRunningNumber(1040,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						EmpDetailsTbl emp = new EmpDetailsTbl();
						emp.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//this is nurse id
						nurseActbean.setEmpDetailsTbl(emp);
						if(request.getParameter("processName")!=null){
							nurseActbean.setNurseAtivityName(request.getParameter("processName"));
							
						}
						nurseActbean.setProcessId(id);
						util.save(nurseActbean);
						
						request.setAttribute("status", "AntiCoagulant Chart created successfully with id: "+id);
					}else{
						request.setAttribute("status", "Failed To Create AntiCoagulant Chart");
						request.setAttribute("FormBean",bean);
					}
				} else {
					request.setAttribute("status","AntiCoagulant Chart Already Exist");	
					request.setAttribute("FormBean",bean);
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<AntiCoagulantChartTbl> list	=	new ArrayList<AntiCoagulantChartTbl>();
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
		EntityWithPageCount ep	=	dao.searchAC(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(AntiCoagulantChartTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getAntiCoagulantChartId()!=null){
					row.add(new JsonPrimitive(l.getAntiCoagulantChartId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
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
				if(l.getMasterWardTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterWardTbl().getWardName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterBedTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterBedTbl().getBedName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTblByConsultantId()!=null){
					row.add(new JsonPrimitive(l.getEmpDetailsTblByConsultantId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getControl()!=null){
					row.add(new JsonPrimitive(l.getControl()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getInr()!=null){
					row.add(new JsonPrimitive(l.getInr()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDrug()!=null){
					row.add(new JsonPrimitive(l.getDrug()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDoseOrder()!=null){
					row.add(new JsonPrimitive(l.getDoseOrder()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTblByDoctorOrderedId()!=null && l.getEmpDetailsTblByDoctorOrderedId().getFirstName()!=null){
					row.add(new JsonPrimitive(l.getEmpDetailsTblByDoctorOrderedId().getFirstName()));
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
			
			AntiCoagulantChartTbl bean		=	(AntiCoagulantChartTbl)form;
			String antiCoagulantChartId		=	request.getParameter("antiCoagulantChartId");
			ArrayList arrayList 			=	util.tableDetails("AntiCoagulantChartTbl", "antiCoagulantChartId",antiCoagulantChartId );
			if(arrayList!=null && arrayList.size()>0){
				Iterator it						=	arrayList.iterator();
				while(it.hasNext()) {
					bean					    =	(AntiCoagulantChartTbl)it.next();
				}
				request.setAttribute("FormBean",bean);
				request.setAttribute("buttonText",new String("update"));
				arrayList.clear();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception	{		
		
		
		try {  
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AntiCoagulantChartTbl bean=(AntiCoagulantChartTbl)form;		
				PatientDetailsTbl pat		=	null;
				EpisodeDetailsTbl episode   =   null;
				MasterDepartmentTbl dept 	= 	null;
				MasterWardTbl ward 			= 	null;
				MasterBedTbl bed 			= 	null;
				EmpDetailsTbl empnurseId	=	new EmpDetailsTbl();
				EmpDetailsTbl consultingid  = 	null;
				EmpDetailsTbl doctorOrderid = 	null;
				MasterTestTbl test			=  null;
				
				SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");	
				DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
				String id="";
				if(request.getParameter("antiCoagulantChartId")!=null && !request.getParameter("antiCoagulantChartId").equals("")){
					id=request.getParameter("antiCoagulantChartId");
				}
				bean.setAntiCoagulantChartId(id);
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(request.getParameter("episodeID"));
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("consultantID")!=null && !request.getParameter("consultantID").equals("")){
					consultingid = new EmpDetailsTbl();
					consultingid.setEmployeeId(Long.parseLong(request.getParameter("consultantID")));
				}
				bean.setEmpDetailsTblByConsultantId(consultingid);
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					dept = new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId").toString()));
				}
				bean.setMasterDepartmentTbl(dept);
				if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
					ward = new  MasterWardTbl();
					ward.setWardId(Integer.parseInt(request.getParameter("wardID").toString()));
				}
				bean.setMasterWardTbl(ward);
				if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
					bed = new MasterBedTbl();
					bed.setBedId(Integer.parseInt(request.getParameter("bedID").toString()));
				}
				bean.setMasterBedTbl(bed);
				if(request.getParameter("doctorOrdered")!=null && !request.getParameter("doctorOrdered").equals("")){
					doctorOrderid = new EmpDetailsTbl();
					doctorOrderid.setEmployeeId(Long.parseLong(request.getParameter("doctorOrdered")));
				}
				bean.setEmpDetailsTblByDoctorOrderedId(doctorOrderid);
				if(request.getParameter("createdDate1")!=null && !request.getParameter("createdDate1").equals("")){
					bean.setCreatedDate(sdf.parse(request.getParameter("createdDate1")));
				}
				if(request.getParameter("createdTime1")!=null && !request.getParameter("createdTime1").equals("")){
					bean.setCreatedTime(timeFormatter.parse(request.getParameter("createdTime1")));
				}
				if(request.getParameter("testId")!=null && !request.getParameter("testId").equals("")){
					test = new MasterTestTbl();
					test.setTestId(Integer.parseInt(request.getParameter("testId").toString()));
				}
				bean.setMasterTestTbl(test);
				HttpSession session1			=	request.getSession(false);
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
				bean.setCreatedBy(genBy);
				empnurseId.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
			    bean.setEmpDetailsTblByNurseId(empnurseId);
				boolean flag=dao.getCheckAvailabilityStauts(bean);
				if(flag==false){
					boolean updateflag = util.update(bean);	
					if(updateflag){
						request.setAttribute("status", "AntiCoagulant Chart Updated successfully with id: "+id);
					}else{
						request.setAttribute("status", "Failed To Update AntiCoagulant Chart");
						request.setAttribute("FormBean",bean);
					}
				}else {
					request.setAttribute("status","AntiCoagulant Chart Already Exist");	
					request.setAttribute("FormBean",bean);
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
}		
			
				
		