package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterInsuranceCompanyTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked",	"rawtypes"})
public class InsuranceCompanyDAO {
		org.apache.log4j.Logger log	=	Logger.getLogger(InsuranceCompanyDAO.class);
		public boolean getSaveValidation(MasterInsuranceCompanyTbl insuranceCompanyBean) {		
			
			boolean flag				          =			false;
			Session session = null;
			try{		  
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();			  	
				ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterInsuranceCompanyTbl where insuranceCompanyCode='"+insuranceCompanyBean.getInsuranceCompanyCode()+"' or insuranceCompanyType='"+insuranceCompanyBean.getInsuranceCompanyType()+"'").list();	
				if(list.size()>0) {
					flag						      =			false; 		
				}else{
					flag=true;
				}
				session.getTransaction().commit();
			}catch(Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return flag;
		} 

		public Object[] getMasterRSCTblDetailsAudit(String code) {
			
			ArrayList<MasterInsuranceCompanyTbl> li = null;
			Object[] bean = null;
			Session session 					= 	null;
			try {
				session = HibernateUtil.getSessionFactory().openSession();		
				session.beginTransaction();
				String qry       				= 	"select a.insuranceCompanyCode,a.insuranceCompanyType from MasterInsuranceCompanyTbl a where a.insuranceCompanyCode='"+code+"'";
				Query query                     =  session.createQuery(qry); 
				query.uniqueResult();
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
					session.close();
				}
			}
			return bean;
		}
	
		public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterInsuranceCompanyTbl> screeningList = 	null;
			List<MasterInsuranceCompanyTbl> screeningListSize = 	null;
			Session session = null;
			try{
				boolean firstClause 		= 	true;
				session = HibernateUtil.getSessionFactory().openSession();		
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterInsuranceCompanyTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.insuranceCompanyCode) like '%"+searchString+"%') or (UPPER(e.insuranceCompanyType) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				switch(sortColumn) {	
				case 1:
					queryBuf.append(" order by e.insuranceCompanyCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.insuranceCompanyType "+sortDirection+"");
					break;
				}
				String query			=	queryBuf.toString();
				screeningListSize=session.createQuery(query).list();
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterInsuranceCompanyTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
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
	