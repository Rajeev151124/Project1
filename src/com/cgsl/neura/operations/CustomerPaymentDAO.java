
package com.cgsl.neura.operations;
import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.InvoicePaymentDetailTbl;
import com.cgsl.neura.login.HibernateUtil;

public class CustomerPaymentDAO {	
	org.apache.log4j.Logger log					=	Logger.getLogger(PostOutGoingPaymentDAO.class);

	public boolean updateInvoiceHeaderAmountline(InvoicePaymentDetailTbl bean){
		boolean flag=false;
		try{
			Session session 	= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			flag				=	true;
			session.getTransaction().commit();		
		}catch(Exception ex){
			ex.printStackTrace(); 
			log.error(ex);
		}
		return flag;
	}	
}