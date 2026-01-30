package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSpecimenVolSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class SpecimenVolDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SpecimenVolDAO.class);

	/**
	 * To Check SpecimenSp code Available 
	 * @param bean
	 * @return
	 */
	public boolean  checkAvailable(MasterSpecimenVolSpTbl bean) {
		
		ArrayList list 	= 	new ArrayList();
		boolean flag    =   false;
		Utility	util							=	Utility.getInstance();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			
			String code 	 = 	bean.getSpecimanVolSpCode().toUpperCase();
			String description =  bean.getSpecimenVolSpDesc().toUpperCase();
			StringBuffer  qry	=	new StringBuffer();
			if(bean.getSpecimenVolSpId()!=null){
				qry.append("select specimenVolSpId from MasterSpecimenVolSpTbl e where ((UPPER(e.specimanVolSpCode)='"+ code+"') or (UPPER(e.specimenVolSpDesc)='"+description+"')) and specimenVolSpId !="+bean.getSpecimenVolSpId()+"");
			}else{
				qry.append("select specimenVolSpId from MasterSpecimenVolSpTbl e where (UPPER(e.specimanVolSpCode)='"+ code+"') or (UPPER(e.specimenVolSpDesc)='"+description+"') ");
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
	public ArrayList<MasterSpecimenVolSpTbl> display(int specimenVolSpId)	{
		
		Utility	util							=	Utility.getInstance();
		ArrayList<MasterSpecimenVolSpTbl> list 	=	new ArrayList<MasterSpecimenVolSpTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterSpecimenVolSpTbl e where e.specimenVolSpId='"+specimenVolSpId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSpecimenVolSpTbl>) objqry.list();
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
		
		
		List<MasterSpecimenVolSpTbl> screeningList 		= 	null;
		List<MasterSpecimenVolSpTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSpecimenVolSpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.specimenVolSpDesc) like '%"+searchString+"%') or (UPPER(e.specimanVolSpCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.specimanVolSpCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.specimenVolSpDesc "+sortDirection+"");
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
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterSpecimenVolSpTbl>) qry.list();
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
		ArrayList<MasterSpecimenVolSpTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.specimanVolSpCode,a.specimenVolSpDesc from MasterSpecimenVolSpTbl a where a.specimanVolSpCode='"+code+"'";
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