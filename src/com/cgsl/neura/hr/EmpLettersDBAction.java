package com.cgsl.neura.hr;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.DeathCertificateTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FitnessCertificateTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterParameterValuesTbl;
import com.cgsl.neura.bean.MedicalCertificateTbl;
import com.cgsl.neura.bean.MedicalFitnessTrekkingTbl;
import com.cgsl.neura.bean.MlcIntimationCertificateTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SickLeaveCertificateItemTbl;
import com.cgsl.neura.bean.SickLeaveCertificateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.cisfRefLetterEmpTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.GlobalConstants;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Chunk;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;


@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class EmpLettersDBAction extends DispatchAction {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(EmpLettersDBAction.class);
	
	EmpLettersDAO dao	= new EmpLettersDAO();
	
	public ActionForward getRequiredLetter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String employeeId = "";
		String empLetters = "";
		try{
		
		 if(request.getParameter("employeeId")!= null && !request.getParameter("employeeId").equals("")) {
		    employeeId = request.getParameter("employeeId");
	     }
		
		 if(request.getParameter("empLetters")!= null && !request.getParameter("empLetters").equals("")) {
			empLetters = request.getParameter("empLetters");
	     }
		 
		 
		 LetterCatergory currentcategories = LetterCatergory.valueOf(empLetters);
		 System.out.println("currentcategories---#############--->:"+currentcategories);
		 switch(currentcategories) {	
		 
		 case offerLetter:
			 
		    	dao.getOfferLetter(employeeId,request);
		    break;
		 
		 case appointment:
			 
			    dao.appointmentLetter (employeeId,request);
			    break;
		 case experienceLetter:
			 
				dao.getExperienceLetter(employeeId,request);
			break;
		 
		 case releaving :
			 
		    	dao.getReleavingLetter(employeeId,request);
		    break;
		    
		 case noDue :
			 
			    dao.getNoDueFormDetails(employeeId,request);
			break;
		 case salarySlip :
			 	dao.getSalarySlip(employeeId,request);
			break;
		 }
		 request.setAttribute("Letter",currentcategories);
		
		} catch(Exception e){
			e.printStackTrace();
		}
		
	return mapping.findForward("success");
}
	public  enum LetterCatergory {
		appointment,
		releaving,		
		offerLetter,
		experienceLetter,
		noDue, 
		salarySlip	
	}
	public ActionForward searchSickLeaveCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<SickLeaveCertificateItemTbl> list	 =	new ArrayList<SickLeaveCertificateItemTbl>();
		String fromDate1		=	request.getParameter("slcFromDate");
		String toDate1			=	request.getParameter("slcToDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locId=user.getMasterLocationTbl().getLocationId();
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSickLeaveCertificate(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(SickLeaveCertificateItemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getSlcId()));

				if(l.getSickLeaveCertificateTbl().getEmployeeId()!=null && !l.getSickLeaveCertificateTbl().getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveCertificateTbl().getPatName()!=null && !l.getSickLeaveCertificateTbl().getPatName().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDisease()!=null && !l.getDisease().equals("")){
					row.add(new JsonPrimitive(l.getDisease()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveFrom()!=null && !l.getSickLeaveFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSickLeaveFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveTo()!=null && !l.getSickLeaveTo().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSickLeaveTo())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getResumeFrom()!=null && !l.getResumeFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getResumeFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDoctorName()!=null && !l.getDoctorName().equals("")){
					row.add(new JsonPrimitive("Dr."+l.getDoctorName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				if(l.getSlcItemId()!=null){
					row.add(new JsonPrimitive(l.getSlcItemId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward displayForsickLeaveCertificate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		SickLeaveCertificateTbl bean		=   new SickLeaveCertificateTbl();
		String slcId			=	request.getParameter("slcId");
		ArrayList arrayList 	=	util.tableDetails("SickLeaveCertificateTbl", "slcId",slcId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(SickLeaveCertificateTbl)it.next();
		}
		request.setAttribute("SickLeaveCertificateTblBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward searchSickLeaveCertificateApproval(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<SickLeaveCertificateItemTbl> list	 =	new ArrayList<SickLeaveCertificateItemTbl>();
		String fromDate1		=	request.getParameter("fromDateSickLeave");
		String toDate1			=	request.getParameter("toDateSickLeave");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSickLeaveCertificateApproval(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(SickLeaveCertificateItemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getSlcId()));

				if(l.getSickLeaveCertificateTbl().getEmployeeId()!=null && !l.getSickLeaveCertificateTbl().getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveCertificateTbl().getPatName()!=null && !l.getSickLeaveCertificateTbl().getPatName().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDisease()!=null && !l.getDisease().equals("")){
					row.add(new JsonPrimitive(l.getDisease()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveCertificateTbl().getAge()!=null && !l.getSickLeaveCertificateTbl().getAge().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveFrom()!=null && !l.getSickLeaveFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSickLeaveFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveTo()!=null && !l.getSickLeaveTo().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSickLeaveTo())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getResumeFrom()!=null && !l.getResumeFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getResumeFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDoctorName()!=null && !l.getDoctorName().equals("")){
					row.add(new JsonPrimitive("Dr."+l.getDoctorName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}if(l.getStatus()!=null){
					row.add(new JsonPrimitive(l.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				if(l.getSlcItemId()!=null){
					row.add(new JsonPrimitive(l.getSlcItemId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	@SuppressWarnings("unused")
	public ActionForward saveSickLeaveCertificateForPdf(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response,String patId,String genBy,SickLeaveCertificateTbl bean,String email)throws IOException, ServletException {
		HttpSession sessionL						=	request.getSession(false);
		UserProfilesTbl user					=	(UserProfilesTbl)sessionL.getAttribute("LoginDetails");
		String patientId  =  patId;
		String emailPrint=email;
		String resValue="";
		SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
		try{
		PatientDetailsTbl pdtbl= new PatientDetailsTbl();	
		if(patientId!=null){
			pdtbl=(PatientDetailsTbl)util.getObjectWithTwoConditions("PatientDetailsTbl", "patientId", patientId, "", "");
		}
		String fName="";
		String genderSingleL="";
		String genderDesc="";
		byte[] authori=null;
		if(pdtbl.getMasterTitleTbl()!=null && pdtbl.getMasterTitleTbl().getTitleDesc()!=null){
		}
		if(pdtbl.getFirstName()!=null){
			fName	=	pdtbl.getFirstName();
			fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
		}if( pdtbl.getLastName()!=null){
		}
		SimpleDateFormat sdfGlobal	 	=	new SimpleDateFormat(util.getDateFormat());
		String agefull ="";
		if(pdtbl.getDob()!=null){
			agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(pdtbl.getDob()));
			if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
				String[] splited = agefull.split(" ");//Split the string by spaces
				if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
					agefull = splited[0]+splited[1]; 
				}
			}else{
			}
		}
		if(pdtbl.getMasterGenderTbl()!=null){
			genderDesc	=	pdtbl.getMasterGenderTbl().getGenderDesc();
			if(genderDesc.equalsIgnoreCase("Male")){
				genderSingleL	=	"Male";
			}else{
				genderSingleL	=	"Female";
			}
		}
		
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy");
		//pdf code
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 request.getRealPath("/");
		if(emailPrint!=null && !emailPrint.equals("") && emailPrint.equals("email")){
			str 					=	 str+"/Prints/"+"SickLeaveCertificate_"+patientId+"_"+sdf.format(resultdate)+".pdf";
		}else{
			String envPath=System.getenv(GlobalConstants.HMIS_REPORTS_LOC);
			Path path = Paths.get(envPath+"/");
			Path path1 = Paths.get(envPath+"/"+patientId);
			Path path3 = Paths.get(envPath+"/"+patientId+"/Clinical Reports");
			
			if (!Files.exists(path)) {
	            Files.createDirectory(path);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 1");
	        } 
			if(!Files.exists(path1)) {
	        	Files.createDirectory(path1);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 2");
	        }
			
			if(!Files.exists(path3)){
	        	Files.createDirectory(path3);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 4");
	        }
				str 					=	 path3+"/SickLeaveCertificate_"+patientId+"_"+sdf.format(resultdate)+".pdf";
			}
		
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();
	
		document.add(new Paragraph("\n"));
		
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
		
    	Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
		pa.setAlignment(Element.ALIGN_CENTER);
		
		Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa1.setAlignment(Element.ALIGN_CENTER);
		
		Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa11.setAlignment(Element.ALIGN_CENTER);
		
		Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa12.setAlignment(Element.ALIGN_CENTER);
		PdfPCell n1M11 	= 	new PdfPCell();
		n1M11.setBorder(PdfPCell.NO_BORDER);
		n1M11.addElement(pa);
		n1M11.addElement(pa1);	
		n1M11.addElement(pa11);	
		n1M11.addElement(pa12);
		//tableH.addCell(n1M11);
		PdfPCell n11HHImg12 = new PdfPCell();
		n11HHImg12.setBorder(PdfPCell.NO_BORDER);
		tableH.addCell(n11HHImg12);
	    document.add(tableH);
        
        Paragraph pForms			=	new Paragraph();
		pForms			=	new Paragraph("SICKNESS CERTIFICATE",FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pForms.setAlignment(Paragraph.ALIGN_CENTER);
		 Chunk sigUnderline = new Chunk("pForms");
	        sigUnderline.setUnderline(0.2f, -2f);
		document.add(pForms);
		document.add(new Paragraph("\n"));
		 document.add(new Paragraph("\n"));
        document.add(new Paragraph("\n"));
        
        float[] widths={0.15f,0.33f,0.20f,0.32f};
        PdfPTable table = new PdfPTable(widths);
		table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table.setWidthPercentage(100);
		PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  a3 = new PdfPCell(new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  a4 = new PdfPCell(new Paragraph("Date : "+sdf1.format(bean.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		a1.disableBorderSide(Rectangle.BOX);
		a2.disableBorderSide(Rectangle.BOX);
		a3.disableBorderSide(Rectangle.BOX);
		a4.disableBorderSide(Rectangle.BOX);
		a1.setHorizontalAlignment(Element.ALIGN_LEFT);
		a2.setHorizontalAlignment(Element.ALIGN_LEFT);
		a3.setHorizontalAlignment(Element.ALIGN_RIGHT);
		a4.setHorizontalAlignment(Element.ALIGN_RIGHT);
		table.addCell(a1);
		table.addCell(a2);
		table.addCell(a3);
		table.addCell(a4);
		
		document.add(table);
		
        document.add(new Paragraph("\n"));
        
		float[] widths1={1f};
		float[] hwidths={1f};
	 	PdfPTable htable = new PdfPTable(hwidths);
        htable.getDefaultCell().setBorder(0);
        htable.getDefaultCell().setBorderWidth(0f);
        htable.setWidthPercentage(100);
	        
		Paragraph pForm11			=	new Paragraph();
		float[] widthgsEditor={1f};
		PdfPTable tableEditor = new PdfPTable(widthgsEditor);
		tableEditor.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		tableEditor.setWidthPercentage(100);
		PdfPCell n2 = null;
		if(resValue!=null)
			n2 =	new PdfPCell( new Paragraph("             This is certified that Mr./Mrs./Ms./Master  "+bean.getPatName()+"  Age/Sex "+agefull+"/"+genderSingleL+
					"  is / was suffering from "+bean.getDisease()+".He / she is/was unable to attend Duty from "+
					sdf1.format(bean.getSickLeaveFrom())+" to "+sdf1.format(bean.getSickLeaveTo())+".He / She is advised (complete) rest for  "+
					bean.getRestFor()+"-DAYS.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
		pForm11.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm11);
		n2.disableBorderSide(Rectangle.BOX);
		tableEditor.addCell(n2);
		
		PdfPCell p12Editor	=	new PdfPCell(tableEditor);
		p12Editor.setPaddingTop(5);
		p12Editor.setBorderWidth(0f);
		htable.addCell(p12Editor);
		document.add(htable);
		
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE			=	new Paragraph();
		if(bean!=null && bean.getRemarks()!=null)
			pForm111RE			=	new Paragraph("REMARKS:"+bean.getRemarks() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE);
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE11			=	new Paragraph();
		pForm111RE11			=	new Paragraph("YOUR'S SINCERELY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		pForm111RE11.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE11);
		
	/*	document.add(new Paragraph("\n"));
		Paragraph pForm111RE1			=	new Paragraph();
		if(bean!=null && bean.getDoctorName()!=null)
			pForm111RE1			=	new Paragraph("NAME DR:"+bean.getDoctorName() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE1.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE1);
		//document.add(new Paragraph("\n"));
		Paragraph pForm111RE2			=	new Paragraph();
		if(bean!=null && bean.getDesignation()!=null)
			pForm111RE2			=	new Paragraph("DESIGNATION:"+ ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE2.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE2);*/
		String docName="";String designation="";
		if(bean!=null && bean.getDoctorName()!=null)
		{
			docName = bean.getDoctorName();
		}
		if(bean!=null && bean.getDesignation()!=null)
		{
			//designation = bean.getDesignation().replaceAll("\\s"," ");
			designation = bean.getDesignation().trim();
	
		}
		    float[] widths2={0.5f};
	        PdfPTable table1 = new PdfPTable(widths2);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  a11 = new PdfPCell(new Paragraph("NAME DR : "+docName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			//PdfPCell  a21 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a11.disableBorderSide(Rectangle.BOX);
			//a21.disableBorderSide(Rectangle.BOX);
			a11.setHorizontalAlignment(Element.ALIGN_LEFT);
			//a21.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table1.addCell(a11);
			//table1.addCell(a21);
			
			PdfPCell  a31 = new PdfPCell(new Paragraph("DESIGNATION : "+designation ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			//PdfPCell  a41 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			
			a31.disableBorderSide(Rectangle.BOX);
			//a41.disableBorderSide(Rectangle.BOX);
		
			a31.setHorizontalAlignment(Element.ALIGN_LEFT);
			//a41.setHorizontalAlignment(Element.ALIGN_RIGHT);
			
			table1.addCell(a31);
			//table1.addCell(a41);
			
			document.add(table1);
		
		document.add(new Paragraph("\n"));
		
		PdfPTable table2 = new PdfPTable(widths1);
		table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table2.setWidthPercentage(100);
		if (authori != null
				&& authori.length > 0) {
			Image qrimg = Image
					.getInstance(authori);
			qrimg.scaleToFit(80, 70);
			qrimg.setAlignment(Image.ALIGN_RIGHT);
			PdfPCell n11HHImg1 = new PdfPCell();
			n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			n11HHImg1.setFixedHeight(85f);
			n11HHImg1.addElement(qrimg);
			n11HHImg1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.addCell(n11HHImg1);
		} else {
			table2.addCell("");
		}
		
		document.add(table2);
		
		Paragraph pForm111			=	new Paragraph();
		if(bean!=null && bean.getGeneratedBy()!=null)
			pForm111			=	new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111.setAlignment(Paragraph.ALIGN_RIGHT);
		//document.add(pForm111);
		
		
		document.close();
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("SUCCESS");
	}
	public ActionForward sickLeaveCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
		
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				MasterLocationTbl mlt =null;
				SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
				String id				=	null;
				boolean saveflag =false;
				int year 				= 	0;
				year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				SickLeaveCertificateTbl slct = null;
				SickLeaveCertificateItemTbl slcit=new SickLeaveCertificateItemTbl();
				String qry       				= 	"select u.slcId from SickLeaveCertificateTbl u where u.employeeId='"+request.getParameter("employeeId")+"' and fitnessFlag='0' and status!='Cancelled'  order by u.slcId desc order by p.inwardNo desc ";
				Session session2 					= 	HibernateUtil.getSessionFactory().openSession();
				ArrayList list2 					= 	(ArrayList) session2.createQuery(qry).list();
				String idVal 						=	"";
				if(list2!=null && list2.size()>0 && list2.get(0)!=null){
					idVal 	 						= 	list2.get(0).toString();
				}
			try {
				
				

					slct = new SickLeaveCertificateTbl();
					if(idVal!=null && idVal.equals("")){
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						slct.setEmployeeId(request.getParameter("employeeId"));
					}else{
						slct.setEmployeeId("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						slct.setMasterLocationTbl(mlt);
					}
				
					if(request.getParameter("epiIdActive")!=null && !request.getParameter("epiIdActive").equals("") ){
						slct.setEpisodeId(request.getParameter("epiIdActive"));
						}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						slct.setAge(request.getParameter("age"));
					}else{
						slct.setAge("");
					}
					if(request.getParameter("days")!=null && !request.getParameter("days").equals("")){
						slct.setRestFor(Integer.parseInt(request.getParameter("days")));
					}else{
						slct.setRestFor(0);
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						slct.setDate(converteddate);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						slct.setPatName(request.getParameter("patName"));
					}else{
						slct.setPatName("");
					}
					if(request.getParameter("doctorName")!=null && !request.getParameter("doctorName").equals("")){
						slct.setDoctorName(request.getParameter("doctorName"));
					}else{
						slct.setDoctorName("");
					}
					if(request.getParameter("designation")!=null && !request.getParameter("designation").equals("")){
						slct.setDesignation(request.getParameter("designation"));
					}else{
						slct.setDesignation("");
					}
					if(request.getParameter("disease")!=null && !request.getParameter("disease").equals("")){
						slct.setDisease(request.getParameter("disease"));
					}else{
						slct.setDisease("");
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						slct.setRemarks(request.getParameter("remarks"));
					}else{
						slct.setRemarks("");
					}
					if(request.getParameter("sickLeaveFrom")!=null && !request.getParameter("sickLeaveFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("sickLeaveFrom"));
						slct.setSickLeaveFrom(converteddate);
					}
					if(request.getParameter("sickLeaveTo")!=null && !request.getParameter("sickLeaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("sickLeaveTo"));
						slct.setSickLeaveTo(converteddate);
					}
					if(request.getParameter("resumeFrom")!=null && !request.getParameter("resumeFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("resumeFrom"));
						slct.setResumeFrom(converteddate);
					}
					String remarks = request.getParameter("reasonForCancellation");
					slct.setGeneratedBy(genBy);
					slct.setGeneratedDate(date);
					slct.setGeneratedTime(date);
					slct.setFitnessFlag((byte) 0);
					slct.setCancelFlag((byte) 0);
					slct.setCancelRemarks(remarks);		
					 Calendar fromDate = Calendar.getInstance();
						Calendar endDate = Calendar.getInstance();
						if(slct.getSickLeaveFrom()!=null && !slct.getSickLeaveFrom().equals("")){
							String start[] = (sdf.format(slct.getSickLeaveFrom()).toString()).split("/");
							fromDate.set(Integer.parseInt(start[2]),Integer.parseInt(start[1])-1,Integer.parseInt(start[0]));
						}
						if(slct.getSickLeaveTo()!=null && !slct.getSickLeaveTo().equals("")){
							String end[] = (sdf.format(slct.getSickLeaveTo()).toString()).split("/");
							endDate.set(Integer.parseInt(end[2]),Integer.parseInt(end[1])-1,Integer.parseInt(end[0]));
						}
						long totalDays = util.getDaysCount(fromDate.getTimeInMillis(),endDate.getTimeInMillis());
						int diffCount = (int)totalDays+1;
					
						PatientDetailsTbl	pdt=(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", slct.getEmployeeId(), 0, 0l);
						MasterParameterValuesTbl	epBean=(MasterParameterValuesTbl)util.getObjectWithTwoConditions("MasterParameterValuesTbl", "parameterDesc", "medical certificate RCF", "masterLocationTbl.locationId", locId.toString());		
						if(pdt!=null && pdt.getEmpPatientCategoryTbl()!=null && (pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1001 || pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1010) ){
							if(diffCount>=epBean.getParameterValue()){
							slct.setStatus("Approved");}else{
								slct.setStatus("Approved");
							}
							}else{
					slct.setStatus("Approved");}
					
					if(locId==1001 && locId.equals(1001)){
						id 					= 	util.getCurrentRunningNumberForCertificate(1001,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					}else{
						id 					= 	util.getCurrentRunningNumberForCertificate(1004,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					}
					slct.setSlcId(id);
					if(id!=null && !id.equals("")){							
						 saveflag =util.save(slct);
						 slcit.setSickLeaveCertificateTbl(slct);
						 slcit.setCancelFlag(slct.getCancelFlag());
						 slcit.setCancelRemarks(slct.getCancelRemarks());
						 slcit.setDate(slct.getDate());
						 slcit.setDesignation(slct.getDesignation());
						 slcit.setDisease(slct.getDisease());
						 slcit.setDoctorName(slct.getDoctorName());
						 slcit.setFitnessFlag(slct.getFitnessFlag());
						 slcit.setGeneratedBy(slct.getGeneratedBy());
						 slcit.setGeneratedDate(slct.getGeneratedDate());
						 slcit.setGeneratedTime(slct.getGeneratedTime());
						 mlt=new MasterLocationTbl();
							mlt.setLocationId(locId);
						 slcit.setMasterLocationTbl(mlt);
						 slcit.setRemarks(slct.getRemarks());
						 slcit.setRestFor(slct.getRestFor());
						 slcit.setResumeFrom(slct.getResumeFrom());
						 slcit.setSickLeaveCertificateTbl(slct);
						 slcit.setSickLeaveFrom(slct.getSickLeaveFrom());
						 slcit.setSickLeaveTo(slct.getSickLeaveTo());
						 slcit.setStatus(slct.getStatus());
						 slcit.setUpdatedBy(slct.getUpdatedBy());
						
						
						 util.save(slcit);
					}
					if(saveflag) {
						if(locId==1001 && locId.equals(1001)){
							util.updateCurrentRunningNumberForCertificate(1001,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						}else{
							util.updateCurrentRunningNumberForCertificate(1004,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						}
					
					if(saveflag) {
						request.setAttribute("status","Sick Leave Certificate Details Saved Successfully  : "+slct.getSlcId());
						request.setAttribute("slct", slct.getSlcId().toString());
						request.setAttribute("slcItemId", slcit.getSlcItemId().toString());
					}else{
						request.setAttribute("status","Failed To Create Sick Leave Certificate Details ");
					}
				}}else{
					slct=(SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", idVal, 0, 0l);
					
					
					 slcit.setSickLeaveCertificateTbl(slct);
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						slcit.setMasterLocationTbl(mlt);
					}
					
					
					if(request.getParameter("days")!=null && !request.getParameter("days").equals("")){
						slcit.setRestFor(Integer.parseInt(request.getParameter("days")));
					}else{
						slcit.setRestFor(0);
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						slcit.setDate(converteddate);
					}
					
					if(request.getParameter("doctorName")!=null && !request.getParameter("doctorName").equals("")){
						slcit.setDoctorName(request.getParameter("doctorName"));
					}else{
						slcit.setDoctorName("");
					}
					if(request.getParameter("designation")!=null && !request.getParameter("designation").equals("")){
						slcit.setDesignation(request.getParameter("designation"));
					}else{
						slcit.setDesignation("");
					}
					if(request.getParameter("disease")!=null && !request.getParameter("disease").equals("")){
						slcit.setDisease(request.getParameter("disease"));
					}else{
						slcit.setDisease("");
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						slcit.setRemarks(request.getParameter("remarks"));
					}else{
						slcit.setRemarks("");
					}
					if(request.getParameter("sickLeaveFrom1")!=null && !request.getParameter("sickLeaveFrom1").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("sickLeaveFrom1"));
						slcit.setSickLeaveFrom(converteddate);
					}
					if(request.getParameter("sickLeaveTo")!=null && !request.getParameter("sickLeaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("sickLeaveTo"));
						slcit.setSickLeaveTo(converteddate);
					}
					if(request.getParameter("resumeFrom")!=null && !request.getParameter("resumeFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("resumeFrom"));
						slcit.setResumeFrom(converteddate);
					}
					String remarks = request.getParameter("reasonForCancellation");
					slcit.setGeneratedBy(genBy);
					slcit.setGeneratedDate(date);
					slcit.setGeneratedTime(date);
					slcit.setFitnessFlag((byte) 0);
					slcit.setCancelFlag((byte) 0);
					slcit.setCancelRemarks(remarks);	
					if(request.getParameter("epiIdActive")!=null && !request.getParameter("epiIdActive").equals("") ){
					slct.setEpisodeId(request.getParameter("epiIdActive"));
					}
					slct.setSickLeaveTo(slcit.getSickLeaveTo());
					slct.setResumeFrom(slcit.getResumeFrom());
					
					
					
					 Calendar fromDate = Calendar.getInstance();
						Calendar endDate = Calendar.getInstance();
						if(slct.getSickLeaveFrom()!=null && !slct.getSickLeaveFrom().equals("")){
							String start[] = (slct.getSickLeaveFrom().toString()).split("-");
							fromDate.set(Integer.parseInt(start[0]),Integer.parseInt(start[1])-1,Integer.parseInt(start[2].substring(0, 2)));
						}
						if(slct.getSickLeaveTo()!=null && !slct.getSickLeaveTo().equals("")){
							String end[] = (sdf.format(slct.getSickLeaveTo()).toString()).split("/");
							endDate.set(Integer.parseInt(end[2]),Integer.parseInt(end[1])-1,Integer.parseInt(end[0]));
						}
						long totalDays = util.getDaysCount(fromDate.getTimeInMillis(),endDate.getTimeInMillis());
						int diffCount = (int)totalDays+1;
					
						PatientDetailsTbl	pdt=(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", slct.getEmployeeId(), 0, 0l);
						MasterParameterValuesTbl	epBean=(MasterParameterValuesTbl)util.getObjectWithTwoConditions("MasterParameterValuesTbl", "parameterDesc", "medical certificate RCF", "masterLocationTbl.locationId", locId.toString());		
							if(pdt!=null && pdt.getEmpPatientCategoryTbl()!=null && (pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1001 || pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1010)){
								if(diffCount>=epBean.getParameterValue()){
									slct.setStatus("Approved");
									slcit.setStatus("Approved");}else{
										slct.setStatus("Approved");
										slcit.setStatus("Approved");
									}
								
							}else{
					slct.setStatus("Approved");
					slcit.setStatus("Approved");}
							saveflag =util.save(slcit);
					util.update(slct);
					if(saveflag) {
						request.setAttribute("status","Sick Leave Certificate Details Saved Successfully  : "+slcit.getSickLeaveCertificateTbl().getSlcId());
						request.setAttribute("slct", slcit.getSickLeaveCertificateTbl().getSlcId().toString());
						request.setAttribute("slcItemId", slcit.getSlcItemId().toString());
						//saveSickLeaveCertificateForPdf(mapping, form, request, response, pdt.getPatientId(), genBy, slct, "");
					}else{
						request.setAttribute("status","Failed To Create Sick Leave Certificate Details ");
					}
				}
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
			if(slcit!=null && !slcit.equals("")){
				 slct.setEpisodeId(request.getParameter("epiIdActive"));
				 slcit.setSickLeaveCertificateTbl(slct);
				saveSickLeaveCertificateForPdfItem(mapping, form, request, response, slcit.getSickLeaveCertificateTbl().getEmployeeId(), genBy, slcit, "");
			}
	}
			return mapping.findForward("success");
	}
	
	public ActionForward saveSickLeaveCertificateForPdfItem(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response,String patId,String genBy,SickLeaveCertificateItemTbl bean,String email)throws IOException, ServletException {
		HttpSession sessionL						=	request.getSession(false);
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
		UserProfilesTbl user					=	(UserProfilesTbl)sessionL.getAttribute("LoginDetails");
		String patientId  =  patId;
		String emailPrint=email;
		String resValue="";
		
		try{
		PatientDetailsTbl pdtbl= new PatientDetailsTbl();	
		if(patientId!=null){
			pdtbl=(PatientDetailsTbl)util.getObjectWithTwoConditions("PatientDetailsTbl", "patientId", patientId, "", "");
		}
		String fName="";
		String pTitle="";
		String lName="";
		String patName="";
		String age="";
		String gender="";
		String genderSingleL="";
		String genderDesc="";
		byte[] authori=null;
		//authori=bean.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature();
		if(pdtbl.getMasterTitleTbl()!=null && pdtbl.getMasterTitleTbl().getTitleDesc()!=null){
			pTitle	=	pdtbl.getMasterTitleTbl().getTitleDesc();
		}
		if(pdtbl.getFirstName()!=null){
			fName	=	pdtbl.getFirstName();
			fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
		}if( pdtbl.getLastName()!=null){
			lName	=	 pdtbl.getLastName();
		}
		if(pTitle!=null && fName!=null && lName!=null){
		   patName	=	pTitle+" "+fName+" "+lName;	
		}else{
			patName	=	fName+" "+lName;	
		}
		SimpleDateFormat sdfGlobal	 	=	new SimpleDateFormat(util.getDateFormat());
		if(pdtbl.getDob()!=null){
			String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(pdtbl.getDob()));
			if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
				String[] splited = agefull.split("Y");//Split the string by spaces
				if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
					age	=	splited[0]+"Y";
				}
			}else{
				age	=	agefull;
			}
		}
		if(pdtbl.getMasterGenderTbl()!=null){
			genderDesc	=	pdtbl.getMasterGenderTbl().getGenderDesc();
			if(genderDesc.equalsIgnoreCase("Male")){
				genderSingleL	=	"M";
			}else{
				genderSingleL	=	"F";
			}
		}
		
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy");
		//pdf code
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 request.getRealPath("/");
		if(emailPrint!=null && !emailPrint.equals("") && emailPrint.equals("email")){
			str 					=	 str+"/Prints/"+"SickLeaveCertificate_"+patientId+"_"+sdf.format(resultdate)+".pdf";
		}else{
			String envPath=System.getenv("HMIS_REPORTS_LOC");
			String episodeId=bean.getSickLeaveCertificateTbl().getEpisodeId();
			boolean isEmpDependent	 = false;// true if not an direct employee
			String parentEmpId		 = null;
			//Added By Vignesh Korvi@Dependency Patient's data documents uploading in server reports.
			
			PatientDetailsTbl doc	 =	null;
			EpisodeDetailsTbl epdtbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			
			if(epdtbl.getPatientDetailsTbl().getDepEmpId()!=null && !epdtbl.getPatientDetailsTbl().getDepEmpId().equalsIgnoreCase("")){
				isEmpDependent = true;
				parentEmpId	   = epdtbl.getPatientDetailsTbl().getDepEmpId();
			}
			
			episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(epdtbl.getGeneratedDate());
			if(isEmpDependent){
				Path path = Paths.get(envPath+"/");
				Path path1 = Paths.get(envPath+"/"+parentEmpId);
				Path path1a = Paths.get(envPath+"/"+parentEmpId+"/"+patientId);
				Path path2 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId);
				Path path3 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId+"/Certificates");
				if (!Files.exists(path)) {
					Files.createDirectory(path);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 0");
				} 
				if(!Files.exists(path1)) {
					Files.createDirectory(path1);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1");
				}
				if(!Files.exists(path1a)) {
					Files.createDirectory(path1a);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1a");
				}
				if(!Files.exists(path2)){
		        	Files.createDirectory(path2);
		        }else{
		        	//System.out.println("REPORTS DIRECTORY ELSE 2");
		        }
				if(!Files.exists(path3)){
					Files.createDirectory(path3);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 3");
				}
				str 					=	 path3+"/SickLeaveCertificate_"+patientId+"_"+sdf.format(bean.getGeneratedDate())+".pdf";
			}else{

				Path path = Paths.get(envPath+"/");
				Path path1 = Paths.get(envPath+"/"+patientId);
				Path path1a = Paths.get(envPath+"/"+patientId+"/"+patientId);
				Path path2 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId);
				Path path3 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId+"/Certificates");
				if (!Files.exists(path)) {
					Files.createDirectory(path);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 0");
				} 
				if(!Files.exists(path1)) {
					Files.createDirectory(path1);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1");
				}
				if(!Files.exists(path1a)) {
					Files.createDirectory(path1a);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1a");
				}
				if(!Files.exists(path2)){
		        	Files.createDirectory(path2);
		        }else{
		        	//System.out.println("REPORTS DIRECTORY ELSE 2");
		        }
				if(!Files.exists(path3)){
					
					Files.createDirectory(path3);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 3");
				}
				str 					=	 path3+"/SickLeaveCertificate_"+patientId+"_"+sdf.format(bean.getGeneratedDate())+".pdf";
			
			}
				
			}
		
		//str 					=	 str+"/Prints/DischargeNote"+episodeId+".pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();
	
		document.add(new Paragraph("\n"));
		
		float[] headWidths={1f};
		PdfPTable taHead = new PdfPTable(headWidths);
		taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		taHead.setWidthPercentage(100);
		PdfPCell cellHeader = new PdfPCell();
		PdfPTable taHeader = new PdfPTable(1); 
		
		Image qrimgHead;
		//Rahiman code start here
		if(user.getMasterLocationTbl().getLocationId() == 1001){
			qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/pdf/MRPL-Header-new.jpg");
			}else{
				qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/pdf/OHC-Header.jpg");
			}
		//Rahiman code end here
		qrimgHead.scaleToFit(450,450);
		qrimgHead.setAlignment(Image.MIDDLE);
		PdfPCell n11HeadImg = new PdfPCell();
		n11HeadImg.setBorder(PdfPCell.NO_BORDER);
		n11HeadImg.setFixedHeight(70f);
		n11HeadImg.addElement(qrimgHead);
		taHeader.addCell(n11HeadImg);
		n11HeadImg.setPadding(0);
		n11HeadImg.setPaddingLeft(0);
		n11HeadImg.setPaddingTop(5);
    	cellHeader.addElement(taHeader);
    	cellHeader.setPadding(0);
    	cellHeader.setPaddingLeft(0);
    	cellHeader.setBorder(PdfPCell.NO_BORDER);
    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
    	taHead.addCell(cellHeader);
		document.add(taHead);
        
        Paragraph pForms			=	new Paragraph();
        document.add(new Paragraph("\n"));
        document.add(new Paragraph("\n"));
		pForms			=	new Paragraph("SICK LEAVE CERTIFICATE",FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pForms.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(pForms);
		
        document.add(new Paragraph("\n"));
        
		float[] widths1={1f};
			float[] hwidths={1f};
		 	PdfPTable htable = new PdfPTable(hwidths);
	        htable.getDefaultCell().setBorder(0);
	        htable.getDefaultCell().setBorderWidth(0f);
	        htable.setWidthPercentage(100);
	        
		Paragraph pForm11			=	new Paragraph();
		float[] widthgsEditor={1f};
		PdfPTable tableEditor = new PdfPTable(widthgsEditor);
		tableEditor.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		tableEditor.setWidthPercentage(100);
		PdfPCell n2 = null;
		if(resValue!=null)
			n2 =	new PdfPCell( new Paragraph("THIS IS CERTIFIED THAT MR./MRS./MS./MASTER "+bean.getSickLeaveCertificateTbl().getPatName()+" AGE/SEX "+genderSingleL+
					"IS / WAS SUFFERING FROM  "+bean.getDisease()+".HE/SHE IS /WAS UNABLE TO ATTEND DUTY FROM "+
					sdf2.format(bean.getSickLeaveFrom())+" TO "+sdf2.format(bean.getSickLeaveTo())+".HE/SHE IS ADVISED (COMPLETE) REST FOR "+
					bean.getRestFor()+"-DAYS.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
		pForm11.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm11);
		n2.disableBorderSide(Rectangle.BOX);
		tableEditor.addCell(n2);
		
		PdfPCell p12Editor	=	new PdfPCell(tableEditor);
		p12Editor.setPaddingTop(5);
		p12Editor.setBorderWidth(0f);
		htable.addCell(p12Editor);
		document.add(htable);
		
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE			=	new Paragraph();
		if(bean!=null && bean.getRemarks()!=null)
			pForm111RE			=	new Paragraph("REMARKS:"+bean.getRemarks() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE);
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE1			=	new Paragraph();
		if(bean!=null && bean.getDoctorName()!=null)
			pForm111RE1			=	new Paragraph("NAME DR:"+bean.getDoctorName() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE1.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE1);
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE2			=	new Paragraph();
		if(bean!=null && bean.getDesignation()!=null)
			pForm111RE2			=	new Paragraph("DESIGNATION:"+bean.getDesignation() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE2.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE2);
		document.add(new Paragraph("\n"));
		
		PdfPTable table1 = new PdfPTable(widths1);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		if (authori != null
				&& authori.length > 0) {
			Image qrimg = Image
					.getInstance(authori);
			qrimg.scaleToFit(80, 70);
			qrimg.setAlignment(Image.ALIGN_RIGHT);
			PdfPCell n11HHImg = new PdfPCell();
			n11HHImg.setBorder(PdfPCell.NO_BORDER);
			n11HHImg.setFixedHeight(70f);
			n11HHImg.addElement(qrimg);
			n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table1.addCell(n11HHImg);
		} else {
			table1.addCell("");
		}
		
		document.add(table1);
		
		Paragraph pForm111			=	new Paragraph();
		if(bean!=null && bean.getGeneratedBy()!=null)
			pForm111			=	new Paragraph("RCF HOSPITALS",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111.setAlignment(Paragraph.ALIGN_RIGHT);
		document.add(pForm111);
		
		
		document.close();
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("SUCCESS");
	}
	@SuppressWarnings("unused")
	public ActionForward sickLeaveCertificateForItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
		
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Session session2  					=  HibernateUtil.getSessionFactory().openSession();
				String slcItemId2   = "";
				boolean upFlagItem = false;
				boolean upFlag = false;
				boolean statusFlag   =true;
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
			try {
				SickLeaveCertificateTbl slct = null;
				SickLeaveCertificateItemTbl slcit =null;
				 List<SickLeaveCertificateItemTbl> list = session2.createQuery("from SickLeaveCertificateItemTbl a where a.sickLeaveCertificateTbl.slcId='"+request.getParameter("slcId")+"' ").list();
				if(request.getParameter("slcId")!=null && !request.getParameter("slcId").equals("") && !request.getParameter("slcId").equalsIgnoreCase("null")){
					slct=(SickLeaveCertificateTbl)util.getObjectWithTwoConditionsUniqueResult("SickLeaveCertificateTbl", "slcId", request.getParameter("slcId"), "", "");
				}
				if(request.getParameter("slcItemId")!=null && !request.getParameter("slcItemId").equals("") && !request.getParameter("slcItemId").equalsIgnoreCase("null")){
					slcit=(SickLeaveCertificateItemTbl)util.getObjectWithTwoConditionsUniqueResult("SickLeaveCertificateItemTbl", "slcItemId", request.getParameter("slcItemId"), "", "");
				}
				if(slct!=null && !slct.equals("")){
				
					
					if(request.getParameter("sickLeaveTo")!=null && !request.getParameter("sickLeaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("sickLeaveTo"));
						if(converteddate.after(slct.getSickLeaveTo())){
						slct.setSickLeaveTo(converteddate);
						}else{
							for (SickLeaveCertificateItemTbl obj : list) {
								
								if(list.size()==1){
									slct.setSickLeaveTo(converteddate);
								}
								break;}
							
						}
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						slct.setRemarks(request.getParameter("remarks"));
					}else{
						slct.setRemarks("");
					}
					
					slct.setFitnessFlag((byte) 0);
					slct.setGeneratedBy(genBy);
					slct.setGeneratedDate(date);
					slct.setGeneratedTime(date);
					 upFlag=util.update(slct);
				}
                 if(slcit!=null && !slcit.equals("")){
				
					
					if(request.getParameter("sickLeaveTo")!=null && !request.getParameter("sickLeaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("sickLeaveTo"));
						slcit.setSickLeaveTo(converteddate);
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						slcit.setRemarks(request.getParameter("remarks"));
					}else{
						slcit.setRemarks("");
					}
					if(request.getParameter("disease")!=null && !request.getParameter("disease").equals("")){
						slcit.setDisease(request.getParameter("disease"));
					}else{
						slcit.setRemarks("");
					}
					
					slcit.setStatus("Approved");
					slcit.setFitnessFlag((byte) 0);
					slcit.setGeneratedBy(genBy);
					slcit.setGeneratedDate(date);
					slcit.setGeneratedTime(date);
					 upFlagItem=util.update(slcit);

						
						for (SickLeaveCertificateItemTbl obj : list) {
							
							if(obj.getSlcItemId()>=1 && obj.getSlcItemId()!=null){
								slcItemId2= obj.getSlcItemId().toString();
								 slcit=(SickLeaveCertificateItemTbl)util.getObject("SickLeaveCertificateItemTbl", "slcItemId", slcItemId2, 0, 0l);
								if(slcit!=null){
									String status=slcit.getStatus();
									if(status!=null  && status.equalsIgnoreCase("pending")){
										statusFlag=false;
									}
									
								
								}
							}
						}
						if(statusFlag){
							slct.setStatus("Approved");
							upFlag=util.update(slct);
						}

				}
                 if(upFlag && upFlagItem) {
						request.setAttribute("status","Sick Leave Certificate Details Approved successfully ");
					}else{
						request.setAttribute("status","Failed to Approve Sick Leave Certificate Details ");
					}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
			return mapping.findForward("success");
	}
	public ActionForward sickLeaveCertificateApprovalCancel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<SickLeaveCertificateItemTbl> list	 =	new ArrayList<SickLeaveCertificateItemTbl>();
		String fromDate1		=	request.getParameter("fromDateSickLeave");
		String toDate1			=	request.getParameter("toDateSickLeave");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
			locId=user.getMasterLocationTbl().getLocationId();
		}
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.sickLeaveCertificateApprovalCancel(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(SickLeaveCertificateItemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getSlcId()));

				if(l.getSickLeaveCertificateTbl().getEmployeeId()!=null && !l.getSickLeaveCertificateTbl().getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveCertificateTbl().getPatName()!=null && !l.getSickLeaveCertificateTbl().getPatName().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDisease()!=null && !l.getDisease().equals("")){
					row.add(new JsonPrimitive(l.getDisease()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveCertificateTbl().getAge()!=null && !l.getSickLeaveCertificateTbl().getAge().equals("")){
					row.add(new JsonPrimitive(l.getSickLeaveCertificateTbl().getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveFrom()!=null && !l.getSickLeaveFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSickLeaveFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSickLeaveTo()!=null && !l.getSickLeaveTo().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSickLeaveTo())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getResumeFrom()!=null && !l.getResumeFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getResumeFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDoctorName()!=null && !l.getDoctorName().equals("")){
					row.add(new JsonPrimitive("Dr."+l.getDoctorName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}if(l.getStatus()!=null){
					row.add(new JsonPrimitive(l.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				if(l.getSlcItemId()!=null){
					row.add(new JsonPrimitive(l.getSlcItemId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchCertificateSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		int locationId=0;
		int empTypeId=0;
		int isAdmin=0;
		HttpSession session						=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
			locationId	=	user.getMasterLocationTbl().getLocationId();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()!=null){
			empTypeId	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
		}
		EntityWithPageCount ep	=	dao.searchCertificateSFS(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locationId,empTypeId,isAdmin);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}				
				// Episode Type
				if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
					row.add(new JsonPrimitive(util.getIDFromDesc("episodeDesc", "divisionDesc", "MasterDivisionTbl", ed[3].toString())));
				}else{
					row.add(new JsonPrimitive(""));
				}					
				if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(util.convertDatetoAgeEpi(sdf6.format((Date) ed[5]))));
				} else {
					row.add(new JsonPrimitive(""));
				}		
				if(ed.length>6 && ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//Moved from MRPL by Sohaib
public ActionForward cisfReferralLetterForEmp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				Integer   locID                 = 0;
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
			try {
				cisfRefLetterEmpTbl crlet = null;
				if(request.getParameter("empReferId")!=null && !request.getParameter("empReferId").equals("") && !request.getParameter("empReferId").equalsIgnoreCase("null")){
					crlet=(cisfRefLetterEmpTbl)util.getObjectWithTwoConditionsUniqueResult("cisfRefLetterEmpTbl", "empReferId", request.getParameter("empReferId"), "", "");
				}
				
				if(crlet!=null && !crlet.equals("")){
				
					if(request.getParameter("referDate")!=null && !request.getParameter("referDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("referDate"));
						crlet.setReferDate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						crlet.setLocationId(locID);
					}
					if(request.getParameter("hospital")!=null && !request.getParameter("hospital").equals("")){
						crlet.setHospital(request.getParameter("hospital"));
					}else{
						crlet.setHospital("");
					}
					if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						crlet.setDepartment(request.getParameter("department"));
					}else{
						crlet.setDepartment("");
					}
					if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
						crlet.setTitle(request.getParameter("title"));
					}else{
						crlet.setTitle("");
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						crlet.setPatName(request.getParameter("patName"));
					}else{
						crlet.setPatName("");
					}
					if(request.getParameter("employeeIdFetch")!=null && !request.getParameter("employeeIdFetch").equals("")){
						crlet.setEmployeeId(request.getParameter("employeeIdFetch"));
					}else{
						crlet.setEmployeeId("");
					}
					if(request.getParameter("referLetter")!=null && !request.getParameter("referLetter").equals("")){
						crlet.setReferLetter(request.getParameter("referLetter"));
					}else{
						crlet.setReferLetter("");
					}
					
					
					crlet.setGeneratedBy(genBy);
					crlet.setGeneratedDate(date);
					crlet.setGeneratedTime(date);
					boolean upFlag=util.update(crlet);
					if(upFlag) {
						request.setAttribute("status","CISF Referal Letter Updated successfully ");
					}else{
						request.setAttribute("status","Failed To Create CISF Referal Letter ");
					}

				}else{

					crlet = new cisfRefLetterEmpTbl();
					if(request.getParameter("referDate")!=null && !request.getParameter("referDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("referDate"));
						crlet.setReferDate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						crlet.setLocationId(locID);
					}
					if(request.getParameter("hospital")!=null && !request.getParameter("hospital").equals("")){
						crlet.setHospital(request.getParameter("hospital"));
					}else{
						crlet.setHospital("");
					}
					if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						crlet.setDepartment(request.getParameter("department"));
					}else{
						crlet.setDepartment("");
					}
					if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
						crlet.setTitle(request.getParameter("title"));
					}else{
						crlet.setTitle("");
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						crlet.setPatName(request.getParameter("patName"));
					}else{
						crlet.setPatName("");
					}
					if(request.getParameter("employeeIdFetch")!=null && !request.getParameter("employeeIdFetch").equals("")){
						crlet.setEmployeeId(request.getParameter("employeeIdFetch"));
					}else{
						crlet.setEmployeeId("");
					}
					if(request.getParameter("depndEmployeeId")!=null && !request.getParameter("depndEmployeeId").equals("")){
						crlet.setDepndEmployeeId(request.getParameter("depndEmployeeId"));
					}else{
						crlet.setDepndEmployeeId("");
					}
					
					if(request.getParameter("referLetter")!=null && !request.getParameter("referLetter").equals("")){
						crlet.setReferLetter(request.getParameter("referLetter"));
					}else{
						crlet.setReferLetter("");
					}
					if(request.getParameter("details1")!=null && !request.getParameter("details1").equals("")){
						crlet.setDetails1(request.getParameter("details1"));
					}else{
						crlet.setDetails1("");
					}
					if(request.getParameter("details2")!=null && !request.getParameter("details2").equals("")){
						crlet.setDetails2(request.getParameter("details2"));
					}else{
						crlet.setDetails2("");
					}
					
					
					crlet.setGeneratedBy(genBy);
					crlet.setGeneratedDate(date);
					crlet.setGeneratedTime(date);
					boolean saveflag =util.save(crlet);
					if(saveflag) {
						request.setAttribute("status","CISF Referal Letter Saved Successfully  : "+crlet.getEmpReferId());
					}else{
						request.setAttribute("status","Failed To Create CISF Referal Letter ");
					}
				}
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
			return mapping.findForward("success");
	}
//sohaib
public ActionForward searchcisfReferralLetterForEmp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	Collection<cisfRefLetterEmpTbl> list	 =	new ArrayList<cisfRefLetterEmpTbl>();
	String fromDate1		=	request.getParameter("fromDateSickLeave");
	String toDate1			=	request.getParameter("toDateSickLeave");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	Date fromDate			=	null;
	Date toDate				=	null;
	if(fromDate1 != null && !fromDate1.equals("")) {
		fromDate			=	util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1 != null && !toDate1.equals("")) {
		toDate				=	util.convertStringToDateFormat(toDate1);
	}
	HttpSession session=request.getSession();
	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
	Integer locId=0;

if(user!=null && user.getMasterLocationTbl() !=null && user.getMasterLocationTbl().getLocationId()!=null){
		locId=user.getMasterLocationTbl().getLocationId();
	}
	JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchcisfRefLetterEmpTbl(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
	list					=	ep.getObjects();
	int iTotalRecords; 
	int iTotalDisplayRecords;
	JsonArray data 			= 	new JsonArray();
	iTotalRecords 			= 	ep.getPageCount();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	try {
		JsonObject jsonResponse 	= 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		Integer i=1;
		for(cisfRefLetterEmpTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			row.add(new JsonPrimitive(i.toString()));
			row.add(new JsonPrimitive(l.getEmpReferId()));

			if(l.getEmployeeId()!=null && !l.getEmployeeId().equals("")){
				row.add(new JsonPrimitive(l.getEmployeeId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getDepndEmployeeId()!=null && !l.getDepndEmployeeId().equals("")){
				row.add(new JsonPrimitive(l.getDepndEmployeeId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getPatName()!=null && !l.getPatName().equals("")){
				row.add(new JsonPrimitive(l.getPatName()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
				row.add(new JsonPrimitive(l.getGeneratedBy()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedDate()!=null){
				row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedTime()!=null){
				row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			row.add(new JsonPrimitive(""));
			if(l.getLocationId()!=null){
				MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
				row.add(new JsonPrimitive(fd.getLocationDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			data.add(row);
			i++;
		}
		jsonResponse.add("aaData", data);
		response.getWriter().print(jsonResponse.toString());
		response.setContentType("text/html");
		PrintWriter out 	= 	response.getWriter();
		out.flush();
		if(!response.isCommitted()) {
			return mapping.findForward("success");
		} else {
			return null;
		}	
	} catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
	public ActionForward deathCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			DeathCertificateTbl dctl = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				MasterLocationTbl mlt =null;
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("dcId")!=null && !request.getParameter("dcId").equals("") && !request.getParameter("dcId").equalsIgnoreCase("null")){
					dctl=(DeathCertificateTbl)util.getObjectWithTwoConditionsUniqueResult("DeathCertificateTbl", "dcId", request.getParameter("dcId"), "", "");
				}
				
				if(dctl!=null && !dctl.equals("")){
				
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						dctl.setEmployeeId(request.getParameter("employeeId"));
					}else{
						dctl.setEmployeeId("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						dctl.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						dctl.setEpisodeId(request.getParameter("episodeId"));
					}else{
						dctl.setEpisodeId("");
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						dctl.setDate(converteddate);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						dctl.setPatName(request.getParameter("patName"));
					}else{
						dctl.setPatName("");
					}
					if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						dctl.setLocation(request.getParameter("location"));
					}else{
						dctl.setLocation("");
					}
					if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate"));
						dctl.setFromDate(converteddate);
					}
					if(request.getParameter("ward")!=null && !request.getParameter("ward").equals("")){
						dctl.setWard(request.getParameter("ward"));
					}else{
						dctl.setWard("");
					}
					if(request.getParameter("sufferingFrom")!=null && !request.getParameter("sufferingFrom").equals("")){
						dctl.setSufferingFrom(request.getParameter("fromDate"));
					}else{
						dctl.setSufferingFrom("");
					}
					if(request.getParameter("expiredAt")!=null && !request.getParameter("expiredAt").equals("")){
						dctl.setExpiredAt(request.getParameter("expiredAt"));
					}else{
						dctl.setExpiredAt("");
					}
					if(request.getParameter("expiredDate")!=null && !request.getParameter("expiredDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("expiredDate"));
						dctl.setExpiredDate(converteddate);
					}
					
					dctl.setGeneratedBy(genBy);
					dctl.setGeneratedDate(date);
					dctl.setGeneratedTime(date);
					boolean upFlag=util.update(dctl);
					if(upFlag) {
						request.setAttribute("status","Death Certificate Details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Death Certificate Details ");
					}

				}else{

					dctl = new DeathCertificateTbl();
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						dctl.setEmployeeId(request.getParameter("employeeId"));
					}else{
						dctl.setEmployeeId("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						dctl.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						dctl.setEpisodeId(request.getParameter("episodeId"));
					}else{
						dctl.setEpisodeId("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						dctl.setDate(converteddate);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						dctl.setPatName(request.getParameter("patName"));
					}else{
						dctl.setPatName("");
					}
					if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						dctl.setLocation(request.getParameter("location"));
					}else{
						dctl.setLocation("");
					}
					if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate"));
						dctl.setFromDate(converteddate);
					}
					if(request.getParameter("ward")!=null && !request.getParameter("ward").equals("")){
						dctl.setWard(request.getParameter("ward"));
					}else{
						dctl.setWard("");
					}
					if(request.getParameter("sufferingFrom")!=null && !request.getParameter("sufferingFrom").equals("")){
						dctl.setSufferingFrom(request.getParameter("fromDate"));
					}else{
						dctl.setSufferingFrom("");
					}
					if(request.getParameter("expiredAt")!=null && !request.getParameter("expiredAt").equals("")){
						dctl.setExpiredAt(request.getParameter("expiredAt"));
					}else{
						dctl.setExpiredAt("");
					}
					if(request.getParameter("expiredDate")!=null && !request.getParameter("expiredDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("expiredDate"));
						dctl.setExpiredDate(converteddate);
					}
					
					dctl.setGeneratedBy(genBy);
					dctl.setGeneratedDate(date);
					dctl.setGeneratedTime(date);
					boolean saveflag =util.save(dctl);
					if(saveflag) {
						request.setAttribute("status","Death Certificate Details Saved Successfully  : "+dctl.getDcId());
					}else{
						request.setAttribute("status","Failed To Create Death Certificate Details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward studentMedicalCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			MedicalCertificateTbl mcdbl = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				MasterLocationTbl mlt =null;
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("mcId")!=null && !request.getParameter("mcId").equals("") && !request.getParameter("mcId").equalsIgnoreCase("null")){
					mcdbl=(MedicalCertificateTbl)util.getObjectWithTwoConditionsUniqueResult("MedicalCertificateTbl", "mcId", request.getParameter("mcId"), "", "");
				}
				if(mcdbl!=null && !mcdbl.equals("")){

					if(request.getParameter("stdName")!=null && !request.getParameter("stdName").equals("")){
						mcdbl.setStdName(request.getParameter("stdName"));
					}else{
						mcdbl.setStdName("");
					}
					if(request.getParameter("rel")!=null && !request.getParameter("rel").equals("")){
						mcdbl.setRel(request.getParameter("rel"));
					}else{
						mcdbl.setRel("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						mcdbl.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("relName")!=null && !request.getParameter("relName").equals("")){
						mcdbl.setRelName(request.getParameter("relName"));
					}else{
						mcdbl.setRelName("");
					}
					if(request.getParameter("dob")!=null && !request.getParameter("dob").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("dob"));
						mcdbl.setDob(converteddate);
					}
					if(request.getParameter("idMark")!=null && !request.getParameter("idMark").equals("")){
						mcdbl.setIdMark(request.getParameter("idMark"));
					}else{
						mcdbl.setIdMark("");
					}
					if(request.getParameter("rMark1")!=null && !request.getParameter("rMark1").equals("")){
						mcdbl.setReMark1(request.getParameter("rMark1"));
					}else{
						mcdbl.setReMark1("");
					}
					if(request.getParameter("rMark2")!=null && !request.getParameter("rMark2").equals("")){
						mcdbl.setReMark2(request.getParameter("rMark2"));
					}else{
						mcdbl.setReMark2("");
					}
					if(request.getParameter("rMark3")!=null && !request.getParameter("rMark3").equals("")){
						mcdbl.setReMark3(request.getParameter("rMark3"));
					}else{
						mcdbl.setReMark3("");
					}
					if(request.getParameter("rMark4")!=null && !request.getParameter("rMark4").equals("")){
						mcdbl.setReMark4(request.getParameter("rMark4"));
					}else{
						mcdbl.setReMark4("");
					}
					if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
						mcdbl.setBloodGroup(request.getParameter("bloodGroup"));
					}else{
						mcdbl.setBloodGroup("");
					}
					
					mcdbl.setGeneratedBy(genBy);
					mcdbl.setGeneratedDate(date);
					mcdbl.setGeneratedTime(date);
					boolean upFlag=util.update(mcdbl);
					if(upFlag) {
						request.setAttribute("status","Medical Certificate Details Updated successfully ");
						request.setAttribute("mcId", mcdbl.getMcId().toString());
					}else{
						request.setAttribute("status","Failed to Update Medical Certificate Details ");
					}

				}else{

					mcdbl = new MedicalCertificateTbl();
					if(request.getParameter("stdName")!=null && !request.getParameter("stdName").equals("")){
						mcdbl.setStdName(request.getParameter("stdName"));
					}else{
						mcdbl.setStdName("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						mcdbl.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("rel")!=null && !request.getParameter("rel").equals("")){
						mcdbl.setRel(request.getParameter("rel"));
					}else{
						mcdbl.setRel("");
					}
					if(request.getParameter("relName")!=null && !request.getParameter("relName").equals("")){
						mcdbl.setRelName(request.getParameter("relName"));
					}else{
						mcdbl.setRelName("");
					}
					if(request.getParameter("dob")!=null && !request.getParameter("dob").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("dob"));
						mcdbl.setDob(converteddate);
					}
					if(request.getParameter("idMark")!=null && !request.getParameter("idMark").equals("")){
						mcdbl.setIdMark(request.getParameter("idMark"));
					}else{
						mcdbl.setIdMark("");
					}
					if(request.getParameter("rMark1")!=null && !request.getParameter("rMark1").equals("")){
						mcdbl.setReMark1(request.getParameter("rMark1"));
					}else{
						mcdbl.setReMark1("");
					}
					if(request.getParameter("rMark2")!=null && !request.getParameter("rMark2").equals("")){
						mcdbl.setReMark2(request.getParameter("rMark2"));
					}else{
						mcdbl.setReMark2("");
					}
					if(request.getParameter("rMark3")!=null && !request.getParameter("rMark3").equals("")){
						mcdbl.setReMark3(request.getParameter("rMark3"));
					}else{
						mcdbl.setReMark3("");
					}
					if(request.getParameter("rMark4")!=null && !request.getParameter("rMark4").equals("")){
						mcdbl.setReMark4(request.getParameter("rMark4"));
					}else{
						mcdbl.setReMark4("");
					}
					if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
						mcdbl.setBloodGroup(request.getParameter("bloodGroup"));
					}else{
						mcdbl.setBloodGroup("");
					}
					mcdbl.setGeneratedBy(genBy);
					mcdbl.setGeneratedDate(date);
					mcdbl.setGeneratedTime(date);
					boolean saveflag =util.save(mcdbl);
					if(saveflag) {
						request.setAttribute("status","Medical Certificate Details Saved Successfully  : "+mcdbl.getMcId());
						request.setAttribute("mcId", mcdbl.getMcId().toString());
					}else{
						request.setAttribute("status","Failed To Create Medical Certificate Details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward MlcIntimationCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			MlcIntimationCertificateTbl mict = null;
		TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				MasterLocationTbl mlt =null;
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				
				if(request.getParameter("mcId")!=null && !request.getParameter("mcId").equals("") && !request.getParameter("mcId").equalsIgnoreCase("null")){
					mict=(MlcIntimationCertificateTbl)util.getObjectWithTwoConditionsUniqueResult("MlcIntimationCertificateTbl", "mcId", request.getParameter("mcId"), "", "");
				}
				if(mict!=null && !mict.equals("")){

					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						mict.setEmployeeId(request.getParameter("employeeId"));
					}else{
						mict.setEmployeeId("");
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						mict.setDeathDate(converteddate);
					}
					if(request.getParameter("deathTime")!=null && !request.getParameter("deathTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("deathTime"));
						mict.setDeathTime(d1);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						mict.setPatName(request.getParameter("patName"));
					}else{
						mict.setPatName("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						mict.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						mict.setAge(request.getParameter("age"));
					}else{
						mict.setAge("");
					}
					if(request.getParameter("has")!=null && !request.getParameter("has").equals("")){
						mict.setReason(request.getParameter("has"));
					}else{
						mict.setReason("");
					}
					if(request.getParameter("to")!=null && !request.getParameter("to").equals("")){
						mict.setWardTo(request.getParameter("to"));
					}else{
						mict.setWardTo("");
					}
					if(request.getParameter("fromDate2")!=null && !request.getParameter("fromDate2").equals("")){
						mict.setSufferingWith(request.getParameter("fromDate2"));
					}else{
						mict.setSufferingWith("");
					}
					if(request.getParameter("at")!=null && !request.getParameter("at").equals("")){
						mict.setExpiredAt(request.getParameter("at"));
					}else{
						mict.setExpiredAt("");
					}
					if(request.getParameter("fromDate3")!=null && !request.getParameter("fromDate3").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate3"));
						mict.setExpiredDate(converteddate);
					}
					
					//saisagar code start
					if(request.getParameter("policeStation")!=null && !request.getParameter("policeStation").equals("")){
						mict.setPoliceStation(request.getParameter("policeStation"));
					}else{
						mict.setPoliceStation("");
					}
					
					if(request.getParameter("srNo")!=null && !request.getParameter("srNo").equals("")){
						mict.setSrNo(request.getParameter("srNo"));
					}else{
						mict.setSrNo("");
					}
					
					if(request.getParameter("hospBy")!=null && !request.getParameter("hospBy").equals("")){
						mict.setHospBy(request.getParameter("hospBy"));
					}else{
						mict.setHospBy("");
					}
					if(request.getParameter("at")!=null && !request.getParameter("at").equals("")){
						mict.setAt(request.getParameter("at"));
					}else{
						mict.setAt("");
					}
					if(request.getParameter("hoursOn")!=null && !request.getParameter("hoursOn").equals("")){
						mict.setHoursOn(request.getParameter("hoursOn"));
					}else{
						mict.setHoursOn("");
					}
					if(request.getParameter("patAdmit")!=null && !request.getParameter("patAdmit").equals("")){
						mict.setPatAdmit(request.getParameter("patAdmit"));
					}else{
						mict.setPatAdmit("");
					}
					
					if(request.getParameter("briefHistory")!=null && !request.getParameter("briefHistory").equals("")){
						mict.setBriefHistory(request.getParameter("briefHistory").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						mict.setBriefHistory("");
					}
					if(request.getParameter("woundDesc")!=null && !request.getParameter("woundDesc").equals("")){
						mict.setWoundDesc(request.getParameter("woundDesc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						mict.setWoundDesc("");
					}
					mict.setGeneratedBy(genBy);
					mict.setGeneratedDate(date);
					mict.setGeneratedTime(date);
					boolean upFlag=util.update(mict);
					if(upFlag) {
						request.setAttribute("status","MLC Intimation Certificate Details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update MLC Intimation Certificate Details ");
					}

				}else{

					mict = new MlcIntimationCertificateTbl();
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						mict.setEmployeeId(request.getParameter("employeeId"));
					}else{
						mict.setEmployeeId("");
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						mict.setDeathDate(converteddate);
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						mict.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("deathTime")!=null && !request.getParameter("deathTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("deathTime"));
						mict.setDeathTime(d1);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						mict.setPatName(request.getParameter("patName"));
					}else{
						mict.setPatName("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						mict.setAge(request.getParameter("age"));
					}else{
						mict.setAge("");
					}
					if(request.getParameter("has")!=null && !request.getParameter("has").equals("")){
						mict.setReason(request.getParameter("has"));
					}else{
						mict.setReason("");
					}
					if(request.getParameter("to")!=null && !request.getParameter("to").equals("")){
						mict.setWardTo(request.getParameter("to"));
					}else{
						mict.setWardTo("");
					}
					if(request.getParameter("fromDate2")!=null && !request.getParameter("fromDate2").equals("")){
						mict.setSufferingWith(request.getParameter("fromDate2"));
					}else{
						mict.setSufferingWith("");
					}
					if(request.getParameter("fromDate3")!=null && !request.getParameter("fromDate3").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate3"));
						mict.setExpiredDate(converteddate);
					}
					//saisagar code start
					if(request.getParameter("policeStation")!=null && !request.getParameter("policeStation").equals("")){
						mict.setPoliceStation(request.getParameter("policeStation"));
					}else{
						mict.setPoliceStation("");
					}
					
					if(request.getParameter("srNo")!=null && !request.getParameter("srNo").equals("")){
						mict.setSrNo(request.getParameter("srNo"));
					}else{
						mict.setSrNo("");
					}
					
					if(request.getParameter("hospBy")!=null && !request.getParameter("hospBy").equals("")){
						mict.setHospBy(request.getParameter("hospBy"));
					}else{
						mict.setHospBy("");
					}
					if(request.getParameter("at")!=null && !request.getParameter("at").equals("")){
						mict.setAt(request.getParameter("at"));
					}else{
						mict.setAt("");
					}
					if(request.getParameter("hoursOn")!=null && !request.getParameter("hoursOn").equals("")){
						mict.setHoursOn(request.getParameter("hoursOn"));
					}else{
						mict.setHoursOn("");
					}
					if(request.getParameter("patAdmit")!=null && !request.getParameter("patAdmit").equals("")){
						mict.setPatAdmit(request.getParameter("patAdmit"));
					}else{
						mict.setPatAdmit("");
					}
					
					if(request.getParameter("briefHistory")!=null && !request.getParameter("briefHistory").equals("")){
						mict.setBriefHistory(request.getParameter("briefHistory").replaceAll("\\r\\n|\\r|\\n", " "));    //sohaib
					}else{
						mict.setBriefHistory("");
					}
					if(request.getParameter("woundDesc")!=null && !request.getParameter("woundDesc").equals("")){
						mict.setWoundDesc(request.getParameter("woundDesc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						mict.setWoundDesc("");
					}
					
					//saisagar code end
					mict.setGeneratedBy(genBy);
					mict.setGeneratedDate(date);
					mict.setGeneratedTime(date);
					boolean saveflag =util.save(mict);
					if(saveflag) {
						request.setAttribute("status","MLC Intimation Certificate Details Saved Successfully  : "+mict.getMlcId());
						request.setAttribute("mlcId",mict.getMlcId().toString());
					}else{
						request.setAttribute("status","Failed To Create Medical Certificate Details ");
					}
				}
			}
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
			
		return mapping.findForward("success");
	}
	public ActionForward searchFitnessCertificateCancel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<FitnessCertificateTbl> list	 =	new ArrayList<FitnessCertificateTbl>();
		HttpSession session				=	request.getSession(false);
		String fromDate1		=	request.getParameter("fromDateSickLeave");
		String toDate1			=	request.getParameter("toDateSickLeave");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate			=	null;
		Date toDate				=	null;
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locId=user.getMasterLocationTbl().getLocationId();
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchfitnessCertificateCancel(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(FitnessCertificateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getFitnessId()));

				if(l.getEmployeeId()!=null && !l.getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFatherName()!=null && !l.getFatherName().equals("")){
					row.add(new JsonPrimitive(l.getFatherName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					row.add(new JsonPrimitive(l.getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPurposeOf()!=null && !l.getPurposeOf().equals("")){
					row.add(new JsonPrimitive(l.getPurposeOf()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMedOfficer()!=null && !l.getMedOfficer().equals("")){
					row.add(new JsonPrimitive(l.getMedOfficer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRegNo()!=null && !l.getRegNo().equals("")){
					row.add(new JsonPrimitive(l.getRegNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getStatus()!=null){
					row.add(new JsonPrimitive(l.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward MedicalTrekkingCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			MedicalFitnessTrekkingTbl mftt = null;
			
		TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				MasterLocationTbl mlt =null;
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				
				
		

				mftt = new MedicalFitnessTrekkingTbl();
				if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
					mftt.setPatientId(request.getParameter("employeeId"));
				}else{
					mftt.setPatientId("");
				}
				
					if(request.getParameter("Participant")!=null && !request.getParameter("Participant").equals("")){
						mftt.setPatientName(request.getParameter("Participant"));
					}else{
						mftt.setPatientName("");
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						mftt.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("Dob")!=null && !request.getParameter("Dob").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("Dob"));
						mftt.setDOB(converteddate);
					}else{
						mftt.setDOB(null);
					}
					if(request.getParameter("adress")!=null && !request.getParameter("adress").equals("")){
						mftt.setAddress(request.getParameter("adress").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						mftt.setAddress("");
					}
					if(request.getParameter("bpr")!=null && !request.getParameter("bpr").equals("")){
						mftt.setBloodPressureReading(request.getParameter("bpr"));
					}else{
						mftt.setBloodPressureReading("");
					}
					if(request.getParameter("bpr1")!=null && !request.getParameter("bpr1").equals("")){
						mftt.setUnderMedication(request.getParameter("bpr1"));
					}else{
						mftt.setUnderMedication("");
					}
					if(request.getParameter("bloodgroup")!=null && !request.getParameter("bloodgroup").equals("")){
						mftt.setBloodGroup(request.getParameter("bloodgroup"));
					}else{
						mftt.setBloodGroup("");
					}
					if(request.getParameter("stdName1")!=null && !request.getParameter("stdName1").equals("")){
						mftt.setPhysicalfitness(request.getParameter("stdName1"));
					}else{
						mftt.setPhysicalfitness("");
					}
					if(request.getParameter("drugallergy")!=null && !request.getParameter("drugallergy").equals("")){
						mftt.setAllergies(request.getParameter("drugallergy").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						mftt.setAllergies("");
					}
					if(request.getParameter("usefulEmerg")!=null && !request.getParameter("usefulEmerg").equals("")){
						mftt.setUsefulEmerg(request.getParameter("usefulEmerg"));
					}else{
						mftt.setUsefulEmerg("");
					}
					if(request.getParameter("medicalexam")!=null && !request.getParameter("medicalexam").equals("")){
						mftt.setMedicalexam(request.getParameter("medicalexam"));
					}else{
						mftt.setMedicalexam("");
					}
					if(request.getParameter("onDate")!=null && !request.getParameter("onDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("onDate"));
						mftt.setOnDate(converteddate);
					}else{
						mftt.setOnDate(null);
					}
					if(request.getParameter("nameOfDoctor")!=null && !request.getParameter("nameOfDoctor").equals("")){
						mftt.setNameOfDoctor(request.getParameter("nameOfDoctor"));
					}else{
						mftt.setNameOfDoctor("");
					}
					if(request.getParameter("degree")!=null && !request.getParameter("degree").equals("")){
						mftt.setDegree(request.getParameter("degree"));
					}else{
						mftt.setDegree("");
					}
					if(request.getParameter("regno")!=null && !request.getParameter("regno").equals("")){
						mftt.setRegno(request.getParameter("regno"));
					}else{
						mftt.setRegno("");
					}
					if(request.getParameter("signseal")!=null && !request.getParameter("signseal").equals("")){
						mftt.setSignseal(request.getParameter("signseal"));
					}else{
						mftt.setSignseal("");
					}
					
					mftt.setGeneratedBy(genBy);
					mftt.setGeneratedDate(date);
					//mftt.setGeneratedTime(date);
					boolean saveflag =util.save(mftt);
					if(saveflag) {
						request.setAttribute("status","Medical  Certificate Details Saved Successfully  : "+mftt.getMedicalFitnessId());
						request.setAttribute("fitnessId",mftt.getMedicalFitnessId().toString());
					}else{
						request.setAttribute("status","Failed To Create Medical Certificate Details ");
					}
				
			}
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
			
		return mapping.findForward("success");
	}
	public ActionForward displayFitnessCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		FitnessCertificateTbl dvo				=	(FitnessCertificateTbl)form;
		String employeeID				=	request.getParameter("employeeID");
		ArrayList arrayList				=	util.tableDetails("FitnessCertificateTbl", "fitnessId",employeeID );
		Iterator it						=	arrayList.iterator();
		while(it.hasNext()) {
			dvo							=	(FitnessCertificateTbl)it.next();
		}
		request.setAttribute("employeelist", dvo);
		request.setAttribute("update",new String("update"));	
		return mapping.findForward("display");
	}
	public ActionForward displayFitnessCertificate2(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SickLeaveCertificateItemTbl dvo				=	(SickLeaveCertificateItemTbl)form;
		String slcItemId				=	request.getParameter("slcItemId");
		ArrayList arrayList				=	util.tableDetails("SickLeaveCertificateItemTbl", "slcItemId",slcItemId );
		Iterator it						=	arrayList.iterator();
		while(it.hasNext()) {
			dvo							=	(SickLeaveCertificateItemTbl)it.next();
		}
		request.setAttribute("employeelist", dvo);
		request.setAttribute("update",new String("update"));	
		return mapping.findForward("display2");
	}
	public ActionForward updateFitnessCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				MasterLocationTbl mlt =null;
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				request.getParameter("sickid");
			try {
				FitnessCertificateTbl fct = null;
				if(request.getParameter("fitnessId")!=null && !request.getParameter("fitnessId").equals("") && !request.getParameter("fitnessId").equalsIgnoreCase("null")){
					fct=(FitnessCertificateTbl)util.getObjectWithTwoConditionsUniqueResult("FitnessCertificateTbl", "fitnessId", request.getParameter("fitnessId"), "", "");
				}
				SickLeaveCertificateTbl sct=(SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", request.getParameter("sickid"), 0, 0l);
				request.getAttribute("employeelist");
				if(fct!=null && !fct.equals("")){
				
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						fct.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						fct.setDate(converteddate);
					}
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						fct.setEmployeeId(request.getParameter("employeeId"));
					}else{
						fct.setEmployeeId("");
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						fct.setPatName(request.getParameter("patName"));
					}else{
						fct.setPatName("");
					}
					if(request.getParameter("fatherName")!=null && !request.getParameter("fatherName").equals("")){
						fct.setFatherName(request.getParameter("fatherName"));
					}else{
						fct.setFatherName("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						fct.setAge(request.getParameter("age"));
					}
					if(request.getParameter("purposeOf")!=null && !request.getParameter("purposeOf").equals("")){
						fct.setPurposeOf(request.getParameter("purposeOf"));
					}
					if(request.getParameter("medOfficer")!=null && !request.getParameter("medOfficer").equals("")){
						fct.setMedOfficer(request.getParameter("medOfficer"));
					}
					if(request.getParameter("regNo")!=null && !request.getParameter("regNo").equals("")){
						fct.setRegNo(request.getParameter("regNo"));
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						fct.setRemarks(request.getParameter("remarks"));
					}else{
						fct.setRemarks("");
					}
					int diffCount = Integer.parseInt(request.getParameter("days"));
					PatientDetailsTbl	pdt=(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", request.getParameter("employeeId"), 0, 0l);
					MasterParameterValuesTbl	epBean=(MasterParameterValuesTbl)util.getObjectWithTwoConditions("MasterParameterValuesTbl", "parameterDesc", "medical certificate RCF", "masterLocationTbl.locationId", locId.toString());
					if(pdt!=null && pdt.getEmpPatientCategoryTbl()!=null && (pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1001 || pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1010) ){
						if(diffCount>=epBean.getParameterValue()){
							fct.setStatus("Pending");
							fct.setApproveFlag((byte)0);
							}else{
							fct.setStatus("Approved");
							fct.setApproveFlag((byte)1);
						}
						}else 
						{
							if(request.getParameter("save").equals("Approve")){
								fct.setStatus("Approved");
								fct.setApproveFlag((byte)1);
							}else{
								if(diffCount>1){
									fct.setStatus("Pending");
									fct.setApproveFlag((byte)0);
								}else{
									fct.setStatus("Approved");
									fct.setApproveFlag((byte)1);
								}
							}
						}
					fct.setUpdatedBy(genBy);
					boolean upFlag=util.update(fct);
					if(sct!=null){
						
						if(request.getParameter("resumeDate")!=null && !request.getParameter("resumeDate").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("resumeDate"));
							sct.setResumeFrom(converteddate);
						}
						util.update(sct);
					}
					if(upFlag) {
						request.setAttribute("status","Fitness Certificate Details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Fitness Certificate Details ");
					}

				}else{

					fct = new FitnessCertificateTbl();
					request.getAttribute("employeelist");
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						fct.setDate(converteddate);
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						fct.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						fct.setEmployeeId(request.getParameter("employeeId"));
					}else{
						fct.setEmployeeId("");
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						fct.setPatName(request.getParameter("patName"));
					}else{
						fct.setPatName("");
					}
					if(request.getParameter("fatherName")!=null && !request.getParameter("fatherName").equals("")){
						fct.setFatherName(request.getParameter("fatherName"));
					}else{
						fct.setFatherName("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						fct.setAge(request.getParameter("age"));;
					}
					if(request.getParameter("purposeOf")!=null && !request.getParameter("purposeOf").equals("")){
						fct.setPurposeOf(request.getParameter("purposeOf"));
					}
					if(request.getParameter("medOfficer")!=null && !request.getParameter("medOfficer").equals("")){
						fct.setMedOfficer(request.getParameter("medOfficer"));
					}
					if(request.getParameter("regNo")!=null && !request.getParameter("regNo").equals("")){
						fct.setRegNo(request.getParameter("regNo"));
					}
					fct.setStatus("Pending");
					fct.setApproveFlag((byte)0);
					fct.setGeneratedBy(genBy);
					fct.setGeneratedDate(date);
					fct.setGeneratedTime(date);
					boolean saveflag =util.save(fct);
					if(saveflag) {
						request.setAttribute("status","Fitness Certificate Details Saved Successfully  : "+fct.getFitnessId());
						request.setAttribute("slct", fct.getFitnessId().toString());
					}else{
						request.setAttribute("status","Failed To Create Fitness Certificate Details ");
					}
				}
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
			return mapping.findForward("success");
	}
	public ActionForward displayFitnessCertificate1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		FitnessCertificateTbl dvo				=	(FitnessCertificateTbl)form;
		String employeeID				=	request.getParameter("employeeID");
		ArrayList arrayList				=	util.tableDetails("FitnessCertificateTbl", "fitnessId",employeeID );
		Iterator it						=	arrayList.iterator();
		while(it.hasNext()) {
			dvo							=	(FitnessCertificateTbl)it.next();
		}
		request.setAttribute("employeelist", dvo);
		request.setAttribute("update",new String("update"));	
		return mapping.findForward("display1");
	}
	public ActionForward searchFitnessCertificateSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		int locationId=0;
		int empTypeId=0;
		int isAdmin=0;
		HttpSession session						=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
			locationId	=	user.getMasterLocationTbl().getLocationId();
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getIsAdmin()!=null && user.getEmpDetailsTbl().getIsAdmin()==1){
				isAdmin=1;
			}
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()!=null){
			empTypeId	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
		}
		EntityWithPageCount ep	=	dao.searchFitnessCertificateSFS(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locationId,empTypeId,isAdmin);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[4]!=null && !ed[4].equals("")){
					row.add(new JsonPrimitive(sdf.format(ed[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Visit ID
				PatientDetailsTbl patdet=null;
				if(ed[1]!=null){
				 patdet=(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", ed[1].toString(), 0, 0l);
				}
				if(patdet!=null && patdet.getDob()!=null && !patdet.getDob().equals("")){
					String age=""; 
					age=util.convertDatetoAgeEpi(sdf6.format(patdet.getDob()));
					row.add(new JsonPrimitive(age));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(sdf.format(ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>5 && ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward SearchFitnessCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<FitnessCertificateTbl> list	 =	new ArrayList<FitnessCertificateTbl>();
		HttpSession session				=	request.getSession(false);
		String fromDate1		=	request.getParameter("fromDateSickLeave");
		String toDate1			=	request.getParameter("toDateSickLeave");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate			=	null;
		Date toDate				=	null;
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locId=user.getMasterLocationTbl().getLocationId();
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchfitnessCertificate(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(FitnessCertificateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getFitnessId()));

				if(l.getEmployeeId()!=null && !l.getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFatherName()!=null && !l.getFatherName().equals("")){
					row.add(new JsonPrimitive(l.getFatherName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					row.add(new JsonPrimitive(l.getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPurposeOf()!=null && !l.getPurposeOf().equals("")){
					row.add(new JsonPrimitive(l.getPurposeOf()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMedOfficer()!=null && !l.getMedOfficer().equals("")){
					row.add(new JsonPrimitive(l.getMedOfficer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRegNo()!=null && !l.getRegNo().equals("")){
					row.add(new JsonPrimitive(l.getRegNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getStatus()!=null){
					row.add(new JsonPrimitive(l.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward cancelCertificate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	
    	Session hibernateSession = null;
    	Session session2  					=  HibernateUtil.getSessionFactory().openSession();
    	try{
    		hibernateSession = HibernateUtil.getSessionFactory().openSession();
			hibernateSession.beginTransaction();
			HttpSession session			=	request.getSession(false);
			
    		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
    		String genBy				=	user.getUserName()+"-";
    		boolean slctFlag=false;
    		boolean slcitFlag=false;
    		if(user.getEmpDetailsTbl()!=null){
    			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
    		}
    		String slcId = "";
    		String slcItemId2 ="";
    		String message = "";
    		slcId = request.getParameter("sickLeaveId");
    		String remarks = request.getParameter("reasonForCancellation");
    		SickLeaveCertificateTbl s = (SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", slcId, 0, 0l);
    		if(s!=null){
    			s.setCancelFlag((byte)1);
    			s.setCancelRemarks(remarks);
    			s.setStatus("Cancelled");
    			slctFlag=util.update(s);
    		}
    		session2.beginTransaction();
    		
			List<SickLeaveCertificateItemTbl> list = session2.createQuery("from SickLeaveCertificateItemTbl a where a.sickLeaveCertificateTbl.slcId='"+slcId+"' ").list();

			
			for (SickLeaveCertificateItemTbl obj : list) {
				
				if(obj.getSlcItemId()>=1 && obj.getSlcItemId()!=null){
					slcItemId2= obj.getSlcItemId().toString();
					SickLeaveCertificateItemTbl slcit=(SickLeaveCertificateItemTbl)util.getObject("SickLeaveCertificateItemTbl", "slcItemId", slcItemId2, 0, 0l);
					if(slcit!=null){
					slcit.setCancelFlag((byte)1);
					slcit.setCancelRemarks(remarks);
					slcit.setStatus("Cancelled");
					slcitFlag=util.update(slcit);
					}
				}
			}
			if(slcitFlag && slctFlag){
    		message = "Certificate Cancelled Successfully";
			}
    		request.setAttribute("status",message);
    		hibernateSession.getTransaction().commit();
    	}catch(Exception e){
    		util.printStackTraceMessage(e);
    		hibernateSession.getTransaction().rollback();
    		log.error(e);
    	}finally{if(session2.isOpen()){session2.close();}}
		return mapping.findForward("success");
	} 
	public ActionForward cancelCertificateFitness(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	
    	Session session2  					=  HibernateUtil.getSessionFactory().openSession();
    	try{
    		String fitnessId = "";
    		String message = "";
    		fitnessId = request.getParameter("fitnessCertiId");
    		String remarks = request.getParameter("reasonForCancellation");
    	
    		FitnessCertificateTbl f = (FitnessCertificateTbl)util.getObject("FitnessCertificateTbl", "fitnessId", fitnessId, 0, 0l);
    		if(f!=null){
    			f.setCancelFlag((byte)1);
    			f.setStatus("Cancelled");
    			f.setCancelRemarks(remarks);
    			util.update(f);
    		}
    		String slcId = "";
    		String slcItemId2 ="";	
    		slcId = f.getSicknessId();    		
    		SickLeaveCertificateTbl s = (SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", slcId, 0, 0l);
    		if(s!=null){
    			s.setCancelFlag((byte)1);
    			s.setCancelRemarks(remarks);
    			s.setStatus("Cancelled");
    			util.update(s);
    		}
    		session2.beginTransaction();
    		
			List<SickLeaveCertificateItemTbl> list = session2.createQuery("from SickLeaveCertificateItemTbl a where a.sickLeaveCertificateTbl.slcId='"+slcId+"' ").list();

			
			for (SickLeaveCertificateItemTbl obj : list) {
				
				if(obj.getSlcItemId()>=1 && obj.getSlcItemId()!=null){
					slcItemId2= obj.getSlcItemId().toString();
					SickLeaveCertificateItemTbl slcit=(SickLeaveCertificateItemTbl)util.getObject("SickLeaveCertificateItemTbl", "slcItemId", slcItemId2, 0, 0l);
					if(slcit!=null){
					slcit.setCancelFlag((byte)1);
					slcit.setCancelRemarks(remarks);
					slcit.setStatus("Cancelled");
					util.update(slcit);
					}
				}
			}
    		message = "Certificate Cancelled Successfully";
    		
    		request.setAttribute("status",message);
    	}catch(Exception e){
    		util.printStackTraceMessage(e);
    		log.error(e);
    	}finally{if(session2.isOpen()){session2.close();}}
		return mapping.findForward("success");
	}
	public ActionForward searchDeathCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<DeathCertificateTbl> list	 =	new ArrayList<DeathCertificateTbl>();
		String fromDate1		=	request.getParameter("fromDateDeath");
		String toDate1			=	request.getParameter("toDateDeath");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDeathCertificate(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(DeathCertificateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getDcId()));

				if(l.getEmployeeId()!=null && !l.getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeId()!=null && !l.getEpisodeId().equals("")){
					row.add(new JsonPrimitive(l.getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getLocation()!=null && !l.getLocation().equals("")){
					row.add(new JsonPrimitive(l.getLocation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFromDate()!=null && !l.getFromDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getFromDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getWard()!=null && !l.getWard().equals("")){
					row.add(new JsonPrimitive(l.getWard()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSufferingFrom()!=null && !l.getSufferingFrom().equals("")){
					row.add(new JsonPrimitive(l.getSufferingFrom()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getExpiredAt()!=null && !l.getExpiredAt().equals("")){
					row.add(new JsonPrimitive(l.getExpiredAt()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getExpiredDate()!=null && !l.getExpiredDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getExpiredDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward SearchFitnessCertificateApproved(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<FitnessCertificateTbl> list	 =	new ArrayList<FitnessCertificateTbl>();
		String fromDate1		=	request.getParameter("fromDateSickLeave");
		String toDate1			=	request.getParameter("toDateSickLeave");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locId=user.getMasterLocationTbl().getLocationId();
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchfitnessCertificateApproved(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(FitnessCertificateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getFitnessId()));

				if(l.getEmployeeId()!=null && !l.getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFatherName()!=null && !l.getFatherName().equals("")){
					row.add(new JsonPrimitive(l.getFatherName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					row.add(new JsonPrimitive(l.getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPurposeOf()!=null && !l.getPurposeOf().equals("")){
					row.add(new JsonPrimitive(l.getPurposeOf()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDate()!=null && !l.getDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMedOfficer()!=null && !l.getMedOfficer().equals("")){
					row.add(new JsonPrimitive(l.getMedOfficer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRegNo()!=null && !l.getRegNo().equals("")){
					row.add(new JsonPrimitive(l.getRegNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchMedicalTrekkingCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<MedicalFitnessTrekkingTbl> list	 =	new ArrayList<MedicalFitnessTrekkingTbl>();
		String fromDate1		=	request.getParameter("mlcTrekFromDate");
		String toDate1			=	request.getParameter("mlcTrekToDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMedicalTrekkingCertificate(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(MedicalFitnessTrekkingTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getMedicalFitnessId()));
				if(l.getPatientId()!=null && !l.getPatientId().equals("")){
					row.add(new JsonPrimitive(l.getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatientName()!=null && !l.getPatientName().equals("")){
					row.add(new JsonPrimitive(l.getPatientName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNameOfDoctor()!=null && !l.getNameOfDoctor().equals("")){
					row.add(new JsonPrimitive(l.getNameOfDoctor()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				row.add(new JsonPrimitive(""));
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchMlcIntimationCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<MlcIntimationCertificateTbl> list	 =	new ArrayList<MlcIntimationCertificateTbl>();
		String fromDate1		=	request.getParameter("fromDateMlc");
		String toDate1			=	request.getParameter("toDateMlc");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMlcIntimationCertificate(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(MlcIntimationCertificateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getMlcId()));

				if(l.getEmployeeId()!=null && !l.getEmployeeId().equals("")){
					row.add(new JsonPrimitive(l.getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDeathDate()!=null && !l.getDeathDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDeathDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDeathTime()!=null && !l.getDeathTime().equals("")){
					row.add(new JsonPrimitive(sdf2.format(l.getDeathTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					row.add(new JsonPrimitive(l.getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReason()!=null && !l.getReason().equals("")){
					row.add(new JsonPrimitive(l.getReason()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getWardTo()!=null && !l.getWardTo().equals("")){
					row.add(new JsonPrimitive(l.getWardTo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSufferingWith()!=null && !l.getSufferingWith().equals("")){
					row.add(new JsonPrimitive(l.getSufferingWith()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getExpiredAt()!=null && !l.getExpiredAt().equals("")){
					row.add(new JsonPrimitive(l.getExpiredAt()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getExpiredDate()!=null && !l.getExpiredDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getExpiredDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchstudentMedicalCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<MedicalCertificateTbl> list	 =	new ArrayList<MedicalCertificateTbl>();
		String fromDate1		=	request.getParameter("fromDateStudentMed");
		String toDate1			=	request.getParameter("toDateStudentMed");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}

		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchstudentMedicalCertificate(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(MedicalCertificateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getMcId()));

				if(l.getStdName()!=null && !l.getStdName().equals("")){
					row.add(new JsonPrimitive(l.getStdName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRel()!=null && !l.getRel().equals("")){
					row.add(new JsonPrimitive(l.getRel()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRelName()!=null && !l.getRelName().equals("")){
					row.add(new JsonPrimitive(l.getRelName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDob()!=null && !l.getDob().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDob())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIdMark()!=null && !l.getIdMark().equals("")){
					row.add(new JsonPrimitive(l.getIdMark()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReMark1()!=null && !l.getReMark1().equals("")){
					row.add(new JsonPrimitive(l.getReMark1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReMark2()!=null && !l.getReMark2().equals("")){
					row.add(new JsonPrimitive(l.getReMark2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReMark3()!=null && !l.getReMark3().equals("")){
					row.add(new JsonPrimitive(l.getReMark3()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReMark4()!=null && !l.getReMark4().equals("")){
					row.add(new JsonPrimitive(l.getReMark4()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getBloodGroup()!=null && !l.getBloodGroup().equals("")){
					row.add(new JsonPrimitive(l.getBloodGroup()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				i++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward fitnessCertificate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				MasterLocationTbl mlt =null;
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Integer locId=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId=user.getMasterLocationTbl().getLocationId();
				}
				String genBy					=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				request.getParameter("sickid");
			try {
				FitnessCertificateTbl fct = null;
				if(request.getParameter("fitnessId")!=null && !request.getParameter("fitnessId").equals("") && !request.getParameter("fitnessId").equalsIgnoreCase("null")){
					fct=(FitnessCertificateTbl)util.getObjectWithTwoConditionsUniqueResult("FitnessCertificateTbl", "fitnessId", request.getParameter("fitnessId"), "", "");
				}
				SickLeaveCertificateTbl sct=(SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", request.getParameter("sickid"), 0, 0l);
				request.getAttribute("employeelist");
				if(fct!=null && !fct.equals("")){
				
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						fct.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						fct.setDate(converteddate);
					}
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						fct.setEmployeeId(request.getParameter("employeeId"));
					}else{
						fct.setEmployeeId("");
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						fct.setPatName(request.getParameter("patName"));
					}else{
						fct.setPatName("");
					}
					if(request.getParameter("fatherName")!=null && !request.getParameter("fatherName").equals("")){
						fct.setFatherName(request.getParameter("fatherName"));
					}else{
						fct.setFatherName("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						fct.setAge(request.getParameter("age"));;
					}
					if(request.getParameter("purposeOf")!=null && !request.getParameter("purposeOf").equals("")){
						fct.setPurposeOf(request.getParameter("purposeOf"));
					}
					if(request.getParameter("medOfficer")!=null && !request.getParameter("medOfficer").equals("")){
						fct.setMedOfficer(request.getParameter("medOfficer"));
					}
					if(request.getParameter("designation")!=null && !request.getParameter("designation").equals("")){
						fct.setDesignation(request.getParameter("designation"));
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						fct.setRemarks(request.getParameter("remarks"));
					}else{
						fct.setRemarks("");
					}
					if(request.getParameter("regNo")!=null && !request.getParameter("regNo").equals("")){
						fct.setRegNo(request.getParameter("regNo"));
					}
					if(request.getParameter("designation1")!=null && !request.getParameter("designation1").equals("")){
						fct.setApprovedDesg(request.getParameter("designation1"));
					}
					fct.setStatus("Approved");
					fct.setApproveFlag((byte)1);
					fct.setApprovedBy(genBy);
					fct.setApprovedDate(date);
					
					boolean upFlag=util.update(fct);
					if(sct!=null){
						sct.setFitnessFlag((byte) 1);
						if(request.getParameter("resumeDate")!=null && !request.getParameter("resumeDate").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("resumeDate"));
							sct.setResumeFrom(converteddate);
						}
						util.update(sct);
					}
					if(upFlag) {
						request.setAttribute("status","Fitness Certificate Details Approved successfully ");
						request.setAttribute("fitnessStatus", fct.getStatus());
						request.setAttribute("slct",fct.getFitnessId().toString());
						saveFitnessCertificateForPdf(mapping, form, request, response, fct.getEmployeeId(), genBy, fct, "");

					}else{
						request.setAttribute("status","Failed to Approve Fitness Certificate Details ");
					}

				}else{

					fct = new FitnessCertificateTbl();
					request.getAttribute("employeelist");
					if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						fct.setDate(converteddate);
					}
					if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
						mlt=new MasterLocationTbl();
						mlt.setLocationId(locId);
						fct.setMasterLocationTbl(mlt);
					}
					if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
						fct.setEmployeeId(request.getParameter("employeeId"));
					}else{
						fct.setEmployeeId("");
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						fct.setPatName(request.getParameter("patName"));
					}else{
						fct.setPatName("");
					}
					if(request.getParameter("fatherName")!=null && !request.getParameter("fatherName").equals("")){
						fct.setFatherName(request.getParameter("fatherName"));
					}else{
						fct.setFatherName("");
					}
					if(request.getParameter("sickid")!=null && !request.getParameter("sickid").equals("")){
						fct.setSicknessId(request.getParameter("sickid"));
					}else{
						fct.setSicknessId("");
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						fct.setRemarks(request.getParameter("remarks"));
					}else{
						fct.setRemarks("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						fct.setAge(request.getParameter("age"));;
					}
					if(request.getParameter("purposeOf")!=null && !request.getParameter("purposeOf").equals("")){
						fct.setPurposeOf(request.getParameter("purposeOf"));
					}
					if(request.getParameter("medOfficer")!=null && !request.getParameter("medOfficer").equals("")){
						fct.setMedOfficer(request.getParameter("medOfficer"));
					}
					if(request.getParameter("designation")!=null && !request.getParameter("designation").equals("")){
						fct.setDesignation(request.getParameter("designation"));
					}
					if(request.getParameter("regNo")!=null && !request.getParameter("regNo").equals("")){
						fct.setRegNo(request.getParameter("regNo"));
					}
					
					String remarks = request.getParameter("reasonForCancellation");
					int diffCount = Integer.parseInt(request.getParameter("days"));
					PatientDetailsTbl	pdt=(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", request.getParameter("employeeId"), 0, 0l);
					MasterParameterValuesTbl	epBean=(MasterParameterValuesTbl)util.getObjectWithTwoConditions("MasterParameterValuesTbl", "parameterDesc", "medical certificate RCF", "masterLocationTbl.locationId", locId.toString());
					if(pdt!=null && pdt.getEmpPatientCategoryTbl()!=null && (pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1001 || pdt.getEmpPatientCategoryTbl().getEmpPatCatId()==1010) ){
						if(diffCount>=epBean.getParameterValue()){
							fct.setStatus("Pending");
							fct.setApproveFlag((byte)0);
							}else{
							fct.setStatus("Approved");
							fct.setApproveFlag((byte)1);
						}
						}else 
						{
							
								fct.setStatus("Pending");
								fct.setApproveFlag((byte)0);
							
						}
					
					fct.setGeneratedBy(genBy);
					fct.setGeneratedDate(date);
					fct.setGeneratedTime(date);
					fct.setCancelFlag((byte) 0);
					fct.setCancelRemarks(remarks);	
					boolean saveflag =util.save(fct);
					if(sct!=null){
						sct.setFitnessFlag((byte) 1);
						if(request.getParameter("resumeDate")!=null && !request.getParameter("resumeDate").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("resumeDate"));
							sct.setResumeFrom(converteddate);
						}
						util.update(sct);
					}
					if(saveflag) {
						request.setAttribute("status","Fitness Certificate Details Saved Successfully  : "+fct.getFitnessId());
						request.setAttribute("fitnessStatus", fct.getStatus());
						request.setAttribute("slct", fct.getFitnessId().toString());
						if(fct!=null && fct.getStatus().equals("Approved") && fct.getApproveFlag()!=0 && fct.getApproveFlag()==1){
						saveFitnessCertificateForPdf(mapping, form, request, response, fct.getEmployeeId(), genBy, fct, "");
						}
					}else{
						request.setAttribute("status","Failed To Create Fitness Certificate Details ");
					}
				}
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
			return mapping.findForward("success");
	}
	public ActionForward saveFitnessCertificateForPdf(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response,String patId,String genBy,FitnessCertificateTbl bean,String email)throws IOException, ServletException {
		HttpSession sessionL						=	request.getSession(false);
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
		UserProfilesTbl user					=	(UserProfilesTbl)sessionL.getAttribute("LoginDetails");
		String patientId  =  patId;
		String emailPrint=email;
		String resValue="";
		long days =0l;
		SickLeaveCertificateTbl slct=null;
		
		try{
		PatientDetailsTbl pdtbl= new PatientDetailsTbl();	
		if(patientId!=null){
			pdtbl=(PatientDetailsTbl)util.getObjectWithTwoConditions("PatientDetailsTbl", "patientId", patientId, "", "");
		}
		String fName="";
		String pTitle="";
		String lName="";
		String patName="";
		String age="";
		String gender="";
		String genderSingleL="";
		String genderDesc="";
		byte[] authori=null;
		if(pdtbl.getMasterTitleTbl()!=null && pdtbl.getMasterTitleTbl().getTitleDesc()!=null){
			pTitle	=	pdtbl.getMasterTitleTbl().getTitleDesc();
		}
		if(pdtbl.getFirstName()!=null){
			fName	=	pdtbl.getFirstName();
			fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
		}if( pdtbl.getLastName()!=null){
			lName	=	 pdtbl.getLastName();
		}
		patName	=	pTitle+" "+fName+" "+lName;	
		SimpleDateFormat sdfGlobal	 	=	new SimpleDateFormat(util.getDateFormat());
		if(pdtbl.getDob()!=null){
			String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(pdtbl.getDob()));
			if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
				String[] splited = agefull.split("Y");//Split the string by spaces
				if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
					age	=	splited[0]+"Y";
				}
			}else{
				age	=	agefull;
			}
		}
		if(pdtbl.getMasterGenderTbl()!=null){
			genderDesc	=	pdtbl.getMasterGenderTbl().getGenderDesc();
			if(genderDesc.equalsIgnoreCase("Male")){
				genderSingleL	=	"M";
			}else{
				genderSingleL	=	"F";
			}
		}
		
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy");
		//pdf code
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		/*String str 				=	 request.getRealPath("/");*/
		String str 				=	 request.getRealPath("/");
		if(emailPrint!=null && !emailPrint.equals("") && emailPrint.equals("email")){
			str 					=	 str+"/Prints/"+"FitnessCertificate"+patientId+"_"+sdf.format(resultdate)+".pdf";
		}else{
			String envPath=System.getenv("HMIS_REPORTS_LOC");
			 slct=(SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", bean.getSicknessId(), 0, 0l);
			String episodeId="";
			
			if(slct!=null && !slct.equals("")){
				episodeId=slct.getEpisodeId();
				Calendar fromDate = Calendar.getInstance();
			Calendar endDate = Calendar.getInstance();
			if(slct.getSickLeaveFrom()!=null && !slct.getSickLeaveFrom().equals("")){
				String start[] = (sdf2.format(slct.getSickLeaveFrom()).toString()).split("/");
				fromDate.set(Integer.parseInt(start[2]),Integer.parseInt(start[1])-1,Integer.parseInt(start[0]));
			}
			if(slct.getSickLeaveTo()!=null && !slct.getSickLeaveTo().equals("")){
				String end[] = (sdf2.format(slct.getSickLeaveTo()).toString()).split("/");
				endDate.set(Integer.parseInt(end[2]),Integer.parseInt(end[1])-1,Integer.parseInt(end[0]));
			}
			long totalDays = util.getDaysCount(fromDate.getTimeInMillis(),endDate.getTimeInMillis());
			days = (int)totalDays+1;}
			boolean isEmpDependent	 = false;// true if not an direct employee
			String parentEmpId		 = null;
			//Added By Vignesh Korvi@Dependency Patient's data documents uploading in server reports.
			
			PatientDetailsTbl doc	 =	null;
			EpisodeDetailsTbl epdtbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			
			if(epdtbl.getPatientDetailsTbl().getDepEmpId()!=null && !epdtbl.getPatientDetailsTbl().getDepEmpId().equalsIgnoreCase("")){
				isEmpDependent = true;
				parentEmpId	   = epdtbl.getPatientDetailsTbl().getDepEmpId();
			}
			
			episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(epdtbl.getGeneratedDate());
			if(isEmpDependent){
				Path path = Paths.get(envPath+"/");
				Path path1 = Paths.get(envPath+"/"+parentEmpId);
				Path path1a = Paths.get(envPath+"/"+parentEmpId+"/"+patientId);
				Path path2 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId);
				Path path3 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId+"/Certificates");
				if (!Files.exists(path)) {
					Files.createDirectory(path);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 0");
				} 
				if(!Files.exists(path1)) {
					Files.createDirectory(path1);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1");
				}
				if(!Files.exists(path1a)) {
					Files.createDirectory(path1a);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1a");
				}
				if(!Files.exists(path2)){
		        	Files.createDirectory(path2);
		        }else{
		        	//System.out.println("REPORTS DIRECTORY ELSE 2");
		        }
				if(!Files.exists(path3)){
					Files.createDirectory(path3);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 3");
				}
				str 					=	 path3+"/FitnessCertificate_"+patientId+"_"+sdf.format(bean.getGeneratedDate())+".pdf";
			}else{

				Path path = Paths.get(envPath+"/");
				Path path1 = Paths.get(envPath+"/"+patientId);
				Path path1a = Paths.get(envPath+"/"+patientId+"/"+patientId);
				Path path2 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId);
				Path path3 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId+"/Certificates");
				if (!Files.exists(path)) {
					Files.createDirectory(path);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 0");
				} 
				if(!Files.exists(path1)) {
					Files.createDirectory(path1);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1");
				}
				if(!Files.exists(path1a)) {
					Files.createDirectory(path1a);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 1a");
				}
				if(!Files.exists(path2)){
		        	Files.createDirectory(path2);
		        }else{
		        	//System.out.println("REPORTS DIRECTORY ELSE 2");
		        }
				if(!Files.exists(path3)){
					
					Files.createDirectory(path3);
				}else{
					//System.out.println("REPORTS DIRECTORY ELSE 3");
				}
				str 					=	 path3+"/FitnessCertificate_"+patientId+"_"+sdf.format(bean.getGeneratedDate())+".pdf";
			
			}
				
			}
		
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();
	
		document.add(new Paragraph("\n"));
		
		float[] headWidths={1f};
		PdfPTable taHead = new PdfPTable(headWidths);
		taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		taHead.setWidthPercentage(100);
		PdfPCell cellHeader = new PdfPCell();
		PdfPTable taHeader = new PdfPTable(1); 
		
		Image qrimgHead;
		//Rahiman code start here
		if(user.getMasterLocationTbl().getLocationId() == 1001){
			qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/pdf/MRPL-Header-new.jpg");
			}else{
				qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/pdf/OHC-Header.jpg");
			}
		//Rahiman code end here
		qrimgHead.scaleToFit(450,450);
		qrimgHead.setAlignment(Image.MIDDLE);
		PdfPCell n11HeadImg = new PdfPCell();
		n11HeadImg.setBorder(PdfPCell.NO_BORDER);
		n11HeadImg.setFixedHeight(70f);
		n11HeadImg.addElement(qrimgHead);
		taHeader.addCell(n11HeadImg);
		n11HeadImg.setPadding(0);
		n11HeadImg.setPaddingLeft(0);
		n11HeadImg.setPaddingTop(5);
    	cellHeader.addElement(taHeader);
    	cellHeader.setPadding(0);
    	cellHeader.setPaddingLeft(0);
    	cellHeader.setBorder(PdfPCell.NO_BORDER);
    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
    	taHead.addCell(cellHeader);
		document.add(taHead);
        
        Paragraph pForms			=	new Paragraph();
        document.add(new Paragraph("\n"));
        document.add(new Paragraph("\n"));
		pForms			=	new Paragraph("Medical Fitness Certificate",FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pForms.setAlignment(Paragraph.ALIGN_CENTER);
		 document.add(new Paragraph("\n"));
		document.add(pForms);
		
        document.add(new Paragraph("\n"));
        Paragraph pForms1			=	new Paragraph();
        pForms1			=	new Paragraph("Patient Id:-"+patientId,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
        pForms1.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForms1);
		
		 Paragraph pForms2			=	new Paragraph();
		  document.add(new Paragraph("\n"));
		 pForms2			=	new Paragraph("Date:-"+sdf2.format(bean.getDate()),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
		 pForms2.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(pForms2);
        
		float[] widths1={1f};
			float[] hwidths={1f};
		 	PdfPTable htable = new PdfPTable(hwidths);
	        htable.getDefaultCell().setBorder(0);
	        htable.getDefaultCell().setBorderWidth(0f);
	        htable.setWidthPercentage(100);
	        
		Paragraph pForm11			=	new Paragraph();
		float[] widthgsEditor={1f};
		PdfPTable tableEditor = new PdfPTable(widthgsEditor);
		tableEditor.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		tableEditor.setWidthPercentage(100);
		PdfPCell n2 = null;
		if(resValue!=null)
			n2 =	new PdfPCell( new Paragraph("This is certified that Mr./Mrs./Ms./Master "+bean.getPatName()+" Age/sex  "+age+"/"+genderSingleL+
					" was suffering from  "+bean.getPurposeOf()+".He/She was unable to attend duty from "+
					sdf2.format(slct.getSickLeaveFrom())+" TO "+sdf2.format(slct.getSickLeaveTo())+".He/She is Advised (Complete) rest for "+days+" -DAYS.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		pForm11.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm11);
		n2.disableBorderSide(Rectangle.BOX);
		tableEditor.addCell(n2);
		
		PdfPCell p12Editor	=	new PdfPCell(tableEditor);
		p12Editor.setPaddingTop(5);
		p12Editor.setBorderWidth(0f);
		htable.addCell(p12Editor);
		document.add(htable);
		
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE1			=	new Paragraph();
		if(slct!=null)
			pForm111RE1			=	new Paragraph("Period of rest recommended :"+
					sdf2.format(slct.getSickLeaveFrom())+" TO "+sdf2.format(slct.getSickLeaveTo()) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE1.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE1);
		Paragraph pForm111RE2			=	new Paragraph();
		if(days!=0)
			pForm111RE2			=	new Paragraph("Total no.of days :"+days ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE2.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE2);
		Paragraph pForm111RE3			=	new Paragraph();
		if(slct.getResumeFrom()!=null && !slct.getResumeFrom().equals(""))
			pForm111RE3			=	new Paragraph("Fit to resume duty on :"+sdf2.format(slct.getResumeFrom())  ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE3.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE3);
		Paragraph pForm111RE			=	new Paragraph();
		if(bean!=null && bean.getRemarks()!=null)
			pForm111RE			=	new Paragraph("REMARKS:"+bean.getRemarks() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE11			=	new Paragraph();
		
			pForm111RE11		=	new Paragraph("Signature of Medical Officer___________________" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE11.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE11);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		Paragraph pForm111RE22			=	new Paragraph();
		if(bean!=null && bean.getMedOfficer()!=null)
			pForm111RE22			=	new Paragraph("Name of Medical Officer:"+bean.getMedOfficer() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE22.setAlignment(Paragraph.ALIGN_LEFT);
		
		
		Paragraph pForm111RE222			=	new Paragraph();
		if(bean!=null && bean.getDesignation()!=null)
			pForm111RE222			=	new Paragraph("Designatiion :"+bean.getDesignation() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE222.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE222);
		
		Paragraph pForm111RE2223			=	new Paragraph();
		if(bean!=null && bean.getRegNo()!=null)
			pForm111RE2223			=	new Paragraph("Reg No. :"+bean.getRegNo() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE2223.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE2223);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		
		pForm111RE2223			=	new Paragraph("Note: This is a computer generated certificate." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111RE2223.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm111RE2223);
		
		PdfPTable table1 = new PdfPTable(widths1);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		if (authori != null
				&& authori.length > 0) {
			Image qrimg = Image
					.getInstance(authori);
			qrimg.scaleToFit(80, 70);
			qrimg.setAlignment(Image.ALIGN_RIGHT);
			PdfPCell n11HHImg = new PdfPCell();
			n11HHImg.setBorder(PdfPCell.NO_BORDER);
			n11HHImg.setFixedHeight(70f);
			n11HHImg.addElement(qrimg);
			n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table1.addCell(n11HHImg);
		} else {
			table1.addCell("");
		}
		
		document.add(table1);
		
		Paragraph pForm111			=	new Paragraph();
		if(bean!=null && bean.getGeneratedBy()!=null)
			pForm111			=	new Paragraph("RCF HOSPITALS",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111.setAlignment(Paragraph.ALIGN_RIGHT);
		document.add(pForm111);
		
		
		document.close();
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("SUCCESS");
	}
}
