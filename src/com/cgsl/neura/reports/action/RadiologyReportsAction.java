package com.cgsl.neura.reports.action;

import java.awt.Color;
import java.io.FileOutputStream;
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

import com.cgsl.neura.reports.dao.RadiologyReportsDAO;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"rawtypes","deprecation"})
public class RadiologyReportsAction extends DispatchAction{
	org.apache.log4j.Logger log			=	Logger.getLogger(RadiologyReportsAction.class);
	private static final String FROM_DATE = "fromDate";
	private static final String TO_DATE = "toDate";
	private static final String REPORT_CAT = "reportCategory";
	private static final String SUCCESS = "success";
	private static final String REPORT = "UnAvailedservicesforOPD";
	Utility	util				=	Utility.getInstance();
	RadiologyReportsDAO dao		= 	new RadiologyReportsDAO();
	public ActionForward printUAOPDReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";		
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList opdList		=	null;	
		ArrayList summaryList	=	null;	
		String reportType		=	"";
		ArrayList<Object[]> list = null;
	    try{
	    	if(request.getParameter(FROM_DATE)!=null){
	    		fromDate1		=	request.getParameter(FROM_DATE);
	    	}
	    	if(request.getParameter(TO_DATE)!=null){
	    		toDate1			=	request.getParameter(TO_DATE);
	    	}
	    	
	    	if(request.getParameter(REPORT_CAT)!=null){
	    		reportType			=	request.getParameter(REPORT_CAT);
	    	}
	    	
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate				=	util.convertStringToDateFormat(toDate1);
	    	}
	    	if(reportType.equalsIgnoreCase(REPORT)){
	    		opdList = dao.getRadiologyReport(fromDate,toDate);
	    		if(opdList != null && opdList.size() > 0) {
	    			request.setAttribute("catList", opdList);
		    		request.setAttribute("summaryList", null);
	    		}else {
	    			request.setAttribute("Message", "No Records Found");
	    		}
	    	}else if(reportType.equalsIgnoreCase("RadiologyTatReport")){
	    		list = dao.getRadiologyTatReport(fromDate, toDate);
	    		if(list != null && list.size() > 0) {
	    			request.setAttribute("list", list);
	    		}else {
	    			request.setAttribute("Message", "No Records Found");
	    		}
	    	}else{
	    		summaryList = dao.getRadiologySummaryReport(fromDate, toDate);
	    		if(summaryList != null && summaryList.size() > 0) {
	    			request.setAttribute("summaryList", summaryList);
		    		request.setAttribute("catList", null);
	    		}else {
	    			request.setAttribute("Message", "No Records Found");
	    		}
	    	}
	    	request.setAttribute("fdt", fromDate1);
	    	request.setAttribute("tdt", toDate1);
	    	request.setAttribute("reportType", reportType);
	    }catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("fdt", fromDate1);
	    	request.setAttribute("tdt", toDate1);
	    	request.setAttribute("reportType", reportType);
	    	request.setAttribute("Message", "Something went wrong.");
		}
	   
	    return mapping.findForward(SUCCESS);		
		
	}	
	public ActionForward getRadiologySummeryRpt(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			ArrayList sumList	=	 new ArrayList();
			Date fromDate	=	null;
			Date toDate		=	null;	
			String testToDate=	null;
			String testDate = "";
			if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(request.getParameter("fromDate"));
	    		testDate			=	sdf.format(fromDate);
	    	}
	    	if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
	    		toDate				=	util.convertStringToDateFormat(request.getParameter("toDate"));
	    		testToDate			=	sdf.format(toDate);
	    	}
	    	sumList = dao.getRadiologySummaryReport(fromDate, toDate);
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			document.setMarginMirroring(true);
			document.setMarginMirroringTopBottom(true);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/RadY.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
	        document.add(image);
			document.add(new Paragraph("Radialogy Report for Summary of UnAvailed Services for OPD from "+testDate+" to "+ testToDate));
			document.add(new Paragraph("\n"));
			float[] width={0.2f,0.8f};
			PdfPTable table = new PdfPTable(width);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			float[] width2={0.08f,0.08f,0.08f,0.1f,0.18f,0.1f,0.13f,0.13f,0.1f};
			PdfPTable table2 = new PdfPTable(width2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			if(sumList!=null){
				for(int i=0;i<sumList.size();i++){
					Object[] obj	=	(Object[])sumList.get(i);
					if(i==0){
						PdfPCell c11 =  new PdfPCell(new Paragraph("Patient Count (did not avail Radiology Service)",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c12 =  new PdfPCell(new Paragraph(obj[0]+"",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						c12.setHorizontalAlignment(Rectangle.ALIGN_CENTER); 
						table.addCell(c11);
						table.addCell(c12);
					}else if(i==1){
						PdfPCell c21 =  new PdfPCell(new Paragraph("Investigation Count (not billed)",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						table.addCell(c21);
						
						PdfPCell c201 =  new PdfPCell(new Paragraph("BMD",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c22 =  new PdfPCell(new Paragraph("CT",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c23 =  new PdfPCell(new Paragraph("MRI",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c24 =  new PdfPCell(new Paragraph("PET-CT",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c25 =  new PdfPCell(new Paragraph("Mammography",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c26 =  new PdfPCell(new Paragraph("X-Ray",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c27 =  new PdfPCell(new Paragraph("Ultrasound",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c28 =  new PdfPCell(new Paragraph("Fluoroscope",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						PdfPCell c29 =  new PdfPCell(new Paragraph("Total",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						table2.addCell(c201);
						table2.addCell(c22);
						table2.addCell(c23);
						table2.addCell(c24);
						table2.addCell(c25);
						table2.addCell(c26);
						table2.addCell(c27);
						table2.addCell(c28);
						table2.addCell(c29);
						PdfPCell c211 = null;
						if(obj.length>1 && obj[1]!=null){
							c211 =  new PdfPCell(new Paragraph(obj[1].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
						    c211 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c211);
						PdfPCell c212 = null;
						if(obj.length>2 && obj[2]!=null){
							c212 =  new PdfPCell(new Paragraph(obj[2].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
						    c212 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c212);
						
						PdfPCell c213 = null;
						if(obj.length>5 && obj[5]!=null){
							c213 =  new PdfPCell(new Paragraph(obj[5].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c213 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c213);
						
						PdfPCell c214 = null;
						if(obj.length>7 && obj[7]!=null){
							c214 =  new PdfPCell(new Paragraph(obj[7].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c214 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c214);
						
						PdfPCell c215 = null;
						if(obj.length>10 && obj[10]!=null){
							c215 =  new PdfPCell(new Paragraph(obj[10].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c215 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c215);
						
						PdfPCell c216 = null;
						if(obj.length>9 && obj[9]!=null){
							c216 =  new PdfPCell(new Paragraph(obj[9].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c216 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c216);
						
						PdfPCell c217 = null;
						if(obj.length>8 && obj[8]!=null){
							c217 =  new PdfPCell(new Paragraph(obj[8].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c217 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c217);
						
						PdfPCell c218 = null;
						if(obj.length>3 && obj[3]!=null){
							c218 =  new PdfPCell(new Paragraph(obj[3].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c218 = new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c218);
						
						PdfPCell c219 = null;
						if(obj.length>11 && obj[11]!=null){
							c219 =  new PdfPCell(new Paragraph(obj[11].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c219 =  new PdfPCell(new Paragraph(""));
						}
						table2.addCell(c219);
						PdfPCell t1 =  new PdfPCell();
						t1.addElement(table2); 
						table.addCell(t1);
						
					}else if(i==2){
						PdfPTable table21 = new PdfPTable(width2);
						table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table21.setWidthPercentage(100);
						
						PdfPCell c31 =  new PdfPCell(new Paragraph("Revenue Loss",FontFactory.getFont("TimesNewRoman",9,Font.BOLD,Color.BLACK)));
						table.addCell(c31);
						PdfPCell c311 = null;
						if(obj.length>1 && obj[1]!=null){
							c311 =  new PdfPCell(new Paragraph(obj[1].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c311 =  new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c311);
						PdfPCell c312 = null;
						if(obj.length>2 && obj[2]!=null){
							c312 =  new PdfPCell(new Paragraph(obj[2].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c312 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c312);
						
						PdfPCell c313 = null;
						if(obj.length>5 && obj[5]!=null){
							c313 =  new PdfPCell(new Paragraph(obj[5].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c313 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c313);
						
						PdfPCell c314 = null;
						if(obj.length>7 && obj[7]!=null){
							c314 =  new PdfPCell(new Paragraph(obj[7].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c314 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c314);
						
						PdfPCell c315 = null;
						if(obj.length>10 && obj[10]!=null){
							c315 =  new PdfPCell(new Paragraph(obj[10].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c315 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c315);
						
						PdfPCell c316 = null;
						if(obj.length>9 && obj[9]!=null){
							c316 =  new PdfPCell(new Paragraph(obj[9].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c316 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c316);
						
						PdfPCell c317 = null;
						if(obj.length>8 && obj[8]!=null){
							c317 =  new PdfPCell(new Paragraph(obj[8].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c317 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c317);
						
						PdfPCell c318 = null;
						if(obj.length>3 && obj[3]!=null){
							c318 =  new PdfPCell(new Paragraph(obj[3].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c318 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c318);
						
						PdfPCell c319 = null;
						if(obj.length>11 && obj[11]!=null){
							c319 =  new PdfPCell(new Paragraph(obj[11].toString(),FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}else{
							c319 =   new PdfPCell(new Paragraph("0",FontFactory.getFont("TimesNewRoman",9,Font.NORMAL,Color.BLACK)));
						}
						table21.addCell(c319);
						PdfPCell t11 =  new PdfPCell();
						t11.addElement(table21); 
						table.addCell(t11);
					}
				}
				document.add(table);
			}
			document.close();
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printFormId","RadY");
			}catch(Exception e){
				log.error(e);
			}
		  return mapping.findForward(SUCCESS);	
	}

}
