package com.cgsl.neura.configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.MasterMlcTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
/**
 * @author Ajay Kumar
 *
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class MlcTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MlcTypeDAO.class);

	/**
	 * To Check Mlc Type Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterMlcTypeTbl> checkAvailable(MasterMlcTypeTbl bean) {
		
		ArrayList<MasterMlcTypeTbl> list 	= 	new ArrayList<MasterMlcTypeTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String mlcTypeDesc 	= 	bean.getMlcTypeDesc().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterMlcTypeTbl e where (UPPER(e.mlcTypeDesc)='"+mlcTypeDesc+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMlcTypeTbl>) objqry.list();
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
	/**
	 * To Check Save Mlc Type code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterMlcTypeTbl> saveCheckAvailable(MasterMlcTypeTbl bean) {
		
		ArrayList<MasterMlcTypeTbl> list 	= 	new ArrayList<MasterMlcTypeTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String mlcTypeDesc		=	bean.getMlcTypeDesc().toUpperCase();
			String mlcTypeCode		=	bean.getMlcTypeCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterMlcTypeTbl e where UPPER(e.mlcTypeDesc)='"+mlcTypeDesc+"' or UPPER(e.mlcTypeCode)='"+mlcTypeCode+"'";
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMlcTypeTbl>) objqry.list();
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
	/**
	 * To Display Mlc Type based on Mlc id
	 * @param mlcTypeId
	 * @return
	 */
	public ArrayList<MasterMlcTypeTbl> display(int mlcTypeId)	{
		
		ArrayList<MasterMlcTypeTbl> list 	=	new ArrayList<MasterMlcTypeTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterMlcTypeTbl e where e.mlcTypeId='"+mlcTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMlcTypeTbl>) objqry.list();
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

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterMlcTypeTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterMlcTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.mlcTypeDesc) like '%"+searchString+"%') or (UPPER(e.mlcTypeCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.mlcTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.mlcTypeDesc "+sortDirection+"");   
					break;
				default:
					queryBuf.append(" order by e.mlcTypeCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.mlcTypeId) from MasterMlcTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.mlcTypeDesc) like '%"+searchString+"%') or (UPPER(e.mlcTypeCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterMlcTypeTbl>) qry.list();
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
	/**
	 * get Mlc Type details  
	 * @return object
	 */
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterMlcTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.mlcTypeCode,a.mlcTypeDesc from MasterMlcTypeTbl a where a.mlcTypeCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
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
}