package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;

public class PatientAllergyReportsDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(PatientAllergyReportsDBAction.class);
	PatientAllergyReportsDAO dao	=	new PatientAllergyReportsDAO();
	Utility util 			= 	Utility.getInstance();

	public ActionForward patAllergyReport(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	    try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate		=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate			=	util.convertStringToDateFormat(toDate1);
	    	}

	    	list	=	dao.patAllergyReport(fromDate,toDate);
	    	
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("patientAllergyReportList", list);
	    	request.setAttribute("displayTable1", "displayTable1");
	    	
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}
	
}