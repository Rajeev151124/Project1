package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MsServicePackAprvTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class ServicePackApprovalDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ServicePackApprovalDAO.class);
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MsServicePackAprvTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MsServicePackAprvTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.msServicePackRateTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterRateTbl.rateDesc) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.msServicePackRateTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterRateTbl.rateDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.servicePackAprvId) from MsServicePackAprvTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.msServicePackRateTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterRateTbl.rateDesc) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%')");
				firstClause1		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MsServicePackAprvTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList<MsServicePackAprvTbl> checkAvailableServApprvDetails(MsServicePackAprvTbl bean) {
		
		ArrayList<MsServicePackAprvTbl> list 	= 	new ArrayList<MsServicePackAprvTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf				=	new StringBuffer();
			
			if(bean!=null){
				if(bean.getMsServicePackRateTbl()!=null){
					queryBuf.append("from MsServicePackAprvTbl s where s.msServicePackRateTbl.servicePackRateId='"+bean.getMsServicePackRateTbl().getServicePackRateId()+"'");
				}
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
		return list;	
	}
	
	public ArrayList<MsServicePackAprvTbl> checkAvailableServApprvUpdateDetails(MsServicePackAprvTbl bean) {
		
		ArrayList<MsServicePackAprvTbl> list 	= 	new ArrayList<MsServicePackAprvTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			int servicePackAprvId 				= 	bean.getServicePackAprvId();
			StringBuffer queryBuf				= 	new StringBuffer();
			if(servicePackAprvId!=0){
				if(bean.getServicePackAprvId()!=null){ //for Update
					queryBuf.append("from MsServicePackAprvTbl s where s.servicePackAprvId != '"+bean.getServicePackAprvId()+"'");
					if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getServicePackRateId()!=null){
						queryBuf.append(" and s.msServicePackRateTbl.servicePackRateId = '"+bean.getMsServicePackRateTbl().getServicePackRateId()+"'");
					}
				}
			}
			Query objqry 						= 	session.createQuery(queryBuf.toString());
			list 								=	(ArrayList<MsServicePackAprvTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;	
	}
	
	
}
