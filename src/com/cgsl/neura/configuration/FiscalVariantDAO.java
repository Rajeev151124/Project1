package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCompanyFyAssgnmtTbl;
import com.cgsl.neura.bean.MasterFyVariantTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
/**
 * @author Anil Kumar T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class FiscalVariantDAO {
	/**
     * @param check avalability of Fiscal Varient for not allowing duplicate code .
     * @return boolean flag.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(FiscalVariantDAO.class);
	public ArrayList checkAvailableFV(String id) {
		ArrayList list			=	null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list				=	(ArrayList)session.createQuery("from MasterFyVariantTbl f where f.fyVariantCode='"+id+"'").list();
			session.getTransaction().commit();
		}catch (Exception e) {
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
	 * To get MasterFyVariantTbl details from Audit using Fy Code
     * @param code String .
     * @return Object.
     */
	public Object[] getFyVarientDetailsAudit(String code) {
		ArrayList<MasterFyVariantTbl> li 	= null;
		Object[] bean 			= 	null;
		Session session 		= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       	= 	"select d.fyVariantCode,d.fyVariantDesc,d.noOfPostingPeriods,d.noOfSpecialPeriods from MasterFyVariantTbl d where d.fyVariantCode='"+code+"'";
			Query query         = 	session.createQuery(qry);
			query.uniqueResult();
			 li 				= 	(ArrayList)query.list();
			 Iterator it 		= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 			=	(Object[])it.next();	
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
     * @param display selected fiscal varient.
     * @return MasterFyVariantTbl.
     */
	public MasterFyVariantTbl getFVDetails(MasterFyVariantTbl bean) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean					=	(MasterFyVariantTbl)session.createQuery("from MasterFyVariantTbl f where f.fyVariantId='"+bean.getFyVariantId()+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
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
	 * Checking availability of assignment in previous values with code
	 * @param paramVO
	 * returns boolean
	 */
	public boolean checkRecordAvailability(MasterCompanyFyAssgnmtTbl bean ) {
		ArrayList list			= 	null;
		Session session 		= 	null;
		boolean isexist			=	false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list				=	(ArrayList)session.createQuery(" from  MasterCompanyFyAssgnmtTbl m where m.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"' ").list();
			 if(list.size()>0){
				 isexist		=	true;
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
		 return isexist;
	}
	/**
	 * Serching of service entity and Fiscal variant asignments
	 * @param paramVO
	 * @return String
	 */
	public String searchAssign(MasterCompanyFyAssgnmtTbl bean) {
		ArrayList list 			= 	new ArrayList();
		String listOfParameters = 	"";
		Session session			=	null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list 				= 	(ArrayList)session.createQuery("select f.masterFyVariantTbl.fyVariantId from MasterCompanyFyAssgnmtTbl f where f.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"'").list(); 
			if(list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0){
						listOfParameters= 	list.get(i).toString();
					}else{
						listOfParameters= 	listOfParameters+","+list.get(i).toString();  
					}
				}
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
		return listOfParameters;
	}
	/**
	 * delete assignments of service entity and fiscal varients
	 * @param paramVO
	 */
	public void delete(MasterCompanyFyAssgnmtTbl bean) {
		Session session 		= 	null;
		 try{
			 session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query qry 			=	session.createQuery("delete  from MasterCompanyFyAssgnmtTbl f where f.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"'");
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
	 * To get dept id from DepartmentDivisionAssignmentTbl details with serviceEntity   
     * @param code object .
     * @return list.
     */
	public ArrayList getSeToFyDetailsAudit(MasterCompanyFyAssgnmtTbl vo) {
		ArrayList li 			=	null;			
		Session session 		= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select a.masterFyVariantTbl.fyVariantId from MasterCompanyFyAssgnmtTbl a where a.masterServiceEntityTbl.serviceEntityId ='"+vo.getMasterServiceEntityTbl().getServiceEntityId()+"'";
			Query query         = 	session.createQuery(qry); 				
			 li 				= 	(ArrayList)query.list();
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
		
		List<MasterFyVariantTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterFyVariantTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.fyVariantCode) like '%"+searchString+"%') or (UPPER(e.fyVariantDesc) like '%"+searchString+"%') or (UPPER(e.noOfPostingPeriods) like '%"+searchString+"%') or (UPPER(e.noOfSpecialPeriods) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.fyVariantCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.fyVariantDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.noOfPostingPeriods "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.noOfSpecialPeriods "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.fyVariantId) from MasterFyVariantTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.fyVariantCode) like '%"+searchString+"%') or (UPPER(e.fyVariantDesc) like '%"+searchString+"%') or (UPPER(e.noOfPostingPeriods) like '%"+searchString+"%') or (UPPER(e.noOfSpecialPeriods) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterFyVariantTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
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