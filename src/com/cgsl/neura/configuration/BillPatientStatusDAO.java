package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterBillPatientStatusTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class BillPatientStatusDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(BillPatientStatusDAO.class);

	/**
	 * To Check Patient Status Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterBillPatientStatusTbl> checkAvailable(MasterBillPatientStatusTbl bean) {
		
		ArrayList<MasterBillPatientStatusTbl> list 	= 	new ArrayList<MasterBillPatientStatusTbl>();
		Session session = null;
		try {
			session					=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String billPatientStatusCode 	= 	bean.getBillPatientStatusCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterBillPatientStatusTbl e where (UPPER(e.billPatientStatusCode)='"+billPatientStatusCode+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterBillPatientStatusTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To Display Patient status
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterBillPatientStatusTbl> display(int billPatientStatusId)	{
		
		Session session = null;
		ArrayList<MasterBillPatientStatusTbl> list 	=	new ArrayList<MasterBillPatientStatusTbl>();
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterBillPatientStatusTbl e where e.billPatientStatusId='"+billPatientStatusId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterBillPatientStatusTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterBillPatientStatusTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterBillPatientStatusTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.billPatientStatusDesc) like '%"+searchString+"%') or (UPPER(e.billPatientStatusCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.billPatientStatusCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.billPatientStatusDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.billPatientStatusCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.billPatientStatusId) from MasterBillPatientStatusTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.billPatientStatusDesc) like '%"+searchString+"%') or (UPPER(e.billPatientStatusCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterBillPatientStatusTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterBillPatientStatusTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.billPatientStatusCode,a.billPatientStatusDesc from MasterBillPatientStatusTbl a where a.billPatientStatusCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
}