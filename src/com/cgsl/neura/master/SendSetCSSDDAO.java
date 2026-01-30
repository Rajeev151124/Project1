package com.cgsl.neura.master;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class SendSetCSSDDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(SendSetCSSDDAO.class);
	Utility 	util				=	Utility.getInstance();
	//pallavi
	public EntityWithPageCount searchCssdMaterilas(String setId,String setCode,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<Object[]> screeningList		= 	null;
		int listSize						=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean Clause = true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.itemDesc,p.referenceNo,p.quantity from MasterItemTbl p ");
			if(setId != null && !setId.equals("")) {
				queryBuf.append(" where p.masterSetTbl.setId = '"+setId+"'");
			}
			if(setCode!=null && !setCode.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.masterSetTbl.setCode='"+setCode+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(p.itemDesc) like '%"+searchString+"%'))" );
			 }
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by p.itemDesc "+sortDirection+"");
				break;
			case 1:
				queryBuf.append(" order by p.itemDesc "+sortDirection+"");
				break;	
			case 2:
				queryBuf.append(" order by p.referenceNo "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by p.quantity "+sortDirection+"");
				break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.masterSetTbl.setId) from MasterItemTbl p ");
			if(setId != null && !setId.equals("")) {
				queryBuf1.append(" where p.masterSetTbl.setId = '"+setId+"'");
			}
			if(setCode!=null && !setCode.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("  p.masterSetTbl.setCode='"+setCode+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(p.itemDesc) like '%"+searchString+"%'))" );
			 }
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			
			String query			=	queryBuf.toString();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}

}
