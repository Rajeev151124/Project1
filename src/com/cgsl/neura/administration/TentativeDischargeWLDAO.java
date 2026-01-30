package com.cgsl.neura.administration;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked"})
public class TentativeDischargeWLDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(CheckOutListDAO.class);
	Utility   util      = 	Utility.getInstance();
	
	public EntityWithPageCount searchDetails(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		List screeningListSize 		 = 	null;
		
		Session session 			 = 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select t.patientDetailsTbl.patientId," +
															 "concat(t.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(t.patientDetailsTbl.firstName,concat(' ',t.patientDetailsTbl.lastName)))),"+
															 "concat(t.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(t.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',t.episodeDetailsTbl.empDetailsTbl.middleName),concat(' ',t.episodeDetailsTbl.empDetailsTbl.lastName)))),"+
															 "t.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc," +
															 "t.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc," +
															 "t.masterBedTbl.bedName,"+
															 "t.episodeDetailsTbl.episodeId,"+
															 "t.episodeDetailsTbl.generatedTime,"+
															 "t.tentativeDischargeDate,"+
															 "t.tentativeRemarks,"+
															 "t.generatedBy,"+
															 "t.generatedTime from TentativeDischargeDateTbl t where t.episodeDetailsTbl.episodeType='ipd' and t.activeFlag='1' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(t.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(t.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
			                         " (UPPER(t.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.lastName) like '%"+searchString+"%')) ");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by t.generatedTime "+sortD+" ");
					break;
				case 1:
					queryBuf.append(" order by t.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by t.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by t.patientDetailsTbl.lastName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by t.episodeDetailsTbl.episodeId "+sortDirection+"");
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
}
