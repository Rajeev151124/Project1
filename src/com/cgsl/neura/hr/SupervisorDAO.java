package com.cgsl.neura.hr;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.EmployeeLeaveDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class SupervisorDAO {

	org.apache.log4j.Logger log		=	Logger.getLogger(SupervisorDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public EntityWithPageCount searchSupervisorWL(Date fromDate,Date toDate,Long leaveId, String department,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		int listSize						=	0;
		boolean Clause 						= 	true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			
			StringBuffer queryBuf  			= 	new StringBuffer("select leave.id,leave.employeeProfDetailsTbl.employeeId,leave.employeeProfDetailsTbl.firstName,leave.employeeProfDetailsTbl.middleName,leave.employeeProfDetailsTbl.lastName,prof.masterHrDepartmentTbl.deptHrDesc,prof.masterPositionTbl.positionDesc,leave.commonStatus from EmployeeAppliedLeaveTbl leave,EmployeeProfDetailsTbl prof where leave.employeeProfDetailsTbl.employeeId=prof.employeeId and leave.commonStatus in ('pending','Partial Approved')");
		
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and leave.generatedDate >= '"+sdf.format(fromDate)+"' and   leave.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and leave.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(department != null && !department.equals("") ) {
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" leave.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrId='"+department+"' ");
				Clause = false;
			}
			
			if(status!=null && !status.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" leave.commonStatus='"+status+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){			
				queryBuf.append(" and ( ("+util.getTimeFunction()+"(leave.employeeProfDetailsTbl.employeeId) like '%"+searchString+"%')  or  (UPPER(leave.commonStatus) like '%"+searchString+"%')  or (UPPER(leave.employeeProfDetailsTbl.firstName) like '%"+searchString+"%') or  (UPPER(leave.employeeProfDetailsTbl.middleName) like '%"+searchString+"%') or  (UPPER(leave.employeeProfDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(leave.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrDesc) like '%"+searchString+"%') or (UPPER( leave.employeeProfDetailsTbl.masterPositionTbl.positionDesc) like '%"+searchString+"%'))");
			}
			sortDirection = sortDirection.equals("asc")?"desc":"asc";
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by leave.employeeProfDetailsTbl.employeeId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by leave.employeeProfDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:					
					queryBuf.append(" order by leave.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrId "+sortDirection+"");
					break;
			}
		StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.id) from EmployeeAppliedLeaveTbl e where e.commonStatus in ('pending','Partial Approved')");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  e.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(department != null && !department.equals("") ) {
				queryBuf1.append(" and e.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrId='"+department+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( ("+util.getTimeFunction()+"(e.employeeProfDetailsTbl.employeeId) like '%"+searchString+"%')  or  (UPPER(e.commonStatus) like '%"+searchString+"%')  or (UPPER(e.employeeProfDetailsTbl.firstName) like '%"+searchString+"%') or  (UPPER(e.employeeProfDetailsTbl.middleName) like '%"+searchString+"%') or  (UPPER(e.employeeProfDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrDesc) like '%"+searchString+"%') or (UPPER( e.employeeProfDetailsTbl.masterPositionTbl.positionDesc) like '%"+searchString+"%'))");
			}
	
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
				
			}
			String query			=	queryBuf.toString();
	
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }	
		return new EntityWithPageCount(screeningList,listSize);
	}
	
	public ArrayList<EmployeeLeaveDetailsTbl> displayLeaveDetails(long leaveHeaderId)	{
		
		ArrayList<EmployeeLeaveDetailsTbl> list 	=	new ArrayList<EmployeeLeaveDetailsTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from EmployeeLeaveDetailsTbl e where e.employeeAppliedLeave.id='"+leaveHeaderId+"' and e.status='Pending'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<EmployeeLeaveDetailsTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}
	public ArrayList<EmployeeLeaveDetailsTbl> getCreateIndentDetails(long leaveHeaderId)	{
		
		ArrayList<EmployeeLeaveDetailsTbl> list 	=	new ArrayList<EmployeeLeaveDetailsTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from EmployeeLeaveDetailsTbl e where e.employeeAppliedLeave.id='"+leaveHeaderId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<EmployeeLeaveDetailsTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return list;	
	}

}
