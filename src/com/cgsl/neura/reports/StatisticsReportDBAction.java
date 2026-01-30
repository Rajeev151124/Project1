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
public class StatisticsReportDBAction extends DispatchAction {
		StatisticsReportDAO dao = new StatisticsReportDAO();
		Utility util = Utility.getInstance();
		public ActionForward  statisticsReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			String fromDate1		=	"";
			String toDate1			=	"";
			ArrayList list			=	null;
			String reportCategory	=	"";
			Date fromDate			=	null;
			Date toDate				=	null;
			String departmentName 		= null;
    		String patientCategory 	= null;
    		String patientSource 	= null;
    		String patientType 		= null;
    		String episodeType		= null;
    		String nursingStationDesc 		= null;
    		String doctorName 		= null;
    		String payer		= null;
    		String rateTypeDesc 		= null;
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
				if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("administrativeReport")){
		    		reportCategory = request.getParameter("reportCategory");
		    		
		    		if(request.getParameter("deptId") != null)
		    			departmentName = request.getParameter("deptId");
		    		if(request.getParameter("patientCategoryId") != null)
		    			patientCategory = request.getParameter("patientCategoryId");
		    		if(request.getParameter("patientSourceId") != null)
		    			patientSource = request.getParameter("patientSourceId");
		    		if(request.getParameter("patientTypeId") != null)
		    			patientType = request.getParameter("patientTypeId");
		    		if(request.getParameter("episodeType") != null)
		    			episodeType = request.getParameter("episodeType");
		    		if(request.getParameter("nursingStationId") != null)
		    			nursingStationDesc = request.getParameter("nursingStationId");
		    		if(request.getParameter("employeeId") != null)
		    			doctorName = request.getParameter("employeeId");
		    		if(request.getParameter("customerSpCode") != null)
		    			payer = request.getParameter("customerSpCode");
		    		if(request.getParameter("rateTypeId") != null)
		    			rateTypeDesc = request.getParameter("rateTypeId");
		    			
		    		list	=	dao.AdministrativeReport(departmentName,payer,patientCategory,patientSource,episodeType,doctorName,nursingStationDesc,rateTypeDesc,patientType,fromDate,toDate);
		    	}
				
		    	if(request.getParameter("reportCategory")!=null && request.getParameter("reportCategory").equalsIgnoreCase("clinical")){
		    		reportCategory = request.getParameter("reportCategory");
		    		if(request.getParameter("deptId") != null)
		    			departmentName = request.getParameter("deptId");
		    		if(request.getParameter("patientCategoryId") != null)
		    			patientCategory = request.getParameter("patientCategoryId");
		    		if(request.getParameter("patientSourceId") != null)
		    			patientSource = request.getParameter("patientSourceId");
		    		if(request.getParameter("patientTypeId") != null)
		    			patientType = request.getParameter("patientTypeId");
		    		if(request.getParameter("episodeType") != null)
		    			episodeType = request.getParameter("episodeType");
		    		if(request.getParameter("nursingStationId") != null)
		    			nursingStationDesc = request.getParameter("nursingStationId");
		    		if(request.getParameter("employeeId") != null)
		    			doctorName = request.getParameter("employeeId");
		    		if(request.getParameter("customerSpCode") != null)
		    			payer = request.getParameter("customerSpCode");
		    		if(request.getParameter("rateTypeId") != null)
		    			rateTypeDesc = request.getParameter("rateTypeId");	
		    		list	=	dao.Clinical(departmentName,payer,patientCategory,patientSource,episodeType,doctorName,nursingStationDesc,rateTypeDesc,patientType,fromDate,toDate);
		    	}
		    	request.setAttribute("reportCategory", reportCategory);
		    	request.setAttribute("reportCategoryList", list);
		    	request.setAttribute("departmentName", departmentName);
		    	request.setAttribute("payer", payer);
		    	request.setAttribute("patientCategory", patientCategory);
		    	request.setAttribute("patientSource", patientSource);
		    	request.setAttribute("episodeType", episodeType);
		    	request.setAttribute("doctorName", doctorName);
		    	request.setAttribute("nursingStationDesc", nursingStationDesc);
		    	request.setAttribute("rateTypeDesc", rateTypeDesc);
		    	request.setAttribute("patientType", patientType);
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