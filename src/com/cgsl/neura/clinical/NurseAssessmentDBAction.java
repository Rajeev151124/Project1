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

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietPreferenceTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterModeAdmissionTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.NurseAssessmentFormTbl;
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

public class NurseAssessmentDBAction  extends DispatchAction  {
	org.apache.log4j.Logger log							=	Logger.getLogger(NurseAssessmentDBAction.class);	
	NurseAssessmentDAO     dao                          =   new NurseAssessmentDAO();
	Utility util										=	Utility.getInstance();
  public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	  
	  try{
		  boolean flag								=	false;	
		  ArrayList nurseAssessmentList 				=	new ArrayList();
		  PatientDetailsTbl  pdt                      =   new PatientDetailsTbl();
		  NurseAssessmentFormTbl nurseAssessmentBean	=	(NurseAssessmentFormTbl)form;
		  if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equalsIgnoreCase("")){
			  pdt.setPatientId(request.getParameter("patientID"));
			  nurseAssessmentBean.setPatientDetailsTbl(pdt);
			  String episodeType                      =	util.getEpisodeTypeFromPatientID(request.getParameter("patientID"),request.getParameter("episodeId"));
			  
			  if("emg".equals(episodeType)){
				  flag 								=	true;
			  }
		  }
		  if(flag){
			  
			  nurseAssessmentList						=	dao.getNurseAssessemntFetchValues(nurseAssessmentBean);	
			  if(nurseAssessmentList.size()!=0) {
				   
				  request.setAttribute("searchdiabeticlist", nurseAssessmentList);
				  request.setAttribute("searchlist", nurseAssessmentList);						
				  if(nurseAssessmentList.size()>0){
					  
					  request.setAttribute("Banner","NursingDiabeticChart");
					  ArrayList bannerList 			=	util.getBannerDetails(nurseAssessmentBean.getPatientDetailsTbl().getPatientId(),nurseAssessmentBean.getEpisodeDetailsTbl().getEpisodeId());
					  
					  javax.servlet.http.HttpSession sess = request.getSession(true);
					  sess.setAttribute("BannerList",bannerList);
				  }
				  
				  Iterator it							=	nurseAssessmentList.iterator();
				  while(it.hasNext()){
					  
					  NurseAssessmentFormTbl NDiabeticVO = (NurseAssessmentFormTbl)it.next();
					  request.setAttribute("nurseassessform", NDiabeticVO);	
					  request.setAttribute("nursediabeticbean", nurseAssessmentBean);
					  request.setAttribute("DiabeticFetchList", nurseAssessmentList);		
				  }					
			  }else{
				  String s="Record Not Found";					
				  request.setAttribute("NurseAssessmentStatus",s);
			  }		
		  }else{
			  //emergency patient else block.	
			  flag								 =	dao.getNurseAdmissionDoneOrNot(nurseAssessmentBean);
			  
			  if(flag==false){
				  nurseAssessmentList				 =	dao.getNurseAssessemntFetchValues(nurseAssessmentBean);	
				  
				  
				  if(nurseAssessmentList.size()!=0){
					   
					  request.setAttribute("searchdiabeticlist", nurseAssessmentList);
					  request.setAttribute("searchlist", nurseAssessmentList);						
					  if(nurseAssessmentList.size()>0){
						  
						  request.setAttribute("Banner","NursingDiabeticChart");
						  Utility util 			=	Utility.getInstance();
						  ArrayList bannerList 	=	util.getBannerDetails(nurseAssessmentBean.getPatientDetailsTbl().getPatientId(),nurseAssessmentBean.getEpisodeDetailsTbl().getEpisodeId());
						  
						  javax.servlet.http.HttpSession sess = request.getSession(true);
						  sess.setAttribute("BannerList",bannerList);
					  }
					  
					  Iterator it					=	nurseAssessmentList.iterator();
					  while(it.hasNext()){
						  
						  NurseAssessmentFormTbl NDiabeticVO=(NurseAssessmentFormTbl)it.next();
						  request.setAttribute("nurseassessform", NDiabeticVO);	
						  request.setAttribute("nursediabeticbean", nurseAssessmentBean);
						  request.setAttribute("DiabeticFetchList", nurseAssessmentList);		
					  }					
				  }	else{
					  String s					=	"Record Not Found, Bed Book Date Closed!";					
					  request.setAttribute("NurseAssessmentStatus",s);
				  }
			  }//nurse admission check list completed or not block.
			  else{
				  String s="Nurse Admission Check List Not Performed";					
				  request.setAttribute("NurseAssessmentStatus",s);	
			  }
		  }//end emergency patient condition
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
		  e.printStackTrace();
	  }
	  return mapping.findForward("success");
  }
  
  
 public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	  
  	try{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {	
	  		NurseAssessmentFormTbl bean				=	(NurseAssessmentFormTbl)form;
	  		NurseActivityTbl    nbean               =   new NurseActivityTbl();
	  		HttpSession session1					=	request.getSession(false);
	  		Date date								=	new Date();
	  		Calendar cal 							=	Calendar.getInstance();
	  		
	  		UserProfilesTbl user					=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
	  		PatientDetailsTbl    pdt                =   new PatientDetailsTbl();
	  		if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equalsIgnoreCase("")){
	  	    	pdt.setPatientId(request.getParameter("patientID"));
	  	    	bean.setPatientDetailsTbl(pdt);
	  	    	
	  	    }
	  	    if(request.getParameter("rednessSkin1")!=null && !request.getParameter("rednessSkin1").equalsIgnoreCase("")){
	  	    	bean.setRednessSkin(request.getParameter("rednessSkin1"));
	  	    	
		    }
	  	    bean.setEmpDetailsTblByNurseId(user.getEmpDetailsTbl());
	  	    nbean.setNurseAtivityName(bean.getProcessName());
	  	    nbean.setProcessId(bean.getNurseAssessmentId());
	  	    nbean.setEmpDetailsTbl(user.getEmpDetailsTbl());
	  	    String message							=	"";		
	  	    boolean isAvailability	 				=	dao.getRecordAvailabilityOrNot(bean);     
	  	    int year 								=	Calendar.getInstance().get(Calendar.YEAR);
	  	    if(isAvailability==true){
	  	    	
	  		 	MasterWardTbl  mwt                  = new MasterWardTbl();
	  		 	MasterDepartmentTbl mdt             = new MasterDepartmentTbl();
	  		 	MasterBedTbl       mbt              = new MasterBedTbl();
	  		 	EmpDetailsTbl       edt             = new EmpDetailsTbl();
	  		 	EpisodeDetailsTbl  epdt             = new EpisodeDetailsTbl();  
	  		 	MasterModeAdmissionTbl mma          = new MasterModeAdmissionTbl();
	  		 	MasterLanguageTbl mlt               = new MasterLanguageTbl();
	  		 	MasterDietPreferenceTbl  mdp        = new MasterDietPreferenceTbl();
	  		 	if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equalsIgnoreCase("")){
	  		 		mwt.setWardId(Integer.parseInt(request.getParameter("wardID")));
	  		 		
	  		 		bean.setMasterWardTbl(mwt);
	  		 	}
	  		 	if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equalsIgnoreCase("")){
	  		 		mdt.setDeptId(Integer.parseInt(request.getParameter("deptID")));
	  		 		
	  		 		bean.setMasterDepartmentTbl(mdt);
	  		 	}
	  		 	if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equalsIgnoreCase("")){
	  		 		mbt.setBedId(Integer.parseInt(request.getParameter("bedID")));
	  		 		
	  		 		bean.setMasterBedTbl(mbt);
	  		 	}
	  		 	if(request.getParameter("consultantID")!=null && !request.getParameter("consultantID").equalsIgnoreCase("") ){
	  		 		edt.setEmployeeId(Long.parseLong( request.getParameter("consultantID")));
	  		 		
	  		 		bean.setEmpDetailsTblByConsultantId(edt);
	  		 	}else{
	  		 		edt.setEmployeeId((Long.parseLong("0")));
	  		 		bean.setEmpDetailsTblByConsultantId(edt);
	  		 	}
	  		 	if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equalsIgnoreCase("")){
	  		 		epdt.setEpisodeId(request.getParameter("episodeID"));	
	  		 		
	  		 		bean.setEpisodeDetailsTbl(epdt);
	  		 	}
	  		 	if(request.getParameter("modeID")!=null && !request.getParameter("modeID").equalsIgnoreCase("")){
	  		 		mma.setModeId(Integer.parseInt(request.getParameter("modeID")));
	  		 		
	  		 		bean.setMasterModeAdmissionTbl(mma);    
	  		 	}
	  		 	if(request.getParameter("languageID")!=null && !request.getParameter("languageID").equalsIgnoreCase("")){
	  		 		mlt.setLanguageId(Integer.parseInt(request.getParameter("languageID")));
	  		 		
	  		 		bean.setMasterLanguageTbl(mlt);         
	  		 	}
	  		 	if(request.getParameter("languageID")!=null && !request.getParameter("languageID").equalsIgnoreCase("")){
	  		 		mlt.setLanguageId(Integer.parseInt(request.getParameter("languageID")));
	  		 		
	  		 		bean.setMasterLanguageTbl(mlt);     
	  		 	}
	  		 	if(request.getParameter("dietTypeID")!=null && !request.getParameter("dietTypeID").equalsIgnoreCase("")){
	  		 		mdp.setDietPreferenceId(Integer.parseInt(request.getParameter("dietTypeID")));
	  		 		
	  		 		bean.setMasterDietPreferenceTbl(mdp);
	  		 	}
	  		 	if(request.getParameter("religionNeed").equalsIgnoreCase("yes") ){  
	  		 		bean. setIsReligionNeed(true);        
	  		 	}else{
	  		 		bean. setIsReligionNeed(false);    
	  		 	}
	  		 	if(request.getParameter("internationalPatient").equalsIgnoreCase("yes") ){  
	  		 		bean.setIsInternationalPatient(true);         
	  		 	}else{
	  		 		bean.setIsInternationalPatient(false);   
	  		 	}
	  		 	if(request.getParameter("age1").equalsIgnoreCase("yes") ){ 
	  		 		bean.setAge(true);   
	  		 	}else{
	  		 		bean.setAge(false); 
	  		 	}
	  		 	if(request.getParameter("speechHearBarrier").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsSpeechHearBarrier(true);    
	  		 	}else{
	  		 		bean.setIsSpeechHearBarrier(false); 
	  		 	}
	  		 	if(request.getParameter("familySupport").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsFamilySupport(true);    
	  		 	}else{
	  		 		bean.setIsFamilySupport(false); 
	  		 	}
	  		 	if(request.getParameter("bowelNeed").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsBowelNeed(true);  
	  		 	}else{
	  		 		bean.setIsBowelNeed(false);  
	  		 	}
	  		 	if(request.getParameter("bladderNeed").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsBladderNeed(true) ;   
	  		 	}else{
	  		 		bean.setIsBladderNeed(false);  
	  		 	}
	  		 	if(request.getParameter("highRiskDrug").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsHighRiskDrug(true);     
	  		 	}else{
	  		 		bean.setIsHighRiskDrug(false);  
	  		 	}
	  		 	if(request.getParameter("drug").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsDrug(true);     
	  		 	}else{
	  		 		bean.setIsDrug(false);  
	  		 	}
	  		 	if(request.getParameter("bloodTransfussion").equalsIgnoreCase("yes") ){ 
	  		 		bean. setIsBloodTransfusion(true);      
	  		 	}else{
	  		 		bean. setIsBloodTransfusion(false);  
	  		 	}
	  		 	if(request.getParameter("ventilatorBipap").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsVentilatorBipap(true);         
	  		 	}else{
	  		 		bean.setIsVentilatorBipap(false); 
	  		 	}
	  		 	if(request.getParameter("syriangeInfusionPump").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsSyriangeInfusionPump(true);          
	  		 	}else{
	  		 		bean.setIsSyriangeInfusionPump(false); 
	  		 	}
	  		 	if(request.getParameter("tracheotomy").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsTracheotomy(true);       
	  		 	}else{
	  		 		bean.setIsTracheotomy(false); 
	  		 	}
	  		 	if(request.getParameter("nasalFaceMask").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsNasalFaceMask(true);          
	  		 	}else{
	  		 		bean.setIsNasalFaceMask(false); 
	  		 	}
	  		 	if(request.getParameter("diabetic").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsDiabetic(true) ; 
	  		 	}else{
	  		 		bean.setIsDiabetic(false); 
	  		 	}
	  		 	if(request.getParameter("hypertension").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsHypertension(true);  
	  		 	}else{
	  		 		bean.setIsHypertension(false);   
	  		 	}
	  		 	if(request.getParameter("cradiac").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsCradiac(true); 
	  		 	}else{
	  		 		bean.setIsCradiac(false);  
	  		 	}
	  		 	if(request.getParameter("highRiskNerology").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsHighRiskNerology(true); 
	  		 	}else{
	  		 		bean.setIsHighRiskNerology(false); 
	  		 	}
	  		 	if(request.getParameter("highRiskSurgery").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsHighRiskSurgery(true);    
	  		 	}else{
	  		 		bean.setIsHighRiskSurgery(false);  
	  		 	}
	  		 	if(request.getParameter("historyFall").equalsIgnoreCase("yes") ){ 
	  		 		bean. setIsHistoryFall(true);     
	  		 	}else{
	  		 		bean. setIsHistoryFall(false);  
	  		 	}
	  		 	if(request.getParameter("gaintDependent").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsGaintDependent(true);         
	  		 	}else{
	  		 		bean.setIsGaintDependent(false);  
	  		 	}
	  		 	if(request.getParameter("mentalStatusDisoriented").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsMentalStatusDisoriented(true);          
	  		 	}else{
	  		 		bean.setIsMentalStatusDisoriented(false); 
	  		 	}
	  		 	if(request.getParameter("totalScore1")!=null && !request.getParameter("totalScore1").equalsIgnoreCase("") ){ 
	  		 		bean.setTotalScore(Integer.parseInt(request.getParameter("totalScore1"))) ;          
	  		 	}
	  		 	if(request.getParameter("bedScore").equalsIgnoreCase("yes") ){ 
	  		 		bean.setIsBedScore(true);   //setIsMentalStatusDisoriented(true);          
	  		 	}else{
	  		 		bean.setIsBedScore(false);  
	  		 	}
	  		 	bean.setCreatedBy(genBy);
	  		 	bean.setCreatedDate(date);
	  		 	bean.setCreatedTime(cal.getTime());
	  		 	
	  		 	
	  		 	String id 					=	util.getCurrentRunningNumber(1036,year,user.getMasterServiceEntityTbl().getServiceEntityId());  
	  		 	if(id!=null && !id.equalsIgnoreCase("")){
	  		 		bean.setNurseAssessmentId(id);
	  		 	}
	  		 	boolean saveflag			=	util.save(bean); 
	  		 	if(saveflag){
	  		 		util.updateCurrentRunningNumber(1036,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
	  		 	}
	  		 	boolean isSave 				= dao.insertNurseActivityDetails(nbean);
	  		 	if(isSave == true)
	  		 	{
	  		 		message="Nurse Assessment Form Saved Successfully "+bean.getNurseAssessmentId();
	  		 		request.setAttribute("NurseAssessmentStatus",message);			
	  		 	}else{
	  		 		message="Nurse Assessment Form Not Saved "+bean.getNurseAssessmentId();
	  		 		request.setAttribute("NurseAssessmentStatus",message);
	  		 	}
	  		 	
	  		 	
	  		 	
	  		 	
	  	    }else{
	  	    	message="Nurse Assessment Already Performed To This Patient"+bean.getPatientDetailsTbl().getPatientId();     //getPatientID();
	  	    	request.setAttribute("NurseAssessmentStatus",message);
	  	    }
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		} 
  	}catch (Exception e) {
  		util.printStackTraceMessage(e);
		log.error(e);
  		e.printStackTrace();
  	}	
  	return mapping.findForward("success");
 }
  	   
 public ActionForward searchAssessment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<NurseAssessmentFormTbl> list	=	new ArrayList<NurseAssessmentFormTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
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
		EntityWithPageCount ep	=	dao.searchNA(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
			for(NurseAssessmentFormTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getNurseAssessmentId()));
				if(l.getPatientDetailsTbl().getPatientId()!=null){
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
				if(l.getEpisodeDetailsTbl().getEpisodeId()!=null){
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
				if(l.getCreatedDate() !=null){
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
 	
 public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
 	 	
 	 	try	{
 	 					
 	 		NurseAssessmentFormTbl nurseAssessmentBean =	(NurseAssessmentFormTbl)form;
 	 		if(request.getParameter("NurseAssessmentID")!=null && !request.getParameter("NurseAssessmentID").equalsIgnoreCase("")){
 	 			nurseAssessmentBean 					 = dao.getDisplayNurseAssessmentDetails(request.getParameter("NurseAssessmentID"));  
 	 		}
 	 		request.setAttribute("buttonText",new String("update"));
 	 		request.setAttribute("nurseassessform",nurseAssessmentBean);
 	 	} catch(Exception e){
 	 		util.printStackTraceMessage(e);
			log.error(e);
 	 		e.printStackTrace();
 	 	}
 	 	return mapping.findForward("display");
 }
 		
 public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 
	 boolean saveflag                            = false;
	 try{
		 TokenProcessor tp		=	TokenProcessor.getInstance();
		 if(tp.isTokenValid(request,true)) { 
			NurseAssessmentFormTbl bean				=	(NurseAssessmentFormTbl)form;
 	  		SimpleDateFormat sdf1					=	new SimpleDateFormat("dd/MM/yyyy");
 	  		DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
 	  		HttpSession userSession					=	request.getSession(false);
 	  		HttpSession session1					=	request.getSession(false);
 	  		UserProfilesTbl user					=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
 			if(userSession.getAttribute("LoginUser") != null) {
 			}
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
 	  		PatientDetailsTbl    pdt                =   new PatientDetailsTbl();
 	  		// value from hidden values
 	  		if(request.getParameter("createdDate1")!=null && !request.getParameter("createdDate1").equalsIgnoreCase("")){
 	  			bean.setCreatedDate(sdf1.parse(request.getParameter("createdDate1")));
 	  	    }
 	  		if(request.getParameter("createdBy1")!=null && !request.getParameter("createdBy1").equalsIgnoreCase("")){
 	  			bean.setCreatedBy(request.getParameter("createdBy1"));
 	  	    }
 	  		if(request.getParameter("createdTime1")!=null && !request.getParameter("createdTime1").equalsIgnoreCase("")){
 	  			bean.setCreatedTime(timeFormatter.parse(request.getParameter("createdTime1")));
 	  	    }
 	  	    if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equalsIgnoreCase("")){
 	  	    	pdt.setPatientId(request.getParameter("patientID"));
 	  	    	bean.setPatientDetailsTbl(pdt);
 	  	    	
 	  	    }
 	  	    if(request.getParameter("rednessSkin1")!=null && !request.getParameter("rednessSkin1").equalsIgnoreCase("")){
 	  	    	bean.setRednessSkin(request.getParameter("rednessSkin1"));
 	  	    	
 		    }
 	  	    bean.setEmpDetailsTblByNurseId(user.getEmpDetailsTbl());
 	  	    MasterWardTbl  mwt                  = new MasterWardTbl();
 	  		 	MasterDepartmentTbl mdt             = new MasterDepartmentTbl();
 	  		 	MasterBedTbl       mbt              = new MasterBedTbl();
 	  		 	EmpDetailsTbl       edt             = new EmpDetailsTbl();
 	  		 	EpisodeDetailsTbl  epdt             = new EpisodeDetailsTbl();  
 	  		 	MasterModeAdmissionTbl mma          = new MasterModeAdmissionTbl();
 	  		 	MasterLanguageTbl mlt               = new MasterLanguageTbl();
 	  		 	MasterDietPreferenceTbl  mdp        = new MasterDietPreferenceTbl();
 	  		 	if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equalsIgnoreCase("")){
 	  		 		mwt.setWardId(Integer.parseInt(request.getParameter("wardID")));
 	  		 		
 	  		 		bean.setMasterWardTbl(mwt);
 	  		 	}
 	  		 	if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equalsIgnoreCase("")){
 	  		 		mdt.setDeptId(Integer.parseInt(request.getParameter("deptID")));
 	  		 		
 	  		 		bean.setMasterDepartmentTbl(mdt);
 	  		 	}
 	  		 	if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equalsIgnoreCase("")){
 	  		 		mbt.setBedId(Integer.parseInt(request.getParameter("bedID")));
 	  		 		
 	  		 		bean.setMasterBedTbl(mbt);
 	  		 	}
 	  		 	if(request.getParameter("consultantID")!=null && !request.getParameter("consultantID").equalsIgnoreCase("") ){
 	  		 		edt.setEmployeeId(Long.parseLong( request.getParameter("consultantID")));
 	  		 		
 	  		 		bean.setEmpDetailsTblByConsultantId(edt);
 	  		 	}else{
 	  		 		edt.setEmployeeId((Long.parseLong("0")));
 	  		 		bean.setEmpDetailsTblByConsultantId(edt);
 	  		 	}
 	  		 	if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equalsIgnoreCase("")){
 	  		 		epdt.setEpisodeId(request.getParameter("episodeID"));	
 	  		 		
 	  		 		bean.setEpisodeDetailsTbl(epdt);
 	  		 	}
 	  		 	if(request.getParameter("modeID")!=null && !request.getParameter("modeID").equalsIgnoreCase("")){
 	  		 		mma.setModeId(Integer.parseInt(request.getParameter("modeID")));
 	  		 		
 	  		 		bean.setMasterModeAdmissionTbl(mma);    
 	  		 	}
 	  		 	if(request.getParameter("languageID")!=null && !request.getParameter("languageID").equalsIgnoreCase("")){
 	  		 		mlt.setLanguageId(Integer.parseInt(request.getParameter("languageID")));
 	  		 		
 	  		 		bean.setMasterLanguageTbl(mlt);         
 	  		 	}
 	  		 	if(request.getParameter("languageID")!=null && !request.getParameter("languageID").equalsIgnoreCase("")){
 	  		 		mlt.setLanguageId(Integer.parseInt(request.getParameter("languageID")));
 	  		 		
 	  		 		bean.setMasterLanguageTbl(mlt);     
 	  		 	}
 	  		 	if(request.getParameter("dietTypeID")!=null && !request.getParameter("dietTypeID").equalsIgnoreCase("")){
 	  		 		mdp.setDietPreferenceId(Integer.parseInt(request.getParameter("dietTypeID")));
 	  		 		
 	  		 		bean.setMasterDietPreferenceTbl(mdp);
 	  		 	}
 	  		 	if(request.getParameter("religionNeed").equalsIgnoreCase("yes") ){  
 	  		 		bean. setIsReligionNeed(true);        
 	  		 	}else{
 	  		 		bean. setIsReligionNeed(false);    
 	  		 	}
 	  		 	if(request.getParameter("internationalPatient").equalsIgnoreCase("yes") ){  
 	  		 		bean.setIsInternationalPatient(true);         
 	  		 	}else{
 	  		 		bean.setIsInternationalPatient(false);   
 	  		 	}
 	  		 	if(request.getParameter("age1").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setAge(true);   
 	  		 	}else{
 	  		 		bean.setAge(false); 
 	  		 	}
 	  		 	if(request.getParameter("speechHearBarrier").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsSpeechHearBarrier(true);    
 	  		 	}else{
 	  		 		bean.setIsSpeechHearBarrier(false); 
 	  		 	}
 	  		 	if(request.getParameter("familySupport").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsFamilySupport(true);    
 	  		 	}else{
 	  		 		bean.setIsFamilySupport(false); 
 	  		 	}
 	  		 	if(request.getParameter("bowelNeed").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsBowelNeed(true);  
 	  		 	}else{
 	  		 		bean.setIsBowelNeed(false);  
 	  		 	}
 	  		 	if(request.getParameter("bladderNeed").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsBladderNeed(true) ;   
 	  		 	}else{
 	  		 		bean.setIsBladderNeed(false);  
 	  		 	}
 	  		 	if(request.getParameter("highRiskDrug").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsHighRiskDrug(true);     
 	  		 	}else{
 	  		 		bean.setIsHighRiskDrug(false);  
 	  		 	}
 	  		 	if(request.getParameter("drug").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsDrug(true);     
 	  		 	}else{
 	  		 		bean.setIsDrug(false);  
 	  		 	}
 	  		 	if(request.getParameter("bloodTransfussion").equalsIgnoreCase("yes") ){ 
 	  		 		bean. setIsBloodTransfusion(true);      
 	  		 	}else{
 	  		 		bean. setIsBloodTransfusion(false);  
 	  		 	}
 	  		 	if(request.getParameter("ventilatorBipap").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsVentilatorBipap(true);         
 	  		 	}else{
 	  		 		bean.setIsVentilatorBipap(false); 
 	  		 	}
 	  		 	if(request.getParameter("syriangeInfusionPump").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsSyriangeInfusionPump(true);          
 	  		 	}else{
 	  		 		bean.setIsSyriangeInfusionPump(false); 
 	  		 	}
 	  		 	if(request.getParameter("tracheotomy").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsTracheotomy(true);       
 	  		 	}else{
 	  		 		bean.setIsTracheotomy(false); 
 	  		 	}
 	  		 	if(request.getParameter("nasalFaceMask").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsNasalFaceMask(true);          
 	  		 	}else{
 	  		 		bean.setIsNasalFaceMask(false); 
 	  		 	}
 	  		 	if(request.getParameter("diabetic").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsDiabetic(true) ; 
 	  		 	}else{
 	  		 		bean.setIsDiabetic(false); 
 	  		 	}
 	  		 	if(request.getParameter("hypertension").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsHypertension(true);  
 	  		 	}else{
 	  		 		bean.setIsHypertension(false);   
 	  		 	}
 	  		 	if(request.getParameter("cradiac").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsCradiac(true); 
 	  		 	}else{
 	  		 		bean.setIsCradiac(false);  
 	  		 	}
 	  		 	if(request.getParameter("highRiskNerology").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsHighRiskNerology(true); 
 	  		 	}else{
 	  		 		bean.setIsHighRiskNerology(false); 
 	  		 	}
 	  		 	if(request.getParameter("highRiskSurgery").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsHighRiskSurgery(true);    
 	  		 	}else{
 	  		 		bean.setIsHighRiskSurgery(false);  
 	  		 	}
 	  		 	if(request.getParameter("historyFall").equalsIgnoreCase("yes") ){ 
 	  		 		bean. setIsHistoryFall(true);     
 	  		 	}else{
 	  		 		bean. setIsHistoryFall(false);  
 	  		 	}
 	  		 	if(request.getParameter("gaintDependent").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsGaintDependent(true);         
 	  		 	}else{
 	  		 		bean.setIsGaintDependent(false);  
 	  		 	}
 	  		 	if(request.getParameter("mentalStatusDisoriented").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsMentalStatusDisoriented(true);          
 	  		 	}else{
 	  		 		bean.setIsMentalStatusDisoriented(false); 
 	  		 	}
 	  		 	if(request.getParameter("totalScore1")!=null && !request.getParameter("totalScore1").equalsIgnoreCase("") ){ 
 	  		 		bean.setTotalScore(Integer.parseInt(request.getParameter("totalScore1"))) ;          
 	  		 	}
 	  		 	if(request.getParameter("bedScore").equalsIgnoreCase("yes") ){ 
 	  		 		bean.setIsBedScore(true);        
 	  		 	}else{
 	  		 		bean.setIsBedScore(false);  
 	  		 	}
 	  		 if(request.getParameter("nurseAssessmentID")!=null && !request.getParameter("nurseAssessmentID").equalsIgnoreCase("")){
  	  	    	bean.setNurseAssessmentId(request.getParameter("nurseAssessmentID"));
  	  	    	
  	  	    	saveflag= util.update(bean);
 	  		 }
 	  		 String s	=	"";	
 	  		 if(saveflag){
 	  			 s	=	"Nurse Assessment updated successfully " +bean.getNurseAssessmentId();
 	  			 request.setAttribute("NurseAssessmentStatus",s);
 	  		 }else{
 	  			 s	=	"Record already exist";
 	  			 request.setAttribute("NurseAssessmentStatus",s);
 	  		 }
		 }else{
			 request.setAttribute("status","resubmit");
			 return mapping.findForward("reSubmit");
		 }	 
	 }catch (Exception e) {
		 util.printStackTraceMessage(e);
		  log.error(e);
		 e.printStackTrace();
	 }	
	 return mapping.findForward("success");
 }
}
 		
 	
