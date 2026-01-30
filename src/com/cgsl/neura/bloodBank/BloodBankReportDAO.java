package com.cgsl.neura.bloodBank;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.BbComponentSplittingTbl;
import com.cgsl.neura.bean.BloodBankIssueTbl;
import com.cgsl.neura.bean.PreDonorDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class BloodBankReportDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(BloodBankReportDAO.class);
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	public ArrayList patientWiseDonorReport(Date fromDate,Date toDate) {
		ArrayList<PreDonorDetailsTbl> list	=	null;
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.donorRegTbl.firstName,p.donorRegTbl.lastName,p.preDonorId from PreDonorDetailsTbl p where p.patientDetailsTbl.patientId !='null' and  p.preDonorId in (select d.preDonorDetailsTbl.preDonorId from DonationDetailsTbl d)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
			}
			queryBuf.append(" order by p.generatedDate desc ");
			String hqlQuery 		= 	queryBuf.toString();
			list					=(ArrayList<PreDonorDetailsTbl>)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}

	
		public ArrayList bloodIssuereport(Date fromDate,Date toDate) {
		ArrayList<BloodBankIssueTbl> list	=	null;
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select b.patientDetailsTbl.patientId,b.episodeDetailsTbl.episodeId,b.bbComponentSplittingTbl.msMatServiceHeaderSpTbl.materialDesc,b.issuedQty,b.bbComponentSplittingTbl.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc,b.generatedDate  from BloodBankIssueTbl b");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where ("+util.getDateFunction()+"(b.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
			}
			queryBuf.append(" order by b.generatedDate desc ");
			String hqlQuery 		= 	queryBuf.toString();
			list					=(ArrayList<BloodBankIssueTbl>)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList typeOfdonationreport(String typeOfdonationreport,Date fromDate,Date toDate) {
		ArrayList<PreDonorDetailsTbl> list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select p.preDonorId,p.donorType,p.typeOfBloodCollect,p.generatedDate from PreDonorDetailsTbl p where p.typeOfBloodCollect='"+typeOfdonationreport+"' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
			}
			queryBuf.append(" order by p.typeOfBloodCollect desc ");
			String hqlQuery 		= 	queryBuf.toString();
			list					=(ArrayList<PreDonorDetailsTbl>)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList stockLevelDiscardReport(Date fromDate,Date toDate) {
		ArrayList<BbComponentSplittingTbl> list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select bb.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.firstName,bb.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.lastName,bb.donationDetailsTbl.preDonorDetailsTbl.preDonorId,bb.dateOfCollection,bb.discardedBy,bb.genDateForStkDiscard,bb.status,bb.discardReason from BbComponentSplittingTbl bb,ScreeningDetailsTbl sd where sd.donationDetailsTbl.donationId=bb.donationDetailsTbl.donationId and bb.status='discard' and sd.sampleAckStatus!='discard' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"date(bb.genDateForStkDiscard) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
			}
			queryBuf.append(" order by bb.genDateForStkDiscard desc ");
			String hqlQuery 		= 	queryBuf.toString();
			list					=(ArrayList<BbComponentSplittingTbl>)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}

}
