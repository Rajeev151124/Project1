 package com.cgsl.neura.master;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterTaxTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class TaxMasterDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(TaxMasterDAO.class);
	Utility   util      = 	Utility.getInstance();

	/**
	 * To Check Tax Available with code and description
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterTaxTbl> checkAvailableTax(MasterTaxTbl bean) {
		
		ArrayList<MasterTaxTbl> list 	= 	new ArrayList<MasterTaxTbl>();
		try {
			Session session		=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			String taxName 		= 	bean.getTaxName().toUpperCase();
			String qry			=	"";
			if(bean.getTaxId() != null) {
				qry				=	"from MasterTaxTbl where (UPPER(taxName)='"+taxName+"') and taxId !='"+bean.getTaxId()+"'";
			} else {
				qry				=	"from MasterTaxTbl where taxId='"+bean.getTaxId()+"' or (UPPER(taxName)='"+taxName+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterTaxTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;	
	}
	
	/**
	 * To Display TaxMaster based on taxId
	 * @param customerId
	 * @return
	 */
	public ArrayList<MasterTaxTbl> displayTaxMaster(String taxId) {
		
		ArrayList<MasterTaxTbl> list 	=	new ArrayList<MasterTaxTbl>();
		try {
			Session session 	= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterTaxTbl where taxId='"+taxId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterTaxTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;	
	}
		
	/**
	 * To get Tax details from Audit using tax Id
	 * @param customerId
	 * @return
	 */
	public Object[] getTaxDetailsAudit(String taxId) {
		
		ArrayList<MasterTaxTbl> list 	= 	new ArrayList<MasterTaxTbl>();
		Object[] bean 			= 	null;
		try {
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry       	= 	"select t.masterServiceEntityTbl.serviceEntityId,t.taxName,t.taxRate,t.taxExemptionLimit,t.fromDate,t.toDate from MasterTaxTbl t where t.taxId='"+taxId+"'";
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
	
	public EntityWithPageCount searchTM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterTaxTbl> screeningList = 	null;
		List<MasterTaxTbl> screeningListSize = 	null;
		try{
			boolean firstClause 		= 	true;
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterTaxTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.taxId) like '%"+searchString+"%') or (UPPER(e.taxName) like '%"+searchString+"%') or (UPPER(e.taxRate) like '%"+searchString+"%') or (UPPER(e.taxExemptionLimit) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.taxId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.taxName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.taxRate "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.taxExemptionLimit "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;		
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterTaxTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
}