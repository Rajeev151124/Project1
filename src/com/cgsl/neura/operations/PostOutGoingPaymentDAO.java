
package com.cgsl.neura.operations;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.InvoicePaymentDetailTbl;
import com.cgsl.neura.login.HibernateUtil;

public class PostOutGoingPaymentDAO {	
	org.apache.log4j.Logger log					=	Logger.getLogger(PostOutGoingPaymentDAO.class);
	public boolean updateInvoiceHeaderAmountline(InvoicePaymentDetailTbl bean){
		
		boolean flag=false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String qry			=	"update IncomingInvoiceHeaderTbl i set i.balance=i.balance-"+bean.getAmount()+
									" where incomingInvoiceId='"+bean.getIncomingInvoiceHeaderTbl().getIncomingInvoiceId()+"'";
			session.createQuery(qry).executeUpdate();
			flag				=	true;
			session.getTransaction().commit();		
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}	
}