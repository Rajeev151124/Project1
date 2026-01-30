package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPatientSchemeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class PatientSchemeDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(PatientSchemeDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
	
	public ArrayList<MasterPatientSchemeTbl> checkAvailable(MasterPatientSchemeTbl bean) {
		
		ArrayList<MasterPatientSchemeTbl> list 	= 	new ArrayList<MasterPatientSchemeTbl>();
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			int patientSchemeId = 	bean.getPatientSchemeId();
			int SchemeId 		= 	bean.getMasterSchemeTbl().getSchemeId();
			String qry			=	"";
			qry					=	"from MasterPatientSchemeTbl e where (UPPER(e.patientSchemeId)='"+patientSchemeId+"') and (UPPER(e.masterSchemeTbl.schemeId)='"+SchemeId+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPatientSchemeTbl>) objqry.list();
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
	
	public ArrayList<MasterPatientSchemeTbl> checkAvailableUpdate(MasterPatientSchemeTbl bean) {
		
		ArrayList<MasterPatientSchemeTbl> list 	= 	new ArrayList<MasterPatientSchemeTbl>();
		Session session					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null && bean.getPatientSchemeId()!=null){
				queryBuf.append("from MasterPatientSchemeTbl s where s.patientSchemeId ='"+bean.getPatientSchemeId()+"'");
				
				if(bean.getMasterSchemeTbl()!=null && bean.getMasterSchemeTbl().getSchemeId()!=null){
					queryBuf.append(" and s.patientSchemeId="+bean.getMasterSchemeTbl().getSchemeId());
				}
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
		return list;	
	}
	
	/**
	 * To Display scheme
	 * @param rateId
	 * @return
	 */
	public ArrayList<MasterPatientSchemeTbl> display(int patientSchemeId)	{
		
		ArrayList<MasterPatientSchemeTbl> list 	=	new ArrayList<MasterPatientSchemeTbl>();
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterPatientSchemeTbl e where e.patientSchemeId='"+patientSchemeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPatientSchemeTbl>) objqry.list();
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
		
		List<MasterPatientSchemeTbl> screeningList 	= 	null;
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPatientSchemeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterSchemeTbl.schemeDesc) like '%"+searchString+"%') or (UPPER(e.validityFrom) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterSchemeTbl.schemeDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.validityFrom "+sortDirection+"");
					break;					
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.patientSchemeId) from MasterPatientSchemeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterSchemeTbl.schemeDesc) like '%"+searchString+"%') or (UPPER(e.validityFrom) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPatientSchemeTbl>) qry.list();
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
