package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author shravani
 *
 */
@SuppressWarnings({"unchecked"})
public class ItemsDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ItemsDAO.class);
	Utility util = Utility.getInstance();
	

	/**
	 * To Check  code Available 
	 * @param bean
	 * @return
	 */
	
	
	public ArrayList<MasterItemTbl> checkAvailable(MasterItemTbl bean) {
	
	ArrayList<MasterItemTbl> list 	= 	new ArrayList<MasterItemTbl>();
	Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();	
		String qry			=	"";
		String itemDesc		=	"";
		Long setID			=	0l;
		if(bean.getItemDesc()!=null){
			itemDesc	=	bean.getItemDesc();
		}
		if(bean.getMasterSetTbl()!=null){
			setID	=	bean.getMasterSetTbl().getSetId();
		}
		
		if(bean!=null){
			if(bean.getItemId()!=null){
				qry					=	"from  MasterItemTbl e where  e.itemId!="+bean.getItemId()+" and (UPPER(e.itemDesc)='"+itemDesc.toUpperCase()+"') and e.masterSetTbl.setId='"+setID+"'";
			}else{
				qry					=	"from  MasterItemTbl e where (UPPER(e.itemDesc)='"+itemDesc.toUpperCase()+"') and e.masterSetTbl.setId='"+bean.getMasterSetTbl().getSetId()+"'";
			}
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterItemTbl>) objqry.list();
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
	
	/**
	 * To Displaymaterial based on  id
	 * @param reactionId
	 * @author shravani
	 * @return
	 */
	public ArrayList<MasterItemTbl> display(long itemId)	{
		
		ArrayList<MasterItemTbl> list 	=	new ArrayList<MasterItemTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterItemTbl e where e.itemId="+itemId+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterItemTbl>) objqry.list();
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
		
		List<MasterItemTbl> screeningList 		= 	null;
		List<MasterItemTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterItemTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.itemDesc) like '%"+searchString+"%') or (UPPER(e.itemCode) like '%"+searchString+"%')  or (UPPER(e.referenceNo) like '%"+searchString+"%')" );
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterSetTbl.setCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.itemDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.referenceNo "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.quantity "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.itemId desc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterItemTbl>) qry.list();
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
