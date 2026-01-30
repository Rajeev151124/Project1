/*
 * Created on Jan 8, 2009
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
/**
 * @author jitendrakumar.ct
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterOtProcedureFeesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class OTProcedureFeeDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(OTProcedureFeeDAO.class);
	
	public boolean checkAvailabilityForFees(){
		ArrayList list=new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery("from MasterOtProcedureFeesTbl ").list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				return false;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return true;
	}
	
	public EntityWithPageCount searchOTProcedureFee(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterOtProcedureFeesTbl> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterOtProcedureFeesTbl e ");
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.otProcedureFeesId) from MasterOtProcedureFeesTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterOtProcedureFeesTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList<MasterOtProcedureFeesTbl> display(String otProcedureFeesId)	{
		
		ArrayList<MasterOtProcedureFeesTbl> list 	=	new ArrayList<MasterOtProcedureFeesTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterOtProcedureFeesTbl e where e.otProcedureFeesId='"+otProcedureFeesId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterOtProcedureFeesTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}
	
}