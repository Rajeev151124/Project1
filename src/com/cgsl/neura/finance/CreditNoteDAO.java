package com.cgsl.neura.finance;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.CreditNoteTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class CreditNoteDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(CreditNoteDAO.class);
	Utility util = Utility.getInstance();
	/**
	 * @param patId
	 * @return episodedetails
	 */
	public EpisodeDetailsTbl getEpisodeDetails(String patId){
		
		EpisodeDetailsTbl	epd				=	new EpisodeDetailsTbl();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			epd								=	(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.status='open'").uniqueResult();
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
		return epd;
	}
	
	public EpisodeDetailsTbl getEpisodeDetails1(String patId,String epdId){
		
		EpisodeDetailsTbl	epd				=	new EpisodeDetailsTbl();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			epd								=	(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and  episodeId='"+epdId+"'").uniqueResult();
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
		return epd;
	}
	/**
	 * @param patId
	 * @return episodedetails
	 */
	public boolean checkMedicalDischarge(EpisodeDetailsTbl epd){
		
		boolean flag						=	false;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			List list						=	session.createQuery("from MedicalDischargeDetailsTbl p where p.patientDetailsTbl.patientId='"+epd.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+epd.getEpisodeId()+"'").list();
			if(list!=null && list.size()>0){
				flag						=	true;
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
		return flag;
	}
	/**
	 * @param bean
	 * @return credit note details
	 */
	public CreditNoteTbl search(EpisodeDetailsTbl bean,ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList) {
		
		CreditNoteTbl credit			=	new CreditNoteTbl();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			credit.setEpisodeDetailsTbl(bean);
			credit.setPatientDetailsTbl(bean.getPatientDetailsTbl());
			//Calculating patient paid amount
			Double patPaidAmount			=	(Double)session.createQuery("select sum(totalAmount) from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").uniqueResult();
			if(patPaidAmount!=null){
				credit.setPatientPaidAmount(patPaidAmount);
			}
			// Calculating discount
			Double patDisAmount				=	(Double)session.createQuery("select sum(totalDiscountAmount) from DiscountHeaderTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").uniqueResult();
			if(patDisAmount!=null){
				credit.setTotalDiscountAmount(patDisAmount);
			}

			//Calculating bill amount
			if(ipdPackServiceList!=null && ipdPackServiceList.size()>0){
				double patAmt=0.00;
				for(EpisodeServiceRenderedTbl ep:ipdPackServiceList){
					if(ep.getServiceAvail()==1){
						patAmt=patAmt+(ep.getConfirmedQty()*ep.getServicePrice());
					}
				}
				credit.setTotalBillAmount(patAmt);
			}else{
				Double patBillAmount			=	(Double)session.createQuery("select sum(p.confirmedQty*p.servicePrice) from EpisodeServiceRenderedTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and p.deleteFlag=1").uniqueResult();
				double cgstAmt1=0.00;
				double sgstAmt1=0.00;
				ArrayList al11					=	(ArrayList)util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "patientDetailsTbl.patientId", bean.getPatientDetailsTbl().getPatientId(), "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "deleteFlag", "1", "", "", "serviceRenderedId");
				if(al11!=null && !al11.equals("")){
					Iterator alIter					=	al11.iterator();
					while(alIter.hasNext()){
						EpisodeServiceRenderedTbl obj				=	(EpisodeServiceRenderedTbl)alIter.next();
						PatientServiceWiseGstTbl pswGstTbl			=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", obj.getServiceRenderedId(), 0);
						if(pswGstTbl!=null && !pswGstTbl.equals("")){
							cgstAmt1=cgstAmt1+pswGstTbl.getCgstPercentage();
							sgstAmt1=sgstAmt1+pswGstTbl.getSgstPercentage();
						}
					}
				}
				if(patBillAmount!=null){
					if(cgstAmt1>0.00){
						credit.setTotalBillAmount(patBillAmount+cgstAmt1+sgstAmt1);
					}else{
						credit.setTotalBillAmount(patBillAmount);
					}
				}
			}
			
			List crList						=	session.createQuery("from CreditNoteTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").list();
			if(crList!=null){
				Iterator cit=crList.iterator();
				while(cit.hasNext()){
					CreditNoteTbl cr=(CreditNoteTbl)cit.next();
					credit.setCreditNoteAmount(cr.getCreditNoteAmount());
					credit.setReceivedBy(cr.getReceivedBy());
					credit.setReasonForCreditNote(cr.getReasonForCreditNote());
					credit.setPhoneNo(cr.getPhoneNo());
				}
			}
			
			ArrayList patientPayAppMain =(ArrayList)util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId().toString());
			ArrayList finalList1 = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId",bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				

			Iterator serIt	=	finalList1.iterator();
			double cgst=0.00;
			double sgst=0.00;
			double gst=0.00;
			double cgst1=0.00;
			double sgst1=0.00;
			double gst1=0.00;
			while (serIt.hasNext()){
				
				EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
				PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

				if(patientPayAppMain!=null && !patientPayAppMain.equals("") && patientPayAppMain.size()>0){
					PatientPaymentApportionmentTbl patientPayApp=(PatientPaymentApportionmentTbl)util.getObject("PatientPaymentApportionmentTbl", "episodeServiceRenderedTbl.serviceRenderedId", type.getServiceRenderedId().toString(), 0, 0);
					if(patientPayApp!=null && !patientPayApp.equals("") && patientPayApp.getPatientContribution()<=0.0 && patientPayApp.getTpa1Contribution()>0.00){
						if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999){
							cgst=cgst+type1.getCgstPercentage();
							sgst=sgst+type1.getSgstPercentage();
							gst=cgst+sgst;
						}
					}else{
						if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999){
							cgst1=cgst1+type1.getCgstPercentage();
							sgst1=sgst1+type1.getSgstPercentage();
							gst1=cgst1+sgst1;
						}
					}
				}else{
					if(type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999){
						cgst1=cgst1+type1.getCgstPercentage();
						sgst1=sgst1+type1.getSgstPercentage();
						gst1=cgst1+sgst1;
					}
				}
			}
			
			List list						=	session.createQuery("from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").list();
			if(list!=null && list.size()>1){
				List payApList				=	session.createQuery("select sum(p.episodeServiceRenderedTbl.confirmedQty*p.patientContribution),sum(p.tpa1Contribution)+sum(p.tpa2Contribution)+sum(p.tpa3Contribution) from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").list();
				if(payApList!=null){
					Iterator it= payApList.iterator();
					while(it.hasNext()){
						Object[] obj		=	(Object[])it.next();
						if(obj[0]!=null){
							credit.setSelfUtilizedAmount(Double.parseDouble(obj[0].toString())+gst1);
						}
						if(obj[1]!=null){
							credit.setPayerUtilizedAmount(Double.parseDouble(obj[1].toString())+gst);
						}
					}
				}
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
		return credit;
	}	
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean checkAvailability(CreditNoteTbl bean){
		
		boolean flag=true;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			List list						=	session.createQuery("from CreditNoteTbl c where c.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and c.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(list.size()>0){
				flag						=	false;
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
		return flag;
	}
	public ArrayList<IpdPackageHdrPatientTbl> getIpdPackageHdrList(String episodeId) {
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<IpdPackageHdrPatientTbl>	list = null;
		try {
			session.beginTransaction();
			list =	(ArrayList<IpdPackageHdrPatientTbl>)session.createQuery("from IpdPackageHdrPatientTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and cancelPackageFlag=0 ").list();
			session.getTransaction().commit();
		} catch(Exception e){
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
}