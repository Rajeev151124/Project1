
package com.cgsl.neura.configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MovementTypeAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class MovementTypeDAO {
	/**
     * @param  checkMovementTypeAvailability into table.
     * @return ArrayList.
     */
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(MovementTypeDAO.class);
	
	public boolean checkAvailability(MasterMovementTypeTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getMovementTypeCode().toUpperCase();
			String description		= 	bean.getMovementTypeDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getMovementTypeId()!= null){
                 qry.append(" select movementTypeId from MasterMovementTypeTbl e where ((UPPER(e.movementTypeCode)='"+ code+"') or (UPPER(e.movementTypeDesc)='"+description+"')) and e.movementTypeId !="+bean.getMovementTypeId()+" ");		
			}else{
			     qry.append(" select movementTypeId from MasterMovementTypeTbl e where (UPPER(e.movementTypeCode)='"+ code+"') or (UPPER(e.movementTypeDesc)='"+description+"') ");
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
	/**
     * @param getting movement Type Details from movement Type ID.
     * @return MasterMovementTypeTbl.
     */
	public MasterMovementTypeTbl getMasterMovementTypeDetails(String id) {
		ArrayList<MasterMovementTypeTbl> li =	null;
		MasterMovementTypeTbl bean = null;
		Session session 					=	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				=	"from MasterMovementTypeTbl where movementTypeId='"+id+"'";
			li                  			=	(ArrayList) session.createQuery(qry).list(); 
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterMovementTypeTbl)it.next();	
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
     * @param Search values in the MasterMovementTypeTbl .
     * @return MasterMovementTypeTbl Object.
     */
	public Object[] getMovementTypeDetailsAudit(String code) {
		ArrayList<MasterGroupTbl> li = null;
		Object[] bean = null;
		Session session 					=	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       				=	"select a.movementTypeCode,a.movementTypeDesc,a.blocked from MasterMovementTypeTbl a where a.movementTypeCode='"+code+"'";
			Query query                     =	session.createQuery(qry); 
			query.uniqueResult();
			 li 							=	(ArrayList)query.list();
			 Iterator it 					=	li.iterator();			 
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
     * @param check movement Type assign Availability .
     * @return ArrayList.
     */
	public ArrayList checkMovementTypeAssignAvailability(MovementTypeAssignmentTbl bean) {
		ArrayList list 				  	   =	null;
		Session session 			  	   =	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry                     =	" from  MovementTypeAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId= '"+bean.getMasterServiceEntityTbl().getServiceEntityId()+" ' AND  l. masterMovementTypeTbl.movementTypeId = '"+bean.getMasterMovementTypeTbl().getMovementTypeId()+"'";
			list                           =	(ArrayList)session.createQuery(qry).list();
			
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
	
	/**
     * @param getting movement Type Details from movement Type Assign from Id .
     * @return ArrayList.
     */
	public MovementTypeAssignmentTbl getMasterMovementTypeAssignDetails(String id) {
		ArrayList<MovementTypeAssignmentTbl> li =	null;
		MovementTypeAssignmentTbl bean = null;
		Session session 						=	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       					=	"from MovementTypeAssignmentTbl where movementTypeAssignmentId='"+id+"'";
			li                  			    =	(ArrayList) session.createQuery(qry).list(); 
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MovementTypeAssignmentTbl)it.next();	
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
     * @param getting movement Type Assignment Audit.
     * @return ArrayList.
     */
	public ArrayList getMovementTypeAssignDetailsAudit(MovementTypeAssignmentTbl vo) {
		ArrayList li 						= 	null;			
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
            String qry                     	=  "select  a.masterMovementTypeTbl.movementTypeId from  MovementTypeAssignmentTbl a where a.masterServiceEntityTbl.serviceEntityId = '"+vo.getMasterServiceEntityTbl().getServiceEntityId()+"'";		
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
	/**
     * @param check movement Type assign Availability .
     * @return ArrayList.
     */
	public ArrayList checkMovementAssignAvailability(MovementTypeAssignmentTbl bean) {
		ArrayList list 				   	  =	null;
		Session session 			  	  =	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry                    =	" FROM  MovementTypeAssignmentTbl  where masterServiceEntityTbl= '"+bean.getMasterServiceEntityTbl().getServiceEntityId() +" ' AND  masterMovementTypeTbl='"+bean.getMasterMovementTypeTbl().getMovementTypeId()+"'";
			list                          =	(ArrayList)session.createQuery(qry).list();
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
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterMovementTypeTbl> screeningList = 	null;
		List screeningListSize 			= 	null;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterMovementTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.movementTypeCode) like '%"+searchString+"%') or (UPPER(e.movementTypeDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.movementTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.movementTypeDesc "+sortDirection+"");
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
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.movementTypeId) from MasterMovementTypeTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			screeningListSize=session.createQuery(query).list();
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterMovementTypeTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	
	public EntityWithPageCount searchMTAssign(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MovementTypeAssignmentTbl> screeningList = 	null;
		List<MovementTypeAssignmentTbl> screeningListSize = 	null;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MovementTypeAssignmentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterMovementTypeTbl.movementTypeCode) like '%"+searchString+"%') or (UPPER(e.masterMovementTypeTbl.movementTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityCode) like '%"+searchString+"%') or (UPPER(e.masterAccountKeyTbl.accountKeyCode) like '%"+searchString+"%') or (UPPER(e.masterAccountKeyTbl.accountKeyDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.movementTypeAssignmentId) from MovementTypeAssignmentTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningListSize=session.createQuery(query).list();
			screeningList = (List<MovementTypeAssignmentTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}
