package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})

public class FinanceAdvancePayReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FinanceAdvancePayReportsDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	public ArrayList dailyAdvancedReport(Date fromDate,Date toDate){
		
		ArrayList<PaymentDetailsTbl> list	=	 null;
		ArrayList<PaymentDetailsTbl> finalList	=	 null;
		ArrayList descList					=	 null;
		Session session = null;
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{	
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			StringBuffer queryBuf	=	new StringBuffer(" from PaymentDetailsTbl p");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
					
				}
				Query qry	=	session.createQuery(queryBuf.toString());
				list = (ArrayList<PaymentDetailsTbl>) qry.list();
				if(list!=null && list.size()>0){
					finalList	=	new ArrayList<PaymentDetailsTbl>();
					for(PaymentDetailsTbl bean:list){
						if(bean.getPaymentType().equals("IPAR")){
							StringBuffer queryBuf1	=	new StringBuffer(" select m.masterPaymentModeTbl.paymentModeDesc from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'  ");
							if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
								queryBuf1.append(" and date(m.generatedDate) >= '"+sdf.format(fromDate)+"' and date(m.generatedDate) < '"+sdf.format(tDate)+"'");
							}
							descList	=	(ArrayList)session.createQuery(queryBuf1.toString()).list();
							Iterator strIt	=	descList.iterator();
							String desc	=	"";
							while(strIt.hasNext()){
								String str=(String)strIt.next();
								if(desc.equals("")){
									desc	=	str;
								}else{
									desc	=	desc +", "+ str;
								}
							}
							bean.setPaymentMode(desc);
							finalList.add(bean);
						}
					}
				}	
				session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
}
