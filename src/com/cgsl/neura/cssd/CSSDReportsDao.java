package com.cgsl.neura.cssd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CssdRequestDetailsTbl;
import com.cgsl.neura.bean.CssdStoreTbl;
import com.cgsl.neura.bean.ProcessingAutoclaveTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class CSSDReportsDao {

	org.apache.log4j.Logger log			=	Logger.getLogger(CSSDReportsDao.class);
	Utility util						=	Utility.getInstance();
	public ArrayList <ProcessingAutoclaveTbl> searchMachineWiseCycleReport(Date fromDate,Date toDate){
		ArrayList<ProcessingAutoclaveTbl> machineWiseCyclelist					=	null;
		SimpleDateFormat sdf													=	new SimpleDateFormat(util.getDateFormat());
		Session session 														= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate														    = 	null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			machineWiseCyclelist				=new ArrayList<ProcessingAutoclaveTbl>();
			session.beginTransaction();
			StringBuffer queryBuf	=new StringBuffer("select p.generatedDate,p.machineName,p.cycleNo,p.startTime,p.endTime from ProcessingAutoclaveTbl p where");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" p.generatedDate >='"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			machineWiseCyclelist = (ArrayList<ProcessingAutoclaveTbl>) qry.list();
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally {
	         if(session.isOpen()){session.close();}
			}
	return machineWiseCyclelist;
	}
	
public ArrayList <CssdRequestDetailsTbl> searchWardWiseSetDetailReport(Date fromDate,Date toDate){
	ArrayList<CssdRequestDetailsTbl> wardWiseList					=	null;
	SimpleDateFormat sdf													=	new SimpleDateFormat(util.getDateFormat());
	Session session 														= 	HibernateUtil.getSessionFactory().openSession();
	Date   tDate														    = 	null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		wardWiseList			=new ArrayList<CssdRequestDetailsTbl>();
		session.beginTransaction();
		StringBuffer queryBuf	=new StringBuffer("select c.generatedDate,c.masterSetTbl.setId,c.masterSetTbl.setCode,c.setName,c.requestBy,c.issuedBy,c.issuedQty,c.masterNursingStationTbl.nursingStationDesc,c.itemIssueDate,c.recievedBy,c.recievedDate from CssdRequestDetailsTbl c where");
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" date(c.generatedDate) >='"+sdf.format(fromDate)+"' and date(c.generatedDate) < '"+sdf.format(tDate)+"'");
		}
		else{
		queryBuf.append(" and date(c.generatedDate) >= '"+util.getCurrentServerDate()+"'");
		}
		
		Query qry = session.createQuery(queryBuf.toString());
		wardWiseList = (ArrayList<CssdRequestDetailsTbl>) qry.list();
		
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
		session.getTransaction().rollback();
	}finally {
         if(session.isOpen()){session.close();}
		}
return wardWiseList;
}
public ArrayList searchNumberofbreakdownsReport(Date fromDate,Date toDate){
	ArrayList<ProcessingAutoclaveTbl> numberofbreakdownList					=	null;
	SimpleDateFormat sdf													=	new SimpleDateFormat(util.getDateFormat());
	Session session 														= 	HibernateUtil.getSessionFactory().openSession();
	Date   tDate														    = 	null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		numberofbreakdownList				=new ArrayList<ProcessingAutoclaveTbl>();
		session.beginTransaction();
		StringBuffer queryBuf	=new StringBuffer("select pat.generatedDate,pat.machineName,pat.startTime,pat.endTime,pat.comments from ProcessingAutoclaveTbl pat where");
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" pat.generatedDate >='"+sdf.format(fromDate)+"' and pat.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		numberofbreakdownList = (ArrayList<ProcessingAutoclaveTbl>) qry.list();
		
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
		session.getTransaction().rollback();
	}finally {
         if(session.isOpen()){session.close();}
		}
	return numberofbreakdownList;
}

public ArrayList searchResterilizationReport(Date fromDate,Date toDate){
	ArrayList<ProcessingAutoclaveTbl> resterilizationList					=	null;
	SimpleDateFormat sdf													=	new SimpleDateFormat(util.getDateFormat());
	Session session 														= 	HibernateUtil.getSessionFactory().openSession();
	Date   tDate														    = 	null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		resterilizationList				=new ArrayList<ProcessingAutoclaveTbl>();
		session.beginTransaction();
		StringBuffer queryBuf	=new StringBuffer("select pa.generatedDate,pa.machineName,pa.masterSetTbl.setDesc,pa.masterSetTbl.setId,pa.qty,pa.generatedBy from ProcessingAutoclaveTbl pa where");
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" pa.generatedDate >='"+sdf.format(fromDate)+"' and pa.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		resterilizationList = (ArrayList<ProcessingAutoclaveTbl>) qry.list();
		
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
		session.getTransaction().rollback();
	}finally {
         if(session.isOpen()){session.close();}
		}
	return resterilizationList;
}
public ArrayList searchDailyCSSDstockReport(Date fromDate,Date toDate){
	ArrayList<CssdStoreTbl> dailyCssdList					=	null;
	SimpleDateFormat sdf													=	new SimpleDateFormat(util.getDateFormat());
	Session session 														= 	HibernateUtil.getSessionFactory().openSession();
	Date   tDate														    = 	null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		
		dailyCssdList				=new ArrayList<CssdStoreTbl>();
		session.beginTransaction();
		StringBuffer queryBuf	=new StringBuffer("select cs.generatedDate,cs.masterSetTbl.setId,cs.masterSetTbl.setCode,cs.masterSetTbl.setDesc,cs.quantity,cs.batchNo,cs.expiryDate from CssdStoreTbl cs where ");
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" date(cs.generatedDate) >='"+sdf.format(fromDate)+"' and date(cs.generatedDate) < '"+sdf.format(tDate)+"'");
		}
		else{
		queryBuf.append(" and date(cs.generatedDate) >= '"+util.getCurrentServerDate()+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		dailyCssdList = (ArrayList<CssdStoreTbl>) qry.list();
		
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
		session.getTransaction().rollback();
	}finally {
         if(session.isOpen()){session.close();}
		}
	return dailyCssdList;
}

}

