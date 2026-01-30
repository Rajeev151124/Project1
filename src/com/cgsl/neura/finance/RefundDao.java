package com.cgsl.neura.finance;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.OnlinePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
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
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","unused","deprecation"})
public class RefundDao {
	org.apache.log4j.Logger log	=	Logger.getLogger(RefundDao.class);
	Utility util 		   		= 	Utility.getInstance();
	
	public boolean	checkRefundAvailbility(String receiptNo){
		
		Session session 					= 	null;
		boolean flag						=	true;
		ArrayList list 						=	new ArrayList();
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Long i							=	(Long)session.createQuery("select count(*) from RefundHeaderTbl r where r.patientPaymentHeaderTbl.billNo='"+receiptNo+"'").uniqueResult();
			if(i != null && i.intValue()>0){
				flag						=	false;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			flag						=	false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	
	public boolean closeOpenedBill(String patientId, String episodeId, String billNo){
		
		boolean closeStatus=false;
		Session session 					= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			int count = (Integer)session.createQuery("update PatientPaymentHeaderTbl pp set pp.billstatus='closed' where pp.patientDetailsTbl.patientId='"+patientId+"' and pp.episodeDetailsTbl.episodeId='"+episodeId+"' and pp.billNo='"+billNo+"'").executeUpdate();
			if(count>0)
				 closeStatus=true;
			else
				 closeStatus=false;
			
		}catch(Exception e){
			closeStatus						=	false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return closeStatus;
	}
	public boolean updateRefundFlag(String patientId, String episodeId, ArrayList list, String refundId){
		
		Session session 					= 	null;
		boolean flag						=	false;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="update EpisodeServiceRenderedTbl ep set ep.refundFlag=1, ep.refundHeaderTbl.refundId='"+refundId+"' where ep.patientDetailsTbl.patientId='"+patientId+"' and ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.serviceRenderedId in (:serviceRenderedId)";
			int count =(Integer)session.createQuery(qry).setParameterList("serviceRenderedId", list).executeUpdate();
			
			if(count>0)
				flag= true;
			else
				flag= false;
			session.getTransaction().commit();
		}catch(Exception e){
			flag						=	false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return flag;
	}
	
	//added new method
	public boolean updateRefundFlag(String patientId, String episodeId, ArrayList list){
		
		Session session 					= 	null;
		boolean flag						=	false;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="update EpisodeServiceRenderedTbl ep set ep.refundFlag=1 where ep.patientDetailsTbl.patientId='"+patientId+"' and ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.serviceRenderedId in (:serviceRenderedId)";
			int count =(Integer)session.createQuery(qry).setParameterList("serviceRenderedId", list).executeUpdate();
			
			if(count>0)
				flag= true;
			else
				flag= false;
			session.getTransaction().commit();
		}catch(Exception e){
			flag						=	false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return flag;
	}
	
	public PatientPaymentHeaderTbl getBillingInfo(String receiptId) {		
		
		Session session 					= 	null;
		PatientPaymentHeaderTbl           bean    =   null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			//commented on: 11-08-2015 for BIACH Opd Refund scenario
			bean	=	(PatientPaymentHeaderTbl)session.createQuery("from PatientPaymentHeaderTbl p where p.billNo='"+receiptId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return bean;
	}
	public double getBillAmount(String billNo) {		
		
		Session session 					= 	null;
		double amount						=	0.00;
		ArrayList list						=	new ArrayList();
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery("select p.episodeServiceRenderedTbl.servicePrice, p.episodeServiceRenderedTbl.quantity from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo='"+billNo+"' and p.episodeServiceRenderedTbl.deleteFlag=1").list();
			if(list.size()>0) {
				Iterator it					=	list.iterator();
				while(it.hasNext()) {
					Object[] obj	=	(Object[])it.next();
					
					amount=amount+(Double.parseDouble(obj[0].toString())*Double.parseDouble(obj[1].toString()));
					
				}				
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return amount;
	}
	public boolean updateRefundInPaymentDetails(RefundHeaderTbl vo) {		
		
		boolean flag 					= 	false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.createQuery("update PaymentDetailsTbl p set p.refundHeaderTbl.refundId='"+vo.getRefundId()+"' where p.patientPaymentHeaderTbl.billNo='"+vo.getPatientPaymentHeaderTbl().getBillNo()+"'").executeUpdate();  
			session.getTransaction().commit();	
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public double getTotalDiscountAmt(String billNo){
		
		Session session 					= 	null;
		double totalDiscount				=	0.00;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			//commented by uday: 12-08-2015
			totalDiscount					=	(Double)session.createQuery("select sum(d.discountAmount) from DiscountServiceDetailsTbl d where  d.discountHeaderTbl.paymentDetailsTbl.patientPaymentHeaderTbl.billNo='"+billNo+"' and  d.episodeServiceRenderedTbl.deleteFlag=1 and d.episodeServiceRenderedTbl.serviceRenderedId in( select e.serviceRenderedId from EpisodeServiceRenderedTbl e").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return totalDiscount;
	}
	
	//added by uday:
	//for OPD Refund
	public double getTotalDiscountAmount(String patientId, String episodeId, String billNo, ArrayList<String> serviceRenderedId){
		Session session 					= 	null;
		double totalDiscount				=	0.00;
		String discountId					=	"";
		double authDiscountAmount 			= 	0.00;
		ArrayList list = new ArrayList();
		
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry = "select d.discountId from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patientId+"' and d.episodeDetailsTbl.episodeId='"+episodeId+"' and d.billFlag='prebill' and d.patientPaymentHeaderTbl.billNo='"+billNo+"'";
			discountId = (String)session.createQuery(qry).uniqueResult();
			if(discountId != null && !discountId.equals("")){
				String qry1	= "select sum(d.discountAmount) from DiscountServiceDetailsTbl d where d.discountHeaderTbl.discountId='"+discountId+"' and d.episodeServiceRenderedTbl.serviceRenderedId in (:serviceRenderedId)";
				totalDiscount =(Double)session.createQuery(qry1).setParameterList("serviceRenderedId", serviceRenderedId).uniqueResult();
			}else{
				totalDiscount = 0.00;
			}
			
			if(discountId != null && totalDiscount==0.00){
				list = (ArrayList)session.createQuery("select d.totalDiscountAmount from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patientId+"' and d.episodeDetailsTbl.episodeId='"+episodeId+"' and d.billFlag='outstandingdisc' and d.patientPaymentHeaderTbl.billNo='"+billNo+"'").list();
				if(list!= null && list.size()>0){
					Iterator itr = list.iterator();
					while(itr.hasNext()){
						DiscountHeaderTbl disc = (DiscountHeaderTbl)itr.next();
						authDiscountAmount = authDiscountAmount + disc.getTotalDiscountAmount();
					}
				}
				totalDiscount = authDiscountAmount;
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return totalDiscount;
	}
	
	//added method for AuthorizedDiscountAmount getAuthorizedDiscountAmount
	
	public double getAuthorizedDiscountAmount(String patientId, String episodeId, String billNo){
		Session session 					= 	null;
		double totalDiscount				=	0.00;
		String discountId					=	"";
		double authDiscountAmount 			= 	0.00;
		ArrayList list = new ArrayList();
		
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
				list = (ArrayList)session.createQuery("from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patientId+"' and d.episodeDetailsTbl.episodeId='"+episodeId+"' and d.billFlag='outstandingdisc' and d.patientPaymentHeaderTbl.billNo='"+billNo+"'").list();
				if(list!= null && list.size()>0){
					Iterator itr = list.iterator();
					while(itr.hasNext()){
						DiscountHeaderTbl disc = (DiscountHeaderTbl)itr.next();
						authDiscountAmount = authDiscountAmount + disc.getTotalDiscountAmount();
					}
				}
			totalDiscount = authDiscountAmount;
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return totalDiscount;
	}
	
	//added by : uday Shankar
	//for OPD Refund
	public ArrayList getCanceledServicesForOPdRefund(String patientId ,String episodeId , String billNo){
		
		Session session 					= 	null;
		ArrayList list 						= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry ="from PaymentServiceDetailsTbl ps where ps.patientDetailsTbl.patientId='"+patientId+"' and ps.episodeDetailsTbl.episodeId='"+episodeId+"'  and ps.patientPaymentHeaderTbl.billNo='"+billNo+"' and ps.episodeServiceRenderedTbl.serviceRenderedId in (select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=0 and e.refundFlag=0) ";
			list = (ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
		
	} 
	
	//added method by uday: for getting authorized amount: 12-08-2015
	public List getAuthorizedAmount(String patientId, String episodeId, String billNo){
		
		Session session = null;
		List authList = new ArrayList();

		try{
			session		=		HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			long count  = (Long)session.createQuery("select count(*) from AuthorizeHeaderTbl auth where auth.patientDetailsTbl.patientId='"+patientId+"' and auth.episodeDetailsTbl.episodeId='"+episodeId+"' and auth.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			if(count>0){
				authList = (List)session.createQuery("from AuthorizeHeaderTbl auth where auth.patientDetailsTbl.patientId='"+patientId+"' and auth.episodeDetailsTbl.episodeId='"+episodeId+"' and auth.patientPaymentHeaderTbl.billNo='"+billNo+"'").list();
			}else{
			
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return authList;
	}
	public double getCanceldDiscountAmt(String receiptId) {	
		
		Session session 					= 	null;
		double cancldDiscount						=	0.00;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			cancldDiscount					=	(Double)session.createQuery("select sum(d.discountAmount) from DiscountServiceDetailsTbl d where d.discountHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and d.episodeServiceRenderedTbl.deleteFlag=0").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return cancldDiscount;
	}
	public ArrayList getCanceldServiceInfo(String receiptId) {	
		
		ArrayList list = null;
		//ArrayList discList = null;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			Long i = (Long)session.createQuery("select count(*) from DiscountHeaderTbl d where d.patientPaymentHeaderTbl.billNo='"+receiptId+"'").uniqueResult();
			if(i!=null && i.intValue()>0){
				list = (ArrayList)session.createQuery("select e.servicePrice*e.quantity,e.serviceAlias,d.discountAmount,e.msMatServiceHeaderSpTbl.materialServiceSpId from EpisodeServiceRenderedTbl e,DiscountServiceDetailsTbl d where e.deleteFlag='0' and e.discountHeaderTbl.patientPaymentHeaderTbl.billNo='"+receiptId+"' and d.episodeServiceRenderedTbl.serviceRenderedId = e.serviceRenderedId").list();
			}else{
				list = (ArrayList)session.createQuery("select p.payAmount, p.episodeServiceRenderedTbl.serviceAlias,p.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId from PaymentServiceDetailsTbl p where p.episodeServiceRenderedTbl.deleteFlag='0'  and p.episodeServiceRenderedTbl.refundFlag='0' and p.patientPaymentHeaderTbl.billNo='"+receiptId+"'").list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getPaymentModeDetails(String receiptId) {	
		
		ArrayList<MultiModePaymentDetailsTbl> modeList = null;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			modeList = (ArrayList)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.patientPaymentHeaderTbl.billNo='"+receiptId+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return modeList;
	}

	//Added for Refund Print by venky
	public String printRefundDetails(RefundHeaderTbl bo,ArrayList list,HttpServletRequest request) {
		
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		SimpleDateFormat sdf5		=	new SimpleDateFormat(util.getDateFormat());
		String	success		=	"";
		String	patientId	=	"";
		String	episodeId	=	"";
		String	receiptNo	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		String	payer		=	"";
		String	netAmtVal	=	"";
		Double	totamt		=	0.00;
		String 	address		=	"";
		String 	phone		=	"";
		String 	receiptId	=	"";
		String 	email		=	"";
		String 	hsno		=	"";
		String	location	=	"";
		String	city		=	"";
		String	title		=	"";
		String	docTitle	=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String spouseName   =	"";
		String maritalStatus= " ";
		String fatherName   =" ";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		String symbol		=	"\u20B9";
		String st123		=	"\u20B9";
		String billno = "";
		Double finalTotalAmount = 0.00;
		byte[]  receiptBarImage = null;
		byte[]  episodeBarImage =null;
		Double  discAmount		=0.0;
		Double  totalDiscOnBill		=0.0;
		Double  paidAmnt		=0.0;
		Double  refundAmnt		=0.0;
		Double totalAmount		=0.00;
		EpisodePayerPlanTbl epPlan=null;
		String	customerSpCode="";
		String header="";
		String patid = patientId;
		String eptid = episodeId;
		String EmpCode="";
		int deptId2					= 0;
		byte[] barcode1;
        String barCodeConvert =null;
        HttpSession userSession	=	request.getSession(false);
		UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		if(user1!=null){
			EmpCode=user1.getEmpDetailsTbl().getEmpCode();
		}
		String  convert		=			"";
		ArrayList patPaidList = new ArrayList();
		
		try{
			HttpSession session 	=	request.getSession(false);
			EpisodeDetailsTbl	epi			=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", bo.getEpisodeDetailsTbl().getEpisodeId(), 0, 0);
			
			epPlan=util.getActivePayerPlanForPatient(bo.getPatientDetailsTbl().getPatientId(), bo.getEpisodeDetailsTbl().getEpisodeId());
			if(epi.getPatientDetailsTbl()!=null){
				patientId				=		epi.getPatientDetailsTbl().getPatientId();
			}
			if(epi.getEpisodeId()!=null){
				episodeId				=		epi.getEpisodeId();
				episodeBarImage			=       util.getRadBarcode(episodeId);
			}
			if(bo.getPatientPaymentHeaderTbl()!=null && !bo.getPatientPaymentHeaderTbl().equals("")){
				billno					=		bo.getPatientPaymentHeaderTbl().getBillNo();
				totalDiscOnBill = getTotalDiscountAmountOnBillNo(bo.getPatientPaymentHeaderTbl().getBillNo());
			}
			if(epi.getPatientDetailsTbl()!=null){
				patientName=util.getPatientFullName(epi.getPatientDetailsTbl());
			}
			if(bo.getDiscountAmount()!=null && bo.getDiscountAmount()>0){
				discAmount				=		bo.getDiscountAmount();
			}
			if(bo.getPaidAmount()!=null && bo.getPaidAmount()>0){
				paidAmnt				=		bo.getPaidAmount();
			}
			if(bo.getTotalRefundAmount()!=null && bo.getTotalRefundAmount()>0){
				refundAmnt				=		bo.getTotalRefundAmount();
			}
			if(bo.getTotalAmount()!=null && bo.getTotalAmount()>0){
				totalAmount				=		bo.getTotalAmount();
			}
			if(epi!=null && epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi!=null && epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			
			if(epPlan.getMsCustomerSpTbl().getCustomerSpCode()!=null && !epPlan.getMsCustomerSpTbl().getCustomerSpCode().equals("")){
				customerSpCode=epPlan.getMsCustomerSpTbl().getCustomerSpCode();
				if(customerSpCode.equals("0110000006")){
					payer					="CASH";
				}
				else{
					payer                   ="CREDIT";
				}
			}
			if(epi.getEmpDetailsTbl()!=null){
				consultingDr	=	util.getDoctorFullName(epi.getEmpDetailsTbl());
			}
			if(epi.getMasterDepartmentTbl()!=null && !epi.getMasterDepartmentTbl().equals("") && epi.getMasterDepartmentTbl().getDepartmentDesc() !=null && !epi.getMasterDepartmentTbl().getDepartmentDesc().equals("")){
				department	=	epi.getMasterDepartmentTbl().getDepartmentDesc();
			}
			if(epi.getPatientDetailsTbl().getDob()!=null){
				age					=	util.convertDatetoAge(sdf5.format(epi.getPatientDetailsTbl().getDob()));
			}
			if(epi.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !epi.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
			   gender					=		epi.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
		    }
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/"+bo.getPatientPaymentHeaderTbl().getBillNo()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
	      
			document.add(new Paragraph("\n"));
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
		    if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
			}
		    
		  //Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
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
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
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
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			header="Refund Bill";
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UHID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+billno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(payer,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date & Time :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}			
			document.add(table);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("__________________________________________________________________________"));
			if(list!= null && list.size()>0){
					double servicePrice = 0.00;
					float[] widthsDR={0.15f,0.55f,0.15f};
					PdfPTable table1 = new PdfPTable(widthsDR);
					table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1.setWidthPercentage(100);
					PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					table1.addCell(k1);
					table1.addCell(k2);
					table1.addCell(k3);
					document.add(table1);
					PdfPTable table11 = new PdfPTable(widthsDR);
					table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table11.setWidthPercentage(100);
					Iterator listItr 	= 	list.iterator();
					String materialDesc = 	"";
					int sno=1;
					ArrayList materialList = new ArrayList();
					while(listItr.hasNext()){
						PaymentServiceDetailsTbl psdt = (PaymentServiceDetailsTbl)listItr.next();
						materialDesc = psdt.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
						servicePrice = psdt.getPayAmount();
						if(!materialList.contains(materialDesc))
						{
							PdfPCell  l11  	=	new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l12  	=	new PdfPCell(new Paragraph(""+materialDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
							PdfPCell  l13  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							materialList.add(materialDesc);
							sno++;
						}
						EpisodeServiceRenderedTbl epsr = psdt.getEpisodeServiceRenderedTbl();
						String serviceName = epsr.getServiceAlias();
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+serviceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(servicePrice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				document.add(table11);
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("__________________________________________________________________________"));
                //for op payer type
				float[] widthsDR1 = {0.40f,0.30f,0.15f};
				
				PdfPTable table2 = new PdfPTable(widthsDR1);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				//Refund Amount
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Refund Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(refundAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				//Discount Amount
				PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  o2 =new PdfPCell(new Paragraph("Discount Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(discAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				o3.disableBorderSide(Rectangle.BOX);
				o2.disableBorderSide(Rectangle.BOX);
				o1.disableBorderSide(Rectangle.BOX);
				table21.addCell(o1);
				table21.addCell(o2);
				table21.addCell(o3);
				//Firstly Adding Discount and after refund Amount
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
				//Commented because Got the mail from Susantha client dont want following information(Net Pay and Bill Outstanding) 
				//Net Payable
				
				document.add(table21);
				document.add(new Paragraph("_________________________________________________________________________"));
				Paragraph pu1 =new  Paragraph("Generated By"+":"+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				pu1.setAlignment(PdfPCell.ALIGN_RIGHT);
				document.add(pu1);
			
			}
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return bo.getPatientPaymentHeaderTbl().getBillNo();
	}
	//newly added for omega without logo print
	public String printRefundDetailsWithoutLogo(RefundHeaderTbl bo,ArrayList list,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		SimpleDateFormat sdf5		=	new SimpleDateFormat(util.getDateFormat());
		String	success		=	"";
		String	patientId	=	"";
		String	episodeId	=	"";
		String	receiptNo	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		String	payer		=	"";
		String	netAmtVal	=	"";
		Double	totamt		=	0.00;
		String 	address		=	"";
		String 	phone		=	"";
		String 	receiptId	=	"";
		String 	email		=	"";
		String 	hsno		=	"";
		String	location	=	"";
		String	city		=	"";
		String	title		=	"";
		String	docTitle	=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String spouseName   =	"";
		String maritalStatus= " ";
		String fatherName   =" ";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		String symbol		=	"\u20B9";
		String st123		=	"\u20B9";
		String billno = "";
		Double finalTotalAmount = 0.00;
		byte[]  receiptBarImage = null;
		byte[]  episodeBarImage =null;
		Double  discAmount		=0.0;
		Double  paidAmnt		=0.0;
		Double  refundAmnt		=0.0;
		Double totalAmount		=0.00;
		EpisodePayerPlanTbl epPlan=null;
		String	customerSpCode="";
		String header="";
		String  convert		=			"";
		ArrayList patPaidList = new ArrayList();
		
		try{
			HttpSession session 	=	request.getSession(false);
			EpisodeDetailsTbl	epi			=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", bo.getEpisodeDetailsTbl().getEpisodeId(), 0, 0);
			
			epPlan=util.getActivePayerPlanForPatient(bo.getPatientDetailsTbl().getPatientId(), bo.getEpisodeDetailsTbl().getEpisodeId());
			if(epi.getPatientDetailsTbl()!=null){
				patientId				=		epi.getPatientDetailsTbl().getPatientId();
			}
			if(epi.getEpisodeId()!=null){
				episodeId				=		epi.getEpisodeId();
				episodeBarImage			=       util.getRadBarcode(episodeId);
			}
			if(bo.getPatientPaymentHeaderTbl()!=null && !bo.getPatientPaymentHeaderTbl().equals("")){
				billno					=		bo.getPatientPaymentHeaderTbl().getBillNo();
			}
			if(epi.getPatientDetailsTbl()!=null){
				patientName=util.getPatientFullName(epi.getPatientDetailsTbl());
			}
			if(bo.getDiscountAmount()!=null && bo.getDiscountAmount()>0){
				discAmount				=		bo.getDiscountAmount();
			}
			if(bo.getPaidAmount()!=null && bo.getPaidAmount()>0){
				paidAmnt				=		bo.getPaidAmount();
			}
			if(bo.getTotalRefundAmount()!=null && bo.getTotalRefundAmount()>0){
				refundAmnt				=		bo.getTotalRefundAmount();
			}
			if(bo.getTotalAmount()!=null && bo.getTotalAmount()>0){
				totalAmount				=		bo.getTotalAmount();
			}
			if(epi!=null && epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi!=null && epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			
			if(epPlan.getMsCustomerSpTbl().getCustomerSpCode()!=null && !epPlan.getMsCustomerSpTbl().getCustomerSpCode().equals("")){
				customerSpCode=epPlan.getMsCustomerSpTbl().getCustomerSpCode();
				if(customerSpCode.equals("0110000006")){
					payer					="CASH";
				}
				else{
					payer                   ="CREDIT";
				}
			}
			if(epi.getEmpDetailsTbl()!=null){
				consultingDr	=	util.getDoctorFullName(epi.getEmpDetailsTbl());
			}
			if(epi.getMasterDepartmentTbl()!=null && !epi.getMasterDepartmentTbl().equals("") && epi.getMasterDepartmentTbl().getDepartmentDesc() !=null && !epi.getMasterDepartmentTbl().getDepartmentDesc().equals("")){
				department	=	epi.getMasterDepartmentTbl().getDepartmentDesc();
			}
			if(epi.getMasterDepartmentTbl()!=null && !epi.getMasterDepartmentTbl().equals("") && epi.getMasterDepartmentTbl().getDepartmentDesc() !=null && !epi.getMasterDepartmentTbl().getDepartmentDesc().equals("")){
				department	=	epi.getMasterDepartmentTbl().getDepartmentDesc();
			}
			
			if(epi.getPatientDetailsTbl().getDob()!=null){
				age					=	util.convertDatetoAge(sdf5.format(epi.getPatientDetailsTbl().getDob()));
			}
			if(epi.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !epi.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
			   gender					=		epi.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
		    }
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/"+bo.getPatientPaymentHeaderTbl().getBillNo()+"withoutLogo.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
	      
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
		    document.add(new Paragraph("\n"));
			header="Refund Bill - Cum -Receipt";
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+billno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(payer,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date & Time :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}			
			document.add(table);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("__________________________________________________________________________"));
			if(list!= null && list.size()>0){
					double servicePrice = 0.00;
					float[] widthsDR={0.15f,0.55f,0.15f};
					PdfPTable table1 = new PdfPTable(widthsDR);
					table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1.setWidthPercentage(100);
					PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					table1.addCell(k1);
					table1.addCell(k2);
					table1.addCell(k3);
					document.add(table1);
					PdfPTable table11 = new PdfPTable(widthsDR);
					table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table11.setWidthPercentage(100);
					Iterator listItr 	= 	list.iterator();
					String materialDesc = 	"";
					int sno=1;
					ArrayList materialList = new ArrayList();
					while(listItr.hasNext()){
						PaymentServiceDetailsTbl psdt = (PaymentServiceDetailsTbl)listItr.next();
						materialDesc = psdt.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
						servicePrice = psdt.getPayAmount();
						if(!materialList.contains(materialDesc))
						{
							PdfPCell  l11  	=	new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l12  	=	new PdfPCell(new Paragraph(""+materialDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
							PdfPCell  l13  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							materialList.add(materialDesc);
							sno++;
						}
						EpisodeServiceRenderedTbl epsr = psdt.getEpisodeServiceRenderedTbl();
						String serviceName = epsr.getServiceAlias();
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+serviceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(servicePrice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				document.add(table11);
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("__________________________________________________________________________"));
                //for op payer type
				float[] widthsDR1 = {0.40f,0.30f,0.15f};
				
				PdfPTable table2 = new PdfPTable(widthsDR1);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Refund Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(refundAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
				PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  o2 =new PdfPCell(new Paragraph("Discount Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(discAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				o3.disableBorderSide(Rectangle.BOX);
				o2.disableBorderSide(Rectangle.BOX);
				o1.disableBorderSide(Rectangle.BOX);
				table21.addCell(o1);
				table21.addCell(o2);
				table21.addCell(o3);
				PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell p2  =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalAmount-refundAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				p3.disableBorderSide(Rectangle.BOX);
				p2.disableBorderSide(Rectangle.BOX);
				p1.disableBorderSide(Rectangle.BOX);
				table21.addCell(p1);
				table21.addCell(p2);
				table21.addCell(p3);
				PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalAmount	-(discAmount) - (paidAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				q3.disableBorderSide(Rectangle.BOX);
				q2.disableBorderSide(Rectangle.BOX);
				q1.disableBorderSide(Rectangle.BOX);
				table21.addCell(q1);
				table21.addCell(q2);
				table21.addCell(q3);
				document.add(table21);
				document.add(new Paragraph("_________________________________________________________________________"));
				Paragraph pu =new  Paragraph(""+user.getUserName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				pu.setAlignment(PdfPCell.ALIGN_RIGHT);
				document.add(pu);
				
			}
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return bo.getPatientPaymentHeaderTbl().getBillNo();
	}
	
	//Online payment WL
	public EntityWithPageCount searchOnlinePaymentWorkList(Date fromDate,Date toDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		List screeningList	 	= 	null;
		ArrayList finalList		=	null;
		int	size				=	0;
		boolean firstClause 	= 	true;
		boolean firstClause1 	= 	true;
		Date   tDate            = null;
		OnlinePaymentDetailsTbl bo = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select op.patientDetailsTable.patientId,"+
								"op.episodeDetailsTable.episodeId,"+
								"op.accHolderName,op.accNo,op.masterBankTbl.bankName,"+
								"op.customerId,op.branchName,op.ifscCode,op.amount,op.refundHeaderTable.generatedTime,op.transferredDate,op.status,"+
								"op.onlinePaymentId"+
								" from OnlinePaymentDetailsTbl op ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" date(op.generatedDate) >= '"+sdf.format(fromDate)+"' and date(op.generatedDate) < '"+sdf.format(tDate)+"'");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(op.patientDetailsTable.patientId) like '%"+searchString+"%') or (UPPER(op.episodeDetailsTable.episodeId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(op.onlinePaymentId) from OnlinePaymentDetailsTbl op");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" date(op.generatedDate) >= '"+sdf.format(fromDate)+"' and date(op.generatedDate) < '"+sdf.format(tDate)+"'");
			    firstClause1 		= 	false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(op.patientDetailsTable.patientId) like '%"+searchString+"%') or (UPPER(op.episodeDetailsTable.episodeId) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query					=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<OnlinePaymentDetailsTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				bo = new OnlinePaymentDetailsTbl();
				if(obj[0]!=null){
					bo.setPatientId(obj[0].toString());
				}else{
					bo.setPatientId("");
				}
				
				if(obj[1]!=null){
					bo.setEpisodeId(obj[1].toString());
				}else{
					bo.setEpisodeId("");
				}
				if(obj[2]!=null){
					bo.setAccHolderName(obj[2].toString());
				}{
					bo.setAccHolderName(obj[2].toString());
				}
				if(obj[3]!=null){
					bo.setAccNo(obj[3].toString());
				}else{
					bo.setAccNo("");
				}
				if(obj[4]!=null){
					bo.setBankName(obj[4].toString());
				}else{
					bo.setBankName("");
				}
				if(obj[5]!=null){
					bo.setCustomerId(obj[5].toString());
				}else{
					bo.setCustomerId("");
				}
				if(obj[6]!=null){
				bo.setBranchName(obj[6].toString());
				}else{
					bo.setBranchName("");
				}
				if(obj[7]!=null){
					bo.setIfscCode(obj[7].toString());
				}else{
					bo.setIfscCode("");
				}
				if(obj[8]!=null){
					bo.setAmount((Double.parseDouble(obj[8].toString())));
				}
				else{
					bo.setAmount(0.0);
				}
				if(obj[9]!=null){
					bo.setGeneratedDate((Date)obj[9]);
				}
				if(obj[10]!=null){
					bo.setTransferredDate((Date)obj[10]);
				}
				if(obj[11]!=null){
					bo.setStatus(obj[11].toString());
				}
				if(obj[12]!=null){
					bo.setOnlinePaymentId(Long.parseLong(obj[12].toString()));
				}
				finalList.add(bo);
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(finalList, size);
		
		
	}
	
	//for OPD Refund reprint
	public ArrayList getCanceledServicesForOPdRefundReprint(String patientId ,String episodeId , String billNo,String refundId){
		
		Session session 					= 	null;
		ArrayList list 						= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry ="from PaymentServiceDetailsTbl ps where ps.patientDetailsTbl.patientId='"+patientId+"' and ps.episodeDetailsTbl.episodeId='"+episodeId+"'  and ps.patientPaymentHeaderTbl.billNo='"+billNo+"' and ps.episodeServiceRenderedTbl.serviceRenderedId in (select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.refundHeaderTbl.refundId='"+refundId+"' and e.deleteFlag=0 and e.refundFlag=1) ";
			list = (ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	} 
	public double getTotalDiscountAmountOnBillNo(String billNo){
		
		Session session 					= 	null;
		double totalDiscount				=	0.00;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Double amt = (Double)session.createQuery("select sum(d.totalDiscountAmount) from DiscountHeaderTbl d where d.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			if(amt!=null){
				totalDiscount = amt;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return totalDiscount;
	}
}

