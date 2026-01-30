package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPaymentTermsHeaderTbl;
import com.cgsl.neura.bean.MasterPaymentTermsLineitemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked"})
public class PaymentTermsDAO {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PaymentTermsDAO.class);
	public boolean checkRecordAvailability(MasterPaymentTermsHeaderTbl bean) {	
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getPaymentTermsCode();
			StringBuffer qry		= new StringBuffer();
			if(bean.getPaymentTermsId()!= null){
                 qry.append(" select paymentTermsId from MasterPaymentTermsHeaderTbl e where (UPPER(e.paymentTermsCode)='"+ code+"') and e.paymentTermsId !="+bean.getPaymentTermsId()+" ");		
			}else{
			     qry.append("select paymentTermsId from MasterPaymentTermsHeaderTbl e where (UPPER(e.paymentTermsCode)='"+ code+"')");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}		
		return flag;
	}	
	
	
	public int getMaxPaymentID() {
		int id			=	0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			id          =   (Integer)session.createQuery("select max(paymentTermsId) from MasterPaymentTermsHeaderTbl").setMaxResults(1).uniqueResult();	
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
	    }		
		return id;
	}
	
	public ArrayList<MasterPaymentTermsLineitemTbl> display(MasterPaymentTermsHeaderTbl bean) {	
		ArrayList<MasterPaymentTermsLineitemTbl> list	=  	new ArrayList<MasterPaymentTermsLineitemTbl>();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list        =   (ArrayList)session.createQuery(" from MasterPaymentTermsLineitemTbl m where m.masterPaymentTermsHeaderTbl.paymentTermsId='"+bean.getPaymentTermsId()+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
	    }		
		return list;
	}
	
	/**
	 * To get Payment Term details from Audit using Payment Terms code
	 * @param ptCode
	 * @param lineItemId
	 * @return
	 */
	public Object[] getPtDetailsAudit(String ptCode,int lineItemId) {
		ArrayList<MasterPaymentTermsLineitemTbl> list 	= 	new ArrayList<MasterPaymentTermsLineitemTbl>();
		Object[] bean 			= 	null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       	= 	"select l.masterPaymentTermsHeaderTbl.paymentTermsId,l.paymentTermsDesc,l.paymentDiscountPercentage,l.paymentDays from MasterPaymentTermsLineitemTbl l where l.masterPaymentTermsHeaderTbl.paymentTermsCode='"+ptCode+"' and l.termsLineitemId ="+lineItemId+"";
			Query objqry        = 	session.createQuery(qry);
			objqry.setMaxResults(1).uniqueResult();
			list 				= 	(ArrayList)objqry.list();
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
				session.clear();session.close();
			}
	    }
		return bean;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPaymentTermsLineitemTbl> screeningList = 	null;
		int size	=	0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPaymentTermsLineitemTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterPaymentTermsHeaderTbl.paymentTermsCode) like '%"+searchString+"%') or (UPPER(e.paymentTermsDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.paymentTermsDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.paymentDays "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.paymentDiscountPercentage "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterPaymentTermsHeaderTbl.paymentTermsCode "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.termsLineitemId) from MasterPaymentTermsLineitemTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterPaymentTermsHeaderTbl.paymentTermsCode) like '%"+searchString+"%') or (UPPER(e.paymentTermsDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPaymentTermsLineitemTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,size);
	}
	
}