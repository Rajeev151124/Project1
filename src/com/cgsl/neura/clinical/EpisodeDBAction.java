package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.BirthRegistrationTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeDocumentsUploadTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.ErCheckoutTbl;
import com.cgsl.neura.bean.FileAvailableLocationTbl;
import com.cgsl.neura.bean.FileTrackingTbl;
import com.cgsl.neura.bean.LaborCheckListTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterCampLocationTbl;
import com.cgsl.neura.bean.MasterCheckoutTypeTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDistrictTbl;
import com.cgsl.neura.bean.MasterEpisodePatientTypeTbl;
import com.cgsl.neura.bean.MasterErAccompanyTbl;
import com.cgsl.neura.bean.MasterErDisasterTypeTbl;
import com.cgsl.neura.bean.MasterFileLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMedicalDisciplineTbl;
import com.cgsl.neura.bean.MasterMlcTypeTbl;
import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterReasonForVisitTbl;
import com.cgsl.neura.bean.MasterReferralSourceTbl;
import com.cgsl.neura.bean.MasterRelationTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterTestPanelTbl;
import com.cgsl.neura.bean.MasterTestgroupTestTbl;
import com.cgsl.neura.bean.MasterVisitTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsMechanismOfInjTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.OutPatientToInPatientTransferTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.SecTriageDtlsErTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.bean.Stage1HeaderTbl;
import com.cgsl.neura.bean.Stage2HeaderTbl;
import com.cgsl.neura.bean.Stage3MaternalDetailsTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.TurnAroundNurseTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class EpisodeDBAction extends DispatchAction {
	
	EpisodeDAO dao     			=   new EpisodeDAO();
	Utility	util				=	Utility.getInstance();
	UtilityDAO utilDao 			= 	UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(EpisodeDBAction.class);
	DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
	LabRadiologyXmlCreator labRad	=	new LabRadiologyXmlCreator();
	/**
	 * To Create Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward createEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				EpisodeDetailsTbl bean				=  	(EpisodeDetailsTbl) form;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				MasterDepartmentTbl deptAdmiting	= 	null;
				MasterDepartmentTbl deptAttending	= 	null;
				MasterDepartmentTbl deptPrimary		= 	null;
				EmpDetailsTbl empAdmiting 			=	null;
				EmpDetailsTbl empAttending 			=	null;
				EmpDetailsTbl empPrimary 			=	null;
				MasterReferralSourceTbl refSource	=	null; 
				EmpDetailsTbl empReferralSource		=	null;
				String patientFullName				=	"";
				
				MasterRateTypeTbl rateType			=	null;
				ShedulingDetailsTbl schedule		=	null;
				String message                      =      "";
				String mobile                       =    "";
				String procedureId = "";
				String procDocId = "";
				String patientId="";
				FileTrackingTbl fileTrack = null;
				FileAvailableLocationTbl fileAvailable  =  null;
				MasterFileLocationTbl mflocation = null;
				MasterFileLocationTbl mflocationTo  = null;
				String epType			=	bean.getEpisodeType();
				BookBedTbl bbt = null;
				MasterCampLocationTbl mclt = null;
				Long employeeIdForOpFollowUP =0l;

				request.setAttribute("episodeType",request.getParameter("episodeType"));

				if(request.getParameter("schedulingId") != null && !request.getParameter("schedulingId").equals("")) {
					schedule 	=	new ShedulingDetailsTbl();
					schedule.setShedulingId(request.getParameter("schedulingId") );
				}
				bean.setShedulingDetailsTbl(schedule);
				bean.setImageLinked("false");
				bean.setWellnessLinked("false");
				bean.setOpConsultLinked("false");
				bean.setDischargeSummaryLinked("false");
				bean.setPrescriptionLinked("false");
				bean.setInvoiceLinked("false");
				if(request.getParameter("transferEncounter")!=null && !request.getParameter("transferEncounter").equalsIgnoreCase("")){
					
					bean.setErEpisode(request.getParameter("transferEncounter"));
				}else{
					bean.setErEpisode(null);
				}
				if(request.getParameter("remarksInput") != null && !request.getParameter("remarksInput").equals("")) {
					bean.setRemarks(request.getParameter("remarksInput"));
				}
				//referal dcotrs
				if(request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")) {
					bean.setRefDoctor(request.getParameter("refDoctor"));
				}else if (request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")){
					bean.setRefDoctor(request.getParameter("refDoctor"));
				}
				//Attending Doctor
				if(request.getParameter("medicalSpeciality") != null && !request.getParameter("medicalSpeciality").equals("")) {
					deptAttending 	=	new MasterDepartmentTbl();
					deptAttending.setDeptId(Integer.parseInt(request.getParameter("medicalSpeciality") ));	
					
				}else if(request.getParameter("deptIdAtdHC") != null && !request.getParameter("deptIdAtdHC").equals("")) {
					deptAttending 	=	new MasterDepartmentTbl();
					deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptIdAtdHC") ));
					
				}
				if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
					empAttending 		=	 new EmpDetailsTbl();
					empAttending.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
				}else if(request.getParameter("doctorAtdHC") != null && !request.getParameter("doctorAtdHC").equals("")) {
					empAttending 		=	 new EmpDetailsTbl();
					empAttending.setEmployeeId(Long.parseLong(request.getParameter("doctorAtdHC")));
				}
				bean.setEmpDetailsTbl(empAttending);
				bean.setMasterDepartmentTbl(deptAttending);
				
				
				/*if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
					bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
				}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
					bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
				}*/
				//Admiting Doctor
				MasterMedicalDisciplineTbl mediclDesc=null;
				if(request.getParameter("medicalDiscipline") != null && !request.getParameter("medicalDiscipline").equals("")) {
					mediclDesc 	=	new MasterMedicalDisciplineTbl();
					mediclDesc.setMedicalDisciplineId(Integer.parseInt(request.getParameter("medicalDiscipline") ));
					bean.setMasterMedicalDisciplineTbl(mediclDesc);
					
				}
				if(request.getParameter("medicalSpeciality") != null && !request.getParameter("medicalSpeciality").equals("")) {
					deptAdmiting 	=	new MasterDepartmentTbl();
					deptAdmiting.setDeptId(Integer.parseInt(request.getParameter("medicalSpeciality") ));
					
				}
				bean.setMasterDepartmentTblAdmitingDoctor(deptAdmiting);
				if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
					empAdmiting 		=	 new EmpDetailsTbl();
					empAdmiting.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					
				}
				bean.setEmpDetailsTblAdmitingDoctor(empAdmiting);
				
				//if condition i need to write for doctor checking
				//Primary Doctor
				if(request.getParameter("medicalSpeciality") != null && !request.getParameter("medicalSpeciality").equals("")) {
					deptPrimary 	=	new MasterDepartmentTbl();
					deptPrimary.setDeptId(Integer.parseInt(request.getParameter("medicalSpeciality") ));
					
				}
				bean.setMasterDepartmentTblForPrimaryDoctor(deptPrimary);
				if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
					empPrimary 		=	 new EmpDetailsTbl();
					empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					
				}
				bean.setPrimaryEmpDetailsTbl(empPrimary);
				
				
				/*
				if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
					deptAdmiting 	=	new MasterDepartmentTbl();
					deptAdmiting.setDeptId(Integer.parseInt(request.getParameter("deptId") ));
					
				}
				bean.setMasterDepartmentTblAdmitingDoctor(deptAdmiting);
				if(epType.equalsIgnoreCase("hlck")){
					
					deptAdmiting 	=	new MasterDepartmentTbl();
					deptAdmiting.setDeptId(1123); // health check patient 
					bean.setMasterDepartmentTbl(deptAdmiting);
					}else{
					if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
						empAdmiting 		=	 new EmpDetailsTbl();
						
						empAdmiting.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
						
					}
				}
				bean.setEmpDetailsTblAdmitingDoctor(empAdmiting);
				//if condition i need to write for doctor checking
				//Primary Doctor
				if(request.getParameter("deptIdAttending") != null && !request.getParameter("deptIdAttending").equals("")) {
					deptPrimary 	=	new MasterDepartmentTbl();
					deptPrimary.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending") ));
					
				}
				bean.setMasterDepartmentTblForPrimaryDoctor(deptPrimary);
				if(request.getParameter("consultingDoctorAttending") != null && !request.getParameter("consultingDoctorAttending").equals("")) {
					empPrimary 		=	 new EmpDetailsTbl();
					empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
					
				}
				bean.setPrimaryEmpDetailsTbl(empPrimary);*/
				
				
				if(request.getParameter("patientName") != null && !request.getParameter("patientName").equals("")) {
					patientFullName	=	request.getParameter("patientName");
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					patientId = request.getParameter("patientId");
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("referrelSourceId") != null && !request.getParameter("referrelSourceId").equals("")) {
					refSource 	=	new MasterReferralSourceTbl();
					refSource.setReferralSourceId(Integer.parseInt(request.getParameter("referrelSourceId")));
				}
				bean.setMasterReferralSourceTbl(refSource);
				if(request.getParameter("referrelSourceDocId") != null && !request.getParameter("referrelSourceDocId").equals("") && !request.getParameter("referrelSourceDocId").equals("1")) {
					empReferralSource 	=	new EmpDetailsTbl();
					empReferralSource.setEmployeeId(Long.parseLong(request.getParameter("referrelSourceDocId") ));
				}
				bean.setEmpDetailsTblReferralSourceDoctor(empReferralSource);
				//referal dcotrs
				if(request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")) {
					bean.setRefDoctor(request.getParameter("refDoctor"));
				}else if (request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")){
					bean.setRefDoctor(request.getParameter("refDoctor"));
				}
				/*if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
					bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
				}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
					bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
				}*/
				if((request.getParameter("referrelSourceId")).equals("1002")) {
				if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
					bean.setRefHospital(request.getParameter("refDoctorNotAuto"));
				}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
					bean.setRefHospital(request.getParameter("refDoctorNotAuto"));
				}
				bean.setRefDoctor("");
				}else {
					if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}
					bean.setRefHospital("");
				}
				//added by sagr for referal doc id
				if(request.getParameter("ref") != null && !request.getParameter("ref").equals("") ) {
					empReferralSource 	=	new EmpDetailsTbl();
					empReferralSource.setEmployeeId(Long.parseLong(request.getParameter("ref") ));
				}
				bean.setEmpDetailsTblReferralSourceDoctor(empReferralSource);
				
				if(request.getParameter("rateTypeIdEpisode") != null && !request.getParameter("rateTypeIdEpisode").equals("")) {
					rateType 	=	new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeIdEpisode") ));
				}
				if(request.getParameter("campLocation") != null && !request.getParameter("campLocation").equals("")) {
					mclt 	=	new MasterCampLocationTbl();
					mclt.setCampId((Integer.parseInt(request.getParameter("campLocation"))));
				}
				bean.setMasterCampLocationTbl(mclt);
				MasterVisitTypeTbl visit	=	null;
				if(request.getParameter("visitId") != null && !request.getParameter("visitId").equals("")) {
					visit 		=	 new MasterVisitTypeTbl();
					visit.setVisitTypeId(Integer.parseInt(request.getParameter("visitId")));
				}
				bean.setMasterVisitTypeTbl(visit);
				MasterReasonForVisitTbl reason	=	null;
				if(request.getParameter("reasonForVisitId") != null && !request.getParameter("reasonForVisitId").equals("")) {
					reason 		=	 new MasterReasonForVisitTbl();
					reason.setReasonForVisitId(Integer.parseInt(request.getParameter("reasonForVisitId")));
				}
				bean.setMasterReasonForVisitTbl(reason);
				
				 if(request.getParameter("vegNonType") != null && request.getParameter("vegNonType").equalsIgnoreCase("Vegetarian")) {  
					 bean.setIsVegetarian("1"); 
				 }else if(request.getParameter("vegNonType") != null && request.getParameter("vegNonType").equalsIgnoreCase("NonVeg")) { 
					 bean.setIsVegetarian("0");  
				}else{   
					 bean.setIsVegetarian("2");  ;  
					   }  
				
				//visitDate 
				if(request.getParameter("visitDate") != null && !request.getParameter("visitDate").equals("")){
					bean.setErVisitDateTime(sdf.parse(request.getParameter("visitDate")));
				}
				
				if(request.getParameter("identificationMark") != null && !request.getParameter("identificationMark").equals("")){
					bean.setIdentificationMark(request.getParameter("identificationMark"));
				}
				//added by varshini
				if(request.getParameter("online1") != null && !request.getParameter("online1").equals("") && request.getParameter("online1").equalsIgnoreCase("InstAptCharge")) {
					bean.setOnlineRegCheck("I");
				}else if(request.getParameter("online1") != null && !request.getParameter("online1").equals("") && request.getParameter("online1").equalsIgnoreCase("online")) {
					bean.setOnlineRegCheck("O");
				}else {
					bean.setOnlineRegCheck("F");
				}
				MasterCountryTbl country	=	null;
				if(request.getParameter("permanentCountry") != null && !request.getParameter("permanentCountry").equals("")) {
					country 		=	 new MasterCountryTbl();
					country.setCountryId(Integer.parseInt(request.getParameter("permanentCountry")));
				}
				bean.setErmasterCountryTbl(country);
				MasterStateTbl state	=	null;
				if(request.getParameter("permanentState") != null && !request.getParameter("permanentState").equals("")) {
					state 		=	 new MasterStateTbl();
					state.setStateId(Integer.parseInt(request.getParameter("permanentState")));
				}
				bean.setMasterStateTbl(state);
				MasterDistrictTbl dist	=	null;
				if(request.getParameter("cityId") != null && !request.getParameter("cityId").equals("")) {
					dist 		=	 new MasterDistrictTbl();
					dist.setDistrictId(Integer.parseInt(request.getParameter("cityId")));
				}
				bean.setErmasterDistrictTbl(dist);
				MasterRelationTbl relation	=	null;
				if(request.getParameter("relationId") != null && !request.getParameter("relationId").equals("")) {
					relation 		=	 new MasterRelationTbl();
					relation.setRelationId(Integer.parseInt(request.getParameter("relationId")));
				}
				bean.setMasterRelationTbl(relation);
				MasterErAccompanyTbl accCmpy	=	null;
				if(request.getParameter("accompaniedId") != null && !request.getParameter("accompaniedId").equals("")) {
					accCmpy 		=	 new MasterErAccompanyTbl();
					accCmpy.setErAccompanyId(Integer.parseInt(request.getParameter("accompaniedId")));
				}
				bean.setMasterErAccompanyTbl(accCmpy);
				
				if(request.getParameter("erIsDisaster") != null && !request.getParameter("erIsDisaster").equals("")) {
					bean.setErIsDisaster((byte)1);
				}else{
					bean.setErIsDisaster((byte)0);
				}
				
				
				if(request.getParameter("unassignedPrctitioner") != null && !request.getParameter("unassignedPrctitioner").equals("")) {
					bean.setUnassignedPractitioner((byte)1);
				}else{
					bean.setUnassignedPractitioner((byte)0);
				}
				if(request.getParameter("erMobileNo") != null && !request.getParameter("erMobileNo").equals("")) {
					bean.setErMobileNo(Long.parseLong(request.getParameter("erMobileNo")));
				}else{
					bean.setErMobileNo(null);
				}
				
				MasterErDisasterTypeTbl disaster	=	null;
				if(request.getParameter("disasterTypeId") != null && !request.getParameter("disasterTypeId").equals("")) {
					disaster 		=	 new MasterErDisasterTypeTbl();
					disaster.setErDisasterTypeId(Integer.parseInt(request.getParameter("disasterTypeId")));
				}
				bean.setMasterErDisasterTypeTbl(disaster);
				if(request.getParameter("vip") != null && request.getParameter("vip").equalsIgnoreCase("Yes")) {
					bean.setIsVip((byte)1);
				}else{
					bean.setIsVip((byte)0);
				}
				//added by sagar
				MasterEpisodePatientTypeTbl mept=null;
				if(request.getParameter("patientType") != null && !request.getParameter("patientType").equals("")) {
					mept 		=	 new MasterEpisodePatientTypeTbl();
					mept.setEpisodeTypeId(Integer.parseInt(request.getParameter("patientType")));
				}
				bean.setMasterEpisodePatientTypeTbl(mept);
				//Other Referral added by Aswini 
				if(request.getParameter("gpReferal")!=null && !request.getParameter("gpReferal").equals("")){
					bean.setGpReferral(request.getParameter("gpReferal"));
				}
				if(request.getParameter("otherReferal")!=null && !request.getParameter("otherReferal").equals("")){
					bean.setOtherReferral(request.getParameter("otherReferal"));
				}
				if(request.getParameter("buddyName")!=null && !request.getParameter("buddyName").equals("")){
					bean.setBuddyName(request.getParameter("buddyName"));
				}
				if(request.getParameter("paymentModeId")!=null && !request.getParameter("paymentModeId").equals("")){
					bean.setPaymentMode(request.getParameter("paymentModeId"));
				}
				//ended by Aswini
				if(request.getParameter("dayCareHeading")!=null && !request.getParameter("dayCareHeading").equals("")){
					bean.setDayCareType(request.getParameter("dayCareHeading"));
				}
				
				HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setUserProfilesTbl1(user);
				bean.setGeneratedBy(genBy);
				Date date				=	new Date();
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 					=	System.currentTimeMillis();
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				Calendar cal 			= 	Calendar.getInstance();
				
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(resultdate);
		    	if(request.getParameter("tag") != null && request.getParameter("tag").equalsIgnoreCase("on")) {
		    		bean.setTag(true);
				} else {
					bean.setTag(false);
				}
				List previousPaymentList= new ArrayList();
				
				if(bean.getErEpisode()==null){
					previousPaymentList	=	dao.getPreviousEmgEncounterPaymentList(bean);
				}
				if(previousPaymentList.size()==0){
					String id				=	null;
					String orderId			=	"";	
					boolean epiCheckFlag	=   false; 
					boolean saveFlag		=	false;
					synchronized (this) {
						epiCheckFlag	=  	dao.checkAvailableEpisodeLatest(bean);
						if(epiCheckFlag) {
							
							if(epType.equals("opd")) {
								id 					= 	util.getCurrentRunningNumberepisode(2657,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("ipd"))  {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(1005,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("hlck")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2222,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("emg"))  {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(1007,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("diag")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2223,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("proc")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2224,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}if(epType.equals("dac"))   {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2217,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}
							if(epType.equals("rtd"))   {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2395,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}
							if(epType.equals("tc"))  {
									id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2666,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}
							bean.setEpisodeId(id);
							bean.setStatus("open");
							if(epType.equals("diag")){
								
							}
							//Added By Ashok to add tokenNo in EpisodeDetailsTbl table
							long values=0;
							if(bean!=null && !bean.equals("") && request.getParameter("consultingDoctor")!=null && !request.getParameter("consultingDoctor").equals("")){
								values								=dao.getTokenProcess1(Long.parseLong(request.getParameter("consultingDoctor")),util.getCurrentServerDate(),epType)+1;
							}
							bean.setTokenNo(values);
							if(id!=null && !id.equals("")){
								saveFlag		=	dao.save(bean);
								
								if(saveFlag) {
									if(!epType.equals("emg"))  {
										orderId 			= 	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
									}
									 
									if(epType.equals("opd")) {
										util.updateCurrentRunningNumberEpisodeOPd(2657,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("ipd")) {
										util.updateCurrentRunningNumberForEpisode(1005,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("hlck")) {
										util.updateCurrentRunningNumberForEpisode(2222,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("emg")) {
										util.updateCurrentRunningNumberForEpisode(1007,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("diag")) {
										util.updateCurrentRunningNumberForEpisode(2223,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("proc")) {
										util.updateCurrentRunningNumberForEpisode(2224,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("dac")) {
										util.updateCurrentRunningNumberForEpisode(2217,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}
									if(epType.equals("rtd")) {
										util.updateCurrentRunningNumberForEpisode(2395,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}if(epType.equals("tc")) {
										util.updateCurrentRunningNumberForEpisode(2666,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}
								}
							}else{
								
								request.setAttribute("status","Failed To Generate EncounterID");
								return mapping.findForward("success");	
							}
						}else{
							if(epType.equals("opd")) {
								request.setAttribute("status","Encounter is Already Open with the same doctor for this patient");
							}else if(epType.equals("tc")) {
								request.setAttribute("status","Tele Consultation encounter is already Open with the same doctor for this patient");
							}else{
								
								request.setAttribute("status","Encounter is Already Open for this patient");
							}
							return mapping.findForward("success");	
						}
					}
					
					int totRows			=	0;
					int qtyRows			=	0;
					if(saveFlag) {
						// Saving Payer Details			
						if(request.getParameter("payerTblLength")!=null && !request.getParameter("payerTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("payerTblLength"));
						}
						for(int i=1;i<=totRows;i++) {
							if(bean!=null && bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
								EpisodePayerPlanTbl payerVO 			= 	new EpisodePayerPlanTbl();
								MasterRelationTbl mtlb					=   new MasterRelationTbl();
								MsCustomerSpTbl mpp 					= 	new MsCustomerSpTbl();
								mpp.setCustomerSpCode(request.getParameter("payerPlan"+i));
								payerVO.setMsCustomerSpTbl(mpp);
								
								MsCustomerSpTbl mpt 				= 	new MsCustomerSpTbl();
								mpt.setCustomerSpCode(request.getParameter("payerTarrif"+i));
								payerVO.setMsCustomerSpTblByTariff(mpt);
								
								MasterPayerInsuranceTbl ins		=	null;
								if(request.getParameter("insuranceComp"+i)!=null && !request.getParameter("insuranceComp"+i).equals("")){
									ins	=	new MasterPayerInsuranceTbl();
									ins.setPayerInsuranceCode(request.getParameter("insuranceComp"+i));
								}
								payerVO.setMasterPayerInsuranceTbl(ins);
								if(request.getParameter("customerGroup"+i)!=null && !request.getParameter("customerGroup"+i).equals("")){
									payerVO.setCustomerGroup(request.getParameter("customerGroup"+i));
								}else{
									payerVO.setCustomerGroup(null);
								}
								if(request.getParameter("policyNo"+i)!=null && !request.getParameter("policyNo"+i).equals("")){
									payerVO.setPolicyNo(request.getParameter("policyNo"+i));
								}else{
									payerVO.setPolicyNo("   ");
								}
								if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
									payerVO.setRank(request.getParameter("rank"+i));
								}
								if(request.getParameter("alNo"+i)!=null && !request.getParameter("alNo"+i).equals("")){
									payerVO.setAlNo(request.getParameter("alNo"+i));
								}
								if(request.getParameter("creditLimit"+i)!=null && !request.getParameter("creditLimit"+i).equals("")){
									payerVO.setCreditLimit(Double.parseDouble(request.getParameter("creditLimit"+i)));
								}else{
									payerVO.setCreditLimit(0.00);
								}
								if(request.getParameter("validUpto"+i)!=null && !request.getParameter("validUpto"+i).equals("")){
									Date validUpto	=	util.convertStringToDateFormat(request.getParameter("validUpto"+i));
									payerVO.setValidUpto(validUpto);
								}else{
									payerVO.setValidUpto(null);
								}
								if(request.getParameter("primaryInsurer"+i)!=null && !request.getParameter("primaryInsurer"+i).equals("")){
									payerVO.setPrimaryInsurer(request.getParameter("primaryInsurer"+i));
								}else{
									payerVO.setPrimaryInsurer("-");
								}
								//Added for insurer Relationship
								if(request.getParameter("insurancerela"+i)!=null && !request.getParameter("insurancerela"+i).equals("")){
									mtlb.setRelationId(Integer.parseInt(request.getParameter("insurancerela"+i)));
									payerVO.setMasterRelationTbl(mtlb);
								}else{
									payerVO.setPrimaryInsurer("-");
								}
								payerVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
								payerVO.setEpisodeDetailsTbl(bean);
								if(request.getParameter("payerCheck"+i) != null && request.getParameter("payerCheck"+i).equalsIgnoreCase("on")) {
									payerVO.setActivePayer("1");
								}else{
									payerVO.setActivePayer("0");
								}
								if(epType.equals("emg") || epType.equals("ipd") || epType.equals("dac")){
									if(request.getParameter("rateTypeForBookBeds")!=null && !request.getParameter("rateTypeForBookBeds").equals("")){
										rateType	=	new MasterRateTypeTbl();
										rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeForBookBeds")));
									}
								}
								payerVO.setMasterRateTypeTbl(rateType);
								synchronized (payerVO) {
									dao.save(payerVO);
								}
								
							}
						}
						//boolean packFlag 			= 	false;
						if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("serviceTblLength"));
						}
					
						for(int i=1;i<=totRows;i++) {
							if(bean!=null && bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
								EpisodeServiceRenderedTbl orderVO 			= 	null;
								PatientServiceWiseGstTbl  orderVOGst		=	null;
								String doctorServiceID= "";
								Integer serviceDepartment = null ;
								
								if(request.getParameter("txtRow1"+i) != null && request.getParameter("txtRow1"+i).equalsIgnoreCase("on")) {
									orderVO 			= 	new EpisodeServiceRenderedTbl();
									orderVOGst 			= 	new PatientServiceWiseGstTbl();
									if(request.getParameter("serviceQuantity"+i) != null && !request.getParameter("serviceQuantity"+i).equals("")) {
										qtyRows	=	Integer.parseInt(request.getParameter("serviceQuantity"+i));
									}
									for(int j=1;j<=qtyRows;j++) {
										MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
										MsServicePackRateTbl serPack	=	null;
										if(request.getParameter("serviceGroupID"+i) != null && !request.getParameter("serviceGroupID"+i).equals("")) {
											msm.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroupID"+i)));
											orderVO.setMasterMaterialGroupSpTbl(msm);
										}
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
										if(request.getParameter("serviceDepartmentID"+i) != null && !request.getParameter("serviceDepartmentID"+i).equals("")) {
											dept.setDeptId(Integer.parseInt(request.getParameter("serviceDepartmentID"+i)));
											serviceDepartment =Integer.parseInt(request.getParameter("serviceDepartmentID"+i));
											orderVO.setMasterDepartmentTbl(dept);
										}
										MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
										if(request.getParameter("serviceItemID"+i) != null && !request.getParameter("serviceItemID"+i).equals("")) {
											doctorServiceID = request.getParameter("serviceItemID"+i);
											service.setMaterialServiceSpId(request.getParameter("serviceItemID"+i));
											orderVO.setMsMatServiceHeaderSpTbl(service);
										}
										MsServicePackRateTbl msSerPackObj=null;
										if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("")) {
											serPack = new MsServicePackRateTbl();
											serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
											msSerPackObj=(MsServicePackRateTbl)util.getObject("MsServicePackRateTbl", "servicePackRateId", "", Integer.parseInt(request.getParameter("serPackId"+i)), 0);
										}
										double serPrice=Double.parseDouble(request.getParameter("servicePrice"+i));
										if(epType.equals("")){
											orderVO.setServicePrice(0d);
										}
										else{
											if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("")) {
												orderVO.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
												
												if(orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && serPrice>4999 &&  msSerPackObj.getMasterRateTypeTbl()!=null && msSerPackObj.getMasterRateTypeTbl().getRateTypeCode()!=null && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
														&& !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
														!msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
													orderVOGst.setCgstPercentage(serPrice*0.025);
													orderVOGst.setSgstPercentage(serPrice*0.025);
												}else{
													orderVOGst.setCgstPercentage(0d);
													orderVOGst.setSgstPercentage(0d);
												}
											} else {
												orderVO.setServicePrice(0d);
												orderVOGst.setCgstPercentage(0d);
												orderVOGst.setSgstPercentage(0d);
											}
										}
										if(request.getParameter("serviceAlias"+i) != null && !request.getParameter("serviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("serviceAlias"+i));
										}
										if(request.getParameter("serviceCode"+i) != null && !request.getParameter("serviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("serviceCode"+i));
										}
										
										orderVO.setMsServicePackRateTbl(serPack);
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										if(request.getParameter("payerLineID"+i) != null && !request.getParameter("payerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("payerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										if(epType.equals("")){
											orderVO.setServiceAvail((byte)1);
											orderVO.setConfirmedQty(1);
										}
										else{
											orderVO.setServiceAvail((byte)0);
											orderVO.setConfirmedQty(0);
										}
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVOGst.setGeneratedBy(bean.getGeneratedBy());
										orderVOGst.setGeneratedDate(bean.getGeneratedDate());
										orderVOGst.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										//by default refund flag set to '0'
										orderVO.setRefundFlag((byte)0);
										
										if(request.getParameter("servicePriority"+i) != null && request.getParameter("servicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
 											orderVO.setPriority((byte)0);
										}
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										orderVO.setDiscountFlag((byte)0);
										double charge =0.0;
										//BigDecimal charge = null;
									    //Double charge = (Double) result[1];
										Date 	d				=	new Date(System.currentTimeMillis());
										List<Object[]>	list = null;
										if(doctorServiceID.equals("DROP000021") ) {
										list	=	dao.getServicePackDetails("DROP000021","1",employeeIdForOpFollowUP,serviceDepartment);
										} if(list!=null && list.size()>0 ) {
											for(Object[] result : list) {
												 charge = (double) result[1];
											}
										} else { // this is for the rate type
											Session session 			= 	HibernateUtil.getSessionFactory().openSession();
											session.beginTransaction();	
											String coustmerCode="0110000006";
											List<MsServicePackRateTbl> listMsServicePackRateTbl = (ArrayList<MsServicePackRateTbl>) session.createQuery("from MsServicePackRateTbl c where "+util.getDateFunction()+"(c.validFrom)<='"+util.getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+ coustmerCode +"'  and c.masterRateTypeTbl.rateTypeId='"+ 1 +"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
											if(listMsServicePackRateTbl!=null) {
											for(MsServicePackRateTbl listmspt : listMsServicePackRateTbl) {
												if(listmspt.getValidTo()!=null && (listmspt.getValidTo().after(d) || sdf.format(listmspt.getValidTo()).equals(util.getCurrentServerDate()))){
												charge = listmspt.getCharge();
												}else if(listmspt.getValidTo()==null) {
													charge = listmspt.getCharge();
												}
											}
										 }
											session.getTransaction().commit();
										}
										double servicePriceFrontEnd= Double.parseDouble(request.getParameter("servicePrice"+i));
										/*if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("") && request.getParameter("serviceItemID"+i).equals("DROP000021") && servicePriceFrontEnd==charge) {
											orderVO.setOpfollowupflag(((byte)1));
										}else {
											orderVO.setOpfollowupflag(((byte)0));
										}*/
										if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("") && (Double.parseDouble(request.getParameter("servicePrice"+i))==0.0 || Double.parseDouble(request.getParameter("servicePrice"+i))==0.1) && request.getParameter("serviceItemID"+i).equals("DROP000021")) {
											orderVO.setPaymentFlag((byte)1);
										}else{
											orderVO.setPaymentFlag((byte)0);
										}
										orderVO.setAuthorizeFlag((byte)0);
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										//saving bed components
										
										
										if(request.getParameter("roomCharge"+i) != null && !request.getParameter("roomCharge"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setRoomCharges(Double.parseDouble(request.getParameter("roomCharge"+i)));
										}
										if(request.getParameter("nursingCare"+i) != null && !request.getParameter("nursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setNursingCare(Double.parseDouble(request.getParameter("nursingCare"+i)));
										}
										if(request.getParameter("medicalSupportFacility"+i) != null && !request.getParameter("medicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setMedicalSupportFacility(Double.parseDouble(request.getParameter("medicalSupportFacility"+i)));
										}
										if(request.getParameter("addnlNursingCare"+i) != null && !request.getParameter("addnlNursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setAddnlNursingCare(Double.parseDouble(request.getParameter("addnlNursingCare"+i)));
										}
										if(request.getParameter("addnlMedicalSupportFacility"+i) != null && !request.getParameter("addnlMedicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setAddnlMedicalSupportFacility(Double.parseDouble(request.getParameter("addnlMedicalSupportFacility"+i)));
										}
										if(request.getParameter("luxuryTaxAmt"+i) != null && !request.getParameter("luxuryTaxAmt"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setLuxuryTaxAmount(Double.parseDouble(request.getParameter("luxuryTaxAmt"+i)));
										}
										if(request.getParameter("hBedId"+i) != null && !request.getParameter("hBedId"+i).equals("") && !request.getParameter("hBedId"+i).equals("undefined")) {
											MasterBedTbl bed = new MasterBedTbl();
											bed.setBedId(Integer.parseInt(request.getParameter("hBedId"+i)));
											orderVO.setMasterBedTbl(bed);
										}
										if(orderVO.getMasterMaterialGroupSpTbl()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											orderVO.setPageId("Request");
										}
										orderVO.setAbhaLinked("false");
										boolean serreneredFlag	=	false;
										synchronized (orderVO) {
											serreneredFlag	=	dao.save(orderVO);
										}
										if(serreneredFlag){
											orderVOGst.setEpisodeServiceRenderedTbl(orderVO);
											
											if(orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && serPrice>4999 &&  msSerPackObj.getMasterRateTypeTbl()!=null && msSerPackObj.getMasterRateTypeTbl().getRateTypeCode()!=null && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
													&& !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
													!msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
												dao.save(orderVOGst);
											}
											
										}
										
										if(epType.equals("opd") || epType.equals("rtd")  || epType.equals("tc")){
											
											if(request.getParameter("doctorIdForSer"+i) != null && !request.getParameter("doctorIdForSer"+i).equals("")) {
												TurnAroundConsTbl tac	=	new TurnAroundConsTbl();//action
												EmpDetailsTbl serDoc	=	new EmpDetailsTbl();
												serDoc.setEmployeeId(Long.parseLong(request.getParameter("doctorIdForSer"+i)));
												tac.setEmpDetailsTbl(serDoc);
												tac.setEpisodeServiceRenderedTbl(orderVO);
												tac.setPatientDetailsTbl(pat);
												tac.setEpisodeDetailsTbl(bean);
												if(request.getParameter("fullDoctorFee"+i) != null && !request.getParameter("fullDoctorFee"+i).equals("")){
													tac.setFullDoctorFee(request.getParameter("fullDoctorFee"+i));
												}
												//tac.setAction("Pending");
												//tac.setStatus("Pending");
												long values=0;
												long values1=0;
												EpisodePayerPlanTbl epPlan = util.getActivePayerPlanForPatient(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeId());
												if(epPlan!=null && !epPlan.equals("")){
													values								=dao.getTokenProcess(Long.parseLong(request.getParameter("doctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
												}else{
													values1								=dao.getTokenProcessCp(Long.parseLong(request.getParameter("doctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
												}
												tac.setTokenNo(values);
												tac.setTokenNoCp(values1);
												tac.setGeneratedDate(date);
												tac.setMedicalDisciplineId(mediclDesc);
												tac.setAction("Pending");
												tac.setStatus("Pending");
												dao.save(tac);
											}
										}
									}
								}
							}//Checking weather episodeId is exist or empty
						}
						//added by varshini
						int rtotRows			=	0;
						int rqtyRows			=	0;
						if(request.getParameter("onlineTblLength")!=null && !request.getParameter("onlineTblLength").equals("")) {
							rtotRows					=	Integer.parseInt(request.getParameter("onlineTblLength"));
							for(int i=1;i<=rtotRows;i++) {
								EpisodeServiceRenderedTbl orderVO 			= 	null;
								if(request.getParameter("RtxtRow1"+i) != null && request.getParameter("RtxtRow1"+i).equalsIgnoreCase("on")) {
									orderVO 			= 	new EpisodeServiceRenderedTbl();
									if(request.getParameter("RserviceQuantity"+i) != null && !request.getParameter("RserviceQuantity"+i).equals("")) {
										rqtyRows	=	Integer.parseInt(request.getParameter("RserviceQuantity"+i));
									}
									for(int j=1;j<=rqtyRows;j++) {
										MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
										MsServicePackRateTbl serPack	=	null;
										if(request.getParameter("RserviceGroupID"+i) != null && !request.getParameter("RserviceGroupID"+i).equals("")) {
											msm.setMaterialGroupSpId(Long.parseLong(request.getParameter("RserviceGroupID"+i)));
											orderVO.setMasterMaterialGroupSpTbl(msm);
										}
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
										if(request.getParameter("RserviceDepartmentID"+i) != null && !request.getParameter("RserviceDepartmentID"+i).equals("")) {
											dept.setDeptId(Integer.parseInt(request.getParameter("RserviceDepartmentID"+i)));
											orderVO.setMasterDepartmentTbl(dept);
										}
										MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
										if(request.getParameter("RserviceItemID"+i) != null && !request.getParameter("RserviceItemID"+i).equals("")) {
											service.setMaterialServiceSpId(request.getParameter("RserviceItemID"+i));
											orderVO.setMsMatServiceHeaderSpTbl(service);
										}
										if(request.getParameter("RservicePrice"+i) != null && !request.getParameter("RservicePrice"+i).equals("")) {
											orderVO.setServicePrice(Double.parseDouble(request.getParameter("RservicePrice"+i)));
										} else {
											orderVO.setServicePrice(0d);
										}
										if(request.getParameter("RserviceAlias"+i) != null && !request.getParameter("RserviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("RserviceAlias"+i));
										}
										if(request.getParameter("RserviceCode"+i) != null && !request.getParameter("RserviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("RserviceCode"+i));
										}
										if(request.getParameter("RserPackId"+i) != null && !request.getParameter("RserPackId"+i).equals("")) {
											serPack = 	new MsServicePackRateTbl();
											serPack.setServicePackRateId(Integer.parseInt(request.getParameter("RserPackId"+i)));
										}
										orderVO.setMsServicePackRateTbl(serPack);
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										if(request.getParameter("RpayerLineID"+i) != null && !request.getParameter("RpayerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("RpayerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										orderVO.setServiceAvail((byte)0);
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										//by default refund flag set to '0'
										orderVO.setRefundFlag((byte)0);
										if(request.getParameter("RservicePriority"+i) != null && request.getParameter("RservicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
										} else {
											orderVO.setPriority((byte)0);
										}
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										orderVO.setConfirmedQty(0);
										orderVO.setDiscountFlag((byte)0);
										if(request.getParameter("RservicePrice"+i) != null && !request.getParameter("RservicePrice"+i).equals("") && Double.parseDouble(request.getParameter("servicePrice"+i))==0.0 && request.getParameter("serviceItemID"+i).equals("DROP000021")) {
											orderVO.setPaymentFlag((byte)1);
										}else{
											orderVO.setPaymentFlag((byte)0);
										}
										orderVO.setAuthorizeFlag((byte)0);
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										//saving bed components
										if(request.getParameter("RroomCharge"+i) != null && !request.getParameter("RroomCharge"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setRoomCharges(Double.parseDouble(request.getParameter("RroomCharge"+i)));
										}
										if(request.getParameter("RnursingCare"+i) != null && !request.getParameter("RnursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setNursingCare(Double.parseDouble(request.getParameter("RnursingCare"+i)));
										}
										if(request.getParameter("RmedicalSupportFacility"+i) != null && !request.getParameter("RmedicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setMedicalSupportFacility(Double.parseDouble(request.getParameter("RmedicalSupportFacility"+i)));
										}
										if(request.getParameter("RaddnlNursingCare"+i) != null && !request.getParameter("RaddnlNursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setAddnlNursingCare(Double.parseDouble(request.getParameter("RaddnlNursingCare"+i)));
										}
										if(request.getParameter("RaddnlMedicalSupportFacility"+i) != null && !request.getParameter("RaddnlMedicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setAddnlMedicalSupportFacility(Double.parseDouble(request.getParameter("RaddnlMedicalSupportFacility"+i)));
										}
										if(request.getParameter("RluxuryTaxAmt"+i) != null && !request.getParameter("RluxuryTaxAmt"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setLuxuryTaxAmount(Double.parseDouble(request.getParameter("RluxuryTaxAmt"+i)));
										}
										if(orderVO.getMasterMaterialGroupSpTbl()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											orderVO.setPageId("Request");
										}
										orderVO.setAbhaLinked("false");
										synchronized (orderVO) {
											dao.save(orderVO);
										}
										
										if(epType.equals("opd") || epType.equals("tc")){
											
											if(request.getParameter("RdoctorIdForSer"+i) != null && !request.getParameter("RdoctorIdForSer"+i).equals("")) {
												TurnAroundConsTbl tac	=	new TurnAroundConsTbl();
												EmpDetailsTbl serDoc	=	new EmpDetailsTbl();
												serDoc.setEmployeeId(Long.parseLong(request.getParameter("RdoctorIdForSer"+i)));
												tac.setEmpDetailsTbl(serDoc);
												tac.setEpisodeServiceRenderedTbl(orderVO);
												tac.setPatientDetailsTbl(pat);
												tac.setEpisodeDetailsTbl(bean);
												if(request.getParameter("RfullDoctorFee"+i) != null && !request.getParameter("RfullDoctorFee"+i).equals("")){
													tac.setFullDoctorFee(request.getParameter("RfullDoctorFee"+i));
												}
												tac.setMedicalDisciplineId(mediclDesc);
												tac.setAction("Pending");
												tac.setStatus("Pending");
												long number								=	dao.getCurrentDayRunningNumberForConDoc(Long.parseLong(request.getParameter("RdoctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
												tac.setTokenNo(number);
												tac.setGeneratedDate(date);
												dao.save(tac);
												
											}
										}
									}
								}
							}
						}
						
						//end of new code
						if((epType.equals("opd") || epType.equals("diag") || epType.equals("hlck") || epType.equals("proc"))){
							if(request.getParameter("fileLocation")!=null && !request.getParameter("fileLocation").equals("")){
								if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
									pat.setPatientId(request.getParameter("patientId"));
									patientId = request.getParameter("patientId");
								}
								fileTrack = new FileTrackingTbl();
								mflocation = new MasterFileLocationTbl();
							//	fileAvailable = new FileAvailableLocationTbl();
								if(pat!=null && !pat.equals("")){
									fileTrack.setPatientDetailsTbl(pat);
							//		fileAvailable.setPatientDetailsTbl(pat);
								}
								EmpDetailsTbl doctor=null;
								doctor			= new EmpDetailsTbl();
								if(request.getParameter("consultingDoctorAttending")!=null && !request.getParameter("consultingDoctorAttending").equals("")){
									doctor.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
									fileTrack.setEmpDetailsTbl(doctor);
								}
								Integer filelocation = Integer.parseInt(request.getParameter("fileLocation"));
								mflocation.setFileLocationId(filelocation);
								fileTrack.setMasterFileLocationTblToLocation(mflocation);
								fileTrack.setMasterFileLocationTblFromLocation(mflocation);
							//	fileAvailable.setMasterFileLocationTbl(mflocation);
								fileTrack.setStatus("issued");
								HttpSession userSession1	=	request.getSession(false);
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
								fileTrack.setToGeneratedBy(genBy);
								fileTrack.setFromGeneratedDate(date);
								fileTrack.setFromGeneratedTime(cal.getTime());
								fileTrack.setToGeneratedDate(date);
								fileTrack.setToGeneratedTime(cal.getTime());
							//	fileAvailable.setGeneratedBy(genBy);
							//	fileAvailable.setGeneratedDate(cal.getTime());
								
								
							//	boolean saveflag  =  util.save(fileAvailable);
							//	if(saveflag){
								//util.save(fileTrack);
								//}
								
								
							}
							if(request.getParameter("fileReqLocation")!=null && !request.getParameter("fileReqLocation").equals("")){
								if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
									pat.setPatientId(request.getParameter("patientId"));
									patientId = request.getParameter("patientId");
								}
								fileTrack = new FileTrackingTbl();
								mflocation = new MasterFileLocationTbl();
								mflocationTo = new MasterFileLocationTbl();
								if(pat!=null && !pat.equals("")){
									fileTrack.setPatientDetailsTbl(pat);
								}
								EmpDetailsTbl doctor=null;
								doctor			= new EmpDetailsTbl();
								if(request.getParameter("consultingDoctorAttending")!=null && !request.getParameter("consultingDoctorAttending").equals("")){
									doctor.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
									fileTrack.setEmpDetailsTbl(doctor);
								}
								Integer fileReqLocation = Integer.parseInt(request.getParameter("fileReqLocation"));
								mflocation.setFileLocationId(fileReqLocation);
								fileTrack.setMasterFileLocationTblFromLocation(mflocation);
								//file requesting to medical records (id=50)
								mflocationTo.setFileLocationId(50);
								fileTrack.setMasterFileLocationTblToLocation(mflocationTo);		
								fileTrack.setStatus("request");
								HttpSession userSession1	=	request.getSession(false);
								user	=	(UserProfilesTbl)userSession1.getAttribute("LoginDetails");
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
								//fileTrack.setToGeneratedBy(genBy);
								fileTrack.setFromGeneratedDate(date);
								fileTrack.setFromGeneratedTime(cal.getTime());
								//fileTrack.setToGeneratedDate(date);
								//fileTrack.setToGeneratedTime(cal.getTime());
									
								//util.save(fileTrack);
								
								
								
							}	
						}
						if((epType.equals("ipd") || epType.equals("emg") || epType.equals("rtd") || epType.equals("dac"))){
							if(request.getParameter("fileLocation")!=null && !request.getParameter("fileLocation").equals("")){
								if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
									pat.setPatientId(request.getParameter("patientId"));
									patientId = request.getParameter("patientId");
								}
								fileTrack = new FileTrackingTbl();
								mflocation = new MasterFileLocationTbl();
							//	fileAvailable = new FileAvailableLocationTbl();
								if(pat!=null && !pat.equals("")){
									fileTrack.setPatientDetailsTbl(pat);
								//	fileAvailable.setPatientDetailsTbl(pat);
								}
								EmpDetailsTbl doctor=null;
								doctor			= new EmpDetailsTbl();
								if(request.getParameter("consultingDoctorAttending")!=null && !request.getParameter("consultingDoctorAttending").equals("")){
									doctor.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
									fileTrack.setEmpDetailsTbl(doctor);
								}
								Integer filelocation = Integer.parseInt(request.getParameter("fileLocation"));
								mflocation.setFileLocationId(filelocation);
								fileTrack.setMasterFileLocationTblToLocation(mflocation);
								fileTrack.setMasterFileLocationTblFromLocation(mflocation);
							//	fileAvailable.setMasterFileLocationTbl(mflocation);
								fileTrack.setStatus("issued");
								HttpSession userSession2	=	request.getSession(false);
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
								fileTrack.setToGeneratedBy(genBy);
								fileTrack.setFromGeneratedDate(date);
								fileTrack.setFromGeneratedTime(cal.getTime());
								fileTrack.setToGeneratedDate(date);
								fileTrack.setToGeneratedTime(cal.getTime());
							//	fileAvailable.setGeneratedBy(genBy);
							//	fileAvailable.setGeneratedDate(cal.getTime());
								
								
								//boolean saveflag  =  util.save(fileAvailable);
								//if(saveflag){
								//util.save(fileTrack);
								//}
								
								
							}
							if(request.getParameter("fileReqL ocation")!=null && !request.getParameter("fileReqLocation").equals("")){
								if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
									pat.setPatientId(request.getParameter("patientId"));
									patientId = request.getParameter("patientId");
								}
								fileTrack = new FileTrackingTbl();
								mflocation = new MasterFileLocationTbl();
								mflocationTo = new MasterFileLocationTbl();
								if(pat!=null && !pat.equals("")){
									fileTrack.setPatientDetailsTbl(pat);
								}
								EmpDetailsTbl doctor=null;
								doctor=new EmpDetailsTbl();
								if(request.getParameter("consultingDoctorAttending")!=null && !request.getParameter("consultingDoctorAttending").equals("")){
									doctor.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
									fileTrack.setEmpDetailsTbl(doctor);
								}
								Integer fileReqLocation = Integer.parseInt(request.getParameter("fileReqLocation"));
								mflocation.setFileLocationId(fileReqLocation);
								fileTrack.setMasterFileLocationTblFromLocation(mflocation);
								//file requesting to medical records (id=50)
								mflocationTo.setFileLocationId(50);
								fileTrack.setMasterFileLocationTblToLocation(mflocationTo);		
								fileTrack.setStatus("request");
								HttpSession userSession2=	request.getSession(false);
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
								//fileTrack.setToGeneratedBy(genBy);
								fileTrack.setFromGeneratedDate(date);
								fileTrack.setFromGeneratedTime(cal.getTime());
								//fileTrack.setToGeneratedDate(date);
								//fileTrack.setToGeneratedTime(cal.getTime());
									
								//util.save(fileTrack);
									
							}
						
						}
						if(fileTrack!=null){
							util.save(fileTrack);
						}
						if((epType.equals("ipd") || epType.equals("emg") || epType.equals("dac")) && bean!=null && bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
							TurnAroundConsTbl tac	=	new TurnAroundConsTbl();
							tac.setEmpDetailsTbl(empAttending);
							tac.setPatientDetailsTbl(pat);
							tac.setEpisodeDetailsTbl(bean);
							tac.setAction("Pending");
							tac.setStatus("Pending");
							tac.setMedicalDisciplineId(mediclDesc);
							tac.setTokenNo(0l);
							tac.setGeneratedDate(date);
							dao.save(tac);
						}
						
						if(epType.equals("rtd") ){
							PatientDetailsTbl pdts = dao.getRTNumber(patientId);
							if(pdts.getRtNo()==null || pdts.getRtNo().equals("")){
								String RTNo  	=	util.getCurrentRunningNumberAndUpdateWithYear(2446,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
								pdts.setRtNo(RTNo);
								util.update(pdts);
							}
						}
						// Update Bed Details
						String bedBookingId="";
						if(!epType.equals(""))  {
							if(request.getParameter("bedBookingId") != null && !request.getParameter("bedBookingId").equals("")) {
								 bedBookingId 	=	request.getParameter("bedBookingId");
								dao.updateBedDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeId(),bedBookingId);
								
								TurnAroundNurseTbl turn = (TurnAroundNurseTbl)util.getObjectWithTwoConditions("TurnAroundNurseTbl", "patientDetailsTbl.patientId", bean.getPatientDetailsTbl().getPatientId(), "status", "Bed Assigned");
								
								
								if(turn!=null){
									turn.setEpisodeDetailsTbl(bean);
									util.update(turn);
								}
							}
						}
						if(epType.equalsIgnoreCase("proc")) {
							int procedureRows			=	0;
							if(request.getParameter("procedureServiceTblLength")!=null &&  !request.getParameter("procedureServiceTblLength").equals("")) {
								procedureRows					=	Integer.parseInt(request.getParameter("procedureServiceTblLength"));
							}
							for(int i=1;i<=procedureRows;i++) {
								EpisodeServiceRenderedTbl orderVO 			= 	null;
								if(request.getParameter("ptxtRow1"+i) != null && request.getParameter("ptxtRow1"+i).equalsIgnoreCase("on")) {
									orderVO 			= 	new EpisodeServiceRenderedTbl();
									if(request.getParameter("pserviceQuantity"+i) != null && !request.getParameter("pserviceQuantity"+i).equals("")) {
										qtyRows	=	Integer.parseInt(request.getParameter("pserviceQuantity"+i));
									}
									for(int j=1;j<=qtyRows;j++) {
										MsServicePackRateTbl serPack	=	new MsServicePackRateTbl();
										MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
										if(request.getParameter("pserviceGroupID"+i) != null && !request.getParameter("pserviceGroupID"+i).equals("")) {
											String serviceGrp 	= 	request.getParameter("pserviceGroupID"+i);
											msm.setMaterialGroupSpId(Long.parseLong(serviceGrp));
											orderVO.setMasterMaterialGroupSpTbl(msm);
										}
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
										if(request.getParameter("pserviceDepartmentID"+i) != null && !request.getParameter("pserviceDepartmentID"+i).equals("")) {
											dept.setDeptId(Integer.parseInt(request.getParameter("pserviceDepartmentID"+i)));
											orderVO.setMasterDepartmentTbl(dept);
										}
										MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
										if(request.getParameter("pserviceItemID"+i) != null && !request.getParameter("pserviceItemID"+i).equals("")) {
											procedureId = request.getParameter("pserviceItemID"+i);
											service.setMaterialServiceSpId(request.getParameter("pserviceItemID"+i));
											orderVO.setMsMatServiceHeaderSpTbl(service);
										}
										if(request.getParameter("pservicePrice"+i) != null && !request.getParameter("pservicePrice"+i).equals("")) {
											orderVO.setServicePrice(Double.parseDouble(request.getParameter("pservicePrice"+i)));
										} else {
											orderVO.setServicePrice(0d);
										}
										if(request.getParameter("pserviceAlias"+i) != null && !request.getParameter("pserviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("pserviceAlias"+i));
										}
										if(request.getParameter("pserviceCode"+i) != null && !request.getParameter("pserviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("pserviceCode"+i));
										}
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("") && !request.getParameter("serPackId"+i).equalsIgnoreCase("undefined")) {
											serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
										}
										orderVO.setMsServicePackRateTbl(serPack);
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										
										if(request.getParameter("ppayerLineID"+i) != null && !request.getParameter("ppayerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("ppayerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										orderVO.setServiceAvail((byte)1);
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										if(request.getParameter("pservicePriority"+i) != null && request.getParameter("pservicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
										} else {
											orderVO.setPriority((byte)0);
										}
										orderVO.setConfirmedQty(1);
										orderVO.setDiscountFlag((byte)0);
										orderVO.setPaymentFlag((byte)1);//Changed to 0 from 1 after discussing with kiran about procedures
										orderVO.setAuthorizeFlag((byte)0);//Changed to 0 from 1 after discussing with kiran about procedures
										//bydefault setting refundFlag =0
										orderVO.setRefundFlag((byte)0); //uday
										EmpDetailsTbl empProcHealthCheck		=	null;
										if(request.getParameter("pdoctorIdForSer"+i) != null && !request.getParameter("pdoctorIdForSer"+i).equals("")) {
											empProcHealthCheck	=	new EmpDetailsTbl();
											procDocId = request.getParameter("pdoctorIdForSer"+i);
											empProcHealthCheck.setEmployeeId(Long.parseLong(request.getParameter("pdoctorIdForSer"+i) ));
										}
										orderVO.setEmpDetailsTblForProcHealthCheck(empProcHealthCheck);
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										if(orderVO.getMasterMaterialGroupSpTbl()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											orderVO.setPageId("Request");
										}
										orderVO.setAbhaLinked("false");
										synchronized (orderVO) {
											dao.save(orderVO);
										}
										
										if(epType.equals("proc")){
											if(request.getParameter("pdoctorIdForSer"+i) != null && !request.getParameter("pdoctorIdForSer"+i).equals("")) {
												long number	= 0l;
												TurnAroundConsTbl tac	=	new TurnAroundConsTbl();
												EmpDetailsTbl serDoc	=	new EmpDetailsTbl();
												serDoc.setEmployeeId(Long.parseLong(request.getParameter("pdoctorIdForSer"+i)));
												tac.setEmpDetailsTbl(serDoc);
												tac.setEpisodeServiceRenderedTbl(orderVO);
												tac.setPatientDetailsTbl(pat);
												tac.setEpisodeDetailsTbl(bean);
												tac.setMedicalDisciplineId(mediclDesc);
												tac.setAction("Pending");
												tac.setStatus("Pending");
												number								=	dao.getCurrentDayRunningNumberForConDoc(Long.parseLong(request.getParameter("pdoctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
												tac.setTokenNo(number);
												tac.setGeneratedDate(date);
												dao.save(tac);
											}
										}
									}
								}
							}
						}
						if(epType.equalsIgnoreCase("hlck")) {
							int healthCheckRows			=	0;
							if(request.getParameter("healthCheckServiceTblLength")!=null &&  !request.getParameter("healthCheckServiceTblLength").equals("")) {
								healthCheckRows					=	Integer.parseInt(request.getParameter("healthCheckServiceTblLength"));
							}
							for(int i=1;i<=healthCheckRows;i++) {
								EpisodeServiceRenderedTbl orderVO 			= 	null;
								if(request.getParameter("htxtRow1"+i) != null && request.getParameter("htxtRow1"+i).equalsIgnoreCase("on")) {
									orderVO 			= 	new EpisodeServiceRenderedTbl();
									if(request.getParameter("hserviceQuantity"+i) != null && !request.getParameter("hserviceQuantity"+i).equals("")) {
										qtyRows	=	Integer.parseInt(request.getParameter("hserviceQuantity"+i));
									}
									for(int j=1;j<=qtyRows;j++) {
										MasterMaterialGroupSpTbl msm 	= 	null;
										if(request.getParameter("hserviceGroupID"+i) != null && !request.getParameter("hserviceGroupID"+i).equals("")) {
											msm 	= 	new MasterMaterialGroupSpTbl();
											String serviceGrp 	= 	request.getParameter("hserviceGroupID"+i);
											msm.setMaterialGroupSpId(Long.parseLong(serviceGrp));
										}
										orderVO.setMasterMaterialGroupSpTbl(msm);
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	null;
										if(request.getParameter("hserviceDepartmentID"+i) != null && !request.getParameter("hserviceDepartmentID"+i).equals("")) {
											dept 			= 	new MasterDepartmentTbl();
											dept.setDeptId(Integer.parseInt(request.getParameter("hserviceDepartmentID"+i)));
										}
										orderVO.setMasterDepartmentTbl(dept);
										MsMatServiceHeaderSpTbl service 	= 	null;
										if(request.getParameter("hserviceItemID"+i) != null && !request.getParameter("hserviceItemID"+i).equals("")) {
											service							=	new MsMatServiceHeaderSpTbl();
											service.setMaterialServiceSpId(request.getParameter("hserviceItemID"+i));
										}
										orderVO.setMsMatServiceHeaderSpTbl(service);
										if(request.getParameter("hservicePrice"+i) != null && !request.getParameter("hservicePrice"+i).equals("")) {
											orderVO.setServicePrice(Double.parseDouble(request.getParameter("hservicePrice"+i)));
										} else {
											orderVO.setServicePrice(0d);
										}
										if(request.getParameter("hserviceAlias"+i) != null && !request.getParameter("hserviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("hserviceAlias"+i));
										}
										if(request.getParameter("hserviceCode"+i) != null && !request.getParameter("hserviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("hserviceCode"+i));
										}
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										
										if(request.getParameter("hpayerLineID"+i) != null && !request.getParameter("hpayerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("hpayerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										orderVO.setServiceAvail((byte)0);
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										if(request.getParameter("hservicePriority"+i) != null && request.getParameter("hservicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
										} else {
											orderVO.setPriority((byte)0);
										}
										if(request.getParameter("hprimaryConsult"+i) != null && request.getParameter("hprimaryConsult"+i).equalsIgnoreCase("on")) {
											orderVO.setIsPrimaryConsultant((byte)1);
										} else {
											orderVO.setIsPrimaryConsultant((byte)0);
										}
										orderVO.setConfirmedQty(0);
										orderVO.setDiscountFlag((byte)0);
										orderVO.setPaymentFlag((byte)0);
										orderVO.setAuthorizeFlag((byte)0);
										//bydefault setting refundFlag =0
										orderVO.setRefundFlag((byte)0); //uday
										MsMatServiceHeaderSpTbl serviceBom 	= 	null;
										if(request.getParameter("healthPackageIdBOM"+i) != null && !request.getParameter("healthPackageIdBOM"+i).equals("")) {
											serviceBom							=	new MsMatServiceHeaderSpTbl();
											serviceBom.setMaterialServiceSpId(request.getParameter("healthPackageIdBOM"+i));
										}
										orderVO.setMatServiceHeaderSpTblForBOM(serviceBom);
										EmpDetailsTbl empProcHealthCheck		=	null;
										if(request.getParameter("hdoctorIdForSer"+i) != null && !request.getParameter("hdoctorIdForSer"+i).equals("")) {
											empProcHealthCheck	=	new EmpDetailsTbl();
											empProcHealthCheck.setEmployeeId(Long.parseLong(request.getParameter("hdoctorIdForSer"+i) ));
										}
										orderVO.setEmpDetailsTblForProcHealthCheck(empProcHealthCheck);
										boolean serreneredHealthFlag	=	false;
										if(orderVO.getMasterMaterialGroupSpTbl()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											orderVO.setPageId("Request");
										}
										orderVO.setAbhaLinked("false");
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										synchronized (orderVO) {
											serreneredHealthFlag	=	dao.save(orderVO);
										}
										
										if(serreneredHealthFlag){
											if(request.getParameter("hdoctorIdForSer"+i) != null && !request.getParameter("hdoctorIdForSer"+i).equals("")) {
												TurnAroundConsTbl tac	=	new TurnAroundConsTbl();
												EmpDetailsTbl serDoc	=	new EmpDetailsTbl();
												serDoc.setEmployeeId(Long.parseLong(request.getParameter("hdoctorIdForSer"+i)));
												tac.setEmpDetailsTbl(serDoc);
												tac.setEpisodeServiceRenderedTbl(orderVO);
												tac.setPatientDetailsTbl(pat);
												tac.setEpisodeDetailsTbl(bean);
												tac.setMedicalDisciplineId(mediclDesc);
												tac.setAction("Pending");
												tac.setStatus("Pending");
												long number								=	dao.getCurrentDayRunningNumberForConDoc(Long.parseLong(request.getParameter("hdoctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
												tac.setTokenNo(number);
												tac.setGeneratedDate(date);
												dao.save(tac);
											}
										}
									}
								}
							}
						}
						//Upload Files
						EpisodeDocumentsUploadTbl upload=null;
						List myFiles 			=	(List) bean.getUploads();
						if(myFiles.isEmpty()){
			            	util.setUploadFilesWhenDataNotFilledWithPredefinedLibraryForEncounter(form, bean, myFiles);

			            }
						for(int i=0;i<myFiles.size();i++){
							upload=new EpisodeDocumentsUploadTbl();
							upload.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							upload.setEpisodeDetailsTbl(bean);
							if(request.getParameter("documentName"+i)!=null && !request.getParameter("documentName"+i).equalsIgnoreCase("")){
								upload.setDocumentName(request.getParameter("documentName"+i));
							}
							upload.setGeneratedBy(user.getUserName());
							upload.setGeneratedDate(date);
							if(myFiles.get(i)!= null) {
								FormFile myImgFile =	(FormFile)myFiles.get(i);
								upload.setImage(myImgFile.getFileData());
							}
							dao.save(upload);
							
						}
						bean.getUploads().clear();	
						//Code for Er Episode Services transfer 
						if(bean.getErEpisode()!=null && !bean.getErEpisode().equalsIgnoreCase("")){
							
							List<EpisodeServiceRenderedTbl> erServicesList=dao.getErServicesForConvert(bean.getErEpisode());
							if(erServicesList!=null){
								for(EpisodeServiceRenderedTbl er:erServicesList){
									er.setEpisodeDetailsTbl(bean);
									EpisodeDetailsTbl erEp=new EpisodeDetailsTbl();
									erEp.setEpisodeId(bean.getErEpisode());
									er.setEpisodeDetailsTblForErEpisodeId(erEp);
									util.update(er);
									if(er.getMsMatServiceHeaderSpTbl()!=null && er.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null && er.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equalsIgnoreCase("29")){
										dao.updateLabWithNewEncounterId(er);
									}
								}
							}
							if(request.getParameter("transferTatId")!=null && !request.getParameter("transferTatId").equalsIgnoreCase("")){
								dao.updateTurnAroundStatus(bean.getPatientDetailsTbl().getPatientId(),bean.getErEpisode(),"ER CheckOut",Long.parseLong(request.getParameter("transferTatId")));
							}
						}
						
						
						String age = "";
						String gender = "";
						OutPatientToInPatientTransferTbl opToipTbl=null;
						if(epType.equalsIgnoreCase("ipd") && request.getParameter("opVisitId")!=null && !request.getParameter("opVisitId").equals("")){
							PatientDetailsTbl patBean = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(),0,0);
							if(patBean!=null){
								SimpleDateFormat sd = new SimpleDateFormat(util.getDateFormat());
								String str = util.convertDatetoAge(sd.format(patBean.getDob()));
								String[] splited = str.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									age = (splited[0]+" "+splited[1]);
								}
								gender = patBean.getMasterGenderTbl().getGenderDesc();
								opToipTbl	=new OutPatientToInPatientTransferTbl();
								opToipTbl.setPatientId(bean.getPatientDetailsTbl().getPatientId());
								opToipTbl.setPatientFullName(request.getParameter("patientName"));
								if(request.getParameter("opVisitId")!=null && !request.getParameter("opVisitId").equals("")){
									opToipTbl.setOpVisitId(request.getParameter("opVisitId"));
								}
								opToipTbl.setIpVisitId(id);
								opToipTbl.setGeneratedBy(genBy);
								opToipTbl.setGeneratedDate(date);
								opToipTbl.setGeneratedTime(bean.getGeneratedTime());
								//opToipTbl.setMasterLocationTbl(bean.getMasterLocationTbl());
								opToipTbl.setMasterGenderTbl(patBean.getMasterGenderTbl());
								opToipTbl.setDob(patBean.getDob());
								opToipTbl.setMasterDepartmentTbl(bean.getMasterDepartmentTbl());
								opToipTbl.setOpVitalFlag((byte)0);
								util.save(opToipTbl);
								EpisodeDetailsTbl edt = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("opVisitId"), 0, 0l);
								edt.setStatus("close");
								util.update(edt);
								bean.setOutPatientToInPatientTransferTbl(opToipTbl);
								util.update(bean);
							}
						}
						else if (epType.equalsIgnoreCase("ipd")){
							PatientDetailsTbl patBean = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(),0,0);
							if(patBean!=null){
								SimpleDateFormat sd = new SimpleDateFormat(util.getDateFormat());
								String str = util.convertDatetoAge(sd.format(patBean.getDob()));
								String[] splited = str.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									age = (splited[0]+" "+splited[1]);
								}
								gender = patBean.getMasterGenderTbl().getGenderDesc();
							}
						}
						request.setAttribute("status","Episode created successfully with EpisodeId : "+id);
					  	String	fullName="";
					   	String  docName = "";
						String currentBedAndRoomName = "";
		            	if(id!= null ) {
		            			if(bedBookingId!=null && !bedBookingId.equals("")){
		            				 bbt = (BookBedTbl)util.getObject("BookBedTbl", "bookingId", bedBookingId, 0, 0l);
			            			if(bbt!=null){
			            				fullName = util.getPatientFullName(bbt.getPatientDetailsTbl());
			            				currentBedAndRoomName = bbt.getMasterBedTbl().getBedName()+"/"+bbt.getMasterRateTypeTbl().getRateTypeDesc();
			            				if(bbt.getEmpDetailsTbl()!=null){
			            					if(bbt.getEmpDetailsTbl().getFirstName()!=null && !bbt.getEmpDetailsTbl().getFirstName().equals("")){
			    		            			docName         = bbt.getEmpDetailsTbl().getFirstName();
			    		            		}
			    		            		if(bbt.getEmpDetailsTbl().getMiddleName()!=null && !bbt.getEmpDetailsTbl().getMiddleName().equals("")){
			    		            			docName= docName+" "+bbt.getEmpDetailsTbl().getMiddleName();
			    		            		}
			    		            		if(bbt.getEmpDetailsTbl().getLastName()!=null && !bbt.getEmpDetailsTbl().getLastName().equals("")){
			    		            			docName= docName+" "+bbt.getEmpDetailsTbl().getLastName();
			    		            		}

			            					if(bbt.getEmpDetailsTbl().getEmergencyNo()!=null){
			            						mobile			=	bbt.getEmpDetailsTbl().getEmergencyNo().toString();
			            					}
			            				}
			            			}
			            			java.util.Date	resultDate	=		new java.util.Date(System.currentTimeMillis());
									message ="Dear Dr " + docName+",Patient "+fullName+" admitted under you on "+sdf.format(resultDate)+" at "+currentBedAndRoomName;
								   	String[]  numbers  = {"8584022023","9748770596","8584830829","8584022013","9339297141","9733741924","9903965525","9831535223"};
								   	if(!epType.equals("dac")){
								   	 for(String st: numbers){
								   		String tempId="1707160128213642750";
							   	    	 util.smsMethod3(st, message,tempId);
							   	     }	
							   	     
				            		if(mobile!=null && !mobile.equals("") && !mobile.equals("0")){
				            			String tempId="1707160128213642750";
				            			util.smsMethod3(mobile, message,tempId);
				            		}
								   	}
								   	//added for cardiology and ctvs
								 	message ="Dear Dr " + docName+",Patient "+fullName+" admitted under you on "+sdf.format(resultDate)+" at "+currentBedAndRoomName;
								   	String[]  numbers1  = {"7980424754"};
								   	if(bean!=null && bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null &&  bean.getMasterDepartmentTbl().getDeptId()==1104 || bean.getMasterDepartmentTbl().getDeptId()==1012){
								   	 for(String st: numbers1){
								   		String tempId="1707160128213642750";
							   	    	 util.smsMethod3(st, message,tempId);
							   	     }
								   	}
								   	
								  //added for admitted under Dr. JAYANTA DUTTA. (MD Medicine) 
								   	message ="Dear Dr " + docName+",Patient "+fullName+" admitted under you on "+sdf.format(resultDate)+" at "+currentBedAndRoomName;
								   	String[]  numbers2  = {"9830180518"};
								   	if(bean!=null && bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null && bean.getEmpDetailsTbl().getEmployeeId()==1039){
								   	 for(String st: numbers2){
								   		String tempId="1707160128213642750";
							   	    	 util.smsMethod3(st, message,tempId);
							   	     }
								   	}else{
								   	}
		            			}
						}
		            	
		            	BookBedTbl bbt1	= (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", bean.getPatientDetailsTbl().getPatientId().toString(),"episodeDetailsTbl.episodeId", bean.getEpisodeId().toString());
						request.setAttribute("PayDivPatientId",bean.getPatientDetailsTbl().getPatientId());
						String bedName = "";
						Date date1 = null; 
						if(bbt1!=null){
						 bedName = bbt1.getMasterBedTbl().getBedName();
						 date1 = bbt1.getGeneratedDate();
						}
						request.setAttribute("bedName",bedName);
						request.setAttribute("DateOfAdmission",date1);
						request.setAttribute("PateintFullName",patientFullName);
						request.setAttribute("episodeId",id);
						request.setAttribute("PayDivEpisodeId",id);
						request.setAttribute("procedureId",procedureId);
						request.setAttribute("procDocId",procDocId);
						request.setAttribute("patAge", age);
						request.setAttribute("patGender",gender);
						if(bean.getPatientDetailsTbl().getPatientId()!=null){
							EpisodeDetailsTbl patt	= (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", bean.getEpisodeId().toString(),"status", "open");
							if(patt!=null){
								request.setAttribute("episodeBean1",patt);
							String docName1 = util.getDoctorFullNameWithoutQualification(patt.getEmpDetailsTbl());
								request.setAttribute("doctName",docName1);
							}
						}
						
						if(bean.getMasterVisitTypeTbl()!=null){
							request.setAttribute("visitType",bean.getMasterVisitTypeTbl().getVisitTypeId());
						}
						return mapping.findForward("success");
					}else{
						request.setAttribute("status","Failed To Create Episode");
					}
				}else{
					request.setAttribute("epEpisode", "epEpisode");	
					request.setAttribute("status","Emergency Encounter payment is pending.Please create IP encounter from Emergency to IP conversion worklist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("failure");
	}

	public ActionForward updateEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		try{
			if(tp.isTokenValid(request,true)) {
				EpisodeDetailsTbl bean				=  	(EpisodeDetailsTbl) form;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				MasterDepartmentTbl deptAdmiting	= 	null;
				MasterDepartmentTbl deptAttending	= 	null;
				MasterDepartmentTbl deptPrimary		= 	null;
				EmpDetailsTbl empAdmiting 			=	null;
				EmpDetailsTbl empAttending 			=	null;
				EmpDetailsTbl empPrimary 			=	null;
				MasterReferralSourceTbl refSource	=	null; 
				EmpDetailsTbl empReferralSource		=	null;
				String patientFullName				=	"";
				String procedureId                  =   "";
				String procDocId                    =   "";
				MasterRateTypeTbl rateType			=	null;
				ShedulingDetailsTbl schedule		=	null;
				MasterCampLocationTbl mclt          =   null;
				String patDivDocFullName			=	"";
				HttpSession session			        =	request.getSession(false);
				UserProfilesTbl user		        =	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				        =	user.getUserName()+"-";
				String userBy				        =	"";
				
				request.setAttribute("episodeType",request.getParameter("episodeType"));
				MasterMedicalDisciplineTbl mediclDesc=null;
				if(user.getEmpDetailsTbl()!=null){
					genBy = util.getDoctorFullName(user.getEmpDetailsTbl());
					userBy = util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				
				if(request.getParameter("remarksInput") != null && !request.getParameter("remarksInput").equals("")) {
					bean.setRemarks(request.getParameter("remarksInput"));
		     	}
				bean.setUserProfilesTbl1(user);
				bean.setImageLinked("false");
				bean.setWellnessLinked("false");
				bean.setOpConsultLinked("false");
				bean.setDischargeSummaryLinked("false");
				bean.setPrescriptionLinked("false");
				bean.setInvoiceLinked("false");
				if(request.getParameter("episodeId") != null && !request.getParameter("episodeId").equals("")) {
					bean.setEpisodeId(request.getParameter("episodeId"));
					
				}else{
					bean.setEpisodeId(null);
					
				}
				if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
					if(request.getParameter("schedulingId") != null && !request.getParameter("schedulingId").equals("")) {
						schedule 	=	new ShedulingDetailsTbl();
						schedule.setShedulingId(request.getParameter("schedulingId") );
					}
					bean.setShedulingDetailsTbl(schedule);
					if(request.getParameter("genBy") != null && !request.getParameter("genBy").equals("")) {
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdfdate.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdf.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("medicalDiscipline") != null && !request.getParameter("medicalDiscipline").equals("")) {
						mediclDesc 	=	new MasterMedicalDisciplineTbl();
						mediclDesc.setMedicalDisciplineId(Integer.parseInt(request.getParameter("medicalDiscipline") ));
						bean.setMasterMedicalDisciplineTbl(mediclDesc);
						
					}
					/*if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}*/
					//Attending Doctor
					if(request.getParameter("medicalSpeciality") != null && !request.getParameter("medicalSpeciality").equals("")) {
						deptAttending 	=	new MasterDepartmentTbl();
						deptAttending.setDeptId(Integer.parseInt(request.getParameter("medicalSpeciality") ));
					}else if(request.getParameter("deptIdAtdHC") != null && !request.getParameter("deptIdAtdHC").equals("")) {
						deptAttending 	=	new MasterDepartmentTbl();
						deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptIdAtdHC") ));
					}
					if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
						empAttending 		=	 new EmpDetailsTbl();
						empAttending.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					}else if(request.getParameter("doctorAtdHC") != null && !request.getParameter("doctorAtdHC").equals("")) {
						empAttending 		=	 new EmpDetailsTbl();
						empAttending.setEmployeeId(Long.parseLong(request.getParameter("doctorAtdHC")));
					}
					bean.setEmpDetailsTbl(empAttending);
					bean.setMasterDepartmentTbl(deptAttending);
					
					//Admiting Doctor
					if(request.getParameter("medicalSpeciality") != null && !request.getParameter("medicalSpeciality").equals("")) {
						deptAdmiting 	=	new MasterDepartmentTbl();
						deptAdmiting.setDeptId(Integer.parseInt(request.getParameter("medicalSpeciality") ));
					}
					bean.setMasterDepartmentTblAdmitingDoctor(deptAdmiting);
					if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
						empAdmiting 		=	 new EmpDetailsTbl();
						empAdmiting.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					}
					bean.setEmpDetailsTblAdmitingDoctor(empAdmiting);
					
					//if condition i need to write for doctor checking
					//Primary Doctor
					if(request.getParameter("medicalSpeciality") != null && !request.getParameter("medicalSpeciality").equals("")) {
						deptPrimary 	=	new MasterDepartmentTbl();
						deptPrimary.setDeptId(Integer.parseInt(request.getParameter("medicalSpeciality") ));
					}
					bean.setMasterDepartmentTblForPrimaryDoctor(deptPrimary);
					if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
						empPrimary 		=	 new EmpDetailsTbl();
						empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					}
					bean.setPrimaryEmpDetailsTbl(empPrimary);
					
					
					if(request.getParameter("patientName") != null && !request.getParameter("patientName").equals("")) {
						patientFullName	=	request.getParameter("patientName");
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat.setPatientId(request.getParameter("patientId"));
					}
					bean.setPatientDetailsTbl(pat);
					if(request.getParameter("referrelSourceId") != null && !request.getParameter("referrelSourceId").equals("")) {
						refSource 	=	new MasterReferralSourceTbl();
						refSource.setReferralSourceId(Integer.parseInt(request.getParameter("referrelSourceId") ));
					}
					bean.setMasterReferralSourceTbl(refSource);
					if(request.getParameter("referrelSourceDocId") != null && !request.getParameter("referrelSourceDocId").equals("") && !request.getParameter("referrelSourceDocId").equals("1")) {
						empReferralSource 	=	new EmpDetailsTbl();
						empReferralSource.setEmployeeId(Long.parseLong(request.getParameter("referrelSourceDocId") ));
					}
					bean.setEmpDetailsTblReferralSourceDoctor(empReferralSource);
					//referal dcotrs
					if(request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")) {
						bean.setRefDoctor(request.getParameter("refDoctor"));
					}else if (request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")){
						bean.setRefDoctor(request.getParameter("refDoctor"));
					}
					/*if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}*/
					if((request.getParameter("referrelSourceId")).equals("1002")) {
					if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
						bean.setRefHospital(request.getParameter("refDoctorNotAuto"));
					}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
						bean.setRefHospital(request.getParameter("refDoctorNotAuto"));
					}
					bean.setRefDoctor("");
					}else{
					if(request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")) {
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}else if (request.getParameter("refDoctorNotAuto") != null && !request.getParameter("refDoctorNotAuto").equals("")){
						bean.setRefDoctor(request.getParameter("refDoctorNotAuto"));
					}
					bean.setRefHospital("");
					}
					//added by sagr for referal doc id
					if(request.getParameter("ref") != null && !request.getParameter("ref").equals("") ) {
						empReferralSource 	=	new EmpDetailsTbl();
						empReferralSource.setEmployeeId(Long.parseLong(request.getParameter("ref") ));
					}
					bean.setEmpDetailsTblReferralSourceDoctor(empReferralSource);
					if(request.getParameter("rateTypeIdEpisode") != null && !request.getParameter("rateTypeIdEpisode").equals("")) {
						rateType 	=	new MasterRateTypeTbl();
						rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeIdEpisode") ));
					}
					if(request.getParameter("campLocation") != null && !request.getParameter("campLocation").equals("")) {
						mclt 	=	new MasterCampLocationTbl();
						mclt.setCampId((Integer.parseInt(request.getParameter("campLocation"))));
					}
					bean.setMasterCampLocationTbl(mclt);
					MasterVisitTypeTbl visit	=	null;
					if(request.getParameter("visitId") != null && !request.getParameter("visitId").equals("")) {
						visit 		=	 new MasterVisitTypeTbl();
						visit.setVisitTypeId(Integer.parseInt(request.getParameter("visitId")));
					}
					bean.setMasterVisitTypeTbl(visit);
					MasterReasonForVisitTbl reason	=	null;
					if(request.getParameter("reasonForVisitId") != null && !request.getParameter("reasonForVisitId").equals("")) {
						reason 		=	 new MasterReasonForVisitTbl();
						reason.setReasonForVisitId(Integer.parseInt(request.getParameter("reasonForVisitId")));
					}
					bean.setMasterReasonForVisitTbl(reason);
					
					
					 if(request.getParameter("vegNonType") != null && request.getParameter("vegNonType").equalsIgnoreCase("Vegetarian")) {  
						 bean.setIsVegetarian("1"); 
					 }else if(request.getParameter("vegNonType") != null && request.getParameter("vegNonType").equalsIgnoreCase("NonVeg")) { 
						 bean.setIsVegetarian("0");  
					}else{   
						 bean.setIsVegetarian("2");  
						   }  
					
					
					if(request.getParameter("unassignedPrctitioner") != null && !request.getParameter("unassignedPrctitioner").equals("")) {
						bean.setUnassignedPractitioner((byte)1);
					}else{
						bean.setUnassignedPractitioner((byte)0);
					}
					if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
						bean.setRemarks(request.getParameter("remarks"));
			     	}
					
					//visitDate 
					if(request.getParameter("visitDate") != null && !request.getParameter("visitDate").equals("")){
						bean.setErVisitDateTime(sdf.parse(request.getParameter("visitDate")));
					}
					MasterCountryTbl country	=	null;
					if(request.getParameter("permanentCountry") != null && !request.getParameter("permanentCountry").equals("")) {
						country 		=	 new MasterCountryTbl();
						country.setCountryId(Integer.parseInt(request.getParameter("permanentCountry")));
					}
					bean.setErmasterCountryTbl(country);
					MasterStateTbl state	=	null;
					if(request.getParameter("permanentState") != null && !request.getParameter("permanentState").equals("")) {
						state 		=	 new MasterStateTbl();
						state.setStateId(Integer.parseInt(request.getParameter("permanentState")));
					}
					bean.setMasterStateTbl(state);
					MasterDistrictTbl dist	=	null;
					if(request.getParameter("cityId") != null && !request.getParameter("cityId").equals("")) {
						dist 		=	 new MasterDistrictTbl();
						dist.setDistrictId(Integer.parseInt(request.getParameter("cityId")));
					}
					bean.setErmasterDistrictTbl(dist);
					MasterRelationTbl relation	=	null;
					if(request.getParameter("relationId") != null && !request.getParameter("relationId").equals("")) {
						relation 		=	 new MasterRelationTbl();
						relation.setRelationId(Integer.parseInt(request.getParameter("relationId")));
					}
					bean.setMasterRelationTbl(relation);
					MasterErAccompanyTbl accCmpy	=	null;
					if(request.getParameter("accompaniedId") != null && !request.getParameter("accompaniedId").equals("")) {
						accCmpy 		=	 new MasterErAccompanyTbl();
						accCmpy.setErAccompanyId(Integer.parseInt(request.getParameter("accompaniedId")));
					}
					bean.setMasterErAccompanyTbl(accCmpy);
					if(request.getParameter("erIsDisaster") != null && !request.getParameter("erIsDisaster").equals("")) {
						bean.setErIsDisaster((byte)1);
					}else{
						bean.setErIsDisaster((byte)0);
					}
					MasterErDisasterTypeTbl disaster	=	null;
					if(request.getParameter("erIsDisaster") != null && !request.getParameter("erIsDisaster").equals("")) {
						bean.setErIsDisaster((byte)1);
					}else{
						bean.setErIsDisaster((byte)0);
					}
					if(request.getParameter("disasterTypeId") != null && !request.getParameter("disasterTypeId").equals("")) {
						disaster 		=	 new MasterErDisasterTypeTbl();
						disaster.setErDisasterTypeId(Integer.parseInt(request.getParameter("disasterTypeId")));
					}
					bean.setMasterErDisasterTypeTbl(disaster);
					if(request.getParameter("vip") != null && request.getParameter("vip").equalsIgnoreCase("Yes")) {
						bean.setIsVip((byte)1);
					}else{
						bean.setIsVip((byte)0);
					}
					MasterEpisodePatientTypeTbl mept=null;
					if(request.getParameter("patientType") != null && !request.getParameter("patientType").equals("")) {
						mept 		=	 new MasterEpisodePatientTypeTbl();
						mept.setEpisodeTypeId(Integer.parseInt(request.getParameter("patientType")));
					}
					bean.setMasterEpisodePatientTypeTbl(mept);

					Date date				=	new Date();
					int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
					Date serverDate = new Date(System.currentTimeMillis());
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDate(serverDate);
			    	if(request.getParameter("tag") != null && request.getParameter("tag").equalsIgnoreCase("on")) {
			    		bean.setTag(true);
					} else {
						bean.setTag(false);
					}
					String epType			=	bean.getEpisodeType();
					bean.setStatus("open");
					//added by sagar for setting  rmo charnock if ref doc is null.
				
					//Other Referral added by Aswini 
					if(request.getParameter("gpReferal")!=null && !request.getParameter("gpReferal").equals("")){
						bean.setGpReferral(request.getParameter("gpReferal"));
					}
					if(request.getParameter("otherReferal")!=null && !request.getParameter("otherReferal").equals("")){
						bean.setOtherReferral(request.getParameter("otherReferal"));
					}
					if(request.getParameter("buddyName")!=null && !request.getParameter("buddyName").equals("")){
						bean.setBuddyName(request.getParameter("buddyName"));
					}
					if(request.getParameter("paymentModeId")!=null && !request.getParameter("paymentModeId").equals("")){
						bean.setPaymentMode(request.getParameter("paymentModeId"));
					}
					//ended by Aswini
					if(request.getParameter("dayCareHeading")!=null && !request.getParameter("dayCareHeading").equals("")){
						bean.setDayCareType(request.getParameter("dayCareHeading"));
					}
					//Added By Ashok to remove tokenNo when docter gets cancel
					int totRows1			=	0;
					if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")) {
						totRows1					=	Integer.parseInt(request.getParameter("serviceTblLength"));
					}
					//long	values1								=dao.getTokenProcess1(Long.parseLong(request.getParameter("consultingDoctor")),util.getCurrentServerDate(),epType);
					long values1 = 0L;
					try {
					    String consultingDoctorStr = request.getParameter("consultingDoctor");
					    if (consultingDoctorStr != null && !consultingDoctorStr.trim().isEmpty()) {
					        long consultingDoctorId = Long.parseLong(consultingDoctorStr.trim());
					        values1 = dao.getTokenProcess1(consultingDoctorId, util.getCurrentServerDate(), epType);
					    } else {
					        System.out.println("Consulting doctor ID is missing");
					    }
					} catch (NumberFormatException e) {
					    System.out.println("Invalid consultingDoctor ID: " + e.getMessage());
					}
					for(int i=1;i<=totRows1;i++) 
					{
						if(i==1) 
						{
							if(request.getParameter("txtRow1"+i) != null) 
							{
								bean.setTokenNo(values1);
							}
						}
					}
					EpisodePayerPlanTbl payer=util.getActivePayerPlanForPatient(bean.getPatientDetailsTbl().getPatientId(), bean.getEpisodeId());
					boolean updateFlag		=	util.update(bean);
					int totRows			=	0;
					int qtyRows			=	0;
					String orderId		=	"";
					if(updateFlag) {
						if(!epType.equals("emg"))  {
							orderId 			= 	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						}
						if(request.getParameter("payerTblLength")!=null && !request.getParameter("payerTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("payerTblLength"));
						}
						for(int i=1;i<=totRows;i++) {
							EpisodePayerPlanTbl payerVO 			= 	new EpisodePayerPlanTbl();
							MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
							mpp.setCustomerSpCode(request.getParameter("payerPlan"+i));
							payerVO.setMsCustomerSpTbl(mpp);
							
							MsCustomerSpTbl mpt 				= 	new MsCustomerSpTbl();
							mpt.setCustomerSpCode(request.getParameter("payerTarrif"+i));
							payerVO.setMsCustomerSpTblByTariff(mpt);
							
							MasterPayerInsuranceTbl ins		=	null;
							if(request.getParameter("insuranceComp"+i)!=null && !request.getParameter("insuranceComp"+i).equals("")){
								ins	=	new MasterPayerInsuranceTbl();
								ins.setPayerInsuranceCode(request.getParameter("insuranceComp"+i));
							}
							payerVO.setMasterPayerInsuranceTbl(ins);
							
							if(request.getParameter("customerGroup"+i)!=null && !request.getParameter("customerGroup"+i).equals("")){
								payerVO.setCustomerGroup(request.getParameter("customerGroup"+i));
							}else{
								payerVO.setCustomerGroup(null);
							}
							if(request.getParameter("policyNo"+i)!=null && !request.getParameter("policyNo"+i).equals("")){
								payerVO.setPolicyNo(request.getParameter("policyNo"+i));
							}else{
								payerVO.setPolicyNo("   ");
							}
							if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
								payerVO.setRank(request.getParameter("rank"+i));
							}
							if(request.getParameter("alNo"+i)!=null && !request.getParameter("alNo"+i).equals("")){
								payerVO.setAlNo(request.getParameter("alNo"+i));
							}
							if(request.getParameter("creditLimit"+i)!=null && !request.getParameter("creditLimit"+i).equals("")){
								payerVO.setCreditLimit(Double.parseDouble(request.getParameter("creditLimit"+i)));
							}else{
								payerVO.setCreditLimit(0.00);
							}
							if(request.getParameter("validUpto"+i)!=null && !request.getParameter("validUpto"+i).equals("")){
								Date validUpto	=	util.convertStringToDateFormat(request.getParameter("validUpto"+i));
								payerVO.setValidUpto(validUpto);
							}else{
								payerVO.setValidUpto(null);
							}
							if(request.getParameter("primaryInsurer"+i)!=null && !request.getParameter("primaryInsurer"+i).equals("")){
								payerVO.setPrimaryInsurer(request.getParameter("primaryInsurer"+i));
							}else{
								payerVO.setPrimaryInsurer("-");
							}
							payerVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							payerVO.setEpisodeDetailsTbl(bean);
							if(request.getParameter("payerCheck"+i) != null && request.getParameter("payerCheck"+i).equalsIgnoreCase("on")) {
								payerVO.setActivePayer("1");
							}else{
								payerVO.setActivePayer("0");
							}
							if(epType.equals("emg") || epType.equals("ipd") || epType.equals("dac")){
								if(request.getParameter("rateTypeForBookBeds")!=null && !request.getParameter("rateTypeForBookBeds").equals("")){
									rateType	=	new MasterRateTypeTbl();
									rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeForBookBeds")));
								}
							}
							payerVO.setMasterRateTypeTbl(rateType);
							
							if(request.getParameter("episodePayerPlan"+i)!=null && !request.getParameter("episodePayerPlan"+i).equals("")){
								payerVO.setEpisodePayerPlanId(Integer.parseInt(request.getParameter("episodePayerPlan"+i)));
								util.update(payerVO);
							}else{
								dao.save(payerVO);
							}
							
							
						}
						//Sandeep Code starts--adding this for Emg because of episode id not updated in BookBed and TurnAroungNursetbl sometimes
						if(request.getParameter("bedBookingId") != null && !request.getParameter("bedBookingId").equals("")) {
							String bedBookingId 	=	request.getParameter("bedBookingId");
							dao.updateBedDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeId(),bedBookingId);
							TurnAroundNurseTbl turn = (TurnAroundNurseTbl)util.getObjectWithTwoConditions("TurnAroundNurseTbl", "patientDetailsTbl.patientId", bean.getPatientDetailsTbl().getPatientId(), "status", "Bed Assigned");
							if(turn!=null){
								turn.setEpisodeDetailsTbl(bean);
								util.update(turn);
							}
						}
						//End Sandeep code
						if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("serviceTblLength"));
						}
						for(int i=1;i<=totRows;i++) {
							EpisodeServiceRenderedTbl orderVO 			= 	new EpisodeServiceRenderedTbl();
							if(request.getParameter("txtRow1"+i) != null && request.getParameter("txtRow1"+i).equalsIgnoreCase("on")) {
								if(request.getParameter("serviceQuantity"+i) != null && !request.getParameter("serviceQuantity"+i).equals("")) {
									qtyRows	=	Integer.parseInt(request.getParameter("serviceQuantity"+i));
								}
								for(int j=1;j<=qtyRows;j++) {
									MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
									if(request.getParameter("serviceGroupID"+i) != null && !request.getParameter("serviceGroupID"+i).equals("")) {
										String serviceGrp 	= 	request.getParameter("serviceGroupID"+i);
										msm.setMaterialGroupSpId(Long.parseLong(serviceGrp.trim()));
										orderVO.setMasterMaterialGroupSpTbl(msm);
										
									}
									orderVO.setBomId(0);
									MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
									if(request.getParameter("serviceDepartmentID"+i) != null && !request.getParameter("serviceDepartmentID"+i).equals("") && !request.getParameter("serviceDepartmentID"+i).equalsIgnoreCase("undefined")) {
										dept.setDeptId(Integer.parseInt(request.getParameter("serviceDepartmentID"+i)));
										orderVO.setMasterDepartmentTbl(dept);
									}
									MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
									if(request.getParameter("serviceItemID"+i) != null && !request.getParameter("serviceItemID"+i).equals("")) {
										service.setMaterialServiceSpId(request.getParameter("serviceItemID"+i));
										orderVO.setMsMatServiceHeaderSpTbl(service);
									}
									if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("")) {
										orderVO.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
									} else {
										orderVO.setServicePrice(0d);
									}
									if(request.getParameter("serviceAlias"+i) != null && !request.getParameter("serviceAlias"+i).equals("")) {
										orderVO.setServiceAlias(request.getParameter("serviceAlias"+i));
									}
									if(request.getParameter("serviceCode"+i) != null && !request.getParameter("serviceCode"+i).equals("")) {
										orderVO.setServiceCode(request.getParameter("serviceCode"+i));
									}
									orderVO.setQuantity(1);
									orderVO.setDeleteFlag((byte)1);
									orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
									orderVO.setEpisodeDetailsTbl(bean);
									MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
									if(request.getParameter("payerLineID"+i) != null && !request.getParameter("payerLineID"+i).equals("")) {
										mpp.setCustomerSpCode(request.getParameter("payerLineID"+i));
										orderVO.setMsCustomerSpTbl(mpp);
									}
									orderVO.setServiceAvail((byte)0);
									orderVO.setCaptureFrom("Episode");
									orderVO.setProcessId(bean.getEpisodeId());
									orderVO.setGeneratedBy(bean.getGeneratedBy());
									orderVO.setGeneratedDate(bean.getGeneratedDate());
									orderVO.setGeneratedTime(bean.getGeneratedTime());
									orderVO.setServiceStatus((byte)0);
									orderVO.setIsCompletelyPaid((byte)0);
									
									if(request.getParameter("servicePriority"+i) != null && request.getParameter("servicePriority"+i).equalsIgnoreCase("on")) {
										orderVO.setPriority((byte)1);
									} else {
										orderVO.setPriority((byte)0);
									}
									orderVO.setConfirmedQty(0);
									orderVO.setDiscountFlag((byte)0);
									orderVO.setPaymentFlag((byte)0);
									orderVO.setAuthorizeFlag((byte)0);
									//added code for refundFlag
									orderVO.setRefundFlag((byte)0);
									orderVO.setAbhaLinked("false");
									orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
									if(request.getParameter("serviceRenderedIdOpd"+i) != null && !request.getParameter("serviceRenderedIdOpd"+i).equals("")){
										dao.updateStatWhileUpdate(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),orderVO.getPriority());
									}else{
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										orderVO.setGeneratedDate(serverDate);
										orderVO.setGeneratedTime(serverDate);
										dao.save(orderVO);
										
									}
								}
							}else{
								String cancelReason	=	"";
								if(request.getParameter("reasonForCancelSer"+i) != null && !request.getParameter("reasonForCancelSer"+i).equals("")) {
									cancelReason 	=	request.getParameter("reasonForCancelSer"+i);
								}
								if(!"ipd,dac".contains(bean.getEpisodeType()) && request.getParameter("serviceRenderedIdOpd"+i) != null && !request.getParameter("serviceRenderedIdOpd"+i).equals("")){
									ArrayList authList = dao.getAuthorisedDetails(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)));
									PaymentDAO paymentDao = new PaymentDAO();
									if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
								 	}else{
								 	}
									ArrayList dgList = new ArrayList();
									int patPayGlAccCode = paymentDao.getGlAccountFromPaymentMode(1001);//cash
									Integer patCategoryId = paymentDao.getPatientCategory(request.getParameter("patientId"));
									Double discAmt = dao.getDiscountAmt(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)));
									if(authList!=null && authList.size()>0){
										Iterator it = authList.iterator();
										while (it.hasNext()) {
											PaymentInvoiceVO paymentBean = new PaymentInvoiceVO();
											EpisodeServiceRenderedTbl epBean = (EpisodeServiceRenderedTbl) it.next();
											if(epBean.getInvoiceSpNo()!=null){
											}
											String materialId = "";
											paymentBean.setPatientId(epBean.getPatientDetailsTbl().getPatientId());
											paymentBean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
											paymentBean.setGenerateDate(resultdate);
											if(discAmt!=null){
												paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity()-discAmt);
												paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
												paymentBean.setDisAmount(discAmt);
												paymentBean.setDisByService(discAmt);
											}else{
												paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity());
												paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
												paymentBean.setDisAmount(0.00);
												paymentBean.setDisByService(0.00);
											}
											materialId	=	epBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
											String pcenter				=	paymentDao.getProfitCenter(materialId);
											String deptDesc				=	paymentDao.getDepartmentDesc(materialId);
											paymentBean.setProfitCenterByItem(pcenter);
											paymentBean.setDeptDesc(deptDesc);
											paymentBean.setGlAccount(patPayGlAccCode);
											paymentBean.setPatientCategoryCode(patCategoryId);
											paymentBean.setUserName(userBy);
											paymentBean.setMaterialId(materialId);
											paymentBean.setEpisodeId(bean.getEpisodeId());
											dgList.add(paymentBean);
											
											dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
										}
									}else{
										dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
									}
								}else{
									if(request.getParameter("serviceRenderedIdOpd"+i) != null && !request.getParameter("serviceRenderedIdOpd"+i).equals("")){
										dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
									}	
								}
							}
						}
						if(epType.equalsIgnoreCase("proc")) {
							int procedureRows			=	0;
							//For generating consent forms adding material ids to list
							ArrayList prlist	=	new ArrayList();
							prlist.add("PROC000002");//For Endoscopy
							prlist.add("PROC000003");//For Bronchoscopy
							prlist.add("PROC000004");//For Dialysis
							
							if(request.getParameter("procedureServiceTblLength")!=null &&  !request.getParameter("procedureServiceTblLength").equals("")) {
								procedureRows					=	Integer.parseInt(request.getParameter("procedureServiceTblLength"));
							}
							for(int i=1;i<=procedureRows;i++) {
								EpisodeServiceRenderedTbl orderVO 			= 	new EpisodeServiceRenderedTbl();
								if(request.getParameter("ptxtRow1"+i) != null && request.getParameter("ptxtRow1"+i).equalsIgnoreCase("on")) {
									if(request.getParameter("pserviceQuantity"+i) != null && !request.getParameter("pserviceQuantity"+i).equals("")) {
										qtyRows	=	Integer.parseInt(request.getParameter("pserviceQuantity"+i));
									}
									
									if(request.getParameter("pserviceItemID"+i) != null && !request.getParameter("pserviceItemID"+i).equals("") && prlist.contains(request.getParameter("pserviceItemID"+i))) { 
										procedureId =  request.getParameter("pserviceItemID"+i);
									}
									if(request.getParameter("procedureDoctorId") != null && !request.getParameter("procedureDoctorId").equals("")) { 
										procDocId = request.getParameter("procedureDoctorId") ;
									}
									for(int j=1;j<=qtyRows;j++) {
										MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
										if(request.getParameter("pserviceGroupID"+i) != null && !request.getParameter("pserviceGroupID"+i).equals("")) {
											String serviceGrp 	= 	request.getParameter("pserviceGroupID"+i);
											msm.setMaterialGroupSpId(Long.parseLong(request.getParameter(serviceGrp)));
											orderVO.setMasterMaterialGroupSpTbl(msm);
										}
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
										if(request.getParameter("pserviceDepartmentID"+i) != null && !request.getParameter("pserviceDepartmentID"+i).equals("")) {
											dept.setDeptId(Integer.parseInt(request.getParameter("pserviceDepartmentID"+i)));
											orderVO.setMasterDepartmentTbl(dept);
										}
										MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
										
										if(request.getParameter("pserviceItemID"+i) != null && !request.getParameter("pserviceItemID"+i).equals("")) {
											service.setMaterialServiceSpId(request.getParameter("pserviceItemID"+i));
											orderVO.setMsMatServiceHeaderSpTbl(service);
										}
										if(request.getParameter("pservicePrice"+i) != null && !request.getParameter("pservicePrice"+i).equals("")) {
											orderVO.setServicePrice(Double.parseDouble(request.getParameter("pservicePrice"+i)));
										} else {
											orderVO.setServicePrice(0d);
										}
										if(request.getParameter("pserviceAlias"+i) != null && !request.getParameter("pserviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("pserviceAlias"+i));
										}
										if(request.getParameter("pserviceCode"+i) != null && !request.getParameter("pserviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("pserviceCode"+i));
										}
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										if(request.getParameter("ppayerLineID"+i) != null && !request.getParameter("ppayerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("ppayerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										orderVO.setServiceAvail((byte)0);
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										if(request.getParameter("pservicePriority"+i) != null && request.getParameter("pservicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
										} else {
											orderVO.setPriority((byte)0);
										}
										orderVO.setConfirmedQty(0);
										orderVO.setDiscountFlag((byte)0);
										orderVO.setPaymentFlag((byte)1);
										orderVO.setAuthorizeFlag((byte)1);
										//added for refundFlag
										orderVO.setRefundFlag((byte)0);
										orderVO.setAbhaLinked("false");
										EmpDetailsTbl empProcHealthCheck		=	null;
										if(request.getParameter("pdoctorIdForSer"+i) != null && !request.getParameter("pdoctorIdForSer"+i).equals("")) {
											empProcHealthCheck	=	new EmpDetailsTbl();
											empProcHealthCheck.setEmployeeId(Long.parseLong(request.getParameter("pdoctorIdForSer"+i) ));
										}
										orderVO.setEmpDetailsTblForProcHealthCheck(empProcHealthCheck);
										if(request.getParameter("pserviceRenderedId"+i) != null && !request.getParameter("pserviceRenderedId"+i).equals("")){
											dao.updateStatWhileUpdate(Integer.parseInt(request.getParameter("pserviceRenderedId"+i)),orderVO.getPriority());
										}else{
											if(orderId!=null && !orderId.equals("")){
												orderVO.setOrderId(orderId);
											}
											dao.save(orderVO);
											
										}
									}
								}else{
									String cancelReason	=	"";
									if(request.getParameter("preasonForCancelSer"+i) != null && !request.getParameter("preasonForCancelSer"+i).equals("")) {
										cancelReason 	=	request.getParameter("preasonForCancelSer"+i);
									}
									if(request.getParameter("pserviceRenderedId"+i) != null && !request.getParameter("pserviceRenderedId"+i).equals("")){
										ArrayList authList = dao.getAuthorisedDetails(Integer.parseInt(request.getParameter("pserviceRenderedId"+i)));
										Double discAmt = dao.getDiscountAmt(Integer.parseInt(request.getParameter("pserviceRenderedId"+i)));
										PaymentDAO paymentDao = new PaymentDAO();
										ArrayList dgList = new ArrayList();
										int patPayGlAccCode = paymentDao.getGlAccountFromPaymentMode(1001);//cash
										Integer patCategoryId = paymentDao.getPatientCategory(request.getParameter("patientId"));
										if(authList!=null && authList.size()>0){
											Iterator it = authList.iterator();
											while (it.hasNext()) {
												PaymentInvoiceVO paymentBean = new PaymentInvoiceVO();
												EpisodeServiceRenderedTbl epBean = (EpisodeServiceRenderedTbl) it.next();
												if(epBean.getInvoiceSpNo()!=null){
												}
												String materialId = "";
												paymentBean.setPatientId(epBean.getPatientDetailsTbl().getPatientId());
												paymentBean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
												paymentBean.setGenerateDate(resultdate);
												if(discAmt!=null){
													paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity()-discAmt);
													paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
													paymentBean.setDisAmount(discAmt);
													paymentBean.setDisByService(discAmt);
												}else{
													paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity());
													paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
													paymentBean.setDisAmount(0.00);
													paymentBean.setDisByService(0.00);
												}
												materialId	=	epBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												String pcenter				=	paymentDao.getProfitCenter(materialId);
												String deptDesc				=	paymentDao.getDepartmentDesc(materialId);
												paymentBean.setProfitCenterByItem(pcenter);
												paymentBean.setDeptDesc(deptDesc);
												paymentBean.setGlAccount(patPayGlAccCode);
												paymentBean.setPatientCategoryCode(patCategoryId);
												paymentBean.setUserName(userBy);
												paymentBean.setMaterialId(materialId);
												paymentBean.setEpisodeId(bean.getEpisodeId());
												dgList.add(paymentBean);
												
												dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("pserviceRenderedId"+i)),cancelReason,genBy,resultdate);
											}
										 	//SAP hitting
										}else{
											dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("pserviceRenderedId"+i)),cancelReason,genBy,resultdate);
										}
									}
								}
							}
						}
						if(epType.equalsIgnoreCase("hlck")) {
							int healthCheckRows			=	0;
							if(request.getParameter("healthCheckServiceTblLength")!=null &&  !request.getParameter("healthCheckServiceTblLength").equals("")) {
								healthCheckRows					=	Integer.parseInt(request.getParameter("healthCheckServiceTblLength"));
							}
							for(int i=1;i<=healthCheckRows;i++) {
								EpisodeServiceRenderedTbl orderVO 			= 	new EpisodeServiceRenderedTbl();
								if(request.getParameter("htxtRow1"+i) != null && request.getParameter("htxtRow1"+i).equalsIgnoreCase("on")) {
									if(request.getParameter("hserviceQuantity"+i) != null && !request.getParameter("hserviceQuantity"+i).equals("")) {
										qtyRows	=	Integer.parseInt(request.getParameter("hserviceQuantity"+i));
									}
									for(int j=1;j<=qtyRows;j++) {
										MasterMaterialGroupSpTbl msm 	= 	null;
										if(request.getParameter("hserviceGroupID"+i) != null && !request.getParameter("hserviceGroupID"+i).equals("")) {
											msm 	= 	new MasterMaterialGroupSpTbl();
											String serviceGrp 	= 	request.getParameter("hserviceGroupID"+i);
											msm.setMaterialGroupSpId(Long.parseLong(request.getParameter(serviceGrp)));
										}
										orderVO.setMasterMaterialGroupSpTbl(msm);
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	null;
										if(request.getParameter("hserviceDepartmentID"+i) != null && !request.getParameter("hserviceDepartmentID"+i).equals("")) {
											dept 			= 	new MasterDepartmentTbl();
											dept.setDeptId(Integer.parseInt(request.getParameter("hserviceDepartmentID"+i)));
										}
										orderVO.setMasterDepartmentTbl(dept);
										MsMatServiceHeaderSpTbl service 	= 	null;
										if(request.getParameter("hserviceItemID"+i) != null && !request.getParameter("hserviceItemID"+i).equals("")) {
											service							=	new MsMatServiceHeaderSpTbl();
											service.setMaterialServiceSpId(request.getParameter("hserviceItemID"+i));
										}
										orderVO.setMsMatServiceHeaderSpTbl(service);
										if(request.getParameter("hservicePrice"+i) != null && !request.getParameter("hservicePrice"+i).equals("")) {
											orderVO.setServicePrice(Double.parseDouble(request.getParameter("hservicePrice"+i)));
										} else {
											orderVO.setServicePrice(0d);
										}
										if(request.getParameter("hserviceAlias"+i) != null && !request.getParameter("hserviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("hserviceAlias"+i));
										}
										if(request.getParameter("hserviceCode"+i) != null && !request.getParameter("hserviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("hserviceCode"+i));
										}
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										 
										if(request.getParameter("hpayerLineID"+i) != null && !request.getParameter("hpayerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("hpayerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										orderVO.setServiceAvail((byte)0);
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										if(request.getParameter("hservicePriority"+i) != null && request.getParameter("hservicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
										} else {
											orderVO.setPriority((byte)0);
										}
										if(request.getParameter("hprimaryConsult"+i) != null && request.getParameter("hprimaryConsult"+i).equalsIgnoreCase("on")) {
											orderVO.setIsPrimaryConsultant((byte)1);
										} else {
											orderVO.setIsPrimaryConsultant((byte)0);
										}
										orderVO.setConfirmedQty(0);
										orderVO.setDiscountFlag((byte)0);
										orderVO.setPaymentFlag((byte)0);
										orderVO.setAuthorizeFlag((byte)0);
										orderVO.setRefundFlag((byte)0);
										MsMatServiceHeaderSpTbl serviceBom 	= 	null;
										if(request.getParameter("healthPackageIdBOM"+i) != null && !request.getParameter("healthPackageIdBOM"+i).equals("")) {
											serviceBom							=	new MsMatServiceHeaderSpTbl();
											serviceBom.setMaterialServiceSpId(request.getParameter("healthPackageIdBOM"+i));
										}
										orderVO.setMatServiceHeaderSpTblForBOM(serviceBom);
										EmpDetailsTbl empProcHealthCheck		=	null;
										if(request.getParameter("hdoctorIdForSer"+i) != null && !request.getParameter("hdoctorIdForSer"+i).equals("")) {
											empProcHealthCheck	=	new EmpDetailsTbl();
											empProcHealthCheck.setEmployeeId(Long.parseLong(request.getParameter("hdoctorIdForSer"+i) ));
										}
										orderVO.setEmpDetailsTblForProcHealthCheck(empProcHealthCheck);
										boolean ordervoFlag		=	 false;
										if(request.getParameter("hserviceRenderedId"+i) != null && !request.getParameter("hserviceRenderedId"+i).equals("")){
											dao.updateStatWhileUpdate(Integer.parseInt(request.getParameter("hserviceRenderedId"+i)),orderVO.getPriority());
										}else{
											if(orderId!=null && !orderId.equals("")){
												orderVO.setOrderId(orderId);
											}
											orderVO.setGeneratedDate(serverDate);
											orderVO.setGeneratedTime(serverDate);
											orderVO.setAbhaLinked("false");
											ordervoFlag	=	dao.save(orderVO);
											
											if(ordervoFlag){
												if(request.getParameter("hdoctorIdForSer"+i) != null && !request.getParameter("hdoctorIdForSer"+i).equals("")) {
													TurnAroundConsTbl tac	=	new TurnAroundConsTbl();
													EmpDetailsTbl serDoc	=	new EmpDetailsTbl();
													serDoc.setEmployeeId(Long.parseLong(request.getParameter("hdoctorIdForSer"+i)));
													tac.setEmpDetailsTbl(serDoc);
													tac.setEpisodeServiceRenderedTbl(orderVO);
													tac.setPatientDetailsTbl(pat);
													tac.setEpisodeDetailsTbl(bean);
													tac.setAction("Pending");
													tac.setStatus("Pending");
													tac.setMedicalDisciplineId(mediclDesc);
													long number								=	dao.getCurrentDayRunningNumberForConDoc(Long.parseLong(request.getParameter("hdoctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
													tac.setTokenNo(number);
													tac.setGeneratedDate(date);
													dao.save(tac);
												}
											}
										}
									}
								}else{
									String cancelReason	=	"";
									if(request.getParameter("hreasonForCancelSer"+i) != null && !request.getParameter("hreasonForCancelSer"+i).equals("")) {
										cancelReason 	=	request.getParameter("hreasonForCancelSer"+i);
									}
									
									if(request.getParameter("hserviceRenderedId"+i) != null && !request.getParameter("hserviceRenderedId"+i).equals("")){
										
										ArrayList authList = dao.getAuthorisedDetails(Integer.parseInt(request.getParameter("hserviceRenderedId"+i)));
										Double discAmt = dao.getDiscountAmt(Integer.parseInt(request.getParameter("hserviceRenderedId"+i)));
										PaymentDAO paymentDao = new PaymentDAO();
										ArrayList dgList = new ArrayList();
										int patPayGlAccCode = paymentDao.getGlAccountFromPaymentMode(1001);//cash
										Integer patCategoryId = paymentDao.getPatientCategory(request.getParameter("patientId"));
										
										if(authList!=null && authList.size()>0){
											Iterator it = authList.iterator();
											while (it.hasNext()) {
												PaymentInvoiceVO paymentBean = new PaymentInvoiceVO();
												EpisodeServiceRenderedTbl epBean = (EpisodeServiceRenderedTbl) it.next();
												if(epBean.getInvoiceSpNo()!=null){
												}
												String materialId = "";
												paymentBean.setPatientId(epBean.getPatientDetailsTbl().getPatientId());
												paymentBean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
												paymentBean.setGenerateDate(resultdate);
												if(discAmt!=null){
													paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity()-discAmt);
													paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
													paymentBean.setDisAmount(discAmt);
													paymentBean.setDisByService(discAmt);
												}else{
													paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity());
													paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
													paymentBean.setDisAmount(0.00);
													paymentBean.setDisByService(0.00);
												}
												materialId	=	epBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												String pcenter				=	paymentDao.getProfitCenter(materialId);
												String deptDesc				=	paymentDao.getDepartmentDesc(materialId);
												paymentBean.setProfitCenterByItem(pcenter);
												paymentBean.setDeptDesc(deptDesc);
												paymentBean.setGlAccount(patPayGlAccCode);
												paymentBean.setPatientCategoryCode(patCategoryId);
												paymentBean.setUserName(userBy);
												paymentBean.setMaterialId(materialId);
												paymentBean.setEpisodeId(bean.getEpisodeId());
												dgList.add(paymentBean);
											}
											boolean cancelFlag	= false ;
											if(request.getParameter("healthPackageIdBOM"+i) != null && !request.getParameter("healthPackageIdBOM"+i).equals("")){
												
												cancelFlag	=	dao.cancelServiceForHlthCheck(request.getParameter("patientId"),request.getParameter("episodeId"),request.getParameter("healthPackageIdBOM"+i),request.getParameter("hserviceRenderedId"+i)+"DG",genBy);
											}else{
												dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
											}
											
											if(cancelFlag){
												
											}
										 	//SAP hitting
										 	
										}else{
											if(request.getParameter("healthPackageIdBOM"+i) != null && !request.getParameter("healthPackageIdBOM"+i).equals("")){
											    dao.cancelServiceForHlthCheck(request.getParameter("patientId"),request.getParameter("episodeId"),request.getParameter("healthPackageIdBOM"+i),request.getParameter("hserviceRenderedId"+i)+"DG",genBy);
											}else{
												dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("hserviceRenderedId"+i)),cancelReason,genBy,resultdate);
											}
											
										}
									}
								}
							}
						}
						//Upload Files
						EpisodeDocumentsUploadTbl upload=null;
						List myFiles 			=	(List) bean.getUploads();
						if(myFiles.isEmpty()){
			            	util.setUploadFilesWhenDataNotFilledWithPredefinedLibraryForEncounter(form, bean, myFiles);

			            }
						for(int i=0;i<myFiles.size();i++){
							upload=new EpisodeDocumentsUploadTbl();
							upload.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							upload.setEpisodeDetailsTbl(bean);
							if(request.getParameter("documentName"+i)!=null && !request.getParameter("documentName"+i).equalsIgnoreCase("")){
								upload.setDocumentName(request.getParameter("documentName"+i));
							}
							upload.setGeneratedBy(user.getUserName());
							upload.setGeneratedDate(date);
							if(myFiles.get(i)!= null) {
								FormFile myImgFile =	(FormFile)myFiles.get(i);
								upload.setImage(myImgFile.getFileData());
							}
							dao.save(upload);
							
						}
						bean.getUploads().clear();
						String age = "";
						String gender = "";
						if(epType.equalsIgnoreCase("ipd")){
							PatientDetailsTbl patBean = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(),0,0);
							if(patBean!=null){
								SimpleDateFormat sd = new SimpleDateFormat(util.getDateFormat());
								String str = util.convertDatetoAge(sd.format(patBean.getDob()));
								String[] splited = str.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									age = (splited[0]+" "+splited[1]);
								}
								gender = patBean.getMasterGenderTbl().getGenderDesc();
							}
						}
						
						
						BookBedTbl bbt1	= (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", bean.getPatientDetailsTbl().getPatientId().toString(),"episodeDetailsTbl.episodeId", bean.getEpisodeId().toString());
						String bedName = "";
						Date date1 = null; 
						if(bbt1!=null){
						 bedName = bbt1.getMasterBedTbl().getBedName();
						 date1 = bbt1.getGeneratedDate();
						}
						
						request.setAttribute("status","Episode Updated successfully with EpisodeId : "+bean.getEpisodeId());
						
						request.setAttribute("bedName",bedName);
						request.setAttribute("DateOfAdmission",date1);
						
						request.setAttribute("PayDivPatientId",bean.getPatientDetailsTbl().getPatientId());
						request.setAttribute("PateintFullName",patientFullName);
						request.setAttribute("episodeId",bean.getEpisodeId());
						request.setAttribute("PayDivEpisodeId",bean.getEpisodeId());
						request.setAttribute("procedureId",procedureId);
						request.setAttribute("procDocId",procDocId);
						request.setAttribute("patAge", age);
						request.setAttribute("patGender",gender);
						request.setAttribute("update","update");//patDivDocFullName
						request.setAttribute("patDivDocName",patDivDocFullName);
						if(bean.getPatientDetailsTbl().getPatientId()!=null){
							EpisodeDetailsTbl patt	= (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", bean.getEpisodeId().toString(),"status", "open");
							if(patt!=null){
								request.setAttribute("episodeBean1",patt);
								String docName1 = util.getDoctorFullNameWithoutQualification(patt.getEmpDetailsTbl());
								request.setAttribute("doctName",docName1);
							}
						}
						return mapping.findForward("success");
					}else{
						request.setAttribute("status","Failed To Create Episode");
					}
				}else{
					request.setAttribute("status","Failed To Update Episode");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("failure");
	}

	
	/**
	 * To Search Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	
	public ActionForward searchEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		//SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		String patientId="";
		String MobileNumber="";
		String patidForSearch="";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			patientId=request.getParameter("patientID");
		}
		if(request.getParameter("MobileNumber")!=null && !request.getParameter("MobileNumber").equals("")){
			MobileNumber=request.getParameter("MobileNumber");
		}
		if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
			patidForSearch=request.getParameter("patId");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchEpisode(fromDate, toDate,patientId,MobileNumber,patidForSearch,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[0])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				
				if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>10 && ed[10]!=null){
					String id=ed[10].toString();
					EmpDetailsTbl edt=(EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", id, 0, 0l);
					String empName="";
					if(edt!=null){
						 empName=edt.getFirstName()+" "+edt.getLastName();
					   }
					if(empName!=null && !empName.equals("")){
						row.add(new JsonPrimitive(empName));
					  }else {
							row.add(new JsonPrimitive(""));
						}
					}else {
						row.add(new JsonPrimitive(""));
					}
				
				// Episode Type
				if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
					row.add(new JsonPrimitive(util.getIDFromDesc("episodeDesc", "divisionDesc", "MasterDivisionTbl", ed[4].toString())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(sdf.format((Date) ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(sdf.format((Date) ed[8])));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>9 && ed[9]!=null){
					row.add(new JsonPrimitive(ed[9].toString()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>11 && ed[11]!=null){
					row.add(new JsonPrimitive(ed[11].toString()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Search Open Episodes
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchOpenEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOpenEP(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request);
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		Collection<Stage1HeaderTbl> list1	=	new ArrayList<Stage1HeaderTbl>();
		Collection<Stage2HeaderTbl> list2	=	new ArrayList<Stage2HeaderTbl>();
		Collection<BirthRegistrationTbl> list3	=	new ArrayList<BirthRegistrationTbl>();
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
		
		if(request.getParameter("stage").trim().equalsIgnoreCase("null") || request.getParameter("stage").equals("") || request.getParameter("stage").equals("vitals")){
			list					=	ep.getObjects();
				
				for(EpisodeDetailsTbl ed : list) {
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeType() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getStatus() != null) {
						row.add(new JsonPrimitive(ed.getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null) {
						if(ed.getPatientDetailsTbl() .getMasterGenderTbl()!=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl()!=null){
						if(ed.getPatientDetailsTbl().getDob()!=null){
							String date=util.convertDateFormat(ed.getPatientDetailsTbl().getDob());
							row.add(new JsonPrimitive(date));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			
		}else if("stage2".equalsIgnoreCase(request.getParameter("stage").trim())){
			list1					=	ep.getObjects();
				for(Stage1HeaderTbl ed : list1) {
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeDetailsTbl().getEpisodeType() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getEpisodeDetailsTbl().getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getEpisodeDetailsTbl().getStatus() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null) {
						if(ed.getPatientDetailsTbl() .getMasterGenderTbl()!=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl()!=null){
						if(ed.getPatientDetailsTbl().getDob()!=null){
							String date=util.convertDateFormat(ed.getPatientDetailsTbl().getDob());
							row.add(new JsonPrimitive(date));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					LaborCheckListTbl l =null;
					l=(LaborCheckListTbl)util.getObjectWithTwoConditionsUniqueResult("LaborCheckListTbl", "episodeDetailsTbl.episodeId", ed.getEpisodeDetailsTbl().getEpisodeId(), "", "");
					if(l!=null){data.add(row);};
				}
		}else if("stage3".equalsIgnoreCase(request.getParameter("stage").trim())){

			list2					=	ep.getObjects();
				for(Stage2HeaderTbl ed : list2) {
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeDetailsTbl().getEpisodeType() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getEpisodeDetailsTbl().getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getEpisodeDetailsTbl().getStatus() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null) {
						if(ed.getPatientDetailsTbl() .getMasterGenderTbl()!=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl()!=null){
						if(ed.getPatientDetailsTbl().getDob()!=null){
							String date=util.convertDateFormat(ed.getPatientDetailsTbl().getDob());
							row.add(new JsonPrimitive(date));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
		}else if("birthCertificate".equalsIgnoreCase(request.getParameter("stage").trim())){


			list3					=	ep.getObjects();
				for(BirthRegistrationTbl ed : list3) {
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeDetailsTbl().getEpisodeType() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getEpisodeDetailsTbl().getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getEpisodeDetailsTbl().getStatus() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null) {
						if(ed.getPatientDetailsTbl() .getMasterGenderTbl()!=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl()!=null){
						if(ed.getPatientDetailsTbl().getDob()!=null){
							String date=util.convertDateFormat(ed.getPatientDetailsTbl().getDob());
							row.add(new JsonPrimitive(date));
						} else {
							row.add(new JsonPrimitive(""));
						}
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Search OPD Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchOPDEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOPD(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(EpisodeDetailsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				// Episode Type
				if(ed.getEpisodeType() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Search IPD Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */	
	public ActionForward searchPatientIPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("") && fromDate1.length()==10) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("") && toDate1.length()==10) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		boolean genderCondition  = false;
		if(request.getParameter("genderCondition")!=null){
			genderCondition=true;
		}
		
		EntityWithPageCount ep	=	dao.searchIPD(fromDate, toDate, pageNo,
				param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,genderCondition,request.getParameter("stage").trim());
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		Collection<Stage1HeaderTbl> list1	=	new ArrayList<Stage1HeaderTbl>();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try{
			JsonObject jsonResponse	 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		
			if(request.getParameter("stage").trim().equalsIgnoreCase("null")){
				list					=	ep.getObjects();
				for(EpisodeDetailsTbl ed :list){
					JsonArray row 				= 	new JsonArray();
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeType() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!= null) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getStatus() != null) {
						row.add(new JsonPrimitive(ed.getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMasterDepartmentTbl() != null) {
						row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDepartmentDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMasterDepartmentTbl() != null) {
						row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDeptId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}else if(request.getParameter("stage").trim().equalsIgnoreCase("stage1") || request.getParameter("stage").trim().equalsIgnoreCase("maternitySearch")){
				list1					=	ep.getObjects();
				for(Stage1HeaderTbl ed :list1){
					JsonArray row 				= 	new JsonArray();
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeDetailsTbl().getEpisodeType() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!= null) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getEpisodeDetailsTbl().getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getEpisodeDetailsTbl().getStatus() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl() != null) {
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}else if(request.getParameter("stage").trim().equalsIgnoreCase("stage2")){
				list1					=	ep.getObjects();
			}
		
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 			= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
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
	
	public ActionForward searchPatientFemaleIPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Stage3MaternalDetailsTbl> list	=	new ArrayList<Stage3MaternalDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFemaleIPD(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse	 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(Stage3MaternalDetailsTbl ed : list) {
				JsonArray row 				= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//Gender
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getMasterGenderTbl() !=null  && ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				// Episode Type
				if(ed.getEpisodeDetailsTbl().getEpisodeType() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getEpisodeDetailsTbl().getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getEpisodeDetailsTbl().getStatus() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 			= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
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
	/**
	 * To Search IPD Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */	
	public ActionForward searchPatientIPDOpenClose(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIPDOpenClose(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse	 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(EpisodeDetailsTbl ed : list) {
				JsonArray row 				= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				// Episode Type
				if(ed.getEpisodeType() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 			= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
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
	/**
	 * To Display Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward displayEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		EpisodeDetailsTbl bean	=	(EpisodeDetailsTbl)form;
		ArrayList<EpisodeServiceRenderedTbl> episodOpdSerList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodTcSerList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodIpdList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodEmgList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodDacList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeProcList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeHealthCheckList	= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeInvgList		= 	null;
		ArrayList<EpisodeDocumentsUploadTbl> episodeImg		= 	null;
		
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			bean					=	dao.getEpisodeDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			request.setAttribute("formBean",bean);
			BookBedTbl 	bed		=	new	BookBedTbl();
			bed					=	dao.getBedDetailsWithPatIdEpId(request.getParameter("patientId"), request.getParameter("episodeId"),"");
			if(bed!=null){
				request.setAttribute("bookBed",bed);
			}
			ArrayList<EpisodePayerPlanTbl> payerList				=	null;
			payerList				=	dao.getEpisodePayerDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			if(payerList !=null &&  payerList.size() > 0) {
				request.setAttribute("payerList",payerList);
			}
			
			episodOpdSerList 		= 	dao.getEpisodeTypeOpdDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodTcSerList 		= 	dao.getEpisodeTypeTcDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodIpdList			=	dao.getEpisodeTypeIpdDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodEmgList			=   dao.getEpisodeTypeEmgDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodDacList			=	dao.getEpisodeTypeDacDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeProcList			=	dao.getEpisodeTypeProcedureOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId")); 
			episodeHealthCheckList	=	dao.getEpisodeTypeHealthCheckOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeInvgList			=	dao.getEpisodeTypeInvestigationsOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeImg				=	dao.getEpisodeUploadsFile(request.getParameter("patientId"), request.getParameter("episodeId"));
		}
		if(episodOpdSerList !=null && episodOpdSerList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodOpdSerList);
			
		}
		if(episodTcSerList !=null && episodTcSerList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodTcSerList);
			
		}
		if(episodIpdList !=null && episodIpdList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodIpdList);
			
		}
		if(episodEmgList !=null && episodEmgList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodEmgList);
			
		}
		if(episodDacList !=null &&  episodDacList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodDacList);
			
		}
		if(episodeHealthCheckList !=null && episodeHealthCheckList.size() > 0) {
			request.setAttribute("episodeHealthCheckList",episodeHealthCheckList);
			
		}
		if(episodeProcList !=null && episodeProcList.size() > 0) {
			request.setAttribute("episodeProcList",episodeProcList);
			
		}
	
		if(episodeInvgList !=null && episodeInvgList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodeInvgList);
			
		}
		if(episodeImg !=null && episodeImg.size() > 0) {
			request.setAttribute("episodeImageList",episodeImg);
			
		}
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	
	/**
	 * To Set Episode Closure Hour
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward closureHourConfig(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		String hours			=	request.getParameter("hours");
		if(hours != null && hours != "") {
			boolean updateFlag	=	dao.closureHourConfig(Integer.parseInt(hours));
			if(updateFlag) {
				request.setAttribute("status","Hours Configuration Saved Successfully");
			}
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Reopen Episode 
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */	
	public ActionForward opdEpisodeReOpen(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		String episodeId	=	request.getParameter("closureEpisodeId");
		String radio		=	request.getParameter("opdClosure");
		String visitId      =   request.getParameter("episodeId");
		String updateFlag	=	"";
		if(episodeId!=null && !episodeId.equals("")){
			updateFlag=dao.opdEpisodeReOpen(episodeId,radio);
		}else if(visitId!=null && !visitId.equals("")){
			updateFlag=dao.opdEpisodeReOpen(visitId,radio);
		}
		if(updateFlag.equalsIgnoreCase("oneOpen")) {
			request.setAttribute("status","One Encounter is Already Open for the Patient.");
		}else if(updateFlag.equalsIgnoreCase("update")) {
			if(radio.equals("open")) {
				request.setAttribute("status","Episode "+episodeId+" is now ReOpened");
			}
		} else if(updateFlag.equalsIgnoreCase("notExist")) {
			request.setAttribute("status","Episode "+episodeId+" is not Exists");
		}
		if(updateFlag.equalsIgnoreCase("nowClose")) {
			request.setAttribute("status","Episode "+episodeId+" is now Closed");
		}
		if(updateFlag.equalsIgnoreCase("nowNotClose")) {
			request.setAttribute("status","In Episode "+episodeId+" Services Are Pending/Less than Episode Closing Hours");
		}
		if(updateFlag.equalsIgnoreCase("open")) {
			request.setAttribute("status","Episode "+episodeId+" already Open");
		}
		if(updateFlag.equalsIgnoreCase("close")) {
			request.setAttribute("status","Episode "+episodeId+" already Closed");
		}
		request.setAttribute("episodeId",episodeId);
		return mapping.findForward("success");
	}
	
	/**
	 * To Close Episodes greater then episode hour configuration
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */	
	public ActionForward opdEpisodeClosure(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		boolean flag		=	dao.opdEpisodeClosure();
		if(flag) {
			request.setAttribute("status","Episodes Closed Sucessfully");
		}else{
			request.setAttribute("status","No Episodes to Closed");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward getLastEpisodeDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			String patientId			=	request.getParameter("patientId");
			PatientDetailsTbl patient	=	 null;
			if(patientId!=null && !patientId.equalsIgnoreCase("")){
				patient	=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0);
				if(patient!=null){
					request.setAttribute("patientDetails", patient);
				}
			}
			if(request.getParameter("onlyForDefaultOPD")!=null && !request.getParameter("onlyForDefaultOPD").equalsIgnoreCase("")){
				request.setAttribute("onlyForDefaultOPD",request.getParameter("onlyForDefaultOPD"));
			}else{
				request.setAttribute("onlyForDefaultOPD",null);
			}
			request.setAttribute("epsiodeTypeAtReload","notOPD");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			//e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward paymentRedirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String patientId	=	request.getParameter("payDivPatientId");
			request.setAttribute("patientId",patientId);
			String episodeId	=	request.getParameter("payDivEpisodeId");
			request.setAttribute("episodeId",episodeId);
			if(episodeId.contains("RT")){
				return mapping.findForward("paymentRTRedirect");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("paymentRedirect");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward discountRedirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String patientId	=	request.getParameter("payDivPatientId");
			request.setAttribute("patientId",patientId);
			String episodeId	=	request.getParameter("payDivEpisodeId");
			request.setAttribute("episodeId",episodeId);
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("discountRedirect");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward saveSecondaryTriage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		DateFormat timeFormatter1	=	new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		SecTriageDtlsErTbl triage = (SecTriageDtlsErTbl)form;
		String forward = "failure";
		String patientId = "";
		String episodeId = "";
		String status = "";
		long tatId = 0;
		try {
			BookBedTbl	bookbed	=	null;
			MsMechanismOfInjTbl injury = null;
			MasterMlcTypeTbl mlc = null;
			MasterErDisasterTypeTbl disaster = null;
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			MasterBedTbl bed = null;
			MasterDepartmentTbl dept = null;
			MasterMaterialGroupSpTbl mmgrp = null;
			//when clicked on Re Assign Bed	
			if(request.getParameter("reAssignBed")!=null && !request.getParameter("reAssignBed").equals("")){
				triage.setReAssignBed((byte)1);
				triage.setDonotAssignBed((byte)0);
				if(request.getParameter("secDisasterFlag")!=null && !request.getParameter("secDisasterFlag").equals("")){
					triage.setSecDisasterFlag((byte)1);
				}else{
					triage.setSecDisasterFlag((byte)0);
				}
				if(request.getParameter("disasterTypeId")!=null && !request.getParameter("disasterTypeId").equals("")){
					disaster = new MasterErDisasterTypeTbl();
					disaster.setErDisasterTypeId(Integer.parseInt(request.getParameter("disasterTypeId")));
				}
				triage.setMasterErDisasterTypeTbl(disaster);
				if(request.getParameter("secDtlsInjury")!=null){
					triage.setSecDtlsInjury((byte)1);
				}else{
					triage.setSecDtlsInjury((byte)0);
				}
				
				if(request.getParameter("secMlcFlag")!=null){
					triage.setSecMlcFlag((byte)1);
				}else{
					triage.setSecMlcFlag((byte)0);
				}
				if(request.getParameter("treatmentId")!=null && !request.getParameter("treatmentId").equals("")){
					triage.setSecTreatmentArea(request.getParameter("treatmentId"));
				}
				if(request.getParameter("secDateAccident1")!=null && !request.getParameter("secDateAccident1").equals("")){
					triage.setSecDateAccident(sdf1.parse(request.getParameter("secDateAccident1")));
				}
				if(request.getParameter("secTimeAccident1")!=null && !request.getParameter("secTimeAccident1").equals("")){
					triage.setSecTimeAccident(timeFormatter1.parse(request.getParameter("secTimeAccident1")));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					patientId = request.getParameter("patientId");
					pat.setPatientId(patientId);
				}
				triage.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode = new EpisodeDetailsTbl();
					episodeId = request.getParameter("episodeId");
					episode.setEpisodeId(episodeId);
				}
				triage.setEpisodeDetailsTbl(episode);
				bookbed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
				if(bookbed!=null && !bookbed.equals("") && bookbed.getMasterBedTbl()!=null && !bookbed.getMasterBedTbl().equals("")){
					int bedId = bookbed.getMasterBedTbl().getBedId();
					bed = new MasterBedTbl();
					bed.setBedId(bedId);
				}
				triage.setMasterBedTbl(bed);
				if(bookbed!=null && bookbed.getTurnAroundNurseTbl()!=null){
					tatId = bookbed.getTurnAroundNurseTbl().getTatNurseId();
				}
				if(request.getParameter("injuryId")!=null && !request.getParameter("injuryId").equals("")){
					injury = new MsMechanismOfInjTbl();
					injury.setMechanismOfInjId(Integer.parseInt(request.getParameter("injuryId")));
				}
				triage.setMsMechanismOfInjTbl(injury);
				if(request.getParameter("mlcTypeId")!=null && !request.getParameter("mlcTypeId").equals("")){
					mlc = new MasterMlcTypeTbl();
					mlc.setMlcTypeId(Integer.parseInt(request.getParameter("mlcTypeId")));
				}
				triage.setMasterMlcTypeTbl(mlc);
				
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String userBy				=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				triage.setGeneratedBy(genBy);
				triage.setGeneratedDate(resultdate);
				//Payer Getting
				EpisodePayerPlanTbl epPlan = util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));	
				String payer	=	"";
				String cusAcGrp	=	"";
				int ratetype	=	0;
				String payerTarrif	=	"";
				MsCustomerSpTbl custObj=new MsCustomerSpTbl();
				if(epPlan!=null){
					custObj		=	epPlan.getMsCustomerSpTbl();
					payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
					cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
					ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
					payerTarrif =	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
				}
				Double interPatCat	=	0.00;
				if(epPlan!=null && epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
					interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
				}
				ArrayList list = new ArrayList();
				list	= utilDao.getBedPriceForService(cusAcGrp, "BEDC000001",payer, payerTarrif, "",ratetype,interPatCat,custObj);
				boolean saveflag = false;
				if(list!=null && list.size()>0){
					saveflag = dao.save(triage);
					if(saveflag){
						status = "Secondary Triage";
						dao.updateTurnAroundStatus(patientId, episodeId, status, tatId);
						request.setAttribute("status","Triage Details Saved Successfully");
						request.setAttribute("patientId", patientId);
						request.setAttribute("episodeId", episodeId);
		    			forward = "success";
		    			
		    			Iterator it			=	list.iterator();
						while (it.hasNext()) {
							MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
							EpisodeServiceRenderedTbl epiSrvRndr = new EpisodeServiceRenderedTbl();
							if(con!=null){
								epiSrvRndr.setMsServicePackRateTbl(con);
							}
							if(con.getMsMatServiceHeaderSpTbl()!=null){
								epiSrvRndr.setMsMatServiceHeaderSpTbl(con.getMsMatServiceHeaderSpTbl());
							}
							if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
								dept 	=	new MasterDepartmentTbl();
								dept.setDeptId(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId());
							}
							epiSrvRndr.setMasterDepartmentTbl(dept);
							if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null ){
								mmgrp = new MasterMaterialGroupSpTbl();
								mmgrp.setMaterialGroupSpId(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
							}
							epiSrvRndr.setMasterMaterialGroupSpTbl(mmgrp);
							if(con.getCharge()!=null){
								epiSrvRndr.setServicePrice(con.getCharge());
							}
							if(con.getMsCustomerSpTbl()!=null){
								epiSrvRndr.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
							}
							epiSrvRndr.setServiceAlias("ER Charges Per Hour");
							epiSrvRndr.setBomId(0);
							epiSrvRndr.setQuantity(1);
							epiSrvRndr.setDeleteFlag((byte)1);
							epiSrvRndr.setPatientDetailsTbl(pat);
							epiSrvRndr.setEpisodeDetailsTbl(episode);
							epiSrvRndr.setServiceAvail((byte)1);
							epiSrvRndr.setCaptureFrom("SecondaryTriage");
							epiSrvRndr.setProcessId(episode.getEpisodeId());
							
							episode.setPatientDetailsTbl(pat);
							episode = dao.getEpisodeDetails(pat.getPatientId(),episode.getEpisodeId());
							
							epiSrvRndr.setGeneratedBy(episode.getGeneratedBy());
							epiSrvRndr.setGeneratedDate(episode.getGeneratedDate());
							epiSrvRndr.setGeneratedTime(episode.getGeneratedTime());
							epiSrvRndr.setServiceStatus((byte)0);
							epiSrvRndr.setIsCompletelyPaid((byte)0);
							epiSrvRndr.setPriority((byte)0);
							epiSrvRndr.setConfirmedQty(1);
							epiSrvRndr.setDiscountFlag((byte)0);
							epiSrvRndr.setPaymentFlag((byte)0);
							epiSrvRndr.setAuthorizeFlag((byte)0);
							epiSrvRndr.setRoomCharges(con.getRoomCharges());
							epiSrvRndr.setNursingCare(con.getNursingCare());
							epiSrvRndr.setMedicalSupportFacility(con.getMedicalSupportFacility());
							epiSrvRndr.setAddnlNursingCare(con.getAddnlNursingCare());
							epiSrvRndr.setAddnlMedicalSupportFacility(con.getAddnlMedicalSupportFacility());
							epiSrvRndr.setLuxuryTaxAmount(con.getLuxuryTaxAmount());
								dao.save(epiSrvRndr);
							
						}
					}else{
						request.setAttribute("status","Triage Details Saving failed");
						forward = "failure";
		    		}
				}else{
					request.setAttribute("status","Bed Price Not Defined ");
					forward = "failure";
	    		}
			//clicked on DoNotAssign Bed	
			}else if(request.getParameter("donotAssignBed")!=null && !request.getParameter("donotAssignBed").equals("")){
				triage.setDonotAssignBed((byte)1);
				triage.setReAssignBed((byte)0);
				if(request.getParameter("secDisasterFlag")!=null && !request.getParameter("secDisasterFlag").equals("")){
					triage.setSecDisasterFlag((byte)1);
				}else{
					triage.setSecDisasterFlag((byte)0);
				}
				if(request.getParameter("disasterTypeId")!=null && !request.getParameter("disasterTypeId").equals("")){
					disaster = new MasterErDisasterTypeTbl();
					disaster.setErDisasterTypeId(Integer.parseInt(request.getParameter("disasterTypeId")));
				}
				triage.setMasterErDisasterTypeTbl(disaster);
				
				if(request.getParameter("secDtlsInjury")!=null){
					triage.setSecDtlsInjury((byte)1);
				}else{
					triage.setSecDtlsInjury((byte)0);
				}
				
				if(request.getParameter("secMlcFlag")!=null){
					triage.setSecMlcFlag((byte)1);
				}else{
					triage.setSecMlcFlag((byte)0);
				}
				if(request.getParameter("secDateAccident1")!=null && !request.getParameter("secDateAccident1").equals("")){
					triage.setSecDateAccident(sdf1.parse(request.getParameter("secDateAccident1")));
				}
				if(request.getParameter("secTimeAccident1")!=null && !request.getParameter("secTimeAccident1").equals("")){
					triage.setSecTimeAccident(timeFormatter1.parse(request.getParameter("secTimeAccident1")));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					patientId = request.getParameter("patientId");
					pat.setPatientId(patientId);
				}
				triage.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode = new EpisodeDetailsTbl();
					episodeId = request.getParameter("episodeId");
					episode.setEpisodeId(episodeId);
				}
				triage.setEpisodeDetailsTbl(episode);
				bookbed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
				if(bookbed!=null && bookbed.getTurnAroundNurseTbl()!=null){
					tatId = bookbed.getTurnAroundNurseTbl().getTatNurseId();
				}
				if(request.getParameter("injuryId")!=null && !request.getParameter("injuryId").equals("")){
					injury = new MsMechanismOfInjTbl();
					injury.setMechanismOfInjId(Integer.parseInt(request.getParameter("injuryId")));
				}
				triage.setMsMechanismOfInjTbl(injury);
				if(request.getParameter("mlcTypeId")!=null && !request.getParameter("mlcTypeId").equals("")){
					mlc = new MasterMlcTypeTbl();
					mlc.setMlcTypeId(Integer.parseInt(request.getParameter("mlcTypeId")));
				}
				triage.setMasterMlcTypeTbl(mlc);
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				triage.setGeneratedBy(genBy);
				triage.setGeneratedDate(resultdate);
				boolean saveflag = false;
				saveflag = dao.save(triage);
				if(saveflag){
					status = "Secondary Triage";
					dao.updateTurnAroundStatus(patientId, episodeId, status, tatId);
					request.setAttribute("status","Triage Details Saved Successfully");
					request.setAttribute("patientId", patientId);
					request.setAttribute("episodeId", episodeId);
	    			forward = "success";
					if (bookbed.getMasterBedTbl() != null){
	    				MasterBedTbl m = bookbed.getMasterBedTbl();
	    				m.setCurrentStatus("A");
	    				boolean bedUpdateFlag=util.update(m);
	    				System.out.println(" if Do Not Assign Bed then Bed Status will go to 'A' and bedUpdateFlag is "+bedUpdateFlag);
	    			}
				
				}else{
					request.setAttribute("status","Triage Details Saving failed...");
				}
				//without checking both (DonotAssign and ReAssign) scenario 
			}else{
				triage.setDonotAssignBed((byte)0);
				triage.setReAssignBed((byte)0);
				if(request.getParameter("secDisasterFlag")!=null && !request.getParameter("secDisasterFlag").equals("")){
					triage.setSecDisasterFlag((byte)1);
				}else{
					triage.setSecDisasterFlag((byte)0);
				}
				if(request.getParameter("disasterTypeId")!=null && !request.getParameter("disasterTypeId").equals("")){
					disaster = new MasterErDisasterTypeTbl();
					disaster.setErDisasterTypeId(Integer.parseInt(request.getParameter("disasterTypeId")));
				}
				triage.setMasterErDisasterTypeTbl(disaster);
				
				if(request.getParameter("primaryPriorityzone")!=null && !request.getParameter("primaryPriorityzone").equals("")){
					triage.setSecPriorityZone(request.getParameter("primaryPriorityzone"));
				}
			
				if(request.getParameter("secDtlsInjury")!=null){
					triage.setSecDtlsInjury((byte)1);
				}else{
					triage.setSecDtlsInjury((byte)0);
				}
				
				if(request.getParameter("secMlcFlag")!=null){
					triage.setSecMlcFlag((byte)1);
				}else{
					triage.setSecMlcFlag((byte)0);
				}
				if(request.getParameter("treatmentId")!=null && !request.getParameter("treatmentId").equals("")){
					triage.setSecTreatmentArea(request.getParameter("treatmentId"));
				}
				if(request.getParameter("secDateAccident1")!=null && !request.getParameter("secDateAccident1").equals("")){
					triage.setSecDateAccident(sdf1.parse(request.getParameter("secDateAccident1")));
				}
				if(request.getParameter("secTimeAccident1")!=null && !request.getParameter("secTimeAccident1").equals("")){
					triage.setSecTimeAccident(timeFormatter1.parse(request.getParameter("secTimeAccident1")));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					patientId = request.getParameter("patientId");
					pat.setPatientId(patientId);
				}
				triage.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode = new EpisodeDetailsTbl();
					episodeId = request.getParameter("episodeId");
					episode.setEpisodeId(episodeId);
				}
				triage.setEpisodeDetailsTbl(episode);
				bookbed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
				if(bookbed!=null && !bookbed.equals("") && bookbed.getMasterBedTbl()!=null && !bookbed.getMasterBedTbl().equals("")){
					//int bedId = bookbed.getMasterBedTbl().getBedId();
					bed = bookbed.getMasterBedTbl();
					//bed.setBedId(bedId);
					triage.setMasterBedTbl(bed);
					
					bed.setCurrentStatus("O");
    				util.update(bed);
    				System.out.println(" !Do Not Assign Bed & !Re Assign Bed"
    						+ "	Then  Status will go to 'O' ");
				}
				if(bookbed!=null && bookbed.getTurnAroundNurseTbl()!=null){
					tatId = bookbed.getTurnAroundNurseTbl().getTatNurseId();
				}
				if(request.getParameter("injuryId")!=null && !request.getParameter("injuryId").equals("")){
					injury = new MsMechanismOfInjTbl();
					injury.setMechanismOfInjId(Integer.parseInt(request.getParameter("injuryId")));
				}
				triage.setMsMechanismOfInjTbl(injury);
				if(request.getParameter("mlcTypeId")!=null && !request.getParameter("mlcTypeId").equals("")){
					mlc = new MasterMlcTypeTbl();
					mlc.setMlcTypeId(Integer.parseInt(request.getParameter("mlcTypeId")));
				}
				triage.setMasterMlcTypeTbl(mlc);
				
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				triage.setGeneratedBy(genBy);
				triage.setGeneratedDate(resultdate);
				//Payer Getting
				EpisodePayerPlanTbl epPlan = util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));	
				String payer	=	"";
				String cusAcGrp	=	"";
				String payerTarrif="";
				int ratetype	=	0;
				MsCustomerSpTbl custObj=new MsCustomerSpTbl();
				if(epPlan!=null){
					custObj		=	epPlan.getMsCustomerSpTbl();
					payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
					cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
					ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
					payerTarrif =	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
				}
				Double interPatCat	=	0.00;
				if(epPlan!=null && epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
					interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
				}
				ArrayList list = new ArrayList();
				list	= utilDao.getBedPriceForService(cusAcGrp, "BEDC000001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				//list	=	util.getPriceForService(cusAcGrp,"BEDC000001",payer, "",ratetype,interPatCat);
				boolean saveflag = false;
				if(list!=null && list.size()>0){
					saveflag = dao.save(triage);
					if(saveflag){
						status = "Secondary Triage";
						dao.updateTurnAroundStatus(patientId, episodeId, status, tatId);
						request.setAttribute("status","Triage Details Saved Successfully");
						request.setAttribute("patientId", patientId);
						request.setAttribute("episodeId", episodeId);
		    			forward = "success";
		    			
		    			Iterator it			=	list.iterator();
						while (it.hasNext()) {
							MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
							EpisodeServiceRenderedTbl epiSrvRndr = new EpisodeServiceRenderedTbl();
							if(con!=null){
								epiSrvRndr.setMsServicePackRateTbl(con);
							}
							if(con.getMsMatServiceHeaderSpTbl()!=null){
								epiSrvRndr.setMsMatServiceHeaderSpTbl(con.getMsMatServiceHeaderSpTbl());
							}
							if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
								dept 	=	new MasterDepartmentTbl();
								dept.setDeptId(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId());
							}
							epiSrvRndr.setMasterDepartmentTbl(dept);
							if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null ){
								mmgrp = new MasterMaterialGroupSpTbl();
								mmgrp.setMaterialGroupSpId(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
							}
							epiSrvRndr.setMasterMaterialGroupSpTbl(mmgrp);
							if(con.getCharge()!=null){
								epiSrvRndr.setServicePrice(con.getCharge());
							}
							if(con.getMsCustomerSpTbl()!=null){
								epiSrvRndr.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
							}
							epiSrvRndr.setServiceAlias("ER Charges Per Hour");
							epiSrvRndr.setBomId(0);
							epiSrvRndr.setQuantity(1);
							epiSrvRndr.setDeleteFlag((byte)1);
							epiSrvRndr.setPatientDetailsTbl(pat);
							epiSrvRndr.setEpisodeDetailsTbl(episode);
							epiSrvRndr.setServiceAvail((byte)1);
							epiSrvRndr.setCaptureFrom("SecondaryTriage");
							epiSrvRndr.setProcessId(episode.getEpisodeId());
							
							episode.setPatientDetailsTbl(pat);
							episode = dao.getEpisodeDetails(pat.getPatientId(),episode.getEpisodeId());
							
							epiSrvRndr.setGeneratedBy(episode.getGeneratedBy());
							epiSrvRndr.setGeneratedDate(episode.getGeneratedDate());
							epiSrvRndr.setGeneratedTime(episode.getGeneratedTime());
							epiSrvRndr.setServiceStatus((byte)0);
							epiSrvRndr.setIsCompletelyPaid((byte)0);
							epiSrvRndr.setPriority((byte)0);
							epiSrvRndr.setConfirmedQty(1);
							epiSrvRndr.setDiscountFlag((byte)0);
							epiSrvRndr.setPaymentFlag((byte)0);
							epiSrvRndr.setAuthorizeFlag((byte)0);
							epiSrvRndr.setRoomCharges(con.getRoomCharges());
							epiSrvRndr.setNursingCare(con.getNursingCare());
							epiSrvRndr.setMedicalSupportFacility(con.getMedicalSupportFacility());
							epiSrvRndr.setAddnlNursingCare(con.getAddnlNursingCare());
							epiSrvRndr.setAddnlMedicalSupportFacility(con.getAddnlMedicalSupportFacility());
							epiSrvRndr.setLuxuryTaxAmount(con.getLuxuryTaxAmount());
							dao.save(epiSrvRndr);
							//
						}
					}else{
						request.setAttribute("status","Triage Details Saving failed");
						forward = "failure";
		    		}
				}else{
					request.setAttribute("status","Bed Price Not Defined ");
					forward = "failure";
	    		}
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			request.setAttribute("status","Triage Details Failed");
		}
		return mapping.findForward(forward);
	}
	public ActionForward saveErCheckOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		String forward = "failure";
		try{
			if(tp.isTokenValid(request,true)) {
				ErCheckoutTbl checkOut = (ErCheckoutTbl)form;
				PatientDetailsTbl pat = null;
				EpisodeDetailsTbl episode = null;
				EmpDetailsTbl emp = null;
				MasterCheckoutTypeTbl checkOutType = null;
				String patientId = "";
				String episodeId = "";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
				}
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
				checkOut.setPatientDetailsTbl(pat);
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
				checkOut.setEpisodeDetailsTbl(episode);
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
				}
				checkOut.setEmpDetailsTbl(emp);
				
				if(request.getParameter("checkOutTypeId")!=null && !request.getParameter("checkOutTypeId").equals("")){
					checkOutType = new MasterCheckoutTypeTbl();
					checkOutType.setCheckoutTypeId(Integer.parseInt(request.getParameter("checkOutTypeId")));
				}
				checkOut.setMasterCheckoutTypeTbl(checkOutType);
				checkOut.setGeneratedBy(genBy);
				java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
				checkOut.setGeneratedDateAndTime(resultdate);
				Long servCount = dao.checkPaymentForErCheckOut(patientId, episodeId);
				
				if(servCount!=null && servCount>0){
					request.setAttribute("status","Payment Not Done,Please Clear the Payment First");
				}else{
					synchronized (this) {
						String erCheckOutId = util.getSingleColumnFromTblWithTwoConditions("erCheckoutId", "ErCheckoutTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
						if(erCheckOutId!=null && !erCheckOutId.equals("")){
							request.setAttribute("status","CheckOut Details saved already by another person...");
						}else{
							boolean saveFlag = dao.save(checkOut);
							if(saveFlag){
								String status = "close";
								String tatStatus = "ER CheckOut";
								int bedId = 0;
								long tatId = 0;
								
								String columns = util.getTwoColumnsFromTblWithTwoConditions("masterBedTbl.bedId","turnAroundNurseTbl.tatNurseId","BookBedTbl","patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
								if(columns!=null && !columns.equals("")){
									String[] splited = columns.split(",");
									if(splited.length>=1 && splited[0]!=null){
										bedId = Integer.parseInt(splited[0]);
									}
									if(splited.length>=2 && splited[1]!=null){
										tatId = Long.parseLong(splited[1]);
									}
									dao.updateTurnAroundStatus(patientId, episodeId, tatStatus, tatId);
									
									SecTriageDtlsErTbl edt = (SecTriageDtlsErTbl)util.getObject("SecTriageDtlsErTbl", "episodeDetailsTbl.episodeId", episodeId, 0, 0l);
									//If "Do Not Assign Bed" is set in Secondary Triage,then when the patient is checked out from the ER, you should NOT update the bed status Sohaib
									if(edt!=null && edt.getDonotAssignBed()!=null && edt.getDonotAssignBed().byteValue()==0) 
									{
										dao.updateBedStatus(bedId, "A");//update bed status to available
									}
									
									boolean updateFlag = dao.updateEpisodeStatus(patientId,episodeId,status);
									if(updateFlag){
										request.setAttribute("status","CheckOut Details Saved Successfully");
										forward = "success";
									}
								}
							}else{
								request.setAttribute("status","CheckOut Details Failed...");
							}
						}
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			request.setAttribute("status","CheckOut Details Failed");
		}
		return mapping.findForward(forward);
	}
	
	public ActionForward saveErCheckOutAndTransfer(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		String forward = "failure";
		try{
			if(tp.isTokenValid(request,true)) {
				ErCheckoutTbl checkOut = (ErCheckoutTbl)form;
				PatientDetailsTbl pat = null;
				EpisodeDetailsTbl episode = null;
				EmpDetailsTbl emp = null;
				MasterCheckoutTypeTbl checkOutType = null;
				String patientId = "";
				String episodeId = "";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
				}
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
				checkOut.setPatientDetailsTbl(pat);
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
				checkOut.setEpisodeDetailsTbl(episode);
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
				}
				checkOut.setEmpDetailsTbl(emp);
				
				if(request.getParameter("checkOutTypeId")!=null && !request.getParameter("checkOutTypeId").equals("")){
					checkOutType = new MasterCheckoutTypeTbl();
					checkOutType.setCheckoutTypeId(Integer.parseInt(request.getParameter("checkOutTypeId")));
				}
				checkOut.setMasterCheckoutTypeTbl(checkOutType);
				checkOut.setGeneratedBy(genBy);
				java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
				checkOut.setGeneratedDateAndTime(resultdate);
				synchronized (this) {
					String erCheckOutId = util.getSingleColumnFromTblWithTwoConditions("erCheckoutId", "ErCheckoutTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
					if(erCheckOutId!=null && !erCheckOutId.equals("")){
						request.setAttribute("status","Transfer to IP done already by another person...");
					}else{
						boolean saveFlag = dao.save(checkOut);
						if(saveFlag){
							String status = "close";
							String tatStatus = "Ip Transfer";
							int bedId = 0;
							long tatId = 0;
							String columns = util.getTwoColumnsFromTblWithTwoConditions("masterBedTbl.bedId","turnAroundNurseTbl.tatNurseId","BookBedTbl","patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId",episodeId);
							if(columns!=null && !columns.equals("")){
								String[] splited = columns.split(",");
								if(splited.length>=1 && splited[0]!=null){
									bedId = Integer.parseInt(splited[0]);
								}
								if(splited.length>=2 && splited[1]!=null){
									tatId = Long.parseLong(splited[1]);
								}
								dao.updateTurnAroundStatus(patientId, episodeId, tatStatus, tatId);
								dao.updateBedStatus(bedId, "A");//update bed status to available
								boolean updateFlag = dao.updateEpisodeStatus(patientId,episodeId,status);
								if(updateFlag){
									request.setAttribute("status","CheckOut Details Saved Successfully");
									request.setAttribute("transferEpisode", episodeId);
									request.setAttribute("transferPatient", patientId);
									request.setAttribute("transferTatId", tatId);
									forward = "success";
								}else{
									request.setAttribute("status","Failed to update encounter");
									forward = "success";
								}
							}
						}else{
							request.setAttribute("status","CheckOut Details Failed...");
						}
					}
				}//Synchronization
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			request.setAttribute("status","CheckOut Details Failed");
		}
		return mapping.findForward(forward);
	}
	
	//search closed episode
	
	public ActionForward searchClosedEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String patientID		=	request.getParameter("patID");
		String departmentID		=	request.getParameter("deptID");

		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchClosedEpisode(fromDate, toDate,patientID,departmentID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				for(EpisodeDetailsTbl ed : list) {
					JsonArray row 	= 	new JsonArray();
					if(ed.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf1.format(ed.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Id
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getFirstName()));
					} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getMiddleName()));
					} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getLastName()));
					} else {
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getEpisodeId()));
					// Episode Type
					if(ed.getEpisodeType() != null) {
						row.add(new JsonPrimitive(util.getIDFromDesc("episodeDesc", "divisionDesc", "MasterDivisionTbl", ed.getEpisodeType())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Attending Doctor
					if(ed.getEmpDetailsTbl()!=null && ed.getEmpDetailsTbl().getEmployeeId()!=null){
						row.add(new JsonPrimitive(util.getDoctorFullName(ed.getEmpDetailsTbl())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Speciality
					if(ed.getEmpDetailsTbl()!=null && ed.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null){
						row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode generated date
					if(ed.getGeneratedDate() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getStatus() != null) {
						row.add(new JsonPrimitive(ed.getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl() != null) {
						if(ed.getPatientDetailsTbl() .getMasterGenderTbl()!=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						} else {
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPatientDetailsTbl()!=null){
						if(ed.getPatientDetailsTbl().getDob()!=null){
							String date=util.convertDateFormat(ed.getPatientDetailsTbl().getDob());
							row.add(new JsonPrimitive(date));
						} else {
							row.add(new JsonPrimitive(""));
						}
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward getTestDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String materialId = request.getParameter("materialId");
			JsonArray finArray 	= new JsonArray();
			ArrayList panelList = (ArrayList)util.tableDetails("MasterTestPanelTbl", "msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId", materialId) ;
			if(panelList!=null && panelList.size()>0){
				JsonObject row = null;
				Iterator it = panelList.iterator();
				while(it.hasNext()){
					MasterTestPanelTbl test = (MasterTestPanelTbl)it.next();
					row = new JsonObject();
					if(test.getActiveFlag()==1){
						if(test.getMsMatServiceHeaderSpTblByMaterialServiceTest()!=null){
							row.addProperty("testId",test.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId());
							row.addProperty("testDesc",test.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialDesc());
						}else{
							row.addProperty("testId","");
							row.addProperty("testDesc","");
						}
						finArray.add(row);
					}
				}
			}else{
				ArrayList testGrpList = (ArrayList)util.tableDetails("MasterTestgroupTestTbl", "masterTestgroupTbl.msMatServiceHeaderSpTbl.materialServiceSpId", materialId) ;
				JsonObject row = null;
				Iterator it = testGrpList.iterator();
				while(it.hasNext()){
					MasterTestgroupTestTbl test = (MasterTestgroupTestTbl)it.next();
					if(test.getActiveFlag()==1){
						row = new JsonObject();
						if(test.getMasterTestTbl()!=null){
							row.addProperty("testId",test.getMasterTestTbl().getTestId());
							row.addProperty("testDesc",test.getMasterTestTbl().getTestDesc());
						}else{
							row.addProperty("testId","");
							row.addProperty("testDesc","");
						}
						finArray.add(row);
					}
				}
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"test\":"+finArray.toString()+"}");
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
	
	
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}		
	public ActionForward getpreviousRecordforOpdFileTracking(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getPatientInfo Method :-----");
		try {
			String patId		=	request.getParameter("patId");			
			Integer epiosdesCount					=		dao.getCountofPreviousEpisodes(patId);
			response.getWriter().print(epiosdesCount);
			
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
}