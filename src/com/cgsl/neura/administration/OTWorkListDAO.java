package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AldreteScoreOtTbl;
import com.cgsl.neura.bean.BldTransRecFrmOtTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.IntraOpAnesNotesOtTbl;
import com.cgsl.neura.bean.IntraOpNurNotesOtTbl;
import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.OtWorklistTbl;
import com.cgsl.neura.bean.PostAnesNotesOtTbl;
import com.cgsl.neura.bean.PostOpChecklistTbl;
import com.cgsl.neura.bean.PostOpNurNotesOtTbl;
import com.cgsl.neura.bean.PostOpOtTbl;
import com.cgsl.neura.bean.PreAnesthesiaNotesTbl;
import com.cgsl.neura.bean.PreOpChecklistTbl;
import com.cgsl.neura.bean.PreOpNotesOtTbl;
import com.cgsl.neura.bean.PreOpNurNotesOtTbl;
import com.cgsl.neura.bean.SurgeonNotesOtTbl;
import com.cgsl.neura.bean.SurgerySafetyChecklistTbl;
import com.cgsl.neura.bean.SwabCountOtTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class OTWorkListDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(OTWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
	String timeDiffFormat		=	util.getPropertyValueByPropertyFileAndPropertyName("MailProperties.properties", "timeDiffFormat");
	String timeConvertFunc		=	util.getPropertyValueByPropertyFileAndPropertyName("MailProperties.properties", "timeConvertFunction");
	
	public EntityWithPageCount searchWL(Date fromDate,Date toDate,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.otWorklistId," +
					"e.otShedulingTbl.patientDetailsTbl.patientId," +
					"concat(e.otShedulingTbl.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.patientDetailsTbl.firstName),concat(' ',e.otShedulingTbl.patientDetailsTbl.lastName))," +
					"e.otShedulingTbl.episodeDetailsTbl.episodeId," +
					"e.otShedulingTbl.patientDetailsTbl.dob," +
					"e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.otShedulingTbl.otRequestDetailsTbl.diagnosis," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc," +
					"concat(e.otShedulingTbl.empDetailsTblBySurgeonId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.firstName,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.middleName,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.lastName))))," +
					"concat(e.otShedulingTbl.empDetailsTblByAnesthetisticId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName))))," +
					"(select m.anesthesiaMethodDesc from MasterAnesthesiaMethodsTbl m where m.anesthesiaMethodId=e.otShedulingTbl.otRequestDetailsTbl.anesthesiaMethodId)," +
					"e.otShedulingTbl.startTime," +
					"e.otShedulingTbl.endTime," +
					"e.action,e.status,e.otShedulingTbl.episodeDetailsTbl.status," +
					"e.isPreOpNote,e.isSurgeonNote,e.isPostOpNote,e.otShedulingTbl.generatedDate," +
					"(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName)))) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId2.employeeId )," +
					"(select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId2.employeeId ), " +
					"(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName)))) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId3.employeeId )," +
					"(select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId3.employeeId ), " +
                    "(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName))))from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId4.employeeId )," +
                    "(select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId4.employeeId )," +
                    "(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName)))) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId5.employeeId )," +
                    "(select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId5.employeeId ) ," +
                    "(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName)))) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId6.employeeId )," +
                    "(select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId6.employeeId ) " +
					" from OtWorklistTbl e where UPPER(e.otShedulingTbl.status)!='CANCEL' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date toDate2=cal2.getTime();
				queryBuf.append(" and e.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and e.otShedulingTbl.operationDate < '"+sdf.format(toDate2)+"' ");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%')  or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%' or UPPER(e.action) like '%"+searchString+"%')) ");
			}
			
			switch(sortColumn) { // e.otShedulingTbl.generatedDate
				case 1:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.otShedulingTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.dob "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.otShedulingTbl.otRequestDetailsTbl.diagnosis "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.otShedulingTbl.empDetailsTblBySurgeonId.firstName "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by e.otShedulingTbl.generatedDate "+sortDirection+"");
					break;
				case 13:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 14:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.otShedulingTbl.otShedulingId desc");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.otWorklistId) from OtWorklistTbl e where UPPER(e.otShedulingTbl.status)!='CANCEL' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date toDate2=cal2.getTime();
				queryBuf1.append(" and e.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and e.otShedulingTbl.operationDate < '"+sdf.format(toDate2)+"' ");
			}
			
			if(searchString!=null && !searchString.equals("")){
			queryBuf1.append(" and ((UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%')  or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%' or UPPER(e.action) like '%"+searchString+"%')) ");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchWLForAns(Date fromDate,Date toDate,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		int size	=	0;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.otWorklistId," +
					"e.otShedulingTbl.patientDetailsTbl.patientId," +
					"concat(e.otShedulingTbl.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.patientDetailsTbl.firstName),concat(' ',e.otShedulingTbl.patientDetailsTbl.lastName))," +
					"e.otShedulingTbl.episodeDetailsTbl.episodeId," +
					"e.otShedulingTbl.patientDetailsTbl.dob," +
					"e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.otShedulingTbl.otRequestDetailsTbl.diagnosis," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc," +
					"concat(e.otShedulingTbl.empDetailsTblBySurgeonId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.firstName,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.middleName,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.lastName))))," +
					"concat(e.otShedulingTbl.empDetailsTblByAnesthetisticId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName))))," +
					"(select m.anesthesiaMethodDesc from MasterAnesthesiaMethodsTbl m where m.anesthesiaMethodId=e.otShedulingTbl.otRequestDetailsTbl.anesthesiaMethodId)," +
					"e.otShedulingTbl.startTime," +
					"e.otShedulingTbl.endTime," +
					"e.action,e.status,e.otShedulingTbl.episodeDetailsTbl.status," +
					"e.isIntraOpAnesNotes,e.isPostAnesNotes,e.otShedulingTbl.generatedDate," +
					"(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName)))) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId2.employeeId )," +
					"(select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId2.employeeId ) " +
					" from OtWorklistTbl e where UPPER(e.otShedulingTbl.status)!='CANCEL' ");//and e.otShedulingTbl.empDetailsTblByAnesthetisticId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf.append(" and e.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and e.otShedulingTbl.operationDate < '"+sdf.format(tDate)+"' ");
			}
			/*queryBuf.append(" and (e.otShedulingTbl.episodeDetailsTbl.status='open' or ");
			queryBuf.append("   (e.otShedulingTbl.episodeDetailsTbl.status='close' and 72 > (select 24*("+timeConvertFunc+"('"+sdf1.format(date)+"','"+timeDiffFormat+"') - "+timeConvertFunc+"("+util.getTimeFunction()+"(f.generatedTime,'"+timeDiffFormat+"'),'"+timeDiffFormat+"'))  from FinancialDischargeTbl f where f.episodeDetailsTbl.episodeId=e.otShedulingTbl.episodeDetailsTbl.episodeId)) ) ");
			*/
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or "
						+ "(UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or "
								+ "(UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%') or "
										+ "(UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or "
												+ "(UPPER(e.action) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%')or "
												+ "(UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%')  or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%')  or "
														+ "(UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%') )");
			}// modifed for sorting columns(BY Anil kumar). 
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.otShedulingTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.otShedulingTbl.otRequestDetailsTbl.diagnosis "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 13:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 14:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.otShedulingTbl.otShedulingId desc");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.otWorklistId) from OtWorklistTbl e where UPPER(e.otShedulingTbl.status)!='CANCEL' ");//where UPPER(e.otShedulingTbl.status)!='CANCEL' and e.otShedulingTbl.empDetailsTblByAnesthetisticId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()
			//queryBuf1.append(" and ("+util.getDateFunction()+"(e.otShedulingTbl.operationDate) >= '"+sdf.format(date)+"' or NVL(e.action,'a')!='Check Out From Recovery Room' )");
			//queryBuf1.append(" and e.otShedulingTbl.episodeDetailsTbl.status='open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf1.append(" and e.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and e.otShedulingTbl.operationDate < '"+sdf.format(tDate)+"' ");
			}
			//queryBuf1.append(" and (e.otShedulingTbl.episodeDetailsTbl.status='open' or ");
			//queryBuf1.append("   (e.otShedulingTbl.episodeDetailsTbl.status='close' and 72 > (select 24*("+timeConvertFunc+"('"+sdf1.format(date)+"','"+timeDiffFormat+"') - "+timeConvertFunc+"("+util.getTimeFunction()+"(f.generatedTime,'"+timeDiffFormat+"'),'"+timeDiffFormat+"'))  from FinancialDischargeTbl f where f.episodeDetailsTbl.episodeId=e.otShedulingTbl.episodeDetailsTbl.episodeId)) ) ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or "
						+ "(UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or "
								+ "(UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%') or "
										+ "(UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or "
												+ "(UPPER(e.action) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%')or "
												+ "(UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%')  or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%')  or "
														+ "(UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList = (List<OtWorklistTbl>) qry.list();
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchWLForPAC(Date fromDate,Date toDate,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<OtRequestDetailsTbl> screeningList = 	null;
		List<OtRequestDetailsTbl> screeningListSize = 	null;
	//	int listSize		=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.otRequestId,e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.masterTitleTbl.titleDesc, concat(' ',e.patientDetailsTbl.firstName),concat(' ',e.patientDetailsTbl.lastName))," +
					"e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.diagnosis,e.msMatServiceHeaderSpTbl.materialDesc,e.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc," +
					"concat(e.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',e.empDetailsTbl.firstName),concat(' ',e.empDetailsTbl.middleName),concat(' ',e.empDetailsTbl.lastName))," +
					"concat(e.empDetailsTblByAnesthesiologistId.masterTitleTbl.titleDesc,concat(' ',e.empDetailsTblByAnesthesiologistId.firstName),concat(' ',e.empDetailsTblByAnesthesiologistId.middleName),concat(' ',e.empDetailsTblByAnesthesiologistId.lastName))," +
					"m.anesthesiaMethodDesc," +
					"e.reqDate,e.reqTime,e.estimatedTime from OtRequestDetailsTbl e,MasterAnesthesiaMethodsTbl m ");
			queryBuf.append(" where UPPER(e.status)!='CANCEL' ");
			queryBuf.append(" and m.anesthesiaMethodId=e.anesthesiaMethodId ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date toDate2=cal2.getTime();
				queryBuf.append(" and e.reqDate >= '"+sdf.format(fromDate)+"' and e.reqDate < '"+sdf.format(toDate2)+"' ");
			}
			queryBuf.append(" and e.otRequestId not in (select s.otRequestDetailsTbl.otRequestId from OtShedulingTbl s where UPPER(s.status)='CANCEL')  ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append("(UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%' or UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' or UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%' or UPPER(e.diagnosis) like '%"+searchString+"%' or UPPER(e.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' or UPPER(e.empDetailsTblByAnesthesiologistId.firstName) like '%"+searchString+"%' or UPPER(e.empDetailsTblByAnesthesiologistId.middleName) like '%"+searchString+"%' or UPPER(e.empDetailsTblByAnesthesiologistId.lastName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.middleName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(m.anesthesiaMethodDesc) like '%"+searchString+"%') ");
			}
			//Added By Ashok 
			switch(sortColumn) { //
			case 1:
				queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
				break;	
			case 2:
				queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
				break;
		   case 3:
			queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
				break;
		   case 4:
			   queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
		   case 5:
				queryBuf.append(" order by Upper(e.diagnosis) "+sortDirection+"");
				break;
		   case 6:
			   queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
				break;	
		   case 7:
			   queryBuf.append(" order by e.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
				break;	
		   case 8:
			   queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
				break;	
		   case 9:
			   queryBuf.append(" order by e.empDetailsTblByAnesthesiologistId.firstName "+sortDirection+"");
				break;
		   case 10:
			   queryBuf.append(" order by m.anesthesiaMethodDesc "+sortDirection+"");
				break;
		   case 11:
			   queryBuf.append(" order by e.reqDate "+sortDirection+"");
				break;		
		   case 12:
			   queryBuf.append(" order by e.reqTime "+sortDirection+"");
				break;	
			default:
				queryBuf.append(" order by "+util.getDateFunction()+"(e.reqDate) desc,e.otRequestId desc");
				break;	
		}

			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.otRequestId) from OtRequestDetailsTbl e ,MasterAnesthesiaMethodsTbl m ");
			queryBuf1.append(" where UPPER(e.status)!='CANCEL' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date toDate2=cal2.getTime();
				queryBuf1.append(" and e.reqDate >= '"+sdf.format(fromDate)+"' and e.reqDate < '"+sdf.format(toDate2)+"' ");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append("(UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%' or UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' or UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%' or UPPER(e.diagnosis) like '%"+searchString+"%' or UPPER(e.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' or UPPER(e.empDetailsTblByAnesthesiologistId.firstName) like '%"+searchString+"%' or UPPER(e.empDetailsTblByAnesthesiologistId.middleName) like '%"+searchString+"%' or UPPER(e.empDetailsTblByAnesthesiologistId.lastName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.middleName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(m.anesthesiaMethodDesc) like '%"+searchString+"%')");
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<OtRequestDetailsTbl>) qry.list();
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
	
	public EntityWithPageCount searchWLForOTNurse(Date fromDate,Date toDate,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<OtWorklistTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.otWorklistId," +
					"e.otShedulingTbl.patientDetailsTbl.patientId," +
					"concat(e.otShedulingTbl.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.patientDetailsTbl.firstName),concat(' ',e.otShedulingTbl.patientDetailsTbl.lastName))," +
					"e.otShedulingTbl.episodeDetailsTbl.episodeId," +
					"e.otShedulingTbl.patientDetailsTbl.dob," +
					"e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.otShedulingTbl.otRequestDetailsTbl.diagnosis," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc," +
					"concat(e.otShedulingTbl.empDetailsTblBySurgeonId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.firstName),concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.middleName),concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.lastName))," +
					"concat(e.otShedulingTbl.empDetailsTblByAnesthetisticId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName),concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName),concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName))," +
					"(select m.anesthesiaMethodDesc from MasterAnesthesiaMethodsTbl m where m.anesthesiaMethodId=e.otShedulingTbl.otRequestDetailsTbl.anesthesiaMethodId)," +
					"e.otShedulingTbl.startTime," +
					"e.otShedulingTbl.endTime," +
					"e.action,e.status,e.otShedulingTbl.episodeDetailsTbl.status," +
					"e.isPreOpChecklist,e.isPreOpNurNote,e.isSwabCount,e.isSurgSafChecklist,e.isIntraOpNurNote," +
					"e.isPostOpChecklist,e.isPostOpNurNote,e.isAldreteScore,e.isBloodTransfusion,e.otShedulingTbl.generatedDate," +
					"(select concat(ads.firstName,concat(' ',ads.middleName),concat(' ',ads.lastName)) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId2.employeeId )," +
					"(select concat(ada.firstName,concat(' ',ada.middleName),concat(' ',ada.lastName)) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId2.employeeId ) " + 
					" from OtWorklistTbl e where UPPER(e.otShedulingTbl.status)!='CANCEL' ");//and e.otShedulingTbl.empDetailsTblByNurseId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf.append(" and e.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and e.otShedulingTbl.operationDate < '"+sdf.format(tDate)+"' ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%') or (UPPER(e.action) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
			case 1:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.patientId "+sortDirection+"");
				break;	
			case 2:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.firstName "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by e.otShedulingTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.dob "+sortDirection+"");
				break;	
			case 5:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by e.otShedulingTbl.otRequestDetailsTbl.diagnosis "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by e.action "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by e.status "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by e.otShedulingTbl.otRequestDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by e.otShedulingTbl.otRequestDetailsTbl.empDetailsTbl.middleName "+sortDirection+"");
				break;
			case 12:
				queryBuf.append(" order by e.otShedulingTbl.otRequestDetailsTbl.empDetailsTbl.lastName "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by e.otShedulingTbl.generatedDate "+sortDirection+"");
				break;
			default:
				queryBuf.append(" order by e.otShedulingTbl.otShedulingId desc");
				break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.otWorklistId) from OtWorklistTbl e where UPPER(e.otShedulingTbl.status)!='CANCEL' ");// and e.otShedulingTbl.empDetailsTblByNurseId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf1.append(" and e.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and e.otShedulingTbl.operationDate < '"+sdf.format(tDate)+"' ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%') or (UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%') or (UPPER(e.action) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<OtWorklistTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchWLForWardNurse(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<OtWorklistTbl> screeningListSize = 	null;
		List<OtWorklistTbl> screeningList = 	null;
	
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.otWorklistId," +
					"e.otShedulingTbl.patientDetailsTbl.patientId," +
					"concat(e.otShedulingTbl.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.patientDetailsTbl.firstName),concat(' ',e.otShedulingTbl.patientDetailsTbl.middleName),concat(' ',e.otShedulingTbl.patientDetailsTbl.lastName))," +
					"e.otShedulingTbl.episodeDetailsTbl.episodeId," +
					"e.otShedulingTbl.patientDetailsTbl.dob," +
					"e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.otShedulingTbl.otRequestDetailsTbl.diagnosis," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc," +
					"e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc," +
					"concat(e.otShedulingTbl.empDetailsTblBySurgeonId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.firstName),concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.middleName),concat(' ',e.otShedulingTbl.empDetailsTblBySurgeonId.lastName))," +
					"concat(e.otShedulingTbl.empDetailsTblByAnesthetisticId.masterTitleTbl.titleDesc,concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName),concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName),concat(' ',e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName))," +
					"m.anesthesiaMethodDesc," +
					"e.otShedulingTbl.startTime," +
					"e.otShedulingTbl.endTime," +
					"e.action,e.status,e.otShedulingTbl.episodeDetailsTbl.status," +
					"(select concat(ads.masterTitleTbl.titleDesc,concat(' ',ads.firstName,concat(' ',ads.middleName,concat(' ',ads.lastName)))) from EmpDetailsTbl ads where ads.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId2.employeeId )," +
					" (select concat(ada.masterTitleTbl.titleDesc,concat(' ',ada.firstName,concat(' ',ada.middleName,concat(' ',ada.lastName)))) from EmpDetailsTbl ada where ada.employeeId=e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId2.employeeId )  " +
					" from OtWorklistTbl e, MasterAnesthesiaMethodsTbl m where UPPER(e.otShedulingTbl.status)!='CANCEL'");
			queryBuf.append(" and m.anesthesiaMethodId=e.otShedulingTbl.otRequestDetailsTbl.anesthesiaMethodId ");
			queryBuf.append(" and e.otShedulingTbl.episodeDetailsTbl.status='open' and nvl(e.isPreOpChecklist,'0')!='1' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.middleName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%' or UPPER(e.action) like '%"+searchString+"%' or UPPER(e.status) like '%"+searchString+"%' or UPPER(to_char(e.otShedulingTbl.startTime)) like '%"+searchString+"%' or UPPER(to_char(e.otShedulingTbl.endTime)) like '%"+searchString+"%' or UPPER(m.anesthesiaMethodDesc) like '%"+searchString+"%')");
			}
			
			switch(sortColumn) {
			case 1:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.patientId "+sortDirection+"");
				break;	
			case 2:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.firstName "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by e.otShedulingTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.dob "+sortDirection+"");
				break;	
			case 5:
				queryBuf.append(" order by e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by Upper(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by e.otShedulingTbl.empDetailsTblBySurgeonId.firstName "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by  e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by m.anesthesiaMethodDesc "+sortDirection+"");
				break;
			case 12:
				queryBuf.append(" order by e.otShedulingTbl.startTime "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by e.action "+sortDirection+"");
				break;
			case 14:
				queryBuf.append(" order by e.status "+sortDirection+"");
				break;
			case 16:
				queryBuf.append(" order by e.otShedulingTbl.empDetailsTblByAdditionalSurgeonId2.firstName "+sortDirection+"");
				break;
			case 17:
				queryBuf.append(" order by e.otShedulingTbl.empDetailsTblByAdditionalAnesthetisticId2.firstName "+sortDirection+"");
				break;
			default:
				queryBuf.append(" order by e.otShedulingTbl.otShedulingId desc");
				break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.otWorklistId) from OtWorklistTbl e,MasterAnesthesiaMethodsTbl m where UPPER(e.otShedulingTbl.status)!='CANCEL'");
			queryBuf1.append(" and e.otShedulingTbl.episodeDetailsTbl.status='open' and nvl(e.isPreOpChecklist,'0')!='1' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and (UPPER(e.otShedulingTbl.patientDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.middleName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.patientId) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.otRequestDetailsTbl.diagnosis) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.middleName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblBySurgeonId.lastName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.firstName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.middleName) like '%"+searchString+"%' or UPPER(e.otShedulingTbl.empDetailsTblByAnesthetisticId.lastName) like '%"+searchString+"%' or UPPER(e.action) like '%"+searchString+"%' or UPPER(e.status) like '%"+searchString+"%' or UPPER(to_char(e.otShedulingTbl.startTime)) like '%"+searchString+"%' or UPPER(to_char(e.otShedulingTbl.endTime)) like '%"+searchString+"%' or UPPER(m.anesthesiaMethodDesc) like '%"+searchString+"%')");
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<OtWorklistTbl>) qry.list();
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
	
	
	public ArrayList<OtWorklistTbl> getOtWorklistDetails(int id)	{
		ArrayList<OtWorklistTbl> list 	=	new ArrayList<OtWorklistTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from OtWorklistTbl e where e.otWorklistId="+id;
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<OtWorklistTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	public ArrayList<OtRequestDetailsTbl> getOtRequestDetails(String id)	{
		ArrayList<OtRequestDetailsTbl> list 	=	new ArrayList<OtRequestDetailsTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from OtRequestDetailsTbl e where e.otRequestId='"+id+"' ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<OtRequestDetailsTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * @param id
	 * @param note
	 * @return
	 */
	public boolean checkNotes(int id, String note){
		boolean flag				=	false;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Long listSize			=	(Long)session.createQuery("select count(otWorklistId) from OtWorklistTbl e where e.otWorklistId="+id+" and e."+note+"='1' ").uniqueResult();
			session.getTransaction().commit();
			if(listSize!=null && listSize.intValue()>0){
				flag	=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param id
	 * @param note
	 * @return
	 */
	public int checkSwabCountForm(int id, String note){
		ArrayList list	=	new ArrayList();
		Integer flag		=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList)session.createQuery("select e.isSwabCount from OtWorklistTbl e where e.otWorklistId="+id+" and e."+note+"<=4 ").list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				for (int i = 0; i < list.size(); i++) {
					Integer obj	=	(Integer)list.get(i);
					flag		=	obj;
				}	
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<SurgeonNotesOtTbl> getSurgeonNotes(int id,String userName){
		ArrayList<SurgeonNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<SurgeonNotesOtTbl>)session.createQuery("from SurgeonNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id+" and e.generatedBy='"+userName+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList<SurgeonNotesOtTbl> getSurgeonNotesAfterSignOff(int id,String userName){
		ArrayList<SurgeonNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<SurgeonNotesOtTbl>)session.createQuery("from SurgeonNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id+" and e.generatedBy='"+userName+"' and (e.signOff,'0')='1' ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PreOpNotesOtTbl> getPreOpNotes(int id){
		ArrayList<PreOpNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PreOpNotesOtTbl>)session.createQuery("from PreOpNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PostOpOtTbl> getPostOperativeNotes(int id) {
		ArrayList<PostOpOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PostOpOtTbl>)session.createQuery("from PostOpOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PreAnesthesiaNotesTbl> getPreAnesthesiaNotes(String id) {
		ArrayList<PreAnesthesiaNotesTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PreAnesthesiaNotesTbl>)session.createQuery("from PreAnesthesiaNotesTbl e where e.otRequestDetailsTbl.otRequestId='"+id+"' ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList<PreAnesthesiaNotesTbl> getPreAnesthesiaNotesAfterSignOff(String id) {
		ArrayList<PreAnesthesiaNotesTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PreAnesthesiaNotesTbl>)session.createQuery("from PreAnesthesiaNotesTbl e where (e.signOff,'0')='1' and e.otRequestDetailsTbl.otRequestId='"+id+"' ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PostAnesNotesOtTbl> getPostAnesNotes(int id) {
		ArrayList<PostAnesNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PostAnesNotesOtTbl>)session.createQuery("from PostAnesNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<IntraOpAnesNotesOtTbl> getIntraOpAnesNotes(int id) {
		ArrayList<IntraOpAnesNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<IntraOpAnesNotesOtTbl>)session.createQuery("from IntraOpAnesNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PreOpNurNotesOtTbl> getPreOpNurNotes(int id) {
		ArrayList<PreOpNurNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PreOpNurNotesOtTbl>)session.createQuery("from PreOpNurNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<IntraOpNurNotesOtTbl> getIntraOpNurNotes(int id) {
		ArrayList<IntraOpNurNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<IntraOpNurNotesOtTbl>)session.createQuery("from IntraOpNurNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PostOpNurNotesOtTbl> getPostOpNurNotes(int id) {
		ArrayList<PostOpNurNotesOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PostOpNurNotesOtTbl>)session.createQuery("from PostOpNurNotesOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PreOpChecklistTbl> getPreOpCheckList(int id) {
		ArrayList<PreOpChecklistTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PreOpChecklistTbl>)session.createQuery("from PreOpChecklistTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<PostOpChecklistTbl> getPostOpCheckList(int id) {
		ArrayList<PostOpChecklistTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<PostOpChecklistTbl>)session.createQuery("from PostOpChecklistTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<SurgerySafetyChecklistTbl> getSurgicalSafetyCheck(int id) {
		ArrayList<SurgerySafetyChecklistTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<SurgerySafetyChecklistTbl>)session.createQuery("from SurgerySafetyChecklistTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<AldreteScoreOtTbl> getAldreteScore(int id) {
		ArrayList<AldreteScoreOtTbl> list	=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<AldreteScoreOtTbl>)session.createQuery("from AldreteScoreOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<BldTransRecFrmOtTbl> getBloodTransForm(int id) {
		ArrayList<BldTransRecFrmOtTbl> list	=	new ArrayList<BldTransRecFrmOtTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<BldTransRecFrmOtTbl>)session.createQuery("from BldTransRecFrmOtTbl e where e.otWorklistTbl.otWorklistId="+id+"").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public ArrayList<SwabCountOtTbl> getSwabCountForm(int id) {
		ArrayList<SwabCountOtTbl> list	=	new ArrayList<SwabCountOtTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list				=	(ArrayList<SwabCountOtTbl>)session.createQuery("from SwabCountOtTbl e where e.otWorklistTbl.otWorklistId="+id).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public String getGeneratedTime(String tableName,int id) {
		String time="";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Date d				=	(Date)session.createQuery("select e.generatedDate from "+tableName+" e where e.otWorklistTbl.otWorklistId="+id).uniqueResult();
			if(d!=null){
				time	=	sdf.format(d);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return time;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public String getGeneratedTimeForSurgeonNotes(String tableName,int id,String userName) {
		String time="";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Date d				=	(Date)session.createQuery("select e.generatedDate from "+tableName+" e where e.otWorklistTbl.otWorklistId="+id+" and e.generatedBy='"+userName+"' and (e.signOff,'0')='1' ").uniqueResult();
			if(d!=null){
				time	=	sdf.format(d);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return time;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public String getGeneratedTimeForSurgeonNotes1(String tableName,int id,String userName) {
		String time="";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Date d				=	(Date)session.createQuery("select e.generatedTime from "+tableName+" e where e.otWorklistTbl.otWorklistId="+id+" and e.generatedBy='"+userName+"' and (e.signOff,'0')='1' ").uniqueResult();
			if(d!=null){
				time	=	sdf.format(d);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return time;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public String getGeneratedTimeForBloodTransfusion(String tableName,int id) {
		String time="";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Date d				=	(Date)session.createQuery("select e.generatedTime from "+tableName+" e where e.otWorklistTbl.otWorklistId="+id).uniqueResult();
			if(d!=null){
				time	=	sdf.format(d);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return time;
	}
	
	/**
	 * @param id
	 * @return
	 */
	public String getSwabCountGeneratedTime(String tableName,int id) {
		String time="";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Date d				=	(Date)session.createQuery("select generateDate from "+tableName+" e where e.otWorklistTbl.otWorklistId="+id).uniqueResult();
			if(d!=null){
				time	=	sdf.format(d);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return time;
	}
	
	public boolean updateContinuosProceduresDetails(String schedulingId,String surgeon,String procedure,String procedureID,int countVal,Long surgeonID){
		boolean flag				=	false;
		Session session 			= 	null;
		try {
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" update OtShedulingTbl e ");
			queryBuf.append(" set e."+surgeon+"="+surgeonID+",e."+procedure+"='"+procedureID+"',e.procedureCount="+countVal);
			if(schedulingId!=null && !schedulingId.equals("")){
				queryBuf.append(" where e.otShedulingId = '"+schedulingId+"'" );
			}
			String hqlQuery 		= 	queryBuf.toString();
			int i 					= 	session.createQuery(hqlQuery).executeUpdate();
			if(i>0){
				flag=true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	//Added by Ravi
	public EntityWithPageCount searchOTPWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf2				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List screeningList 					= 	null;
		List screeningListFinal 			=	new ArrayList();
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		Date currDate						=	new Date();
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf		=	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc, b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName ,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.orderId,e.generatedTime from EpisodeServiceRenderedTbl e, BookBedTbl b where b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and e.episodeDetailsTbl.episodeType in ('ipd','dac') and (e.quantity)<>(e.confirmedQty)+(e.pharmacyConfirmQuantity) and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and (e.deleteFlag)='1' and e.episodeDetailsTbl.status='open' and (e.status)='OT Pharmacy' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(currDate)+"') ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')  or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId, e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId, b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.orderId,e.generatedTime ");
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;	
			}
			
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 					= 	(List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				IPDPharmacyWorkListVO workVo	=	null;
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					workVo						=	new IPDPharmacyWorkListVO();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							workVo.setPatientId(obj[0].toString());
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							workVo.setFirstName(obj[1].toString());
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							workVo.setLastName(obj[2].toString());
						}
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							workVo.setDob(util.convertDatetoAge(sdf1.format(sdf2.parse(obj[3].toString()))));
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							workVo.setEpisodeId(obj[4].toString());
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							workVo.setFloor(obj[5].toString());
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							workVo.setNursinStationName(obj[6].toString());
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							workVo.setRoomName(obj[7].toString());
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							workVo.setBedName(obj[8].toString());
						}
						
						String indentedBy	=	"";
						if(obj[9]!=null && obj[9]!="" && !obj[9].equals("")){
							indentedBy	=	obj[9].toString();
						}
						if(obj[10]!=null && obj[10]!="" && !obj[10].equals("")){
							indentedBy	=	indentedBy +" "+obj[10].toString();
						}
						workVo.setIndentedBy(indentedBy);
						
						if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
							workVo.setGeneratedBy(obj[11].toString());
						}
						
						if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
							workVo.setGeneratedDate(sdf.parse(sdf.format((Date)obj[12])));
						}
						if(obj[13]!=null && obj[13]!="" && !obj[13].equals("")){
							workVo.setPatientCategory(obj[13].toString());
						}
						if(obj[14]!=null && obj[14]!="" && !obj[14].equals("")){
							workVo.setOrderId(obj[14].toString());
						}
						if(obj[15]!=null && obj[15]!="" && !obj[15].equals("")){
							workVo.setGeneratedTime((Date)obj[15]);
						}
						screeningListFinal.add(workVo);
					}
				}
			}
		
			session.getTransaction().commit();
		} catch(Exception e) { 
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	
}