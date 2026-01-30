package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPatientSourceTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class PatientSourceDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PatientSourceDAO.class);

	/**
	 * To Check Patient Source Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterPatientSourceTbl> checkAvailable(MasterPatientSourceTbl bean) {
	    ArrayList<MasterPatientSourceTbl> list = new ArrayList<>();
	    Session session = null;
	    try {
	        session = HibernateUtil.getSessionFactory().openSession();
	        session.beginTransaction();
	        String hql = "FROM MasterPatientSourceTbl e WHERE upper(e.patientSourceCode) = :code OR upper(e.patientSourceDesc) = :desc";
	        Query query = session.createQuery(hql);
	        query.setParameter("code", bean.getPatientSourceCode().toUpperCase());
	        query.setParameter("desc", bean.getPatientSourceDesc().toUpperCase());
	        list = (ArrayList<MasterPatientSourceTbl>) query.list();
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        if (session != null && session.getTransaction().isActive()) {
	            session.getTransaction().rollback();
	        }
	        //log.error("Error checking patient source availability: ", e);
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }
	    return list;
	}

	
	/**
	 * To Display Patient Source
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterPatientSourceTbl> display(int patientSourceId)	{
		
		ArrayList<MasterPatientSourceTbl> list 	=	new ArrayList<MasterPatientSourceTbl>();
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterPatientSourceTbl e where e.patientSourceId='"+patientSourceId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPatientSourceTbl>) objqry.list();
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
		
		List<MasterPatientSourceTbl> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPatientSourceTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.patientSourceCode) like '%"+searchString+"%') or (UPPER(e.patientSourceDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
			 case 1:
			        queryBuf.append(" order by UPPER(e.patientSourceCode) "+sortD+"");
			        break;
			    case 2:
			        queryBuf.append(" order by UPPER(e.patientSourceDesc) "+sortDirection+"");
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
			        queryBuf.append(" order by e.updatedDate "+sortDirection+"");
			        break;
			     default:
			    	 queryBuf.append(" order by e.patientSourceId desc");
			        break;
			        	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.patientSourceId) from MasterPatientSourceTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.patientSourceCode) like '%"+searchString+"%') or (UPPER(e.patientSourceDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPatientSourceTbl>) qry.list();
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
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterPatientSourceTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.patientSourceCode,a.patientSourceDesc from MasterPatientSourceTbl a where a.patientSourceCode='"+code+"'";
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