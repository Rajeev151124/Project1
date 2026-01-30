package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.IncomingInvoiceHeaderTbl;
import com.cgsl.neura.bean.IncomingInvoiceItemTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

/**
 * Jan 24, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class InvoiceVerificationDAO{
	org.apache.log4j.Logger log				=	Logger.getLogger(InvoiceVerificationDAO.class);
	Utility util 							= Utility.getInstance();
	/**
	 * @return list
	 */
	public ArrayList getTransactionDetailsForInvoice(){
		ArrayList list						=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try	{									
			session.beginTransaction();
			list							=(ArrayList)session.createQuery("from MasterMmfiIntegrationTbl m where m.masterTransactionTypesTbl.transactionTypeCode='INVP'").list();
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
	/**
	 * @param bean
	 * @param condition
	 * @return list
	 */
	public ArrayList getDetailsFromGoods(IncomingInvoiceHeaderTbl bean,String condition){
		ArrayList list						=	new ArrayList();
		ArrayList bcmlist					=	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		try{
			String query					=	"";
			if(condition.equals("purchaseOrder")){
				query="select a.invoiceStatus,a.goodsReceiveHeaderTbl.materialDocumentId,a.lineItemNo,  "+//2
						"sum(a.qtyReceived),a.msMatServiceHeaderSpTbl.MaterialDesc,a.masterLocationTbl.locationDesc,a.poQuantity,a.masterUomTbl.uomDesc,"+	//7
						"a.masterVendorTbl.vendorId,a.masterVendorTbl.vendorDesc,c.masterServiceEntityTbl.serviceEntityDesc,a.masterVendorTbl.masterGlAccountTbl.glAccountId,"+//11
						"p.price,p.lineItemNo "+//13
						" from GoodsReceiveItemTbl a,LocationSeAssignmentTbl c,PurchaseOrderItemTbl p "+
						"where a.masterLocationTbl.locationId=c.masterLocationTbl.locationId and a.goodsReceiveHeaderTbl.documentId='"+bean.getDocumentId()+"' "+
						"  and a.invoiceStatus=0 and a.goodsReceiveHeaderTbl.documentId=p.purchaseOrderTbl.poId and a.lineItemNo=p.lineItemNo"+
						" group by a.goodsReceiveHeaderTbl.documentId,a.lineItemNo ";
			}else{
				query="select a.invoiceStatus,a.goodsReceiveHeaderTbl.materialDocumentId,a.lineItemNo,  "+//2
						"sum(a.qtyReceived),a.msMatServiceHeaderSpTbl.MaterialDesc,a.masterLocationTbl.locationDesc,a.poQuantity,a.masterUomTbl.uomDesc,"+	//7
						"a.masterVendorTbl.vendorId,a.masterVendorTbl.vendorDesc,c.masterServiceEntityTbl.serviceEntityDesc,a.masterVendorTbl.masterGlAccountTbl.glAccountId,"+//11
						"p.price,p.lineItemNo "+//18
						" from GoodsReceiveItemTbl a,LocationSeAssignmentTbl c,PurchaseOrderItemTbl p "+
						"where a.masterLocationTbl.locationId=c.masterLocationTbl.locationId and a.goodsReceiveHeaderTbl.challanNo='"+bean.getDocumentId()+"' "+
						" and a.invoiceStatus=0 and a.goodsReceiveHeaderTbl.documentId=p.purchaseOrderTbl.poId and a.lineItemNo=p.lineItemNo"+
						" group by a.goodsReceiveHeaderTbl.documentId,a.lineItemNo ";
			}
			
			list							=	(ArrayList)session.createQuery(query).list();
			Iterator it						=	list.iterator();
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				IncomingInvoiceHeaderTbl vo	= 	new IncomingInvoiceHeaderTbl();
				MasterVendorTbl vendor		=	new MasterVendorTbl();
				int stat=0;
				if(obj[0].toString().equals(true)){
					stat=1;
				}
				vo.setStatus(stat);
				vo.setMaterialDocID(obj[1].toString());
				vo.setLineItemNo(Integer.parseInt(obj[2].toString()));
				vo.setGoodsReceive(Integer.parseInt(obj[3].toString()));
				vo.setMaterial(obj[4].toString());
				vo.setLocation(obj[5].toString());
				vo.setPOQunatity(Integer.parseInt(obj[6].toString()));
				vo.setOrderUnit(obj[7].toString());
				vendor.setVendorId(obj[8].toString());
				vendor.setVendorDesc(obj[9].toString());
				vo.setMasterVendorTbl(vendor);
				vo.setServiceEntity(obj[10].toString());
				vo.setGl(Long.parseLong(obj[11].toString()));
				vo.setPrice(Double.parseDouble(obj[12].toString()));
				vo.setAmount(vo.getPrice()*vo.getGoodsReceive());
				int lineNo=Integer.parseInt(obj[13].toString());
				ArrayList taxList	=	new ArrayList();
				taxList=(ArrayList)session.createQuery("select p.conditionValue from PoitemConditionTbl p where p.purchaseOrderTbl.poId='"+bean.getDocumentId()+"' and p.lineItemNo="+lineNo+" and p.masterConditionTypesTbl.conditionTypesId=1010").list();
				if(taxList!=null){
					Iterator tit=taxList.iterator();
					while(tit.hasNext()){
						Double taAmt=(Double)tit.next();
						if(taAmt!=null){
							vo.setTaxAmount(taAmt);
						}else{
							vo.setTaxAmount(0.00);
						}
					}
				}else{
					vo.setTaxAmount(0.00);
				}
				ArrayList discList	=	new ArrayList();
				discList=(ArrayList)session.createQuery("select p.conditionValue from PoitemConditionTbl p where p.purchaseOrderTbl.poId='"+bean.getDocumentId()+"' and p.lineItemNo="+lineNo+" and p.masterConditionTypesTbl.conditionTypesId=1009").list();
				if(discList!=null){
					Iterator dit=discList.iterator();
					while(dit.hasNext()){
						Double disAmt=(Double)dit.next();
						if(disAmt!=null){
							vo.setDiscountAmount(disAmt);
						}else{
							vo.setDiscountAmount(0.00);
						}
					}
				}else{
					vo.setDiscountAmount(0.00);
				}
				bcmlist.add(vo);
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
		return bcmlist;
	}
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList selectFromDbForInvoiceINVC(IncomingInvoiceHeaderTbl bean){
		ArrayList list						=	new ArrayList();
		ArrayList bcmlist					=	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		try{
			String query="select t.creditNoteStatus,t.lineItemNo,t.incomingInvoiceHeaderTbl.incomingInvoiceId,"+
				"t.documentId,t.quantity,t.amount,c.purchaseOrderTbl.masterVendorTbl.vendorId,c.purchaseOrderTbl.masterVendorTbl.vendorDesc,"+
				"c.purchaseOrderTbl.masterServiceEntityTbl.serviceEntityDesc,"+	
				"c.MsMatServiceHeaderSpTbl.MaterialDesc,c.quantity,c.price,c.masterUomTbl.uomDesc,c.masterLocationTbl.locationDesc"+	
					" from IncomingInvoiceItemTbl t,PurchaseOrderItemTbl c where c.purchaseOrderTbl.poId=t.incomingInvoiceHeaderTbl.documentId and t.incomingInvoiceHeaderTbl.transaction='INVP' "+
				"and t.incomingInvoiceHeaderTbl.documentId='"+bean.getDocumentId()+"' and t.creditNoteStatus=0 ";
			list							=	(ArrayList)session.createQuery(query).list();  
			Iterator it						=	list.iterator();
			while(it.hasNext()){		
				Object[] obj=(Object[])it.next();
				IncomingInvoiceHeaderTbl vo= new IncomingInvoiceHeaderTbl();
				MasterVendorTbl vendor=new MasterVendorTbl();
				int stat=0;
				if(obj[0].toString().equals(true)){
					stat=1;
				}
				vo.setStatus(stat);
				vo.setLineItemNo(Integer.parseInt(obj[1].toString()));
				vo.setIncomingInvoiceId(obj[2].toString());
				vo.setMaterialDocID(obj[2].toString());
				vo.setDocumentId(obj[3].toString());
				vo.setGoodsReceive(Integer.parseInt(obj[4].toString()));
				vo.setAmount(Double.parseDouble(obj[5].toString())*Integer.parseInt(obj[4].toString()));
				vendor.setVendorId(obj[6].toString());
				vendor.setVendorDesc(obj[7].toString());
				vo.setMasterVendorTbl(vendor);
				vo.setServiceEntity(obj[8].toString());
				vo.setMaterial(obj[9].toString());
				vo.setPOQunatity(Integer.parseInt(obj[10].toString()));
				vo.setPrice(Double.parseDouble(obj[11].toString()));
				vo.setOrderUnit(obj[12].toString());
				vo.setLocation(obj[13].toString());
				bcmlist.add(vo);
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
		return bcmlist;
	}
	/**
	 * @return list
	 */
	public ArrayList getTransactionDetailsForCreditNote(){
		ArrayList list					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
		try	{									
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery("from MasterMmfiIntegrationTbl m where m.masterTransactionTypesTbl.transactionTypeCode='INVC'").list();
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
	/**
	 * @param bean
	 * @return IncomingInvoiceHeaderTbl object
	 */
	public IncomingInvoiceHeaderTbl selectHeaderDetailsFromDbForInvoiceINVC(IncomingInvoiceHeaderTbl bean){
		IncomingInvoiceHeaderTbl lbean	= 	new IncomingInvoiceHeaderTbl();
		Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
		try{
			session.beginTransaction();		
			lbean						=	(IncomingInvoiceHeaderTbl)session.createQuery(" from IncomingInvoiceHeaderTbl i where i.documentId='"+bean.getDocumentId()+"' and i.transaction='INVP'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){ 
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return lbean;
	}
	/**
	 * @param transaction
	 * @param line
	 */
	public void updateStatus(String transaction,IncomingInvoiceItemTbl line){
		Session session 				= 	HibernateUtil.getSessionFactory().getCurrentSession();
		try{
			session.beginTransaction();
			String qry					=	"";
			if(transaction.equalsIgnoreCase("INVP")){
				qry="update GoodsReceiveItemTbl g set g.invoiceStatus=1 where g.goodsReceiveHeaderTbl.materialDocumentId='"+line.getMaterialDocID()+"' and g.lineItemNo="+line.getLineItemNo();
			}else if(transaction.equalsIgnoreCase("INVC")){
				qry="update IncomingInvoiceItemTbl t set t.creditNoteStatus=1 where t.incomingInvoiceHeaderTbl.incomingInvoiceId='"+line.getMaterialDocID()+"' and t.lineItemNo="+line.getLineItemNo();
			}
			if(!qry.equals("")){
				session.createQuery(qry).executeUpdate();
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
	}
}
	