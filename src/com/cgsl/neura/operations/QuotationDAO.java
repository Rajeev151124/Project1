package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.RequestForQuotationTbl;
import com.cgsl.neura.bean.RfqQuotationConditionTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class QuotationDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(QuotationDAO.class);
	Utility util 							= 	Utility.getInstance();
	/**
	 * @param bean
	 * @return list
	 */
	
	public ArrayList<RequestForQuotationItemTbl> rfqForDisplay(String rfqId) {
		ArrayList<RequestForQuotationItemTbl> list=new ArrayList<RequestForQuotationItemTbl>();
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list			=	(ArrayList<RequestForQuotationItemTbl>)session.createQuery("from RequestForQuotationItemTbl p where p.requestForQuotationTbl.rfqId='"+rfqId+"'").list();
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
	
	public ArrayList validRFQ(String rfqId) {
		ArrayList list 	= 	new ArrayList();
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry			=	"from RequestForQuotationTbl where rfqId='"+rfqId+"'";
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
	
	
	public RequestForQuotationTbl getRequestForQuotaionTbl(String rfqID) {
		RequestForQuotationTbl bean =	new RequestForQuotationTbl();
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bean					= (RequestForQuotationTbl)session.createQuery("from RequestForQuotationTbl p where p.rfqId='"+rfqID+"'").uniqueResult();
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
	
	public int updateQuotaiton(RequestForQuotationItemTbl bean){
		int i										=	0;
		Session session 							=	null;
		 SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		try{
			session  								=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Query qry 								=	session.createQuery("update RequestForQuotationItemTbl  n set n.quantity ="+bean.getQuantity()+" ,n.price="+bean.getPrice()+" , n.isUpdate=1  , n.deliveryDate='"+sdf.format( bean.getDeliveryDate())+"' , n.masterStoreTbl.storeId="+bean.getMasterStoreTbl().getStoreId()+"  where n.requestForQuotationTbl.rfqId ='"+bean.getRequestForQuotationTbl().getRfqId()+"' and n.lineItemNo="+bean.getLineItemNo()); 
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
	public ArrayList<RfqQuotationConditionTbl> quotationDisplayCondition(String rfqId) {
		ArrayList<RfqQuotationConditionTbl> list =	new ArrayList<RfqQuotationConditionTbl>();
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list								 =	(ArrayList<RfqQuotationConditionTbl>)session.createQuery("from RfqQuotationConditionTbl p where p.requestForQuotationTbl.rfqId='"+rfqId+"'").list();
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
	public int upateQuotationItem(RequestForQuotationItemTbl bean){
		int i										=	0;
		Session session 							=	null;
		 SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		try{
			session  								=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Query qry 								=	session.createQuery("update RequestForQuotationItemTbl  n set n.quantity ="+bean.getQuantity()+" ,n.price="+bean.getPrice()+" , n.deliveryDate='"+sdf.format( bean.getDeliveryDate())+"' , n.masterStoreTbl.storeId="+bean.getMasterStoreTbl().getStoreId()+"  where n.requestForQuotationTbl.rfqId ='"+bean.getRequestForQuotationTbl().getRfqId()+"' and n.lineItemNo="+bean.getLineItemNo()); 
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
	
	public int updateQuotationCondition(RfqQuotationConditionTbl bean){
		int i										=	0;
		Session session 							=	null;
		 SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		try{
				session  							=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				Query qry 							=	session.createQuery("update RfqQuotationConditionTbl  n set n.quantity ="+bean.getQuantity()+" ,n.amount="+bean.getAmount()+" , n.isUpdate="+bean.getIsUpdate()+" , n.validFromDate='"+sdf.format(bean.getValidFromDate())+"' , n.validToDate='"+sdf.format(bean.getValidToDate())+"'  where n.requestForQuotationTbl.rfqId ='"+bean.getRequestForQuotationTbl().getRfqId()+"' and n.rfqCondId="+bean.getRfqCondId()); 
				i									=	qry.executeUpdate();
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

}
