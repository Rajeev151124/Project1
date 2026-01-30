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
public class MrdReportsDBAction extends DispatchAction{
	MrdReportsDAO dao = new MrdReportsDAO();
	Utility util = Utility.getInstance();
	public ActionForward mrdReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String fromDate1		=	"";
		String toDate1			=	"";
		ArrayList list			=	null;
		String reportCategory	=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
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
			if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("MortalityCasesConsolidateInformation")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao. MortalityCasesConsolidateInformation (fromDate,toDate);
	    	}
			
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("MonthlyMortalityList")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao. MonthlyMortalityList (fromDate,toDate);
	    	}
	    	
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("PhysicianwiseMortalityList")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao.PhysicianwiseMortalityList(fromDate,toDate);
	    	}
	    	
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("MonthlyMortalityStats")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao.MonthlyMortalityStats(fromDate,toDate);
	    	}
	    	
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("AgeWiseMortalityList")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao.AgeWiseMortalityList(fromDate,toDate);
	    	}
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("MedicalRecordsReport")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao.MedicalRecordsReport(fromDate,toDate);
	    	}
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("reportCategoryList", list);
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	  	}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
	
	
	
	

