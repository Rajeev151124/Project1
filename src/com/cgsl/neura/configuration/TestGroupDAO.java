package com.cgsl.neura.configuration;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;


/**
 * @author Anil Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class TestGroupDAO {
	/**
	 * To save testgroup details   
     * @param code object .
     * @return integer.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(TestGroupDAO.class);
	public int saveTestGroup(MasterTestgroupTbl bean) throws SQLException{
		Integer testGroupId					=	0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
	    	session.beginTransaction();
	    	session.save(bean);
	    	testGroupId						=	bean.getTestgroupId();
	    	session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return testGroupId;
	}
	/**
	 * To check testgroup details with test description  
     * @param code object .
     * @return boolean.
     */
	public boolean checkRecordAvailability(MasterTestgroupTbl bean){
    boolean flag=false;
    ArrayList<MasterTestgroupTbl> list		=	new ArrayList<MasterTestgroupTbl>();
    Session session 					= 	HibernateUtil.getSessionFactory().openSession();
	try{
		session.beginTransaction();
		list								=	(ArrayList<MasterTestgroupTbl>)session.createQuery("from MasterTestgroupTbl m where (UPPER(m.testGroupDesc)='"+bean.getTestGroupDesc()+"')").list();
		if(list.size()>0){
			flag							=	true;
		}	
		session.getTransaction().commit();
    }catch(Exception e){
    	session.getTransaction().rollback();
    	log.error(e);
		flag								=	false;
	}finally{
   	 if(session.isOpen()){
		 session.close();
	 }
 }
	return flag;
	}
	/**
	 * To check testgroup details with test description  
     * @param code object .
     * @return boolean.
     */
	public boolean checkRecordAvailabilityForUpdate(MasterTestgroupTbl bean){
	    boolean flag						=	false;
	    ArrayList<MasterTestgroupTbl> list	=	new ArrayList<MasterTestgroupTbl>();
	    Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list							=	(ArrayList<MasterTestgroupTbl>)session.createQuery("from MasterTestgroupTbl m where (UPPER(m.testGroupDesc)='"+bean.getTestGroupDesc()+"') and m.testgroupId !='"+bean.getTestgroupId()+"'").list();
			if(list.size()>0){
				flag						=	true;
			}
			session.getTransaction().commit();
	    }catch(Exception e){
	    	session.getTransaction().rollback();
	    	log.error(e);
			flag=false;
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return flag;
		}
	/**
	 * To get tesetgroup details with store id  
     * @param code object .
     * @return MasterTestgroupTbl.
     */
	public MasterTestgroupTbl getTestGroupDetails(MasterTestgroupTbl vo){
		
		Session session 					= 	null;
		try{
			session 						= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			vo								=	(MasterTestgroupTbl)session.createQuery("from MasterTestgroupTbl m where m.testgroupId="+vo.getTestgroupId()+"").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	e.printStackTrace();}
		return vo;
	}
	public void delete(MasterTestgroupTbl bean) throws SQLException{
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Query qry						=	session.createQuery("delete from MasterTestgroupTestTbl t where t.masterTestgroupTbl.testgroupId='"+bean.getTestgroupId()+"'");
			qry.executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
	}
	/**
	 * To get TestGroup details from Audit using test id
     * @param code String .
     * @return Object.
     */
	public Object[] getTestGroupDetailsAudit(Integer id) {
		
		ArrayList<MasterTestTbl> li 		= 	null;
		Object[] bean 						= 	null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select d.masterMaterialServiceHeaderTbl.materialServiceId,d.masterLabTbl.labId,d.masterContainerTypeTbl.containerTypeId,d.masterLocationTbl.locationId,d.masterTestMethodTbl.testMethodId,d.masterSampleTypeTbl.sampleTypeId,"+
												"d.testGroupDesc,d.sampleCollectionRequired,d.outSourceSampled,"+
												"d.exceptedTimeDays,d.volumeRequired,d.resultType "+
												" from MasterTestgroupTbl d where d.testgroupId="+id+"";
			Query query         			= 	session.createQuery(qry);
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
	/**
	 * To get test id from MasterTestGroupTest details with testGroup   
     * @param code object .
     * @return list.
     */
	 public ArrayList testGroupToTestDetails(Integer id) {
			ArrayList li = null;			
			Session session 				= 	null;
			try {
				session  					=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       			= 	"select a.masterTestTbl.testId from MasterTestgroupTestTbl a where a.masterTestgroupTbl.testgroupId ='"+id+"'";
				Query query                 =  session.createQuery(qry); 				
				 li 						= 	(ArrayList)query.list();
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
		    	 if(session.isOpen()){
		    		 session.close();
		    	 }
		     }
			return li;
		}
	 
	 public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterTestgroupTbl> screeningList = 	null;
			int listSize							=	0;
			Session session 					= 	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterTestgroupTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.testGroupDesc) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.testGroupDesc "+sortDirection+"");
						break;
				}
				
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.testgroupId) from MasterTestgroupTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.testGroupDesc) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(size!=null){
					listSize			=	size.intValue();
				}
				String query			=	queryBuf.toString();
				
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterTestgroupTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			}finally{
		    	 if(session.isOpen()){
		    		 session.close();
		    	 }
		     }
			return new EntityWithPageCount(screeningList,listSize);
		}
}