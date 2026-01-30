package com.cgsl.neura.master;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EquipmentDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
 public class EquipmentDAO  {
	 Utility util = Utility.getInstance();
	 org.apache.log4j.Logger log	=	Logger.getLogger(EquipmentDAO.class);
	 public boolean checkAssetAvailability(EquipmentDetailsTbl bean){
		 
		boolean flag=false;
		Session session 					= 	null;
		ArrayList list						=	new ArrayList();
		try{
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(bean.getEquipmentId() != null && bean.getEquipmentId() != "") {
				list				=	(ArrayList)session.createQuery("from EquipmentDetailsTbl e where equipmentId!='"+bean.getEquipmentId()+"' and (UPPER(equipmentDesc)='"+ bean.getEquipmentDesc().toUpperCase()+"')") .list();
			} else {
				list				=	(ArrayList)session.createQuery("from EquipmentDetailsTbl e where (UPPER(equipmentDesc)='"+bean.getEquipmentDesc()+"')").list();
			}			
			if(list.size()>0) {
		  		flag					=	true;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return flag;
	}
	 
	/**
	 * To get Asset details from Audit using Asset Id
	 * @param assetId
	 * @return
	 */
	public Object[] getAssetDetailsAudit(String assetId) {
		
		ArrayList<EquipmentDetailsTbl> list 	= 	new ArrayList<EquipmentDetailsTbl>();
		Object[] bean 			= 	null;
		try {
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry       	= 	"select e.masterCostCenterTbl.costCenterId,e.masterAbcIndicatorTbl.abcIndicatorId,e.masterEquipmentTypeTbl.equipmentTypeId,e.masterServiceEntityTbl.serviceEntityId,e.masterUomTbl.uomId,e.masterLocationTbl.locationId,e.masterDepartmentTbl.deptId,e.masterActivityAreaTbl.activityAreaId,e.equipmentDesc,e.weight,e.size,e.inventoryNo,e.acquisitionValue,e.acquisitionDate,e.manufacturerBy,e.modelNo,e.warranty,e.fromDate,e.toDate,e.depreciationRates from EquipmentDetailsTbl e where e.equipmentId='"+assetId+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList)objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				 bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return bean;
	} 
	 
	public ArrayList<EquipmentDetailsTbl> search(Date fromDate,Date toDate){
		
		ArrayList<EquipmentDetailsTbl> list=new ArrayList<EquipmentDetailsTbl>();
		Session session 					= 	null;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		try{
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry="from EquipmentDetailsTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.equipmentId desc"; 
			list=(ArrayList<EquipmentDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return list;
	}
	
	public EntityWithPageCount searchAM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<EquipmentDetailsTbl> screeningList = 	null;
		List<EquipmentDetailsTbl> screeningListSize = 	null;
		try{
			boolean firstClause 		= 	true;
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EquipmentDetailsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.equipmentDesc) like '%"+searchString+"%') or (UPPER(e.masterEquipmentTypeTbl.equipmentTypeDesc) like '%"+searchString+"%') or (UPPER(e.manufacturerBy) like '%"+searchString+"%') or (UPPER(e.masterActivityAreaTbl.activityAreaDesc) like '%"+searchString+"%') or (UPPER(e.equipmentId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.equipmentId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.equipmentDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterEquipmentTypeTbl.equipmentTypeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.manufacturerBy "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterActivityAreaTbl.activityAreaDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EquipmentDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}