package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCleaningTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class CleaningDAO {

		
		org.apache.log4j.Logger log	=	Logger.getLogger(CleaningDAO.class);
		Utility	util							=	Utility.getInstance();
		/**
		 * To Display Cleaning based on Cleaning id
		 * @param cleaningId
		 * @return
		 */
		public ArrayList<MasterCleaningTbl> display(int cleaningId)	{
			
			ArrayList<MasterCleaningTbl> list 	=	new ArrayList<MasterCleaningTbl>();
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String qry 			= 	"from MasterCleaningTbl e where e.cleaningId='"+cleaningId+"'";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterCleaningTbl>) objqry.list();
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
			
			List<MasterCleaningTbl> screeningList 		= 	null;
			List<MasterCleaningTbl> screeningListSize 	= 	null;
			Session session  						=	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterCleaningTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.cleaningDesc) like '%"+searchString+"%') or (UPPER(e.cleaningCode) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.cleaningCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.cleaningDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.cleaningId desc");
						break;
				}
				String query			=	queryBuf.toString();
				
				screeningListSize=session.createQuery(query).list();
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterCleaningTbl>) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return new EntityWithPageCount(screeningList, screeningListSize.size());
		}
		public ArrayList<MasterCleaningTbl> checkAvailable(MasterCleaningTbl bean) {
			
			ArrayList<MasterCleaningTbl> list 	= 	new ArrayList<MasterCleaningTbl>();
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String qry			=	"";
				if(bean!=null){
					
					
					if(bean.getCleaningId()!=null){
						qry					=	"from  MasterCleaningTbl e where ((UPPER(e.cleaningCode)='"+bean.getCleaningCode().toUpperCase()+"') or (UPPER(e.cleaningDesc)='"+bean.getCleaningDesc().toUpperCase()+"')) and e.cleaningId!="+bean.getCleaningId();
					}else{
						qry					=	"from  MasterCleaningTbl e where (UPPER(e.cleaningCode)='"+bean.getCleaningCode().toUpperCase()+"') or (UPPER(e.cleaningDesc)='"+bean.getCleaningDesc().toUpperCase()+"')";
					}
					
					Query objqry 		= 	session.createQuery(qry);
					list 				=	(ArrayList<MasterCleaningTbl>) objqry.list();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return list;	
		}
		
	}


