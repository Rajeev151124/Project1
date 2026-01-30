/*
 * Created on Jan 6, 2009
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterMaterialgroupTypeTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;
import com.cgsl.neura.bean.SgLocationAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class MaterialGroupDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MaterialGroupDAO.class);

	/**
     * To Check Material Group  Available with code and description
     * @param bean MasterServiceMaterialGroupTbl
     * @return ArrayList.
     */
	public ArrayList<MasterServiceMaterialGroupTbl> checkAvailableMaterialGroup(MasterServiceMaterialGroupTbl bean) {
		
		ArrayList<MasterServiceMaterialGroupTbl> list 	= 	new ArrayList<MasterServiceMaterialGroupTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String aaDesc 		= 	bean.getServiceMaterialGroupDesc().toUpperCase();
			String qry			=	"";
			if(bean. getServiceMaterialGroupId() != null && bean.getServiceMaterialGroupId() != 0) {
				qry				=	"from MasterServiceMaterialGroupTbl where (UPPER(serviceMaterialGroupDesc)='"+aaDesc+"') and serviceMaterialGroupId !="+bean.getServiceMaterialGroupId()+"";
			} else {
				qry				=	"from MasterServiceMaterialGroupTbl where serviceMaterialGroupCode='"+bean.getServiceMaterialGroupCode()+"' or (UPPER(serviceMaterialGroupDesc)='"+aaDesc+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterServiceMaterialGroupTbl>) objqry.list();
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
     * @param  MasterServiceEntity into table.
     * @return ArrayList.
     */
	public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupEntityDetails(MasterServiceMaterialGroupTbl bean) {
		Session session 		=	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			bean                =	(MasterServiceMaterialGroupTbl) session.createQuery("from MasterServiceMaterialGroupTbl where serviceMaterialGroupId='"+bean.getServiceMaterialGroupId()+"'").uniqueResult();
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
     * To Check Material Group  Available with code and description
     * @param bean MasterServiceMaterialGroupTbl
     * @return ArrayList.
     */
	public ArrayList<MasterMaterialgroupTypeTbl> checkAvailableMaterialGroupType(MasterMaterialgroupTypeTbl bean) {
		
		Session session = null;
		ArrayList<MasterMaterialgroupTypeTbl> list 	= 	new ArrayList<MasterMaterialgroupTypeTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String MaterialTypedesc 	= 	bean.getMasterMaterialgroupDesc().toUpperCase();
			String qry			=	" from MasterMaterialgroupTypeTbl where (UPPER(masterMaterialgroupDesc)='"+MaterialTypedesc+"') ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialgroupTypeTbl>) objqry.list();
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
	 * To get material service Group details from Audit using Material Group code
     * @param Material Group code String .
     * @return Object.
     */
	public Object[] getMaterialGroupDetailsAudit(String materialGroupCode) {
		
		ArrayList list 			=	new ArrayList();
		Object[] bean 			=	null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       	=	"select l.serviceMaterialGroupCode,l.serviceMaterialGroupDesc,l.isStockable from MasterServiceMaterialGroupTbl l where l.serviceMaterialGroupCode='"+materialGroupCode+"'";
			Query objqry        =	session.createQuery(qry);
			objqry.uniqueResult();
			list 				=	(ArrayList)objqry.list();
			Iterator it 		=	list.iterator(); 			 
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
	
	/**
	 * To check whether the material Service Group  is assigned to Location or not
     * @param assignBean SgLocationAssignmentTbl .
     * @return boolean.
     */
	public boolean isMaterialGroupAssignedToLocation(SgLocationAssignmentTbl assignBean) {
		
		boolean isAssign		=	false;
		Session session = null;
		ArrayList<SgLocationAssignmentTbl> list = 	new ArrayList<SgLocationAssignmentTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from SgLocationAssignmentTbl l where l.masterServiceMaterialGroupTbl.serviceMaterialGroupId='"+assignBean.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<SgLocationAssignmentTbl>) objqry.list();
			if(list.size() > 0) {
				isAssign 		= 	true;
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
		return isAssign;
	}
	
	/**
	 * To check whether the material Service Group  is assigned to Location or not
     * @param assignBean SgLocationAssignmentTbl .
     * @return string.
     */
	public String searchMaterialGroupToLocation(SgLocationAssignmentTbl assignBean) {	
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		Session session = null;
		String listOfMaterialGroup 	= 	"";
		try{	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterServiceMaterialGroupTbl.serviceMaterialGroupId from SgLocationAssignmentTbl l where l.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfMaterialGroup	=	list.get(i).toString();
				   } else {
					   listOfMaterialGroup 	= 	listOfMaterialGroup+","+list.get(i).toString();  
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
		return listOfMaterialGroup;
	}
	
	/**
	 * To Search materialGroup assigned for Location
     * @param assignBean LocationSeAssignmentTbl .
     * @return String.
     */
	 public ArrayList isMaterialGroupAssignedToLocationForUpdate(SgLocationAssignmentTbl bean ) {
		 
			ArrayList list 						=   null;
			Session session 					= 	null;
			try {
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry 						= 	"from SgLocationAssignmentTbl l where l.masterServiceMaterialGroupTbl.serviceMaterialGroupId='"+ bean.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()+"' and l.masterLocationTbl.locationId!='"+bean.getMasterLocationTbl().getLocationId()+"'";
				Query queryobj 					= 	session.createQuery(qry);			
				list           					= 	(ArrayList) queryobj.list();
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
	
	 public ArrayList getmaterialGroupToLocationDetailsAudit(SgLocationAssignmentTbl vo) {
		 
			ArrayList li = null;			
			Session session 					= 	null;
			try {
				session = HibernateUtil.getSessionFactory().openSession();		
				session.beginTransaction();
				String qry       				= 	"select a.masterServiceMaterialGroupTbl.serviceMaterialGroupId from SgLocationAssignmentTbl a where a.masterLocationTbl.locationId ='"+vo.getMasterLocationTbl().getLocationId()+"'";
				Query query                     =  session.createQuery(qry); 				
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
		 * @param locSeAssignVo
		 * to delete object
		 */
		 public void delete(SgLocationAssignmentTbl seAssignVo) {
			 Session session = null;
			 try{
				 session = HibernateUtil.getSessionFactory().openSession();
				 session.beginTransaction();
				 Query qry						=	session.createQuery("delete from SgLocationAssignmentTbl l where l.masterLocationTbl.locationId="+seAssignVo.getMasterLocationTbl().getLocationId()+" ");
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
				
				List<MasterServiceMaterialGroupTbl> screeningList = 	null;
				List<MasterServiceMaterialGroupTbl> screeningListSize = 	null;
				Session session = null;
				try{
					boolean firstClause 		= 	true;
					session = HibernateUtil.getSessionFactory().openSession();		
					session.beginTransaction();
					StringBuffer queryBuf  		= 	new StringBuffer("from MasterServiceMaterialGroupTbl e ");
					if(searchString!=null && !searchString.equals("")){
						queryBuf.append(firstClause ? " where " : " and ");
						queryBuf.append(" (UPPER(e.serviceMaterialGroupCode) like '%"+searchString+"%') or (UPPER(e.serviceMaterialGroupDesc) like '%"+searchString+"%')");
						firstClause 		= 	false;
					}
					
					switch(sortColumn) {
						case 1:
							queryBuf.append(" order by e.serviceMaterialGroupCode "+sortDirection+"");
							break;
						case 2:
							queryBuf.append(" order by e.serviceMaterialGroupDesc "+sortDirection+"");
							break;
						case 3:
							queryBuf.append(" order by e.isStockable "+sortDirection+"");
							break;	
					}
					String query			=	queryBuf.toString();
					screeningListSize=session.createQuery(query).list();
					Query qry = session.createQuery(query).setMaxResults(pageSize);
					qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
					screeningList = (List<MasterServiceMaterialGroupTbl>) qry.list();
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


