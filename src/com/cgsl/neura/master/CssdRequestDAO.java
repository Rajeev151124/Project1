package com.cgsl.neura.master;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CssdStoreTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class CssdRequestDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(CssdRequestDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	//rajababu
	public EntityWithPageCount searchCssdMaterilas(String setId,String setCode,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<Object[]> screeningList		= 	null;
		int listSize						=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean Clause = true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.itemDesc,p.referenceNo,p.quantity from MasterItemTbl p");
			if(setId != null && !setId.equals("")) {
				queryBuf.append(" where p.masterSetTbl.setId = '"+setId+"'");
			}
			if(setCode!=null && !setCode.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.masterSetTbl.setCode='"+setCode+"' ");
				Clause = false;
			}
			if (searchString != null && !searchString.equals("")) {//added by saipriya to search quantity
			    queryBuf.append(" and ( (UPPER(p.itemDesc) like '%" + searchString.toUpperCase() + "%') ");
			    queryBuf.append(" or (UPPER(p.referenceNo) like '%" + searchString.toUpperCase() + "%') ");
			    try {
			        Long quantity = Long.parseLong(searchString);
			        queryBuf.append(" or (p.quantity = " + quantity + ")");
			    } catch (NumberFormatException e) {
			    }
			    queryBuf.append(" )");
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
			if (searchString != null && !searchString.equals("")) {//added by saipriya to search quantity
				queryBuf1.append(" and ( (UPPER(p.itemDesc) like '%" + searchString.toUpperCase() + "%') ");
				queryBuf1.append(" or (UPPER(p.referenceNo) like '%" + searchString.toUpperCase() + "%') ");
			    try {
			        Long quantity = Long.parseLong(searchString);
			        queryBuf1.append(" or (p.quantity = " + quantity + ")");
			    } catch (NumberFormatException e) {
			    }
			    
			    queryBuf1.append(" )");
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
	public CssdStoreTbl getStoreByBatchNoAndQty(String setId,String batchNo,String qty) {
		CssdStoreTbl storeBean = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			storeBean = (CssdStoreTbl)session.createQuery(" from CssdStoreTbl cs where cs.masterSetTbl.setId='"+setId+"' and cs.batchNo='"+batchNo+"' and cs.quantity>='"+qty+"' order by generatedDate").setMaxResults(1).uniqueResult(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return storeBean;
	}
	
	
}