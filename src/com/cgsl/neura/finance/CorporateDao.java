package com.cgsl.neura.finance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CorporatePartialPaymentTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})

public class CorporateDao {
	org.apache.log4j.Logger log	=	Logger.getLogger(CorporateDao.class);
	Utility util 		   		= 	Utility.getInstance();
	
	public  ArrayList  getCorporatePatientList(String payerId,String patId){
		
		ArrayList<PaymentDetailsTbl>	list		=	 null;
		ArrayList billList = new ArrayList();
		int loopCount =0;
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String sql	=	"";
			if(patId!=null && !patId.equals("")){
				sql					=	"from PaymentDetailsTbl p where  p.episodeDetailsTbl.episodeId in (select ep.episodeDetailsTbl.episodeId from  EpisodePayerPlanTbl ep where ep.msCustomerSpTbl.customerSpCode='"+payerId+"' and ep.patientDetailsTbl.patientId='"+patId+"' and  ep.activePayer='1') and (p.receiptId like 'OPCR%' or p.receiptId like 'PHCR%') and p.episodeDetailsTbl.episodeId not in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c where c.patientDetailsTbl.patientId='"+patId+"') ";
			}else{
				sql					=	"from PaymentDetailsTbl p where  p.episodeDetailsTbl.episodeId in (select ep.episodeDetailsTbl.episodeId from  EpisodePayerPlanTbl ep where ep.msCustomerSpTbl.customerSpCode='"+payerId+"' and  ep.activePayer='1') and (p.receiptId like 'OPCR%' or p.receiptId like 'PHCR%') and p.episodeDetailsTbl.episodeId not in(select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c) ";
			}
			
			list						=	(ArrayList)session.createQuery(sql).list();
			
			String	sql1	=	"";
			
			if(patId!=null && !patId.equals("")){
				sql1				=	"select patientDetailsTbl.patientId,patientDetailsTbl.firstName,patientDetailsTbl.lastName,episodeDetailsTbl.episodeId,sum(episodeServiceRenderedTbl.servicePrice*episodeServiceRenderedTbl.confirmedQty),sum(patientContribution),sum(tpa1Contribution),episodeDetailsTbl.generatedDate from PatientPaymentApportionmentTbl p where p.msCustomerSpTblByTpa1PayerPlanId.customerSpCode='"+payerId+"' and p.patientDetailsTbl.patientId='"+patId+"' group by  patientDetailsTbl.patientId,patientDetailsTbl.firstName,patientDetailsTbl.lastName,episodeDetailsTbl.episodeId,episodeDetailsTbl.generatedDate";
			}else{//add episode_id not in (CorporatePaymentTbl condition here)
				sql1				=	"select patientDetailsTbl.patientId,patientDetailsTbl.firstName,patientDetailsTbl.lastName,episodeDetailsTbl.episodeId,sum(episodeServiceRenderedTbl.servicePrice*episodeServiceRenderedTbl.confirmedQty),sum(patientContribution),sum(tpa1Contribution),episodeDetailsTbl.generatedDate from PatientPaymentApportionmentTbl p where p.msCustomerSpTblByTpa1PayerPlanId.customerSpCode='"+payerId+"' group by  patientDetailsTbl.patientId,patientDetailsTbl.firstName,patientDetailsTbl.lastName,episodeDetailsTbl.episodeId,episodeDetailsTbl.generatedDate";
			}	
			Iterator it					=	session.createQuery(sql1).iterate();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				PaymentDetailsTbl pay	=	new PaymentDetailsTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new	EpisodeDetailsTbl();
				String patId1	=	"";
				String billNo	=	"";
				if(obj[0]!=null){
					patId1	=	obj[0].toString();
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}else{
					pat.setFirstName("");
				}
				if(obj[2]!=null){
					pat.setLastName(obj[2].toString());
				}else{
					pat.setLastName("");
				}
				ArrayList totDiscList			=	new ArrayList();
				double count 					= 	0.00;
				if(obj[3]!=null) {
					String epId	=	obj[3].toString();
					if(loopCount==0){
						billList = getCreditBillNo(patId1,epId);
					}
					
					epi.setEpisodeId(obj[3].toString());
					totDiscList						=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+patId1+"' and e.episodeDetailsTbl.episodeId='"+epId+"'").list();
					if(totDiscList!=null && totDiscList.size()>0){
						if(totDiscList.get(0)!=null){
							count=Double.parseDouble(totDiscList.get(0).toString());
							pay.setDiscountAmount(count);
						}
					}
					if(billNo != null && !billNo.equals("")){
						pay.setReceiptId((String)billList.get(0));
					}
				}
				if(obj[4]!=null){
					pay.setTotalBillAmount(Double.parseDouble(obj[4].toString()));
				}
				if(obj[5]!=null){
					pay.setPatientPaidAmount(Double.parseDouble(obj[5].toString()));
				}
				if(obj[6]!=null){
					pay.setTotalAmount(Double.parseDouble(obj[6].toString()));
				}
				
				if(obj[7]!=null){
					epi.setGeneratedDate((Date)obj[7]);//(Double.parseDouble(obj[5].toString()));
				}
				pay.setPatientDetailsTbl(pat);
				pay.setEpisodeDetailsTbl(epi);
				list.add(pay);
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	//added method for corporate patients list
	//author : uday
	public ArrayList  getCorporatePatientListNew(String payerId,String patId){
		
		ArrayList<PaymentDetailsTbl>	list		=	 new ArrayList<PaymentDetailsTbl>();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String sql	=	"";
			if(patId!=null && !patId.equals("")){
				sql	=	"select p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId,p.billNo,p.totalBillAmount,p.totalPayerAmount,p.totalPatientAmount,p.episodeDetailsTbl.generatedDate,(select sum(coPayAmt+mouAmt+splConAmt+diffAmt) from CoPayerBillTbl where episodeDetailsTbl.episodeId=p.episodeDetailsTbl.episodeId and activeFlag='1') from PatientPaymentHeaderTbl p where  p.episodeDetailsTbl.episodeId in (select ep.episodeDetailsTbl.episodeId from  EpisodePayerPlanTbl ep where ep.msCustomerSpTbl.customerSpCode='"+payerId+"' and ep.patientDetailsTbl.patientId='"+patId+"' and  ep.activePayer='1') and (p.billNo like 'OPCR%' or p.billNo like 'PHCR%' or p.billNo like 'RTCR%' or p.billNo like 'IPCR%') and p.episodeDetailsTbl.episodeId not in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c where c.patientDetailsTbl.patientId='"+patId+"')";
			}else{
				sql	=	"select p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId,p.billNo,p.totalBillAmount,p.totalPayerAmount,p.totalPatientAmount,p.episodeDetailsTbl.generatedDate,(select sum(coPayAmt+mouAmt+splConAmt+diffAmt) from CoPayerBillTbl where episodeDetailsTbl.episodeId=p.episodeDetailsTbl.episodeId and activeFlag='1') from PatientPaymentHeaderTbl p  where  p.episodeDetailsTbl.episodeId in (select ep.episodeDetailsTbl.episodeId from  EpisodePayerPlanTbl ep where ep.msCustomerSpTbl.customerSpCode='"+payerId+"' and ep.activePayer='1') and (p.billNo like 'OPCR%' or p.billNo like 'PHCR%' or p.billNo like 'RTCR%' or p.billNo like 'IPCR%') and p.episodeDetailsTbl.episodeId not in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c ) ";
			}
			Iterator it					    =	session.createQuery(sql).iterate();
			Iterator it1					=	session.createQuery(sql).iterate();
			ArrayList<String>	episodeIds		=	 new ArrayList<String>();
			while(it1.hasNext()){
				Object obj1[]	=	(Object[])it1.next();
				if(obj1[3]!=null) {
					episodeIds.add(obj1[3].toString());
				}
			    
			}
			Query epsrcTblQuery = session.createQuery("from  EpisodeServiceRenderedTbl es where es.episodeDetailsTbl.episodeId in (:episodeIdList) ")
					.setParameterList("episodeIdList", episodeIds);
			ArrayList<EpisodeServiceRenderedTbl> episodeSrcList = (ArrayList<EpisodeServiceRenderedTbl>)epsrcTblQuery.list();
			Map<String, BigDecimal> cancelAmountMap  = new HashMap<>();
			for(EpisodeServiceRenderedTbl episodeSrvcTbl:episodeSrcList) {
				String episodeId = episodeSrvcTbl.getEpisodeDetailsTbl().getEpisodeId();
				Byte deleteFlag = episodeSrvcTbl.getDeleteFlag();
				Integer servRendId = 0;
				if(deleteFlag == 0) {
					 servRendId = episodeSrvcTbl.getServiceRenderedId();
				}
				Set<PatientPaymentApportionmentTbl> patientApportTbls = episodeSrvcTbl.getPatientPaymentApportionmentTbls();
				for(PatientPaymentApportionmentTbl ppat: patientApportTbls){
					if(ppat.getTpa1Contribution()>0 && ppat.getEpisodeServiceRenderedTbl()!=null && ppat.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null
							&& ppat.getEpisodeServiceRenderedTbl().getServiceRenderedId().equals(servRendId)){
						if(deleteFlag == 0) {
							if(episodeSrvcTbl.getServicePrice() != null) {
								if(!cancelAmountMap.containsKey(episodeId)) {
									cancelAmountMap.put(episodeId, BigDecimal.valueOf(episodeSrvcTbl.getServicePrice()));
								}else {
									BigDecimal previousAmt = cancelAmountMap.get(episodeId);							
									cancelAmountMap.put(episodeId, previousAmt.add(BigDecimal.valueOf(episodeSrvcTbl.getServicePrice())));
								}
								
							}else {
								cancelAmountMap.put(episodeId, BigDecimal.valueOf(0.0));
							}	
							
						}
					}
				}
				
			}
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				PaymentDetailsTbl pay	=	new PaymentDetailsTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new	EpisodeDetailsTbl();
				
				if(obj[0]!=null){
					//patId1	=	obj[0].toString();
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}else{
					pat.setFirstName("");
				}
				if(obj[2]!=null){
					pat.setLastName(obj[2].toString());
				}else{
					pat.setLastName("");
				}
				if(obj[3]!=null){
					epi.setEpisodeId(obj[3].toString());
				}else{
					epi.setEpisodeId("");
				}
				if(obj[4]!= null){
					pay.setReceiptId(obj[4].toString());
				}
				if(obj[5]!=null){
					String episodeId = obj[3].toString();
					double billAmount = Double.parseDouble(obj[5].toString());
					if (cancelAmountMap.containsKey(episodeId)) {
						Double cancelSrvAmt = cancelAmountMap.get(episodeId).doubleValue();
						double finalBilamt = billAmount - cancelSrvAmt;
						pay.setTotalBillAmount(finalBilamt);
					} else {
						pay.setTotalBillAmount(billAmount);
					}
					
				}
				if(obj[4].toString().substring(0,4).equalsIgnoreCase("IPCR")){
					if(obj[7]!=null){
						
						pay.setPatientPaidAmount(Double.parseDouble(obj[7].toString()));
					}else{
						pay.setPatientPaidAmount(0.00);
					}
				}else{
					pay.setPatientPaidAmount(0.00);
				}
				if(obj[6]!=null){ //for credit amount
					String episodeId = obj[3].toString();
					Long amt = Math.round(Double.parseDouble(obj[6].toString()));
					if (cancelAmountMap.containsKey(episodeId)) {
						Double cancelSrvAmt = cancelAmountMap.get(episodeId).doubleValue();
						double totalamt = amt - cancelSrvAmt;
						pay.setTotalAmount(totalamt);
					} else {
						pay.setTotalAmount(amt.doubleValue());
					}
				}
				
				if(obj[8]!=null){
					epi.setGeneratedDate((Date)obj[8]);
				}
				if(obj[9]!=null){
					pay.setTotalDiscount(Double.parseDouble(obj[9].toString()));
				}else{
					pay.setTotalDiscount(0);
				}
				pay.setPatientDetailsTbl(pat);
				pay.setEpisodeDetailsTbl(epi);
				list.add(pay);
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
	public ArrayList  getPartialCorporatePatientListNew(String payerId,String patId){
		
		ArrayList<PaymentDetailsTbl>	list		=	 new ArrayList<PaymentDetailsTbl>();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String sql	=	"";
			if(patId!=null && !patId.equals("")){
				sql	=	"select p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId,p.billNo,p.amount,p.dueAmount,p.netAmount,p.episodeDetailsTbl.generatedDate,p.corporatePaymentId from CorporatePaymentTbl p where  p.episodeDetailsTbl.episodeId in (select ep.episodeDetailsTbl.episodeId from  EpisodePayerPlanTbl ep where ep.msCustomerSpTbl.customerSpCode='"+payerId+"' and ep.patientDetailsTbl.patientId='"+patId+"' and  ep.activePayer='1') and (p.billNo like 'OPCR%' or p.billNo like 'PHCR%' or p.billNo like 'RTCR%' or p.billNo like 'IPCR%') and p.episodeDetailsTbl.episodeId  in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c where c.patientDetailsTbl.patientId='"+patId+"') and p.flag='1' ";
			}else{
				sql	=	"select p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId,p.billNo,p.amount,p.dueAmount,p.netAmount,p.episodeDetailsTbl.generatedDate,p.corporatePaymentId from CorporatePaymentTbl p where  p.episodeDetailsTbl.episodeId in (select ep.episodeDetailsTbl.episodeId from  EpisodePayerPlanTbl ep where ep.msCustomerSpTbl.customerSpCode='"+payerId+"' and ep.activePayer='1') and (p.billNo like 'OPCR%' or p.billNo like 'PHCR%' or p.billNo like 'RTCR%' or p.billNo like 'IPCR%') and p.episodeDetailsTbl.episodeId  in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c ) and p.flag='1'";
			}
			Iterator it					=	session.createQuery(sql).iterate();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				PaymentDetailsTbl pay	=	new PaymentDetailsTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new	EpisodeDetailsTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}else{
					pat.setFirstName("");
				}
				if(obj[2]!=null){
					pat.setLastName(obj[2].toString());
				}else{
					pat.setLastName("");
				}
				if(obj[3]!=null){
					epi.setEpisodeId(obj[3].toString());
				}else{
					epi.setEpisodeId("");
				}
				if(obj[4]!= null){
					pay.setReceiptId(obj[4].toString());
				}
				if(obj[5]!=null){
					pay.setTotalBillAmount(Double.parseDouble(obj[5].toString()));
				}
				if(obj[6]!=null){ //for credit amount
					pay.setTotalAmount(Double.parseDouble(obj[6].toString()));
				}
				if(obj[7]!=null){
					pay.setPatientPaidAmount(Double.parseDouble(obj[7].toString()));
				}else{
					pay.setPatientPaidAmount(0.00);
				}
				if(obj[8]!=null){
					epi.setGeneratedDate((Date)obj[8]);
				}
				if(obj[9]!=null){
					pay.setCorporatePaymentId(obj[9].toString());
				}
				pay.setPatientDetailsTbl(pat);
				pay.setEpisodeDetailsTbl(epi);
				list.add(pay);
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
	
	public void updateClearanceNo(String invoiceNo,String billNo,String ClearanceNo){
		
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			session.createQuery("update PaymentDetailsTbl p set p.billSpNo='"+billNo+"' ,p.clearanceSpNo='"+ClearanceNo+"' where p.invoiceSpNo='"+invoiceNo+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	public void updateEpisodeRender(String invoiceNo,String billNo,String ClearanceNo){
		
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl e set e.billSpNo='"+billNo+"' ,e.clearanceSpNo='"+ClearanceNo+"' where e.invoiceSpNo='"+invoiceNo+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	public void updateEpisodeRenderForIpd(String invoiceNo,String billNo,String ClearanceNo){
		
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl e set e.payerBillSpNo='"+billNo+"' ,e.payerClearanceSpNo='"+ClearanceNo+"' where e.payerInvoiceSpNo='"+invoiceNo+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	public Object[] getPartialPayemntDetails(String invoiceNo){
		
		Object[] obj		=	null;
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			obj	=	(Object[])session.createQuery("select sum(c.payAmount),sum(c.disallowance),sum(c.discount),sum(c.tds) from CorporatePartialPaymentTbl c where c.baseInvoiceNo='"+invoiceNo+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	//getCreditBillNo
	public ArrayList getCreditBillNo(String patientId ,String episodeId){
		
		ArrayList list = new ArrayList();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list = (ArrayList)session.createQuery("select p.billNo from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.billNo like 'OPCR%' ").list();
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
	
	public void updateCorporatePartialTbl(String corporateId,String invoiceNo){
		
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			session.createQuery("update CorporatePartialPaymentTbl c set c.corporatePaymentTbl.corporatePaymentId='"+corporateId+"' where c.invoiceNo='"+invoiceNo+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	public ArrayList getPartialPaymentDetails(String invoiceNo){
		
		ArrayList<CorporatePartialPaymentTbl>	list	=	null;
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list	=	(ArrayList<CorporatePartialPaymentTbl>)session.createQuery(" from CorporatePartialPaymentTbl c  where c.baseInvoiceNo='"+invoiceNo+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getInvoiceList(String invoiceNo){
		
		ArrayList	list	=	null;
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list	=	(ArrayList)session.createQuery("select invoiceNo,billNo from CorporatePartialPaymentTbl c  where c.baseInvoiceNo='"+invoiceNo+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public void updateClearanceInCorporate(String invoiceNo,String clearanceNO){
		
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			session.createQuery("update CorporatePaymentTbl c set c.clearanceNo='"+clearanceNO+"' where c.invoiceNo='"+invoiceNo+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
	}
}