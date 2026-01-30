package com.cgsl.neura.hr;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.hrBean.EmpMonthDeductionTbl;
import com.cgsl.neura.hrBean.EmpSalaryAddPaymentTbl;
import com.cgsl.neura.hrBean.EmpSalaryDetailsTbl;
import com.cgsl.neura.hrBean.EmpYearDeductionTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.hrBean.MasterHrDepartmentTbl;
import com.cgsl.neura.hrBean.MasterPositionTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonIOException;


public class HrSalaryStructureDBAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(HrEmployeeDBAction.class);
	HrUtility hrutil 						= 	HrUtility.getInstance();
	Utility    util                         =   Utility.getInstance();
	HrSalaryStructureDAO  dao               = 	new HrSalaryStructureDAO();
	SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");

	
	
	public ActionForward savePaymentDetails(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		 EmployeeProfDetailsTbl  empprof = new EmployeeProfDetailsTbl();
		 MasterHrDepartmentTbl   empDept = new MasterHrDepartmentTbl();
		 MasterPositionTbl       empPost = new MasterPositionTbl();
		HttpSession session			     =	request.getSession(false);
		UserProfilesTbl user	         =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy			     	 =	user.getUserName()+"-";
		Date date                        =   new Date();
		Calendar cal 				     =	Calendar.getInstance();		
		EmpSalaryAddPaymentTbl  payDtls  =  new EmpSalaryAddPaymentTbl();
		boolean                 check    =  true;
		
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {
			if(request.getParameter("addPayEmpId")!=null && !request.getParameter("addPayEmpId").equals("")){
				 check			=	dao.checkRecordAvailabilityForAdditional(request.getParameter("addPayEmpId"));
			}
			if(check) {			
			   if(request.getParameter("addPayEmpId")!=null && !request.getParameter("addPayEmpId").equalsIgnoreCase("")) {
				   empprof.setEmployeeId(request.getParameter("addPayEmpId"));
				   payDtls.setEmployeeProfDetailsTbl(empprof);
				}  if(request.getParameter("addPayFirstName")!=null && !request.getParameter("addPayFirstName").equalsIgnoreCase("")) {
					empprof.setFirstName((request.getParameter("addPayFirstName")));
					payDtls.setFirstName(empprof.getFirstName());
				}  if(request.getParameter("addPayDepartment")!=null && !request.getParameter("addPayDepartment").equalsIgnoreCase("")) {
					empDept.setDeptHrId(Integer.parseInt(request.getParameter("addPayDepartment")));					
					payDtls.setMasterHrDepartmentTbl(empDept);
				} if(request.getParameter("addPayPosition")!=null && !request.getParameter("addPayPosition").equalsIgnoreCase("")) {					
					empPost.setPositionId(Long.parseLong(request.getParameter("addPayPosition")));						
					payDtls.setMasterPositionTbl(empPost);					
				} if(request.getParameter("addPayStartDate")!=null && !request.getParameter("addPayStartDate").equalsIgnoreCase("")) {					
					payDtls.setStartDate(util.convertStringToDateFormat(request.getParameter("addPayStartDate")));
				} if(request.getParameter("addPayEndDate")!=null && !request.getParameter("addPayEndDate").equalsIgnoreCase("")) {					
					payDtls.setEndDate(util.convertStringToDateFormat(request.getParameter("addPayEndDate")));
				} if(request.getParameter("addPayArrears")!=null && !request.getParameter("addPayArrears").equalsIgnoreCase("")) {					
					payDtls.setArrears(Long.parseLong(request.getParameter("addPayArrears")));
				} if(request.getParameter("addPayOther")!=null && !request.getParameter("addPayOther").equalsIgnoreCase("")) {					
					payDtls.setOtherAllowance(Long.parseLong(request.getParameter("addPayOther")));
				} if(request.getParameter("addPayExtraHrs")!=null && !request.getParameter("addPayExtraHrs").equalsIgnoreCase("")) {					
					payDtls.setExtraHourAllowance(Long.parseLong(request.getParameter("addPayExtraHrs")));
				} if(request.getParameter("addPayTotal")!=null && !request.getParameter("addPayTotal").equalsIgnoreCase("")) {					
					payDtls.setTotalAmount(Long.parseLong(request.getParameter("addPayTotal")));
				} 
				payDtls.setGeneratedBy(genBy);
				payDtls.setGeneratedDate(date);
				payDtls.setGeneratedTime(cal.getTime());
				boolean flag = util.save(payDtls);
		        if(flag){
			      request.setAttribute("status", " Employee Additional Payments Saved Successfully ");
		        }
		        } else{
		           request.setAttribute("status", "Employee Additional Payments Details Already Exists");	  
	            }	       
			} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
		return mapping.findForward("success");
	}
	
	public ActionForward getAdditionalPaymentsOfEmp(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		try {
			 	String empId						=	"";
			 	EmpSalaryAddPaymentTbl empAddPayBean	=	null;
			 	if(request.getParameter("addPayEmpId")!=null && !request.getParameter("addPayEmpId").equals("")){
			 		
			    	empId	=	request.getParameter("addPayEmpId");
			    }
			 	empAddPayBean 	= 	(EmpSalaryAddPaymentTbl)util.getObjectWithTwoConditions("EmpSalaryAddPaymentTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
			    if(empAddPayBean!=null){
					request.setAttribute("empAddBean",empAddPayBean);
				}else{
					request.setAttribute("status","No record found");				
				}
				
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward updatePaymentDetails(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmpSalaryAddPaymentTbl  empUpdtPaymentDtls =   null;
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {	
			if(request.getParameter("addPayEmpId")!=null && !request.getParameter("addPayEmpId").equals("")){
				empUpdtPaymentDtls 	= (EmpSalaryAddPaymentTbl)util.getObjectWithTwoConditions("EmpSalaryAddPaymentTbl", "addPaymentId", request.getParameter("addPaymentId"), "", "");   
		    }  if(request.getParameter("addPayArrears")!=null && !request.getParameter("addPayArrears").equalsIgnoreCase("")) {					
					empUpdtPaymentDtls.setArrears(Long.parseLong(request.getParameter("addPayArrears")));
				} if(request.getParameter("addPayOther")!=null && !request.getParameter("addPayOther").equalsIgnoreCase("")) {					
					empUpdtPaymentDtls.setOtherAllowance(Long.parseLong(request.getParameter("addPayOther")));
				} if(request.getParameter("addPayExtraHrs")!=null && !request.getParameter("addPayExtraHrs").equalsIgnoreCase("")) {					
					empUpdtPaymentDtls.setExtraHourAllowance(Long.parseLong(request.getParameter("addPayExtraHrs")));
				} if(request.getParameter("addPayTotal")!=null && !request.getParameter("addPayTotal").equalsIgnoreCase("")) {					
					empUpdtPaymentDtls.setTotalAmount(Long.parseLong(request.getParameter("addPayTotal")));
				}  
				
					empUpdtPaymentDtls.setUpdatedBy(genBy);
					empUpdtPaymentDtls.setUpdatedDate(date);
					empUpdtPaymentDtls.setUpdatedTime(cal.getTime());
					boolean flag = util.update(empUpdtPaymentDtls);
				        if(flag){
					       request.setAttribute("status", "Payment Details Updated Successfully ");
				        }else{
				    	  request.setAttribute("status", "Failed in Updating");  
				        }
			      	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward saveMonthlyDeductions(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		EmployeeProfDetailsTbl  empprof = new EmployeeProfDetailsTbl();
		HttpSession session			     =	request.getSession(false);
		UserProfilesTbl user	         =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy			     	 =	user.getUserName()+"-";
		Date date                        =   new Date();
		Calendar cal 				     =	Calendar.getInstance();		
		EmpMonthDeductionTbl  monthlyDed =  new EmpMonthDeductionTbl();
		boolean check                    = true ;
		
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {
			if(request.getParameter("monthlyEmpId")!=null && !request.getParameter("monthlyEmpId").equals("")){
				 check			=	dao.checkRecordAvailabilityForMonthlyDed(request.getParameter("monthlyEmpId"));
			}
			if(check) {	
			   if(request.getParameter("monthlyEmpId")!=null && !request.getParameter("monthlyEmpId").equalsIgnoreCase("")) {
				   empprof.setEmployeeId(request.getParameter("monthlyEmpId"));
				   monthlyDed.setEmployeeProfDetailsTbl(empprof);
				}  if(request.getParameter("monthlyMobDed")!=null && !request.getParameter("monthlyMobDed").equalsIgnoreCase("")) {					
					monthlyDed.setMobileDeduction(Long.parseLong(request.getParameter("monthlyMobDed")));
				} if(request.getParameter("monthlyCantDed")!=null && !request.getParameter("monthlyCantDed").equalsIgnoreCase("")) {					
					monthlyDed.setCanteenDeduction(Long.parseLong(request.getParameter("monthlyCantDed")));
				} if(request.getParameter("monthlyOthrDed")!=null && !request.getParameter("monthlyOthrDed").equalsIgnoreCase("")) {					
					monthlyDed.setOtherDeduction(Long.parseLong(request.getParameter("monthlyOthrDed")));
				} if(request.getParameter("monthlyTotal")!=null && !request.getParameter("monthlyTotal").equalsIgnoreCase("")) {					
					monthlyDed.setTotalDeduction(Long.parseLong(request.getParameter("monthlyTotal")));
				} 
				monthlyDed.setGeneratedBy(genBy);
				monthlyDed.setGeneratedDate(date);
				monthlyDed.setGeneratedTime(cal.getTime());
				boolean flag = util.save(monthlyDed);
		        if(flag){
			      request.setAttribute("status", "Employee Monthly Deduction Saved Successfully ");
		        }
		        } else{
		           request.setAttribute("status", "Failed in Saving Deduction Details");	  
	            }	       
			} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
		return mapping.findForward("success");
	}
	
	
	public ActionForward getMonthlyDeductionsOfEmp(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		try {
			 	String empId						=	"";
			 	EmpMonthDeductionTbl empDedMonthly	=	null;
			 	if(request.getParameter("monthlyEmpId")!=null && !request.getParameter("monthlyEmpId").equals("")){			 		
			    	empId	=	request.getParameter("monthlyEmpId");
			    }
			 	empDedMonthly 	= 	(EmpMonthDeductionTbl)util.getObjectWithTwoConditions("EmpMonthDeductionTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
			    if(empDedMonthly!=null){
					request.setAttribute("empMonthlyDedBean",empDedMonthly);					
				}else{
					request.setAttribute("status","No record found");				
				}
				
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	
	public ActionForward updtMonthlyDeductions(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean flag				=	false;
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
	    EmpMonthDeductionTbl  updtMonthlyDeduct =   null;
	
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {	
			if(request.getParameter("empMonthlyDeductionId")!=null && !request.getParameter("empMonthlyDeductionId").equals("")){
				
				updtMonthlyDeduct 	= (EmpMonthDeductionTbl)util.getObjectWithTwoConditions("EmpMonthDeductionTbl", "empDeductionId", request.getParameter("empMonthlyDeductionId"), "", "");   
			}
			
			if(updtMonthlyDeduct!=null){
				if(request.getParameter("monthlyMobDed")!=null && !request.getParameter("monthlyMobDed").equalsIgnoreCase("")) {	
					
					updtMonthlyDeduct.setMobileDeduction(Long.parseLong(request.getParameter("monthlyMobDed")));
					
				} if(request.getParameter("monthlyCantDed")!=null && !request.getParameter("monthlyCantDed").equalsIgnoreCase("")) {					
					updtMonthlyDeduct.setCanteenDeduction(Long.parseLong(request.getParameter("monthlyCantDed")));
				} if(request.getParameter("monthlyOthrDed")!=null && !request.getParameter("monthlyOthrDed").equalsIgnoreCase("")) {	
					
					updtMonthlyDeduct.setOtherDeduction(Long.parseLong(request.getParameter("monthlyOthrDed")));
					
				} if(request.getParameter("monthlyTotal")!=null && !request.getParameter("monthlyTotal").equalsIgnoreCase("")) {					
					updtMonthlyDeduct.setTotalDeduction(Long.parseLong(request.getParameter("monthlyTotal")));
				}  
				updtMonthlyDeduct.setUpdatedBy(genBy);
				updtMonthlyDeduct.setUpdatedDate(date);
				updtMonthlyDeduct.setUpdatedTime(cal.getTime());
				flag = util.update(updtMonthlyDeduct);
				
		        if(flag){
			       request.setAttribute("status", "Employee Monthly Dedutions Updated Successfully ");
		        }else{
		    	  request.setAttribute("status", "Failed in Updating");  
		        }
			}else{
				request.setAttribute("status", "Failed in Updating");
			}
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward saveYearlyDeductions(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		EmployeeProfDetailsTbl  empprof = new EmployeeProfDetailsTbl();		 
		HttpSession session			     =	request.getSession(false);
		UserProfilesTbl user	         =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy			     	 =	user.getUserName()+"-";
		Date date                        =   new Date();
		Calendar cal 				     =	Calendar.getInstance();		
		EmpYearDeductionTbl  yearlyDed   =  new EmpYearDeductionTbl();
		boolean                  check   =  true;
		
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {
			if(request.getParameter("yearlyEmpId")!=null && !request.getParameter("yearlyEmpId").equals("")){
				 check			=	dao.checkRecordAvailabilityForYearlyDed(request.getParameter("yearlyEmpId"));
			}
			if(check) {	
			   if(request.getParameter("yearlyEmpId")!=null && !request.getParameter("yearlyEmpId").equalsIgnoreCase("")) {
				   empprof.setEmployeeId(request.getParameter("yearlyEmpId"));
				   yearlyDed.setEmployeeProfDetailsTbl(empprof);
				}  if(request.getParameter("yearlyProfTax")!=null && !request.getParameter("yearlyProfTax").equalsIgnoreCase("")) {					
					yearlyDed.setProfessionalTax(Long.parseLong(request.getParameter("yearlyProfTax")));
				} if(request.getParameter("yearlyInsurance")!=null && !request.getParameter("yearlyInsurance").equalsIgnoreCase("")) {					
					yearlyDed.setInsurance(Long.parseLong(request.getParameter("yearlyInsurance")));
				} if(request.getParameter("yearlyTDS")!=null && !request.getParameter("yearlyTDS").equalsIgnoreCase("")) {					
					yearlyDed.setTds(Long.parseLong(request.getParameter("yearlyTDS")));
				} if(request.getParameter("yearlyEmpPF")!=null && !request.getParameter("yearlyEmpPF").equalsIgnoreCase("")) {					
					yearlyDed.setEmployeePf(Long.parseLong(request.getParameter("yearlyEmpPF")));
				} if(request.getParameter("yearlyOthrDed")!=null && !request.getParameter("yearlyOthrDed").equalsIgnoreCase("")) {					
					yearlyDed.setOtherDeduction(Long.parseLong(request.getParameter("yearlyOthrDed")));
				} if(request.getParameter("yearlyTotal")!=null && !request.getParameter("yearlyTotal").equalsIgnoreCase("")) {					
					yearlyDed.setTotalDeduction(Long.parseLong(request.getParameter("yearlyTotal")));
				} if(request.getParameter("yearlyCantDed")!=null && !request.getParameter("yearlyCantDed").equalsIgnoreCase("")) {					
					yearlyDed.setCanteenDeduction(Long.parseLong(request.getParameter("yearlyCantDed")));
				}
				yearlyDed.setGeneratedBy(genBy);
				yearlyDed.setGeneratedDate(date);
				yearlyDed.setGeneratedTime(cal.getTime());
				boolean flag = util.save(yearlyDed);
		        if(flag){
			      request.setAttribute("status", "Employee Yearly Deduction Details Saved Successfully ");
		        }
		        } else{
		           request.setAttribute("status", "Employee Yearly Deduction Details Already Exists");	  
	            }	       
			} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
		return mapping.findForward("success");
	}
	
	
	
	
	public ActionForward getYearlyDedutionsOfEmp(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		try {
			 	String empId						=	"";
			 	EmpYearDeductionTbl empDedYearly	=	null;
			 	if(request.getParameter("yearlyEmpId")!=null && !request.getParameter("yearlyEmpId").equals("")){			 		
			    	empId	=	request.getParameter("yearlyEmpId");
			    }
			 	empDedYearly 	= 	(EmpYearDeductionTbl)util.getObjectWithTwoConditions("EmpYearDeductionTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
			    if(empDedYearly!=null){
					request.setAttribute("empYearlyDedBean",empDedYearly);
				}else{
					request.setAttribute("status","No record found");				
				}
				
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward updateYearlyDedutions(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmpYearDeductionTbl  updtYearlyDeductions =   null;
		
	
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {	
			if(request.getParameter("yearlyEmpDeductionId")!=null && !request.getParameter("yearlyEmpDeductionId").equals("")){
				updtYearlyDeductions 	= (EmpYearDeductionTbl)util.getObjectWithTwoConditions("EmpYearDeductionTbl", "empDeductionId", request.getParameter("yearlyEmpDeductionId"), "", "");   
		    } if(request.getParameter("yearlyProfTax")!=null && !request.getParameter("yearlyProfTax").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setProfessionalTax(Long.parseLong(request.getParameter("yearlyProfTax")));
				} if(request.getParameter("yearlyInsurance")!=null && !request.getParameter("yearlyInsurance").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setInsurance(Long.parseLong(request.getParameter("yearlyInsurance")));
				} if(request.getParameter("yearlyTDS")!=null && !request.getParameter("yearlyTDS").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setTds(Long.parseLong(request.getParameter("yearlyTDS")));
				} if(request.getParameter("yearlyEmpPF")!=null && !request.getParameter("yearlyEmpPF").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setEmployeePf(Long.parseLong(request.getParameter("yearlyEmpPF")));
				} if(request.getParameter("yearlyOthrDed")!=null && !request.getParameter("yearlyOthrDed").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setOtherDeduction(Long.parseLong(request.getParameter("yearlyOthrDed")));
				} if(request.getParameter("yearlyTotal")!=null && !request.getParameter("yearlyTotal").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setTotalDeduction(Long.parseLong(request.getParameter("yearlyTotal")));
				}   if(request.getParameter("yearlyCantDed")!=null && !request.getParameter("yearlyCantDed").equalsIgnoreCase("")) {					
					updtYearlyDeductions.setCanteenDeduction(Long.parseLong(request.getParameter("yearlyCantDed")));
				}
				
				updtYearlyDeductions.setUpdatedBy(genBy);
				updtYearlyDeductions.setUpdatedDate(date);
				updtYearlyDeductions.setUpdatedTime(cal.getTime());
					boolean flag = util.update(updtYearlyDeductions);
				        if(flag){
					       request.setAttribute("status", "Employee Yearly Dedutions Updated Successfully");
				        }else{
				    	  request.setAttribute("status", "Failed in Updating");  
				        }
			      	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	


	
	public ActionForward saveSalStructureDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean check               =   true ;
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmployeeProfDetailsTbl  prof=  null;
		MasterHrDepartmentTbl   deptTbl	=	null;
		MasterPositionTbl	posTbl	=	null;
		EmpSalaryDetailsTbl empSal	=	new EmpSalaryDetailsTbl();	
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {	
			if(request.getParameter("salEmpId")!=null && !request.getParameter("salEmpId").equals("")){
				 check			=	dao.checkRecordAvailability(request.getParameter("salEmpId"));
			}
			if(check){			    	
				if(request.getParameter("salEmpId")!=null && !request.getParameter("salEmpId").equals("")){
					prof	=	new EmployeeProfDetailsTbl();
					prof.setEmployeeId(request.getParameter("salEmpId"));
				}
				empSal.setEmployeeProfDetailsTbl(prof);
				if(request.getParameter("salDepartment")!=null && !request.getParameter("salDepartment").equals("")){
					deptTbl	=	new MasterHrDepartmentTbl();
					deptTbl.setDeptHrId(Integer.parseInt(request.getParameter("salDepartment")));
				}
				empSal.setMasterHrDepartmentTbl(deptTbl);
				if(request.getParameter("salPosition")!=null && !request.getParameter("salPosition").equals("")){
					posTbl	=	new MasterPositionTbl();
					posTbl.setPositionId(Long.parseLong(request.getParameter("salPosition")));
				}
				empSal.setMasterPositionTbl(posTbl);
				if(request.getParameter("salEmpName")!=null && !request.getParameter("salEmpName").equals("")){
					empSal.setFirstName(request.getParameter("salEmpName"));
				}
				if(request.getParameter("salStartDate")!=null && !request.getParameter("salStartDate").equals("")){
					empSal.setStartDate(sdf.parse(request.getParameter("salStartDate")));
				}
				if(request.getParameter("salEndDate")!=null && !request.getParameter("salEndDate").equals("")){
					empSal.setEndDate(sdf.parse(request.getParameter("salEndDate")));
				}
				if(request.getParameter("salMntCtc")!=null && !request.getParameter("salMntCtc").equals("")){
					empSal.setMonCtc(Long.parseLong(request.getParameter("salMntCtc")));
				}
				if(request.getParameter("salBasic")!=null && !request.getParameter("salBasic").equals("")){
					empSal.setBasicSalary(Long.parseLong(request.getParameter("salBasic")));
				}
				if(request.getParameter("salBasicPerc")!=null && !request.getParameter("salBasic").equals("")){
					empSal.setBasicSalaryPerc(Double.parseDouble(request.getParameter("salBasicPerc")));
				}
				if(request.getParameter("salErPfPerc")!=null && !request.getParameter("salErPfPerc").equals("")){
					empSal.setPfPerc(Double.parseDouble(request.getParameter("salErPfPerc")));
				}
				if(request.getParameter("salHouRent")!=null && !request.getParameter("salHouRent").equals("")){
					empSal.setHouseRent(Long.parseLong(request.getParameter("salHouRent")));
				}
				if(request.getParameter("salHouRentPerc")!=null && !request.getParameter("salHouRentPerc").equals("")){
					empSal.setHouseRentPerc(Double.parseDouble(request.getParameter("salHouRentPerc")));
				}
				if(request.getParameter("salConveyance")!=null && !request.getParameter("salConveyance").equals("")){
					empSal.setConvAllowance(Long.parseLong(request.getParameter("salConveyance")));
				}
				if(request.getParameter("salEducation")!=null && !request.getParameter("salEducation").equals("")){
					empSal.setEduAllowance(Long.parseLong(request.getParameter("salEducation")));
				}
				if(request.getParameter("salMedical")!=null && !request.getParameter("salMedical").equals("")){
					empSal.setMedicalAllowance(Long.parseLong(request.getParameter("salMedical")));
				}
				if(request.getParameter("salTransport")!=null && !request.getParameter("salTransport").equals("")){
					empSal.setTransportAllowance(Long.parseLong(request.getParameter("salTransport")));
				}
				if(request.getParameter("salMealCoupon")!=null && !request.getParameter("salMealCoupon").equals("")){
					empSal.setMealCoupon(Long.parseLong(request.getParameter("salMealCoupon")));
				}
				if(request.getParameter("salOther")!=null && !request.getParameter("salOther").equals("")){
					empSal.setOtherAllowance(Long.parseLong(request.getParameter("salOther")));
				}
				if(request.getParameter("salErPf")!=null && !request.getParameter("salErPf").equals("")){
					empSal.setPf(Long.parseLong(request.getParameter("salErPf")));
				}
				if(request.getParameter("salSpecial")!=null && !request.getParameter("salSpecial").equals("")){
					empSal.setSplAllowance(Long.parseLong(request.getParameter("salSpecial")));
				}
				if(request.getParameter("grossTotal")!=null && !request.getParameter("grossTotal").equals("")){
					empSal.setGrandTotal(Long.parseLong(request.getParameter("grossTotal")));
				}
		           
			   empSal.setGeneratedBy(genBy);
			   empSal.setGeneratedDate(date);
			   empSal.setGeneratedTime(cal.getTime());
	           boolean flag = util.save(empSal);
	          if(flag){
		         request.setAttribute("status", "Salary Structure Details Saved Successfully ");
	           }
		    }else{
			  request.setAttribute("status", "Salary Details Already Exist ");	  
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchSalStructureDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String empId						=	"";
			EmpSalaryDetailsTbl empSalBean	= null;
		 	if(request.getParameter("salEmpId")!=null && !request.getParameter("salEmpId").equals("")){
		    	empId	=	request.getParameter("salEmpId");
		    }
		 	empSalBean 									= 	(EmpSalaryDetailsTbl)util.getObjectWithTwoConditions("EmpSalaryDetailsTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");
		    
		    if(empSalBean!=null){
				request.setAttribute("empSalBean",empSalBean);
				request.setAttribute("salEmpId", empId);
				request.setAttribute("buttonText","update");
			}else{
				request.setAttribute("status","No record found");				
			}
		   
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward updateSalStructureDetails(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmpSalaryDetailsTbl  empSal =   null;
		EmployeeProfDetailsTbl prof =	null;
		MasterHrDepartmentTbl  deptTbl= null;
		MasterPositionTbl posTbl	=	null;
		if(user.getEmpDetailsTbl()!=	null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy					=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=	null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=	null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {	
			 if(request.getParameter("empSalaryId")!=null && !request.getParameter("empSalaryId").equalsIgnoreCase("")){
				 empSal 	= 	(EmpSalaryDetailsTbl)util.getObjectWithTwoConditions("EmpSalaryDetailsTbl", "empSalaryId", request.getParameter("empSalaryId"), "", "");
			 }if(empSal!=null){
				 if(request.getParameter("salEmpId")!=null && !request.getParameter("salEmpId").equals("")){
						prof	=	new EmployeeProfDetailsTbl();
						prof.setEmployeeId(request.getParameter("salEmpId"));
					}
					empSal.setEmployeeProfDetailsTbl(prof);
					if(request.getParameter("salDepartment")!=null && !request.getParameter("salDepartment").equals("")){
						deptTbl	=	new MasterHrDepartmentTbl();
						deptTbl.setDeptHrId(Integer.parseInt(request.getParameter("salDepartment")));
					}
					empSal.setMasterHrDepartmentTbl(deptTbl);
					if(request.getParameter("salPosition")!=null && !request.getParameter("salPosition").equals("")){
						posTbl	=	new MasterPositionTbl();
						posTbl.setPositionId(Long.parseLong(request.getParameter("salPosition")));
					}
					empSal.setMasterPositionTbl(posTbl);
					if(request.getParameter("salEmpName")!=null && !request.getParameter("salEmpName").equals("")){
						empSal.setFirstName(request.getParameter("salEmpName"));
					}
					if(request.getParameter("salStartDate")!=null && !request.getParameter("salStartDate").equals("")){
						empSal.setStartDate(sdf.parse(request.getParameter("salStartDate")));
					}
					if(request.getParameter("salEndDate")!=null && !request.getParameter("salEndDate").equals("")){
						empSal.setEndDate(sdf.parse(request.getParameter("salEndDate")));
					}
					if(request.getParameter("salMntCtc")!=null && !request.getParameter("salMntCtc").equals("")){
						empSal.setMonCtc(Long.parseLong(request.getParameter("salMntCtc")));
					}
					if(request.getParameter("salBasic")!=null && !request.getParameter("salBasic").equals("")){
						empSal.setBasicSalary(Long.parseLong(request.getParameter("salBasic")));
					}
					if(request.getParameter("salBasicPerc")!=null && !request.getParameter("salBasic").equals("")){
						empSal.setBasicSalaryPerc(Double.parseDouble(request.getParameter("salBasicPerc")));
					}
					if(request.getParameter("salErPfPerc")!=null && !request.getParameter("salErPfPerc").equals("")){
						empSal.setPfPerc(Double.parseDouble(request.getParameter("salErPfPerc")));
					}
					if(request.getParameter("salHouRent")!=null && !request.getParameter("salHouRent").equals("")){
						empSal.setHouseRent(Long.parseLong(request.getParameter("salHouRent")));
					}
					if(request.getParameter("salHouRentPerc")!=null && !request.getParameter("salHouRentPerc").equals("")){
						empSal.setHouseRentPerc(Double.parseDouble(request.getParameter("salHouRentPerc")));
					}
					if(request.getParameter("salConveyance")!=null && !request.getParameter("salConveyance").equals("")){
						empSal.setConvAllowance(Long.parseLong(request.getParameter("salConveyance")));
					}
					if(request.getParameter("salEducation")!=null && !request.getParameter("salEducation").equals("")){
						empSal.setEduAllowance(Long.parseLong(request.getParameter("salEducation")));
					}
					if(request.getParameter("salMedical")!=null && !request.getParameter("salMedical").equals("")){
						empSal.setMedicalAllowance(Long.parseLong(request.getParameter("salMedical")));
					}
					if(request.getParameter("salTransport")!=null && !request.getParameter("salTransport").equals("")){
						empSal.setTransportAllowance(Long.parseLong(request.getParameter("salTransport")));
					}
					if(request.getParameter("salMealCoupon")!=null && !request.getParameter("salMealCoupon").equals("")){
						empSal.setMealCoupon(Long.parseLong(request.getParameter("salMealCoupon")));
					}
					if(request.getParameter("salOther")!=null && !request.getParameter("salOther").equals("")){
						empSal.setOtherAllowance(Long.parseLong(request.getParameter("salOther")));
					}
					if(request.getParameter("salErPf")!=null && !request.getParameter("salErPf").equals("")){
						empSal.setPf(Long.parseLong(request.getParameter("salErPf")));
					}
					if(request.getParameter("salSpecial")!=null && !request.getParameter("salSpecial").equals("")){
						empSal.setSplAllowance(Long.parseLong(request.getParameter("salSpecial")));
					}
					if(request.getParameter("grossTotal")!=null && !request.getParameter("grossTotal").equals("")){
						empSal.setGrandTotal(Long.parseLong(request.getParameter("grossTotal")));
					}
					empSal.setGeneratedBy(genBy);
					empSal.setGeneratedDate(date);
					empSal.setGeneratedTime(cal.getTime());
				    boolean flag = util.update(empSal);
			        if(flag){
				       request.setAttribute("status", "Salary Structure Details Updated Successfully ");
			        }else{
			    	  request.setAttribute("status", "Failed To Update Details");  
			        }
			     }else{
			    	 request.setAttribute("status", "Failed To Update Details");
			     }			 	 
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
}
