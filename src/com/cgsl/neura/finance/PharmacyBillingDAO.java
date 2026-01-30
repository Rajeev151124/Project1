package com.cgsl.neura.finance;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientBillingVO;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unused"})
public class PharmacyBillingDAO {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyBillingDAO.class);
	public ArrayList<PaymentServiceDetailsTbl> getpaymentdetails(String billId) {
		
		ArrayList<PaymentServiceDetailsTbl> li 		= 	new ArrayList<PaymentServiceDetailsTbl>();
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo = '"+billId+"' and p.episodeServiceRenderedTbl.deleteFlag=1";
			Query query                     =  session.createQuery(qry); 			
			li = (ArrayList<PaymentServiceDetailsTbl>)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return li;
	}
	public ArrayList<PaymentServiceDetailsTbl> getpatientpaymentDetails(String patId,String epiId) {
		
		ArrayList<PaymentServiceDetailsTbl> li 		= 	new ArrayList<PaymentServiceDetailsTbl>();
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId ='"+patId+"' and p.episodeDetailsTbl.episodeId='"+epiId+"' and p.episodeServiceRenderedTbl.deleteFlag=1 order by p.patientPaymentHeaderTbl.billNo";
			Query query                     =  session.createQuery(qry); 			
			li = (ArrayList<PaymentServiceDetailsTbl>)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return li;
	} 
	public double getRefundAmount(String patId,String epiId) {
		
		ArrayList<PaymentServiceDetailsTbl> li 		= 	new ArrayList<PaymentServiceDetailsTbl>();
		Session session 					= 	null;
		Double  refundAmount  = 0.00;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			refundAmount	=	(Double)session.createQuery("select sum(totalRefundAmount) from RefundHeaderTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+epiId+"'").uniqueResult();
			if(refundAmount!=null){
				refundAmount	=refundAmount.doubleValue();
			}else {
				refundAmount  = 0.00;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return refundAmount;
	} 
	public double getRefundAmountBillwise(String billNO) {
		
		ArrayList<PaymentServiceDetailsTbl> li 		= 	new ArrayList<PaymentServiceDetailsTbl>();
		Session session 					= 	null;
		Double  refundAmount  = 0.00;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			refundAmount	=	(Double)session.createQuery("select sum(totalRefundAmount) from RefundHeaderTbl e where e.patientPaymentHeaderTbl.billNo='"+billNO+"'").uniqueResult();
			if(refundAmount!=null){
				refundAmount	=refundAmount.doubleValue();
			}else {
				refundAmount  = 0.00;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return refundAmount;
	} 
	public String getDiscountIDfromBillID(String billNo) {
		
		String discountID = "";
		ArrayList list=new ArrayList();
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from PaymentDetailsTbl p where p.receiptId='"+billNo+"'").list();
			if(list.size()>0){
				Iterator it=list.iterator();
				while(it.hasNext()){
					PaymentDetailsTbl pay=(PaymentDetailsTbl)it.next();
					if(pay.getDiscountHeaderTbl()!=null){
						discountID=pay.getDiscountHeaderTbl().getDiscountId();
					}
				}
				
			}
           session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return discountID;
	}
	public String selectPatIDEpIIDFromDB(String billNo) {
		
		String patId = "";
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			patId=(String)session.createQuery("select distinct(p.patientDetailsTbl.patientId) from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}

		return patId;
	}
	public String getEpisodeIdByPatientId(String patId) {
		
		String epdId = "";
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			epdId=(String)session.createQuery("select e.episodeId from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.status='open'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}

		return epdId;
	}
	public String selectEpIIDFromDB(String billNo) {
		
		String patId = "";
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			patId=(String)session.createQuery("select distinct(p.episodeDetailsTbl.episodeId) from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}

		return patId;
	}
	public ArrayList selectFromDb(String patId,String epdId,String billNo) {
		
		ArrayList list = new ArrayList();
		ArrayList epList = new ArrayList();
		Session session =HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			double sprice = 0;
			String s = "open";
			String pid = "";
			String eid = "";
			String conname = "";
			double count5 = 0.00;
			String count4 = "";
			String bill_no = "";
			boolean qryflag = false;
			String refund="";
			double refund1=0;
			String billNum="";
			if (billNo != null && !billNo.equals("")) {
					
					bill_no = billNo;
					qryflag = true;
			}
			
			epList=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+epdId+"' and e.episodeDetailsTbl.status='open' and e.servicePrice!=0 and e.masterServiceMaterialGroupTbl.serviceMaterialGroupId=1003").list();
			
			Iterator it=epList.iterator();
			if (qryflag) {
				while(it.hasNext()){
					String billId="";
					EpisodeServiceRenderedTbl ep=(EpisodeServiceRenderedTbl)it.next();
					billId=(String)session.createQuery("select p.patientPaymentHeaderTbl.billNo from PaymentServiceDetailsTbl p where p.episodeServiceRenderedTbl.serviceRenderedId="+ep.getServiceRenderedId()+"").uniqueResult();
					if(bill_no.equals(billId)){
						pid = ep.getPatientDetailsTbl().getPatientId();
						eid = ep.getEpisodeDetailsTbl().getEpisodeId();
						ArrayList totRefList		=	new ArrayList();
						totRefList					=	(ArrayList)session.createQuery("select totalRefundAmount from RefundHeaderTbl e where e.patientDetailsTbl.patientId='"+pid+"' and e.episodeDetailsTbl.episodeId='"+eid+"' and e.patientPaymentHeaderTbl.billNo='"+bill_no+"'").list();
						if(totRefList!=null && totRefList.size()>0){
							if(totRefList.get(0)!=null){
								refund=totRefList.get(0).toString();
							}
						}
						sprice=(Double)session.createQuery("select sum(p.payAmount) from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pid+"' and p.episodeDetailsTbl.episodeId='"+eid+"' and p.patientPaymentHeaderTbl.billNo='"+bill_no+"'").uniqueResult();
						double count = 0.00;
						count=(Double)session.createQuery("select p.amountReceived from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+pid+"' and p.episodeDetailsTbl.episodeId='"+eid+"' and p.billNo='"+bill_no+"'").uniqueResult();
						String count2 = bill_no;
						if(ep.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							conname=ep.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+ep.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
						
						PaymentDetailsTbl payDetails=new PaymentDetailsTbl();
						payDetails=(PaymentDetailsTbl)session.createQuery("from PaymentDetailsTbl p where  p.patientDetailsTbl.patientId='"+pid+"' and p.episodeDetailsTbl.episodeId='"+eid+"' and p.receiptId='"+bill_no+"'").uniqueResult();
						if(payDetails.getDiscountHeaderTbl()!=null){
							count5 =payDetails.getDiscountHeaderTbl().getTotalDiscountAmount();	
							count4 = payDetails.getDiscountHeaderTbl().getDiscountId();
						}
						PatientBillingVO pbill = new PatientBillingVO();
						pbill.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
						pbill.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());
						pbill.setPatientId(ep.getPatientDetailsTbl().getPatientId());
						if(ep.getEpisodeDetailsTbl().getRefDoctor()!=null){
							pbill.setRefDoctor(ep.getEpisodeDetailsTbl().getRefDoctor());
						}
						if(ep.getEpisodeDetailsTbl().getRefHospital()!=null){
							pbill.setRefHospital(ep.getEpisodeDetailsTbl().getRefHospital());
						}
						pbill.setServiceRender(ep.getServiceRenderedId());
						pbill.setConsultingDr(conname);
						SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
						pbill.setGender(ep.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
						if(ep.getPatientDetailsTbl().getDob()!=null){
							SimpleDateFormat sdfAge		=	new SimpleDateFormat(util.getDateFormat());
							String age					=	util.convertDatetoAge(sdfAge.format(ep.getPatientDetailsTbl().getDob()));
							pbill.setAge(age);
						}
						pbill.setHouseno(ep.getPatientDetailsTbl().getCorrHsno());
						if(ep.getPatientDetailsTbl().getCorrStreet()!=null){
							pbill.setStreet(ep.getPatientDetailsTbl().getCorrStreet());
						}
						if(ep.getPatientDetailsTbl().getCorrCity()!=null){
							pbill.setStreet(ep.getPatientDetailsTbl().getCorrCity());
						}
						if(ep.getPatientDetailsTbl().getFirstName()!=null){
							pbill.setFirstName(ep.getPatientDetailsTbl().getFirstName());
						}
						if(ep.getPatientDetailsTbl().getMiddleName()!=null){
							pbill.setMiddleName(ep.getPatientDetailsTbl().getMiddleName());
						}
						if(ep.getPatientDetailsTbl().getLastName()!=null){
							pbill.setLastName(ep.getPatientDetailsTbl().getLastName());
						}
						pbill.setSerprice(ep.getServicePrice());
						pbill.setQuantity(ep.getQuantity());
						pbill.setAmount(sprice);
						pbill.setDepartment(ep.getMasterDepartmentTbl().getDepartmentDesc());
						if (count != 0) {
							pbill.setTotalamtPaid(count);
						} else {
							pbill.setTotalamtPaid(0);
						}
						if (!count2.equalsIgnoreCase("")) {
							pbill.setBillNo(count2);
							String invNumber=(String)session.createQuery("select invoiceNo from PaymentDetailsTbl where receiptId='"+count2+"'").uniqueResult();
							pbill.setInvoiceNo(invNumber);
						} else {
							pbill.setBillNo("0");
						}
						if (!count4.equalsIgnoreCase("")) {
							pbill.setDiscountID(count4);
						} else {
							pbill.setDiscountID("0");
						}
						if (count5 != 0) {
							pbill.setTotalDiscount(count5);
						} else {
							pbill.setTotalDiscount(0);
						}
	                    pbill.setRefAmt(refund);
						pbill.setBillNo(billId);
						list.add(pbill);
					}
				}
			}else {
				while(it.hasNext()){
					EpisodeServiceRenderedTbl ep=(EpisodeServiceRenderedTbl)it.next();
					pid = ep.getPatientDetailsTbl().getPatientId();
					eid = ep.getEpisodeDetailsTbl().getEpisodeId();
					if(ep.getPaymentFlag()==1){
						sprice						=	sprice+(ep.getQuantity()*ep.getServicePrice());
					}else if(ep.getDeleteFlag()==1){
						sprice						=	sprice+(ep.getQuantity()*ep.getServicePrice());
					}
					double count = 0.00;
					
					ArrayList totAmtList		=	new ArrayList();
					totAmtList					=	(ArrayList)session.createQuery("select sum(e.episodeServiceRenderedTbl.servicePrice*e.episodeServiceRenderedTbl.quantity) from PaymentServiceDetailsTbl e where e.patientDetailsTbl.patientId='"+pid+"' and e.episodeDetailsTbl.episodeId='"+epdId+"' and e.episodeServiceRenderedTbl.masterServiceMaterialGroupTbl.serviceMaterialGroupId=1003").list();
					if(totAmtList!=null && totAmtList.size()>0){
						if(totAmtList.get(0)!=null){
							count=Double.parseDouble(totAmtList.get(0).toString());
						}
					}
					String count2 = "";
					ArrayList totRefList		=	new ArrayList();
					totRefList					=	(ArrayList)session.createQuery("select e.patientPaymentHeaderTbl.billNo from PaymentServiceDetailsTbl e where e.patientDetailsTbl.patientId='"+pid+"' and e.episodeDetailsTbl.episodeId='"+epdId+"' and e.episodeServiceRenderedTbl.serviceRenderedId="+ep.getServiceRenderedId()+"").list();
					if(totRefList!=null && totRefList.size()>0){
						if(totRefList.get(0)!=null){
							count2=totRefList.get(0).toString();
						}
					}
					
					ArrayList totDiscList		=	new ArrayList();
					totDiscList					=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pid+"' and e.episodeDetailsTbl.episodeId='"+epdId+"'").list();
					if(totDiscList!=null && totDiscList.size()>0){
						if(totDiscList.get(0)!=null){
							count5=Double.parseDouble(totDiscList.get(0).toString());
						}
					}
					ArrayList discIdList		=	new ArrayList();
					discIdList					=	(ArrayList)session.createQuery("select e.discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pid+"' and e.episodeDetailsTbl.episodeId='"+epdId+"'").list();
					if(discIdList!=null && discIdList.size()>0){
						if(discIdList.get(0)!=null){
							count4=discIdList.get(0).toString();
						}
					}
					PatientBillingVO pbill = new PatientBillingVO();
					pbill.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
					pbill.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());
					pbill.setPatientId(ep.getPatientDetailsTbl().getPatientId());
					if(ep.getEpisodeDetailsTbl().getRefDoctor()!=null){
						pbill.setRefDoctor(ep.getEpisodeDetailsTbl().getRefDoctor());
					}
					if(ep.getEpisodeDetailsTbl().getRefHospital()!=null){
						pbill.setRefHospital(ep.getEpisodeDetailsTbl().getRefHospital());
					}
					pbill.setServiceRender(ep.getServiceRenderedId());
					if(ep.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
						conname=ep.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+ep.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						pbill.setConsultingDr(conname);
					}
					SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
					pbill.setGender(ep.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
					if(ep.getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfAge		=	new SimpleDateFormat(util.getDateFormat());
						String age					=	util.convertDatetoAge(sdfAge.format(ep.getPatientDetailsTbl().getDob()));
						pbill.setAge(age);
					}
					pbill.setHouseno(ep.getPatientDetailsTbl().getCorrHsno());
					if(ep.getPatientDetailsTbl().getCorrStreet()!=null){
						pbill.setStreet(ep.getPatientDetailsTbl().getCorrStreet());
					}
					if(ep.getPatientDetailsTbl().getCorrCity()!=null){
						pbill.setStreet(ep.getPatientDetailsTbl().getCorrCity());
					}
					if(ep.getPatientDetailsTbl().getFirstName()!=null){
						pbill.setFirstName(ep.getPatientDetailsTbl().getFirstName());
					}
					if(ep.getPatientDetailsTbl().getMiddleName()!=null){
						pbill.setMiddleName(ep.getPatientDetailsTbl().getMiddleName());
					}
					if(ep.getPatientDetailsTbl().getLastName()!=null){
						pbill.setLastName(ep.getPatientDetailsTbl().getLastName());
					}
					pbill.setSerprice(ep.getServicePrice());
					pbill.setQuantity(ep.getQuantity());
					pbill.setAmount(sprice);
					pbill.setDepartment(ep.getMasterDepartmentTbl().getDepartmentDesc());
					if (count != 0) {
						pbill.setTotalamtPaid(count);
					} else {
						pbill.setTotalamtPaid(0);
					}
					if (!count2.equalsIgnoreCase("")) {
						pbill.setBillNo(count2);
						String invNumber=(String)session.createQuery("select invoiceNo from PaymentDetailsTbl where receiptId='"+count2+"'").uniqueResult();
						pbill.setInvoiceNo(invNumber);
					} else {
						pbill.setBillNo("0");
						pbill.setInvoiceNo("");
					}
					
					if(!pbill.getBillNo().equals("0") && !billNum.equals(pbill.getBillNo())){
						ArrayList totReList		=	new ArrayList();
						totReList					=	(ArrayList)session.createQuery("select totalRefundAmount from RefundHeaderTbl e where e.patientDetailsTbl.patientId='"+pid+"' and e.episodeDetailsTbl.episodeId='"+eid+"' and e.patientPaymentHeaderTbl.billNo='"+pbill.getBillNo()+"'").list();
						if(totReList!=null && totReList.size()>0){
							Iterator rit=totReList.iterator();
							while(rit.hasNext()){
								double refAmt=(Double)rit.next();
								refund1=refund1+refAmt;
							}
						}
					}
					billNum=pbill.getBillNo();
					if (!count4.equalsIgnoreCase("")) {
						pbill.setDiscountID(count4);
					} else {
						pbill.setDiscountID("0");
					}
					if (count5 != 0) {
						pbill.setTotalDiscount(count5);
					} else {
						pbill.setTotalDiscount(0);
					}
					pbill.setRefAmt(""+refund1);
					list.add(pbill);
				}
			}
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
	public PaymentDetailsTbl getBillIdFromInvNo(String invNo){
		
		PaymentDetailsTbl pay	=	new PaymentDetailsTbl();
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			pay=(PaymentDetailsTbl)session.createQuery("from PaymentDetailsTbl where invoiceNo='"+invNo+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return pay;
	}
	public ArrayList getPharmacyDetails(String invNo){
		
		ArrayList list		=	new ArrayList();
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from PharmacyStockIssueItemTbl where pharmacyStockIssueHeaderTbl.paymentDetailsTbl.invoiceNo='"+invNo+"'").list();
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
}