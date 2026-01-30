package com.cgsl.neura.administration;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class AdmissionReceiptWLDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(CheckOutListDAO.class);
	Utility   util      = 	Utility.getInstance();
	public EntityWithPageCount searchDetails(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		List screeningListSize 		 = 	null;
		
		Session session 			 = 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedTime, e.patientDetailsTbl.patientId," +
															 "concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)))),"+
															 "e.patientDetailsTbl.masterGenderTbl.genderDesc,"+
															 "e.episodeId,"+
															 "e.patientDetailsTbl.mobile," +
															 "e.generatedTime from EpisodeDetailsTbl e where e.episodeType in ('ipd','dac') ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or " +
			                         " (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')) ");
			}
			//To Get latest record on top added by sohaib
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedTime "+sortD+" ");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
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
