package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DivisionLocationAssignmentTbl;
import com.cgsl.neura.bean.LocationSeAssignmentTbl;
import com.cgsl.neura.bean.MasterCampLocationTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class LocationDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(LocationDAO.class);
	
	/**
	 * To Check Location Available with code and description
	 * @param bean
	 * @return
	 */
		public boolean  checkAvailableLocation(MasterLocationTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getLocationCode().toUpperCase();
			String description		= 	bean.getLocationDesc().toUpperCase();	
			StringBuffer qry		=   new StringBuffer();
			if(bean.getLocationId()!= null){
                 qry.append(" select locationId from MasterLocationTbl e where ((UPPER(e.locationCode)='"+ code+"') or (UPPER(locationDesc)='"+description+"')) and locationId !="+bean.getLocationId()+"");		
			}else{
			     qry.append("select locationId from MasterLocationTbl e where (UPPER(e.locationCode)='"+ code+"') or (UPPER(e.locationDesc)='"+description+"') ");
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
	public ArrayList<MasterLocationTbl> displayLocation(int locationId)	{
		
		Session session = null;
		ArrayList<MasterLocationTbl> list 	= 	new ArrayList<MasterLocationTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterLocationTbl where locationId='"+locationId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterLocationTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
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
	 * To get Location details from Audit using location code
	 * @param locationCode
	 * @return
	 */
	public Object[] getLocationDetailsAudit(String locationCode) {
		
		ArrayList<MasterLocationTbl> list 	= 	new ArrayList<MasterLocationTbl>();
		Object[] bean 			= 	null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select l.masterCountryTbl.countryId,l.masterStateTbl.stateId,l.masterLanguageTbl.languageId,l.locationCode,l.locationDesc,l.locationNo,l.locationStreet,l.locationCity,l.locationPincode,l.locationPhone,l.locationMobile,l.locationFax,l.locationEmail from MasterLocationTbl l where l.locationCode='"+locationCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList)objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				 bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	// Location to Service Entity Assignment Methods

	/**
	 * To Search Locations assigned for Service Entity
	 * @param assignBean
	 * @return
	 */
	public String searchLocToSeAssign(LocationSeAssignmentTbl assignBean) {	
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfLocations 	= 	"";
		Session session = null;
		try{	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterLocationTbl.locationId from LocationSeAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfLocations	=	list.get(i).toString();
				   } else {
					   listOfLocations 	= 	listOfLocations+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfLocations;
	}

	/**
	 * To delete the Assignment from table
	 * @param assignBean
	 */
	public void deleteLocToSeAssign(LocationSeAssignmentTbl assignBean) {
		
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from LocationSeAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" ");
			objqry.executeUpdate();
			session.getTransaction().commit();		
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	// Division to Location Assignment Methods

	/**
	 * To Search Divisions assigned to Location
	 * @param assignBean
	 * @return
	 */
	public String searchDivToLocAssign(DivisionLocationAssignmentTbl assignBean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfDivisions 	= 	"";
		Session session = null;
		try {	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterDivisionTbl.divisionId from DivisionLocationAssignmentTbl l where l.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfDivisions	= 	list.get(i).toString();
				   } else {
					   listOfDivisions	= 	listOfDivisions+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfDivisions;
	}

	/**
	 * To delete the Assignment from table
	 * @param assignBean
	 */
	public void deleteDivToLocAssign(DivisionLocationAssignmentTbl assignBean) {
		
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from DivisionLocationAssignmentTbl l where l.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+" ");
			objqry.executeUpdate();
			session.getTransaction().commit();		
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterLocationTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterLocationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.locationCode) like '%"+searchString+"%') or (UPPER(e.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStateTbl.stateDesc) like '%"+searchString+"%') or (UPPER(e.masterCountryTbl.countryDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			//String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.locationCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.locationDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterStateTbl.stateDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterCountryTbl.countryDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;
				/*case 8:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");*/
				default:
					queryBuf.append(" order by e.generatedTime desc "+sortDirection+"");
					break;
						
						
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.locationId) from MasterLocationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.locationCode) like '%"+searchString+"%') or (UPPER(e.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStateTbl.stateDesc) like '%"+searchString+"%') or (UPPER(e.masterCountryTbl.countryDesc) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterLocationTbl>) qry.list();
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
	public ArrayList<MasterCampLocationTbl> checkAvailableCampLoc(MasterCampLocationTbl bean) {
	    ArrayList<MasterCampLocationTbl> list = new ArrayList<MasterCampLocationTbl>();
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    try {
	        session.beginTransaction();
	        String campCode = bean.getCampCode() != null ? bean.getCampCode().toUpperCase() : "";
	        String campDescription = bean.getCampDescription() != null ? bean.getCampDescription().toUpperCase() : "";
	        StringBuilder qry = new StringBuilder("from MasterCampLocationTbl e where (UPPER(e.campCode) = :campCode or UPPER(e.campDescription) = :campDescription)");
	        if (bean.getCampId() != null) {
	            qry.append(" and e.campId != :campId");
	        }
	        Query objqry = session.createQuery(qry.toString());
	        objqry.setParameter("campCode", campCode);
	        objqry.setParameter("campDescription", campDescription);
	        if (bean.getCampId() != null) {
	            objqry.setParameter("campId", bean.getCampId());
	        }
	        list = (ArrayList<MasterCampLocationTbl>) objqry.list();
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        session.getTransaction().rollback();
	        log.error(e);
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return list;
	}
public ArrayList<MasterCampLocationTbl> displayCampLoc(int campId)	{
	
	Session session = null;
	ArrayList<MasterCampLocationTbl> list 	=	new ArrayList<MasterCampLocationTbl>();
	try {
		session = HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();	
		String qry 			= 	"from MasterCampLocationTbl e where e.campId='"+campId+"'";
		Query objqry 		= 	session.createQuery(qry);
		list 				=	(ArrayList<MasterCampLocationTbl>) objqry.list();
		session.getTransaction().commit();
	} catch (Exception e) {	
		session.getTransaction().rollback();
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return list;	
}
public EntityWithPageCount searchCampLoc(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Date date) {
	
	List<MasterCampLocationTbl> screeningList = 	null;
	int size	=	0;
	Session session							=	HibernateUtil.getSessionFactory().openSession();
	try{
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("from MasterCampLocationTbl e ");
		
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(firstClause ? " where " : " and ");
			//queryBuf.append(" (UPPER(e.campDescription) like '%"+searchString+"%') or (UPPER(e.campCode) like '%"+searchString+"%') or  (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') ");
			queryBuf.append(" (UPPER(TO_CHAR(e.campId)) like '%" + searchString + "%') " +
	                 "or (UPPER(e.campDescription) like '%" + searchString + "%') " +
	                 "or (UPPER(e.campCode) like '%" + searchString + "%') " +
	                 "or (UPPER(e.generatedBy) like '%" + searchString + "%') " +
	                 "or (UPPER(e.updatedBy) like '%" + searchString + "%') ");
			firstClause 		= 	false;
		}			
		switch(sortColumn) {
			case 1:
				queryBuf.append(" order by e.campId "+sortDirection);
				break;
			case 2:
				queryBuf.append(" order by e.campCode "+sortDirection);
				break;
			case 3:
				queryBuf.append(" order by e.campDescription "+sortDirection);
				break;
			case 4:
				queryBuf.append(" order by e.generatedDate "+sortDirection);
				break;
			case 5:
				queryBuf.append(" order by e.generatedBy "+sortDirection);
				break;		
			case 6:
				queryBuf.append(" order by e.updatedDate "+sortDirection);
				break;
			case 7:
				queryBuf.append(" order by e.updatedBy "+sortDirection);
				break;
			default:
				queryBuf.append(" order by e.campId desc ");
				break;
		}
		
		StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.campId) from MasterCampLocationTbl e ");
		if(searchString!=null && !searchString.equals("")){
			queryBuf1.append(firstClause1 ? " where " : " and ");
			//queryBuf1.append(" (UPPER(e.campDescription) like '%"+searchString+"%') or (UPPER(e.campCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') ");
			queryBuf1.append(" (UPPER(TO_CHAR(e.campId)) like '%" + searchString + "%') " +
	                 "or (UPPER(e.campDescription) like '%" + searchString + "%') " +
	                 "or (UPPER(e.campCode) like '%" + searchString + "%') " +
	                 "or (UPPER(e.generatedBy) like '%" + searchString + "%') " +
	                 "or (UPPER(e.updatedBy) like '%" + searchString + "%') ");
			firstClause1 		= 	false;
		}
		
		Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
		if(listSize != null){
			size	=	listSize.intValue();
		}
		String query	=	queryBuf.toString();
		Query qry		=	session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList 	= 	(List<MasterCampLocationTbl>) qry.list();
		session.getTransaction().commit();
	}catch(Exception e){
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