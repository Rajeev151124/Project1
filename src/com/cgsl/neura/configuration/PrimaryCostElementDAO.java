package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPriCostElementTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
/**
 * Dec 27, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings("unchecked")
public class PrimaryCostElementDAO {
	/**
	 * @param bean
	 * @return flag
	 */
	org.apache.log4j.Logger log	=	Logger.getLogger(PrimaryCostElementDAO.class);
	public boolean checkPCCodeAvailability(MasterPriCostElementTbl bean) {
  		boolean flag        					= 	false;
  		ArrayList<MasterPriCostElementTbl> list	=	new ArrayList<MasterPriCostElementTbl>();
  		Session session     					= 	HibernateUtil.getSessionFactory().openSession();
  		try{
  	  		session.beginTransaction();
  	  		if(bean.getMasterGlAccountTbl()!=null){
  	  			list=(ArrayList<MasterPriCostElementTbl>)session.createQuery("from MasterPriCostElementTbl m where m.masterGlAccountTbl.glAccountId="+bean.getMasterGlAccountTbl().getGlAccountId()+"").list();
  	  	  		if(list.size()>0) {
  	  	  			flag            	= 	true;
  	  	  		}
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
	 * @param bean
	 * @return MasterPriCostElementTbl object
	 */
	public MasterPriCostElementTbl getPrCostElDetails(MasterPriCostElementTbl bean) {
		MasterPriCostElementTbl prEl	=	new MasterPriCostElementTbl();
		Session session					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			prEl					=	(MasterPriCostElementTbl)session.createQuery("from MasterPriCostElementTbl m where m.priCostEltId="+bean.getPriCostEltId()+"").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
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
		
		List<MasterPriCostElementTbl> screeningList = 	null;
		int size									=	0;
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPriCostElementTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.priCostEltDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTbl.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterCostEltCategoryTbl.categoryDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterGlAccountTbl.glAccountCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.priCostEltDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterControlAreaTbl.controlAreaDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterCostEltCategoryTbl.categoryDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.priCostEltId) from MasterPriCostElementTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.priCostEltDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTbl.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterCostEltCategoryTbl.categoryDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPriCostElementTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
}