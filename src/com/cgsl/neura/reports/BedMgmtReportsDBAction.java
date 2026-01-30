package com.cgsl.neura.reports;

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

public class BedMgmtReportsDBAction extends DispatchAction {
	BedMgmtReportsDAO dao = new BedMgmtReportsDAO();
	Utility util = Utility.getInstance();
	public ActionForward displayBedMgmtReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";
		String patientId="";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String reportCategory	=	"";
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
	    	if(request.getParameter("reportCategory")!=null){
	    		reportCategory=request.getParameter("reportCategory").trim();
	    	}
			if(reportCategory.equals("roomAllocationTrackSheet")){
				list	=	dao.getRoomAllocationTrackSheet(fromDate,toDate);
			}
			if(reportCategory.equals("bedStatisticsReport")){
				list	=	dao.getBedStatistics();
			}
			if(reportCategory.equals("bedCategoryWiseOccupancyReport")){
				list	=	dao.getBedCategoryWiseOccupancyReport();
			}
			if(reportCategory.equals("bedMovementReport")){
				list	=	dao.getbedMovementReport(fromDate,toDate);
			}
			if(reportCategory.equals("BedTransferReport")){
				
				list=dao.getBedTransferDetails(fromDate,toDate,patientId);
			}
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("reportCategoryList", list);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}

}
