package com.cgsl.neura.hr;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DeathCertificateTbl;
import com.cgsl.neura.bean.MedicalCertificateTbl;
import com.cgsl.neura.bean.MedicalFitnessTrekkingTbl;
import com.cgsl.neura.bean.MlcIntimationCertificateTbl;
/*import com.cgsl.neura.bean.BabyDischargeNoteHeaderTbl;
import com.cgsl.neura.bean.DeathCertificateTbl;
import com.cgsl.neura.bean.MedicalCertificateTbl;
import com.cgsl.neura.bean.MedicalFitnessTrekkingTbl;
import com.cgsl.neura.bean.MlcIntimationCertificateTbl;*/
import com.cgsl.neura.bean.SickLeaveCertificateItemTbl;
import com.cgsl.neura.bean.SickLeaveCertificateTbl;
import com.cgsl.neura.bean.cisfRefLetterEmpTbl;
import com.cgsl.neura.hrBean.EmpSalaryDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeContactDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
@SuppressWarnings({"unchecked","deprecation","unlikely-arg-type"})
public class EmpLettersDAO {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(EmpLettersDAO.class);
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	public String getReleavingLetter(String empId,HttpServletRequest request) { 
		Date date = new Date(System.currentTimeMillis());
		SimpleDateFormat dte = new SimpleDateFormat("dd/MM/yyyy");
		String dt = dte.format(date);
		String empName = "";
		String designation = "";
		String department = "";
		EmployeeProfDetailsTbl prof = null ;
		
		try {
		prof = (EmployeeProfDetailsTbl)util.getObject("EmployeeProfDetailsTbl", "employeeId",empId, 0, 0);
		
		if(prof != null) {
			empName = prof.getFirstName()+" "+prof.getMiddleName()+" "+prof.getLastName();
			designation= prof.getMasterDesignationTbl().getDesignDesc();
			department =prof.getMasterHrDepartmentTbl().getDeptHrDesc();			
		}else {
			request.setAttribute("status", "Employee contact details does not exist. Please fill contact details.");
			return "failure";
		}
			
		Document document = new Document(PageSize.A4,50, 50, 30, 30);
		
		String filePath = request.getRealPath("/") + "/Prints/Letters/releaving"+empId+".pdf";
		File file = new File(filePath);

		// Create directories if they do not exist
		if (!file.getParentFile().exists()) {
		    file.getParentFile().mkdirs(); // Creates the required directories
		}

		// Now you can proceed to generate the PDF
		PdfWriter.getInstance(document, new FileOutputStream(filePath));
		
		document.open(); 
		Paragraph  heading = new Paragraph("Relieving Letter",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		heading.setAlignment(Element.ALIGN_CENTER);
		Paragraph date1 = new Paragraph("Date : "+dt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)); 
		Paragraph ename = new Paragraph("Employee Name : "+empName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		Paragraph eid = new Paragraph("Employee Id : "+empId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		Paragraph design = new Paragraph("Designation : "+designation,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		Paragraph dept = new Paragraph("Department : "+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		date1.setAlignment(Element.ALIGN_RIGHT);
		document.add(heading);
		document.add(date1);		
		document.add(new Paragraph("\n"));
		document.add(ename);
		document.add(eid);
		document.add(design);
		document.add(dept);
		document.add(new Paragraph("\n"));
		Paragraph sub = new Paragraph("Sub: Relieving Letter",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		Paragraph eName = new Paragraph("Dear "+empName+" ,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(sub);
		document.add(new Paragraph("\n"));
		document.add(eName);
		document.add(new Paragraph("\n"));
		Paragraph par = new Paragraph("This is with reference to your resignation dated "+dt+" .",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par);
		document.add(new Paragraph("\n"));
		Paragraph par1 = new Paragraph("Your resignation has been accepted and you are relieved from the services of our company effective from the closing hours of "+dt+" .",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par1);
		document.add(new Paragraph("\n"));
		Paragraph par2 = new Paragraph("We thank you for your efforts and contribution during your tenure with us and wish you all the best in your future endeavors.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par2);
		document.add(new Paragraph("\n"));
		Paragraph par3 = new Paragraph("Yours sincerely,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par3);
		Paragraph par4 = new Paragraph("for "+util.getHospitals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par4);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		Paragraph par5 = new Paragraph("Manager-HR",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par5);
		
		document.close();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("empId", empId);
		return "success";
		
	}
	
	public String getExperienceLetter(String empId,HttpServletRequest request) { 
		Date date = new Date(System.currentTimeMillis());
		SimpleDateFormat dte = new SimpleDateFormat("dd/MM/yyyy");
		String dt = dte.format(date);
		String empName          = "";
		String designation      = "";
		String department       = "";
		Date resignation;
		String resignationDt    = "";
		EmployeeProfDetailsTbl prof = null ;
		
		try {
			
		prof = (EmployeeProfDetailsTbl)util.getObject("EmployeeProfDetailsTbl", "employeeId",empId, 0, 0);
		
		if(prof != null) {
			empName = prof.getFirstName()+" "+prof.getMiddleName()+" "+prof.getLastName();
			designation= prof.getMasterDesignationTbl().getDesignDesc();
			department =prof.getMasterHrDepartmentTbl().getDeptHrDesc();
			if(prof.getEndDate()!=null) {
			resignation = prof.getEndDate();		
			SimpleDateFormat dte2 = new SimpleDateFormat("dd/MM/yyyy");
			 resignationDt = dte2.format(resignation);
			}else {
			 request.setAttribute("status", "Please Update End Date In Employee Creation.");
				return "failure";
			}
		}else {
			request.setAttribute("status", "Employee contact details does not exist. Please fill contact details.");
			return "failure";
		}
			


		Document document = new Document(PageSize.A4,50, 50, 30, 30); 
		
		String filePath = request.getRealPath("/") + "/Prints/Letters/experienceLetter"+empId+".pdf";
		File file = new File(filePath);

		// Create directories if they do not exist
		if (!file.getParentFile().exists()) {
		    file.getParentFile().mkdirs(); // Creates the required directories
		}

		// Now you can proceed to generate the PDF
		PdfWriter.getInstance(document, new FileOutputStream(filePath));
		
		document.open();
		Paragraph date1 = new Paragraph("Date : "+dt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)); 
		
		
		 Chunk underline = new Chunk("TO WHOM SO EVER IT MAY CONCERN");
		 underline.setUnderline(0.1f, -2f); //0.1 thick, -2 y-location
		
		 Chunk underline1 = new Chunk("EXPERIENCE CUM RELIEVING CERTIFICATE");
	     underline1.setUnderline(0.1f, -2f); //0.1 thick, -2 y-location
	 
	     Phrase phrase = new Phrase();
	     Phrase phrase1 = new Phrase();
	     phrase.add(underline);
	     phrase1.add(underline1);

	     Paragraph para = new Paragraph();
	     Paragraph para1 = new Paragraph();
	     para.add(phrase);
	     para1.add(phrase);	     
	     para.setAlignment(Element.ALIGN_CENTER);
	     para1.setAlignment(Element.ALIGN_CENTER);
	     
		 date1.setAlignment(Element.ALIGN_RIGHT);
		 document.add(date1);
		 document.add(new Paragraph("\n"));
		 document.add(para);
		 document.add(new Paragraph("\n"));
		Paragraph par = new Paragraph("This is to certify that Mr/Ms "+empName+" has worked as "+designation+" in the department of " +department+" in this organization from "+dt+ " to "+resignationDt+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par);
		document.add(new Paragraph("\n"));
		Paragraph par1 = new Paragraph("He/She resigned from this organization on his/her own accord and He/she is relieved from his/her duties on "+resignationDt+" .",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par1);
		document.add(new Paragraph("\n"));
		Paragraph par2 = new Paragraph("During the tenure He/she worked efficiently and his/her conduct was good.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par2);
		document.add(new Paragraph("\n"));
		Paragraph sub = new Paragraph("We wish his/her all success in future endeavors.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(sub);
		document.add(new Paragraph("\n"));
		Paragraph par4 = new Paragraph("for "+util.getHospitals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par4);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		Paragraph par5 = new Paragraph("Manager-HR",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par5);
		
		document.close();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("empId", empId);
		return "success";
	}
	
	
	public String getNoDueFormDetails(String empId,HttpServletRequest request) throws Exception{
		String empName          = "";
		String designation      = "";
		Date resignation ;
		String resignationDt    = "";
		String recoveryDays     = "";
		String lastDt           = "";
		String noticePeriod     = "";
		String hod              = "";
		String reportManager    = "";
		String doj              = "";
		EmployeeProfDetailsTbl prof = null ;			
		
		try {
			
			prof = (EmployeeProfDetailsTbl)util.getObject("EmployeeProfDetailsTbl", "employeeId",empId, 0, 0);
			
			if(prof != null) {
				empName = prof.getFirstName()+" "+prof.getMiddleName()+" "+prof.getLastName();
				designation= prof.getMasterDesignationTbl().getDesignDesc();
				if(prof.getEndDate()!=null) {
					resignation = prof.getEndDate();		
					SimpleDateFormat dte2 = new SimpleDateFormat("dd/MM/yyyy");
					 resignationDt = dte2.format(resignation);
					}else {
					 request.setAttribute("status", "Please Update End Date In Employee Creation.");
						return "failure";
					}
			}else {
				request.setAttribute("status", "Employee contact details does not exist. Please fill contact details.");
				return "failure";
			}
				
			Document document = new Document(PageSize.A4,50, 50, 30, 30); 
			
			String filePath = request.getRealPath("/") + "/Prints/Letters/noDue"+empId+".pdf";
			File file = new File(filePath);

			// Create directories if they do not exist
			if (!file.getParentFile().exists()) {
			    file.getParentFile().mkdirs(); // Creates the required directories
			}

			// Now you can proceed to generate the PDF
			PdfWriter.getInstance(document, new FileOutputStream(filePath));
			
			document.open();
			float[] widthSign={1f};
			PdfPTable table1 = new PdfPTable(widthSign);
			table1.setWidthPercentage(100);			
		
			PdfPTable table4 = new PdfPTable(widthSign);
			table4.setWidthPercentage(100);
			
			PdfPCell  parHead  =new PdfPCell(new Paragraph("NO DUES FORM",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			parHead.setHorizontalAlignment(Element.ALIGN_CENTER);
			parHead.disableBorderSide(Rectangle.BOX);
			table1.addCell(parHead);
			document.add(table1);	

			float[] widths={0.30f,0.02f,0.30f,0.3f,0.02f,0.3f};
			PdfPTable table2 = new PdfPTable(widths);
			table2.setWidthPercentage(100);
	
			PdfPCell a1 =	new PdfPCell(new Paragraph("Employee Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph(""+empName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			PdfPCell a4 =	new PdfPCell(new Paragraph("Employee Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a6 =	new PdfPCell(new Paragraph(""+empId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.RIGHT);
			a2.disableBorderSide(Rectangle.LEFT);
			a2.disableBorderSide(Rectangle.RIGHT);
			a3.disableBorderSide(Rectangle.LEFT);
			a4.disableBorderSide(Rectangle.RIGHT);
			a5.disableBorderSide(Rectangle.LEFT);
			a5.disableBorderSide(Rectangle.RIGHT);
			a6.disableBorderSide(Rectangle.LEFT);
			table2.addCell(a1);
			table2.addCell(a2);
			table2.addCell(a3);
			table2.addCell(a4);
			table2.addCell(a5);
			table2.addCell(a6);
			
			PdfPCell b1 =	new PdfPCell(new Paragraph("DOJ" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new Paragraph(""+doj,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			PdfPCell b4 =	new PdfPCell(new Paragraph("ReportIng Manager" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b6 =	new PdfPCell(new Paragraph(""+reportManager,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.RIGHT);
			b2.disableBorderSide(Rectangle.LEFT);
			b2.disableBorderSide(Rectangle.RIGHT);
			b3.disableBorderSide(Rectangle.LEFT);
			b4.disableBorderSide(Rectangle.RIGHT);
			b5.disableBorderSide(Rectangle.LEFT);
			b5.disableBorderSide(Rectangle.RIGHT);
			b6.disableBorderSide(Rectangle.LEFT);
			table2.addCell(b1);
			table2.addCell(b2);
			table2.addCell(b3);
			table2.addCell(b4);
			table2.addCell(b5);
			table2.addCell(b6);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Designation" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new Paragraph(""+designation,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			PdfPCell c4 =	new PdfPCell(new Paragraph("HOD" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c6 =	new PdfPCell(new Paragraph(""+hod,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.RIGHT);
			c2.disableBorderSide(Rectangle.LEFT);
			c2.disableBorderSide(Rectangle.RIGHT);
			c3.disableBorderSide(Rectangle.LEFT);
			c4.disableBorderSide(Rectangle.RIGHT);
			c5.disableBorderSide(Rectangle.LEFT);
			c5.disableBorderSide(Rectangle.RIGHT);
			c6.disableBorderSide(Rectangle.LEFT);
			table2.addCell(c1);
			table2.addCell(c2);
			table2.addCell(c3);
			table2.addCell(c4);
			table2.addCell(c5);
			table2.addCell(c6);
			
			PdfPCell d1 =	new PdfPCell(new Paragraph("Date of Resignation" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d3 =	new PdfPCell(new Paragraph(""+resignationDt,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			PdfPCell d4 =	new PdfPCell(new Paragraph("Notice Period served/Not Served" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell d5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d6 =	new PdfPCell(new Paragraph(""+noticePeriod,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			d1.disableBorderSide(Rectangle.RIGHT);
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d3.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d6.disableBorderSide(Rectangle.LEFT);
			table2.addCell(d1);
			table2.addCell(d2);
			table2.addCell(d3);
			table2.addCell(d4);
			table2.addCell(d5);
			table2.addCell(d6);
			
			PdfPCell e1 =	new PdfPCell(new Paragraph("Last Working Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell e3 =	new PdfPCell(new Paragraph(""+lastDt,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			PdfPCell e4 =	new PdfPCell(new Paragraph("Any notice period recovery days" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell e5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell e6 =	new PdfPCell(new Paragraph(""+recoveryDays,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			e1.disableBorderSide(Rectangle.RIGHT);
			e2.disableBorderSide(Rectangle.LEFT);
			e2.disableBorderSide(Rectangle.RIGHT);
			e3.disableBorderSide(Rectangle.LEFT);
			e4.disableBorderSide(Rectangle.RIGHT);
			e5.disableBorderSide(Rectangle.LEFT);
			e5.disableBorderSide(Rectangle.RIGHT);
			e6.disableBorderSide(Rectangle.LEFT);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			table2.addCell(e4);
			table2.addCell(e5);
			table2.addCell(e6);		
			
			document.add(table2);
			
			
			
			PdfPCell  parHeading  = new PdfPCell(new Paragraph("Departmental Clearance",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			parHeading.setHorizontalAlignment(Element.ALIGN_CENTER);
			parHeading.disableBorderSide(Rectangle.BOX);
			table4.addCell(parHeading);
			document.add(table4);
			
			
			float[] widths5={0.1f,0.35f,0.35f,0.35f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("S.no" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph("Department",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new Paragraph("Any Recovery/Clear",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new Paragraph("HOD Signature" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(f1);
			table5.addCell(f2);
			table5.addCell(f3);
			table5.addCell(f4);
			
			PdfPCell g1 =	new PdfPCell(new Paragraph("1" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell g2 =	new PdfPCell(new Paragraph("HOD (Concerned)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell g3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell g4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(g1);
			table5.addCell(g2);
			table5.addCell(g3);
			table5.addCell(g4);
			
			
			PdfPCell h1 =	new PdfPCell(new Paragraph("2" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell h2 =	new PdfPCell(new Paragraph("Accounts",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell h3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell h4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(h1);
			table5.addCell(h2);
			table5.addCell(h3);
			table5.addCell(h4);
			
			PdfPCell i1 =	new PdfPCell(new Paragraph("3" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell i2 =	new PdfPCell(new Paragraph("Stores",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell i3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell i4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(i1);
			table5.addCell(i2);
			table5.addCell(i3);
			table5.addCell(i4);
			
			PdfPCell j1 =	new PdfPCell(new Paragraph("4" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell j2 =	new PdfPCell(new Paragraph("Pharmacy Dept.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell j3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell j4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(j1);
			table5.addCell(j2);
			table5.addCell(j3);
			table5.addCell(j4);
			
			PdfPCell k1 =	new PdfPCell(new Paragraph("5" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph("Billing",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell k3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell k4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(k1);
			table5.addCell(k2);
			table5.addCell(k3);
			table5.addCell(k4);
			
			PdfPCell l1 =	new PdfPCell(new Paragraph("6" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell l2 =	new PdfPCell(new Paragraph("IT (Information Technology)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell l3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell l4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(l1);
			table5.addCell(l2);
			table5.addCell(l3);
			table5.addCell(l4);
			
			PdfPCell m1 =	new PdfPCell(new Paragraph("7" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell m2 =	new PdfPCell(new Paragraph("Medical Records",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell m3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell m4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table5.addCell(m1);
			table5.addCell(m2);
			table5.addCell(m3);
			table5.addCell(m4);
			
			PdfPCell n1 =	new PdfPCell(new Paragraph("8" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell n2 =	new PdfPCell(new Paragraph("Chief Security Officer",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell n3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell n4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		
			table5.addCell(n1);
			table5.addCell(n2);
			table5.addCell(n3);
			table5.addCell(n4);
			
			document.add(table5);
			
			float[] widthSign3={1f};
			PdfPTable table6 = new PdfPTable(widthSign3);
			table6.setWidthPercentage(100);
			
			PdfPCell  parHeadings  =new PdfPCell(new Paragraph("For Human Resource Department use",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			parHeadings.setHorizontalAlignment(Element.ALIGN_CENTER);
			table6.addCell(parHeadings);
			document.add(table6);
			
			float[] widths51={0.1f,0.35f,0.35f,0.35f};
			PdfPTable table7 = new PdfPTable(widths51);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			PdfPCell o1 =	new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell o2 =	new PdfPCell(new Paragraph("Details",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell o3 =	new PdfPCell(new Paragraph("Yes/No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell o4 =	new PdfPCell(new Paragraph("Remarks" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		
			table7.addCell(o1);
			table7.addCell(o2);
			table7.addCell(o3);
			table7.addCell(o4);
		
			PdfPCell p1 =	new PdfPCell(new Paragraph("1" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph("ID Card Surrendered (Y/N):",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(p1);
			table7.addCell(p2);
			table7.addCell(p3);
			table7.addCell(p4);
			
			PdfPCell q1 =	new PdfPCell(new Paragraph("2" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell q2 =	new PdfPCell(new Paragraph("Eligible for Gratuity (Y/N):",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell q3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell q4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(q1);
			table7.addCell(q2);
			table7.addCell(q3);
			table7.addCell(q4);
			
			PdfPCell u1 =	new PdfPCell(new Paragraph("3" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell u2 =	new PdfPCell(new Paragraph("Last month Salary Hold/Paid:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell u3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell u4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(u1);
			table7.addCell(u2);
			table7.addCell(u3);
			table7.addCell(u4);
			
			PdfPCell v1 =	new PdfPCell(new Paragraph("4" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell v2 =	new PdfPCell(new Paragraph("Notice Recovery/Payout:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell v3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell v4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(v1);
			table7.addCell(v2);
			table7.addCell(v3);
			table7.addCell(v4);
		
			PdfPCell r1 =	new PdfPCell(new Paragraph("5" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell r2 =	new PdfPCell(new Paragraph("Loss of Pay:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell r3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell r4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(r1);
			table7.addCell(r2);
			table7.addCell(r3);
			table7.addCell(r4);
			
			PdfPCell s1 =	new PdfPCell(new Paragraph("6" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell s2 =	new PdfPCell(new Paragraph("Other Payments:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell s3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell s4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(s1);
			table7.addCell(s2);
			table7.addCell(s3);
			table7.addCell(s4);
			
			PdfPCell t1 =	new PdfPCell(new Paragraph("7" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell t2 =	new PdfPCell(new Paragraph("Exit Interview Done: ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell t3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell t4 =	new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			table7.addCell(t1);
			table7.addCell(t2);
			table7.addCell(t3);
			table7.addCell(t4);
		
			document.add(table7);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			Paragraph par5 = new Paragraph("Sign……………….",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph  sign = new Paragraph("Human Resource department",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			
			document.add(par5);
			document.add(sign);
			
			document.close();
			} catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
		request.setAttribute("empId", empId);
		return "success";
	}
	
	
	
	public String appointmentLetter(String empId,HttpServletRequest request) { 
		Date date = new Date(System.currentTimeMillis());
		SimpleDateFormat dte = new SimpleDateFormat("dd/MM/yyyy");
		String dt = dte.format(date);
		
		String empName          = "";
		String department       = "";
		String title            = ""; 
		String hsno             = "";		
		String district         = "";
		String city             = "";
		String pincode          = ""; 
		String position         = "";
		Date   doj              = null;
		EmpSalaryDetailsTbl        sal  = null ;
		EmployeeContactDetailsTbl  cont = null ;
 		
		try {
			
		sal = (EmpSalaryDetailsTbl)util.getObject("EmpSalaryDetailsTbl", "employeeProfDetailsTbl",empId, 0, 0);
		cont = (EmployeeContactDetailsTbl)util.getObject("EmployeeContactDetailsTbl", "employeeProfDetailsTbl",empId, 0, 0);
		System.out.println("sal---#############--->:"+sal);
		System.out.println("cont---#############--->:"+cont);
		if(sal != null && cont != null) {
			empName = sal.getEmployeeProfDetailsTbl().getFirstName() +" "+ sal.getEmployeeProfDetailsTbl().getLastName();
			department =sal.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc();
			position  = sal.getEmployeeProfDetailsTbl().getMasterPositionTbl().getPositionDesc();
			SimpleDateFormat dte2 = new SimpleDateFormat("dd/MM/yyyy");
			title = sal.getEmployeeProfDetailsTbl().getMasterHrTitleTbl().getTitleDesc();
			hsno = cont.getHouseNo();
			district  = cont.getMasterDistrictTbl().getDistrictDesc();
			city  = cont.getCity();
			pincode = cont.getPincode();
			doj = sal.getEmployeeProfDetailsTbl().getDateOfJoining();
			
		}else {
			if(sal == null)
				request.setAttribute("status", "Employee salary details does not exist. Please fill salary details.");
			else if(cont == null)
				request.setAttribute("status", "Employee contact details does not exist. Please fill contact details.");
			return "failure";
		}
			
		Document document = new Document(PageSize.A4,50, 50, 30, 30);
		
		String filePath = request.getRealPath("/") + "/Prints/Letters/appointment"+empId+".pdf";
		File file = new File(filePath);

		// Create directories if they do not exist
		if (!file.getParentFile().exists()) {
		    file.getParentFile().mkdirs(); // Creates the required directories
		}

		// Now you can proceed to generate the PDF
		PdfWriter.getInstance(document, new FileOutputStream(filePath));
		
		document.open();
		Paragraph date1 = new Paragraph("Date : "+dt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)); 
		
		
		
		 date1.setAlignment(Element.ALIGN_RIGHT);
		 document.add(date1);
		
	
		Paragraph par = new Paragraph("To",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par);
		Paragraph par1 = new Paragraph(title+"."+empName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par1);
		if(hsno !=  null && !hsno.equals("")) {
			Paragraph par2 = new Paragraph(hsno+",",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(par2);
		}
		if(city !=  null && !city.equals("")) {
			Paragraph sub = new Paragraph(city+",",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(sub);
		}
		if(district !=  null && !district.equals("")) {
			Paragraph par4 = new Paragraph(district,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(par4);
		}
		if(city !=  null && !city.equals("")) {
			Paragraph parPin4 = new Paragraph(pincode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(parPin4);
		}
		document.add(new Paragraph("\n"));
		
		Paragraph par5 = new Paragraph("Dear "+empName.toUpperCase()+",",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par5);
		document.add(new Paragraph("\n"));
		
		Paragraph par6 = new Paragraph("Sub: Appointment Letter",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		par6.setAlignment(Element.ALIGN_CENTER);
		document.add(par6);
		document.add(new Paragraph("\n"));
		
		Paragraph par7 = new Paragraph("With reference to your interview and subsequent discussions you had with us, we have pleasure in appointing you as " +position+" in the "+department+" in our organization, effective from "+dte.format(doj)+" on the following terms and conditions:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par7);
		document.add(new Paragraph("\n"));
		
		Paragraph par8 = new Paragraph("1.	Compensation:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par8);
		Paragraph par9 = new Paragraph("a)	Your Cost to Company (CTC) will be Rs."+sal.getGrandTotal()+"/- per month.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par9);
		Paragraph par10 = new Paragraph("b)	You will be entitled to other Compensation and Benefits in accordance with the policies of the Hospital as modified and intimated to you from time to time.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par10);
		Paragraph par11 = new Paragraph("c)	All matters pertaining to your compensation are matter between the Hospital and yourself and should be kept confidential.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par11);
		document.add(new Paragraph("\n"));
		Paragraph par12 = new Paragraph("2.	Salary revision:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par12);
		Paragraph par13 = new Paragraph("Your salary will be reviewed in the month of July of each year, or at such other time as the Management may decide. Salary revisions are discretionary and will be subject to, and on the basis of effective performance and results.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par13);
		document.add(new Paragraph("\n"));
		
		Paragraph par14 = new Paragraph("3.	Posting & Transfer:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par14);
		Paragraph par15 = new Paragraph("Your initial posting will be at Hyderabad.  However, your services are liable to be transferred, at the sole discretion of Management, in such other capacity as the company may determine, to any department / section, location, associate, sister concern or subsidiary, at any place in India, whether existing today or which may come up in future.   In such a case, you will be governed by the terms and conditions of the service applicable at the new placement location.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par15);
		document.add(new Paragraph("\n"));
				
		Paragraph par16 = new Paragraph("4.	Probation:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par16);
		Paragraph par17 = new Paragraph("You will be on probation for a period of six months.  The period of probation can be extended at the discretion of the Management and you will continue to be on probation till an order of confirmation has been issued in writing.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par17);
		document.add(new Paragraph("\n"));
		
		Paragraph par18 = new Paragraph("5.	Leave:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par18);
		Paragraph par19 = new Paragraph("You will be entitled to leaves as per policy of the company.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par19);
		document.add(new Paragraph("\n"));
		
		
		Paragraph par20 = new Paragraph("6.	Full Time Employment:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par20);
		Paragraph par21 = new Paragraph("Your position is a whole time employment with the Company and you shall devote yourself exclusively to the business and interests of the company. You will not take up any other work for remuneration (part time or otherwise) or work in an advisory capacity, or be interested directly or indirectly in any other trade or business during your employment with the company, without permission in writing from the Management. ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par21);
		document.add(new Paragraph("\n"));
		
		
		Paragraph par22 = new Paragraph("7.	Intellectual Property:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par22);
		Paragraph par23 = new Paragraph("If you conceive any new or advanced method of improving designs/ processes/ formulae/ systems, etc. in relation to the business/ operations of the Company, such developments will be fully communicated to the company and will be, and remain, the sole right/ property of the Company.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par23);
		document.add(new Paragraph("\n"));
		
		Paragraph par24 = new Paragraph("8.	Responsibilities & Duties:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par24);
		Paragraph par25 = new Paragraph("Your work in the organization will be subject to the rules and regulations of the organization as laid down in relation to conduct, discipline and other matters. You will always be alive to responsibilities and duties attached to your office and conduct yourself accordingly. You must effectively perform to ensure results.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par25);
		document.add(new Paragraph("\n"));
		
		Paragraph par26 = new Paragraph("9.	Past Records:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par26);
		Paragraph par27 = new Paragraph("If any declaration given, or information furnished by you, to the company proves to be false, or if you are found to have willfully suppressed any material information, in such cases, you will be liable to removal from services without any notice.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par27);
		document.add(new Paragraph("\n"));
		
		Paragraph par28 = new Paragraph("10. Retirement:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par28);
		Paragraph par29 = new Paragraph("The retirement age is 60 years.  You will retire from the employment of the Company at the end of the month in which you attain 60 years of age.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par29);
		document.add(new Paragraph("\n"));
		
		Paragraph par30 = new Paragraph("11. Retirals:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par30);
		Paragraph par31 = new Paragraph("a)	You will participate in the Company Provident Fund Scheme as per the policy of the company.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par31);
		Paragraph par32 = new Paragraph("b)	You will be entitled to gratuity in accordance with the rules governing such payment.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par32);
		document.add(new Paragraph("\n"));
		
		Paragraph par33 = new Paragraph("12. Termination of employment:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par33);
		Paragraph par34 = new Paragraph("During the probationary period and any extension thereof, your services may be terminated on either side by giving one month’s notice or salary in lieu thereof.  However, on confirmation the services can be terminated from either side by giving one month notice or salary in lieu thereof.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par34);
		Paragraph par35 = new Paragraph("Upon termination of employment, you will immediately hand over to the Company all correspondence, specifications, formulae, books, documents, market data, cost data, drawings, affects or records belonging to the Company or relating to its business and shall not retain or make copies of these items.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par35);
		Paragraph par36 = new Paragraph("Upon termination of employment, you will also return all company property, which may be in your possession.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par36);
		document.add(new Paragraph("\n"));
		
		
		Paragraph par37 = new Paragraph("13. General:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par37);
		Paragraph par38 = new Paragraph("Your employment will be subject to the following conditions:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par38);
		document.add(new Paragraph("\n"));
		
		Paragraph par39 = new Paragraph("a)	You being found medically fit by a doctor nominated by the company.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par39);
		Paragraph par40 = new Paragraph("b) You furnishing copies of certificates of your qualifications and experiences.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par40);
		Paragraph par41 = new Paragraph("c) Receiving satisfactory references and certificates from your previous employers, if any,regards to your satisfactory performances and conduct.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par41);
		Paragraph par42 = new Paragraph("d) You furnishing the birth/school leaving certificate for proof of your age.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par42);
		
		document.add(new Paragraph("\n"));
		
		Paragraph par43 = new Paragraph("Please confirm your acceptance of the appointment on the above terms and conditions by signing (initialing each page) and returning this letter for our records.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par43);
		
		document.add(new Paragraph("\n"));	
		Paragraph par44 = new Paragraph("All other terms and conditions of employment will be governed by the policies of the Hospital. All policies of the Hospital are subject to change from time to time, at the sole discretion of the Hospital",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par44);
		
		document.add(new Paragraph("\n"));	

		Paragraph par451 = new Paragraph("We wish you good luck and a very bright career with us and welcome to Crane Global Solutions Limited (A Unit of Hyderabad Institute of Oncology Pvt Ltd).",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par451);
		Paragraph par45 = new Paragraph("We wish you good luck and a very bright career with us and welcome to Crane Global Solutions Limited (A Unit of Hyderabad Institute of Oncology Pvt Ltd).",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par45);
		document.add(new Paragraph("\n"));	
		
		Paragraph par46 = new Paragraph("Warm Regards",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par46);
		document.add(new Paragraph("\n"));
		
		Paragraph par47 = new Paragraph("For "+util.getHospitals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par47);
		document.add(new Paragraph("\n"));
		Paragraph par48 = new Paragraph("P. Sridhar",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par48);
		Paragraph par49 = new Paragraph("Chief Executive Officer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par49);
		document.add(new Paragraph("\n"));	
		
		Paragraph par50 = new Paragraph("Acceptance:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par50);
		document.add(new Paragraph("\n"));
		
		Paragraph par51 = new Paragraph("I have read the terms and conditions of this letter of appointment and confirm my acceptance of the same. ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par51);
		document.add(new Paragraph("\n"));	
		document.add(new Paragraph("\n"));	
		document.add(new Paragraph("\n"));	
		document.add(new Paragraph("\n"));	
		
		Paragraph par52 = new Paragraph("(Signature and Date)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		document.add(par52);
		
		document.close();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("empId", empId);
		return "success";
	}
	
	
	public String getOfferLetter(String empId,HttpServletRequest request) { 
		Date date = new Date(System.currentTimeMillis());
		SimpleDateFormat dte = new SimpleDateFormat("dd/MM/yyyy");
		String dt = dte.format(date);
		String empName = "";
		String designation = "";
		String department = "";
		String hsno = "";
		String city ="";
		String state ="";
		Date doj =null ;
		EmpSalaryDetailsTbl  sal    = null;
		EmployeeContactDetailsTbl cont = null;
		try {
		
		sal = (EmpSalaryDetailsTbl)util.getObject("EmpSalaryDetailsTbl", "employeeProfDetailsTbl",empId, 0, 0);
		cont = (EmployeeContactDetailsTbl)util.getObject("EmployeeContactDetailsTbl", "employeeProfDetailsTbl",empId, 0, 0);
		if(sal != null && cont!= null) {
			empName = sal.getEmployeeProfDetailsTbl().getFirstName()+" "+sal.getEmployeeProfDetailsTbl().getLastName();
			designation= sal.getEmployeeProfDetailsTbl().getMasterDesignationTbl().getDesignDesc();
			department =sal.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc();
			hsno = cont.getHouseNo();
		    city = cont.getCity();
		    state = cont.getMasterStateTbl().getStateDesc();
		    doj =  cont.getEmployeeProfDetailsTbl().getDateOfJoining();
		}else {
			if(sal == null)
				request.setAttribute("status", "Employee salary details does not exist. Please fill salary details.");
			else if(cont == null)
				request.setAttribute("status", "Employee contact details does not exist. Please fill contact details.");
			return "failure";
		}
		Document document = new Document(PageSize.A4,50, 50, 10, 20); // left ,right , top , bottom 
		
		
		String filePath = request.getRealPath("/") + "/Prints/Letters/offerLetter"+empId+".pdf";
		File file = new File(filePath);

		// Create directories if they do not exist
		if (!file.getParentFile().exists()) {
		    file.getParentFile().mkdirs(); // Creates the required directories
		}

		// Now you can proceed to generate the PDF
		PdfWriter.getInstance(document, new FileOutputStream(filePath));
		
		document.open();
		Paragraph date1 = new Paragraph("Date : "+dt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)); 
		Paragraph sub = new Paragraph("OFFER LETTER",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		date1.setAlignment(Element.ALIGN_RIGHT);
		sub.setAlignment(Element.ALIGN_CENTER);
		document.add(sub);
		document.add(date1);
		
		Paragraph ename = new Paragraph("To",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(ename);
		if(empName !=  null && !empName.equals("")) {
			Paragraph eid = new Paragraph(empName+",",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(eid);
		}
		if(hsno !=  null && !hsno.equals("")) {
		    Paragraph design = new Paragraph(hsno+",",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		    document.add(design);
		}
		if(city !=  null && !city.equals("")) {
			Paragraph dept = new Paragraph(city+",",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(dept);
		}
		if(state !=  null && !state.equals("")) {
			Paragraph state1 = new Paragraph(state+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(state1);
		}
		document.add(new Paragraph("\n"));
		Paragraph eName = new Paragraph("Dear "+empName+" ,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(eName);
		document.add(new Paragraph("\n"));
		Paragraph par = new Paragraph("With reference to your application and subsequent interview had with us, we are pleased to offer you the position of "+designation+" in the department of "+ department +" in our organization at a salary (CTC) of Rs."+sal.getGrandTotal()+"/- per month. ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par);
		document.add(new Paragraph("\n"));
		Paragraph par1 = new Paragraph("This offer is for an initial probation period of 06 months. During this period your performance, attitude and suitability will be continuously reviewed and monitored.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par1);
		document.add(new Paragraph("\n"));
		Paragraph par2 = new Paragraph("Upon your satisfactorily completing the probation period, you shall be confirmed in the regular service of the company. Unless confirmed in writing, you shall be deemed as probationer.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par2);
		document.add(new Paragraph("\n"));
		Paragraph par21 = new Paragraph("This offer of employment is subject to receipt of satisfactory references.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par21);
		document.add(new Paragraph("\n"));
		
		Paragraph par22 = new Paragraph("You are requested to join on or before  "+dte.format(doj),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par22);
		document.add(new Paragraph("\n"));
		
		Paragraph par6 = new Paragraph("Please submit the following on the date of your joining.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par6);
		
		
		Font zapfdingbats = new Font(Font.ZAPFDINGBATS,8);
	
	Chunk bullet = new Chunk("\u2022", zapfdingbats);   //  for bullet symbol we use unicode value \u2022  
		
		
		Paragraph par7 = new Paragraph(bullet +" "+"  An updated Curriculum Vitae.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par7);
		Paragraph par8 = new Paragraph(bullet +" "+"  Copies of Educational Certificates.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par8);		
		Paragraph par9 = new Paragraph(bullet +" "+"  Experience certificate from the previous employers.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par9);
		Paragraph par10 = new Paragraph(bullet +" "+"  10 Passport Size photographs (colour).",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par10);
		Paragraph par11 = new Paragraph(bullet +" "+"  Pan Card.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par11);
		Paragraph par12 = new Paragraph(bullet +" "+"  Address proof.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par12);
		Paragraph par13 = new Paragraph(bullet +" "+"  Aadhaar Card.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par13);
		Paragraph par14 = new Paragraph(bullet +" "+"  Personal Bank Account Details (also IFSC CODE).",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par14);
		Paragraph par15 = new Paragraph(bullet +" "+"  Last drawn payslip.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par15);
		document.add(new Paragraph("\n"));
		
		Paragraph par16 = new Paragraph("Wish you all the best and welcome to Crane Global Solutions Limited, Road No 2, Banjarahills, Hyderabad, 500 034.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par16);
		document.add(new Paragraph("\n"));
		
		Paragraph par17 = new Paragraph("Thanking you,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par17);
		
		Paragraph par3 = new Paragraph("Yours truly,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par3);
		Paragraph par4 = new Paragraph("for "+util.getHospitals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par4);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		Paragraph dirName = new Paragraph("D.Rajaram Narendra ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(dirName);
		Paragraph par5 = new Paragraph("AMG-HR",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par5);
		document.add(new Paragraph("\n"));
		
		Paragraph par51 = new Paragraph("I agree to the terms and conditions as outlined in the above Letter of Offer. ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par51);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		Paragraph par52 = new Paragraph("Signature",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par52);
		
		document.close();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("empId", empId);
		return "success";
	}
	
	public String getSalarySlip(String empId,HttpServletRequest request) { 
		
		Date date = new Date(System.currentTimeMillis());
		SimpleDateFormat dte = new SimpleDateFormat("dd/MM/yyyy");
		String dt = dte.format(date);
		String empName          = "";
		String designation      = "";
		String department       = "";
		Date doj = null;
		String grandTotal = "";
		String basicSal = "";
		EmpSalaryDetailsTbl sal = null ;
		
		try {
			
		sal = (EmpSalaryDetailsTbl)util.getObject("EmpSalaryDetailsTbl", "employeeProfDetailsTbl.employeeId",empId, 0, 0);
		
		if(sal != null) {
			if(sal.getEmployeeProfDetailsTbl()!=null){
				if(sal.getEmployeeProfDetailsTbl().getFirstName()!=null){
					empName = sal.getEmployeeProfDetailsTbl().getFirstName();
				}
				if(sal.getEmployeeProfDetailsTbl().getMiddleName()!=null){
					empName = empName+" "+sal.getEmployeeProfDetailsTbl().getMiddleName();
				}
				if(sal.getEmployeeProfDetailsTbl().getLastName()!=null){
					empName = empName+" "+sal.getEmployeeProfDetailsTbl().getLastName();
				}
				
			}
			designation= sal.getEmployeeProfDetailsTbl().getMasterDesignationTbl().getDesignDesc();
			department =sal.getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc();
			doj = sal.getEmployeeProfDetailsTbl().getDateOfJoining();	
			 grandTotal = sal.getGrandTotal().toString();
			 if(sal.getBasicSalary()!=null) {
			 basicSal = sal.getBasicSalary().toString();
			 } else {
				 request.setAttribute("status", "Basic Salary does not exist. Please fill.");
					return "failure";
				}
		}else {
			if(sal == null)
				request.setAttribute("status", "Employee salary details does not exist. Please fill salary details.");
			return "failure";
		}
			
		Document document = new Document(PageSize.A4,50, 50, 30, 30); 
		
		String filePath = request.getRealPath("/") + "/Prints/Letters/salarySlip"+empId+".pdf";
		File file = new File(filePath);

		// Create directories if they do not exist
		if (!file.getParentFile().exists()) {
		    file.getParentFile().mkdirs(); // Creates the required directories
		}

		// Now you can proceed to generate the PDF
		PdfWriter.getInstance(document, new FileOutputStream(filePath));
		
		document.open();
		Paragraph date1 = new Paragraph("Date : "+dt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)); 
		
		
		 Chunk underline = new Chunk("TO WHOM SO EVER IT MAY CONCERN");
		 underline.setUnderline(0.1f, -2f); //0.1 thick, -2 y-location
		
		 Chunk underline1 = new Chunk("Salary Certificate");
		 System.out.println("underline1---#############--->:");
	     //underline1.setUnderline(0.1f, -2f); //0.1 thick, -2 y-location
	 
	     Phrase phrase = new Phrase();
	     Phrase phrase1 = new Phrase();
	     phrase.add(underline);
	     phrase1.add(underline1);

	     Paragraph para = new Paragraph();
	     Paragraph para1 = new Paragraph();
	     para.add(phrase);
	     para1.add(phrase);	     
	     para.setAlignment(Element.ALIGN_CENTER);
	     para1.setAlignment(Element.ALIGN_CENTER);
	     
		 date1.setAlignment(Element.ALIGN_RIGHT);
		 document.add(date1);
		 document.add(new Paragraph("\n"));
		 document.add(para);
		/* document.add(new Paragraph("\n"));
		 document.add(para1);*/
		 document.add(new Paragraph("\n"));
		Paragraph par = new Paragraph("This is to certify that Mr/MS   "+ empName+" is currently working with our organization in the position of "+designation +" in the department of "+department +". He/she is employed with us since "+dte.format(doj),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par);
		document.add(new Paragraph("\n"));
		Paragraph par1 = new Paragraph("He/she withdraws a monthly salary as below :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par1);
		document.add(new Paragraph("\n"));
		Paragraph par2 = new Paragraph("Basic Salary: RS "+basicSal,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par2);		
		document.add(new Paragraph("\n"));
		Paragraph sub = new Paragraph("Other Allowances (HRA + Convince +Spl. Allowance +Other Allowance ): RS "+basicSal,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		sub.setAlignment(Element.ALIGN_CENTER);
		document.add(sub);
		document.add(new Paragraph("\n"));
		Paragraph gross = new Paragraph("Monthly Gross Salary RS "+grandTotal,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(gross);
		document.add(new Paragraph("\n"));
		Paragraph reqLetter = new Paragraph("This letter is issued on behalf of the employee’s personal  request ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(reqLetter);
		document.add(new Paragraph("\n"));
		Paragraph thanking = new Paragraph("Thanking You,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(thanking);
		Paragraph regards = new Paragraph("Regards,",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(regards);
		Paragraph par4 = new Paragraph("For "+util.getHospitals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par4);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		
		Paragraph par5 = new Paragraph("Manager-HR",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		document.add(par5);
		
		document.close();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("empId", empId);
		return "success";
	}
	
	public EntityWithPageCount searchSickLeaveCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateItemTbl> screeningList = 	null;
		List<SickLeaveCertificateItemTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from SickLeaveCertificateItemTbl e where e.generatedBy!='null' and e.masterLocationTbl.locationId='"+locId+"' and e.status='Approved'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){

				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.sickLeaveCertificateTbl.slcId) like '%"+searchString+"%') or (UPPER(e.sickLeaveCertificateTbl.patName) like '%"+searchString+"%') or (UPPER(e.sickLeaveCertificateTbl.employeeId) like '%"+searchString+"%') or (UPPER(e.disease) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.slcId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.episodeId "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.patName "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.disease "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.sickLeaveFrom "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.sickLeaveTo "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.resumeFrom "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateItemTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchfitnessCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateTbl> screeningList = 	null;
		List<SickLeaveCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from FitnessCertificateTbl e where e.generatedBy!='null'  and e.masterLocationTbl.locationId='"+locId+"' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");

				queryBuf.append(" (UPPER(e.fitnessId) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%') or (UPPER(e.fatherName) like '%"+searchString+"%') or (UPPER(e.medOfficer) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%')  or (UPPER(e.generatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.fitnessId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.fatherName "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.purposeOf "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.medOfficer "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.regNo "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.status "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.age "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchfitnessCertificateApproved(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateTbl> screeningList = 	null;
		List<SickLeaveCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from FitnessCertificateTbl e where e.generatedBy!='null' and e.approveFlag='1' and e.masterLocationTbl.locationId='"+locId+"' and e.cancelFlag='0' and e.status='Approved'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){

				queryBuf.append(" and ");

				queryBuf.append(" (UPPER(e.fitnessId) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%') or (UPPER(e.fatherName) like '%"+searchString+"%') or (UPPER(e.medOfficer) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%')  or (UPPER(e.generatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.fitnessId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.fatherName "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.patName "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.medOfficer "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.purposeOf "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.status "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.regNo "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchSickLeaveCertificateApproval(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateTbl> screeningList = 	null;
		List<SickLeaveCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			boolean firstClause 		= 	true;
	
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from SickLeaveCertificateItemTbl e where e.generatedBy!='null' and e.masterLocationTbl.locationId='"+locId+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){

				queryBuf.append(" and ");

				queryBuf.append(" (UPPER(e.sickLeaveCertificateTbl.slcId) like '%"+searchString+"%') or (UPPER(e.sickLeaveCertificateTbl.employeeId) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.sickLeaveCertificateTbl.patName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.slcId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.episodeId "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.patName "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.disease "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.sickLeaveFrom "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.sickLeaveTo "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.resumeFrom "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchFitnessCertificateSFS(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,int locationId,int empTypeId,int isAdmin) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		int size									=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.slcId,e.employeeId,e.patName,e.episodeId,e.sickLeaveFrom,e.sickLeaveTo,e.restFor,e.disease	from SickLeaveCertificateTbl e where e.fitnessFlag='0' and e.status='Approved' ");
			if(locationId!=0 ){
				queryBuf.append(" and e.masterLocationTbl.locationId = '"+locationId+"' ");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.slcId) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeType "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.slcId) from SickLeaveCertificateTbl e where e.fitnessFlag='0' and e.status='Approved'  ");
			if(locationId!=0 ){
				queryBuf1.append(" and e.masterLocationTbl.locationId = '"+locationId+"' ");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.slcId) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') )");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, size);
	}
		public EntityWithPageCount sickLeaveCertificateApprovalCancel(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateTbl> screeningList = 	null;
		List<SickLeaveCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from SickLeaveCertificateItemTbl e where e.generatedBy!='null' and e.masterLocationTbl.locationId='"+locId+"' and e.status='Approved'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");

				queryBuf.append(" (UPPER(e.sickLeaveCertificateTbl.slcId) like '%"+searchString+"%' or UPPER(e.sickLeaveCertificateTbl.employeeId) like '%"+searchString+"%' or UPPER(e.status) like '%"+searchString+"%' or UPPER(e.sickLeaveCertificateTbl.patName) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			 case 1:
			    	
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.slcId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.episodeId "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.sickLeaveCertificateTbl.patName "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.disease "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.sickLeaveFrom "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.sickLeaveTo "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.resumeFrom "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchfitnessCertificateCancel(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateTbl> screeningList = 	null;
		List<SickLeaveCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from FitnessCertificateTbl e where e.generatedBy!='null' and e.masterLocationTbl.locationId='"+locId+"' and e.status in ('Pending','Approved') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){

				queryBuf.append(" and ");

				queryBuf.append(" e.status!='Cancelled' and ((UPPER(e.fitnessId) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%') or (UPPER(e.fatherName) like '%"+searchString+"%') or (UPPER(e.medOfficer) like '%"+searchString+"%')   or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.fitnessId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.fatherName "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.purposeOf "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.medOfficer "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.regNo "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.status "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.age "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchbabyBirthCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<SickLeaveCertificateTbl> screeningList = 	null;
		List<SickLeaveCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from BabyBirthCertificateTbl e where  e.masterLocationTbl.locationId='"+locId+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append( " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");

				queryBuf.append(" (UPPER(e.birthCertficateId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.fName) like '%"+searchString+"%') or (UPPER(e.mName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.birthCertficateId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.fName "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.mName "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.deliveryDate "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.deliveryTime "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.deliveryType "+sortDirection+"");
				    break;
			   
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SickLeaveCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchCertificateSFS(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,int locationId,int empTypeId,int isAdmin) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		int size									=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.episodeId,e.episodeType,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.patientDetailsTbl.categoryPat,e.remarks from EpisodeDetailsTbl e where e.episodeType not in ('retail') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeType "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where e.episodeType not in ('retail') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, size);
	}

	//sohaib
	public EntityWithPageCount searchcisfRefLetterEmpTbl(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<cisfRefLetterEmpTbl> screeningList = 	null;
		List<cisfRefLetterEmpTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			boolean firstClause 		= 	true;
	
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from cisfRefLetterEmpTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				firstClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(to_char(e.empReferId)) like '%"+searchString+"%' or UPPER(to_char(e.employeeId)) like '%"+searchString+"%' or UPPER(e.patName) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%' or UPPER(to_char(e.generatedDate)) like '%"+searchString+"%' or UPPER(to_char(e.generatedTime)) like '%"+searchString+"%' or UPPER(to_char(e.locationId)) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.empReferId "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.empReferId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by UPPER(e.employeeId) "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.episodeId "+sortDirection+"");
				    break;
			    case 4:
			    	 queryBuf.append(" order by UPPER(e.patName) "+sortDirection+"");
				    //queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
			    	queryBuf.append(" order by UPPER(e.generatedBy) "+sortDirection+"");
				    //queryBuf.append(" order by e.patName "+sortDirection+"");
				    break;
			    case 6:
			    	queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    //queryBuf.append(" order by e.disease "+sortDirection+"");
				    break;
			    case 7:
			    	queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    //queryBuf.append(" order by e.disease "+sortDirection+"");
				    break;

			    case 9:
				    queryBuf.append(" order by e.locationId "+sortDirection+"");
				    break;

				
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<cisfRefLetterEmpTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}

public EntityWithPageCount searchDeathCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<DeathCertificateTbl> screeningList = 	null;
		List<DeathCertificateTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DeathCertificateTbl e where e.episodeId!='null' and e.masterLocationTbl.locationId='"+locId+"' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(to_char(e.dcId)) like '%"+searchString+"%') or (UPPER(to_char(e.employeeId)) like '%"+searchString+"%') or (UPPER(to_char(e.date)) like '%"+searchString+"%') or (UPPER(e.location) like '%"+searchString+"%') or (UPPER(to_char(e.fromDate)) like '%"+searchString+"%') or (UPPER(e.ward) like '%"+searchString+"%') or (UPPER(to_char(e.sufferingFrom)) like '%"+searchString+"%') or (UPPER(to_char(e.expiredAt)) like '%"+searchString+"%') or (UPPER(to_char(e.expiredDate)) like '%"+searchString+"%') or (UPPER(to_char(e.generatedTime)) like '%"+searchString+"%') or (UPPER(to_char(e.episodeId)) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%')   or (UPPER(e.generatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append("order by e.generatedTime "+sortD+"");
				break;
			    case 1:
			    	
				    queryBuf.append(" order by e.dcId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.employeeId "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.episodeId "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.date "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.patName "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.location "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.fromDate "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.ward "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.sufferingFrom "+sortDirection+"");
				    break;
			    case 10:
			    	queryBuf.append(" order by e.expiredAt "+sortDirection+"");
			    	break;
			    case 11:
			    	queryBuf.append(" order by e.expiredDate "+sortDirection+"");
			    	break;
			    case 12:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 14:
				    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
				
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DeathCertificateTbl>) qry.list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
public EntityWithPageCount searchMedicalTrekkingCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
	
	SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
	List<MedicalFitnessTrekkingTbl> screeningList = 	null;
	List<MedicalFitnessTrekkingTbl> screeningListSize 	= 	null;
	Utility	util							=	new Utility();
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session = null;
	try{
		session = HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("from MedicalFitnessTrekkingTbl e where e.generatedBy!='null' and e.masterLocationTbl.locationId='"+locId+"' ");
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and ");
			queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(" and ");
			queryBuf.append(" (UPPER(e.patientId) like '%"+searchString+"%') or (UPPER(e.patientName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
		}
		
		switch(sortColumn) {
		case 0:
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			queryBuf.append("order by e.medicalFitnessId "+sortD+"");
			break;
		    case 1:
		    	
			    queryBuf.append(" order by e.medicalFitnessId "+sortDirection+"");
			    break;
		    case 2:
			    queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
			    break;
		    case 3:
			    queryBuf.append(" order by e.patientName "+sortDirection+"");
			    break;
		    case 4:
			    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
			    break;
		    case 5:
			    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			    break;
		  
			
		}
		String query			=	queryBuf.toString();
		
		screeningListSize=session.createQuery(query).list();
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList = (List<MedicalFitnessTrekkingTbl>) qry.list();
		session.getTransaction().commit();
	
	}catch(Exception e){
		session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
     }finally{
		if(session.isOpen()){
			session.close();
		}
     }
	return new EntityWithPageCount(screeningList, screeningListSize.size());
}
public EntityWithPageCount searchMlcIntimationCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
	
	SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
	List<MlcIntimationCertificateTbl> screeningList = 	null;
	List<MlcIntimationCertificateTbl> screeningListSize 	= 	null;
	Utility	util							=	new Utility();
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session = null;
	try{
		session = HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("from MlcIntimationCertificateTbl e where e.employeeId!='null' and e.masterLocationTbl.locationId='"+locId+"'");
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and ");
			queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(" and ");
			queryBuf.append(" (UPPER(to_char(e.mlcId)) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(to_char(e.employeeId)) like '%"+searchString+"%') or (UPPER(to_char(e.deathDate)) like '%"+searchString+"%') or (UPPER(to_char(e.age)) like '%"+searchString+"%') or (UPPER(to_char(e.deathTime)) like '%"+searchString+"%') or (UPPER(e.reason) like '%"+searchString+"%') or (UPPER(to_char(e.wardTo)) like '%"+searchString+"%') or (UPPER(to_char(e.sufferingWith)) like '%"+searchString+"%') or (UPPER(to_char(e.expiredAt)) like '%"+searchString+"%') or (UPPER(to_char(e.expiredDate)) like '%"+searchString+"%') or (UPPER(to_char(e.generatedDate)) like '%"+searchString+"%') or (UPPER(to_char(e.generatedTime)) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
		}
		
		switch(sortColumn) {
		case 0:
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			queryBuf.append("order by e.generatedTime "+sortD+"");
			break;
		    case 1:
		    	
			    queryBuf.append(" order by e.mlcId "+sortDirection+"");
			    break;
		    case 2:
			    queryBuf.append(" order by e.employeeId "+sortDirection+"");
			    break;
		    case 3:
			    queryBuf.append(" order by e.deathDate "+sortDirection+"");
			    break;
		    case 4:
			    queryBuf.append(" order by e.deathTime "+sortDirection+"");
			    break;
		    case 5:
			    queryBuf.append(" order by e.patName "+sortDirection+"");
			    break;
		    case 6:
			    queryBuf.append(" order by e.age "+sortDirection+"");
			    break;
		    case 7:
			    queryBuf.append(" order by e.reason "+sortDirection+"");
			    break;
		    case 8:
			    queryBuf.append(" order by e.wardTo "+sortDirection+"");
			    break;
		    case 9:
			    queryBuf.append(" order by e.sufferingWith "+sortDirection+"");
			    break;
		    case 10:
		    	queryBuf.append(" order by e.expiredAt "+sortDirection+"");
		    	break;
		    case 11:
		    	queryBuf.append(" order by e.expiredDate "+sortDirection+"");
		    	break;
		    case 12:
			    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
			    break;
		    case 13:
			    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			    break;
		    case 14:
			    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
			    break;
			
		}
		String query			=	queryBuf.toString();
		
		screeningListSize=session.createQuery(query).list();
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList = (List<MlcIntimationCertificateTbl>) qry.list();
		session.getTransaction().commit();
	
	}catch(Exception e){
		session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
     }finally{
		if(session.isOpen()){
			session.close();
		}
     }
	return new EntityWithPageCount(screeningList, screeningListSize.size());
}
public EntityWithPageCount searchstudentMedicalCertificate(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer locId) {
	
	SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
	List<MedicalCertificateTbl> screeningList = 	null;
	List<MedicalCertificateTbl> screeningListSize 	= 	null;
	Utility	util							=	new Utility();
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session = null;
	try{
		session = HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("from MedicalCertificateTbl e  where e.generatedBy!='null' and e.masterLocationTbl.locationId='"+locId+"'");
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and ");
			queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(" and ");
			queryBuf.append(" (UPPER(e.mcId) like '%"+searchString+"%') or (UPPER(e.stdName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
		}
		
		switch(sortColumn) {
		case 0:
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			queryBuf.append("order by e.generatedTime "+sortD+"");
			break;
		    case 1:
		    	
			    queryBuf.append(" order by e.mcId "+sortDirection+"");
			    break;
		    case 2:
			    queryBuf.append(" order by e.stdName "+sortDirection+"");
			    break;
		    case 3:
			    queryBuf.append(" order by e.rel "+sortDirection+"");
			    break;
		    case 4:
			    queryBuf.append(" order by e.relName "+sortDirection+"");
			    break;
		    case 5:
			    queryBuf.append(" order by e.dob "+sortDirection+"");
			    break;
		    case 6:
			    queryBuf.append(" order by e.idMark "+sortDirection+"");
			    break;
		    case 7:
			    queryBuf.append(" order by e.reMark1 "+sortDirection+"");
			    break;
		    case 8:
			    queryBuf.append(" order by e.reMark2 "+sortDirection+"");
			    break;
		    case 9:
			    queryBuf.append(" order by e.reMark3 "+sortDirection+"");
			    break;
		    case 10:
			    queryBuf.append(" order by e.reMark4 "+sortDirection+"");
			    break;
		    case 11:
			    queryBuf.append(" order by e.bloodGroup "+sortDirection+"");
			    break;
		    case 12:
			    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
			    break;
		    case 13:
			    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			    break;
		    case 14:
			    queryBuf.append(" order by e.generatedTime "+sortDirection+"");
			    break;
			
		}
		String query			=	queryBuf.toString();
		
		screeningListSize=session.createQuery(query).list();
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList = (List<MedicalCertificateTbl>) qry.list();
		session.getTransaction().commit();
	}catch(Exception e){
		session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
     }finally{
		if(session.isOpen()){
			session.close();
		}
     }
	return new EntityWithPageCount(screeningList, screeningListSize.size());
}
}