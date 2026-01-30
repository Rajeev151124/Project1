package com.cgsl.neura.administration;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CounsellingDiagnosisTbl;
import com.cgsl.neura.bean.CounsellingProceduresTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.bean.MedicalCounsellingTbl;
import com.cgsl.neura.bean.MsCustAcctGrpSpTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SurgicalNonPackageTbl;
import com.cgsl.neura.bean.SurgicalPackageTbl;
import com.cgsl.neura.clinical.LabRadiologyXmlCreator;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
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


/**
 * Nov 3, 2012
 * @author anil.kumar
 * @version
 */
public class FinancialCounsellingDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(FinancialCounsellingDAO.class);
	Utility 	util				=	Utility.getInstance();
	SimpleDateFormat sdfMI			=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
	LabRadiologyXmlCreator xmlDao	=	new LabRadiologyXmlCreator();
	SimpleDateFormat sdf1					=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
	/**
	 * @param bean
	 * @return flag
	 */
	public Integer printSurgicalConselling (SurgicalPackageTbl bean,HttpServletRequest request) {
		log.info("-----------------printSurgicalConselling--------------------");
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try{
			
			String	patientId	=	"";
			String	patientName	=	"";
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			SurgicalPackageTbl sur = new SurgicalPackageTbl();
			ArrayList<CounsellingDiagnosisTbl> coundiag = null;
			ArrayList<CounsellingProceduresTbl> counproc = null;
			sur = (SurgicalPackageTbl)util.getObject("SurgicalPackageTbl", "surgicalPkgId", bean.getSurgicalPkgId().toString(), 0, 0l);
			//pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId());
			
			/*pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
			if(bean.getPatientDetailsTbl()!=null){
				patientId		=		bean.getPatientDetailsTbl().getPatientId();
			}
			if(pat!=null){
				patientName = util.getPatientFullName(pat);
			}*/
			
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/SurgicalCounselling"+bean.getSurgicalPkgId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			float[] widthsHeader={0.30f,0.80f};
			PdfPTable tablehaeder = new PdfPTable(widthsHeader);
			
			tablehaeder.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablehaeder.setWidthPercentage(100);
				Image qrimgH	    =	Image.getInstance(request.getRealPath("/")+"/images/continental_new_logo.png");
				//qrimgH.scaleToFit(80, 70);
				qrimgH.setAlignment(Image.LEFT);
				//qrimgH.setBorder(Rectangle.BOX);
				qrimgH.scalePercent(40);
			//	qrimgH.setAlignment(Image.ALIGN_CENTER);
				PdfPCell n11HHImg = new PdfPCell();
				//n11HHImg.setColspan(2);
		    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
		    	//n11HHImg.setFixedHeight(70f);
		    	n11HHImg.addElement(qrimgH);
		    	tablehaeder.addCell(n11HHImg);
			
		    	Paragraph pForm1			=	new Paragraph("FINANCIAL COUNSELLING FORM (SURGICAL PROCEDURES-WITH PACKAGE)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			//document.add(pForm1);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			//n1M1.setBorder(Rectangle.BOX);
			//n1M1.setColspan(2);
			n1M1.addElement(pForm1);	
			tablehaeder.addCell(n1M1);

			document.add(tablehaeder);
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
					patientId		=		bean.getPatientDetailsTbl().getPatientId();
					
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
			}else{
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
			}
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
				patientId		=		bean.getPatientDetailsTbl().getPatientId();
				if(pat!=null){
					patientName = util.getPatientFullName(pat);
				}
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}else{
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}
			Date adm= bean.getAdmissionDate();
			String admDate = sdf1.format(adm);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Date of Admission  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			

			if(bean!=null && bean.getMsCustAcctGrpSpTbl()!=null && bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){
				MsCustAcctGrpSpTbl rate = new MsCustAcctGrpSpTbl();
				rate = (MsCustAcctGrpSpTbl)util.getObject("MsCustAcctGrpSpTbl", "custAcctGrpSpCode", bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), 0, 0l);
				if(rate!=null){
					String rateType = getDescFromId("custAcctGrpSpCode", "custAcctGrpSpDesc", "MsCustAcctGrpSpTbl",  bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode());
				
				PdfPCell g1 =	new PdfPCell(new Paragraph("Payer Group " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell g2 =	new PdfPCell(new Paragraph(""+rateType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(g1);
				table.addCell(g2);
				}
			}
			if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
				MsCustomerSpTbl custsp = new MsCustomerSpTbl();
				custsp = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", bean.getMsCustomerSpTbl().getCustomerSpCode(), 0, 0l);
				if(custsp!=null){
					String custspType = getDescFromId("customerSpCode", "name1", "MsCustomerSpTbl",  bean.getMsCustomerSpTbl().getCustomerSpCode());
				
				PdfPCell h1 =	new PdfPCell(new Paragraph("Payer Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell h2 =	new PdfPCell(new Paragraph(""+custspType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(h1);
				table.addCell(h2);
				}
			}
			if(bean.getMasterPayerInsuranceTbl()!=null && bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode()!=null){
				MasterPayerInsuranceTbl payer = new MasterPayerInsuranceTbl();
				payer = (MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode(), 0, 0l);
				if(payer!=null){
					String payerType = getDescFromId("payerInsuranceCode", "payerInsuranceDesc", "MasterPayerInsuranceTbl",  bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode());
				
				PdfPCell i1 =	new PdfPCell(new Paragraph("Payer SubCategory  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell i2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(i1);
				table.addCell(i2);
				}
			}
			if(bean.getTotalInsured()!=null){
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+bean.getTotalInsured(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
			else{
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
		
			PdfPCell d1 =	new PdfPCell(new Paragraph("Room Opted  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new Paragraph(""+sur.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d1);
			table.addCell(d2);
//			if(bean.getMasterRateTypeTblUpgrade()!=null && bean.getMasterRateTypeTblUpgrade().getRateTypeId()!=null){
//			PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell d82 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblUpgrade().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table.addCell(d81);
//			table.addCell(d82);
//			}else{
//				PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//				PdfPCell d82 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//				table.addCell(d81);
//				table.addCell(d82);
//			}
			//Added By Ashok
			if (sur!=null && sur.getMasterRateTypeTblUpgrade() != null && 
					sur.getMasterRateTypeTblUpgrade().getRateTypeId() != null) {
			    String rateTypeDescUpgrade = (sur.getMasterRateTypeTblUpgrade().getRateTypeDesc() != null)? sur.getMasterRateTypeTblUpgrade().getRateTypeDesc() 
			                                 : ""; 
			  
			    PdfPCell d81 = new PdfPCell(new Paragraph("Room Upgraded", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			    PdfPCell d82 = new PdfPCell(new Paragraph(rateTypeDescUpgrade, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			    table.addCell(d81);
			    table.addCell(d82);
			} else {
			    PdfPCell d81 = new PdfPCell(new Paragraph("Room Upgraded", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			    PdfPCell d82 = new PdfPCell(new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			    table.addCell(d81);
			    table.addCell(d82);
			}

			PdfPCell k1 =	new PdfPCell(new Paragraph("Room Rent  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph(""+bean.getRoomRent(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k1);
			table.addCell(k2);
			
			PdfPCell e1 =	new PdfPCell(new Paragraph("Estimated Days of Hospital Stay  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getEstimatedDays(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
			
			
			if(bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null){
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				dept = (MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", bean.getMasterDepartmentTbl().getDeptId().toString(), 0, 0l);
				if(dept!=null){
					String deptType = getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",  bean.getMasterDepartmentTbl().getDeptId().toString());
				PdfPCell d15 =	new PdfPCell(new Paragraph("Speciality  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d25 =	new PdfPCell(new Paragraph(""+deptType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d15);
				table.addCell(d25);
				}
			}
			
			if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
				EmpDetailsTbl emp = new EmpDetailsTbl();
				emp = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", bean.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
				if(emp!=null){
					String empType = getDescFromId("employeeId", "firstName", "EmpDetailsTbl",  bean.getEmpDetailsTbl().getEmployeeId().toString());
					String empTypesur = getDescFromId("employeeId", "lastName", "EmpDetailsTbl",  bean.getEmpDetailsTbl().getEmployeeId().toString());
				PdfPCell d17 =	new PdfPCell(new Paragraph("Admitting Doctor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d27 =	new PdfPCell(new Paragraph("Dr"+" "+empType+" "+empTypesur,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d17);
				table.addCell(d27);
				}
			}
		
			PdfPCell k14 =	new PdfPCell(new Paragraph("Consultation Fee  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k24 =	new PdfPCell(new Paragraph(""+bean.getConsultationFee(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k14);
			table.addCell(k24);
			document.add(table);

			coundiag = (ArrayList<CounsellingDiagnosisTbl>) session.createQuery("from CounsellingDiagnosisTbl p where p.surgicalPackageTbl.surgicalPkgId='"+bean.getSurgicalPkgId()+"'").list();
		if(coundiag!=null && coundiag.size()>0){
			float[] widthsDR={0.50f,0.50f};
			 
			PdfPTable table15 = new PdfPTable(widthsDR);
			table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table15.setWidthPercentage(100);
			
			PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d16.disableBorderSide(Rectangle.RIGHT);
			
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Diagnosis Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			d22.enableBorderSide(Rectangle.RIGHT);
			
			/*PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d16.enableBorderSide(Rectangle.RIGHT);*/
			
			table15.addCell(d16);
			table15.addCell(d22);
			//table15.addCell(d3);
			
			document.add(table15);
			
			float[] widthsDR1={0.50f,0.50f};
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			int sNo=0;
			Double price=0.00;
			String matDesc="";
			
			
			
				for (CounsellingDiagnosisTbl services : coundiag) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.disableBorderSide(Rectangle.RIGHT);
					table22.addCell(e10);
					//material Id
					
					//material description
					matDesc = "";
					if(services!=null){
						if(services.getMasterIcdCodesTbl()!= null && !services.getMasterIcdCodesTbl().getIcdCodeId().equals("")){
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
						
					}
					PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e111.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e111);
					// Requested qty
					/*price = (double) 0.00;
					if(services.getPrice()!=null && !services.getPrice().equals("")){
						price = services.getPrice();
					}else{
						price = services.getPrice();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e15);*/
				}
			
			document.add(table22);
			
		}
		

		counproc = (ArrayList<CounsellingProceduresTbl>) session.createQuery("from CounsellingProceduresTbl p where p.surgicalPackageTbl.surgicalPkgId='"+bean.getSurgicalPkgId()+"'").list();
	if(counproc!=null && counproc.size()>0){
		float[] widthsDR={0.10f,0.70f,0.20f};
		 
		PdfPTable table15 = new PdfPTable(widthsDR);
		table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table15.setWidthPercentage(100);
		
		PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		d16.enableBorderSide(Rectangle.LEFT);
		
		
		PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Procedure/Surgery ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		d22.disableBorderSide(Rectangle.BOX);
		
		PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		d3.enableBorderSide(Rectangle.RIGHT);
		
		table15.addCell(d16);
		table15.addCell(d22);
		table15.addCell(d3);
		
		document.add(table15);
		
		float[] widthsDR1={0.10f,0.70f,0.20f};
		PdfPTable table22 = new PdfPTable(widthsDR1);
		table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table22.setWidthPercentage(100);
		int sNo=0;
		Double price=0.00;
		String matDesc="";
		
		
		
			for (CounsellingProceduresTbl surgery : counproc) {
				sNo = sNo+1;
				PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				e10.enableBorderSide(Rectangle.LEFT);
				table22.addCell(e10);
				//material Id
				
				//material description
				matDesc = "";
				if(surgery!=null){
					if(surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!= null && !surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
						matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}else{
						matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					
				}
				PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e111.disableBorderSide(Rectangle.BOX);
				table22.addCell(e111);
				// Requested qty
				price = (double) 0.00;
				if(surgery.getPrice()!=null && !surgery.getPrice().equals("")){
					price = surgery.getPrice();
				}else{
					price = surgery.getPrice();
				}
				PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				e15.enableBorderSide(Rectangle.RIGHT);
				table22.addCell(e15);
			}
		
		document.add(table22);
		
	}
		
		
		
		float[] widthsDR={0.50f,0.50f,};
		 
		PdfPTable tableot = new PdfPTable(widthsDR);
		tableot.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		tableot.setWidthPercentage(100);
		
		if(bean.getPackageInclusions()!=null){
			PdfPCell p1 =	new PdfPCell(new Paragraph("Package Inclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getPackageInclusions(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p1);
			tableot.addCell(p2);
		}else{
			PdfPCell p1 =	new PdfPCell(new Paragraph("Package Inclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p1);
			tableot.addCell(p2);
		}
		if(bean.getPackageExclusions()!=null){
			PdfPCell p17 =	new PdfPCell(new Paragraph("Package Exclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p27 =	new PdfPCell(new Paragraph(""+bean.getPackageExclusions(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p17);
			tableot.addCell(p27);
		}else{
			PdfPCell p17 =	new PdfPCell(new Paragraph("Package Exclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p27 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p17);
			tableot.addCell(p27);
		}
		if(bean.getAddAdminCharge()!=null){
			PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getAddAdminCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(dd11);
			tableot.addCell(dd12);
		}else{
			PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(dd11);
			tableot.addCell(dd12);
		}
			if(bean.getOtherDetails()!=null){
			PdfPCell p1 =	new PdfPCell(new Paragraph("Other Details  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getOtherDetails(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p1);
			tableot.addCell(p2);
			}else{
				PdfPCell p1 =	new PdfPCell(new Paragraph("Other Details  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				tableot.addCell(p1);
				tableot.addCell(p2);
			}
			if(bean.getImplants()!=null){
			PdfPCell q1 =	new PdfPCell(new Paragraph("Implants(Approximately)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getImplants(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(q1);
			tableot.addCell(q2);
			}else{
				PdfPCell q1 =	new PdfPCell(new Paragraph("Implants(Approximately)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				tableot.addCell(q1);
				tableot.addCell(q2);
			}
			
			PdfPCell q71 =	new PdfPCell(new Paragraph("Estimated Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q72 =	new PdfPCell(new Paragraph(""+bean.getTotalEstimation(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(q71);
			tableot.addCell(q72);
			document.add(tableot);
		
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths1={1.00f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell aa =	new PdfPCell(new Paragraph("NOTE  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aa);
			Paragraph p = new Paragraph("1. Two surgeries done at same sitting with same speciality Doctor.50% will be charged for second surgery (whichever is lower than first surgery package cost)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ab =	new PdfPCell(p);
			ab.disableBorderSide(Rectangle.BOX);
			table1.addCell(ab);
			Paragraph p11 = new Paragraph("2. Package price is applicable starting from the day of surgery (if same day admission) or one day prior to the surgery (if already admitted)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p11.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ac =	new PdfPCell(p11);
			ac.disableBorderSide(Rectangle.BOX);
			table1.addCell(ac);
			Paragraph p12 =	new Paragraph("3. Actual treatment cost is subject to the Patient’s condition and progress during the Hospital’s stay and treatment." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p12.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ad =	new PdfPCell(p12);
			ad.disableBorderSide(Rectangle.BOX);
			table1.addCell(ad);
			Paragraph p13 = new Paragraph("4. In case of surgical complications, package price is not applicable. Treatment cost will be on actual basis. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p13.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ae =	new PdfPCell(p13);
			ae.disableBorderSide(Rectangle.BOX);
			table1.addCell(ae);
			Paragraph p14 = new Paragraph("5. For package cases special high valve drugs, consumables, investigations may be charged in addition to the package." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p14.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell af =	new PdfPCell(p14);
			af.disableBorderSide(Rectangle.BOX);
			table1.addCell(af);
			PdfPCell ag =	new PdfPCell(new Paragraph("6. 100% advance of the package price or the estimated cost of treatment shall be paid at the time of admission by Cash or Credit Card. Cheques will not be accepted." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag.disableBorderSide(Rectangle.BOX);
			table1.addCell(ag);
			PdfPCell ah =	new PdfPCell(new Paragraph("7. Cost of treatment for conditions (e.g. Diabetes, Hypertension) other than for which Patient is admitted, would not be part of surgery cost and will be charged extra." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah.disableBorderSide(Rectangle.BOX);
			table1.addCell(ah);
			PdfPCell ai =	new PdfPCell(new Paragraph("8. All Patients are required to maintain positive cash Balance (Rs. 10000 to Rs. 15000) if applicable that will be refunded as against the final bill at the time of discharge." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai.disableBorderSide(Rectangle.BOX);
			table1.addCell(ai);
			
			PdfPCell aig =	new PdfPCell(new Paragraph("9. Package will not be downgraded at any time during the stay of Patient. Upon the request of the Patient, package can be upgraded at the applicable tariff." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aig.disableBorderSide(Rectangle.BOX);
			table1.addCell(aig);
			
			PdfPCell aiga =	new PdfPCell(new Paragraph("10. In case a refund is applicable to a bill, the Patient will be the sole person who is entitled for the refund. An undertaking letter needs to be produced and submitted to Billing department if a nominee / legal guardian is nominated for the same. The undertaking should be duly signed by the Patient / legal guardian." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aiga.disableBorderSide(Rectangle.BOX);
			table1.addCell(aiga);
			
			PdfPCell aigaa =	new PdfPCell(new Paragraph("11. Refund if any will be made only via Cheques / NEFT." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaa);
			
			PdfPCell aigas =	new PdfPCell(new Paragraph("12. Discharge medication will not be part of the Inpatient treatment cost. Same can be bought separately from Hospital’s retail Pharmacy outlet." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigas.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigas);
			
			PdfPCell aigaD =	new PdfPCell(new Paragraph("13. Double occupancy is not allowed as per Hospital’s policy. In case the Patient is moved to OT/ICU, attenders would be required to vacate the room.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaD.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaD);
			
			PdfPCell aii =	new PdfPCell(new Paragraph("Declaration by the Patient:" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aii.disableBorderSide(Rectangle.BOX);
			table1.addCell(aii);
			PdfPCell aia =	new PdfPCell(new Paragraph("1. I agree to permit Clinical photography / videotaping of the procedure performed on the patient   Yes-----/No------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia.disableBorderSide(Rectangle.BOX);
			table1.addCell(aia);
			PdfPCell aib =	new PdfPCell(new Paragraph("2. I have understood everything explained to me. I guarantee to adhere by the hospital’s schedule of charges against my Patient Medical requirement/consumption & hence take full responsibility of clearing the bill & balance." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib.disableBorderSide(Rectangle.BOX);
			table1.addCell(aib);
			PdfPCell aic =	new PdfPCell(new Paragraph("3. I have been counselled for investigations, treatment and consumables & have given my consent for the same" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic.disableBorderSide(Rectangle.BOX);
			table1.addCell(aic);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			float[] widths2={0.50f,0.50f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Name of the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a21 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a11);
			table2.addCell(a21);
			
			PdfPCell b11 =	new PdfPCell(new Paragraph("Signature of the Patient  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b11);
			table2.addCell(b21);
			
			
			PdfPCell c11 =	new PdfPCell(new Paragraph("Name of the next of kin (Person responsible for payment of Hospital bills)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c11);
			table2.addCell(c21);
			
			PdfPCell a112 =	new PdfPCell(new Paragraph("Relation with the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a112);
			table2.addCell(a212);
			
			PdfPCell b112 =	new PdfPCell(new Paragraph("Signature of the next of kin  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b112);
			table2.addCell(b212);
			
			
			PdfPCell c112=	new PdfPCell(new Paragraph("Name of the Counsellor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c212 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c112);
			table2.addCell(c212);
			
			PdfPCell c113 =	new PdfPCell(new Paragraph("Signature of the Counsellor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c213 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c113);
			table2.addCell(c213);
			
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			float[] widths4={1.00f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell aic1 =	new PdfPCell(new Paragraph("Estimation given is applicable for a limited period of time and is subject to change in case the pricing undergoes a revision" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic1.disableBorderSide(Rectangle.BOX);
			table4.addCell(aic1);
			
			document.add(table4);
		if(bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().toString().startsWith("X0")){
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths5={1.00f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			Paragraph pForm21			=	new Paragraph("INSURANCE TERMS & CONDITIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm21.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm21);
			PdfPCell ab1 =	new PdfPCell(new Paragraph("Dear Sir / Madam," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ab1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ab1);
			
			PdfPCell ac1 =	new PdfPCell(new Paragraph("Please note following terms & conditions for availing cashless insurance facility.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ac1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ac1);
			PdfPCell ad1 =	new PdfPCell(new Paragraph("1. Timing for Preauthorization submission are 8am to 7pm on all days. Preauthorization TAT for insurance processing would be minimum 3-4 hour or more depending on the Insurance company. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ad1);
			PdfPCell ae1 =	new PdfPCell(new Paragraph("2. Following patient details are required by Insurance Company for preauthorization. Unless all the necessary documents are received from patient/ attender preauthorization cannot be processed by the Hospital.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ae1);
			PdfPCell af1 =	new PdfPCell(new Paragraph("3. Claim Form ---- Part A: duly completed by the insured on the prescribed format. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af1.disableBorderSide(Rectangle.BOX);
			table5.addCell(af1);
			PdfPCell ag1 =	new PdfPCell(new Paragraph("4. Claim Form ---- Part B: duly completed and signed by the hospital authorities." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ag1);
			PdfPCell ah1 =	new PdfPCell(new Paragraph("5. Pre-authorization request in original duly signed by the insured and the Hospital." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ah1);
			PdfPCell ai1 =	new PdfPCell(new Paragraph("6. TPA ID card ------ Xerox copy." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ai1);
			
			PdfPCell aii1 =	new PdfPCell(new Paragraph("7. Any other Govt. approved photo ID with address details e.g. Voter ID / Driving License / Aadhar Card." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aii1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aii1);
			PdfPCell aia1 =	new PdfPCell(new Paragraph("8. Employee ID proof – copy in case of corporate employee." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aia1);
			PdfPCell aib1 =	new PdfPCell(new Paragraph("10. Diagnosis supportive investigation reports (Lab/Radiology)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aib1);
			PdfPCell rt =	new PdfPCell(new Paragraph("11. Previous Doctors prescriptions/discharge summary prior to this Hospitalization." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rt.disableBorderSide(Rectangle.BOX);
			table5.addCell(rt);
			
			PdfPCell ty =	new PdfPCell(new Paragraph("12. MLC report for RTA cases." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ty.disableBorderSide(Rectangle.BOX);
			table5.addCell(ty);
			PdfPCell yu =	new PdfPCell(new Paragraph("13. Any other document that the claim processing team/ TPA requests. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			yu.disableBorderSide(Rectangle.BOX);
			table5.addCell(yu);
			PdfPCell ui =	new PdfPCell(new Paragraph("14. 24 hours admission is mandatory for availing cashless facility for any insurance except for day-care procedures approved by IRDA.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ui.disableBorderSide(Rectangle.BOX);
			table5.addCell(ui);
			PdfPCell oo =	new PdfPCell(new Paragraph("15. Room allocation will be based on your policy terms and conditions. In case of room up gradation, differential proportionate charges on final amount will have to be borne by the patient. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			oo.disableBorderSide(Rectangle.BOX);
			table5.addCell(oo);
			PdfPCell pp =	new PdfPCell(new Paragraph("16. In case of a package up gradation as per room category, differential package amount will have to be borne by the Patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			pp.disableBorderSide(Rectangle.BOX);
			table5.addCell(pp);
			PdfPCell ff =	new PdfPCell(new Paragraph("17. Non-medical expenses are not borne by the insurance companies as listed by IRDA including taxes, administrative charges, Food and beverages, consumables, medical record and DMO charges. These expenses will have to be borne by the individual." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ff.disableBorderSide(Rectangle.BOX);
			table5.addCell(ff);
			PdfPCell bb =	new PdfPCell(new Paragraph("18. Please check with your insurance company for any co-payment clause, sublimit on specific procedures as Hospitals is not liable to inform you in this regard. Individual will be responsible for payment as per the clause.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			bb.disableBorderSide(Rectangle.BOX);
			table5.addCell(bb);
			
			PdfPCell gg =	new PdfPCell(new Paragraph("19. The Hospital will process the preauthorization and any query received from the Insurance, however, in case TPA/Insurance approval is denied by your Insurance company, patient will be responsible for payment of Hospital bills." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gg.disableBorderSide(Rectangle.BOX);
			table5.addCell(gg);
			PdfPCell ss =	new PdfPCell(new Paragraph("20. Insurance follow-up for approvals also need to be done from patient end, as Hospital is only facilitating the processing." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ss.disableBorderSide(Rectangle.BOX);
			table5.addCell(ss);
			PdfPCell dd =	new PdfPCell(new Paragraph("21. No discharges will be done on Sunday & Holidays for Insurance Patients." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			dd.disableBorderSide(Rectangle.BOX);
			table5.addCell(dd);
			PdfPCell tt =	new PdfPCell(new Paragraph("22. Final discharge enhancement request if any will be sent between 10am to 2pm only." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tt.disableBorderSide(Rectangle.BOX);
			table5.addCell(tt);
			PdfPCell rr =	new PdfPCell(new Paragraph("23. No find bill will be sent to the TPA’s after 2pm." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rr.disableBorderSide(Rectangle.BOX);
			table5.addCell(rr);
			PdfPCell ww =	new PdfPCell(new Paragraph("For any further details & clarifications contact insurance desk- Extension No: 1047 / 1339 / 1030.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ww.disableBorderSide(Rectangle.BOX);
			table5.addCell(ww);
			document.add(table5);
			
			document.add(new Paragraph("\n"));
			float[] widths6={1.00f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			
			PdfPCell ee =	new PdfPCell(new Paragraph("Received By (Sign & Date):" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(ee);
			PdfPCell qq =	new PdfPCell(new Paragraph("Issued By (Sign & Date): " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(qq);
			document.add(table6);
		}
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths7={1.00f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			
			Paragraph pForm2			=	new Paragraph("ACKNOWLEDGEMENT OF COUNSELLING " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			PdfPCell nn =	new PdfPCell(new Paragraph("I ----------------------- related to Patient name ----------------------- as his/her --------------- hereby declare that I have been given full knowledge of all stated above and that the above statements are accurate to the best of my knowledge. I on behalf of the patient/ self, hereby take the responsibility of closing the bill, as generated during course of the treatment, either by cash or combination of any other modes of payment as applicable to me/ patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn);
			
			PdfPCell nn1 =	new PdfPCell(new Paragraph("Note: This is to inform you that any deposit collected from you will be refunded subject to the receipt of all the confirmed outstanding amounts from Insurance companies and sponsors. This process normally would take anywhere between 60 to 90 days. We process refund cheques bi-monthly (on the 15th and 25th of each month). We request you to kindly take note of the same and thank you for your understanding." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn1.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn1);
			
			PdfPCell MM =	new PdfPCell(new Paragraph(" Patient/Legal Guardian Name-------------------Signature: -------------------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			MM.disableBorderSide(Rectangle.BOX);
			table7.addCell(MM);
			
			
			PdfPCell II =	new PdfPCell(new Paragraph("----------TEAR THIS PART AND SEND TO CASHIER FOR DEPOSIT COLLECTION----------" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			II.disableBorderSide(Rectangle.BOX);
			table7.addCell(II);
			
			PdfPCell jj =	new PdfPCell(new Paragraph("To be filled by IP Admission desk for submission to Cashier with Deposit Amount." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			jj.disableBorderSide(Rectangle.BOX);
			table7.addCell(jj);
			
			PdfPCell gh =	new PdfPCell(new Paragraph("Dear Cashier," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gh.disableBorderSide(Rectangle.BOX);
			table7.addCell(gh);
			
			PdfPCell hj =	new PdfPCell(new Paragraph("Please accept deposit of amount INR------------/- (In Words ------------------------------) in cash/ via credit or debit card from patient name ------------------------Patient Id-------------------- towards admission in Room Number------------, Bed Number ----------------, On floor -------------- On date ----/-----/-----, Time ------ AM/PM." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			hj.disableBorderSide(Rectangle.BOX);
			table7.addCell(hj);
			
			PdfPCell gf =	new PdfPCell(new Paragraph("IP Admission Desk Representative Name, Sign with Date: ----------------, ----------------------, ----/-----/------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gf.disableBorderSide(Rectangle.BOX);
			table7.addCell(gf);
			
			document.add(table7);
			
			session.beginTransaction();
			
			document.close();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean.getSurgicalPkgId();
		//return String.valueOf(indentHeaderId);
	}	
	public Integer printMedicalConselling (MedicalCounsellingTbl bean,HttpServletRequest request) {
		log.info("-----------------printMedicalConselling--------------------");
		System.out.println("-----------------printMedicalConselling----------------------");
		ArrayList<MedicalCounsellingTbl> List = null;
		ArrayList<CounsellingDiagnosisTbl> coundiag = null;
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try{
			String	patientId	=	"";
			String	patientName	=	"";
			PatientDetailsTbl	pat		=	null;
			//pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId());
			
			if(bean.getPatientDetailsTbl()!=null){
				patientId		=		bean.getPatientDetailsTbl().getPatientId();
			}
			pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
			if(pat!=null){
				patientName = util.getPatientFullName(pat);
			}
			
			MedicalCounsellingTbl med = new MedicalCounsellingTbl();
			med = (MedicalCounsellingTbl)util.getObject("MedicalCounsellingTbl", "counsellingId", bean.getCounsellingId().toString(), 0, 0l);
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/MedicalCounselling"+bean.getCounsellingId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();

			float[] widthsHeader={0.30f,0.80f};
			PdfPTable tablehaeder = new PdfPTable(widthsHeader);
			
			tablehaeder.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablehaeder.setWidthPercentage(100);
				Image qrimgH	    =	Image.getInstance(request.getRealPath("/")+"/images/continental_new_logo.png");
				//qrimgH.scaleToFit(80, 70);
				//qrimgH.setAlignment(Image.ALIGN_CENTER);
				qrimgH.setAlignment(Image.LEFT);
				qrimgH.scalePercent(40);
				PdfPCell n11HHImg = new PdfPCell();
				//n11HHImg.setColspan(2);
		    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
		    	//n11HHImg.setFixedHeight(70f);
		    	n11HHImg.addElement(qrimgH);
		    	tablehaeder.addCell(n11HHImg);
			
		    	Paragraph pForm1			=	new Paragraph("FINANCIAL COUNSELLING FORM (MEDICAL COUNSELLING)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			
			//document.add(pForm1);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			//n1M1.setColspan(2);
			n1M1.addElement(pForm1);	
			tablehaeder.addCell(n1M1);

			document.add(tablehaeder);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			
			PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			Date adm= bean.getAdmissionDate();
			String admDate = sdf1.format(adm);
			PdfPCell c1 =	new PdfPCell(new Paragraph("Date of Admission  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			if(bean!=null && bean.getMsCustAcctGrpSpTbl()!=null && bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){
				MsCustAcctGrpSpTbl rate = new MsCustAcctGrpSpTbl();
				rate = (MsCustAcctGrpSpTbl)util.getObject("MsCustAcctGrpSpTbl", "custAcctGrpSpCode", bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), 0, 0l);
				if(rate!=null){
					String rateType = getDescFromId("custAcctGrpSpCode", "custAcctGrpSpDesc", "MsCustAcctGrpSpTbl",  bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode());
					PdfPCell g1 =	new PdfPCell(new Paragraph("Payer Group " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell g2 =	new PdfPCell(new Paragraph(""+rateType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(g1);
					table.addCell(g2);
				}
			}
			if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
				MsCustomerSpTbl custsp = new MsCustomerSpTbl();
				custsp = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", bean.getMsCustomerSpTbl().getCustomerSpCode(), 0, 0l);
				if(custsp!=null){
					String custspType = getDescFromId("customerSpCode", "name1", "MsCustomerSpTbl",  bean.getMsCustomerSpTbl().getCustomerSpCode());
					PdfPCell h1 =	new PdfPCell(new Paragraph("Payer Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell h2 =	new PdfPCell(new Paragraph(""+custspType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(h1);
					table.addCell(h2);
				}
			}
			if(bean.getMasterPayerInsuranceTbl()!=null && bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode()!=null){
				MasterPayerInsuranceTbl payer = new MasterPayerInsuranceTbl();
				payer = (MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode(), 0, 0l);
				if(payer!=null){
					String payerType = getDescFromId("payerInsuranceCode", "payerInsuranceDesc", "MasterPayerInsuranceTbl",  bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode());
					PdfPCell i1 =	new PdfPCell(new Paragraph("Payer SubCategory  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell i2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(i1);
					table.addCell(i2);
				}
			}
			if(bean.getTotalInsured()!=null){
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+bean.getTotalInsured(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}else{
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
			if(med.getMasterRateTypeTblEligible()!=null && med.getMasterRateTypeTblEligible().getRateTypeDesc()!=null){
				PdfPCell f15 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f25 =	new PdfPCell(new Paragraph(""+med.getMasterRateTypeTblEligible().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f15);
				table.addCell(f25);
			}else{
				PdfPCell f15 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f25 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f15);
				table.addCell(f25);
			}
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Room Opted  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph(""+med.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(f1);
			table.addCell(f2);
			
			if(bean.getMasterRateTypeTblUpgrade()!=null && bean.getMasterRateTypeTblUpgrade().getRateTypeId()!=null){
				PdfPCell f18 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f28 =	new PdfPCell(new Paragraph(""+med.getMasterRateTypeTblUpgrade().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f18);
				table.addCell(f28);
			}	else{
				
				PdfPCell f18 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f28 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f18);
				table.addCell(f28);
			}
			PdfPCell e1 =	new PdfPCell(new Paragraph("Estimated Days of Hospital Stay  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getEstimationProvided(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
			
			PdfPCell k1 =	new PdfPCell(new Paragraph("Room Rent(per day)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph(""+bean.getRoomRent(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k1);
			table.addCell(k2);
		
			
			if(bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null){
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				dept = (MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", bean.getMasterDepartmentTbl().getDeptId().toString(), 0, 0l);
				if(dept!=null){
					String deptType = getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",  bean.getMasterDepartmentTbl().getDeptId().toString());
				PdfPCell d1 =	new PdfPCell(new Paragraph("Speciality  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d2 =	new PdfPCell(new Paragraph(""+deptType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d1);
				table.addCell(d2);
				}
			}
			
			if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
				EmpDetailsTbl emp = new EmpDetailsTbl();
				emp = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", bean.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
				if(emp!=null){
					String empType = getDescFromId("employeeId", "firstName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
					String empTypesur = getDescFromId("employeeId", "lastName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
					PdfPCell d1 =	new PdfPCell(new Paragraph("Admitting Doctor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell d2 =	new PdfPCell(new Paragraph("Dr"+" "+empType+" "+empTypesur,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(d1);
					table.addCell(d2);
				}
			}
			
			if(bean.getDepositRequested()!=null){
			PdfPCell z1 =	new PdfPCell(new Paragraph("Deposit Requested  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell z2 =	new PdfPCell(new Paragraph(""+bean.getDepositRequested(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(z1);
			table.addCell(z2);
			}else{
				PdfPCell z1 =	new PdfPCell(new Paragraph("Deposit Requested  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell z2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(z1);
				table.addCell(z2);
			}
				
			
			Date coun= bean.getCounsellingDate();
			String counDate = sdf1.format(coun);
			PdfPCell t1 =	new PdfPCell(new Paragraph("Counselled on  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell t2 =	new PdfPCell(new Paragraph(""+counDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(t1);
			table.addCell(t2);
			
			PdfPCell u1 =	new PdfPCell(new Paragraph("Counselled By  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell u2 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(u1);
			table.addCell(u2);
			
			
			PdfPCell m1 =	new PdfPCell(new Paragraph("Drugs & Consumables  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell m2 =	new PdfPCell(new Paragraph(""+bean.getDrugs(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(m1);
			table.addCell(m2);
			
			PdfPCell n1 =	new PdfPCell(new Paragraph("Bedside Procedures " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell n2 =	new PdfPCell(new Paragraph(""+bean.getBedProcedures(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(n1);
			table.addCell(n2);
			
			PdfPCell o1 =	new PdfPCell(new Paragraph("Blood & Blood Product  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell o2 =	new PdfPCell(new Paragraph(""+bean.getBloodProduct(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(o1);
			table.addCell(o2);
			
			if(bean.getIcuactuals()!=null && !bean.getIcuactuals().equals("")){
				
				PdfPCell p1 =	new PdfPCell(new Paragraph("ICU & Other charges(if Applicable)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getIcuactuals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p1);
				table.addCell(p2);
			}else if(bean.getIcuRate()!=null){
				PdfPCell p11 =	new PdfPCell(new Paragraph("ICU & Other charges(Days*cost)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p21 =	new PdfPCell(new Paragraph(""+bean.getIcuTotal()+"("+bean.getIcuDays()+"*"+bean.getIcuRate()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p11);
				table.addCell(p21);
				
			}else{
				PdfPCell p11 =	new PdfPCell(new Paragraph("ICU & Other charges(Days*cost)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p11);
				table.addCell(p21);
			}
			if(bean.getInvestigationsactuals()!=null && !bean.getInvestigationsactuals().equals("")){
				PdfPCell q1 =	new PdfPCell(new Paragraph("Investigations 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getInvestigationsactuals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q1);
				table.addCell(q2);
			}else if(bean.getInvestigationRate()!=null){
				PdfPCell q11 =	new PdfPCell(new Paragraph("Investigations(Days*cost) 	 " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q21 =	new PdfPCell(new Paragraph(""+bean.getInvestigationTotal()+"("+bean.getInvestigationDays()+"*"+bean.getInvestigationRate()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q11);
				table.addCell(q21);
			}else {
				PdfPCell q11 =	new PdfPCell(new Paragraph("Investigations(Days*cost) 	 " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q11);
				table.addCell(q21);
			}
			if(bean.getDocFeeTotal()!=null && !bean.getDocFeeTotal().equals("") ){
				PdfPCell r1 =	new PdfPCell(new Paragraph("Doctor fees(Daily Doctor Visit + Visiting Consultant) 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell r2 =	new PdfPCell(new Paragraph(""+bean.getDocFeeTotal()+"("+bean.getDocDays()+"*"+bean.getDocFee()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(r1);
				table.addCell(r2);
				
			}else{
				PdfPCell q1 =	new PdfPCell(new Paragraph("Doctor fees(Daily Doctor Visit + Visiting Consultant) 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getConsultFee(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q1);
				table.addCell(q2);
			}
			if(bean.getDmoFeeTotal()!=null){
				PdfPCell dd11 =	new PdfPCell(new Paragraph("DMO Charges(Days*cost) 	 " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getDmoFeeTotal()+"("+bean.getDmoDays()+"*"+bean.getDmoFee()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}else{
				PdfPCell dd11 =	new PdfPCell(new Paragraph("DMO Charges" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}
			if(bean.getAddAdminCharge()!=null){
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getAddAdminCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}else{
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}
			document.add(table);
			coundiag = (ArrayList<CounsellingDiagnosisTbl>) session.createQuery("from CounsellingDiagnosisTbl p where p.medicalCounsellingTbl.counsellingId='"+bean.getCounsellingId()+"'").list();
			if(coundiag!=null && coundiag.size()>0){
				
			float[] widthsDR={0.50f,0.50f};
			 
			PdfPTable table15 = new PdfPTable(widthsDR);
			table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table15.setWidthPercentage(100);
			
			PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d16.disableBorderSide(Rectangle.RIGHT);
			
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Diagnosis Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			d22.enableBorderSide(Rectangle.RIGHT);
			
			/*PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d3.enableBorderSide(Rectangle.RIGHT);*/
			
			table15.addCell(d16);
			table15.addCell(d22);
			//table15.addCell(d3);
			
			document.add(table15);
	
			float[] widthsDR1={0.50f,0.50f};
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			int sNo=0;
			Double price=0.00;
			String matDesc="";
			
				for (CounsellingDiagnosisTbl services : coundiag) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e10.disableBorderSide(Rectangle.RIGHT);
					e10.disableBorderSide(Rectangle.RIGHT);
					table22.addCell(e10);
					//material Id
					
					//material description
					matDesc = "";
					if(services!=null){
						if(services.getMasterIcdCodesTbl()!= null && !services.getMasterIcdCodesTbl().getIcdCodeId().equals("")){
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
						
					}
					PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e111.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e111);
					// Requested qty
					/*price = (double) 0.00;
					if(services.getPrice()!=null && !services.getPrice().equals("")){
						price = services.getPrice();
					}else{
						price = services.getPrice();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e15.disableBorderSide(Rectangle.BOX);
					e15.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e15);*/
				}
			
			document.add(table22);
		}
			float[] widthses={0.50f,0.50f};
			PdfPTable tablees = new PdfPTable(widthses);
			tablees.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablees.setWidthPercentage(100);
			PdfPCell s1e =	new PdfPCell(new Paragraph("Estimated Amount 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell s2e =	new PdfPCell(new Paragraph(""+bean.getEstimatedAmount(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tablees.addCell(s1e);
			tablees.addCell(s2e);
			
			document.add(tablees);
			
			
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths1={1.00f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell aa =	new PdfPCell(new Paragraph("NOTE  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aa);
			PdfPCell ab =	new PdfPCell(new Paragraph("1. Treating doctor fee subject to room category (Visit by consultant other than treating consultant would be charged extra as per the subject to Room Category).  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ab.disableBorderSide(Rectangle.BOX);
			table1.addCell(ab);
			
			PdfPCell ac =	new PdfPCell(new Paragraph("2. For package Patients stay exceeding the number of days stipulated in the package will be charged on actual.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ac.disableBorderSide(Rectangle.BOX);
			table1.addCell(ac);
			PdfPCell ad =	new PdfPCell(new Paragraph("3. For Non Package Patients (Medical management) room rent will be charged as per actuals stay. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad.disableBorderSide(Rectangle.BOX);
			table1.addCell(ad);
			PdfPCell ae =	new PdfPCell(new Paragraph("4.100% advance of the estimated cost of treatment shall be paid at the time of admission by Cash, Credit Card, NEFT.No, cheques will be entertained.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae.disableBorderSide(Rectangle.BOX);
			table1.addCell(ae);
			PdfPCell af =	new PdfPCell(new Paragraph("5. All Patients are required to maintain positive cash Balance (Rs. 10000 to Rs. 15000) if applicable that will be refunded against the final bill at the time of discharge. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af.disableBorderSide(Rectangle.BOX);
			table1.addCell(af);
			PdfPCell ag =	new PdfPCell(new Paragraph("6. In case a refund is applicable to a bill, the patient will be the sole person who is entitled for the refund. An undertaking letter needs to be produced and submitted to the Billing department if a nominee / legal guardian is nominated for the same. The undertaking should be duly signed by the Patient / legal guardian." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag.disableBorderSide(Rectangle.BOX);
			table1.addCell(ag);
			PdfPCell ah =	new PdfPCell(new Paragraph("7. Refunds if any will be made only via Cheques / NEFT." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah.disableBorderSide(Rectangle.BOX);
			table1.addCell(ah);
			PdfPCell ai =	new PdfPCell(new Paragraph("8. Discharge medication will not be a part of the Inpatient treatment cost. Same can be bought separately from Hospital’s retail Pharmacy outlet. Double occupancy is not allowed as per Hospital’s policy. In case the Patient is moved to OT/ICU, attenders would be required to vacate the room." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai.disableBorderSide(Rectangle.BOX);
			table1.addCell(ai);
			
			PdfPCell aii =	new PdfPCell(new Paragraph("Declaration by the Patient:" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aii.disableBorderSide(Rectangle.BOX);
			table1.addCell(aii);
			PdfPCell aia =	new PdfPCell(new Paragraph("1. I agree to permit Clinical photography / videotaping of the procedure performed on the patient   Yes-----/No------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia.disableBorderSide(Rectangle.BOX);
			table1.addCell(aia);
			PdfPCell aib =	new PdfPCell(new Paragraph("2. I have understood everything explained to me. I guarantee to adhere by the hospital’s schedule of charges against my Patient Medical requirement/consumption & hence take full responsibility of clearing the bill & balance." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib.disableBorderSide(Rectangle.BOX);
			table1.addCell(aib);
			PdfPCell aic =	new PdfPCell(new Paragraph("3. I have been counselled for investigations, treatment and consumables & have given my consent for the same" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic.disableBorderSide(Rectangle.BOX);
			table1.addCell(aic);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			float[] widths2={0.50f,0.50f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Name of the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a21 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a11);
			table2.addCell(a21);
			
			PdfPCell b11 =	new PdfPCell(new Paragraph("Signature of the Patient  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b11);
			table2.addCell(b21);
			
			
			PdfPCell c11 =	new PdfPCell(new Paragraph("Name of the next of kin (Person responsible for payment of Hospital bills)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c11);
			table2.addCell(c21);
			
			PdfPCell a112 =	new PdfPCell(new Paragraph("Relation with the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a112);
			table2.addCell(a212);
			
			PdfPCell b112 =	new PdfPCell(new Paragraph("Signature of the next of kin  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b112);
			table2.addCell(b212);
			
			
			PdfPCell c112=	new PdfPCell(new Paragraph("Name of the Counsellor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c212 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c112);
			table2.addCell(c212);
			
			PdfPCell c113 =	new PdfPCell(new Paragraph("Signature of the Counsellor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c213 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c113);
			table2.addCell(c213);
			
			document.add(table2);
		
			document.add(new Paragraph("\n"));
			float[] widths4={1.00f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell aic1 =	new PdfPCell(new Paragraph("*Estimation given is applicable for a limited period of time and is subject to change in case the pricing undergoes a revision" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic1.disableBorderSide(Rectangle.BOX);
			table4.addCell(aic1);
			
			document.add(table4);
		if(bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().toString().startsWith("X0")){
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths5={1.00f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			Paragraph pForm21			=	new Paragraph("INSURANCE TERMS & CONDITIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm21.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm21);
			
			PdfPCell ab1 =	new PdfPCell(new Paragraph("Dear Sir / Madam," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ab1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ab1);
			
			PdfPCell ac1 =	new PdfPCell(new Paragraph("Please note following terms & conditions for availing cashless insurance facility.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ac1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ac1);
			PdfPCell ad1 =	new PdfPCell(new Paragraph("1. Timing for Preauthorization submission are 8am to 7pm on all days. Preauthorization TAT for insurance processing would be minimum 3-4 hour or more depending on the Insurance company. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ad1);
			PdfPCell ae1 =	new PdfPCell(new Paragraph("2. Following patient details are required by Insurance Company for preauthorization. Unless all the necessary documents are received from patient/ attender preauthorization cannot be processed by the Hospital.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ae1);
			PdfPCell af1 =	new PdfPCell(new Paragraph("3. Claim Form ---- Part A: duly completed by the insured on the prescribed format. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af1.disableBorderSide(Rectangle.BOX);
			table5.addCell(af1);
			PdfPCell ag1 =	new PdfPCell(new Paragraph("4. Claim Form ---- Part B: duly completed and signed by the hospital authorities." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ag1);
			PdfPCell ah1 =	new PdfPCell(new Paragraph("5. Pre-authorization request in original duly signed by the insured and the Hospital." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ah1);
			PdfPCell ai1 =	new PdfPCell(new Paragraph("6. TPA ID card ------ Xerox copy." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ai1);
			
			PdfPCell aii1 =	new PdfPCell(new Paragraph("7. Any other Govt. approved photo ID with address details e.g. Voter ID / Driving License / Aadhar Card." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aii1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aii1);
			PdfPCell aia1 =	new PdfPCell(new Paragraph("8. Employee ID proof – copy in case of corporate employee." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aia1);
			PdfPCell aib1 =	new PdfPCell(new Paragraph("10. Diagnosis supportive investigation reports (Lab/Radiology)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aib1);
			PdfPCell rt =	new PdfPCell(new Paragraph("11. Previous Doctors prescriptions/discharge summary prior to this Hospitalization." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rt.disableBorderSide(Rectangle.BOX);
			table5.addCell(rt);
			
			PdfPCell ty =	new PdfPCell(new Paragraph("12. MLC report for RTA cases." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ty.disableBorderSide(Rectangle.BOX);
			table5.addCell(ty);
			PdfPCell yu =	new PdfPCell(new Paragraph("13. Any other document that the claim processing team/ TPA requests. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			yu.disableBorderSide(Rectangle.BOX);
			table5.addCell(yu);
			PdfPCell ui =	new PdfPCell(new Paragraph("14. 24 hours admission is mandatory for availing cashless facility for any insurance except for day-care procedures approved by IRDA.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ui.disableBorderSide(Rectangle.BOX);
			table5.addCell(ui);
			PdfPCell oo =	new PdfPCell(new Paragraph("15. Room allocation will be based on your policy terms and conditions. In case of room upgrade, differential proportionate charges on final amount will have to be borne by the patient. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			oo.disableBorderSide(Rectangle.BOX);
			table5.addCell(oo);
			PdfPCell pp =	new PdfPCell(new Paragraph("16. In case of a package up gradation as per room category, differential package amount will have to be borne by the Patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			pp.disableBorderSide(Rectangle.BOX);
			table5.addCell(pp);
			PdfPCell ff =	new PdfPCell(new Paragraph("17. Non-medical expenses are not borne by the insurance companies as listed by IRDA including taxes, administrative charges, Food and beverages, consumables, medical record and DMO charges. These expenses will have to be borne by the individual." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ff.disableBorderSide(Rectangle.BOX);
			table5.addCell(ff);
			PdfPCell bb =	new PdfPCell(new Paragraph("18. Please check with your insurance company for any co-payment clause, sublimit on specific procedures as Hospitals is not liable to inform you in this regard. Individual will be responsible for payment as per the clause.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			bb.disableBorderSide(Rectangle.BOX);
			table5.addCell(bb);
			
			PdfPCell gg =	new PdfPCell(new Paragraph("19. The Hospital will process the preauthorization and any query received from the Insurance, however, in case TPA/Insurance approval is denied by your Insurance company, patient will be responsible for payment of Hospital bills." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gg.disableBorderSide(Rectangle.BOX);
			table5.addCell(gg);
			PdfPCell ss =	new PdfPCell(new Paragraph("20. Insurance follow-up for approvals also need to be done from patient end, as Hospital is only facilitating the processing." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ss.disableBorderSide(Rectangle.BOX);
			table5.addCell(ss);
			PdfPCell dd =	new PdfPCell(new Paragraph("21. No discharges will be done on Sunday & Holidays for Insurance Patients." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			dd.disableBorderSide(Rectangle.BOX);
			table5.addCell(dd);
			PdfPCell tt =	new PdfPCell(new Paragraph("22. Final discharge enhancement request if any will be sent between 10am to 2pm only." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tt.disableBorderSide(Rectangle.BOX);
			table5.addCell(tt);
			PdfPCell rr =	new PdfPCell(new Paragraph("23. No find bill will be sent to the TPA’s after 2pm." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rr.disableBorderSide(Rectangle.BOX);
			table5.addCell(rr);
			PdfPCell ww =	new PdfPCell(new Paragraph("For any further details & clarifications contact insurance desk- Extension No: 1047 / 1339 / 1030.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ww.disableBorderSide(Rectangle.BOX);
			table5.addCell(ww);
			document.add(table5);
			
			document.add(new Paragraph("\n"));
			float[] widths6={1.00f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			
			PdfPCell ee =	new PdfPCell(new Paragraph("Received By (Sign & Date):" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(ee);
			PdfPCell qq =	new PdfPCell(new Paragraph("Issued By (Sign & Date): " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(qq);
			document.add(table6);
		}
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths7={1.00f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			
			Paragraph pForm2			=	new Paragraph("ACKNOWLEDGEMENT OF COUNSELLING " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPCell nn =	new PdfPCell(new Paragraph("I ----------------------- related to Patient name ----------------------- as his/her --------------- hereby declare that I have been given full knowledge of all stated above and that the above statements are accurate to the best of my knowledge. I on behalf of the patient/ self, hereby take the responsibility of closing the bill, as generated during course of the treatment, either by cash or combination of any other modes of payment as applicable to me/ patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn);
			
			PdfPCell nn1 =	new PdfPCell(new Paragraph("Note: This is to inform you that any deposit collected from you will be refunded subject to the receipt of all the confirmed outstanding amounts from Insurance companies and sponsors. This process normally would take anywhere between 60 to 90 days. We process refund cheques bi-monthly (on the 15th and 25th of each month). We request you to kindly take note of the same and thank you for your understanding." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn1.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn1);
			
			PdfPCell MM =	new PdfPCell(new Paragraph(" Patient/Legal Guardian Name------------------- Signature: -------------------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			MM.disableBorderSide(Rectangle.BOX);
			table7.addCell(MM);
			
			
			PdfPCell II =	new PdfPCell(new Paragraph("----------TEAR THIS PART AND SEND TO CASHIER FOR DEPOSIT COLLECTION----------" ,
					FontFactory.getFont(FontFactory.TIMES_ITALIC,10,Font.NORMAL,Color.BLACK)));
			II.disableBorderSide(Rectangle.BOX);
			table7.addCell(II);
			
			PdfPCell jj =	new PdfPCell(new Paragraph("To be filled by IP Admission desk for submission to Cashier with Deposit Amount." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			jj.disableBorderSide(Rectangle.BOX);
			table7.addCell(jj);
			
			PdfPCell gh =	new PdfPCell(new Paragraph("Dear Cashier," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gh.disableBorderSide(Rectangle.BOX);
			table7.addCell(gh);
			
			PdfPCell hj =	new PdfPCell(new Paragraph("Please accept deposit of amount INR------------/- (In Words ------------------------------) in cash/ via credit or debit card from patient name ------------------------Patient Id-------------------- towards admission in Room Number------------, Bed Number ----------------, On floor -------------- On date ----/-----/-----, Time ------ AM/PM." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			hj.disableBorderSide(Rectangle.BOX);
			table7.addCell(hj);
			
			PdfPCell gf =	new PdfPCell(new Paragraph("IP Admission Desk Representative Name, Sign with Date: ----------------, ----------------------, ----/-----/------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gf.disableBorderSide(Rectangle.BOX);
			table7.addCell(gf);
			
			document.add(table7);
			
			session.beginTransaction();
			
			document.close();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean.getCounsellingId();
		//return String.valueOf(indentHeaderId);
	}	
	public Integer printNonSurgicalConselling (SurgicalNonPackageTbl bean,HttpServletRequest request) {
		log.info("-----------------printNonSurgicalConselling--------------------");
		System.out.println("-----------------printNonSurgicalConselling----------------------");
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try{
			String	patientId	=	"";
			String	patientName	=	"";
			PatientDetailsTbl	pat		=	new PatientDetailsTbl() ;
			ArrayList<CounsellingDiagnosisTbl> coundiag = null;
			ArrayList<CounsellingProceduresTbl> counproc = null;
			//pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId());
			
			
			SurgicalNonPackageTbl nonsur = new SurgicalNonPackageTbl();
			nonsur = (SurgicalNonPackageTbl)util.getObject("SurgicalNonPackageTbl", "surgicalNonPkgId", bean.getSurgicalNonPkgId().toString(), 0, 0l);
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/NonSurgicalCounselling"+bean.getSurgicalNonPkgId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();

			float[] widthsHeader={0.30f,0.80f};
			PdfPTable tablehaeder = new PdfPTable(widthsHeader);
			
			tablehaeder.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablehaeder.setWidthPercentage(100);
				Image qrimgH	    =	Image.getInstance(request.getRealPath("/")+"/images/continental_new_logo.png");
				//qrimgH.scaleToFit(80, 70);
				//qrimgH.setAlignment(Image.ALIGN_CENTER);
				qrimgH.setAlignment(Image.LEFT);
				qrimgH.scalePercent(40);
				PdfPCell n11HHImg = new PdfPCell();
				//n11HHImg.setColspan(2);
		    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
		    	//n11HHImg.setFixedHeight(70f);
		    	n11HHImg.addElement(qrimgH);
		    	tablehaeder.addCell(n11HHImg);
			
		    	Paragraph pForm1			=	new Paragraph("FINANCIAL COUNSELLING FORM (SURGICAL PROCEDURES-WITHOUT PACKAGE)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			
			//document.add(pForm1);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			//n1M1.setColspan(2);
			n1M1.addElement(pForm1);	
			tablehaeder.addCell(n1M1);

			document.add(tablehaeder);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
					patientId		=		bean.getPatientDetailsTbl().getPatientId();
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
				
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
			}else{
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);	
			}
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
				if(pat!=null){
					patientName = util.getPatientFullName(pat);
				}
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}else{
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}
			Date Dat = bean.getAdmissionDate();
			String admDate = sdf1.format(Dat);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Date of Admission  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			if(bean!=null && bean.getMsCustAcctGrpSpTbl()!=null && bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){
				MsCustAcctGrpSpTbl rate = new MsCustAcctGrpSpTbl();
				rate = (MsCustAcctGrpSpTbl)util.getObject("MsCustAcctGrpSpTbl", "custAcctGrpSpCode", bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), 0, 0l);
				if(rate!=null){
					String rateType = getDescFromId("custAcctGrpSpCode", "custAcctGrpSpDesc", "MsCustAcctGrpSpTbl",  bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode());
					PdfPCell g1 =	new PdfPCell(new Paragraph("Rate Type  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell g2 =	new PdfPCell(new Paragraph(""+rateType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(g1);
					table.addCell(g2);
				}
			}
			if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
				MsCustomerSpTbl custsp = new MsCustomerSpTbl();
				custsp = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", bean.getMsCustomerSpTbl().getCustomerSpCode(), 0, 0l);
				if(custsp!=null){
					String custspType = getDescFromId("customerSpCode", "name1", "MsCustomerSpTbl",  bean.getMsCustomerSpTbl().getCustomerSpCode());
					PdfPCell h1 =	new PdfPCell(new Paragraph("Payer Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell h2 =	new PdfPCell(new Paragraph(""+custspType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(h1);
					table.addCell(h2);
				}
			}
			if(bean.getMasterPayerInsuranceTbl()!=null && bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode()!=null){
				MasterPayerInsuranceTbl payer = new MasterPayerInsuranceTbl();
				payer = (MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode(), 0, 0l);
				if(payer!=null){
					String payerType = getDescFromId("payerInsuranceCode", "payerInsuranceDesc", "MasterPayerInsuranceTbl",  bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode());
					PdfPCell i1 =	new PdfPCell(new Paragraph("Payer Sub Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell i2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(i1);
					table.addCell(i2);
				}
			}
			if(bean.getTotalInsured()!=null){
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+bean.getTotalInsured(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}else{
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
//		if(bean.getMasterRateTypeTblByRateTypeIdEligible()!=null && bean.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeId()!=null){
//			PdfPCell e1 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table.addCell(e1);
//			table.addCell(e2);
//		}else{
//			PdfPCell e1 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell e2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table.addCell(e1);
//			table.addCell(e2);
//		}
			//Added By Ashok
			if (nonsur!=null && nonsur.getMasterRateTypeTblByRateTypeIdEligible() != null && nonsur.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeId() != null) {
			    
			    String rateTypeDesc = (nonsur.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeDesc() != null) ? nonsur.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeDesc() 
			                          : "";
			    
			    PdfPCell e1 = new PdfPCell(new Paragraph("Room Eligible", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			    PdfPCell e2 = new PdfPCell(new Paragraph(rateTypeDesc, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			    table.addCell(e1);
			    table.addCell(e2);
			} else {
			    PdfPCell e1 = new PdfPCell(new Paragraph("Room Eligible", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			    PdfPCell e2 = new PdfPCell(new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			    table.addCell(e1);
			    table.addCell(e2);
			}
	

			PdfPCell f1 =	new PdfPCell(new Paragraph("Room Opted  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph(""+nonsur.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(f1);
			table.addCell(f2);
			
//			if(bean.getMasterRateTypeTblByRateTypeIdUpgrade()!=null && bean.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeId()!=null){
//				PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//				PdfPCell d82 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//				table.addCell(d81);
//				table.addCell(d82);
//				}else{
//					PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//					PdfPCell d82 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//					table.addCell(d81);
//					table.addCell(d82);
//				}
			
			
			if (nonsur!=null && nonsur.getMasterRateTypeTblByRateTypeIdUpgrade() != null && nonsur.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeId() != null) {
			    
			    String rateTypeDescUpgrade = (nonsur.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeDesc() != null) ? nonsur.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeDesc() 
			                                 : "";
			    PdfPCell d81 = new PdfPCell(new Paragraph("Room Upgraded", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			    PdfPCell d82 = new PdfPCell(new Paragraph(rateTypeDescUpgrade, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			    table.addCell(d81);
			    table.addCell(d82);
			} else {
			    PdfPCell d81 = new PdfPCell(new Paragraph("Room Upgraded", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			    PdfPCell d82 = new PdfPCell(new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			    table.addCell(d81);
			    table.addCell(d82);
			}

			
			PdfPCell k1 =	new PdfPCell(new Paragraph("Room Rent  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph(""+bean.getRoomRent(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k1);
			table.addCell(k2);
			
			PdfPCell e1 =	new PdfPCell(new Paragraph("Estimated Days of Hospital Stay  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getEstimatedDays(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
		
			
			if(bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null){
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				dept = (MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", bean.getMasterDepartmentTbl().getDeptId().toString(), 0, 0l);
				if(dept!=null){
					String deptType = getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",  bean.getMasterDepartmentTbl().getDeptId().toString());
				PdfPCell d1 =	new PdfPCell(new Paragraph("Speciality  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d2 =	new PdfPCell(new Paragraph(""+deptType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d1);
				table.addCell(d2);
				}
			}
			
			if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
				EmpDetailsTbl emp =new EmpDetailsTbl();
				emp =  (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId",bean.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
				String empTypesur = getDescFromId("employeeId", "lastName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
				if(emp!=null){
					String empType = getDescFromId("employeeId", "firstName", "EmpDetailsTbl", bean.getEmpDetailsTbl().getEmployeeId().toString());
			PdfPCell d1 =	new PdfPCell(new Paragraph("Admitting Doctor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new Paragraph("Dr"+" "+empType+" "+empTypesur,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d1);
			table.addCell(d2);
			}
		}
			PdfPCell m18 =	new PdfPCell(new Paragraph("Doctor Fee " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell m28 =	new PdfPCell(new Paragraph(""+bean.getConsultationFee(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(m18);
			table.addCell(m28);
			if(bean.getAddAdminCharge()!=null){
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getAddAdminCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}else{
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}
			document.add(table);
			
			
			coundiag = (ArrayList<CounsellingDiagnosisTbl>) session.createQuery("from CounsellingDiagnosisTbl p where p.surgicalNonPackageTbl.surgicalNonPkgId='"+bean.getSurgicalNonPkgId()+"'").list();
			if(coundiag!=null && coundiag.size()>0){
				float[] widthsDR={0.50f,0.50f};
				 
				PdfPTable table15 = new PdfPTable(widthsDR);
				table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table15.setWidthPercentage(100);
				
				PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				//d16.disableBorderSide(Rectangle.BOX);
				d16.disableBorderSide(Rectangle.RIGHT);
				
				
				PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Diagnosis Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				d22.enableBorderSide(Rectangle.RIGHT);
				
				/*PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				//d3.disableBorderSide(Rectangle.BOX);
				d16.enableBorderSide(Rectangle.RIGHT);*/
				
				table15.addCell(d16);
				table15.addCell(d22);
				//table15.addCell(d3);
				
				document.add(table15);
				
				float[] widthsDR1={0.50f,0.50f};
				PdfPTable table22 = new PdfPTable(widthsDR1);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				int sNo=0;
				Double price=0.00;
				String matDesc="";
				
				
				
					for (CounsellingDiagnosisTbl services : coundiag) {
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						//e10.disableBorderSide(Rectangle.BOX);
						d16.disableBorderSide(Rectangle.RIGHT);
						table22.addCell(e10);
						//material Id
						
						//material description
						matDesc = "";
						if(services!=null){
							if(services.getMasterIcdCodesTbl()!= null && !services.getMasterIcdCodesTbl().getIcdCodeId().equals("")){
								matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
							}else{
								matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
							}
							
						}
						PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e111.enableBorderSide(Rectangle.RIGHT);
						table22.addCell(e111);
						// Requested qty
						/*price = (double) 0.00;
						if(services.getPrice()!=null && !services.getPrice().equals("")){
							price = services.getPrice();
						}else{
							price = services.getPrice();
						}
						PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						//e15.disableBorderSide(Rectangle.BOX);
						d16.enableBorderSide(Rectangle.RIGHT);
						table22.addCell(e15);*/
					}
				
				document.add(table22);
				
			}
			

			counproc = (ArrayList<CounsellingProceduresTbl>) session.createQuery("from CounsellingProceduresTbl p where p.surgicalNonPackageTbl.surgicalNonPkgId='"+bean.getSurgicalNonPkgId()+"'").list();
		if(counproc!=null && counproc.size()>0){
			float[] widthsDR={0.10f,0.70f,0.20f};
			 
			PdfPTable table15 = new PdfPTable(widthsDR);
			table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table15.setWidthPercentage(100);
			
			PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			//d16.disableBorderSide(Rectangle.BOX);
			d16.enableBorderSide(Rectangle.LEFT);
			
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Procedure/Surgery ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			d22.disableBorderSide(Rectangle.BOX);
			
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			//d3.disableBorderSide(Rectangle.BOX);
			d16.enableBorderSide(Rectangle.RIGHT);
			
			table15.addCell(d16);
			table15.addCell(d22);
			table15.addCell(d3);
			
			document.add(table15);
			
			float[] widthsDR1={0.10f,0.70f,0.20f};
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			int sNo=0;
			Double price=0.00;
			String matDesc="";
			
			
			
				for (CounsellingProceduresTbl surgery : counproc) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e10.disableBorderSide(Rectangle.BOX);
					d16.enableBorderSide(Rectangle.LEFT);
					table22.addCell(e10);
					//material Id
					
					//material description
					matDesc = "";
					if(surgery!=null){
						if(surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!= null && !surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
							matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}else{
							matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						
					}
					PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e111.disableBorderSide(Rectangle.BOX);
					table22.addCell(e111);
					// Requested qty
					price = (double) 0.00;
					if(surgery.getPrice()!=null && !surgery.getPrice().equals("")){
						price = surgery.getPrice();
					}else{
						price = surgery.getPrice();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e15.disableBorderSide(Rectangle.BOX);
					d16.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e15);
				}
			
			document.add(table22);
			
		}

			
		float[] widths1t={0.50f,0.50f};
		PdfPTable table1t = new PdfPTable(widths1t);
		table1t.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1t.setWidthPercentage(100);
		
//			PdfPCell m1 =	new PdfPCell(new Paragraph("ICU Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell m2 =	new PdfPCell(new Paragraph(""+bean.getIcuCharges(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(m1);
//			table1t.addCell(m2);
		
		PdfPCell m1 = new PdfPCell(new Paragraph("ICU Charges ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
		String icuCharges = (bean.getIcuCharges() != null) ? bean.getIcuCharges().toString() : "";
		PdfPCell m2 = new PdfPCell(new Paragraph(icuCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));

		table1t.addCell(m1);
		table1t.addCell(m2);

			
			PdfPCell n1 =	new PdfPCell(new Paragraph("Pharmacy & Consumables  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell n2 =	new PdfPCell(new Paragraph(""+bean.getConsumables(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(n1);
			table1t.addCell(n2);
			
			PdfPCell o1 =	new PdfPCell(new Paragraph("Investigations  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell o2 =	new PdfPCell(new Paragraph(""+bean.getInvestigations(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(o1);
			table1t.addCell(o2);
			
			PdfPCell p1 =	new PdfPCell(new Paragraph("Consultation & DMO Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getDmoCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(p1);
			table1t.addCell(p2);
			
//			PdfPCell q1 =	new PdfPCell(new Paragraph("Cross Consultations  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(q1);
//			table1t.addCell(q2);
			
			PdfPCell q1 = new PdfPCell(new Paragraph("Cross Consultations ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String crossConsult = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell q2 = new PdfPCell(new Paragraph(crossConsult, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));

			table1t.addCell(q1);
			table1t.addCell(q2);

			PdfPCell r1 =	new PdfPCell(new Paragraph("Bed side procedures & Blood products " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell r2 =	new PdfPCell(new Paragraph(""+bean.getBedProcedures(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(r1);
			table1t.addCell(r2);
			
//			PdfPCell s1 =	new PdfPCell(new Paragraph("OT Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell s2 =	new PdfPCell(new Paragraph(""+bean.getOtCharges(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(s1);
//			table1t.addCell(s2);
			PdfPCell s1 = new PdfPCell(new Paragraph("OT Charges ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String otCharges = (bean.getOtCharges() != null) ? bean.getOtCharges().toString() : "";
			PdfPCell s2 = new PdfPCell(new Paragraph(otCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));

			table1t.addCell(s1);
			table1t.addCell(s2);

			
//			PdfPCell t1 =	new PdfPCell(new Paragraph("Surgeon1  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell t2 =	new PdfPCell(new Paragraph(""+bean.getSurgeon1(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(t1);
//			table1t.addCell(t2);
			PdfPCell t1 = new PdfPCell(new Paragraph("Surgeon1 ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String surgeon1 = (nonsur.getSurgeon1() != null) ? nonsur.getSurgeon1().toString() : "";
			
			//String surgeoName = util.getSingleColumnFromTblWithTwoConditions("firstName", "EmpDetailsTbl", "employeeId", surgeon1, "","");
			
			String surgeonName = util.getEmpNameFromEmpId(Integer.valueOf(surgeon1));
			
			
			PdfPCell t2 = new PdfPCell(new Paragraph(surgeonName, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(t1);
			table1t.addCell(t2);
//			PdfPCell u1 =	new PdfPCell(new Paragraph("Surgeon Fee  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell u2 =	new PdfPCell(new Paragraph(""+bean.getSurgeon2(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(u1);
//			table1t.addCell(u2);
//			
//			
//			PdfPCell w1 =	new PdfPCell(new Paragraph("Anesthetists Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell w2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(w1);
//			table1t.addCell(w2);
//			
//			PdfPCell x1 =	new PdfPCell(new Paragraph("Asst Sugeon Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell x2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(x1);
//			table1t.addCell(x2);
//			
//			PdfPCell y1 =	new PdfPCell(new Paragraph("Implants(Approximately)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell y2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(y1);
//			table1t.addCell(y2);
			
			PdfPCell u1 = new PdfPCell(new Paragraph("Surgeon Fee  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String surgeonFee = (bean.getSurgeon2() != null) ? bean.getSurgeon2().toString() : "";
			PdfPCell u2 = new PdfPCell(new Paragraph(surgeonFee, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(u1);
			table1t.addCell(u2);

			PdfPCell w1 = new PdfPCell(new Paragraph("Anaesthetists Charges  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String anesthetistsCharges = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell w2 = new PdfPCell(new Paragraph(anesthetistsCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(w1);
			table1t.addCell(w2);

			PdfPCell x1 = new PdfPCell(new Paragraph("Asst Surgeon Charges  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String asstSurgeonCharges = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell x2 = new PdfPCell(new Paragraph(asstSurgeonCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(x1);
			table1t.addCell(x2);

			PdfPCell y1 = new PdfPCell(new Paragraph("Implants(Approximately)  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String implants = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell y2 = new PdfPCell(new Paragraph(implants, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(y1);
			table1t.addCell(y2);

			PdfPCell q71 =	new PdfPCell(new Paragraph("Estimated Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q72 =	new PdfPCell(new Paragraph(""+bean.getTotalEstimation(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(q71);
			table1t.addCell(q72);
			
	
			
			document.add(table1t);
			
			
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths1={1.00f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell aa =	new PdfPCell(new Paragraph("NOTE  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aa);
			PdfPCell ab =	new PdfPCell(new Paragraph("1. Two surgeries done at same sitting with same speciality Doctor.50% will be charged for second surgery (whichever is lower than first surgery package cost)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ab.disableBorderSide(Rectangle.BOX);
			table1.addCell(ab);
			
			PdfPCell ac =	new PdfPCell(new Paragraph("2. Package price is applicable starting from the day of surgery (if same day admission) or one day prior to the surgery (if already admitted)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ac.disableBorderSide(Rectangle.BOX);
			table1.addCell(ac);
			PdfPCell ad =	new PdfPCell(new Paragraph("3. Actual treatment cost is subject to the Patient’s condition and progress during the Hospital’s stay and treatment." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad.disableBorderSide(Rectangle.BOX);
			table1.addCell(ad);
			PdfPCell ae =	new PdfPCell(new Paragraph("4. In case of surgical complications, package price is not applicable. Treatment cost will be on actual basis. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae.disableBorderSide(Rectangle.BOX);
			table1.addCell(ae);
			PdfPCell af =	new PdfPCell(new Paragraph("5. For package cases special high valve drugs, consumables, investigations may be charged in addition to the package." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af.disableBorderSide(Rectangle.BOX);
			table1.addCell(af);
			PdfPCell ag =	new PdfPCell(new Paragraph("6. 100% advance of the package price or the estimated cost of treatment shall be paid at the time of admission by Cash or Credit Card. Cheques will not be accepted." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag.disableBorderSide(Rectangle.BOX);
			table1.addCell(ag);
			PdfPCell ah =	new PdfPCell(new Paragraph("7. Cost of treatment for conditions (e.g. Diabetes, Hypertension) other than for which Patient is admitted, would not be part of surgery cost and will be charged extra." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah.disableBorderSide(Rectangle.BOX);
			table1.addCell(ah);
			PdfPCell ai =	new PdfPCell(new Paragraph("8. All Patients are required to maintain positive cash Balance (Rs. 10000 to Rs. 15000) if applicable that will be refunded as against the final bill at the time of discharge." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai.disableBorderSide(Rectangle.BOX);
			table1.addCell(ai);
			
			PdfPCell aig =	new PdfPCell(new Paragraph("9. Package will not be downgraded at any time during the stay of Patient. Upon the request of the Patient, package can be upgraded at the applicable tariff." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aig.disableBorderSide(Rectangle.BOX);
			table1.addCell(aig);
			
			PdfPCell aiga =	new PdfPCell(new Paragraph("10. In case a refund is applicable to a bill, the Patient will be the sole person who is entitled for the refund. An undertaking letter needs to be produced and submitted to Billing department if a nominee / legal guardian is nominated for the same. The undertaking should be duly signed by the Patient / legal guardian." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aiga.disableBorderSide(Rectangle.BOX);
			table1.addCell(aiga);
			
			PdfPCell aigaa =	new PdfPCell(new Paragraph("11. Refund if any will be made only via Cheques / NEFT." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaa);
			
			PdfPCell aigas =	new PdfPCell(new Paragraph("12. Discharge medication will not be part of the Inpatient treatment cost. Same can be bought separately from Hospital’s retail Pharmacy outlet." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigas.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigas);
			
			PdfPCell aigaD =	new PdfPCell(new Paragraph("13. Double occupancy is not allowed as per Hospital’s policy. In case the Patient is moved to OT/ICU, attenders would be required to vacate the room.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaD.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaD);
			
			// newly added by Venkat for Financial Counselling  Req
			PdfPCell aigaDa =	new PdfPCell(new Paragraph("14.As per Income Tax New Section 269 ST,We at Crane Hospitals cannot accept amount of 2,00,000/- or more in cash. In such cases payments are to be made through cards/online bank transfer/Demand Draft. Your corporation will be highly appreciated." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaDa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaDa);
			// end by Venkat
			PdfPCell aii =	new PdfPCell(new Paragraph("Declaration by the Patient:" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aii.disableBorderSide(Rectangle.BOX);
			table1.addCell(aii);
			PdfPCell aia =	new PdfPCell(new Paragraph("1. I agree to permit Clinical photography / videotaping of the procedure performed on the patient   Yes-----/No------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia.disableBorderSide(Rectangle.BOX);
			table1.addCell(aia);
			PdfPCell aib =	new PdfPCell(new Paragraph("2. I have understood everything explained to me. I guarantee to adhere by the hospital’s schedule of charges against my Patient Medical requirement/consumption & hence take full responsibility of clearing the bill & balance." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib.disableBorderSide(Rectangle.BOX);
			table1.addCell(aib);
			PdfPCell aic =	new PdfPCell(new Paragraph("3. I have been counselled for investigations, treatment and consumables & have given my consent for the same" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic.disableBorderSide(Rectangle.BOX);
			table1.addCell(aic);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			float[] widths2={0.50f,0.50f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Name of the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a21 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a11);
			table2.addCell(a21);
			
			PdfPCell b11 =	new PdfPCell(new Paragraph("Signature of the Patient  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b11);
			table2.addCell(b21);
			
			
			PdfPCell c11 =	new PdfPCell(new Paragraph("Name of the next of kin (Person responsible for payment of Hospital bills)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c11);
			table2.addCell(c21);
			
			PdfPCell a112 =	new PdfPCell(new Paragraph("Relation with the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a112);
			table2.addCell(a212);
			
			PdfPCell b112 =	new PdfPCell(new Paragraph("Signature of the next of kin  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b112);
			table2.addCell(b212);
			
			
			PdfPCell c112=	new PdfPCell(new Paragraph("Name of the Counsellor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c212 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c112);
			table2.addCell(c212);
			
			PdfPCell c113 =	new PdfPCell(new Paragraph("Signature of the Counsellor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c213 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c113);
			table2.addCell(c213);
			
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			float[] widths4={1.00f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell aic1 =	new PdfPCell(new Paragraph("Estimation given is applicable for a limited period of time and is subject to change in case the pricing undergoes a revision" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic1.disableBorderSide(Rectangle.BOX);
			table4.addCell(aic1);
			
			document.add(table4);
		if(bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().toString().startsWith("X0")){
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths5={1.00f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			Paragraph pForm21			=	new Paragraph("INSURANCE TERMS & CONDITIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm21.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm21);
			PdfPCell ab1 =	new PdfPCell(new Paragraph("Dear Sir / Madam," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ab1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ab1);
			
			PdfPCell ac1 =	new PdfPCell(new Paragraph("Please note following terms & conditions for availing cashless insurance facility.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ac1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ac1);
			PdfPCell ad1 =	new PdfPCell(new Paragraph("1. Timing for Preauthorization submission are 8am to 7pm on all days. Preauthorization TAT for insurance processing would be minimum 3-4 hour or more depending on the Insurance company. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ad1);
			PdfPCell ae1 =	new PdfPCell(new Paragraph("2. Following patient details are required by Insurance Company for preauthorization. Unless all the necessary documents are received from patient/ attender preauthorization cannot be processed by the Hospital.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ae1);
			PdfPCell af1 =	new PdfPCell(new Paragraph("3. Claim Form ---- Part A: duly completed by the insured on the prescribed format. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af1.disableBorderSide(Rectangle.BOX);
			table5.addCell(af1);
			PdfPCell ag1 =	new PdfPCell(new Paragraph("4. Claim Form ---- Part B: duly completed and signed by the hospital authorities." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ag1);
			PdfPCell ah1 =	new PdfPCell(new Paragraph("5. Pre-authorization request in original duly signed by the insured and the Hospital." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ah1);
			PdfPCell ai1 =	new PdfPCell(new Paragraph("6. TPA ID card ------ Xerox copy." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ai1);
			
			PdfPCell aii1 =	new PdfPCell(new Paragraph("7. Any other Govt. approved photo ID with address details e.g. Voter ID / Driving License / Aadhar Card." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aii1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aii1);
			PdfPCell aia1 =	new PdfPCell(new Paragraph("8. Employee ID proof – copy in case of corporate employee." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aia1);
			PdfPCell aib1 =	new PdfPCell(new Paragraph("10. Diagnosis supportive investigation reports (Lab/Radiology)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aib1);
			PdfPCell rt =	new PdfPCell(new Paragraph("11. Previous Doctors prescriptions/discharge summary prior to this Hospitalization." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rt.disableBorderSide(Rectangle.BOX);
			table5.addCell(rt);
			
			PdfPCell ty =	new PdfPCell(new Paragraph("12. MLC report for RTA cases." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ty.disableBorderSide(Rectangle.BOX);
			table5.addCell(ty);
			PdfPCell yu =	new PdfPCell(new Paragraph("13. Any other document that the claim processing team/ TPA requests. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			yu.disableBorderSide(Rectangle.BOX);
			table5.addCell(yu);
			PdfPCell ui =	new PdfPCell(new Paragraph("14. 24 hours admission is mandatory for availing cashless facility for any insurance except for day-care procedures approved by IRDA.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ui.disableBorderSide(Rectangle.BOX);
			table5.addCell(ui);
			PdfPCell oo =	new PdfPCell(new Paragraph("15. Room allocation will be based on your policy terms and conditions. In case of room upgrade, differential proportionate charges on final amount will have to be borne by the patient. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			oo.disableBorderSide(Rectangle.BOX);
			table5.addCell(oo);
			PdfPCell pp =	new PdfPCell(new Paragraph("16. In case of a package up gradation as per room category, differential package amount will have to be borne by the Patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			pp.disableBorderSide(Rectangle.BOX);
			table5.addCell(pp);
			PdfPCell ff =	new PdfPCell(new Paragraph("17. Non-medical expenses are not borne by the insurance companies as listed by IRDA including taxes, administrative charges, Food and beverages, consumables, medical record and DMO charges. These expenses will have to be borne by the individual." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ff.disableBorderSide(Rectangle.BOX);
			table5.addCell(ff);
			PdfPCell bb =	new PdfPCell(new Paragraph("18. Please check with your insurance company for any co-payment clause, sublimit on specific procedures as Hospitals is not liable to inform you in this regard. Individual will be responsible for payment as per the clause.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			bb.disableBorderSide(Rectangle.BOX);
			table5.addCell(bb);
			
			PdfPCell gg =	new PdfPCell(new Paragraph("19. The Hospital will process the preauthorization and any query received from the Insurance, however, in case TPA/Insurance approval is denied by your Insurance company, patient will be responsible for payment of Hospital bills." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gg.disableBorderSide(Rectangle.BOX);
			table5.addCell(gg);
			PdfPCell ss =	new PdfPCell(new Paragraph("20. Insurance follow-up for approvals also need to be done from patient end, as Hospital is only facilitating the processing." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ss.disableBorderSide(Rectangle.BOX);
			table5.addCell(ss);
			PdfPCell dd =	new PdfPCell(new Paragraph("21. No discharges will be done on Sunday & Holidays for Insurance Patients." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			dd.disableBorderSide(Rectangle.BOX);
			table5.addCell(dd);
			PdfPCell tt =	new PdfPCell(new Paragraph("22. Final discharge enhancement request if any will be sent between 10am to 2pm only." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tt.disableBorderSide(Rectangle.BOX);
			table5.addCell(tt);
			PdfPCell rr =	new PdfPCell(new Paragraph("23. No find bill will be sent to the TPA’s after 2pm." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rr.disableBorderSide(Rectangle.BOX);
			table5.addCell(rr);
			PdfPCell ww =	new PdfPCell(new Paragraph("For any further details & clarifications contact insurance desk- Extension No: 1047 / 1339 / 1030.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ww.disableBorderSide(Rectangle.BOX);
			table5.addCell(ww);
			document.add(table5);
			
			document.add(new Paragraph("\n"));
			float[] widths6={1.00f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			
			PdfPCell ee =	new PdfPCell(new Paragraph("Received By (Sign & Date):" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(ee);
			PdfPCell qq =	new PdfPCell(new Paragraph("Issued By (Sign & Date): " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(qq);
			document.add(table6);
		}
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths7={1.00f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			
			Paragraph pForm2			=	new Paragraph("ACKNOWLEDGEMENT OF COUNSELLING " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPCell nn =	new PdfPCell(new Paragraph("I ----------------------- related to Patient name ----------------------- as his/her --------------- hereby declare that I have been given full knowledge of all stated above and that the above statements are accurate to the best of my knowledge. I on behalf of the patient/ self, hereby take the responsibility of closing the bill, as generated during course of the treatment, either by cash or combination of any other modes of payment as applicable to me/ patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn);
			
			PdfPCell nn1 =	new PdfPCell(new Paragraph("Note: This is to inform you that any deposit collected from you will be refunded subject to the receipt of all the confirmed outstanding amounts from Insurance companies and sponsors. This process normally would take anywhere between 60 to 90 days. We process refund cheques bi-monthly (on the 15th and 25th of each month). We request you to kindly take note of the same and thank you for your understanding." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn1.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn1);
			
			PdfPCell MM =	new PdfPCell(new Paragraph(" Patient/Legal Guardian Name-------------------Signature: -------------------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			MM.disableBorderSide(Rectangle.BOX);
			table7.addCell(MM);
			
			
			PdfPCell II =	new PdfPCell(new Paragraph("----------TEAR THIS PART AND SEND TO CASHIER FOR DEPOSIT COLLECTION----------" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			II.disableBorderSide(Rectangle.BOX);
			table7.addCell(II);
			
			PdfPCell jj =	new PdfPCell(new Paragraph("To be filled by IP Admission desk for submission to Cashier with Deposit Amount." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			jj.disableBorderSide(Rectangle.BOX);
			table7.addCell(jj);
			
			PdfPCell gh =	new PdfPCell(new Paragraph("Dear Cashier," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gh.disableBorderSide(Rectangle.BOX);
			table7.addCell(gh);
			
			PdfPCell hj =	new PdfPCell(new Paragraph("Please accept deposit of amount INR------------/- (In Words ------------------------------) in cash/ via credit or debit card from patient name ------------------------Patient Id-------------------- towards admission in Room Number------------, Bed Number ----------------, On floor -------------- On date ----/-----/-----, Time ------ AM/PM." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			hj.disableBorderSide(Rectangle.BOX);
			table7.addCell(hj);
			
			PdfPCell gf =	new PdfPCell(new Paragraph("IP Admission Desk Representative Name, Sign with Date: ----------------, ----------------------, ----/-----/------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gf.disableBorderSide(Rectangle.BOX);
			table7.addCell(gf);
			
			document.add(table7);
			session.beginTransaction();
			
			document.close();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean.getSurgicalNonPkgId();
		//return String.valueOf(indentHeaderId);
	}	
	public Object getPatientDetails(String tblName,String columnName,String id) {		
		Object obj          		=   null;
		Session session 			= 	null;
		try {
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			//log.info("========= query======= " + session.createQuery(hqlQuery)); //uday
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();//added
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return obj;
	}
	public String getDescFromId(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 					= 	null;
		String desc         				=   "";
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	public EntityWithPageCount searchForMedicalCounsel(String patId, String counselType,Date fromDate, Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchForMedicalCounsel Method :-----");
		List<Object[]> screeningList 	= 	null;
		List<Object[]> screeningListSize 	= 	null;
		int size						=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc, e.counsellingId,e.estimatedAmount,e.counsellingDate,e.counselledBy from  MedicalCounsellingTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.counsellingDate >= '"+sdf.format(fromDate)+"' and e.counsellingDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where e.counsellingDate <= '"+util.getCurrentServerDate()+"'");
			}
			
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+patId+"%'))");
			}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
				}
				
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.lastName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.empDetailsTbl.lastName "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(e.counsellingId) from MedicalCounsellingTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where e.counsellingDate >= '"+sdf.format(fromDate)+"' and e.counsellingDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where e.counsellingDate <= '"+util.getCurrentServerDate()+"'");
			}
			
			System.out.println("-------------------queryBuf1--------------"+queryBuf1);
			if(patId!=null && !patId.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+patId+"%')) ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			System.out.println("=============="+listSize+"-------------"+listSize.intValue());
			if(listSize!=null){
				size =listSize.intValue();
			}
			String query	=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, size);
	}
	public EntityWithPageCount searchForSurgicalpkgCounsel(String patId, String patientType,Date fromDate, Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchForMedicalCounsel Method :-----");
		List<Object[]> screeningList 	= 	null;
		List<Object[]> screeningListSize 	= 	null;
		int size						=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc, e.surgicalPkgId,e.totalEstimation,e.counsellingDate,e.counselledBy from  SurgicalPackageTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.counsellingDate >= '"+sdf.format(fromDate)+"' and e.counsellingDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where e.counsellingDate <= '"+util.getCurrentServerDate()+"'");
			}
			
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+patId+"%'))");
			}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') ) ");
				}
				
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.lastName "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(e.surgicalPkgId) from SurgicalPackageTbl e ");
			System.out.println("-------------------queryBuf1--------------"+queryBuf1);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where e.counsellingDate >= '"+sdf.format(fromDate)+"' and e.counsellingDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where e.counsellingDate <= '"+util.getCurrentServerDate()+"'");
			}
			
			if(patId!=null && !patId.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+patId+"%') )");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') ) ");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, size);
	}
	public EntityWithPageCount searchForSurgicalNonpkgCounsel(String patId, String patientType,Date fromDate, Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchForSurgicalNonpkgCounsel Method :-----");
		List<Object[]> screeningList 	= 	null;
		List<Object[]> screeningListSize 	= 	null;
		int size						=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc, e.surgicalNonPkgId,e.totalEstimation,e.counsellingDate,e.counselledBy from  SurgicalNonPackageTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.counsellingDate >= '"+sdf.format(fromDate)+"' and e.counsellingDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where e.counsellingDate <= '"+util.getCurrentServerDate()+"'");
			}
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+patId+"%'))");
			}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
				}
				
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.lastName "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(e.surgicalNonPkgId) from SurgicalNonPackageTbl e ");
			System.out.println("-------------------queryBuf1--------------"+queryBuf1);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where e.counsellingDate >= '"+sdf.format(fromDate)+"' and e.counsellingDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where e.counsellingDate <= '"+util.getCurrentServerDate()+"'");
			}
			if(patId!=null && !patId.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+patId+"%')) ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		//return new EntityWithPageCount(screeningList, screeningListSize.size());
		return new EntityWithPageCount(screeningList, size);
	}
	public String medicalCouncelReprint (String fcId,HttpServletRequest request) {
		log.info("-----------------printMedicalConselling--------------------");
		System.out.println("-----------------printMedicalConselling----------------------");
		ArrayList<MedicalCounsellingTbl> List = null;
		ArrayList<CounsellingDiagnosisTbl> coundiag = null;
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try{
			String	patientId	=	"";
			String	patientName	=	"";
			PatientDetailsTbl	pat		=	null;
			MedicalCounsellingTbl bean = null;
			//pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId());
		//	try{
			//	session.beginTransaction();
				bean		=	(MedicalCounsellingTbl)session.createQuery("from MedicalCounsellingTbl med where med.counsellingId='"+fcId+"'").uniqueResult();
				//session.getTransaction().commit();
			//}catch(Exception e){
			//	session.getTransaction().rollback();
			//	log.error(e);
			//}
			//finally{
			//	if(session.isOpen()){session.close();}
			//}
			
			if(bean.getPatientDetailsTbl()!=null){
				patientId		=		bean.getPatientDetailsTbl().getPatientId();
			}
			pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
		
			if(pat!=null){
				patientName = util.getPatientFullName(pat);
			}
			
			//MedicalCounsellingTbl med = new MedicalCounsellingTbl();
			//med = (MedicalCounsellingTbl)util.getObject("MedicalCounsellingTbl", "counsellingId", bean.getCounsellingId().toString(), 0, 0l);
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/MedicalCounsellingReprint"+bean.getCounsellingId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();

			float[] widthsHeader={0.30f,0.80f};
			PdfPTable tablehaeder = new PdfPTable(widthsHeader);
			
			tablehaeder.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablehaeder.setWidthPercentage(100);
				Image qrimgH	    =	Image.getInstance(request.getRealPath("/")+"/images/continental_new_logo.png");
				//qrimgH.scaleToFit(80, 70);
				//qrimgH.setAlignment(Image.ALIGN_CENTER);
				qrimgH.setAlignment(Image.LEFT);
				qrimgH.scalePercent(40);
				PdfPCell n11HHImg = new PdfPCell();
				//n11HHImg.setColspan(2);
		    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
		    	//n11HHImg.setFixedHeight(70f);
		    	n11HHImg.addElement(qrimgH);
		    	tablehaeder.addCell(n11HHImg);
			
		    	Paragraph pForm1			=	new Paragraph("FINANCIAL COUNSELLING FORM (MEDICAL COUNSELLING)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			
			//document.add(pForm1);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			//n1M1.setColspan(2);
			n1M1.addElement(pForm1);	
			tablehaeder.addCell(n1M1);

			document.add(tablehaeder);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			
			PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			Date adm= bean.getAdmissionDate();
			String admDate = sdf1.format(adm);
			PdfPCell c1 =	new PdfPCell(new Paragraph("Date of Admission  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			if(bean!=null && bean.getMsCustAcctGrpSpTbl()!=null && bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){
				MsCustAcctGrpSpTbl rate = new MsCustAcctGrpSpTbl();
				rate = (MsCustAcctGrpSpTbl)util.getObject("MsCustAcctGrpSpTbl", "custAcctGrpSpCode", bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), 0, 0l);
				if(rate!=null){
					String rateType = getDescFromId("custAcctGrpSpCode", "custAcctGrpSpDesc", "MsCustAcctGrpSpTbl",  bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode());
					PdfPCell g1 =	new PdfPCell(new Paragraph("Payer Group " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell g2 =	new PdfPCell(new Paragraph(""+rateType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(g1);
					table.addCell(g2);
				}
			}
			if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
				MsCustomerSpTbl custsp = new MsCustomerSpTbl();
				custsp = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", bean.getMsCustomerSpTbl().getCustomerSpCode(), 0, 0l);
				if(custsp!=null){
					String custspType = getDescFromId("customerSpCode", "name1", "MsCustomerSpTbl",  bean.getMsCustomerSpTbl().getCustomerSpCode());
					PdfPCell h1 =	new PdfPCell(new Paragraph("Payer Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell h2 =	new PdfPCell(new Paragraph(""+custspType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(h1);
					table.addCell(h2);
				}
			}
			if(bean.getMasterPayerInsuranceTbl()!=null && bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode()!=null){
				MasterPayerInsuranceTbl payer = new MasterPayerInsuranceTbl();
				payer = (MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode(), 0, 0l);
				if(payer!=null){
					String payerType = getDescFromId("payerInsuranceCode", "payerInsuranceDesc", "MasterPayerInsuranceTbl",  bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode());
					PdfPCell i1 =	new PdfPCell(new Paragraph("Payer SubCategory  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell i2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(i1);
					table.addCell(i2);
				}
			}
			if(bean.getTotalInsured()!=null){
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+bean.getTotalInsured(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}else{
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
			if(bean.getMasterRateTypeTblEligible()!=null && bean.getMasterRateTypeTblEligible().getRateTypeDesc()!=null ){
				PdfPCell f15 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f25 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblEligible().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f15);
				table.addCell(f25);
			}else{
				PdfPCell f15 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f25 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f15);
				table.addCell(f25);
			}
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Room Opted  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph(""+bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(f1);
			table.addCell(f2);
			
			if(bean.getMasterRateTypeTblUpgrade()!=null && bean.getMasterRateTypeTblUpgrade().getRateTypeId()!=null){
				PdfPCell f18 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f28 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblUpgrade().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f18);
				table.addCell(f28);
			}	else{
				
				PdfPCell f18 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f28 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(f18);
				table.addCell(f28);
			}
			PdfPCell e1 =	new PdfPCell(new Paragraph("Estimated Days of Hospital Stay  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getEstimationProvided(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
			
			PdfPCell k1 =	new PdfPCell(new Paragraph("Room Rent(per day)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph(""+bean.getRoomRent(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k1);
			table.addCell(k2);
		
			
			if(bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null){
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				dept = (MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", bean.getMasterDepartmentTbl().getDeptId().toString(), 0, 0l);
				if(dept!=null){
					String deptType = getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",  bean.getMasterDepartmentTbl().getDeptId().toString());
				PdfPCell d1 =	new PdfPCell(new Paragraph("Speciality  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d2 =	new PdfPCell(new Paragraph(""+deptType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d1);
				table.addCell(d2);
				}
			}
			
			if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
				EmpDetailsTbl emp = new EmpDetailsTbl();
				emp = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", bean.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
				if(emp!=null){
					String empType = getDescFromId("employeeId", "firstName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
					String empTypesur = getDescFromId("employeeId", "lastName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
					PdfPCell d1 =	new PdfPCell(new Paragraph("Admitting Doctor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell d2 =	new PdfPCell(new Paragraph("Dr"+" "+empType+" "+empTypesur,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(d1);
					table.addCell(d2);
				}
			}
			
			if(bean.getDepositRequested()!=null){
			PdfPCell z1 =	new PdfPCell(new Paragraph("Deposit Requested  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell z2 =	new PdfPCell(new Paragraph(""+bean.getDepositRequested(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(z1);
			table.addCell(z2);
			}else{
				PdfPCell z1 =	new PdfPCell(new Paragraph("Deposit Requested  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell z2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(z1);
				table.addCell(z2);
			}
				
			
			Date coun= bean.getCounsellingDate();
			String counDate = sdf1.format(coun);
			PdfPCell t1 =	new PdfPCell(new Paragraph("Counselled on  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell t2 =	new PdfPCell(new Paragraph(""+counDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(t1);
			table.addCell(t2);
			
			PdfPCell u1 =	new PdfPCell(new Paragraph("Counselled By  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell u2 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(u1);
			table.addCell(u2);
			
			
			PdfPCell m1 =	new PdfPCell(new Paragraph("Drugs & Consumables  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell m2 =	new PdfPCell(new Paragraph(""+bean.getDrugs(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(m1);
			table.addCell(m2);
			
			PdfPCell n1 =	new PdfPCell(new Paragraph("Bedside Procedures " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell n2 =	new PdfPCell(new Paragraph(""+bean.getBedProcedures(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(n1);
			table.addCell(n2);
			
			PdfPCell o1 =	new PdfPCell(new Paragraph("Blood & Blood Product  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell o2 =	new PdfPCell(new Paragraph(""+bean.getBloodProduct(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(o1);
			table.addCell(o2);
			
			if(bean.getIcuactuals()!=null && !bean.getIcuactuals().equals("")){
				
				PdfPCell p1 =	new PdfPCell(new Paragraph("ICU & Other charges(if Applicable)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getIcuactuals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p1);
				table.addCell(p2);
			}else if(bean.getIcuRate()!=null){
				PdfPCell p11 =	new PdfPCell(new Paragraph("ICU & Other charges(Days*cost)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p21 =	new PdfPCell(new Paragraph(""+bean.getIcuTotal()+"("+bean.getIcuDays()+"*"+bean.getIcuRate()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p11);
				table.addCell(p21);
				
			}else{
				PdfPCell p11 =	new PdfPCell(new Paragraph("ICU & Other charges(Days*cost)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p11);
				table.addCell(p21);
			}
			if(bean.getInvestigationsactuals()!=null && !bean.getInvestigationsactuals().equals("")){
				PdfPCell q1 =	new PdfPCell(new Paragraph("Investigations 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getInvestigationsactuals(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q1);
				table.addCell(q2);
			}else if(bean.getInvestigationRate()!=null){
				PdfPCell q11 =	new PdfPCell(new Paragraph("Investigations(Days*cost) 	 " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q21 =	new PdfPCell(new Paragraph(""+bean.getInvestigationTotal()+"("+bean.getInvestigationDays()+"*"+bean.getInvestigationRate()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q11);
				table.addCell(q21);
			}else {
				PdfPCell q11 =	new PdfPCell(new Paragraph("Investigations(Days*cost) 	 " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q11);
				table.addCell(q21);
			}
			if(bean.getDocFeeTotal()!=null && !bean.getDocFeeTotal().equals("") ){
				PdfPCell r1 =	new PdfPCell(new Paragraph("Doctor fees(Daily Doctor Visit + Visiting Consultant) 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell r2 =	new PdfPCell(new Paragraph(""+bean.getDocFeeTotal()+"("+bean.getDocDays()+"*"+bean.getDocFee()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(r1);
				table.addCell(r2);
				
			}else{
				PdfPCell q1 =	new PdfPCell(new Paragraph("Doctor fees(Daily Doctor Visit + Visiting Consultant) 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getConsultFee(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(q1);
				table.addCell(q2);
			}
			if(bean.getDmoFeeTotal()!=null){
				PdfPCell dd11 =	new PdfPCell(new Paragraph("DMO Charges(Days*cost) 	 " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getDmoFeeTotal()+"("+bean.getDmoDays()+"*"+bean.getDmoFee()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}else{
				PdfPCell dd11 =	new PdfPCell(new Paragraph("DMO Charges" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}
			if(bean.getAddAdminCharge()!=null){
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getAddAdminCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}else{
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}
			document.add(table);
			coundiag = (ArrayList<CounsellingDiagnosisTbl>) session.createQuery("from CounsellingDiagnosisTbl p where p.medicalCounsellingTbl.counsellingId='"+bean.getCounsellingId()+"'").list();
			if(coundiag!=null && coundiag.size()>0){
				
			float[] widthsDR={0.50f,0.50f};
			 
			PdfPTable table15 = new PdfPTable(widthsDR);
			table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table15.setWidthPercentage(100);
			
			PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d16.disableBorderSide(Rectangle.RIGHT);
			
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Diagnosis Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			d22.enableBorderSide(Rectangle.RIGHT);
			
			/*PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d3.enableBorderSide(Rectangle.RIGHT);*/
			
			table15.addCell(d16);
			table15.addCell(d22);
			//table15.addCell(d3);
			
			document.add(table15);
	
			float[] widthsDR1={0.50f,0.50f};
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			int sNo=0;
			Double price=0.00;
			String matDesc="";
			
				for (CounsellingDiagnosisTbl services : coundiag) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e10.disableBorderSide(Rectangle.RIGHT);
					e10.disableBorderSide(Rectangle.RIGHT);
					table22.addCell(e10);
					//material Id
					
					//material description
					matDesc = "";
					if(services!=null){
						if(services.getMasterIcdCodesTbl()!= null && !services.getMasterIcdCodesTbl().getIcdCodeId().equals("")){
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
						
					}
					PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e111.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e111);
					// Requested qty
					/*price = (double) 0.00;
					if(services.getPrice()!=null && !services.getPrice().equals("")){
						price = services.getPrice();
					}else{
						price = services.getPrice();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e15.disableBorderSide(Rectangle.BOX);
					e15.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e15);*/
				}
			
			document.add(table22);
		}
			float[] widthses={0.50f,0.50f};
			PdfPTable tablees = new PdfPTable(widthses);
			tablees.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablees.setWidthPercentage(100);
			PdfPCell s1e =	new PdfPCell(new Paragraph("Estimated Amount 	  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell s2e =	new PdfPCell(new Paragraph(""+bean.getEstimatedAmount(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tablees.addCell(s1e);
			tablees.addCell(s2e);
			
			document.add(tablees);
			
			
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths1={1.00f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell aa =	new PdfPCell(new Paragraph("NOTE  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aa);
			PdfPCell ab =	new PdfPCell(new Paragraph("1. Treating doctor fee subject to room category (Visit by consultant other than treating consultant would be charged extra as per the subject to Room Category).  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ab.disableBorderSide(Rectangle.BOX);
			table1.addCell(ab);
			
			PdfPCell ac =	new PdfPCell(new Paragraph("2. For package Patients stay exceeding the number of days stipulated in the package will be charged on actual.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ac.disableBorderSide(Rectangle.BOX);
			table1.addCell(ac);
			PdfPCell ad =	new PdfPCell(new Paragraph("3. For Non Package Patients (Medical management) room rent will be charged as per actuals stay. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad.disableBorderSide(Rectangle.BOX);
			table1.addCell(ad);
			PdfPCell ae =	new PdfPCell(new Paragraph("4.100% advance of the estimated cost of treatment shall be paid at the time of admission by Cash , Credit Card. NEFT.No cheques will be entertained.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae.disableBorderSide(Rectangle.BOX);
			table1.addCell(ae);
			PdfPCell af =	new PdfPCell(new Paragraph("5. All Patients are required to maintain positive cash Balance (Rs. 10000 to Rs. 15000) if applicable that will be refunded against the final bill at the time of discharge. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af.disableBorderSide(Rectangle.BOX);
			table1.addCell(af);
			PdfPCell ag =	new PdfPCell(new Paragraph("6. In case a refund is applicable to a bill, the patient will be the sole person who is entitled for the refund. An undertaking letter needs to be produced and submitted to the Billing department if a nominee / legal guardian is nominated for the same. The undertaking should be duly signed by the Patient / legal guardian." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag.disableBorderSide(Rectangle.BOX);
			table1.addCell(ag);
			PdfPCell ah =	new PdfPCell(new Paragraph("7. Refunds if any will be made only via Cheques / NEFT." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah.disableBorderSide(Rectangle.BOX);
			table1.addCell(ah);
			PdfPCell ai =	new PdfPCell(new Paragraph("8. Discharge medication will not be a part of the Inpatient treatment cost. Same can be bought separately from Hospital’s retail Pharmacy outlet. Double occupancy is not allowed as per Hospital’s policy. In case the Patient is moved to OT/ICU, attenders would be required to vacate the room." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai.disableBorderSide(Rectangle.BOX);
			table1.addCell(ai);
			
			PdfPCell aii =	new PdfPCell(new Paragraph("Declaration by the Patient:" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aii.disableBorderSide(Rectangle.BOX);
			table1.addCell(aii);
			PdfPCell aia =	new PdfPCell(new Paragraph("1. I agree to permit Clinical photography / videotaping of the procedure performed on the patient   Yes-----/No------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia.disableBorderSide(Rectangle.BOX);
			table1.addCell(aia);
			PdfPCell aib =	new PdfPCell(new Paragraph("2. I have understood everything explained to me. I guarantee to adhere by the hospital’s schedule of charges against my Patient Medical requirement/consumption & hence take full responsibility of clearing the bill & balance." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib.disableBorderSide(Rectangle.BOX);
			table1.addCell(aib);
			PdfPCell aic =	new PdfPCell(new Paragraph("3. I have been counselled for investigations, treatment and consumables & have given my consent for the same" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic.disableBorderSide(Rectangle.BOX);
			table1.addCell(aic);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			float[] widths2={0.50f,0.50f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Name of the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a21 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a11);
			table2.addCell(a21);
			
			PdfPCell b11 =	new PdfPCell(new Paragraph("Signature of the Patient  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b11);
			table2.addCell(b21);
			
			
			PdfPCell c11 =	new PdfPCell(new Paragraph("Name of the next of kin (Person responsible for payment of Hospital bills)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c11);
			table2.addCell(c21);
			
			PdfPCell a112 =	new PdfPCell(new Paragraph("Relation with the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a112);
			table2.addCell(a212);
			
			PdfPCell b112 =	new PdfPCell(new Paragraph("Signature of the next of kin  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b112);
			table2.addCell(b212);
			
			
			PdfPCell c112=	new PdfPCell(new Paragraph("Name of the Counsellor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c212 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c112);
			table2.addCell(c212);
			
			PdfPCell c113 =	new PdfPCell(new Paragraph("Signature of the Counsellor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c213 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c113);
			table2.addCell(c213);
			
			document.add(table2);
		
			document.add(new Paragraph("\n"));
			float[] widths4={1.00f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell aic1 =	new PdfPCell(new Paragraph("*Estimation given is applicable for a limited period of time and is subject to change in case the pricing undergoes a revision" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic1.disableBorderSide(Rectangle.BOX);
			table4.addCell(aic1);
			
			document.add(table4);
		if(bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().toString().startsWith("X0")){
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths5={1.00f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			Paragraph pForm21			=	new Paragraph("INSURANCE TERMS & CONDITIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm21.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm21);
			
			PdfPCell ab1 =	new PdfPCell(new Paragraph("Dear Sir / Madam," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ab1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ab1);
			
			PdfPCell ac1 =	new PdfPCell(new Paragraph("Please note following terms & conditions for availing cashless insurance facility.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ac1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ac1);
			PdfPCell ad1 =	new PdfPCell(new Paragraph("1. Timing for Preauthorization submission are 8am to 7pm on all days. Preauthorization TAT for insurance processing would be minimum 3-4 hour or more depending on the Insurance company. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ad1);
			PdfPCell ae1 =	new PdfPCell(new Paragraph("2. Following patient details are required by Insurance Company for preauthorization. Unless all the necessary documents are received from patient/ attender preauthorization cannot be processed by the Hospital.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ae1);
			PdfPCell af1 =	new PdfPCell(new Paragraph("3. Claim Form ---- Part A: duly completed by the insured on the prescribed format. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af1.disableBorderSide(Rectangle.BOX);
			table5.addCell(af1);
			PdfPCell ag1 =	new PdfPCell(new Paragraph("4. Claim Form ---- Part B: duly completed and signed by the hospital authorities." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ag1);
			PdfPCell ah1 =	new PdfPCell(new Paragraph("5. Pre-authorization request in original duly signed by the insured and the Hospital." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ah1);
			PdfPCell ai1 =	new PdfPCell(new Paragraph("6. TPA ID card ------ Xerox copy." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ai1);
			
			PdfPCell aii1 =	new PdfPCell(new Paragraph("7. Any other Govt. approved photo ID with address details e.g. Voter ID / Driving License / Aadhar Card." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aii1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aii1);
			PdfPCell aia1 =	new PdfPCell(new Paragraph("8. Employee ID proof – copy in case of corporate employee." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aia1);
			PdfPCell aib1 =	new PdfPCell(new Paragraph("10. Diagnosis supportive investigation reports (Lab/Radiology)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aib1);
			PdfPCell rt =	new PdfPCell(new Paragraph("11. Previous Doctors prescriptions/discharge summary prior to this Hospitalization." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rt.disableBorderSide(Rectangle.BOX);
			table5.addCell(rt);
			
			PdfPCell ty =	new PdfPCell(new Paragraph("12. MLC report for RTA cases." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ty.disableBorderSide(Rectangle.BOX);
			table5.addCell(ty);
			PdfPCell yu =	new PdfPCell(new Paragraph("13. Any other document that the claim processing team/ TPA requests. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			yu.disableBorderSide(Rectangle.BOX);
			table5.addCell(yu);
			PdfPCell ui =	new PdfPCell(new Paragraph("14. 24 hours admission is mandatory for availing cashless facility for any insurance except for day-care procedures approved by IRDA.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ui.disableBorderSide(Rectangle.BOX);
			table5.addCell(ui);
			PdfPCell oo =	new PdfPCell(new Paragraph("15. Room allocation will be based on your policy terms and conditions. In case of room upgrade, differential proportionate charges on final amount will have to be borne by the patient. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			oo.disableBorderSide(Rectangle.BOX);
			table5.addCell(oo);
			PdfPCell pp =	new PdfPCell(new Paragraph("16. In case of a package upgradation as per room category, differential package amount will have to be borne by the Patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			pp.disableBorderSide(Rectangle.BOX);
			table5.addCell(pp);
			PdfPCell ff =	new PdfPCell(new Paragraph("17. Non-medical expenses are not borne by the insurance companies as listed by IRDA including taxes, administrative charges, Food and beverages, consumables, medical record and DMO charges. These expenses will have to be borne by the individual." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ff.disableBorderSide(Rectangle.BOX);
			table5.addCell(ff);
			PdfPCell bb =	new PdfPCell(new Paragraph("18. Please check with your insurance company for any co-payment clause, sublimit on specific procedures as Hospitals is not liable to inform you in this regard. Individual will be responsible for payment as per the clause.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			bb.disableBorderSide(Rectangle.BOX);
			table5.addCell(bb);
			
			PdfPCell gg =	new PdfPCell(new Paragraph("19. The Hospital will process the preauthorization and any query received from the Insurance, however, in case TPA/Insurance approval is denied by your Insurance company, patient will be responsible for payment of Hospital bills." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gg.disableBorderSide(Rectangle.BOX);
			table5.addCell(gg);
			PdfPCell ss =	new PdfPCell(new Paragraph("20. Insurance follow-up for approvals also need to be done from patient end, as Hospital is only facilitating the processing." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ss.disableBorderSide(Rectangle.BOX);
			table5.addCell(ss);
			PdfPCell dd =	new PdfPCell(new Paragraph("21. No discharges will be done on Sunday & Holidays for Insurance Patients." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			dd.disableBorderSide(Rectangle.BOX);
			table5.addCell(dd);
			PdfPCell tt =	new PdfPCell(new Paragraph("22. Final discharge enhancement request if any will be sent between 10am to 2pm only." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tt.disableBorderSide(Rectangle.BOX);
			table5.addCell(tt);
			PdfPCell rr =	new PdfPCell(new Paragraph("23. No find bill will be sent to the TPA’s after 2pm." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rr.disableBorderSide(Rectangle.BOX);
			table5.addCell(rr);
			PdfPCell ww =	new PdfPCell(new Paragraph("For any further details & clarifications contact insurance desk- Extension No: 1047 / 1339 / 1030.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ww.disableBorderSide(Rectangle.BOX);
			table5.addCell(ww);
			document.add(table5);
			
			document.add(new Paragraph("\n"));
			float[] widths6={1.00f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			
			PdfPCell ee =	new PdfPCell(new Paragraph("Received By (Sign & Date):" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(ee);
			PdfPCell qq =	new PdfPCell(new Paragraph("Issued By (Sign & Date): " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(qq);
			document.add(table6);
		}
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths7={1.00f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			
			Paragraph pForm2			=	new Paragraph("ACKNOWLEDGEMENT OF COUNSELLING " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPCell nn =	new PdfPCell(new Paragraph("I ----------------------- related to Patient name ----------------------- as his/her --------------- hereby declare that I have been given full knowledge of all stated above and that the above statements are accurate to the best of my knowledge. I on behalf of the patient/ self, hereby take the responsibility of closing the bill, as generated during course of the treatment, either by cash or combination of any other modes of payment as applicable to me/ patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn);
			
			PdfPCell nn1 =	new PdfPCell(new Paragraph("Note: This is to inform you that any deposit collected from you will be refunded subject to the receipt of all the confirmed outstanding amounts from Insurance companies and sponsors. This process normally would take anywhere between 60 to 90 days. We process refund cheques bi-monthly (on the 15th and 25th of each month). We request you to kindly take note of the same and thank you for your understanding." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn1.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn1);
			
			PdfPCell MM =	new PdfPCell(new Paragraph(" Patient/Legal Guardian Name------------------- Signature: -------------------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			MM.disableBorderSide(Rectangle.BOX);
			table7.addCell(MM);
			
			
			PdfPCell II =	new PdfPCell(new Paragraph("----------TEAR THIS PART AND SEND TO CASHIER FOR DEPOSIT COLLECTION----------" ,
					FontFactory.getFont(FontFactory.TIMES_ITALIC,10,Font.NORMAL,Color.BLACK)));
			II.disableBorderSide(Rectangle.BOX);
			table7.addCell(II);
			
			PdfPCell jj =	new PdfPCell(new Paragraph("To be filled by IP Admission desk for submission to Cashier with Deposit Amount." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			jj.disableBorderSide(Rectangle.BOX);
			table7.addCell(jj);
			
			PdfPCell gh =	new PdfPCell(new Paragraph("Dear Cashier," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gh.disableBorderSide(Rectangle.BOX);
			table7.addCell(gh);
			
			PdfPCell hj =	new PdfPCell(new Paragraph("Please accept deposit of amount INR------------/- (In Words ------------------------------) in cash/ via credit or debit card from patient name ------------------------Patient Id-------------------- towards admission in Room Number------------, Bed Number ----------------, On floor -------------- On date ----/-----/-----, Time ------ AM/PM." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			hj.disableBorderSide(Rectangle.BOX);
			table7.addCell(hj);
			
			PdfPCell gf =	new PdfPCell(new Paragraph("IP Admission Desk Representative Name, Sign with Date: ----------------, ----------------------, ----/-----/------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gf.disableBorderSide(Rectangle.BOX);
			table7.addCell(gf);
			
			document.add(table7);
			
			session.beginTransaction();
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fcId;
		//return String.valueOf(indentHeaderId);
	}	
	public String surgicalPkgCouncelReprint (String fcId,HttpServletRequest request) {
		log.info("-----------------printSurgicalConselling--------------------");
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try{
			
			String	patientId	=	"";
			String	patientName	=	"";
			PatientDetailsTbl	pat		=	null;
			SurgicalPackageTbl bean = null;
			ArrayList<CounsellingDiagnosisTbl> coundiag = null;
			ArrayList<CounsellingProceduresTbl> counproc = null;
		//	try{
			//	session.beginTransaction();
				bean		=	(SurgicalPackageTbl)session.createQuery("from SurgicalPackageTbl s where s.surgicalPkgId='"+fcId+"'").uniqueResult();
			//	session.getTransaction().commit();
		//	}catch(Exception e){
		//		session.getTransaction().rollback();
			//	log.error(e);
			//}
			//finally{
			//	if(session.isOpen()){session.close();}
			//}
		//	sur = (SurgicalPackageTbl)util.getObject("SurgicalPackageTbl", "surgicalPkgId", bean.getSurgicalPkgId().toString(), 0, 0l);
		
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/SurgicalCounsellingReprint"+bean.getSurgicalPkgId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			float[] widthsHeader={0.30f,0.80f};
			PdfPTable tablehaeder = new PdfPTable(widthsHeader);
			
			tablehaeder.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablehaeder.setWidthPercentage(100);
				Image qrimgH	    =	Image.getInstance(request.getRealPath("/")+"/images/continental_new_logo.png");
				//qrimgH.scaleToFit(80, 70);
				qrimgH.setAlignment(Image.LEFT);
				//qrimgH.setBorder(Rectangle.BOX);
				qrimgH.scalePercent(40);
			//	qrimgH.setAlignment(Image.ALIGN_CENTER);
				PdfPCell n11HHImg = new PdfPCell();
				//n11HHImg.setColspan(2);
		    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
		    	//n11HHImg.setFixedHeight(70f);
		    	n11HHImg.addElement(qrimgH);
		    	tablehaeder.addCell(n11HHImg);
			
		    	Paragraph pForm1			=	new Paragraph("FINANCIAL COUNSELLING FORM (SURGICAL PROCEDURES-WITH PACKAGE)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			//document.add(pForm1);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			//n1M1.setBorder(Rectangle.BOX);
			//n1M1.setColspan(2);
			n1M1.addElement(pForm1);	
			tablehaeder.addCell(n1M1);

			document.add(tablehaeder);
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
					patientId		=		bean.getPatientDetailsTbl().getPatientId();
					
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
			}else{
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
			}
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
				patientId		=		bean.getPatientDetailsTbl().getPatientId();
				if(pat!=null){
					patientName = util.getPatientFullName(pat);
				}
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}else{
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}
			Date adm= bean.getAdmissionDate();
			String admDate = sdf1.format(adm);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Date of Admission  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			

			if(bean!=null && bean.getMsCustAcctGrpSpTbl()!=null && bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){
				MsCustAcctGrpSpTbl rate = new MsCustAcctGrpSpTbl();
				rate = (MsCustAcctGrpSpTbl)util.getObject("MsCustAcctGrpSpTbl", "custAcctGrpSpCode", bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), 0, 0l);
				if(rate!=null){
					String rateType = getDescFromId("custAcctGrpSpCode", "custAcctGrpSpDesc", "MsCustAcctGrpSpTbl",  bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode());
				
				PdfPCell g1 =	new PdfPCell(new Paragraph("Payer Group " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell g2 =	new PdfPCell(new Paragraph(""+rateType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(g1);
				table.addCell(g2);
				}
			}
			if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
				MsCustomerSpTbl custsp = new MsCustomerSpTbl();
				custsp = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", bean.getMsCustomerSpTbl().getCustomerSpCode(), 0, 0l);
				if(custsp!=null){
					String custspType = getDescFromId("customerSpCode", "name1", "MsCustomerSpTbl",  bean.getMsCustomerSpTbl().getCustomerSpCode());
				
				PdfPCell h1 =	new PdfPCell(new Paragraph("Payer Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell h2 =	new PdfPCell(new Paragraph(""+custspType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(h1);
				table.addCell(h2);
				}
			}
			if(bean.getMasterPayerInsuranceTbl()!=null && bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode()!=null){
				MasterPayerInsuranceTbl payer = new MasterPayerInsuranceTbl();
				payer = (MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode(), 0, 0l);
				if(payer!=null){
					String payerType = getDescFromId("payerInsuranceCode", "payerInsuranceDesc", "MasterPayerInsuranceTbl",  bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode());
				
				PdfPCell i1 =	new PdfPCell(new Paragraph("Payer SubCategory  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell i2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(i1);
				table.addCell(i2);
				}
			}
			if(bean.getTotalInsured()!=null){
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+bean.getTotalInsured(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
			else{
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
		
			PdfPCell d1 =	new PdfPCell(new Paragraph("Room Opted  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new Paragraph(""+bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d1);
			table.addCell(d2);
			if(bean.getMasterRateTypeTblUpgrade()!=null && bean.getMasterRateTypeTblUpgrade().getRateTypeId()!=null){
			PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d82 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblUpgrade().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d81);
			table.addCell(d82);
			}else{
				PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d82 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d81);
				table.addCell(d82);
			}
			PdfPCell k1 =	new PdfPCell(new Paragraph("Room Rent  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph(""+bean.getRoomRent(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k1);
			table.addCell(k2);
			
			PdfPCell e1 =	new PdfPCell(new Paragraph("Estimated Days of Hospital Stay  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getEstimatedDays(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
			
			
			if(bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null){
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				dept = (MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", bean.getMasterDepartmentTbl().getDeptId().toString(), 0, 0l);
				if(dept!=null){
					String deptType = getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",  bean.getMasterDepartmentTbl().getDeptId().toString());
				PdfPCell d15 =	new PdfPCell(new Paragraph("Speciality  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d25 =	new PdfPCell(new Paragraph(""+deptType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d15);
				table.addCell(d25);
				}
			}
			
			if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
				EmpDetailsTbl emp = new EmpDetailsTbl();
				emp = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", bean.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
				if(emp!=null){
					String empType = getDescFromId("employeeId", "firstName", "EmpDetailsTbl",  bean.getEmpDetailsTbl().getEmployeeId().toString());
					String empTypesur = getDescFromId("employeeId", "lastName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
				PdfPCell d17 =	new PdfPCell(new Paragraph("Admitting Doctor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d27 =	new PdfPCell(new Paragraph("Dr"+" "+empType+" "+empTypesur,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d17);
				table.addCell(d27);
				}
			}
		
			PdfPCell k14 =	new PdfPCell(new Paragraph("Consultation Fee  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k24 =	new PdfPCell(new Paragraph(""+bean.getConsultationFee(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k14);
			table.addCell(k24);
			document.add(table);

			coundiag = (ArrayList<CounsellingDiagnosisTbl>) session.createQuery("from CounsellingDiagnosisTbl p where p.surgicalPackageTbl.surgicalPkgId='"+bean.getSurgicalPkgId()+"'").list();
		if(coundiag!=null && coundiag.size()>0){
			float[] widthsDR={0.50f,0.50f};
			 
			PdfPTable table15 = new PdfPTable(widthsDR);
			table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table15.setWidthPercentage(100);
			
			PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d16.disableBorderSide(Rectangle.RIGHT);
			
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Diagnosis Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			d22.enableBorderSide(Rectangle.RIGHT);
			
			/*PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			d16.enableBorderSide(Rectangle.RIGHT);*/
			
			table15.addCell(d16);
			table15.addCell(d22);
			//table15.addCell(d3);
			
			document.add(table15);
			
			float[] widthsDR1={0.50f,0.50f};
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			int sNo=0;
			Double price=0.00;
			String matDesc="";
			
			
			
				for (CounsellingDiagnosisTbl services : coundiag) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.disableBorderSide(Rectangle.RIGHT);
					table22.addCell(e10);
					//material Id
					
					//material description
					matDesc = "";
					if(services!=null){
						if(services.getMasterIcdCodesTbl()!= null && !services.getMasterIcdCodesTbl().getIcdCodeId().equals("")){
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
						
					}
					PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e111.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e111);
					// Requested qty
					/*price = (double) 0.00;
					if(services.getPrice()!=null && !services.getPrice().equals("")){
						price = services.getPrice();
					}else{
						price = services.getPrice();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e15);*/
				}
			
			document.add(table22);
			
		}
		

		counproc = (ArrayList<CounsellingProceduresTbl>) session.createQuery("from CounsellingProceduresTbl p where p.surgicalPackageTbl.surgicalPkgId='"+bean.getSurgicalPkgId()+"'").list();
	if(counproc!=null && counproc.size()>0){
		float[] widthsDR={0.10f,0.70f,0.20f};
		 
		PdfPTable table15 = new PdfPTable(widthsDR);
		table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table15.setWidthPercentage(100);
		
		PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		d16.enableBorderSide(Rectangle.LEFT);
		
		
		PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Procedure/Surgery ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		d22.disableBorderSide(Rectangle.BOX);
		
		PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		d3.enableBorderSide(Rectangle.RIGHT);
		
		table15.addCell(d16);
		table15.addCell(d22);
		table15.addCell(d3);
		
		document.add(table15);
		
		float[] widthsDR1={0.10f,0.70f,0.20f};
		PdfPTable table22 = new PdfPTable(widthsDR1);
		table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table22.setWidthPercentage(100);
		int sNo=0;
		Double price=0.00;
		String matDesc="";
		
		
		
			for (CounsellingProceduresTbl surgery : counproc) {
				sNo = sNo+1;
				PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				e10.enableBorderSide(Rectangle.LEFT);
				table22.addCell(e10);
				//material Id
				
				//material description
				matDesc = "";
				if(surgery!=null){
					if(surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!= null && !surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
						matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}else{
						matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					
				}
				PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e111.disableBorderSide(Rectangle.BOX);
				table22.addCell(e111);
				// Requested qty
				price = (double) 0.00;
				if(surgery.getPrice()!=null && !surgery.getPrice().equals("")){
					price = surgery.getPrice();
				}else{
					price = surgery.getPrice();
				}
				PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				e15.enableBorderSide(Rectangle.RIGHT);
				table22.addCell(e15);
			}
		
		document.add(table22);
		
	}
		
		
		
		float[] widthsDR={0.50f,0.50f,};
		 
		PdfPTable tableot = new PdfPTable(widthsDR);
		tableot.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		tableot.setWidthPercentage(100);
		
		if(bean.getPackageInclusions()!=null){
			PdfPCell p1 =	new PdfPCell(new Paragraph("Package Inclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getPackageInclusions(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p1);
			tableot.addCell(p2);
		}else{
			PdfPCell p1 =	new PdfPCell(new Paragraph("Package Inclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p1);
			tableot.addCell(p2);
		}
		if(bean.getPackageExclusions()!=null){
			PdfPCell p17 =	new PdfPCell(new Paragraph("Package Exclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p27 =	new PdfPCell(new Paragraph(""+bean.getPackageExclusions(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p17);
			tableot.addCell(p27);
		}else{
			PdfPCell p17 =	new PdfPCell(new Paragraph("Package Exclusions  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p27 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p17);
			tableot.addCell(p27);
		}
		if(bean.getAddAdminCharge()!=null){
			PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getAddAdminCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(dd11);
			tableot.addCell(dd12);
		}else{
			PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(dd11);
			tableot.addCell(dd12);
		}
			if(bean.getOtherDetails()!=null){
			PdfPCell p1 =	new PdfPCell(new Paragraph("Other Details  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getOtherDetails(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(p1);
			tableot.addCell(p2);
			}else{
				PdfPCell p1 =	new PdfPCell(new Paragraph("Other Details  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell p2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				tableot.addCell(p1);
				tableot.addCell(p2);
			}
			if(bean.getImplants()!=null){
			PdfPCell q1 =	new PdfPCell(new Paragraph("Implants(Approximately)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getImplants(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(q1);
			tableot.addCell(q2);
			}else{
				PdfPCell q1 =	new PdfPCell(new Paragraph("Implants(Approximately)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell q2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				tableot.addCell(q1);
				tableot.addCell(q2);
			}
			
			PdfPCell q71 =	new PdfPCell(new Paragraph("Estimated Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q72 =	new PdfPCell(new Paragraph(""+bean.getTotalEstimation(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tableot.addCell(q71);
			tableot.addCell(q72);
			document.add(tableot);
		
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths1={1.00f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell aa =	new PdfPCell(new Paragraph("NOTE  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aa);
			Paragraph p = new Paragraph("1. Two surgeries done at same sitting with same speciality Doctor.50% will be charged for second surgery (whichever is lower than first surgery package cost)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ab =	new PdfPCell(p);
			ab.disableBorderSide(Rectangle.BOX);
			table1.addCell(ab);
			Paragraph p11 = new Paragraph("2. Package price is applicable starting from the day of surgery (if same day admission) or one day prior to the surgery (if already admitted)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p11.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ac =	new PdfPCell(p11);
			ac.disableBorderSide(Rectangle.BOX);
			table1.addCell(ac);
			Paragraph p12 =	new Paragraph("3. Actual treatment cost is subject to the Patient’s condition and progress during the Hospital’s stay and treatment." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p12.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ad =	new PdfPCell(p12);
			ad.disableBorderSide(Rectangle.BOX);
			table1.addCell(ad);
			Paragraph p13 = new Paragraph("4. In case of surgical complications, package price is not applicable. Treatment cost will be on actual basis. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p13.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell ae =	new PdfPCell(p13);
			ae.disableBorderSide(Rectangle.BOX);
			table1.addCell(ae);
			Paragraph p14 = new Paragraph("5. For package cases special high valve drugs, consumables, investigations may be charged in addition to the package." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p14.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			PdfPCell af =	new PdfPCell(p14);
			af.disableBorderSide(Rectangle.BOX);
			table1.addCell(af);
			PdfPCell ag =	new PdfPCell(new Paragraph("6. 100% advance of the package price or the estimated cost of treatment shall be paid at the time of admission by Cash or Credit Card. Cheques will not be accepted." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag.disableBorderSide(Rectangle.BOX);
			table1.addCell(ag);
			PdfPCell ah =	new PdfPCell(new Paragraph("7. Cost of treatment for conditions (e.g. Diabetes, Hypertension) other than for which Patient is admitted , would not be part of surgery cost and will be charged extra." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah.disableBorderSide(Rectangle.BOX);
			table1.addCell(ah);
			PdfPCell ai =	new PdfPCell(new Paragraph("8. All Patients are required to maintain positive cash Balance (Rs. 10000 to Rs. 15000) if applicable that will be refunded as against the final bill at the time of discharge." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai.disableBorderSide(Rectangle.BOX);
			table1.addCell(ai);
			
			PdfPCell aig =	new PdfPCell(new Paragraph("9. Package will not be downgraded at anytime during the stay of Patient. Upon the request of the Patient, package can be upgraded at the applicable tariff." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aig.disableBorderSide(Rectangle.BOX);
			table1.addCell(aig);
			
			PdfPCell aiga =	new PdfPCell(new Paragraph("10. In case a refund is applicable to a bill, the Patient will be the sole person who is entitied for the refund. An undertaking letter needs to be produced and submitted to Billing department if a nominee / legal guardian is nominated for the same. The undertaking should be duly signed by the Patient / legal guardian." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aiga.disableBorderSide(Rectangle.BOX);
			table1.addCell(aiga);
			
			PdfPCell aigaa =	new PdfPCell(new Paragraph("11. Refund if any will be made only via Cheques / NEFT." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaa);
			
			PdfPCell aigas =	new PdfPCell(new Paragraph("12. Discharge medication will not be part of the Inpatient treatment cost. Same can be bought separately from Hospital’s retail Pharmacy outlet." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigas.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigas);
			
			PdfPCell aigaD =	new PdfPCell(new Paragraph("13. Double occupancy is not allowed as per Hospital’s policy. In case the Patient is moved to OT/ICU, attenders would be required to vacate the room.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaD.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaD);
			
			PdfPCell aii =	new PdfPCell(new Paragraph("Declaration by the Patient:" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aii.disableBorderSide(Rectangle.BOX);
			table1.addCell(aii);
			PdfPCell aia =	new PdfPCell(new Paragraph("1. I agree to permit Clinical photography / videotaping of the procedure performed on the patient   Yes-----/No------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia.disableBorderSide(Rectangle.BOX);
			table1.addCell(aia);
			PdfPCell aib =	new PdfPCell(new Paragraph("2. I have understood everything explained to me. I guarantee to adhere by the hospital’s schedule of charges against my Patient Medical requirement/consumption & hence take full responsibility of clearing the bill & balance." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib.disableBorderSide(Rectangle.BOX);
			table1.addCell(aib);
			PdfPCell aic =	new PdfPCell(new Paragraph("3. I have been counselled for investigations, treatment and consumables & have given my consent for the same" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic.disableBorderSide(Rectangle.BOX);
			table1.addCell(aic);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			float[] widths2={0.50f,0.50f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Name of the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a21 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a11);
			table2.addCell(a21);
			
			PdfPCell b11 =	new PdfPCell(new Paragraph("Signature of the Patient  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b11);
			table2.addCell(b21);
			
			
			PdfPCell c11 =	new PdfPCell(new Paragraph("Name of the next of kin (Person responsible for payment of Hospital bills)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c11);
			table2.addCell(c21);
			
			PdfPCell a112 =	new PdfPCell(new Paragraph("Relation with the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a112);
			table2.addCell(a212);
			
			PdfPCell b112 =	new PdfPCell(new Paragraph("Signature of the next of kin  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b112);
			table2.addCell(b212);
			
			
			PdfPCell c112=	new PdfPCell(new Paragraph("Name of the Counsellor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c212 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c112);
			table2.addCell(c212);
			
			PdfPCell c113 =	new PdfPCell(new Paragraph("Signature of the Counsellor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c213 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c113);
			table2.addCell(c213);
			
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			float[] widths4={1.00f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell aic1 =	new PdfPCell(new Paragraph("Estimation given is applicable for a limited period of time and is subject to change in case the pricing undergoes a revision" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic1.disableBorderSide(Rectangle.BOX);
			table4.addCell(aic1);
			
			document.add(table4);
		if(bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().toString().startsWith("X0")){
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths5={1.00f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			Paragraph pForm21			=	new Paragraph("INSURANCE TERMS & CONDITIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm21.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm21);
			PdfPCell ab1 =	new PdfPCell(new Paragraph("Dear Sir / Madam," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ab1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ab1);
			
			PdfPCell ac1 =	new PdfPCell(new Paragraph("Please note following terms & conditions for availing cashless insurance facility.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ac1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ac1);
			PdfPCell ad1 =	new PdfPCell(new Paragraph("1. Timing for Preauthorization submission are 8am to 7pm on all days. Preauthorization TAT for insurance processing would be minimum 3-4 hour or more depending on the Insurance company. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ad1);
			PdfPCell ae1 =	new PdfPCell(new Paragraph("2. Following patient details are required by Insurance Company for preauthorization. Unless all the necessary documents are received from patient/ attender preauthorization cannot be processed by the Hospital.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ae1);
			PdfPCell af1 =	new PdfPCell(new Paragraph("3. Claim Form ---- Part A: duly completed by the insured on the prescribed format. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af1.disableBorderSide(Rectangle.BOX);
			table5.addCell(af1);
			PdfPCell ag1 =	new PdfPCell(new Paragraph("4. Claim Form ---- Part B: duly completed and signed by the hospital authorities." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ag1);
			PdfPCell ah1 =	new PdfPCell(new Paragraph("5. Pre-authorization request in original duly signed by the insured and the Hospital." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ah1);
			PdfPCell ai1 =	new PdfPCell(new Paragraph("6. TPA ID card ------ Xerox copy." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ai1);
			
			PdfPCell aii1 =	new PdfPCell(new Paragraph("7. Any other Govt. approved photo ID with address details e.g. Voter ID / Driving License / Aadhar Card." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aii1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aii1);
			PdfPCell aia1 =	new PdfPCell(new Paragraph("8. Employee ID proof – copy in case of corporate employee." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aia1);
			PdfPCell aib1 =	new PdfPCell(new Paragraph("10. Diagnosis supportive investigation reports (Lab/Radiology)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aib1);
			PdfPCell rt =	new PdfPCell(new Paragraph("11. Previous Doctors prescriptions/discharge summary prior to this Hospitalization." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rt.disableBorderSide(Rectangle.BOX);
			table5.addCell(rt);
			
			PdfPCell ty =	new PdfPCell(new Paragraph("12. MLC report for RTA cases." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ty.disableBorderSide(Rectangle.BOX);
			table5.addCell(ty);
			PdfPCell yu =	new PdfPCell(new Paragraph("13. Any other document that the claim processing team/ TPA requests. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			yu.disableBorderSide(Rectangle.BOX);
			table5.addCell(yu);
			PdfPCell ui =	new PdfPCell(new Paragraph("14. 24 hours admission is mandatory for availing cashless facility for any insurance except for day-care procedures approved by IRDA.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ui.disableBorderSide(Rectangle.BOX);
			table5.addCell(ui);
			PdfPCell oo =	new PdfPCell(new Paragraph("15. Room allocation will be based on your policy terms and conditions. In case of room upgrade, differential proportionate charges on final amount will have to be borne by the patient. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			oo.disableBorderSide(Rectangle.BOX);
			table5.addCell(oo);
			PdfPCell pp =	new PdfPCell(new Paragraph("16. In case of a package upgradation as per room category, differential package amount will have to be borne by the Patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			pp.disableBorderSide(Rectangle.BOX);
			table5.addCell(pp);
			PdfPCell ff =	new PdfPCell(new Paragraph("17. Non-medical expenses are not borne by the insurance companies as listed by IRDA including taxes, administrative charges, Food and beverages, consumables, medical record and DMO charges. These expenses will have to be borne by the individual." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ff.disableBorderSide(Rectangle.BOX);
			table5.addCell(ff);
			PdfPCell bb =	new PdfPCell(new Paragraph("18. Please check with your insurance company for any co-payment clause, sublimit on specific procedures as Hospitals is not liable to inform you in this regard. Individual will be responsible for payment as per the clause.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			bb.disableBorderSide(Rectangle.BOX);
			table5.addCell(bb);
			
			PdfPCell gg =	new PdfPCell(new Paragraph("19. The Hospital will process the preauthorization and any query received from the Insurance, however, in case TPA/Insurance approval is denied by your Insurance company, patient will be responsible for payment of Hospital bills." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gg.disableBorderSide(Rectangle.BOX);
			table5.addCell(gg);
			PdfPCell ss =	new PdfPCell(new Paragraph("20. Insurance follow-up for approvals also need to be done from patient end, as Hospital is only facilitating the processing." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ss.disableBorderSide(Rectangle.BOX);
			table5.addCell(ss);
			PdfPCell dd =	new PdfPCell(new Paragraph("21. No discharges will be done on Sunday & Holidays for Insurance Patients." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			dd.disableBorderSide(Rectangle.BOX);
			table5.addCell(dd);
			PdfPCell tt =	new PdfPCell(new Paragraph("22. Final discharge enhancement request if any will be sent between 10am to 2pm only." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tt.disableBorderSide(Rectangle.BOX);
			table5.addCell(tt);
			PdfPCell rr =	new PdfPCell(new Paragraph("23. No find bill will be sent to the TPA’s after 2pm." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rr.disableBorderSide(Rectangle.BOX);
			table5.addCell(rr);
			PdfPCell ww =	new PdfPCell(new Paragraph("For any further details & clarifications contact insurance desk- Extension No: 1047 / 1339 / 1030.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ww.disableBorderSide(Rectangle.BOX);
			table5.addCell(ww);
			document.add(table5);
			
			document.add(new Paragraph("\n"));
			float[] widths6={1.00f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			
			PdfPCell ee =	new PdfPCell(new Paragraph("Received By (Sign & Date):" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(ee);
			PdfPCell qq =	new PdfPCell(new Paragraph("Issued By (Sign & Date): " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(qq);
			document.add(table6);
		}
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths7={1.00f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			
			Paragraph pForm2			=	new Paragraph("ACKNOWLEDGEMENT OF COUNSELLING " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			PdfPCell nn =	new PdfPCell(new Paragraph("I ----------------------- related to Patient name ----------------------- as his/her --------------- hereby declare that I have been given full knowledge of all stated above and that the above statements are accurate to the best of my knowledge. I on behalf of the patient/ self, hereby take the responsibility of closing the bill, as generated during course of the treatment, either by cash or combination of any other modes of payment as applicable to me/ patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn);
			
			PdfPCell nn1 =	new PdfPCell(new Paragraph("Note: This is to inform you that any deposit collected from you will be refunded subject to the receipt of all the confirmed outstanding amounts from Insurance companies and sponsors. This process normally would take anywhere between 60 to 90 days. We process refund cheques bi-monthly (on the 15th and 25th of each month). We request you to kindly take note of the same and thank you for your understanding." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn1.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn1);
			
			PdfPCell MM =	new PdfPCell(new Paragraph(" Patient/Legal Guardian Name-------------------Signature: -------------------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			MM.disableBorderSide(Rectangle.BOX);
			table7.addCell(MM);
			
			
			PdfPCell II =	new PdfPCell(new Paragraph("----------TEAR THIS PART AND SEND TO CASHIER FOR DEPOSIT COLLECTION----------" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			II.disableBorderSide(Rectangle.BOX);
			table7.addCell(II);
			
			PdfPCell jj =	new PdfPCell(new Paragraph("To be filled by IP Admission desk for submission to Cashier with Deposit Amount." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			jj.disableBorderSide(Rectangle.BOX);
			table7.addCell(jj);
			
			PdfPCell gh =	new PdfPCell(new Paragraph("Dear Cashier," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gh.disableBorderSide(Rectangle.BOX);
			table7.addCell(gh);
			
			PdfPCell hj =	new PdfPCell(new Paragraph("Please accept deposit of amount INR------------/- (In Words ------------------------------) in cash/ via credit or debit card from patient name ------------------------Patient Id-------------------- towards admission in Room Number------------, Bed Number ----------------, On floor -------------- On date ----/-----/-----, Time ------ AM/PM." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			hj.disableBorderSide(Rectangle.BOX);
			table7.addCell(hj);
			
			PdfPCell gf =	new PdfPCell(new Paragraph("IP Admission Desk Representative Name, Sign with Date: ----------------, ----------------------, ----/-----/------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gf.disableBorderSide(Rectangle.BOX);
			table7.addCell(gf);
			
			document.add(table7);
			
			session.beginTransaction();
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fcId;
		//return String.valueOf(indentHeaderId);
	}	
	public String surgicalNonpkgCouncelReprint (String fcId,HttpServletRequest request) {
		log.info("-----------------surgicalNonpkgCouncelReprint--------------------");
		System.out.println("-----------------surgicalNonpkgCouncelReprint----------------------");
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try{
			String	patientId	=	"";
			String	patientName	=	"";
			PatientDetailsTbl	pat		=	new PatientDetailsTbl() ;
			ArrayList<CounsellingDiagnosisTbl> coundiag = null;
			ArrayList<CounsellingProceduresTbl> counproc = null;
			SurgicalNonPackageTbl bean = null;
			//try{
			//	session.beginTransaction();
				bean		=	(SurgicalNonPackageTbl)session.createQuery("from SurgicalNonPackageTbl s where s.surgicalNonPkgId='"+fcId+"'").uniqueResult();
			//	session.getTransaction().commit();
			//}catch(Exception e){
			//	session.getTransaction().rollback();
			//	log.error(e);
			//}
			//finally{
			//	if(session.isOpen()){session.close();}
			//}
			//nonsur = (SurgicalNonPackageTbl)util.getObject("SurgicalNonPackageTbl", "surgicalNonPkgId", bean.getSurgicalNonPkgId().toString(), 0, 0l);
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/NonSurgicalCounsellingReprint"+bean.getSurgicalNonPkgId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();

			float[] widthsHeader={0.30f,0.80f};
			PdfPTable tablehaeder = new PdfPTable(widthsHeader);
			
			tablehaeder.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tablehaeder.setWidthPercentage(100);
				Image qrimgH	    =	Image.getInstance(request.getRealPath("/")+"/images/continental_new_logo.png");
				//qrimgH.scaleToFit(80, 70);
				//qrimgH.setAlignment(Image.ALIGN_CENTER);
				qrimgH.setAlignment(Image.LEFT);
				qrimgH.scalePercent(40);
				PdfPCell n11HHImg = new PdfPCell();
				//n11HHImg.setColspan(2);
		    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
		    	//n11HHImg.setFixedHeight(70f);
		    	n11HHImg.addElement(qrimgH);
		    	tablehaeder.addCell(n11HHImg);
			
		    	Paragraph pForm1			=	new Paragraph("FINANCIAL COUNSELLING FORM (SURGICAL PROCEDURES-WITHOUT PACKAGE)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			
			//document.add(pForm1);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			//n1M1.setColspan(2);
			n1M1.addElement(pForm1);	
			tablehaeder.addCell(n1M1);

			document.add(tablehaeder);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
					patientId		=		bean.getPatientDetailsTbl().getPatientId();
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
				
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
			}else{
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);	
			}
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
				pat = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(), 0, 0l);
				if(pat!=null){
					patientName = util.getPatientFullName(pat);
				}
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}else{
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
			}
			Date Dat = bean.getAdmissionDate();
			String admDate = sdf1.format(Dat);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Date of Admission  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			if(bean!=null && bean.getMsCustAcctGrpSpTbl()!=null && bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){
				MsCustAcctGrpSpTbl rate = new MsCustAcctGrpSpTbl();
				rate = (MsCustAcctGrpSpTbl)util.getObject("MsCustAcctGrpSpTbl", "custAcctGrpSpCode", bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), 0, 0l);
				if(rate!=null){
					String rateType = getDescFromId("custAcctGrpSpCode", "custAcctGrpSpDesc", "MsCustAcctGrpSpTbl",  bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode());
					PdfPCell g1 =	new PdfPCell(new Paragraph("Rate Type  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell g2 =	new PdfPCell(new Paragraph(""+rateType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(g1);
					table.addCell(g2);
				}
			}
			if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
				MsCustomerSpTbl custsp = new MsCustomerSpTbl();
				custsp = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", bean.getMsCustomerSpTbl().getCustomerSpCode(), 0, 0l);
				if(custsp!=null){
					String custspType = getDescFromId("customerSpCode", "name1", "MsCustomerSpTbl",  bean.getMsCustomerSpTbl().getCustomerSpCode());
					PdfPCell h1 =	new PdfPCell(new Paragraph("Payer Category  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell h2 =	new PdfPCell(new Paragraph(""+custspType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(h1);
					table.addCell(h2);
				}
			}
			if(bean.getMasterPayerInsuranceTbl()!=null && bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode()!=null){
				MasterPayerInsuranceTbl payer = new MasterPayerInsuranceTbl();
				payer = (MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode(), 0, 0l);
				if(payer!=null){
					String payerType = getDescFromId("payerInsuranceCode", "payerInsuranceDesc", "MasterPayerInsuranceTbl",  bean.getMasterPayerInsuranceTbl().getPayerInsuranceCode());
					PdfPCell i1 =	new PdfPCell(new Paragraph("Payer SubCategory  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell i2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(i1);
					table.addCell(i2);
				}
			}
			if(bean.getTotalInsured()!=null){
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+bean.getTotalInsured(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}else{
				PdfPCell j1 =	new PdfPCell(new Paragraph("Total sum Insured  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(j1);
				table.addCell(j2);
			}
		if(bean.getMasterRateTypeTblByRateTypeIdEligible()!=null && bean.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeId()!=null){
			PdfPCell e1 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblByRateTypeIdEligible().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
		}else{
			PdfPCell e1 =	new PdfPCell(new Paragraph("Room Eligible  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
		}
			PdfPCell f1 =	new PdfPCell(new Paragraph("Room Opted  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph(""+bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(f1);
			table.addCell(f2);
			
			if(bean.getMasterRateTypeTblByRateTypeIdUpgrade()!=null && bean.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeId()!=null){
				PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d82 =	new PdfPCell(new Paragraph(""+bean.getMasterRateTypeTblByRateTypeIdUpgrade().getRateTypeDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d81);
				table.addCell(d82);
				}else{
					PdfPCell d81 =	new PdfPCell(new Paragraph("Room Upgraded  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell d82 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table.addCell(d81);
					table.addCell(d82);
				}
			PdfPCell k1 =	new PdfPCell(new Paragraph("Room Rent  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell k2 =	new PdfPCell(new Paragraph(""+bean.getRoomRent(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(k1);
			table.addCell(k2);
			
			PdfPCell e1 =	new PdfPCell(new Paragraph("Estimated Days of Hospital Stay  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new Paragraph(""+bean.getEstimatedDays(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
		
			
			if(bean.getMasterDepartmentTbl()!=null && bean.getMasterDepartmentTbl().getDeptId()!=null){
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				dept = (MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", bean.getMasterDepartmentTbl().getDeptId().toString(), 0, 0l);
				if(dept!=null){
					String deptType = getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",  bean.getMasterDepartmentTbl().getDeptId().toString());
				PdfPCell d1 =	new PdfPCell(new Paragraph("Speciality  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell d2 =	new PdfPCell(new Paragraph(""+deptType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(d1);
				table.addCell(d2);
				}
			}
			
			if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
				EmpDetailsTbl emp =new EmpDetailsTbl();
				emp =  (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId",bean.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
				if(emp!=null){
					String empType = getDescFromId("employeeId", "firstName", "EmpDetailsTbl", bean.getEmpDetailsTbl().getEmployeeId().toString());
					String empTypesur = getDescFromId("employeeId", "lastName", "EmpDetailsTbl",bean.getEmpDetailsTbl().getEmployeeId().toString());
			PdfPCell d1 =	new PdfPCell(new Paragraph("Admitting Doctor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new Paragraph("Dr"+" "+empType+" "+empTypesur,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d1);
			table.addCell(d2);
			}
		}
			PdfPCell m18 =	new PdfPCell(new Paragraph("Doctor Fee " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell m28 =	new PdfPCell(new Paragraph(""+bean.getConsultationFee(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(m18);
			table.addCell(m28);
			if(bean.getAddAdminCharge()!=null){
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph(""+bean.getAddAdminCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}else{
				PdfPCell dd11 =	new PdfPCell(new Paragraph("Additional Admin Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell dd12 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(dd11);
				table.addCell(dd12);
			}
			document.add(table);
			
			
			coundiag = (ArrayList<CounsellingDiagnosisTbl>) session.createQuery("from CounsellingDiagnosisTbl p where p.surgicalNonPackageTbl.surgicalNonPkgId='"+bean.getSurgicalNonPkgId()+"'").list();
			if(coundiag!=null && coundiag.size()>0){
				float[] widthsDR={0.50f,0.50f};
				 
				PdfPTable table15 = new PdfPTable(widthsDR);
				table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table15.setWidthPercentage(100);
				
				PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				//d16.disableBorderSide(Rectangle.BOX);
				d16.disableBorderSide(Rectangle.RIGHT);
				
				
				PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Diagnosis Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				d22.enableBorderSide(Rectangle.RIGHT);
				
				/*PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				//d3.disableBorderSide(Rectangle.BOX);
				d16.enableBorderSide(Rectangle.RIGHT);*/
				
				table15.addCell(d16);
				table15.addCell(d22);
				//table15.addCell(d3);
				
				document.add(table15);
				
				float[] widthsDR1={0.50f,0.50f};
				PdfPTable table22 = new PdfPTable(widthsDR1);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				int sNo=0;
				Double price=0.00;
				String matDesc="";
				
				
				
					for (CounsellingDiagnosisTbl services : coundiag) {
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						//e10.disableBorderSide(Rectangle.BOX);
						d16.disableBorderSide(Rectangle.RIGHT);
						table22.addCell(e10);
						//material Id
						
						//material description
						matDesc = "";
						if(services!=null){
							if(services.getMasterIcdCodesTbl()!= null && !services.getMasterIcdCodesTbl().getIcdCodeId().equals("")){
								matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
							}else{
								matDesc = services.getMasterIcdCodesTbl().getIcdCodeLongDesc();
							}
							
						}
						PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e111.enableBorderSide(Rectangle.RIGHT);
						table22.addCell(e111);
						// Requested qty
						/*price = (double) 0.00;
						if(services.getPrice()!=null && !services.getPrice().equals("")){
							price = services.getPrice();
						}else{
							price = services.getPrice();
						}
						PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						//e15.disableBorderSide(Rectangle.BOX);
						d16.enableBorderSide(Rectangle.RIGHT);
						table22.addCell(e15);*/
					}
				
				document.add(table22);
				
			}
			

			counproc = (ArrayList<CounsellingProceduresTbl>) session.createQuery("from CounsellingProceduresTbl p where p.surgicalNonPackageTbl.surgicalNonPkgId='"+bean.getSurgicalNonPkgId()+"'").list();
		if(counproc!=null && counproc.size()>0){
			float[] widthsDR={0.10f,0.70f,0.20f};
			 
			PdfPTable table15 = new PdfPTable(widthsDR);
			table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table15.setWidthPercentage(100);
			
			PdfPCell  d16	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			//d16.disableBorderSide(Rectangle.BOX);
			d16.enableBorderSide(Rectangle.LEFT);
			
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph(" Procedure/Surgery ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			d22.disableBorderSide(Rectangle.BOX);
			
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			//d3.disableBorderSide(Rectangle.BOX);
			d16.enableBorderSide(Rectangle.RIGHT);
			
			table15.addCell(d16);
			table15.addCell(d22);
			table15.addCell(d3);
			
			document.add(table15);
			
			float[] widthsDR1={0.10f,0.70f,0.20f};
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			int sNo=0;
			Double price=0.00;
			String matDesc="";
			
			
			
				for (CounsellingProceduresTbl surgery : counproc) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e10.disableBorderSide(Rectangle.BOX);
					d16.enableBorderSide(Rectangle.LEFT);
					table22.addCell(e10);
					//material Id
					
					//material description
					matDesc = "";
					if(surgery!=null){
						if(surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!= null && !surgery.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
							matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}else{
							matDesc = surgery.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						
					}
					PdfPCell  e111 = new PdfPCell(new Paragraph(matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e111.disableBorderSide(Rectangle.BOX);
					table22.addCell(e111);
					// Requested qty
					price = (double) 0.00;
					if(surgery.getPrice()!=null && !surgery.getPrice().equals("")){
						price = surgery.getPrice();
					}else{
						price = surgery.getPrice();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+price ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					//e15.disableBorderSide(Rectangle.BOX);
					d16.enableBorderSide(Rectangle.RIGHT);
					table22.addCell(e15);
				}
			
			document.add(table22);
			
		}

			
		float[] widths1t={0.50f,0.50f};
		PdfPTable table1t = new PdfPTable(widths1t);
		table1t.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1t.setWidthPercentage(100);
		
//			PdfPCell m1 =	new PdfPCell(new Paragraph("ICU Charges " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell m2 =	new PdfPCell(new Paragraph(""+bean.getIcuCharges(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(m1);
//			table1t.addCell(m2);
		
		//Added By Ashok
		PdfPCell m1 = new PdfPCell(new Paragraph("ICU Charges ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
		String icuCharges = (bean.getIcuCharges() != null) ? bean.getIcuCharges().toString() : "";
		PdfPCell m2 = new PdfPCell(new Paragraph(icuCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
		table1t.addCell(m1);
		table1t.addCell(m2);
			
			PdfPCell n1 =	new PdfPCell(new Paragraph("Pharmacy & Consumables  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell n2 =	new PdfPCell(new Paragraph(""+bean.getConsumables(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(n1);
			table1t.addCell(n2);
			
			PdfPCell o1 =	new PdfPCell(new Paragraph("Investigations  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell o2 =	new PdfPCell(new Paragraph(""+bean.getInvestigations(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(o1);
			table1t.addCell(o2);
			
			PdfPCell p1 =	new PdfPCell(new Paragraph("Consultaion & DMO Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new Paragraph(""+bean.getDmoCharge(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(p1);
			table1t.addCell(p2);
			
//			PdfPCell q1 =	new PdfPCell(new Paragraph("Cross Consultations  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell q2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(q1);
//			table1t.addCell(q2);
			PdfPCell q1 = new PdfPCell(new Paragraph("Cross Consultations ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String crossConsult = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell q2 = new PdfPCell(new Paragraph(crossConsult, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(q1);
			table1t.addCell(q2);
			
			PdfPCell r1 =	new PdfPCell(new Paragraph("Bed side procedures & Blood products " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell r2 =	new PdfPCell(new Paragraph(""+bean.getBedProcedures(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(r1);
			table1t.addCell(r2);
			
//			PdfPCell s1 =	new PdfPCell(new Paragraph("OT Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell s2 =	new PdfPCell(new Paragraph(""+bean.getOtCharges(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(s1);
//			table1t.addCell(s2);
			PdfPCell s1 = new PdfPCell(new Paragraph("OT Charges ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String otCharges = (bean.getOtCharges() != null) ? bean.getOtCharges().toString() : "";
			PdfPCell s2 = new PdfPCell(new Paragraph(otCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(s1);
			table1t.addCell(s2);
			
//			PdfPCell t1 =	new PdfPCell(new Paragraph("Surgeon1  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell t2 =	new PdfPCell(new Paragraph(""+bean.getSurgeon1(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(t1);
//			table1t.addCell(t2);
			PdfPCell t1 = new PdfPCell(new Paragraph("Surgeon1 ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String surgeon1 = (bean.getSurgeon1() != null) ? bean.getSurgeon1().toString() : "";
			PdfPCell t2 = new PdfPCell(new Paragraph(surgeon1, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));

			table1t.addCell(t1);
			table1t.addCell(t2);
			
//			PdfPCell u1 =	new PdfPCell(new Paragraph("Surgeon Fee  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell u2 =	new PdfPCell(new Paragraph(""+bean.getSurgeon2(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(u1);
//			table1t.addCell(u2);
//			
//			
//			
//			PdfPCell w1 =	new PdfPCell(new Paragraph("Anesthetists Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell w2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(w1);
//			table1t.addCell(w2);
//			
//			PdfPCell x1 =	new PdfPCell(new Paragraph("Asst Sugeon Charges  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell x2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(x1);
//			table1t.addCell(x2);
//			
//			PdfPCell y1 =	new PdfPCell(new Paragraph("Implants(Approximately)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
//			PdfPCell y2 =	new PdfPCell(new Paragraph(""+bean.getCrossConsult(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
//			table1t.addCell(y1);
//			table1t.addCell(y2);
			
			PdfPCell u1 = new PdfPCell(new Paragraph("Surgeon Fee  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String surgeonFee = (bean.getSurgeon2() != null) ? bean.getSurgeon2().toString() : "";
			PdfPCell u2 = new PdfPCell(new Paragraph(surgeonFee, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(u1);
			table1t.addCell(u2);

			PdfPCell w1 = new PdfPCell(new Paragraph("Anesthetists Charges  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String anesthetistsCharges = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell w2 = new PdfPCell(new Paragraph(anesthetistsCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(w1);
			table1t.addCell(w2);

			PdfPCell x1 = new PdfPCell(new Paragraph("Asst Surgeon Charges  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String asstSurgeonCharges = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell x2 = new PdfPCell(new Paragraph(asstSurgeonCharges, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(x1);
			table1t.addCell(x2);

			PdfPCell y1 = new PdfPCell(new Paragraph("Implants(Approximately)  ", FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK)));
			String implants = (bean.getCrossConsult() != null) ? bean.getCrossConsult().toString() : "";
			PdfPCell y2 = new PdfPCell(new Paragraph(implants, FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK)));
			table1t.addCell(y1);
			table1t.addCell(y2);


			PdfPCell q71 =	new PdfPCell(new Paragraph("Estimated Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q72 =	new PdfPCell(new Paragraph(""+bean.getTotalEstimation(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table1t.addCell(q71);
			table1t.addCell(q72);
			
	
			
			document.add(table1t);
			
			
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths1={1.00f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell aa =	new PdfPCell(new Paragraph("NOTE  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aa);
			PdfPCell ab =	new PdfPCell(new Paragraph("1. Two surgeries done at same sitting with same speciality Doctor.50% will be charged for second surgery (whichever is lower than first surgery package cost)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ab.disableBorderSide(Rectangle.BOX);
			table1.addCell(ab);
			
			PdfPCell ac =	new PdfPCell(new Paragraph("2. Package price is applicable starting from the day of surgery (if same day admission) or one day prior to the surgery (if already admitted)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ac.disableBorderSide(Rectangle.BOX);
			table1.addCell(ac);
			PdfPCell ad =	new PdfPCell(new Paragraph("3. Actual treatment cost is subject to the Patient’s condition and progress during the Hospital’s stay and treatment." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad.disableBorderSide(Rectangle.BOX);
			table1.addCell(ad);
			PdfPCell ae =	new PdfPCell(new Paragraph("4. In case of surgical complications, package price is not applicable. Treatment cost will be on actual basis. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae.disableBorderSide(Rectangle.BOX);
			table1.addCell(ae);
			PdfPCell af =	new PdfPCell(new Paragraph("5. For package cases special high valve drugs, consumables, investigations may be charged in addition to the package." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af.disableBorderSide(Rectangle.BOX);
			table1.addCell(af);
			PdfPCell ag =	new PdfPCell(new Paragraph("6. 100% advance of the package price or the estimated cost of treatment shall be paid at the time of admission by Cash or Credit Card. Cheques will not be accepted." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag.disableBorderSide(Rectangle.BOX);
			table1.addCell(ag);
			PdfPCell ah =	new PdfPCell(new Paragraph("7. Cost of treatment for conditions (e.g. Diabetes, Hypertension) other than for which Patient is admitted , would not be part of surgery cost and will be charged extra." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah.disableBorderSide(Rectangle.BOX);
			table1.addCell(ah);
			PdfPCell ai =	new PdfPCell(new Paragraph("8. All Patients are required to maintain positive cash Balance (Rs. 10000 to Rs. 15000) if applicable that will be refunded as against the final bill at the time of discharge." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai.disableBorderSide(Rectangle.BOX);
			table1.addCell(ai);
			
			PdfPCell aig =	new PdfPCell(new Paragraph("9. Package will not be downgraded at anytime during the stay of Patient. Upon the request of the Patient, package can be upgraded at the applicable tariff." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aig.disableBorderSide(Rectangle.BOX);
			table1.addCell(aig);
			
			PdfPCell aiga =	new PdfPCell(new Paragraph("10. In case a refund is applicable to a bill, the Patient will be the sole person who is entitied for the refund. An undertaking letter needs to be produced and submitted to Billing department if a nominee / legal guardian is nominated for the same. The undertaking should be duly signed by the Patient / legal guardian." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aiga.disableBorderSide(Rectangle.BOX);
			table1.addCell(aiga);
			
			PdfPCell aigaa =	new PdfPCell(new Paragraph("11. Refund if any will be made only via Cheques / NEFT." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaa);
			
			PdfPCell aigas =	new PdfPCell(new Paragraph("12. Discharge medication will not be part of the Inpatient treatment cost. Same can be bought separately from Hospital’s retail Pharmacy outlet." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigas.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigas);
			
			PdfPCell aigaD =	new PdfPCell(new Paragraph("13. Double occupancy is not allowed as per Hospital’s policy. In case the Patient is moved to OT/ICU, attenders would be required to vacate the room.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaD.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaD);
			// newly added by Venkat for Financial Counselling  Req
						PdfPCell aigaDa =	new PdfPCell(new Paragraph("14.As per Income Tax New Section 269 ST,We at Crane Hospitals cannot accept amount of 2,00,000/- or more in cash.In such cases payments are to be made through cards/online bank transfer/Demand Draft.Your coorporation will be highly appreciated." ,
								FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aigaDa.disableBorderSide(Rectangle.BOX);
			table1.addCell(aigaDa);
						// end by Venkat
			
			PdfPCell aii =	new PdfPCell(new Paragraph("Declaration by the Patient:" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
			aii.disableBorderSide(Rectangle.BOX);
			table1.addCell(aii);
			PdfPCell aia =	new PdfPCell(new Paragraph("1. I agree to permit Clinical photography / videotaping of the procedure performed on the patient   Yes-----/No------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia.disableBorderSide(Rectangle.BOX);
			table1.addCell(aia);
			PdfPCell aib =	new PdfPCell(new Paragraph("2. I have understood everything explained to me. I guarantee to adhere by the hospital’s schedule of charges against my Patient Medical requirement/consumption & hence take full responsibility of clearing the bill & balance." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib.disableBorderSide(Rectangle.BOX);
			table1.addCell(aib);
			PdfPCell aic =	new PdfPCell(new Paragraph("3. I have been counselled for investigations, treatment and consumables & have given my consent for the same" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic.disableBorderSide(Rectangle.BOX);
			table1.addCell(aic);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			float[] widths2={0.50f,0.50f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Name of the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a21 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a11);
			table2.addCell(a21);
			
			PdfPCell b11 =	new PdfPCell(new Paragraph("Signature of the Patient  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b11);
			table2.addCell(b21);
			
			
			PdfPCell c11 =	new PdfPCell(new Paragraph("Name of the next of kin (Person responsible for payment of Hospital bills)  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c11);
			table2.addCell(c21);
			
			PdfPCell a112 =	new PdfPCell(new Paragraph("Relation with the Patient " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(a112);
			table2.addCell(a212);
			
			PdfPCell b112 =	new PdfPCell(new Paragraph("Signature of the next of kin  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b212 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(b112);
			table2.addCell(b212);
			
			
			PdfPCell c112=	new PdfPCell(new Paragraph("Name of the Counsellor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c212 =	new PdfPCell(new Paragraph(""+bean.getCounselledBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c112);
			table2.addCell(c212);
			
			PdfPCell c113 =	new PdfPCell(new Paragraph("Signature of the Counsellor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c213 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(c113);
			table2.addCell(c213);
			
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			float[] widths4={1.00f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell aic1 =	new PdfPCell(new Paragraph("Estimation given is applicable for a limited period of time and is subject to change in case the pricing undergoes a revision" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aic1.disableBorderSide(Rectangle.BOX);
			table4.addCell(aic1);
			
			document.add(table4);
		if(bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004") || bean.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().toString().startsWith("X0")){
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths5={1.00f};
			PdfPTable table5 = new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			Paragraph pForm21			=	new Paragraph("INSURANCE TERMS & CONDITIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm21.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm21);
			PdfPCell ab1 =	new PdfPCell(new Paragraph("Dear Sir / Madam," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ab1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ab1);
			
			PdfPCell ac1 =	new PdfPCell(new Paragraph("Please note following terms & conditions for availing cashless insurance facility.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			ac1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ac1);
			PdfPCell ad1 =	new PdfPCell(new Paragraph("1. Timing for Preauthorization submission are 8am to 7pm on all days. Preauthorization TAT for insurance processing would be minimum 3-4 hour or more depending on the Insurance company. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ad1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ad1);
			PdfPCell ae1 =	new PdfPCell(new Paragraph("2. Following patient details are required by Insurance Company for preauthorization. Unless all the necessary documents are received from patient/ attender preauthorization cannot be processed by the Hospital.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ae1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ae1);
			PdfPCell af1 =	new PdfPCell(new Paragraph("3. Claim Form ---- Part A: duly completed by the insured on the prescribed format. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			af1.disableBorderSide(Rectangle.BOX);
			table5.addCell(af1);
			PdfPCell ag1 =	new PdfPCell(new Paragraph("4. Claim Form ---- Part B: duly completed and signed by the hospital authorities." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ag1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ag1);
			PdfPCell ah1 =	new PdfPCell(new Paragraph("5. Pre-authorization request in original duly signed by the insured and the Hospital." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ah1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ah1);
			PdfPCell ai1 =	new PdfPCell(new Paragraph("6. TPA ID card ------ Xerox copy." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ai1.disableBorderSide(Rectangle.BOX);
			table5.addCell(ai1);
			
			PdfPCell aii1 =	new PdfPCell(new Paragraph("7. Any other Govt. approved photo ID with address details e.g. Voter ID / Driving License / Aadhar Card." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aii1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aii1);
			PdfPCell aia1 =	new PdfPCell(new Paragraph("8. Employee ID proof – copy in case of corporate employee." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aia1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aia1);
			PdfPCell aib1 =	new PdfPCell(new Paragraph("10. Diagnosis supportive investigation reports (Lab/Radiology)." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			aib1.disableBorderSide(Rectangle.BOX);
			table5.addCell(aib1);
			PdfPCell rt =	new PdfPCell(new Paragraph("11. Previous Doctors prescriptions/discharge summary prior to this Hospitalization." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rt.disableBorderSide(Rectangle.BOX);
			table5.addCell(rt);
			
			PdfPCell ty =	new PdfPCell(new Paragraph("12. MLC report for RTA cases." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ty.disableBorderSide(Rectangle.BOX);
			table5.addCell(ty);
			PdfPCell yu =	new PdfPCell(new Paragraph("13. Any other document that the claim processing team/ TPA requests. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			yu.disableBorderSide(Rectangle.BOX);
			table5.addCell(yu);
			PdfPCell ui =	new PdfPCell(new Paragraph("14. 24 hours admission is mandatory for availing cashless facility for any insurance except for day-care procedures approved by IRDA.  " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ui.disableBorderSide(Rectangle.BOX);
			table5.addCell(ui);
			PdfPCell oo =	new PdfPCell(new Paragraph("15. Room allocation will be based on your policy terms and conditions. In case of room upgrade, differential proportionate charges on final amount will have to be borne by the patient. " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			oo.disableBorderSide(Rectangle.BOX);
			table5.addCell(oo);
			PdfPCell pp =	new PdfPCell(new Paragraph("16. In case of a package upgradation as per room category, differential package amount will have to be borne by the Patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			pp.disableBorderSide(Rectangle.BOX);
			table5.addCell(pp);
			PdfPCell ff =	new PdfPCell(new Paragraph("17. Non-medical expenses are not borne by the insurance companies as listed by IRDA including taxes, administrative charges, Food and beverages, consumables, medical record and DMO charges. These expenses will have to be borne by the individual." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ff.disableBorderSide(Rectangle.BOX);
			table5.addCell(ff);
			PdfPCell bb =	new PdfPCell(new Paragraph("18. Please check with your insurance company for any co-payment clause, sublimit on specific procedures as Hospitals is not liable to inform you in this regard. Individual will be responsible for payment as per the clause.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			bb.disableBorderSide(Rectangle.BOX);
			table5.addCell(bb);
			
			PdfPCell gg =	new PdfPCell(new Paragraph("19. The Hospital will process the preauthorization and any query received from the Insurance, however, in case TPA/Insurance approval is denied by your Insurance company, patient will be responsible for payment of Hospital bills." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gg.disableBorderSide(Rectangle.BOX);
			table5.addCell(gg);
			PdfPCell ss =	new PdfPCell(new Paragraph("20. Insurance follow-up for approvals also need to be done from patient end, as Hospital is only facilitating the processing." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ss.disableBorderSide(Rectangle.BOX);
			table5.addCell(ss);
			PdfPCell dd =	new PdfPCell(new Paragraph("21. No discharges will be done on Sunday & Holidays for Insurance Patients." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			dd.disableBorderSide(Rectangle.BOX);
			table5.addCell(dd);
			PdfPCell tt =	new PdfPCell(new Paragraph("22. Final discharge enhancement request if any will be sent between 10am to 2pm only." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			tt.disableBorderSide(Rectangle.BOX);
			table5.addCell(tt);
			PdfPCell rr =	new PdfPCell(new Paragraph("23. No find bill will be sent to the TPA’s after 2pm." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			rr.disableBorderSide(Rectangle.BOX);
			table5.addCell(rr);
			PdfPCell ww =	new PdfPCell(new Paragraph("For any further details & clarifications contact insurance desk- Extension No: 1047 / 1339 / 1030.." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			ww.disableBorderSide(Rectangle.BOX);
			table5.addCell(ww);
			document.add(table5);
			
			document.add(new Paragraph("\n"));
			float[] widths6={1.00f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			
			PdfPCell ee =	new PdfPCell(new Paragraph("Received By (Sign & Date):" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(ee);
			PdfPCell qq =	new PdfPCell(new Paragraph("Issued By (Sign & Date): " ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table6.addCell(qq);
			document.add(table6);
		}
			document.newPage();
			document.add(new Paragraph("\n"));
			float[] widths7={1.00f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			
			Paragraph pForm2			=	new Paragraph("ACKNOWLEDGEMENT OF COUNSELLING " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPCell nn =	new PdfPCell(new Paragraph("I ----------------------- related to Patient name ----------------------- as his/her --------------- hereby declare that I have been given full knowledge of all stated above and that the above statements are accurate to the best of my knowledge. I on behalf of the patient/ self, hereby take the responsibility of closing the bill, as generated during course of the treatment, either by cash or combination of any other modes of payment as applicable to me/ patient." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn);
			
			PdfPCell nn1 =	new PdfPCell(new Paragraph("Note: This is to inform you that any deposit collected from you will be refunded subject to the receipt of all the confirmed outstanding amounts from Insurance companies and sponsors. This process normally would take anywhere between 60 to 90 days. We process refund cheques bi-monthly (on the 15th and 25th of each month). We request you to kindly take note of the same and thank you for your understanding." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			nn1.disableBorderSide(Rectangle.BOX);
			table7.addCell(nn1);
			
			PdfPCell MM =	new PdfPCell(new Paragraph(" Patient/Legal Guardian Name-------------------Signature: -------------------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			MM.disableBorderSide(Rectangle.BOX);
			table7.addCell(MM);
			
			
			PdfPCell II =	new PdfPCell(new Paragraph("----------TEAR THIS PART AND SEND TO CASHIER FOR DEPOSIT COLLECTION----------" ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			II.disableBorderSide(Rectangle.BOX);
			table7.addCell(II);
			
			PdfPCell jj =	new PdfPCell(new Paragraph("To be filled by IP Admission desk for submission to Cashier with Deposit Amount." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			jj.disableBorderSide(Rectangle.BOX);
			table7.addCell(jj);
			
			PdfPCell gh =	new PdfPCell(new Paragraph("Dear Cashier," ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gh.disableBorderSide(Rectangle.BOX);
			table7.addCell(gh);
			
			PdfPCell hj =	new PdfPCell(new Paragraph("Please accept deposit of amount INR------------/- (In Words ------------------------------) in cash/ via credit or debit card from patient name ------------------------Patient Id -------------------- towards admission in Room Number------------, Bed Number ----------------, On floor -------------- On date ----/-----/-----, Time ------ AM/PM." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			hj.disableBorderSide(Rectangle.BOX);
			table7.addCell(hj);
			
			PdfPCell gf =	new PdfPCell(new Paragraph("IP Admission Desk Representative Name, Sign with Date: ----------------, ----------------------, ----/-----/------." ,
					FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			gf.disableBorderSide(Rectangle.BOX);
			table7.addCell(gf);
			
			document.add(table7);
			session.beginTransaction();
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fcId;
		//return String.valueOf(indentHeaderId);
	}	
}