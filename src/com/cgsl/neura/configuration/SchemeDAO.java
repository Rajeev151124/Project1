package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSchemeDetailsTbl;
import com.cgsl.neura.bean.MasterSchemeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class SchemeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SchemeDAO.class);

	/**
	 * To Check Scheme Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterSchemeTbl> checkAvailable(MasterSchemeTbl bean) {
		
		ArrayList<MasterSchemeTbl> list 	= 	new ArrayList<MasterSchemeTbl>();
		Session session					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String schemeCode 	= 	bean.getSchemeCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterSchemeTbl e where (UPPER(e.schemeCode)='"+schemeCode+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSchemeTbl>) objqry.list();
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
	
	/**
	 * To Display scheme
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterSchemeTbl> display(int schemeId)	{
		
		ArrayList<MasterSchemeTbl> list 	=	new ArrayList<MasterSchemeTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterSchemeTbl e where e.schemeId='"+schemeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSchemeTbl>) objqry.list();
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

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterSchemeTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSchemeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.schemeDesc) like '%"+searchString+"%') or (UPPER(e.schemeCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.schemeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.schemeDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.schemeCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.schemeId) from MasterSchemeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.schemeDesc) like '%"+searchString+"%') or (UPPER(e.schemeCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterSchemeTbl>) qry.list();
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
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterSchemeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.schemeCode,a.schemeDesc from MasterSchemeTbl a where a.schemeCode='"+code+"'";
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
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return bean;
	}
	
//	Start of MasterSchemeDetailsDAO Starts Here
	
	
	public ArrayList<MasterSchemeDetailsTbl> checkAvailableSchemeDetails(MasterSchemeDetailsTbl bean) {
		
		ArrayList<MasterSchemeDetailsTbl> list 	= 	new ArrayList<MasterSchemeDetailsTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			boolean firstClause 		= 	true;
			session.beginTransaction();	
			int schemeId 						= 	bean.getMasterSchemeTbl().getSchemeId();
			int applicabilityId 				= 	bean.getMasterApplicabilityTbl().getApplicabilityId();
			int cardId 							= 	bean.getMasterCardTbl().getCardId();
			int rateTypeId 						= 	bean.getMasterRateTypeTbl().getRateTypeId();
			StringBuffer queryBuf				=	new StringBuffer("from MasterSchemeDetailsTbl e");
			if(schemeId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.masterSchemeTbl.schemeId='"+schemeId+"' and e.masterApplicabilityTbl.applicabilityId='"+applicabilityId+"' and e.masterCardTbl.cardId='"+cardId+"' and e.masterRateTypeTbl.rateTypeId='"+rateTypeId+"'");
				firstClause 		= 	false;
			}
			Query objqry 						= 	session.createQuery(queryBuf.toString());
			list 								=	(ArrayList<MasterSchemeDetailsTbl>) objqry.list();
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
	
	/**
	 * To Display scheme
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterSchemeDetailsTbl> displaySchemeDetails(int schemeId)	{
		
		ArrayList<MasterSchemeDetailsTbl> list 	=	new ArrayList<MasterSchemeDetailsTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterSchemeDetailsTbl e where e.masterSchemeTbl.schemeId='"+schemeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSchemeDetailsTbl>) objqry.list();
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

	public EntityWithPageCount searchSchemeRateTypeAssignment(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterSchemeDetailsTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSchemeDetailsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterSchemeTbl.schemeDesc) like '%"+searchString+"%') or (UPPER(e.masterApplicabilityTbl.applicabilityDesc) like '%"+searchString+"%') or (UPPER(e.masterCardTbl.cardDesc) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterSchemeTbl.schemeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterApplicabilityTbl.applicabilityDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterCardTbl.cardDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.schemeDetailsId) from MasterSchemeDetailsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterSchemeTbl.schemeDesc) like '%"+searchString+"%') or (UPPER(e.masterApplicabilityTbl.applicabilityDesc) like '%"+searchString+"%') or (UPPER(e.masterCardTbl.cardDesc) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterSchemeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	
	public ArrayList<MasterSchemeDetailsTbl> checkAvailableSchemeDetailsForUpdate(MasterSchemeDetailsTbl bean) {
		
		ArrayList<MasterSchemeDetailsTbl> list 	= 	new ArrayList<MasterSchemeDetailsTbl>();
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry			=	"from MasterSchemeDetailsTbl where masterRateTypeTbl.rateTypeId="+bean.getMasterRateTypeTbl().getRateTypeId()+" and masterSchemeTbl.schemeId="+bean.getMasterSchemeTbl().getSchemeId()+" and masterApplicabilityTbl.applicabilityId="+bean.getMasterApplicabilityTbl().getApplicabilityId()+" and schemeDetailsId !="+bean.getSchemeDetailsId()+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSchemeDetailsTbl>) objqry.list();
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
	
	public Object[] getMasterSchemeRSCTblDetailsAudit(int schemeId) {
		
		ArrayList<MasterSchemeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.masterSchemeTbl.schemeId,a.masterRateTypeTbl.rateTypeId,a.masterApplicabilityTbl.applicabilityId,a.masterCardTbl.cardId,a.validityFrom,a.validityTo from MasterSchemeDetailsTbl a where a.schemeDetailsId='"+schemeId+"'";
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
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return bean;
	}
}