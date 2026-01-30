package com.cgsl.neura.administration;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class CheckOutListDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CheckOutListDAO.class);
	Utility   util      = 	Utility.getInstance();
	
	public EntityWithPageCount searchDetails(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		List screeningListSize 		 = 	null;
		Session session 			 = 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select d.dischargeId,"+
					                                         "d.patientDetailsTbl.patientId," +
															 "concat(d.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(d.patientDetailsTbl.firstName,concat(' ',d.patientDetailsTbl.lastName)))),"+
															 "d.patientDetailsTbl.masterGenderTbl.genderDesc,"+
															 "d.episodeDetailsTbl.episodeId,"+
															 "d.generatedTime," +
															 "d.dischargeType," +
															 "d.generatedBy from MedicalDischargeDetailsTbl d where d.cancelFlag='0' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(d.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(d.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
			                         "(UPPER(d.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or "+
			                         " (UPPER(d.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(d.patientDetailsTbl.lastName) like '%"+searchString+"%')) ");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by d.generatedTime  "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by d.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by d.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by d.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by d.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by d.generatedTime "+sortDirection+"");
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
