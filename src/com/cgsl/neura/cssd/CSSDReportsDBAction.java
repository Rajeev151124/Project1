package com.cgsl.neura.cssd;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class CSSDReportsDBAction extends DispatchAction{
	Utility	util				=	Utility.getInstance();
	CSSDReportsDao dao	= new CSSDReportsDao();
	
	public ActionForward printOPDReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1				=	"";
		String toDate1					=	"";
	    String reportCategory			=	"";
	    Date fromDate					=	null;
		Date toDate						=	null;
		ArrayList machineWiseCyclelist	=	null;
		ArrayList numberofbreakdownList	=	null;
		ArrayList resterilizationList	=	null;
		ArrayList wardWiseList			=	null;
		ArrayList dailyCssdList			=	null;
				
		String fromTime			=	"";
		String toTime			=	"";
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
			
		    reportCategory = request.getParameter("reportCategory").trim();
		    ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
		    switch(currentcategories) {
			    case MachineWiseCycleReport :
			    	machineWiseCyclelist	=	dao.searchMachineWiseCycleReport(fromDate,toDate);
			    	break;
		
			    case WardWiseSetDetailReport:
			    	wardWiseList	=	dao.searchWardWiseSetDetailReport(fromDate,toDate);
			    	break;
			    case NumberofbreakdownsReports :
			    	numberofbreakdownList	=	dao.searchNumberofbreakdownsReport(fromDate,toDate);
			    	break;
			    
			    case ResterilizationReports :
			    	resterilizationList	=	dao.searchResterilizationReport(fromDate,toDate);
			    	
			    	break;
			    case DailyCSSDstockReport :
			    	dailyCssdList	=	dao.searchDailyCSSDstockReport(fromDate,toDate);
			    	break;	    	
		    }
		  
			request.setAttribute("machineWiseCyclelist", machineWiseCyclelist);
			request.setAttribute("wardWiseList", wardWiseList);
			request.setAttribute("numberofbreakdownList", numberofbreakdownList);
			request.setAttribute("resterilizationList", resterilizationList);
			request.setAttribute("dailyCssdList", dailyCssdList);
		}catch(Exception e){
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
	MachineWiseCycleReport,
	WardWiseSetDetailReport,
	NumberofbreakdownsReports,
	ResterilizationReports,
	DailyCSSDstockReport,
}
}
