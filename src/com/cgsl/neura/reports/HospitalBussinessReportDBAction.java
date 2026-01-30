package com.cgsl.neura.reports;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class HospitalBussinessReportDBAction extends DispatchAction{
	org.apache.log4j.Logger log=Logger.getLogger(HospitalBussinessReportDBAction.class);
	
		Utility	util		=	Utility.getInstance();
		HospitalBusinessReportDAO dao	= new HospitalBusinessReportDAO();
		public ActionForward printHospitalBusinessReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			String fromDate1				           =	"";
			String toDate1					           =	"";
		    String reportCategory			           =	"";
		    Date fromDate					           =	null;
			Date toDate						           =	null;
			String fromTime			= "";
			String toTime			= "";
			ArrayList HospitalBusinessReportList		    = null;
			ArrayList DeptWiseDiagnstAmtCountReportList		= null;
			ArrayList OPDDoctorWiseCollectionReportList     = null;
			ArrayList InhouseDoctorEarningReportList     = null;
			ArrayList OPDDeptWiseDoctorCollectionReportList     = null;
			ArrayList OPDSalesReportList     = null;
			ArrayList IPDBusinessReportList     = null;
			ArrayList DepartmentWiseDoctorWisepatientCountReportList=null;
			ArrayList DoctorWiseIntensiveReportList=null;
			ArrayList DeptWiseDoctorBusinessList=null;
			ArrayList DailyMISReportList=null;
			ArrayList DoctorWiseCurrentInPatientList   = null;
			ArrayList IpdReportList   = null;
			ArrayList DeptPendingList   = null;
			ArrayList DepartmentWiseBusinessForIPDList = null;
			ArrayList OpdDiagnosisFinalReportList = null;
			
			ArrayList DailysisReportList = null;
			
			ArrayList DoctorWiseInvestigationList = null;
			
			ArrayList DoctorPerformanceReportList = null;
			
			ArrayList DailySalesreportList = null;
			ArrayList MonthlyMISReportList = null;
			
			
			try{
				if(request.getParameter("fromDate")!=null){
					fromDate1		=	request.getParameter("fromDate");
				}
				if(request.getParameter("toDate")!=null){
					toDate1			=	request.getParameter("toDate");
				}
				if(fromDate1 != null && !fromDate1.equals("")) {
					fromDate		=	util.convertStringToDateFormat(fromDate1);
				}
				if(toDate1 != null && !toDate1.equals("")) {
					toDate			=	util.convertStringToDateFormat(toDate1);
				}
				
				if(request.getParameter("fromTime")!=null && !request.getParameter("fromTime").equals("")){
		    		fromTime			= request.getParameter("fromTime");
		    	}
		    	if(request.getParameter("toTime")!=null && !request.getParameter("toTime").equals("")){
		    		toTime			= request.getParameter("toTime");
		    	}
		    	reportCategory = request.getParameter("reportCategory").trim();
			    ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
			    
			    switch(currentcategories) {
			    case DoctorWiseCurrentInPatient : 
			    	DoctorWiseCurrentInPatientList     	          =	dao.searchDoctorWiseCurrentInPatient();
			    	 break;
			    case IpdReport : 
			    	IpdReportList     	                        =	dao.searchIpdReport(fromDate,toDate);
			    	 break;
			    case DeptWisePendingList : 
			    	DeptPendingList     	                        =	dao.searchDeptPendingList(fromDate,toDate);
			    	 break;
			    	 
				    case OPDBusinessReport : 
				    	HospitalBusinessReportList     	          =	dao.searchHospitalBusinessReport(fromDate,toDate);
				    	 break;
				    case DeptWiseDiagnstAmtCountReport : 
				    	DeptWiseDiagnstAmtCountReportList     	  =	dao.searchDeptWiseDiagnstAmtCountReport(fromDate,toDate);
				    	 break;
				    case OPDDoctorWiseCollectionReport : 
				    	OPDDoctorWiseCollectionReportList     	  =	dao.searchOPDDoctorWiseCollectionReport(fromDate,toDate);
				    	 break;
				    case InhouseDoctorEarningReport : 
				    	InhouseDoctorEarningReportList     	      =	dao.searchInhouseDoctorEarningReport(fromDate,toDate);
				    	 break;
				    case OPDDeptWiseDoctorCollectionReport : 
				    	OPDDeptWiseDoctorCollectionReportList     =	dao.searchOPDDeptWiseDoctorCollectionReport(fromDate,toDate);
				    	 break;
				    case OPDSalesReport : 
				    	OPDSalesReportList     	                  =	dao.searchOPDSalesReport(fromDate,toDate);
				    	 break;
				    case IPDBusinessReport :
				    	IPDBusinessReportList                     = dao.searchIPDBusinessReport(fromDate,toDate);
				    	 break;
				    case DepartmentWiseDoctorWisepatientCountReport :
				    	DepartmentWiseDoctorWisepatientCountReportList = dao.searchDepartmentWiseDoctorWisepatientCountReport(fromDate,toDate);
				    	 break;
				    case  DoctorWiseIntensiveReport:
				    	DoctorWiseIntensiveReportList=dao.searchDoctorWiseIntensiveReport(fromDate,toDate);
				        break;
				        
				    case  DeptWiseDoctorBusiness:
				    	DeptWiseDoctorBusinessList=dao.searchDeptWiseDoctorBusiness(fromDate,toDate);
				        break;
				    case  DailyMISReport:
				    	DailyMISReportList = dao.searchDailyMISReport(fromDate);
				        break;
				    case  DepartmentWiseBusinessForIPD:
				    	DepartmentWiseBusinessForIPDList = dao.searchDepartmentWiseBusinessForIPDReport(fromDate,toDate);
				        break;
				    case  OpdDiagnosisFinalReport:
				    	OpdDiagnosisFinalReportList = dao.searchOpdDiagnosisFinalReport(fromDate,toDate);
				        break;
				        
				    case  DailysisReport:
				    	DailysisReportList = dao.searchDailysisReport(fromDate,toDate);
				        break;   
				        
				    case  DoctorwiseInvestigationReport:
				    	DoctorWiseInvestigationList = dao.searchDoctorWiseInvestigation(fromDate,toDate);
				        break;    
				        
				        
				    case  DoctorPerformanceReport:
				    	DoctorPerformanceReportList = dao.searchDoctoPerformanceReport(fromDate,toDate);
				        break; 
				        
				        
				    case  DailySalesreport:
	                 DailySalesreportList = dao.searchDailySalesreport(fromDate,toDate);
				        break; 
				       
				    case  MonthlyMISReport:
				    	MonthlyMISReportList = dao.searchMonthlyMISReport(fromDate,toDate);
					        break; 
				        
				        
				        
			    }
			    request.setAttribute("OPDBusinessReport", HospitalBusinessReportList);
			    request.setAttribute("DeptWiseDiagnstAmtCountReport", DeptWiseDiagnstAmtCountReportList);
			    request.setAttribute("OPDDoctorWiseCollectionReport", OPDDoctorWiseCollectionReportList);
			    request.setAttribute("InhouseDoctorEarningReport", InhouseDoctorEarningReportList);
			    request.setAttribute("OPDDeptWiseDoctorCollectionReport", OPDDeptWiseDoctorCollectionReportList);
			    request.setAttribute("OPDSalesReport", OPDSalesReportList);
			    request.setAttribute("IPDBusinessReport", IPDBusinessReportList);
			    request.setAttribute("DepartmentWiseDoctorWisepatientCountReport", DepartmentWiseDoctorWisepatientCountReportList);
			    request.setAttribute("DoctorWiseIntensiveReport", DoctorWiseIntensiveReportList);
			    request.setAttribute("DeptWiseDoctorBusiness", DeptWiseDoctorBusinessList);
			    request.setAttribute("DailyMISReport", DailyMISReportList);
			    request.setAttribute("DepartmentWiseBusinessForIPD", DepartmentWiseBusinessForIPDList);
			    request.setAttribute("DoctorWiseCurrentInPatient", DoctorWiseCurrentInPatientList);
			    request.setAttribute("IpdReport", IpdReportList);
			    request.setAttribute("DeptWisePendingList", DeptPendingList);
			    request.setAttribute("OpdDiagnosisFinalReport", OpdDiagnosisFinalReportList);
			    
			    request.setAttribute("DailysisReport", DailysisReportList);
			    request.setAttribute("DoctorWiseInvestigationReport", DoctorWiseInvestigationList);
			    request.setAttribute("DoctorPerformanceReport", DoctorPerformanceReportList);
			    request.setAttribute("DailySalesreport", DailySalesreportList);
			    request.setAttribute("MonthlyMISReport", MonthlyMISReportList);
			    
			    
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			request.setAttribute("fromDate", fromDate);
			request.setAttribute("toDate", toDate);
			request.setAttribute("fromTime", fromTime);
			request.setAttribute("toTime", toTime);
			
			request.setAttribute("reportCategory", reportCategory);
			return mapping.findForward("success");
		}
			public enum ReportCategory {
				OPDBusinessReport,
				DeptWiseDiagnstAmtCountReport,
				OPDDoctorWiseCollectionReport,
				InhouseDoctorEarningReport,
				OPDDeptWiseDoctorCollectionReport,
				OPDSalesReport,
				IPDBusinessReport,
				DepartmentWiseDoctorWisepatientCountReport,
				DoctorWiseIntensiveReport,
				DeptWiseDoctorBusiness,
				DailyMISReport,
				DoctorWiseCurrentInPatient,
				IpdReport,
				DeptWisePendingList,
				DepartmentWiseBusinessForIPD,
				OpdDiagnosisFinalReport,
				DailysisReport,
				DoctorwiseInvestigationReport,
				DoctorPerformanceReport,
				DailySalesreport,
				MonthlyMISReport
				
			}
	}
