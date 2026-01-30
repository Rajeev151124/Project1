package com.cgsl.neura.configuration;



import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.SeGroupAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;


@SuppressWarnings({"unchecked","rawtypes"})
public class ServiceEntityDAO{
	/**
     * @param  checkLocationAvailability into table.
     * @return ArrayList.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(ServiceEntityDAO.class);
	public ArrayList checkLocationAvailability(MasterServiceEntityTbl msq) {
		
		ArrayList list 						=	null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String serviceDesc              =   msq.getServiceEntityDesc().toUpperCase();
			String qry       				= 	" from MasterServiceEntityTbl where serviceEntityCode='"+msq.getServiceEntityCode()+"' or   (UPPER(serviceEntityDesc) = '"+serviceDesc+ "')" ;
			Query queryobj 					= 	session.createQuery(qry);			
			list           					= 	(ArrayList) queryobj.list();
			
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
	/**
     * @param  MasterServiceEntity into table.
     * @return ArrayList.
     */
	public MasterServiceEntityTbl getServiceEntityDetails(MasterServiceEntityTbl bean) {
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean                  			=  (MasterServiceEntityTbl) session.createQuery("from MasterServiceEntityTbl where serviceEntityId="+bean.getServiceEntityId()+"").uniqueResult();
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
	/**
     * @param  MasterServiceEntity into table.
     * @return ArrayList.
     */
	public ArrayList checkServiceEntityAssignedPrevious(String serviceEntityId ) {
		
		ArrayList list 						=   null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	" from SeGroupAssignmentTbl where masterServiceEntityTbl="+serviceEntityId+"" ;
			Query queryobj 					= 	session.createQuery(qry);			
			list           					= 	(ArrayList) queryobj.list();
			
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
	
	public String searchServiceEntityToGroup(SeGroupAssignmentTbl seAssignVo) {	     
		ArrayList<Object> list 						= 	null;
		String listOfParameters 					= 	"";
		Session session 							= 	null;
		try{	
			session 								= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list									=	(ArrayList<Object>)session.createQuery("select l.masterServiceEntityTbl.serviceEntityId from SeGroupAssignmentTbl l where l.masterGroupTbl.groupId="+seAssignVo.getMasterGroupTbl().getGroupId()+"").list();
			if(list.size()>0){
			   for(int i=0;i<list.size();i++){
				   if(i==0){
				       listOfParameters 			= 	list.get(i).toString();
				   }else{
						listOfParameters 			= 	listOfParameters+","+list.get(i).toString();  
				   }
			   }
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
		return listOfParameters;
	}
	
	/**
	 * @param locSeAssignVo
	 * to delete object
	 */
	 public void delete(SeGroupAssignmentTbl seAssignVo) {
		 Session session = null;
		 try{
			 session 								= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 Query qry								=	session.createQuery("delete from SeGroupAssignmentTbl l where l.masterGroupTbl.groupId="+seAssignVo.getMasterGroupTbl().getGroupId()+" ");
			 qry.executeUpdate();
			 session.getTransaction().commit();		
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
	     }	
	}
	
	
	 public ArrayList isSeAssignedToGroupForUpdate(SeGroupAssignmentTbl seAssignVo ) {
			
			
			
			ArrayList list 						=   null;
			Session session 					= 	null;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry 						= 	"from SeGroupAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId='"+seAssignVo.getMasterServiceEntityTbl().getServiceEntityId()+"' and l.masterGroupTbl.groupId!="+seAssignVo.getMasterGroupTbl().getGroupId()+"";
				Query queryobj 					= 	session.createQuery(qry);			
				list           					= 	(ArrayList) queryobj.list();
				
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
	
	
	 /**
	     * @param Search values in the Group Table .
	     * @return MasterGroupTbl Object.
	     */
		public Object[] getServiceEntityDetailsAudit(String code) {
			ArrayList<MasterGroupTbl> li = null;
			Object[] bean = null;
			Session session 					= 	null;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"select a.masterCurrencyTbl.currencyId,a.masterStateTbl.stateId,a.masterCountryTbl.countryId,a.masterLanguageTbl.languageId,a.serviceEntityCode,a.serviceEntityDesc,a.hsno,a.street,a.city,a.pincode,a.phone,a.fax,a.email from MasterServiceEntityTbl a where a.serviceEntityCode='"+code+"'";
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
	
		public ArrayList getGroupSeServiceEntityDetailsAudit(SeGroupAssignmentTbl vo) {
			ArrayList li = null;			
			Session session 					= 	null;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"select a.masterServiceEntityTbl.serviceEntityId from SeGroupAssignmentTbl a where a.masterGroupTbl.groupId ="+vo.getMasterGroupTbl().getGroupId()+"";
				Query query                     =  session.createQuery(qry); 				
				 li 							= 	(ArrayList)query.list();
				session.getTransaction().commit();
			}catch(Exception e) {
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
			     if(session.isOpen()){
			    	 session.close();
			     }
		     }
			return li;
		}
		
		public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterServiceEntityTbl> screeningList = 	null;
			int size	=	0;
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterServiceEntityTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.serviceEntityCode) like '%"+searchString+"%') or (UPPER(e.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterCountryTbl.countryDesc) like '%"+searchString+"%') or (UPPER(e.masterStateTbl.stateDesc) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.serviceEntityCode desc "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.serviceEntityDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by e.masterCountryTbl.countryDesc "+sortDirection+"");
						break;	
					case 4:
						queryBuf.append(" order by e.masterStateTbl.stateDesc "+sortDirection+"");
						break;	
					default:
						queryBuf.append(" order by e.serviceEntityId desc ");
						break;
							
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.serviceEntityId) from MasterServiceEntityTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.serviceEntityCode) like '%"+searchString+"%') or (UPPER(e.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterCountryTbl.countryDesc) like '%"+searchString+"%') or (UPPER(e.masterStateTbl.stateDesc) like '%"+searchString+"%')");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterServiceEntityTbl>) qry.list();
				session.getTransaction().commit();
			}catch(Exception e) {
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