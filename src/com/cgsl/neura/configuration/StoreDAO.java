
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterDeptDocWardTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.StoreAssignmentTbl;
import com.cgsl.neura.bean.StoreUserAssignTbl;
import com.cgsl.neura.bean.WardDeptAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class StoreDAO {
	Iterator it								=	null;
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(StoreDAO.class);
	
	/**
	 * To check store details with store code and description  
     * @param code object .
     * @return boolean.
     */
	public boolean checkAvailability(MasterStoreTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getStoreCode().toUpperCase();
			String description		= 	bean.getStoreDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getStoreId()!= null){
                 qry.append(" select storeId from MasterStoreTbl e where ((UPPER(e.storeCode)='"+ code+"') or (UPPER(e.storeDesc)='"+description+"')) and e.storeId !="+bean.getStoreId()+" ");		
			}else{
			     qry.append("select storeId from MasterStoreTbl e where (UPPER(e.storeCode)='"+ code+"') or (UPPER(e.storeDesc)='"+description+"') ");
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
	 * To get store details with store id  
     * @param code object .
     * @return MasterStoreTbl.
     */
	public MasterStoreTbl getStoreDetails(MasterStoreTbl vo){
		
		Session session 					= 	null;
		try{
			session 						= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			vo=(MasterStoreTbl)session.createQuery("from MasterStoreTbl m where m.storeId="+vo.getStoreId()+"").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return vo;
	}
	/**
	 * To check ward details with store id  
     * @param code object .
     * @return boolean.
     */
	public boolean checkWardAvailability(Integer id){
		
		boolean flag 						= 	false;
		  ArrayList list					=	new ArrayList();
		  Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();	
			  list							=	(ArrayList)session.createQuery("from MasterWardTbl s where s.wardId="+id+"").list();					 
			  if(list.size()!=0){
				flag				=	true;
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
	/**
	 * To get Department details from Audit using department code
     * @param code String .
     * @return Object.
     */
	public Object[] getStoreDetailsAudit(String code) {
		
		ArrayList<MasterStoreTbl> li 		= 	null;
		Object[] bean 						= 	null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select s.masterStateTbl.stateId,s.masterTitleTbl.titleId,s.masterCountryTbl.countryId,"+
												"s.masterLanguageTbl.languageId,s.storeCode,s.storeDesc,s.storePrefix,s.licenseNo,s.name,s.streetNo,"+
												" s.postalCode,s.city,s.companyPostalCode,s.telephone,s.telExtension,s.mobile,s.fax,"+
												" s.email,s.faxExtension,s.poBox,s.centeralStore,s.isAssign,s.storeFlag "+
												" from MasterStoreTbl s where s.storeCode='"+code+"'";
			Query query         			= 	session.createQuery(qry);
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
	/**
	 * To check store details with store id for same desc of store
     * @param code object .
     * @return boolean.
     */
	public boolean checkUpdateStatus(MasterStoreTbl storeVo){
		
		boolean flag						=	false;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			session.beginTransaction();
			ArrayList list					= 	(ArrayList)session.createQuery("from MasterStoreTbl m where (UPPER(m.storeDesc)='"+storeVo.getStoreDesc()+"') and m.storeId!="+storeVo.getStoreId()+"").list();
			if(list.size()>0){
				flag						=	true;			 
			}else{
				flag						=	false;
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
	/*STORE ASSIGNMENT TO LOCATION METHODS*/
	/**
	 * To check store details with location id for same assignment records
     * @param code object .
     * @return boolean.
     */
	public boolean checkRecordAvailability(StoreAssignmentTbl paramVO ) {
		 
		 ArrayList list 					= 	null;
		 Session session					= 	null;
		 boolean isexist					=	false;
		 try {
			  session						= 	HibernateUtil.getSessionFactory().openSession();
			  session.beginTransaction();	
			  list							=	(ArrayList)session.createQuery("from StoreAssignmentTbl s where s.masterLocationTbl.locationId="+paramVO.getMasterLocationTbl().getLocationId()+"").list();
			  if(list.size()>0){
				 isexist					=	true;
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
		return isexist;
	}
	
	/**
	 * To check store is central store or not
     * @param code object .
     * @return boolean.
     */
	public boolean checkCentralStore(MasterStoreTbl store ) {
		 
		 ArrayList list 					= 	null;
		 Session session					= 	null;
		 boolean isCS						=	false;
		 try {
			  session						= 	HibernateUtil.getSessionFactory().openSession();
			  session.beginTransaction();	
			  list							=	(ArrayList)session.createQuery("from MasterStoreTbl s where s.storeId="+store.getStoreId()+" and s.centeralStore=1").list();
			  if(list.size()>0){
				  isCS					=	true;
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
		return isCS;
	}
	/**
	 * To update store details with assignFalg for location
     * @param code object .
     * @return 
     */
	public void updateStoreStatus(MasterStoreTbl StoreVo) {
		
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			Query ss             			=   session.createQuery("update MasterStoreTbl s set s.isAssign=1 where s.storeId="+StoreVo.getStoreId()+"");
			ss.executeUpdate();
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
	/**
	 * To search store details with location id 
     * @param code object .
     * @return String.
     */
	public String searchAssignedStores(StoreAssignmentTbl storeAssignVo) {
	   	
		ArrayList list 						= 	null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		String listOfParameters				= 	"";
		try{	
			session.beginTransaction();	
			list 							= 	(ArrayList)session.createQuery("select s.masterStoreTbl.storeId from StoreAssignmentTbl s where s.masterLocationTbl.locationId='"+storeAssignVo.getMasterLocationTbl().getLocationId()+"'").list();
			 if(list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0)
						listOfParameters 	= 	list.get(i).toString();
					 else
						listOfParameters 	= 	listOfParameters+","+list.get(i).toString();  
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
	 * To delete store details with location
     * @param code object .
     * @return 
     */
	public void delete(StoreAssignmentTbl storeAssignVo) {
		
		Session session 					= 	null;
		try{
			session 						= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query qry						=	session.createQuery(" delete from StoreAssignmentTbl s where s.masterLocationTbl.locationId='"+storeAssignVo.getMasterLocationTbl().getLocationId()+"'");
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
	/**
	 * To get store id from StoreAssignmentTbl details with location   
     * @param code object .
     * @return list.
     */
	 public ArrayList getLoctoStoreDetailsAudit(StoreAssignmentTbl vo) {
			ArrayList li = null;			
			Session session 				= 	null;
			try {
				session  					=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       			= 	"select a.masterStoreTbl.storeId from StoreAssignmentTbl a where a.masterLocationTbl.locationId ="+vo.getMasterLocationTbl().getLocationId()+"";
				Query query                 =  session.createQuery(qry); 				
				 li 						= 	(ArrayList)query.list();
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
	/*Ward to department assignment methods*/
	/**
	 * To check ward details with department id for same assignment records
     * @param code object .
     * @return boolean.
     */
	public boolean checkWardAssignAvailability(WardDeptAssignmentTbl wardAssignVO ) {
		
		ArrayList list						= 	null;
		Session session						=	null;
		boolean isexist						=	true;
		try {
			session				 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list							=	(ArrayList)session.createQuery("from  WardDeptAssignmentTbl w where w.masterDepartmentTbl.deptId="+wardAssignVO.getMasterDepartmentTbl().getDeptId()+"").list();
			if(list.size()>0)
				isexist						=	false;
				session.getTransaction().commit();  
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return isexist;
	}
	/**
	 * To check ward details with department id for same assignment records
     * @param code object .
     * @return boolean.
     */
	public boolean checkWardFlag(int wardId,int deptID) {
		
		ArrayList list						= 	null;
		Session session						=	null;
		boolean isexist						=	true;
		try {
			session				 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list							=	(ArrayList)session.createQuery("from  WardDeptAssignmentTbl w where w.masterWardTbl.wardId="+wardId+"  and w.masterDepartmentTbl.deptId="+deptID+"").list();
			if(list.size()>0)
				isexist						=	false;
				session.getTransaction().commit();  
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return isexist;
	}
	/**
	 * To check ward details with department id for same assignment records
     * @param code object .
     * @return boolean.
     */
	public boolean checkUpdateAvailability(WardDeptAssignmentTbl bean ) {
		
		ArrayList list						= 	null;
		Session session						=	null;
		boolean isexist						=	true;
		try {
			session				 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list							=	(ArrayList)session.createQuery("from  WardDeptAssignmentTbl w where w.masterWardTbl.wardId="+bean.getMasterWardTbl().getWardId()+" and w.masterDepartmentTbl.deptId!="+bean.getMasterDepartmentTbl().getDeptId()+"").list();
			if(list.size()>0)
				isexist						=	false;
				session.getTransaction().commit();  
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return isexist;
	}
	/**
	 * To search ward details with department id 
     * @param code object .
     * @return String.
     */
	public String searchWardAssignment(WardDeptAssignmentTbl wardAssignVo) {
	   	
		ArrayList list 						= 	null;
		String listOfParameters				= 	"";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			session.beginTransaction();	
			list 							= 	(ArrayList)session.createQuery("select  w.masterDepartmentTbl.deptId from WardDeptAssignmentTbl w where w.masterWardTbl.wardId="+wardAssignVo.getMasterWardTbl().getWardId()+"").list();
			 if(list!=null && list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0)
						listOfParameters 	= 	list.get(i).toString();
					 else
						listOfParameters 	= 	listOfParameters+","+list.get(i).toString();  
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
	 * To delete ward details with department
     * @param code object .
     * @return 
     */
	public void deleteWardAssignment(WardDeptAssignmentTbl wardAssignVo) {
		
		Session session 					= 	null;
		try{
			session 						= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query qry						=	session.createQuery(" delete from WardDeptAssignmentTbl w where w.masterWardTbl.wardId='"+wardAssignVo.getMasterWardTbl().getWardId()+"'");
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
	/**
	 * To get wardId id from WardDeptAssignmentTbl details with department   
     * @param code object .
     * @return list.
     */
	public ArrayList getDepttoWardDetailsAudit(WardDeptAssignmentTbl vo) {
		ArrayList li = null;			
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.masterDepartmentTbl.deptId from WardDeptAssignmentTbl a where a.masterWardTbl.wardId ='"+vo.getMasterWardTbl().getWardId()+"'";
			Query query                     =  	session.createQuery(qry); 				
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
	
	// Employee to Ward Assignment Methods

	/**
	 * To check whether the Ward is assigned to Employee or not
	 * @param assignBean
	 * @return
	 */
	public boolean isWardAssignedToEmp(MasterDeptDocWardTbl assignBean) {
		
		boolean isAssign		=	false;
		ArrayList<MasterDeptDocWardTbl> list 	= 	new ArrayList<MasterDeptDocWardTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterDeptDocWardTbl a where  a.empDetailsTbl.employeeId="+assignBean.getEmpDetailsTbl().getEmployeeId()+"";
			Query objqry	 	= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDeptDocWardTbl>) objqry.list();
			if(list.size()>0){
				isAssign 		= 	true;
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
		return isAssign;
	}

	/**
	 * To Search Activity Areas assigned to Ward
	 * @param assignBean
	 * @return
	 */
	public String searchEmployeeToWardAssign(MasterDeptDocWardTbl assignBean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfWards 		= 	"";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select a.masterWardTbl.wardId from MasterDeptDocWardTbl a where a.empDetailsTbl.employeeId="+assignBean.getEmpDetailsTbl().getEmployeeId()+" and a.masterDepartmentTbl.deptId="+assignBean.getMasterDepartmentTbl().getDeptId()+"").list();
			if(list!=null && list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0){
						listOfWards	= 	list.get(i).toString();
					} else {
						listOfWards = 	listOfWards+","+list.get(i).toString();  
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
		return listOfWards;
	}
	
	/**
	 * To delete the Assignment from table
	 * @param assignBean
	 */
	public void deleteEmployeeToWardAssign(MasterDeptDocWardTbl assignBean) {
		
		Session session 		= 	null;
		try {
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from MasterDeptDocWardTbl a where a.empDetailsTbl.employeeId="+assignBean.getEmpDetailsTbl().getEmployeeId()+" and a.masterDepartmentTbl.deptId="+assignBean.getMasterDepartmentTbl().getDeptId()+" ");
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
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterStoreTbl> screeningList = 	null;
		int size	=	0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterStoreTbl e ");
			if(searchString!=null && !searchString.equals("")){
				byte serachStr = 100;
				if(searchString.equalsIgnoreCase("false")) {
					serachStr = 0;
				}else if(searchString.equalsIgnoreCase("true")) {
					serachStr = 1;
				}
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.storeCode) like '%"+searchString+"%') or (UPPER(e.storeDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or e.centeralStore='"+serachStr+"' or e.isAssign='"+serachStr+"' ");
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.storeCode "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.storeDesc "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.centeralStore "+sortD+"");
					break;	
				case 4:
					queryBuf.append(" order by e.isAssign "+sortD+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortD+"");
					break;	
				case 6:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;			
				case 8:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
					break;					
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.storeId) from MasterStoreTbl e ");
			if(searchString!=null && !searchString.equals("")){
				byte serachStr = 100;
				if(searchString.equalsIgnoreCase("false")) {
					serachStr = 0;
				}else if(searchString.equalsIgnoreCase("true")) {
					serachStr = 1;
				}
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.storeCode) like '%"+searchString+"%') or (UPPER(e.storeDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or e.centeralStore='"+serachStr+"' or e.isAssign='"+serachStr+"'");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterStoreTbl>) qry.list();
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
	public int updateStoreUser(Integer userId,Integer storeId){
		int row	=	0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();					
			Query query = session.createQuery("update UserProfilesTbl e set e.masterStoreTbl.storeId = :StoreId where e.userId = :UserId");	
			
			query.setParameter("StoreId", storeId);
			query.setParameter("UserId", userId);
			
			row=query.executeUpdate();
			session.getTransaction().commit();	
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return row;
	}
	//added by saipriya for save update and search assign user store
	public boolean checkAvailability1(StoreUserAssignTbl paramVO ) {
		 
		 ArrayList list 					= 	new ArrayList();
		 Session session					= 	null;
		 boolean isexist					=	false;
		 try {
			  session						= 	HibernateUtil.getSessionFactory().openSession();
			  session.beginTransaction();	
			  list							=	(ArrayList)session.createQuery("from StoreUserAssignTbl s where s.userProfilesTbl.userId='"+paramVO.getUserProfilesTbl().getUserId()+"' and s.masterStoreTbl.storeId='"+paramVO.getMasterStoreTbl().getStoreId()+"'").list();
			  if(list.size()>0){
				 isexist					=	true;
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
		return isexist;
	}
public void deleteStoreToUserAssign(StoreUserAssignTbl assignBean) {
	
	Session session  			=	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		Query objqry		=	session.createQuery("delete from StoreUserAssignTbl l where l.userProfilesTbl.userId="+assignBean.getUserProfilesTbl().getUserId()+" ");
		objqry.executeUpdate();
		session.getTransaction().commit();		
	} catch(Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}	
}
public String searchStoreToUserAssign(StoreUserAssignTbl assignBean) {	
	
	ArrayList<Object> list 	= 	new ArrayList<Object>();
	String listOfParamVec 	= 	"";
	Session session  		=	HibernateUtil.getSessionFactory().openSession();
	try{	
		session.beginTransaction();
		list				=	(ArrayList<Object>)session.createQuery("select l.masterStoreTbl.storeId from StoreUserAssignTbl l where l.userProfilesTbl.userId="+assignBean.getUserProfilesTbl().getUserId()+"").list();
		if(list.size() > 0) {
		   for(int i=0;i<list.size();i++) {
			   if(i == 0) {
				   listOfParamVec	=	list.get(i).toString();
			   } else {
				   listOfParamVec 	= 	listOfParamVec+","+list.get(i).toString();  
			   }
		   }
		}	
		session.getTransaction().commit(); 
	} catch (Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return listOfParamVec;
}
//end
}