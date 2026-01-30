package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ConditionRecordsPurchaseTbl;
import com.cgsl.neura.bean.ConditionRecordsServiceTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"rawtypes","unchecked"})
public class PricingProcedureDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PricingProcedureDAO.class);
	
	// Price Conditions

	/**
     * To Check Price Conditions Available for service
     * @param bean ConditionRecordsServiceTbl
     * @return ArrayList.
     */
	public ArrayList<ConditionRecordsServiceTbl> checkAvailablePriceConditions(ConditionRecordsServiceTbl bean) {
		
		ArrayList<ConditionRecordsServiceTbl> list 	= 	new ArrayList<ConditionRecordsServiceTbl>();
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry			=	"";
			if(bean.getMasterServiceMaterialGroupTbl()!=null && bean.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()!=1014){
				qry					=	"from ConditionRecordsServiceTbl where masterPricingTypeTbl.pricingTypeId="+bean.getMasterPricingTypeTbl().getPricingTypeId()+" and masterPayerPlanTbl.payerPlanId="+bean.getMasterPayerPlanTbl().getPayerPlanId()+" and masterConditionTypesTbl.conditionTypesId="+bean.getMasterConditionTypesTbl().getConditionTypesId()+" and masterMaterialServiceHeaderTbl.materialServiceId="+bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()+"";
			}else{
				qry					=	"from ConditionRecordsServiceTbl where masterPricingTypeTbl.pricingTypeId="+bean.getMasterPricingTypeTbl().getPricingTypeId()+" and masterPayerPlanTbl.payerPlanId="+bean.getMasterPayerPlanTbl().getPayerPlanId()+" and masterConditionTypesTbl.conditionTypesId="+bean.getMasterConditionTypesTbl().getConditionTypesId()+" and masterMaterialServiceHeaderTbl.materialServiceId="+bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()+" and masterCategoryTbl.categoryId="+bean.getMasterCategoryTbl().getCategoryId()+"";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<ConditionRecordsServiceTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
     * To Display ConditionTypes based on serviceId,payerPlanId,serviceGroupId
     * @param conditionTypeId integer
     * @return ArrayList.
     */
	public ArrayList<ConditionRecordsServiceTbl> displayPriceConditions(int serviceId,int payerPlanId,int serviceGroupId,int categoryId)	{
		
		ArrayList<ConditionRecordsServiceTbl> list 	=	new ArrayList<ConditionRecordsServiceTbl>();
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId="+serviceId+" and masterPayerPlanTbl.payerPlanId="+payerPlanId+" and masterServiceMaterialGroupTbl.serviceMaterialGroupId="+serviceGroupId+"";
			if(categoryId!=0){
				qry				=	qry+" and masterCategoryTbl.categoryId="+categoryId+"";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<ConditionRecordsServiceTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
     * To Check Price Conditions Available for service
     * @param bean ConditionRecordsServiceTbl
     * @return ArrayList.
     */
	public ArrayList<ConditionRecordsServiceTbl> checkAvailablePriceConditionsForUpdate(ConditionRecordsServiceTbl bean) {
		
		ArrayList<ConditionRecordsServiceTbl> list 	= 	new ArrayList<ConditionRecordsServiceTbl>();
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry			=	"";
			if(bean.getMasterServiceMaterialGroupTbl()!=null && bean.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()!=1014){
				qry			=	"from ConditionRecordsServiceTbl where masterPricingTypeTbl.pricingTypeId="+bean.getMasterPricingTypeTbl().getPricingTypeId()+" and masterPayerPlanTbl.payerPlanId="+bean.getMasterPayerPlanTbl().getPayerPlanId()+" and masterMaterialServiceHeaderTbl.materialServiceId="+bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()+" and masterConditionTypesTbl.conditionTypesId="+bean.getMasterConditionTypesTbl().getConditionTypesId()+" and conditionRecordsServiceId !="+bean.getConditionRecordsServiceId()+"";
			}else{
				qry			=	"from ConditionRecordsServiceTbl where masterPricingTypeTbl.pricingTypeId="+bean.getMasterPricingTypeTbl().getPricingTypeId()+" and masterPayerPlanTbl.payerPlanId="+bean.getMasterPayerPlanTbl().getPayerPlanId()+" and masterMaterialServiceHeaderTbl.materialServiceId="+bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()+" and masterConditionTypesTbl.conditionTypesId="+bean.getMasterConditionTypesTbl().getConditionTypesId()+" and masterCategoryTbl.categoryId="+bean.getMasterCategoryTbl().getCategoryId()+" and conditionRecordsServiceId !="+bean.getConditionRecordsServiceId()+"";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<ConditionRecordsServiceTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * To get PriceConditions details from Audit using service Id
	 * @param serviceId
	 * @return
	 */
	public Object[] getPriceConditionsDetailsAudit(int serviceId) {
		
		ArrayList<ConditionRecordsServiceTbl> list 	= 	null;
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		Object[] bean 								= 	null;
		try {
			session.beginTransaction();
			String qry       	= 	"select masterMaterialServiceHeaderTbl.materialServiceId,masterAccountKeyTbl.accountKeyId,masterServiceMaterialGroupTbl.serviceMaterialGroupId,masterPricingTypeTbl.pricingTypeId,masterDepartmentTbl.deptId,masterConditionTypesTbl.conditionTypesId,masterPayerPlanTbl.payerPlanId,masterCategoryTbl.categoryId,CFrom,CTo,price,rate,rateAmount,minAmount,baseAmount from ConditionRecordsServiceTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+serviceId+"' group by masterMaterialServiceHeaderTbl.materialServiceId";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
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
		return bean;
	}
	//Purchase Conditions
	
	/**
	 * author Anil Kumar.T
	 * @param bean
	 * @return list
	 */
	public ArrayList<ConditionRecordsPurchaseTbl> checkAvailablePurchaseConditions(ConditionRecordsPurchaseTbl bean) {
		
		ArrayList<ConditionRecordsPurchaseTbl> list 	= 	new ArrayList<ConditionRecordsPurchaseTbl>();
		Session session  								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry			=	"from ConditionRecordsPurchaseTbl where masterPricingTypeTbl.pricingTypeId="+bean.getMasterPricingTypeTbl().getPricingTypeId()+" and masterPayerPlanTbl.payerPlanId="+bean.getMasterPayerPlanTbl().getPayerPlanId()+" and masterConditionTypesTbl.conditionTypesId="+bean.getMasterConditionTypesTbl().getConditionTypesId()+"";
			list 				=	(ArrayList<ConditionRecordsPurchaseTbl>) session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * author Anil Kumar.T
	 * @param payerPlanId
	 * @return list
	 */
	public ArrayList<ConditionRecordsPurchaseTbl> displayPurchaseConditions(int payerPlanId)	{
		
		ArrayList<ConditionRecordsPurchaseTbl> list 	=	new ArrayList<ConditionRecordsPurchaseTbl>();
		Session session  								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from ConditionRecordsPurchaseTbl where masterPayerPlanTbl.payerPlanId="+payerPlanId+"";
			list 				=	(ArrayList<ConditionRecordsPurchaseTbl>) session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * author Anil Kumar.T
	 * @param bean
	 * @return list
	 */
	public ArrayList<ConditionRecordsPurchaseTbl> checkAvailablePurchaseConditionsForUpdate(ConditionRecordsPurchaseTbl bean) {
		
		ArrayList<ConditionRecordsPurchaseTbl> list 	= 	new ArrayList<ConditionRecordsPurchaseTbl>();
		Session session  								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry			=	"from ConditionRecordsPurchaseTbl where masterPricingTypeTbl.pricingTypeId="+bean.getMasterPricingTypeTbl().getPricingTypeId()+" and masterPayerPlanTbl.payerPlanId="+bean.getMasterPayerPlanTbl().getPayerPlanId()+" and masterConditionTypesTbl.conditionTypesId="+bean.getMasterConditionTypesTbl().getConditionTypesId()+" and conditionRecordsPurchaseId !="+bean.getConditionRecordsPurchaseId()+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<ConditionRecordsPurchaseTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * author Anil Kumar.T
	 * @param serviceId
	 * @return Object
	 */
	public Object[] getPurchaseConditionsDetailsAudit(int serviceId) {
		
		ArrayList<ConditionRecordsServiceTbl> list 	= null;
		Object[] bean 			= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       	= 	"select masterConditionTypesTbl.conditionTypesId,masterPricingTypeTbl.pricingTypeId,masterPayerPlanTbl.payerPlanId,CFrom,CTo from ConditionRecordsPurchaseTbl where masterPayerPlanTbl.payerPlanId='"+serviceId+"' group by masterPayerPlanTbl.payerPlanId";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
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
		return bean;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<ConditionRecordsServiceTbl> screeningList 		= 	null;
		List<ConditionRecordsServiceTbl> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from ConditionRecordsServiceTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterPricingTypeTbl.pricingTypeId) like '%"+searchString+"%') or (UPPER(e.masterMaterialServiceHeaderTbl.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.masterPayerPlanTbl.payerPlan) like '%"+searchString+"%') or (UPPER(e.masterServiceMaterialGroupTbl.serviceMaterialGroupDesc) like '%"+searchString+"%') or (UPPER(e.masterConditionTypesTbl.conditionTypesName) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.conditionRecordsServiceId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterMaterialServiceHeaderTbl.materialServiceDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterPayerPlanTbl.payerPlan "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.masterServiceMaterialGroupTbl.serviceMaterialGroupDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.masterConditionTypesTbl.conditionTypesName "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<ConditionRecordsServiceTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchPurchase(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<ConditionRecordsPurchaseTbl> screeningList 	= 	null;
		List<ConditionRecordsPurchaseTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from ConditionRecordsPurchaseTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterPricingTypeTbl.pricingTypeId) like '%"+searchString+"%') or (UPPER(e.masterPayerPlanTbl.payerPlan) like '%"+searchString+"%') or (UPPER(e.masterConditionTypesTbl.conditionTypesName) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				
				case 0:
					queryBuf.append(" order by e.conditionRecordsPurchaseId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.masterPricingTypeTbl.pricingTypeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterPayerPlanTbl.payerPlan "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.masterConditionTypesTbl.conditionTypesName "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<ConditionRecordsPurchaseTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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