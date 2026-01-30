package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterConditionTypesTbl;
import com.cgsl.neura.bean.PoitemConditionTbl;
import com.cgsl.neura.bean.PurchaseOrderItemTbl;
import com.cgsl.neura.bean.PurchaseOrderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PurchaseOrderDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(PurchaseOrderDAO.class);
	Utility 	util				=	Utility.getInstance();
	public ArrayList selectPurchaseRequestItemList(String prNo) {
		ArrayList list 				= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from PurchaseRequistionItemTbl p where p.purchaseRequistionTbl.prId in ("+ prNo+ ") and p.status='Manual'").list();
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
	public ArrayList selectRFQItemList(String rfqNo) {
		ArrayList list 				=	 new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from RequestForQuotationItemTbl p where p.requestForQuotationTbl.rfqId in ("+ rfqNo+ ")").list();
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
	public ArrayList searchContractItemList(String contractNo) {
		ArrayList list 				= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from VendorContractItemTbl p where p.vendorContractHeaderTbl.contractId in ("+ contractNo+ ")").list();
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
	public PurchaseOrderTbl searchPurchaseOrderHeader(String poId){
		PurchaseOrderTbl bean 		=	new PurchaseOrderTbl();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			bean					=	(PurchaseOrderTbl)session.createQuery("from PurchaseOrderTbl p where p.poId='"+poId+"'  ").uniqueResult();
			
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
	public ArrayList searchPurchaseorderItemList(String poId) {
		ArrayList list 				= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from PurchaseOrderItemTbl p where p.isItemUpdated=1 and p.isDelete=0 and p.purchaseOrderTbl.poId='"+poId+"'  ").list();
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
	public ArrayList searchPoConditionList(String poId) {
		ArrayList list 				= 	new ArrayList();
		ArrayList poConList			=	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry				=	"select b.quantity,a.poitemConditionId,a.masterConditionTypesTbl.conditionTypesId,a.purchaseOrderTbl.poId,a.lineItemNo,a.amount,a.conditionValue from PoitemConditionTbl a,PurchaseOrderItemTbl b where a.purchaseOrderTbl.poId=b.purchaseOrderTbl.poId and a.lineItemNo=b.lineItemNo and a.purchaseOrderTbl.poId='"+poId+"'";
			list					=	(ArrayList)session.createQuery(qry).list();
			if(list!=null && list.size()>0){
				Iterator it			=	list.iterator();
				while(it.hasNext()){
					Object[] obj	=	(Object[])it.next();
					PoitemConditionTbl poCon	=	new PoitemConditionTbl();
					MasterConditionTypesTbl con	=	new MasterConditionTypesTbl();
					PurchaseOrderTbl pur		=	new PurchaseOrderTbl();
					poCon.setQuantity(Integer.parseInt(obj[0].toString()));
					poCon.setPoitemConditionId(Integer.parseInt(obj[1].toString()));
					con.setConditionTypesId(Integer.parseInt(obj[2].toString()));
					poCon.setMasterConditionTypesTbl(con);
					pur.setPoId(obj[3].toString());
					poCon.setPurchaseOrderTbl(pur);
					poCon.setLineItemNo(Integer.parseInt(obj[4].toString()));
					poCon.setAmount(Double.parseDouble(obj[5].toString()));
					poCon.setConditionValue(Double.parseDouble(obj[6].toString()));
					poConList.add(poCon);
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return poConList;
	}
	public ArrayList searchPoAccountList(String poId) {
		ArrayList list 				= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from PoitemAccountAssignmentTbl p where p.purchaseOrderTbl.poId='"+poId+"' order by p.lineItemNo").list();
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
	public boolean updatePOLineItemFalse(PurchaseOrderItemTbl item,String cancelReason,String resultdate,String genBy) {
	boolean flag				=	false;
	Session session 			=	HibernateUtil.getSessionFactory().openSession();
	SimpleDateFormat		sdf		= 	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat 		sdf1	=	new SimpleDateFormat(util.getDateFormat());
	try {
		session.beginTransaction();
		String s				=	"";
		if(item.getDocumentId()!=null && !item.getDocumentId().equals("")){
			s		=	"update PurchaseOrderItemTbl p set p.isItemUpdated=0,p.isDelete=1,p.cancelReason ='"+cancelReason+"',p.cancelledDate ='"+sdf1.format(sdf.parse(resultdate))+"',p.cancelledBy ='"+genBy+"' where p.purchaseOrderTbl.poId='"+item.getPurchaseOrderTbl().getPoId()+"' and p.lineItemNo="+item.getLineItemNo()+" and p.documentId='"+item.getDocumentId()+"'";
		}else{
			s		=	"update PurchaseOrderItemTbl p set p.isItemUpdated=0,p.isDelete=1,p.cancelReason ='"+cancelReason+"',p.cancelledDate ='"+sdf1.format(sdf.parse(resultdate))+"',p.cancelledBy ='"+genBy+"' where p.purchaseOrderTbl.poId='"+item.getPurchaseOrderTbl().getPoId()+"' and p.lineItemNo="+item.getLineItemNo()+"";
		}
		session.createQuery(s).executeUpdate();
		flag					=	true;
		session.getTransaction().commit();
	}catch(Exception e){
		session.getTransaction().rollback();
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return flag;
   } //30 may end
	public EntityWithPageCount searchPO(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<PurchaseOrderItemTbl> screeningList = 	null;
		int size									=	0;
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PurchaseOrderItemTbl e where e.isDelete=0 and e.purchaseOrderTbl.poId not in (select g.documentId from GoodsReceiveHeaderTbl g where g.documentId=e.purchaseOrderTbl.poId ) and e.purchaseOrderTbl.generatedDate>'2016-12-31' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(e.purchaseOrderTbl.poId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.purchaseOrderTbl.masterVendorTbl.vendorDesc) like '%"+searchString+"%') or (UPPER(e.purchaseOrderTbl.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStoreTbl.storeDesc) like '%"+searchString+"%')");
			}			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.purchaseOrderTbl.poId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.purchaseOrderTbl.generatedDate "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.purchaseOrderTbl.masterVendorTbl.vendorDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.purchaseOrderTbl.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.masterStoreTbl.storeDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PurchaseOrderItemTbl>) qry.list();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.purchaseOrderTbl.poId) from PurchaseOrderItemTbl e where e.isDelete=0 and e.purchaseOrderTbl.poId not in (select g.documentId from GoodsReceiveHeaderTbl g where g.documentId=e.purchaseOrderTbl.poId ) and e.purchaseOrderTbl.generatedDate>'2016-12-31' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and (UPPER(e.purchaseOrderTbl.poId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.purchaseOrderTbl.masterVendorTbl.vendorDesc) like '%"+searchString+"%') or (UPPER(e.purchaseOrderTbl.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterStoreTbl.storeDesc) like '%"+searchString+"%')");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	//new
	
	public ArrayList searchPONew(){
		ArrayList list = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Query query = session.createSQLQuery("select * from table(fun_search_update_pur_order_screen())");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public EntityWithPageCount poReprintSearch(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<PurchaseOrderTbl> epdListList = 	null;
		Long rowCount 						=	0L;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query						=	" from PurchaseOrderTbl p ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query							= 	query+" where "+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"' ";
			}
			if(searchString!=null && !searchString.equals("")){
				query							= 	query+" and ((UPPER(p.poId) like '%"+searchString+"%') or  (UPPER(p.masterVendorTbl.vendorDesc) like '%"+searchString+"%') or  (UPPER(p.generatedBy) like '%"+searchString+"%')  or ("+util.getTimeFunction()+"(p.grandTotal) like '%"+searchString+"%'))";
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 0:
					
					query=query+" order by p.poId "+sortD+"";
					 break;
				case 1:
					 query=query+" order by p.masterVendorTbl.vendorDesc "+sortDirection+"";
					 break;
				case 2:
					 query=query+" order by p.grandTotal "+sortDirection+"";
					 break;
				case 3:
					 query=query+" order by p.generatedBy "+sortDirection+"";
					 break;
			}
			String query1						=	"select count(poId) from PurchaseOrderTbl po where ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query1							= 	query1+"  "+util.getDateFunction()+"(po.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"' ";
			}
			if(searchString!=null && !searchString.equals("")){
				query1							= 	query1+" and ((UPPER(po.poId) like '%"+searchString+"%') or  (UPPER(po.masterVendorTbl.vendorDesc) like '%"+searchString+"%') or  (UPPER(po.generatedBy) like '%"+searchString+"%')  or ("+util.getTimeFunction()+"(po.grandTotal) like '%"+searchString+"%'))";
			}
			rowCount = (Long)session.createQuery(query1).uniqueResult();
		    Query qry = session.createQuery(query).setMaxResults(pageSize);
		    qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		    epdListList = (List<PurchaseOrderTbl>) qry.list();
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
	public EntityWithPageCount searchSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String matId) {
		
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PurchaseOrderItemTbl p where p.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' order by p.purchaseOrderTbl.poId desc");
			firstClause					=	false;
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(p.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(p.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(p.purchaseOrderTbl.masterVendorTbl.vendorDesc) like '%"+searchString+"%')))");
				firstClause 		= 	false;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.purchaseOrderTbl.poId) from PurchaseOrderItemTbl p where p.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' ");
			firstClause1					=	false;
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(p.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(p.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(p.purchaseOrderTbl.masterVendorTbl.vendorDesc) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by p.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by p.purchaseOrderTbl.masterVendorTbl.vendorDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by p.purchaseOrderTbl.generatedTime "+sortDirection+"");
					break;
			
			}
			String query1			=	queryBuf1.toString();
			Long sizeOfList			=	(Long)session.createQuery(query1).uniqueResult();
			if(sizeOfList!=null){
				size	=	sizeOfList.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
}