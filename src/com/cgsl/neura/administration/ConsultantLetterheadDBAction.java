package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEmpTypeTbl;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;

public class ConsultantLetterheadDBAction {
	/*org.apache.log4j.Logger log	=	Logger.getLogger(ConsultantLetterheadDBAction.class);
	ConsultantLetterheadDao dao =   null;
	//public boolean updateFlag 				= 	false;
	Utility util 							= 	Utility.getInstance();
//	StoreDAO  dao					    	=	new StoreDAO();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	
	public ActionForward printListSearchConsultant(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: searchEmployeeToWardAssign Method :-----"+LoginUserInfo.getUserInfo(request));
		try { 
			EmpDetailsTbl emp				=	new EmpDetailsTbl();
			MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
			if(request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
				emp.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
				//bean.setEmpDetailsTbl(emp);
			} if(request.getParameter("departmentId") != null && !request.getParameter("departmentId").equals("")) {
				dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				//bean.setMasterDepartmentTbl(dep);
			}
			ArrayList list 				= 	dao.searchEmployeeToWardAssign();
			
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	*//**
	
	/*public ActionForward doctorListPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("----------------------doctorListPrint method--------------------------");
		try{
		EmpDetailsTbl edt =null;
		MasterDepartmentTbl mdt=null;
		MasterRoleTbl role=null;
		PatientDetailsTbl pdt=null;
		
		String employeeId								=   "";
		String masterDepartmentTblByDeptId				=	"";
		String firstName								=   "";
		String middleName								=   "";
		String lastName								    =   "";
		String mobile									=   "";
		String departmentDesc                           =   "";
		
		if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
			employeeId=request.getParameter("employeeId");
		}
		if(request.getParameter("firstName")!=null && !request.getParameter("firstName").equals("")){
			firstName =request.getParameter("firstName");
		}
		if(request.getParameter("middleName")!=null && !request.getParameter("middleName").equals("")){
			middleName =request.getParameter("middleName");
		}
		if(request.getParameter("lastName")!=null && !request.getParameter("lastName").equals("")){
			lastName =request.getParameter("lastName");
		}
		if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equals("")){
			mobile =request.getParameter("mobile");
		}
		if(request.getParameter("masterDepartmentTblByDeptId")!=null && !request.getParameter("masterDepartmentTblByDeptId").equals("")){
			masterDepartmentTblByDeptId =request.getParameter("masterDepartmentTblByDeptId");
		}
		if(request.getParameter("departmentDesc")!=null && !request.getParameter("departmentDesc").equals("")){
			departmentDesc =request.getParameter("departmentDesc");
		}
		
		employeeId = dao.doctorListPrint(employeeId,firstName,middleName,lastName,mobile,masterDepartmentTblByDeptId,departmentDesc,request);
		if(employeeId!=null && !employeeId.equalsIgnoreCase("")){
			request.setAttribute("eid", employeeId);
		}

		}catch(Exception e){
			e.printStackTrace();
			
		}
		return mapping.findForward("success");
			
	  }*//*
	public ActionForward printListConsultant(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: printListConsultant Method :-----"+LoginUserInfo.getUserInfo(request));
		boolean flag						=	false;
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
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
				MasterDeptDocWardTbl bean 		= 	(MasterDeptDocWardTbl)form;
				EmpDetailsTbl emp				=	new EmpDetailsTbl();
				MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
				//MasterWardTbl wrd				= 	new MasterWardTbl();
				if(request.getParameter("employeeId") != null && request.getParameter("employeeId") != "") {
					emp			=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
				} 
				bean.setEmpDetailsTbl(emp);
				if(request.getParameter("departmentId") != null && request.getParameter("departmentId") != "") {
					dep			=	new MasterDepartmentTbl();
					dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				}
				bean.setMasterDepartmentTbl(dep);
				if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equals("")){
					mobile =request.getParameter("mobile");
				}
				String values[] 				=	request.getParameterValues("wardId");
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						wrd.setWardId(Integer.parseInt(values[i]));
						bean.setMasterWardTbl(wrd);
						flag					=	dao.isWardAssignedToEmp(bean);
						if(flag) {
							request.setAttribute("status","Ward Already Assigned To Employee");							
							//request.setAttribute("formBean",bean);	
							return mapping.findForward("success");
						}
					}
				}			
				if(values.length > 0 && flag == false) {
				   	for(int i=0;i<values.length;i++) {
				   		wrd.setWardId(Integer.parseInt(values[i]));
				   		bean.setMasterWardTbl(wrd);
				   		bean.setGeneratedBy(genBy);
						//util.save(bean);
					}
					//request.setAttribute("status","Wards Assigned to Employee Sucessfully");	
					//request.setAttribute("formBean",bean);
				//}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			//request.setAttribute("status","Failed to assign Wards To Employee");	
		}
		return mapping.findForward("success");
	}
	
	//Search Button
	public ActionForward searchEmployeeToAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: searchEmployeeToWardAssign Method :-----"+LoginUserInfo.getUserInfo(request));
		try { 
			EmpDetailsTbl bean 		= 	(EmpDetailsTbl)form;
			//EmpDetailsTbl emp				=	new EmpDetailsTbl();
			MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
			if(request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
				bean.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
				//bean.setEmpDetailsTbl(emp);
			} if(request.getParameter("departmentId") != null && !request.getParameter("departmentId").equals("")) {
				dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				bean.setMasterDepartmentTblByDeptId(dep);
			}
			String listOfWards 				= 	dao.searchEmployeeToAssign(bean);
			log.info("**********listOfWards********---"+listOfWards);
			if(!listOfWards.equals("")) {
				request.setAttribute("listOfWards",listOfWards);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Wards Are Not Assigned For This Employee");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	*/
	
	
   }