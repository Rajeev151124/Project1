package com.cgsl.neura.administration;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEmpTypeTbl;
import com.cgsl.neura.bean.MasterFileLocationTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMedicalDisciplineTbl;
import com.cgsl.neura.bean.MasterReligionTbl;
import com.cgsl.neura.bean.MasterReportsTbl;
import com.cgsl.neura.bean.MasterRoleTbl;
import com.cgsl.neura.bean.MasterSecurityQuestionTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterThemeTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.ReportsUserAssgnTbl;
import com.cgsl.neura.bean.RoleAssignmentHeaderTbl;
import com.cgsl.neura.bean.RoleAssignmentItemsTbl;
import com.cgsl.neura.bean.UserProfileRolesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.login.StringEncrypter;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class UserRoleDBAction extends DispatchAction {
	UserRoleDAO dao						=	new UserRoleDAO();
	Utility   util 						= 	Utility.getInstance();
	org.apache.log4j.Logger log			=	Logger.getLogger(UserRoleDBAction.class);
	
	// Role
	
	/**
	 * To Save Role
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveRole(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterRoleTbl role				=	(MasterRoleTbl)form;
			role.setRoleId(null);
			boolean isRoleAvail 			= 	dao.checkRoleAvailability(role);
			if(isRoleAvail) {
				role.setRoleDesc(role.getRoleDesc().toUpperCase());
			 	 boolean insert 			= 	util.save(role);
			 	 if(insert) {
			 		 request.setAttribute("status","Role created succesfully with Desc  : "+role.getRoleDesc().toUpperCase());
			 	 }else{
			 	 	request.setAttribute("status","Failed to Create Role");
			 	 	request.setAttribute("roleBean", form);
			 	 }
			} else {
				request.setAttribute("status","Role Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");	
	}

	/**
	 * To Search Role
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRole(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		Collection<Object[]> role	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		role					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				
			for(Object[] r : role){
				JsonArray row = new JsonArray();

				row.add(new JsonPrimitive(r[0].toString()));
				row.add(new JsonPrimitive(r[1].toString().toUpperCase()));
				row.add(new JsonPrimitive(r[0].toString().toUpperCase()));
				row.add(new JsonPrimitive(r[1].toString().toUpperCase()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted())
		    	return mapping.findForward("success");
		    else
		    	return null;
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Display Role
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayRole(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		MasterRoleTbl role				=	(MasterRoleTbl)form;
		role							=	dao.displayRole(role);
		request.setAttribute("roleBean", role);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	/**
     * To Update Role
     * @return Action Forward object.
     */
	public ActionForward updateRole(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			MasterRoleTbl bean				=	(MasterRoleTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			if(request.getParameter("roleId") != null && !request.getParameter("roleId").equals("")) {
				bean.setRoleId(Integer.parseInt(request.getParameter("roleId")));
			}
			boolean flag					=  	dao.checkRoleAvailability(bean);
			if(flag){
				bean.setRoleDesc(bean.getRoleDesc().toUpperCase());
				boolean isUpdate       		= 	util.update(bean);
				if(isUpdate) {
					request.setAttribute("status","Role Updated succesfully with Desc : "+bean.getRoleDesc().toUpperCase());	
				} else {
					request.setAttribute("status","Role Updation Failed");
					request.setAttribute("formBean",bean);
					request.setAttribute("buttonText","update");
				}
			} else {
				request.setAttribute("status","Role Description Already Exist");
				/*request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");*/	
			}
			return mapping.findForward("success");	
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		} catch (Exception e) {
			log.error(e);
		return mapping.findForward("success");	
	}
	}
	
	// Role Assign
	
	/**
	 * To Save Role Assign
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveRoleAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		RoleAssignmentHeaderTbl	 header		=	(RoleAssignmentHeaderTbl)form;
		boolean 	flagHeader				=	false;
		boolean		itemflag			    =	false;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterRoleTbl	role	=	new MasterRoleTbl();
				MasterServiceEntityTbl service	=	new MasterServiceEntityTbl();
				MasterLocationTbl	location	=	new MasterLocationTbl();
				if(request.getParameter("roleid")!=null && !request.getParameter("roleid").equals("")){
					role.setRoleId(Integer.parseInt(request.getParameter("roleid")));
					header.setMasterRoleTbl(role);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					header.setMasterServiceEntityTbl(service);
				}
				if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
					location.setLocationId(Integer.parseInt(request.getParameter("location")));
					header.setMasterLocationTbl(location);
				}
				boolean flag		= 	true;
				flag				=	dao.checkAvailabilityForRoleAssignment(header);
				if(flag){
					flagHeader			= 	util.save(header);
					int tlen=1;
					if(request.getParameter("tablelength")!=null){
						if(!request.getParameter("tablelength").equals("")){
							tlen=Integer.parseInt(request.getParameter("tablelength"));
						}
					}
					if(flagHeader){
						request.setAttribute("status","Saved Succesfully");
						for(int i=1;i<=tlen;i++){
							RoleAssignmentItemsTbl item		=	new RoleAssignmentItemsTbl();
							item.setRoleAssignmentHeaderTbl(header);
							MasterTransactionTypesTbl tr	=	new MasterTransactionTypesTbl();
							if(request.getParameter("transaction"+i)!=null && !request.getParameter("transaction"+i).equalsIgnoreCase("")){
								tr.setTransactionTypeId(Integer.parseInt(request.getParameter("transaction"+i)));
								item.setMasterTransactionTypesTbl(tr);
							}
							if(request.getParameter("create"+i)!=null && !request.getParameter("create"+i).equals("") && request.getParameter("create"+i).equals("create")){
								item.setCreatePremission((byte)1);
							}else{
								item.setCreatePremission((byte)0);
							}
							if(request.getParameter("display"+i)!=null && !request.getParameter("display"+i).equals("") && request.getParameter("display"+i).equals("display")){
								item.setDisplayPremission((byte)1);
							}else{
								item.setDisplayPremission((byte)0);
							}
							if(request.getParameter("update"+i)!=null && !request.getParameter("update"+i).equals("") && request.getParameter("update"+i).equals("update")){
								item.setUpdatePermission((byte)1);
							}else{
								item.setUpdatePermission((byte)0);
							}
							if(request.getParameter("master"+i)!=null && !request.getParameter("master"+i).equals("") && request.getParameter("master"+i).equals("master")){
								item.setMasterPermission((byte)1);
							}else{
								item.setMasterPermission((byte)0);
							}
							if(request.getParameter("business"+i)!=null && !request.getParameter("business"+i).equals("") && request.getParameter("business"+i).equals("business")){
								item.setBusinessMaskingPermission((byte)1);
							}else{
								item.setBusinessMaskingPermission((byte)0);
							}
							itemflag	=	util.save(item);
						}
					}else{
						request.setAttribute("status","Failed to assign transactions to role");
					}
				}else{
					request.setAttribute("status","Transactions Already assigned please update");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		if(flagHeader && itemflag){
			request.setAttribute("status","Role Assignment Successfully created ");
		}else{
			request.setAttribute("status"," Failed To create Role Assignment");
		}
			
		return mapping.findForward("success");
	}
		
	/**
	 * To Search Role Assign
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRoleAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		RoleAssignmentHeaderTbl		 header		=	(RoleAssignmentHeaderTbl)form;
		MasterRoleTbl	role			=	null;
		MasterServiceEntityTbl service	=	null;
		MasterLocationTbl	location	= 	null;
		ArrayList roleItemlist			=	new ArrayList();
		try{
			role	=	new MasterRoleTbl();
			service	=	new MasterServiceEntityTbl();
			location	=	new MasterLocationTbl();
			if(request.getParameter("roleid")!=null && !request.getParameter("roleid").equals("")){
				role.setRoleId(Integer.parseInt(request.getParameter("roleid")));
				header.setMasterRoleTbl(role);
			}
			if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
				service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				header.setMasterServiceEntityTbl(service);
			}
			if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
				location.setLocationId(Integer.parseInt(request.getParameter("location")));
				header.setMasterLocationTbl(location);
			}
			boolean flag	=	dao.checkAvailabilityForRoleAssignment(header);
			if(!flag){
				roleItemlist	=	dao.searchRoleAssign(header);
				if(roleItemlist!=null &&  roleItemlist.size()>0){
					request.setAttribute("RoleItmes",roleItemlist);
				}else{
					request.setAttribute("status","No Items Found");
				}
				request.setAttribute("rolevo",header);
				request.setAttribute("save","search");
			}else{
				request.setAttribute("rolevo",header);
				request.setAttribute("status","No Records Found");
			}
			
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update Role Assign
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateRoleAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean updateflag=false;
			RoleAssignmentItemsTbl item =  null;
			int tlen=0;
			if(request.getParameter("tablelength")!=null){
				tlen=Integer.parseInt(request.getParameter("tablelength"));
			}
			for(int i=1;i<=tlen;i++){
				item = new RoleAssignmentItemsTbl();
				MasterTransactionTypesTbl tr	=	new MasterTransactionTypesTbl();
				RoleAssignmentHeaderTbl hdr	=	new RoleAssignmentHeaderTbl();
				if(request.getParameter("transaction"+i)!=null && !request.getParameter("transaction"+i).equalsIgnoreCase("")){
					tr.setTransactionTypeId(Integer.parseInt(request.getParameter("transaction"+i)));
					item.setMasterTransactionTypesTbl(tr);
				}
				if(request.getParameter("roleassignID")!=null && !request.getParameter("roleassignID").equals("")){
					hdr.setAssignmentRoleId(Integer.parseInt(request.getParameter("roleassignID")));
					item.setRoleAssignmentHeaderTbl(hdr);
				}
				if(request.getParameter("ID"+i)!=null && !request.getParameter("ID"+i).equals("")){
					item.setId(Long.parseLong(request.getParameter("ID"+i))); 
				}
				if(request.getParameter("create"+i)!=null && !request.getParameter("create"+i).equals("") && request.getParameter("create"+i).equals("create")){
					item.setCreatePremission((byte)1);
				}else{
					item.setCreatePremission((byte)0);
				}
				if(request.getParameter("display"+i)!=null && !request.getParameter("display"+i).equals("") && request.getParameter("display"+i).equals("display")){
					item.setDisplayPremission((byte)1);
				}else{
					item.setDisplayPremission((byte)0);
				}
				if(request.getParameter("update"+i)!=null && !request.getParameter("update"+i).equals("") && request.getParameter("update"+i).equals("update")){
					item.setUpdatePermission((byte)1);
				}else{
					item.setUpdatePermission((byte)0);
				}
				if(request.getParameter("master"+i)!=null && !request.getParameter("master"+i).equals("") && request.getParameter("master"+i).equals("master")){
					item.setMasterPermission((byte)1);
				}else{
					item.setMasterPermission((byte)0);
				}
				if(request.getParameter("business"+i)!=null && !request.getParameter("business"+i).equals("") && request.getParameter("business"+i).equals("business")){
					item.setBusinessMaskingPermission((byte)1);
				}else{
					item.setBusinessMaskingPermission((byte)0);
				}
				if(item.getId()!=null){
					updateflag=util.update(item);
				}else{
					updateflag=util.save(item);
				}
			}
			if(updateflag){
				request.setAttribute("status","Role Assignment Successfully Updated" );
			}else {
				request.setAttribute("status","Failed TO Update");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * For reset
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		if(request.getParameter("reqFrom")!=null && !request.getParameter("reqFrom").equals("") && request.getParameter("reqFrom").equalsIgnoreCase("assignReportToUser")){
			return mapping.findForward("assignReportUser");
		}else{
			return mapping.findForward("success");
		}
	}
	
	// Employee
	
	/**
	 * To save an Employee Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveEmployee(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		TokenProcessor tp					=	TokenProcessor.getInstance();
		try {
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				EmpDetailsTbl bean 			= 	(EmpDetailsTbl) form;
				MasterTitleTbl title		=	new MasterTitleTbl();
				MasterEmpTypeTbl empType	=	new MasterEmpTypeTbl();
				MasterLanguageTbl lang		=	new MasterLanguageTbl();
				MasterCountryTbl countryRE	=	new MasterCountryTbl();
				MasterCountryTbl countryPEr	=	new MasterCountryTbl();
				MasterStateTbl stateRE		=	new MasterStateTbl();
				MasterStateTbl statePer		=	new MasterStateTbl();
				MasterReligionTbl religion	=	new MasterReligionTbl();
				MasterBloodGroupTbl blood	=	new MasterBloodGroupTbl();
				MasterGenderTbl gender		=	new MasterGenderTbl();
				MasterRoleTbl role			=	new MasterRoleTbl();
				MasterDepartmentTbl	dept	=	new MasterDepartmentTbl();	
				MasterMedicalDisciplineTbl md	=	new MasterMedicalDisciplineTbl();
				if(request.getParameter("empType")!=null && !request.getParameter("empType").equals("")){
					empType.setEmpTypeId(Integer.parseInt(request.getParameter("empType")));
					bean.setMasterEmpTypeTbl(empType);
				}
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					title.setTitleId(Integer.parseInt(request.getParameter("title")));
					bean.setMasterTitleTbl(title);
				}
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
					bean.setMasterGenderTbl(gender);
				}
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
					bean.setMasterBloodGroupTbl(blood);
				}
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}else{
					bean.setDob(null);
				}
				if(request.getParameter("dateOfJion")!=null && !request.getParameter("dateOfJion").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfJion"));
					bean.setDoj(converteddate);
				}else{
					bean.setDoj(null);
				}
				if(request.getParameter("dateOfLeave")!=null && !request.getParameter("dateOfLeave").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfLeave"));
					bean.setDateOfLeaving(converteddate);
				}else{
					bean.setDateOfLeaving(null);
				}
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
					bean.setMasterReligionTbl(religion);
				}
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					lang.setLanguageId(Integer.parseInt(request.getParameter("language")));
					bean.setMasterLanguageTbl(lang);
				}
				if(request.getParameter("isAdmin")!=null && !request.getParameter("isAdmin").equals("")){
					bean.setIsAdmin(1);
				}else{
					bean.setIsAdmin(0);
				}
				if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
					dept.setDeptId(Integer.parseInt(request.getParameter("department")));
					bean.setMasterDepartmentTblByDeptId(dept);
				}
				if(request.getParameter("roleid")!=null && !request.getParameter("roleid").equals("")){
					role.setRoleId(Integer.parseInt(request.getParameter("roleid")));
					bean.setMasterRoleTbl(role);
				}
				if(request.getParameter("hrEmpId")!=null && !request.getParameter("hrEmpId").equals("")){
					EmployeeProfDetailsTbl epdt=new EmployeeProfDetailsTbl();
					epdt.setEmployeeId(request.getParameter("hrEmpId"));
					bean.setEmployeeProfDetailsTbl(epdt);
				}else{
					bean.setEmployeeProfDetailsTbl(null);
				}
				//Relative Address details
				if(request.getParameter("relCountry")!=null && !request.getParameter("relCountry").equals("")){
					countryRE.setCountryId(Integer.parseInt(request.getParameter("relCountry")));
					bean.setMasterCountryTblByRelCountryId(countryRE);
				}else{
					bean.setMasterCountryTblByRelCountryId(null);
				}
				if(request.getParameter("relState")!=null && !request.getParameter("relState").equals("")){
					stateRE.setStateId(Integer.parseInt(request.getParameter("relState")));
					bean.setMasterStateTblByRelStateId(stateRE);
				}else{
					bean.setMasterStateTblByRelStateId(null);
				}
				if(request.getParameter("perCountry")!=null && !request.getParameter("perCountry").equals("")){
					countryPEr.setCountryId(Integer.parseInt(request.getParameter("perCountry")));
					bean.setMasterCountryTblByPerCountryId(countryPEr);
				}
				if(request.getParameter("perState")!=null && !request.getParameter("perState").equals("")){
					statePer.setStateId(Integer.parseInt(request.getParameter("perState")));
					bean.setMasterStateTblByPerStateId(statePer);
				}
				if(request.getParameter("tokenPrefix")!=null && !request.getParameter("tokenPrefix").equals("")){
					bean.setTokenPrefix(request.getParameter("tokenPrefix"));
				}
				if(request.getParameter("empRoomNo")!=null && !request.getParameter("empRoomNo").equals("")){
					bean.setRoomNumber(request.getParameter("empRoomNo"));
				}
				
				if(request.getParameter("relPhone")!=null && !request.getParameter("relPhone").equals("")){
					bean.setRelPhone(request.getParameter("relPhone"));
				}
				
				//Added by Aswini start
				if(request.getParameter("gpReferal") != null && request.getParameter("gpReferal").equalsIgnoreCase("Yes")) {
					bean.setIsGPReferal(1);
				}else{
					bean.setIsGPReferal(0);
				}
				//Added by Aswini end
				if(request.getParameter("doctordetails")!=null && !request.getParameter("doctordetails").equals("")){
					bean.setDoctordetails(request.getParameter("doctordetails"));
				}
				if(request.getParameter("medicalDiscipline")!=null && !request.getParameter("medicalDiscipline").equals("")){
					md.setMedicalDisciplineId(Integer.parseInt(request.getParameter("medicalDiscipline")));
					bean.setMasterMedicalDisciplineTbl(md);
				}
				
				//added by sagar start
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				Date date				=	new Date();
				Calendar cal 			= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	bean.setFirstName(bean.getFirstName().toUpperCase());
		    	bean.setMiddleName(bean.getMiddleName().toUpperCase());
		    	bean.setLastName(bean.getLastName().toUpperCase());
		    	
			    	final Properties imgProperty = new Properties();
					final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
					try {
						imgProperty.load(inStream);
	                }
	                catch (IOException e) {
	                    e.printStackTrace();
	                }
			    	final String imgPath = imgProperty.getProperty("imagePath3");
	                final File master = new File(imgPath);
	                if (!master.exists()) {
	                    master.mkdir();
	                }
	                final String patPath = imgPath;
	                final File f = new File(patPath);
	                if (!f.exists()) {
	                    f.mkdir();
	                }
              
					final FormFile myEmpImgFile 					= 	bean.getFile1();
					if(myEmpImgFile != null && !myEmpImgFile.getFileName().equals("")) {
						
						  final String uploadFileName = myEmpImgFile.getFileName();
                            final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
                            final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
                            String fileName = "EmpImages_"+bean.getEmpCode();
                            if (fileExt2.equals(".jpeg")) {
                                fileName = fileName + fileExt2;
                            }
                            else {
                                fileName = fileName + fileExt;
                            }
                            if (!fileName.equals("")) {
                                final File fileToCreate = new File(patPath, fileName);
                              //  fileToCreate.deleteOnExit();
                                final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
                                fileOutStream.write(myEmpImgFile.getFileData());
                                fileOutStream.flush();
                                fileOutStream.close();
                            }
					}
					final FormFile myEmpSigFile 					= 	bean.getFile();
					if(myEmpSigFile != null && !myEmpSigFile.getFileName().equals("")) {
						
						  final String uploadFileName = myEmpSigFile.getFileName();
                          final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
                          final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
                          String fileName = "EmpSignature_"+bean.getEmpCode();
                          if (fileExt2.equals(".jpeg")) {
                              fileName = fileName + fileExt2;
                          }
                          else {
                              fileName = fileName + fileExt;
                          }
                          if (!fileName.equals("")) {
                              final File fileToCreate = new File(patPath, fileName);
                         //     fileToCreate.deleteOnExit();
                              final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
                              fileOutStream.write(myEmpSigFile.getFileData());
                              fileOutStream.flush();
                              fileOutStream.close();
                          }
					}
		    	/*if(bean.getFile1()!=null && !bean.getFile1().equals("")){
					FormFile myFile 					= 	bean.getFile1();
					if(myFile != null && !myFile.getFileName().equals("")) {
					    bean.setEmpImage(myFile.getFileData());
					    bean.getFile1().destroy();
					}else{
						bean.setEmpImage(null);
						bean.setFile1(null);
					}
				}else{
					bean.setEmpImage(null);
					bean.setFile1(null);
				}*/
		    	//end sagar
				/*if(bean.getFile()!=null && !bean.getFile().equals("")){
					FormFile myFile 					= 	bean.getFile();
					if(myFile != null && !myFile.getFileName().equals("")) {
					    bean.setDigitalSignature(myFile.getFileData());
					    bean.getFile().destroy();
					}
				}else{
					bean.setFile(null);
				}*/
				boolean checkFlag	=	false;
				checkFlag			=	dao.checkEmployeeAvailability(bean);
				if(checkFlag){
					boolean saveflag	=	false;
					saveflag	=	util.save(bean);
					if(saveflag){
						request.setAttribute("status","Employee Successfully Created with Code:-"+bean.getEmpCode());
					}else{
						request.setAttribute("status","Failed To Create Employee");
					}
				}else{
					request.setAttribute("status","Employee Code Already Exist");
				}
				return mapping.findForward("success");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception  e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To Create Employee");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To search an Employee Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward searchEmployee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list		=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchEmployee(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l[0].toString()));
				row.add(new JsonPrimitive(l[1].toString()));
				if(l[2]!=null && !l[2].equals("") && l[3]!=null  && !l[3].equals("") && l[4]!=null   && !l[4].equals("")){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()+" "+l[3].toString().toUpperCase()+" "+l[4].toString().toUpperCase()));
				}else if(l[2]!=null && !l[2].equals("") && l[3]!=null && !l[3].equals("") ){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()+" "+l[3].toString().toUpperCase()));
				}else if(l[2]!=null && !l[2].equals("") && l[4]!=null   && !l[4].equals("") ){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()+" "+l[4].toString().toUpperCase()));
				}else if(l[3]!=null && !l[3].equals("") && l[4]!=null   && !l[4].equals("") ){
					row.add(new JsonPrimitive(l[3].toString().toUpperCase()+" "+l[4].toString().toUpperCase()));
				}else if(l[2]!=null && !l[2].equals("")){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()));
				}else if(l[3]!=null && !l[3].equals("")){
					row.add(new JsonPrimitive(l[3].toString().toUpperCase()));
				}else if(l[4]!=null && !l[4].equals("")){
					row.add(new JsonPrimitive(l[4].toString().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[5]!=null){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[6]!=null ){
					row.add(new JsonPrimitive( l[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[7]!=null){
					row.add(new JsonPrimitive(l[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[8]!=null){
					row.add(new JsonPrimitive(l[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[9]!=null){
					row.add(new JsonPrimitive(util.convertDateFormat((Date)l[9])));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[10]!=null){
					row.add(new JsonPrimitive(l[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[11]!=null){
					row.add(new JsonPrimitive(l[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			//log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Display Employee Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayEmployee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		EmpDetailsTbl dvo				=	(EmpDetailsTbl)form;
		String employeeID				=	request.getParameter("employeeID");
		ArrayList arrayList				=	util.tableDetails("EmpDetailsTbl", "employeeId",employeeID );
		Iterator it						=	arrayList.iterator();
		while(it.hasNext()) {
			dvo							=	(EmpDetailsTbl)it.next();
		}
		request.setAttribute("employeelist", dvo);
		request.setAttribute("update",new String("update"));	
		return mapping.findForward("display");
	}
	
	/**
	 * To Update an Employee Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateEmployee(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    try {
	        TokenProcessor tp = TokenProcessor.getInstance();
	        if (tp.isTokenValid(request, true)) {
	            HttpSession session = request.getSession(false);
	            if (session == null) {
	                request.setAttribute("status", "Session expired, please log in again.");
	                return mapping.findForward("login");
	            }

	            EmpDetailsTbl bean = (EmpDetailsTbl) form;
	            MasterEmpTypeTbl empType = new MasterEmpTypeTbl();
				MasterTitleTbl title		=	new MasterTitleTbl();
					MasterLanguageTbl lang		=	new MasterLanguageTbl();
					MasterCountryTbl countryRE	=	new MasterCountryTbl();
					MasterCountryTbl countryPEr	=	new MasterCountryTbl();
					MasterStateTbl stateRE		=	new MasterStateTbl();
					MasterStateTbl statePer		=	new MasterStateTbl();
					MasterReligionTbl religion	=	new MasterReligionTbl();
					MasterBloodGroupTbl blood	=	new MasterBloodGroupTbl();
					MasterGenderTbl gender		=	new MasterGenderTbl();
					MasterRoleTbl role			=	new MasterRoleTbl();
					MasterDepartmentTbl	dept	=	new MasterDepartmentTbl();
					MasterMedicalDisciplineTbl md	=	new MasterMedicalDisciplineTbl();
	            // Extract parameters and update employee details
	            if (request.getParameter("employeeID") != null && !request.getParameter("employeeID").equals("")) {
	                bean.setEmployeeId(Long.parseLong(request.getParameter("employeeID")));
	            }
	            if (request.getParameter("empType") != null && !request.getParameter("empType").equals("")) {
	                empType.setEmpTypeId(Integer.parseInt(request.getParameter("empType")));
	                bean.setMasterEmpTypeTbl(empType);
	            }
	            if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
						title.setTitleId(Integer.parseInt(request.getParameter("title")));
						bean.setMasterTitleTbl(title);
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
						bean.setMasterGenderTbl(gender);
					}
					if(request.getParameter("firstName").toUpperCase()!=null && !request.getParameter("firstName").equals("")){
						bean.setFirstName(bean.getFirstName().toUpperCase());
					}
					if(request.getParameter("middleName").toUpperCase()!=null && !request.getParameter("middleName").equals("")){
						bean.setMiddleName(bean.getMiddleName().toUpperCase());
					}
					if(request.getParameter("lastName").toUpperCase()!=null && !request.getParameter("lastName").equals("")){
						bean.setLastName(bean.getLastName().toUpperCase());
					}
					if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
						blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
						bean.setMasterBloodGroupTbl(blood);
					}
					if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
						bean.setDob(converteddate);
					}
				if(request.getParameter("dateOfJion")!=null && !request.getParameter("dateOfJion").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfJion"));
					bean.setDoj(converteddate);
				}else{
					bean.setDoj(null);
				}
				if(request.getParameter("dateOfLeave")!=null && !request.getParameter("dateOfLeave").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfLeave"));
					bean.setDateOfLeaving(converteddate);
				}else{
					bean.setDateOfLeaving(null);
				}
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
					bean.setMasterReligionTbl(religion);
				}
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					lang.setLanguageId(Integer.parseInt(request.getParameter("language")));
					bean.setMasterLanguageTbl(lang);
				}
				if(request.getParameter("isAdmin")!=null && !request.getParameter("isAdmin").equals("")){
					bean.setIsAdmin(1);
				}else{
					bean.setIsAdmin(0);
				}
				if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
					dept.setDeptId(Integer.parseInt(request.getParameter("department")));
					bean.setMasterDepartmentTblByDeptId(dept);
				}
				if(request.getParameter("roleid")!=null && !request.getParameter("roleid").equals("")){
					role.setRoleId(Integer.parseInt(request.getParameter("roleid")));
					bean.setMasterRoleTbl(role);
				}
				if(util.isNotEmpty(request.getParameter("hrEmpId"))){//Ashok
					EmployeeProfDetailsTbl epdt=new EmployeeProfDetailsTbl();
					epdt.setEmployeeId(request.getParameter("hrEmpId"));
					bean.setEmployeeProfDetailsTbl(epdt);
				}else{
					bean.setEmployeeProfDetailsTbl(null);
				}
				
				//Relative Address details
				if(request.getParameter("relCountry")!=null && !request.getParameter("relCountry").equals("")){
					countryRE.setCountryId(Integer.parseInt(request.getParameter("relCountry")));
					bean.setMasterCountryTblByRelCountryId(countryRE);
				}else{
					bean.setMasterCountryTblByRelCountryId(null);
				}
				if(request.getParameter("relState")!=null && !request.getParameter("relState").equals("")){
					stateRE.setStateId(Integer.parseInt(request.getParameter("relState")));
					bean.setMasterStateTblByRelStateId(stateRE);
				}else{
					bean.setMasterStateTblByRelStateId(null);
				}
				if(request.getParameter("perCountry")!=null && !request.getParameter("perCountry").equals("")){
					countryPEr.setCountryId(Integer.parseInt(request.getParameter("perCountry")));
					bean.setMasterCountryTblByPerCountryId(countryPEr);
				}
				if(request.getParameter("perState")!=null && !request.getParameter("perState").equals("")){
					statePer.setStateId(Integer.parseInt(request.getParameter("perState")));
					bean.setMasterStateTblByPerStateId(statePer);
				}
				if(request.getParameter("tokenPrefix")!=null && !request.getParameter("tokenPrefix").equals("")){
					bean.setTokenPrefix(request.getParameter("tokenPrefix"));
				}
				if(request.getParameter("empRoomNo")!=null && !request.getParameter("empRoomNo").equals("")){
					bean.setRoomNumber(request.getParameter("empRoomNo"));
				}
				
				if(request.getParameter("relPhone")!=null && !request.getParameter("relPhone").equals("")){
					bean.setRelPhone(request.getParameter("relPhone"));
				}
				//Added by Aswini start
				if(request.getParameter("gpReferal") != null && request.getParameter("gpReferal").equalsIgnoreCase("Yes")) {
					bean.setIsGPReferal(1);
				}else{
					bean.setIsGPReferal(0);
				}
				//Added by Aswini end
				if(request.getParameter("doctordetails")!=null && !request.getParameter("doctordetails").equals("")){
					bean.setDoctordetails(request.getParameter("doctordetails"));
				}
				if(request.getParameter("medicalDiscipline")!=null && !request.getParameter("medicalDiscipline").equals("")){
					md.setMedicalDisciplineId(Integer.parseInt(request.getParameter("medicalDiscipline")));
					bean.setMasterMedicalDisciplineTbl(md);
				}
				
				//added by sagar start
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setUpdatedBy(genBy);
				Date date				=	new Date();
				Calendar cal 			= 	Calendar.getInstance();
		    	bean.setUpdatedDate(date);
		    	bean.setUpdatedTime(cal.getTime());
				EmpDetailsTbl updateBean=dao.getEmployeeDetails(bean);
				
				final Properties imgProperty = new Properties();
				final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
				try {
					imgProperty.load(inStream);
                }
                catch (IOException e) {
                    e.printStackTrace();
                }
		    	final String imgPath = imgProperty.getProperty("imagePath3");
                final File master = new File(imgPath);
                if (!master.exists()) {
                    master.mkdir();
                }
                final String patPath = imgPath;
                final File f = new File(patPath);
                if (!f.exists()) {
                    f.mkdir();
                }
          
				final FormFile myEmpImgFile 					= 	bean.getFile1();
				if(myEmpImgFile != null && !myEmpImgFile.getFileName().equals("")) {
					
					  final String uploadFileName = myEmpImgFile.getFileName();
                        final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
                        final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
                        String fileName = "EmpImages_"+bean.getEmpCode();
                        if (fileExt2.equals(".jpeg")) {
                            fileName = fileName + fileExt2;
                        }
                        else {
                            fileName = fileName + fileExt;
                        }
                        if (!fileName.equals("")) {
                            final File fileToCreate = new File(patPath, fileName);
                      //      fileToCreate.deleteOnExit();
                            final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
                            fileOutStream.write(myEmpImgFile.getFileData());
                            fileOutStream.flush();
                            fileOutStream.close();
                        }
				}
				final FormFile myEmpSigFile 					= 	bean.getFile();
				if(myEmpSigFile != null && !myEmpSigFile.getFileName().equals("")) {
					
					  final String uploadFileName = myEmpSigFile.getFileName();
                      final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
                      final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
                      String fileName = "EmpSignature_"+bean.getEmpCode();
                      if (fileExt2.equals(".jpeg")) {
                          fileName = fileName + fileExt2;
                      }
                      else {
                          fileName = fileName + fileExt;
                      }
                      if (!fileName.equals("")) {
                          final File fileToCreate = new File(patPath, fileName);
                     //     fileToCreate.deleteOnExit();
                          final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
                          fileOutStream.write(myEmpSigFile.getFileData());
                          fileOutStream.flush();
                          fileOutStream.close();
                      }
				}
				boolean checkFlag			=	false;
				checkFlag					=	dao.checkEmployeeAvailabilityUpdate(bean);
				if(checkFlag){
					boolean updateflag		=	false;
					
					/*ArrayList<UserProfilesTbl> list	=	(ArrayList<UserProfilesTbl>)util.tableDetails("UserProfilesTbl", "empDetailsTbl.employeeId",bean.getEmployeeId().toString() );	
					if(list!=null && list.size()>0){
						for (UserProfilesTbl turn : list) {
							turn.setStatus(bean.getEmployementStatus());
							util.update(turn);
						}
						}*/
					updateflag				=	util.update(bean);
					if(updateflag){
						 EmpDetailsTbl updatedEmpDetails = dao.getEmployeeDetails(bean);
//			                user.setEmpDetailsTbl(updatedEmpDetails);  // Update user session with new data
//			                session.setAttribute("LoginDetails", user); // Set the updated user profile in the session
			                /*user.setEmpDetailsTbl(updatedEmpDetails);  // Update user session with new data
			                session.setAttribute("LoginDetails", user); // Set the updated user profile in the session*/
						request.setAttribute("status","Employee Successfully Updated with Code:-"+bean.getEmpCode().toUpperCase());
						List<UserProfilesTbl> list1=util.tableDetails("UserProfilesTbl", "empDetailsTbl.employeeId", bean.getEmployeeId().toString());
						if(list1!=null){
							for(UserProfilesTbl u:list1){
								if(bean.getEmployeeProfDetailsTbl()!=null && !bean.getEmployeeProfDetailsTbl().getEmployeeId().equals("")){
									u.setHrEmpId(bean.getEmployeeProfDetailsTbl().getEmployeeId());
									util.update(u);
								}else if(bean.getEmployeeProfDetailsTbl()==null){
									u.setHrEmpId(null);
									util.update(u);
								}
							}
						}
						}else {
			                request.setAttribute("status", "Failed to update employee.");
			            }

					}else{
						request.setAttribute("status","Employee Code Already Exist");
					}
	        } else {
	            request.setAttribute("status", "Token validation failed.");
	            return mapping.findForward("reSubmit");
	        }
	    } catch (Exception e) {
	        util.printStackTraceMessage(e);
	        log.error(e);
	        request.setAttribute("status", "Failed to update employee.");
	    }
	    return mapping.findForward("success");
	}
	
	// User Profile
	
	/**
	 * To save User Profile
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveUserProfile(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("-----: saveUserProfile  Method :-----");
		TokenProcessor tp					=	TokenProcessor.getInstance();
		try {
			if(tp.isTokenValid(request,true)) {
				UserProfilesTbl bean 		= 	(UserProfilesTbl) form;
				MasterServiceEntityTbl se	=	new MasterServiceEntityTbl();
				MasterLocationTbl loc		=	new MasterLocationTbl();
				MasterStoreTbl	store		=	new MasterStoreTbl();
				MasterThemeTbl	thm			=	new MasterThemeTbl();
				MasterSecurityQuestionTbl sq=	new MasterSecurityQuestionTbl();
				EmpDetailsTbl emp			=	new EmpDetailsTbl();
				MasterFileLocationTbl	fileLocation		=	new MasterFileLocationTbl();
				String passPhrase   		= 	"My Pass Phrase";       
				StringEncrypter encrypter	= 	new StringEncrypter(passPhrase);
				if(request.getParameter("initial")!=null && !request.getParameter("initial").equals("")){
					bean.setIntialPassword(encrypter.encrypt(request.getParameter("initial")).trim());
				}
				if(request.getParameter("repeat")!=null && !request.getParameter("repeat").equals("")){
					bean.setRepeatPassword(encrypter.encrypt(request.getParameter("repeat")).trim());
				}
				if(request.getParameter("userStatus")!=null && !request.getParameter("userStatus").equals("")){
					bean.setStatus(request.getParameter("userStatus"));
				}
				// Commented by Anilkumar as per the instructions from the testing team....
				 /*boolean validEmployee = true;
			        if (request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
			            long employeeId = Long.parseLong(request.getParameter("employeeId"));
			            EmpDetailsTbl empDetails = dao.getEmpDetailsById(employeeId);
			            if (empDetails == null || !"Active".equalsIgnoreCase(empDetails.getEmployementStatus())) {
			                validEmployee = false;
			            } else {
			                bean.setEmpDetailsTbl(empDetails);
			            }
			        }*/

			        // Only proceed if employee is valid
			      //  if (validEmployee) {
				
				if (request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
		            long employeeId = Long.parseLong(request.getParameter("employeeId"));
		            EmpDetailsTbl empDetails = dao.getEmpDetailsById(employeeId);
		            bean.setEmpDetailsTbl(empDetails);

				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName().toUpperCase();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName().toUpperCase();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName().toUpperCase();
				}
				bean.setGeneratedBy(genBy);
				Date date				=	new Date();
		    	bean.setGeneratedDate(date);
		    	bean.setUpdatedBy(genBy);
				bean.setInvalidAttempts(0);
				bean.setAssignFlag((byte)0);
				if(request.getParameter("secuQues")!=null && !request.getParameter("secuQues").equals("")){
					sq.setQuestionId(Integer.parseInt(request.getParameter("secuQues")));
					bean.setMasterSecurityQuestionTbl(sq);
				}
				if(request.getParameter("answer")!=null && !request.getParameter("answer").equals("")){
					bean.setAnswer(request.getParameter("answer"));
				}
				bean.setExpiry((byte)0);
				thm.setThemeId(1001);
				bean.setMasterThemeTbl(thm);				
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(se);
				}
				if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
					loc.setLocationId(Integer.parseInt(request.getParameter("location")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("store")!=null && !request.getParameter("store").equals("")){
					store.setStoreId(Integer.parseInt(request.getParameter("store")));
					bean.setMasterStoreTbl(store);
				}
                if(request.getParameter("fileLocation")!=null && !request.getParameter("fileLocation").equals("")){
					fileLocation.setFileLocationId(Integer.parseInt(request.getParameter("fileLocation")));
					bean.setMasterFileLocationTbl(fileLocation);
				}						
				boolean checkFlag	=	false;
				checkFlag			=	dao.checkUserAvailability(bean);
				if(checkFlag){
					boolean saveflag	=	false;					
					saveflag	=	util.save(bean);
					int tlen=1;
					if(request.getParameter("tablelength")!=null){
						if(!request.getParameter("tablelength").equals("")){
							tlen=Integer.parseInt(request.getParameter("tablelength"));
						}
					}
					if(saveflag){
						for(int i=1;i<=tlen;i++){
							UserProfileRolesTbl item	=	new UserProfileRolesTbl();
							item.setUserProfilesTbl(bean);
							MasterRoleTbl role			=	new MasterRoleTbl();
							if(request.getParameter("role"+i)!=null){
								role.setRoleId(Integer.parseInt(request.getParameter("role"+i)));
								item.setMasterRoleTbl(role);
							}
							if(request.getParameter("validFrom"+i)!=null && !request.getParameter("validFrom"+i).equals("")){
								Date converteddate=util.convertStringToDateFormat(request.getParameter("validFrom"+i));
								item.setValidFrom(converteddate);
							}else{
								item.setValidFrom(null);
							}
							if(request.getParameter("validTo"+i)!=null && !request.getParameter("validTo"+i).equals("")){
								Date converteddate=util.convertStringToDateFormat(request.getParameter("validTo"+i));
								item.setValidTo(converteddate);
							}else{
								item.setValidTo(null);
							}
							if(request.getParameter("name"+i)!=null && !request.getParameter("name"+i).equals("") ){
								item.setName(request.getParameter("name"+i).toUpperCase());
							}
							item.setItemNo(i);
							util.save(item);
						}
						request.setAttribute("status","User Successfully Created with Id:-"+bean.getUserId());
					}else{
						request.setAttribute("status","Failed To Create User");
					}
				}else{
					request.setAttribute("status","UserName Already Exist");
				}
			        //}else {
			        //	 request.setAttribute("status", "Employee is Inactive. Cannot create user profile.");
			       // }
				return mapping.findForward("success");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception  e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To Create User");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To search User Profile
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward searchUserProfile(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list		=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchUser(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();


		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l[0].toString()));
				row.add(new JsonPrimitive(l[1].toString()));
				if(l[2]!=null && !l[2].equals("") && l[3]!=null  && !l[3].equals("") && l[4]!=null   && !l[4].equals("")){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()+" "+l[3].toString().toUpperCase()+" "+l[4].toString().toUpperCase()));
				}else if(l[2]!=null && !l[2].equals("") && l[3]!=null && !l[4].equals("") ){
					row.add(new JsonPrimitive(l[2].toString()+" "+l[3].toString().toUpperCase()));
				}else if(l[2]!=null && !l[2].equals("") && l[4]!=null   && !l[4].equals("") ){
					row.add(new JsonPrimitive(l[2].toString()+" "+l[4].toString().toUpperCase()));
				}else if(l[3]!=null && !l[3].equals("") && l[4]!=null   && !l[4].equals("") ){
					row.add(new JsonPrimitive(l[3].toString()+" "+l[4].toString().toUpperCase()));
				}else if(l[2]!=null && !l[2].equals("")){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()));
				}else if(l[3]!=null && !l[3].equals("")){
					row.add(new JsonPrimitive(l[3].toString().toUpperCase()));
				}else if(l[4]!=null && !l[4].equals("")){
					row.add(new JsonPrimitive(l[4].toString().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[5]!=null ){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[6]!=null ){
					row.add(new JsonPrimitive( l[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[7]!=null){
					row.add(new JsonPrimitive(l[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[8]!=null){
					row.add(new JsonPrimitive(l[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Display User Profile
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayUserProfile(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		UserProfilesTbl vo				=	(UserProfilesTbl)form;
		String userId					=	request.getParameter("userId");
		ArrayList arrayList				=	util.tableDetails("UserProfilesTbl", "userId",userId );
		Iterator it						=	arrayList.iterator();
		while(it.hasNext()) {
			vo							=	(UserProfilesTbl)it.next();
		}
		ArrayList userRoleList			=	dao.getUserRoles(userId);
		request.setAttribute("userRoleList",userRoleList);
		request.setAttribute("formBean", vo);
		request.setAttribute("buttonText","update");	
		return mapping.findForward("display");
	}
	
	/**
	 * To Update User Profile
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateUserProfile(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---------updateUserProfile Method--------");
		TokenProcessor tp					=	TokenProcessor.getInstance();
		try {
			if(tp.isTokenValid(request,true)) {
				UserProfilesTbl bean 		= 	(UserProfilesTbl) form;
				MasterServiceEntityTbl se	=	new MasterServiceEntityTbl();
				MasterLocationTbl loc		=	new MasterLocationTbl();
				MasterStoreTbl	store		=	new MasterStoreTbl();
				MasterThemeTbl	thm			=	new MasterThemeTbl();
				MasterSecurityQuestionTbl sq=	new MasterSecurityQuestionTbl();
				EmpDetailsTbl emp			=	new EmpDetailsTbl();
				MasterFileLocationTbl	fileLocation		=	new MasterFileLocationTbl();
				String passPhrase   		= 	"My Pass Phrase";       
				StringEncrypter encrypter	= 	new StringEncrypter(passPhrase);
				if(request.getParameter("userId")!=null && !request.getParameter("userId").equals("")){
					bean.setUserId(Integer.parseInt(request.getParameter("userId")));
				}
				if(request.getParameter("initial")!=null && !request.getParameter("initial").equals("")){
					bean.setIntialPassword(encrypter.encrypt(request.getParameter("initial")).trim());
				}
				if(request.getParameter("repeat")!=null && !request.getParameter("repeat").equals("")){
					bean.setRepeatPassword(encrypter.encrypt(request.getParameter("repeat")).trim());
				}
				if(request.getParameter("userStatus")!=null && !request.getParameter("userStatus").equals("")){
					bean.setStatus(request.getParameter("userStatus"));
				}
				// Commented by Anilkumar as per the instructions from the testing team....
				/*boolean validEmployee = true;
		        if (request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
		            long employeeId = Long.parseLong(request.getParameter("employeeId"));
		            EmpDetailsTbl empDetails = dao.getEmpDetailsById(employeeId);
		            if (empDetails == null || !"Active".equalsIgnoreCase(empDetails.getEmployementStatus())) {
		                validEmployee = false;
		            } else {
		                bean.setEmpDetailsTbl(empDetails);
		            }
		        }*/

		        // Only proceed if employee is valid or Active
		      //  if (validEmployee) {
				
				if (request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
		            long employeeId = Long.parseLong(request.getParameter("employeeId"));
		            EmpDetailsTbl empDetails = dao.getEmpDetailsById(employeeId);
		            bean.setEmpDetailsTbl(empDetails);

				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedBy(genBy);
				Date date				=	new Date();
		    	bean.setGeneratedDate(date);
		    	bean.setUpdatedBy(genBy);
				bean.setInvalidAttempts(0);
				bean.setAssignFlag((byte)0);
				if(request.getParameter("secuQues")!=null && !request.getParameter("secuQues").equals("")){
					sq.setQuestionId(Integer.parseInt(request.getParameter("secuQues")));
					bean.setMasterSecurityQuestionTbl(sq);
				}
				if(request.getParameter("answer")!=null && !request.getParameter("answer").equals("")){
					bean.setAnswer(request.getParameter("answer"));
				}
				bean.setExpiry((byte)0);
				thm.setThemeId(1001);
				bean.setMasterThemeTbl(thm);				
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(se);
				}
				if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
					loc.setLocationId(Integer.parseInt(request.getParameter("location")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("store")!=null && !request.getParameter("store").equals("")){
					store.setStoreId(Integer.parseInt(request.getParameter("store")));
					bean.setMasterStoreTbl(store);
				}							
                if(request.getParameter("fileLocation")!=null && !request.getParameter("fileLocation").equals("")){
					fileLocation.setFileLocationId(Integer.parseInt(request.getParameter("fileLocation")));
					bean.setMasterFileLocationTbl(fileLocation);
				}					boolean checkFlag	=	false;
				checkFlag			=	dao.checkUserAvailabilityUpdate(bean);
				if(checkFlag){
					boolean saveflag	=	false;					
					saveflag	=	util.update(bean);
					int tlen=1;
					if(request.getParameter("tablelength")!=null){
						if(!request.getParameter("tablelength").equals("")){
							tlen=Integer.parseInt(request.getParameter("tablelength"));
						}
					}
					if(saveflag){
						for(int i=1;i<=tlen;i++){
							UserProfileRolesTbl item	=	new UserProfileRolesTbl();
							item.setUserProfilesTbl(bean);
							MasterRoleTbl role			=	new MasterRoleTbl();
							if(request.getParameter("itemId"+i)!= null){
								item.setUserProfileRolesId(Integer.parseInt(request.getParameter("itemId"+i)));
							}
							if(request.getParameter("role"+i)!=null){
								role.setRoleId(Integer.parseInt(request.getParameter("role"+i)));
								item.setMasterRoleTbl(role);
							}
							if(request.getParameter("validFrom"+i)!=null && !request.getParameter("validFrom"+i).equals("")){
								Date converteddate=util.convertStringToDateFormat(request.getParameter("validFrom"+i));
								item.setValidFrom(converteddate);
							}else{
								item.setValidFrom(null);
							}
							if(request.getParameter("validTo"+i)!=null && !request.getParameter("validTo"+i).equals("")){
								Date converteddate=util.convertStringToDateFormat(request.getParameter("validTo"+i));
								item.setValidTo(converteddate);
							}else{
								item.setValidTo(null);
							}
							if(request.getParameter("name"+i)!=null && !request.getParameter("name"+i).equals("") ){
								item.setName(request.getParameter("name"+i));
							}
							item.setItemNo(i);
							if(item.getUserProfileRolesId()!=null){
								util.update(item);
							}else{
								util.save(item);
							}
						}
						request.setAttribute("status","User Successfully Updated with Id:-"+bean.getUserId());
					} else {
						request.setAttribute("status","Failed To Update User");
					}
				} else {
					request.setAttribute("status","User Name Already Exist");
				}
		        //}else {
		        	 //request.setAttribute("status", "Employee is Inactive. Cannot Update user profile.");
		       // }
				return mapping.findForward("success");
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception  e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To Update User");
		}
		return mapping.findForward("success");
	}
	/**
	 * To Save Report to User Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveReportToUserAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				ReportsUserAssgnTbl bean	= 	new ReportsUserAssgnTbl();
				UserProfilesTbl user = null;
				MasterReportsTbl reports = null;
				if(request.getParameter("userId") != null && !request.getParameter("userId").equals("")) {
					user = new UserProfilesTbl();
					user.setUserId(Integer.parseInt(request.getParameter("userId")));
				}
				bean.setUserProfilesTbl(user);
				boolean isexist 										= 	dao.checkRecordAvailability(bean);
				if(!isexist) {
				String values[] 				=	request.getParameterValues("reportCode");
				if(values.length > 0 ) {
				   	for(int i=0;i<values.length;i++) {
				   		reports = new MasterReportsTbl();
				   		reports.setReportsCode(values[i]);
				   		bean.setMasterReportsTbl(reports);
						util.save(bean);
					}
					request.setAttribute("status","Report is assigned to User Sucessfully");	
					request.setAttribute("formBean",bean);
				}	
			} else {
				request.setAttribute("status","Report is alredy assigned to User");		
			}
				
			}else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to assign Report");	
		}
	    return mapping.findForward("assignReportUser");
	}
	
	/**
	 * To Search Report to User Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchReportToUserAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		try{ 
			ReportsUserAssgnTbl bean	= 	new ReportsUserAssgnTbl();
			UserProfilesTbl user = null;
			if(request.getParameter("userId") != null && !request.getParameter("userId").equals("")) {
				user = new UserProfilesTbl();
				user.setUserId(Integer.parseInt(request.getParameter("userId")));
			}
			bean.setUserProfilesTbl(user);
			String listOfReports			=	dao.searchReportsToUserAssign(bean);
			if(!listOfReports.equals("")) {
				request.setAttribute("listOfReports",listOfReports);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Reports are not Assigned to this User");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("assignReportUser");
	}
	/**
	 * To Update Report to User Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateReportToUserAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				ReportsUserAssgnTbl bean = new ReportsUserAssgnTbl();
				UserProfilesTbl user = null;
				MasterReportsTbl reports = null;
				if(request.getParameter("userId") != null && !request.getParameter("userId").equals("")) {
					user = new UserProfilesTbl();
					user.setUserId(Integer.parseInt(request.getParameter("userId")));
				}
				bean.setUserProfilesTbl(user);
				String values[] 				= 	request.getParameterValues("reportCode");
				dao.deleteReportsToUserAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							reports = new MasterReportsTbl();
							reports.setReportsCode(values[i]);
							bean.setMasterReportsTbl(reports);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Reports to User");
				request.setAttribute("formBean",bean);	
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to update Reports");
		}
		return mapping.findForward("assignReportUser");
	}	
public ActionForward searchDocForReportsSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<Object[]> list			=	null;
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		String sfsType="";
		String vendorType="";
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		if(request.getParameter("sfsType")!=null && !request.getParameter("sfsType").equals("")){
			sfsType=request.getParameter("sfsType");
		}
		if(request.getParameter("vendorType")!=null && !request.getParameter("vendorType").equals("")){
			vendorType=request.getParameter("vendorType");
		}
		Integer locationId=0;
		HttpSession session						=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
			locationId	=	user.getMasterLocationTbl().getLocationId();
		}
		EntityWithPageCount ep	=	dao.searchDocForReportsSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,sfsType,locationId,vendorType);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			if(list!=null && list.size()>0){{
                for (final Object[] l : list) {
                    final JsonArray row = new JsonArray();
                    String name = "";
                  
                    if (l[0] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[0].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[1] != null) {
                    	name = l[1].toString();
                    	
                   
                    }
                    else {
                       name="";
                    }
                    if (l[2] != null) {
                    	name = name+" "+l[2].toString();
                     
                    }
                   
                    if (l[3] != null) {
                    	name = name+" "+l[3].toString();
                      
                    }
                   
                    if(name!=null && !name.equals("")){
                        row.add((JsonElement)new JsonPrimitive(name));
                    }
//                    if (l[4] != null) {
//                        row.add((JsonElement)new JsonPrimitive(l[4].toString()));
//                    }else{
//                        row.add((JsonElement)new JsonPrimitive(""));
//                    }
                    
//                    if(l[4] != null){
//                        row.add((JsonElement)new JsonPrimitive(l[4].toString()));
//                    }else{
//                        row.add((JsonElement)new JsonPrimitive(""));
//                    }
               
                    data.add((JsonElement)row);
                    i++;
                }
                list.clear();
                
            }}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
public ActionForward PatientSFSForReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	Collection<Object[]> list			=	null;
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	String sfsType="";
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	if(request.getParameter("sfsType")!=null && !request.getParameter("sfsType").equals("")){
		sfsType=request.getParameter("sfsType");
	}
	Integer locationId=0;
	HttpSession session						=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		locationId	=	user.getMasterLocationTbl().getLocationId();
	}
	EntityWithPageCount ep	=	dao.PatientSFSForReports(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,sfsType,locationId);
	list					=	ep.getObjects();
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	try {
		JsonObject jsonResponse 							= 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		Integer i=1;
		if(list!=null && list.size()>0){{
            for (final Object[] l : list) {
                final JsonArray row = new JsonArray();
              
                if (l[0] != null) {
                    row.add((JsonElement)new JsonPrimitive(l[0].toString()));
                }
                else {
                    row.add((JsonElement)new JsonPrimitive(""));
                }
                if (l[1] != null) {
                    row.add((JsonElement)new JsonPrimitive(l[1].toString()));
                }
                else {
                    row.add((JsonElement)new JsonPrimitive(""));
                }
                if (l[2] != null) {
                    row.add((JsonElement)new JsonPrimitive(l[2].toString()));
                }
                else {
                    row.add((JsonElement)new JsonPrimitive(""));
                }
                if (l[3] != null) {
                
                    row.add((JsonElement)new JsonPrimitive(l[3].toString()));
                }
                else {
                    row.add((JsonElement)new JsonPrimitive(""));
                }
              PatientDetailsTbl pdt=(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", l[0].toString(), 0, 0l);
              
                if (pdt.getMasterDepartmentTbl() != null && !pdt.getMasterDepartmentTbl().equals("") &&pdt.getMasterDepartmentTbl().getDepartmentDesc()!=null && !pdt.getMasterDepartmentTbl().getDepartmentDesc().equals("")) {
                	 String desc= pdt.getMasterDepartmentTbl().getDepartmentDesc();
                    
                    row.add((JsonElement)new JsonPrimitive(desc));
                }
                else {
                    row.add((JsonElement)new JsonPrimitive(""));
                }
             
                data.add((JsonElement)row);
                i++;
            }
            
            list.clear();
        }}
		jsonResponse.add("aaData", data);
		response.getWriter().print(jsonResponse.toString());
		response.setContentType("text/html");
	    PrintWriter out = response.getWriter();
	    out.flush();
	    if(!response.isCommitted()) {
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }	
	} catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
}