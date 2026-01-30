package com.cgsl.neura.configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterGeneralLedgerTbl;
import com.cgsl.neura.bean.MasterStatustypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
/**
 * @author Govindaraju v
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class StatusTypesDAO{	
	org.apache.log4j.Logger log	=	Logger.getLogger(StatusTypesDAO.class);	
public boolean getSaveStatusType(MasterStatustypeTbl testform){		 
	ArrayList list 	= 	new ArrayList();
	boolean flag    =   false;
	Utility	util							=	Utility.getInstance();
	Session session = 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();	
		String code 	 = 	testform.getStatusCode().toUpperCase();
		String description =  testform.getStatusDesc().toUpperCase();
		StringBuffer  qry	=	new StringBuffer();
		if(testform.getStatusId()!=null){
			qry.append("select statusId from MasterStatustypeTbl e where ((UPPER(e.statusCode)='"+ code+"') or (UPPER(e.statusDesc)='"+description+"')) and e.statusId !="+testform.getStatusId()+"");
		}else{
			qry.append("select statusId from MasterStatustypeTbl e where (UPPER(e.statusCode)='"+ code+"') or (UPPER(e.statusDesc)='"+description+"') ");
		}
		Query objqry 		= 	session.createQuery(qry.toString());
		list 				=	(ArrayList) objqry.list();
		if(list!=null && list.size()>0){
			flag   	= 	false; 
		}else{
			flag	=	true;
		}
		session.getTransaction().commit();
	}catch(Exception e){
		flag   	= 	false; 
		session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
     }finally{
		if(session.isOpen()){
			session.close();
		}
     }
	return flag;	
}
public ArrayList checkSaveListAvailability(MasterStatustypeTbl statustypebean){
	ArrayList list=new ArrayList();
	Session session             =		 HibernateUtil.getSessionFactory().openSession();
	try{
		session.beginTransaction();	
		  list						=	    (ArrayList)session.createQuery("from MasterStatustypeTbl where statusCode='"+statustypebean.getStatusCode()+"' or statusDesc='"+statustypebean.getStatusDesc()+"'").list();						 
		  session.getTransaction().commit();
	  }catch(Exception e) {
		session.getTransaction().rollback();
		log.error(e);
     }finally{
	     if(session.isOpen()){
	    	 session.close();
	     }
	 }
      return list;
  }	
public Object[] getMasterSTypeTblDetailsAudit(String code) {
	ArrayList<MasterGeneralLedgerTbl> li = null;
	Object[] bean = null;
	Session session 					= 	null;
	try {
		session  						=	HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		String qry       				= 	"select a.statusCode,a.statusDesc from MasterStatustypeTbl a where a.statusCode='"+code+"'";
		Query query                     =  session.createQuery(qry); 
		query.uniqueResult();
		 li 							= 	(ArrayList)query.list();
		 Iterator it 					= 	li.iterator();			 
		 if(it.hasNext()) {
			 bean 						=	(Object[])it.next();	
	  	 }
		 session.getTransaction().commit();
	}catch(Exception e) {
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
	
	List<MasterStatustypeTbl> screeningList 		= 	null;
	List<MasterStatustypeTbl> screeningListSize 	= 	null;
	Utility	util							=	Utility.getInstance();
	Session session  						=	HibernateUtil.getSessionFactory().openSession();
	try{
		boolean firstClause 		= 	true;
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("from MasterStatustypeTbl e ");
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" (UPPER(e.statusDesc) like '%"+searchString+"%') or (UPPER(e.statusCode) like '%"+searchString+"%')");
			firstClause 		= 	false;
		}
		
		switch(sortColumn) {
			case 1:
				queryBuf.append(" order by e.statusCode "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by e.statusDesc "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by e.updatedBy "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				break;
			default :
				queryBuf.append(" order by e.statusCode "+sortDirection+"");
				break;
				
					}
		String query			=	queryBuf.toString();
		
		screeningListSize=session.createQuery(query).list();
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList = (List<MasterStatustypeTbl>) qry.list();
		session.getTransaction().commit();
	}catch(Exception e){
		session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
     }finally{
		if(session.isOpen()){
			session.close();
		}
     }
	return new EntityWithPageCount(screeningList, screeningListSize.size());
}
}
