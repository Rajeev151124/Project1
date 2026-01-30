package com.cgsl.neura.login;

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
public class ManagementDashBoardDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(ManagementDashBoardDBAction.class);
	ManagementDashBoardDAO  dao  	= 	new ManagementDashBoardDAO();
	Utility	util				=	Utility.getInstance();
	
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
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
	    	
			list	=	dao.searchIndoor(fromDate,toDate);
			ArrayList outdoorlist	=	dao.searchOutdoor(fromDate,toDate);;
			ArrayList investigationlist	=	dao.searchInvestigation(fromDate,toDate);
			ArrayList bedusagelist	=	dao.searchBedUsage(fromDate,toDate);
			ArrayList opdlist	=	dao.searchOpdReport(fromDate,toDate);
			ArrayList ipdlist	=	dao.searchIpdReport(fromDate,toDate);
			ArrayList dischargelist	=	dao.searchDischarge(fromDate,toDate);
			ArrayList dichargeanalysis	=	dao.searchDischargeAnalysis(fromDate,toDate);
			ArrayList revenuelist	=	dao.searchRevenue(fromDate,toDate);
			ArrayList summarylist	=	dao.searchSummary(fromDate,toDate);
			
			request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("Indoor", list);
	    	request.setAttribute("Outdoor", outdoorlist);
	    	request.setAttribute("Investigation", investigationlist);
	    	request.setAttribute("Bedusage", bedusagelist);
	    	request.setAttribute("OpdReport", opdlist);
	    	request.setAttribute("IpdReport", ipdlist);
	    	request.setAttribute("Discharge", dischargelist);
	    	request.setAttribute("DischargeAnalysis", dichargeanalysis);
	    	request.setAttribute("Revenue", revenuelist);
	    	request.setAttribute("Summary", summarylist);
	    	request.setAttribute("displayTable", "displayTable");
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
		
	
	}
	


