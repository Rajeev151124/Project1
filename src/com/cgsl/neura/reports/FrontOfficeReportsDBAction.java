package com.cgsl.neura.reports;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AuditLogTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.utility.Utility;




/**
 * Dec 17, 2014
 * @author Pallavi.M
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class FrontOfficeReportsDBAction extends DispatchAction {
	Utility	util				=	Utility.getInstance();
	FrontOfficeReportsDAO dao	= new FrontOfficeReportsDAO();
	
	public ActionForward printOPDReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String fromDate1				=	"";
		String toDate1					=	"";
	    String reportCategory			=	"";
	    Date fromDate					=	null;
		Date toDate						=	null;
		ArrayList list					=	null;
		ArrayList AppointmentList		=	null;
		
		ArrayList patlist				=	null;
		ArrayList unassignedList		=	null;
		ArrayList tatAnalysisOPDlist	=	null;
		ArrayList patientSourceList		=	null;
		ArrayList externalReferralsList	=	null;
		ArrayList healthCheckReportList	=	null;
		ArrayList opdVisitList			=	null;
		ArrayList <BookBedTbl>curInpatientList 		=	null;
		ArrayList <EpisodeServiceRenderedTbl> procEnctrRprtList = null;
		ArrayList <PatientDetailsTbl> patientCountByAgeList = null;
		ArrayList advicedAdmReports     = null;
		ArrayList opToIpConReports     = null;
		ArrayList doctorConsultationReport     = null;
		ArrayList testFrequencyReport	=	null;
		ArrayList testWiseRegistrationReport	=	null;
		ArrayList discountReport	=	null;
		ArrayList currentInpatientProReport	=	null;
		//Cardiology
		ArrayList tatAnalysisForCardiology=null;
		//Endoscopy
		ArrayList tatAnalysisForEndoscopy=null;
		//Ent
		ArrayList tatAnalysisForEnt		=null;
		
		//Nuclear Medicine
		ArrayList tatAnalysisFoNuclearrMedicine = null;
		//Divya.y
		ArrayList CurrOccList = null;
		ArrayList CurrOccList1 = null;
		ArrayList DischargesList = null;
		ArrayList FollowupsList = null;
		ArrayList AdmissionsList = null;
		ArrayList RegistrationsList = null;
		ArrayList MonthlyRegAgeGenList = null;
		ArrayList MonthlyRegAreaList = null;
		ArrayList MonthlyRegDocDeptList = null;
		ArrayList MonthlyRegCategoryList = null;
		ArrayList MonthlyRegPayerList = null;
		ArrayList MonthlyAdmAgeGenList = null;
		ArrayList MonthlyAdmAreaList = null;
		ArrayList MonthlyAdmDocDeptList = null;
		ArrayList MonthlyAdmCategoryList = null;
		ArrayList MonthlyAdmPayerList = null;
		ArrayList MonthlyFollowAgeGenList = null;
		ArrayList MonthlyFollowAreaList = null;
		ArrayList MonthlyFollowDocDeptList = null;
		ArrayList MonthlyFollowCategoryList = null;
		ArrayList MonthlyFollowPayerList = null;
		ArrayList MonthlyDisAgeGenList = null;
		ArrayList MonthlyDisAreaList = null;
		ArrayList MonthlyDisDocDeptList = null;
		ArrayList MonthlyDisCategoryList = null;
		ArrayList MonthlyDisPayerList = null;
		ArrayList YearlyRegAgeGenList = null;
		ArrayList YearlyRegAreaList = null;
		ArrayList YearlyRegDocDeptList = null;
		ArrayList YearlyRegCategoryList = null;
		ArrayList YearlyRegPayerList = null;
		ArrayList YearlyAdmAgeGenList = null;
		ArrayList YearlyAdmAreaList = null;
		ArrayList YearlyAdmDocDeptList = null;
		ArrayList YearlyAdmCategoryList = null;
		ArrayList YearlyAdmPayerList = null;
		ArrayList YearlyFollowAgeGenList = null;
		ArrayList YearlyFollowAreaList = null;
		ArrayList YearlyFollowDocDeptList = null;
		ArrayList YearlyFollowCategoryList = null;
		ArrayList YearlyFollowPayerList = null;
		ArrayList YearlyDisAgeGenList = null;
		ArrayList YearlyDisAreaList = null;
		ArrayList YearlyDisDocDeptList = null;
		ArrayList YearlyDisCategoryList = null;
		ArrayList YearlyDisPayerList = null;
		ArrayList PatientReferralReportList = null;
		ArrayList<AuditLogTbl> PatientAuditLogReportList = null;
		ArrayList registrationDiscountList  = null;
		ArrayList InpatientDueReportList  = null;
		ArrayList ReferralDoctorReportList  = null;
		ArrayList PatientCategoryChangeReportlist			=	null;
		ArrayList transferPractititonerReportList	=	null;
		String fromTime			=	"";
		String toTime			=	"";
		String patientId        =   "";
		String id ="";
		try{
			if(request.getParameter("fromDate")!=null){
				fromDate1		=	request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null){
				toDate1			=	request.getParameter("toDate");
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId	=	request.getParameter("patientId");
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			 reportCategory = request.getParameter("reportCategory").trim();
			 if(reportCategory.equals("AdmissionIPDEncounterReport")) {
				 reportCategory="AdmissionsIPDEncounterReport";
			 }
		    ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
		    if(request.getParameter("refDoctor") != null && !request.getParameter("refDoctor").equals("")) {
				id = request.getParameter("refDoctor");
				 String finalid [] = id.split("-");
				    id = finalid[1].toString();
			}
		   
		    switch(currentcategories) {
			    case PatientCategoryReport :
			    	list	=	dao.searchPatientCatogeryReport(fromDate,toDate);
			    	break;
			    	
			    case PatientCategoryChangeReport :
			    	PatientCategoryChangeReportlist	=	dao.searchPatientCategoryChangeReport(fromDate,toDate);
			    	break;
			    case TransferPractitionerReport :		    
			    	transferPractititonerReportList = dao.searchTransferPractititonerReport(fromDate,toDate);
				    break;
			    case PatientSourceReport:
			    	patientSourceList	=	dao.searchPatientSourceReport(fromDate,toDate);
			    	break;
			    
			    case PatientDataBase :
			    	patlist	=	dao.searchPatientDataBaseReport(fromDate,toDate);
			    	break;
			    
			    case UnassignedPatients :
			    	unassignedList	=	dao.searchUnassignedPatientsReport(fromDate,toDate);
			    	break;
			    
			    case ExternalReferralsReport :
			    	externalReferralsList	=	dao.searchExternalReferralsReport(fromDate,toDate);
			    	break;
			    
			    case TatRegistrationDesk :
			    	list	=	dao.searchTatRegistrationDeskReport(fromDate,toDate);
				    break;
				    
			    case PatientHistoryReport :
			    	list	=	dao.searchPatientHistoryReport(fromDate,toDate);
				    break;
				    
			    case EveningClinicsReport :
			    	list	=	dao.searchEveningClinicsReport(fromDate,toDate);
				    break;
				    
			    case TrendAnalysisReport :
			    	list	=	dao.searchTrendAnalysisReport(fromDate,toDate);
				    break;
				    
			    case CrossRefferalReport :
			    	list	=	dao.searchCrossRefferalReport(fromDate,toDate);
				    break;
				    
			    case CurrentInPatientCheckList :
			    	curInpatientList	=	dao.searchCurrentInPatientCheckList(fromDate,toDate);
				    break;
				    
			    case AppointmentSchedulingMasterReport :
			    	list	=	dao.searchAppointmentSchedulingMasterReport(fromDate,toDate);
				    break;
				    
			    case AdmissionsIPDEncounterReport :
			    	list	=	dao.searchAdmissionsIPDEncounterReport(fromDate,toDate);
				    break;
				    
			    case OPDVisitReport :
			    	opdVisitList	=	dao.searchOPDVisitReport(fromDate,toDate);
				    break;
				
				    
			    case DailyMonthlyVisitByClinics :
			    	list	=	dao.searchDailyMonthlyVisitByClinics(fromDate,toDate);
				    break;
				    
			    case TATAnalysisReportOPD :
			    	tatAnalysisOPDlist	=	dao.searchTATAnalysisReportOPD(fromDate,toDate);
				    break;
				    
			    case NationalityWiseOPDVisits :
			    	list	=	dao.searchNationalityWiseOPDVisits(fromDate, toDate);
				    break;
				    
			    case DailyMonthlyVisitByPractitioner :
			    	list	=	dao.searchDailyMonthlyVisitByPractitioner(fromDate, toDate);
				    break;
				    
			    case VisitByPractitionerHealthCheckPackage :
				list	=	dao.searchVisitByPractitionerHealthCheckPackage(fromDate, toDate);
				    break;
				    
			    case HealthChecksReport :
			    	healthCheckReportList	=	dao.searchHealthChecksReport(fromDate, toDate);
				    break;
				    
			    case AdviceforAdmissionIPReports :
			    	healthCheckReportList	=	dao.searchAdviceforAdmissionIPReports(fromDate, toDate);
				    break;
				    
			    case OPDTrackSheet :
				    	list	=	dao.searchOPDTrackSheetByDoctor(fromDate, toDate);
				    break;
			    case AdvisedAdmissionReport :
				    	advicedAdmReports	=	dao.searchAdvisedReport(fromDate,toDate);
				    break;
			    case OPtoIPConversionReport :
				    	opToIpConReports	=	dao.searchOPtoIPconversionReport(fromDate,toDate);
				    break;
			    case ProcedureEncounterReport :
                        procEnctrRprtList =dao.searchProcedureEncounterList(fromDate, toDate);
				    break;
			    case PatientAgeRangeReport :
			    	patientCountByAgeList = dao.searchPatientCountByAGE(fromDate,toDate);
				    break;
			    case DoctorConsultationReport :
			    	doctorConsultationReport	=	dao.searchDoctorConsultationReport(fromDate,toDate);
			    break;
			    case TestFrequencyReport :
			    	testFrequencyReport	=	dao.searchTestfrequencyreport(fromDate,toDate);
			    break;
			   case TestWiseRegistrationReport:
			    	testWiseRegistrationReport =dao.searchTestWiseRegistrationReport (fromDate,toDate);
			    break;
			   case TATAnalysisReportForCardiology:
				   tatAnalysisForCardiology=dao.searchTATAnalysisForCardiology(fromDate,toDate);
				   break;
			  
			   case TATAnalysisReportForEndoscopy:
				   tatAnalysisForEndoscopy=dao.searchTATAnalysisForEndoscopy(fromDate,toDate);
				   break;
			   case TATAnalysisReportForENT:
				   tatAnalysisForEnt=dao.searchTATAnalysisForENT(fromDate,toDate);
				   break;
			   case TATAnalysisReportForNuclearMedicine:
				   tatAnalysisFoNuclearrMedicine=dao.searchTATAnalysisForNUclearMed(fromDate,toDate);
				   break;	   
				 
				   
			   case DiscountReport:
			    break;
				// *** CurrentInpatientOccupancyReportPROs by Sunayana Mehar ***
			   case CurrentInpatientOccupancyReportPROs:
			    break;
			    
			    //Divya.y
			   case CurrentOccupancyReport:
				   CurrOccList = dao.searchCurrentOccupancyReport();
				   break;	
				   
			   case Ippatientlist:
				   CurrOccList1 = dao.searchIppatientlistReport();
				   break;
				   
			   case DischargesBetweenAPeriodOfTime:
				   DischargesList = dao.searchDischargesBetweenAPeriodOfTime(fromDate,toDate);
				   break;	
			   case FollowUpsBetweenAPeriodOfTime:
				   FollowupsList = dao.searchFollowUpsBetweenAPeriodOfTime(fromDate,toDate);
				   break;	
			   case AdmissionsBetweenAPeriodOfTime:
				   AdmissionsList = dao.searchAdmissionsBetweenAPeriodOfTime(fromDate,toDate);
				   break;	
			   case RegistrationsBetweenAPeriodOfTime:
				   RegistrationsList = dao.searchRegistrationsBetweenAPeriodOfTime(fromDate,toDate);
				   break;	
			   case MonthlyRegistrationAgeAndGender:
				   MonthlyRegAgeGenList = dao.searchMonthlyRegistrationAgeAndGender(fromDate,toDate);
				   break;	
			   case MonthlyRegistrationArea:
				   MonthlyRegAreaList = dao.searchMonthlyRegistrationArea(fromDate,toDate);
				   break;	
			   case MonthlyRegistrationDoctorAndDept:
				   MonthlyRegDocDeptList = dao.searchMonthlyRegistrationDoctorAndDept(fromDate,toDate);
				   break;	
			   case MonthlyRegistrationCategory:
				   MonthlyRegCategoryList = dao.searchMonthlyRegistrationCategory(fromDate,toDate);
				   break;	
			   case MonthlyRegistrationPayer:
				   MonthlyRegPayerList = dao.searchMonthlyRegistrationPayer(fromDate,toDate);
				   break;	
			   case MonthlyAdmissionAgeAndGender:
				   MonthlyAdmAgeGenList = dao.searchMonthlyAdmissionAgeAndGender(fromDate,toDate);
				   break;	
			   case MonthlyAdmissionArea:
				   MonthlyAdmAreaList = dao.searchMonthlyAdmissionArea(fromDate,toDate);
				   break;	
			   case MonthlyAdmissionDoctorAndDept:
				   MonthlyAdmDocDeptList = dao.searchMonthlyAdmissionDoctorAndDept(fromDate,toDate);
				   break;	
			   case MonthlyAdmissionCategory:
				   MonthlyAdmCategoryList = dao.searchMonthlyAdmissionCategory(fromDate,toDate);
				   break;	
			   case MonthlyAdmissionPayer:
				   MonthlyAdmPayerList = dao.searchMonthlyAdmissionPayer(fromDate,toDate);
				   break;
			   case MonthlyFollowUpAgeAndGender:
				   MonthlyFollowAgeGenList = dao.searchMonthlyFollowUpAgeAndGender(fromDate,toDate);
				   break;	
			   case MonthlyFollowUpArea:
				   MonthlyFollowAreaList = dao.searchMonthlyFollowUpArea(fromDate,toDate);
				   break;	
			   case MonthlyFollowUpDoctorAndDept:
				   MonthlyFollowDocDeptList = dao.searchMonthlyFollowUpDoctorAndDept(fromDate,toDate);
				   break;	
			   case MonthlyFollowUpCategory:
				   MonthlyFollowCategoryList = dao.searchMonthlyFollowUpCategory(fromDate,toDate);
				   break;	
			   case MonthlyFollowUpPayer:
				   MonthlyFollowPayerList = dao.searchMonthlyFollowUpPayer(fromDate,toDate);
				   break;
			   case MonthlyDischargeAgeAndGender:
				   MonthlyDisAgeGenList = dao.searchMonthlyDischargeAgeAndGender(fromDate,toDate);
				   break;	
			   case MonthlyDischargeArea:
				   MonthlyDisAreaList = dao.searchMonthlyDischargeArea(fromDate,toDate);
				   break;	
			   case MonthlyDischargeDoctorAndDept:
				   MonthlyDisDocDeptList = dao.searchMonthlyDischargeDoctorAndDept(fromDate,toDate);
				   break;	
			   case MonthlyDischargeCategory:
				   MonthlyDisCategoryList = dao.searchMonthlyDischargeCategory(fromDate,toDate);
				   break;	
			   case MonthlyDischargePayer:
				   MonthlyDisPayerList = dao.searchMonthlyDischargePayer(fromDate,toDate);
				   break;
			   case YearlyRegistrationAgeAndGender:
				   YearlyRegAgeGenList = dao.searchYearlyRegistrationAgeAndGender(fromDate,toDate);
				   break;	
			   case YearlyRegistrationArea:
				   YearlyRegAreaList = dao.searchYearlyRegistrationArea(fromDate,toDate);
				   break;	
			   case YearlyRegistrationDoctorAndDept:
				   YearlyRegDocDeptList = dao.searchYearlyRegistrationDoctorAndDept(fromDate,toDate);
				   break;	
			   case YearlyRegistrationCategory:
				   YearlyRegCategoryList = dao.searchYearlyRegistrationCategory(fromDate,toDate);
				   break;	
			   case YearlyRegistrationPayer:
				   YearlyRegPayerList = dao.searchYearlyRegistrationPayer(fromDate,toDate);
				   break;
			   case YearlyAdmissionAgeAndGender:
				   YearlyAdmAgeGenList = dao.searchYearlyAdmissionAgeAndGender(fromDate,toDate);
				   break;	
			   case YearlyAdmissionArea:
				   YearlyAdmAreaList = dao.searchYearlyAdmissionArea(fromDate,toDate);
				   break;	
			   case YearlyAdmissionDoctorAndDept:
				   YearlyAdmDocDeptList = dao.searchYearlyAdmissionDoctorAndDept(fromDate,toDate);
				   break;	
			   case YearlyAdmissionCategory:
				   YearlyAdmCategoryList = dao.searchYearlyAdmissionCategory(fromDate,toDate);
				   break;	
			   case YearlyAdmissionPayer:
				   YearlyAdmPayerList = dao.searchYearlyAdmissionPayer(fromDate,toDate);
				   break;
			  
			   case YearlyFollowUpAgeAndGender:
				   YearlyFollowAgeGenList = dao.searchYearlyFollowUpAgeAndGender(fromDate,toDate);
				   break;	
			   case YearlyFollowUpArea:
				   YearlyFollowAreaList = dao.searchYearlyFollowUpArea(fromDate,toDate);
				   break;	
			   case YearlyFollowUpDoctorAndDept:
				   YearlyFollowDocDeptList = dao.searchYearlyFollowUpDoctorAndDept(fromDate,toDate);
				   break;	
			   case YearlyFollowUpCategory:
				   YearlyFollowCategoryList = dao.searchYearlyFollowUpCategory(fromDate,toDate);
				   break;	
			   case YearlyFollowUpPayer:
				   YearlyFollowPayerList = dao.searchYearlyFollowUpPayer(fromDate,toDate);
				   break;
			   case YearlyDischargeAgeAndGender:
				   YearlyDisAgeGenList = dao.searchYearlyDischargeAgeAndGender(fromDate,toDate);
				   break;	
			   case YearlyDischargeArea:
				   YearlyDisAreaList = dao.searchYearlyDischargeArea(fromDate,toDate);
				   break;	
			   case YearlyDischargeDoctorAndDept:
				   YearlyDisDocDeptList = dao.searchYearlyDischargeDoctorAndDept(fromDate,toDate);
				   break;	
			   case YearlyDischargeCategory:
				   YearlyDisCategoryList = dao.searchYearlyDischargeCategory(fromDate,toDate);
				   break;	
			   case YearlyDischargePayer:
				   YearlyDisPayerList = dao.searchYearlyDischargePayer(fromDate,toDate);
				   break;
			   case  PatientReferralReport :
				   PatientReferralReportList = dao.searchPatientReferralReport(fromDate,toDate);
				   break;
				   
			// *** Added by Sunayana Mehar ***
			   case PatientAuditLogReport:
				   PatientAuditLogReportList = dao.searchPatientAuditLogReport(patientId);
				   break;
			   case RegistrationDiscountReport :
				   registrationDiscountList	=	dao.searchRegistrationDiscountReport(fromDate,toDate);
			    	break;
			   case InpatientDueReport :
				   InpatientDueReportList	=	dao.searchInpatientDueReportReport();
			    	break;
			   case ReferralDoctorReport :
				   ReferralDoctorReportList	=	dao.ReferralDoctorReport(fromDate,toDate,id);
			    	break;
				    		
		    }
		    //   Modified End by Pallavi
			request.setAttribute("detailsList", list);
			request.setAttribute("patList", patlist);
			request.setAttribute("unassignedList", unassignedList);
			request.setAttribute("patientSourceList", patientSourceList);
			request.setAttribute("externalReferralsList", externalReferralsList);
			request.setAttribute("tatAnalysisOPDlist", tatAnalysisOPDlist);
			request.setAttribute("healthCheckReportList", healthCheckReportList);
			request.setAttribute("opdVisitList", opdVisitList);
			request.setAttribute("currentInpatientList", curInpatientList);
			request.setAttribute("procedureEncnterRprt", procEnctrRprtList);
			request.setAttribute("patientAgeRangeList", patientCountByAgeList);
			request.setAttribute("advicedAdmReports", advicedAdmReports);
			request.setAttribute("opToIpConReports", opToIpConReports);
			request.setAttribute("DoctorConsultationReport", doctorConsultationReport);
			request.setAttribute("TestFrequencyReport", testFrequencyReport);
			request.setAttribute("TestWiseRegistrationReport",testWiseRegistrationReport);
			request.setAttribute("DiscountReport",discountReport);
			// *** Sunayana Mehar ***
			request.setAttribute("CurrentInpatientOccupancyReportPROs", currentInpatientProReport);
	        //request.setAttribute("visitHealthCheckList", visitHealthCheckList);
			//Cardiology
			request.setAttribute("tatAnalysisForCardiology",tatAnalysisForCardiology);
			//Endoscopy
			request.setAttribute("tatAnalysisForEndoscopy",tatAnalysisForEndoscopy);
			//Ent
			request.setAttribute("tatAnalysisForEnt",tatAnalysisForEnt );
			//Nuclear Medicine
			request.setAttribute("tatAnalysisFoNuclearrMedicine", tatAnalysisFoNuclearrMedicine);
			//Divya.y
			request.setAttribute("CurrOccList", CurrOccList);
			request.setAttribute("CurrOccList1", CurrOccList1);
			request.setAttribute("DischargesList", DischargesList);
			request.setAttribute("FollowupsList", FollowupsList);
			request.setAttribute("AdmissionsList", AdmissionsList);
			request.setAttribute("RegistrationsList", RegistrationsList);
			request.setAttribute("MonthlyRegAgeGenList", MonthlyRegAgeGenList);
			request.setAttribute("MonthlyRegAreaList", MonthlyRegAreaList);
			request.setAttribute("MonthlyRegDocDeptList", MonthlyRegDocDeptList);
			request.setAttribute("MonthlyRegCategoryList", MonthlyRegCategoryList);
			request.setAttribute("MonthlyRegPayerList", MonthlyRegPayerList);
			request.setAttribute("MonthlyAdmAgeGenList", MonthlyAdmAgeGenList);
			request.setAttribute("MonthlyAdmAreaList", MonthlyAdmAreaList);
			request.setAttribute("MonthlyAdmDocDeptList", MonthlyAdmDocDeptList);
			request.setAttribute("MonthlyAdmCategoryList", MonthlyAdmCategoryList);
			request.setAttribute("MonthlyAdmPayerList", MonthlyAdmPayerList);
			request.setAttribute("MonthlyFollowAgeGenList", MonthlyFollowAgeGenList);
			request.setAttribute("MonthlyFollowAreaList", MonthlyFollowAreaList);
			request.setAttribute("MonthlyFollowDocDeptList", MonthlyFollowDocDeptList);
			request.setAttribute("MonthlyFollowCategoryList", MonthlyFollowCategoryList);
			request.setAttribute("MonthlyFollowPayerList", MonthlyFollowPayerList);
			request.setAttribute("MonthlyDisAgeGenList", MonthlyDisAgeGenList);
			request.setAttribute("MonthlyDisAreaList", MonthlyDisAreaList);
			request.setAttribute("MonthlyDisDocDeptList", MonthlyDisDocDeptList);
			request.setAttribute("MonthlyDisCategoryList", MonthlyDisCategoryList);
			request.setAttribute("MonthlyDisPayerList", MonthlyDisPayerList);
			request.setAttribute("YearlyRegAgeGenList", YearlyRegAgeGenList);
			request.setAttribute("YearlyRegAreaList", YearlyRegAreaList);
			request.setAttribute("YearlyRegDocDeptList", YearlyRegDocDeptList);
			request.setAttribute("YearlyRegCategoryList", YearlyRegCategoryList);
			request.setAttribute("YearlyRegPayerList", YearlyRegPayerList);
			request.setAttribute("YearlyAdmAgeGenList", YearlyAdmAgeGenList);
			request.setAttribute("YearlyAdmAreaList", YearlyAdmAreaList);
			request.setAttribute("YearlyAdmDocDeptList", YearlyAdmDocDeptList);
			request.setAttribute("YearlyAdmCategoryList", YearlyAdmCategoryList);
			request.setAttribute("YearlyAdmPayerList", YearlyAdmPayerList);
			request.setAttribute("YearlyFollowAgeGenList", YearlyFollowAgeGenList);
			request.setAttribute("YearlyFollowAreaList", YearlyFollowAreaList);
			request.setAttribute("YearlyFollowDocDeptList", YearlyFollowDocDeptList);
			request.setAttribute("YearlyFollowCategoryList", YearlyFollowCategoryList);
			request.setAttribute("YearlyFollowPayerList", YearlyFollowPayerList);
			request.setAttribute("YearlyDisAgeGenList", YearlyDisAgeGenList);
			request.setAttribute("YearlyDisAreaList", YearlyDisAreaList);
			request.setAttribute("YearlyDisDocDeptList", YearlyDisDocDeptList);
			request.setAttribute("YearlyDisCategoryList", YearlyDisCategoryList);
			request.setAttribute("YearlyDisPayerList", YearlyDisPayerList);
			request.setAttribute("PatientAuditLogReportList", PatientAuditLogReportList);
			request.setAttribute("patientreferralList", PatientReferralReportList);
			request.setAttribute("registrationDiscountList", registrationDiscountList);
			request.setAttribute("InpatientDueReportList", InpatientDueReportList);
			request.setAttribute("ReferralDoctorReportList", ReferralDoctorReportList);
			request.setAttribute("PatientCategoryChangeReportlist", PatientCategoryChangeReportlist);
			request.setAttribute("transferPractititonerReportList", transferPractititonerReportList);
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		request.setAttribute("fromTime", fromTime);
		request.setAttribute("toTime", toTime);
		request.setAttribute("patientId", patientId);
		request.setAttribute("reportCategory", reportCategory);
		request.setAttribute("AppointmentList", AppointmentList);
		return mapping.findForward("success");
	}
public enum ReportCategory {
	PatientCategoryReport,
	PatientSourceReport,
	PatientDataBase,
	UnassignedPatients,
	ExternalReferralsReport,
	TatRegistrationDesk,
	PatientHistoryReport,
	EveningClinicsReport,
	TrendAnalysisReport,
	CrossRefferalReport,
	CurrentInPatientCheckList,
	AppointmentSchedulingMasterReport,
	AdmissionsIPDEncounterReport,
	OPDVisitReport,
	DailyMonthlyVisitByClinics,
	TATAnalysisReportOPD,
	NationalityWiseOPDVisits,
	DailyMonthlyVisitByPractitioner,
	VisitByPractitionerHealthCheckPackage,
	HealthChecksReport,
	AdviceforAdmissionIPReports,
	OPDTrackSheet,
	AdvisedAdmissionReport,
	OPtoIPConversionReport,
	ProcedureEncounterReport,
	PatientAgeRangeReport,
	DoctorConsultationReport,
	TestFrequencyReport,
	TestWiseRegistrationReport,
	DiscountReport,
	CurrentInpatientOccupancyReportPROs,
	TATAnalysisReportForCardiology,
	TATAnalysisReportForEndoscopy,
	TATAnalysisReportForENT,
	TATAnalysisReportForNuclearMedicine,
	CurrentOccupancyReport, 
	Ippatientlist,
	DischargesBetweenAPeriodOfTime, 
	FollowUpsBetweenAPeriodOfTime, 
	AdmissionsBetweenAPeriodOfTime, 
	RegistrationsBetweenAPeriodOfTime,
	MonthlyRegistrationAgeAndGender,
	MonthlyRegistrationArea,
	MonthlyRegistrationDoctorAndDept,
	MonthlyRegistrationCategory,
	MonthlyRegistrationPayer,
	MonthlyAdmissionAgeAndGender,
	MonthlyAdmissionArea,
	MonthlyAdmissionDoctorAndDept,
	MonthlyAdmissionCategory,
	MonthlyAdmissionPayer,
	MonthlyFollowUpAgeAndGender, 
	MonthlyFollowUpArea, 
	MonthlyFollowUpDoctorAndDept,
	MonthlyFollowUpCategory, 
	MonthlyFollowUpPayer,
	MonthlyDischargeAgeAndGender, 
	MonthlyDischargeArea, 
	MonthlyDischargeDoctorAndDept, 
	MonthlyDischargeCategory, 
	MonthlyDischargePayer, 
	YearlyRegistrationAgeAndGender, 
	YearlyRegistrationArea, 
	YearlyRegistrationDoctorAndDept, 
	YearlyRegistrationCategory, 
	YearlyRegistrationPayer, 
	YearlyAdmissionAgeAndGender, 
	YearlyAdmissionDoctorAndDept, 
	YearlyAdmissionArea, 
	YearlyAdmissionCategory, 
	YearlyAdmissionPayer, 
	YearlyFollowUpAgeAndGender,
	YearlyFollowUpArea, 
	YearlyFollowUpDoctorAndDept,
	YearlyFollowUpCategory, 
	YearlyFollowUpPayer, 
	YearlyDischargeAgeAndGender, 
	YearlyDischargeArea, 
	YearlyDischargeDoctorAndDept, 
	YearlyDischargeCategory, 
	YearlyDischargePayer,
	PatientAuditLogReport, PatientReferralReport,
	RegistrationDiscountReport,
	PatientCategoryChangeReport,
	InpatientDueReport,
	ReferralDoctorReport,
	TransferPractitionerReport
  }
}