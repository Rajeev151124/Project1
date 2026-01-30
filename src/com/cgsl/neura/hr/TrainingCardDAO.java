package com.cgsl.neura.hr;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.TrainingCardTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class TrainingCardDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(TrainingCardDAO.class);
	 HrUtility hrutil               = 	HrUtility.getInstance();
	 Utility util					=	Utility.getInstance();
	
	public ArrayList search(String term) {
		
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.employeeId,e.firstName,e.middleName,e.lastName,e.masterHrDepartmentTbl.deptHrDesc,e.masterDesignationTbl.designDesc,e.dateOfJoining,e.masterDesignationTbl.designId,e.masterHrDepartmentTbl.deptHrId from  EmployeeProfDetailsTbl e where ((UPPER(e.employeeId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.middleName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')) " ).setMaxResults(50).list();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public EntityWithPageCount searchTrainedEmployees(Date fromDate,Date toDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		List<TrainingCardTbl> screeningList         = 	null;
		List<TrainingCardTbl> screeningListSize 	= 	null;
		
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.middleName,e.employeeProfDetailsTbl.lastName,e.masterDesignationTbl.designDesc,e.masterHrDepartmentTbl.deptHrDesc,e.doj,e.generatedDate from TrainingCardTbl e  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");                                                                                                                                     
				queryBuf.append("  e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  ( (e.employeeProfDetailsTbl.employeeId like '%"+searchString+"%') or (UPPER(e.employeeProfDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.employeeProfDetailsTbl.lastName) like '%"+searchString+"%') or (e.employeeProfDetailsTbl.middleName like '%"+searchString+"%') or (e.masterDesignationTbl.designDesc like '%"+searchString+"%') or (e.masterHrDepartmentTbl.deptHrDesc like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			queryBuf.append(" group by e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.middleName,e.employeeProfDetailsTbl.lastName,e.masterDesignationTbl.designDesc,e.masterHrDepartmentTbl.deptHrDesc,e.doj,e.generatedDate");
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.employeeProfDetailsTbl.employeeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.EmployeeProfDetailsTbl.firstName "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.employeeProfDetailsTbl.employeeId asc");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TrainingCardTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	
	public ArrayList<TrainingCardTbl> display(String  empId)	{
		
		Session session = null;
		ArrayList<TrainingCardTbl> list 	=	new ArrayList<TrainingCardTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from TrainingCardTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
			Query objqry 		= 	session.createQuery(qry);
			
			list 				=	(ArrayList<TrainingCardTbl>) objqry.list();
		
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
}
