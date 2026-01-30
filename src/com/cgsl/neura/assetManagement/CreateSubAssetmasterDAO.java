package com.cgsl.neura.assetManagement;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;


/**
 * 23,oct-2018
 * @author divya.y
 *
 */
 
public class CreateSubAssetmasterDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(CreateSubAssetmasterDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public EntityWithPageCount searchSubAssetMaster(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchSubAssetMaster :-----");
		//SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList 	= 	null;
		//int listSize							=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();			
			StringBuffer queryBuf  		= 	new StringBuffer("from SubAssetManagementTbl e");
			/*if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}*/
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where  ");
				queryBuf.append(" ((UPPER(e.subAssetManagementDesc) like '%"+searchString+"%') or (UPPER(e.assetManagementTbl.assetManagementDesc) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.subAssetManagementId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.assetManagementTbl.assetManagementDesc "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.subAssetManagementDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterAssetLocationTbl.assetLocationDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterAssetClassTbl.assetClassDesc "+sortDirection+"");
					break;	
				
			}
			
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
			
		}finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
	
}