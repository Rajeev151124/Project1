package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class NursingStationDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(NursingStationDAO.class);
	public boolean getSaveValidation(MasterNursingStationTbl nurseBean) {	
		
	  	boolean flag				          =			false;
	  	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	  	try{	  			  
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterNursingStationTbl e where e.nursingStationCode='"+nurseBean.getNursingStationCode()+"' and e.nursingStationDesc='"+nurseBean.getNursingStationDesc()+"' and e.masterFloorTbl.floorId='"+nurseBean.getMasterFloorTbl().getFloorId()+"'").list();
		      if(list.size()>0) {
		    	  flag  = false; 		
		      }else{
		    	  flag = true;
	         }
			 session.getTransaction().commit();
	  	}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	  	}
	  	finally {
	  		if(session.isOpen()){session.close();}
	  	}
	    return flag;
	}
	public boolean getFloorDetails(MasterNursingStationTbl nurseBean) {	
		
	  	boolean flag				          =			false;
	  	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	  	try{	  			  
			  session.beginTransaction();
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("select e.masterFloorTbl.floorId from MasterNursingStationTbl e where e.masterFloorTbl.floorId='"+nurseBean.getMasterFloorTbl().getFloorId()+"'").list();
			  if(list.size()<2) {
				  flag = false; 		
		      }else{
		    	  flag = true;
	         }
			 session.getTransaction().commit();
	  	}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	  	}
	  	finally {
	  		if(session.isOpen()){session.close();}
	  	}
	    return flag;
	}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterNursingStationTbl> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterNursingStationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.nursingStationCode) like '%"+searchString+"%') or (UPPER(e.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterFloorTbl.floorDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.nursingStationCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.nursingStationDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterFloorTbl.floorDesc "+sortD+"");
					break;
				case 4:
					queryBuf.append(" order by e.nursingStationId "+sortD+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.nursingStationId) from MasterNursingStationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.nursingStationCode) like '%"+searchString+"%') or (UPPER(e.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterFloorTbl.floorDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterNursingStationTbl>) qry.list();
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
		
		ArrayList<MasterNursingStationTbl> li = null;
		Object[] bean = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       				= 	"select a.nursingStationCode,a.nursingStationDesc,a.masterFloorTbl.floorId from MasterNursingStationTbl a where a.nursingStationCode='"+code+"'";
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