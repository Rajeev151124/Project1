/*
 * Created on Jan 8, 2009
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
/**
 * @author jitendrakumar.ct
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BedActivityAreaAssignmentTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class BedDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(BedDAO.class);
	Utility util 							= 	Utility.getInstance();
	/**
     * @param Checking Duplication of values in the  Bed Table  .
     * @return boolean.
     */
	public boolean checkAvailability(MasterBedTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getBedCode().toUpperCase();
			String description		= 	bean.getBedName().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getBedId()!= null){
                 qry.append(" select bedId from MasterBedTbl e where ((UPPER(e.bedCode)='"+ code+"') or (UPPER(e.bedName)='"+description+"')) and e.bedId !="+bean.getBedId()+" ");		
			}else{
			     qry.append("select bedId from MasterBedTbl e where (UPPER(e.bedCode)='"+ code+"') or (UPPER(e.bedName)='"+description+"') ");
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
	public MasterBedTbl getBedDetails(String Id) {
		
		ArrayList<MasterBedTbl> li     =	null;
		MasterBedTbl 	bean	   	   =	null;
		Session session 			   = 	null;
		try {
			session  				   =	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       		   =	"from MasterBedTbl where bedId='"+Id+"'";
			li                  	   =	(ArrayList) session.createQuery(qry).list(); 
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterBedTbl)it.next();	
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
     * @param Search values in the Bed Table .
     * @return Object[] .
     */
	public Object[] getBedDetailsAudit(String code) {
		
		ArrayList<MasterGroupTbl> li 	=	null;
		Object[] bean = null;
		Session session 				=	null;
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       			=	"select a.bedCode,a.bedName,a.currentStatus,a.nursingCategoryTbl.nursingCategoryAssgnId from MasterBedTbl a where a.bedCode='"+code+"'";
			Query query                 =	session.createQuery(qry); 
			query.uniqueResult();
			 li 						=	(ArrayList)query.list();
			 Iterator it 				=	li.iterator();			 
			 if(it.hasNext()) {
				 bean 					=	(Object[])it.next();	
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
     * @param Checking Duplication of values in the BedActivityAreaAssignmentTbl .
     * @return boolean.
     */
	public ArrayList checkBedToActivityAssignAvailability(BedActivityAreaAssignmentTbl baa) {
		
		ArrayList list 				   =	null;
		Session session 			   =	null;
		try {
			session  				   =	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry                 =	" from  BedActivityAreaAssignmentTbl l where l.masterBedTbl.bedId= '"+baa.getMasterBedTbl().getBedId() +" ' AND  l. masterActivityAreaTbl.activityAreaId != '"+baa.getMasterActivityAreaTbl().getActivityAreaId()+"'";
			list                       = (ArrayList)session.createQuery(qry).list();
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
	
	public String searchBedAssign(BedActivityAreaAssignmentTbl baa) {
		
		ArrayList list 				=	null;
		 String listOfParameters 		=	"";
		 Session session 				=	null;
		try{	
			session 					=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery(" select masterBedTbl.bedId from BedActivityAreaAssignmentTbl where masterDepartmentTbl = ' " +baa.getMasterDepartmentTbl().getDeptId()+" ' AND masterActivityAreaTbl = ' "+baa.getMasterActivityAreaTbl().getActivityAreaId()+" ' AND masterWardTbl ='"+baa.getMasterWardTbl().getWardId()+"'").list();
			if(list.size()>0){
			   for(int i=0;i<list.size();i++){
				   if(i==0)
				       listOfParameters  =	list.get(i).toString();
					else
				        listOfParameters =	listOfParameters+","+list.get(i).toString();  
				   }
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
		return listOfParameters;
	}

	public BedActivityAreaAssignmentTbl getBedToActivityAssignDetails(String bedAssignId) {
		
		ArrayList<BedActivityAreaAssignmentTbl> li =	null;
		BedActivityAreaAssignmentTbl bean 		   =	null;
		Session session 						   = 	null;
		try {
			session  							   =	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       					   =	"from BedActivityAreaAssignmentTbl where bedActivityAreaAssignmentId='"+bedAssignId+"'";
			li                  				   = 	(ArrayList) session.createQuery(qry).list(); 
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(BedActivityAreaAssignmentTbl)it.next();	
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
	
	public ArrayList getBedToActivityAreaDetailsAudit(BedActivityAreaAssignmentTbl vo) {
		
		ArrayList li 						= 	null;			
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
            String qry                     	=  "select  a.masterBedTbl.bedId from  BedActivityAreaAssignmentTbl a where a.masterActivityAreaTbl.activityAreaId = '"+vo.getMasterActivityAreaTbl().getActivityAreaId()+"'";		
			Query query                     =   session.createQuery(qry); 				
			 li 							= 	(ArrayList)query.list();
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
	
	 public void delete(BedActivityAreaAssignmentTbl bean) {
		 
		 Session session 					=	null;
		 try{
			 session 						=	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 Query qry						=	session.createQuery("delete from BedActivityAreaAssignmentTbl where masterDepartmentTbl = ' " +bean.getMasterDepartmentTbl().getDeptId()+" ' AND masterActivityAreaTbl = ' "+bean.getMasterActivityAreaTbl().getActivityAreaId()+" ' AND masterWardTbl ='"+bean.getMasterWardTbl().getWardId()+"'");
			 qry.executeUpdate();
			 session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterBedTbl> screeningList = 	null;
			int size	=	0;
			Session session = null;
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterBedTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.bedCode) like '%"+searchString+"%') or (UPPER(e.bedName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.bedCode "+sortD+"");
						break;
					case 2:
						queryBuf.append(" order by e.bedName "+sortDirection+"");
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
					case 6:
						queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
						break;	
					case 7:
						queryBuf.append(" order by e.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortD+"");
						break;
					default:
						queryBuf.append("order by e.bedId desc ");
						break;
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.bedId) from MasterBedTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.bedCode) like '%"+searchString+"%') or (UPPER(e.bedName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%')");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterBedTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return new EntityWithPageCount(screeningList,size);
	} 
}