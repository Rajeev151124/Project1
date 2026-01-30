package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class GroupDAO {
	/**
     * @param Checking Duplication of values in the Group Table .
     * @return boolean.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(GroupDAO.class);
	public boolean checkGroupAvailability(MasterGroupTbl bean) {
		List<MasterGroupTbl> li = null;
		boolean flag			=	false;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String groupDesc 				= 	bean.getGroupDesc().toUpperCase();
			String qry       				=   "";			
			if(bean.getGroupId() != null && bean.getGroupId() != 0) {
				qry				=	"from MasterGroupTbl where (UPPER(groupDesc)='"+groupDesc+"') and groupId != "+bean.getGroupId()+"";
			} else {
				qry				=	"from MasterGroupTbl where groupCode='"+bean.getGroupCode()+"' or (UPPER(groupDesc)='"+groupDesc+"')";
			}			
			Query query                     =  	session.createQuery(qry); 			
			 li = query.list();
			 if(li.size()>0) {
		  	 		flag					=	true;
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
		return flag;
	}
	/**
     * @param Search values in the Group Table .
     * @return ArrayList.
     */
	public ArrayList<MasterGroupTbl> search(MasterGroupTbl bean) {
		ArrayList<MasterGroupTbl> li 		= 	new ArrayList<MasterGroupTbl>();
		Session session 					= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();				
			session.beginTransaction();
			String qry       				= 	"from MasterGroupTbl";
			Query query                     =  session.createQuery(qry); 			
			li = (ArrayList<MasterGroupTbl>)query.list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return li;
	}
	/**
     * @param Search values in the Group Table .
     * @return MasterGroupTbl.
     */
	public MasterGroupTbl getGroupDetails(MasterGroupTbl code) {
		ArrayList<MasterGroupTbl> li = null;
		MasterGroupTbl bean = null;
		Session session 					= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from MasterGroupTbl where groupId='"+code.getGroupId()+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li = (ArrayList)query.list();
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterGroupTbl)it.next();	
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
	/**
     * @param Search values in the Group Table .
     * @return MasterGroupTbl Object.
     */
	public Object[] getGroupDetailsAudit(String code) {
		ArrayList<MasterGroupTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.masterCurrencyTbl.currencyId,a.masterStateTbl.stateId,a.masterCountryTbl.countryId,a.masterLanguageTbl.languageId,a.groupCode,a.groupDesc,a.streetAddress,a.poBoxNo,a.postalCode,a.city from MasterGroupTbl a where a.groupCode='"+code+"'";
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
	/**
     * @param Getting the Metadata of table Using Hibernate .
     * @return String.
     */
	public String getMetadata() {	
		ClassMetadata classMetadata     =  HibernateUtil.getSessionFactory().getClassMetadata(MasterGroupTbl.class);	
		String string 	 				=   classMetadata.getEntityName();
		String col[]  					=   classMetadata.getPropertyNames();		
		for(int i=0;i<col.length;i++) {
				 
		} 		
        return string;
	}
	public EntityWithPageCount searchGroup(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterGroupTbl> screeningList = 	null;
		Session session = null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.groupCode) like '%"+searchString+"%') or (UPPER(e.groupDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			//String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.groupCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.groupDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.groupId desc "+sortDirection+"");
					break;
					
			}
			String query			=	queryBuf.toString();
			//ramu changed query
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.groupId) from MasterGroupTbl m ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(m.groupCode) like '%"+searchString+"%') or (UPPER(m.groupDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterGroupTbl>) qry.list();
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