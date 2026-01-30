package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.PurchaseRequistionTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PurchaseRequisitionDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(PurchaseRequisitionDAO.class);
	Utility util 							= 	Utility.getInstance();
	public ArrayList<PurchaseRequistionItemTbl> search(){
		ArrayList<PurchaseRequistionItemTbl> list	=	new ArrayList<PurchaseRequistionItemTbl>();
		Session session 							=	null;
		try{
			session  								=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery("from PurchaseRequistionItemTbl p where p.purchaseRequistionTbl.prId not in (select d.documentId from PurchaseOrderItemTbl d) and p.purchaseRequistionTbl.prId not in (select d.documentId from VendorContractHeaderTbl d) and p.purchaseRequistionTbl.prId not in (select d.documentId from RequestForQuotationTbl d)").list();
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
	
	public ArrayList validPR(String prId) {
		ArrayList list 	= 	new ArrayList();
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"from PurchaseRequistionTbl where prId='"+prId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList) objqry.list();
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
	

	public ArrayList lineItemsFromDB(String prid){
		Session session 							=	null;
		ArrayList<PurchaseRequistionItemTbl> list 	=	null;
		try{
			session  								=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String hql								=	"from PurchaseRequistionItemTbl p where  p.purchaseRequistionTbl.prId ='"+prid+"' and p.itemStatus=0";
			list=(ArrayList<PurchaseRequistionItemTbl>)session.createQuery(hql).list();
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
	
	public void updateHeader(String prno, String name) {
		Session session 							=	null;
		try{
			session  								=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Query qry 								=	session.createQuery("update PurchaseRequistionTbl n set n.requisitionerName='"+name+"' where n.prId='"+prno+"'"); 
			qry.executeUpdate();
			session.getTransaction().commit(); 
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	public int updateStatusToDB(String prno,String lineItemNo){
		int i										=	0;
		Session session 							=	null;
		try{
			session  								=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Query qry 								=	session.createQuery("update PurchaseRequistionItemTbl  n set n.itemStatus=1  where n.purchaseRequistionTbl.prId='"+prno+"' and n.lineItemNo='"+lineItemNo+"'"); 
			i										=	qry.executeUpdate();
			session.getTransaction().commit(); 
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public EntityWithPageCount searchPR(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<PurchaseRequistionItemTbl> screeningList = 	null;
		List<PurchaseRequistionItemTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PurchaseRequistionItemTbl e where e.purchaseRequistionTbl.prId not in (select d.documentId from PurchaseOrderItemTbl d) and e.purchaseRequistionTbl.prId not in (select d.documentId from VendorContractHeaderTbl d) and e.purchaseRequistionTbl.prId not in (select d.documentId from RequestForQuotationTbl d) ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.purchaseRequistionTbl.prId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.serviceMaterialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStoreTbl.storeDesc) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.purchaseRequistionTbl.prId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.purchaseRequistionTbl.generatedDate "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.serviceMaterialDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PurchaseRequistionItemTbl>) qry.list();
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
	
	public EntityWithPageCount prReprintSearch(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<PurchaseRequistionTbl> epdListList = 	null;
		Long rowCount 						=	0L;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query						=	" from PurchaseRequistionTbl p where ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query							= 	query+"  "+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"' ";
			}
			if(searchString!=null && !searchString.equals("")){
				query							= 	query+" and ((UPPER(p.prId) like '%"+searchString+"%') or  (UPPER(p.requisitionerName) like '%"+searchString+"%') or  (UPPER(p.generatedBy) like '%"+searchString+"%') )";
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					query=query+" order by p.prId "+sortD+"";
					 break;
				case 1:
					 query=query+" order by p.requisitionerName "+sortDirection+"";
					 break;
				case 2:
					 query=query+" order by p.generatedBy "+sortDirection+"";
					 break;
			}
			String query1						=	"select count(prId) from PurchaseRequistionTbl p where ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query1							= 	query1+" "+util.getDateFunction()+"(generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"' ";
			}
			if(searchString!=null && !searchString.equals("")){
				query1							= 	query1+" and ((UPPER(p.prId) like '%"+searchString+"%') or  (UPPER(p.requisitionerName) like '%"+searchString+"%') or  (UPPER(p.generatedBy) like '%"+searchString+"%') )";
			}
			rowCount = (Long)session.createQuery(query1).uniqueResult();
		    Query qry = session.createQuery(query).setMaxResults(pageSize);
		    qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		    epdListList = (List<PurchaseRequistionTbl>) qry.list();
		    session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(epdListList, rowCount.intValue());
	}
	
	
	public PurchaseRequistionTbl searchPurchaseOrderHeaderPR(String prId){
		PurchaseRequistionTbl bean 		=	new PurchaseRequistionTbl();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			bean					=	(PurchaseRequistionTbl)session.createQuery("from PurchaseRequistionTbl p where p.prId='"+prId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return bean;
	}
	
	public ArrayList searchPurchaseorderItemListPR(String prId) {
		ArrayList list 				= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from PurchaseRequistionItemTbl p where  p.purchaseRequistionTbl.prId='"+prId+"'").list();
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