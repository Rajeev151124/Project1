package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterDietGrpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class FoodGroupDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(FoodGroupDAO.class);

	/**
	 * To Check Diet Group 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterDietGrpTbl> checkAvailable(MasterDietGrpTbl bean) {
		
		Session session = null;
		ArrayList<MasterDietGrpTbl> list 	= 	new ArrayList<MasterDietGrpTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
			if(bean.getDietGrpId()!=null){
				
				qry					=	"from  MasterDietGrpTbl e where ((UPPER(e.dietGrpCode)='"+bean.getDietGrpCode().toUpperCase()+"') or (UPPER(e.dietGrpDesc)='"+bean.getDietGrpDesc().toUpperCase()+"')) and e.dietGrpId!="+bean.getDietGrpId();
			}else{
				
				qry					=	"from  MasterDietGrpTbl e where (UPPER(e.dietGrpCode)='"+bean.getDietGrpCode().toUpperCase()+"') or (UPPER(e.dietGrpDesc)='"+bean.getDietGrpDesc().toUpperCase()+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietGrpTbl>) objqry.list();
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
		return list;	
	}
	
	/**
	 * To Display Food Group
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterDietGrpTbl> display(int dietGrpId)	{
		
		Session session = null;
		ArrayList<MasterDietGrpTbl> list 	=	new ArrayList<MasterDietGrpTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterDietGrpTbl e where e.dietGrpId='"+dietGrpId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietGrpTbl>) objqry.list();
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
		
		Session session = null;
		List<MasterDietGrpTbl> screeningList = 	null;
		int size = 0;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterDietGrpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where (UPPER(e.dietGrpDesc) like '%"+searchString+"%') or (UPPER(e.dietGrpCode) like '%"+searchString+"%')");
			}
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.dietGrpId "+sortD+"");
				break;
				
				case 1:
					queryBuf.append(" order by e.dietGrpCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.dietGrpDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.dietGrpCode desc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.dietGrpId) from MasterDietGrpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" where (UPPER(e.dietGrpDesc) like '%"+searchString+"%') or (UPPER(e.dietGrpCode) like '%"+searchString+"%')");
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterDietGrpTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterDietGrpTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.dietGrpCode,a.dietGrpDesc from MasterDietGrpTbl a where a.dietGrpCode='"+code+"'";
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
	
	
	public ArrayList<MasterDietGrpTbl> checkAvailableForDesc(MasterDietGrpTbl bean) {
		
		Session session = null;
		ArrayList<MasterDietGrpTbl> list 	= 	new ArrayList<MasterDietGrpTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String dietGrpDesc = bean.getDietGrpDesc().toUpperCase();
			String qry			=	"";
			
			qry					=	"from MasterDietGrpTbl e where  (UPPER(e.dietGrpDesc)='"+dietGrpDesc+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietGrpTbl>) objqry.list();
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
	
}