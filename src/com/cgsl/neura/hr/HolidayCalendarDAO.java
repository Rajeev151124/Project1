package com.cgsl.neura.hr;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.MasterHrHolidayCalendarTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class HolidayCalendarDAO {

	org.apache.log4j.Logger log			=	Logger.getLogger(HrEmployeeDAO.class);
	   HrUtility   hrutil                   = 	HrUtility.getInstance();
	   Utility util						    =	Utility.getInstance();
	
	
	public ArrayList getHolidays() {
		ArrayList<MasterHrHolidayCalendarTbl> list				=	  	   new ArrayList<MasterHrHolidayCalendarTbl>();
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer(" from  MasterHrHolidayCalendarTbl m order by holidayDt ");
			list 					=    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	
	public boolean deleteHolidayRecord(String tbl,String Id) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry			=	"delete from "+tbl+" where holidayId='"+Id+"'";
			Query objqry 		= 	session.createQuery(qry);
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return flag;
	}
}
