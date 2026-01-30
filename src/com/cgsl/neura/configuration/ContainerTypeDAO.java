package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterContainerTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class ContainerTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ContainerTypeDAO.class);

	/**
	 * To Check ContainerSp code Available 
	 * @param bean
	 * @return
	 */
	public boolean  checkAvailable(MasterContainerTypeTbl bean) {
		
		ArrayList list 	= 	new ArrayList();
		boolean flag    =   false;
		Utility	util							=	Utility.getInstance();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String code 	 = 	bean.getContainerSpCode().toUpperCase();
			String description =  bean.getContainerTypeDesc().toUpperCase();
			StringBuffer  qry	=	new StringBuffer();
			if(bean.getContainerTypeId()!=null){
				qry.append(" select containerTypeId from MasterContainerTypeTbl e where ((UPPER(e.containerSpCode)='"+ code+"') or (UPPER(containerTypeDesc)='"+description+"')) and containerTypeId !="+bean.getContainerTypeId()+"");
			}else{
				qry.append("select containerTypeId from MasterContainerTypeTbl e where (UPPER(e.containerSpCode)='"+ code+"') or (UPPER(containerTypeDesc)='"+description+"') ");
			}
			Query objqry 		= 	session.createQuery(qry.toString());
			list 				=	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	= 	false; 
			}else{
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			flag   	= 	false; 
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return flag;	
	}
	
	/**
	 * To Display Container Type based on Container Type id
	 * @param Container Type id
	 * @return
	 */
	public ArrayList<MasterContainerTypeTbl> display(int containerTypeId)	{
		
		Utility	util							=	Utility.getInstance();
		ArrayList<MasterContainerTypeTbl> list 	=	new ArrayList<MasterContainerTypeTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterContainerTypeTbl e where e.containerTypeId='"+containerTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterContainerTypeTbl>) objqry.list();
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
		return list;	
	}

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		
		List<MasterContainerTypeTbl> screeningList 		= 	null;
		List<MasterContainerTypeTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterContainerTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.containerTypeDesc) like '%"+searchString+"%') or (UPPER(e.containerSpCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			    case 0:
				queryBuf.append(" order by e.generatedTime desc");
				  break;
				case 1:
					queryBuf.append(" order by e.containerSpCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.containerTypeDesc "+sortDirection+"");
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
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterContainerTypeTbl>) qry.list();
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
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterContainerTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.containerSpCode,a.containerTypeDesc from MasterContainerTypeTbl a where a.containerSpCode='"+code+"'";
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