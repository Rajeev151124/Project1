package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.VendorAdvanceHeaderTbl;
import com.cgsl.neura.bean.VendorAdvanceLineItemsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class VendorAdvanceDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(VendorAdvanceDAO.class); /*changed Rk*/
	public ArrayList getVendorAdvanceDetails() {
		ArrayList list									=	new ArrayList();
		Session session                			    	 =	null;
		try{
			session  									 =	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();	 
			list = (ArrayList)session.createQuery(" from VendorAdvanceLineItemsTbl m ").list();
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
	public ArrayList<VendorAdvanceLineItemsTbl> displayVendorAdvDetails(String id) {
		Session session 					= 	null;
		ArrayList<VendorAdvanceLineItemsTbl> list   = new ArrayList<VendorAdvanceLineItemsTbl>();
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list = (ArrayList<VendorAdvanceLineItemsTbl>)session.createQuery(" from VendorAdvanceLineItemsTbl p where p.vendorAdvanceHeaderTbl.vendorAdvanceHeaderId='"+id+"'").list();
			 
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	

	public EntityWithPageCount search(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		boolean firstClause			=	true;	
		boolean firstClause1		=	true;	
		List<VendorAdvanceHeaderTbl> screeningList = 	null;
		int listSize						  =		0;
		try{
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			
						
			StringBuffer queryBuf  		= 	new StringBuffer("from VendorAdvanceHeaderTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.vendorAdvanceHeaderId "+sortD+"");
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
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.vendorAdvanceHeaderId) from VendorAdvanceHeaderTbl e ");
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				firstClause1 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				firstClause1 		= 	false; 
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<VendorAdvanceHeaderTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	
	public boolean update(VendorAdvanceHeaderTbl vaH)throws Exception {
		  int i = 0;
		  int revFlg =0;
		  boolean flag = false;
		  try{
				Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
				session.beginTransaction();
				
				if(vaH.isReversibleFlag()){
					revFlg = 1;
				}
				String sql = "update VendorAdvanceHeaderTbl v set v.masterReversibleReasonTbl.reversibleReasonId = '"+vaH.getMasterReversibleReasonTbl().getReversibleReasonId()+"', v.reversibleFlag='"+revFlg+"' where v.vendorAdvanceHeaderId = '"+vaH.getVendorAdvanceHeaderId()+"' ";
				
				Query queryobj 					=	session.createQuery(sql);
				i 							=	queryobj.executeUpdate();
				session.beginTransaction().commit();
				if(i>0) {
					flag 						=	true;
				}
			    
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return flag;
		
	}
}
