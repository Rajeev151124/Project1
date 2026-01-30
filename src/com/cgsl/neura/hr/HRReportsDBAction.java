package com.cgsl.neura.hr;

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
public class HRReportsDBAction extends DispatchAction {
	
		Utility util=Utility.getInstance();
		HRReportsDAO dao		= 	new HRReportsDAO();
		org.apache.log4j.Logger log	=	Logger.getLogger(HRReportsDBAction.class);
		
		public ActionForward printReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			String fromDate1		=	"";
			String toDate1			=	"";
			String validFrom1		=	"";
			String validTo1			=	"";
		    String reportCategory	=	"";		    
			Date fromDate			=	null;
			Date toDate				=	null;
			Date validFrom			=	null;
			Date validTo			=	null;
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
				//for material expiry report
				if(request.getParameter("validFrom")!=null){
					validFrom1		=	request.getParameter("validFrom");
				}
				if(request.getParameter("validTo")!=null){
					validTo1		=	request.getParameter("validTo");
				}
				if(validFrom1 != null && !validFrom1.equals("")) {
					validFrom		=	util.convertStringToDateFormat(validFrom1);
				}
				if(validTo1 != null && !validTo1.equals("")) {
					validTo			=	util.convertStringToDateFormat(validTo1);
				}
				
				if(request.getParameter("reportType")!=null && !request.getParameter("reportType").equals("")){
				}
				
			    if(request.getParameter("reportCategory")!=null){
			    	reportCategory=request.getParameter("reportCategory").trim();
			    }			
			    if(reportCategory.equals("ESIReport")){
			    	list	=	dao.searchESIReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("KYCReport")){			    	
			    	list	=	dao.searchKYCReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("ProbationListReport")){			    	
			    	list	=	dao.searchProbationListReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("EPFReport")){			    	
			    	list	=	dao.searchEPFReportReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("IncrementListReport")){			    	
			    	list	=	dao.searchIncrementListReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("PaySheetReport")){			    	
			    	list	=	dao.searchPaySheetReport(fromDate,toDate);
			    }
			    if(reportCategory.equals("NetSalaryReport")){			    	
			    	list	=	dao.searchNetSalaryReportReport(fromDate,toDate);
			    }
				request.setAttribute("detailsList", list);
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			
			request.setAttribute("fromDate", fromDate);
			request.setAttribute("toDate", toDate);
			request.setAttribute("validFrom", validFrom);
			request.setAttribute("validTo", validTo);
			request.setAttribute("reportCategory", reportCategory);
			return mapping.findForward("success");
		}
}

	
	
