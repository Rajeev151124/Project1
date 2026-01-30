package com.cgsl.neura.checklist;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AmbulanceConditionTbl;
//import com.cgsl.neura.fab.FabDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class AmbulanceDAO {
	

	//org.apache.log4j.Logger log	=	Logger.getLogger(FabDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	
	
	public EntityWithPageCount search111(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		//log.info("-----: search Floor Type Method :-----");
		List<AmbulanceConditionTbl> screeningList = 	null;
		List<AmbulanceConditionTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from AmbulanceConditionTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.ConditionOfBreak) like '%"+searchString+"%') or (UPPER(to_char(e.ambulanceDate)) like '%"+searchString+"%') or (UPPER(e.ConditionOfEmergency) like '%"+searchString+"%') or (UPPER(e.ConditionOfAirpressure) like '%"+searchString+"%') or (UPPER(e.ConditionOfWipers) like '%"+searchString+"%')  or (UPPER(e.ConditionOfSpareTyre) like '%"+searchString+"%') or (UPPER(e.EngineOilLevel) like '%"+searchString+"%')  or (UPPER(e.WaterCoolantLevel) like '%"+searchString+"%')  or (UPPER(e.ConditionOfBattery) like '%"+searchString+"%') or (UPPER(e.DieselInTankFull) like '%"+searchString+"%') or (UPPER(e.ConditionOfHeadLights) like '%"+searchString+"%') or (UPPER(e.AC) like '%"+searchString+"%') or (UPPER(e.Remarks) like '%"+searchString+"%') or (UPPER(e.AmbulanceDriver) like '%"+searchString+"%')or (UPPER(e.MedicalOfficer) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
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
				    queryBuf.append(" order by e.ConditionOfBreak "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.ConditionOfEmergency "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.ConditionOfBattery "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.ConditionOfHeadLights "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.ConditionOfAirpressure "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.ConditionOfSpareTyre "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.ConditionOfWipers "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.DieselInTankFull "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.EngineOilLevel "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.WaterCoolantLevel "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.AC "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.Remarks "+sortDirection+"");
				    break;
				    
			    case 14:
				    queryBuf.append(" order by e.AmbulanceDriver "+sortDirection+"");
				    break;
				    
			    case 15:
				    queryBuf.append(" order by e.MedicalOfficer "+sortDirection+"");
				    break;
				case 16:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 17:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 18:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 19:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
			        break;
			}
			String query			=	queryBuf.toString();
			//log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AmbulanceConditionTbl>) qry.list();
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
	
	public EntityWithPageCount searchMwia(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		//log.info("-----: search Floor Type Method :-----");
		List<AmbulanceConditionTbl> screeningList = 	null;
		List<AmbulanceConditionTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.ambulanceId,e.mwaDate,e.actFlagOne,e.actFlagTwo,e.actFlagThre,e.actFlagFour,e.actFlagFive,e.actFlagSix,e.actFlagSev,e.actFlagEigh,e.torchL,e.drinkW,e.blaPil,e.steBas,e.mOffier,e.MedicalOfficer,e.generatedBy,e.generatedDate,e.updatedBy,e.updatedDate,e.locationId"
					+ " from AmbulanceConditionTbl e where noteType= 'Mwia' and (e.locationId='"+locId+"' or e.locationId is null )  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(e.ambulanceId) like '%"+searchString+"%') or (UPPER(e.mwaDate) like '%"+searchString+"%') or (UPPER(e.actFlagOne) like '%"+searchString+"%') or (UPPER(e.actFlagTwo) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.MedicalOfficer) like '%"+searchString+"%') or (UPPER(e.mOffier) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			queryBuf.append("order by e.ambulanceId desc");
			//firstClause 		= 	false;
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.mwaDate "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.actFlagOne "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.actFlagTwo "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.actFlagThre "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.actFlagFour "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.actFlagFive "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.actFlagSix "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.actFlagSev "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.actFlagEigh "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.torchL "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.drinkW "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.blaPil "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.steBas "+sortDirection+"");
				    break;
				    
			    case 14:
				    queryBuf.append(" order by e.firstA "+sortDirection+"");
				    break;
				    
			    case 15:
				    queryBuf.append(" order by e.bpAppa "+sortDirection+"");
				    break;
				case 16:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 17:
					queryBuf.append(" order by e.mOffier "+sortDirection+"");
					break;
				case 18:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 19:
					queryBuf.append(" order by e.MedicalOfficer "+sortDirection+"");
			        break;
			}
			String query			=	queryBuf.toString();
			//log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AmbulanceConditionTbl>) qry.list();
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
