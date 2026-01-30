package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterConditionTypesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class ConditionTypesDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ConditionTypesDAO.class);
	
	/**
	 * To Check Condition Types Available with code and description
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterConditionTypesTbl> checkAvailableConditionTypes(MasterConditionTypesTbl bean) {
		
		Session session = null;
		ArrayList<MasterConditionTypesTbl> list 	= 	new ArrayList<MasterConditionTypesTbl>();
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String ctDesc 		= 	bean.getConditionTypesName().toUpperCase();
			String qry			=	"";
			if(bean.getConditionTypesId() != null && bean.getConditionTypesId() != 0) {
				qry				=	"from MasterConditionTypesTbl where (UPPER(conditionTypesName)='"+ctDesc+"') and conditionTypesId !="+bean.getConditionTypesId()+"";
			} else {
				qry				=	"from MasterConditionTypesTbl where conditionTypesId='"+bean.getConditionTypesId()+"' or (UPPER(conditionTypesName)='"+ctDesc+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterConditionTypesTbl>) objqry.list();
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

	/**
	 * To Display ConditionTypes based on conditionTypeId
	 * @param conditionTypesId
	 * @return
	 */
	public ArrayList<MasterConditionTypesTbl> displayConditionTypes(int conditionTypesId)	{
		
		Session session = null;
		ArrayList<MasterConditionTypesTbl> list 	=	new ArrayList<MasterConditionTypesTbl>();
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterConditionTypesTbl where conditionTypesId='"+conditionTypesId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterConditionTypesTbl>) objqry.list();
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

	/**
	 * To get ConditionTypes details from Audit using Condition Type id
	 * @param conditionTypesId
	 * @return
	 */
	public Object[] getConditionTypesDetailsAudit(int conditionTypesId) {
		
		ArrayList<MasterConditionTypesTbl> list 	= null;
		Session session = null;
		Object[] bean 			= 	null;
		try {
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select c.conditionTypesId,c.conditionTypesName from MasterConditionTypesTbl c where c.conditionTypesId='"+conditionTypesId+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		} catch (Exception e) {	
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
		
		Session session = null;
		List<MasterConditionTypesTbl> screeningList = 	null;
		List<MasterConditionTypesTbl> screeningListSize = 	null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterConditionTypesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.conditionTypesId) like '%"+searchString+"%') or (UPPER(e.conditionTypesName) like '%"+searchString+"%') or (UPPER(e.masterPricingTypeTbl.pricingTypeDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.conditionTypesId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.conditionTypesName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterPricingTypeTbl.pricingTypeDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterConditionTypesTbl>) qry.list();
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