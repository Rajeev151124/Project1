package com.cgsl.neura.master;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class VendorMasterDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(VendorMasterDAO.class);
	Utility   util      = 	Utility.getInstance();
	
	public boolean checkVendorAvailability(MasterVendorTbl bean){
		
		boolean flag=false;
		Session session 					= 	null;
		ArrayList list						=	new ArrayList();
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
						
			session.beginTransaction();
			if(bean.getVendorId() != null && !bean.getVendorId().equals("")) {
				list				=	(ArrayList)session.createQuery("from MasterVendorTbl d where vendorId!='"+bean.getVendorId()+"' and (UPPER(d.vendorDesc)='"+bean.getVendorDesc().toUpperCase()+"')" ).list();
			} else {
				list				=	(ArrayList)session.createQuery("from MasterVendorTbl d where  (UPPER(d.vendorDesc)='"+bean.getVendorDesc().toUpperCase()+"')" ).list();
			}			
			if(list.size()>0) {
		  		flag					=	true;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * To get Vendor details from Audit using Vendor Id
	 * @param vendorId
	 * @return
	 */
	public Object[] getVendorDetailsAudit(String vendorId) {
		
		ArrayList<MasterVendorTbl> list 	= 	new ArrayList<MasterVendorTbl>();
		Object[] bean 			= 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
						
			session.beginTransaction();
			String qry       	= 	"select v.masterPaymentTermsHeaderTbl.paymentTermsId,v.masterBuyingGroupTbl.buyingGroupId,v.masterCountryTblByBankCountryId.countryId,v.masterStateTbl.stateId,v.masterServiceEntityTbl.serviceEntityId,v.masterGlAccountTbl.glAccountId,v.masterVendorAccountGroupTbl.vagId,v.masterCountryTblByCountryId.countryId,v.masterPurchaseUnitTbl.purchaseUnitId,v.masterCurrencyTbl.currencyId,v.masterBankTbl.bankId,v.masterReferenceTbl.referenceId,v.vendorDesc,v.hsno,v.street,v.city,v.pincode,v.phone,v.fax,v.email,v.contactPerson,v.mobileNo,v.bankKey,v.bankAccountNo,v.accountWith,v.incoTermsId,v.ck,v.accountHolder,v.vendorFlag from MasterVendorTbl v where v.vendorId='"+vendorId+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList)objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				 bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return bean;
	}
	
	public ArrayList<MasterVendorTbl> search(Date fromDate,Date toDate){
		
		ArrayList<MasterVendorTbl> list=new ArrayList<MasterVendorTbl>();
		Session session 					= 	null;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
						
			session.beginTransaction();
			String qry="from MasterVendorTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.vendorId desc"; 
			list=(ArrayList<MasterVendorTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public EntityWithPageCount searchVM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList = 	null;
		List<MasterVendorTbl> screeningListSize = 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.vendorId,e.vendorDesc,e.masterServiceEntityTbl.serviceEntityDesc,e.vendorFlag from MasterVendorTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.vendorId) like '%"+searchString+"%') or (UPPER(e.vendorDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.vendorFlag) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.vendorId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.vendorDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.vendorFlag "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}
