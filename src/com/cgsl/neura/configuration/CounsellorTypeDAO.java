package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCounsellorTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class CounsellorTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CounsellorTypeDAO.class);

	/**
	 * To Check Counsellor type Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterCounsellorTypeTbl> checkAvailable(MasterCounsellorTypeTbl bean) {
		
		Session session = null;
		ArrayList<MasterCounsellorTypeTbl> list 	= 	new ArrayList<MasterCounsellorTypeTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String counsellorCode 	= 	bean.getCounsellorTypeCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterCounsellorTypeTbl e where (UPPER(e.counsellorTypeCode)='"+counsellorCode+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCounsellorTypeTbl>) objqry.list();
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
	 * To Display Counsellor Type
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterCounsellorTypeTbl> display(int counsellorTypeId)	{
		
		Session session = null;
		ArrayList<MasterCounsellorTypeTbl> list 	=	new ArrayList<MasterCounsellorTypeTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterCounsellorTypeTbl e where e.counsellorTypeId='"+counsellorTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCounsellorTypeTbl>) objqry.list();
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
		
		Session session = null;
		List<MasterCounsellorTypeTbl> screeningList = 	null;
		List<MasterCounsellorTypeTbl> screeningListSize = 	null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCounsellorTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.counsellorTypeDesc) like '%"+searchString+"%') or (UPPER(e.counsellorTypeCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.counsellorTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.counsellorTypeDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.counsellorTypeCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterCounsellorTypeTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterCounsellorTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.counsellorTypeCode,a.counsellorTypeDesc from MasterCounsellorTypeTbl a where a.counsellorTypeCode='"+code+"'";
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