package com.cgsl.neura.reports;


import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"rawtypes","deprecation"})
public class RevenueReportAction extends DispatchAction{

	UserProfilesTbl user = new UserProfilesTbl();
	Utility	util		=	Utility.getInstance();
	String genBy				=	user.getUserName()+"-";
      

	RevenueReportDAO dao	= new RevenueReportDAO();
	public ActionForward revenueReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1				           =	"";
		String toDate1					           =	"";
		String reportCategory			           =	"";
		java.util.Date fromDate					           =	null;
		java.util.Date toDate						           =	null;
		String fromTime			= "";
		String toTime			= "";
		ArrayList ManagementReportList = null;
		ArrayList MonthlyManagementReportList = null;
		ArrayList DoctorDepartmentRevenueReportList = null;
		try{
			if(request.getParameter("fromDate")!=null){
				fromDate1		=	request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null){
				toDate1			=	request.getParameter("toDate");
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate		=	 util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate			=	 util.convertStringToDateFormat(toDate1);
			}

			if(request.getParameter("fromTime")!=null && !request.getParameter("fromTime").equals("")){
				fromTime			= request.getParameter("fromTime");
			}
			if(request.getParameter("toTime")!=null && !request.getParameter("toTime").equals("")){
				toTime			= request.getParameter("toTime");
			}
			reportCategory = request.getParameter("reportCategory").trim();
			ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);

			switch(currentcategories) {
			case  DailyManagementReport:
				ManagementReportList = dao.searchManagementReport();
				dailyReport(ManagementReportList,request);
				break; 
			case  MonthDateManagementReport:
				MonthlyManagementReportList = dao.searchMonthDateManagementReport();
				monthlyReport(MonthlyManagementReportList,request);
				break; 
			case  DoctorDepartmentRevenueReport:
				DoctorDepartmentRevenueReportList = dao.searchDoctorDepartmentRevenueReport(fromDate, toDate);
				doctorWiseRevenueReport(DoctorDepartmentRevenueReportList ,request, fromDate , toDate);

				break;       
			}
			request.setAttribute("ManagementReport", ManagementReportList);
			request.setAttribute("MonthlyManagementReport", MonthlyManagementReportList);
			request.setAttribute("DoctorDepartmentRevenueReport", DoctorDepartmentRevenueReportList);
			
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		request.setAttribute("fromTime", fromTime);
		request.setAttribute("toTime", toTime);
		request.setAttribute("reportCategory", reportCategory);
		return mapping.findForward("success");
	}
	public enum ReportCategory {
		DailyManagementReport,
		MonthDateManagementReport,
		DoctorDepartmentRevenueReport
	}

	// daily report ....

	public boolean dailyReport(ArrayList  ManagementReportList , HttpServletRequest request) throws DocumentException, MalformedURLException, IOException{
		
		HttpSession	session1   =	request.getSession(false);
		String userName		   =	session1.getAttribute("LoginUser").toString();
		
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat	sdf1=	new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat	sdf3=	new SimpleDateFormat("hh:mm");
		String Department ="";
		String Count 	="";
		boolean	 flag	=	false;
		String header 		= "DAILY MANAGEMENT REPORT";
		float[] hwidths={1f};
		PdfPTable htable = new PdfPTable(hwidths);
		htable.getDefaultCell().setBorder(0);
		htable.getDefaultCell().setBorderWidth(0f);
		htable.setWidthPercentage(100);  

		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 request.getRealPath("/")+"/Prints/DAILYMANAGEMENTREPORT.pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));

		HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
		HeaderFooter footer1 = new HeaderFooter(new Phrase("Prepared By  :" + userName ,new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
		footer.setBorder(0);
		footer1.setBorder(0);
		footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
		footer1.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
		document.setFooter(footer);
		document.setFooter(footer1);

		document.open();
		// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
		
		Paragraph pForm2			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14, Font.BOLD|Font.UNDERLINE,Color.BLACK));
		pForm2.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(pForm2);
		
		float[] widthsHeader={1f};
		PdfPTable tableHeader = new PdfPTable(widthsHeader);
		tableHeader.getDefaultCell().setBorder(Rectangle.BOX);
		tableHeader.setWidthPercentage(100);	
		PdfPCell n11HHead1 = new PdfPCell(new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell n11HHead2 = new PdfPCell(new Paragraph("Begumpet,Secunderabad,Telengana 500003,India.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		
		n11HHead1.disableBorderSide(Rectangle.BOX);
		n11HHead2.disableBorderSide(Rectangle.BOX);
		
		n11HHead1.setPaddingTop(5);
		n11HHead1.setHorizontalAlignment(Element.ALIGN_CENTER);
		n11HHead2.setHorizontalAlignment(Element.ALIGN_CENTER);
		
		tableHeader.addCell(n11HHead1);
		tableHeader.addCell(n11HHead2);
		//document.add(tableHeader);
		
		
		Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pa.setAlignment(Element.ALIGN_CENTER);

		Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa1.setAlignment(Element.ALIGN_CENTER);

		Paragraph pa11 = new Paragraph("Begumpet,Secunderabad,Telengana 500003,India.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa11.setAlignment(Element.ALIGN_CENTER);
			Paragraph pa12 = new Paragraph("Concact:"+"9281113873",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					pa12.setAlignment(Element.ALIGN_CENTER);

		PdfPCell n1M1 	= 	new PdfPCell();
		n1M1.setBorder(PdfPCell.NO_BORDER);
		n1M1.addElement(pa);	
		n1M1.addElement(pa1);	
		n1M1.addElement(pa11);	
		n1M1.addElement(pa12);
		//tableH.addCell(n1M1);
		PdfPCell n11HHImg1 = new PdfPCell();
		n11HHImg1.setBorder(PdfPCell.NO_BORDER);
		
		document.add(tableH);
		document.add(new Paragraph("\n"));
		float[] widthsDR1={0.25f,0.25f,0.25f,0.25f,0.25f,0.25f};
		PdfPTable table12 = new PdfPTable(widthsDR1);
		table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table12.setWidthPercentage(100);

		PdfPCell  p11 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p12 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p13  = new PdfPCell(new Paragraph("DATE :"+ sdf1.format(new Date(System.currentTimeMillis())) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p14  = new PdfPCell(new Paragraph("Time: "+sdf3.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p15 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p16 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p17  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
		p11.disableBorderSide(Rectangle.BOX);
		p12.disableBorderSide(Rectangle.BOX);
		p13.disableBorderSide(Rectangle.BOX);
		p13.disableBorderSide(Rectangle.BOX);
		p14.disableBorderSide(Rectangle.BOX);
		p15.disableBorderSide(Rectangle.BOX);
		p16.disableBorderSide(Rectangle.BOX);
		p17.disableBorderSide(Rectangle.BOX);
		table12.addCell(p11);
		table12.addCell(p12);
		table12.addCell(p13);
		table12.addCell(p14);
		table12.addCell(p15);
		table12.addCell(p16);
		table12.addCell(p17);
		document.add(table12);

		float[] widthsDR={0.18f,0.30f};
		PdfPTable table1 = new PdfPTable(widthsDR);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		if(ManagementReportList!= null && ManagementReportList.size()>0){
			flag	=	true;
			Iterator itr = ManagementReportList.iterator();
			while(itr.hasNext()){
				Object[] obj = (Object[])itr.next();

				if(obj[0]!= null && obj[0]!= null){

					Department =obj[0].toString();
					String dept=Department.replace("*****", ""); //CGSL MONTHLY REVENUE
					Department=dept.trim();
					String header1=Department.replace("CGSL DAILY REPORT", "");  
					Department=header1.trim();
					String header2=Department.replace("23 Jun 2023", "");
					Department=header2.trim();
					String time =Department.replace("Till Time 10:19 AM", "");   
					Department= time;
					String name = Department.replace("Resitration","Registration");
					Department = name;
					String name1 = Department.replace("##","");
					Department= name1;
					PdfPCell  d3;
					if(obj[1].equals("")){
						d3	=	new PdfPCell(new Paragraph(""+ Department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));

					}else{
						d3	=	new PdfPCell(new Paragraph(""+ Department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));						
					}
					d3.disableBorderSide(Rectangle.BOX);
					table1.addCell(d3);
				}
				  PdfPCell  d4 = null ;
				if(obj[1]!= null && obj[1]!= null){
					Count =obj[1].toString();
					
					if(Department.equals("Paid Amount")){
					  d4  	=	new PdfPCell(new Paragraph("" +  Count ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}else{
						 d4  	=	new PdfPCell(new Paragraph("" +  Count ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					}
					d4.disableBorderSide(Rectangle.BOX);
					table1.addCell(d4);
				}
			}
			if(flag){
				request.setAttribute("open1", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}
		document.add(table1);
		document.close();
		return flag;
	}
// managment monthly report .
public boolean monthlyReport(ArrayList  MonthlyManagementReportList , HttpServletRequest request) throws DocumentException, MalformedURLException, IOException{

		HttpSession	session1   =	request.getSession(false);
		String userName		   =	session1.getAttribute("LoginUser").toString();
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat	sdf1=	new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat	sdf3=	new SimpleDateFormat("hh:mm");
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -1);
		String yesterdayDate=  dateFormat.format(cal.getTime());


		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.DAY_OF_MONTH, 1);  

		String Department ="";
		String Count 	="";

		boolean	 flag	=	false;
		String header 		= "MTD MANAGEMENT REPORT";
		float[] hwidths={1f};
		PdfPTable htable = new PdfPTable(hwidths);
		htable.getDefaultCell().setBorder(0);
		htable.getDefaultCell().setBorderWidth(0f);
		htable.setWidthPercentage(100);  

		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 request.getRealPath("/")+"/Prints/MTDMANAGEMENTREPORT.pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));

		HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
		HeaderFooter footer1 = new HeaderFooter(new Phrase("Prepared By  :" + userName ,new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
		footer.setBorder(0);
		footer1.setBorder(0);
		footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
		footer1.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
		document.setFooter(footer);
		document.setFooter(footer1);

		document.open();
		// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
		
		Paragraph pForm2			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14, Font.BOLD|Font.UNDERLINE,Color.BLACK));
		pForm2.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(pForm2);
		
		float[] widthsHeader={1f};
		PdfPTable tableHeader = new PdfPTable(widthsHeader);
		tableHeader.getDefaultCell().setBorder(Rectangle.BOX);
		tableHeader.setWidthPercentage(100);	
		PdfPCell n11HHead1 = new PdfPCell(new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell n11HHead2 = new PdfPCell(new Paragraph("Begumpet,Secunderabad,Telengana 500003,India.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		
		n11HHead1.disableBorderSide(Rectangle.BOX);
		n11HHead2.disableBorderSide(Rectangle.BOX);
		
		n11HHead1.setPaddingTop(5);
		n11HHead1.setHorizontalAlignment(Element.ALIGN_CENTER);
		n11HHead2.setHorizontalAlignment(Element.ALIGN_CENTER);
		
		tableHeader.addCell(n11HHead1);
		tableHeader.addCell(n11HHead2);
		//document.add(tableHeader);
		
		Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pa.setAlignment(Element.ALIGN_CENTER);

		Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa1.setAlignment(Element.ALIGN_CENTER);

		Paragraph pa11 = new Paragraph("Begumpet,Secunderabad,Telengana 500003,India.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa11.setAlignment(Element.ALIGN_CENTER);
			Paragraph pa12 = new Paragraph("Concact:"+"9281113873",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					pa12.setAlignment(Element.ALIGN_CENTER);

		PdfPCell n1M1 	= 	new PdfPCell();
		n1M1.setBorder(PdfPCell.NO_BORDER);
		n1M1.addElement(pa);	
		n1M1.addElement(pa1);	
		n1M1.addElement(pa11);	
		n1M1.addElement(pa12);
		//tableH.addCell(n1M1);
		PdfPCell n11HHImg1 = new PdfPCell();
		n11HHImg1.setBorder(PdfPCell.NO_BORDER);
		
		document.add(tableH);
		document.add(new Paragraph("\n"));
		float[] widthsDR1={0.25f,0.25f,0.25f,0.25f,0.25f,0.25f};
		PdfPTable table12 = new PdfPTable(widthsDR1);
		table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table12.setWidthPercentage(100);

		PdfPCell  p11 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p12 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p13  = new PdfPCell(new Paragraph("DATE :"+ sdf1.format(new Date(System.currentTimeMillis())) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p14  = new PdfPCell(new Paragraph("Time: "+sdf3.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p15 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p16 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p17  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
		p11.disableBorderSide(Rectangle.BOX);
		p12.disableBorderSide(Rectangle.BOX);
		p13.disableBorderSide(Rectangle.BOX);
		p13.disableBorderSide(Rectangle.BOX);
		p14.disableBorderSide(Rectangle.BOX);
		p15.disableBorderSide(Rectangle.BOX);
		p16.disableBorderSide(Rectangle.BOX);
		p17.disableBorderSide(Rectangle.BOX);
		table12.addCell(p11);
		table12.addCell(p12);
		table12.addCell(p13);
		table12.addCell(p14);
		table12.addCell(p15);
		table12.addCell(p16);
		table12.addCell(p17);
		document.add(table12);
		document.add(new Paragraph("\n"));
		
		float[] widthsDR13={0.20f,0.20f,0.10f,0.25f,0.25f,0.25f,0.25f};
		PdfPTable table123 = new PdfPTable(widthsDR13);
		table123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table123.setWidthPercentage(100);

		PdfPCell  p113 =  new PdfPCell(new Paragraph("From :- "+ sdf1.format(cal1.getTime()), FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p123  = new PdfPCell(new Paragraph("To :-"+ yesterdayDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p133 =  new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p143  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p153  = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p163 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p173 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		
		p113.disableBorderSide(Rectangle.BOX);
		p123.disableBorderSide(Rectangle.BOX);
		p133.disableBorderSide(Rectangle.BOX);
		p143.disableBorderSide(Rectangle.BOX);
		p153.disableBorderSide(Rectangle.BOX);
		p163.disableBorderSide(Rectangle.BOX);
		p173.disableBorderSide(Rectangle.BOX);
		
		table123.addCell(p113);
		table123.addCell(p123);
		table123.addCell(p133);
		table123.addCell(p143);
		table123.addCell(p153);
		table123.addCell(p163);
		table123.addCell(p173);
		document.add(table123);

		float[] widthsDR={0.18f,0.30f};
		PdfPTable table1 = new PdfPTable(widthsDR);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		if(MonthlyManagementReportList!= null && MonthlyManagementReportList.size()>0){
			flag	=	true;
			Iterator itr = MonthlyManagementReportList.iterator();
			while(itr.hasNext()){
				Object[] obj = (Object[])itr.next();

				if(obj[0]!= null && obj[0]!= null){
					Department =obj[0].toString();
					String dept=Department.replace("##", "");
					Department=dept;

					String header1=Department.replace("CGSL MONTHLY REVENUE", "");
					Department=header1.trim();
					String header2=Department.replace("***** MTD Revenue : JUN 2023 *****", "");  // *****
					Department=header2.trim();
					 String stars= Department.replace("*****", "");
					 Department=stars;
					PdfPCell d3;
					if(obj[0]!= null && obj[1].equals("") || Department.equals("TOTAL") ){
						d3	=	new PdfPCell(new Paragraph(""+ Department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}else{
						d3	=	new PdfPCell(new Paragraph(""+ Department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					}
					d3.disableBorderSide(Rectangle.BOX);
					table1.addCell(d3);
				}
				if(obj[1]!= null && obj[1]!= null){
					Count =obj[1].toString();
					PdfPCell  d4 = null;  
					if(Department.equals("TOTAL")  || Department.equals("Paid Amount")  ){
						d4  	=	new PdfPCell(new Paragraph("" +  Count ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						
					}else {
						d4  	=	new PdfPCell(new Paragraph("" +  Count ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						
					}
					d4.disableBorderSide(Rectangle.BOX);
					table1.addCell(d4);
				}
			}
			if(flag){
				request.setAttribute("open", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}
		document.add(table1);
		
		
		document.close();
		return flag;
	}
	// Doctor Wise revenue Report.... doctorWiseRevenueReport
	public boolean doctorWiseRevenueReport(ArrayList  MonthlyManagementReportList , HttpServletRequest request, java.util.Date fromDate, java.util.Date toDate) throws DocumentException, MalformedURLException, IOException{
		

		HttpSession	session1   =	request.getSession(false);
		String userName		   =	session1.getAttribute("LoginUser").toString();
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat	sdf1=	new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat	sdf3=	new SimpleDateFormat("hh:mm");
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -1);
		DecimalFormat numberFormat = new DecimalFormat("#0.00");
	
		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.DAY_OF_MONTH, 1);  
		// added department implementation 
		String DoctorName 				=	"";
		String Department 				=	"";
		String firstPatients 			=	"";
		String fallowUpPatients			=	"";
		String IpPatients 				=	"";
		String OpInvestigations 		=	"";
		String OpProcedure 				=	"";
		String OpConsultationRevenue 	=	"";
		String OpInvestigationRevenue	=	"";
		String OpProcedureRevenue 		=	"";
		String IpPatientRevenue 		=	"";
		String OPOtherRevenue1 		=	"";
		String OPPharmacyCount1 		=	"";
		String OPPharmacyRevenue1 		=	"";
		
		// added for count  anil.
		int fallowUpPatient =0;
		
		int firstPatientsCount =0;
		int IpPatientsCount =0;
		int OpInvestigationsCount =0;
		int OpProcedureCount =0;
		double OpConsultationRevenueCount =0.00;
		double OpInvestigationRevenueCount =0.00;
		double OpProcedureRevenueCount =0.00;
		double IpPatientRevenueCount =0.00;
		double OPOtherRevenue =0.00;
		double OPPharmacyCount =0.00;
		double  OPPharmacyRevenue =0.00; //
		
		
		boolean	 flag	=	false;
		String header 		= " DOCTOR WISE REVENUE REPORT";
		float[] hwidths={1f};
		PdfPTable htable = new PdfPTable(hwidths);
		htable.getDefaultCell().setBorder(0);
		htable.getDefaultCell().setBorderWidth(0f);
		htable.setWidthPercentage(100);  

		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 request.getRealPath("/")+"/Prints/DOCTORWISEREVENUEREPORT.pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));

		HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
		HeaderFooter footer1 = new HeaderFooter(new Phrase("Prepared By  :" + userName ,new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
		footer.setBorder(0);
		footer1.setBorder(0);
		footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
		footer1.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
		document.setFooter(footer);
		document.setFooter(footer1);

		document.open();
		// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
		
		Paragraph pForm2			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14, Font.BOLD|Font.UNDERLINE,Color.BLACK));
		pForm2.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(pForm2);
		
		float[] widthsHeader={1f};
		PdfPTable tableHeader = new PdfPTable(widthsHeader);
		tableHeader.getDefaultCell().setBorder(Rectangle.BOX);
		tableHeader.setWidthPercentage(100);	
		PdfPCell n11HHead1 = new PdfPCell(new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell n11HHead2 = new PdfPCell(new Paragraph("Begumpet,Secunderabad,Telengana 500003,India.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		
		n11HHead1.disableBorderSide(Rectangle.BOX);
		n11HHead2.disableBorderSide(Rectangle.BOX);
		
		n11HHead1.setPaddingTop(5);
		n11HHead1.setHorizontalAlignment(Element.ALIGN_CENTER);
		n11HHead2.setHorizontalAlignment(Element.ALIGN_CENTER);
		
		tableHeader.addCell(n11HHead1);
		tableHeader.addCell(n11HHead2);
		//document.add(tableHeader);
		
		
		Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pa.setAlignment(Element.ALIGN_CENTER);

		Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa1.setAlignment(Element.ALIGN_CENTER);

		Paragraph pa11 = new Paragraph("Begumpet,Secunderabad,Telengana 500003,India.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa11.setAlignment(Element.ALIGN_CENTER);
			Paragraph pa12 = new Paragraph("Concact:"+"9281113873",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					pa12.setAlignment(Element.ALIGN_CENTER);

		PdfPCell n1M1 	= 	new PdfPCell();
		n1M1.setBorder(PdfPCell.NO_BORDER);
		n1M1.addElement(pa);	
		n1M1.addElement(pa1);	
		n1M1.addElement(pa11);	
		n1M1.addElement(pa12);
		//tableH.addCell(n1M1);
		PdfPCell n11HHImg1 = new PdfPCell();
		n11HHImg1.setBorder(PdfPCell.NO_BORDER);
		document.add(tableH);

		document.add(new Paragraph("\n"));
		float[] widthsDR1={0.25f,0.25f,0.25f,0.25f,0.25f,0.25f};
		PdfPTable table12 = new PdfPTable(widthsDR1);
		table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table12.setWidthPercentage(100);

		PdfPCell  p11 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p12 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p13  = new PdfPCell(new Paragraph(" From DATE :"+ sdf1.format(fromDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p14  = new PdfPCell(new Paragraph(" To Date "+sdf3.format((toDate)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p15 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p16 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p17  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
		p11.disableBorderSide(Rectangle.BOX);
		p12.disableBorderSide(Rectangle.BOX);
		p13.disableBorderSide(Rectangle.BOX);
		p13.disableBorderSide(Rectangle.BOX);
		p14.disableBorderSide(Rectangle.BOX);
		p15.disableBorderSide(Rectangle.BOX);
		p16.disableBorderSide(Rectangle.BOX);
		p17.disableBorderSide(Rectangle.BOX);
		table12.addCell(p11);
		table12.addCell(p12);
		table12.addCell(p13);
		table12.addCell(p14);
		table12.addCell(p15);
		table12.addCell(p16);
		table12.addCell(p17);
		//document.add(table12);

		float[] widthsDR13={0.15f,0.30f,0.30f,0.40f,0.25f,0.25f,0.25f};
		PdfPTable table123 = new PdfPTable(widthsDR13);
		table123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table123.setWidthPercentage(100);

		PdfPCell  p113 =  new PdfPCell(new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p123  = new PdfPCell(new Paragraph("From Date:"+ sdf1.format(fromDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p133 =  new PdfPCell(new Paragraph("To Date:"+sdf1.format((toDate)),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p153  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p143  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  p163 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  p173 =  new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		
		p113.disableBorderSide(Rectangle.BOX);
		p123.disableBorderSide(Rectangle.BOX);
		p133.disableBorderSide(Rectangle.BOX);
		p153.disableBorderSide(Rectangle.BOX);
		p143.disableBorderSide(Rectangle.BOX);
		p163.disableBorderSide(Rectangle.BOX);
		p173.disableBorderSide(Rectangle.BOX);
		
		
		table123.addCell(p113);
		table123.addCell(p123);
		table123.addCell(p133);
		table123.addCell(p143);
		table123.addCell(p153);
		table123.addCell(p163);
		table123.addCell(p173);
		document.add(table123);
         
		document.add(new Paragraph("\n"));
		float[] widthsDR={0.30f,0.30f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f};
		PdfPTable table1 = new PdfPTable(widthsDR);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);

		PdfPCell c1111 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c21 =	new PdfPCell(new  Paragraph("Department Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c31 =	new PdfPCell(new  Paragraph("No Of OP Fresh Patients",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c41 =	new PdfPCell(new  Paragraph("No Of OP Follow up Patients",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c51 =	new PdfPCell(new  Paragraph("No Of IP Patients",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c61 =	new PdfPCell(new  Paragraph("No Of OP Investigations",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c71 =	new PdfPCell(new  Paragraph("No Of OP Procedures",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c81 =	new PdfPCell(new  Paragraph("OP Consultation Revenue",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c91 =	new PdfPCell(new  Paragraph("OP Investigation Revenue",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c101 =	new PdfPCell(new  Paragraph("OP Procedure Revenue",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c102 =	new PdfPCell(new  Paragraph("OP Other Revenue",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		// , OP Other Revenue
		PdfPCell c111 =	new PdfPCell(new  Paragraph("IP Patient Revenue",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c112 =	new PdfPCell(new  Paragraph("OP Pharmacy Count",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell c113 =	new PdfPCell(new  Paragraph("OP Pharmacy Revenue",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		//, OP Pharmacy Count
		
		c1111.disableBorderSide(Rectangle.LEFT);
		c1111.enableBorderSide(Rectangle.TOP);
		c1111.disableBorderSide(Rectangle.RIGHT);
		c1111.enableBorderSide(Rectangle.BOTTOM);

		c21.disableBorderSide(Rectangle.LEFT);
		c21.enableBorderSide(Rectangle.TOP);
		c21.disableBorderSide(Rectangle.RIGHT);
		c21.enableBorderSide(Rectangle.BOTTOM);

		c31.disableBorderSide(Rectangle.LEFT);
		c31.enableBorderSide(Rectangle.TOP);
		c31.disableBorderSide(Rectangle.RIGHT);
		c31.enableBorderSide(Rectangle.BOTTOM);

		c41.disableBorderSide(Rectangle.LEFT);
		c41.enableBorderSide(Rectangle.TOP);
		c41.disableBorderSide(Rectangle.RIGHT);
		c41.enableBorderSide(Rectangle.BOTTOM);

		c51.disableBorderSide(Rectangle.LEFT);
		c51.enableBorderSide(Rectangle.TOP);
		c51.disableBorderSide(Rectangle.RIGHT);
		c51.enableBorderSide(Rectangle.BOTTOM);

		c61.disableBorderSide(Rectangle.LEFT);
		c61.enableBorderSide(Rectangle.TOP);
		c61.disableBorderSide(Rectangle.RIGHT);
		c61.enableBorderSide(Rectangle.BOTTOM);  

		c71.disableBorderSide(Rectangle.LEFT);
		c71.enableBorderSide(Rectangle.TOP);
		c71.disableBorderSide(Rectangle.RIGHT);
		c71.enableBorderSide(Rectangle.BOTTOM);  
		
		c81.disableBorderSide(Rectangle.LEFT);
		c81.enableBorderSide(Rectangle.TOP);
		c81.disableBorderSide(Rectangle.RIGHT);
		c81.enableBorderSide(Rectangle.BOTTOM);  
		
		c91.disableBorderSide(Rectangle.LEFT);
		c91.enableBorderSide(Rectangle.TOP);
		c91.disableBorderSide(Rectangle.RIGHT);
		c91.enableBorderSide(Rectangle.BOTTOM);  
		
		c101.disableBorderSide(Rectangle.LEFT);
		c101.enableBorderSide(Rectangle.TOP);
		c101.disableBorderSide(Rectangle.RIGHT);
		c101.enableBorderSide(Rectangle.BOTTOM);  
		
		c111.disableBorderSide(Rectangle.LEFT);
		c111.enableBorderSide(Rectangle.TOP);
		c111.disableBorderSide(Rectangle.RIGHT);
		c111.enableBorderSide(Rectangle.BOTTOM);  
		
		c102.disableBorderSide(Rectangle.LEFT);
		c102.enableBorderSide(Rectangle.TOP);
		c102.disableBorderSide(Rectangle.RIGHT);
		c102.enableBorderSide(Rectangle.BOTTOM);  
		
		c112.disableBorderSide(Rectangle.LEFT);
		c112.enableBorderSide(Rectangle.TOP);
		c112.disableBorderSide(Rectangle.RIGHT);
		c112.enableBorderSide(Rectangle.BOTTOM);  
		
		c113.disableBorderSide(Rectangle.LEFT);
		c113.enableBorderSide(Rectangle.TOP);
		c113.disableBorderSide(Rectangle.RIGHT);
		c113.enableBorderSide(Rectangle.BOTTOM);  
		
		
		table1.addCell(c1111);
		table1.addCell(c21);
		table1.addCell(c31);
		table1.addCell(c41);
		table1.addCell(c51);
		table1.addCell(c61);
		table1.addCell(c71);
		table1.addCell(c81);
		table1.addCell(c91);
		table1.addCell(c101);
		table1.addCell(c111);
		table1.addCell(c102);
		table1.addCell(c112);
		table1.addCell(c113);
		
		
		if(MonthlyManagementReportList!= null && MonthlyManagementReportList.size()>0){
			flag	=	true;
			Iterator itr = MonthlyManagementReportList.iterator();
			while(itr.hasNext()){
				Object[] obj = (Object[])itr.next();
					PdfPCell  c1;
					PdfPCell	cell3 ;
					PdfPCell	cell2;
					PdfPCell  c3;
					PdfPCell  c4 ;
					PdfPCell  c5 ;
					PdfPCell	  c6;
					PdfPCell	c7;
					PdfPCell   c8 ;
					PdfPCell   c9 ;	
					PdfPCell   c10 	;
					PdfPCell	c11;
					PdfPCell	cell1 ;
					PdfPCell	 c2;
				String a2="";
				if(obj[0]!= null && obj[0]!= null && !obj[0].equals("")  ){
					DoctorName =obj[0].toString();
					c1=	new PdfPCell(new Paragraph(""+ DoctorName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));

				} else{
					c1=	new PdfPCell(new Paragraph(""+ a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				c1.disableBorderSide(Rectangle.BOX);
				table1.addCell(c1);
				if(obj[1]!= null && obj[1]!= null && !obj[1].equals("") ){
					Department =obj[1].toString();
						 c2 	=	new PdfPCell(new Paragraph("" +  Department ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					
				} else {
						 c2 	=	new PdfPCell(new Paragraph("" +a2  ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				c2.disableBorderSide(Rectangle.BOX);
				table1.addCell(c2);
				
				if(obj[2]!= null && obj[2]!= null && obj[3]!= null && obj[4]!= null && obj[5]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
					firstPatients =obj[2].toString();
				  c3 	=	new PdfPCell(new Paragraph("" +  firstPatients ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					firstPatientsCount +=  Integer.parseInt(firstPatients);
					c3.disableBorderSide(Rectangle.BOX);
				}else{
					c3 	=	new PdfPCell(new Paragraph("" +a2  ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					c3.disableBorderSide(Rectangle.BOX);
				}
				table1.addCell(c3);
			 if(obj[3]!= null && obj[3]!= null && obj[4]!= null  && obj[5]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
					fallowUpPatients =obj[3].toString();
					 c4 	=	new PdfPCell(new Paragraph("" +  fallowUpPatients ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					fallowUpPatient += Integer.parseInt(fallowUpPatients);
					c4.disableBorderSide(Rectangle.BOX);
				}else{
					 c4 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					 c4.disableBorderSide(Rectangle.BOX);
				}
			      table1.addCell(c4);
			    if(obj[4]!= null && obj[4]!= null  && obj[5]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
					IpPatients =obj[4].toString();
					  c5 	=	new PdfPCell(new Paragraph("" +  IpPatients ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					IpPatientsCount +=Integer.parseInt(IpPatients);
					c5.disableBorderSide(Rectangle.BOX);
				}else{
					 c5 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					 c5.disableBorderSide(Rectangle.BOX);
				}
			    table1.addCell(c5);
				    
				    if(obj[5]!= null && obj[5]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
						OpInvestigations =obj[5].toString();
						 c6 	=	new PdfPCell(new Paragraph("" +  OpInvestigations ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						OpInvestigationsCount += Integer.parseInt(OpInvestigations);
						c6.disableBorderSide(Rectangle.BOX);
					}else{
						c6 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						c6.disableBorderSide(Rectangle.BOX);
					}
				    table1.addCell(c6);
			    
			    if(obj[6]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null ){
					OpProcedure =obj[6].toString();
					c7 	=	new PdfPCell(new Paragraph("" +  OpProcedure ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					OpProcedureCount +=  Integer.parseInt(OpProcedure);
					c7.disableBorderSide(Rectangle.BOX);
				}else{
					c7 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					c7.disableBorderSide(Rectangle.BOX);
				}
			    table1.addCell(c7);
			    if(obj[6]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
					OpConsultationRevenue =obj[7].toString();
				   c8 	=	new PdfPCell(new Paragraph("" +  OpConsultationRevenue ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					OpConsultationRevenueCount += Double.parseDouble(OpConsultationRevenue);
					c8.disableBorderSide(Rectangle.BOX);
				}else{
					  c8 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					  c8.disableBorderSide(Rectangle.BOX);
				}
			    table1.addCell(c8);
			    
			    if(obj[6]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
					OpInvestigationRevenue =obj[8].toString();
					 c9 	=	new PdfPCell(new Paragraph("" +  OpInvestigationRevenue ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					OpInvestigationRevenueCount += Double.parseDouble(OpInvestigationRevenue);
					c9.disableBorderSide(Rectangle.BOX);
					}else{
					c9 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					c9.disableBorderSide(Rectangle.BOX);
				}
			    table1.addCell(c9);
			    if(obj[6]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null   ){
					OpProcedureRevenue =obj[9].toString();
					c10 	=	new PdfPCell(new Paragraph("" +  OpProcedureRevenue ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK))); 
					OpProcedureRevenueCount += Double.parseDouble(OpProcedureRevenue);
					c10.disableBorderSide(Rectangle.BOX);
				}else{
					c10 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					c10.disableBorderSide(Rectangle.BOX);
				}
			    table1.addCell(c10);
			    
			    if(obj[6]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null ){
					IpPatientRevenue =obj[10].toString();
					c11 	=	new PdfPCell(new Paragraph("" +  IpPatientRevenue ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					IpPatientRevenueCount += Double.parseDouble(IpPatientRevenue);
					c11.disableBorderSide(Rectangle.BOX);
					
				}else{
					c11 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					c11.disableBorderSide(Rectangle.BOX);
				}
			    table1.addCell(c11);
			    
			    if(obj[6]!= null && obj[6]!= null && obj[7]!= null  && obj[8]!= null && obj[9]!= null && obj[10]!= null && obj[11]!= null  ){
					OPOtherRevenue1 =obj[11].toString();
					cell1 	=	new PdfPCell(new Paragraph("" +  OPOtherRevenue1 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					OPOtherRevenue += Double.parseDouble(OPOtherRevenue1);
					cell1.disableBorderSide(Rectangle.BOX);
					table1.addCell(cell1);
				}else{
					cell1 	=	new PdfPCell(new Paragraph("" +  a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					cell1.disableBorderSide(Rectangle.BOX);
				}
				
				if(obj[12]!= null && obj[12]!= null && obj[0]!= null && obj[1]!= null){
					OPPharmacyCount1 =obj[12].toString();
						cell2 	=	new PdfPCell(new Paragraph("" +  OPPharmacyCount1 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					OPPharmacyCount += Double.parseDouble(OPPharmacyCount1);
					cell2.disableBorderSide(Rectangle.BOX);
				} else{
					cell2=	new PdfPCell(new Paragraph(""+ a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					cell2.disableBorderSide(Rectangle.BOX);
				}
				table1.addCell(cell2);
				
			if(obj[13]!= null && obj[13]!= null && obj[0]!= null && obj[1]!= null){
					OPPharmacyRevenue1 =obj[13].toString();
						cell3 	=	new PdfPCell(new Paragraph("" +  OPPharmacyRevenue1 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					OPPharmacyRevenue += Double.parseDouble(OPPharmacyRevenue1);
					cell3.disableBorderSide(Rectangle.BOX);
				} else{
					cell3=	new PdfPCell(new Paragraph(""+ a2 ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					cell3.disableBorderSide(Rectangle.BOX);
					
				}
				table1.addCell(cell3);
				}
		  if(flag){
				request.setAttribute("open2", "open");
			}else{
				request.setAttribute("status", "No records found");
			}
		}
		float[] widthsDRd={0.30f,0.30f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f,0.25f};
		PdfPTable table = new PdfPTable(widthsDRd);
		table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table.setWidthPercentage(100);

		PdfPCell g =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g1 =	new PdfPCell(new  Paragraph("Grand Total:",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g2 =	new PdfPCell(new  Paragraph(""+firstPatientsCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g3 =	new PdfPCell(new  Paragraph(""+fallowUpPatient,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g4 =	new PdfPCell(new  Paragraph(""+IpPatientsCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g5 =	new PdfPCell(new  Paragraph(""+OpInvestigationsCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g6 =	new PdfPCell(new  Paragraph(""+OpProcedureCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g7 =	new PdfPCell(new  Paragraph(""+numberFormat.format(OpConsultationRevenueCount),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g8 =	new PdfPCell(new  Paragraph(""+numberFormat.format(OpInvestigationRevenueCount),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g9 =	new PdfPCell(new  Paragraph(""+numberFormat.format(OpProcedureRevenueCount),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g10 =	new PdfPCell(new  Paragraph(""+numberFormat.format(IpPatientRevenueCount),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g11 =	new PdfPCell(new  Paragraph(""+numberFormat.format(OPOtherRevenue),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g12 =	new PdfPCell(new  Paragraph(""+numberFormat.format(OPPharmacyCount),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		PdfPCell g13 =	new PdfPCell(new  Paragraph(""+numberFormat.format(OPPharmacyRevenue),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
		g.disableBorderSide(Rectangle.LEFT);
		g.enableBorderSide(Rectangle.TOP);
		g.disableBorderSide(Rectangle.RIGHT);
		g.enableBorderSide(Rectangle.BOTTOM);
		
		g1.disableBorderSide(Rectangle.LEFT);
		g1.enableBorderSide(Rectangle.TOP);
		g1.disableBorderSide(Rectangle.RIGHT);
		g1.enableBorderSide(Rectangle.BOTTOM);
		
		g2.disableBorderSide(Rectangle.LEFT);
		g2.enableBorderSide(Rectangle.TOP);
		g2.disableBorderSide(Rectangle.RIGHT);
		g2.enableBorderSide(Rectangle.BOTTOM);
       
		g3.disableBorderSide(Rectangle.LEFT);
		g3.enableBorderSide(Rectangle.TOP);
		g3.disableBorderSide(Rectangle.RIGHT);
		g3.enableBorderSide(Rectangle.BOTTOM);
       
		g4.disableBorderSide(Rectangle.LEFT);
		g4.enableBorderSide(Rectangle.TOP);
		g4.disableBorderSide(Rectangle.RIGHT);
		g4.enableBorderSide(Rectangle.BOTTOM);
		
		g5.disableBorderSide(Rectangle.LEFT);
		g5.enableBorderSide(Rectangle.TOP);
		g5.disableBorderSide(Rectangle.RIGHT);
		g5.enableBorderSide(Rectangle.BOTTOM);
		
		g6.disableBorderSide(Rectangle.LEFT);
		g6.enableBorderSide(Rectangle.TOP);
		g6.disableBorderSide(Rectangle.RIGHT);
		g6.enableBorderSide(Rectangle.BOTTOM);
		
		g7.disableBorderSide(Rectangle.LEFT);
		g7.enableBorderSide(Rectangle.TOP);
		g7.disableBorderSide(Rectangle.RIGHT);
		g7.enableBorderSide(Rectangle.BOTTOM);
		
		g8.disableBorderSide(Rectangle.LEFT);
		g8.enableBorderSide(Rectangle.TOP);
		g8.disableBorderSide(Rectangle.RIGHT);
		g8.enableBorderSide(Rectangle.BOTTOM);
		
		g9.disableBorderSide(Rectangle.LEFT);
		g9.enableBorderSide(Rectangle.TOP);
		g9.disableBorderSide(Rectangle.RIGHT);
		g9.enableBorderSide(Rectangle.BOTTOM);
		
		g10.disableBorderSide(Rectangle.LEFT);
		g10.enableBorderSide(Rectangle.TOP);
		g10.disableBorderSide(Rectangle.RIGHT);
		g10.enableBorderSide(Rectangle.BOTTOM);
		
		g11.disableBorderSide(Rectangle.LEFT);
		g11.enableBorderSide(Rectangle.TOP);
		g11.disableBorderSide(Rectangle.RIGHT);
		g11.enableBorderSide(Rectangle.BOTTOM);
		
		g12.disableBorderSide(Rectangle.LEFT);
		g12.enableBorderSide(Rectangle.TOP);
		g12.disableBorderSide(Rectangle.RIGHT);
		g12.enableBorderSide(Rectangle.BOTTOM);
		
		g13.disableBorderSide(Rectangle.LEFT);
		g13.enableBorderSide(Rectangle.TOP);
		g13.disableBorderSide(Rectangle.RIGHT);
		g13.enableBorderSide(Rectangle.BOTTOM);
		
		
		table.addCell(g);
		table.addCell(g1);
		table.addCell(g2);
		table.addCell(g3);
		table.addCell(g4);
		table.addCell(g5);
		table.addCell(g6);
		table.addCell(g7);
		table.addCell(g8);
		table.addCell(g9);
		table.addCell(g10);
		table.addCell(g11);
		table.addCell(g12);
		table.addCell(g13);
		
		document.add(table1);
		//document.add(table);
		
		
		
		
		
		document.close();
		return flag;
	}
	@SuppressWarnings("unused")
	private void set(int dayOfMonth, int i) {
		// TODO Auto-generated method stub

	}

}
