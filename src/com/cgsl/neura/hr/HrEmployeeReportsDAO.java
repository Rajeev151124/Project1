package com.cgsl.neura.hr;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AuditLogTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class HrEmployeeReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(HrEmployeeReportsDAO.class);
	Utility util						=	Utility.getInstance();
	public ArrayList searchEmplyoeeAuditLogReport(String employeeId){
				
				ArrayList<AuditLogTbl> list					=	new ArrayList<AuditLogTbl>();
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				try{
					session.beginTransaction();	
					StringBuffer queryBuf  		        = 	new StringBuffer("  from AuditLogTbl p ");
					 if(employeeId != null && !employeeId.equals("") ) {										
						queryBuf.append(" where p.primarykeyValue='"+employeeId+"' ");
						}
						session.beginTransaction();
						Query qry = session.createQuery(queryBuf.toString());
						
						list = (ArrayList<AuditLogTbl>) qry.list();
						session.getTransaction().commit();
				  }catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();			
				  }finally{
					if(session.isOpen()){session.close();}
				 }
				return list;
			}	
	
}