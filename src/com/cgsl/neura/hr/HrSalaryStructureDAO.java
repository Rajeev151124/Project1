package com.cgsl.neura.hr;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.EmpMonthDeductionTbl;
import com.cgsl.neura.hrBean.EmpSalaryAddPaymentTbl;
import com.cgsl.neura.hrBean.EmpSalaryDetailsTbl;
import com.cgsl.neura.hrBean.EmpYearDeductionTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"unlikely-arg-type"})
public class HrSalaryStructureDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(HrSalaryStructureDAO.class);
	   HrUtility   hrutil               = 	HrUtility.getInstance();
	   
	   /**
		 * @param vo
		 * @return flag
		 */
		public boolean checkRecordAvailability(String empId){
			
			boolean flag=true;  
			EmpSalaryDetailsTbl salDts=null;
			 Session session = 	HibernateUtil.getSessionFactory().openSession();
			  try{
				  session.beginTransaction();
				  String qry		=	"from EmpSalaryDetailsTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
			  	  
			  	  
			  	  salDts				=	(EmpSalaryDetailsTbl)session.createQuery(qry).uniqueResult();
			  	  
				  if(salDts!=null && !salDts.equals("")){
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
		
	   public boolean checkRecordAvailabilityForAdditional(String empId){
			
			boolean flag=true;  
			EmpSalaryAddPaymentTbl addPayments=null;
			 Session session = 	HibernateUtil.getSessionFactory().openSession();
			  try{
				  session.beginTransaction();
				  String qry		=	"from EmpSalaryAddPaymentTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
			  	  
			  	  
			  	  addPayments				=	(EmpSalaryAddPaymentTbl)session.createQuery(qry).uniqueResult();
			  	  
				  if(addPayments!=null && !addPayments.equals("")){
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
	   
	   public boolean checkRecordAvailabilityForMonthlyDed(String empId){
			
			boolean flag=true;  
			EmpMonthDeductionTbl monthlyDedDtls=null;
			 Session session = 	HibernateUtil.getSessionFactory().openSession();
			  try{
				  session.beginTransaction();
				  String qry		=	"from EmpMonthDeductionTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
			  	  
			  	  
			  	  monthlyDedDtls				=	(EmpMonthDeductionTbl)session.createQuery(qry).uniqueResult();
			  	  
				  if(monthlyDedDtls!=null && !monthlyDedDtls.equals("")){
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
	   
	   public boolean checkRecordAvailabilityForYearlyDed(String empId){
			
			boolean flag=true;  
			EmpYearDeductionTbl yearlyDed =null;
			 Session session = 	HibernateUtil.getSessionFactory().openSession();
			  try{
				  session.beginTransaction();
				  String qry		=	"from EmpYearDeductionTbl e where e.employeeProfDetailsTbl.employeeId='"+empId+"'";
			  	  
			  	  
			    	yearlyDed				=	(EmpYearDeductionTbl)session.createQuery(qry).uniqueResult();
			  	  
				  if(yearlyDed!=null && !yearlyDed.equals("")){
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

}
