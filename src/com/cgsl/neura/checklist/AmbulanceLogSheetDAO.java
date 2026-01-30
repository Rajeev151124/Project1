package com.cgsl.neura.checklist;

import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AmbulanceLogSheetTbl;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class AmbulanceLogSheetDAO {
	
	//org.apache.log4j.Logger log	=	Logger.getLogger(FabDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	public EntityWithPageCount searchAls(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		//log.info("-----: search Floor Type Method :-----");
		List<AmbulanceLogSheetTbl> screeningList = 	null;
		List<AmbulanceLogSheetTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from AmbulanceLogSheetTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.vehicleNo) like '%"+searchString+"%') or (UPPER(to_char(e.ambulanceDate)) like '%"+searchString+"%') or (UPPER(to_char(e.departedTime)) like '%"+searchString+"%') or (UPPER(to_char(e.returnTime)) like '%"+searchString+"%') or (UPPER(to_char(e.generatedDate)) like '%"+searchString+"%') or (UPPER(e.tripDetails) like '%"+searchString+"%') or (UPPER(to_char(e.OpeningKM)) like '%"+searchString+"%') or (UPPER(to_char(e.closingKM)) like '%"+searchString+"%') or (UPPER(e.driversSign) like '%"+searchString+"%') or (UPPER(e.driversSign) like '%"+searchString+"%') or (UPPER(e.nsgOfficerSign) like '%"+searchString+"%') or (UPPER(e.cmoName) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			 	case 0:
			 		String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			    	queryBuf.append(" order by e.ambulanceId "+sortD+"");
			    	break;
			    case 1:
			    	queryBuf.append(" order by e.ambulanceDate "+sortDirection+"");
			    	break;
			    case 2:
			    	queryBuf.append(" order by e.vehicleNo "+sortDirection+"");
			    	break;
			    case 3:
			    	queryBuf.append(" order by e.tripDetails "+sortDirection+"");
			    	break;
			    case 4:
			    	queryBuf.append(" order by e.OpeningKM "+sortDirection+"");
			    	break;
			    case 5:
			    	queryBuf.append(" order by e.closingKM "+sortDirection+"");
			    	break;
			    case 6:
			    	queryBuf.append(" order by e.departedTime "+sortDirection+"");
			    	break;
			    case 7:
			    	queryBuf.append(" order by e.returnTime "+sortDirection+"");
			    	break;
			    case 8:
			    	queryBuf.append(" order by e.driversSign "+sortDirection+"");
			    	break;
			    case 9:
			    	queryBuf.append(" order by e.nsgOfficerSign "+sortDirection+"");
			    	break;
			    case 10:
			    	queryBuf.append(" order by e.cmoName "+sortDirection+"");
			    	break;
			    case 11:
			    	queryBuf.append(" order by e.remarks "+sortDirection+"");
			    	break;
			    case 12:
			    	queryBuf.append(" order by e.generatedBy "+sortDirection+"");
			    	break;
			    case 13:
			    	queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			    	break;
			    
			    
			}
			String query			=	queryBuf.toString();
			//log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AmbulanceLogSheetTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			//log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}
