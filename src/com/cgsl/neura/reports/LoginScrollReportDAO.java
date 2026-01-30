package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.hr.TrainingCardDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class LoginScrollReportDAO {

	org.apache.log4j.Logger log		=	Logger.getLogger(TrainingCardDAO.class);
	 Utility util					=	Utility.getInstance();
	 SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	 
	public ArrayList searchEmp(String term) {
		
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.userProfilesTbl.userId,e.userProfilesTbl.userName from  LoginScrollTbl e where (UPPER(e.userProfilesTbl.userName) like '%"+term+"%')) group by e.userProfilesTbl.userId,e.userProfilesTbl.userName " ).setMaxResults(15).list();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList userLoginDetails(Date fromDate,Date toDate,String serviceGroup,Integer empId){
		
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			
			StringBuffer queryBuf = new StringBuffer("select l.userProfilesTbl.userId,l.userProfilesTbl.userName,l.checkIn,l.checkOut,l.ipAddress,l.generatedDate,l.generatedDate from LoginScrollTbl l where l.userProfilesTbl.userId='"+empId+"'");
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(l.generatedDate) >= '"+sdf.format(fromDate)+"' and date(l.generatedDate) < '"+sdf.format(tDate)+"'");
			}			
			queryBuf.append(" order by l.generatedDate desc ");
			session.beginTransaction();
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();		
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
}
