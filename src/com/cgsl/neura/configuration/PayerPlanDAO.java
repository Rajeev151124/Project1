package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPayerPlanTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerPlanDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(PayerPlanDAO.class);
	public boolean checkRecordAvailability(MasterPayerPlanTbl bean){
			boolean flag=false;
			Session session 					= 	null;
			ArrayList list						=	new ArrayList();
			try{
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				if(bean.getPayerPlanId() != null && bean.getPayerPlanId() !=0) {
					list				=	(ArrayList)session.createQuery("from MasterPayerPlanTbl d where payerPlanId!='"+bean.getPayerPlanId()+"' and (UPPER(payerPlan)='"+bean.getPayerPlan().toUpperCase()+"')").list();
				} else {
					list				=	(ArrayList)session.createQuery("from MasterPayerPlanTbl d where  d.masterServiceEntityTbl.serviceEntityId ='"+ bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and (UPPER(payerPlan)='"+bean.getPayerPlan().toUpperCase()+"') and d.masterPurchaseUnitTbl.purchaseUnitId='"+bean.getMasterPurchaseUnitTbl().getPurchaseUnitId()+"'").list();
				}			
				if(list.size()>0) {
			  		flag					=	true;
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
			return flag;
		}
	
	public boolean checkRecordAvailabilityCTR(MasterPayerPlanTbl bean){
		boolean flag=false;
		Session session 					= 	null;
		ArrayList list						=	new ArrayList();
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			if(bean.getPayerPlanId() != null && bean.getPayerPlanId() !=0) {
				list				=	(ArrayList)session.createQuery("from MasterPayerPlanTbl d where payerPlanId!='"+bean.getPayerPlanId()+"' and (UPPER(payerPlan)='"+bean.getPayerPlan().toUpperCase()+"')").list();
			} else {
				list				=	(ArrayList)session.createQuery("from MasterPayerPlanTbl d where d.masterServiceEntityTbl.serviceEntityId ='"+ bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and d.masterLocationTbl.locationId ='"+bean.getMasterLocationTbl().getLocationId()+"' and d.payerPlan ='"+bean.getPayerPlan()+"' and d.masterPricingTypeTbl.pricingTypeId ='" +bean.getMasterPricingTypeTbl().getPricingTypeId()+"'" ).list();    // and (UPPER(payerPlan)='"+bean.getPayerPlan().toUpperCase()+"')").list();
			}			
			if(list.size()>0) {
		  		flag					=	true;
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
		return flag;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPayerPlanTbl> screeningList 		= 	null;
		List<MasterPayerPlanTbl> screeningListSize 	= 	null;
		Session session  							=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPayerPlanTbl e");
			//as e left join e.masterCustomerTbl as c.
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.payerPlan) like '%"+searchString+"%') or (UPPER(e.masterCustomerGroupTbl.customerGroupDesc) like '%"+searchString+"%') or (UPPER(e.validFrom) like '%"+searchString+"%') or (UPPER(e.validFrom) like '%"+searchString+"%') or (UPPER(e.validTo) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterPricingTypeTbl.pricingTypeDesc) like '%"+searchString+"%') or (UPPER(e.payerPlanId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.payerPlan "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.masterPricingTypeTbl.pricingTypeDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterPayerPlanTbl>) qry.list();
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