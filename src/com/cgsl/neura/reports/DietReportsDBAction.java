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

public class DietReportsDBAction extends DispatchAction {
	Utility	util				=	Utility.getInstance();
	DietReportsDAO dao	= new DietReportsDAO();
	public ActionForward printDietReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String fromDate1					=	"";
		String toDate1						=	"";
	    String reportCategory				=	"";
	    Date fromDate						=	null;
		Date toDate							=	null;
		ArrayList PatientExtraRoomServices	=	null;
		ArrayList PatientDietFromBreakfastToLunch	=	null;
		ArrayList PatientDietFromSnacksToDinner	=	null;
		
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
		    if(reportCategory.equals("PatientExtraRoomServicesReport")){
		    	PatientExtraRoomServices	=	dao.searchPatientExtraRoomServicesReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("PatientDietFromBreakfastToLunch")){
		    	PatientDietFromBreakfastToLunch	=	dao.dietReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("PatientDietFromSnacksToDinner")){
		    	PatientDietFromSnacksToDinner	=	dao.snacksreport(fromDate,toDate);
		    }
		    
			request.setAttribute("PatientExtraRoomServicesList", PatientExtraRoomServices);
			request.setAttribute("PatientDietFromBreakfastToLunch", PatientDietFromBreakfastToLunch);
			request.setAttribute("PatientDietFromSnacksToDinner", PatientDietFromSnacksToDinner);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		request.setAttribute("reportCategory", reportCategory);
		return mapping.findForward("success");
	}
}
