package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.DischargeSummaryTbl;
import com.cgsl.neura.bean.MasterDischargeSummaryTbl;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author Anil Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})

public class TestParameterDisDAO {
	/**
	 * To check test parameter details with test parameter description  
     * @param code object .
     * @return boolean.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(TransactionTypeDAO.class);
	public boolean checkRecordAvailability(MasterTestParametersTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	 Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
		
			String description		= 	bean.getParameterLongDesc().toUpperCase();	
			String sdescription		= 	bean.getParamShortDesc().toUpperCase();	
			StringBuffer qry		=   new StringBuffer();
			
			if(bean.getTestParamId()!= null){
				qry.append("select testParamId from MasterTestParametersTbl e where ((UPPER(e.parameterLongDesc)='"+ description+"') or (UPPER(e.paramShortDesc)='"+sdescription+"')) and testParamId !="+bean.getTestParamId()+"");
			}else{
				qry.append("select testParamId from MasterTestParametersTbl e where (UPPER(e.parameterLongDesc)='"+ description+"') or (UPPER(e.paramShortDesc)='"+sdescription+"') ");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}		
		return flag;
	}	
	
	
	
	
	/**
	 * To check Discharge Summary details with Discharge Summary description  
     * @param code object .
     * @return boolean.
     */
	
	public boolean checkRecordAvailability1(MasterDischargeSummaryTbl bean) {
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	 Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
		
			String description		= 	bean.getDiscDesc().toUpperCase();	
			StringBuffer qry		=   new StringBuffer();
			
			if(bean.getDisSummaryId()!= null){
				qry.append("select disSummaryId from MasterDischargeSummaryTbl e where ((UPPER(e.discDesc)='"+ description+"')) and disSummaryId !="+bean.getDisSummaryId()+"");
			}else{
				qry.append("select disSummaryId from MasterDischargeSummaryTbl e where (UPPER(e.discDesc)='"+ description+"')");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}		
		return flag;
	}
	
	
	/**
	 * To check test parameter details with test parameter description  
     * @param code object .
     * @return boolean.
     */
	public boolean checkUpdateRecordAvailability(MasterTestParametersTbl bean) {
		boolean flag					=	false;
		ArrayList<MasterTestParametersTbl> list					= 	null;
		Session session 				= 	null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList<MasterTestParametersTbl>)session.createQuery("from  MasterTestParametersTbl m where ( (UPPER(m.parameterLongDesc)='"+bean.getParameterLongDesc().toUpperCase()+"') or (UPPER(m.paramShortDesc)='"+bean.getParamShortDesc().toUpperCase()+"') ) and m.testParamId!='"+bean.getTestParamId()+"'").list();
			if(list.size()>0){
				flag					=	true;
			}
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
		return flag;
	}
	/**
	 * To get testparameter details with testparameter id  
     * @param code object .
     * @return MasterTestTbl.
     */
	public MasterTestParametersTbl display(MasterTestParametersTbl bean) {
		Session session 				= 	null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			bean						=	(MasterTestParametersTbl)session.createQuery("from MasterTestParametersTbl m where m.testParamId='"+bean.getTestParamId()+"' ").uniqueResult();
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
		return bean;
	}
	/**
	 * To get DischargeSummary details with DischargeSummary id  
     * @param code object .
     * @return MasterDischargeSummaryTbl.
     */
	public MasterDischargeSummaryTbl display(MasterDischargeSummaryTbl bean) {
		Session session 				= 	null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			bean						=	(MasterDischargeSummaryTbl)session.createQuery("from MasterDischargeSummaryTbl m where m.disSummaryId='"+bean.getDisSummaryId()+"' ").uniqueResult();
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
		return bean;
	}
	
	public MasterDischargeSummaryTbl display1(MasterDischargeSummaryTbl bean) {
		Session session 				= 	null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			bean						=	(MasterDischargeSummaryTbl)session.createQuery("from MasterDischargeSummaryTbl m where m.disSummaryId='"+bean.getDisSummaryId()+"' ").uniqueResult();
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
		return bean;
	}
	/**
	 * To get Test details from Audit using test id
     * @param code String .
     * @return Object.
     */
	public Object[] getTestParametersDetailsAudit(Integer id) {
		
		ArrayList<MasterTestTbl> li 	= 	null;
		Object[] bean 					= 	null;
		Session session 				= 	null;
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       			= 	"select d.masterUomLabTbl.uomId,d.parameterLongDesc,d.isQuantitative,d.isQualitative,d.lowerLimit,"+
											"d.upperLimit,d.qualitativeResult,d.paramShortDesc,d.isText,d.testParamId "+
											" from MasterTestParametersTbl d where d.testParamId="+id+"";
			Query query         		= 	session.createQuery(qry);
			query.uniqueResult();
			 li 						= 	(ArrayList)query.list();
			 Iterator it 				= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 					=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
		return bean;
	}
	
	/*Test parameters assign to test methods*/
	/**
	 * To check test parameter details with test   
     * @param code object .
     * @return boolean.
     */
	public boolean checkAssignRecordAvailability(AssignParametersTbl bean ) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from  AssignParametersTbl a where a.masterTestTbl.testId="+bean.getMasterTestTbl().getTestId()+" ").list();
			if(list.size()>0)
				isexist					=	true;
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
		return isexist;
	}
	/**
	 * To get test parameter list by test id   
     * @param code object .
     * @return String.
     */
	public String search(AssignParametersTbl bean) {
		ArrayList list 					= 	null;
		Session session 				= 	null;
		String listOfParameters 		= 	"";
		try{
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list 						= 	(ArrayList)session.createQuery("select a.masterTestParametersTbl.testParamId from AssignParametersTbl a where a.masterTestTbl.testId='"+bean.getMasterTestTbl().getTestId()+"'").list();
			if(list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0)
						listOfParameters = list.get(i).toString();
					else
						listOfParameters = listOfParameters+","+list.get(i).toString();  
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
			return listOfParameters;
	}
	/**
	 * To delete test parameter list by test id   
     * @param code object .
     * @return .
     */
	public void delete(AssignParametersTbl bean){
		Session session 				= 	null;
		try{
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("delete from AssignParametersTbl a where a.masterTestTbl.testId='"+bean.getMasterTestTbl().getTestId()+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
	}
	
	/**
	 * To delete test parameter list by test id   
     * @param code object .
     * @return .
     */
	public void deleteParamsValues(Integer id){
		Session session 				= 	null;
		try{
			
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("delete from ParametersValueTbl a where a.masterTestParametersTbl.testParamId='"+id+"'").executeUpdate();
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.clear();session.close();
	    	 }
	     }
	}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterTestParametersTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterTestParametersTbl e");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(e.parameterLongDesc) like '%"+searchString+"%') or (UPPER(e.paramShortDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.parameterLongDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.paramShortDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.Quantitative "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.Qualitative "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.testParamId) from MasterTestParametersTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.paramShortDesc) like '%"+searchString+"%') or (UPPER(e.parameterLongDesc) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterTestParametersTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	
	public EntityWithPageCount searchDischarge(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterDischargeSummaryTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterDischargeSummaryTbl e");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(e.discDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.disSummaryId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.discDesc "+sortDirection+"");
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
					queryBuf.append(" order by e.updateDate "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.disSummaryId) from MasterDischargeSummaryTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.discDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterDischargeSummaryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	public boolean checkRecordAvailability2(DischargeSummaryTbl bean) {
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	 Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
		
			int description		= 	bean.getDisSummaryId();	
			StringBuffer qry		=   new StringBuffer();
			
			
			if(bean.getDisSummaryId()!= null){
				qry.append("select disSummaryId from DischargeSummaryTbl e where ((e.discdesc)='"+ description+"') and e.disSummaryId !="+bean.getDisSummaryId()+"");
			}else{
				qry.append("select disSummaryId from DischargeSummaryTbl e where ((e.discdesc)='"+ description+"')");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			   util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}		
		return flag;
	}
	
	//added by Jyotheswar For Lab Comments.
	
}