package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

/**
 * @author anil.kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerInsuranceDAO {
		org.apache.log4j.Logger log	=	Logger.getLogger(PayerInsuranceDAO.class);
		/**
		 * @param bean
		 * @return
		 */
		public boolean getSaveValidation(MasterPayerInsuranceTbl bean) {		
			
			boolean flag				          	=		false;
			Session session			      			= 		HibernateUtil.getSessionFactory().openSession();
			try{		  
				session.beginTransaction();			  	
				ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterPayerInsuranceTbl where (UPPER(payerInsuranceCode)='"+bean.getPayerInsuranceCode().toUpperCase()+"') or (UPPER(payerInsuranceDesc)='"+bean.getPayerInsuranceDesc().toLowerCase()+"')").list();	
				if(list.size()>0) {
					flag						      =			false; 		
				}else{
					flag=true;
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

		/**
		 * @param code
		 * @return
		 */
		public Object[] getMasterRSCTblDetailsAudit(String code) {
			
			ArrayList<MasterPayerInsuranceTbl> li = null;
			Object[] bean = null;
			Session session 					= 	null;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"select a.payerInsuranceCode,a.payerInsuranceDesc from MasterPayerInsuranceTbl a where a.payerInsuranceCode='"+code+"'";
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
	
		/**
		 * @param pageNo
		 * @param pageSize
		 * @param searchString
		 * @param sortColumn
		 * @param sortDirection
		 * @param count
		 * @return
		 */
		public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterPayerInsuranceTbl> screeningList 	= 	null;
			List<MasterPayerInsuranceTbl> screeningListSize = 	null;
			Session session			      					= 	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterPayerInsuranceTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.payerInsuranceCode) like '%"+searchString+"%') or (UPPER(e.payerInsuranceDesc) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
			
				switch(sortColumn) {	
				case 0:
					queryBuf.append(" order by e.payerInsuranceCode "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.payerInsuranceDesc "+sortDirection+"");
					break;
				}
				String query			=	queryBuf.toString();
				screeningListSize=session.createQuery(query).list();
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterPayerInsuranceTbl>) qry.list();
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