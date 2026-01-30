package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterRateTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class RateDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(RateDAO.class);

	/**
	 * To Check rate code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterRateTbl> checkAvailable(MasterRateTbl bean) {
		
		ArrayList<MasterRateTbl> list 	= 	new ArrayList<MasterRateTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String rateCode 	= 	bean.getRateCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterRateTbl e where (UPPER(e.rateCode)='"+rateCode+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterRateTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * To Display rate based on rate id
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterRateTbl> display(int rateId)	{
		
		ArrayList<MasterRateTbl> list 	=	new ArrayList<MasterRateTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterRateTbl e where e.rateId='"+rateId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterRateTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
		
		List<MasterRateTbl> screeningList 		= 	null;
		List<MasterRateTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterRateTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.rateDesc) like '%"+searchString+"%') or (UPPER(e.rateCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.rateCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.rateDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.rateCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterRateTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
		ArrayList<MasterRateTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.rateCode,a.rateDesc from MasterRateTbl a where a.rateCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch(Exception e){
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