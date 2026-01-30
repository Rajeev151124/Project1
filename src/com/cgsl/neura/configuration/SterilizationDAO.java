package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSterilizationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class SterilizationDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SterilizationDAO.class);
	Utility	util							=	Utility.getInstance();
	public ArrayList<MasterSterilizationTbl> checkAvailable(MasterSterilizationTbl bean) {
		
		ArrayList<MasterSterilizationTbl> list 	= 	new ArrayList<MasterSterilizationTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
				
				
				if(bean.getSterlId()!=null){
					qry					=	"from  MasterSterilizationTbl e where ((UPPER(e.sterlCode)='"+bean.getSterlCode().toUpperCase()+"') or (UPPER(e.sterlDesc)='"+bean.getSterlDesc().toUpperCase()+"')) and e.sterlId!="+bean.getSterlId();
				}else{
					qry					=	"from  MasterSterilizationTbl e where (UPPER(e.sterlCode)='"+bean.getSterlCode().toUpperCase()+"') or (UPPER(e.sterlDesc)='"+bean.getSterlDesc().toUpperCase()+"')";
				}
				
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterSterilizationTbl>) objqry.list();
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
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterSterilizationTbl> screeningList 		= 	null;
		List<MasterSterilizationTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSterilizationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.sterlDesc) like '%"+searchString+"%') or (UPPER(e.sterlCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.sterlCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.sterlDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.sterlCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterSterilizationTbl>) qry.list();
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
	public ArrayList<MasterSterilizationTbl> display(int sterlId)	{
		
		ArrayList<MasterSterilizationTbl> list 	=	new ArrayList<MasterSterilizationTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterSterilizationTbl e where e.sterlId='"+sterlId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterSterilizationTbl>) objqry.list();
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
}
