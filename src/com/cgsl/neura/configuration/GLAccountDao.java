package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class GLAccountDao {
	org.apache.log4j.Logger log	=	Logger.getLogger(GLAccountDao.class);
	public boolean checkGLCodeinAG(MasterGlAccountTbl bean) {
		boolean flag			=	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry          	= 	"from MasterAccountGroupTbl where accountGroupId='"+bean.getMasterAccountGroupTbl().getAccountGroupId()+"' and '"+bean.getGlAccountCode()+"' BETWEEN From_No AND To_No";
			Query objquery   		= 	session.createQuery(qry);
			if(objquery.list().size()>0) {
	  			flag            	= 	true;
	  		}
	  	 	session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
  	 	return flag;
	}
	public boolean checkGLCodeAvailability(MasterGlAccountTbl bean) {
		boolean flag        	= 	false;
  		Session session = null;
		try {
  			session = HibernateUtil.getSessionFactory().openSession();
  	  		session.beginTransaction();
  	  		String qry          	= 	"from MasterGlAccountTbl bean where bean.glAccountCode='"+bean.getGlAccountCode()+"' and bean.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"'";
  	  		Query objquery   		= 	session.createQuery(qry);
  	  		if(objquery.list().size()>0) {
  	  			flag            	= 	true;
  	  		}
  	  	  	session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
  	  	return flag;
	}
	public MasterGlAccountTbl getGLDetails(MasterGlAccountTbl bean,String glAccountId) {
		Session session = null;
		try {
			ArrayList list			=	new ArrayList();
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from MasterGlAccountTbl bean where bean.glAccountId='"+glAccountId+"'").list();
			Iterator it				=	list.iterator();
			while(it.hasNext()) {
				bean				=	(MasterGlAccountTbl)it.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	public Object[] getMasterGLAccountTblDetailsAudit(String code,Integer company) {
		ArrayList<MasterGlAccountTbl> li 	 =    null;
		Object[] bean 						 = 	  null;
		Session session 					 =    null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				 = 	  "select a.masterServiceEntityTbl.serviceEntityId,a.masterAccountGroupTbl.accountGroupId,a.glAccountCode,a.glAccountShortDesc,a.glAccountLongDesc,a.masterTaxTbl.taxId,a.relevantCashflow,a.accountType,a.masterAccountTypeTbl.accountTypeId from MasterGlAccountTbl a where a.glAccountCode='"+code+"' and a.masterServiceEntityTbl.serviceEntityId='"+company+"'";
			Query query                      =    session.createQuery(qry); 
			query.uniqueResult();
			 li 						  	 = 	  (ArrayList)query.list();
			 Iterator it 					 = 	  li.iterator();			 
			 if(it.hasNext()) {
				 bean 						 =	  (Object[])it.next();	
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
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterGlAccountTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterGlAccountTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.glAccountCode) like '%"+searchString+"%') or (UPPER(e.glAccountLongDesc) like '%"+searchString+"%') or (UPPER(e.masterAccountGroupTbl.accountGroupDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterAccountTypeTbl.accountTypeDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.glAccountCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.glAccountLongDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterAccountGroupTbl.accountGroupDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterAccountTypeTbl.accountTypeDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.glAccountId) from MasterGlAccountTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.glAccountCode) like '%"+searchString+"%') or (UPPER(e.glAccountLongDesc) like '%"+searchString+"%') or (UPPER(e.masterAccountGroupTbl.accountGroupDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterAccountTypeTbl.accountTypeDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterGlAccountTbl>) qry.list();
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
}