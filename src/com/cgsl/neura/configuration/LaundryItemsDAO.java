package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterLaundryItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class LaundryItemsDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(LaundryItemsDAO.class);
	Utility util = Utility.getInstance();
	
	
	public ArrayList<MasterLaundryItemTbl> checkAvailable(MasterLaundryItemTbl bean) {
	
	ArrayList<MasterLaundryItemTbl> list 	= 	new ArrayList<MasterLaundryItemTbl>();
	Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();	
		String qry			=	"";
		String itemDesc		=	"";
		String setDesc		=	"";
		if(bean.getItemDesc()!=null){
			itemDesc	=	bean.getItemDesc();
		}
		if(bean.getMasterLaundrySetTbl()!=null){
		}
		if(bean.getMasterLaundrySetTbl()!=null){
			setDesc	=	bean.getMasterLaundrySetTbl().getSetDesc();
		}
		if(bean!=null){
			if(bean.getItemId()!=null){
				qry					=	"from  MasterLaundryItemTbl e where  e.itemId!="+bean.getItemId()+" and (UPPER(e.itemDesc)='"+itemDesc.toUpperCase()+"') and e.masterLaundrySetTbl.setDesc='"+setDesc+"'";
			}else{
				qry					=	"from  MasterLaundryItemTbl e where (UPPER(e.itemDesc)='"+itemDesc.toUpperCase()+"') and e.masterLaundrySetTbl.setDesc='"+bean.getMasterLaundrySetTbl().getSetDesc()+"'";
			}
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterLaundryItemTbl>) objqry.list();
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
		
		
		List<MasterLaundryItemTbl> screeningList 		= 	null;
		List<MasterLaundryItemTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterLaundryItemTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.itemDesc) like '%"+searchString+"%') or (UPPER(e.itemCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.itemCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.itemDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.itemCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterLaundryItemTbl>) qry.list();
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
	
	public ArrayList<MasterLaundryItemTbl> display(long itemId)	{
		
		
		ArrayList<MasterLaundryItemTbl> list 	=	new ArrayList<MasterLaundryItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterLaundryItemTbl e where e.itemId="+itemId+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterLaundryItemTbl>) objqry.list();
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




