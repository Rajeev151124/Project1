package com.cgsl.neura.bloodBank;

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

import com.cgsl.neura.bean.BloodBankIssueTbl;
import com.cgsl.neura.bean.PreDonorDetailsTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class BloodBankReportDBAction extends DispatchAction{
	BloodBankReportDAO	dao	=	new BloodBankReportDAO();
	Utility	util				 =	Utility.getInstance();
	org.apache.log4j.Logger log	 =	Logger.getLogger(BloodBankReportDBAction.class);
	SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward patientWiseDonorReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList<PreDonorDetailsTbl> list  =	new ArrayList<PreDonorDetailsTbl>();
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
			
			list			= dao.patientWiseDonorReport(fromDate,toDate);
			if(list!=null && list.size()>0){
				request.setAttribute("fromDate", fromDate);
		    	request.setAttribute("toDate", toDate);
				request.setAttribute("list", list);
				request.setAttribute("open", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
	
	// Sunayana Mehar
	
		public ActionForward bloodIssuereport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList<BloodBankIssueTbl> list  =	new ArrayList<BloodBankIssueTbl>();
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
			
			list			= dao.bloodIssuereport(fromDate,toDate);
			if(list!=null && list.size()>0){
				request.setAttribute("fromDate", fromDate);
				request.setAttribute("toDate", toDate);
				request.setAttribute("list", list);
				request.setAttribute("open", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
	

	
	//Sunayana Mehar
	
	public ActionForward typeOfdonationreport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String typeOfdonationreport	=	"";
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
	    		typeOfdonationreport=request.getParameter("reportCategory");
	    	}
			if(!typeOfdonationreport.equals("")){
				list	=	dao.typeOfdonationreport(typeOfdonationreport,fromDate,toDate);
			}
			
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("typeOfdonationreport", typeOfdonationreport);
	    	request.setAttribute("typeOfdonationreportList", list);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}

	public ActionForward discardReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList<PreDonorDetailsTbl> list  =	new ArrayList<PreDonorDetailsTbl>();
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
			
			list			= dao.stockLevelDiscardReport(fromDate,toDate);
			if(list!=null && list.size()>0){
				request.setAttribute("fromDate", fromDate);
		    	request.setAttribute("toDate", toDate);
				request.setAttribute("list", list);
				request.setAttribute("open", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
}
