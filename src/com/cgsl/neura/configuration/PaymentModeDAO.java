package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class PaymentModeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PaymentModeDAO.class);

	/**
	 * To Check Payment mode Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterPaymentModeTbl> checkAvailable(MasterPaymentModeTbl bean) {
		
		ArrayList<MasterPaymentModeTbl> list 	= 	new ArrayList<MasterPaymentModeTbl>();
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String paymentModeCode 	= 	bean.getPaymentModeCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterPaymentModeTbl e where (UPPER(e.paymentModeCode)='"+paymentModeCode+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPaymentModeTbl>) objqry.list();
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
	 * To Display Payment Mode
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterPaymentModeTbl> display(int paymentModeId)	{
		
		ArrayList<MasterPaymentModeTbl> list 	=	new ArrayList<MasterPaymentModeTbl>();
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterPaymentModeTbl e where e.paymentModeId='"+paymentModeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPaymentModeTbl>) objqry.list();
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

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPaymentModeTbl> screeningList 		= 	null;
		List<MasterPaymentModeTbl> screeningListSize 	= 	null;
		Session session									=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPaymentModeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.paymentModeDesc) like '%"+searchString+"%') or (UPPER(e.paymentModeCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.paymentModeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.paymentModeDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.paymentModeCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterPaymentModeTbl>) qry.list();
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
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterPaymentModeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.paymentModeCode,a.paymentModeDesc from MasterPaymentModeTbl a where a.paymentModeCode='"+code+"'";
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
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bean;
	}
	
}