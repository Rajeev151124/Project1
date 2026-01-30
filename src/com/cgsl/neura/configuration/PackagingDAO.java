package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPackagingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class PackagingDAO {

	
	org.apache.log4j.Logger log	=	Logger.getLogger(PackagingDAO.class);
	Utility	util							=	Utility.getInstance();

	/**
	 * To Display Cleaning based on Cleaning id
	 * @param cleaningId
	 * @return
	 */
	public ArrayList<MasterPackagingTbl> display(int packId)	{
		
		ArrayList<MasterPackagingTbl> list 	=	new ArrayList<MasterPackagingTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterPackagingTbl e where e.packId='"+packId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterPackagingTbl>) objqry.list();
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
		
		List<MasterPackagingTbl> screeningList 		= 	null;
		List<MasterPackagingTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPackagingTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.packDesc) like '%"+searchString+"%') or (UPPER(e.packCode) like '%"+searchString+"%') or (UPPER(e.validTo) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			//Mofified for sorting issue by srikar
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("desc") ? "desc" : "asc";
					queryBuf.append(" order by (e.packId) "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by upper (e.packCode) "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by upper (e.packDesc) "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by upper (e.validTo) "+sortDirection+"");
					break;
			}
			//End here
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterPackagingTbl>) qry.list();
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
	public ArrayList<MasterPackagingTbl> checkAvailable(MasterPackagingTbl bean) {
		
		ArrayList<MasterPackagingTbl> list 	= 	new ArrayList<MasterPackagingTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"";
			if(bean!=null){
				
				if(bean.getPackId()!=null){
					qry					=	"from  MasterPackagingTbl e where ((UPPER(e.packCode)='"+bean.getPackCode().toUpperCase()+"') or (UPPER(e.packDesc)='"+bean.getPackDesc().toUpperCase()+"')) and e.packId!="+bean.getPackId();
				}else{
					qry					=	"from  MasterPackagingTbl e where (UPPER(e.packCode)='"+bean.getPackCode().toUpperCase()+"') or (UPPER(e.packDesc)='"+bean.getPackDesc().toUpperCase()+"')";
				}
				
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterPackagingTbl>) objqry.list();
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

