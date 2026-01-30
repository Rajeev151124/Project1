package com.cgsl.neura.master;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCustomerTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class CustomerMasterDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CustomerMasterDAO.class);
	Utility   util      = 	Utility.getInstance();

	/**
	 * To Check Customer Available with code and description
	 * @param bean
	 * @return
	 */
	
	public ArrayList<MsCustomerSpTbl> checkAvailableCustomer(MsCustomerSpTbl bean) {
		
		ArrayList<MsCustomerSpTbl> list 	= 	new ArrayList<MsCustomerSpTbl>();
		try {
			Session session		=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			String custName 	= 	bean.getName1().toUpperCase();
			String qry			=	"";
			if(bean.getCustomerSpCode() != null && custName!=null && !custName.equals("")) {
				qry				=	"from MsCustomerSpTbl where (UPPER(name1)='"+custName+"') or customerSpCode ='"+bean.getCustomerSpCode()+"'";				
			} 
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsCustomerSpTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return list;	
	}
	public ArrayList<MsCustomerSpTbl> checkAvailableCustomerUpdate(MsCustomerSpTbl bean) {
		
		ArrayList<MsCustomerSpTbl> list 	= 	new ArrayList<MsCustomerSpTbl>();
		try {
			Session session		=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			String custName 	= 	bean.getName1().toUpperCase();
			String qry			=	"";
			if(bean.getCustomerSpCode() != null && custName!=null && !custName.equals("")) {
				qry				=	"from MsCustomerSpTbl where (UPPER(name1)='"+custName+"')";				
			} 
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsCustomerSpTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return list;	
	}
	
	
	/**
	 * To Display CustomerMaster based on customerId
	 * @param customerId
	 * @return
	 */
	public ArrayList<MasterCustomerTbl> displayCustomerMaster(String customerId) {
		
		ArrayList<MasterCustomerTbl> list 	=	new ArrayList<MasterCustomerTbl>();
		try {
			Session session 	= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterCustomerTbl where customerId='"+customerId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCustomerTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return list;	
	}
	public ArrayList<MsCustomerSpTbl> displayMsCustomerMaster(String customerSpCode) {
		
		ArrayList<MsCustomerSpTbl> list 	=	new ArrayList<MsCustomerSpTbl>();
		try {
			Session session 	= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			String qry 			= 	"from MsCustomerSpTbl where customerSpCode='"+customerSpCode+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsCustomerSpTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return list;	
	}	
	/**
	 * To get Customer details from Audit using Customer Id
	 * @param customerId
	 * @return
	 */
	
	public Object[] getCustomerDetailsAudit(String customerSpCode) {
		
		ArrayList<MsCustomerSpTbl> list 	= 	new ArrayList<MsCustomerSpTbl>();
		Object[] bean 			= 	null;
		try {
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry       	= 	"select c.masterCountryTbl.countryId,c.masterStateTbl.stateId,c.masterTitleTbl.titleId,c.msCustAcctGrpSpTbl.custAcctGrpSpCode,c.name1,c.name2,c.city,c.pincode,c.street,c.mobile,c.payerCode from MsCustomerSpTbl c where c.customerSpCode='"+customerSpCode+"'";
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
	
	
	public EntityWithPageCount searchCM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MsCustomerSpTbl> screeningList = 	null;
		List<MsCustomerSpTbl> screeningListSize = 	null;
		try{
			boolean firstClause 		= 	true;
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.customerSpCode,e.name1,e.msCustAcctGrpSpTbl.custAcctGrpSpDesc from MsCustomerSpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.customerSpCode) like '%"+searchString+"%') or (UPPER(e.name1) like '%"+searchString+"%') or (UPPER(e.msCustAcctGrpSpTbl.custAcctGrpSpDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.customerSpCode "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.name1 "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.msCustAcctGrpSpTbl.custAcctGrpSpDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MsCustomerSpTbl>) qry.list();
			
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
}