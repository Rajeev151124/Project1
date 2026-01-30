package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterBuildingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class BuildingTypeDAO {
	Utility util 		    	   = 	Utility.getInstance();
	org.apache.log4j.Logger log	   =	Logger.getLogger(BuildingTypeDAO.class);
	public boolean checkAvailability(MasterBuildingTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getBuildingCode().toUpperCase();
			String description		= 	bean.getBuildingDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getBuildingId()!= null){
                 qry.append(" select buildingId from MasterBuildingTbl e where ((UPPER(e.buildingCode)='"+ code+"') or (UPPER(e.buildingDesc)='"+description+"')) and e.buildingId !="+bean.getBuildingId()+" ");		
			}else{
			     qry.append("select buildingId from MasterBuildingTbl e where (UPPER(e.buildingCode)='"+ code+"') or (UPPER(e.buildingDesc)='"+description+"') ");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	public boolean getSaveValidation(MasterBuildingTbl buildingTypeBean) {	
		
		Session session = null;
	  	boolean flag				          =			false;
	  	try{	  
			  session			      = 		HibernateUtil.getSessionFactory().openSession();
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterBuildingTbl where buildingCode='"+buildingTypeBean.getBuildingCode()+"' or buildingDesc='"+buildingTypeBean.getBuildingDesc()+"'").list();
		      if(list.size()>0) {
		    	  flag	= false; 		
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
	}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterBuildingTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterBuildingTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.buildingCode) like '%"+searchString+"%') or (UPPER(e.buildingDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
				break;
				case 1:
					queryBuf.append(" order by e.buildingCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.buildingDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedBy "+sortD+"");
					break;	
				case 5:
					queryBuf.append(" order by e.updatedBy "+sortD+"");
					break;	
				case 6:
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;			
				case 7:
					queryBuf.append(" order by e.updatedDateTime "+sortD+"");
					break;
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.buildingId) from MasterBuildingTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.buildingCode) like '%"+searchString+"%') or (UPPER(e.buildingDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterBuildingTbl>) qry.list();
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
		
		ArrayList<MasterBuildingTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.buildingCode,a.buildingDesc,a.masterLocationTbl.locationId,a.masterServiceEntityTbl.serviceEntityId from MasterBuildingTbl a where a.buildingCode='"+code+"'";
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