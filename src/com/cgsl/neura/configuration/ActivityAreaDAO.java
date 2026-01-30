package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ActivityAreaWardAssignmentTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class ActivityAreaDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ActivityAreaDAO.class);

	/**
	 * To Check Activity Area Available with code and description
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterActivityAreaTbl> checkAvailableActivityArea(MasterActivityAreaTbl bean) {
		
		ArrayList<MasterActivityAreaTbl> list 	= 	new ArrayList<MasterActivityAreaTbl>();
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String aaDesc 		= 	bean.getActivityAreaDesc().toUpperCase();
			String qry			=	"";
			if(bean.getActivityAreaId() != null && bean.getActivityAreaId() != 0) {
				qry				=	"from MasterActivityAreaTbl where (UPPER(activityAreaDesc)='"+aaDesc+"') and activityAreaId !="+bean.getActivityAreaId()+"";
			} else {
				qry				=	"from MasterActivityAreaTbl where activityAreaCode='"+bean.getActivityAreaCode()+"' or (UPPER(activityAreaDesc)='"+aaDesc+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterActivityAreaTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To Display ActivityArea based on activityAreaId
	 * @param activityAreaId
	 * @return
	 */
	public ArrayList<MasterActivityAreaTbl> displayActivityArea(int activityAreaId)	{
		
		ArrayList<MasterActivityAreaTbl> list 	=	new ArrayList<MasterActivityAreaTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterActivityAreaTbl where activityAreaId='"+activityAreaId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterActivityAreaTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}

	/**
	 * To get ActivityArea details from Audit using Activity Area code
	 * @param activityAreaCode
	 * @return
	 */
	public Object[] getActivityAreaDetailsAudit(String activityAreaCode) {
		
		ArrayList<MasterActivityAreaTbl> list 	= null;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		Object[] bean 			= 	null;
		try {
			session.beginTransaction();
			String qry       	= 	"select a.activityAreaCode,a.activityAreaDesc,a.flag from MasterActivityAreaTbl a where a.activityAreaCode='"+activityAreaCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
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
	
	// Activity Area to Ward Assignment Methods

	/**
	 * To check whether the Activity Area is assigned to Ward or not
	 * @param assignBean
	 * @return
	 */
	public boolean isAaAssignedToWard(ActivityAreaWardAssignmentTbl assignBean) {
		
		boolean isAssign		=	false;
		ArrayList<ActivityAreaWardAssignmentTbl> list 	= 	new ArrayList<ActivityAreaWardAssignmentTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from ActivityAreaWardAssignmentTbl a where a.masterActivityAreaTbl.activityAreaId="+assignBean.getMasterActivityAreaTbl().getActivityAreaId()+"";
			Query objqry	 	= 	session.createQuery(qry);
			list 				=	(ArrayList<ActivityAreaWardAssignmentTbl>) objqry.list();
			if(list.size()>0){
				isAssign 		= 	true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return isAssign;
	}
	/**
	 * To check whether the Activity Area is assigned to Ward or not
	 * @param assignBean
	 * @return
	 */
	public boolean isWardAssignToOtherAa(ActivityAreaWardAssignmentTbl bean) {
		
		boolean isAssign		=	true;
		ArrayList<ActivityAreaWardAssignmentTbl> list 	= 	new ArrayList<ActivityAreaWardAssignmentTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from ActivityAreaWardAssignmentTbl a where a.masterServiceEntityTbl.serviceEntityId!="+bean.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterLocationTbl.locationId!="+bean.getMasterLocationTbl().getLocationId()+" and a.masterDivisionTbl.divisionId!="+bean.getMasterDivisionTbl().getDivisionId()+" and a.masterDepartmentTbl.deptId!="+bean.getMasterDepartmentTbl().getDeptId()+" and a.masterWardTbl.wardId!="+bean.getMasterWardTbl().getWardId()+" and a.masterActivityAreaTbl.activityAreaId="+bean.getMasterActivityAreaTbl().getActivityAreaId()+"";
			Query objqry	 	= 	session.createQuery(qry);
			list 				=	(ArrayList<ActivityAreaWardAssignmentTbl>) objqry.list();
			if(list.size()>0){
				isAssign 		= 	false;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			log.error(e);
			session.getTransaction().rollback();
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
	public String searchAaToWardAssign(ActivityAreaWardAssignmentTbl assignBean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		String listOfActivityAreas = 	"";
		try {	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select a.masterActivityAreaTbl.activityAreaId from ActivityAreaWardAssignmentTbl a where a.masterServiceEntityTbl.serviceEntityId = "+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+" and a.masterDivisionTbl.divisionId = "+assignBean.getMasterDivisionTbl().getDivisionId()+" and a.masterDepartmentTbl.deptId="+assignBean.getMasterDepartmentTbl().getDeptId()+" and a.masterWardTbl.wardId="+assignBean.getMasterWardTbl().getWardId()+"").list();
			if(list!=null && list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0){
						listOfActivityAreas	= 	list.get(i).toString();
					} else {
						listOfActivityAreas = 	listOfActivityAreas+","+list.get(i).toString();  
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
		return listOfActivityAreas;
	}
	
	/**
	 * To delete the Assignment from table
	 * @param assignBean
	 */
	public void deleteAaToWardAssign(ActivityAreaWardAssignmentTbl assignBean) {
		
		Session session 		= 	null;
		try {
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from ActivityAreaWardAssignmentTbl a where a.masterServiceEntityTbl.serviceEntityId = "+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+" and a.masterDivisionTbl.divisionId = "+assignBean.getMasterDivisionTbl().getDivisionId()+" and a.masterDepartmentTbl.deptId="+assignBean.getMasterDepartmentTbl().getDeptId()+" and a.masterWardTbl.wardId="+assignBean.getMasterWardTbl().getWardId()+"");
			qry.executeUpdate();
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
		
		List<MasterActivityAreaTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterActivityAreaTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.activityAreaCode) like '%"+searchString+"%') or (UPPER(e.activityAreaDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.activityAreaCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.activityAreaDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.activityAreaId desc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.activityAreaId) from MasterActivityAreaTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.activityAreaCode) like '%"+searchString+"%') or (UPPER(e.activityAreaDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterActivityAreaTbl>) qry.list();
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
	
}