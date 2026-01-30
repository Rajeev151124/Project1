package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class BillHeadsDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(BillHeadsDAO.class);

	/**
	 * To Check bill Heads Available 
	 * @param bean
	 * @return
	 */
	public boolean checkAvailable(MasterBillHeadsTbl bean) {
		
		ArrayList<MasterBillHeadsTbl> list 	= 	new ArrayList<MasterBillHeadsTbl>();
		boolean flag   = false;
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String billHeadsCode 	= 	bean.getBillHeadsCode().toUpperCase();
			String description 	    =  bean.getBillHeadsDesc().toUpperCase();
			/*String qry			=	"";
			qry					=	"from MasterBillHeadsTbl e where (UPPER(e.billHeadsCode)='"+billHeadsCode+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterBillHeadsTbl>) objqry.list();*/
			StringBuffer qry			=	new StringBuffer();
			if(bean.getBillHeadsId() !=null){
				
				qry.append("select billHeadsId from MasterBillHeadsTbl m where ((UPPER(m.billHeadsCode)='"+ billHeadsCode+"') or (UPPER(billHeadsDesc)='"+description+"')) and billHeadsId!="+bean.getBillHeadsId()+"");
			}else{
				
				qry.append("select billHeadsId from MasterBillHeadsTbl m where (UPPER(m.billHeadsCode)='"+ billHeadsCode+"') or (UPPER(billHeadsDesc)='"+description+"')");
			}
			Query objqry 		= 	session.createQuery(qry.toString());
			list 				=	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	= 	false; 
			}else{
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			flag   	= 	false; 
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
	 * To Display bills head
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterBillHeadsTbl> display(String billHeadsCode)	{
		
		ArrayList<MasterBillHeadsTbl> list 	=	new ArrayList<MasterBillHeadsTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterBillHeadsTbl e where e.billHeadsCode='"+billHeadsCode+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterBillHeadsTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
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
		
		List<MasterBillHeadsTbl> screeningList = 	null;
		List<MasterBillHeadsTbl> screeningListSize = 	null;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterBillHeadsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.billHeadsDesc) like '%"+searchString+"%') or (UPPER(e.billHeadsCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.billHeadsCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.billHeadsDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.billHeadsCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterBillHeadsTbl>) qry.list();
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
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterBillHeadsTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.billHeadsCode,a.billHeadsDesc from MasterBillHeadsTbl a where a.billHeadsCode='"+code+"'";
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
	
}