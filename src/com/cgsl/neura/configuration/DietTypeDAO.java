package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterItemDietTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes","unlikely-arg-type"})
public class DietTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(DietTypeDAO.class);

	/**
	 * To Check Diet Type 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterDietTypeTbl> checkAvailable(MasterDietTypeTbl bean) {
		
		ArrayList<MasterDietTypeTbl> list 	= 	new ArrayList<MasterDietTypeTbl>();
		Session session = null;
		try {
			session =	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
			if(bean.getDietTypeId()!=null){
				
				qry					=	"from  MasterDietTypeTbl e where ((UPPER(e.dietTypeCode)='"+bean.getDietTypeCode().toUpperCase()+"') or (UPPER(e.dietTypeDesc)='"+bean.getDietTypeDesc().toUpperCase()+"')) and e.dietTypeId!="+bean.getDietTypeId();
			}else{
				
				qry					=	"from  MasterDietTypeTbl e where (UPPER(e.dietTypeCode)='"+bean.getDietTypeCode().toUpperCase()+"') or (UPPER(e.dietTypeDesc)='"+bean.getDietTypeDesc().toUpperCase()+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietTypeTbl>) objqry.list();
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
	 * To Display Diet Type
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterDietTypeTbl> display(int dietTypeId)	{
		
		Session session = null;
		ArrayList<MasterDietTypeTbl> list 	=	new ArrayList<MasterDietTypeTbl>();
		try {
			session =	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterDietTypeTbl e where e.dietTypeId='"+dietTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietTypeTbl>) objqry.list();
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
	 * To Display Diet Type
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterItemDietTbl> displayItem(long dietItemId)	{
		
		Session session = null;
		ArrayList<MasterItemDietTbl> list 	=	new ArrayList<MasterItemDietTbl>();
		try {
			session =	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterItemDietTbl e where e.itemDietId='"+dietItemId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterItemDietTbl>) objqry.list();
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
		
		List<MasterDietTypeTbl> screeningList = 	null;
		int size = 0;
		Session session = null;
		try{
			session =	HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterDietTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where (UPPER(e.dietTypeDesc) like '%"+searchString+"%') or (UPPER(e.dietTypeCode) like '%"+searchString+"%')");
			}
			switch(sortColumn) {
			
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.dietTypeId "+sortD+"");
				break;
				
				case 1:
					queryBuf.append(" order by e.dietTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.dietTypeDesc "+sortDirection+"");
					break;
//				default:
//					queryBuf.append(" order by e.dietTypeCode desc");
//					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.dietTypeId) from MasterDietTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" where (UPPER(e.dietTypeDesc) like '%"+searchString+"%') or (UPPER(e.dietTypeCode) like '%"+searchString+"%')");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterDietTypeTbl>) qry.list();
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
		ArrayList<MasterDietTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session =	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.dietTypeCode,a.dietTypeDesc from MasterDietTypeTbl a where a.dietTypeCode='"+code+"'";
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
	
	
	public boolean getSaveValidation(MasterItemDietTbl bean,String dietGrp,String desc) {	
		
		ArrayList list 	 = 	new ArrayList();
		ArrayList list2 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	Utility.getInstance();
		Session session  =   null;
		bean  = (MasterItemDietTbl)util.getObject("MasterItemDietTbl", "itemDietId", "", 0, bean.getItemDietId());
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String description		= 	bean.getItemDesc();	
			StringBuffer qry		=   new StringBuffer();
			StringBuffer qry1		=   new StringBuffer();
			MasterItemDietTbl midt=(MasterItemDietTbl)util.getObject("MasterItemDietTbl", "itemDesc", desc.toString().toUpperCase(), 0, 0l);
			if((midt!=null && midt.equals("") || bean.getItemDietId()!= null)){
			if(bean.getItemDietId()!= null){
				qry.append(" select itemDietId from MasterItemDietTbl e where e.itemDesc='"+description+"' and ((e.masterDietGroupTbl.dietGrpId='"+bean.getMasterDietGroupTbl().getDietGrpId()+"')) and e.itemDietId ="+bean.getItemDietId()+"");
			}else{
				qry.append("select itemDietId from MasterItemDietTbl e where  e.itemDesc='"+description+"') ");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			
			if(list!=null && list.size()>0){
				flag   	=  true; 
			}else{
				if(bean.getItemDietId()!= null){
					qry1.append(" select itemDietId from MasterItemDietTbl e where ((UPPER(e.itemDesc)='"+description+"'))  and e.itemDietId ="+bean.getItemDietId()+"");
				}else{
					qry1.append("select itemDietId from MasterItemDietTbl e where  (UPPER(e.itemDesc)='"+description+"') ");
				}
				Query objqry1 		    = 	session.createQuery(qry1.toString());
				list2 				    =	(ArrayList) objqry1.list();
				if(list2!=null && list2.size()>0){
					flag   	=  true; 
				}else{
					flag   	=  false; 
				}
			}}else{
				flag   	=  false; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	//Ashok
	public ArrayList<MasterItemDietTbl> checkRecordAvailability(MasterItemDietTbl bean) {
		ArrayList<MasterItemDietTbl> list 	= 	new ArrayList<MasterItemDietTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf     			= 	new StringBuffer();
			
			if(bean!=null){
				 
				if(bean.getItemDietId()!=null && !bean.getItemDietId().equals("") && bean.getItemDietId()!=0l ){ //for Update
					if(bean.getItemCode()!=null && bean.getMasterDietGroupTbl().getDietGrpId()!=null){
				//		queryBuf.append(" from MasterItemDietTbl s where s.masterDietGroupTbl.dietGrpId = '"+bean.getMasterDietGroupTbl().getDietGrpId()+"'");
						queryBuf.append("FROM MasterItemDietTbl s WHERE s.masterDietGroupTbl.dietGrpId = :dietGrpId");
					}
					if(bean.getItemDesc()!=null){
					//	queryBuf.append(" and s.itemDesc='"+bean.getItemDesc()+"'"+"ORDER BY s.itemDesc ASC");
						 queryBuf.append(" AND s.itemDesc = :itemDesc");
					}
					 queryBuf.append(" AND s.itemDietId != :itemDietId ORDER BY s.itemDesc ASC");
				}else{ //for Save
					if(bean.getItemCode()!=null ){
				//		queryBuf.append("from MasterItemDietTbl s where s.masterDietGroupTbl.dietGrpId = '"+bean.getMasterDietGroupTbl().getDietGrpId()+"'");
						queryBuf.append("FROM MasterItemDietTbl s WHERE s.masterDietGroupTbl.dietGrpId = :dietGrpId");
					}
					if(bean.getItemDesc()!=null){
				//		queryBuf.append(" and s.itemDesc='"+bean.getItemDesc()+"'"+"ORDER BY s.itemDesc ASC");
						queryBuf.append(" AND s.itemDesc = :itemDesc");
					}
					 queryBuf.append(" ORDER BY s.itemDesc ASC");
					
				}
			//	list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
				Query query = session.createQuery(queryBuf.toString());
	            query.setParameter("dietGrpId", bean.getMasterDietGroupTbl().getDietGrpId());

	            if (bean.getItemDesc() != null) {
	                query.setParameter("itemDesc", bean.getItemDesc());
	            }

	            if (bean.getItemDietId() != null && !bean.getItemDietId().equals("") && !bean.getItemDietId().equals(0l)) {
	                query.setParameter("itemDietId", bean.getItemDietId());
	            }

	            list = (ArrayList<MasterItemDietTbl>) query.list();
				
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


	/*public boolean checkRecordAvailability(MasterItemDietTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		ArrayList list2 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
		
			String description		= 	bean.getItemDesc().toUpperCase();	
			Integer dietGrpId = bean.getMasterDietGroupTbl().getDietGrpId();
			StringBuffer qry		=   new StringBuffer();
			StringBuffer qry1		=   new StringBuffer();
			
			if(bean.getItemCode()!= null){
				
				qry.append("select itemDietId from MasterItemDietTbl e where   ((UPPER(e.itemCode) ='"+bean.getItemCode().toUpperCase()+"')) or (UPPER(e.itemDesc)='"+bean.getItemDesc().toUpperCase()+"')");
			}else{
				
				qry.append("select itemDietId from MasterItemDietTbl e where (UPPER(e.itemDesc)='"+ description+"') or ((e.masterDietGroupTbl.dietGrpId)='"+ dietGrpId+"') ");
			}
			
			if(dietGrpId!=null){
				
					qry1.append("select itemDietId from MasterItemDietTbl e where (UPPER(e.itemDesc)='"+ description+"') and  ((e.masterDietGroupTbl.dietGrpId)='"+ dietGrpId+"') ");
			}
			
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			Query objqry2 		    = 	session.createQuery(qry1.toString());
			list2				    =	(ArrayList) objqry2.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
				if(list2!=null && list2.size()>0){
					flag   	=  false; 
				}else{
					flag	=  true; 
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}*/
	
	public EntityWithPageCount searchDietItem(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterStoreTbl> screeningList = 	null;
		int size	=	0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterItemDietTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.itemDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.masterDietGroupTbl.dietGrpDesc) like '%"+searchString+"%') or (UPPER(e.itemCode) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
			
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.itemDietId "+sortD+"");
				break;
			case 1:
				queryBuf.append(" order by e.itemCode "+sortDirection+"");
				break;
				case 2:
					queryBuf.append(" order by e.itemDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterDietGroupTbl.dietGrpDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by UPPER(e.generatedBy) "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by UPPER(e.updatedBy) "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
					break;	
									
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.itemDietId) from MasterItemDietTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.itemDesc) like '%"+searchString+"%') or (UPPER(e.masterDietGroupTbl.dietGrpDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.itemCode) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterStoreTbl>) qry.list();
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
	
}