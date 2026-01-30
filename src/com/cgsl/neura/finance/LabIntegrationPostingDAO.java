package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.transaction.Transaction;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.dto.MaterialDTO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.PropertiesCache;
import com.cgsl.neura.utility.Utility;

public class LabIntegrationPostingDAO {

	Utility util 				= 	Utility.getInstance();
	PropertiesCache propertiesCache=PropertiesCache.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(LabIntegrationPostingDAO.class);
	
	public EntityWithPageCount searchBillReprint1(Date fromDate,Date toDate,String patId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search searchBillReprint1 Method :-----");
		
		SimpleDateFormat sdf							=	new SimpleDateFormat(util.getDateFormat());		
		long serverTime 								=	System.currentTimeMillis();
		java.util.Date resultdate 						=	new java.util.Date(serverTime);	
		List<Object[]> screeningList 	= 	null;
		int listSize									=	0;
		Date   tDate 									= 	null;
		StringBuffer queryBuf	                        =   null;
		StringBuffer queryBuf1	                        =   null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		String sortD="";
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();			
			
			/*if(patId==null || patId.length()<1){
				queryBuf			=	new StringBuffer("select e.receiptId ,e.patientDetailsTbl.patientId "
						+ ",concat(e.patientDetailsTbl.firstName ,concat(' ',e.patientDetailsTbl.lastName)) "
						+ ",e.totalAmount ,e.generatedTime ,e.episodeDetailsTbl.episodeId "
						+ ",e.patientPaymentHeaderTbl.billNo "
						+ "from  	PaymentDetailsTbl e  where  substr(e.receiptId,1,4) "
						+ "IN ('IPAR', 'OPCR','OPCS', 'RTAR', 'IPRC') and  e.totalAmount>0.0  "
						+ "and  ( substr(e.patientPaymentHeaderTbl.billNo,1,4) "
						+ "IN ('IPCR', 'IPCS', 'OPCR', 'OPIV', 'PHCS', 'RTCR', 'RTCS','IPAR', 'IPRC', 'OPCR', 'PHCR', 'OPCS', 'RTAR', 'RTRC') or  e.patientPaymentHeaderTbl.billNo is null )");
				queryBuf1			=	new StringBuffer("select count(e.receiptId) "
						+ "from  	PaymentDetailsTbl e  where  substr(e.receiptId,1,4) "
						+ "IN ('IPAR', 'OPCR','OPCS', 'RTAR', 'IPRC') and  e.totalAmount>0.0  "
						+ "and  ( substr(e.patientPaymentHeaderTbl.billNo,1,4) "
						+ "IN ('IPCR', 'IPCS', 'OPCR', 'OPIV', 'PHCS', 'RTCR', 'RTCS','IPAR', 'IPRC', 'OPCR', 'PHCR', 'OPCS', 'RTAR', 'RTRC') or  e.patientPaymentHeaderTbl.billNo is null )");
				if(fromDate==null || toDate==null){
					queryBuf.append(" and e.generatedDate >= '"+sdf.format(resultdate)+"' and e.generatedDate < '"+sdf.format(resultdate)+"'");
					queryBuf1.append(" and e.generatedDate >= '"+sdf.format(resultdate)+"' and e.generatedDate < '"+sdf.format(resultdate)+"'");
				}
			}else{
				queryBuf			=	new StringBuffer("select e.receiptId "
						+ ",e.patientDetailsTbl.patientId "
						+ ",concat(e.patientDetailsTbl.firstName "
						+ ",concat(' ',e.patientDetailsTbl.lastName)) "
						+ ",e.totalAmount ,e.generatedTime ,e.episodeDetailsTbl.episodeId "
						+ ",e.patientPaymentHeaderTbl.billNo "
						+ "from PaymentDetailsTbl e where patientDetailsTbl.patientId='"+patId+"' "
								+ "and substr(e.receiptId,1,4) IN ('IPAR', 'OPCR','OPCS', 'RTAR', 'IPRC') "
								+ "and e.totalAmount>0.0 and ( substr(e.patientPaymentHeaderTbl.billNo,1,4) "
								+ "IN ('IPCR', 'IPCS', 'OPCR', 'OPIV', 'PHCS', 'RTCR', 'RTCS','IPAR', 'IPRC', 'OPCR', 'PHCR', 'OPCS', 'RTAR', 'RTRC') or e.patientPaymentHeaderTbl.billNo is null )");
				queryBuf1			=	new StringBuffer("select count(e.receiptId) "
						+ "from PaymentDetailsTbl e where patientDetailsTbl.patientId='"+patId+"' "
								+ "and substr(e.receiptId,1,4) IN ('IPAR', 'OPCR','OPCS', 'RTAR', 'IPRC') "
								+ "and e.totalAmount>0.0 and ( substr(e.patientPaymentHeaderTbl.billNo,1,4) "
								+ "IN ('IPCR', 'IPCS', 'OPCR', 'OPIV', 'PHCS', 'RTCR', 'RTCS','IPAR', 'IPRC', 'OPCR', 'PHCR', 'OPCS', 'RTAR', 'RTRC') or e.patientPaymentHeaderTbl.billNo is null )");	
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') "
						+ "or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') "
						+ "or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.receiptId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
			}*/
			queryBuf			=	new StringBuffer("select esrt.patientDetailsTbl.patientId,"
					+ "esrt.patientDetailsTbl.firstName,"
					+ "esrt.episodeDetailsTbl.episodeId,"
					+ "esrt.orderId,"
					+ "esrt.patientPaymentHeaderTbl.billNo"
					+ " from EpisodeServiceRenderedTbl esrt "
					+ "where esrt.serviceAvail='0' "
					+ "and esrt.paymentFlag='1'"
					+ "and esrt.masterMaterialGroupSpTbl.materialGroupSpId=29 and esrt.extLabId is null");
			queryBuf1			=	new StringBuffer("select count(DISTINCT esrt.orderId) from EpisodeServiceRenderedTbl esrt where esrt.serviceAvail='0' and esrt.paymentFlag='1' and esrt.masterMaterialGroupSpTbl.materialGroupSpId=29 and esrt.extLabId is null");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and esrt.generatedDate >= '"+sdf.format(fromDate)+"' and esrt.generatedDate < '"+sdf.format(tDate)+"'");
				queryBuf1.append(" and esrt.generatedDate >= '"+sdf.format(fromDate)+"' and esrt.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(esrt.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(esrt.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(esrt.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(esrt.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(esrt.orderId) like '%"+searchString+"%') or (UPPER(esrt.patientPaymentHeaderTbl.billNo) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(esrt.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(esrt.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(esrt.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(esrt.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(esrt.orderId) like '%"+searchString+"%') or (UPPER(esrt.patientPaymentHeaderTbl.billNo) like '%"+searchString+"%'))");
				
			}
				queryBuf.append("GROUP BY esrt.orderId, ")
		       .append("esrt.patientDetailsTbl.patientId, ")
		       .append("esrt.patientDetailsTbl.firstName, ")
		       .append("esrt.episodeDetailsTbl.episodeId, ")
		       .append("esrt.patientPaymentHeaderTbl.billNo");
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));	
			screeningList = (List<Object[]>) qry.list();
			Long size	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize	=	size.intValue();
			}
			session.getTransaction().commit();
		} catch(Exception e) { 
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
			sdf=null;
			resultdate=null;		
			sortD=null;		
			queryBuf=null;	
			searchString=null;
			tDate=null;		
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	
	public EntityWithPageCount searchPreviousEncounters(
	        String patientID,
	        Long pageNo,
	        int pageSize,
	        String searchString,
	        int sortColumn,
	        String sortDirection,
	        String count) {

	    List<MaterialDTO> screeningList = null;
	    List<MaterialDTO> screeningListSize = null;
	    Session session  			=	HibernateUtil.getSessionFactory().openSession();
	    Transaction tx=null;
	    try {
	    	session.beginTransaction();

	        StringBuilder hql = new StringBuilder(
	            "select new com.cgsl.neura.dto.MaterialDTO(" +
	            "ms.laboratoryMaterialId, " +
	            "ms.materialServiceSpId, " +
	            "ms.materialDesc) " +
	            "from EpisodeServiceRenderedTbl esrt " +
	            "join esrt.msMatServiceHeaderSpTbl ms " +
	            "where esrt.orderId = :patientID " +
	            "and esrt.serviceAvail = '0' " +
	            "and esrt.masterMaterialGroupSpTbl.materialGroupSpId = 29 " +
	            "and esrt.extLabId is null "
	        );

	        if (searchString != null && !searchString.isEmpty()) {
	            hql.append("and (upper(ms.materialServiceSpId) like :search " +
	                       "or upper(ms.laboratoryMaterialId) like :search " +
	                       "or upper(ms.materialDesc) like :search) ");
	        }

	        switch (sortColumn) {
	            case 1: hql.append("order by ms.laboratoryMaterialId ").append(sortDirection); break;
	            case 2: hql.append("order by ms.materialServiceSpId ").append(sortDirection); break;
	            case 3: hql.append("order by ms.materialDesc ").append(sortDirection); break;
	            default: hql.append("order by ms.materialServiceSpId desc"); break;
	        }

	        Query query = session.createQuery(hql.toString());
	        query.setParameter("patientID", patientID);

	        if (searchString != null && !searchString.isEmpty()) {
	            query.setParameter("search", "%" + searchString.toUpperCase() + "%");
	        }

	        // total count
	        screeningListSize = query.list();

	        // pagination
	        query.setMaxResults(pageSize);
	        query.setFirstResult(pageSize * (pageNo.intValue() - 1));
	        screeningList = query.list();

	        session.getTransaction().commit();
	    } catch (Exception e) {
	    	session.getTransaction().rollback();
	        log.error("Error searching encounters", e);
	        util.printStackTraceMessage(e);
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }

	    return new EntityWithPageCount(screeningList, screeningListSize != null ? screeningListSize.size() : 0);
	}

	
	public List<EpisodeServiceRenderedTbl> getServicesForLabReposting(String orderId){
		List<EpisodeServiceRenderedTbl> screeningList = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl esrt where esrt.orderId='"+orderId+"' and esrt.serviceAvail='0' and esrt.masterMaterialGroupSpTbl.materialGroupSpId=29 and esrt.extLabId is null ");
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query);
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return screeningList;
	}
}
