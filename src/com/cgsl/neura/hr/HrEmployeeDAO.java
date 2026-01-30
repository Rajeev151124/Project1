package com.cgsl.neura.hr;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.DutyRoasterTbl;
import com.cgsl.neura.hrBean.EmpShiftDetailsTimingsTbl;
import com.cgsl.neura.hrBean.EmployeeAttendanceDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeContactDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeExpDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeFamilyMemberDependentsTbl;
import com.cgsl.neura.hrBean.EmployeePersonalDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeQualDetailsTbl;
import com.cgsl.neura.hrBean.MasterLeavePolicyTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
/*
 * author rajababu
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class HrEmployeeDAO {
   org.apache.log4j.Logger log			=	Logger.getLogger(HrEmployeeDAO.class);
   HrUtility   hrutil                   = 	HrUtility.getInstance();
   Utility util						    =	Utility.getInstance();
   SimpleDateFormat sdf			        =	new SimpleDateFormat(util.getDateFormat());
	public String getCurrentRunningAndUpdateNumberForHr(int transactionId, int year, int serviceEntity,String currentNumber) {
		String nextNumber= null;
		String prefix	 = "";
		String currentRunNo = "";
		String updtNo = "";
		int updt = 0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			if(nrange!=null){
				
				if(String.valueOf(nrange[0]).equals("1000000")){
					updtNo=String.valueOf(Long.parseLong(nrange[0].toString()));
					
					nextNumber=(nrange[2].toString()).substring(1);
					
					prefix = nrange[1].toString();
					currentRunNo = prefix+nextNumber; 					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					updtNo=String.valueOf(Long.parseLong(nrange[0].toString()));
					
					currentRunNo = nrange[1].toString()+nrange[0].toString().substring(1);
				}
			}
			
			currentNumber	=  currentRunNo ;
			updt = Integer.parseInt(updtNo)+1;
			
			if(currentNumber!=null && !currentNumber.equals("")){
				Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+updt+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
				qry.executeUpdate();
			}
			session.getTransaction().commit();
			
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return currentNumber;
	}	
	public EntityWithPageCount searchSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String screen) {
		
		List<Object[]> screeningList = 	null;
		List<Object[]> screeningListSize 	= 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeId,e.firstName,e.middleName,e.lastName,e.startDate,e.endDate,e.pfNo,"+
			 "e.masterHrTitleTbl.titleId,e.esiNo,e.masterHrDepartmentTbl.deptHrId,e.bankAc,e.panNo,e.employeeActionTypeTbl.actionTypeId,e.masterPositionTbl.positionId,e.masterDesignationTbl.designId,e.bankBranch,"+
			 "e.ifscCode,e.dateOfJoining,e.masterHrEmpTypeTbl.empHrId,e.dateOfConfirmation,e.masterHrEmpStatusTbl.empStatusDesc,e.mailId,e.photoIdCard,e.masterHrCompanyTbl.id,e.dor,e.incrementDt,e.uan"+
             " from EmployeeProfDetailsTbl e");
			if(screen!=null && !screen.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.employeeId not in(select s.employeeProfDetailsTbl.employeeId from EmpDetailsTbl s where s.employeeProfDetailsTbl.employeeId is not null) and e.masterHrEmpStatusTbl.empStatusDesc='Active' ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(employeeId) from EmployeeProfDetailsTbl e");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.employeeId) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedTime desc");
					break;
				case 1:
					queryBuf.append(" order by e.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.middleName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.lastName "+sortDirection+"");
					break;	
				case 20:
					queryBuf.append(" order by e.masterHrEmpStatusTbl.empStatusDesc "+sortDirection+"");
					break;		
				
			}
			String query1			=	queryBuf1.toString();
			Long sizeOfList			=	(Long)session.createQuery(query1).uniqueResult();
			if(sizeOfList!=null){
				size	=	sizeOfList.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			screeningListSize = session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			hrutil.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	/**
	 * @param vo
	 * @return flag
	 */
	public boolean checkRecordAvailability(String empfirstName,String lastName){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmployeeProfDetailsTbl e where e.firstName='"+empfirstName+"' and e.lastName='"+lastName+"' and e.masterHrEmpStatusTbl.empStatusDesc='Active'";
		  	  
			  list				=	(ArrayList)session.createQuery(qry).list();
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	public boolean checkRecordAvailability1(String perempName){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmployeePersonalDetailsTbl e where e.empName='"+perempName+"'";
		  	  
			  list				=	(ArrayList)session.createQuery(qry).list();
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	
	public boolean checkRecordAvailability2(String empfirstName){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmpShiftDetailsTimingsTbl e where e.empFirstName='"+empfirstName+"' ";
		  	  
			  list				=	(ArrayList)session.createQuery(qry).list();
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	/**
	 * @param vo
	 * @return flag
	 */
	public EmployeeProfDetailsTbl getEmpDetails(String empId){
		 
		EmployeeProfDetailsTbl empdetails    = null;
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmployeeProfDetailsTbl e where e.employeeId=UPPER('"+empId+"')) and e.masterHrEmpStatusTbl.empStatusDesc='Active' order by generatedDate desc";
		  	  
		  	  empdetails				=(EmployeeProfDetailsTbl)session.createQuery(qry).uniqueResult();
			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empdetails;
	}
	
	public ArrayList getQualificationDts(String empId) {
		ArrayList<EmployeeQualDetailsTbl> list				=	  	   new ArrayList<EmployeeQualDetailsTbl>();
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("from  EmployeeQualDetailsTbl m where m.masterEmpProfDtsTbl.employeeId='"+empId+"' ");
			list 					=    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	
	public ArrayList getShiftDts(String empId) {
		ArrayList<EmpShiftDetailsTimingsTbl> list				=	  	   new ArrayList<EmpShiftDetailsTimingsTbl>();
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("from  EmpShiftDetailsTimingsTbl m where m.employeeProfDetailsTbl.employeeId='"+empId+"' ");
			list 					=    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	public ArrayList getPersonalDts(String empId) {
		ArrayList<EmployeeFamilyMemberDependentsTbl> list				=	  	   new ArrayList<EmployeeFamilyMemberDependentsTbl>();
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("from  EmployeeFamilyMemberDependentsTbl m where m.employeePersonalDetailsTbl.employeeProfDetailsTbl.employeeId='"+empId+"' ");
			list 					=    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	
	public ArrayList getContDtlsOfEmp(String contEmpId) {
		
		ArrayList<EmployeeContactDetailsTbl> list=new ArrayList<EmployeeContactDetailsTbl>();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmployeeContactDetailsTbl e where e.employeeProfDetailsTbl.employeeId='"+contEmpId+"'"  ;
		  	  
		  	  list				=(ArrayList)session.createQuery(qry).setMaxResults(40).list();
			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		return list;
	}
	
	public ArrayList getExperienceDts(String empId) {
		ArrayList<EmployeeExpDetailsTbl> list				=	  	   new ArrayList<EmployeeExpDetailsTbl>();
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("from  EmployeeExpDetailsTbl m where m.masterEmpProfDtsTbl.employeeId='"+empId+"' ");
			list 					=    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	
public ArrayList getDutyDetailsOfEmp(String dutyEmpId) {
	ArrayList<DutyRoasterTbl> list = new ArrayList<DutyRoasterTbl>();
	Session session = HibernateUtil.getSessionFactory().openSession();
	  try{
		  session.beginTransaction();
		  String qry		=	"from DutyRoasterTbl e where e.employeeProfDetailsTbl.employeeId='"+dutyEmpId+"'"  ;
	  	  
	  	  list				= (ArrayList)session.createQuery(qry).setMaxResults(40).list();
		  session.getTransaction().commit();
	  }catch (Exception e){
		  log.error(e);
		  session.getTransaction().rollback();
	  }finally{
			if(session.isOpen()){
				session.close();
			}
		}
	return list;
}


public ArrayList getHolidayList() {
	ArrayList list = null;
	Session session = HibernateUtil.getSessionFactory().openSession();
	  try{
		  session.beginTransaction();
		  String qry		=	" from MasterHrHolidayCalendarTbl m order by holidayDt"  ;
	  	  
	  	  
	  	  list				= (ArrayList)session.createQuery(qry).setMaxResults(40).list();
		  session.getTransaction().commit();
	  }catch (Exception e){
		  log.error(e);
		  session.getTransaction().rollback();
	  }finally{
			if(session.isOpen()){
				session.close();
			}
		}
	return list;
}
	
	public EmployeePersonalDetailsTbl getEmpPersonalDts(String empId) {
		EmployeePersonalDetailsTbl personalDts =new EmployeePersonalDetailsTbl();
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("from  EmployeePersonalDetailsTbl m where m.masterEmpProfDtsTbl.employeeId='"+empId+"' ");
			personalDts 					=    (EmployeePersonalDetailsTbl)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return personalDts;		
	}
	public ArrayList getEmployeeAttendantData(String fromDate){
		
		ArrayList list	=	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select emp.employeeProfDetailsTbl.employeeId,emp.firstName,emp.presentDays,emp.totalWorkedDays from EmpMonthAttendanceTbl emp  ");
			if(fromDate != null && !fromDate.equals("")) {
				queryBuf.append(" where emp.uploadDate = '"+fromDate+"'");
			}
			queryBuf.append(" order by emp.employeeProfDetailsTbl.employeeId desc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			hrutil.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public boolean checkRecordAvailabilityForContact(String empId){
		
		boolean flag=true;  		
		EmployeeContactDetailsTbl contDtls=null;
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmployeeContactDetailsTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
		  	  
		  	  
		  	contDtls				=	(EmployeeContactDetailsTbl)session.createQuery(qry).uniqueResult();
		  	  
			  if(contDtls!=null && !contDtls.equals("")){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	
	public boolean checkRecordAvailabilityForDuty(String empId){
		
		boolean flag=true;  
		DutyRoasterTbl roasterDts=null;
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from DutyRoasterTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
		  	  
		  	  
		  	roasterDts				=	(DutyRoasterTbl)session.createQuery(qry).uniqueResult();
		  	  
			  if(roasterDts!=null && !roasterDts.equals("")){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	public EmployeeProfDetailsTbl getPPDetails(EmployeeProfDetailsTbl bean) {
		
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean=(EmployeeProfDetailsTbl)session.createQuery("from EmployeeProfDetailsTbl p where p.employeeId='"+bean.getEmployeeId()+"'").uniqueResult();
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
	public ArrayList getEmpAttendanceAndSalaryDetails(String empId,String uploadDate){
		
		ArrayList empsaldetails = new ArrayList();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"select f.employeeId,f.firstName,a.presentDays,a.weekOff,a.lop,a.el,a.sl,a.cl, b.grandTotal,c.totalAmount ,d.totalDeduction,e.totalDeduction " +
			  		                " from  EmpMonthAttendanceTbl a,EmpSalaryDetailsTbl b,EmpSalaryAddPaymentTbl c,EmpMonthDeductionTbl d, EmpYearDeductionTbl e,EmployeeProfDetailsTbl f " +
			                        " where f.employeeId = a.employeeProfDetailsTbl.employeeId and f.employeeId = b.employeeProfDetailsTbl.employeeId and f.employeeId = c.employeeProfDetailsTbl.employeeId and f.employeeId = d.employeeProfDetailsTbl.employeeId and f.employeeId = e.employeeProfDetailsTbl.employeeId and f.employeeId ='"+empId+"' and a.uploadDate ='"+uploadDate+"' ";
		  	  
		  	  
		  	  Query qryObject			=	session.createQuery(qry).setMaxResults(1);
		  	  empsaldetails	            =   (ArrayList)qryObject.list();
 			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empsaldetails;
	}
	public Object getEmployeeDetails(String tblName,String columnName,String id) {		
		Object obj          		=   null;
		Session session 			= 	null;
		try {
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();//added
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return obj;
	}
	public ArrayList getEmpAttendanceAndSalaryDetails1(String ppEmpId1,String uploadDate){
		
		ArrayList empsaldetails = new ArrayList();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"select f.employeeId,f.firstName,a.presentDays,a.weekOff,a.lop,a.el,a.sl,a.cl, b.grandTotal,c.totalAmount ,e.totalDeduction,f.masterDesignationTbl.designDesc,f.masterHrDepartmentTbl.deptHrDesc,f.bankAc,f.bankBranch,a.totalWorkedDays,b.houseRent,b.convAllowance,b.eduAllowance,b.medicalAllowance,b.transportAllowance,b.mealCoupon,b.otherAllowance,b.splAllowance,b.basicSalary,b.pf,e.employeePf,e.professionalTax,e.insurance,e.tds,e.otherDeduction,f.pfNo,f.dateOfJoining,a.ml,c.arrears,c.otherAllowance,c.extraHourAllowance" +
			  		                " from  EmpMonthAttendanceTbl a,EmpSalaryDetailsTbl b,EmpSalaryAddPaymentTbl c,EmpYearDeductionTbl e,EmployeeProfDetailsTbl f " +
			                        " where f.employeeId = a.employeeProfDetailsTbl.employeeId and f.employeeId = b.employeeProfDetailsTbl.employeeId and f.employeeId = c.employeeProfDetailsTbl.employeeId and f.employeeId = e.employeeProfDetailsTbl.employeeId and f.employeeId ='"+ppEmpId1+"' and a.uploadDate ='"+uploadDate+"' ";
		  	  
		  	  
		  	  Query qryObject			=	session.createQuery(qry).setMaxResults(1);
		  	  empsaldetails	            =   (ArrayList)qryObject.list();
 			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empsaldetails;
	}
	public ArrayList getEmpAttendanceAndSalaryDetails2(String empIdRange1,String empIdRange2,String uploadDate){
		
		ArrayList empsaldetails = new ArrayList();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  StringBuffer qry		= new StringBuffer( "select f.employeeId,f.firstName,a.presentDays,a.weekOff,a.lop,a.el,a.sl,a.cl, b.grandTotal,c.totalAmount ,e.totalDeduction,f.masterDesignationTbl.designDesc,f.masterHrDepartmentTbl.deptHrDesc,f.bankAc,f.bankBranch,a.totalWorkedDays,b.houseRent,b.convAllowance,b.eduAllowance,b.medicalAllowance,b.transportAllowance,b.mealCoupon,b.otherAllowance,b.splAllowance,b.basicSalary,b.pf,e.employeePf,e.professionalTax,e.insurance,e.tds,e.otherDeduction,f.pfNo,f.dateOfJoining,a.ml,c.arrears,c.otherAllowance,c.extraHourAllowance" +
			  		                " from  EmpMonthAttendanceTbl a,EmpSalaryDetailsTbl b,EmpSalaryAddPaymentTbl c,EmpYearDeductionTbl e,EmployeeProfDetailsTbl f " +
			                        " where f.employeeId = a.employeeProfDetailsTbl.employeeId and f.employeeId = b.employeeProfDetailsTbl.employeeId and f.employeeId = c.employeeProfDetailsTbl.employeeId and f.employeeId = e.employeeProfDetailsTbl.employeeId ");
		  	  if(empIdRange1!=null && !empIdRange1.equals("") && empIdRange2!=null && !empIdRange2.equals("") ){
		  		 qry.append(" and f.employeeId >='"+empIdRange1+"' and f.employeeId <='"+empIdRange2+"' ");
		  	   }
		  	  if(uploadDate!=null && !uploadDate.equals("") ){
		        qry.append(" and a.uploadDate ='"+uploadDate+"' ");
		  	  }  
			  
		  	  
		      	empsaldetails			=	(ArrayList)session.createQuery(qry.toString()).list();
 			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empsaldetails;
	}
	/**
	 * @param vo
	 * @return flag
	 */
	public MasterLeavePolicyTbl getLeavePolicyDts(String empTypeId){
		 
		MasterLeavePolicyTbl leavePolicyDts    = null;
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from MasterLeavePolicyTbl e where e.masterHrEmpTypeTbl.empHrId="+empTypeId+" and e.masterPositionTbl.positionId is null";
		  	  
		  	leavePolicyDts				=(MasterLeavePolicyTbl)session.createQuery(qry).uniqueResult();
			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return leavePolicyDts;
	}
	
	/**
	 * @param vo
	 * @return flag
	 */
	public EmployeeAttendanceDetailsTbl getEmpAttendanceDts(String empId,String Desc,String uploadDate){
		 
		EmployeeAttendanceDetailsTbl empAttendanceDts    = null;
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from EmployeeAttendanceDetailsTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"' and e.description='"+Desc+"' and e.uploadDate='"+uploadDate+"' ";
		  	  
		  	empAttendanceDts				=(EmployeeAttendanceDetailsTbl)session.createQuery(qry).uniqueResult();
			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empAttendanceDts;
	}
	
	public ArrayList getEmpAttendanceAndSalaryDtlsBasedOnDept(String empIdRange1,String empIdRange2,String uploadDate,int dept){
		
		ArrayList empsaldetails = new ArrayList();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  StringBuffer qry		= new StringBuffer( "select f.employeeId,f.firstName,a.presentDays,a.weekOff,a.lop,a.el,a.sl,a.cl, b.grandTotal,c.totalAmount ,e.totalDeduction,f.masterDesignationTbl.designDesc,f.masterHrDepartmentTbl.deptHrDesc,f.bankAc,f.bankBranch,a.totalWorkedDays,b.houseRent,b.convAllowance,b.eduAllowance,b.medicalAllowance,b.transportAllowance,b.mealCoupon,b.otherAllowance,b.splAllowance,b.basicSalary,b.pf,e.employeePf,e.professionalTax,e.insurance,e.tds,e.otherDeduction,f.pfNo,f.dateOfJoining,a.ml,c.arrears,c.otherAllowance,c.extraHourAllowance" +
			  		                " from  EmpMonthAttendanceTbl a,EmpSalaryDetailsTbl b,EmpSalaryAddPaymentTbl c,EmpYearDeductionTbl e,EmployeeProfDetailsTbl f " +
			                        " where f.employeeId = a.employeeProfDetailsTbl.employeeId and f.employeeId = b.employeeProfDetailsTbl.employeeId and f.employeeId = c.employeeProfDetailsTbl.employeeId and f.employeeId = e.employeeProfDetailsTbl.employeeId and f.masterHrDepartmentTbl.deptHrId='"+dept+"' ");
		  	  if(empIdRange1!=null && !empIdRange1.equals("") && empIdRange2!=null && !empIdRange2.equals("") ){
		  		 qry.append(" and f.employeeId >='"+empIdRange1+"' and f.employeeId <='"+empIdRange2+"' ");
		  	   }
		  	  if(uploadDate!=null && !uploadDate.equals("") ){
		        qry.append(" and a.uploadDate ='"+uploadDate+"' ");
		  	  } 
		      	empsaldetails			=	(ArrayList)session.createQuery(qry.toString()).list();
 			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empsaldetails;
	}
	
	
	public ArrayList getEmpWithDept(int dept){
		
		ArrayList empsaldetails = new ArrayList();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  StringBuffer qry		= new StringBuffer( "select f.employeeId,f.firstName,a.presentDays,a.weekOff,a.lop,a.el,a.sl,a.cl, b.grandTotal,c.totalAmount ,e.totalDeduction,f.masterDesignationTbl.designDesc,f.masterHrDepartmentTbl.deptHrDesc,f.bankAc,f.bankBranch,a.totalWorkedDays,b.houseRent,b.convAllowance,b.eduAllowance,b.medicalAllowance,b.transportAllowance,b.mealCoupon,b.otherAllowance,b.splAllowance,b.basicSalary,b.pf,e.employeePf,e.professionalTax,e.insurance,e.tds,e.otherDeduction,f.pfNo,f.dateOfJoining,a.ml,c.arrears,c.otherAllowance,c.extraHourAllowance" +
			  		                " from  EmpMonthAttendanceTbl a,EmpSalaryDetailsTbl b,EmpSalaryAddPaymentTbl c,EmpYearDeductionTbl e,EmployeeProfDetailsTbl f " +
			                        " where f.employeeId = a.employeeProfDetailsTbl.employeeId and f.employeeId = b.employeeProfDetailsTbl.employeeId and f.employeeId = c.employeeProfDetailsTbl.employeeId and f.employeeId = e.employeeProfDetailsTbl.employeeId ");
		  	  if(dept > 0 ){
		  		 qry.append(" and f.MasterHrDepartmentTbl.deptHrId >='"+dept+"'");
		  	   }
		      	empsaldetails			=	(ArrayList)session.createQuery(qry.toString()).list();
 			  session.getTransaction().commit();
		  }catch (Exception e){
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return empsaldetails;
	}
}
