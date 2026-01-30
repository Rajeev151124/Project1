package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSpecimenSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class SpecimenSpDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SpecimenSpDAO.class);

	/**
	 * To Check SpecimenSp code Available 
	 * @param bean
	 * @return
	 */
	public boolean  checkAvailable(MasterSpecimenSpTbl bean) {
		
		ArrayList list 	= 	new ArrayList();
		boolean flag    =   false;
		Utility	util							=	Utility.getInstance();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String code 	 = 	bean.getSpecimenSpCode().toUpperCase();
			String description =  bean.getSpecimenSpDesc().toUpperCase();
			StringBuffer  qry	=	new StringBuffer();
			if(bean.getSpecimenSpId()!=null){
				qry.append("select specimenSpId from MasterSpecimenSpTbl e where ((UPPER(e.specimenSpCode)='"+ code+"') or (UPPER(specimenSpDesc)='"+description+"')) and specimenSpId !="+bean.getSpecimenSpId()+"");
			}else{
				qry.append("select specimenSpId from MasterSpecimenSpTbl e where (UPPER(e.specimenSpCode)='"+ code+"') or (UPPER(specimenSpDesc)='"+description+"') ");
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
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return flag;	
	}
	
	/**
	 * To Display Specimen SP based on SpecimenSPId
	 * @param  SpecimenSPId
	 * @return
	 */
	public ArrayList<MasterSpecimenSpTbl> display(int specimenSpId)	{
		
		Utility	util							=	Utility.getInstance();
		ArrayList<MasterSpecimenSpTbl> list 	=	new ArrayList<MasterSpecimenSpTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterSpecimenSpTbl e where e.specimenSpId='"+specimenSpId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSpecimenSpTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		
		List<MasterSpecimenSpTbl> screeningList 		= 	null;
		List<MasterSpecimenSpTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSpecimenSpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.specimenSpDesc) like '%"+searchString+"%') or (UPPER(e.specimenSpCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.specimenSpCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.specimenSpDesc "+sortDirection+"");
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
				case 6:
					queryBuf.append(" order by e.updatedDatetime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterSpecimenSpTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterSpecimenSpTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.specimenSpCode,a.specimenSpDesc from MasterSpecimenSpTbl a where a.specimenSpCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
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
		return bean;
	}
	
}