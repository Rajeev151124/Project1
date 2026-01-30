package com.cgsl.neura.administration;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class IpApproximateBillDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CheckOutListDAO.class);
	Utility   util      = 	Utility.getInstance();
	
	public EntityWithPageCount searchDetails(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		List screeningListSize 		 = 	null;
		
		Session session 			 = 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId," +
															 "concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)))),"+
															 "e.episodeId,"+
															 "e.patientDetailsTbl.mobile," +
															 "e.generatedTime from EpisodeDetailsTbl e where e.status='open' and e.episodeType in ('ipd','dac') ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or " +
			                         " (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')) ");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append("  order by e.patientDetailsTbl.patientId "+sortD+" ");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append("  order by e.generatedTime "+sortDirection+"");
					break;
			}
			String query	=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public String getIpPatientTotalAmount(String id,String patientId){
		Session session 		= 	null;
		String amounts = "";
		double  netAmount         	 =   0;
		double  advAmount1         	 =   0;
		double  ipPharBillAmt        =   0;
		double  advIpPharBillAmount1 =   0;
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			double cgstAmt1=0.00;
			double sgstAmt1=0.00;
			Double amount				=	(Double)session.createQuery("select  sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+id+"' and e.serviceAvail='1' and e.deleteFlag='1' ").setMaxResults(1).uniqueResult();
			if(amount!=null){
				netAmount = amount;
			}
			Double pharBillingamount				=	(Double)session.createQuery("select  sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+id+"' and e.serviceAvail='1' and e.deleteFlag='1' and e.captureFrom='IP Pharmacy Billing' ").setMaxResults(1).uniqueResult();
			if(pharBillingamount!=null){
				ipPharBillAmt = pharBillingamount;
			}
			Double advAmount = (Double)session.createQuery("select  sum(totalAmount) from PaymentDetailsTbl p where p.episodeDetailsTbl.episodeId='"+id+"' and p.paymentType='IPAR' ").uniqueResult();
			if(advAmount!=null){
				advAmount1 = advAmount;
			}
			Double advIpPharBillAmount = (Double)session.createQuery("select  sum(totalAmount) from PaymentDetailsTbl p where p.episodeDetailsTbl.episodeId='"+id+"' and p.paymentType='OPCS' ").uniqueResult();
			if(advIpPharBillAmount!=null){
				advIpPharBillAmount1 = advIpPharBillAmount;
			}
			ArrayList al11					=	(ArrayList)util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", id, "deleteFlag", "1", "serviceAvail", "1", "serviceRenderedId");
			if(al11!=null && !al11.equals("")){
				Iterator alIter					=	al11.iterator();
				while(alIter.hasNext()){
					EpisodeServiceRenderedTbl obj				=	(EpisodeServiceRenderedTbl)alIter.next();
					PatientServiceWiseGstTbl pswGstTbl			=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", obj.getServiceRenderedId(), 0);
					if(pswGstTbl!=null && !pswGstTbl.equals("")){
						cgstAmt1=cgstAmt1+pswGstTbl.getCgstPercentage();
						sgstAmt1=sgstAmt1+pswGstTbl.getSgstPercentage();
					}
				}
			}
			
			amounts = df.format(netAmount)+"@"+df.format(advAmount1)+"@"+df.format(cgstAmt1)+"@"+df.format(sgstAmt1)+"@"+ipPharBillAmt+"@"+advIpPharBillAmount1;
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return amounts;
	}

}
