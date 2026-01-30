package com.cgsl.neura.finance;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;

public class CoverLetterDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(CoverLetterDAO.class);
	DecimalFormat df      = new DecimalFormat("#0.00");	
	//varshini
	public String getColumnsFromTblWithTwoConditions(String column1,String column2,String column3,String column4,String column5,String column6,String column7,String column8,String tblName,String condition1,String condValue1,String condition2 ,String condValue2){
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		String columns 		= "";
		String firstColumn  = "";
		String secondColumn = "";
		String thirdColumn  = "";
		String fourthColumn = "";
		String fifthColumn  = "";
		String sixthColumn  = "";
		String seventhColumn  = "";
		String eighthColumn  = "";
		boolean firstClause 		= 	true;
		boolean selectClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select ");
			if(column1!=null && !column1.equals("") ){
				queryBuf.append("c."+column1+" ");
				selectClause = false;
			}
			if(column2!=null && !column2.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column2+"");
				selectClause = false;
			}
			if(column3!=null && !column3.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column3+" ");
			}
			if(column4!=null && !column4.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column4+" ");
			}
			if(column5!=null && !column5.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column5+" ");
			}
			if(column6!=null && !column6.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column6+" ");
			}
			if(column7!=null && !column7.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column7+" ");
			}
			if(column8!=null && !column8.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column8+" ");
			}
			queryBuf.append("from "+tblName+" c ");
			if(condition1!=null && !condition1.equals("") && condValue1 != null &&  !condValue1.equals("")){
				queryBuf.append(" where c."+condition1+"='"+condValue1+"'");
			    firstClause 		= 	false;
			}
			if(condition2 !=null && !condition2.equals("") && condValue2!=null &&  !condValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+condition2+"='"+condValue2+"'");
				firstClause 		= 	false;
			}
			if((condValue1 != null &&  !condValue1.equals("")) || (condValue2!=null &&  !condValue2.equals(""))){
				String hqlQuery = queryBuf.toString();
				Object[] obj = (Object[])session.createQuery(hqlQuery).uniqueResult();
				if(obj!=null){
					if(obj.length>=1 && obj[0]!=null){ //letterid
						firstColumn = obj[0].toString();
					}
					if(obj.length>=2 && obj[1]!=null){ //total amt
						secondColumn = obj[1].toString();
					}
					if(obj.length>=3 && obj[2]!=null){ //billno
						thirdColumn = obj[2].toString();
					}
					if(obj.length>=4 && obj[3]!=null){ //employee name
						////System.out.println("**3rd**"+obj[3].toString());
						fourthColumn = obj[3].toString();
					}
					if(obj.length>=5 && obj[4]!=null){ //claim id
						////System.out.println("**4th**"+obj[4].toString());
						fifthColumn = obj[4].toString();
					}
					if(obj.length>=6 && obj[5]!=null){ // discharge date
						////System.out.println("**5th**"+obj[5].toString());
						sixthColumn = (sdf2.format(sdf1.parse(obj[5].toString())));
					}
					if(obj.length>=7 && obj[6]!=null){ //generatedby
						////System.out.println("**6th**"+obj[6].toString());
						seventhColumn =obj[6].toString();
					}
					if(obj.length>=8 && obj[7]!=null){ //generated time
						eighthColumn = (sdf2.format(sdf1.parse(obj[7].toString())));
					}
					columns	=	firstColumn+","+secondColumn+","+thirdColumn+","+fourthColumn+","+fifthColumn+","+sixthColumn+","+seventhColumn+","+eighthColumn;
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return columns;
	}	
		
	public void printStackTraceMessage(Exception e){
		e.printStackTrace();
	}
	
	public ArrayList getInsuranceDetailsTbl(String episodeId) {
		ArrayList list				=   null;
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf	 =	new StringBuffer(" from InsuranceCoverLetterTbl i where i.episodeDetailsTbl.episodeId='"+episodeId+"'");
			//queryBuf.append(" order by c.letterId asc");
			list 					 =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			log.info("------------------list in tnm ---------------------------------------------"+list.size());
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	//varshini  "insuranceId","claimId","billNo", "totalBillAmt","dischargeDate","generatedBy","generatedTime",
	public String getSevenColumnsFromTblWithTwoConditions(String column1,String column2,String column3,String column4,String column5,String column6,String column7,String column8,String tblName,String condition1,String condValue1,String condition2 ,String condValue2){
			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
			DecimalFormat df      = new DecimalFormat("#0.00");	
			String columns 		= "";
			String firstColumn  = "";
			String secondColumn = "";
			String thirdColumn  = "";
			Double fourthColumn = 0.00;
			String fifthColumn  = "";
			String sixthColumn  = "";
			String seventhColumn  = "";
			String eightColumn  = "";
			
			boolean firstClause 		= 	true;
			boolean selectClause 		= 	true;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select ");
				if(column1!=null && !column1.equals("") ){
					queryBuf.append("c."+column1+" ");
					selectClause = false;
				}
				if(column2!=null && !column2.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column2+"");
					selectClause = false;
				}
				if(column3!=null && !column3.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column3+" ");
				}
				if(column4!=null && !column4.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column4+" ");
				}
				if(column5!=null && !column5.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column5+" ");
				}
				if(column6!=null && !column6.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column6+" ");
				}
				if(column7!=null && !column7.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column7+" ");
				}
				if(column8!=null && !column8.equals("")){
					queryBuf.append(selectClause ? " " : ",");
					queryBuf.append("c."+column8+" ");
				}
				queryBuf.append("from "+tblName+" c ");
				if(condition1!=null && !condition1.equals("") && condValue1 != null &&  !condValue1.equals("")){
					queryBuf.append(" where c."+condition1+"='"+condValue1+"'");
				    firstClause 		= 	false;
				}
				if(condition2 !=null && !condition2.equals("") && condValue2!=null &&  !condValue2.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+condition2+"='"+condValue2+"'");
					firstClause 		= 	false;
				}
				if((condValue1 != null &&  !condValue1.equals("")) || (condValue2!=null &&  !condValue2.equals(""))){
					String hqlQuery = queryBuf.toString();
					Object[] obj = (Object[])session.createQuery(hqlQuery).uniqueResult();
					if(obj!=null){
						if(obj.length>=1 && obj[0]!=null){ //insuranceId
							firstColumn = obj[0].toString();
						}
						if(obj.length>=2 && obj[1]!=null){ //claimId
							secondColumn = obj[1].toString();
						}
						if(obj.length>=3 && obj[2]!=null){ //billno
							thirdColumn = obj[2].toString();
						}
						if(obj.length>=4 && obj[3]!=null){ //totalBillAmt 
							fourthColumn = (double) Math.round((Double.parseDouble(obj[3].toString())));
						}
						if(obj.length>=5 && obj[4]!=null){ //dischargeDate
							fifthColumn = (sdf2.format(sdf1.parse(obj[4].toString())));
						}
						if(obj.length>=6 && obj[5]!=null){ // generatedby
							sixthColumn = obj[5].toString();
						}
						if(obj.length>=7 && obj[6]!=null){ //generated time
							seventhColumn = (sdf2.format(sdf1.parse(obj[6].toString())));
						}
						if(obj.length>=8 && obj[7]!=null){ //reference no
							eightColumn = obj[7].toString();
						}
						columns	=	firstColumn+","+secondColumn+","+thirdColumn+","+fourthColumn+","+fifthColumn+","+sixthColumn+","+seventhColumn+","+eightColumn;
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return columns;
		}	
			
	//ipCorporateCoverletter
	/*public String ipCorporateCoverletter(String patientId,String episodeId,String companyName,HttpServletRequest request) {
		//System.out.println("--------ipCorporateCoverletter----------");
		SimpleDateFormat	    sdf 	=	new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df     			= 	new DecimalFormat("#0.00");	
		EpisodeDetailsTbl		bean1	=	null;
		FinancialDischargeTbl	bean	=	null;
		PatientPaymentHeaderTbl	bean2	=	null;
		InsuranceCoverAddressTbl  icat  =   null;
		Double TotalAmt = 0.0;
		Integer TotalAmt1 = 0;
		//String customerSpCode = "";
		String insuranceAddress  ="";
		try{
			String	patientName	       =	"";
			String	date		       =	"";
			String	userName	       =	"";
			long serverTime 		   = 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 		   = 	new Date(serverTime);
			Session session 	       =	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				bean1		=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId",episodeId,0,0l);
				bean		=	(FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId,0,0l);
				bean2		=	(PatientPaymentHeaderTbl)util.getObject("PatientPaymentHeaderTbl", "episodeDetailsTbl.episodeId",episodeId,0,0l);
				TotalAmt       =   (Double)session.createQuery("select sum(tpa1Contribution) from PatientPaymentApportionmentTbl p where p.episodeDetailsTbl.episodeId=:epiId ")
						           .setParameter("epiId", episodeId).uniqueResult();
				
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally{
				if(session.isOpen()){session.close();}
			}
			if(bean1!=null){
				if(bean1!=null){
					patientName = util.getPatientFullName(bean1.getPatientDetailsTbl());
				}
				if(bean1.getGeneratedBy()!=null && !bean1.getGeneratedBy().equals("")){
					userName	=	bean1.getGeneratedBy();
				}
				
			}
			if(bean!=null && bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals(""))
			{
				date=sdf.format(bean.getGeneratedDate());
			}
			if(TotalAmt!=null && !TotalAmt.equals(""))
			{
				Long  roundAmt		=			Math.round(TotalAmt);
				String st			=			String.valueOf(roundAmt);
				TotalAmt1		    =			Integer.parseInt(st);
			}
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			log.info("real path"+str);
			str 					=	 str+"/Prints/CoverLetterPrint"+episodeId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			document.open();
			if(companyName.equalsIgnoreCase("BSNL")){
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
				
					Paragraph pa1 = new Paragraph("Date : "+sdf.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					pa1.setAlignment(Element.ALIGN_RIGHT);
					document.add(pa1);
					document.add(new Paragraph("\n"));
				
					Paragraph pa12 = new Paragraph("To,",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					pa12.setAlignment(Element.ALIGN_LEFT);
					document.add(pa12);
					Paragraph pa13 = new Paragraph("The Asst. General Manager (H.R),",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					pa13.setAlignment(Element.ALIGN_LEFT);
					document.add(pa13);
					Paragraph pa14 = new Paragraph("O/o General Manager Telecom District,",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					pa14.setAlignment(Element.ALIGN_LEFT);
					document.add(pa14);
					Paragraph pa15 = new Paragraph("BSNL, ONGOLE - 523 001.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					pa15.setAlignment(Element.ALIGN_LEFT);
					document.add(pa15);
					
					document.add(new Paragraph("\n"));
					
					Paragraph pForm			=	new Paragraph("Dear Sir," ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(pForm);
					document.add(new Paragraph("\n"));
					
					Paragraph pForm1		=	new Paragraph("Sub: - Submission of In-patient Hospitaliztion bills-reg" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					pForm1.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(pForm1);
					document.add(new Paragraph("\n"));
					
					Paragraph pForm2		=	new Paragraph("BSNL VENDOR CODE:- 1000100579" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					pForm1.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(pForm2);
					document.add(new Paragraph("\n"));
					
					Paragraph pForm3		=	new Paragraph("We are here submitting the following In-patient Maedical bill along with Necessary documents." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					pForm3.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(pForm3);
					document.add(new Paragraph("\n"));
					
				
					float[] widths1={0.25f,0.50f,0.40f,0.55f,0.40f,0.40f,0.40f};
					PdfPTable table = new PdfPTable(widths1);
					table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table.setWidthPercentage(100);
					PdfPCell  e0 = new PdfPCell(new Paragraph("IP NO" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e1 = new PdfPCell(new Paragraph("Bill.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e2 = new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e3 = new PdfPCell(new Paragraph("Employee Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e4 = new PdfPCell(new Paragraph("D.O.A" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e5 = new PdfPCell(new Paragraph("D.O.D" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e6 = new PdfPCell(new Paragraph("Bill Amt" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				
					e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					
					table.addCell(e0);
					table.addCell(e1);
					table.addCell(e2);
					table.addCell(e3);
					table.addCell(e4);
					table.addCell(e5);
					table.addCell(e6);
					
					PdfPCell  e7 = new PdfPCell(new Paragraph(""+episodeId ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e8 = new PdfPCell(new Paragraph(""+bean2.getBillNo() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e9 = new PdfPCell(new Paragraph(""+patientName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e10 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e11 = new PdfPCell(new Paragraph(""+sdf.format(bean1.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+date ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e13 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				
					e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					
					table.addCell(e7);
					table.addCell(e8);
					table.addCell(e9);
					table.addCell(e10);
					table.addCell(e11);
					table.addCell(e12);
					table.addCell(e13);
					
					
					PdfPCell  e14 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e15 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e16 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e17 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e18 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e19 = new PdfPCell(new Paragraph("Total:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  e20 = new PdfPCell(new Paragraph(""+TotalAmt1,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					
					e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e14.disableBorderSide(Rectangle.BOX);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e15.disableBorderSide(Rectangle.BOX);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e16.disableBorderSide(Rectangle.BOX);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e17.disableBorderSide(Rectangle.BOX);
					e18.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e18.disableBorderSide(Rectangle.BOX);
					e19.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e19.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e20.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e20.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					
					table.addCell(e14);
					table.addCell(e15);
					table.addCell(e16);
					table.addCell(e17);
					table.addCell(e18);
					table.addCell(e19);
					table.addCell(e20);
					
					document.add(table);
					
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					Paragraph para1 =new  Paragraph("We request you to kindly acknowledge the same and issue the payment in Favour of Hyderabad Institute of oncology Pvt Ltd at the earliest",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					para1.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para1);
					document.add(new Paragraph("\n"));
					Paragraph para6 =new  Paragraph("If any further information/queries please contact 9160900049 ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					para6.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para6);
					document.add(new Paragraph("\n"));
					
					Paragraph para2 =new  Paragraph("Thanking you,",FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
					para2.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para2);
					Paragraph para3 =new  Paragraph("Yours Sincerely,",FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
					para3.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para3);
					Paragraph para4 =new  Paragraph("For OMEGA HOSPITALS",FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
					para4.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para4);
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					Paragraph para5 =new  Paragraph("Billing Dept.(Credit)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					para5.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para5);
			 }else{
				    Paragraph para5 =new  Paragraph("hello",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					para5.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para5);
					
			 }
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return episodeId ;
	}*/
}
