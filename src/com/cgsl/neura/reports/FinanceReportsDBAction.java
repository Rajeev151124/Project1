package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes"})
public class FinanceReportsDBAction extends DispatchAction {
	
	FinanceReportsDao dao	=	new FinanceReportsDao();
	Utility util 			= 	Utility.getInstance();

	public ActionForward dailyCollectionReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		ArrayList ipbilllist    =   null;
		ArrayList cancelList	=	null;
		String doctoeID			=	"";
		String materialId		=	"";
		String materialGroupSpId=   "";
		String deptId 			= "";
		ArrayList userSummeryReport =  null;
		String paymentCategory	=	"";
		String episodeTypeId="";

		try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(request.getParameter("doctorID")!=null && !request.getParameter("doctorID").equals("")){
	    		doctoeID		=	request.getParameter("doctorID");
	    	}
	    	if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
	    		materialId		=	request.getParameter("materialId");
	    	}
	    	if(request.getParameter("materialGroup")!=null && !request.getParameter("materialGroup").equals("")){
	    		materialGroupSpId		=	request.getParameter("materialGroup");
	    	}
	    	if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
	    		deptId		=	request.getParameter("deptId");
	    	}
	    	if(request.getParameter("episodeTypeId")!=null && !request.getParameter("episodeTypeId").equals("")){
	    		episodeTypeId=request.getParameter("episodeTypeId");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate				=	util.convertStringToDateFormat(toDate1);
	    	}
	    	
	    	 //   Replaced if conditions using switch by Pallavi
	    	paymentCategory = request.getParameter("paymentCategory").trim();
	    	PaymentCategory currentcategories = PaymentCategory.valueOf(paymentCategory);
		    switch(currentcategories) {
		    
		    
		        case PayerPatientDueReport :
		     	   list	=	dao.payerPatientDueReport(fromDate,toDate);
		            break;
		    
		    
		           case DayCareFinalBillReport :
		    	   list	=	dao.dayCareFinalBillReport(fromDate,toDate);
		            break;
		    
			    case DailyCollectionReport :
			    	list	=	dao.dailyCollectionReportUsingProcedure(fromDate,toDate);
			    break;
			    
			    case DailyRefundReport :
			    	list	=	dao.dailyRefundReport(fromDate,toDate);
			    break;
	    	
			    case DailySummary :
			    	list	=	dao.dailySummary(fromDate,toDate);
			    break;
	    	
			    case UserWiseDailyCollections :
			    	userSummeryReport	=	dao.userWiseDailyCollectionsSummeryReport(fromDate, toDate);
		    		request.setAttribute("paymentCategoryMap", userSummeryReport);
			    break;
	    	
			    case UserWiseDailyCollectionReport :
		    		list	=   dao.userWiseDailyCollectionsProcedure(fromDate,toDate,episodeTypeId);
		    		request.setAttribute("episodeTypeId",episodeTypeId);
			    break;
			    
			    case RegistrationOverDue :
			    	list	=	dao.registrationOverDue(fromDate,toDate);
			    break;
			    
			    case DoctorsWiseDailyRevenue :
		    		list = dao.doctorsWiseDailyRevenueReport(fromDate, toDate);
			    break;
			    
			    case DoctorWiseSummerRevenue :
			    	list	=	dao.doctorWiseSummerRevenue(fromDate,toDate);
			    break;
	    	
			    case AllDoctorsWiseDailyRevenueForOpd :
			    	list	=	dao.allDoctorsWiseDailyRevenueForOpd(fromDate,toDate);
			    break;
	    	
			    case AllDoctorsWiseDailyRevenueForIpd :
			    	
		    		list	=	dao.allDoctorsWiseDailyRevenueForIpd(fromDate,toDate);
			    break;
	    	
			    case AllDoctorsWiseDailyForOpdCorporate :
			    	list	=	dao.allDoctorsWiseDailyForOpdCorporate(fromDate,toDate);
			    break;
	    	
			    case AllDoctorsWiseDailyRevenueForOpdOutStanding :
			    	list	=	dao.allDoctorsWiseDailyRevenueForOpdOutStanding(fromDate,toDate);
			    break;
			    
			    case DoctorsWiseDailyReport :
			    	list	=	dao.doctorsWiseDailyReport(fromDate,toDate,doctoeID);
			    break;
			    
			    case DoctorsWiseDailyRevenueSum :
			    	
		    		list	=	dao.doctorsWiseDailyRevenueSum(fromDate,toDate);
			    break;
			    
			    case DoctorsWiseOutPatientsSum :
			    	list	=	dao.doctorsWiseOutPatientsSum(fromDate,toDate);
			    break;
	    	
			    case SpecialityWiseSummary :
			    	list	=	dao.getSpecialityWiseRevenueSummaryReport(fromDate,toDate);
			    break;
	    	
			    case ServiceWiseReport :
			    	list	=	dao.serviceWiseReport(fromDate,toDate);
			    break;
			    
			    case ServiceWiseSumReport :
			    	list	=	dao.serviceWiseSumReport(fromDate,toDate);
			    break;
	    	
			    case OPBillDueReport :
			    	list	=	dao.searchOPBillDueReport(fromDate,toDate);
			    break;
			    
			    case OpPharBillDueReport :
			    	list	=	dao.searchOpPharmacyBillDueReport(fromDate,toDate);
			    break;
	    	
			    case OPBillRegisterReport :
			    	list	=	dao.getOPBillRegisterReport(fromDate,toDate);
					cancelList=dao.getCancelledBillRegisterReport(fromDate,toDate);
			    break;
	    	
			    case IPCashBillReport :
			    	list	=	dao.getIpCashBillReport(fromDate,toDate);
			    break;
	    	
			    case payerWiseRevenueAndOutStanding :
			    	list = dao.getPayerWiseRevAndOutStanding(fromDate,toDate);
			    break;
	    	
	    	 	case CorpWiseDischargeRevenueReport :
			    	list	=	dao.searchCorpWiseDischargeRevenueReport(fromDate,toDate);
			    break;
	    	
	    		case PayerWiseRevenue :
			    	list	=	dao.searchPayerWiseRevenue(fromDate,toDate);
			    break;
	    	
	    		case InpatientsAdmittedReports :
					list	=	dao.inpatientsAdmittedReports(fromDate,toDate);//Using Proc
			    break;
			
				case bedOccupiedDays :
					list	=	dao.getBedOccupiedDays(fromDate,toDate);
			    break;

				case IPCreditBillReport :
					list	=	dao.getIPCreditBillReport(fromDate,toDate);
			    break;
				
				case DocAppttknButNtComeReport :
					list	=	dao.getDocAppttknButNtComeReport(fromDate,toDate);
			    break;
			
				case IPDischargePendingReport :
					list	=	dao.getIpPatientDischargePendingReport(fromDate,toDate);
			    break;
			
				case IPDischargeReport :
					list	=	dao.getIpPatientDischargeReport(fromDate,toDate);
			    break;
			
				case SalesReport :
					list	=	dao.salesReportUsingProcedure(fromDate,toDate);
			    break;
			
				case SegmentWiseSalesReport :
					list	=	dao.segmentWiseSalesReportUsingProcedure(fromDate, toDate);
			    break;
			
				case SubSegmentWiseSalesReport :
					list	=	dao.subSegmentWiseSalesReportUsingProcedure(fromDate, toDate);
			    break;
			    
			    case scrollReport :
					
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				list		=	dao.getScrollReport(fromDate,toDate,user.getUserName());
			    break;
			
				case DoctorWiseRevenueSummary :
					list	=	dao.docWiseRevSummeryReportUsingProc(fromDate,toDate);
			    break;
						
				case AvgOperatingRevenueReprtPerBed :
					list = dao.AvgOperatingRevenueReprtPerBed(fromDate,toDate);
			    break;

				case DiscountCancelRefundReport :
					list	=	dao.discountCancelRefundReport(fromDate,toDate);
			    break;
			
				case BillOutstandingReport :
					list    =	dao.getBillOutstandingReport(fromDate,toDate);   
			    break;
			
				case TotalSalesReport :
					list    =	dao.getTotalSalesReportUsingProcedure(fromDate,toDate);  
			    break;
			
				case IpDischargeListReport :
					list    =	dao.getipDischargeList(fromDate,toDate); 
			    break;
			
				case TATReport :
					list    =	dao.getTATReport(fromDate,toDate);  
			    break;
			    
				case PaymentModeDetails :
					list    =	dao.getPaymentModeDetailsReport(fromDate,toDate);  
			    break;
			    
				case corporatepayment :
					list    =	dao.getCorporatePayment(fromDate,toDate);  
			    break;
			    //start of FINANCE REPORTS DETAILED
				case PatientLedgerReport :
					list    =	dao.getPatientLedgerReport(fromDate,toDate);  
			    break;
				case ARSDuesReport :
					list    =	dao.getARSDuesReport(fromDate,toDate);  
			    break;
				case CompanyWiseDisallowanceReport :
					list    =	dao.getCompanyWiseDisallowanceReport(fromDate,toDate);  
			    break;
				case CashDuesIP :
					list    =	dao.getCashDuesIP(fromDate,toDate);  
			    break;
				case AllCompanySummaryReport :
					list    =	dao.getAllCompanySummaryReport(fromDate,toDate);  
			    break;
				case ServiceWiseCollectionReport :
					list    =	dao.getServiceWiseCollectionReport(fromDate,toDate);  
			    break;
				case SpecialDepositLedgerReport :
					list    =	dao.getSpecialDepositLedgerReport(fromDate,toDate);  
			    break;
				case RadiotherapyFractionsConsolidatedReport :
					list    =	dao.getRadiotherapyFractionsConsolidatedReport(fromDate,toDate);  
			    break;
				case DoctorWiseRadiotherapyConsolidatedReport :
					list    =	dao.getDoctorWiseRadiotherapyConsolidatedReport(fromDate,toDate);  
			    break;
				case RTDuesReport  :
					list    =	dao.getRTDuesReport (fromDate,toDate);  
			    break;
				case ScrollReport :
					list    =	dao.getScrollReport(fromDate,toDate);  
			    break;
				case CreditCardCollectionReport :
					list    =	dao.getCreditCardCollectionReport(fromDate,toDate);  
			    break;
				case ChequeCollectionsReport :
					list    =	dao.getChequeCollectionsReport(fromDate,toDate);  
			    break;
				case CashBookReport :
					list    =	dao.getCashBookReport(fromDate,toDate);  
			    break;
				case DepartmentWiseCollectionsDetailReport :
					list    =	dao.getDepartmentWiseCollectionsDetailReport(fromDate,toDate);  
			    break;
				case DepartmentWiseserviceCollectionsReport :
					list    =	dao.getDepartmentWiseserviceCollectionsReport(fromDate,toDate);  
			    break;
				case DepartmentWiseCollectionsConsolidated :
					list    =	dao.getDepartmentWiseCollectionsConsolidated(fromDate,toDate);  
			    break;
				case Discountsperiodreport :
					list    =	dao.getDiscountsperiodreport(fromDate,toDate);  
			    break;
				case RTServiceFraction :
					list    =	dao.getRtservicefraction(fromDate,toDate);  
			    break;
				case Rtdoctorfraction :
					list    =	dao.getRtdoctorfraction(fromDate,toDate);  
			    break;
				case CashDuesOP :
					list    =	dao.getCashDuesOP(fromDate,toDate);  
			    break;
				case IPDepartmentWiseCollectionsDetailReport :
					list    =	dao.getIPDepartmentWiseCollectionsDetailReport(fromDate,toDate);  
			    break;
				case IPDepartmentWiseServiceCollectionsReport :
					list    =	dao.getIPDepartmentWiseServiceCollectionsReport(fromDate,toDate);  
			    break;
				case IPDepartmentWiseCollectionsConsolidated :
					list    =	dao.getIPDepartmentWiseCollectionsConsolidated(fromDate,toDate);  
			    break;
				case CreditDuesReport :
					list    =	dao.getCreditDuesReport(fromDate,toDate);  
			    break;
				case CompanyWiseOutstandingReport :
					list    =	dao.getCompanyWiseOutstandingReport(fromDate,toDate);  
					break;
				case OPCreditBillsList :
					list    =	dao.getOPCreditBillsList(fromDate,toDate);  
					break;
				case AllDoctorAndSpecialityWiseDailyRevForOPD :
					list    =	dao.getAllDoctorAndSpecialityWiseDetailedRevForOPD(fromDate,toDate);  
					break;
				case AllDoctorAndSpecialityWiseDetailedRevForIPD :
					list    =	dao.getAllDoctorAndSpecialityWiseDetailedRevForIPD(fromDate,toDate);  
					break;
				case AllDoctorAndSpecialityWiseRevForOPD :
					list    =	dao.getAllDoctorAndSpecialityWiseRevForOPD(fromDate,toDate);  
					break;
				case AllDoctorAndSpecialityWiseRevForIPD :
					list    =	dao.getAllDoctorAndSpecialityWiseRevForIPD(fromDate,toDate);  
					break;
				case ItemWiseReport :
					list	=	dao.getItemWiseReport(fromDate, toDate, materialId,materialGroupSpId,deptId);
					break;
				case DoctorAndSpecialityWiseTotalRevenue :
					list	=	dao.getDoctorAndSpecialityWiseTotalRevenue(fromDate, toDate);
					break;
				 case IPBillDueReport :
					 ipbilllist	=	dao.searchIPBillDueReport(fromDate,toDate);
				    break;
				case PrivilegecardRenewalReport :
					list=	dao.getPreviliegeCardReport (fromDate,toDate);
				    break;
				case PackageAnalysisReport :
					list=	dao.getPackageAnalysisReport (fromDate,toDate);
				    break;
				case PatientCashDueReport :
					list=	dao.getPatientCashDueReport (fromDate,toDate);
				    break;
				case EmergencyReport :
					list=	dao.emergencypatient (fromDate,toDate);
				    break;
				case OPPaymentDetailsReport :
					ipbilllist	=	dao.searchOPPaymentDetailsReport(fromDate,toDate);
				    break;   
				case SpecialDeposits : 
			    	list	=	dao.searchSpecialDepositsReport(fromDate,toDate);//added by saipriya for special deposit report
			    break;
				
		    }
		    request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("paymentCategory", paymentCategory);
	    	request.setAttribute("paymentCategoryList", list);
	    	request.setAttribute("cancelledList", cancelList);
	    	request.setAttribute("materialId", materialId);
	    	request.setAttribute("ipbillDueList", ipbilllist);
		    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
	
	    public enum PaymentCategory {
	    	PayerPatientDueReport,
	    	DayCareFinalBillReport,
	    	DailyCollectionReport,
	    	DailyRefundReport,
	    	DailySummary,
	    	UserWiseDailyCollections,
	    	UserWiseDailyCollectionReport,
	    	RegistrationOverDue,
	    	DoctorsWiseDailyRevenue,
	    	DoctorWiseSummerRevenue,
	    	AllDoctorsWiseDailyRevenueForOpd,
	    	AllDoctorsWiseDailyRevenueForIpd,
	    	AllDoctorsWiseDailyForOpdCorporate,
	    	AllDoctorsWiseDailyRevenueForOpdOutStanding,
	    	DoctorsWiseDailyReport,
	    	DoctorsWiseDailyRevenueSum,
	    	DoctorsWiseOutPatientsSum,
	    	SpecialityWiseSummary,
	    	ServiceWiseReport,
	    	ServiceWiseSumReport,
	    	OPBillDueReport,
	    	OpPharBillDueReport,
	    	OPBillRegisterReport,
	    	IPCashBillReport,
	    	payerWiseRevenueAndOutStanding,
	    	CorpWiseDischargeRevenueReport,
	    	PayerWiseRevenue,
	    	InpatientsAdmittedReports,
	    	bedOccupiedDays,
	    	IPCreditBillReport,
	    	DocAppttknButNtComeReport,
	    	IPDischargePendingReport,
	    	IPDischargeReport,
	    	SalesReport,
	    	SegmentWiseSalesReport,
	    	SubSegmentWiseSalesReport,
	    	scrollReport,
	    	DoctorWiseRevenueSummary,
	    	AvgOperatingRevenueReprtPerBed,
	    	DiscountCancelRefundReport,
	    	BillOutstandingReport,
	    	TotalSalesReport,
	    	IpDischargeListReport,
	    	TATReport,
	      	PaymentModeDetails,
	      	corporatepayment,
	      	//FINANCE REPORTS DETAILED
	      	PatientLedgerReport, 
	      	ARSDuesReport, 
	      	CompanyWiseDisallowanceReport, 
	      	AllCompanySummaryReport,
	      	CashDuesIP, 
	    	ServiceWiseCollectionReport, 
	      	SpecialDepositLedgerReport,
	      	RadiotherapyFractionsConsolidatedReport, 
	      	DoctorWiseRadiotherapyConsolidatedReport, 
	      	RTDuesReport, 
	      	CashBookReport, 
	      	ScrollReport, 
	      	CreditCardCollectionReport, 
	      	ChequeCollectionsReport, 
	      	DepartmentWiseCollectionsDetailReport, 
	      	DepartmentWiseserviceCollectionsReport,
	      	DepartmentWiseCollectionsConsolidated,
	      	Discountsperiodreport,
	      	RTServiceFraction,
	      	Rtdoctorfraction,
	      	CashDuesOP, 
	      	IPDepartmentWiseCollectionsDetailReport, 
	      	IPDepartmentWiseServiceCollectionsReport, 
	      	IPDepartmentWiseCollectionsConsolidated,
			CreditDuesReport, 
			CompanyWiseOutstandingReport, 
			OPCreditBillsList,
			//DOCTOR WISE FINANCE REPORTS
			AllDoctorAndSpecialityWiseDailyRevForOPD,
			AllDoctorAndSpecialityWiseDetailedRevForIPD,
			AllDoctorAndSpecialityWiseRevForOPD,
			AllDoctorAndSpecialityWiseRevForIPD,
			ItemWiseReport,
			DoctorAndSpecialityWiseTotalRevenue, 
			IPBillDueReport,
			PrivilegecardRenewalReport,
			PackageAnalysisReport,
			PatientCashDueReport,
			EmergencyReport,
			SpecialDeposits,
			OPPaymentDetailsReport
	      }
	    
	    
	public ActionForward displayScrollReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Date fromDate			=	null;
		Date toDate				=	null;
		Date fromDateWithTime	= null ;
    	Date toDateWithTime		= null ;
		String fromDate1		=	"";
		String toDate1			=	"";
		boolean  flag			=	 false;
		SimpleDateFormat fsdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate				=	util.convertStringToDateFormat(toDate1);
	    	}
	    	if(request.getParameter("fromTime")!=null && !request.getParameter("fromTime").equals("")){
	    		fromDateWithTime = fsdf.parse(fromDate1+" "+request.getParameter("fromTime"));
	    	}else{
	    		fromDateWithTime = fsdf.parse(fromDate1+" "+"00:01");
	    	}
	    	if(request.getParameter("toTime")!=null && !request.getParameter("toTime").equals("")){
	    		toDateWithTime = fsdf.parse(toDate1+" "+request.getParameter("toTime"));
	    	}else{
	    		toDateWithTime = fsdf.parse(toDate1+" "+"23:59");
	    	}
	    	HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"%";
			
			flag =dao.PrintScrollReport(fromDate,toDate,genBy,request,fromDateWithTime,toDateWithTime);
			if(flag){
				request.setAttribute("open", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	    
	public ActionForward displayScrollReport1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Date fromDate			=	null;
		Date toDate				=	null;
		String fromDate1		=	"";
		String toDate1			=	"";
		Integer userId=0;			
		boolean  flag			=	 false;
		try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate				=	util.convertStringToDateFormat(toDate1);
	    	}
	    	if((request.getParameter("userID")!=null) && !(request.getParameter("userID").equals(""))){
	    		userId		=	Integer.valueOf(request.getParameter("userID"));
	    		UserProfilesTbl user1 = dao.selectUserBean(userId);
		    	String genBy			=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				flag =dao.PrintScrollReport(fromDate,toDate,genBy,request);
	    	}
	    	else{
	    		flag =dao.PrintConsolidatedScrollReport(fromDate,toDate,request);
	    	}
			if(flag){
				request.setAttribute("open", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	
}