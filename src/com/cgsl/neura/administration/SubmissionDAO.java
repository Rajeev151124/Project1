package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.TurnArndPayrBillSubmitTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class SubmissionDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 				= UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(SubmissionDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	public EntityWithPageCount searchSubmissionWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<TurnArndPayrBillSubmitTbl> screeningList		= 	null;
		List<TurnArndPayrBillSubmitTbl> screeningListSize 	= 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select DISTINCT e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName, " +
															 " e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId, " +
															 " e.financialDischargeTbl.generatedDate,e.financialDischargeTbl.generatedBy,e.status,e.amount,e.msCustomerSpTbl.name1 from TurnArndPayrBillSubmitTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.financialDischargeTbl.generatedDate >= '"+sdf.format(fromDate)+"' and e.financialDischargeTbl.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where e.financialDischargeTbl.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.financialDischargeTbl.generatedDate "+sortD+"");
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
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.financialDischargeTbl.generatedBy "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnArndPayrBillSubmitTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}

}