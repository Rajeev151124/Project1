package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignCostComponentValuationClassTbl;
import com.cgsl.neura.bean.MasterSecCostElementTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
/**
 * Dec 28, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings("unchecked")
public class SecondaryCostElementDAO {
	/**
	 * @param bean
	 * @return flag
	 */
	org.apache.log4j.Logger log	=	Logger.getLogger(SecondaryCostElementDAO.class);
	public boolean checkPCCodeAvailability(MasterSecCostElementTbl bean) {
  		boolean flag        	= 	false;
  		ArrayList<MasterSecCostElementTbl> list=new ArrayList<MasterSecCostElementTbl>();
  		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
  		try{
  	  		session.beginTransaction();
  	  		list=(ArrayList<MasterSecCostElementTbl>)session.createQuery("from MasterSecCostElementTbl m where m.secCostEltCode="+bean.getSecCostEltCode()+"").list();
  	  		if(list.size()>0) {
  	  			flag            	= 	true;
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
	/**
	 * @param bean
	 * @return MasterSecCostElementTbl object
	 */
	public MasterSecCostElementTbl getSeCostElDetails(MasterSecCostElementTbl bean) {
		MasterSecCostElementTbl prEl=new MasterSecCostElementTbl();
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			prEl					=	(MasterSecCostElementTbl)session.createQuery("from MasterSecCostElementTbl m where m.secCostEltId="+bean.getSecCostEltId()+"").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
	     }
		return prEl;
	}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		//List<MasterSecCostElementTbl> screeningList = 	null;
		List<MasterSecCostElementTbl> screeningList = 	null;
		List<MasterSecCostElementTbl> screeningListSize = 	null;
		int size	=	0;
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSecCostElementTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.secCostEltDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%') or (UPPER(e.secCostEltCode) like '%"+searchString+"%') or (UPPER(e.masterCostEltCategoryTbl.categoryDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.secCostEltCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.secCostEltDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterControlAreaTbl.controlAreaDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterCostEltCategoryTbl.categoryDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select cout(e.secCostEltId) from MasterSecCostElementTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.secCostEltDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%') or (UPPER(e.secCostEltCode) like '%"+searchString+"%') or (UPPER(e.masterCostEltCategoryTbl.categoryDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			/*Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterSecCostElementTbl>) qry.list();
			session.getTransaction().commit();*/
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterSecCostElementTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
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