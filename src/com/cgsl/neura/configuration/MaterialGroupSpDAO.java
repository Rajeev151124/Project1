package com.cgsl.neura.configuration;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class MaterialGroupSpDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MaterialGroupSpDAO.class);
	/**
	 * To Check Material Group Sp Code Available 
	 * @param bean
	 * @return
	 */
	public boolean checkAvailable(MasterMaterialGroupSpTbl bean) {
		
		
		ArrayList<MasterMaterialGroupSpTbl> list 	= 	new ArrayList<MasterMaterialGroupSpTbl>();
		boolean flag   = false;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String code 	 	= 	bean.getMaterialGroupSpCode().toUpperCase();
			String description 	=  bean.getMaterialGroupSpDesc().toUpperCase();
			StringBuffer qry			=	new StringBuffer();
			if(bean.getMaterialGroupSpId() !=null){
				
				qry.append("select materialGroupSpId from MasterMaterialGroupSpTbl e where ((UPPER(e.materialGroupSpCode)='"+ code+"') or (UPPER(materialGroupSpDesc)='"+description+"')) and materialGroupSpId!="+bean.getMaterialGroupSpId()+"");
			}else{
				
				qry.append("select materialGroupSpId from MasterMaterialGroupSpTbl e where (UPPER(e.materialGroupSpCode)='"+ code+"') or (UPPER(materialGroupSpDesc)='"+description+"')");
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
	 * To Display Material Group Sp based on Material Group Sp id
	 * @param Material Group Sp id
	 * @return
	 */
	public ArrayList<MasterMaterialGroupSpTbl> display(long materialGroupSpId)	{
		
		ArrayList<MasterMaterialGroupSpTbl> list 	=	new ArrayList<MasterMaterialGroupSpTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialGroupSpTbl e where e.materialGroupSpId='"+materialGroupSpId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialGroupSpTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}
	
	public Object[] getMaterialGroupDetailsAudit(String materialGroupSpCode) {
		
		ArrayList<MasterMaterialGroupSpTbl> sl = null;
		Object[] bean 			=	null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       	=	"select l.materialGroupSpCode,l.materialGroupSpDesc,l.isStockable from MasterMaterialGroupSpTbl l where l.materialGroupSpCode='"+materialGroupSpCode+"'";
			Query objqry        =	session.createQuery(qry);
			objqry.uniqueResult();
			sl 				=	(ArrayList)objqry.list();
			Iterator it 		=	sl.iterator(); 			 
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
		
		List<MasterMaterialGroupSpTbl> screeningList = 	null;
		List<MasterMaterialGroupSpTbl> screeningListSize = 	null;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterMaterialGroupSpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.materialGroupSpCode) like '%"+searchString+"%') or (UPPER(e.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			
				case 1:
					queryBuf.append(" order by e.materialGroupSpCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.materialGroupSpDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterMaterialGroupSpTbl>) qry.list();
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


