package com.cgsl.neura.configuration;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.TemplateEditorTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked"})
public class TemplateEditorDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(TemplateEditorDAO.class);

	/**
	 * To Check SpecimenSp code Available 
	 * @param bean
	 * @return
	 */
	public boolean  checkAvailable(String matID) {
		
		boolean checkFlag	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry			=	"select serviceName from TemplateEditorTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId ='"+matID+"'";
			Query objqry 		= 	session.createQuery(qry);
			String matDescExt 		=	(String) objqry.uniqueResult();
			if(matDescExt!=null && !matDescExt.equals("")){
				checkFlag	=	false;
			}else{
				checkFlag	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			checkFlag	=	false;
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return checkFlag;	
	}
	
	/**
	 * To Display Specimen SP based on SpecimenSPId
	 * @param  SpecimenSPId
	 * @return
	 */
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		
		List<TemplateEditorTbl> screeningList 		= 	null;
		List<TemplateEditorTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			 //modify by sagar for checking all services not only for radiology
			StringBuffer queryBuf  		= 	new StringBuffer("from TemplateEditorTbl e where e.masterMaterialGroupSpTbl.materialGroupSpId='38' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(e.serviceName) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%' or UPPER(e.updatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.serviceName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.updatedDatetime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TemplateEditorTbl>) qry.list();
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
	
	public EntityWithPageCount searchCardio(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		
		List<TemplateEditorTbl> screeningList 		= 	null;
		List<TemplateEditorTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			 //modify by sagar for checking all services not only for radiology
			StringBuffer queryBuf  		= 	new StringBuffer("from TemplateEditorTbl e where e.masterMaterialGroupSpTbl.materialGroupSpId='20'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(e.serviceName) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%' or UPPER(e.updatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.serviceName "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.updatedDatetime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TemplateEditorTbl>) qry.list();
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
	public EntityWithPageCount searchNucMed(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		
		List<TemplateEditorTbl> screeningList 		= 	null;
		List<TemplateEditorTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from TemplateEditorTbl e where e.masterMaterialGroupSpTbl.materialGroupSpId='216'  ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(e.serviceName) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%' or UPPER(e.updatedBy) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.serviceName "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.updatedDatetime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TemplateEditorTbl>) qry.list();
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
	
}