package com.cgsl.neura.complaintTrackingSystem;
import java.io.IOException;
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

import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.ExcellCreator;
import com.cgsl.neura.utility.Utility;

public class ComplaintTrackingReportsDBAction<reportCategory> extends DispatchAction {
	public enum reportCategory {

	}
	ComplaintTrackingReportsDAO dao = new ComplaintTrackingReportsDAO();
	Utility util = Utility.getInstance();
	@SuppressWarnings("rawtypes")
	public ActionForward displayComplaintTrackingReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: displayComplaintTrackingReport Method in Action :-----"+LoginUserInfo.getUserInfo(request));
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
	    	if(request.getParameter("reportCategory")!=null){
	    		reportCategory=request.getParameter("reportCategory").trim();
	    	}
	    	
			if(reportCategory.equals("ComplaintGivenBetweenPeriodOfTime")){
				list	=	dao.getComplaintGivenBetweenPeriodOfTime(fromDate,toDate);
			}
			if(reportCategory.equals("BioMedicalReport")){
				list	=	dao.getBioMedicalReport(fromDate,toDate);
			}
			if(reportCategory.equals("ComplaintCancelledReport")){
				list	=	dao.getComplaintCancelledReport(fromDate,toDate);
			}
			if(reportCategory.equals("PMSSchedulingReport")){
				list=dao.getPMSSchedulingReport(fromDate,toDate);
			}
			if(reportCategory.equals("PMSServiceReport")){
				list=dao.getPMSServiceReport(fromDate,toDate);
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
	public enum ReportCategory {
		ComplaintGivenBetweenPeriodOfTime,
		BioMedicalReport,
		ComplaintCancelledReport,
		PMSSchedulingReport,
		PMSServiceReport
	}
	public ActionForward complaintTrackingExcellReports(ActionMapping mapping,
			ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		String reportCategory = "";
		reportCategory = request.getParameter("reportCategory").trim();
		ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
		switch (currentcategories) {
		case ComplaintGivenBetweenPeriodOfTime:
			ComplaintGivenBetweenPeriodOfTimeExcel(mapping, form, request, response);
			break;
		case BioMedicalReport:
			BioMedicalReportExcel(mapping, form, request, response);
			break;
		case ComplaintCancelledReport:
			ComplaintCancelledReportExcel(mapping, form, request, response);
			break;
		case PMSSchedulingReport:
			PMSSchedulingReportExcel(mapping, form, request, response);
			break;
		case PMSServiceReport:
			PMSServiceReportExcel(mapping, form, request, response);
			break;

		}
		request.setAttribute("reportCategory", reportCategory);
		return mapping.findForward(null);
	}
	@SuppressWarnings("rawtypes")
	public ActionForward ComplaintGivenBetweenPeriodOfTimeExcel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("--------------------------------:ComplaintGivenBetweenPeriodOfTimeExcel Method :---------------------------------------");
		ServletOutputStream out=null;
		Workbook wb				=null;
		try{
			
			String fromDate1				=	"";
			String toDate1					=	"";
			Date fromDate = null;
			Date toDate = null;
			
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
		    ArrayList list    = dao.getComplaintGivenBetweenPeriodOfTime(fromDate,toDate);
			ExcellCreator creteExcell=new ExcellCreator();
    		wb=creteExcell.generateComplaintGivenBetweenPeriodOfTimeExcel(list,request);
			response.setHeader("Content-Disposition","attachment;filename=ComplaintGivenBetweenPeriodOfTimeExcel.xls");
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
	
	@SuppressWarnings("rawtypes")
	public ActionForward BioMedicalReportExcel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("--------------------------------:BioMedicalReportExcel Method :---------------------------------------");
		ServletOutputStream out=null;
		Workbook wb				=null;
		try{
			
			String fromDate1				=	"";
			String toDate1					=	"";
			Date fromDate = null;
			Date toDate = null;
			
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
		    ArrayList list    = dao.getBioMedicalReport(fromDate,toDate);
			ExcellCreator creteExcell=new ExcellCreator();
    		wb=creteExcell.generateBioMedicalReportExcel(list,request);
			response.setHeader("Content-Disposition","attachment;filename=BioMedicalReportExcel.xls");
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
	@SuppressWarnings("rawtypes")
	public ActionForward ComplaintCancelledReportExcel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("--------------------------------:ComplaintCancelledReportExcel Method :---------------------------------------");
		ServletOutputStream out=null;
		Workbook wb				=null;
		try{
			
			String fromDate1				=	"";
			String toDate1					=	"";
			Date fromDate = null;
			Date toDate = null;
			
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
		    ArrayList list    = dao.getComplaintCancelledReport(fromDate,toDate);
			ExcellCreator creteExcell=new ExcellCreator();
    		wb=creteExcell.generateComplaintCancelledReportExcel(list,request);
			response.setHeader("Content-Disposition","attachment;filename=ComplaintCancelledReportExcel.xls");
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
	@SuppressWarnings("rawtypes")
	public ActionForward PMSSchedulingReportExcel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("--------------------------------:PMSSchedulingReportExcel Method :---------------------------------------");
		ServletOutputStream out=null;
		Workbook wb				=null;
		try{
			
			String fromDate1				=	"";
			String toDate1					=	"";
			Date fromDate = null;
			Date toDate = null;
			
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
		    ArrayList list    = dao.getPMSSchedulingReport(fromDate,toDate);
			ExcellCreator creteExcell=new ExcellCreator();
    		wb=creteExcell.generatePMSSchedulingReportExcel(list,request);
			response.setHeader("Content-Disposition","attachment;filename=PMSSchedulingReportExcel.xls");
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
	@SuppressWarnings("rawtypes")
	public ActionForward PMSServiceReportExcel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("--------------------------------:PMSServiceReportExcel Method :---------------------------------------");
		ServletOutputStream out=null;
		Workbook wb				=null;
		try{
			
			String fromDate1				=	"";
			String toDate1					=	"";
			Date fromDate = null;
			Date toDate = null;
			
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
		    ArrayList list    = dao.getPMSServiceReport(fromDate,toDate);
			ExcellCreator creteExcell=new ExcellCreator();
    		wb=creteExcell.generatePMSServiceReportExcel(list,request);
			response.setHeader("Content-Disposition","attachment;filename=PMSServiceReportExcel.xls");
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
