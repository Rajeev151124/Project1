package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CathLabRequestDetailsTbl;
import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings("unchecked")
public class CathLabRequestDAO {	
	Utility util 				= 	Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1		=	new SimpleDateFormat("yyyy-MM-dd");
	org.apache.log4j.Logger log	=	Logger.getLogger(CathLabRequestDAO.class);

	public int checkRequestDetails(CathLabRequestDetailsTbl vo) {
		
		int val  = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//ArrayList<OtRequestDetailsTbl> list  = (ArrayList<OtRequestDetailsTbl>)session.createQuery(" from OtRequestDetailsTbl b where b.patientDetailsTbl.patientId ='"+vo.getPatientDetailsTbl().getPatientId()+"' and b.bookingType='"+vo.getBookingType()+"' and b.masterDepartmentTblByReqDepartmentId.deptId="+vo.getMasterDepartmentTblByReqDepartmentId().getDeptId()+" and b.masterBillHeadsTbl.billHeadsCode='"+vo.getMasterBillHeadsTbl().getBillHeadsCode()+"' and b.msMatServiceHeaderSpTbl.materialServiceSpId='"+vo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and b.masterDepartmentTblByDepartmentId.deptId="+vo.getMasterDepartmentTblByDepartmentId().getDeptId()+" and b.masterActivityAreaTbl.activityAreaId="+vo.getMasterActivityAreaTbl().getActivityAreaId()+" and b.empDetailsTbl.employeeId="+vo.getEmpDetailsTbl().getEmployeeId()+" and b.reqTime='"+vo.getReqTime()+"' and b.reqDate='"+sdf.format(vo.getReqDate())+"' and b.estimatedTime='"+vo.getEstimatedTime()+"' and b.anesthesiaMethodId='"+vo.getAnesthesiaMethodId()+"'").list();
			//ArrayList<String> list  = (ArrayList<String>)session.createQuery("select b.cathRequestId from CathLabRequestDetailsTbl b where b.patientDetailsTbl.patientId ='"+vo.getPatientDetailsTbl().getPatientId()+"' and b.bookingType='"+vo.getBookingType()+"'  and b.masterBillHeadsTbl.billHeadsCode='"+vo.getMasterBillHeadsTbl().getBillHeadsCode()+"' and b.msMatServiceHeaderSpTbl.materialServiceSpId='"+vo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and b.masterDepartmentTblByDepartmentId.deptId="+vo.getMasterDepartmentTblByDepartmentId().getDeptId()+" and b.masterActivityAreaTbl.activityAreaId="+vo.getMasterActivityAreaTbl().getActivityAreaId()+" and b.empDetailsTbl.employeeId="+vo.getEmpDetailsTbl().getEmployeeId()+" and b.reqTime='"+vo.getReqTime()+"' and b.reqDate='"+sdf.format(vo.getReqDate())+"' and b.estimatedTime='"+vo.getEstimatedTime()+"' and b.anesthesiaMethodId='"+vo.getAnesthesiaMethodId()+"'").list();
			StringBuffer query	=	new StringBuffer("select b.cathRequestId from CathLabRequestDetailsTbl b where b.patientDetailsTbl.patientId ='"+vo.getPatientDetailsTbl().getPatientId()+"' and b.bookingType='"+vo.getBookingType()+"'  and b.masterBillHeadsTbl.billHeadsCode='"+vo.getMasterBillHeadsTbl().getBillHeadsCode()+"' and b.msMatServiceHeaderSpTbl.materialServiceSpId='"+vo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and b.masterDepartmentTblByDepartmentId.deptId="+vo.getMasterDepartmentTblByDepartmentId().getDeptId()+" and b.masterActivityAreaTbl.activityAreaId="+vo.getMasterActivityAreaTbl().getActivityAreaId()+" and b.empDetailsTbl.employeeId="+vo.getEmpDetailsTbl().getEmployeeId()+" and b.reqTime='"+vo.getReqTime()+"' and b.reqDate='"+sdf1.format(vo.getReqDate())+"' and b.estimatedTime='"+vo.getEstimatedTime()+"'");
			if(vo.getAnesthesiaMethodId()!=null && !vo.getAnesthesiaMethodId().equals("")){
				query.append(" and b.anesthesiaMethodId='"+vo.getAnesthesiaMethodId()+"'");
			}
			ArrayList<String> list  = (ArrayList<String>)session.createQuery(query.toString()).list();
			if(list!=null && list.size() > 0) {
				val = 1;
			}
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return val;
	}
	/** Jayasree.Y
     * @param saving object into table .
     * @return boolean.
     */
	public boolean saveOtRequest(Object bean) {
		
		boolean flag 					= 	false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.persist(bean);
			session.getTransaction().commit();
			flag 						= 	true;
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
	 * @param fromDate
	 * @param toDate
	 * @return list of patients
	 */
	public ArrayList<CathLabRequestDetailsTbl> search(Date fromDate,Date toDate){
		
		ArrayList<CathLabRequestDetailsTbl> list	=	new ArrayList<CathLabRequestDetailsTbl>();
		Session session 					= 	null;			
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");		
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="from CathLabRequestDetailsTbl p where status != 'Cancel' ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")) {				
				qry= qry+" and p.reqDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.cathRequestId desc"; 
			
			list=(ArrayList<CathLabRequestDetailsTbl>)session.createQuery(qry).list();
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
	 * @param bean
	 * @return patient details
	 */
	public CathLabRequestDetailsTbl getDiaplayEndoRequest(String otreqId) {
		
		CathLabRequestDetailsTbl    bean  		=   new CathLabRequestDetailsTbl();
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean  = (CathLabRequestDetailsTbl)session.createQuery("from CathLabRequestDetailsTbl p where p.cathRequestId='"+otreqId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	/**
	 * @param bean
	 * @return patient details
	 */
	public boolean checkScheduling(String otreqId) {
		
		OtShedulingTbl    bean  		=   new OtShedulingTbl();
		boolean flag						=	false;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean  = (OtShedulingTbl)session.createQuery("from OtShedulingTbl p where p.otRequestDetailsTbl.otRequestId='"+otreqId+"'").uniqueResult();
			if(bean!=null && bean.getOtShedulingId()!=null){
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public EntityWithPageCount searchCathSchedule(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		List<CathLabRequestDetailsTbl> screeningList = 	null;
		boolean firstClause = true;
		boolean firstClause1 = true;
		int 	size	=	0;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from CathLabRequestDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  e.reqDate >= '"+sdf1.format(fromDate)+"' and e.reqDate < '"+sdf1.format(tDate)+"'");
				firstClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.cathRequestId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByDepartmentId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterActivityAreaTbl.activityAreaDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') )");
				firstClause = false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.cathRequestId "+sortD+"");
					break;
				default:
					queryBuf.append(" order by e.cathRequestId "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.cathRequestId) from CathLabRequestDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  e.reqDate >= '"+sdf1.format(fromDate)+"' and e.reqDate < '"+sdf1.format(tDate)+"'");
				firstClause1 = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  ((UPPER(e.cathRequestId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByDepartmentId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterActivityAreaTbl.activityAreaDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') )");
				firstClause1 = false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<CathLabRequestDetailsTbl>) qry.list();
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
	/*public boolean requestForm(OTRequestVO requestVO)
	{
		boolean flag=true;
	//	String date = util.convertDateFormat(requestVO.getProcedureDate(),"dd/mm/yyyy","yyyy-mm-dd");
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
	//requestVO.setProcedureDate(date);
		requestVO.setStatus("Pending");
		Utility util = Utility.getInstance();
		int year = util.getCurrentYear();
		long userId= util.getLoginUserID();
		String serviceEntity = util.getServiceEntityFromUserID(userId);
		String idWithoutPrefix = util.getCurrentRunningNumber("OTRQ",year,serviceEntity);
		String prefix = util.getCurrentRunningNumberPrefix("OTRQ",year,serviceEntity);
		if(idWithoutPrefix!=null && prefix!=null){
			String id = prefix+idWithoutPrefix;
			
			requestVO.setOtRequestId(id);
			session.save(requestVO);
			session.getTransaction().commit();
			util.updateCurrentRunningNumber("OTRQ",year,serviceEntity,idWithoutPrefix);
		}
		return flag;
	}
	
	public ArrayList searchRequestForm(OTRequestVO requestVO)
	{
		ArrayList list=new ArrayList();	
		//String date = util.convertDateFormat(requestVO.getProcedureDate(),"dd/mm/yyyy","yyyy-mm-dd");
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		//requestVO.setProcedureDate(date);
		list=(ArrayList)session.createSQLQuery("select* from tbl_ot_request_details where Patient_ID='"+requestVO.getPatientId()+"'").addEntity(OTRequestVO.class).list();
		session.getTransaction().commit();
		
		return list;
	}
	
	public String getmaxID(String col,String tbl) {
		String otRequestId="";
		try {
			Session session = HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
				
			String str = session.createSQLQuery("select max("+col+") from "+tbl+"").list().get(0).toString();
			otRequestId = str;
			
			session.getTransaction().commit();
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return otRequestId;
	}	
		
	public void updateRequest(OTRequestVO requestVO){
		String d=util.convertDateFormat(requestVO.getProcedureDate(),"dd/mm/yyyy","yyyy-mm-dd");
		requestVO.setProcedureDate(d);
		//String sql="update tbl_ot_request_details  set Patient_ID='"+requestVO.getPatientId()+"',Booking_Type='"+requestVO.getBookingType()+"',Req_Department_ID='"+requestVO.getRequestedDepartment()+"',Service_Group_ID='"+requestVO.getServiceGroup()+"',Department_ID='"+requestVO.getDepartment()+"',Activity_Area_ID='"+requestVO.getActivityArea()+"',Service_ID='"+requestVO.getService()+"',Main_Surgeon='"+requestVO.getSurgeonName()+"',Estimated_Time='"+requestVO.getEstimatedTime()+"',Req_Time='"+requestVO.getProcedureTime()+"',Req_Date='"+requestVO.getProcedureDate()+"',Anesthesia_Method_ID='"+requestVO.getAnesthesiaMethod()+"',Comments='"+requestVO.getComments()+"',Special_Instrument_Required='"+requestVO.getSpecialInstruments()+"' where OT_Request_ID='"+requestVO.getOtRequestId()+"'";
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();	
		//	SQLQuery ss=session.createSQLQuery(sql);
		//	int row=ss.executeUpdate();
		session.merge(requestVO);
		session.getTransaction().commit();
		
	}*/	
	public EntityWithPageCount searchCathLabWl(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		int 	size	=	0;
		boolean Clause = true;
		boolean countClause = true;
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
			//StringBuffer queryBuf  		= 	new StringBuffer("select e.cathRequestId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.patientId,concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName)),e.msMatServiceHeaderSpTbl.materialDesc,e.reqTime,e.diagnosis,e.comments,e.status from CathLabRequestDetailsTbl e ");
			StringBuffer queryBuf  		= 	new StringBuffer("select e.cathRequestId,concat(e.patientDetailsTbl.firstName,"
					+ "concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.dob,"
					+ "e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.patientId,"
					+ "e.episodeDetailsTbl.episodeId,concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName)),"
					+ "e.msMatServiceHeaderSpTbl.materialDesc,e.reqTime,e.diagnosis,e.comments,e.status "
					+ "from CathLabRequestDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				//queryBuf.append(" and ("+util.getDateFunction()+"(e.reqDate) between '"+sdf1.format(fromDate)+"' and '"+sdf1.format(toDate)+"')");
				queryBuf.append("where e.reqDate >= '"+sdf1.format(fromDate)+"' and e.reqDate < '"+sdf1.format(tDate)+"'");
				Clause =false;
			}
			if (searchString != null && !searchString.isEmpty()) {
			    String[] values = searchString.split(",");
			    StringBuilder likeQuery = new StringBuilder(" (");

			    for (int i = 0; i < values.length; i++) {
			        String value = values[i].toUpperCase();
			        String value1="";
			        String value2="";
			        if (value != null && !value.trim().isEmpty()) {
			            String[] parts = value.split(" ");
			            
			            // Ensure both parts are non-empty before assigning
			            if (parts.length == 2 && !parts[0].trim().isEmpty() && !parts[1].trim().isEmpty()) {
			                value1 = parts[0].trim();
			                value2 = parts[1].trim();
			            }
			        }
			        
			        likeQuery.append(" (UPPER(e.cathRequestId) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.firstName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.lastName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.patientId) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.episodeDetailsTbl.episodeId) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.empDetailsTbl.firstName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.empDetailsTbl.lastName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.reqTime) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.comments) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.diagnosis) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.status) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.generatedBy) LIKE '%").append(value).append("%')");

			// Only append these additional conditions if both value1 and value2 are non-empty
			if (value1 != null && !value1.isEmpty() && value2 != null && !value2.isEmpty()) {
			    likeQuery.append(" OR (UPPER(e.patientDetailsTbl.firstName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.patientDetailsTbl.lastName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.patientDetailsTbl.firstName) LIKE '%").append(value2).append("%')")
			             .append(" OR (UPPER(e.patientDetailsTbl.lastName) LIKE '%").append(value2).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.firstName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.lastName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.firstName) LIKE '%").append(value2).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.lastName) LIKE '%").append(value2).append("%')");
			}

			        if (i < values.length - 1) {
			            likeQuery.append(" OR "); // Add OR between conditions for each value
			        }
			    }
			    likeQuery.append(" )");

			    queryBuf.append(Clause ? " where " : " and ");
			    queryBuf.append(likeQuery.toString());
			}

			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.cathRequestId "+sortD+"");
					break;
				default:
					queryBuf.append(" order by e.cathRequestId "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.cathRequestId) from CathLabRequestDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				//queryBuf1.append(" and ("+util.getDateFunction()+"(e.reqDate) between '"+sdf1.format(fromDate)+"' and '"+sdf1.format(toDate)+"')");
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" e.reqDate >= '"+sdf1.format(fromDate)+"' and e.reqDate < '"+sdf1.format(tDate)+"'");
				countClause=false;
			}
			if (searchString != null && !searchString.isEmpty()) {
			    String[] values = searchString.split(",");
			    StringBuilder likeQuery = new StringBuilder(" (");

			    for (int i = 0; i < values.length; i++) {
			        String value = values[i].trim().toUpperCase();
			        String value1="";
			        String value2="";
			        if (value != null && !value.trim().isEmpty()) {
			            String[] parts = value.split(" ");
			            
			            // Ensure both parts are non-empty before assigning
			            if (parts.length == 2 && !parts[0].trim().isEmpty() && !parts[1].trim().isEmpty()) {
			                value1 = parts[0].trim();
			                value2 = parts[1].trim();
			            }
			        }
			        likeQuery.append(" (UPPER(e.cathRequestId) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.firstName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.lastName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.patientId) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.masterDepartmentTblByDepartmentId.departmentDesc) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.empDetailsTbl.firstName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.empDetailsTbl.lastName) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.masterActivityAreaTbl.activityAreaDesc) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.reqTime) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.comments) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.diagnosis) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) LIKE '%").append(value).append("%')")
			         .append(" OR (UPPER(e.generatedBy) LIKE '%").append(value).append("%')");

			// Only append these additional four if both value1 and value2 are non-empty
			if (value1 != null && !value1.isEmpty() && value2 != null && !value2.isEmpty()) {
			    likeQuery.append(" OR (UPPER(e.patientDetailsTbl.firstName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.patientDetailsTbl.lastName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.patientDetailsTbl.firstName) LIKE '%").append(value2).append("%')")
			             .append(" OR (UPPER(e.patientDetailsTbl.lastName) LIKE '%").append(value2).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.firstName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.lastName) LIKE '%").append(value1).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.firstName) LIKE '%").append(value2).append("%')")
			             .append(" OR (UPPER(e.empDetailsTbl.lastName) LIKE '%").append(value2).append("%')");
			}

			        
			        if (i < values.length - 1) {
			            likeQuery.append(" OR "); // Add OR between different search values
			        }
			    }
			    likeQuery.append(" )");

			    queryBuf1.append(countClause ? " WHERE " : " AND ");
			    queryBuf1.append(likeQuery.toString());
			}

			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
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
}
