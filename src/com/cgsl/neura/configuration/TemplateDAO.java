package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterTemplateTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class TemplateDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(TemplateDAO.class);

	/*public boolean getSaveValidation(MasterTemplateTbl bean) {
		
	  	boolean flag				          =			false;
	  	Session session 					= 	HibernateUtil.getSessionFactory().openSession();
	  	try{	  
			  session.beginTransaction();
			  String description 	=  bean.getTemplateDesc();
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("select templateDesc from MasterTemplateTbl m where m.templateDesc='"+description+"'").list();
		      if(list.size()>0) {
			  flag						      =			false; 		
		      }else{
			  flag=true;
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
	    return flag;
	}*/
	//Modified by srikar to restrict the duplicate templete desc
public boolean getSaveValidation(MasterTemplateTbl bean) {
		
		ArrayList<MasterMaterialGroupSpTbl> list 	= 	new ArrayList<MasterMaterialGroupSpTbl>();
		boolean flag   = false;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String description 	=  bean.getTemplateDesc();
			StringBuffer qry			=	new StringBuffer();
			if(bean.getTemplateId() !=null){
				
				qry.append("select templateId from MasterTemplateTbl e where (UPPER(templateDesc)='"+description+"')) and templateId!="+bean.getTemplateId()+"");
			}else{
				
				qry.append("select templateId from MasterTemplateTbl e where (UPPER(e.templateDesc)='"+description+"')");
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
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return flag;	
		
	}
	
/*public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterTemplateTbl> screeningList = 	null;
		List<MasterTemplateTbl> screeningListSize  = 	null;
		int size = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterTemplateTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.templateDesc) like '%"+searchString+"%') or (UPPER(e.templateType) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" active=1 ");
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.templateDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.templateType "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(templateId) from MasterTemplateTbl e where active=1 ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterTemplateTbl>) qry.list();
			session.getTransaction().commit();
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterTemplateTbl>) qry.list();
			session.getTransaction().commit();	
		  }catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
*/
	//Modified by srikar to restrict the duplicate templete desc
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search template Type Method :-----");
		List<MasterTemplateTbl> screeningList = 	null;
		int size = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterTemplateTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.templateDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" active=1 ");
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.templateDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(templateId) from MasterTemplateTbl e where active=1 ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterTemplateTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return new EntityWithPageCount(screeningList, size);
	}

	public Set<Integer> getEmployeesList(String templateId) {
		
		Set<Integer>	s	=	new HashSet<Integer>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{	  
			  session.beginTransaction();			  	
			  ArrayList<Integer>  		list  =	    (ArrayList<Integer>)session.createQuery("select a.masterEmpTypeTbl.empTypeId from AssgnTemplateEmptypeTbl a where a.masterTemplateTbl='"+templateId+"'").list();
			  for(Integer i:list){
				 s.add(i);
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
	    return s;
	}
	
	public boolean getUpdateActiveValue(MasterTemplateTbl bean) {
		
	  	boolean flag				          =			false;
	  	Session session 					= 	HibernateUtil.getSessionFactory().openSession();
	  	try{	  
			  session.beginTransaction();			  	
			  Integer i	=	session.createQuery("update MasterTemplateTbl set active=0 where templateDesc='"+bean.getTemplateDesc()+"'").executeUpdate();
			  if(i>0){
				  flag	=	true;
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
	    return flag;
	}
	
}