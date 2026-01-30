package com.cgsl.neura.bioMedicalWasteManagement;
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

public class BMWRequestReportDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(BMWRequestReportDBAction.class);
	BMWRequestReportDAO dao			=	new BMWRequestReportDAO();
	Utility util 			= 	Utility.getInstance();
	
	
	@SuppressWarnings("rawtypes")
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		String color            =   "";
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
	    	
	    	if(request.getParameter("color")!=null && !request.getParameter("color").equals("")){
	    		color		  =	request.getParameter("color");
			}
	    	
			list	=	dao.bmwReqReport(fromDate,toDate,color);
			request.setAttribute("bmwList1",list);
			request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("color", color);
	    	request.setAttribute("displayTable1", "displayTable1");
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
	
}



