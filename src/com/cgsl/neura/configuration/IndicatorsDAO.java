package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterIndicatorsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class IndicatorsDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SterilizationDAO.class);
	Utility	util							=	Utility.getInstance();
	
	public ArrayList<MasterIndicatorsTbl> checkAvailable(MasterIndicatorsTbl bean) {
		
		ArrayList<MasterIndicatorsTbl> list 	= 	new ArrayList<MasterIndicatorsTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
				
				if(bean.getIndicatorId()!=null){
					
					qry					=	"from MasterIndicatorsTbl e where ((UPPER(e.indicatorCode)='"+bean.getIndicatorCode().toUpperCase()+"') or (UPPER(e.indicatorDesc)='"+bean.getIndicatorDesc().toUpperCase()+"')) and e.indicatorId!="+bean.getIndicatorId()+" order by e.indicatorDesc asc";
				}else{
					
					qry					=	"from  MasterIndicatorsTbl e where (UPPER(e.indicatorCode)='"+bean.getIndicatorCode().toUpperCase()+"') or (UPPER(e.indicatorDesc)='"+bean.getIndicatorDesc().toUpperCase()+"')";
				}
				
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterIndicatorsTbl>) objqry.list();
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
		
		List<MasterIndicatorsTbl> screeningList 		= 	null;
		List<MasterIndicatorsTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterIndicatorsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.indicatorDesc) like '%"+searchString+"%') or (UPPER(e.indicatorCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.indicatorCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.indicatorDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.indicatorId desc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterIndicatorsTbl>) qry.list();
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
	public ArrayList<MasterIndicatorsTbl> display(int indicatorId)	{
		
		ArrayList<MasterIndicatorsTbl> list 	=	new ArrayList<MasterIndicatorsTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterIndicatorsTbl e where e.indicatorId='"+indicatorId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterIndicatorsTbl>) objqry.list();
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
