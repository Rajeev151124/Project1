package com.cgsl.neura.bloodBank;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class PreDonorWLDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(PreDonorWLDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public EntityWithPageCount searchPreDonorWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		log.info("------- searchPreDonorWL ----------");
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
			StringBuffer queryBuf  		= 	new StringBuffer("select p.donorRegTbl.donorId,p.donorRegTbl.firstName,p.donorRegTbl.lastName,p.preDonorId,p.donorRegTbl.dob,p.donorRegTbl.masterGenderTbl.genderDesc,(select b.bloodGroupDesc from MasterBloodGroupTbl b,DonorRegTbl dr where b.bloodGroupId = dr.masterBloodGroupTbl.bloodGroupId and p.donorRegTbl.donorId=dr.donorId),p.generatedBy, p.generatedDate from PreDonorDetailsTbl p where p.preDonorId not in (select pp.preDonorDetailsTbl.preDonorId from DonationDetailsTbl pp) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and p.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(p.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(p.preDonorId) like '%"+searchString+"%')  or (UPPER(p.generatedBy) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%') or (UPPER(to_char(p.donorRegTbl.dob)) like '%"+searchString+"%') or (UPPER(to_char(p.generatedDate)) like '%"+searchString+"%')  )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.donorRegTbl.donorId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by upper(p.donorRegTbl.firstName) "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by p.preDonorId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.donorRegTbl.dob "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by p.donorRegTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by p.generatedBy "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by p.generatedDate  "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.preDonorId) from PreDonorDetailsTbl p where p.preDonorId not in (select pp.preDonorDetailsTbl.preDonorId from DonationDetailsTbl pp) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and p.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(p.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(p.preDonorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(p.generatedBy) like '%"+searchString+"%')  or (UPPER(p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%') or (UPPER(to_char(p.donorRegTbl.dob)) like '%"+searchString+"%') or (UPPER(to_char(p.generatedDate)) like '%"+searchString+"%')   )");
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
	
	
	
	public EntityWithPageCount searchDonationDetailsForScreening(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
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
			StringBuffer queryBuf  		= 	new StringBuffer("select dd.donationId,dd.donorRegTbl.donorId,dd.donorRegTbl.firstName,dd.donorRegTbl.lastName," +
															"dd.preDonorDetailsTbl.preDonorId,dd.masterBloodbagTypeTbl.bagTypeDesc," +
															"dd.masterBloodVolTypeTbl.volTypeDesc,dd.collectStartDate,dd.startTime,dd.collectEndDate," +
															"dd.endTime,dd.generatedBy,dd.generatedDate,dd.status from DonationDetailsTbl dd ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where dd.generatedDate >= '"+sdf.format(fromDate)+"' and dd.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where dd.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(dd.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(dd.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%') or (UPPER(dd.generatedBy) like '%"+searchString+"%') or (UPPER(dd.status) like '%"+searchString+"%')  or (UPPER(to_char(dd.donationId)) like '%"+searchString+"%') or (UPPER(dd.masterBloodbagTypeTbl.bagTypeDesc) like '%"+searchString+"%') or (UPPER(dd.masterBloodVolTypeTbl.volTypeDesc) like '%"+searchString+"%')  )");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by dd.donationId "+sortD+" ");
					break;	
				case 1:
					queryBuf.append(" order by dd.donorRegTbl.donorId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by upper(dd.donorRegTbl.firstName) "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by dd.preDonorDetailsTbl.preDonorId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by dd.masterBloodbagTypeTbl.bagTypeDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by dd.masterBloodVolTypeTbl.volTypeDesc  "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by dd.collectStartDate  "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by dd.startTime  "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by dd.collectEndDate  "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by dd.endTime  "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by dd.generatedBy  "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by dd.generatedDate  "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by dd.status  "+sortDirection+"");
					break;
				case 13:
					queryBuf.append(" order by dd.generatedDate  "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(dd.donorRegTbl.donorId) from DonationDetailsTbl dd ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where dd.generatedDate >= '"+sdf.format(fromDate)+"' and dd.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where dd.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(dd.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(dd.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%') or (UPPER(dd.generatedBy) like '%"+searchString+"%') or (UPPER(dd.status) like '%"+searchString+"%') or (UPPER(to_char(dd.donationId)) like '%"+searchString+"%') or (UPPER(dd.masterBloodbagTypeTbl.bagTypeDesc) like '%"+searchString+"%') or (UPPER(dd.masterBloodVolTypeTbl.volTypeDesc) like '%"+searchString+"%')  )");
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
	
	public EntityWithPageCount searchDonationDetailsForCmpSplitting(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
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
			StringBuffer queryBuf  		= 	new StringBuffer("select dd.donationId,dd.donorRegTbl.donorId,dd.donorRegTbl.firstName,dd.donorRegTbl.lastName," +
															"dd.preDonorDetailsTbl.preDonorId,dd.masterBloodbagTypeTbl.bagTypeDesc," +
															"dd.masterBloodVolTypeTbl.volTypeDesc,dd.collectStartDate,dd.startTime,dd.collectEndDate," +
															"dd.endTime,dd.generatedBy,dd.generatedDate,dd.status from DonationDetailsTbl dd where dd.donationId not in(select bb.donationDetailsTbl.donationId from BbComponentSplittingTbl bb) and dd.donationId not in(select a.donationDetailsTbl.donationId from ScreeningDetailsTbl a where a.donationDetailsTbl.donationId = dd.donationId and a.sampleAckStatus ='discard') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and dd.generatedDate >= '"+sdf.format(fromDate)+"' and dd.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and dd.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(dd.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(dd.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%') or (UPPER(dd.generatedBy) like '%"+searchString+"%') or (UPPER(dd.status) like '%"+searchString+"%') or (UPPER(to_char(dd.donationId)) like '%"+searchString+"%') or (UPPER(dd.masterBloodbagTypeTbl.bagTypeDesc) like '%"+searchString+"%') or (UPPER(dd.masterBloodVolTypeTbl.volTypeDesc) like '%"+searchString+"%')   )");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by dd.donationId "+sortD+" ");
					break;
				case 1:
					queryBuf.append(" order by dd.donorRegTbl.donorId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by upper(dd.donorRegTbl.firstName) "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by dd.preDonorDetailsTbl.preDonorId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by dd.masterBloodbagTypeTbl.bagTypeDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by dd.masterBloodVolTypeTbl.volTypeDesc  "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by dd.collectStartDate  "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by dd.startTime  "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by dd.collectEndDate  "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by dd.endTime  "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by dd.generatedBy  "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by dd.generatedDate  "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by dd.status  "+sortDirection+"");
					break;
				case 13:
					queryBuf.append(" order by dd.generatedDate  "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(dd.donationId) from DonationDetailsTbl dd  where dd.donationId not in(select bb.donationDetailsTbl.donationId from BbComponentSplittingTbl bb) and dd.donationId not in(select a.donationDetailsTbl.donationId from ScreeningDetailsTbl a where a.donationDetailsTbl.donationId = dd.donationId and a.sampleAckStatus ='discard')   ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and dd.generatedDate >= '"+sdf.format(fromDate)+"' and dd.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and dd.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(dd.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(dd.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(dd.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%') or (UPPER(dd.generatedBy) like '%"+searchString+"%') or (UPPER(dd.status) like '%"+searchString+"%') or (UPPER(to_char(dd.donationId)) like '%"+searchString+"%') or (UPPER(dd.masterBloodbagTypeTbl.bagTypeDesc) like '%"+searchString+"%') or (UPPER(dd.masterBloodVolTypeTbl.volTypeDesc) like '%"+searchString+"%')   )");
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
}


