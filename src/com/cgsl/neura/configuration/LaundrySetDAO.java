package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;


import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterLaundrySetTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class LaundrySetDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(SetDAO.class);
	Utility util = Utility.getInstance();
	

	/**
	 * To Check  code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterLaundrySetTbl> checkAvailable(MasterLaundrySetTbl bean) {
		
		ArrayList<MasterLaundrySetTbl> list 	= 	new ArrayList< MasterLaundrySetTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
				if(bean.getSetId()!=null){
					qry					=	"from   MasterLaundrySetTbl e where ((UPPER(e.setCode)='"+bean.getSetCode().toUpperCase()+"') or (UPPER(e.setDesc)='"+bean.getSetDesc().toUpperCase()+"')) and e.setId!="+bean.getSetId();
				}else{
					qry					=	"from   MasterLaundrySetTbl e where (UPPER(e.setCode)='"+bean.getSetCode().toUpperCase()+"') or (UPPER(e.setDesc)='"+bean.getSetDesc().toUpperCase()+"')";
				}
				
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterLaundrySetTbl>) objqry.list();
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
	
	
	public ArrayList<MasterLaundrySetTbl> display(long setId)	{
		
		ArrayList<MasterLaundrySetTbl> list 	=	new ArrayList<MasterLaundrySetTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterLaundrySetTbl e where e.setId='"+setId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterLaundrySetTbl>) objqry.list();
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
		
		List<MasterLaundrySetTbl> screeningList 		= 	null;
		List<MasterLaundrySetTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterLaundrySetTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.setDesc) like '%"+searchString+"%') or (UPPER(e.setCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.setCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.setDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.setCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterLaundrySetTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}

	
		



