package com.cgsl.neura.hr;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class EmployeeLeaveDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(SupervisorDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	//start divya
	public ArrayList getLeaveDatesList(Date frmDte,Date toDate,String s1) {
		ArrayList list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat());
		try {
			list = new ArrayList();
			session.beginTransaction();
			
			list = (ArrayList) session
					.createQuery(
							" select r.employeeAppliedLeave.employeeProfDetailsTbl.employeeId,r.leaveDt from EmployeeLeaveDetailsTbl r where r.employeeAppliedLeave.employeeProfDetailsTbl.employeeId='"+s1+"' and r.leaveDt >= '"+sdf.format(frmDte)+"' and r.leaveDt <= '"+sdf.format(toDate)+"' and r.status not in ('Cancelled', 'Disapproved')")  	
					.list();
			
			
			session.getTransaction().commit();
		} catch (Exception e) {
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
	public ArrayList searchEmployeeLeaveDetails(String term) {
		
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.middleName,e.employeeProfDetailsTbl.lastName,e.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrDesc,e.employeeProfDetailsTbl.masterPositionTbl.positionDesc,e.employeeProfDetailsTbl.startDate,e.employeeProfDetailsTbl.endDate,e.cl,e.sl,e.compOff,e.al,e.optionalLeave,e.generalLeave from  EmpLeaveQuotaTbl e where ((UPPER(e.employeeProfDetailsTbl.employeeId) like '%"+term+"%') or (UPPER(e.employeeProfDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.employeeProfDetailsTbl.middleName) like '%"+term+"%') or (UPPER(e.employeeProfDetailsTbl.lastName) like '%"+term+"%')) " ).setMaxResults(50).list();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public String employeeStatusId(String employeeId) {
		String empStatusId = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry 		= 	"select e.masterHrEmpStatusTbl.empStatusId from EmployeeProfDetailsTbl e where e.employeeId=:empId";
			Query query = session.createQuery(qry);
		    query.setParameter("empId", employeeId);
		    empStatusId = query.uniqueResult().toString();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return empStatusId;
	}
	public ArrayList employeeLeaveCount(String employeeId) {
		
		ArrayList list					=	 null;	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.leaveType from EmployeeLeaveDetailsTbl e where e.employeeProfDetailsTbl.employeeId='"+employeeId+"' and e.status in ('Pending')" ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList getEmployeeLeaves(String employeeId) {
		
		ArrayList list					=	 null;	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.cl, e.sl from EmpLeaveQuotaTbl e where e.employeeProfDetailsTbl.employeeId='"+employeeId+"'" ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList searchEmployeeLeaveDetailsId(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.middleName,e.employeeProfDetailsTbl.lastName,e.employeeProfDetailsTbl.masterHrDepartmentTbl.deptHrDesc,e.employeeProfDetailsTbl.masterPositionTbl.positionDesc,e.employeeProfDetailsTbl.startDate,e.employeeProfDetailsTbl.endDate,e.cl,e.sl,e.compOff,e.al,e.optionalLeave,e.generalLeave,e.employeeProfDetailsTbl.masterHrEmpStatusTbl.empStatusDesc from  EmpLeaveQuotaTbl e where e.employeeProfDetailsTbl.employeeId='"+term+"'" ).setMaxResults(1).list();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
}
