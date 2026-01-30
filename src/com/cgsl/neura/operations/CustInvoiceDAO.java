package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CustomerInvoiceHeaderTbl;
import com.cgsl.neura.bean.CustomerInvoiceLineItemsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class CustInvoiceDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(CustInvoiceDAO.class);
	public ArrayList getCustomerInvoiceDetails() {
		ArrayList list									=	new ArrayList();
		Session session                			    	 =	null;
		try{
			session  									 =	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();	 
			list = (ArrayList)session.createQuery(" from CustomerInvoiceLineItemsTbl m ").list();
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
	public ArrayList<CustomerInvoiceLineItemsTbl> displayCustomerInvoiceDetails(String id) {
		Session session 					= 	null;
		ArrayList<CustomerInvoiceLineItemsTbl> list   = new ArrayList<CustomerInvoiceLineItemsTbl>();
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list = (ArrayList)session.createQuery(" from CustomerInvoiceLineItemsTbl p where p.customerInvoiceHeaderTbl.customerInvoiceHeaderId='"+id+"'").list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public EntityWithPageCount search(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		boolean firstClause			=	true;	
		boolean firstClause1		=	true;	
		List<CustomerInvoiceHeaderTbl> screeningList = 	null;
		int listSize						  =		0;
		try{
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from CustomerInvoiceHeaderTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("   ((UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterCurrencyTbl.currencyDesc) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.customerInvoiceHeaderId "+sortD+"");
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
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.customerInvoiceHeaderId) from CustomerInvoiceHeaderTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				firstClause1 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  ((UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterCurrencyTbl.currencyDesc) like '%"+searchString+"%') )");
				firstClause1 		= 	false; 
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<CustomerInvoiceHeaderTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	//cancel
	public int cancelCustomerInvoiceDetails(String id,Integer revId) {
		Session session 					= 	null;
		int flag	=	0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			flag = session.createQuery(" update CustomerInvoiceHeaderTbl p set p.masterReversibleReasonTbl.reversibleReasonId='"+revId+"',p.reversibleFlag=1 where p.customerInvoiceHeaderId='"+id+"'").executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
}

