package com.cgsl.neura.hr;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AuditLogTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.utility.Utility;




/**
 * Dec 17, 2014
 * @author Pallavi.M
 * @version
 */
@SuppressWarnings({"unchecked"})
public class HrEmployeeReportsDBAction extends DispatchAction {
	Utility	util				=	Utility.getInstance();
	HrEmployeeReportsDAO dao	= new HrEmployeeReportsDAO();
	
public ActionForward printHrEmployeeReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	
	String fromDate1				=	"";
	String toDate1					=	"";
    String reportCategory			=	"";
    Date fromDate					=	null;
	Date toDate						=	null;
	ArrayList<AuditLogTbl> EmplyoeeAuditLogReportList = null;
	ArrayList<ShedulingDetailsTbl> AppointmentList=	null;
	String fromTime			=	"";
	String toTime			=	"";
	String employeeId        =   "";
	
	try{
		if(request.getParameter("fromDate")!=null){
			fromDate1		=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1			=	request.getParameter("toDate");
		}
		if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
			employeeId	=	request.getParameter("employeeId");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
	    //   Replaced if conditions using switch by Pallavi
	    reportCategory = request.getParameter("reportCategory").trim();
	    ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
	    
	    switch(currentcategories) {
		    case EmplyoeeAuditLogReport:
		    	EmplyoeeAuditLogReportList = dao.searchEmplyoeeAuditLogReport(employeeId);
				   break;
			    		
	    }
	    request.setAttribute("EmplyoeeAuditLogReportList", EmplyoeeAuditLogReportList);
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	request.setAttribute("fromDate", fromDate);
	request.setAttribute("toDate", toDate);
	request.setAttribute("fromTime", fromTime);
	request.setAttribute("toTime", toTime);
	request.setAttribute("reportCategory", reportCategory);
	request.setAttribute("AppointmentList", AppointmentList);
	return mapping.findForward("success");
}
public enum ReportCategory {
	EmplyoeeAuditLogReport
}
}