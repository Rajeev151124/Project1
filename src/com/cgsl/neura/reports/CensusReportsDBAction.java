package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;

public class CensusReportsDBAction extends DispatchAction{
	CensusReportsDAO dao = new CensusReportsDAO();
	Utility util = Utility.getInstance();
	public ActionForward censusReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm");
		ArrayList list			=	null;
		String reportCategory	=	"";
		String fDate			=	null;
		String tDate			=	null;
		String fromTime			=   null;
		String toTime			=   null;
		Date fromDate			=	null;
		Date toDate				=	null;
		try{
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fDate		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
	    		tDate			=	request.getParameter("toDate");
	    	}
	    	if(request.getParameter("fromTime")!=null && !request.getParameter("fromTime").equals("")){
	    		fromTime		=	request.getParameter("fromTime");
	    	}else{
	    		fromTime		=	"00:00";
	    	}
	    	if(request.getParameter("toTime")!=null && !request.getParameter("toTime").equals("")){
	    		toTime			=	request.getParameter("toTime");
	    	}else{
	    		toTime			=	"23:59";
	    	}
	    	String fcDate=fDate+" "+fromTime;
	    	String tcDate=tDate+" "+toTime;
	    	if(fcDate!=null && !fcDate.equalsIgnoreCase("") && tcDate!=null && !tcDate.equalsIgnoreCase("") ){
	    		fromDate=sdf.parse(fcDate);
	    		toDate	=sdf.parse(tcDate);	
	    		//list	=	dao.CensusReportInformation(fromDate,toDate,fromTime,toTime);
	    	}
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("CensusSummary")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao.CensusSummary (fromDate,toDate);
	    	}
	    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("CensusDetails")){
	    		reportCategory = request.getParameter("reportCategory");
	    		list	=	dao. CensusDetails (fromDate,toDate);
	    	}
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("reportCategoryList", list);
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("fromTime", fromTime);
	    	request.setAttribute("toTime", toTime);
	  	}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}