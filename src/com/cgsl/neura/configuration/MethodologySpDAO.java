package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.MasterMethodologySpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked",	"rawtypes"})
	
	public class MethodologySpDAO {
		org.apache.log4j.Logger log	=	Logger.getLogger(MethodologySpDAO.class);

		/**
		 * To Check MethodologySp code Available 
		 * @param bean
		 * @return
		 */
		public boolean  checkAvailable(MasterMethodologySpTbl bean) {
			
			ArrayList list 	= 	new ArrayList();
			boolean flag    =   false;
			Utility	util							=	Utility.getInstance();
			Session session = 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				
				String code 	 = 	bean.getMethodologySpCode().toUpperCase();
				String description =  bean.getMethodologySpDesc().toUpperCase();
				StringBuffer  qry	=	new StringBuffer();
				if(bean.getMethodologySpId()!=null){
					qry.append("select methodologySpId from MasterMethodologySpTbl s where ((UPPER(s.methodologySpCode)='"+ code+"') or (UPPER(s.methodologySpDesc)='"+description+"')) and methodologySpId !="+bean.getMethodologySpId()+"");
				}else{
					qry.append("select methodologySpId from MasterMethodologySpTbl s where (UPPER(s.methodologySpCode)='"+ code+"') or (UPPER(s.methodologySpDesc)='"+description+"') ");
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
		 * To Display methodology based on MethodologySPId
		 * @param  MethodologySPId
		 * @return
		 */
		public ArrayList<MasterMethodologySpTbl> display(int methodologySpId)	{
			
			Utility	util							=	Utility.getInstance();
			ArrayList<MasterMethodologySpTbl> list 	=	new ArrayList<MasterMethodologySpTbl>();
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String qry 			= 	"from MasterMethodologySpTbl s where s.methodologySpId='"+methodologySpId+"'";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterMethodologySpTbl>) objqry.list();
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
			
			
			List<MasterMethodologySpTbl> screeningList 		= 	null;
			List<MasterMethodologySpTbl> screeningListSize 	= 	null;
			Utility	util							=	Utility.getInstance();
			Session session  						=	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterMethodologySpTbl s ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(s.methodologySpDesc) like '%"+searchString+"%') or (UPPER(s.methodologySpCode) like '%"+searchString+"%') or (UPPER(s.generatedBy) like '%"+searchString+"%') or (UPPER(s.updatedBy) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by s.methodologySpCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by s.methodologySpDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by s.generatedBy "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by s.updatedBy "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by s.generatedDate "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by s.updatedDatetime "+sortDirection+"");
					
						break;
						default:
							queryBuf.append(" order by s.generatedTime desc ");
							break;
							}
				String query			=	queryBuf.toString();
				
				screeningListSize=session.createQuery(query).list();
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterMethodologySpTbl>) qry.list();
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
			ArrayList<MasterMethodologySpTbl> li = null;
			Object[] bean = null;
			Session session 					= 	null;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"select m.methodologySpCode,m.methodologySpDesc from MasterMethodologySpTbl m where m.methodologySpCode='"+code+"'";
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
	
