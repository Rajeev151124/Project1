package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class IntransitReportDAO {
	
	org.apache.log4j.Logger log	= Logger.getLogger(IntransitReportDAO.class);
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	
/*	public EntityWithPageCount searchInTransitStock(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<Object[]> screeningList		= 	null;
		int size									=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select m.materialTransferItemTbl.msMatServiceHeaderSpTbl.materialServiceSpId,"
					+"m.materialTransferItemTbl.description,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByFromSubStoreId.storeDesc,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByToSubStoreId.storeDesc,"
					+ "m.materialTransferItemTbl.qty,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.generatedBy,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.generatedTime,"
					+ "m.issuedQty,"
					+ "m.issuedBy,"
					//+"m.materialTransferIssueHeaderTbl.generatedBY,"
					+ "m.materialTransferIssueHeaderTbl.generatedTime from MaterialTransferIssueItemTbl m where  m.materialTransferItemTbl.materialTransferHeaderTbl.tostoreStatus='intrasit' ");
			
			StringBuffer queryBuf1  = 	new StringBuffer("select count(m.transferIssueItemId) from MaterialTransferIssueItemTbl m where m.materialTransferItemTbl.materialTransferHeaderTbl.tostoreStatus='intrasit' ");
						
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(m.materialTransferItemTbl.description) like '%"+searchString+"%') or (UPPER(m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or " +
						"  (UPPER(m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or" +
								" (UPPER(m.materialTransferItemTbl.materialTransferHeaderTbl.generatedBy) like '%"+searchString+"%') or (UPPER(m.issuedBy) like '%"+searchString+"%') )");
			}
			
			switch(sortColumn) {
				case 0 :
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by m.materialTransferItemTbl.msMatServiceHeaderSpTbl.materialServiceSpId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by m.materialTransferItemTbl.description "+sortDirection+"");
					break;
				case 2:
					queryBuf.append("order by m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByFromSubStoreId.storeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append("order by m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByToSubStoreId.storeDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append("order by m.materialTransferItemTbl.qty "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.materialTransferItemTbl.materialTransferHeaderTbl.generatedBy "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by m.materialTransferItemTbl.description "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by m.issuedQty "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by m.issuedBy "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by m.materialTransferIssueHeaderTbl.generatedTime "+sortDirection+"");
					break;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(m.materialTransferItemTbl.description) like '%"+searchString+"%') or (UPPER(m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByFromSubStoreId.storeDesc) like '%"+searchString+"%') or " +
						" (UPPER(m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByToSubStoreId.storeDesc) like '%"+searchString+"%') or" +
								" (UPPER(m.materialTransferItemTbl.materialTransferHeaderTbl.generatedBy) like '%"+searchString+"%') or (UPPER(m.issuedBy) like '%"+searchString+"%') )");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList = (List<EpisodeDetailsTbl>) qry.list();
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, size);
	}*/
public ArrayList searchInTransitStockReport(Date fromDate, Date toDate,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize){
	log.info("***searchInTransitStockReport1***");
	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		
		try{	
		   java.util.Date   tDate = null;
		    if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();					
			session.beginTransaction();
			
			boolean firstClause 		= 	true;
			
                StringBuffer queryBuf = new StringBuffer("select m.materialTransferItemTbl.msMatServiceHeaderSpTbl.materialServiceSpId,"
					+"m.materialTransferItemTbl.description,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByFromSubStoreId.storeDesc,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.masterFromStoreTblByToSubStoreId.storeDesc,"
					+ "m.materialTransferItemTbl.qty,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.generatedBy,"
					+ "m.materialTransferItemTbl.materialTransferHeaderTbl.generatedTime,"
					+ "m.issuedQty,"
					+ "m.issuedBy,"
					+"m.materialTransferItemTbl.materialTransferHeaderTbl.transferHeaderId,"
			+ "m.materialTransferIssueHeaderTbl.generatedTime from MaterialTransferIssueItemTbl m where  m.aknowledgeFlag  = '0' and m.disApproveFlag ='0'   ");
              
               if(isAdmin!=0 && isAdmin!=null){//super admin
  				  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
  				   	  queryBuf.append(" and m.materialTransferItemTbl.materialTransferHeaderTbl.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
  					firstClause 		= 	false;
  		    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
  					  queryBuf.append(" and m.materialTransferItemTbl.materialTransferHeaderTbl.masterLocationTbl.locationId = '"+locId+"' ");
  					firstClause 		= 	false;
  		    	  }
  			}else{//else
  		    	queryBuf.append(" and  (m.materialTransferIssueHeaderTbl.generatedDate) >= '"+sdf.format(fromDate)+"' and (m.materialTransferIssueHeaderTbl.generatedDate) < '"+sdf.format(tDate)+"' order by m.materialTransferItemTbl.materialTransferHeaderTbl.transferHeaderId ");
  		    	}
              /*  if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
    				queryBuf.append(" and  (m.materialTransferIssueHeaderTbl.generatedTime) >= '"+sdf.format(fromDate)+"' and (m.materialTransferIssueHeaderTbl.generatedTime) < '"+sdf.format(tDate)+"' order by m.materialTransferItemTbl.materialTransferHeaderTbl.transferHeaderId ");
    			}*/
			
			finalList = (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		    }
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