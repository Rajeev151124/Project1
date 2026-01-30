package com.cgsl.neura.finance;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DepositRefundDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.SplDepHeaderTbl;
import com.cgsl.neura.bean.SplDepModeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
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
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;
import com.lowagie.text.pdf.PdfWriter;

/**
 * Nov 20, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})
public class SplDopositDAO {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(SplDopositDAO.class);
	
	public EntityWithPageCount search(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize							=	0;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select s.splDepHeaderId,s.patientDetailsTbl.patientId,s.patientDetailsTbl.firstName,s.patientDetailsTbl.lastName,s.transactonType,s.depositedAmount,s.adjustPayAmount,s.generatedBy,s.generatedDate,s.updatedBy,s.remarks from SplDepHeaderTbl s ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where  s.generatedDate >= '"+sdf.format(fromDate)+"' and s.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where  s.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(s.splDepHeaderId) like '%"+searchString+"%') or (UPPER(s.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(s.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(s.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(s.generatedBy) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by s.splDepHeaderId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by s.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by s.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by s.generatedBy "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by s.generatedDate  "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by s.updatedBy "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count (s.splDepHeaderId) from SplDepHeaderTbl s ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where s.generatedDate >= '"+sdf.format(fromDate)+"' and s.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where s.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(s.splDepHeaderId) like '%"+searchString+"%') or (UPPER(s.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(s.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(s.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(s.generatedBy) like '%"+searchString+"%'))");
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
	
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public String numberToword(int n, String ch) {
        String s="";
               
    	String one[] = {" ", " one", " two", " three", " four", " five", " six", " seven", " eight", " Nine", " ten", " eleven", " twelve", " thirteen", " fourteen", "fifteen", " sixteen", " seventeen", " eighteen", " nineteen"
        };
        String ten[] = {" ", " ", " twenty", " thirty", " forty", " fifty", " sixty", " seventy", " eighty", " ninety"};
        if (n > 19) {
        	s=s+ten[n / 10] +""+ one[n % 10];
        } else {
        	s=s+one[n];
        }
        
        if (n > 0) {
        	s=s+ch;
        }
        return s; 
    }
	
	 public  String convertNumToWord(Integer n) {
	    	String s ="";
	    	s=numberToword((n / 1000000000)," Hundred");
	    	s=s+numberToword((n / 10000000) % 100, " crore");
	    	s=s+numberToword(((n / 100000) % 100), " lakh");
	    	s=s+numberToword(((n / 1000) % 100), " thousand");
	    	s=s+numberToword(((n / 100) % 10), " hundred");
	    	s=s+numberToword((n % 100), " ");
	    	return s.trim();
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
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberDonorReg(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = getCurrentRunningNumberDonorReg1(transactionId, year, serviceEntity);
 		}catch(Exception e){ 
 			util.printStackTraceMessage(e);
 			log.error(e);
		}
		return nextNumber;
	}
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberDonorReg(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = updateCurrentRunningNumberDonorReg1(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ 
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return isUpdate;
	 }
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberDonorReg1(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear							=	date.format(resultdate);
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();
			session.getTransaction().commit();
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("100000")){
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	
	public  Double getDepositAmount(String depositId) {
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		Double depositAmount=0.0;
		try {
			session.beginTransaction();
			depositAmount							=	(Double)session.createQuery(" select s.availableAmount  from SplDepHeaderTbl s  where s.splDepHeaderId='"+depositId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return depositAmount;
	}
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberDonorReg1(int transactionId, int year, int serviceEntity, String currentNumber) {
		
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(6); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	public ArrayList getPaymentModeWiseAmount(String receiptId) {
		ArrayList list	=	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"select m.masterPaymentModeTbl.paymentModeDesc,m.amount from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+receiptId+"'";
			list							=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	//varshini
	
	public ArrayList<SplDepModeTbl>  getDepositPaymentModeWiseAmount(String receiptId, SplDepModeTbl payMode) {
		ArrayList<SplDepModeTbl> list	=	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			java.sql.Timestamp timeStamp = new java.sql.Timestamp(payMode.getGeneratedTime().getTime());
			String sql 						=	" from SplDepModeTbl sp where sp.splDepHeaderTbl.splDepHeaderId='"+receiptId+"' and sp.generatedTime='"+timeStamp+"'";
			list							=	(ArrayList<SplDepModeTbl>)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public String getDepositId(String patientId){
		String depositId	=	"";
		Session session 	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			depositId = (String)session.createQuery(" select s.splDepHeaderId from SplDepHeaderTbl s where s.patientDetailsTbl.patientId='"+patientId+"' ").uniqueResult();
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return depositId;
	}
	
	public String printDepositReceipt(SplDepModeTbl payMode,ArrayList<SplDepModeTbl> payModeList,SplDepHeaderTbl spbean, HttpServletRequest request) {
		
		DecimalFormat df    = 	new DecimalFormat("#0.00");
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String  depositId	=	"";
		String	date		=	"";
		String	time		=	"";
		Double currentpayingamount = 0.0;
		String symbol		=	"\u20B9";
		byte[] barcode1;
        String barCodeConvert =null;
        String EmpCode = "";
		HttpSession userSession	=	request.getSession(false);
		UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		if(user1!=null){
			EmpCode=user1.getEmpDetailsTbl().getEmpCode();
		}

		try{
			depositId 					= 	spbean.getSplDepHeaderId();
			PatientDetailsTbl	pat		=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", spbean.getPatientDetailsTbl().getPatientId(), 0, 0);
			patientName					=	util.getPatientFullName(pat);
			if(pat.getMasterGenderTbl()!=null){
				gender			=		pat.getMasterGenderTbl().getGenderDesc();
			}
			if(pat.getDob()!=null){
				SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
				age				=	    util.convertDatetoAge(sdf1.format(pat.getDob()));
			}
			if(spbean.getDepositedAmount()!=null){
			}
			if(payMode.getAmount()!=null){
				currentpayingamount=payMode.getAmount();
			}
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdfd	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date				=		sdfd.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+payMode.getSplDepModeId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			document.open();
			document.add(new Paragraph("\n"));
			// logo and address by varshini 
			//barcode code
			if(spbean!=null){
			}
			//Added for barcode by srikar
			 //barcode start here 
                   float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(pat!=null && pat.getBarcode()!=null){
       				 barcode1=Base64.encodeBase64(pat.getBarcode());
                        barCodeConvert = new String(barcode1); 
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(pat.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
                  // document.add(tableBar);
               //barcode end here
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
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa13 =	new Paragraph("Phone:"+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa13);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm			=	new Paragraph("DEPOSIT RECEIPT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
		
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+pat.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+payMode.getSplDepModeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(""+spbean.getTransactonType(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell d11 =	new PdfPCell(new  Paragraph("Deposit ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d12 =	new PdfPCell(new Paragraph(""+depositId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d13 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d14 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d11.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			d13.disableBorderSide(Rectangle.BOX);
			d14.disableBorderSide(Rectangle.BOX);
			table.addCell(d11);
			table.addCell(d12);
			table.addCell(d13);
			table.addCell(d14);
			document.add(table);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			//varshini
			ArrayList<SplDepModeTbl> paymentModeAmt	= 		new ArrayList<SplDepModeTbl>();
			paymentModeAmt	= getDepositPaymentModeWiseAmount(depositId, payMode);
			Double	depositamt			=	0.00;
			for(SplDepModeTbl splDepMode:paymentModeAmt){
				depositamt=depositamt+splDepMode.getAmount();
			}
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph(" Receipt Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			//Aswini
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(depositamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			document.add(new Paragraph("_________________________________________________________________________"));
			//varshini
			
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card/Cheque No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			
			for(SplDepModeTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				Long cardNo		    =	0L;
				String chequeNo		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNum()!=null && !bean.getCardNum().equals("")){
					cardNo		=	bean.getCardNum();
				}
				if(bean.getChequeNeftRno()!=null && !bean.getChequeNeftRno().equals("")){
					chequeNo		=	bean.getChequeNeftRno();
				}
				if(bean.getMasterBankTbl()!=null){
				}
				if(bean.getCardType()!=null && !bean.getCardType().equals("")){
				}
				if(bean.getBatchNum()!=null && !bean.getBatchNum().equals("")){
					batchNo		=	bean.getBatchNum();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s14 = new Paragraph("");
			
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				if(cardNo!=null && !cardNo.equals("") && cardNo!=0 ){
					s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				} else if(chequeNo!=null && !chequeNo.equals("")){
					s14 =new  Paragraph(""+chequeNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				}
				
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			
			document.add(table3);
			
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
			Double d			=			currentpayingamount ;
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String convert				=	convertNumToWord(roundAmt1);			
			//Aswini
			convert				=	"Amount of "+symbol+" "+df.format(depositamt) +" (Rupees "+convert+" only)";
			Paragraph q11 =new  Paragraph("Received with Thanks From "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q11);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return payMode.getSplDepModeId().toString();
	}
	
	public String rePrintDepositReceipt(SplDepModeTbl payMode, HttpServletRequest request) {
		
		DecimalFormat df    = 	new DecimalFormat("#0.00");
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String  depositId	=	"";
		String	date		=	"";
		String	time		=	"";
		Double currentpayingamount = 0.0;
		String symbol		=	"\u20B9";
		try{
			HttpSession session 		=	request.getSession(false);
			SplDepHeaderTbl      spbean=    payMode.getSplDepHeaderTbl();  
			depositId 					= 	spbean.getSplDepHeaderId();
			PatientDetailsTbl	pat		=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", spbean.getPatientDetailsTbl().getPatientId(), 0, 0);
			patientName					=	util.getPatientFullName(pat);
			if(pat.getMasterGenderTbl()!=null){
				gender			=		pat.getMasterGenderTbl().getGenderDesc();
			}
			if(pat.getDob()!=null){
				SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
				age				=	    util.convertDatetoAge(sdf1.format(pat.getDob()));
			}
			if(payMode.getAmount()!=null){
				currentpayingamount=payMode.getAmount();
			}
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdfd	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date				=		sdfd.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+payMode.getSplDepModeId()+".pdf";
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
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph("RGM-2103,Teghoria,Major Arterial Road,NewTown",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa11 = new Paragraph("Kolkata, WestBengal - 700157, India,",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa13 =	new Paragraph("Phone:"+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa13);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm			=	new Paragraph("DEPOSIT RECEIPT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
		
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UHID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+pat.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+payMode.getSplDepModeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(""+spbean.getTransactonType(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell d11 =	new PdfPCell(new  Paragraph("Deposit ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d12 =	new PdfPCell(new Paragraph(""+depositId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d13 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d14 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d11.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			d13.disableBorderSide(Rectangle.BOX);
			d14.disableBorderSide(Rectangle.BOX);
			table.addCell(d11);
			table.addCell(d12);
			table.addCell(d13);
			table.addCell(d14);
			document.add(table);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph(" Receipt Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			//Aswini
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(currentpayingamount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
			Double d			=			currentpayingamount ;
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String convert				=			convertNumToWord(roundAmt1);			
			//Aswini
			convert				=	"Amount of "+symbol+" "+df.format(currentpayingamount) +" (Rupees "+convert+" only)";
			Paragraph q11 =new  Paragraph("Received with Thanks From "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q11);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return payMode.getSplDepModeId().toString();
	}
	  //move the code from indo america by varshini
	public ArrayList getReceiptList(String patientId) {
		ArrayList<PaymentDetailsTbl> list	=	new ArrayList<PaymentDetailsTbl>();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	" from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.paymentType='DPST' ";
			list							=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public Double gettotPayAmount(String patientId) {
		Double totPayAmount=0.0;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	" select sum(totalAmount) from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.paymentType='DPST' ";
			totPayAmount							=	(Double)session.createQuery(sql).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return totPayAmount;
	}
	
	public Double getDepAmount(String patientId) {
		Double getDepAmount=0.0;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//String sql 						=	" select sum(depositedAmount) from SplDepHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"'  ";
			String sql 						=	" select sum(availableAmount) from SplDepHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"'  ";
			getDepAmount							=	(Double)session.createQuery(sql).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return getDepAmount;
	}
	public String getDepId(String patientId) {
		String getDepId="";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 					=	" select splDepHeaderId from SplDepHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"'  ";
			getDepId					=	(String)session.createQuery(sql).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return getDepId;
	}
	//adde by varshini 21-07-2023
	public void updatePrintCount(String depositId,Integer printCount) {
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.createQuery("update SplDepHeaderTbl s set s.printCount="+printCount+" where s.splDepHeaderId='"+depositId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
	}
	public String depositBillReprint(String patientId,String depositId,Integer printCount,String depositModeId,HttpServletRequest request) {
		
				DecimalFormat df     	= 	new DecimalFormat("#0.00");	
				SplDepHeaderTbl		spbean	=	null; 
				SplDepModeTbl       spDepbean = null;
				Session session 	       =	HibernateUtil.getSessionFactory().openSession();
					String	patientName	=	"";
					String	age			=	"";
					String	gender		=	"";
					String	date		=	"";
					Double payingamount =	0.0;
					String symbol		=	"\u20B9";
					byte[] barcode1;
			        String barCodeConvert =null;
			        try{
							session.beginTransaction();
							spbean		=	(SplDepHeaderTbl)session.createQuery("from SplDepHeaderTbl pay where pay.splDepHeaderId='"+depositId+"'").uniqueResult();
							session.getTransaction().commit();
						//payMode
						
						patientName					=	util.getPatientFullName(spbean.getPatientDetailsTbl());
						if(spbean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender			=		spbean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						if(spbean.getPatientDetailsTbl().getDob()!=null){
							SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
							age				=	    util.convertDatetoAge(sdf1.format(spbean.getPatientDetailsTbl().getDob()));
						}
						
						session.beginTransaction();
						spDepbean		=	(SplDepModeTbl)session.createQuery("from SplDepModeTbl s where s.splDepModeId='"+depositModeId+"'").uniqueResult();
						session.getTransaction().commit();
					
						if(spDepbean.getAmount()!=null){
							payingamount = spDepbean.getAmount();
						}
						String username ="";
						if(spDepbean.getGeneratedBy()!=null){
							username = spDepbean.getGeneratedBy();
						}
						SimpleDateFormat	sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
						
						if(spDepbean.getGeneratedTime()!=null){
							date = sdf2.format(spDepbean.getGeneratedTime());
						}
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str 				=	 request.getRealPath("/");
						str 					=	 str+"/Prints/"+depositModeId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						
						document.open();
						document.add(new Paragraph("\n"));
						// logo and address by varshini 
						//barcode code
						//Added for barcode by srikar
						 //barcode start here 
	                   float[] widthBar={1f};
	                   PdfPTable tableBar = new PdfPTable(widthBar);
	                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	                   tableBar.setWidthPercentage(100);
	                   if(spbean!=null && spbean.getPatientDetailsTbl().getBarcode()!=null){
	       				 barcode1=Base64.encodeBase64(spbean.getPatientDetailsTbl().getBarcode());
	                        barCodeConvert = new String(barcode1); 
	                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
	                   Image barCodeImage =Image.getInstance(imgCodeDecode);
	                   barCodeImage.scaleToFit(150, 100);
	                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
	                   tableBar1.setFixedHeight(25);
	   				tableBar1.setPaddingTop(2);
	   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar1.disableBorderSide(Rectangle.BOX);
	   				tableBar.addCell(tableBar1);
	                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(spbean.getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
	                tableBar2.disableBorderSide(Rectangle.BOX);
	   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar2.setPaddingTop(0);
	   				tableBar2.setPaddingRight(60);
	   				tableBar.addCell(tableBar2);
	                }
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
						
						Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						pa.setAlignment(Element.ALIGN_CENTER);
						
						Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						pa1.setAlignment(Element.ALIGN_CENTER);			
						Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						pa11.setAlignment(Element.ALIGN_CENTER);			
						Paragraph pa13 =	new Paragraph("Phone:"+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK));
						pa13.setAlignment(Element.ALIGN_CENTER);
						
						PdfPCell n1M1 	= 	new PdfPCell();
						n1M1.setBorder(PdfPCell.NO_BORDER);
						n1M1.addElement(pa);	
						n1M1.addElement(pa1);	
						n1M1.addElement(pa11);	
						n1M1.addElement(pa13);
						
						//tableH.addCell(n1M1);
						PdfPCell n11HHImg1 = new PdfPCell();
				    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
						tableH.addCell(n11HHImg1);
					    document.add(tableH);
					    document.add(new Paragraph("\n"));
						Paragraph pForm			=	new Paragraph("DEPOSIT RECEIPT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
						pForm.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm);
						document.add(tableBar);
				        document.add(new Paragraph("\n"));
					
						float[] widths={0.28f,0.35f,0.25f,0.35f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell a4 =	new PdfPCell(new Paragraph(""+depositModeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						a3.disableBorderSide(Rectangle.BOX);
						a4.disableBorderSide(Rectangle.BOX);
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						b1.disableBorderSide(Rectangle.BOX);
						b2.disableBorderSide(Rectangle.BOX);
						b3.disableBorderSide(Rectangle.BOX);
						b4.disableBorderSide(Rectangle.BOX);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell c12 =	new PdfPCell(new Paragraph(""+spbean.getTransactonType(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						
						c11.disableBorderSide(Rectangle.BOX);
						c12.disableBorderSide(Rectangle.BOX);
						c13.disableBorderSide(Rectangle.BOX);
						c14.disableBorderSide(Rectangle.BOX);
						table.addCell(c11);
						table.addCell(c12);
						table.addCell(c13);
						table.addCell(c14);
						
						PdfPCell d11 =	new PdfPCell(new  Paragraph("Deposit ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new Paragraph(""+depositId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						d11.disableBorderSide(Rectangle.BOX);
						d12.disableBorderSide(Rectangle.BOX);
						d13.disableBorderSide(Rectangle.BOX);
						d14.disableBorderSide(Rectangle.BOX);
						table.addCell(d11);
						table.addCell(d12);
						table.addCell(d13);
						table.addCell(d14);
						document.add(table);
					
						
						document.add(new Paragraph("_________________________________________________________________________"));
						float[] widthsDR1={0.40f,0.30f,0.15f};
						PdfPTable table2 = new PdfPTable(widthsDR1);        
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  m2  =new PdfPCell(new Paragraph(" Receipt Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(payingamount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						m3.disableBorderSide(Rectangle.BOX);
						m2.disableBorderSide(Rectangle.BOX);
						m1.disableBorderSide(Rectangle.BOX);
						table2.addCell(m1);
						table2.addCell(m2);
						table2.addCell(m3);
						document.add(table2);
						
						document.add(new Paragraph("_________________________________________________________________________"));
						//varshini
						ArrayList<SplDepModeTbl> paymentModeAmt	= 		new ArrayList<SplDepModeTbl>();
						paymentModeAmt	= getDepositPaymentModeWiseAmount(depositId,spDepbean);
						float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
						PdfPTable table3 = new PdfPTable(widthsDR3);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						
						if(paymentModeAmt.size()>0){
							Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s04 =new  Paragraph("Card/Cheque No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							table3.addCell(s01);
							table3.addCell(s02);
							table3.addCell(s03);
							table3.addCell(s04);
							table3.addCell(s07);
							table3.addCell(s08);
						}
						
						for(SplDepModeTbl bean:paymentModeAmt){
							String	mode		=	"";
							Double	amt			=	0.00;
							String holderName	=	"";
							Long cardNo		    =	0L;
							String chequeNo		=	"";
							String batchNo		=	"";
							String appNo		=	"";
							if(bean.getMasterPaymentModeTbl()!=null){
								mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
							}
							if(bean.getAmount()>0){
								amt	=	bean.getAmount();
							}
							if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
								holderName	=	bean.getCardHolderName();
							}
							if(bean.getCardNum()!=null && !bean.getCardNum().equals("")){
								cardNo		=	bean.getCardNum();
							}
							if(bean.getChequeNeftRno()!=null && !bean.getChequeNeftRno().equals("")){
								chequeNo		=	bean.getChequeNeftRno();
							}
							if(bean.getBatchNum()!=null && !bean.getBatchNum().equals("")){
								batchNo		=	bean.getBatchNum();
							}
							if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
								appNo		=	bean.getApprovalNo();
							}
							Paragraph s14 = new Paragraph("");
						
							Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							if(cardNo!=null && !cardNo.equals("")&& cardNo!=0){
								s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							} else if(chequeNo!=null && !chequeNo.equals("")){
								s14 =new  Paragraph(""+chequeNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							}
							
							Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
							table3.addCell(s11);
							table3.addCell(s12);
							table3.addCell(s13);
							table3.addCell(s14);
							table3.addCell(s17);
							table3.addCell(s18);
						}
						
						document.add(table3);
						
						
						
						PdfPTable table21 = new PdfPTable(widthsDR1);
						table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table21.setWidthPercentage(100);
						
						Double d			=			payingamount ;
						Long  roundAmt		=			Math.round(d);
						String st			=			String.valueOf(roundAmt);
						int roundAmt1		=			Integer.parseInt(st);
						String convert				=			convertNumToWord(roundAmt1);
						convert				=	"Amount of "+symbol+" "+payingamount +"/- (Rupees "+convert+" only)";
						Paragraph q11 =new  Paragraph("Received with Thanks From "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						document.add(q11);
						Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
						document.add(pForm2);
						
						document.add(new Paragraph("\n"));
						float[] widthsDR12={0.40f,0.30f,0.15f};
						PdfPTable table22 = new PdfPTable(widthsDR12);
						table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table22.setWidthPercentage(100);
						
						Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table22.addCell(r1);
						table22.addCell(r2);
						table22.addCell(r3);
						document.add(table22);
						document.close();
					
					//water mark pdf generation
					
					PdfReader reader	=	new PdfReader(str);
		            int numberOfPages	=	reader.getNumberOfPages();
		            String	path 		=	 request.getRealPath("/");
					String	str1 				=	 path+"/Prints/PaymentWaterMark"+depositModeId+".pdf";
		            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
		            int i = 0;
		            
		            String	str2			=	path+"/images/duplicate_watermark.jpg";
		            Image waterMarkImage	=	Image.getInstance(str2);
		            waterMarkImage.setAbsolutePosition(100f,250f);
		            waterMarkImage.scalePercent(30f);
		            PdfContentByte add_watermark;            
		            while (i < numberOfPages) {
		              i++;
		              add_watermark = stamp.getUnderContent(i);
		              add_watermark.addImage(waterMarkImage);
		            }
		            stamp.close();
		            
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}finally{
						if(session.isOpen()){session.close();}
					}
				return depositModeId.toString();
	}
	
	//Added by srikar for refunddeposite print
	
	public String printRefundDepositReceipt(DepositRefundDetailsTbl payMode,ArrayList<DepositRefundDetailsTbl> payModeList,DepositRefundDetailsTbl beanM, HttpServletRequest request) {
		
		DecimalFormat df    = 	new DecimalFormat("#0.00");
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String  refundId    =   "";
		String 	receiptId	=	"";
		String	date		=	"";
		String	time		=	"";
		Double currentpayingamount = 0.0;
		String symbol		=	"\u20B9";
		Double amount       =  0.0;
		byte[] barcode1;
        String barCodeConvert =null;
        String EmpCode = "";
		HttpSession userSession	=	request.getSession(false);
		UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		if(user1!=null){
			EmpCode=user1.getEmpDetailsTbl().getEmpCode();
		}

		try{
			refundId                    =    beanM.getDepositRefundTbl().getRefundId();
			PatientDetailsTbl	pat		=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", beanM.getDepositRefundTbl().getPatientDetailsTbl().getPatientId(), 0, 0);
			patientName					=	util.getPatientFullName(pat);
			if(pat.getMasterGenderTbl()!=null){
				gender			=		pat.getMasterGenderTbl().getGenderDesc();
			}
			if(pat.getDob()!=null){
				SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
				age				=	    util.convertDatetoAge(sdf1.format(pat.getDob()));
			}
			if(beanM.getAmount()!=null){
			}
			if(payMode.getAmount()!=null){
				currentpayingamount=payMode.getAmount();
			}
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdfd	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date				=		sdfd.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+payMode.getMultiModeRefundId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			document.open();
			document.add(new Paragraph("\n"));
			// logo and address by varshini 
			//barcode code
			if(beanM!=null){
			}
			//Added for barcode by srikar
			 //barcode start here 
                   float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(pat!=null && pat.getBarcode()!=null){
       				 barcode1=Base64.encodeBase64(pat.getBarcode());
                        barCodeConvert = new String(barcode1); 
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(pat.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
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
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa13 =	new Paragraph("Phone:"+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa13);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm			=	new Paragraph("DEPOSIT REFUND RECEIPT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
		
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UHID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+pat.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+payMode.getMultiModeRefundId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell d11 =	new PdfPCell(new  Paragraph("Deposit ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d12 =	new PdfPCell(new Paragraph(""+refundId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d13 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d14 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d11.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			d13.disableBorderSide(Rectangle.BOX);
			d14.disableBorderSide(Rectangle.BOX);
			table.addCell(d11);
			table.addCell(d12);
			table.addCell(d13);
			table.addCell(d14);
			document.add(table);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			//varshini
			ArrayList<DepositRefundDetailsTbl> paymentModeAmt	= 		new ArrayList<DepositRefundDetailsTbl>();
			paymentModeAmt	= getrefundDepositPaymentModeWiseAmount(receiptId, payMode);
			amount  =  beanM.getAmount();
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph(" Refund Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			//Aswini
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(amount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			document.add(new Paragraph("_________________________________________________________________________"));
			//varshini
			
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card/Cheque No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			
			for(DepositRefundDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				Long cardNo		    =	0L;
				String chequeNo		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getChequeNeftRno()!=null && !bean.getChequeNeftRno().equals("")){
					chequeNo		=	bean.getChequeNeftRno();
				}
				if(bean.getMasterBankTbl()!=null){
				}
				if(bean.getCardType()!=null && !bean.getCardType().equals("")){
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s14 = new Paragraph("");
			
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				if(cardNo!=null && !cardNo.equals("") && cardNo!=0 ){
					s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				} else if(chequeNo!=null && !chequeNo.equals("")){
					s14 =new  Paragraph(""+chequeNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				}
				
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			
			document.add(table3);
			
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
			Double d			=			currentpayingamount ;
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String convert				=	convertNumToWord(roundAmt1);			
			//Aswini
			convert				=	"Amount of "+symbol+" "+df.format(amount) +" (Rupees "+convert+" only)";
			
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return payMode.getMultiModeRefundId().toString();
	}
	
	public ArrayList<DepositRefundDetailsTbl>  getrefundDepositPaymentModeWiseAmount(String receiptId, DepositRefundDetailsTbl payMode) {
		ArrayList<DepositRefundDetailsTbl> list	=	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	" from DepositRefundDetailsTbl d where d.depositRefundTbl.refundId='"+receiptId+"'";
			list							=	(ArrayList<DepositRefundDetailsTbl>)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Added by srikar for deposite re-prints
	public String OtherReprint(SplDepHeaderTbl bean, Integer printCount,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientName	=	"";
		String	title		=	"";
		String  generatedBy	=	"";
		
		Double payingamount = 0.0;
		String symbol	=	"\u20B9";
		byte[] barcode1;
        String barCodeConvert =null;
		String totalbillAmt		   =	"";
		
		try{
			patientName		=		bean.getPatientDetailsTbl().getFirstName()+"  ";
			
			
			if(bean.getPatientDetailsTbl().getMiddleName()!=null && !bean.getPatientDetailsTbl().getMiddleName().equals("")){
				patientName = patientName+bean.getPatientDetailsTbl().getMiddleName();
			}
			if(bean.getPatientDetailsTbl().getLastName()!=null && !bean.getPatientDetailsTbl().getLastName().equals("")){
				patientName = patientName+ bean.getPatientDetailsTbl().getLastName();
			}
			if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){
				generatedBy = bean.getGeneratedBy();
			}
			
			title			=	bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
			
			payingamount = bean.getDepositedAmount();
			
			if(request.getParameter("totalbillAmt")!=null && !request.getParameter("totalbillAmt").equals("")){
				totalbillAmt = request.getParameter("totalbillAmt");
			}
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			String path 		=	request.getRealPath("/");
			str 					=	 str+"/Prints/"+bean.getSplDepHeaderId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//barcode code
			if(bean!=null){
			}
			//Added for barcode by srikar
			 //barcode start here 
                   float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(bean!=null && bean.getPatientDetailsTbl().getBarcode()!=null){
       				 barcode1=Base64.encodeBase64(bean.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(bean.getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
                  // document.add(tableBar);
               //barcode end here
			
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
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);			
			Paragraph pa13 =	new Paragraph("Phone:"+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa13);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		
			String header="";
			String payerName="SELF";
		
			header="DEPOSIT RECEIPT";
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
		
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+bean.getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+bean.getSplDepHeaderId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			
			table.addCell(b1);
			table.addCell(b2);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+bean.getGeneratedDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			PdfPCell d11 =	new PdfPCell(new  Paragraph("DepositId :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d12 =	new PdfPCell(new Paragraph(""+bean.getSplDepHeaderId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			d11.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			
			table.addCell(d11);
			table.addCell(d12);
			
			
			document.add(table);
			
			document.add(new Paragraph("\n"));
		
			
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			document.add(table1);
			document.add(new Paragraph("_________________________________________________________________________"));
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph(" Receipt Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(payingamount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
			Double d			=			payingamount ;
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String  convert		=			"";
			
				convert		=			convertNumToWord(roundAmt1);
				
				convert				=	"Amount of "+symbol+" "+payingamount +"/- (Rupees "+convert+" only)";
			Paragraph q11 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			document.add(q11);
			
			float[] widthsDR2={0.25f,0.25f,0.25f};
			PdfPTable table3 = new PdfPTable(widthsDR2);        
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);

			PdfPCell q13 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK)));
			PdfPCell q14 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK)));
			PdfPCell q15 =	new PdfPCell(new Paragraph(""+generatedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK)));
		
			q13.disableBorderSide(Rectangle.BOX);
			q14.disableBorderSide(Rectangle.BOX);
			q15.disableBorderSide(Rectangle.BOX);
			
			table3.addCell(q13);
			table3.addCell(q14);
			table3.addCell(q15);			
			document.add(table3);
			Paragraph q16 =new  Paragraph("Remarks :"+bean.getRemarks(),FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			document.add(q16);
			
			if(totalbillAmt!=null && !totalbillAmt.equals("")){
				Paragraph e44 =	new  Paragraph("");
				document.add(e44);
				}
				else{
					Paragraph e44 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
					e44.setAlignment(Paragraph.ALIGN_RIGHT);
					document.add(e44);
				}
				
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				
				if(totalbillAmt!=null && !totalbillAmt.equals("")){
				
				Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
	 	        document.close(); 	        
				PdfReader reader	=	new PdfReader(str);
	            String	path2 		=	 request.getRealPath("/");
				String	str1 		=	 path2+"/Prints/PaymentWaterMark"+bean.getSplDepHeaderId()+".pdf";
	            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
	           
	            stamp.close();
				}
				else
				{
					Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
		 	        document.close(); 	        
					PdfReader reader	=	new PdfReader(str);
		            int numberOfPages	=	reader.getNumberOfPages();
		            String	path2 		=	 request.getRealPath("/");
					String	str1 		=	 path2+"/Prints/PaymentWaterMark"+bean.getSplDepHeaderId()+".pdf";
		            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
		            int i = 0;
		            
		            String	str2			=	path+"/images/duplicate_watermark.jpg";
		            Image waterMarkImage	=	Image.getInstance(str2);
		            waterMarkImage.setAbsolutePosition(180f,350f);
		            waterMarkImage.scalePercent(30f);
		            PdfContentByte add_watermark;            
		            while (i < numberOfPages) {
		              i++;
		              add_watermark = stamp.getUnderContent(i);
		              add_watermark.addImage(waterMarkImage);
		            }
		            stamp.close();
					
				}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return bean.getSplDepHeaderId().toString();
	}
	
	
	//Added by srikar for deposite Refund re-prints
		public String DepositerefundReprint(DepositRefundDetailsTbl beanM, Integer printCount,HttpServletRequest request) {
			
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			String	patientName	=	"";
			String	title		=	"";
			Double payingamount = 0.0;
			String symbol	=	"\u20B9";
			byte[] barcode1;
	        String barCodeConvert =null;
			String totalbillAmt = "";
			String EmpCode = "";
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user1!=null){
				EmpCode=user1.getEmpDetailsTbl().getEmpCode();
			}
			
			try{
				patientName		=		beanM.getDepositRefundTbl().getPatientDetailsTbl().getFirstName()+"  ";
				
				
				if(beanM.getDepositRefundTbl().getPatientDetailsTbl().getMiddleName()!=null && !beanM.getDepositRefundTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					patientName = patientName+beanM.getDepositRefundTbl().getPatientDetailsTbl().getMiddleName();
				}
				if(beanM.getDepositRefundTbl().getPatientDetailsTbl().getLastName()!=null && !beanM.getDepositRefundTbl().getPatientDetailsTbl().getLastName().equals("")){
					patientName = patientName+ beanM.getDepositRefundTbl().getPatientDetailsTbl().getLastName();
				}
				if(beanM.getDepositRefundTbl().getGeneratedBy()!=null && !beanM.getDepositRefundTbl().getGeneratedBy().equals("")){
				}
				
				title			=	beanM.getDepositRefundTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				
				payingamount = beanM.getAmount();
				
				if(request.getParameter("totalbillAmt")!=null && !request.getParameter("totalbillAmt").equals("")){
					totalbillAmt = request.getParameter("totalbillAmt");
				}
				
				com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
				String str 				=	 request.getRealPath("/");
				
				String path 		=	request.getRealPath("/");
				str 					=	 str+"/Prints/"+beanM.getMultiModeRefundId()+".pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				//barcode code
				if(beanM!=null){
				}
				//Added for barcode by srikar
				 //barcode start here 
	                   float[] widthBar={1f};
	                   PdfPTable tableBar = new PdfPTable(widthBar);
	                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	                   tableBar.setWidthPercentage(100);
	                   if(beanM!=null && beanM.getDepositRefundTbl().getPatientDetailsTbl().getBarcode()!=null){
	       				 barcode1=Base64.encodeBase64(beanM.getDepositRefundTbl().getPatientDetailsTbl().getBarcode());
	                        barCodeConvert = new String(barcode1); 
	                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
	                   Image barCodeImage =Image.getInstance(imgCodeDecode);
	                   barCodeImage.scaleToFit(150, 100);
	                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
	                   tableBar1.setFixedHeight(25);
	   				tableBar1.setPaddingTop(2);
	   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar1.disableBorderSide(Rectangle.BOX);
	   				tableBar.addCell(tableBar1);
	                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(beanM.getDepositRefundTbl().getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
	                tableBar2.disableBorderSide(Rectangle.BOX);
	   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar2.setPaddingTop(0);
	   				tableBar2.setPaddingRight(60);
	   				tableBar.addCell(tableBar2);
	                }
	               //barcode end here
				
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
				
				Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa1.setAlignment(Element.ALIGN_CENTER);			
				Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);			
				Paragraph pa13 =	new Paragraph("Phone:"+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
				pa13.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				n1M1.addElement(pa1);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa13);
				
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
			    document.add(tableH);
			
				String header="";
				String payerName="SELF";
			
				header="DEPOSIT REFUND RECEIPT";
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
				document.add(tableBar);
		        document.add(new Paragraph("\n"));
			
				float[] widths={0.28f,0.35f,0.25f,0.35f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+beanM.getDepositRefundTbl().getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell a4 =	new PdfPCell(new Paragraph(""+beanM.getMultiModeRefundId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				a1.disableBorderSide(Rectangle.BOX);
				a2.disableBorderSide(Rectangle.BOX);
				a3.disableBorderSide(Rectangle.BOX);
				a4.disableBorderSide(Rectangle.BOX);
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				
				b1.disableBorderSide(Rectangle.BOX);
				b2.disableBorderSide(Rectangle.BOX);
				
				table.addCell(b1);
				table.addCell(b2);
				
				PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell c12 =	new PdfPCell(new Paragraph(payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell c14 =	new PdfPCell(new  Paragraph(""+beanM.getDepositRefundTbl().getGeneratedTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				c11.disableBorderSide(Rectangle.BOX);
				c12.disableBorderSide(Rectangle.BOX);
				c13.disableBorderSide(Rectangle.BOX);
				c14.disableBorderSide(Rectangle.BOX);
				table.addCell(c11);
				table.addCell(c12);
				table.addCell(c13);
				table.addCell(c14);
				PdfPCell d11 =	new PdfPCell(new  Paragraph("RefundId :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell d12 =	new PdfPCell(new Paragraph(""+beanM.getDepositRefundTbl().getRefundId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				
				d11.disableBorderSide(Rectangle.BOX);
				d12.disableBorderSide(Rectangle.BOX);
				
				table.addCell(d11);
				table.addCell(d12);
				
				
				document.add(table);
				
				document.add(new Paragraph("\n"));
			
				
				float[] widthsDR={0.15f,0.55f,0.15f};
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				document.add(table1);
				document.add(new Paragraph("_________________________________________________________________________"));
				float[] widthsDR1={0.40f,0.30f,0.15f};
				PdfPTable table2 = new PdfPTable(widthsDR1);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph(" Receipt Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(payingamount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m3.disableBorderSide(Rectangle.BOX);
				m2.disableBorderSide(Rectangle.BOX);
				m1.disableBorderSide(Rectangle.BOX);
				table2.addCell(m1);
				table2.addCell(m2);
				table2.addCell(m3);
				document.add(table2);
				
				PdfPTable table21 = new PdfPTable(widthsDR1);
				table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table21.setWidthPercentage(100);
				
				Double d			=			payingamount ;
				Long  roundAmt		=			Math.round(d);
				String st			=			String.valueOf(roundAmt);
				int roundAmt1		=			Integer.parseInt(st);
				String  convert		=			"";
				
					convert		=			convertNumToWord(roundAmt1);
					
					convert				=	"Amount of "+symbol+" "+payingamount +"/- (Rupees "+convert+" only)";
				Paragraph q11 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				document.add(q11);
				
				float[] widthsDR2={0.25f,0.25f,0.25f};
				PdfPTable table3 = new PdfPTable(widthsDR2);        
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);

				PdfPCell q13 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK)));
				PdfPCell q14 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK)));
				PdfPCell q15 =	new PdfPCell(new Paragraph(""+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK)));
			
				q13.disableBorderSide(Rectangle.BOX);
				q14.disableBorderSide(Rectangle.BOX);
				q15.disableBorderSide(Rectangle.BOX);
				
				table3.addCell(q13);
				table3.addCell(q14);
				table3.addCell(q15);			
				document.add(table3);
				if(totalbillAmt!=null && !totalbillAmt.equals("")){
					Paragraph e44 =	new  Paragraph("");
					document.add(e44);
					
					}
					else{
						Paragraph e44 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
						e44.setAlignment(Paragraph.ALIGN_RIGHT);
						document.add(e44);
					}
					
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					
					if(totalbillAmt!=null && !totalbillAmt.equals("")){
					
					Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
		 	        document.close(); 	        
					PdfReader reader	=	new PdfReader(str);
		            String	path2 		=	 request.getRealPath("/");
					String	str1 		=	 path2+"/Prints/PaymentWaterMark"+beanM.getMultiModeRefundId()+".pdf";
		            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
		           
		            stamp.close();
					}
					else
					{
						Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
			 	        document.close(); 	        
						PdfReader reader	=	new PdfReader(str);
			            int numberOfPages	=	reader.getNumberOfPages();
			            String	path2 		=	 request.getRealPath("/");
						String	str1 		=	 path2+"/Prints/PaymentWaterMark"+beanM.getMultiModeRefundId()+".pdf";
			            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
			            int i = 0;
			            
			            String	str2			=	path+"/images/duplicate_watermark.jpg";
			            Image waterMarkImage	=	Image.getInstance(str2);
			            waterMarkImage.setAbsolutePosition(180f,350f);
			            waterMarkImage.scalePercent(30f);
			            PdfContentByte add_watermark;            
			            while (i < numberOfPages) {
			              i++;
			              add_watermark = stamp.getUnderContent(i);
			              add_watermark.addImage(waterMarkImage);
			            }
			            stamp.close();
						
					}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return beanM.getMultiModeRefundId().toString();
		}
		
		
		public void updatePrintCountfordepositreprint(String receiptId,SplDepHeaderTbl bean,Integer printCount) {
			
			Session session 				=	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				session.createQuery("update PaymentDetailsTbl p set p.printCount="+printCount+" where p.receiptId='"+bean.getSplDepHeaderId()+"'").executeUpdate();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
		}
}
