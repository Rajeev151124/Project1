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

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class LabReportsDBAction extends DispatchAction{
	org.apache.log4j.Logger log=Logger.getLogger(LabReportsDBAction.class);
	Utility	util		=	Utility.getInstance();
	LabReportsDAO dao	= new LabReportsDAO();
	public ActionForward printLABReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1				           =	"";
		String toDate1					           =	"";
	    String reportCategory			           =	"";
	    Date fromDate					           =	null;
		Date toDate						           =	null;
		ArrayList testFrequencyReport	           =	null;
		ArrayList testWiseRegistrationReport	   =	null;
		ArrayList repeatTestReport	               =	null;
		ArrayList testWiseSampleCollectionReport   =	null;
		ArrayList histoSampleStatusReport          =   null ;
		ArrayList positiveCultureReport            =   null;
		ArrayList labSummaryReportList             =   null;
		ArrayList tatReportList                    =   null;
		ArrayList labInvestigationsReportlist      =   null;
		
		String fromTime			= "";
		String toTime			= "";
		String timeSlot1        = ""; 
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
	    	timeSlot1 = request.getParameter("timeSlot");
	    	String part1   = ""; 
	    	String part2   = "";
			String[] parts = timeSlot1.split("-");
			if(parts.length==2){
		    	 part1   = parts[0]; 
		    	 part2   = parts[1];
			}
		    reportCategory = request.getParameter("reportCategory").trim();
		    ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
		    
		    switch(currentcategories) {
			    case TestFrequencyReport : 
			    	testFrequencyReport     	        =	dao.searchTestfrequencyreport(fromDate,toDate,part1,part2);
			        break;
			    case TestWiseRegistrationReport:
			    	testWiseRegistrationReport           =   dao.searchTestWiseRegistrationReport (fromDate,toDate);
			        break;
			    case RepeatTestReport:
			    	repeatTestReport                     =   dao.searchRepeatTestReport(fromDate,toDate);
			        break; 
			    case TestWiseSampleCollectionReport:
			    	testWiseSampleCollectionReport       =   dao.searchTestWiseSampleCollectionReport(fromDate,toDate);
			        break; 
			    case HistoSampleStatus :
			    	histoSampleStatusReport              =   dao.searchHistoSampleStatusReport (fromDate,toDate);
			    	break; 
			    case PositiveCultureReport:
			    	positiveCultureReport 		         =   dao.searchPositiveCultureReport(fromDate,toDate);
			    	break;
				case LabSummaryReport:
			        labSummaryReportList                 =   dao.searchLabSummaryReport(fromDate,toDate);
			        break;
				case TATLabReport:
			    	tatReportList                        =   dao.searchTatReport(fromDate,toDate);
			        break;
				case LabInvestigationsScrollReport :
					labInvestigationsReportlist	         =	dao.getlabscrollReport(fromDate,toDate);
					break;
		    }
		    request.setAttribute("TestFrequencyReport", testFrequencyReport);
			request.setAttribute("TestWiseRegistrationReport",testWiseRegistrationReport);
			request.setAttribute("RepeatTestReport", repeatTestReport);
			request.setAttribute("TestWiseSampleCollectionReport", testWiseSampleCollectionReport);
			request.setAttribute("HistoSampleStatusReport",histoSampleStatusReport);
			request.setAttribute("PositiveCultureReport", positiveCultureReport);
			request.setAttribute("labSummaryReport",labSummaryReportList);
			request.setAttribute("TATLabReport",tatReportList);
			request.setAttribute("LabInvestigationsScrollReport",labInvestigationsReportlist);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		request.setAttribute("fromTime", fromTime);
		request.setAttribute("toTime", toTime);
		request.setAttribute("timeSlot", timeSlot1);
		request.setAttribute("reportCategory", reportCategory);
		return mapping.findForward("success");
	}
	
	public enum ReportCategory {
		TestFrequencyReport,
		TestWiseRegistrationReport,
		RepeatTestReport,
		TestWiseSampleCollectionReport,
		HistoSampleStatus,
		PositiveCultureReport,
		LabSummaryReport,
		TATLabReport,
		LabInvestigationsScrollReport,
	}
	//Added By Ashok
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ActionForward searchCytoHistoCorrelation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		ArrayList<InventoryBatchTbl> list  =	new ArrayList();
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		String deptId1			=	"";
		String deptId2			=	"";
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
	    	if(request.getParameter("deptId1")!=null){
	    		deptId1		=	request.getParameter("deptId1");
	    	}
	    	if(request.getParameter("deptId2")!=null){
	    		deptId2			=	request.getParameter("deptId2");
	    	}
			list        =      dao.searchCytoHistoCorrelation(fromDate,toDate,deptId1,deptId2);
			if(list!=null && list.size()>0){
				request.setAttribute("list", list);
			}else{
				request.setAttribute("status", "No Results Found");
			}
			request.setAttribute("fromDate1", fromDate1);
			request.setAttribute("toDate1", toDate1);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		if(deptId1.equals("1126")){
			return mapping.findForward("success");
		}else if(deptId1.equals("1125")){
			return mapping.findForward("success1");
		}else if(deptId1.equals("1046")){
			return mapping.findForward("success2");
		}else{
			return mapping.findForward("success3");
		}
	}

}
