package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class OTRequestDAO {	
	Utility util 				= 	Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	org.apache.log4j.Logger log	=	Logger.getLogger(OTRequestDAO.class);

	public int checkRequestDetails(OtRequestDetailsTbl vo) {
		int val  = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList<OtRequestDetailsTbl> list  = (ArrayList<OtRequestDetailsTbl>)session.createQuery(" from OtRequestDetailsTbl b where b.patientDetailsTbl.patientId ='"+vo.getPatientDetailsTbl().getPatientId()+"' and b.bookingType='"+vo.getBookingType()+"' and b.masterDepartmentTblByReqDepartmentId.deptId="+vo.getMasterDepartmentTblByReqDepartmentId().getDeptId()+" and b.masterBillHeadsTbl.billHeadsCode='"+vo.getMasterBillHeadsTbl().getBillHeadsCode()+"' and b.msMatServiceHeaderSpTbl.materialServiceSpId='"+vo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and b.masterDepartmentTblByDepartmentId.deptId="+vo.getMasterDepartmentTblByDepartmentId().getDeptId()+" and b.masterActivityAreaTbl.activityAreaId="+vo.getMasterActivityAreaTbl().getActivityAreaId()+" and b.empDetailsTbl.employeeId="+vo.getEmpDetailsTbl().getEmployeeId()+" and b.reqTime='"+vo.getReqTime()+"' and b.reqDate='"+sdf.format(vo.getReqDate())+"' and b.estimatedTime='"+vo.getEstimatedTime()+"' and b.anesthesiaMethodId='"+vo.getAnesthesiaMethodId()+"'").list();
			
			if(list.size() != 0) {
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
			session.save(bean);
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
	public ArrayList<OtRequestDetailsTbl> search(Date fromDate,Date toDate){
		ArrayList<OtRequestDetailsTbl> list	=	new ArrayList<OtRequestDetailsTbl>();
		Session session 					= 	null;			
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");		
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="from OtRequestDetailsTbl p where status != 'Cancel' ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")) {				
				qry= qry+" and p.reqDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.otRequestId desc"; 
			
			list=(ArrayList<OtRequestDetailsTbl>)session.createQuery(qry).list();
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
	public OtRequestDetailsTbl getDiaplayOtRequest(String otreqId) {
		OtRequestDetailsTbl    bean  		=   new OtRequestDetailsTbl();
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean  = (OtRequestDetailsTbl)session.createQuery("from OtRequestDetailsTbl p where p.otRequestId='"+otreqId+"'").uniqueResult();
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
	
	public EntityWithPageCount searchOTSchedule(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		List<OtRequestDetailsTbl> screeningList = 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from OtRequestDetailsTbl e where e.status != 'Cancel'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.reqDate >= '"+sdf1.format(fromDate)+"' and e.reqDate < '"+sdf1.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				String reqDate = "";
				try{
					SimpleDateFormat sdfd	            =	new SimpleDateFormat("dd/MM/yyyy");
					Date parsedDate = sdfd.parse(searchString);					
					reqDate = sdf.format(parsedDate);
					
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				if(reqDate!="" && !reqDate.equals("")){
					queryBuf.append(" ( (e.reqDate='"+reqDate+"') or (UPPER(e.otRequestId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByReqDepartmentId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
					
				}else{
					queryBuf.append(" ( (e.reqDate='"+reqDate+"') or (UPPER(e.otRequestId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByReqDepartmentId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
				}
			}
			//Added By Ashok
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.otRequestId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				
				case 3:
					queryBuf.append(" order by e.masterDepartmentTblByReqDepartmentId.departmentDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.reqDate "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.estimatedTime "+sortDirection+"");
					break;
					
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.otRequestId) from OtRequestDetailsTbl e where e.status != 'Cancel'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.reqDate >= '"+sdf1.format(fromDate)+"' and e.reqDate < '"+sdf1.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				String reqDate = "";
				try{
					SimpleDateFormat sdfd	            =	new SimpleDateFormat("dd/MM/yyyy");
					Date parsedDate = sdfd.parse(searchString);					
					reqDate = sdf.format(parsedDate);
					
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				if(reqDate!="" && !reqDate.equals("")){
					queryBuf1.append(" ( (e.reqDate='"+reqDate+"') or (UPPER(e.otRequestId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByReqDepartmentId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%'))");
					
				}else{
					queryBuf1.append(" ( (e.reqDate='"+reqDate+"') or (UPPER(e.otRequestId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByReqDepartmentId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') )");
					
				}
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<OtRequestDetailsTbl>) qry.list();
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
