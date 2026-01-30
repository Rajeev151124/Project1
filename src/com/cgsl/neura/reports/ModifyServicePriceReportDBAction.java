package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;

public class ModifyServicePriceReportDBAction  extends DispatchAction{
	org.apache.log4j.Logger log	= Logger.getLogger(CanceledServiceReportDBAction.class);
	ModifyServicePriceReportDAO dao = new ModifyServicePriceReportDAO();
	Utility util = Utility.getInstance();
	public ActionForward displayModifyServicePriceReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: displayModifyServicePriceReport Method in Action :-----"+LoginUserInfo.getUserInfo(request));
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String reportCategory	=	"";
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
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
	    	list	=	dao.getModifyServicePriceReport(fromDate,toDate,reportCategory);
	    	if(list!=null && list.size()>0){
		    	request.setAttribute("reportCategoryList", list);
	    	}else{
	    		request.setAttribute("status", "No records found");
	    	}
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}
}
		
    

