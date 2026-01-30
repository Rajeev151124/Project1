package com.cgsl.neura.reports;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;


@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type","deprecation"})
public class PharmacyReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(PharmacyReportsDAO.class);
	Utility util						=	Utility.getInstance();
	
	//Dispensed Report
	public ArrayList searchOPDDispensedReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select psh.patientPrescribeDrugsTbl.patientDetailsTbl.patientId," +
					"psh.patientPrescribeDrugsTbl.patientDetailsTbl.firstName,psh.patientPrescribeDrugsTbl.patientDetailsTbl.lastName,psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.firstName,psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.lastName, " +
					"psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" "+util.getDateFunction()+"(psh.pharStockIssueHeaderTbl.generatedDate),SUM(psh.amount-NVL(discAmt,0)),psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc " +
					" from PharmacyStockIssueItemTbl psh " +
					" where psh.pharStockIssueHeaderTbl.customerType='opd' " );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and psh.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and psh.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by psh.patientPrescribeDrugsTbl.patientDetailsTbl.patientId,psh.patientPrescribeDrugsTbl.patientDetailsTbl.firstName,psh.patientPrescribeDrugsTbl.patientDetailsTbl.lastName,psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.firstName,psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.lastName,psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc, " +
					" "+util.getDateFunction()+"(psh.pharStockIssueHeaderTbl.generatedDate),psh.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc order by "+util.getDateFunction()+"(psh.pharStockIssueHeaderTbl.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchIPDDispensedReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			session.beginTransaction();
			
			StringBuffer queryBuf  		= 	new StringBuffer("select pi.episodeServiceRenderedTbl.patientDetailsTbl.patientId,pi.episodeServiceRenderedTbl.patientDetailsTbl.firstName,pi.episodeServiceRenderedTbl.patientDetailsTbl.lastName," +
					" pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.firstName,pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.lastName,pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" "+util.getDateFunction()+"(pi.pharStockIssueHeaderTbl.generatedDate), SUM(pi.amount)," +
					" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode," +
					" bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode,pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc " +
					" from PharmacyStockIssueItemTbl pi,BookBedTbl bb " +
					" where bb.patientDetailsTbl.patientId=pi.episodeServiceRenderedTbl.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=pi.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId  " +
					" and pi.pharStockIssueHeaderTbl.customerType='ipd' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and pi.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and pi.pharStockIssueHeaderTbl.generatedDate <= '"+sdf.format(toDate)+"'");
			}
			queryBuf.append(" group by pi.episodeServiceRenderedTbl.patientDetailsTbl.patientId,pi.episodeServiceRenderedTbl.patientDetailsTbl.firstName,pi.episodeServiceRenderedTbl.patientDetailsTbl.lastName," +
					" pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.firstName,pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.lastName,pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" "+util.getDateFunction()+"(pi.pharStockIssueHeaderTbl.generatedDate),bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode," +
					" bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode, pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc order by "+util.getDateFunction()+"(pi.pharStockIssueHeaderTbl.generatedDate) desc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Dispensed Detailed Report
	/*public ArrayList searchOPDDeatiledDispensedReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf		=	new StringBuffer("select psi.pharStockIssueHeaderTbl.patientDetailsTbl.patientId,psi.pharStockIssueHeaderTbl.patientDetailsTbl.firstName,psi.pharStockIssueHeaderTbl.patientDetailsTbl.lastName, " +
											" psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.firstName,psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.lastName," +
											" psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc,psi.msMatServiceHeaderSpTbl.materialDesc,psi.msMatServiceHeaderSpTbl.basicMaterialDesc,psi.batchNo," +
											" NVL(psi.amount,0)-NVL(psi.discAmt,0),psi.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId," +
											" "+util.getDateFunction()+"(psi.pharStockIssueHeaderTbl.generatedDate),psi.pharStockIssueHeaderTbl.generatedBy,psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
											" from PharmacyStockIssueItemTbl psi " +
											" where psi.pharStockIssueHeaderTbl.customerType='opd' " );
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and psi.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and psi.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by psi.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId desc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}*/
	
	//Modified by srikar for consumables & Pharmacy items using function 
   public ArrayList searchOPDDeatiledDispensedReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from  table(opd_dispensed_detailed_report('"+S1+"','"+S2+"'))");
				
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
		}
	
	//public ArrayList searchIPDDeatiledDispensedReport(Date fromDate,Date toDate,String StoreId){
	public ArrayList searchIPDDeatiledDispensedReport(Date fromDate,Date toDate){
				
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			
			StringBuffer queryBuf  		= 	new StringBuffer(" select es.patientDetailsTbl.patientId, " +
					 " es.patientDetailsTbl.firstName,es.patientDetailsTbl.lastName ," +
					 " es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName, " +
					 " es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc,ps.msMatServiceHeaderSpTbl.materialDesc, " +
					 " SUM(ps.amount)-SUM(ps.discAmt),ps.msMatServiceHeaderSpTbl.basicMaterialDesc,ps.batchNo, " +
					 " bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode, " +
					 " bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode, ps.pharStockIssueHeaderTbl.generatedBy, "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate),sum(ps.confirmQuantity),es.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc " +
					 " from EpisodeServiceRenderedTbl es, PharmacyStockIssueItemTbl ps, BookBedTbl bb where" +
					 " bb.patientDetailsTbl.patientId=es.patientDetailsTbl.patientId " +
					 " and bb.episodeDetailsTbl.episodeId=es.episodeDetailsTbl.episodeId " +
					 " and es.serviceRenderedId=ps.episodeServiceRenderedTbl.serviceRenderedId " +
					 " and ps.pharStockIssueHeaderTbl.customerType='ipd' and es.deleteFlag=1 ");
					// " and ps.pharStockIssueHeaderTbl.customerType='ipd' and ps.pharStockIssueHeaderTbl.masterStoreTbl.storeId="+StoreId+" and es.deleteFlag=1 ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ps.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and ps.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by es.patientDetailsTbl.patientId, es.patientDetailsTbl.firstName, es.patientDetailsTbl.lastName," +
							" es.empDetailsTblOnBehalfOrderBy.firstName, es.empDetailsTblOnBehalfOrderBy.lastName, " +
					        " es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc, ps.msMatServiceHeaderSpTbl.materialDesc, ps.msMatServiceHeaderSpTbl.basicMaterialDesc, ps.batchNo," +
							" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode, bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode, ps.pharStockIssueHeaderTbl.generatedBy, "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate), es.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
							" order by "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate) desc ");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Prescription VS Dispensed Report
	/*public ArrayList searchOPDPrescriptnVsDispensdReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf		=	new StringBuffer("select psi.pharStockIssueHeaderTbl.patientDetailsTbl.patientId,psi.pharStockIssueHeaderTbl.patientDetailsTbl.firstName,psi.pharStockIssueHeaderTbl.patientDetailsTbl.lastName, " +
					" psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.firstName,psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.lastName,psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" psi.patientPrescribeDrugsTbl.msMatServiceHeaderSpTbl.materialDesc,psi.patientPrescribeDrugsTbl.quantity,psi.patientPrescribeDrugsTbl.generatedTime," +
					" psi.msMatServiceHeaderSpTbl.materialDesc,psi.confirmQuantity,psi.batchNo,psi.expDate,psi.pharStockIssueHeaderTbl.generatedTime," +
					" NVL(psi.amount,0)-NVL(psi.discAmt,0),psi.patientPrescribeDrugsTbl.quantity-NVL(psi.patientPrescribeDrugsTbl.changeQuantity,0),psi.patientPrescribeDrugsTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc " +
					" from PharmacyStockIssueItemTbl psi " +
					" where psi.pharStockIssueHeaderTbl.customerType='opd' " );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and psi.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and psi.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by psi.pharStockIssueHeaderTbl.generatedTime desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}*/
	
	//Modified by srikar for consumables & Pharmacy items using function 
    public ArrayList searchOPDPrescriptnVsDispensdReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from  table(opd_prescription_vs_dispensed_Report('"+S1+"','"+S2+"'))");
				
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
		}
	
	public ArrayList searchIPDPrescriptnVsDispensdReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			
			StringBuffer queryBuf  		= 	new StringBuffer("select pi.episodeServiceRenderedTbl.patientDetailsTbl.patientId," +
					" pi.episodeServiceRenderedTbl.patientDetailsTbl.firstName," +
					"pi.episodeServiceRenderedTbl.patientDetailsTbl.lastName," +
					" pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.firstName," +
					"pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.lastName," +
					"pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode," +
					"bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode," +
					" pi.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc," +
					"pi.episodeServiceRenderedTbl.quantity," +
					"pi.episodeServiceRenderedTbl.generatedTime," +
					"pi.msMatServiceHeaderSpTbl.materialDesc," +
					"pi.confirmQuantity," +
					" pi.pharStockIssueHeaderTbl.generatedTime," +
					"(pi.episodeServiceRenderedTbl.quantity-pi.episodeServiceRenderedTbl.confirmedQty)," +
					"pi.batchNo," +
					"(pi.expDate)," +
					"(pi.amount-pi.discAmt)," +
					"pi.episodeServiceRenderedTbl.msMatServiceHeaderSpTblByChangeMaterialServiceSpId.materialServiceSpId," +
					"pi.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc " +
					" from BookBedTbl bb,PharmacyStockIssueItemTbl pi " +
					" where bb.patientDetailsTbl.patientId=pi.episodeServiceRenderedTbl.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=pi.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId  " +
					" and pi.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.mtposMara='NORM' and pi.pharStockIssueHeaderTbl.customerType='ipd' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(pi.episodeServiceRenderedTbl.generatedTime) >= '"+sdf.format(fromDate)+"' and date(pi.episodeServiceRenderedTbl.generatedTime) < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append("order by "+util.getDateFunction()+"(pi.episodeServiceRenderedTbl.generatedTime) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Drugs Pending Report
	/*public ArrayList searchOPDDrugsPendingReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select ppd.patientDetailsTbl.patientId,ppd.patientDetailsTbl.firstName,ppd.patientDetailsTbl.lastName," +
					" ppd.empDetailsTblOnBehalfOrderBy.firstName,ppd.empDetailsTblOnBehalfOrderBy.lastName,ppd.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" ppd.msMatServiceHeaderSpTbl.materialDesc,sum(ppd.quantity)-sum(ppd.changeQuantity),"+util.getDateFunction()+"(ppd.generatedDate),ppd.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
					" from PatientPrescribeDrugsTbl ppd " +
					" where ppd.quantity>NVL(ppd.changeQuantity,0) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ppd.generatedDate >= '"+sdf.format(fromDate)+"' and ppd.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by ppd.patientDetailsTbl.patientId,ppd.patientDetailsTbl.firstName,ppd.patientDetailsTbl.lastName," +
					" ppd.empDetailsTblOnBehalfOrderBy.firstName,ppd.empDetailsTblOnBehalfOrderBy.lastName,ppd.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" ppd.msMatServiceHeaderSpTbl.materialDesc,"+util.getDateFunction()+"(ppd.generatedDate),ppd.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
					" order by "+util.getDateFunction()+"(ppd.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}*/
	
	//Modified by srikar for consumables & Pharmacy items using function 
	 public ArrayList searchOPDDrugsPendingReport(Date fromDate,Date toDate){
			
			ArrayList list					=	new ArrayList();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from  table(opd_drugs_pending_report('"+S1+"','"+S2+"'))");
					
				Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(toDate);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}               
		   }
			 return list;
		   }
	 
	public ArrayList searchIPDDrugsPendingReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
		
			StringBuffer queryBuf  		= 	new StringBuffer("select eps.patientDetailsTbl.patientId,eps.patientDetailsTbl.firstName,eps.patientDetailsTbl.lastName," +
					" eps.empDetailsTblOnBehalfOrderBy.firstName,eps.empDetailsTblOnBehalfOrderBy.lastName,eps.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode,bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode," +
					" eps.msMatServiceHeaderSpTbl.materialDesc,SUM(eps.quantity)-SUM(eps.confirmedQty),"+util.getDateFunction()+"(eps.generatedDate),eps.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
					" from EpisodeServiceRenderedTbl eps,BookBedTbl bb " +
					" where bb.patientDetailsTbl.patientId=eps.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=eps.episodeDetailsTbl.episodeId  " +
					" and eps.msMatServiceHeaderSpTbl.mtposMara='NORM' and eps.quantity>NVL(eps.confirmedQty,0) ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and eps.generatedDate >= '"+sdf.format(fromDate)+"' and eps.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by eps.patientDetailsTbl.patientId,eps.patientDetailsTbl.firstName,eps.patientDetailsTbl.lastName," +
					" eps.empDetailsTblOnBehalfOrderBy.firstName,eps.empDetailsTblOnBehalfOrderBy.lastName,eps.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc," +
					" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode,bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode," +
					" eps.msMatServiceHeaderSpTbl.materialDesc,"+util.getDateFunction()+"(eps.generatedDate),eps.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
					" order by "+util.getDateFunction()+"(eps.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		return list;
	}
	
	//Discount Sales Report
	public ArrayList searchOPDDiscountSalesReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select ph.patientDetailsTbl.patientId,ph.patientDetailsTbl.firstName,ph.patientDetailsTbl.lastName," +
					" ph.episodeDetailsTbl.empDetailsTbl.firstName,ph.episodeDetailsTbl.empDetailsTbl.lastName,ph.episodeDetailsTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc," +
					" ph.paymentDetailsTbl.receiptId,ph.totalAmount,ph.discountAmount,ph.discAuthorisedBy,"+util.getDateFunction()+"(ph.generatedDate),ph.generatedBy, " +
					" ph.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc " +
					" from PharStockIssueHeaderTbl ph " +
					" where ph.customerType='opd' and nvl(ph.discountAmount,0)>0 ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ph.generatedDate >= '"+sdf.format(fromDate)+"' and ph.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by "+util.getDateFunction()+"(ph.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Retail Discount Sales Report
	public ArrayList searchRetailDiscountSalesReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select ph.patientDetailsTbl.patientId,ph.patientDetailsTbl.firstName,ph.patientDetailsTbl.lastName," +
					" ph.paymentDetailsTbl.receiptId,ph.netAmt,ph.discountAmount,ph.discAuthorisedBy,"+util.getDateFunction()+"(ph.generatedDate),ph.generatedBy " +
					" from PharStockIssueHeaderTbl ph " +
					" where ph.customerType='retail' and nvl(ph.discountAmount,0)>0 ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ph.generatedDate >= '"+sdf.format(fromDate)+"' and ph.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by "+util.getDateFunction()+"(ph.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	// Retail Sales Report
	public ArrayList searchRetailSalesReport(Date fromDate,Date toDate){
		
		ArrayList list0					=	new ArrayList();
		ArrayList list					=	new ArrayList();
		ArrayList list1					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
		     session.beginTransaction();
			String query = new String("SELECT psiht.patient_id, pdt.first_name ,pdt.last_name ,psiht.prescribed_by ,  psiht.receipt_id ,   MMPDT.AMOUNT AS NET_AMOUNT , psiht.generated_time , pdt.mobile , psiht.generated_by , ( SELECT mpmt.payment_mode_desc FROM master_payment_mode_tbl mpmt WHERE mmpdt.payment_mode_id = mpmt.payment_mode_id) AS payment_mode FROM phar_stock_issue_header_tbl psiht,patient_details_tbl pdt,multi_mode_payment_details_tbl mmpdt WHERE psiht.patient_id = pdt.patient_id AND psiht.customer_type = 'retail'  AND ( psiht.receipt_id IS NOT NULL) AND  psiht.generated_date >= '"+sdf.format(fromDate)+"' AND  psiht.generated_date < '"+sdf.format(tDate)+"' AND psiht.authorize_header_id IS NULL AND  mmpdt.receipt_id = psiht.receipt_id ORDER BY psiht.generated_time DESC");
			Query qry = session.createSQLQuery(query);
			list = (ArrayList) qry.list();
			
			StringBuffer qry01  		= 	new StringBuffer("from PaymentDetailsTbl pstls where pstls.authorizeHeaderTbl.authorizeHeaderId like 'AUPH%' and pstls.totalAmount>0 and  pstls.generatedDate >= '"+sdf.format(fromDate)+"' and  pstls.generatedDate < '"+sdf.format(tDate)+"' " );
			Query qry0 = session.createQuery(qry01.toString());
			list0 = (ArrayList) qry0.list();
			
			PaymentDetailsTbl pdtls =null;
			
			if(list0!=null && !list0.equals("")){
				Iterator itr =list0.iterator();
				while(itr.hasNext()){
					pdtls =(PaymentDetailsTbl)itr.next();
					if(pdtls!=null){
						PharStockIssueHeaderTbl psihtbl=	(PharStockIssueHeaderTbl)util.getObjectWithOneResult("PharStockIssueHeaderTbl", "authorizeHeaderTbl.authorizeHeaderId", pdtls.getAuthorizeHeaderTbl().getAuthorizeHeaderId(), 0, 0);
								Object[] listAuth = new  Object[10];
								listAuth[0]=pdtls.getPatientDetailsTbl().getPatientId();
								listAuth[1]=pdtls.getPatientDetailsTbl().getFirstName();
								listAuth[2]=(pdtls.getPatientDetailsTbl().getLastName());
								listAuth[3]=(psihtbl.getPrescribedBy());
								listAuth[4]=(pdtls.getReceiptId());
								if(pdtls.getReceiptId().startsWith("PHCS")){
									listAuth[5]=(psihtbl.getReceivingAmount());
								}else{
									listAuth[5]=(pdtls.getTotalAmount());
								}
								listAuth[6]=(pdtls.getGeneratedTime());
								listAuth[7]=(pdtls.getPatientDetailsTbl().getMobile());
								listAuth[8]=(pdtls.getGeneratedBy());
								MultiModePaymentDetailsTbl mmdtbl =(MultiModePaymentDetailsTbl)util.getObjectWithOneResult("MultiModePaymentDetailsTbl", "paymentDetailsTbl.receiptId", pdtls.getReceiptId(), 0, 0);
								if(mmdtbl!=null && !mmdtbl.equals("")){
									listAuth[9]=(mmdtbl.getMasterPaymentModeTbl().getPaymentModeDesc());
								}
								if(pdtls.getReceiptId().startsWith("PHCS") && psihtbl.getReceivingAmount()>0){
									list.add(listAuth);
								}else{
									if(!pdtls.getReceiptId().startsWith("PHCS") && pdtls.getTotalAmount()>0){
										list.add(listAuth);
									}
								}
							}
						}
					}
			
			StringBuffer queryBuf1  	= 	new StringBuffer("select ret.patientDetailsTbl.patientId,ret.patientDetailsTbl.firstName,ret.patientDetailsTbl.lastName," +
												" ret.pharStockIssueHeaderTbl.prescribedBy, " +
												" ret.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId,-ret.returnedAmount,ret.generatedTime,ret.patientDetailsTbl.mobile,ret.generatedBy, " +
												"(select m.paymentModeDesc from MasterPaymentModeTbl m where m.paymentModeId=ret.masterPaymentModeTbl.paymentModeId) " +
												" from ReturnedServiceDrugsHeaderTbl ret " +
												" where ret.pharStockIssueHeaderTbl.customerType='retail' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and ret.generatedDate >= '"+sdf.format(fromDate)+"' and ret.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf1.append(" order by ret.generatedTime desc");
			
			Query qry1 = session.createQuery(queryBuf1.toString());
			list1 = (ArrayList) qry1.list();
			list.addAll(list1);
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Retail Prescription Report
	public ArrayList searchRetailPrescriptionReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		ArrayList list1					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
          	session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select pi.pharStockIssueHeaderTbl.patientDetailsTbl.patientId, " +
					 " pi.pharStockIssueHeaderTbl.patientDetailsTbl.firstName, " +
					 " pi.pharStockIssueHeaderTbl.patientDetailsTbl.lastName, " +
					 " pi.pharStockIssueHeaderTbl.patientDetailsTbl.mobile, pi.pharStockIssueHeaderTbl.prescribedBy, " +
					 " pi.msMatServiceHeaderSpTbl.materialDesc, " +
					 " pi.msMatServiceHeaderSpTbl.basicMaterialDesc, pi.batchNo, pi.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId, " +
					 " pi.amount-pi.discAmt as totalAmount, " +
					 " "+util.getDateFunction()+"(pi.pharStockIssueHeaderTbl.generatedDate),pi.reqQuantity " +
					 "  from PharmacyStockIssueItemTbl pi where pi.pharStockIssueHeaderTbl.customerType='retail'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and pi.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and pi.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by pi.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
StringBuffer queryBuf1  		= 	new StringBuffer(" select ri.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId, " +
					 " ri.returnedServiceDrugsHeaderTbl.patientDetailsTbl.firstName, " +
					 " ri.returnedServiceDrugsHeaderTbl.patientDetailsTbl.lastName, " +
					 " ri.returnedServiceDrugsHeaderTbl.patientDetailsTbl.mobile, ri.returnedServiceDrugsHeaderTbl.pharStockIssueHeaderTbl.prescribedBy, " +
					 " ri.msMatServiceHeaderSpTbl.materialDesc, " +
					 " ri.msMatServiceHeaderSpTbl.basicMaterialDesc, ri.batchNo, ri.returnedServiceDrugsHeaderTbl.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId, " +
					 " 0-(ri.returnAmount-ri.discountAmount) , " +
					 " "+util.getDateFunction()+"(ri.returnedServiceDrugsHeaderTbl.generatedDate),ri.returnedQuantity " +
					 "  from RetServiceDrugsItemTbl ri where ri.returnedServiceDrugsHeaderTbl.pharStockIssueHeaderTbl.customerType='retail'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and ri.returnedServiceDrugsHeaderTbl.generatedDate > '"+sdf.format(fromDate)+"' and ri.returnedServiceDrugsHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf1.append(" order by ri.returnedServiceDrugsHeaderTbl.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId desc");
			
			Query qry1 = session.createQuery(queryBuf1.toString());
			list1 = (ArrayList) qry1.list();
			list.addAll(list1);
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Opd Retail Return Bill Report 
	public ArrayList searchOpdRetailReturnsBillReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select rs.patientDetailsTbl.patientId,rs.patientDetailsTbl.firstName,rs.patientDetailsTbl.lastName, " +
															 " rs.invoiceNo, rs.returnedAmount, "+util.getDateFunction()+"(rs.generatedDate), " +
															 " rs.generatedBy  " +
															 " from ReturnedServiceDrugsHeaderTbl rs where ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" rs.generatedDate >= '"+sdf.format(fromDate)+"' and  rs.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by "+util.getDateFunction()+"(rs.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	// Opd Retail Returns Drug Report
	public ArrayList searchOpdRetailReturnsDrugReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select rs.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId, " +
															 " rs.returnedServiceDrugsHeaderTbl.patientDetailsTbl.firstName,rs.returnedServiceDrugsHeaderTbl.patientDetailsTbl.lastName, " +
															 " rs.returnedServiceDrugsHeaderTbl.invoiceNo, " +
															 " nvl(rs.unitPrice,0)*nvl(rs.returnedQuantity,0), rs.masterReasonReturnTbl.reasonDesc, " +
															 " "+util.getDateFunction()+"(rs.returnedServiceDrugsHeaderTbl.generatedDate), rs.returnedServiceDrugsHeaderTbl.generatedBy " +
															 " from ReturnedServiceDrugsItemTbl rs where ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" rs.returnedServiceDrugsHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and rs.returnedServiceDrugsHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by "+util.getDateFunction()+"(rs.returnedServiceDrugsHeaderTbl.generatedDate) desc");
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	// Ipd Retail Returns Drug Report
	public ArrayList searchIpdReturnsDrugReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select ps.pharStockIssueHeaderTbl.patientDetailsTbl.patientId," +
															 " ps.pharStockIssueHeaderTbl.patientDetailsTbl.firstName,ps.pharStockIssueHeaderTbl.patientDetailsTbl.lastName," +
															 " ps.msMatServiceHeaderSpTbl.materialDesc, bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc, " +
															 " bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,ps.episodeServiceRenderedTbl.pharmacyConfirmQuantity, " +
															 " (nvl(ps.amount,0)/nvl(ps.confirmQuantity,0))*nvl((ps.confirmQuantity-ps.remainingQuantity),0), " +
															 " ps.returnDrugTime " +
															 " from PharmacyStockIssueItemTbl ps, BookBedTbl bb " +
															 " where bb.patientDetailsTbl.patientId=ps.pharStockIssueHeaderTbl.patientDetailsTbl.patientId " +
															 " and bb.episodeDetailsTbl.episodeId=ps.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId" +
															 " and nvl(ps.returnQuantity,0)>0 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ps.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and ps.pharStockIssueHeaderTbl.generatedDate <= '"+sdf.format(toDate)+"'");
			}
			queryBuf.append(" order by "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate) desc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	// GeneralOrderSalesReport Report
		public ArrayList searchGeneralOrderSalesReport(Date fromDate,Date toDate,String StoreId){
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer(" select ps.patientDetailsTbl.patientId," +
																 " ps.patientDetailsTbl.firstName,ps.patientDetailsTbl.lastName," +
																 " ps.episodeDetailsTbl.episodeId," +
																 " ps.msMatServiceHeaderSpTblByMaterialServiceSpId.materialServiceSpId," +
																 " ps.msMatServiceHeaderSpTblByMaterialServiceSpId.materialDesc, (ps.requiredQty-nvl(ps.returnQty,0)), " +
																 " ps.mrp," +
																 " ((ps.mrp)*(ps.requiredQty-nvl(ps.returnQty,0)))," +
																 " ps.batchNo," +
																 " ps.expDate," +
																 " ps.generatedTime," +
																 " ps.generatedBy " +
																 " from GeneralOrderConsumptionTbl ps, PatientDetailsTbl p, EpisodeDetailsTbl e, MasterStoreTbl m" +
																 " where p.patientId=ps.patientDetailsTbl.patientId " +
																 " and e.episodeId=ps.episodeDetailsTbl.episodeId and m.storeId=ps.masterStoreTbl.storeId and ps.movtype='Sale' and ps.masterStoreTbl.storeId="+StoreId+"");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and ps.generatedDate >= '"+sdf.format(fromDate)+"' and ps.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" order by "+util.getDateFunction()+"(ps.generatedDate) desc");
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		// NonMovableStockReport Report
				public ArrayList searchNonMovableStockReport(Integer nDays,String storeId){			
					
					
					ArrayList list					=	new ArrayList();
					Session session 	= 	HibernateUtil.getSessionFactory().openSession();
					try{
						session.beginTransaction();
						if(nDays!=null){
							Query query = session.createSQLQuery("select * from table(non_movable_stock_report('"+nDays+"',"+storeId+"))"); 
						list = (ArrayList) query.list();
						session.getTransaction().commit();
						}
					}
					catch(Exception e){
						util.printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
			         if(session.isOpen()){session.close();}
					}
					return list;
				}
	public ArrayList searchgrnReport(Date fromDate,Date toDate,String storeId){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				String storeDesc	=	(String)util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl", "storeId", storeId, "", "");
				
				Query query = session.createSQLQuery("select * from table(grn_Report('"+storeDesc+"','"+S1+"','"+S2+"'))");
														
			list = (ArrayList) query.list();
			
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	//Divya
	public ArrayList searchgrnReportWithGst(Date fromDate,Date toDate,String storeId){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				String storeDesc	=	(String)util.getSingleColumnFromTblWithTwoConditions("storeDesc", "MasterStoreTbl", "storeId", storeId, "", "");
				
				Query query = session.createSQLQuery("select * from table(grn_gst_report('"+storeDesc+"','"+S1+"','"+S2+"'))");
														
			list = (ArrayList) query.list();
			
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	//added by varshini
	public ArrayList searchMaterialExpiryReport(Date fromDate,Date toDate){
		
		
		ArrayList finalList	=	 new ArrayList ();
		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
			Query query = session.createSQLQuery("select * from table(Material_expiry_report('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query.list();
			
			session.getTransaction().commit();
		}else{
		    Query query = session.createSQLQuery("select * from table(Material_expiry_report('',''))");
		    finalList	=	(ArrayList)query.list();
		    session.getTransaction().commit();
	    }
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	
	public ArrayList searchStockLedgerReport(Date fromDate,Date toDate,String storeId,String materialServiceId){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null && storeId!=null && !storeId.equals("") && materialServiceId!=null && !materialServiceId.equals("") ){
				session.beginTransaction();
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Connection con = session.connection();
				CallableStatement cal  = con.prepareCall("CALL product_ledger('"+materialServiceId+"','"+storeId+"','"+S1+"','"+S2+"')");
				cal.execute();
				session.getTransaction().commit();
				try {
					session.beginTransaction();
					Query query = session.createSQLQuery("select * from  product_ledger_function_tbl");
					list = (ArrayList) query.list();
					session.getTransaction().commit();
				} catch (Exception e) {
					util.printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList searchGRNDisapprovalItemsReport1(Date fromDate,Date toDate,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize,String storeIdForGrnDis){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
				
			}
			//session.beginTransaction();generatedDate
			boolean firstClause 		= 	true;
			StringBuffer queryBuf		=	new StringBuffer("select g.goodsReceiveHeaderTbl.materialDocumentId,g.goodsReceiveHeaderTbl.documentDate,g.goodsReceiveHeaderTbl.challanNo," +
					"g.masterVendorTbl.vendorDesc,g.masterMaterialGroupSpTbl.materialGroupSpDesc,g.msMatServiceHeaderSpTbl.materialServiceSpId,g.materialServiceDesc," +
					"g.batchNo,g.expiryDate,g.qtyReceived,(nvl(g.acctualQty,0)*nvl(g.purcRate,0))/(nvl(g.acctualQty,0)*nvl(g.pack,0)),g.poAmount,g.discountAmt,nvl(g.poAmount,0)-nvl(g.discountAmt,0),g.mrp,g.goodsReceiveHeaderTbl.generatedBy,g.masterStoreTbl.storeDesc,g.masterLocationTbl.locationId from GoodsReceiveItemTbl g where g.isDisApproved='1' " );
			 if(isAdmin!=0){//super admin
				  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
				   	  queryBuf.append(" and g.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
		    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
					  queryBuf.append(" and g.masterLocationTbl.locationId = '"+locId+"' ");
		    	  }
				}else{
		    		queryBuf.append(" and g.masterLocationTbl.locationId = '"+userLocId+"' ");
		    	}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				//queryBuf.append(" and ("+util.getDateFunction()+"(psi.pharStockIssueHeaderTbl.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				queryBuf.append(" and g.disApprovedDateTime >= '"+sdf.format(fromDate)+"' and g.disApprovedDateTime < '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			if(storeIdForGrnDis !=null && !storeIdForGrnDis.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" and g.masterStoreTbl.storeId = '"+storeIdForGrnDis+"' ");
				firstClause 		= 	false;
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			//session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchFastMovableItemReport(Date fromDate,Date toDate,Integer quantity,Integer storeId){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(fast_movable_item_report('"+S1+"','"+S2+"',"+quantity+","+storeId+"))" +
                        "where unnamed_col_3 <= " + quantity); 
									
			list = (ArrayList) query.list();
			
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//searchGrnReturnReport 
		public ArrayList searchGrnReturnReport(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				StringBuffer queryBuf		=	new StringBuffer("select g.grGiTpReturnId,g.poId,g.grnId,g.masterStoreTbl.storeDesc," +
						"g.masterVendorTbl.vendorDesc,g.msMatServiceHeaderSpTbl.materialServiceSpId,g.msMatServiceHeaderSpTbl.materialDesc," +
						"g.amount,g.reasonForReturn,g.generatedBy,g.generatedTime from GrGiTpReturnTbl g where " );
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append("  g.generatedDate >= '"+sdf.format(fromDate)+"' and g.generatedDate <= '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" order by g.grGiTpReturnId desc");
				
				Query qry = session.createQuery(queryBuf.toString());
				
				list = (ArrayList) qry.list();
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		
		
		public ArrayList searchGrnSummaryReport(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				StringBuffer queryBuf		=	new StringBuffer("select g.materialDocumentId," +
						"g.documentId," +
						"g.masterVendorTbl.vendorDesc," +
						//"g.masterVendorTbl.masterStoreTbl.storeDesc," +
						//"(select p.purchaseOrderTbl.masterVendorTbl.vendorDesc from  GoodsReceiveHeaderTbl p where p.purchaseOrderTbl.poId=g.documentId group by p.purchaseOrderTbl.masterVendorTbl.vendorDesc)," +
						"(select MAX(p.masterStoreTbl.storeDesc) from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId)," +
						"g.challanNo,g.netAmt,g.generatedBy,g.generatedTime from GoodsReceiveHeaderTbl g where " );
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append("  g.generatedDate >= '"+sdf.format(fromDate)+"' and g.generatedDate <= '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" order by g.materialDocumentId desc");
				
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		
		public ArrayList searchProductInwardOutwardReport(Date fromDate,Date toDate,String storeId){			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					
				}
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(pharmacy_sales_test('"+S1+"','"+S2+"',"+storeId+"))"); 
										
				list = (ArrayList) query.list();
				
				session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		
		
		// pahrmacy stock over view report 
		
		public ArrayList searchPharmacyStockOverview(Integer genericId,String material,Integer store,Integer loc,String fromQuantity,String toQuantity,String fromMrp,String toMrp,Integer reportType,Date fromDate,Date toDate){
			
			boolean firstClause 		        = 	true;
			ArrayList<Object[]> list	= 	new ArrayList<Object[]>();
			Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Date tDate    = null;
			ArrayList<Object[]> finalList = null;
			try {
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				session.beginTransaction();
				StringBuffer queryBuf  = new StringBuffer("");
				if(reportType!=null && reportType == 1){
					queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,( select inv.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeDesc from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=i.msMatServiceHeaderSpTbl.materialServiceSpId and inv.batchNo=i.batchNo and inv.masterStoreTbl.storeId=i.masterStoreTbl.storeId and inv.materialDocumentId=i.materialDocumentId and inv.expDate=i.expDate ),i.batchNo,i.expDate,i.quantity,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.quantity from InventoryBatchTbl i");
				}else{
					queryBuf  	= 	queryBuf.append("select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,'a','a','a',sum(i.quantity),i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.quantity from InventoryBatchTbl i");
				}	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
					firstClause 		= 	false;
				}
				if(genericId !=null && genericId>0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("and i.msMatServiceHeaderSpTbl.masterMoleculeTbl.moleculeId='"+genericId+"'");
				    firstClause 		= 	false;
				}
				if(material !=null && !material.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" i.msMatServiceHeaderSpTbl.materialServiceSpId='"+material+"'");
				    firstClause 		= 	false;
				}
				if(store !=null && store>0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" i.masterStoreTbl.storeId='"+store+"'"); 
					firstClause 		= 	false;
				}
				if(loc !=null && loc>0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" i.masterLocationTbl.locationId='"+loc+"'");
					firstClause 		= 	false;
				}
				if(fromQuantity !=null && toQuantity !=null && !fromQuantity.equals("") && !toQuantity.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("( i.quantity between '"+fromQuantity+"' and '"+toQuantity+"')");
					firstClause 		= 	false;
				}else{
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" i.quantity>=0");
					firstClause 		= 	false;
				}
				if(fromMrp !=null && !fromMrp.equals("") && toMrp !=null && !toMrp.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (i.mrp between '"+fromMrp+"' and '"+toMrp+"') ");
					firstClause 		= 	false;
				}
				if(reportType!=null && reportType==1){
				}else{
					queryBuf.append(" group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.masterStoreTbl.storeDesc,i.masterLocationTbl.locationDesc,i.mrp,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc ");
				}
				
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList<Object[]>) qry.list();
				String costPrice	=	"";
				
				if(list!=null && list.size()>0){
					finalList = new ArrayList<Object[]>();
					for (Object[] objs : list) {
				    	if(objs[0]!=null && objs[3]!=null){
				    		costPrice	=	getCostingPrice(objs[0].toString(),objs[3].toString());
				    		if(costPrice!=null && !costPrice.equals("")){
				    			objs[10] = costPrice;
				    		}else {
				    			objs[10] = " ";
				    		}
				    		finalList.add(objs);
				    	}
					}
				}
			    
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return finalList;
		}
		
		
		public String getCostingPrice(String materialServiceSpId,String batchNo){
			
			String costPrice = "";
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				Object obj[] = (Object[])session.createQuery("select g.purcRate,g.pack from GoodsReceiveItemTbl g where  g.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceSpId+"' and  g.batchNo='"+batchNo+"' order by g.goodsReceiveHeaderTbl.materialDocumentId desc").setMaxResults(1).uniqueResult();
				if(obj!=null && obj[0]!=null && obj[1]!=null){
					Double costPrice1 = Double.parseDouble(obj[0].toString())/Integer.parseInt(obj[1].toString());
					if(costPrice1!=null){
						costPrice = String.valueOf(Math.round(costPrice1));
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				session.getTransaction().rollback();
				log.error(e);
				e.printStackTrace();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return costPrice;
		}
		public ArrayList searchItemWiseGoodsIssueReport(Date fromDate,Date toDate,String storeId,String materialServiceId){			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(item_wise_goods_issue_report('"+S1+"','"+S2+"',"+storeId+",'"+materialServiceId+"'))"); 
										
				list = (ArrayList) query.list();
				
				session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
	//pharmacy sale report
		public ArrayList searchPharmacySaleReport(Date fromDate,Date toDate,String storeId,String materialServiceId){			
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					
				}
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(pharmacy_sale_report('"+S1+"','"+S2+"','"+storeId+"','"+materialServiceId+"'))"); 
										
				list = (ArrayList) query.list();
				
				session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
              // Start by amulya
		public ArrayList getPharmacySaleReportExcel(Date fromDate,Date toDate,String storeId,String materialServiceId){			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					
				}
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
				
					Query query = session.createSQLQuery("select * from table(pharmacy_sale_report('"+S1+"','"+S2+"',"+storeId+",'"+materialServiceId+"'))");
					
					
										
				list = (ArrayList) query.list();
				
				session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}

		public ArrayList getItemWiseGoodsIssueReportExcel(Date fromDate,Date toDate,String storeId,String materialServiceId) {			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(item_wise_goods_issue_report('"+S1+"','"+S2+"',"+storeId+",'"+materialServiceId+"'))"); 
										
				list = (ArrayList) query.list();
				
				session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}

		public ArrayList getretailSalesReportExcel(Date fromDate,Date toDate) {
			
			ArrayList list					=	new ArrayList();
			ArrayList list1					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
			     session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("select ph.patientDetailsTbl.patientId,ph.patientDetailsTbl.firstName,ph.patientDetailsTbl.lastName," +
						" ph.prescribedBy, " +
						" ph.paymentDetailsTbl.receiptId,ph.netAmt,ph.generatedTime,ph.patientDetailsTbl.mobile,ph.generatedBy," +
						"(select m.masterPaymentModeTbl.paymentModeDesc from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId=ph.paymentDetailsTbl.receiptId) " +
						" from PharStockIssueHeaderTbl ph " +
						" where ph.customerType='retail' and ph.paymentDetailsTbl.receiptId is not null ");
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and ph.generatedDate >= '"+sdf.format(fromDate)+"' and ph.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" order by ph.generatedTime desc");
				
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				
				StringBuffer queryBuf1  	= 	new StringBuffer("select ret.patientDetailsTbl.patientId,ret.patientDetailsTbl.firstName,ret.patientDetailsTbl.lastName," +
													" ret.pharStockIssueHeaderTbl.prescribedBy, " +
													" ret.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId,-ret.returnedAmount,ret.generatedTime,ret.patientDetailsTbl.mobile,ret.generatedBy, " +
													"(select m.masterPaymentModeTbl.paymentModeDesc from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId=ret.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId) " +
													" from ReturnedServiceDrugsHeaderTbl ret " +
													" where ret.pharStockIssueHeaderTbl.customerType='retail' ");
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and ret.generatedDate >= '"+sdf.format(fromDate)+"' and ret.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf1.append(" order by ret.generatedTime desc");
				
				Query qry1 = session.createQuery(queryBuf1.toString());
				list1 = (ArrayList) qry1.list();
				list.addAll(list1);
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}

		public ArrayList getipdDispndDetailedReportExcel(Date fromDate,Date toDate) {
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer(" select es.patientDetailsTbl.patientId, " +
						 " es.patientDetailsTbl.firstName,es.patientDetailsTbl.lastName ," +
						 " es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName, " +
						 " es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc,ps.msMatServiceHeaderSpTbl.materialDesc, " +
						 " SUM(ps.amount)-SUM(ps.discAmt),ps.msMatServiceHeaderSpTbl.basicMaterialDesc,ps.batchNo, " +
						 " bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode, " +
						 " bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode, ps.pharStockIssueHeaderTbl.generatedBy, "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate),sum(ps.confirmQuantity),es.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc " +
						 " from EpisodeServiceRenderedTbl es, PharmacyStockIssueItemTbl ps, BookBedTbl bb where" +
						 " bb.patientDetailsTbl.patientId=es.patientDetailsTbl.patientId " +
						 " and bb.episodeDetailsTbl.episodeId=es.episodeDetailsTbl.episodeId " +
						 " and es.serviceRenderedId=ps.episodeServiceRenderedTbl.serviceRenderedId " +
						 " and ps.pharStockIssueHeaderTbl.customerType='ipd' and es.deleteFlag=1 ");
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and ps.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and ps.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" group by es.patientDetailsTbl.patientId, es.patientDetailsTbl.firstName, es.patientDetailsTbl.lastName," +
								" es.empDetailsTblOnBehalfOrderBy.firstName, es.empDetailsTblOnBehalfOrderBy.lastName, " +
						        " es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc, ps.msMatServiceHeaderSpTbl.materialDesc, ps.msMatServiceHeaderSpTbl.basicMaterialDesc, ps.batchNo," +
								" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode, bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorCode, ps.pharStockIssueHeaderTbl.generatedBy, "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate), es.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc" +
								" order by "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate) desc ");
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//searchItemWiseReturnReport 
		public ArrayList searchItemWiseReturnReport(Date fromDate,Date toDate){
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				StringBuffer queryBuf		=	new StringBuffer("select i.itemWiseReturnHeaderTbl.returnHeaderId,i.masterStoreTbl.storeDesc," +
						"i.itemWiseReturnHeaderTbl.masterVendorTbl.vendorDesc,i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc," +
						"i.returnedQty,i.returnedAmt,i.itemWiseReturnHeaderTbl.reasonForReturn,i.itemWiseReturnHeaderTbl.generatedBy,i.itemWiseReturnHeaderTbl.generatedTime from ItemWiseReturnTbl i where " );
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append("  i.itemWiseReturnHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and i.itemWiseReturnHeaderTbl.generatedDate <= '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" order by i.itemWiseReturnHeaderTbl.returnHeaderId desc");
				
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}

		public ArrayList getopdRetailReturnsDrugReportExcel(Date fromDate, Date toDate) {
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer(" select rs.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId, " +
																 " rs.returnedServiceDrugsHeaderTbl.patientDetailsTbl.firstName,rs.returnedServiceDrugsHeaderTbl.patientDetailsTbl.lastName, " +
																 " rs.returnedServiceDrugsHeaderTbl.invoiceNo, " +
																 " nvl(rs.unitPrice,0)*nvl(rs.returnedQuantity,0), rs.masterReasonReturnTbl.reasonDesc, " +
																 " "+util.getDateFunction()+"(rs.returnedServiceDrugsHeaderTbl.generatedDate), rs.returnedServiceDrugsHeaderTbl.generatedBy " +
																 " from ReturnedServiceDrugsItemTbl rs where ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" rs.returnedServiceDrugsHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and rs.returnedServiceDrugsHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" order by "+util.getDateFunction()+"(rs.returnedServiceDrugsHeaderTbl.generatedDate) desc");
				
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}

		 ArrayList getipdRetailReturnsDrugReportExcel(Date fromDate, Date toDate) {
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				Date   tDate = null;
				try{
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						Calendar cal2					=	Calendar.getInstance();
						cal2.setTime(toDate);
						cal2.add(Calendar.DAY_OF_YEAR, 1);
						tDate=cal2.getTime();
					}
					session.beginTransaction();
					StringBuffer queryBuf  		= 	new StringBuffer(" select ps.pharStockIssueHeaderTbl.patientDetailsTbl.patientId," +
																	 " ps.pharStockIssueHeaderTbl.patientDetailsTbl.firstName,ps.pharStockIssueHeaderTbl.patientDetailsTbl.lastName," +
																	 " ps.msMatServiceHeaderSpTbl.materialDesc, bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc, " +
																	 " bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,ps.episodeServiceRenderedTbl.pharmacyConfirmQuantity, " +
																	 " (nvl(ps.amount,0)/nvl(ps.confirmQuantity,0))*nvl(ps.returnQuantity,0), " +
																	 " ps.returnDrugTime " +
																	 " from PharmacyStockIssueItemTbl ps, BookBedTbl bb " +
																	 " where bb.patientDetailsTbl.patientId=ps.pharStockIssueHeaderTbl.patientDetailsTbl.patientId " +
																	 " and bb.episodeDetailsTbl.episodeId=ps.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId" +
																	 " and nvl(ps.returnQuantity,0)>0 ");
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(" and ps.pharStockIssueHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and ps.pharStockIssueHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
					}
					queryBuf.append(" order by "+util.getDateFunction()+"(ps.pharStockIssueHeaderTbl.generatedDate) desc");
					Query qry = session.createQuery(queryBuf.toString());
					list = (ArrayList) qry.list();
					session.getTransaction().commit();
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally {
		         if(session.isOpen()){session.close();}
				}
				return list;
			}

		 public ArrayList getNonMovableStockReportExcel(Integer nDays,String storeId){			
				
				
				ArrayList list					=	new ArrayList();
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				try{
					
					session.beginTransaction();
					if(nDays!=null){
					
						Query query = session.createSQLQuery("select * from table(non_movable_stock_report('"+nDays+"',"+storeId+"))"); 
											
					list = (ArrayList) query.list();
					session.getTransaction().commit();
					}
				}
				catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally {
		         if(session.isOpen()){session.close();}
				}
				return list;
			}

		public ArrayList searchFastMovableItemReport(Date fromDate,Date toDate, String quantity,String storeId) {
		
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					
				}
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					
					Query query = session.createSQLQuery("select * from table(fast_movable_item_report('"+S1+"','"+S2+"',"+quantity+","+storeId+"))"); 
										
				list = (ArrayList) query.list();
				
				session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		public ArrayList searchTotalPharmacyissueitemforIpd(String episodeId) {
			ArrayList list					=	new ArrayList();			
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				if(episodeId != null && !episodeId.equals("")) {	
				    session.beginTransaction();			
					Query query = session.createSQLQuery("select * from table(fun_pharmacy_rpt('"+episodeId+"'))"); 
					list = (ArrayList) query.list();
				    
				    session.getTransaction().commit();
				}
			}
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		// Added by Ashok
		public ArrayList searchGRNDisapprovalItemsReport(Date fromDate,Date toDate,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize,String storeIdForGrnDis){
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			//SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				//session.beginTransaction();generatedDate
				boolean firstClause 		= 	true;
				StringBuffer queryBuf		=	new StringBuffer("select g.goodsReceiveHeaderTbl.materialDocumentId,g.goodsReceiveHeaderTbl.documentDate,g.goodsReceiveHeaderTbl.challanNo," +
						"g.masterVendorTbl.vendorDesc,g.masterMaterialGroupSpTbl.materialGroupSpDesc,g.msMatServiceHeaderSpTbl.materialServiceSpId,g.materialServiceDesc," +
						"g.batchNo,g.expiryDate,g.qtyReceived,(nvl(g.acctualQty,0)*nvl(g.purcRate,0))/(nvl(g.acctualQty,0)*nvl(g.pack,0)),g.poAmount,g.discountAmt,nvl(g.poAmount,0)-nvl(g.discountAmt,0),g.mrp,g.goodsReceiveHeaderTbl.generatedBy,g.masterStoreTbl.storeDesc,g.masterLocationTbl.locationId "
						+ "from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.disApprovalFlag='1' " );
				 if(isAdmin !=null && isAdmin!=0){//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
					   	  queryBuf.append(" and g.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
			    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
						  queryBuf.append(" and g.masterLocationTbl.locationId = '"+locId+"' ");
			    	  }
					}else{
			    		queryBuf.append(" and g.masterLocationTbl.locationId = '"+userLocId+"' ");
			    	}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					//queryBuf.append(" and ("+util.getDateFunction()+"(psi.pharStockIssueHeaderTbl.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
					queryBuf.append(" and date(g.goodsReceiveHeaderTbl.disApprovedDate) >= '"+sdf.format(fromDate)+"'and date(g.goodsReceiveHeaderTbl.disApprovedDate) < '"+sdf.format(tDate)+"'");
					firstClause 		= 	false;
				}
				if(storeIdForGrnDis !=null && !storeIdForGrnDis.equals("")){
					//queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" and g.masterStoreTbl.storeId = '"+storeIdForGrnDis+"' ");
					firstClause 		= 	false;
				}
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				


				//session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//added by Ashok
		public ArrayList searchIndentWiseSummaryReport(Date fromDate,Date toDate,String storeIdForIndent){
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			//SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			try{	
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
					
				}
				//session.beginTransaction();generatedDate
				boolean firstClause 		= 	true;
				StringBuffer queryBuf		=	new StringBuffer("select m.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId,m.materialTransferIssueHeaderTbl.masterStoreTblByFromStoreId.storeDesc, " +
						"sum(nvl(m.issuedQty,0)*nvl(m.mrp,0)),m.issueDate,m.issuedBy,m.msMatServiceHeaderSpTbl.masterLocationTbl.locationId from MaterialTransferIssueItemTbl m " );
				/*
				 if(isAdmin!=0){//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
						  queryBuf.append(firstClause ? " where " : " and ");
					   	  queryBuf.append(" m.msMatServiceHeaderSpTbl.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
			    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
			    		  queryBuf.append(firstClause ? " where " : " and ");
						  queryBuf.append(" m.msMatServiceHeaderSpTbl.masterLocationTbl.locationId = '"+locId+"' ");
			    	  }
					}else{
						queryBuf.append(firstClause ? " where " : " and ");
			    		queryBuf.append(" m.msMatServiceHeaderSpTbl.masterLocationTbl.locationId = '"+userLocId+"' ");
			    	}*/
		//		 if(true){
						queryBuf.append(" where m.disApproveFlag=0 and m.approveDate is not null");
						firstClause 		= 	false;
			//		}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					//queryBuf.append(" and ("+util.getDateFunction()+"(psi.pharStockIssueHeaderTbl.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
					queryBuf.append(" and date(m.materialTransferIssueHeaderTbl.generatedDate) >= '"+sdf.format(fromDate)+"' and date(m.materialTransferIssueHeaderTbl.generatedDate) < '"+sdf.format(tDate)+"'");
					firstClause 		= 	false;
				}
				if(storeIdForIndent !=null && !storeIdForIndent.equals("")){
					//queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" and m.materialTransferIssueHeaderTbl.masterStoreTblByToStoreId.storeId = '"+storeIdForIndent+"' ");
					firstClause 		= 	false;
				}
				queryBuf.append(" group by m.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId,m.materialTransferIssueHeaderTbl.masterStoreTblByFromStoreId.storeDesc,"+ 
				" m.issueDate,m.issuedBy,m.msMatServiceHeaderSpTbl.masterLocationTbl.locationId ");
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				//session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//sohaib
		public ArrayList searchIPPharmacyCancellationReport(Date fromDate,Date toDate){
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			try{
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("select eps.patientDetailsTbl.patientId,concat(eps.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(eps.patientDetailsTbl.firstName,concat(' ',eps.patientDetailsTbl.lastName)))),eps.episodeDetailsTbl.episodeId,concat(eps.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(eps.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',eps.episodeDetailsTbl.empDetailsTbl.lastName)))),eps.msMatServiceHeaderSpTbl.materialDesc,eps.quantity,eps.generatedBy,eps.generatedTime,eps.cancelledByWhom,eps.cancelledDate from EpisodeServiceRenderedTbl eps where eps.masterMaterialGroupSpTbl.materialGroupSpId=166 and eps.deleteFlag=0 and eps.serviceAvail=0 ");
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and date(eps.cancelledDate) >= '"+sdf.format(fromDate)+"' and date(eps.cancelledDate) < '"+sdf.format(tDate)+"'");
				}
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
      public ArrayList searchDoctorWiseSummaryReport(Date fromDate,Date toDate,String storeIdForDoc,String visitType,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize) {
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
				
			}
			try{
				session.beginTransaction();
				boolean firstClause 		= 	true;
				
				StringBuffer queryBuf  		= 	new StringBuffer(" select p.prescribedBy, sum(p.totalAmount) from PharStockIssueHeaderTbl p where (p.customerType = 'opd' or p.customerType = 'ipd' or p.customerType = 'retail' or p.customerType = 'emg' ) ");
				/*if(isAdmin!=0){//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
					   	  queryBuf.append(" and p.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
			    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
						  queryBuf.append(" and p.masterLocationTbl.locationId = '"+locId+"' ");
			    	  }
					}else{*/
			    		queryBuf.append(" and p.masterLocationTbl.locationId = '"+userLocId+"' ");
			      //}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					
					queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
					firstClause 		= 	false;
				}
				if(storeIdForDoc !=null && !storeIdForDoc.equals("")){
					queryBuf.append(" and p.masterStoreTbl.storeId = '"+storeIdForDoc+"' ");
					firstClause 		= 	false;
				}
				if(visitType !=null && !visitType.equals("") && !visitType.equals("both")){
					queryBuf.append(" and p.customerType = '"+visitType+"' ");
					firstClause 		= 	false;
				}
				queryBuf.append(" group by p.prescribedBy ");
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
            //sohaib
            public ArrayList searchIPPharmacyBillingReport(Date fromDate,Date toDate) {
    			log.info("-----------:searchGSTPharmacySummaryReport:------------------");
    			ArrayList list					=	new ArrayList();
    			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
    			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
    			try{
    				session.beginTransaction();
    				if(fromDate!=null && toDate!=null){
    					String S1 = sdf.format(fromDate);
    					String S2 = sdf.format(toDate);
    					Query query = session.createSQLQuery("select * from table(ip_pharmacy_billing_report('"+S1+"','"+S2+"'))"); 
    					list = (ArrayList) query.list();
    					session.getTransaction().commit();
    				}
    			}catch(Exception e){
    				util.printStackTraceMessage(e);
    				log.error(e);
    				session.getTransaction().rollback();
    			}
    			finally {
    				if(session.isOpen()){session.close();}
    			}
    			return list;
    		}   
            //sohaib moved from neurastar
            public ArrayList searchPharmacySaleReportWithGSTReport(Date fromDate,Date toDate) {
    			log.info("-----------:searchGSTPharmacySummaryReport:------------------");
    			ArrayList list					=	new ArrayList();
    			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
    			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
    			try{
    				session.beginTransaction();
    				if(fromDate!=null && toDate!=null){
    					String S1 = sdf.format(fromDate);
    					String S2 = sdf.format(toDate);
    					//Query query = session.createSQLQuery("select * from table(ip_pharmacy_billing_report('"+S1+"','"+S2+"'))"); 
    					Query query = session.createSQLQuery("select * from table(pharmacy_sale_with_gst_report('"+S1+"','"+S2+"')) as tab(v_bill_date, v_bill_no, v_patient_id, v_episode_id, v_patient_name,v_episode_type, v_0_gross_amount, v_0_discount_amount,"+
    						"	v_5_total_amount, v_5_gross_discount_amount, v_2_50_cgst_amount, v_2_50_sgst_amount, "+
    						"	v_12_gross_amount, v_12_gross_discount_amount, v_6_cgst_amount, v_6_sgst_amount, "+
    						"	v_18_gross_amount, v_18_gross_discount_amount,  v_9_cgst_amount, v_9_sgst_amount,"+
    						"	v_28_gross_amount, v_28_gross_discount_amount,  v_14_cgst_amount, v_14_sgst_amount, "+
    						"	v_total_gross_amount, v_total_discount_amount, v_total_net_amount, v_total_net_amount_gst);"); 
    					
    					list = (ArrayList) query.list();
    					session.getTransaction().commit();
    				}
    			}catch(Exception e){
    				util.printStackTraceMessage(e);
    				log.error(e);
    				session.getTransaction().rollback();
    			}
    			finally {
    				if(session.isOpen()){session.close();}
    			}
    			return list;
    		}
          //Gst phar summary report
    		public ArrayList searchGSTPharmacySummaryReport(Date fromDate,Date toDate, Integer store,String formOfDosage) {
    			
    			ArrayList list					=	new ArrayList();
    			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
    			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
    			try{
    				session.beginTransaction();
    				if(fromDate!=null && toDate!=null){
    					String S1 = sdf.format(fromDate);
    					String S2 = sdf.format(toDate);
    					Query query = session.createSQLQuery("select * from table(gst_pharmacy_summary_report('"+S1+"','"+S2+"','"+formOfDosage+"',"+store+"))"); 
    					list = (ArrayList) query.list();
    					session.getTransaction().commit();
    				}
    			}catch(Exception e){
    				util.printStackTraceMessage(e);
    				log.error(e);
    				session.getTransaction().rollback();
    			}
    			finally {
    				if(session.isOpen()){session.close();}
    			}
    			return list;
    		}
}