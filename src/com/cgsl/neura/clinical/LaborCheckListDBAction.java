package com.cgsl.neura.clinical;



import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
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

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.LaborCheckListTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unlikely-arg-type","rawtypes"})

public class LaborCheckListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(LaborCheckListDBAction.class);
	Utility util				=	 Utility.getInstance();
	LaborCheckListDAO laborDao 	=	 new LaborCheckListDAO();
	DateFormat sdfTime 			= 	 new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf 		=	 new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	 new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
	
	public ActionForward fetch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		LaborCheckListTbl bean =(LaborCheckListTbl)form;
		String patId = "";
		String epiId="";
		try{
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") ){
				patId	=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("") ){
				epiId	=	request.getParameter("episodeId");
			}
			bean 	=	laborDao.getPatientDetails(patId,epiId);
			if(bean != null){ 
				request.setAttribute("checklist", bean);
			}else{
				request.setAttribute("status", "No Results Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			
			LaborCheckListTbl bean	  =	 (LaborCheckListTbl)form;
			PatientDetailsTbl pat	  =   new PatientDetailsTbl();
			EpisodeDetailsTbl episode =   new EpisodeDetailsTbl();
			EmpDetailsTbl nurseid 	  =   new EmpDetailsTbl();
			EmpDetailsTbl consultant  =   new EmpDetailsTbl();
			/*MasterWardTbl ward 		  =   new MasterWardTbl();*/
			MasterNursingStationTbl ward 		  =   new MasterNursingStationTbl();
			MasterBedTbl bed 		  =   new MasterBedTbl();
			BookBedTbl bb		  =	  null;
			MasterDepartmentTbl department = new MasterDepartmentTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
			}
			EpisodeDetailsTbl epdtl=null;
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(episode);
				bb=(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", request.getParameter("episodeId"),"cancelFlag","0");
				epdtl= (EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), "", "");
			}
			
			if(request.getParameter("staffId")!=null && !request.getParameter("staffId").equals("")){
				nurseid.setEmployeeId(Long.parseLong(request.getParameter("staffId")));
				bean.setEmpDetailsTblByNurseId(nurseid);
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				department.setDeptId(Integer.parseInt(request.getParameter("deptId")));
				bean.setMasterDepartmentTbl(department);
			}
			/*if(request.getParameter("wardId")!=null && !request.getParameter("wardId").equals("")){
				ward.setWardId(Integer.parseInt(request.getParameter("wardId")));
				bean.setMasterWardTbl(ward);
			}else{
				ward.setWardId(bb.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationId());
				bean.setMasterWardTbl(ward);
			}*/
			if(request.getParameter("wardId")!=null && !request.getParameter("wardId").equals("")){
				ward.setNursingStationId(Integer.parseInt(request.getParameter("wardId")));
				bean.setMasterNursingStationTbl(ward);
			}else{
				ward.setNursingStationId(bb.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationId());
				bean.setMasterNursingStationTbl(ward);
			}
			
			if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
				bed.setBedId(Integer.parseInt(request.getParameter("bedId")));
				bean.setMasterBedTbl(bed);
			}else{
				bed.setBedId(bb.getMasterBedTbl().getBedId());
				bean.setMasterBedTbl(bed);
			}
			if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
				consultant.setEmployeeId( Long.parseLong(request.getParameter("doctorId")));
				bean.setEmpDetailsTblByConsultantId(consultant);
			}else{
				if(epdtl!=null) {
					consultant.setEmployeeId(epdtl.getEmpDetailsTbl().getEmployeeId());
				}else if(bb!=null) {
					consultant.setEmployeeId(bb.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId());
				}else {
					bean.setEmpDetailsTblByConsultantId(consultant);
				}
			}
			if(request.getParameter("isIdBandOn")!=null && request.getParameter("isIdBandOn").equalsIgnoreCase("yes") ){
				bean.setIsIdBandOn(true);
			}else{
				bean.setIsIdBandOn(false);
			}
			if(request.getParameter("isAllergyBandOn")!=null&&request.getParameter("isAllergyBandOn").equalsIgnoreCase("yes") ){
				bean.setIsAllergyBandOn(true);
			}else{
				bean.setIsAllergyBandOn(false);
			}
			if(request.getParameter("isNillPerOral")!=null && request.getParameter("isNillPerOral").equalsIgnoreCase("yes") ){
				bean.setIsNillPerOral(true);
			}else{
				bean.setIsNillPerOral(false);
			}
			if(request.getParameter("isBowelWashGiven")!=null && request.getParameter("isBowelWashGiven").equalsIgnoreCase("yes") ){
				bean.setIsBowelWashGiven(true);
			}else{
				bean.setIsBowelWashGiven(false);
			}
			if(request.getParameter("isPartPreparationDone")!=null && request.getParameter("isPartPreparationDone").equalsIgnoreCase("yes") ){
				bean.setIsPartPreparationDone(true);
			}else{
				bean.setIsPartPreparationDone(false);
			}
			if(request.getParameter("isTrueLaborPainsOccured")!=null && request.getParameter("isTrueLaborPainsOccured").equalsIgnoreCase("yes") ){
				bean.setIsTrueLaborPainsOccured(true);
			}else{
				bean.setIsTrueLaborPainsOccured(false);
			}
			if( request.getParameter("isImmunizationDone")!=null && request.getParameter("isImmunizationDone").equalsIgnoreCase("yes") ){
				bean.setIsImmunizationDone(true);
			}else{
				bean.setIsImmunizationDone(false);
			}
			if(request.getParameter("isValuableRemoved")!=null && request.getParameter("isValuableRemoved").equalsIgnoreCase("yes") ){
				bean.setIsValuableRemoved(true);
			}else{
				bean.setIsValuableRemoved(false);
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				bean.setRemarks(request.getParameter("remarks").replace("\"", ""));
			}
			HttpSession session1		=	request.getSession(false);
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
			bean.setGeneratedDate(date);
			bean.setGeneratedTime(cal.getTime());
			bean.setGeneratedBy(genBy);
			boolean flag=laborDao.laborCheckListAvailability(bean);
			if(flag){
				request.setAttribute("status","For this patient labour check list already saved");
			}else{
				String id = util.getCurrentRunningNumber(1039,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && id!="") {
					bean.setLaborCheckListId(id);
				}
				boolean saveflag = util.save(bean);
				if(saveflag){
					util.updateCurrentRunningNumber(1039,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);				
					request.setAttribute("status"," Labour Check List Saved Successfully with ID : "+bean.getLaborCheckListId());				
				}else{
					request.setAttribute("status"," Labour Check List failed to this patient");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<LaborCheckListTbl> list	=	new ArrayList<LaborCheckListTbl>();
		String fromDate1=request.getParameter("fromDate1");
		String toDate1=request.getParameter("toDate1");
		Date fromDate= null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		list								=	laborDao.search(fromDate,toDate);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 						= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 						= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 						= 	list.size();
		List<LaborCheckListTbl>  patient 	= 	new LinkedList<LaborCheckListTbl>();
		for(LaborCheckListTbl l : list){
			if(	l.getPatientDetailsTbl() !=null && l.getPatientDetailsTbl().getPatientId().toLowerCase().contains(param.sSearch.toLowerCase())
					||
					(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getFirstName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getPatientDetailsTbl()!= null && l.getPatientDetailsTbl().getMiddleName()!=null && l.getPatientDetailsTbl().getMiddleName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getLastName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEpisodeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterDepartmentTbl()!=null && l.getMasterDepartmentTbl().getDepartmentDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterNursingStationTbl()!=null && l.getMasterNursingStationTbl().getNursingStationDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getMasterGenderTbl()!=null && l.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterBedTbl()!=null && l.getMasterBedTbl().getBedName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getEmpDetailsTblByConsultantId()!=null && l.getEmpDetailsTblByConsultantId().getFirstName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getEmpDetailsTblByConsultantId()!=null && l.getEmpDetailsTblByConsultantId().getMiddleName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getEmpDetailsTblByConsultantId()!=null && l.getEmpDetailsTblByConsultantId().getLastName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterNursingStationTbl()!=null && l.getMasterNursingStationTbl().getNursingStationDesc()!=null && l.getMasterNursingStationTbl().getNursingStationDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getEpisodeDetailsTbl().getMasterBedTbl()!=null && l.getEpisodeDetailsTbl().getMasterBedTbl().getBedName()!=null && l.getEpisodeDetailsTbl().getMasterBedTbl().getBedName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getGeneratedDate()!=null && util.convertDateFormat(l.getGeneratedDate()).toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getGeneratedTime()!=null && util.convertDateFormat(l.getGeneratedTime()).toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getRemarks()!=null && l.getRemarks().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getStatus().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					l.getLaborCheckListId().toLowerCase().contains(param.sSearch.toLowerCase())) {
				patient.add(l); // add patient that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	patient.size(); // number of patient that match search criterion should be returned
		final int sortColumnIndex 			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(patient, new Comparator<LaborCheckListTbl>() {
			//@Override
			public int compare(LaborCheckListTbl loc1, LaborCheckListTbl loc2) {	
				switch(sortColumnIndex) {
				case 0:
					return loc1.getLaborCheckListId().compareTo(loc2.getLaborCheckListId()) * sortDirection;
				case 1:
					return loc1.getPatientDetailsTbl().getPatientId().compareTo(loc2.getPatientDetailsTbl().getPatientId()) * sortDirection;
				case 2:
					return loc1.getPatientDetailsTbl().getFirstName().compareTo(loc2.getPatientDetailsTbl().getFirstName()) * sortDirection;
				case 4:
					return loc1.getEpisodeDetailsTbl().getEpisodeId().compareTo(loc2.getEpisodeDetailsTbl().getEpisodeId()) * sortDirection;
				case 5:
					return loc1.getMasterDepartmentTbl().getDepartmentDesc().compareTo(loc2.getMasterDepartmentTbl().getDepartmentDesc()) * sortDirection;
				case 6:
					return loc1.getMasterNursingStationTbl().getNursingStationDesc().compareTo(loc2.getMasterNursingStationTbl().getNursingStationDesc()) * sortDirection;
				case 7:
					return loc1.getMasterBedTbl().getBedName().compareTo(loc2.getMasterBedTbl().getBedName()) * sortDirection;
				case 10:
					return loc1.getGeneratedDate().compareTo(loc2.getGeneratedDate()) * sortDirection;
				case 11:
					return loc1.getGeneratedTime().compareTo(loc2.getGeneratedTime()) * sortDirection;
				case 12:
					return  loc1.getEpisodeDetailsTbl().getStatus().compareTo(loc2.getEpisodeDetailsTbl().getStatus())* sortDirection;
				case 9:
					if(loc1.getRemarks()!=null && !loc2.getRemarks().equals("")){
						return loc1.getRemarks().compareTo(loc2.getRemarks()) * sortDirection;
					}else{
						return 0;
					}
				}
				
				return 0;
			}
		});
		if(patient.size() < param.iDisplayStart + param.iDisplayLength) {
			patient 						= 	patient.subList(param.iDisplayStart, patient.size());
		} else {
			patient 						= 	patient.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(LaborCheckListTbl l : patient) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getLaborCheckListId()));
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
				if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getMasterGenderTbl()!=null ){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				BookBedTbl bb=(BookBedTbl) util.getObjectWithTwoConditionsUniqueResult("BookBedTbl", "episodeDetailsTbl.episodeId", l.getEpisodeDetailsTbl().getEpisodeId(),"cancelFlag","0");
				if(l.getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()));
				}else if(bb!=null && bb.getEpisodeDetailsTbl().getMasterDepartmentTblForPrimaryDoctor()!=null){
					row.add(new JsonPrimitive(bb.getEpisodeDetailsTbl().getMasterDepartmentTblForPrimaryDoctor().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(bb!=null && bb.getMasterBedTbl().getNursingCategoryTbl()!=null && !bb.getMasterBedTbl().getNursingCategoryTbl().equals("")
						&& bb.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					row.add(new JsonPrimitive(bb.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(bb!=null && bb.getMasterBedTbl()!=null && !bb.getMasterBedTbl().equals("")){
					row.add(new JsonPrimitive(bb.getMasterBedTbl().getBedName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
			    	if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null  && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("") && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null   && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()));
					}else if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("") ){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()));
					}else if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("") && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null   && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("") ){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()));
					}else if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("") && l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null   && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("") ){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()+" "+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()));
					}else if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()));
					}else if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()));
					}else if(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+l.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else if(bb!=null && bb.getEmpDetailsTbl()!=null){
					if(bb.getEmpDetailsTbl().getFirstName()!=null && !bb.getEmpDetailsTbl().getFirstName().equals("") && bb.getEmpDetailsTbl().getMiddleName()!=null  && !bb.getEmpDetailsTbl().getMiddleName().equals("") && bb.getEmpDetailsTbl().getLastName()!=null   && !bb.getEmpDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getFirstName()+" "+bb.getEmpDetailsTbl().getMiddleName()+" "+bb.getEmpDetailsTbl().getLastName()));
					}else if(bb.getEmpDetailsTbl().getFirstName()!=null && !bb.getEmpDetailsTbl().getFirstName().equals("") && bb.getEmpDetailsTbl().getMiddleName()!=null && !bb.getEmpDetailsTbl().getMiddleName().equals("") ){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getFirstName()+" "+bb.getEmpDetailsTbl().getMiddleName()));
					}else if(bb.getEmpDetailsTbl().getFirstName()!=null && !bb.getEmpDetailsTbl().getFirstName().equals("") && bb.getEmpDetailsTbl().getLastName()!=null   && !bb.getEmpDetailsTbl().getLastName().equals("") ){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getFirstName()+" "+bb.getEmpDetailsTbl().getLastName()));
					}else if(bb.getEmpDetailsTbl().getMiddleName()!=null && !bb.getEmpDetailsTbl().getMiddleName().equals("") && bb.getEmpDetailsTbl().getLastName()!=null   && !bb.getEmpDetailsTbl().getLastName().equals("") ){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getMiddleName()+" "+bb.getEmpDetailsTbl().getLastName()));
					}else if(bb.getEmpDetailsTbl().getFirstName()!=null && !bb.getEmpDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getFirstName()));
					}else if(bb.getEmpDetailsTbl().getMiddleName()!=null && !bb.getEmpDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getMiddleName()));
					}else if(bb.getEmpDetailsTbl().getLastName()!=null && !bb.getEmpDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(bb.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+"."+bb.getEmpDetailsTbl().getLastName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRemarks()!=null){
					row.add(new JsonPrimitive(l.getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					
					String date=util.convertDateFormat(l.getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdfTime.format(l.getGeneratedTime()).toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeDetailsTbl()!=null && !l.getEpisodeDetailsTbl().equals("")){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getStatus()));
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
		
		try {
			LaborCheckListTbl dvo			=	(LaborCheckListTbl)form;
			String laborCheckListId							=	request.getParameter("laborCheckListId");
			ArrayList arrayList =util.tableDetails("LaborCheckListTbl", "laborCheckListId",laborCheckListId );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				dvo					=	(LaborCheckListTbl)it.next();
			}
			if(dvo.getEpisodeDetailsTbl()!=null && dvo.getEpisodeDetailsTbl().getStatus().equalsIgnoreCase("close")){
				request.setAttribute("editNotPossible","editNotPossible");
			}
			request.setAttribute("checklist", dvo);
			request.setAttribute("buttonText",new String("update"));
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		LaborCheckListTbl bean =(LaborCheckListTbl)form;
		try{
			PatientDetailsTbl pat	  =   new PatientDetailsTbl();
			EpisodeDetailsTbl episode =   new EpisodeDetailsTbl();
			EmpDetailsTbl nurseid 	  =   new EmpDetailsTbl();
			EmpDetailsTbl consultant  =   new EmpDetailsTbl();
			/*MasterWardTbl ward 		  =   new MasterWardTbl();*/
			BookBedTbl bb		  =	  null;
			MasterNursingStationTbl ward = new MasterNursingStationTbl();
			MasterBedTbl bed 		  =   new MasterBedTbl();
			MasterDepartmentTbl department = new MasterDepartmentTbl();
			
			if(request.getParameter("laborCheckListId")!=null && !request.getParameter("laborCheckListId").equals("")){
				bean.setLaborCheckListId(request.getParameter("laborCheckListId"));
			}
			if(request.getParameter("generatedDate1")!=null && !request.getParameter("generatedDate1").equals("")){
				bean.setGeneratedDate(sdf.parse(request.getParameter("generatedDate1")));
			}
			if(request.getParameter("generatedTime1")!=null && !request.getParameter("generatedTime1").equals("")){
				bean.setGeneratedTime(timeFormatter.parse(request.getParameter("generatedTime1")));
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
			}
			EpisodeDetailsTbl epdtl=null;
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(episode);
				bb=(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", request.getParameter("episodeId"),"cancelFlag","0");
				epdtl= (EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), "", "");
			}
			if(request.getParameter("staffId")!=null && !request.getParameter("staffId").equals("")){
				nurseid.setEmployeeId(Long.parseLong(request.getParameter("staffId")));
				bean.setEmpDetailsTblByNurseId(nurseid);
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				department.setDeptId(Integer.parseInt(request.getParameter("deptId")));
				bean.setMasterDepartmentTbl(department);
			}
			/*if(request.getParameter("wardId")!=null && !request.getParameter("wardId").equals("")){
				ward.setWardId(Integer.parseInt(request.getParameter("wardId")));
				bean.setMasterWardTbl(ward);
			}*/
			if(request.getParameter("wardId")!=null && !request.getParameter("wardId").equals("")){
				ward.setNursingStationId(Integer.parseInt(request.getParameter("wardId")));
				bean.setMasterNursingStationTbl(ward);
			}else{
				ward.setNursingStationId(bb.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationId());
				bean.setMasterNursingStationTbl(ward);
			}
			if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
				bed.setBedId(Integer.parseInt(request.getParameter("bedId")));
				bean.setMasterBedTbl(bed);
			}
			if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
				consultant.setEmployeeId( Long.parseLong(request.getParameter("doctorId")));
				bean.setEmpDetailsTblByConsultantId(consultant);
			}else{
				if(epdtl!=null) {
					consultant.setEmployeeId(epdtl.getEmpDetailsTbl().getEmployeeId());
				}else if(bb!=null) {
					consultant.setEmployeeId(bb.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId());
				}else {
					bean.setEmpDetailsTblByConsultantId(consultant);
				}
			}
			if(request.getParameter("isIdBandOn")!=null && request.getParameter("isIdBandOn").equalsIgnoreCase("yes") ){
				bean.setIsIdBandOn(true);
			}else{
				bean.setIsIdBandOn(false);
			}
			if(request.getParameter("isAllergyBandOn")!=null&&request.getParameter("isAllergyBandOn").equalsIgnoreCase("yes") ){
				bean.setIsAllergyBandOn(true);
			}else{
				bean.setIsAllergyBandOn(false);
			}
			if(request.getParameter("isNillPerOral")!=null && request.getParameter("isNillPerOral").equalsIgnoreCase("yes") ){
				bean.setIsNillPerOral(true);
			}else{
				bean.setIsNillPerOral(false);
			}
			if(request.getParameter("isBowelWashGiven")!=null && request.getParameter("isBowelWashGiven").equalsIgnoreCase("yes") ){
				bean.setIsBowelWashGiven(true);
			}else{
				bean.setIsBowelWashGiven(false);
			}
			if(request.getParameter("isPartPreparationDone")!=null && request.getParameter("isPartPreparationDone").equalsIgnoreCase("yes") ){
				bean.setIsPartPreparationDone(true);
			}else{
				bean.setIsPartPreparationDone(false);
			}
			if(request.getParameter("isTrueLaborPainsOccured")!=null && request.getParameter("isTrueLaborPainsOccured").equalsIgnoreCase("yes") ){
				bean.setIsTrueLaborPainsOccured(true);
			}else{
				bean.setIsTrueLaborPainsOccured(false);
			}
			if( request.getParameter("isImmunizationDone")!=null && request.getParameter("isImmunizationDone").equalsIgnoreCase("yes") ){
				bean.setIsImmunizationDone(true);
			}else{
				bean.setIsImmunizationDone(false);
			}
			if(request.getParameter("isValuableRemoved")!=null && request.getParameter("isValuableRemoved").equalsIgnoreCase("yes") ){
				bean.setIsValuableRemoved(true);
			}else{
				bean.setIsValuableRemoved(false);
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				bean.setRemarks(request.getParameter("remarks"));
			}
			HttpSession session1		=	request.getSession(false);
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
			bean.setGeneratedBy(genBy);
			boolean updateflag = util.update(bean);
			if(updateflag){
				request.setAttribute("status"," Labour Check List Updated Successfully with ID : "+bean.getLaborCheckListId());				
			}else{
				request.setAttribute("status"," Labour Check List failed to Update");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
}
