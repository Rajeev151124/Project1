package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterMedicalInstructionTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked",	"rawtypes"})
	
	public class MedicalInstructionDAO {
	Utility	util							=	new Utility();
//	org.apache.log4j.Logger log	=	Logger.getLogger(LifeStyleDAO.class);
	org.apache.log4j.Logger log	=	Logger.getLogger(MedicalInstructionDAO.class);
	/**
	 * To Check MethodologySp code Available 
	 * @param bean
	 * @return
	 */
	/*public Long fetch() {
		log.info("-----: fetch Method :-----");
		ArrayList list              			 =   null;
		Long comNo=0l;
		Long comNo1=0l;
		try{
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			log.info("......................................");
		    list			    =   (ArrayList)session.createQuery("select max(c.medicalInstructionId) from MasterMedicalInstructionTbl c").list();
		     comNo1 =  Long.parseLong((String) list.get(0));
		     if(comNo1!=null){
		    	 comNo =  Long.parseLong((String) list.get(0));
		     }else{
		    	 comNo =  0l;
		     }
		    session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return comNo;
	}*/
	public String fetch() {
		log.info("-----: fetch Method :-----");
		ArrayList list              			 =   null;
		String code="";
		try{
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			log.info("......................................");
		    list			    =   (ArrayList)session.createQuery("select max(e.medicalInstructionId) from MasterMedicalInstructionTbl e").list();
		     if(list!=null && list.size()>0 && list.get(0)!=null){
		    	 Integer s = (Integer)list.get(0);
		    	 MasterMedicalInstructionTbl st=(MasterMedicalInstructionTbl)util.getObject("MasterMedicalInstructionTbl", "medicalInstructionId", "", s, 0l);
		    	 if(st!=null){
		    		 code = st.getMedicalInstructionCode();
		    		 code = String.valueOf(Long.parseLong(code)+1);
		    	 }
		     }else{
		    	  code =  "";
		     }
		    session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return code;
	}
	public ArrayList<MasterMedicalInstructionTbl> checkAvailable(MasterMedicalInstructionTbl bean) {
		log.info("-----: checkAvailable Method :-----");
		ArrayList<MasterMedicalInstructionTbl> list 	= 	new ArrayList<MasterMedicalInstructionTbl>();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();	
				String medicalInstructionDesc	=	bean.getMedicalInstructionDesc().toUpperCase();
			    String qry			    =	"";
				qry					    =	"from MasterMedicalInstructionTbl e where  UPPER(e.medicalInstructionDesc)='"+medicalInstructionDesc+"' ";
				Query objqry 		    = 	session.createQuery(qry);
				list 				    =	(ArrayList<MasterMedicalInstructionTbl>) objqry.list();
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
	 * To Display methodology based on MethodologySPId
	 * @param  MethodologySPId
	 * @return
	 */
	public ArrayList<MasterMedicalInstructionTbl> display(int medicalInstructionId)	{
		log.info("-----: display Method :-----");
		Session session = null;
		ArrayList<MasterMedicalInstructionTbl> list 	=	new ArrayList<MasterMedicalInstructionTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterMedicalInstructionTbl e where e.medicalInstructionId='"+medicalInstructionId+"' ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMedicalInstructionTbl>) objqry.list();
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

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Date date,Integer userLocId) {
		log.info("-----: search Method :-----");
		List<MasterMedicalInstructionTbl> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterMedicalInstructionTbl e ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause1 ? " where " : " and ");
				queryBuf.append(" (UPPER(e.medicalInstructionDesc) like '%"+searchString+"%') or (UPPER(e.medicalInstructionCode) like '%"+searchString+"%') or  (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.medicalInstructionCode "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by e.medicalInstructionDesc "+sortDirection);
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection);
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection);
					break;
				case 5:
					queryBuf.append(" order by e.updatedBy "+sortDirection);
					break;
				case 6:
					queryBuf.append(" order by e.updatedDate "+sortDirection);
					break;	
				default:
					queryBuf.append(" order by e.medicalInstructionId desc");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.medicalInstructionId) from MasterMedicalInstructionTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.medicalInstructionDesc) like '%"+searchString+"%') or (UPPER(e.medicalInstructionCode) like '%"+searchString+"%') or  (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') "); 
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterMedicalInstructionTbl>) qry.list();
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
	
