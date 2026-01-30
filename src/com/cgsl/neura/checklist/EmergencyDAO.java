package com.cgsl.neura.checklist;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CisfFormDetailsTbl;
import com.cgsl.neura.bean.EmergencyCallDetailsTbl;
import com.cgsl.neura.bean.FirstInformationReportTbl;
import com.cgsl.neura.bean.HealthRegisterDetailsTbl;
import com.cgsl.neura.bean.HivMopngReportTbl;
import com.cgsl.neura.bean.LinenChangingRegisterTbl;
import com.cgsl.neura.bean.NurseShiftHandOverFormTbl;
import com.cgsl.neura.fab.FabDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class EmergencyDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(EmergencyDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	public EntityWithPageCount searchECD(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<EmergencyCallDetailsTbl> screeningList = 	null;
		List<EmergencyCallDetailsTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EmergencyCallDetailsTbl e where (e.locationId='"+locId+"' or e.locationId is null )");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
				queryBuf.append("and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.patName) like '%"+searchString+"%' or UPPER(to_char(e.mobileNo)) like '%"+searchString+"%' or UPPER(to_char(e.callRecvDate)) like '%"+searchString+"%' or UPPER(to_char(e.callRecvTime)) like '%"+searchString+"%' or UPPER(to_char(e.locationId)) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%' or UPPER(to_char(e.generatedDate)) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.ecdId desc");   //sohaib
			switch(sortColumn) {
				 case 0:
					    queryBuf.append(" order by e.ecdId "+sortDirection+"");
					    break;
				case 1:
			    	//String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				    queryBuf.append(" order by UPPER(e.patName) "+sortDirection+"");
				    break;    
			    case 2:
				    queryBuf.append(" order by e.mobileNo "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.callRecvDate "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.callRecvTime "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.location "+sortDirection+"");
				    break;
				case 6:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			        break;
				case 8:
					queryBuf.append(" order by e.locationId "+sortDirection+"");
			        break;
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EmergencyCallDetailsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	//sohaib
	public EntityWithPageCount searchNurseShiftHandover(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<NurseShiftHandOverFormTbl> screeningList = 	null;
		List<NurseShiftHandOverFormTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from NurseShiftHandOverFormTbl e where (e.locationId='"+locId+"' or e.locationId is null) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.shiftType) like '%"+searchString+"%' or UPPER(to_char(e.shiftDate)) like '%"+searchString+"%' or UPPER(e.givenName) like '%"+searchString+"%' or UPPER(e.recName) like '%"+searchString+"%' or UPPER(e.generatedBy) like '%"+searchString+"%' UPPER(to_char(e.generatedDate)) like '%"+searchString+"%' UPPER(to_char(e.locationId)) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.shiftHandoverId desc");   sohaib
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.shiftHandoverId "+sortD+"");
				    //queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break; 
				case 1:
					queryBuf.append(" order by e.shiftType "+sortDirection+"");
			    	//String sortD=sortDirection.equals("asc") ? "desc" : "asc";     sohaib
				    //queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;    
			    case 2:
			    	queryBuf.append(" order by e.shiftDate "+sortDirection+"");
				    //queryBuf.append(" order by e.shiftType "+sortDirection+"");
				    break;
			    case 3:
			    	queryBuf.append(" order by UPPER(e.givenName) "+sortDirection+"");
				    //queryBuf.append(" order by e.shiftDate "+sortDirection+"");
				    break;
			    case 4:
			    	queryBuf.append(" order by UPPER(e.recName) "+sortDirection+"");
			    	//queryBuf.append(" order by e.givenName "+sortDirection+"");
			    	break;
			    case 5:
			    	queryBuf.append(" order by UPPER(e.generatedBy) "+sortDirection+"");
			    	//queryBuf.append(" order by e.recName "+sortDirection+"");
			    	break;
			    case 6:
			    	queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			    	//queryBuf.append(" order by e.generatedBy "+sortDirection+"");
			    	break;
			    case 7:
			    	queryBuf.append(" order by e.locationId "+sortDirection+"");
			    	break;
			   
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<NurseShiftHandOverFormTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}

}
