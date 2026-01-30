package com.cgsl.neura.administration;

import java.io.FileOutputStream;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDeptDocWardTbl;
import com.cgsl.neura.bean.MasterEmpTypeTbl;
import com.cgsl.neura.bean.MasterRoleTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfWriter;

public class ConsultantLetterheadDao {
	/*Utility util = Utility.getInstance();
	  String prefix = util.getPrefix();
	org.apache.log4j.Logger log	=	Logger.getLogger(ConsultantLetterheadDao.class);
	
	
	
	@SuppressWarnings("unchecked")
	public ArrayList searchEmployeeToWardAssign() {
		log.info("-----: searchEmployeeToWardAssign Method :-----");
		ArrayList<EmpDetailsTbl> list 	= 	new ArrayList<>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();

			list				=	(ArrayList<EmpDetailsTbl>) session.createQuery("select "
					+ "new com.cgsl.neura.bean.EmpDetailsTbl(e.employeeId, concat(e.firstName,' ' ,e.middleName,' ' ,e.lastName), dep.departmentDesc, "
					+ "e.emergencyNo) from EmpDetailsTbl e "
					+ "JOIN e.masterDepartmentTblByDeptId dep").list();
			
			session.getTransaction().commit(); 
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		log.info(list);
		return list;
	}
	
	public  String doctorListPrint(String employeeId,String firstName, String middleName,String lastName,String mobile,String masterDepartmentTblByDeptId,String departmentDesc,HttpServletRequest request) {
		log.info("--------doctorListPrint Search----------");
		try{
			EmpDetailsTbl edt =null;
			MasterDepartmentTbl mdt=null;
			MasterRoleTbl role=null;
			PatientDetailsTbl pdt=null;
		Session session 	       =	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
		edt    = (EmpDetailsTbl)session.createQuery("from EmpDetailsTbl eid where eid.employeeId '"+employeeId+"' ").uniqueResult();
		

		session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally{
			if(session.isOpen()){
				session.close();
				}
			}
		//PDF
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 request.getRealPath("/");
		log.info("real path"+str);
		str 					=	 str+"/Prints/DischargeSummary"+employeeId+".pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();

		}catch(Exception e){
			e.printStackTrace();
		}
		return employeeId;
		
			
			
		}
	
	public boolean isWardAssignedToEmp(MasterDeptDocWardTbl assignBean) {
		log.info("-----: isWardAssignedToEmp Method :-----");
		boolean isAssign		=	false;
		ArrayList<MasterDeptDocWardTbl> list 	= 	new ArrayList<MasterDeptDocWardTbl>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			//String qry 			= 	"from MasterDeptDocWardTbl a where a.masterWardTbl.wardId="+assignBean.getMasterWardTbl().getWardId()+" and a.empDetailsTbl.employeeId="+assignBean.getEmpDetailsTbl().getEmployeeId()+"";
			String qry 			= 	"from MasterDeptDocWardTbl a where  a.empDetailsTbl.employeeId="+assignBean.getEmpDetailsTbl().getEmployeeId()+"";
			Query objqry	 	= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDeptDocWardTbl>) objqry.list();
			if(list.size()>0){
				isAssign 		= 	true;
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return isAssign;
	}
	
	// Search Button Based on data Binding
	
	public String searchEmployeeToAssign(EmpDetailsTbl bean) {
		log.info("-----: searchEmployeeToWardAssign Method :-----");
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfWards 		= 	"";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select a.empDetailsTbl.empTypeId from EmpDetailsTbl a where a.empDetailsTbl.employeeId="+bean.getEmployeeId()+" and a.masterDepartmentTbl.deptId="+bean.getEmergencyNo()+"").list();
			if(list!=null && list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0){
						listOfWards	= 	list.get(i).toString();
					} else {
						listOfWards = 	listOfWards+","+list.get(i).toString();  
					}
				}
			}	
			session.getTransaction().commit(); 
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return listOfWards;
	}*/

	
	
}
