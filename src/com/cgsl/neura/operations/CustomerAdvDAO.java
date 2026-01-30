package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CustomerAdvanceHeaderTbl;
import com.cgsl.neura.bean.CustomerAdvanceLineItemsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class CustomerAdvDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(CustomerAdvDAO.class);
	public ArrayList<CustomerAdvanceLineItemsTbl> getCustomerInvoiceDetails() {
		ArrayList<CustomerAdvanceLineItemsTbl> list		=	new ArrayList<CustomerAdvanceLineItemsTbl>();
		Session session                			    	 =	null;
		try{
			session  									 =	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();	 
			list = (ArrayList)session.createQuery(" from CustomerAdvanceLineItemsTbl m ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	/**
	 * @param bean
	 * @return patient details
	 */
	public ArrayList<CustomerAdvanceLineItemsTbl> displayCustomerAdvanceDetails(String id) {
		Session session 					= 	null;
		ArrayList<CustomerAdvanceLineItemsTbl> list   = new ArrayList<CustomerAdvanceLineItemsTbl>();
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list = (ArrayList)session.createQuery(" from CustomerAdvanceLineItemsTbl p where p.customerAdvanceHeaderTbl.customerAdvanceHeaderId='"+id+"'").list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public EntityWithPageCount search(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		List<CustomerAdvanceHeaderTbl> screeningList = 	null;
		int listSize						  =		0;
		try{
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from CustomerAdvanceHeaderTbl e ");
			boolean firstClause 		= 	true,firstClause1=true;	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				firstClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" and  ((UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterCurrencyTbl.currencyDesc) like '%"+searchString+"%') )");
				firstClause = false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.customerAdvanceHeaderId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.masterTransactionTypesTbl.transactionTypeDesc "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterCurrencyTbl.currencyDesc "+sortDirection+"");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.customerAdvanceHeaderId) from CustomerAdvanceHeaderTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" where e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				firstClause1 = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" and ((UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterCurrencyTbl.currencyDesc) like '%"+searchString+"%') )"); 
				firstClause1 = false;
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<CustomerAdvanceHeaderTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	//delete
	public int deleteCustomerAdvanceDetails(String id) {
		Session session 					= 	null;
		int flag	=	0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			flag = session.createQuery(" update CustomerAdvanceHeaderTbl p set p.deleteCust=1 where p.customerAdvanceHeaderId='"+id+"'").executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
	//cancel
	public int cancelCustomerAdvanceDetails(String id,Integer revId) {
		Session session 					= 	null;
		int flag	=	0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			flag = session.createQuery(" update CustomerAdvanceHeaderTbl p set p.masterReversibleReasonTbl.reversibleReasonId='"+revId+"',p.reversibleFlag=1 where p.customerAdvanceHeaderId='"+id+"'").executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
}

