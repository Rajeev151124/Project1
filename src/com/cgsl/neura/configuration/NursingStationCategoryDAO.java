package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterBuildingTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class NursingStationCategoryDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(NursingStationCategoryDAO.class);
	public boolean getSaveValidation(NursingCategoryAssgnTbl bean) {	
		
	  	boolean flag				          =			false;
	  	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	  try{	  			  
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from NursingCategoryAssgnTbl a where a.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and a.masterLocationTbl.locationId='"+bean.getMasterLocationTbl().getLocationId()+"' and a.masterBuildingTbl.buildingId='"+bean.getMasterBuildingTbl().getBuildingId()+"' and a.masterFloorTbl.floorId='"+bean.getMasterFloorTbl().getFloorId()+"' and a.masterNursingStationTbl.nursingStationId='"+bean.getMasterNursingStationTbl().getNursingStationId()+"' and a.masterRateTypeTbl.rateTypeId='"+bean.getMasterRateTypeTbl().getRateTypeId()+"'").list();
		      if(list.size()>0) {
			  flag						      =			false; 		
		      }else{
			  flag=true;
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
		
		List<NursingCategoryAssgnTbl> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from NursingCategoryAssgnTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterBuildingTbl.buildingDesc) like '%"+searchString+"%') or (UPPER(e.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterBuildingTbl.buildingDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterFloorTbl.floorDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.nursingCategoryAssgnId) from NursingCategoryAssgnTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterBuildingTbl.buildingDesc) like '%"+searchString+"%') or (UPPER(e.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')");
				firstClause1		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<NursingCategoryAssgnTbl>) qry.list();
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
		
		ArrayList<MasterBuildingTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {					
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