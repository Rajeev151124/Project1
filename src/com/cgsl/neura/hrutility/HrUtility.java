package com.cgsl.neura.hrutility;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.EmpMonthAttendanceTbl;
import com.cgsl.neura.hrBean.EmployeeAttendanceDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
/*
 * author rajababu
 */
@SuppressWarnings({"rawtypes"})
public class HrUtility {
	org.apache.log4j.Logger log				=	Logger.getLogger(HrUtility.class);
	private static HrUtility instance = null;	
	private static final HrUtilityDAO dao;
	Hashtable ht = null;
	// This method is used to create an single instance of utility class for every calling as long as service is running ie SingleTon method
	public static HrUtility getInstance() {
		if (instance == null) {
			instance = new HrUtility();
		}
		return instance;
	}
	static {
		dao=HrUtilityDAO.getInstance();
	}
	public void printStackTraceMessage(Exception e){
		dao.printStackTraceMessage(e);
	}
	public Hashtable getTitle() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("titleId","titleDesc","MasterHrTitleTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getActionType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("actionTypeId","actionTypeDesc","EmployeeActionTypeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getPositionType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("positionId","positionDesc","MasterPositionTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getDesiginationType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("designId","designDesc","MasterDesignationTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getDepartmentType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("deptHrId","deptHrDesc","MasterHrDepartmentTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getEmpType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("empHrId","empHrDesc","MasterHrEmpTypeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getEmpStatusType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("empStatusId","empStatusDesc","MasterHrEmpStatusTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	public ArrayList searchEmployeeDetails(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.employeeId,e.firstName,e.middleName,e.lastName,e.masterHrDepartmentTbl.deptHrId,e.masterPositionTbl.positionId,e.startDate,e.endDate from  EmployeeProfDetailsTbl e where ((UPPER(e.employeeId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.middleName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')) " ).setMaxResults(50).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchEmployeeFromHR(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select" +
					" e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.lastName," +
					"e.employeeProfDetailsTbl.middleName,e.employeeProfDetailsTbl.panNo," +
					"e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.dateOfJoining," +
					"e.masterGenderTbl.genderId,e.birthDate," +
					"e.employeeProfDetailsTbl.masterPositionTbl.positionId," +
					"e.employeeProfDetailsTbl.mailId,e.employeeProfDetailsTbl.masterDesignationTbl.designDesc,e.employeeProfDetailsTbl.masterHrTitleTbl.titleId" +
					" from  EmployeePersonalDetailsTbl e " +
					" where ((UPPER(e.employeeProfDetailsTbl.employeeId) like '%"+term+"%') or " +
					"(UPPER(e.employeeProfDetailsTbl.firstName) like '%"+term+"%') or" +
					" (UPPER(e.employeeProfDetailsTbl.lastName) like '%"+term+"%') or" +
					" (UPPER(e.employeeProfDetailsTbl.middleName) like '%"+term+"%')) ").setMaxResults(50).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public boolean storeExcelData(ArrayList excel){
		boolean                 flag    =   false;
		EmployeeAttendanceDetailsTbl	emp		=	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			Iterator item		=	excel.iterator();
		    while(item.hasNext()){
				   emp	=	(EmployeeAttendanceDetailsTbl)item.next();
				   session.save(emp);
				}
			 session.getTransaction().commit();	
			 flag 						= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}	
		return flag;
	}
	public boolean storeExcelSummaryData(ArrayList excel){
		boolean                 flag    =   false;
		EmpMonthAttendanceTbl	emp		=	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			Iterator item		=	excel.iterator();
		    while(item.hasNext()){
				   emp	=	(EmpMonthAttendanceTbl)item.next();
				   session.save(emp);
				}
			 session.getTransaction().commit();	
			 flag 						= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}	
		return flag;
	}
	/**
	 * @ sreevidya
	 * @return list of Blood group ID and Desc
	 */
	public Hashtable getBloodGroupList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("bloodGroupId","bloodGroupDesc","MasterBloodGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting Country id and desc in HashTable .
     */
	public Hashtable getCountriesList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("countryId","countryDesc","MasterCountryTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getStatesListForPatReg(String cntryID) {
		try {
			ht 					=	dao.getStatesListForPatReg(cntryID);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getShiftSchedule() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("empShiftId","shiftName","MasterShiftTimingTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public String getEmpFullName(EmployeeProfDetailsTbl patBean){
		String empFullName = "";
		try{
			if(patBean!=null){
				
				if(patBean.getFirstName()!=null && !patBean.getFirstName().equals("")){
					empFullName = empFullName+" "+patBean.getFirstName();
				}
				if(patBean.getMiddleName()!=null && !patBean.getMiddleName().equals("")){
					empFullName = empFullName+" "+patBean.getMiddleName();
				}
				if(patBean.getLastName()!=null && !patBean.getLastName().equals("")){
					empFullName = empFullName+" "+patBean.getLastName();
				}
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return empFullName;
	}
	//Added By Dharani
	/**
     * @return getting empType id and desc in HashTable for Employee Roster.
     * @ Author Akshat
     */
	public Hashtable getEmpList(int deptId){
		
		Hashtable ht			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForDistinct("employeeId","firstName","EmployeeProfDetailsTbl","masterHrDepartmentTbl.deptHrId",deptId,"",0);
		}catch(Exception e){
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getDepartmentNameFromDepartmentId(Integer depId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("deptHrId","deptHrDesc","MasterHrDepartmentTbl",depId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getResourceTypeNameFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("empHrId","empHrDesc","MasterHrEmpTypeTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getEmpNameFromEmpId(String empId) {
		String desc = "";
		try {
			desc =dao.getEmpDescFromEmpId("employeeId","firstName","EmployeeProfDetailsTbl",empId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}

	
	/**
	 * Converting String to Date Format
	 * @param s
	 * @return
	 * author Suresh Kumar 
	 */
	public Date convertStringToDateFormat(String s) {
		Date convertedDate=null;
		try{
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		    convertedDate = dateFormat.parse(s);
		}catch(Exception e){
			log.error(e);
		}
		return convertedDate;
	}
	
	public String getDateFormat(){
		String dateFormat = "";
		try {     
			dateFormat	=	dao.getDateFormat();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateFormat;
	}
	

	/**
     * @return getting empType id and desc in HashTable for Employee Roster.
     * @ Author Akshat
     */
	public Hashtable getShiftsList(int deptId){
		
		Hashtable ht			= 	null;
		try {
			ht 					=	dao.getShiftIdForDept("masterShiftTimingTbl.empShiftId","masterShiftTimingTbl.shiftName","HrEmpRoasterHeaderTbl","masterHrDepartmentTbl.deptHrId",deptId,"",0);
		}catch(Exception e){
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting empType id and desc in HashTable for Employee Roster.
     * @ Author Akshat
     */
	public Hashtable getEmployeesList(int shiftId,int deptId){
		
		Hashtable ht			= 	null;
		try {
			ht 					=	dao.getEmployeesList("employeeProfDetailsTbl.employeeId","employeeProfDetailsTbl.firstName","HrEmpRoasterHeaderTbl","masterShiftTimingTbl.empShiftId",shiftId,"masterHrDepartmentTbl.deptHrId",deptId);
		}catch(Exception e){
			log.error(e);
		}
		return ht;
	}
	public Hashtable getEducationType() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("eduId","eduDesc","MasterHrEducationTypeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getCompany() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterHrCompanyTbl("id","company","MasterHrCompanyTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getReportManager() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getReportMangerNames();
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
}
