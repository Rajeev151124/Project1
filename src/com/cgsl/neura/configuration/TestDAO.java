package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class TestDAO {	
	/**
	 * To check test details with test description  
     * @param code object .
     * @return boolean.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(TestDAO.class);
	public boolean checkRecordAvailability(MasterTestTbl bean){
		boolean flag=false;
		ArrayList<MasterTestTbl> list 		= 	new ArrayList<MasterTestTbl>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery(" from MasterTestTbl t where (UPPER(t.testDesc)='"+bean.getTestDesc()+"')").list();
			if(list.size()>0){
				flag						=	true;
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
		return flag;
	}
	/**
	 * To check test details with test description  
     * @param code object .
     * @return boolean.
     */
	public boolean checkUpdateRecordAvailability(MasterTestTbl bean){
		boolean flag=false;
		ArrayList<MasterTestTbl> list 		= 	new ArrayList<MasterTestTbl>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery(" from MasterTestTbl t where (UPPER(t.testDesc)='"+bean.getTestDesc()+"') and t.testId!='"+bean.getTestId()+"'").list();
			if(list.size()>0){
				flag						=	true;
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
		return flag;
	}
	/**
	 * To get test details with test id  
     * @param code object .
     * @return MasterTestTbl.
     */
	public MasterTestTbl getTestDetails(MasterTestTbl bean){
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			bean=(MasterTestTbl)session.createQuery("from MasterTestTbl test where test.testId='"+bean.getTestId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		
		return bean;
	}
	/**
	 * To get Test details from Audit using test id
     * @param code String .
     * @return Object.
     */
	public Object[] getTestDetailsAudit(Integer id) {
		
		ArrayList<MasterTestTbl> li 		= 	null;
		Object[] bean 						= 	null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select d.masterMaterialServiceHeaderTbl.materialServiceId,d.masterLabTbl.labId,d.masterContainerTypeTbl.containerTypeId,d.masterUomTbl.uomId,d.masterLocationTbl.locationId,d.masterTestMethodTbl.testMethodId,d.masterSampleTypeTbl.sampleTypeId,"+
												"d.testDesc,d.sampleCollectionRequried,d.outSourceSampled,"+
												"d.expectedTimeDays,d.lowerLimit,d.upperLimit,d.volumeRequired,d.resultType "+
												" from MasterTestTbl d where d.testId="+id+"";
			Query query         			= 	session.createQuery(qry);
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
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
		return bean;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterTestTbl> screeningList = 	null;
		List<MasterTestTbl> screeningListSize = 	null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterTestTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.testDesc) like '%"+searchString+"%') or (UPPER(e.expectedTimeDays) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.testDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.expectedTimeDays "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterTestTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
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