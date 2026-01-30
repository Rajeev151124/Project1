package com.cgsl.neura.reports;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.reports.FinanceReportsDBAction.PaymentCategory;
import com.cgsl.neura.utility.ExcellCreator;
import com.cgsl.neura.utility.Utility;

public class CorporateServicesReportDBAction extends DispatchAction {
	
	Utility util 					= 	Utility.getInstance();
	CorporateServicesReportDAO dao  = new CorporateServicesReportDAO();
	private PaymentCategory ReportCategory;
	
	public ActionForward corporateServicesReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: corporateServicesReport Method in Action :-----");
		//System.out.println("-----: corporateServicesReport Method in Action :-----");
		String fromDate1		=	"";
		String toDate1			=	"";
		String reportCategory	=	"";
		String ReportCategory	=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String paymentCategory	=	"";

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
	    	reportCategory = request.getParameter("reportCategory").trim();
	    	
	    	if(reportCategory.equals("admissionReport")){
		    	list	=	dao.searchAdmissionReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("dischargeReport")){
		    	list	=	dao.searchDischargeReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("opConsultationReport")){
		    	list	=	dao.searchOpConsultationReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("opDiagnosticReport")){
		    	list	=	dao.searchOpDiagnosticReport(fromDate,toDate);
		    }
		   
		    	
		    request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("reportCategoryList", list);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
	
	 public enum ReportCategory1 {
	    	admissionReport,
	    	dischargeReport,
	    	opConsultationReport,
	    	opDiagnosticReport
}

	//Added by amulya
public ActionForward corporateServicesReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
  
    String    reportCategory = "";
    reportCategory = request.getParameter("reportCategory").trim();
    ReportCategory1 currentcategories = ReportCategory1.valueOf(reportCategory);
   
	    switch(currentcategories) {
	    case admissionReport :
	    	admissionReportExcel(mapping, form, request, response);
		break;	
	    case dischargeReport :
	    	dischargeReportExcel(mapping, form, request, response);
		break;	
	    case opConsultationReport :
	    	opConsultationReportExcel(mapping, form, request, response);
		break;	
	    case opDiagnosticReport :
	    	opDiagnosticReportReportExcel(mapping, form, request, response);
		break;	
}
	    request.setAttribute("reportCategory", reportCategory);
	return mapping.findForward(null);
	
}


private ActionForward opDiagnosticReportReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {


   	log.info("--------------------------------:opDiagnosticReportReportExcel Method :---------------------------------------");
   	String success								= "success";
   	ArrayList serviceList						= null;
   	String patientId                            =  "";
   	String episodeId                            =  "";
   	String receiptNo                            =  "";
   	String billNo                               =  "";
   	ServletOutputStream out                     = null;
   	Workbook wb				                    = null;
   	try{
   		
   		String fromDate1				        =	"";
   		String toDate1					        =	"";
   	    Date fromDate					        =	null;
   		Date toDate						        =	null;
   		String fromTime			                =	"";
   		String toTime			                =	"";
   		String dateFinal                        =   "";
   		String dateFinal2                       =   "";
   		Date datef	                            =   null ;
   		Date datef2	                            =   null ; 
   		
   		
   		if(request.getParameter("fromDate")!=null){
   			fromDate1		=	request.getParameter("fromDate");
   				dateFinal	=	fromDate1;
   		}
   		if(request.getParameter("toDate")!=null){
   			toDate1			=	request.getParameter("toDate");
   				dateFinal2 = toDate1;
   		}
   		if(fromDate1 != null && !fromDate1.equals("")) {
   			fromDate			=	util.convertStringToDateFormat(fromDate1);
   		}
   		if(toDate1 != null && !toDate1.equals("")) {
   			toDate				=	util.convertStringToDateFormat(toDate1);
   		}
   		
   		     ArrayList list    = dao.getopDiagnosticReportExcel(fromDate, toDate);
   		     
   		     ExcellCreator creteExcell=new ExcellCreator();
   		     
   		wb=creteExcell.generateopDiagnosticReportExcel(list,request);
   		
   		response.setHeader("Content-Disposition","attachment;filename=OpDiagnosticReportReportExcel.xls");
   		
   		out = response.getOutputStream();
   		wb.write(out);
   		
   	}catch(Exception e){
   		util.printStackTraceMessage(e);
   		log.error(e);
   	}
   	finally{
   		out.flush();
   		out.close();
   	}
   	return mapping.findForward(null);

	

}


private ActionForward opConsultationReportExcel(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws IOException
{

   	log.info("--------------------------------:opConsultationReportExcel Method :---------------------------------------");
   	String success								= "success";
   	ArrayList serviceList						= null;
   	String patientId                            =  "";
   	String episodeId                            =  "";
   	String receiptNo                            =  "";
   	String billNo                               =  "";
   	ServletOutputStream out                     = null;
   	Workbook wb				                    = null;
   	try{
   		
   		String fromDate1				        =	"";
   		String toDate1					        =	"";
   	    Date fromDate					        =	null;
   		Date toDate						        =	null;
   		String fromTime			                =	"";
   		String toTime			                =	"";
   		String dateFinal                        =   "";
   		String dateFinal2                       =   "";
   		Date datef	                            =   null ;
   		Date datef2	                            =   null ; 
   		
   		
   		if(request.getParameter("fromDate")!=null){
   			fromDate1		=	request.getParameter("fromDate");
   				dateFinal	=	fromDate1;
   		}
   		if(request.getParameter("toDate")!=null){
   			toDate1			=	request.getParameter("toDate");
   				dateFinal2 = toDate1;
   		}
   		if(fromDate1 != null && !fromDate1.equals("")) {
   			fromDate			=	util.convertStringToDateFormat(fromDate1);
   		}
   		if(toDate1 != null && !toDate1.equals("")) {
   			toDate				=	util.convertStringToDateFormat(toDate1);
   		}
   		
   		     ArrayList list    = dao.getopConsultationReportExcel(fromDate, toDate);
   		     
   		     ExcellCreator creteExcell=new ExcellCreator();
   		     
   		wb=creteExcell.generateopConsultationReportExcel(list,request);
   		
   		response.setHeader("Content-Disposition","attachment;filename=OpConsultationReportExcel.xls");
   		
   		out = response.getOutputStream();
   		wb.write(out);
   		
   	}catch(Exception e){
   		util.printStackTraceMessage(e);
   		log.error(e);
   	}
   	finally{
   		out.flush();
   		out.close();
   	}
   	return mapping.findForward(null);

	
}


private ActionForward dischargeReportExcel(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException 
{
   	log.info("--------------------------------:dischargeReportExcel Method :---------------------------------------");
   	String success								= "success";
   	ArrayList serviceList						= null;
   	String patientId                            =  "";
   	String episodeId                            =  "";
   	String receiptNo                            =  "";
   	String billNo                               =  "";
   	ServletOutputStream out                     = null;
   	Workbook wb				                    = null;
   	try{
   		
   		String fromDate1				        =	"";
   		String toDate1					        =	"";
   	    Date fromDate					        =	null;
   		Date toDate						        =	null;
   		String fromTime			                =	"";
   		String toTime			                =	"";
   		String dateFinal                        =   "";
   		String dateFinal2                       =   "";
   		Date datef	                            =   null ;
   		Date datef2	                            =   null ; 
   		
   		
   		if(request.getParameter("fromDate")!=null){
   			fromDate1		=	request.getParameter("fromDate");
   				dateFinal	=	fromDate1;
   		}
   		if(request.getParameter("toDate")!=null){
   			toDate1			=	request.getParameter("toDate");
   				dateFinal2 = toDate1;
   		}
   		if(fromDate1 != null && !fromDate1.equals("")) {
   			fromDate			=	util.convertStringToDateFormat(fromDate1);
   		}
   		if(toDate1 != null && !toDate1.equals("")) {
   			toDate				=	util.convertStringToDateFormat(toDate1);
   		}
   		
   		     ArrayList list    = dao.getdischargeReportExcel(fromDate, toDate);
   		     
   		     ExcellCreator creteExcell=new ExcellCreator();
   		     
   		wb=creteExcell.generatedischargeReportExcel(list,request);
   		
   		response.setHeader("Content-Disposition","attachment;filename=DischargeReportExcel.xls");
   		
   		out = response.getOutputStream();
   		wb.write(out);
   		
   	}catch(Exception e){
   		util.printStackTraceMessage(e);
   		log.error(e);
   	}
   	finally{
   		out.flush();
   		out.close();
   	}
   	return mapping.findForward(null);
}


private ActionForward admissionReportExcel(ActionMapping mapping, ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException
{
   	log.info("--------------------------------:admissionReportExcel Method :---------------------------------------");
   	String success								= "success";
   	ArrayList serviceList						= null;
   	String patientId                            =  "";
   	String episodeId                            =  "";
   	String receiptNo                            =  "";
   	String billNo                               =  "";
   	ServletOutputStream out                     = null;
   	Workbook wb				                    = null;
   	try{
   		
   		String fromDate1				        =	"";
   		String toDate1					        =	"";
   	    Date fromDate					        =	null;
   		Date toDate						        =	null;
   		String fromTime			                =	"";
   		String toTime			                =	"";
   		String dateFinal                        =   "";
   		String dateFinal2                       =   "";
   		Date datef	                            =   null ;
   		Date datef2	                            =   null ; 
   		
   		
   		if(request.getParameter("fromDate")!=null){
   			fromDate1		=	request.getParameter("fromDate");
   				dateFinal	=	fromDate1;
   		}
   		if(request.getParameter("toDate")!=null){
   			toDate1			=	request.getParameter("toDate");
   				dateFinal2 = toDate1;
   		}
   		if(fromDate1 != null && !fromDate1.equals("")) {
   			fromDate			=	util.convertStringToDateFormat(fromDate1);
   		}
   		if(toDate1 != null && !toDate1.equals("")) {
   			toDate				=	util.convertStringToDateFormat(toDate1);
   		}
   		
   		     ArrayList list    = dao.getadmissionReportExcel(fromDate, toDate);
   		     
   		     ExcellCreator creteExcell=new ExcellCreator();
   		     
   		wb=creteExcell.generateadmissionReportExcel(list,request);
   		
   		response.setHeader("Content-Disposition","attachment;filename=AdmissionReportExcel.xls");
   		
   		out = response.getOutputStream();
   		wb.write(out);
   		
   	}catch(Exception e){
   		util.printStackTraceMessage(e);
   		log.error(e);
   	}
   	finally{
   		out.flush();
   		out.close();
   	}
   	return mapping.findForward(null);
}
}
