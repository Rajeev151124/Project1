package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PhysicalInventoryHeaderTbl;
import com.cgsl.neura.bean.PhysicalInventoryLineItemsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class PhysicalInventoryDAO {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log			=	Logger.getLogger(PhysicalInventoryDAO.class);
	public int updateInventoryCount(PhysicalInventoryHeaderTbl bean,String s) {
		Session session 					= 	null;				
		int flag	=	0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			flag = session.createQuery("Update PhysicalInventoryHeaderTbl j set j.countDate ='"+s+"' where j.physicalInventoryId='"+bean.getPhysicalInventoryId()+"'").executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
	
	public int updateLineItem(PhysicalInventoryLineItemsTbl bean) {
		Session session 					= 	null;
		int flag	=	0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();		
			flag = session.createQuery("update PhysicalInventoryLineItemsTbl j set j.physicalQuantity ='"+bean.getPhysicalQuantity()+"' where j.physicalInventoryLineItemsId='"+bean.getPhysicalInventoryLineItemsId()+"'").executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	} 
	public int updateInventoryQuantity(String invId,double phyQty) {
		Session session 					= 	null;
		int flag	=	0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();		
			flag = session.createQuery("update InventoryBatchTbl j set j.quantity ="+phyQty+",j.issueQuantity = 0 where j.materialDocumentId='"+invId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	} 
	
	/**
	 * @author  Jayasree
	 * @param id
	 * @return list
	 */
	public EntityWithPageCount searchInventoryCount(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<PhysicalInventoryLineItemsTbl> screeningList = 	null;
		List<PhysicalInventoryLineItemsTbl> screeningListSize = 	null;
		try {			
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PhysicalInventoryLineItemsTbl e where e.physicalInventoryHeaderTbl.countDate is null");			
			if(searchString!=null && !searchString.equals("")) {
				queryBuf.append(" and (UPPER(e.physicalInventoryHeaderTbl.physicalInventoryId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.batch) like '%"+searchString+"%')");
			}			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.batch "+sortDirection+"");
					break;						
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PhysicalInventoryLineItemsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}	
	/**
	 * @return String
	 */
	public ArrayList getInventoryIdFromBatch(String matId,String batch){
		Session session 					= 	null;
		ArrayList             list          =   new ArrayList();
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry						=   "select t.materialDocumentId from InventoryBatchTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId="+Integer.parseInt(matId)+" and t.batchNo='"+batch+"'";
			list							=	(ArrayList)session.createQuery(qry).list();					
		}catch (Exception e) {	
			e.printStackTrace();
	    }		
		return list;
	}	
}
