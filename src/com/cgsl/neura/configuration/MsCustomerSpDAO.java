package com.cgsl.neura.configuration;



import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;


@SuppressWarnings("unchecked")
public class MsCustomerSpDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MsCustomerSpDAO.class);
	Utility	util				=	new Utility();
	/**
	 * To Check Ms Customer Sp Code Available 
	 * @param bean
	 * @return
	 */
	public boolean save(Object bean) {
		
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.clear();session.close();}
		}
		return flag;
	}
	public EntityWithPageCount searchCustomer(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPayerInsuranceTbl> screeningList = 	null;
		List<MasterPayerInsuranceTbl> screeningListSize = 	null;

		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
	
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPayerInsuranceTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.payerInsuranceCode) like '%"+searchString+"%') or (UPPER(e.payerInsuranceDesc) like '%"+searchString+"%') or (UPPER(e.address) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.payerInsuranceCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.payerInsuranceDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.address "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.payerInsuranceCode) from MasterPayerInsuranceTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.payerInsuranceCode) like '%"+searchString+"%') or (UPPER(e.payerInsuranceDesc) like '%"+searchString+"%') or (UPPER(e.address) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
			if(listSize!=null){
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningListSize=session.createQuery(query).list();
			screeningList = (List<MasterPayerInsuranceTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	@SuppressWarnings("rawtypes")
	public MasterPayerInsuranceTbl getMsCustomerDetails(MasterPayerInsuranceTbl code) {
		ArrayList<MasterPayerInsuranceTbl> li = null;
		MasterPayerInsuranceTbl bean = null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       				= 	"from MasterPayerInsuranceTbl where payerInsuranceCode='"+code.getPayerInsuranceCode()+"'";
			Query query                     =  session.createQuery(qry); 
			query.setMaxResults(1).uniqueResult();
			 li = (ArrayList)query.list();
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterPayerInsuranceTbl)it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return bean;
	}
	
	/**
     * @param Search values in the MasterPayerInsuranceTbl.
     * @return MasterPayerInsuranceTbl Object.
     */
	@SuppressWarnings("rawtypes")
	public Object[] getCustomerDetailsAudit(String code) {
		ArrayList<MasterPayerInsuranceTbl> li = null;
		Object[] bean = null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {		
			session.beginTransaction();
			String qry       				= 	"select a.payerInsuranceCode,a.payerInsuranceDesc,a.companyName,a.dummyaddress,a.address2,a.address3,a.address4,a.address5 from MasterPayerInsuranceTbl a where a.payerInsuranceCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.setMaxResults(1).uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return bean;
	}
	
  }


