package com.cgsl.neura.fab;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.FabIssueReportVO;
import com.cgsl.neura.utility.Utility;

public class FABReportsDBAction extends DispatchAction {	
	FabDAO dao     					=   new FabDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(FABReportsDBAction.class);
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		log.info("-----: FABDBAction Method in Action :-----");
		log.info("FABDBAction in Action is called");
		String fromDate1		=	"";
		String toDate1			=	"";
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
	    	reportCategory = request.getParameter("reportCategory").trim();
	    	if(reportCategory.equals("fabissueReport")){
		    	list	=	dao.fabReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("fabstockReport")){
		    	list	=	dao.fabReport1(fromDate,toDate);
		    }
		    if(reportCategory.equals("fabNrlReport")){
		    	list	=	dao.fabReport2(fromDate,toDate);
		    }
			//list	=	dao.fabReport(fromDate,toDate);
			request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("reportCategory", (Object)reportCategory);
	    	request.setAttribute("reportCategoryList", (Object)list);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
	public enum ReportCategory1{
		fabIssueReport,
		fabStockReport,
		fabNrlReport
	}
	
}