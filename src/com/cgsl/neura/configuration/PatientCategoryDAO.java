package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked"})
public class PatientCategoryDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PatientCategoryDAO.class);

	/**
	 * To Check Patient Category 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterPatientcategoryTbl> checkAvailable(MasterPatientcategoryTbl bean) {
		
		ArrayList<MasterPatientcategoryTbl> list 	= 	new ArrayList<MasterPatientcategoryTbl>();
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String patientCategoryCode = 	bean.getPatientCategoryCode().toUpperCase();
			
			String qry			=	"";
			qry					=	"from MasterPatientcategoryTbl e where (UPPER(e.patientCategoryCode)='"+patientCategoryCode+"') or (UPPER(e.patientCategoryDesc)='"+bean.getPatientCategoryDesc().toUpperCase()+"') ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPatientcategoryTbl>) objqry.list();
			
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
	
	/**
	 * To Display Patient Category
	 * @param patientCategoryId
	 * @return
	 */
	public ArrayList<MasterPatientcategoryTbl> display(int patientCategoryId)	{
		
		ArrayList<MasterPatientcategoryTbl> list 	=	new ArrayList<MasterPatientcategoryTbl>();
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterPatientcategoryTbl e where e.patientCategoryId='"+patientCategoryId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPatientcategoryTbl>) objqry.list();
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

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPatientcategoryTbl> screeningList= 	null;
		List<MasterPatientcategoryTbl> screeningListSize         =         null;

		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPatientcategoryTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.patientCategoryCode) like '%"+searchString+"%') or (UPPER(e.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(to_char(e.amount)) like '%"+searchString+"%') or (UPPER(e.msGlAccountSpTbl.glAccountSpDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by UPPER(e.patientCategoryCode) "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by UPPER(e.patientCategoryDesc) "+sortDirection+"");
					break;
				case 3:
					queryBuf.append("order by e.amount "+sortDirection+"");
					break;
				case 4:
					queryBuf.append("order by e.msGlAccountSpTbl.glAccountSpDesc " +sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.patientCategoryId desc");
					break;
						
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.patientCategoryId) from MasterPatientcategoryTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			screeningListSize=session.createQuery(query).list();
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterPatientcategoryTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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