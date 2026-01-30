package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.MasterAccountGroupAssignmentTbl;
import com.cgsl.neura.bean.MasterAccountGroupTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;



@SuppressWarnings({"unchecked","rawtypes"})

public class AccountGroupDAO{
	/**
     * @param  checkAccountGroupAvailability into MasterAccountGroupTbl table.
     * @return boolean.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(AccountGroupDAO.class);
	public boolean checkAccountGroupAvailability(MasterAccountGroupTbl msq) {
		
		ArrayList list 						=	null;
		Session session 					=	null;
		boolean flag						=	false;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String accountGroupDesc         =	msq.getAccountGroupDesc().toUpperCase();
			String qry       				=	" from MasterAccountGroupTbl where accountGroupCode='"+msq.getAccountGroupCode()+"' or   (UPPER(accountGroupDesc) = '"+accountGroupDesc+ "')" ;
			Query queryobj 					=	session.createQuery(qry);			
			list           					=	(ArrayList) queryobj.list();
			session.getTransaction().commit();
			if(list.size()>0) {
	  	 		flag						=	true;
	  	 	}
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
     * @param  check NumberRange into MasterAccountGroupTbl table.
     * @return boolean.
     */
	public boolean checkAvailableNumRange(MasterAccountGroupTbl bean) {
  		boolean flag        				=	false;
  		Session session = HibernateUtil.getSessionFactory().openSession();
  		try {
	  		session.beginTransaction();
	  		String qry              		=	"from  MasterAccountGroupTbl a WHERE  "+ bean.getFromNo()  +" BETWEEN a.fromNo AND a.toNo OR   "+bean.getToNo()+" BETWEEN a.fromNo AND a.toNo ";
	  	  	Query objquery   				=	session.createQuery(qry);
	  	  	if(objquery.list().size()>0) {
	  			flag            			=	true;
	  		}
	  	  	session.getTransaction().commit();
	  	  	return flag;
	  	}catch (Exception e) {	
			session.getTransaction().rollback();
	  		log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
		}
  	return flag;
  }/**
     * @param  MasterAccountGroupTbl into table.
     * @return bean.
     */
	public MasterAccountGroupTbl getAccountGroupDetails(String id) {
		ArrayList<MasterAccountGroupTbl> li =	null;
		MasterAccountGroupTbl bean = null;
		Session session 					=	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				=	"from MasterAccountGroupTbl where accountGroupId='"+id+"'";
			li                  			=	(ArrayList) session.createQuery(qry).list(); 
			Iterator it						=	li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterAccountGroupTbl)it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	 /**
     * @param Search values in the account Group Table .
     * @return MasterAccountGroupTbl Object.
     */
	public Object[] getMasterAccountGroupDetailsAudit(String code) {
		ArrayList<MasterGroupTbl> li		=	null;
		Object[] bean = null;
		Session session 					=	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				=	"select a.accountGroupCode,a.accountGroupDesc,a.fromNo,a.toNo,a.accountType from MasterAccountGroupTbl a where a.accountGroupCode='"+code+"'";
			Query query                     =	session.createQuery(qry); 
			query.uniqueResult();
			li 								=	(ArrayList)query.list();
			Iterator it 					=	li.iterator();			 
			if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	/**
     * @param  check NumberRange  for Update into MasterAccountGroupTbl table.
     * @return boolean.
     */
	public boolean checkAvailableNumRangeUpdate(MasterAccountGroupTbl bean) {
  		boolean flag        				=	false;
  		Session session     			=	HibernateUtil.getSessionFactory().openSession();
  		try {
	  		session.beginTransaction();
	  		String qry              		=	"from  MasterAccountGroupTbl a WHERE accountGroupCode = ' "+ bean.getAccountGroupCode()+ " ' AND ( "+ bean.getFromNo()  +" BETWEEN a.fromNo AND a.toNo OR   "+bean.getToNo()+" BETWEEN a.fromNo AND a.toNo )";
	  	  	Query objquery   				=	session.createQuery(qry);
	  	  	if(objquery.list().size()>0) {
	  			flag            			= 	true;
	  	  	}
	  	  session.getTransaction().commit(); 
  		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		 }finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	/**
     * @param  MasterAccountGroupAssignmentTbl into table.
     * @return ArrayList.
     */
	public ArrayList checkRecordAvailability(Integer chartOfID ) {
		
		ArrayList list 						=   null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			String qry       				= 	" from MasterAccountGroupAssignmentTbl m where m.chartOfAccountsTbl.chartOfAccountsId='"+chartOfID+"'" ;
			
			list                            = (ArrayList) session.createQuery(qry).list();
			
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public String searchAccountGroupToChartOfAccounts(MasterAccountGroupAssignmentTbl bean) {	     
		ArrayList<Object> list 				 = 	null;
		String listOfParameters 			 = 	"";
		Session session 					 = 	null;
		try{	
			session 						 = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list							 =	(ArrayList<Object>)session.createQuery("select l.masterAccountGroupTbl.accountGroupId from MasterAccountGroupAssignmentTbl l where l.chartOfAccountsTbl.chartOfAccountsId="+bean.getChartOfAccountsTbl().getChartOfAccountsId()+"").list();
			if(list.size()>0){
			   for(int i=0;i<list.size();i++){
				   if(i==0){
				       listOfParameters 	 = 	list.get(i).toString();
				   }else{
						listOfParameters 	 = 	listOfParameters+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfParameters;
	}
	/**
	 * @param locSeAssignVo
	 * to delete object
	 */
	 public void delete(MasterAccountGroupAssignmentTbl bean) {
		 Session session = null;
		 try{
			 session 						= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 Query qry						=	session.createQuery("delete from MasterAccountGroupAssignmentTbl l where l.chartOfAccountsTbl.chartOfAccountsId="+bean.getChartOfAccountsTbl().getChartOfAccountsId()+" ");
			 qry.executeUpdate();
			 session.getTransaction().commit();		
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	 public ArrayList isAccountGroupAssignedToGLForUpdate(MasterAccountGroupAssignmentTbl bean ) {
			
			ArrayList list 					=   null;
			Session session 				= 	null;
			try {
				session  					=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry 					= 	"from MasterAccountGroupAssignmentTbl l where l.masterAccountGroupTbl.accountGroupId='"+bean.getMasterAccountGroupTbl().getAccountGroupId()+"' and l.chartOfAccountsTbl.chartOfAccountsId!='"+bean.getChartOfAccountsTbl().getChartOfAccountsId()+"'";
				Query queryobj 				= 	session.createQuery(qry);			
				list           				= 	(ArrayList) queryobj.list();
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
	 
	 public MasterAccountGroupTbl getAccountGroupById(Integer accountId) {	     
			Session session 				=	null;
			MasterAccountGroupTbl  ch       =	null;
			try{	
				session 					=	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				ch							=	(MasterAccountGroupTbl)session.createQuery(" from MasterAccountGroupTbl l where l.accountGroupId="+accountId+"").uniqueResult();
				session.getTransaction().commit(); 
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return ch;
		}
	 
	 public ChartOfAccountsTbl getChartOfAccountById(Integer chartId) {	     
			Session session 				=	null;
			ChartOfAccountsTbl  ch          =	null;
			try{	
				session 					=	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				ch							=	(ChartOfAccountsTbl)session.createQuery(" from ChartOfAccountsTbl l where l.chartOfAccountsId="+chartId+"").uniqueResult();
				session.getTransaction().commit(); 
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return ch;
		}
	 public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterAccountGroupTbl> screeningList = 	null;
			int size	=	0;
			Session session  =	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterAccountGroupTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.accountGroupCode) like '%"+searchString+"%') or (UPPER(e.accountGroupDesc) like '%"+searchString+"%') or (UPPER(e.fromNo) like '%"+searchString+"%') or (UPPER(e.toNo) like '%"+searchString+"%') or (UPPER(e.accountType) like '%"+searchString+"%') ");
					firstClause 		= 	false;
				}
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.accountGroupCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.accountGroupCode "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by e.fromNo "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.toNo "+sortDirection+"");
						break;	
					case 5:
						queryBuf.append(" order by e.accountType "+sortDirection+"");
						break;
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.accountGroupId) from MasterAccountGroupTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.accountGroupCode) like '%"+searchString+"%') or (UPPER(e.accountGroupDesc) like '%"+searchString+"%') or (UPPER(e.fromNo) like '%"+searchString+"%') or (UPPER(e.toNo) like '%"+searchString+"%') or (UPPER(e.accountType) like '%"+searchString+"%') ");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterAccountGroupTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return new EntityWithPageCount(screeningList,size);
		}
}