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
public class FinanceAdvancePayReportsDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(FinanceAdvancePayReportsDBAction.class);
	FinanceAdvancePayReportsDAO dao	=	new FinanceAdvancePayReportsDAO();
	Utility util 			= 	Utility.getInstance();
	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		String AdvanceCategory	=	"";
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
	    	if(request.getParameter("AdvanceCategory")!=null){
	    		AdvanceCategory=request.getParameter("AdvanceCategory");
	    	}
	    	if(AdvanceCategory.equals("AdvanceReport")){
	    	 	list	=	dao.dailyAdvancedReport(fromDate,toDate);
	    	}
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("advanceCategoryList", list);
	    	request.setAttribute("AdvanceCategory", AdvanceCategory);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}
}