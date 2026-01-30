package com.cgsl.neura.hr;


import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Row;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;

import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDistrictTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterNationalityTbl;
import com.cgsl.neura.bean.MasterRelationTbl;
import com.cgsl.neura.bean.MasterReligionTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hrBean.DutyRoasterTbl;
import com.cgsl.neura.hrBean.EmpLeaveQuotaTbl;
import com.cgsl.neura.hrBean.EmpMonthAttendanceTbl;
import com.cgsl.neura.hrBean.EmpShiftDetailsTimingsTbl;
import com.cgsl.neura.hrBean.EmployeeActionTypeTbl;
import com.cgsl.neura.hrBean.EmployeeAttendanceDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeContactDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeDetailsVO;
import com.cgsl.neura.hrBean.EmployeeExpDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeFamilyMemberDependentsTbl;
import com.cgsl.neura.hrBean.EmployeePersonalDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeQualDetailsTbl;
import com.cgsl.neura.hrBean.MasterDesignationTbl;
import com.cgsl.neura.hrBean.MasterHrCompanyTbl;
import com.cgsl.neura.hrBean.MasterHrDepartmentTbl;
import com.cgsl.neura.hrBean.MasterHrEducationTypeTbl;
import com.cgsl.neura.hrBean.MasterHrEmpStatusTbl;
import com.cgsl.neura.hrBean.MasterHrEmpTypeTbl;
import com.cgsl.neura.hrBean.MasterHrHolidayCalendarTbl;
import com.cgsl.neura.hrBean.MasterHrTitleTbl;
import com.cgsl.neura.hrBean.MasterLeavePolicyTbl;
import com.cgsl.neura.hrBean.MasterPositionTbl;
import com.cgsl.neura.hrBean.MasterShiftTimingTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.NeuraConstants;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.sun.enterprise.util.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import javax.servlet.ServletOutputStream;

/*
 * author rajababu
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class HrEmployeeDBAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(HrEmployeeDBAction.class);
	HrUtility hrutil 						= 	HrUtility.getInstance();
	Utility    util                         =   Utility.getInstance();
	ArrayList list							=	new ArrayList();
	HrEmployeeDAO  dao                      = 	new HrEmployeeDAO();
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward saveProfessionalDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		String id                   =   null;
		boolean check               =   true ;
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		MasterLeavePolicyTbl    leavePolicyBean = 	null;
		EmpLeaveQuotaTbl    leaveQuotaBean      = 	null;
		EmployeeProfDetailsTbl  empprof			=	null;
		MasterDesignationTbl  desig 	=	null;
		MasterPositionTbl  position		=	null;
		EmployeeActionTypeTbl actiontype=null;
		MasterHrEmpTypeTbl  emp 		= null;
		MasterHrDepartmentTbl dep 		= null;
		MasterHrEmpStatusTbl   status 	= null;
		MasterHrTitleTbl  title			=	null;
		MasterHrCompanyTbl  company     =   null;	
		EmployeeProfDetailsTbl  profRM  =   null;
 		boolean saveFlag				=	false;
		int year 						=	Calendar.getInstance().get(Calendar.YEAR);
		EmployeeProfDetailsTbl prof 				= 	 (EmployeeProfDetailsTbl) form;
		
        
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
			if(request.getParameter("empFirstName")!=null && !request.getParameter("empFirstName").equalsIgnoreCase("") && request.getParameter("empLastName")!=null && !request.getParameter("empLastName").equalsIgnoreCase("") ){
				 check			=	dao.checkRecordAvailability(request.getParameter("empFirstName"),request.getParameter("empLastName"));
			}
			if(check){
					if(request.getParameter("company")!=null && !request.getParameter("company").equalsIgnoreCase("")){
						company = new MasterHrCompanyTbl();
						company.setId(Integer.parseInt(request.getParameter("company")));
					}
					prof.setMasterHrCompanyTbl(company);
					if(request.getParameter("reportManager")!=null && !request.getParameter("reportManager").equalsIgnoreCase("")){
						profRM = new EmployeeProfDetailsTbl();
						profRM.setEmployeeId(request.getParameter("reportManager"));
						prof.setEmployeeProfDetailsTblByRM(profRM);
					}
		            if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equalsIgnoreCase("")){
						prof.setStartDate(util.convertStringToDateFormat(request.getParameter("toDate")));
					}
		            if(request.getParameter("doresign")!=null && !request.getParameter("doresign").equalsIgnoreCase("")){
						prof.setDor(util.convertStringToDateFormat(request.getParameter("doresign")));
					}		            
					if(request.getParameter("endDt")!=null && !request.getParameter("endDt").equalsIgnoreCase("")){
						prof.setEndDate(util.convertStringToDateFormat(request.getParameter("endDt")));
					}
					if(request.getParameter("pfNo")!=null && !request.getParameter("pfNo").equalsIgnoreCase("")){
						prof.setPfNo(request.getParameter("pfNoSt")+request.getParameter("pfNoDt")+request.getParameter("pfNoCd")+request.getParameter("pfNo"));
					}
					if(request.getParameter("title")!=null && !request.getParameter("title").equalsIgnoreCase("")){
						title = new MasterHrTitleTbl();
						title.setTitleId(Integer.parseInt(request.getParameter("title")));
					}
					prof.setMasterHrTitleTbl(title);
					if(request.getParameter("postalCode")!=null && !request.getParameter("postalCode").equalsIgnoreCase("")){
						prof.setEsiNo(request.getParameter("postalCode")+request.getParameter("postalCode1"));
					}
					if(request.getParameter("rm")!=null && !request.getParameter("rm").equals("")){						
						prof.setRm("1");
					}else{						
						prof.setRm("0");
					}
					if(request.getParameter("empFirstName")!=null && !request.getParameter("empFirstName").equalsIgnoreCase("")){
						prof.setFirstName(request.getParameter("empFirstName"));
					}
					if(request.getParameter("middleName")!=null && !request.getParameter("middleName").equalsIgnoreCase("")){
						prof.setMiddleName(request.getParameter("middleName"));
					}
					if(request.getParameter("empLastName")!=null && !request.getParameter("empLastName").equalsIgnoreCase("")){
						prof.setLastName(request.getParameter("empLastName"));
					}
					if(request.getParameter("bankAccount")!=null && !request.getParameter("bankAccount").equalsIgnoreCase("")){
						prof.setBankAc(Long.parseLong(request.getParameter("bankAccount")));
					}
					if(request.getParameter("panCard")!=null && !request.getParameter("panCard").equalsIgnoreCase("")){
						prof.setPanNo(request.getParameter("panCard"));
					}
					if(request.getParameter("actionType")!=null && !request.getParameter("actionType").equalsIgnoreCase("")){
						actiontype = new EmployeeActionTypeTbl();
						actiontype.setActionTypeId(Long.parseLong(request.getParameter("actionType")));
					}
					prof.setEmployeeActionTypeTbl(actiontype);
					if(request.getParameter("position")!=null && !request.getParameter("position").equalsIgnoreCase("")){
						position = new MasterPositionTbl();
						position.setPositionId(Long.parseLong(request.getParameter("position")));
					}
					prof.setMasterPositionTbl(position);
					if(request.getParameter("desigination")!=null && !request.getParameter("desigination").equalsIgnoreCase("")){
						desig = new MasterDesignationTbl();
						desig.setDesignId(Long.parseLong(request.getParameter("desigination")));
					}
					prof.setMasterDesignationTbl(desig);
					if(request.getParameter("branch")!=null && !request.getParameter("branch").equalsIgnoreCase("")){
						prof.setBankBranch(request.getParameter("branch"));
					}
					if(request.getParameter("department")!=null && !request.getParameter("department").equalsIgnoreCase("")){
						dep = new MasterHrDepartmentTbl();
						dep.setDeptHrId(Integer.parseInt(request.getParameter("department")));
					}
					prof.setMasterHrDepartmentTbl(dep);
					if(request.getParameter("isfc")!=null && !request.getParameter("isfc").equalsIgnoreCase("")){
						prof.setIfscCode(request.getParameter("isfc")+request.getParameter("isfc1")+request.getParameter("isfc2"));
					}
					if(request.getParameter("doj")!=null && !request.getParameter("doj").equalsIgnoreCase("")){
						prof.setDateOfJoining(util.convertStringToDateFormat(request.getParameter("doj")));
					}
					if(request.getParameter("emptype")!=null && !request.getParameter("emptype").equalsIgnoreCase("")){
						emp = new MasterHrEmpTypeTbl();
						emp.setEmpHrId(Integer.parseInt(request.getParameter("emptype")));
					}
					prof.setMasterHrEmpTypeTbl(emp);
					if(request.getParameter("doc")!=null && !request.getParameter("doc").equalsIgnoreCase("")){
						prof.setDateOfConfirmation(util.convertStringToDateFormat(request.getParameter("doc")));
					}
					if(request.getParameter("empstatus")!=null && !request.getParameter("empstatus").equalsIgnoreCase("")){
						status = new MasterHrEmpStatusTbl();
						status.setEmpStatusId(Long.parseLong(request.getParameter("empstatus")));
					}
					prof.setMasterHrEmpStatusTbl(status);
					if(request.getParameter("mail")!=null && !request.getParameter("mail").equalsIgnoreCase("")){
						prof.setMailId(request.getParameter("mail").toString());
					}
					if(prof.getFile()!=null && !prof.getFile().equals("")){
						FormFile myFile 					= 	prof.getFile();
						if(myFile != null && !myFile.getFileName().equals("")) {
						    String uploadFileName 			= 	myFile.getFileName();
						    String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
						    String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-5),uploadFileName.length());
						    String fileName					=	"";			   
						    if(fileExt1.equals(".jpeg")) {
						    	fileName					=	"PHOTO"+fileExt1;
						    }else {
						    	fileName    				= 	"PHOTO"+fileExt;
						    }
						    String signaturePath			=	fileName;
						    prof.setPhotoImagePath(signaturePath);
						    prof.setPhotoIdCard(myFile.getFileData());
						    prof.getFile().destroy();
						}
					}else{
						
						prof.setFile(null);
					}
					if(request.getParameter("uan")!=null && !request.getParameter("uan").equalsIgnoreCase("")){
						prof.setUan(request.getParameter("uan"));
					}
					if(request.getParameter("increment")!=null && !request.getParameter("increment").equalsIgnoreCase("")){
						prof.setIncrementDt(util.convertStringToDateFormat(request.getParameter("increment")));
					}
					if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
						String fileName	="PHOTO.png";	
						String png = new String(request.getParameter("photVal"));
						String s[]=png.split(",");
						png			=	 s[1];
						String decoded = StringUtils.replace(png, "%2F", "/");
						byte[] imgBytes = Base64.decodeBase64(decoded);
						prof.setPhotoIdCard(imgBytes);
						prof.setPhotoImagePath(fileName);
					}
					   prof.setGeneratedBy(genBy);
					   prof.setGeneratedDate(date);
					   prof.setGeneratedTime(cal.getTime());
					   String empTypeId =  prof.getMasterHrEmpTypeTbl().getEmpHrId().toString();
			           String positionId = prof.getMasterPositionTbl().getPositionId().toString();
			           if(empTypeId!=null){
			        	   if(positionId!=null){
			        		   leavePolicyBean = (MasterLeavePolicyTbl)util.getObjectWithTwoConditions("MasterLeavePolicyTbl", "masterPositionTbl.positionId", positionId, "masterHrEmpTypeTbl.empHrId", empTypeId); 
			        		   if(leavePolicyBean==null){
			        			   leavePolicyBean	= dao.getLeavePolicyDts(empTypeId);
				        	   }
			        	   }
			           }
			           if(leavePolicyBean!=null){
			        	   synchronized(this){
						        id 				= dao.getCurrentRunningAndUpdateNumberForHr(2486,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						     }
				            if(id!=null && !id.equals("")){
						      prof.setEmployeeId(id);
					        }
			        	   saveFlag = util.save(prof);
			        	   if(saveFlag){
				        	   leaveQuotaBean = new EmpLeaveQuotaTbl();
						       if(prof.getEmployeeId()!=null){	
						    	   empprof = new EmployeeProfDetailsTbl();
						    	   empprof.setEmployeeId(prof.getEmployeeId());
						       }	
					           leaveQuotaBean.setEmployeeProfDetailsTbl(empprof);
					           leaveQuotaBean.setCl(leavePolicyBean.getCasualLeave());
					           leaveQuotaBean.setSl(leavePolicyBean.getSickLeave());
					           
					           leaveQuotaBean.setAl(leavePolicyBean.getAnnualLeave());
					           leaveQuotaBean.setOptionalLeave(leavePolicyBean.getOptionalLeave());
					           leaveQuotaBean.setGeneralLeave(leavePolicyBean.getGeneralLeave());
					           
					           leaveQuotaBean.setCompOff(0.0);
					           leaveQuotaBean.setGeneratedBy(genBy);
					           leaveQuotaBean.setGeneratedDt(date);
					           leaveQuotaBean.setGeneratedTime(cal.getTime());
					           boolean flag2  = util.save(leaveQuotaBean);
					           if(flag2) {
					        	   request.setAttribute("status", "Employee Id "+leaveQuotaBean.getEmployeeProfDetailsTbl().getEmployeeId()+" Created Successfully ");
					        	   
					           }
			        	   }
			           }else{
			        	   request.setAttribute("status", "Leave Configuration Not Done For This Employee Type ");
			        	   request.setAttribute("prof", prof);
			           }			           
		    }else{
			  request.setAttribute("status", "Employee Id Already Created ");	  
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward updateProfessionalDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmployeeProfDetailsTbl bean=(EmployeeProfDetailsTbl) form;
		EmployeeProfDetailsTbl  prof=   null;
		EmployeeProfDetailsTbl  empprof=   null;
		MasterLeavePolicyTbl    leavePolicyBean = null;
		EmpLeaveQuotaTbl    leaveQuotaBean      = null;
		MasterDesignationTbl  desig 	=	null;
		MasterPositionTbl  position		=	null;
		EmployeeActionTypeTbl actiontype =null;
		MasterHrEmpTypeTbl  emp = null;
		MasterHrDepartmentTbl dep = null;
		MasterHrEmpStatusTbl   status = null;
		MasterHrTitleTbl  title		=	null;
		MasterHrCompanyTbl company  =   null;
		EmployeeProfDetailsTbl profRM = null;
		
		boolean saveFlag				=	false;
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
			 if(request.getParameter("empId")!=null && !request.getParameter("empId").equalsIgnoreCase("")){
				 prof			=	dao.getEmpDetails(request.getParameter("empId"));
			 }if(prof!=null){
				    if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equalsIgnoreCase("")){
						prof.setStartDate(util.convertStringToDateFormat(request.getParameter("toDate")));
					}
				    if(request.getParameter("reportManager")!=null && !request.getParameter("reportManager").equalsIgnoreCase("")){
						profRM = new EmployeeProfDetailsTbl();
						profRM.setEmployeeId(request.getParameter("reportManager"));
						prof.setEmployeeProfDetailsTblByRM(profRM);
					}
				    if(request.getParameter("dor")!=null && !request.getParameter("dor").equalsIgnoreCase("")){
						prof.setDor(util.convertStringToDateFormat(request.getParameter("dor")));
					}
					if(request.getParameter("endDt")!=null && !request.getParameter("endDt").equalsIgnoreCase("")){
						prof.setEndDate(util.convertStringToDateFormat(request.getParameter("endDt")));
					}
					if(request.getParameter("pfNo")!=null && !request.getParameter("pfNo").equalsIgnoreCase("")){
						prof.setPfNo(request.getParameter("pfNoSt")+request.getParameter("pfNoDt")+request.getParameter("pfNoCd")+request.getParameter("pfNo"));
					}
					if(request.getParameter("title")!=null && !request.getParameter("title").equalsIgnoreCase("")){
						title = new MasterHrTitleTbl();
						title.setTitleId(Integer.parseInt(request.getParameter("title")));
					}
					prof.setMasterHrTitleTbl(title);
					if(request.getParameter("company")!=null && !request.getParameter("company").equalsIgnoreCase("")){
						company = new MasterHrCompanyTbl();
						company.setId(Integer.parseInt(request.getParameter("company")));
					}
					prof.setMasterHrCompanyTbl(company);
					if(request.getParameter("postalCode")!=null && !request.getParameter("postalCode").equalsIgnoreCase("")){
						prof.setEsiNo(request.getParameter("postalCode")+request.getParameter("postalCode1"));
					}
					if(request.getParameter("empFirstName")!=null && !request.getParameter("empFirstName").equalsIgnoreCase("")){
						prof.setFirstName(request.getParameter("empFirstName"));
					}
					if(request.getParameter("empLastName")!=null && !request.getParameter("empLastName").equalsIgnoreCase("")){
						prof.setLastName(request.getParameter("empLastName"));
					}
					if(request.getParameter("middleName")!=null && !request.getParameter("middleName").equalsIgnoreCase("")){
						prof.setMiddleName(request.getParameter("middleName"));
					}
					if(request.getParameter("bankAccount")!=null && !request.getParameter("bankAccount").equalsIgnoreCase("")){
						prof.setBankAc(Long.parseLong(request.getParameter("bankAccount")));
					}
					if(request.getParameter("panCard")!=null && !request.getParameter("panCard").equalsIgnoreCase("")){
						prof.setPanNo(request.getParameter("panCard"));
					}
					if(request.getParameter("rm")!=null && !request.getParameter("rm").equals("")){
						prof.setRm("1");
					}else{
						prof.setRm("0");
					}
					if(request.getParameter("actionType")!=null && !request.getParameter("actionType").equalsIgnoreCase("")){
						actiontype = new EmployeeActionTypeTbl();
						actiontype.setActionTypeId(Long.parseLong(request.getParameter("actionType")));
					}
					prof.setEmployeeActionTypeTbl(actiontype);
					if(request.getParameter("position")!=null && !request.getParameter("position").equalsIgnoreCase("")){
						position = new MasterPositionTbl();
						position.setPositionId(Long.parseLong(request.getParameter("position")));
					}
					prof.setMasterPositionTbl(position);
					if(request.getParameter("desigination")!=null && !request.getParameter("desigination").equalsIgnoreCase("")){
						desig = new MasterDesignationTbl();
						desig.setDesignId(Long.parseLong(request.getParameter("desigination")));
					}
					prof.setMasterDesignationTbl(desig);
					if(request.getParameter("branch")!=null && !request.getParameter("branch").equalsIgnoreCase("")){
						prof.setBankBranch(request.getParameter("branch"));
					}
					if(request.getParameter("department")!=null && !request.getParameter("department").equalsIgnoreCase("")){
						dep = new MasterHrDepartmentTbl();
						dep.setDeptHrId(Integer.parseInt(request.getParameter("department")));
					}
					prof.setMasterHrDepartmentTbl(dep);
					if(request.getParameter("isfc")!=null && !request.getParameter("isfc").equalsIgnoreCase("")){
						prof.setIfscCode(request.getParameter("isfc")+request.getParameter("isfc1")+request.getParameter("isfc2"));
					}
					if(request.getParameter("doj")!=null && !request.getParameter("doj").equalsIgnoreCase("")){
						prof.setDateOfJoining(util.convertStringToDateFormat(request.getParameter("doj")));
					}
					if(request.getParameter("emptype")!=null && !request.getParameter("emptype").equalsIgnoreCase("")){
						emp = new MasterHrEmpTypeTbl();
						emp.setEmpHrId(Integer.parseInt(request.getParameter("emptype")));
					}
					prof.setMasterHrEmpTypeTbl(emp);
					if(request.getParameter("doc")!=null && !request.getParameter("doc").equalsIgnoreCase("")){
						prof.setDateOfConfirmation(util.convertStringToDateFormat(request.getParameter("doc")));
					}
					if(request.getParameter("empstatus")!=null && !request.getParameter("empstatus").equalsIgnoreCase("")){
						status = new MasterHrEmpStatusTbl();
						status.setEmpStatusId(Long.parseLong(request.getParameter("empstatus")));
					}
					prof.setMasterHrEmpStatusTbl(status);
					if(request.getParameter("mail")!=null && !request.getParameter("mail").equalsIgnoreCase("")){
						prof.setMailId(request.getParameter("mail").toString());
					}
					if(bean.getFile()!=null && !bean.getFile().equals("")){
						FormFile myFile 					= 	bean.getFile();
						if(myFile != null && !myFile.getFileName().equals("")) {
						    String uploadFileName 			= 	myFile.getFileName();
						    String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
						    String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-5),uploadFileName.length());
						    String fileName					=	"";			   
						    if(fileExt1.equals(".jpeg")) {
						    	fileName					=	"PHOTO"+fileExt1;
						    }else {
						    	fileName    				= 	"PHOTO"+fileExt;
						    }
						    String signaturePath			=	fileName;
						    prof.setPhotoImagePath(signaturePath);
						    prof.setPhotoIdCard(myFile.getFileData());
						    bean.getFile().destroy();
						}
					}else{
						
						prof.setFile(null);
					}
					if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
						String fileName	="PHOTO.png";	
						String png = new String(request.getParameter("photVal"));
						String s[]=png.split(",");
						png			=	 s[1];
						String decoded = StringUtils.replace(png, "%2F", "/");
						byte[] imgBytes = Base64.decodeBase64(decoded);
						
						prof.setPhotoIdCard(imgBytes);
						prof.setPhotoImagePath(fileName);
					}
					if(request.getParameter("uan")!=null && !request.getParameter("uan").equalsIgnoreCase("")){
						prof.setUan(request.getParameter("uan"));
					}
					if(request.getParameter("increment")!=null && !request.getParameter("increment").equalsIgnoreCase("")){
						prof.setIncrementDt(util.convertStringToDateFormat(request.getParameter("increment")));
					}
				    prof.setGeneratedBy(genBy);
				    prof.setGeneratedDate(date);
				    prof.setGeneratedTime(cal.getTime());
				    String empTypeId =  prof.getMasterHrEmpTypeTbl().getEmpHrId().toString();
			           String positionId = prof.getMasterPositionTbl().getPositionId().toString();
			           if(empTypeId!=null){
			        	   if(positionId!=null){
			        		   leavePolicyBean = (MasterLeavePolicyTbl)util.getObjectWithTwoConditions("MasterLeavePolicyTbl", "masterPositionTbl.positionId", positionId, "masterHrEmpTypeTbl.empHrId", empTypeId); 
			        		   if(leavePolicyBean==null){
			        			   leavePolicyBean	= dao.getLeavePolicyDts(empTypeId);
				        	   }
			        	   }				        	   			        	   
			           }
			           if(leavePolicyBean!=null){
			        	   saveFlag = util.update(prof);
			        	   if(saveFlag){
			        		   leaveQuotaBean = (EmpLeaveQuotaTbl)util.getObjectWithTwoConditions("EmpLeaveQuotaTbl", "employeeProfDetailsTbl.employeeId", prof.getEmployeeId(), "", "");
						       if(prof.getEmployeeId()!=null){	
						    	   empprof = new EmployeeProfDetailsTbl();
						    	   empprof.setEmployeeId(prof.getEmployeeId());
						       }	
					           leaveQuotaBean.setEmployeeProfDetailsTbl(empprof);
					           /*leaveQuotaBean.setCl(leavePolicyBean.getCasualLeave());
					           leaveQuotaBean.setSl(leavePolicyBean.getSickLeave());
					           leaveQuotaBean.setCompOff(Long.parseLong("0"));*/
					           boolean flag2  = util.update(leaveQuotaBean);
					           if(flag2) {
					        	   request.setAttribute("status", "Employee Id "+request.getParameter("empId").toString()+" Updated Successfully ");
					        	   
					           }
			        	   }
			           }else{
			        	   request.setAttribute("status", "Leave Configuration Not Done For This Employee Type ");
			        	   request.setAttribute("prof", prof);
			        	   request.setAttribute("UpdateFlag", "UpdateFlag");
			           }
				        
			     }    	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward searchEmployeeDetailsSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		String screen="";
		if(request.getParameter("screen")!=null && !request.getParameter("screen").equals("")){
			screen=request.getParameter("screen");
		}
		EntityWithPageCount ep	=	dao.searchSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,screen);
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
			//
			for(Object[] l : list) {
				//
				JsonArray row 									= 	new JsonArray();
				if(l[0]!=null){ //emp id
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[1]!=null){ //emp name
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[2]!=null){//middleName
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[3]!=null){//lastment
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[4]!=null){//startdate
					Date date = sdf.parse(l[4].toString());
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[5]!=null){//endate
					Date date = sdf.parse(l[5].toString());
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[6]!=null){//pfno
					row.add(new JsonPrimitive(l[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[7]!=null){//tittle
					row.add(new JsonPrimitive(l[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[8]!=null){//esi
					row.add(new JsonPrimitive(l[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[9]!=null){//deptId
					row.add(new JsonPrimitive(l[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[10]!=null){//bank ac
					row.add(new JsonPrimitive(l[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[11]!=null){//pan
					row.add(new JsonPrimitive(l[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[12]!=null){//action type
					row.add(new JsonPrimitive(l[12].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[13]!=null){//position
					row.add(new JsonPrimitive(l[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[14]!=null){//desig
					row.add(new JsonPrimitive(l[14].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				if(l[15]!=null){//bank branch
					row.add(new JsonPrimitive(l[15].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[16]!=null){//ifsc
					row.add(new JsonPrimitive(l[16].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[17]!=null){//date join
					Date date = sdf.parse(l[17].toString());
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[18]!=null){//emp type
					row.add(new JsonPrimitive(l[18].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[19]!=null){//date con
					Date date = sdf.parse(l[19].toString());
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[20]!=null){//emp status
					row.add(new JsonPrimitive(l[20].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[21]!=null){//mail
					row.add(new JsonPrimitive(l[21].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				byte[] clinicalImage;
				if(l[22]!=null){
					clinicalImage=Base64.encodeBase64((byte[]) l[22]);
					row.add(new JsonPrimitive(new String(clinicalImage)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[23]!=null){//company id
					row.add(new JsonPrimitive(l[23].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String reportManger="",firstName="";
				EmployeeProfDetailsTbl epdt = (EmployeeProfDetailsTbl)util.getObject("EmployeeProfDetailsTbl", "employeeId", l[0].toString(), 0, 0l);
				if(epdt!=null && epdt.getEmployeeProfDetailsTblByRM()!=null && epdt.getEmployeeProfDetailsTblByRM().getEmployeeId()!=null){
					reportManger = epdt.getEmployeeProfDetailsTblByRM().getEmployeeId();
				}
				if(epdt!=null && epdt.getEmployeeProfDetailsTblByRM()!=null && epdt.getEmployeeProfDetailsTblByRM().getFirstName()!=null){
					firstName = epdt.getEmployeeProfDetailsTblByRM().getFirstName();
				}
				if(firstName!=null){//report manager
					row.add(new JsonPrimitive(firstName));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[24]!=null){// dor
					Date date = sdf.parse(l[24].toString());
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[25]!=null){// date of Increment
					Date date = sdf.parse(l[25].toString());
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[26]!=null){// UAN
					row.add(new JsonPrimitive(l[26].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(reportManger!=null){// UAN
					row.add(new JsonPrimitive(reportManger));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 									= 	response.getWriter();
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
		/**
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return patients list
		 * @throws Exception
		 */
		public ActionForward savePersonalDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			boolean check               =   true ;
			boolean depends             =   false;
			Calendar cal 				=	Calendar.getInstance();
			Date date					=	new Date();  
			EmployeePersonalDetailsTbl  pers	=  new EmployeePersonalDetailsTbl();
			EmployeeFamilyMemberDependentsTbl empfamily = null;
			MasterGenderTbl gender			=	new MasterGenderTbl();
			MasterBloodGroupTbl bloodgrp	= 	new MasterBloodGroupTbl();
			MasterCountryTbl country		=	new MasterCountryTbl();
			MasterStateTbl state			=	new MasterStateTbl();
			MasterNationalityTbl nation		=	new MasterNationalityTbl();
			MasterReligionTbl religion		=	new MasterReligionTbl();
			MasterRelationTbl relation		=	null;
			
			int totRows                     =   0;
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
				     	//Personnel Data
				if(request.getParameter("perempName")!=null && !request.getParameter("perempName").equalsIgnoreCase("")){
					 check			=	dao.checkRecordAvailability1(request.getParameter("perempName"));
				}
				if(check){
				    
				        if (request.getParameter("familyMemberDtsTblLength") !=null && !request.getParameter("familyMemberDtsTblLength").equals("")) {
					        totRows 								= 	Integer.parseInt(request.getParameter("familyMemberDtsTblLength"));
								
				        }
			            if(request.getParameter("perempId")!=null && !request.getParameter("perempId").equalsIgnoreCase("")){
			            	EmployeeProfDetailsTbl  empprof  =  new EmployeeProfDetailsTbl();
			            	empprof.setEmployeeId(request.getParameter("perempId"));
			            	pers.setEmployeeProfDetailsTbl(empprof);
				        }
						if(request.getParameter("perempName")!=null && !request.getParameter("perempName").equalsIgnoreCase("")){
							pers.setEmpName(request.getParameter("perempName"));
						}
						if(request.getParameter("gender")!=null && !request.getParameter("gender").equalsIgnoreCase("")){
							gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
							pers.setMasterGenderTbl(gender);
						}
						if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equalsIgnoreCase("")){
							bloodgrp.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
							pers.setMasterBloodGroupTbl(bloodgrp);
						}
						Date converteddate      = 	null;
						if(request.getParameter("birthDate")!=null && !request.getParameter("birthDate").equals("")){
							converteddate		=	util.convertStringToDateFormat(request.getParameter("birthDate"));
							pers.setBirthDate(converteddate);
						}else{
							pers.setBirthDate(null);
						}
						if(request.getParameter("maritalStatus")!=null && !request.getParameter("maritalStatus").equalsIgnoreCase("")){
							pers.setMartialStatus(request.getParameter("maritalStatus"));
						}
						if(request.getParameter("birthplace")!=null && !request.getParameter("birthplace").equalsIgnoreCase("")){
							pers.setBirthPlace(request.getParameter("birthplace"));
						}
						if(request.getParameter("since")!=null && !request.getParameter("since").equals("")){
							converteddate		=	util.convertStringToDateFormat(request.getParameter("since"));
							pers.setSince(converteddate);
						}else{
							pers.setSince(null);
						}
						if(request.getParameter("countryofbirth")!=null && !request.getParameter("countryofbirth").equals("")){
							country.setCountryId(Integer.parseInt(request.getParameter("countryofbirth")));
							pers.setMasterCountryTbl(country);
						}
						if(request.getParameter("state")!=null && !request.getParameter("state").equals("")){
							state.setStateId(Integer.parseInt(request.getParameter("state")));
							pers.setMasterStateTbl(state);
						}
						if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
							religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
							pers.setMasterReligionTbl(religion);
						}
						if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
							nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
							pers.setMasterNationalityTbl(nation);
						}
						//Additional Details
						if(request.getParameter("actualDateofBirth")!=null && !request.getParameter("actualDateofBirth").equals("")){
							converteddate		=	util.convertStringToDateFormat(request.getParameter("actualDateofBirth"));
							pers.setActualDateOfBirth(converteddate);
						}else{
							pers.setActualDateOfBirth(null);
						}
						if(request.getParameter("identificationMark")!=null && !request.getParameter("identificationMark").equalsIgnoreCase("")){
							pers.setIdentificationMark(request.getParameter("identificationMark"));
						}
						if(request.getParameter("physicalInfirmity")!=null && !request.getParameter("physicalInfirmity").equalsIgnoreCase("")){
							pers.setPhysicalInfirmity(request.getParameter("physicalInfirmity"));
						}
						
						
						//Health Details
						if(request.getParameter("examinationDate")!=null && !request.getParameter("examinationDate").equals("")){
							converteddate		=	util.convertStringToDateFormat(request.getParameter("examinationDate"));
							pers.setExaminationDate(converteddate);
						}else{
							pers.setExaminationDate(null);
						}
						if(request.getParameter("results")!=null && !request.getParameter("results").equalsIgnoreCase("")){
							pers.setResults(request.getParameter("results"));
						}
						if(request.getParameter("lastExamination")!=null && !request.getParameter("lastExamination").equals("")){
							converteddate		=	util.convertStringToDateFormat(request.getParameter("lastExamination"));
							pers.setLastExamination(converteddate);
						}else{
							pers.setLastExamination(null);
						}
						if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equalsIgnoreCase("")){
							pers.setDiagnosis(request.getParameter("diagnosis"));
						}
						if(request.getParameter("height")!=null && !request.getParameter("height").equalsIgnoreCase("")){
							pers.setHeight(Double.parseDouble(request.getParameter("height")));
						}
						if(request.getParameter("weight")!=null && !request.getParameter("weight").equalsIgnoreCase("")){
							pers.setWeight(Double.parseDouble(request.getParameter("weight")));
						}
						if(request.getParameter("waist")!=null && !request.getParameter("waist").equalsIgnoreCase("")){
							pers.setWaist(Double.parseDouble(request.getParameter("waist")));
						}
						if(request.getParameter("eyeSight")!=null && !request.getParameter("eyeSight").equalsIgnoreCase("")){
							pers.setEyeSight(Double.parseDouble(request.getParameter("eyeSight")));
						}
						if(request.getParameter("thoracicInh")!=null && !request.getParameter("thoracicInh").equalsIgnoreCase("")){
							
							pers.setThoracicCircumInh(request.getParameter("thoracicInh"));
						}
						if(request.getParameter("thoracicExh")!=null && !request.getParameter("thoracicExh").equalsIgnoreCase("")){
							pers.setThoracicCircumExh(request.getParameter("thoracicExh"));
						}
						if(request.getParameter("physConstitution")!=null && !request.getParameter("physConstitution").equalsIgnoreCase("")){
							pers.setPhysicalConstitution(request.getParameter("physConstitution"));
						}
						if(request.getParameter("nutrition")!=null && !request.getParameter("nutrition").equalsIgnoreCase("")){
							pers.setNutrition(request.getParameter("nutrition"));
						}
						if(request.getParameter("sensitization")!=null && !request.getParameter("sensitization").equalsIgnoreCase("")){
							pers.setSensitization(request.getParameter("sensitization"));
						}
						if(request.getParameter("influenzaVaccinat")!=null && !request.getParameter("influenzaVaccinat").equalsIgnoreCase("")){
							pers.setInfluenzaVaccinat(request.getParameter("influenzaVaccinat"));
						}
						if(request.getParameter("tetanusVaccination")!=null && !request.getParameter("tetanusVaccination").equalsIgnoreCase("")){
							pers.setTetanusVaccination(request.getParameter("tetanusVaccination"));
						}
						if(request.getParameter("otherVaccinations")!=null && !request.getParameter("otherVaccinations").equalsIgnoreCase("")){
							pers.setOtherVaccinations(request.getParameter("otherVaccinations"));
						}
						if(request.getParameter("stateOfHealth")!=null && !request.getParameter("stateOfHealth").equalsIgnoreCase("")){
							pers.setStateOfHealth(request.getParameter("stateOfHealth"));
						}
						if(request.getParameter("workCapacity")!=null && !request.getParameter("workCapacity").equalsIgnoreCase("")){
							pers.setWorkCapacity(request.getParameter("workCapacity"));
						}
						if(request.getParameter("medicalPathology")!=null && !request.getParameter("medicalPathology").equalsIgnoreCase("")){
							pers.setMedicalPathology(request.getParameter("medicalPathology"));
						}
						if(request.getParameter("surgicalPathology")!=null && !request.getParameter("surgicalPathology").equalsIgnoreCase("")){
							pers.setSurgicalPathology(request.getParameter("surgicalPathology"));
						}
						pers.setGeneratedBy(genBy);
						pers.setGeneratedDate(date);
						pers.setGeneratedTime(cal.getTime());
						boolean flag = util.save(pers);
						
						//Family members / Dependents
						if(totRows>0){
							for(int i=1;i<=totRows;i++){
								empfamily= new EmployeeFamilyMemberDependentsTbl();
								
								
								if(request.getParameter("familyMember"+i)!=null && !request.getParameter("familyMember"+i).equalsIgnoreCase("")){
									relation	= new MasterRelationTbl();
									relation.setRelationId(Integer.parseInt(request.getParameter("familyMember"+i)));
									
									empfamily.setMasterRelationTbl(relation);
									
								}
								if(pers.getEmployeePersonalId()!=0){
									EmployeePersonalDetailsTbl  per	=  new EmployeePersonalDetailsTbl();
									per.setEmployeePersonalId(pers.getEmployeePersonalId());
									empfamily.setEmployeePersonalDetailsTbl(per);
								}
								if(request.getParameter("familyMemberName"+i)!=null && !request.getParameter("familyMemberName"+i).equalsIgnoreCase("")){
									
									empfamily.setFamilyMemberName(request.getParameter("familyMemberName"+i));
									
								}
								if(request.getParameter("famgender"+i)!=null && !request.getParameter("famgender"+i).equalsIgnoreCase("")){
									gender.setGenderId(Integer.parseInt(request.getParameter("famgender"+i)));
									empfamily.setMasterGenderTbl(gender);
								}
								if(request.getParameter("dOB"+i)!=null && !request.getParameter("dOB"+i).equalsIgnoreCase("")){
									
									converteddate		=	util.convertStringToDateFormat(request.getParameter("dOB"+i));
									empfamily.setDob(converteddate);
								}else{
									empfamily.setDob(null);
								}
								
								if(request.getParameter("perbloodGroup"+i)!=null && !request.getParameter("perbloodGroup"+i).equalsIgnoreCase("")){
									
									bloodgrp.setBloodGroupId(Integer.parseInt(request.getParameter("perbloodGroup"+i)));
									empfamily.setMasterBloodGroupTbl(bloodgrp);
									
								}
								empfamily.setGeneratedBy(genBy);
								empfamily.setGeneratedDate(date);
								empfamily.setGeneratedTime(cal.getTime());
								
								depends = util.save(empfamily);
								
							}
							
						} 
				
				       if(flag && depends){
					        request.setAttribute("status", "Employee Personal Details Created Successfully ");
				         }
				} else{
				           request.setAttribute("status", "Employee Id Already Created ");	  
				          }
			 }catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
			return mapping.findForward("success");
		}
   
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward saveQualificationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		try {
			EmployeeQualDetailsTbl qual = 	(EmployeeQualDetailsTbl) form;
			MasterHrEducationTypeTbl eduType	=	null;
			String genBy				=	user.getUserName()+"-";
			int tableLength				=	0;
			EmployeeProfDetailsTbl	prof=	null;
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
			if(request.getParameter("quaEmpId")!=null && !request.getParameter("quaEmpId").equalsIgnoreCase("")){
				prof	=	new EmployeeProfDetailsTbl();
				prof.setEmployeeId(request.getParameter("quaEmpId"));
				qual.setMasterEmpProfDtsTbl(prof);
			}
			if(request.getParameter("quaEmpName")!=null && !request.getParameter("quaEmpName").equalsIgnoreCase("")){
				qual.setEmployeeName(request.getParameter("quaEmpName"));
			}
			if(request.getParameter("qualificationDtsTblLength")!=null && !request.getParameter("qualificationDtsTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("qualificationDtsTblLength"));
				HashMap myFiles 			=	(HashMap) qual.getUploads();
				
								
				for(int i=0; i<=tableLength; i++) {
					
					
					if(request.getParameter("quaEduType"+i)!=null && !request.getParameter("quaEduType"+i).equals("")){
						eduType	=	new MasterHrEducationTypeTbl();
						eduType.setEduId(Long.parseLong(request.getParameter("quaEduType"+i)));
					}
					qual.setMasterHrEduTypeTbl(eduType);
					if(request.getParameter("quaFromDate"+i)!=null && !request.getParameter("quaFromDate"+i).equals("")){
						SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
						String fromDate=request.getParameter("quaFromDate"+i);
						qual.setFromDate(mfgDateFmt.parse(fromDate));
					}
					if(request.getParameter("quaToDate"+i)!=null && !request.getParameter("quaToDate"+i).equals("")){
						SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
						String toDate=request.getParameter("quaToDate"+i);
						qual.setToDate(mfgDateFmt.parse(toDate));
					}
					if(request.getParameter("quaInstOrColleg"+i)!=null && !request.getParameter("quaInstOrColleg"+i).equals("")){
						qual.setCollegeName(request.getParameter("quaInstOrColleg"+i));
					}
					if(request.getParameter("quaCertificate"+i)!=null && !request.getParameter("quaCertificate"+i).equals("")){
						qual.setCertificate(request.getParameter("quaCertificate"+i));
					}
					if(request.getParameter("quaPercOrGrade"+i)!=null && !request.getParameter("quaPercOrGrade"+i).equals("")){
						qual.setPercentageGrade(request.getParameter("quaPercOrGrade"+i));
					}
					if(myFiles.get(String.valueOf(i))!= null) {
            			FormFile myImgFile =	(FormFile)myFiles.get(String.valueOf(i));
            			if(myImgFile.getFileData().length != 0) {
            				String uploadFileName 			= 	myImgFile.getFileName();
            				qual.setImagePath(uploadFileName);
            				qual.setQualUploadFiles(myImgFile.getFileData());
            			}else{
            				qual.setImagePath("");
            				qual.setQualUploadFiles(null);
            			}
            		}
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					qual.setGeneratedBy(genBy);
					qual.setGeneratedDate(resultdate);
					qual.setGeneratedTime(resultdate);
					boolean flag = util.save(qual);
			        if(flag){
				      request.setAttribute("status", "Qualification Details Saved Successfully ");
			        }else{
			           request.setAttribute("status", "Failed To Save Qualification Details ");
			        }
				}
				
				
				qual.getUploads().clear();
				myFiles.clear();
				
				
			}
	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	public ActionForward searchQualificationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			EmployeeQualDetailsTbl qual = 	(EmployeeQualDetailsTbl) form;
			HashMap myFiles 			=	(HashMap) qual.getUploads();
        	
		    String empId						=	"";
		    String empName						=	request.getParameter("quaEmpName");
		    ArrayList<EmployeeQualDetailsTbl> list	=	   new ArrayList<EmployeeQualDetailsTbl>();
		    if(request.getParameter("quaEmpId")!=null && !request.getParameter("quaEmpId").equals("")){
		    	empId	=	request.getParameter("quaEmpId");
		    }
		    list	=	dao.getQualificationDts(empId);
		    if(list.size()<=0){
		      request.setAttribute("status", "No Record Found ");
	        }
		    
			request.setAttribute("QualDtsList",list);
			request.setAttribute("quaEmpId", empId);
			request.setAttribute("empName", empName);
			request.setAttribute("buttonText","Update");
			
			qual.getUploads().clear();
			myFiles.clear();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward searchPersonalDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String empId						=	"";
			EmployeePersonalDetailsTbl empperBean	=	null;
			ArrayList<EmployeeFamilyMemberDependentsTbl> list					=	   new ArrayList<EmployeeFamilyMemberDependentsTbl>();
		 	if(request.getParameter("perempId")!=null && !request.getParameter("perempId").equals("")){
		 		
		    	empId	=	request.getParameter("perempId");
		    }
		 	empperBean 									= 	(EmployeePersonalDetailsTbl)util.getObjectWithTwoConditions("EmployeePersonalDetailsTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");
		    
		    if(empperBean!=null){
		    	list	=	dao.getPersonalDts(empId);
			    
				request.setAttribute("empperBean",empperBean);
				request.setAttribute("perempId", empId);
				request.setAttribute("PerDtsList",list);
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward updateQualificationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		int tableLength				=	0;
		EmployeeQualDetailsTbl qual 		= (EmployeeQualDetailsTbl) form;
		MasterHrEducationTypeTbl eduType	=	null;
		EmployeeProfDetailsTbl	prof=	null;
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
			
			if(request.getParameter("qualificationDtsTblLength")!=null && !request.getParameter("qualificationDtsTblLength").equals("")){
				HashMap myFiles 			=	(HashMap) qual.getUploads();
            	
				tableLength = Integer.parseInt(request.getParameter("qualificationDtsTblLength"));
				
					
				for(int i=0; i<=tableLength; i++) {
					if(myFiles.get(String.valueOf(i))!= null){
						FormFile myImgFile1 =	(FormFile)myFiles.get(String.valueOf(i));
					if(request.getParameter("employeeQualId"+i)!=null && !request.getParameter("employeeQualId"+i).equals("")){
						qual 	= (EmployeeQualDetailsTbl)util.getObjectWithTwoConditions("EmployeeQualDetailsTbl", "employeeQualId", request.getParameter("employeeQualId"+i), "", "");
					}else{
						qual	= new EmployeeQualDetailsTbl();
					}
					if(request.getParameter("quaEmpId")!=null && !request.getParameter("quaEmpId").equalsIgnoreCase("")){
						prof	=	new EmployeeProfDetailsTbl();
						prof.setEmployeeId(request.getParameter("quaEmpId"));
					}
					qual.setMasterEmpProfDtsTbl(prof);
					if(request.getParameter("quaEmpName")!=null && !request.getParameter("quaEmpName").equalsIgnoreCase("")){
						qual.setEmployeeName(request.getParameter("quaEmpName"));
					}
					
					
					if(request.getParameter("quaEduType"+i)!=null && !request.getParameter("quaEduType"+i).equals("")){
						eduType	=	new MasterHrEducationTypeTbl();
						eduType.setEduId(Long.parseLong(request.getParameter("quaEduType"+i)));
					}
					qual.setMasterHrEduTypeTbl(eduType);
					if(request.getParameter("quaFromDate"+i)!=null && !request.getParameter("quaFromDate"+i).equals("")){
						SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
						String fromDate=request.getParameter("quaFromDate"+i);
						qual.setFromDate(mfgDateFmt.parse(fromDate));
					}
					if(request.getParameter("quaToDate"+i)!=null && !request.getParameter("quaToDate"+i).equals("")){
						SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
						String toDate=request.getParameter("quaToDate"+i);
						qual.setToDate(mfgDateFmt.parse(toDate));
					}
					if(request.getParameter("quaInstOrColleg"+i)!=null && !request.getParameter("quaInstOrColleg"+i).equals("")){
						qual.setCollegeName(request.getParameter("quaInstOrColleg"+i));
					}
					if(request.getParameter("quaCertificate"+i)!=null && !request.getParameter("quaCertificate"+i).equals("")){
						qual.setCertificate(request.getParameter("quaCertificate"+i));
					}
					if(request.getParameter("quaPercOrGrade"+i)!=null && !request.getParameter("quaPercOrGrade"+i).equals("")){
						qual.setPercentageGrade(request.getParameter("quaPercOrGrade"+i));
					}
					if(myImgFile1.getFileData().length != 0) {
						if(myFiles.get(String.valueOf(i))!= null) {
	            			FormFile myImgFile =	(FormFile)myFiles.get(String.valueOf(i));
	            			if(myImgFile.getFileData().length != 0) {
	            				String uploadFileName 			= 	myImgFile.getFileName();
	            				qual.setImagePath(uploadFileName);
	            				qual.setQualUploadFiles(myImgFile.getFileData());
	            			}else{
	            				qual.setImagePath("");
	            				qual.setQualUploadFiles(null);
	            			}
	            		}
            		}
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					qual.setGeneratedBy(genBy);
					qual.setGeneratedDate(resultdate);
					qual.setGeneratedTime(resultdate);
					boolean flag = util.update(qual);
			        if(flag){
				      request.setAttribute("status", "Qualification Details Updated Successfully ");
			        }else{
			           request.setAttribute("status", "Failed To Update Qualification Details ");
			        }
				}
			}
				qual.getUploads().clear();
				myFiles.clear();
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward saveContactDetails(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Date date                   =   new Date();
		Calendar cal 				=	Calendar.getInstance();
		boolean check               =   true;
		MasterDistrictTbl     mstrDisttbl = new MasterDistrictTbl();
		MasterStateTbl mstrStateTbl       = new MasterStateTbl();
		MasterCountryTbl mstrCntryTbl     = new MasterCountryTbl();
		EmployeeContactDetailsTbl  contDtls =  new EmployeeContactDetailsTbl();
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
			
			if(request.getParameter("contEmpId")!=null && !request.getParameter("contEmpId").equals("")){
				 check			=	dao.checkRecordAvailabilityForContact(request.getParameter("contEmpId"));
				 
			}
			if(check) {
			if(request.getParameter("contEmpId")!=null && !request.getParameter("contEmpId").equalsIgnoreCase("")) {
				   EmployeeProfDetailsTbl  empprof = new EmployeeProfDetailsTbl();
				   empprof.setEmployeeId(request.getParameter("contEmpId"));
				   contDtls.setEmployeeProfDetailsTbl(empprof);
				}  if(request.getParameter("contEmpName")!=null && !request.getParameter("contEmpName").equalsIgnoreCase("")) {
					contDtls.setEmployeeName(request.getParameter("contEmpName"));
				} if(request.getParameter("houseNo")!=null && !request.getParameter("houseNo").equalsIgnoreCase("")) {
					contDtls.setHouseNo(request.getParameter("houseNo"));
				} if(request.getParameter("street")!=null && !request.getParameter("street").equalsIgnoreCase("")) {
					contDtls.setStreet(request.getParameter("street"));
				} if(request.getParameter("pinCode")!=null && !request.getParameter("pinCode").equalsIgnoreCase("")) {
					contDtls.setPincode(request.getParameter("pinCode"));
				} if(request.getParameter("city")!=null && !request.getParameter("city").equalsIgnoreCase("")) {
					
					contDtls.setCity(request.getParameter("city"));
				} if(request.getParameter("district")!=null && !request.getParameter("district").equalsIgnoreCase("")) {
					mstrDisttbl.setDistrictId(Integer.parseInt(request.getParameter("district")));
					contDtls.setMasterDistrictTbl(mstrDisttbl);
				} if(request.getParameter("state1")!=null && !request.getParameter("state1").equalsIgnoreCase("")) {
					mstrStateTbl.setStateId(Integer.parseInt(request.getParameter("state1")));
					contDtls.setMasterStateTbl(mstrStateTbl);
				} if(request.getParameter("country")!=null && !request.getParameter("country").equalsIgnoreCase("")) {
					mstrCntryTbl.setCountryId(Integer.parseInt(request.getParameter("country")));
					contDtls.setMasterCountryTbl(mstrCntryTbl);
				} if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equalsIgnoreCase("")) {
					contDtls.setPrimaryNo(Long.parseLong(request.getParameter("mobile")));
				} if(request.getParameter("secContactNo")!=null && !request.getParameter("secContactNo").equalsIgnoreCase("")) {
					contDtls.setSecoundryNo(Long.parseLong(request.getParameter("secContactNo")));
				} if(request.getParameter("mailAddress")!=null && !request.getParameter("mailAddress").equalsIgnoreCase("")) {
					contDtls.setMailId(request.getParameter("mailAddress"));
				}  if(request.getParameter("emgContactName")!=null && !request.getParameter("emgContactName").equalsIgnoreCase("")) {
					contDtls.setEmergencyName(request.getParameter("emgContactName"));
				}  if(request.getParameter("drivingLicense")!=null && !request.getParameter("drivingLicense").equalsIgnoreCase("")) {
					contDtls.setDrivinglicense(request.getParameter("drivingLicense"));
				}  if(request.getParameter("aadharNo")!=null && !request.getParameter("aadharNo").equalsIgnoreCase("")) {
					contDtls.setAadharNo(Long.parseLong(request.getParameter("aadharNo")));
				}  if(request.getParameter("passPort")!=null && !request.getParameter("passPort").equalsIgnoreCase("")) {
					contDtls.setPassportNo(request.getParameter("passPort"));
				}  if(request.getParameter("emergencyNo")!=null && !request.getParameter("emergencyNo").equalsIgnoreCase("")) {
					contDtls.setEmergencyNo(Long.parseLong(request.getParameter("emergencyNo")));
				} if(request.getParameter("tempHouseNo")!=null && !request.getParameter("tempHouseNo").equalsIgnoreCase("")) {
					contDtls.setTempHouseNo(request.getParameter("tempHouseNo"));
				} if(request.getParameter("tempStreet")!=null && !request.getParameter("tempStreet").equalsIgnoreCase("")) {
					contDtls.setTempStreet(request.getParameter("tempStreet"));
				} if(request.getParameter("tempCity")!=null && !request.getParameter("tempCity").equalsIgnoreCase("")) {
					contDtls.setTempCity(request.getParameter("tempCity"));
				} if(request.getParameter("tempDistrict")!=null && !request.getParameter("tempDistrict").equalsIgnoreCase("")) {
					contDtls.setTempDistrict(request.getParameter("tempDistrict"));
				} if(request.getParameter("tempState")!=null && !request.getParameter("tempState").equalsIgnoreCase("")) {
					contDtls.setTempState(request.getParameter("tempState"));
				} if(request.getParameter("tempCountry")!=null && !request.getParameter("tempCountry").equalsIgnoreCase("")) {
					contDtls.setTempCountry(request.getParameter("tempCountry"));
				} if(request.getParameter("tempPincode")!=null && !request.getParameter("tempPincode").equalsIgnoreCase("")) {
					contDtls.setTempPincode(request.getParameter("tempPincode"));
				}
			
				contDtls.setGeneratedBy(genBy);
				contDtls.setGeneratedDate(date);
				contDtls.setGeneratedTime(cal.getTime());
				boolean flag = util.save(contDtls);
		        if(flag){
			      request.setAttribute("status", "Contact Details Created Successfully ");
		        }
		     } else{
		           request.setAttribute("status", "Employee Contact Details Already Exists");	  
	            }	       
			} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
		return mapping.findForward("success");
	}

	public ActionForward saveDutyRoaster(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean check               =   true ; 		
		DutyRoasterTbl  dutyRoaster =  new DutyRoasterTbl();	
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		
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
			if(request.getParameter("dutyEmpId")!=null && !request.getParameter("dutyEmpId").equals("")){
				 check			=	dao.checkRecordAvailabilityForDuty(request.getParameter("dutyEmpId"));
			}
			if(check) {
			if(request.getParameter("dutyEmpId")!=null && !request.getParameter("dutyEmpId").equalsIgnoreCase("")) {
				EmployeeProfDetailsTbl  empprof = new EmployeeProfDetailsTbl();
				empprof.setEmployeeId(request.getParameter("dutyEmpId"));
				dutyRoaster.setEmployeeProfDetailsTbl(empprof);
			} if(request.getParameter("dutyEmpName")!=null && !request.getParameter("dutyEmpName").equalsIgnoreCase("")) {
				dutyRoaster.setEmployeeName(request.getParameter("dutyEmpName"));
			} if(request.getParameter("dutyStartDt")!=null && !request.getParameter("dutyStartDt").equalsIgnoreCase("")){
				dutyRoaster.setStartDate(util.convertStringToDateFormat(request.getParameter("dutyStartDt")));
			} if(request.getParameter("dutyEndDt")!=null && !request.getParameter("dutyEndDt").equalsIgnoreCase("")){
				dutyRoaster.setEndDate(util.convertStringToDateFormat(request.getParameter("dutyEndDt")));
			} if(request.getParameter("department")!=null && !request.getParameter("department").equalsIgnoreCase("")) {
				dutyRoaster.setDepartment(request.getParameter("department"));
			} if(request.getParameter("roaster")!=null && !request.getParameter("roaster").equalsIgnoreCase("")) {
				dutyRoaster.setRoaster(request.getParameter("roaster"));
			} 
			dutyRoaster.setGeneratedBy(genBy);
			dutyRoaster.setGeneratedDate(date);
			dutyRoaster.setGeneratedTime(cal.getTime());
			boolean flag = util.save(dutyRoaster);
	        if(flag){
		      request.setAttribute("status", "Duty Roaster Created Successfully");
	        }
	        } else{
	           request.setAttribute("status", "Employee Duty Roaster Already Exists");	  
	        }
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		
	return mapping.findForward("success");
	}
	
	public ActionForward getContDetailsOfEmp(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		try {
			 	String empId						=	"";
			 	EmployeeContactDetailsTbl empContactBean	=	null;
			 	if(request.getParameter("contEmpId")!=null && !request.getParameter("contEmpId").equals("")){
			 		
			    	empId	=	request.getParameter("contEmpId");
			    }
			    empContactBean 	= 	(EmployeeContactDetailsTbl)util.getObjectWithTwoConditions("EmployeeContactDetailsTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
			    if(empContactBean!=null){
					request.setAttribute("empContactBean",empContactBean);
					request.setAttribute("contEmpId", empId);
				}else{
					request.setAttribute("status","No record found");				
				}
				
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward getDutyDetails(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		try {
			    String empId						=	"";
			 	DutyRoasterTbl empDutyBean	=	null;
			 	if(request.getParameter("dutyEmpId")!=null && !request.getParameter("dutyEmpId").equals("")){
			    	empId	=	request.getParameter("dutyEmpId");
			    }
			 	empDutyBean 									= 	(DutyRoasterTbl)util.getObjectWithTwoConditions("DutyRoasterTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");
			   
			    if(empDutyBean!=null){
					request.setAttribute("empDutyBean",empDutyBean);
					request.setAttribute("dutyEmpId", empId);
				}else{
					request.setAttribute("status","No record found");				
				}
				
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	
	public ActionForward updateDutyRoaster(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";			
		Calendar cal 				=	Calendar.getInstance();
		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-mm-dd");
		Date date					=	new Date();  		
		DutyRoasterTbl  empUpdtDutyRoasterDtls =   null;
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
			    if(request.getParameter("roasterId")!=null && !request.getParameter("roasterId").equals("")){			    	
			    	empUpdtDutyRoasterDtls 	= (DutyRoasterTbl)util.getObjectWithTwoConditions("DutyRoasterTbl", "roasterId", request.getParameter("roasterId"), "", "");   
			    }
			    if(request.getParameter("dutyEmpName")!=null && !request.getParameter("dutyEmpName").equals("")) {
			    	empUpdtDutyRoasterDtls.setEmployeeName(request.getParameter("dutyEmpName").trim());	    	
				}			    
			    if(request.getParameter("dutyStartDt")!=null && !request.getParameter("dutyStartDt").equals("")) {
					empUpdtDutyRoasterDtls.setStartDate(sdf.parse(request.getParameter("dutyStartDt")));
				}
			    if(request.getParameter("dutyEndDt")!=null && !request.getParameter("dutyEndDt").equals("")) {
					empUpdtDutyRoasterDtls.setEndDate(sdf.parse(request.getParameter("dutyEndDt")));					
				}
			    if(request.getParameter("department1")!=null && !request.getParameter("department1").equals("")) {
					empUpdtDutyRoasterDtls.setDepartment(request.getParameter("department1"));
				} 
				
				empUpdtDutyRoasterDtls.setUpdatedBy(genBy);
				empUpdtDutyRoasterDtls.setUpdatedDate(date);
				empUpdtDutyRoasterDtls.setUpdatedTime(cal.getTime());
					boolean flag = util.update(empUpdtDutyRoasterDtls);
				        if(flag){
					       request.setAttribute("status", "Duty Roaster Details Updated Successfully ");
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
	

	public ActionForward saveExperienceDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		int tableLength				=	0;
		EmployeeExpDetailsTbl exp = 	(EmployeeExpDetailsTbl) form;
		EmployeeProfDetailsTbl	prof=	null;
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
			if(request.getParameter("expEmpId")!=null && !request.getParameter("expEmpId").equalsIgnoreCase("")){
				prof	=	new EmployeeProfDetailsTbl();
				prof.setEmployeeId(request.getParameter("expEmpId"));
				exp.setMasterEmpProfDtsTbl(prof);
			}
			if(request.getParameter("expEmpName")!=null && !request.getParameter("expEmpName").equalsIgnoreCase("")){
				exp.setEmployeeName(request.getParameter("expEmpName"));
			}
			if(request.getParameter("expDtsTblLength")!=null && !request.getParameter("expDtsTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("expDtsTblLength"));
				HashMap myFiles 			=	(HashMap) exp.getUploads();
								
				for(int i=0; i<=tableLength; i++) {
					
					
					if(request.getParameter("expIndustry"+i)!=null && !request.getParameter("expIndustry"+i).equals("")){
						exp.setIndustryName(request.getParameter("expIndustry"+i));
					}
					if(request.getParameter("expEmployer"+i)!=null && !request.getParameter("expEmployer"+i).equals("")){
						exp.setEmployer(request.getParameter("expEmployer"+i));
					}
					if(request.getParameter("expFromDate"+i)!=null && !request.getParameter("expFromDate"+i).equals("")){
						SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
						String fromDate=request.getParameter("expFromDate"+i);
						exp.setFromDate(mfgDateFmt.parse(fromDate));
					}
					if(request.getParameter("expToDate"+i)!=null && !request.getParameter("expToDate"+i).equals("")){
						SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
						String toDate=request.getParameter("expToDate"+i);
						exp.setToDate(mfgDateFmt.parse(toDate));
					}					
					if(request.getParameter("expJobOrPost"+i)!=null && !request.getParameter("expJobOrPost"+i).equals("")){
						exp.setJobPost(request.getParameter("expJobOrPost"+i));
					}
					if(request.getParameter("expTempOrPermanent"+i)!=null && !request.getParameter("expTempOrPermanent"+i).equals("")){
						exp.setTempPermanent(request.getParameter("expTempOrPermanent"+i));
					}
					if(myFiles.get(String.valueOf(i))!= null) {
            			FormFile myImgFile =	(FormFile)myFiles.get(String.valueOf(i));
						if(myImgFile.getFileData().length != 0) {
							String uploadFileName 			= 	myImgFile.getFileName();
							exp.setImagePath(uploadFileName);
							exp.setExpUploadFiles(myImgFile.getFileData());
						}else{
							exp.setImagePath("");
							exp.setExpUploadFiles(null);
						}
					}
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					exp.setGeneratedBy(genBy);
					exp.setGeneratedDate(resultdate);
					exp.setGeneratedTime(resultdate);
					boolean flag = util.save(exp);
			        if(flag){
				      request.setAttribute("status", "Experience Details Saved Successfully ");
			        }else{
			           request.setAttribute("status", "Failed To Save Experience Details ");
			        }
				}
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	public ActionForward searchExperienceDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			EmployeeExpDetailsTbl qual = 	(EmployeeExpDetailsTbl) form;
			HashMap myFiles 			=	(HashMap) qual.getUploads();
        	
		    String expEmpId						=	"";
		    String expEmpName					=	request.getParameter("expEmpName");
		    ArrayList<EmployeeExpDetailsTbl> list					=	   new ArrayList<EmployeeExpDetailsTbl>();
		    if(request.getParameter("expEmpId")!=null && !request.getParameter("expEmpId").equals("")){
		    	expEmpId	=	request.getParameter("expEmpId");
		    }
		    list	=	dao.getExperienceDts(expEmpId);
		    if(list.size()<=0){
		      request.setAttribute("status", "No Record Found ");
	        }
		    
			request.setAttribute("ExpDtsList",list);
			request.setAttribute("expEmpId", expEmpId);
			request.setAttribute("expEmpName", expEmpName);
			request.setAttribute("buttonText","Update");
			
			qual.getUploads().clear();
			myFiles.clear();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward updateExperienceDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		int tableLength				=	0;
		EmployeeExpDetailsTbl exp = 	(EmployeeExpDetailsTbl) form;
		EmployeeProfDetailsTbl	prof=	null;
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
			if(request.getParameter("expDtsTblLength")!=null && !request.getParameter("expDtsTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("expDtsTblLength"));
				HashMap myFiles 			=	(HashMap) exp.getUploads();
								
				for(int i=0; i<=tableLength; i++) {
					if(myFiles.get(String.valueOf(i))!= null){
						FormFile myImgFile1 =	(FormFile)myFiles.get(String.valueOf(i));
							if(request.getParameter("employeeExpId"+i)!=null && !request.getParameter("employeeExpId"+i).equals("")){
								exp 	= (EmployeeExpDetailsTbl)util.getObjectWithTwoConditions("EmployeeExpDetailsTbl", "employeeExpId", request.getParameter("employeeExpId"+i), "", "");
							}else{
								exp	=	new EmployeeExpDetailsTbl();
							}
							if(request.getParameter("expEmpId")!=null && !request.getParameter("expEmpId").equalsIgnoreCase("")){
								prof	=	new EmployeeProfDetailsTbl();
								prof.setEmployeeId(request.getParameter("expEmpId"));
								exp.setMasterEmpProfDtsTbl(prof);
							}
							if(request.getParameter("expEmpName")!=null && !request.getParameter("expEmpName").equalsIgnoreCase("")){
								exp.setEmployeeName(request.getParameter("expEmpName"));
							}
							
							if(request.getParameter("expIndustry"+i)!=null && !request.getParameter("expIndustry"+i).equals("")){
								exp.setIndustryName(request.getParameter("expIndustry"+i));
							}
							if(request.getParameter("expEmployer"+i)!=null && !request.getParameter("expEmployer"+i).equals("")){
								exp.setEmployer(request.getParameter("expEmployer"+i));
							}
							if(request.getParameter("expFromDate"+i)!=null && !request.getParameter("expFromDate"+i).equals("")){
								SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
								String fromDate=request.getParameter("expFromDate"+i);
								exp.setFromDate(mfgDateFmt.parse(fromDate));
							}
							if(request.getParameter("expToDate"+i)!=null && !request.getParameter("expToDate"+i).equals("")){
								SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
								String toDate=request.getParameter("expToDate"+i);
								exp.setToDate(mfgDateFmt.parse(toDate));
							}					
							if(request.getParameter("expJobOrPost"+i)!=null && !request.getParameter("expJobOrPost"+i).equals("")){
								exp.setJobPost(request.getParameter("expJobOrPost"+i));
							}
							if(request.getParameter("expTempOrPermanent"+i)!=null && !request.getParameter("expTempOrPermanent"+i).equals("")){
								exp.setTempPermanent(request.getParameter("expTempOrPermanent"+i));
							}
							if(myImgFile1.getFileData().length != 0) {
								if(myFiles.get(String.valueOf(i))!= null) {
			            			FormFile myImgFile =	(FormFile)myFiles.get(String.valueOf(i));
									if(myImgFile.getFileData().length != 0) {
										String uploadFileName 			= 	myImgFile.getFileName();
										exp.setImagePath(uploadFileName);
										exp.setExpUploadFiles(myImgFile.getFileData());
									}else{
										exp.setImagePath("");
										exp.setExpUploadFiles(null);
									}
								}
							}
							long serverTime 					=	System.currentTimeMillis(); // Get current server time.
							java.util.Date resultdate 			=	new java.util.Date(serverTime);
							exp.setGeneratedBy(genBy);
							exp.setGeneratedDate(resultdate);
							exp.setGeneratedTime(resultdate);
							boolean flag = util.update(exp);
					        if(flag){
						      request.setAttribute("status", "Experience Details Updated Successfully ");
					        }else{
					           request.setAttribute("status", "Failed To Update Experience Details ");
					        }
            			}
				}
			}	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward updatePersonalDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean depends             =   false;
		Date converteddate      	= 	null;
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmployeePersonalDetailsTbl pers =null;
		EmployeeFamilyMemberDependentsTbl empfamily = null;
		MasterGenderTbl gender			=	new MasterGenderTbl();
		MasterBloodGroupTbl bloodgrp	= 	new MasterBloodGroupTbl();
		MasterCountryTbl country		=	new MasterCountryTbl();
		MasterStateTbl state			=	new MasterStateTbl();
		MasterNationalityTbl nation		=	new MasterNationalityTbl();
		MasterReligionTbl religion		=	new MasterReligionTbl();
		MasterRelationTbl relation		=	null;
		int totRows                     =   0;
		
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
			if(request.getParameter("peremployeeId")!=null && !request.getParameter("peremployeeId").equals("")){
				
			 if(request.getParameter("peremployeeId")!=null && !request.getParameter("peremployeeId").equals("")){
				 pers 	= (EmployeePersonalDetailsTbl)util.getObjectWithTwoConditions("EmployeePersonalDetailsTbl", "employeePersonalId", request.getParameter("peremployeeId"), "", "");
				}else{
					pers	=	new EmployeePersonalDetailsTbl();
				}
			 
			 if(pers!=null){//empName
				 	if(request.getParameter("perempName")!=null && !request.getParameter("perempName").equalsIgnoreCase("")){
				 		pers.setEmpName(request.getParameter("perempName"));
					}
				 	if(request.getParameter("gender")!=null && !request.getParameter("gender").equalsIgnoreCase("")){
				 		gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
						pers.setMasterGenderTbl(gender);
					}//bloodGroup
				 	if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equalsIgnoreCase("")){
						bloodgrp.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
						pers.setMasterBloodGroupTbl(bloodgrp);
					}//birthDate
				 	
					if(request.getParameter("birthDate")!=null && !request.getParameter("birthDate").equals("")){
						converteddate		=	util.convertStringToDateFormat(request.getParameter("birthDate"));
						pers.setBirthDate(converteddate);
					}else{
						pers.setBirthDate(null);
					}//martialStatus
					if(request.getParameter("maritalStatus")!=null && !request.getParameter("maritalStatus").equalsIgnoreCase("")){
						pers.setMartialStatus(request.getParameter("maritalStatus"));
					}//martialStatus
					if(request.getParameter("birthplace")!=null && !request.getParameter("birthplace").equalsIgnoreCase("")){
						pers.setBirthPlace(request.getParameter("birthplace"));
					}//since
					if(request.getParameter("since")!=null && !request.getParameter("since").equals("")){
						converteddate		=	util.convertStringToDateFormat(request.getParameter("since"));
						pers.setSince(converteddate);
					}else{
						pers.setSince(null);
					}//countryofbirth
					if(request.getParameter("countryofbirth")!=null && !request.getParameter("countryofbirth").equals("")){
						country.setCountryId(Integer.parseInt(request.getParameter("countryofbirth")));
						pers.setMasterCountryTbl(country);
					}//state
					if(request.getParameter("state")!=null && !request.getParameter("state").equals("")){
						state.setStateId(Integer.parseInt(request.getParameter("state")));
						pers.setMasterStateTbl(state);
					}//religion
					if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
						religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
						pers.setMasterReligionTbl(religion);
					}//nationality
					if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
						nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
						pers.setMasterNationalityTbl(nation);
					}
					//Additional Details
					if(request.getParameter("actualDateofBirth")!=null && !request.getParameter("actualDateofBirth").equals("")){
						converteddate		=	util.convertStringToDateFormat(request.getParameter("actualDateofBirth"));
						pers.setActualDateOfBirth(converteddate);
					}else{
						pers.setActualDateOfBirth(null);
					}
					if(request.getParameter("identificationMark")!=null && !request.getParameter("identificationMark").equalsIgnoreCase("")){
						pers.setIdentificationMark(request.getParameter("identificationMark"));
					}else {
						pers.setIdentificationMark(null);
					}
					if(request.getParameter("physicalInfirmity")!=null && !request.getParameter("physicalInfirmity").equalsIgnoreCase("")){
						pers.setPhysicalInfirmity(request.getParameter("physicalInfirmity"));
					}else {
						pers.setPhysicalInfirmity(null);
					}
					
					//Health Details
					if(request.getParameter("examinationDate")!=null && !request.getParameter("examinationDate").equals("")){
						converteddate		=	util.convertStringToDateFormat(request.getParameter("examinationDate"));
						pers.setExaminationDate(converteddate);
					}else{
						pers.setExaminationDate(null);
					}
					if(request.getParameter("results")!=null && !request.getParameter("results").equalsIgnoreCase("")){
						pers.setResults(request.getParameter("results"));
					}
					if(request.getParameter("lastExamination")!=null && !request.getParameter("lastExamination").equals("")){
						converteddate		=	util.convertStringToDateFormat(request.getParameter("lastExamination"));
						pers.setLastExamination(converteddate);
					}else{
						pers.setLastExamination(null);
					}
					if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equalsIgnoreCase("")){
						pers.setDiagnosis(request.getParameter("diagnosis"));
					}
					if(request.getParameter("height")!=null && !request.getParameter("height").equalsIgnoreCase("")){
						pers.setHeight(Double.parseDouble(request.getParameter("height")));
					}
					if(request.getParameter("weight")!=null && !request.getParameter("weight").equalsIgnoreCase("")){
						pers.setWeight(Double.parseDouble(request.getParameter("weight")));
					}
					if(request.getParameter("waist")!=null && !request.getParameter("waist").equalsIgnoreCase("")){
						pers.setWaist(Double.parseDouble(request.getParameter("waist")));
					}
					if(request.getParameter("eyeSight")!=null && !request.getParameter("eyeSight").equalsIgnoreCase("")){
						pers.setEyeSight(Double.parseDouble(request.getParameter("eyeSight")));
					}
					if(request.getParameter("thoracicInh")!=null && !request.getParameter("thoracicInh").equalsIgnoreCase("")){
						pers.setThoracicCircumExh(request.getParameter("thoracicInh"));
					}
					if(request.getParameter("thoracicExh")!=null && !request.getParameter("thoracicExh").equalsIgnoreCase("")){
						pers.setThoracicCircumExh(request.getParameter("thoracicExh"));
					}
					if(request.getParameter("physConstitution")!=null && !request.getParameter("physConstitution").equalsIgnoreCase("")){
						pers.setPhysicalConstitution(request.getParameter("physConstitution"));
					}
					if(request.getParameter("nutrition")!=null && !request.getParameter("nutrition").equalsIgnoreCase("")){
						pers.setNutrition(request.getParameter("nutrition"));
					}
					if(request.getParameter("sensitization")!=null && !request.getParameter("sensitization").equalsIgnoreCase("")){
						pers.setSensitization(request.getParameter("sensitization"));
					}
					if(request.getParameter("influenzaVaccinat")!=null && !request.getParameter("influenzaVaccinat").equalsIgnoreCase("")){
						pers.setInfluenzaVaccinat(request.getParameter("influenzaVaccinat"));
					}
					if(request.getParameter("tetanusVaccination")!=null && !request.getParameter("tetanusVaccination").equalsIgnoreCase("")){
						pers.setTetanusVaccination(request.getParameter("tetanusVaccination"));
					}
					if(request.getParameter("otherVaccinations")!=null && !request.getParameter("otherVaccinations").equalsIgnoreCase("")){
						pers.setOtherVaccinations(request.getParameter("otherVaccinations"));
					}
					if(request.getParameter("stateOfHealth")!=null && !request.getParameter("stateOfHealth").equalsIgnoreCase("")){
						pers.setStateOfHealth(request.getParameter("stateOfHealth"));
					}
					if(request.getParameter("workCapacity")!=null && !request.getParameter("workCapacity").equalsIgnoreCase("")){
						pers.setWorkCapacity(request.getParameter("workCapacity"));
					}
					if(request.getParameter("medicalPathology")!=null && !request.getParameter("medicalPathology").equalsIgnoreCase("")){
						pers.setMedicalPathology(request.getParameter("medicalPathology"));
					}
					if(request.getParameter("surgicalPathology")!=null && !request.getParameter("surgicalPathology").equalsIgnoreCase("")){
						pers.setSurgicalPathology(request.getParameter("surgicalPathology"));
					}
			 }
					pers.setGeneratedBy(genBy);
					pers.setGeneratedDate(date);
					pers.setGeneratedTime(cal.getTime());
				        boolean flag = util.update(pers);
				        
				        if (request.getParameter("familyMemberDtsTblLength") !=null && !request.getParameter("familyMemberDtsTblLength").equals("")) {
					        totRows 								= 	Integer.parseInt(request.getParameter("familyMemberDtsTblLength"));
								
				        }
						if(totRows>0){
							for(int i=1;i<=totRows;i++){
								if(request.getParameter("employeeFamId"+i)!=null && !request.getParameter("employeeFamId"+i).equals("")){
									empfamily 	= (EmployeeFamilyMemberDependentsTbl)util.getObjectWithTwoConditions("EmployeeFamilyMemberDependentsTbl", "employeeFamilyMemberId", request.getParameter("employeeFamId"+i), "", "");
								}else{
									empfamily	=	new EmployeeFamilyMemberDependentsTbl();
								}
							
								if(request.getParameter("familyMember"+i)!=null && !request.getParameter("familyMember"+i).equalsIgnoreCase("")){
									relation	= new MasterRelationTbl();
									relation.setRelationId(Integer.parseInt(request.getParameter("familyMember"+i)));
									
									empfamily.setMasterRelationTbl(relation);
									
								}
								if(pers.getEmployeePersonalId()!=0){
									EmployeePersonalDetailsTbl  per	=  new EmployeePersonalDetailsTbl();
									per.setEmployeePersonalId(pers.getEmployeePersonalId());
									empfamily.setEmployeePersonalDetailsTbl(per);
								}
								if(request.getParameter("familyMemberName"+i)!=null && !request.getParameter("familyMemberName"+i).equalsIgnoreCase("")){
									
									empfamily.setFamilyMemberName(request.getParameter("familyMemberName"+i));
									
								}
								if(request.getParameter("famgender"+i)!=null && !request.getParameter("famgender"+i).equalsIgnoreCase("")){
									gender.setGenderId(Integer.parseInt(request.getParameter("famgender"+i)));
									empfamily.setMasterGenderTbl(gender);
								}
								if(request.getParameter("dOB"+i)!=null && !request.getParameter("dOB"+i).equalsIgnoreCase("")){
									
									converteddate		=	util.convertStringToDateFormat(request.getParameter("dOB"+i));
									empfamily.setDob(converteddate);
								}else{
									empfamily.setDob(null);
								}
								
								if(request.getParameter("perbloodGroup"+i)!=null && !request.getParameter("perbloodGroup"+i).equalsIgnoreCase("")){
									
									bloodgrp.setBloodGroupId(Integer.parseInt(request.getParameter("perbloodGroup"+i)));
									empfamily.setMasterBloodGroupTbl(bloodgrp);
									
								}
								empfamily.setGeneratedBy(genBy);
								empfamily.setGeneratedDate(date);
								empfamily.setGeneratedTime(cal.getTime());
								
								depends = util.update(empfamily);
								
							}
							
						} 
				        if(flag && depends){
					       request.setAttribute("status", "Employee Id Updated Successfully ");
				        }else{
				    	  request.setAttribute("status", "Employee Id Not Updated");  
				        }
			     }    
			
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward updateContactDetails(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmployeeContactDetailsTbl  empUpdtContDtls =   null;
		MasterStateTbl mstrStateTbl = new MasterStateTbl();
		MasterCountryTbl  mstrCntryTbl = new MasterCountryTbl();
		MasterDistrictTbl mstrDistTbl = new MasterDistrictTbl();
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
			    if(request.getParameter("empCountId")!=null && !request.getParameter("empCountId").equals("")){
				    empUpdtContDtls 	= (EmployeeContactDetailsTbl)util.getObjectWithTwoConditions("EmployeeContactDetailsTbl", "employeeContId", request.getParameter("empCountId"), "", "");   
			    }  if(request.getParameter("contEmpName")!=null && !request.getParameter("contEmpName").equalsIgnoreCase("")) {
					empUpdtContDtls.setEmployeeName(request.getParameter("contEmpName"));
				} if(request.getParameter("houseNo")!=null && !request.getParameter("houseNo").equalsIgnoreCase("")) {
					empUpdtContDtls.setHouseNo(request.getParameter("houseNo"));
				} if(request.getParameter("street")!=null && !request.getParameter("street").equalsIgnoreCase("")) {
					empUpdtContDtls.setStreet(request.getParameter("street"));
				} if(request.getParameter("postalCode1")!=null && !request.getParameter("postalCode1").equalsIgnoreCase("")) {
					empUpdtContDtls.setPincode(request.getParameter("postalCode1"));
				} if(request.getParameter("district")!=null && !request.getParameter("district").equalsIgnoreCase("")) {
					mstrDistTbl.setDistrictId(Integer.parseInt(request.getParameter("district")));
					empUpdtContDtls.setMasterDistrictTbl(mstrDistTbl);
				} if(request.getParameter("state1")!=null && !request.getParameter("state1").equalsIgnoreCase("")) {
					mstrStateTbl.setStateId(Integer.parseInt(request.getParameter("state1")));
					empUpdtContDtls.setMasterStateTbl(mstrStateTbl);
				} if(request.getParameter("city")!=null && !request.getParameter("city").equalsIgnoreCase("")) {
					empUpdtContDtls.setCity(request.getParameter("city"));
				} if(request.getParameter("country")!=null && !request.getParameter("country").equalsIgnoreCase("")) {
					mstrCntryTbl.setCountryId(Integer.parseInt(request.getParameter("country")));
					empUpdtContDtls.setMasterCountryTbl(mstrCntryTbl);
				}if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equalsIgnoreCase("")) {
					empUpdtContDtls.setPrimaryNo(Long.parseLong(request.getParameter("mobile")));
				} if(request.getParameter("secContactNo")!=null && !request.getParameter("secContactNo").equalsIgnoreCase("")) {
					empUpdtContDtls.setSecoundryNo(Long.parseLong(request.getParameter("secContactNo")));
				} if(request.getParameter("mailAddress")!=null && !request.getParameter("mailAddress").equalsIgnoreCase("")) {
					empUpdtContDtls.setMailId(request.getParameter("mailAddress"));
				}  if(request.getParameter("emgContactName")!=null && !request.getParameter("emgContactName").equalsIgnoreCase("")) {
					empUpdtContDtls.setEmergencyName(request.getParameter("emgContactName"));
				}  if(request.getParameter("emergencyNo")!=null && !request.getParameter("emergencyNo").equalsIgnoreCase("")) {
					empUpdtContDtls.setEmergencyNo(Long.parseLong(request.getParameter("emergencyNo")));
				}   if(request.getParameter("drivingLicense")!=null && !request.getParameter("drivingLicense").equalsIgnoreCase("")) {
					empUpdtContDtls.setDrivinglicense(request.getParameter("drivingLicense"));
				}  if(request.getParameter("aadharNo")!=null && !request.getParameter("aadharNo").equalsIgnoreCase("")) {
					empUpdtContDtls.setAadharNo(Long.parseLong(request.getParameter("aadharNo")));
				}  if(request.getParameter("passPort")!=null && !request.getParameter("passPort").equalsIgnoreCase("")) {
					empUpdtContDtls.setPassportNo(request.getParameter("passPort"));
				}  if(request.getParameter("tempHouseNo")!=null && !request.getParameter("tempHouseNo").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempHouseNo(request.getParameter("tempHouseNo"));
				}  if(request.getParameter("tempStreet")!=null && !request.getParameter("tempStreet").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempStreet(request.getParameter("tempStreet"));
				}  if(request.getParameter("tempCity")!=null && !request.getParameter("tempCity").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempCity(request.getParameter("tempCity"));
				} if(request.getParameter("tempDistrict")!=null && !request.getParameter("tempDistrict").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempDistrict(request.getParameter("tempDistrict"));
				}  if(request.getParameter("tempState")!=null && !request.getParameter("tempState").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempState(request.getParameter("tempState"));
				}  if(request.getParameter("tempCountry")!=null && !request.getParameter("tempCountry").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempCountry(request.getParameter("tempCountry"));
				}  if(request.getParameter("tempPincode")!=null && !request.getParameter("tempPincode").equalsIgnoreCase("")) {
					empUpdtContDtls.setTempPincode(request.getParameter("tempPincode"));
				} 				
					empUpdtContDtls.setUpdatedBy(genBy);
					empUpdtContDtls.setUpdatedDate(date);
					empUpdtContDtls.setUpdatedTime(cal.getTime());
					boolean flag = util.update(empUpdtContDtls);
				        if(flag){
					       request.setAttribute("status", "Contact Details Updated Successfully ");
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	@SuppressWarnings("resource")
	public ActionForward storeExcelData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
		HttpSession session			      =	request.getSession(false);
		UserProfilesTbl user	          =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				      =	user.getUserName();
		try{
			EmpMonthAttendanceTbl bean            = (EmpMonthAttendanceTbl) form;
			FileInputStream fis                   = null;
			EmpMonthAttendanceTbl empmnthsummary  = null;
			FileOutputStream outputStream         = null;
			EmployeeAttendanceDetailsTbl mnthattendance = null;
			Calendar    cal                       = Calendar.getInstance();
			Date        date                      = new Date();
			ArrayList attendancesummary           = new ArrayList(); 
			FormFile file                         = bean.getFile();
			String fileName                       = file.getFileName();
		    String filePath                       = getServlet().getServletContext().getRealPath("/")+"upload";
		    File folder                           = new File(filePath);
		    if(!folder.exists()){
		    	folder.mkdir();
		    }
		    File newFile                          = new File(filePath, fileName);
		    outputStream                          = new FileOutputStream(newFile);
		    outputStream.write(file.getFileData());
			fis                                   = new FileInputStream(newFile);
			POIFSFileSystem fs                    = new POIFSFileSystem (fis);
			HSSFWorkbook workbook                 = new HSSFWorkbook(fs);
            HSSFSheet sheet                       = workbook.getSheetAt(0);
            Row row;
            EmployeeProfDetailsTbl emp  =	null;
            boolean summaryflag			=	false;
     	   boolean flag					=	false;
     	   String              tempempId   = "";
   	       String           tempempName = "";
	   	 if(Integer.parseInt(sheet.getLastRowNum()+"") <= 0) {
			   request.setAttribute("status", "Upload File Failed");
			   return mapping.findForward("failure");
		 }
            for(int i=1; i<=sheet.getLastRowNum(); i++){
                 
            	   double prsentDays    = 0.0;
            	   double lopDays       = 0.0;
            	   double sl            = 0.0;
            	   double cl            = 0.0;
            	   double el            = 0.0;
            	   double ml            = 0.0;
            	   double weekoff       = 0.0;
            	   double totalworkeddays= 0.0;
            	   String Date			=	request.getParameter("date");
            	   mnthattendance = new EmployeeAttendanceDetailsTbl();
                   row = sheet.getRow(i);
                   int noOfCells = 0;
                   if(Date != null && !Date.equals("")) {
	                   String dateValidate[] = Date.split("/");
	                   
	                   int month = Integer.parseInt(dateValidate[0]);
	                   int year = Integer.parseInt(dateValidate[1]);
	                   boolean leap = false;
	                   if (year % 4 == 0) {
		                   if (year % 100 == 0) {
			                   if (year % 400 == 0)
			                	   leap = true;
			                   else
			                	   leap = false;
		                   }
		                   else
		                   leap = true;
	                   }
	                   if (leap && month == 2) {
	                	   	noOfCells = 31;
	                   }else if(month == 2){
	                	   noOfCells = 30;
	                   }else if(month % 2 == 0) {
	                	   noOfCells = 32;
	                   }else {
	                	   noOfCells = 33;
	                   }
                   }else {
                	   noOfCells = 30;
                   }
                   
                   
                   for(int r=0; r<=noOfCells; r++) {
                	   if(row.getCell(r) == null || row.getCell(r).getStringCellValue().equals("")) {
                		   request.setAttribute("status", "Upload File Failed");
                		   return mapping.findForward("failure");
                	   }
                   }
                   if(row!=null){
                	   if(row.getCell(0)!=null  && !row.getCell(0).equals("") && !row.getCell(0).getStringCellValue().equals("") ){ 	
                	   String a =row.getCell(0).getStringCellValue();
		                	  tempempId = a ;
		                   }
	                	   if(row.getCell(1)!=null  && !row.getCell(1).equals("") && !row.getCell(1).getStringCellValue().equals("") ){
		                	  tempempName = row.getCell(1).getStringCellValue();
		                   }
		                  if(row.getCell(2).getStringCellValue()!=null && row.getCell(2).getStringCellValue().equalsIgnoreCase("Status")){
		                	 
			                  String Desc	=	"Status";
			                  mnthattendance	=	dao.getEmpAttendanceDts(String.valueOf(tempempId),Desc,request.getParameter("date"));
			                  if(mnthattendance==null){
			                	  mnthattendance	=	new EmployeeAttendanceDetailsTbl();
			                	  flag	=	true;
		                	  }
			                  empmnthsummary	=	(EmpMonthAttendanceTbl)util.getObjectWithTwoConditions("EmpMonthAttendanceTbl", "uploadDate", Date, "employeeProfDetailsTbl.employeeId", String.valueOf(tempempId));   
			               	   if(empmnthsummary==null){
			               		   empmnthsummary	=	new EmpMonthAttendanceTbl();
			               		   summaryflag	=	true;
			               	   }
			               	 if(tempempId!=null  && !tempempId.equals("") && !tempempId.equals("") ){ 
			               	   emp   = new EmployeeProfDetailsTbl();
				                	  emp.setEmployeeId(String.valueOf(tempempId));
				                	  empmnthsummary.setEmployeeProfDetailsTbl(emp);
				                	  mnthattendance.setEmployeeProfDetailsTbl(emp);	
				                   }
				                  if(tempempName!=null  && !tempempName.equals("") && !tempempName.equals("") ){
				                	  empmnthsummary.setFirstName(tempempName);
				                	  mnthattendance.setEmployeeName(tempempName);	
				                   }
				                  if(Date!=null && !Date.equalsIgnoreCase("")){
				                	  mnthattendance.setUploadDate(Date);
				                	  empmnthsummary.setUploadDate(Date);
				  				  }
		                	  mnthattendance.setDescription(row.getCell(2).getStringCellValue());	
		                	  if(row.getCell(3).getStringCellValue()!=null && !row.getCell(3).getStringCellValue().equals("")){
		                		  mnthattendance.setDay1(row.getCell(3).getStringCellValue());
		                		  if(row.getCell(3).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(3).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(3).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(3).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(3).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(3).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(3).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(3).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                	  }
		                	  if(row.getCell(4).getStringCellValue()!=null && !row.getCell(4).getStringCellValue().equals("")){
		                		  mnthattendance.setDay2(row.getCell(4).getStringCellValue());
		                		  if(row.getCell(4).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(4).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(4).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(4).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(4).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(4).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(4).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(4).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(5).getStringCellValue()!=null && !row.getCell(5).getStringCellValue().equals("")){
		                		  mnthattendance.setDay3(row.getCell(5).getStringCellValue());
		                		  if(row.getCell(5).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(5).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(5).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(5).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(5).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(5).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(5).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(5).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		  
		                	  }
		                	  if(row.getCell(6).getStringCellValue()!=null && !row.getCell(6).getStringCellValue().equals("")){
		                		  mnthattendance.setDay4(row.getCell(6).getStringCellValue());
		                		  if(row.getCell(6).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(6).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(6).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(6).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(6).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(6).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(6).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(6).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(7).getStringCellValue()!=null && !row.getCell(7).getStringCellValue().equals("")){
		                		  mnthattendance.setDay5(row.getCell(7).getStringCellValue());
		                		  if(row.getCell(7).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(7).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(7).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(7).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(7).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(7).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(7).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(7).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(8).getStringCellValue()!=null && !row.getCell(8).getStringCellValue().equals("")){
		                		  mnthattendance.setDay6(row.getCell(8).getStringCellValue());
		                		  if(row.getCell(8).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(8).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(8).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(8).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(8).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(8).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(8).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(8).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(9).getStringCellValue()!=null && !row.getCell(9).getStringCellValue().equals("")){
		                		  mnthattendance.setDay7(row.getCell(9).getStringCellValue());
		                		  if(row.getCell(9).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(9).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(9).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(9).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(9).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(9).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(9).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(10).getStringCellValue()!=null && !row.getCell(3).getStringCellValue().equals("")){
		                		  mnthattendance.setDay8(row.getCell(3).getStringCellValue());
		                		  if(row.getCell(10).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(10).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(10).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(10).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(10).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(10).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(10).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		  
		                	  }
		                	  if(row.getCell(11).getStringCellValue()!=null && !row.getCell(11).getStringCellValue().equals("")){
		                		  if(row.getCell(11).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(11).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(11).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(11).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(11).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(11).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0;
		                		  }else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(11).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(12).getStringCellValue()!=null && !row.getCell(12).getStringCellValue().equals("")){
		                		  mnthattendance.setDay10(row.getCell(12).getStringCellValue());
		                		  if(row.getCell(12).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(12).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(12).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(12).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(12).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(12).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(12).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(12).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(13).getStringCellValue()!=null && !row.getCell(13).getStringCellValue().equals("")){
		                		  mnthattendance.setDay11(row.getCell(13).getStringCellValue());
		                		  if(row.getCell(13).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(13).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(13).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(13).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(13).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(13).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(13).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(13).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(14).getStringCellValue()!=null && !row.getCell(14).getStringCellValue().equals("")){
		                		  mnthattendance.setDay12(row.getCell(14).getStringCellValue());
		                		  if(row.getCell(14).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(14).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(14).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(14).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(14).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(14).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(14).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(14).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(15).getStringCellValue()!=null && !row.getCell(15).getStringCellValue().equals("")){
		                		  mnthattendance.setDay13(row.getCell(15).getStringCellValue());
		                		  if(row.getCell(15).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(15).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(15).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(15).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(15).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(15).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(15).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(15).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(16).getStringCellValue()!=null && !row.getCell(16).getStringCellValue().equals("")){
		                		  mnthattendance.setDay14(row.getCell(16).getStringCellValue());
		                		  if(row.getCell(16).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(16).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(16).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(16).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(16).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(16).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(16).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(16).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(17).getStringCellValue()!=null && !row.getCell(17).getStringCellValue().equals("")){
		                		  mnthattendance.setDay15(row.getCell(17).getStringCellValue());
		                		  if(row.getCell(17).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(17).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(17).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(17).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(17).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(17).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(17).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(17).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(18).getStringCellValue()!=null && !row.getCell(18).getStringCellValue().equals("")){
		                		  mnthattendance.setDay16(row.getCell(18).getStringCellValue());
		                		  if(row.getCell(18).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(18).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(18).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(18).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(18).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(18).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(18).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(18).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		  
		                	  }
		                	  if(row.getCell(19).getStringCellValue()!=null && !row.getCell(19).getStringCellValue().equals("")){
		                		  mnthattendance.setDay17(row.getCell(19).getStringCellValue());
		                		  if(row.getCell(19).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(19).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(19).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(19).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(19).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(19).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(19).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(19).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(20).getStringCellValue()!=null && !row.getCell(20).getStringCellValue().equals("")){
		                		  mnthattendance.setDay18(row.getCell(20).getStringCellValue());
		                		  if(row.getCell(20).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(20).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(20).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(20).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(20).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(20).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(20).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(20).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(21).getStringCellValue()!=null && !row.getCell(21).getStringCellValue().equals("")){
		                		  mnthattendance.setDay19(row.getCell(21).getStringCellValue());
		                		  if(row.getCell(21).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(21).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(21).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(21).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(21).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(21).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(21).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(21).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(22).getStringCellValue()!=null && !row.getCell(22).getStringCellValue().equals("")){
		                		  mnthattendance.setDay20(row.getCell(22).getStringCellValue());
		                		  if(row.getCell(22).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(22).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(22).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(22).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(22).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(22).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(22).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(22).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(23).getStringCellValue()!=null && !row.getCell(23).getStringCellValue().equals("")){
		                		  mnthattendance.setDay21(row.getCell(23).getStringCellValue());
		                		  if(row.getCell(23).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(23).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(23).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(23).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(23).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(23).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(23).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(23).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                	
		                	  }
		                	  if(row.getCell(24).getStringCellValue()!=null && !row.getCell(24).getStringCellValue().equals("")){
		                		  mnthattendance.setDay22(row.getCell(24).getStringCellValue());
		                		  if(row.getCell(24).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(24).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(24).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(24).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(24).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(24).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(24).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(24).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                
		                	  }
		                	  if(row.getCell(25).getStringCellValue()!=null && !row.getCell(25).getStringCellValue().equals("")){
		                		  mnthattendance.setDay22(row.getCell(24).getStringCellValue());
		                		  if(row.getCell(25).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(25).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(25).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(25).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(25).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(25).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(25).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(25).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(26).getStringCellValue()!=null && !row.getCell(26).getStringCellValue().equals("")){
		                		  mnthattendance.setDay23(row.getCell(26).getStringCellValue());
		                		  if(row.getCell(26).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(26).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(26).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(26).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(26).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(26).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(26).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(26).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }		                		 
		                	  }
		                	  if(row.getCell(27).getStringCellValue()!=null && !row.getCell(27).getStringCellValue().equals("")){
		                		  mnthattendance.setDay24(row.getCell(27).getStringCellValue());
		                		  if(row.getCell(27).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(27).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(27).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(27).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(27).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(27).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(27).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(27).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(28).getStringCellValue()!=null && !row.getCell(28).getStringCellValue().equals("")){
		                		  mnthattendance.setDay25(row.getCell(28).getStringCellValue());
		                		  if(row.getCell(28).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(28).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(28).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(28).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(28).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(28).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(28).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(28).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(29).getStringCellValue()!=null && !row.getCell(29).getStringCellValue().equals("")){
		                		  mnthattendance.setDay26(row.getCell(29).getStringCellValue());
		                		  if(row.getCell(29).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(29).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(29).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(29).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(29).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(29).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(29).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(29).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(30)!=null){
		                		  mnthattendance.setDay27(row.getCell(30).getStringCellValue());
		                		  if(row.getCell(30).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(30).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(30).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(30).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(30).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(30).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(30).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(30).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(31)!=null){
		                		  mnthattendance.setDay28(row.getCell(31).getStringCellValue());
		                		  if(row.getCell(31).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(31).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(31).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(31).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(31).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(31).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(31).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(31).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		 
		                	  }
		                	  if(row.getCell(32)!=null){
		                		  mnthattendance.setDay29(row.getCell(32).getStringCellValue());
		                		  if(row.getCell(32).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(32).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(32).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(32).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(32).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(32).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(32).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(32).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		
		                	  }
		                	  if(row.getCell(33)!=null){
		                		  mnthattendance.setDay30(row.getCell(33).getStringCellValue());
		                		  if(row.getCell(33).getStringCellValue().equalsIgnoreCase("LOP")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("XLOP") || row.getCell(33).getStringCellValue().equalsIgnoreCase("LOPX")){
		                			  lopDays = lopDays + 0.5 ;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("WH")){
		                			  weekoff = weekoff + 1.0;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("XX") ){
		                			  prsentDays = prsentDays + 1.0;  
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("CL")){
		                			  cl = cl + 1.0;  
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("SL")){
		                			  sl = sl + 1.0;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("ML")){
		                			  ml = ml + 1.0;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("EL")){
		                			  el = el + 1.0;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("XCL") || row.getCell(33).getStringCellValue().equalsIgnoreCase("CLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  cl = cl + 0.5;  
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("XSL") || row.getCell(33).getStringCellValue().equalsIgnoreCase("SLX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  sl = sl + 0.5;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("XEL") || row.getCell(33).getStringCellValue().equalsIgnoreCase("ELX")){
		                			  prsentDays = prsentDays + 0.5; 
		                			  el = el + 0.5;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("NJ") || row.getCell(33).getStringCellValue().equalsIgnoreCase("NJ")){
		                			  lopDays = lopDays + 1.0 ;
		                		  }else if(row.getCell(33).getStringCellValue().equalsIgnoreCase("OD") || row.getCell(33).getStringCellValue().equalsIgnoreCase("OD")){
		                			  prsentDays = prsentDays + 1.0 ;
		                		  }
		                		  
		                	  }
		                	  
		                	      totalworkeddays = totalworkeddays + prsentDays + cl + sl + el + ml + lopDays ;
		                	      empmnthsummary.setLop(lopDays);
		                	      empmnthsummary.setWeekOff(weekoff);
		                	      empmnthsummary.setPresentDays((totalworkeddays+weekoff)-lopDays);
		                	      empmnthsummary.setTotalWorkedDays(totalworkeddays);
		                	      empmnthsummary.setEl(el);
		                	      empmnthsummary.setSl(sl);
		                	      empmnthsummary.setCl(cl);
		                	      empmnthsummary.setMl(ml);
		                	      empmnthsummary.setGeneratedDate(date);
		                	      empmnthsummary.setGeneratedTime(cal.getTime());
		                	      empmnthsummary.setGeneratedBy(genBy);
		                	      attendancesummary.add(empmnthsummary);
		                	      mnthattendance.setGeneratedDate(date);
		                          mnthattendance.setGeneratedTime(cal.getTime());
		                          mnthattendance.setGeneratedBy(genBy);
		                          if(flag==true && summaryflag==true){
		                        	  util.save(empmnthsummary);
		                        	  util.save(mnthattendance);
		                          }else{
		                        	  util.update(empmnthsummary);
		                        	  util.update(mnthattendance);
		                          }
		                   }
		                  if(row.getCell(2).getStringCellValue()!=null && row.getCell(2).getStringCellValue().equals("Shift")){
		                	  String Desc	=	"Shift";
		                	  flag		=	false;
			                  mnthattendance	=	dao.getEmpAttendanceDts(String.valueOf(tempempId),Desc,Date);
			                  if(mnthattendance==null){
			                	  mnthattendance	=	new EmployeeAttendanceDetailsTbl();
			                	  flag	=	true;
		                	  }
			                  if(tempempId!=null  && !tempempId.equals("") && !tempempId.equals("") ){ 
			                  emp   = new EmployeeProfDetailsTbl();
			                	  emp.setEmployeeId(String.valueOf(tempempId));
			                	  mnthattendance.setEmployeeProfDetailsTbl(emp);	
			                   }
			                  if(tempempName!=null  && !tempempName.equals("") && !tempempName.equals("") ){
			                	  mnthattendance.setEmployeeName(tempempName);	
			                   }
			                  if(Date!=null && !Date.equalsIgnoreCase("")){
			                	  mnthattendance.setUploadDate(Date);
			  				  }
		                	  mnthattendance.setDescription(row.getCell(2).getStringCellValue());
		                	  if(row.getCell(3).getStringCellValue()!=null && !row.getCell(3).getStringCellValue().equals("")){
		                		  mnthattendance.setDay1(row.getCell(3).getStringCellValue());
		                	  }
		                	  if(row.getCell(4).getStringCellValue()!=null && !row.getCell(4).getStringCellValue().equals("")){
		                		  mnthattendance.setDay2(row.getCell(4).getStringCellValue());
		                	  }
		                	  if(row.getCell(5).getStringCellValue()!=null && !row.getCell(5).getStringCellValue().equals("")){
		                		  mnthattendance.setDay3(row.getCell(5).getStringCellValue());
		                	  }
		                	  if(row.getCell(6).getStringCellValue()!=null && !row.getCell(6).getStringCellValue().equals("")){
		                		  mnthattendance.setDay4(row.getCell(6).getStringCellValue());
		                	  }
		                	  if(row.getCell(7).getStringCellValue()!=null && !row.getCell(7).getStringCellValue().equals("")){
		                		  mnthattendance.setDay5(row.getCell(7).getStringCellValue());
		                	  }
		                	  if(row.getCell(8).getStringCellValue()!=null && !row.getCell(8).getStringCellValue().equals("")){
		                		  mnthattendance.setDay6(row.getCell(8).getStringCellValue());
		                	  }
		                	  if(row.getCell(9).getStringCellValue()!=null && !row.getCell(9).getStringCellValue().equals("")){
		                		  mnthattendance.setDay7(row.getCell(9).getStringCellValue());
		                	  }
		                	  if(row.getCell(10).getStringCellValue()!=null && !row.getCell(3).getStringCellValue().equals("")){
		                		  mnthattendance.setDay8(row.getCell(3).getStringCellValue());
		                	  }
		                	  if(row.getCell(11).getStringCellValue()!=null && !row.getCell(11).getStringCellValue().equals("")){
		                		  mnthattendance.setDay9(row.getCell(11).getStringCellValue());
		                	  }
		                	  if(row.getCell(12).getStringCellValue()!=null && !row.getCell(12).getStringCellValue().equals("")){
		                		  mnthattendance.setDay10(row.getCell(12).getStringCellValue());
		                	  }
		                	  if(row.getCell(13).getStringCellValue()!=null && !row.getCell(13).getStringCellValue().equals("")){
		                		  mnthattendance.setDay11(row.getCell(13).getStringCellValue());
		                	  }
		                	  if(row.getCell(14).getStringCellValue()!=null && !row.getCell(14).getStringCellValue().equals("")){
		                		  mnthattendance.setDay12(row.getCell(14).getStringCellValue());
		                	  }
		                	  if(row.getCell(15).getStringCellValue()!=null && !row.getCell(15).getStringCellValue().equals("")){
		                		  mnthattendance.setDay13(row.getCell(15).getStringCellValue());
		                	  }
		                	  if(row.getCell(16).getStringCellValue()!=null && !row.getCell(16).getStringCellValue().equals("")){
		                		  mnthattendance.setDay14(row.getCell(16).getStringCellValue());
		                	  }
		                	  if(row.getCell(17).getStringCellValue()!=null && !row.getCell(17).getStringCellValue().equals("")){
		                		  mnthattendance.setDay15(row.getCell(17).getStringCellValue());
		                	  }
		                	  if(row.getCell(18).getStringCellValue()!=null && !row.getCell(18).getStringCellValue().equals("")){
		                		  mnthattendance.setDay16(row.getCell(18).getStringCellValue());
		                	  }
		                	  if(row.getCell(19).getStringCellValue()!=null && !row.getCell(19).getStringCellValue().equals("")){
		                		  mnthattendance.setDay17(row.getCell(19).getStringCellValue());
		                	  }
		                	  if(row.getCell(20).getStringCellValue()!=null && !row.getCell(20).getStringCellValue().equals("")){
		                		  mnthattendance.setDay18(row.getCell(20).getStringCellValue());
		                	  }
		                	  if(row.getCell(21).getStringCellValue()!=null && !row.getCell(21).getStringCellValue().equals("")){
		                		  mnthattendance.setDay19(row.getCell(21).getStringCellValue());
		                	  }
		                	  if(row.getCell(22).getStringCellValue()!=null && !row.getCell(22).getStringCellValue().equals("")){
		                		  mnthattendance.setDay20(row.getCell(22).getStringCellValue());
		                	  }
		                	  if(row.getCell(23).getStringCellValue()!=null && !row.getCell(23).getStringCellValue().equals("")){
		                		  mnthattendance.setDay21(row.getCell(23).getStringCellValue());
		                	  }
		                	  if(row.getCell(24).getStringCellValue()!=null && !row.getCell(24).getStringCellValue().equals("")){
		                		  mnthattendance.setDay22(row.getCell(24).getStringCellValue());
		                	  }
		                	  if(row.getCell(25).getStringCellValue()!=null && !row.getCell(25).getStringCellValue().equals("")){
		                		  mnthattendance.setDay22(row.getCell(24).getStringCellValue());
		                	  }
		                	  if(row.getCell(26).getStringCellValue()!=null && !row.getCell(26).getStringCellValue().equals("")){
		                		  mnthattendance.setDay23(row.getCell(26).getStringCellValue());
		                	  }
		                	  if(row.getCell(27).getStringCellValue()!=null && !row.getCell(27).getStringCellValue().equals("")){
		                		  mnthattendance.setDay24(row.getCell(27).getStringCellValue());
		                	  }
		                	  if(row.getCell(28).getStringCellValue()!=null && !row.getCell(28).getStringCellValue().equals("")){
		                		  mnthattendance.setDay25(row.getCell(28).getStringCellValue());
		                	  }
		                	  if(row.getCell(29).getStringCellValue()!=null && !row.getCell(29).getStringCellValue().equals("")){
		                		  mnthattendance.setDay26(row.getCell(29).getStringCellValue());
		                	  }
		                	  if(row.getCell(30).getStringCellValue()!=null && !row.getCell(30).getStringCellValue().equals("")){
		                		  mnthattendance.setDay27(row.getCell(30).getStringCellValue());
		                	  }
		                	  if(row.getCell(31).getStringCellValue()!=null && !row.getCell(31).getStringCellValue().equals("")){
		                		  mnthattendance.setDay28(row.getCell(31).getStringCellValue());
		                	  }
		                	  if(row.getCell(32).getStringCellValue()!=null && !row.getCell(32).getStringCellValue().equals("")){
		                		  mnthattendance.setDay29(row.getCell(32).getStringCellValue());
		                	  }
		                	  if(row.getCell(33).getStringCellValue()!=null && !row.getCell(33).getStringCellValue().equals("")){
		                		  mnthattendance.setDay30(row.getCell(33).getStringCellValue());
		                	  }
		                	      mnthattendance.setGeneratedDate(date);
		                          mnthattendance.setGeneratedTime(cal.getTime());
		                          mnthattendance.setGeneratedBy(genBy);
		                          if(flag==true){
		                        	  util.save(mnthattendance);
		                          }else{
		                        	  util.update(mnthattendance);
		                          }
		                          //attendanceData.add(mnthattendance); 
		                   }
		                  if(row.getCell(2).getStringCellValue()!=null && row.getCell(2).getStringCellValue().equals("First In")){
		                	  String Desc	=	"First In";
		                	  flag	=	false;
			                  mnthattendance	=	dao.getEmpAttendanceDts(String.valueOf(tempempId),Desc,Date);
			                  if(mnthattendance==null){
			                	  mnthattendance	=	new EmployeeAttendanceDetailsTbl();
			                	  flag	=	true;
		                	  }
			                  if(tempempId!=null  && !tempempId.equals("") && !tempempId.equals("") ){
			                  emp   = new EmployeeProfDetailsTbl();
			                	  emp.setEmployeeId(String.valueOf(tempempId));
			                	  mnthattendance.setEmployeeProfDetailsTbl(emp);	
			                   }
			                  if(tempempName!=null  && !tempempName.equals("") && !tempempName.equals("") ){
			                	  mnthattendance.setEmployeeName(tempempName);	
			                   }
			                  if(Date!=null && !Date.equalsIgnoreCase("")){
			                	  mnthattendance.setUploadDate(Date);
			  				  }
		                	  mnthattendance.setDescription(row.getCell(2).getStringCellValue());
		                	  if(row.getCell(3)!=null){
		                		  mnthattendance.setDay1(String.valueOf(row.getCell(3).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(4)!=null){
		                		  mnthattendance.setDay2(String.valueOf(row.getCell(4).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(5)!=null){
		                		  mnthattendance.setDay3(String.valueOf(row.getCell(5).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(6)!=null){
		                		  mnthattendance.setDay4(String.valueOf(row.getCell(6).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(7)!=null){
		                		  mnthattendance.setDay5(String.valueOf(row.getCell(7).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(8)!=null){
		                		  mnthattendance.setDay6(String.valueOf(row.getCell(8).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(9)!=null){
		                		  mnthattendance.setDay7(String.valueOf(row.getCell(9).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(10)!=null){
		                		  mnthattendance.setDay8(String.valueOf(row.getCell(10).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(11)!=null){
		                		  mnthattendance.setDay9(String.valueOf(row.getCell(11).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(12)!=null){
		                		  mnthattendance.setDay10(String.valueOf(row.getCell(12).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(13)!=null){
		                		  mnthattendance.setDay11(String.valueOf(row.getCell(13).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(14)!=null){
		                		  mnthattendance.setDay12(String.valueOf(row.getCell(14).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(15)!=null){
		                		  mnthattendance.setDay13(String.valueOf(row.getCell(15).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(16)!=null){
		                		  mnthattendance.setDay14(String.valueOf(row.getCell(16).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(17)!=null){
		                		  mnthattendance.setDay15(String.valueOf(row.getCell(17).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(18)!=null){
		                		  mnthattendance.setDay16(String.valueOf(row.getCell(18).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(19)!=null){
		                		  mnthattendance.setDay17(String.valueOf(row.getCell(19).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(20)!=null){
		                		  mnthattendance.setDay18(String.valueOf(row.getCell(20).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(21)!=null){
		                		  mnthattendance.setDay19(String.valueOf(row.getCell(21).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(22)!=null){
		                		  mnthattendance.setDay20(String.valueOf(row.getCell(22).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(23)!=null){
		                		  mnthattendance.setDay21(String.valueOf(row.getCell(23).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(24)!=null){
		                		  mnthattendance.setDay22(String.valueOf(row.getCell(24).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(25)!=null){
		                		  mnthattendance.setDay22(String.valueOf(row.getCell(25).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(26)!=null){
		                		  mnthattendance.setDay23(String.valueOf(row.getCell(26).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(27)!=null){
		                		  mnthattendance.setDay24(String.valueOf(row.getCell(27).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(28)!=null){
		                		  mnthattendance.setDay25(String.valueOf(row.getCell(28).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(29)!=null){
		                		  mnthattendance.setDay26(String.valueOf(row.getCell(29).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(30)!=null){
		                		  mnthattendance.setDay27(String.valueOf(row.getCell(30).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(31)!=null){
		                		  mnthattendance.setDay28(String.valueOf(row.getCell(31).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(32)!=null){
		                		  mnthattendance.setDay29(String.valueOf(row.getCell(32).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(33)!=null){
		                		  mnthattendance.setDay30(String.valueOf(row.getCell(33).getNumericCellValue()));
		                	  }
		                	      mnthattendance.setGeneratedDate(date);
		                          mnthattendance.setGeneratedTime(cal.getTime());
		                          mnthattendance.setGeneratedBy(genBy);
		                          if(flag==true){
		                        	  util.save(mnthattendance);
		                          }else{
		                        	  util.update(mnthattendance);
		                          }
		                   }
		                  if(row.getCell(2).getStringCellValue()!=null && row.getCell(2).getStringCellValue().equals("Last Out")){
		                	  String Desc	=	"Last Out";
		                	  flag	=	false;
			                  mnthattendance	=	dao.getEmpAttendanceDts(String.valueOf(tempempId),Desc,Date);
			                  if(mnthattendance==null){
			                	  mnthattendance	=	new EmployeeAttendanceDetailsTbl();
			                	  flag	=	true;
		                	  }
			                  if(tempempId!=null  && !tempempId.equals("") && !tempempId.equals("") ){
			                  emp   = new EmployeeProfDetailsTbl();
			                	  emp.setEmployeeId(String.valueOf(tempempId));
			                	  mnthattendance.setEmployeeProfDetailsTbl(emp);	
			                   }
			                  if(tempempName!=null  && !tempempName.equals("") && !tempempName.equals("") ){
			                	  mnthattendance.setEmployeeName(tempempName);	
			                   }
			                  if(Date!=null && !Date.equalsIgnoreCase("")){
			                	  mnthattendance.setUploadDate(Date);
			  				  }
		                	  mnthattendance.setDescription(row.getCell(2).getStringCellValue());
		                	  if(row.getCell(3)!=null){
		                		  mnthattendance.setDay1(String.valueOf(row.getCell(3).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(4)!=null){
		                		  mnthattendance.setDay2(String.valueOf(row.getCell(4).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(5)!=null){
		                		  mnthattendance.setDay3(String.valueOf(row.getCell(5).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(6)!=null){
		                		  mnthattendance.setDay4(String.valueOf(row.getCell(6).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(7)!=null){
		                		  mnthattendance.setDay5(String.valueOf(row.getCell(7).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(8)!=null){
		                		  mnthattendance.setDay6(String.valueOf(row.getCell(8).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(9)!=null){
		                		  mnthattendance.setDay7(String.valueOf(row.getCell(9).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(10)!=null){
		                		  mnthattendance.setDay8(String.valueOf(row.getCell(10).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(11)!=null){
		                		  mnthattendance.setDay9(String.valueOf(row.getCell(11).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(12)!=null){
		                		  mnthattendance.setDay10(String.valueOf(row.getCell(12).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(13)!=null){
		                		  mnthattendance.setDay11(String.valueOf(row.getCell(13).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(14)!=null){
		                		  mnthattendance.setDay12(String.valueOf(row.getCell(14).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(15)!=null){
		                		  mnthattendance.setDay13(String.valueOf(row.getCell(15).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(16)!=null){
		                		  mnthattendance.setDay14(String.valueOf(row.getCell(16).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(17)!=null){
		                		  mnthattendance.setDay15(String.valueOf(row.getCell(17).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(18)!=null){
		                		  mnthattendance.setDay16(String.valueOf(row.getCell(18).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(19)!=null){
		                		  mnthattendance.setDay17(String.valueOf(row.getCell(19).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(20)!=null){
		                		  mnthattendance.setDay18(String.valueOf(row.getCell(20).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(21)!=null){
		                		  mnthattendance.setDay19(String.valueOf(row.getCell(21).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(22)!=null){
		                		  mnthattendance.setDay20(String.valueOf(row.getCell(22).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(23)!=null){
		                		  mnthattendance.setDay21(String.valueOf(row.getCell(23).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(24)!=null){
		                		  mnthattendance.setDay22(String.valueOf(row.getCell(24).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(25)!=null){
		                		  mnthattendance.setDay22(String.valueOf(row.getCell(25).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(26)!=null){
		                		  mnthattendance.setDay23(String.valueOf(row.getCell(26).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(27)!=null){
		                		  mnthattendance.setDay24(String.valueOf(row.getCell(27).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(28)!=null){
		                		  mnthattendance.setDay25(String.valueOf(row.getCell(28).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(29)!=null){
		                		  mnthattendance.setDay26(String.valueOf(row.getCell(29).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(30)!=null){
		                		  mnthattendance.setDay27(String.valueOf(row.getCell(30).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(31)!=null){
		                		  mnthattendance.setDay28(String.valueOf(row.getCell(31).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(32)!=null){
		                		  mnthattendance.setDay29(String.valueOf(row.getCell(32).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(33)!=null){
		                		  mnthattendance.setDay30(String.valueOf(row.getCell(33).getNumericCellValue()));
		                	  }
		                	      mnthattendance.setGeneratedDate(date);
		                          mnthattendance.setGeneratedTime(cal.getTime());
		                          mnthattendance.setGeneratedBy(genBy);
		                          if(flag==true){
		                        	  util.save(mnthattendance);
		                          }else{
		                        	  util.update(mnthattendance);
		                          }
		                   }
		                  if(row.getCell(2).getStringCellValue()!=null && row.getCell(2).getStringCellValue().equals("Total Hrs")){
		                	  String Desc	=	"Total Hrs";
		                	  flag	=	false;
			                  mnthattendance	=	dao.getEmpAttendanceDts(String.valueOf(tempempId),Desc,Date);
			                  if(mnthattendance==null){
			                	  mnthattendance	=	new EmployeeAttendanceDetailsTbl();
			                	  flag	=	true;
		                	  }
			                  if(tempempId!=null  && !tempempId.equals("") && !tempempId.equals("") ){
			                  emp   = new EmployeeProfDetailsTbl();
			                	  emp.setEmployeeId(String.valueOf(tempempId));
			                	  mnthattendance.setEmployeeProfDetailsTbl(emp);	
			                   }
			                  if(tempempName!=null  && !tempempName.equals("") && !tempempName.equals("") ){
			                	  mnthattendance.setEmployeeName(tempempName);	
			                   }
			                  if(Date!=null && !Date.equalsIgnoreCase("")){
			                	  mnthattendance.setUploadDate(Date);
			  				  }
		                	  mnthattendance.setDescription(row.getCell(2).getStringCellValue());
		                	  if(row.getCell(3)!=null){
		                		  mnthattendance.setDay1(String.valueOf(row.getCell(3).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(4)!=null){
		                		  mnthattendance.setDay2(String.valueOf(row.getCell(4).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(5)!=null){
		                		  mnthattendance.setDay3(String.valueOf(row.getCell(5).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(6)!=null){
		                		  mnthattendance.setDay4(String.valueOf(row.getCell(6).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(7)!=null){
		                		  mnthattendance.setDay5(String.valueOf(row.getCell(7).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(8)!=null){
		                		  mnthattendance.setDay6(String.valueOf(row.getCell(8).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(9)!=null){
		                		  mnthattendance.setDay7(String.valueOf(row.getCell(9).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(10)!=null){
		                		  mnthattendance.setDay8(String.valueOf(row.getCell(10).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(11)!=null){
		                		  mnthattendance.setDay9(String.valueOf(row.getCell(11).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(12)!=null){
		                		  mnthattendance.setDay10(String.valueOf(row.getCell(12).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(13)!=null){
		                		  mnthattendance.setDay11(String.valueOf(row.getCell(13).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(14)!=null){
		                		  mnthattendance.setDay12(String.valueOf(row.getCell(14).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(15)!=null){
		                		  mnthattendance.setDay13(String.valueOf(row.getCell(15).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(16)!=null){
		                		  mnthattendance.setDay14(String.valueOf(row.getCell(16).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(17)!=null){
		                		  mnthattendance.setDay15(String.valueOf(row.getCell(17).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(18)!=null){
		                		  mnthattendance.setDay16(String.valueOf(row.getCell(18).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(19)!=null){
		                		  mnthattendance.setDay17(String.valueOf(row.getCell(19).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(20)!=null){
		                		  mnthattendance.setDay18(String.valueOf(row.getCell(20).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(21)!=null){
		                		  mnthattendance.setDay19(String.valueOf(row.getCell(21).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(22)!=null){
		                		  mnthattendance.setDay20(String.valueOf(row.getCell(22).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(23)!=null){
		                		  mnthattendance.setDay21(String.valueOf(row.getCell(23).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(24)!=null){
		                		  mnthattendance.setDay22(String.valueOf(row.getCell(24).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(25)!=null){
		                		  mnthattendance.setDay22(String.valueOf(row.getCell(25).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(26)!=null){
		                		  mnthattendance.setDay23(String.valueOf(row.getCell(26).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(27)!=null){
		                		  mnthattendance.setDay24(String.valueOf(row.getCell(27).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(28)!=null){
		                		  mnthattendance.setDay25(String.valueOf(row.getCell(28).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(29)!=null){
		                		  mnthattendance.setDay26(String.valueOf(row.getCell(29).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(30)!=null){
		                		  mnthattendance.setDay27(String.valueOf(row.getCell(30).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(31)!=null){
		                		  mnthattendance.setDay28(String.valueOf(row.getCell(31).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(32)!=null){
		                		  mnthattendance.setDay29(String.valueOf(row.getCell(32).getNumericCellValue()));
		                	  }
		                	  if(row.getCell(33)!=null){
		                		  mnthattendance.setDay30(String.valueOf(row.getCell(33).getNumericCellValue()));
		                	  }
		                	      mnthattendance.setGeneratedDate(date);
		                          mnthattendance.setGeneratedTime(cal.getTime());
		                          mnthattendance.setGeneratedBy(genBy);
		                          if(flag==true){
		                        	  util.save(mnthattendance);
		                          }else{
		                        	  util.update(mnthattendance);
		                          }
		                   }   
		              }  
                  }
             if(folder.exists()){
            	 File del	        =	new File(filePath,fileName);
            	del.delete();
             }
             if((flag==true && summaryflag==true) || (flag==false && summaryflag==false)){
        		 request.setAttribute("status", "Upload File Successfully");
        	  }else{
        		 request.setAttribute("status", "Upload File Failed");
        	 }
            }catch(JsonIOException e) {
		 util.printStackTraceMessage(e);
		 log.error(e);
		 request.setAttribute("status", "Upload File Failed");
		 return mapping.findForward("failure");
	    }
		return mapping.findForward("success");	
	}
	
	public ActionForward downloadSampleExcelTemplate(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			System.out.println("downloadSampleExcelTemplate---#############--->:");
			HSSFWorkbook workbook = new HSSFWorkbook();
	        HSSFSheet sheet = workbook.createSheet("GoodsReceive");
	        Row headerRow = sheet.createRow(0);
	        String Date			=	request.getParameter("date");
	        CellStyle headerStyle = workbook.createCellStyle();
	        headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
	        headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	        headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
	        
	        org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
	        headerFont.setFontHeightInPoints((short) 12);
	        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        headerStyle.setFont((org.apache.poi.ss.usermodel.Font) headerFont);
	        
	        int i=0;
	        if(Date != null && !Date.equals("")){
	        String dateValidate[] = Date.split("/");
            
            int month = Integer.parseInt(dateValidate[0]);
            int year = Integer.parseInt(dateValidate[1]);
            boolean leap = false;
            
            if (year % 4 == 0) {
                if (year % 100 == 0) {
	                   if (year % 400 == 0)
	                	   leap = true;
	                   else
	                	   leap = false;
                }
                else
                leap = true;
            }
            else {
         	   leap = false;
            }
            if (leap && month == 2) {
         	   	System.out.println(year + " is a leap year.3944");
            		for (String header : NeuraConstants.employeeAttendanceColumnnHeaders29) {
        	        	Cell headerCell = headerRow.createCell(i);
        	            headerCell.setCellValue(header);
        	            headerCell.setCellStyle(headerStyle);
        	        	i++;
        			}
            }else if(month == 2){
         	   System.out.println(year + " is not a leap year.3953");
         		   for (String header : NeuraConstants.employeeAttendanceColumnnHeaders28) {
         			   Cell headerCell = headerRow.createCell(i);
         			   headerCell.setCellValue(header);
         			   headerCell.setCellStyle(headerStyle);
         			   i++;
      			   }
            }else if(month % 2 == 0) {
        		   for (String header : NeuraConstants.employeeAttendanceColumnnHeaders30) {
       	        	Cell headerCell = headerRow.createCell(i);
       	            headerCell.setCellValue(header);
       	            headerCell.setCellStyle(headerStyle);
       	        	i++;
       			}
          	   }else {
          		  for (String header : NeuraConstants.employeeAttendanceColumnnHeaders31) {
       	        	Cell headerCell = headerRow.createCell(i);
       	            headerCell.setCellValue(header);
       	            headerCell.setCellStyle(headerStyle);
       	        	i++;
       			}
          	   }
	        }else {
	        
		        for (String header : NeuraConstants.employeeAttendanceColumnnHeaders30) {
		        	Cell headerCell = headerRow.createCell(i);
		            headerCell.setCellValue(header);
		            headerCell.setCellStyle(headerStyle);
		        	i++;
				}
	        }
	        
	        //Setting Auto Column Width
	        for (int j = 0; j < NeuraConstants.employeeAttendanceColumnnHeaders31.size(); j++) {
	            sheet.autoSizeColumn(j);
	            sheet.setColumnWidth(j,sheet.getColumnWidth(j)*17/10);
	        }
	        
			response.setHeader("Content-Disposition", "attachment; filename=Emp_attendance_template.xls");
	        ServletOutputStream out = response.getOutputStream();
	        workbook.write(out);
	        out.flush();
	        out.close();
		} catch (Exception e) {
			log.error(e);
			util.printStackTraceMessage(e);
		}
		if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
    }
	
	public ActionForward getHolidayList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			SimpleDateFormat sdf 	= 	new SimpleDateFormat("dd/MM/yyyy");
			List<MasterHrHolidayCalendarTbl> holidayList = dao.getHolidayList();
			
			JsonArray ccArray		 		= 	null;
			JsonObject ccRow				=	null;
			if(holidayList!=null && holidayList.size()>0){
				ccArray		 		= 	new JsonArray();
				for(MasterHrHolidayCalendarTbl cc:holidayList){
					ccRow			=	new JsonObject();
					if(cc.getHolidayDt()!=null){
						ccRow.addProperty("holidaydt",sdf.format(cc.getHolidayDt()));
					}else{
						ccRow.addProperty("holidaydt","");
					}
					if(cc.getHolidayDesc()!=null ){
						ccRow.addProperty("holidayDesc",cc.getHolidayDesc());
					}else{
						ccRow.addProperty("holidayDesc","");
					}
					if(cc.getHolidayDay()!=null){
						ccRow.addProperty("holidayDay",cc.getHolidayDay());
					}else{
						ccRow.addProperty("holidayDay","");
					}
					ccArray.add(ccRow);
				}
			holidayList.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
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
	
	public ActionForward getExcelData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String date1		=	"";
		Date date			=	null;
	    try{
	    	if(request.getParameter("date")!=null){
	    		date1		=	request.getParameter("date");
	    	}
	        list	=	dao.getEmployeeAttendantData(date1);
		    request.setAttribute("date", date);
	    	request.setAttribute("employeeAttendanceData", list);
	    	request.setAttribute("export", "export");
		    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
	public ActionForward saveShiftTimings(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean check               =   true ;
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmployeeProfDetailsTbl  empprof	= null; 
		EmpShiftDetailsTimingsTbl empshift	=	null;
		MasterHrDepartmentTbl	dept	=	null;
		MasterPositionTbl		position	=	null;
		MasterShiftTimingTbl	shifttime	=null;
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
			     	//	Shift Timings 
						empshift				= new EmpShiftDetailsTimingsTbl();
					if(request.getParameter("shiftEmpFstName")!=null && !request.getParameter("shiftEmpFstName").equalsIgnoreCase("")){
						 check			=	dao.checkRecordAvailability2(request.getParameter("shiftEmpFstName"));
					}
					if(check){
			
		            if(request.getParameter("shiftEmpId")!=null && !request.getParameter("shiftEmpId").equalsIgnoreCase("")){
		            	 empprof  =  new EmployeeProfDetailsTbl();
		            	empprof.setEmployeeId(request.getParameter("shiftEmpId"));
		            	empshift.setEmployeeProfDetailsTbl(empprof);
			        }
					if(request.getParameter("shiftEmpName")!=null && !request.getParameter("shiftEmpName").equalsIgnoreCase("")){
						empshift.setEmpFirstName(request.getParameter("shiftEmpName"));
					}
					if(request.getParameter("shiftDepartment")!=null && !request.getParameter("shiftDepartment").equalsIgnoreCase("")){
						dept = new MasterHrDepartmentTbl();
						dept.setDeptHrId(Integer.parseInt(request.getParameter("shiftDepartment")));
						empshift.setMasterHrDepartmentTbl(dept);
					}
					if(request.getParameter("shiftPosition")!=null && !request.getParameter("shiftPosition").equalsIgnoreCase("")){
						  position = new MasterPositionTbl();
						position.setPositionId(Long.parseLong(request.getParameter("shiftPosition")));
						empshift.setMasterPositionTbl(position);
					}
					if(request.getParameter("shiftStartDate")!=null && !request.getParameter("shiftStartDate").equalsIgnoreCase("")){
						empshift.setShiftStartDate(util.convertStringToDateFormat(request.getParameter("shiftStartDate")));
					}
					if(request.getParameter("shiftEndDate")!=null && !request.getParameter("shiftEndDate").equalsIgnoreCase("")){
						empshift.setShiftEndDate(util.convertStringToDateFormat(request.getParameter("shiftEndDate")));
					}
					//master_shift_timing_tbl
					if(request.getParameter("shiftid")!=null && !request.getParameter("shiftid").equals("")){
						shifttime	= new MasterShiftTimingTbl();
						shifttime.setEmpShiftId(Integer.parseInt(request.getParameter("shiftid")));
						empshift.setMasterShiftTimingTbl(shifttime);
					}
					if(request.getParameter("weeklyWorkDays")!=null && !request.getParameter("weeklyWorkDays").equalsIgnoreCase("")){
						empshift.setWeeklyWorkingDays(Long.parseLong(request.getParameter("weeklyWorkDays")));
					}
					if(request.getParameter("dailyWorkHrs")!=null && !request.getParameter("dailyWorkHrs").equalsIgnoreCase("")){
						empshift.setDailyWorkingHours(Long.parseLong(request.getParameter("dailyWorkHrs")));
					}
					if(request.getParameter("weeklyWorkHrs")!=null && !request.getParameter("weeklyWorkHrs").equalsIgnoreCase("")){
						empshift.setWeeklyWorkingHours(Long.parseLong(request.getParameter("weeklyWorkHrs")));
					}
					if(request.getParameter("monthlyWorkHrs")!=null && !request.getParameter("monthlyWorkHrs").equalsIgnoreCase("")){
						empshift.setMonthlyWorkingHours(Long.parseLong(request.getParameter("monthlyWorkHrs")));
					}
					if(request.getParameter("monthlyWorkDays")!=null && !request.getParameter("monthlyWorkDays").equalsIgnoreCase("")){
						empshift.setMonthlyWorkingDays(Long.parseLong(request.getParameter("monthlyWorkDays")));
					}
					
					
					empshift.setGeneratedBy(genBy);
					empshift.setGeneratedDate(date);
					empshift.setGeneratedTime(cal.getTime());
					boolean flag = util.save(empshift);
					
					
			       if(flag){
				        request.setAttribute("status", "Shift Timings Created Successfully ");
			         }
				}
			       else{
			           request.setAttribute("status", "Shift Timings Already Created ");	  
			          }
		 }catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	public ActionForward searchShiftTimings(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String empId						=	"";
			EmpShiftDetailsTimingsTbl empperBean	=	null;
		 	if(request.getParameter("shiftEmpId")!=null && !request.getParameter("shiftEmpId").equals("")){
		    	empId	=	request.getParameter("shiftEmpId");
		    }
		 	empperBean 									= 	(EmpShiftDetailsTimingsTbl)util.getObjectWithTwoConditions("EmpShiftDetailsTimingsTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
		    if(empperBean!=null){
				request.setAttribute("empperBean",empperBean);
				request.setAttribute("perempId", empId);
			}else{
				request.setAttribute("status","No record found");				
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward updateShiftTimings(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		EmpShiftDetailsTimingsTbl empshift	=	null;
		MasterHrDepartmentTbl	dept	=	null;
		MasterPositionTbl		position	=	null;
		MasterShiftTimingTbl	shifttime	=null;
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
					if(request.getParameter("timeshiftEmpId")!=null && !request.getParameter("timeshiftEmpId").equals("")){
						
					if(request.getParameter("timeshiftEmpId")!=null && !request.getParameter("timeshiftEmpId").equals("")){
						empshift 	= (EmpShiftDetailsTimingsTbl)util.getObjectWithTwoConditions("EmpShiftDetailsTimingsTbl", "empShiftDetailsId", request.getParameter("timeshiftEmpId"), "", "");
						}else{
							empshift	=	new EmpShiftDetailsTimingsTbl();
						}
					if(empshift!=null){
					if(request.getParameter("shiftDepartment")!=null && !request.getParameter("shiftDepartment").equalsIgnoreCase("")){
						dept = new MasterHrDepartmentTbl();
						dept.setDeptHrId(Integer.parseInt(request.getParameter("shiftDepartment")));
						empshift.setMasterHrDepartmentTbl(dept);
					}
					if(request.getParameter("shiftPosition")!=null && !request.getParameter("shiftPosition").equalsIgnoreCase("")){
						  position = new MasterPositionTbl();
						position.setPositionId(Long.parseLong(request.getParameter("shiftPosition")));
						empshift.setMasterPositionTbl(position);
					}
					if(request.getParameter("shiftStartDate")!=null && !request.getParameter("shiftStartDate").equalsIgnoreCase("")){
						empshift.setShiftStartDate(util.convertStringToDateFormat(request.getParameter("shiftStartDate")));
					}
					if(request.getParameter("shiftEndDate")!=null && !request.getParameter("shiftEndDate").equalsIgnoreCase("")){
						empshift.setShiftEndDate(util.convertStringToDateFormat(request.getParameter("shiftEndDate")));
					}
					//master_shift_timing_tbl
					if(request.getParameter("shiftid")!=null && !request.getParameter("shiftid").equals("")){
						shifttime	= new MasterShiftTimingTbl();
						shifttime.setEmpShiftId(Integer.parseInt(request.getParameter("shiftid")));
						empshift.setMasterShiftTimingTbl(shifttime);
					}
					if(request.getParameter("weeklyWorkDays")!=null && !request.getParameter("weeklyWorkDays").equalsIgnoreCase("")){
						empshift.setWeeklyWorkingDays(Long.parseLong(request.getParameter("weeklyWorkDays")));
					}
					if(request.getParameter("dailyWorkHrs")!=null && !request.getParameter("dailyWorkHrs").equalsIgnoreCase("")){
						empshift.setDailyWorkingHours(Long.parseLong(request.getParameter("dailyWorkHrs")));
					}
					if(request.getParameter("weeklyWorkHrs")!=null && !request.getParameter("weeklyWorkHrs").equalsIgnoreCase("")){
						empshift.setWeeklyWorkingHours(Long.parseLong(request.getParameter("weeklyWorkHrs")));
					}
					if(request.getParameter("monthlyWorkHrs")!=null && !request.getParameter("monthlyWorkHrs").equalsIgnoreCase("")){
						empshift.setMonthlyWorkingHours(Long.parseLong(request.getParameter("monthlyWorkHrs")));
					}
					if(request.getParameter("monthlyWorkDays")!=null && !request.getParameter("monthlyWorkDays").equalsIgnoreCase("")){
						empshift.setMonthlyWorkingDays(Long.parseLong(request.getParameter("monthlyWorkDays")));
					}
					
				}	
					empshift.setGeneratedBy(genBy);
					empshift.setGeneratedDate(date);
					empshift.setGeneratedTime(cal.getTime());
					 boolean flag = util.update(empshift);
					
					
			       if(flag){
				        request.setAttribute("status", "Shift Timings Updated Successfully ");
			         }
			       else{
			           request.setAttribute("status", "Shift Timings Failed to Updated ");	  
			          }
				}
		 }catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchEmpLeavesEarned(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String empId						=	"";
			EmpMonthAttendanceTbl empLevBean	=	null;
		 	if(request.getParameter("empLevId")!=null && !request.getParameter("empLevId").equals("")){
		    	empId	=	request.getParameter("empLevId");
		    }
		 	empLevBean 									= 	(EmpMonthAttendanceTbl)util.getObjectWithTwoConditions("EmpMonthAttendanceTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
		    if(empLevBean!=null){
				request.setAttribute("empLevBean",empLevBean);
				request.setAttribute("empLevId", empId);
			}else{
				request.setAttribute("status","No record found");				
			}	  
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward generatePaySlip(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			if(request.getParameter("ppEmpId")!=null && !request.getParameter("ppEmpId").equalsIgnoreCase("")){
			}
			if(request.getParameter("Month")!=null && !request.getParameter("Month").equalsIgnoreCase("")){
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward PrintPP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		
		String ppId	="";
		String ppEmpId = "";
		String month = "";
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
	
		EmployeeProfDetailsTbl bean              		=	(EmployeeProfDetailsTbl)form;
		try{
			HttpSession session 	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String empid = request.getParameter("ppEmpId");
			bean.setEmployeeId(empid);
			if(request.getParameter("ppEmpId")!=null && !request.getParameter("ppEmpId").equalsIgnoreCase("")){
				ppEmpId = request.getParameter("ppEmpId");
			}
			if(request.getParameter("Month")!=null && !request.getParameter("Month").equalsIgnoreCase("")){
				month = request.getParameter("Month");
			}  
			  
			   String EmployeeId="";
			   String EmpName="";
			   Double presentDays=0.0;
			   Double weekOffs=0.0;
			   Double  totalWorkedDays=0.0;
			   Double lopDays=0.0;
			   Double sl=0.0;
			   Double cl=0.0;
			   Double ml=0.0;
			   Long grandTotal=0l;
			   Long totalAmount=0l;
			   String designDesc="";
			   String deptHrDesc="";
			   Long bankAc=0l;
			   String bankBranch="";
			   Long houseRent=0l;
			   Long convAllowance=0l;
			   Long eduAllowance=0l;
			   Long medicalAllowance=0l;
			   Long transportAllowance=0l;
			   Long mealCoupon=0l;
			   Long otherAllowance=0l;
			   Long splAllowance=0l;
			   Long basicSalary=0l;
			   Long Epf=0l;
			   Long employeePf=0l;
			   Long professionalTax=0l;
			   Long insurance=0l;
			   Long tds=0l;
			   Long otherDeduction=0l;
			   String pfNo="";
			   String dateOfJoining="";
			   String  arrears = "";
			   String otherAddAllowance = "" ;
			   String extraHourAllowance = "";
			   
				ArrayList<Object[]> list = null;
				
				list  = dao.getEmpAttendanceAndSalaryDetails1(ppEmpId,month);
				
				if (list != null && list.size() > 0) {
					for (Object[] bean1 : list) {
						
						if (bean1[0] != null && !bean1[0].equals("")) {
							EmployeeId=bean1[0].toString();
						} else {
							EmployeeId="";
						}
						if (bean1[1] != null && !bean1[1].equals("")) {
							EmpName=bean1[1].toString();
						} else {
							EmpName="";
						}
						if (bean1[2] != null && !bean1[2].equals("")) {
							presentDays=(Double) bean1[2];
						} else {
							presentDays= 0.0;
						}
						if (bean1[3] != null && !bean1[3].equals("")) {
							weekOffs=(Double) bean1[3];
						} else {
							weekOffs= 0.0;
						}
						if (bean1[4] != null && !bean1[4].equals("")) {
							lopDays=(Double) bean1[4];
						}  else {
							lopDays= 0.0;
						}
						if (bean1[5] != null && !bean1[5].equals("")) {
						}  else {
						}
						if (bean1[6] != null && !bean1[6].equals("")) {
							sl=(Double) bean1[6];
						} else {
							sl= 0.0;
						}
						if (bean1[7] != null && !bean1[7].equals("")) {
							cl=(Double) bean1[7];
						} else {
							cl= 0.0;
						}
						if (bean1[8] != null && !bean1[8].equals("")) {
							grandTotal=(Long) bean1[8];
						}
						if (bean1[9] != null && !bean1[9].equals("")) {
							totalAmount=(Long) bean1[9];
						} 
						if (bean1[11] != null && !bean1[11].equals("")) {
							designDesc=bean1[11].toString();
						}else {
							designDesc= "";
						}
						if (bean1[12] != null && !bean1[12].equals("")) {
							deptHrDesc=bean1[12].toString();
						}else {
							deptHrDesc= "";
						}
						if (bean1[13] != null && !bean1[13].equals("")) {
							bankAc=(Long) bean1[13];
						} 
						if (bean1[14] != null && !bean1[14].equals("")) {
							bankBranch=bean1[14].toString();
						} else {
							bankBranch= "";
						}
						if (bean1[15] != null && !bean1[15].equals("")) {
							totalWorkedDays=(Double) bean1[15];
						} else {
							totalWorkedDays= 0.0;
						}
						if (bean1[16] != null && !bean1[16].equals("")) {
							houseRent=(Long) bean1[16];
						}
						if (bean1[17] != null && !bean1[17].equals("")) {
							convAllowance=(Long) bean1[17];
						} 
						if (bean1[18] != null && !bean1[18].equals("")) {
							eduAllowance=(Long) bean1[18];
						} 
						if (bean1[19] != null && !bean1[19].equals("")) {
							medicalAllowance=(Long) bean1[19];
						} 
						if (bean1[20] != null && !bean1[20].equals("")) {
							transportAllowance=(Long) bean1[20];
						} 
						if (bean1[21] != null && !bean1[21].equals("")) {
							mealCoupon=(Long) bean1[21];
						} 
						if (bean1[22] != null && !bean1[22].equals("")) {
							otherAllowance=(Long) bean1[22];
						} 
						if (bean1[23] != null && !bean1[23].equals("")) {
							splAllowance=(Long) bean1[23];
						} 
						if (bean1[24] != null && !bean1[24].equals("")) {
							basicSalary=(Long) bean1[24];
						} 
						if (bean1[25] != null && !bean1[25].equals("")) {
							Epf=(Long) bean1[25];
						} 
						if (bean1[26] != null && !bean1[26].equals("")) {
							employeePf=(Long) bean1[26];
						} 
						if (bean1[27] != null && !bean1[27].equals("")) {
							professionalTax=(Long) bean1[27];
						} 
						if (bean1[28] != null && !bean1[28].equals("")) {
							insurance=(Long) bean1[28];
						} 
						if (bean1[29] != null && !bean1[29].equals("")) {
							tds=(Long) bean1[29];
						} 
						if (bean1[30] != null && !bean1[30].equals("")) {
							otherDeduction=(Long) bean1[30];
						} 
						if (bean1[31] != null && !bean1[31].equals("")) {
							pfNo= bean1[31].toString();
						}else {
							pfNo= "";
						}
						if (bean1[32] != null && !bean1[32].equals("")) {
							dateOfJoining= sdf1.format(bean1[32]);
						}
						//maternity leave
						if (bean1[33] != null && !bean1[33].equals("")) {
							ml=(Double) bean1[33];
						} else {
							ml= 0.0;
						}
						if (bean1[34] != null && !bean1[34].equals("")) {
							arrears = bean1[34].toString();
						} else {
							arrears ="";
						}
						if (bean1[35] != null && !bean1[35].equals("")) {
							otherAddAllowance = bean1[35].toString();
						} else {
							otherAddAllowance ="";
						}
						if (bean1[36] != null && !bean1[36].equals("")) {
							extraHourAllowance = bean1[36].toString();
						} else {
							extraHourAllowance ="";
						}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str = str+"/Prints/EmployeeReport"+bean.getEmployeeId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
		    Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pForm			=	new Paragraph("SALARY FOR THE MONTH AND YEAR OF-"+month ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pForm);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
	        document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.35f,0.35f,0.25f,0.25f};
			PdfPTable table = new PdfPTable(widths);
			table.setWidthPercentage(100);
			
			Paragraph ah1  = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah2  = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah3  = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah4  = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah11 = new Paragraph("Leaves Taken" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph ah22 = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			table.addCell(ah1);
			table.addCell(ah2);
			table.addCell(ah3);
			table.addCell(ah4);
			table.addCell(ah11);
			table.addCell(ah22);
			
			table.getDefaultCell().setBorder(PdfPCell.RECTANGLE);
			Paragraph a1  =	new Paragraph("Employee ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a2  =	new  Paragraph(""+EmployeeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a3  =	new Paragraph("CTC :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a4  =	new  Paragraph(""+grandTotal,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a11 =	new Paragraph("ML :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a22 =	new  Paragraph(""+ml,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a11);
			table.addCell(a22);
			
			Paragraph b1 =new  Paragraph("Employee Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b2 =new  Paragraph(""+EmpName,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b3 =new  Paragraph("Date Of Joining :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b4 =new  Paragraph(""+dateOfJoining,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b11 =new  Paragraph("SL :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b22 =new  Paragraph(""+sl,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b11);
			table.addCell(b22);
			
			Paragraph c1 =new  Paragraph("Desgination :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new  Paragraph(""+designDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new  Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new  Paragraph(""+deptHrDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c11 =new  Paragraph("CL :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c22 =new  Paragraph(""+cl,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c11);
			table.addCell(c22);
			
			Paragraph d1 = new Paragraph("Bank A/C No. :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d2 =new  Paragraph(""+bankAc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d3 = new Paragraph("Bank Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d4 = new Paragraph(""+bankBranch,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d11 = new Paragraph("Comp-Off :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d22 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d11);
			table.addCell(d22);
			
			Paragraph e1 =new  Paragraph("PF Account No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e2 =new  Paragraph(""+pfNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e3 = new Paragraph("No. of Days Present :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e4 = new Paragraph(""+presentDays,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e11 =new  Paragraph("LOP",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e22 =new  Paragraph(""+Math.round(lopDays),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			table.addCell(e11);
			table.addCell(e22);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			
			//total Amount caluculation
			Double TotalDaysofpresentMonth=0.0;
			TotalDaysofpresentMonth=totalWorkedDays+weekOffs;
			Double PerDaySalary=0.0;
			PerDaySalary=grandTotal/TotalDaysofpresentMonth;//perday salary of employee
			Double totalmonthLop=0.0;
			totalmonthLop=PerDaySalary*lopDays;
			Long AMOUNT1=0l;
			AMOUNT1 = basicSalary+houseRent+convAllowance+medicalAllowance+eduAllowance+transportAllowance+mealCoupon+splAllowance+otherAllowance;
			Double AMOUNT2=0.0;
			AMOUNT2 =employeePf+totalmonthLop+professionalTax+insurance+tds+otherDeduction;
			Long AMOUNT3=0l;
			AMOUNT3 = totalAmount;
			Double NetPay=0.0;
			NetPay=AMOUNT1-AMOUNT2+AMOUNT3;
			Long TotalSalary=0l;
			TotalSalary= AMOUNT1+Epf;
			
			float[] widthsDR={0.15f,0.15f,0.15f,0.15f,0.15f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(Rectangle.LEFT | Rectangle.RIGHT | Rectangle.TOP | Rectangle.BOTTOM);
			table1.setWidthPercentage(100); 
			
			Paragraph k1 = new Paragraph("EARNINGS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k2 = new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k3 = new Paragraph("DEDUCTIONS ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k4 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k5 = new Paragraph("ADDITIONAL PAYMENTS ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k6 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			table1.addCell(k4);
			table1.addCell(k5);
			table1.addCell(k6);
			
			PdfPCell  k1a  = new PdfPCell(new Paragraph("Basic",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2a  = new PdfPCell(new Paragraph(""+basicSalary,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3a  = new PdfPCell(new Paragraph("ProvidentFund",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4a  = new PdfPCell(new Paragraph(" "+employeePf,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5a  = new PdfPCell(new Paragraph("Arrears",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6a  = new PdfPCell(new Paragraph(" "+arrears,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1a.disableBorderSide(Rectangle.BOX);
			k2a.disableBorderSide(Rectangle.BOX);
			k3a.disableBorderSide(Rectangle.BOX);
			k4a.disableBorderSide(Rectangle.BOX);
			k5a.disableBorderSide(Rectangle.BOX);
			k6a.disableBorderSide(Rectangle.BOX);
			k1a.setBorder(Rectangle.LEFT);
			k2a.setBorder(Rectangle.LEFT);
			k3a.setBorder(Rectangle.LEFT);
			k4a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1a);
			table1.addCell(k2a);
			table1.addCell(k3a);
			table1.addCell(k4a);
			table1.addCell(k5a);
			table1.addCell(k6a);
			
			PdfPCell  k1b  = new PdfPCell(new Paragraph("H.R.A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2b  = new PdfPCell(new Paragraph(""+Math.round(houseRent),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3b  = new PdfPCell(new Paragraph("LOP",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4b  = new PdfPCell(new Paragraph(" "+Math.round(totalmonthLop),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5b  = new PdfPCell(new Paragraph("Other Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6b  = new PdfPCell(new Paragraph(" "+otherAddAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1b.disableBorderSide(Rectangle.BOX);
			k2b.disableBorderSide(Rectangle.BOX);
			k3b.disableBorderSide(Rectangle.BOX);
			k4b.disableBorderSide(Rectangle.BOX);
			k5b.disableBorderSide(Rectangle.BOX);
			k6b.disableBorderSide(Rectangle.BOX);
			k1b.setBorder(Rectangle.LEFT);
			k2b.setBorder(Rectangle.LEFT);
			k3b.setBorder(Rectangle.LEFT);
			k4b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1b);
			table1.addCell(k2b);
			table1.addCell(k3b);
			table1.addCell(k4b);
			table1.addCell(k5b);
			table1.addCell(k6b);
			
			PdfPCell  k1c  = new PdfPCell(new Paragraph("Conveyance Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2c  = new PdfPCell(new Paragraph(""+convAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3c  = new PdfPCell(new Paragraph("ESIC",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4c  = new PdfPCell(new Paragraph(" "+insurance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5c  = new PdfPCell(new Paragraph("Extra Hour Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6c  = new PdfPCell(new Paragraph(" "+extraHourAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1c.disableBorderSide(Rectangle.BOX);
			k2c.disableBorderSide(Rectangle.BOX);
			k3c.disableBorderSide(Rectangle.BOX);
			k4c.disableBorderSide(Rectangle.BOX);
			k5c.disableBorderSide(Rectangle.BOX);
			k6c.disableBorderSide(Rectangle.BOX);
			k1c.setBorder(Rectangle.LEFT);
			k2c.setBorder(Rectangle.LEFT);
			k3c.setBorder(Rectangle.LEFT);
			k4c.setBorder(Rectangle.LEFT);
			k5c.setBorder(Rectangle.LEFT);
			k6c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1c);
			table1.addCell(k2c);
			table1.addCell(k3c);
			table1.addCell(k4c);
			table1.addCell(k5c);
			table1.addCell(k6c);
			
			PdfPCell  k1d  = new PdfPCell(new Paragraph("Medical Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2d  = new PdfPCell(new Paragraph(""+medicalAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3d  = new PdfPCell(new Paragraph("Prof Tax",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4d  = new PdfPCell(new Paragraph(" "+professionalTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5d  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6d  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1d.disableBorderSide(Rectangle.BOX);
			k2d.disableBorderSide(Rectangle.BOX);
			k3d.disableBorderSide(Rectangle.BOX);
			k4d.disableBorderSide(Rectangle.BOX);
			k5d.disableBorderSide(Rectangle.BOX);
			k6d.disableBorderSide(Rectangle.BOX);
			k1d.setBorder(Rectangle.LEFT);
			k2d.setBorder(Rectangle.LEFT);
			k3d.setBorder(Rectangle.LEFT);
			k4d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1d);
			table1.addCell(k2d);
			table1.addCell(k3d);
			table1.addCell(k4d);
			table1.addCell(k5d);
			table1.addCell(k6d);
			
			PdfPCell  k1e  = new PdfPCell(new Paragraph("Education Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2e  = new PdfPCell(new Paragraph(""+eduAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3e  = new PdfPCell(new Paragraph("TDS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4e  = new PdfPCell(new Paragraph(" "+tds,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5e  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6e  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1e.disableBorderSide(Rectangle.BOX);
			k2e.disableBorderSide(Rectangle.BOX);
			k3e.disableBorderSide(Rectangle.BOX);
			k4e.disableBorderSide(Rectangle.BOX);
			k5e.disableBorderSide(Rectangle.BOX);
			k6e.disableBorderSide(Rectangle.BOX);
			k1e.setBorder(Rectangle.LEFT);
			k2e.setBorder(Rectangle.LEFT);
			k3e.setBorder(Rectangle.LEFT);
			k4e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			//k4e.setBorder(Rectangle.RIGHT);
			table1.addCell(k1e);
			table1.addCell(k2e);
			table1.addCell(k3e);
			table1.addCell(k4e);
			table1.addCell(k5e);
			table1.addCell(k6e);
			
			PdfPCell  k1f  = new PdfPCell(new Paragraph("Transport Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2f  = new PdfPCell(new Paragraph(""+transportAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3f  = new PdfPCell(new Paragraph("OtherDeduction",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4f  = new PdfPCell(new Paragraph(" "+Math.round(otherDeduction),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5f  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6f  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1f.disableBorderSide(Rectangle.BOX);
			k2f.disableBorderSide(Rectangle.BOX);
			k3f.disableBorderSide(Rectangle.BOX);
			k4f.disableBorderSide(Rectangle.BOX);
			k5f.disableBorderSide(Rectangle.BOX);
			k6f.disableBorderSide(Rectangle.BOX);
			k1f.setBorder(Rectangle.LEFT);
			k2f.setBorder(Rectangle.LEFT);
			k3f.setBorder(Rectangle.LEFT);
			k4f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1f);
			table1.addCell(k2f);
			table1.addCell(k3f);
			table1.addCell(k4f);
			table1.addCell(k5f);
			table1.addCell(k6f);
			
			PdfPCell  k1g  = new PdfPCell(new Paragraph("Meal Coupon",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2g  = new PdfPCell(new Paragraph(""+mealCoupon,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			
			k1g.disableBorderSide(Rectangle.BOX);
			k2g.disableBorderSide(Rectangle.BOX);
			k3g.disableBorderSide(Rectangle.BOX);
			k4g.disableBorderSide(Rectangle.BOX);
			k5g.disableBorderSide(Rectangle.BOX);
			k6g.disableBorderSide(Rectangle.BOX);
			k1g.setBorder(Rectangle.LEFT);
			k2g.setBorder(Rectangle.LEFT);
			k3g.setBorder(Rectangle.LEFT);
			k4g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			//k4g.setBorder(Rectangle.RIGHT);
			table1.addCell(k1g);
			table1.addCell(k2g);
			table1.addCell(k3g);
			table1.addCell(k4g);
			table1.addCell(k5g);
			table1.addCell(k6g);
			
			PdfPCell  k1h  = new PdfPCell(new Paragraph("Spl. Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2h  = new PdfPCell(new Paragraph(""+splAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1h.disableBorderSide(Rectangle.BOX);
			k2h.disableBorderSide(Rectangle.BOX);
			k3h.disableBorderSide(Rectangle.BOX);
			k4h.disableBorderSide(Rectangle.BOX);
			k5h.disableBorderSide(Rectangle.BOX);
			k6h.disableBorderSide(Rectangle.BOX);
			k1h.setBorder(Rectangle.LEFT);
			k2h.setBorder(Rectangle.LEFT);
			k3h.setBorder(Rectangle.LEFT);
			k4h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1h);
			table1.addCell(k2h);
			table1.addCell(k3h);
			table1.addCell(k4h);
			table1.addCell(k5h);
			table1.addCell(k6h);
			
			PdfPCell  k1i  = new PdfPCell(new Paragraph("Other Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2i  = new PdfPCell(new Paragraph(""+otherAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1i.disableBorderSide(Rectangle.BOX);
			k2i.disableBorderSide(Rectangle.BOX);
			k3i.disableBorderSide(Rectangle.BOX);
			k4i.disableBorderSide(Rectangle.BOX);
			k5i.disableBorderSide(Rectangle.BOX);
			k6i.disableBorderSide(Rectangle.BOX);
			k1i.setBorder(Rectangle.LEFT);
			k2i.setBorder(Rectangle.LEFT);
			k3i.setBorder(Rectangle.LEFT);
			k4i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1i);
			table1.addCell(k2i);
			table1.addCell(k3i);
			table1.addCell(k4i);
			table1.addCell(k5i);
			table1.addCell(k6i);
			
			PdfPCell  k11a  = new PdfPCell(new Paragraph("Total Gross Salary",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k22a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT1),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k33a  = new PdfPCell(new Paragraph("Total Deductions",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k44a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT2),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k55a  = new PdfPCell(new Paragraph("Extra payments",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k66a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT3),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			table1.addCell(k11a);
			table1.addCell(k22a);
			table1.addCell(k33a);
			table1.addCell(k44a);
			table1.addCell(k55a);
			table1.addCell(k66a);
			
			
			PdfPCell  k11b  = new PdfPCell(new Paragraph("Empr Provident Fund",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k22b  = new PdfPCell(new Paragraph(""+Epf,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k33b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k44b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k55b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k66b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			table1.addCell(k11b);
			table1.addCell(k22b);
			table1.addCell(k33b);
			table1.addCell(k44b);
			table1.addCell(k55b);
			table1.addCell(k66b);
			
			PdfPCell  r1  = new PdfPCell(new  Paragraph("Total Salary",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  r2  = new PdfPCell(new  Paragraph(" "+Math.round(TotalSalary),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  r3  = new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r4  = new PdfPCell(new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r5  = new PdfPCell(new  Paragraph("NET PAY:",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r6  = new PdfPCell(new  Paragraph(" "+Math.round(NetPay),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			r5.setBackgroundColor (new Color (255,255,128));
			r6.setBackgroundColor (new Color (255,255,128));
			table1.addCell(r1);
			table1.addCell(r2);
			table1.addCell(r3);
			table1.addCell(r4);
			table1.addCell(r5);
			table1.addCell(r6);
			document.add(table1);
			
			
			float[] width={0.28f,0.35f,0.35f,0.35f,0.25f,0.40f};
			PdfPTable table22 = new PdfPTable(width);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			
			PdfPCell  k1j  = new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2j  = new PdfPCell(new Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			
			table22.addCell(k1j);
			table22.addCell(k2j);
			document.add(table22);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));

			float[] widthsDRR={0.15f,0.15f,0.15f,0.15f,0.15f,0.35f};
			PdfPTable table23 = new PdfPTable(widthsDRR);
			//table1.getDefaultCell().setBorder(Rectangle.LEFT | Rectangle.RIGHT | Rectangle.TOP | Rectangle.BOTTOM);
			table23.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table23.setWidthPercentage(100);
			
			Paragraph k11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k22 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k33 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k44 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k55 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k66 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			
			table23.addCell(k11);
			table23.addCell(k22);
			table23.addCell(k33);
			table23.addCell(k44);
			table23.addCell(k55);
			table23.addCell(k66);
			document.add(table23);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			String st1="THE DOCUMENT IS AUTOGENARATED BY THE SYSTEM";
			Paragraph para1 =new  Paragraph(""+st1,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para1);
			document.close();
			request.setAttribute("PrintEmpId",ppId);
			request.setAttribute("empid",empid);
			request.setAttribute("patbean",bean);
					}
				}else{
					request.setAttribute("status","No record found");				
				}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	public  String convertNumToWord(Integer n) {
	    	String s ="";
	    	s=numberToword((n / 1000000000)," Hundred");
	    	s=s+numberToword((n / 10000000) % 100, " crore");
	    	s=s+numberToword(((n / 100000) % 100), " lakh");
	    	s=s+numberToword(((n / 1000) % 100), " thousand");
	    	s=s+numberToword(((n / 100) % 10), " hundred");
	    	s=s+numberToword((n % 100), " ");
	    	return s;
	    }
	public String numberToword(int n, String ch) {
        String s="";
    	String one[] = {" ", " one", " two", " three", " four", " five", " six", " seven", " eight", " Nine", " ten", " eleven", " twelve", " thirteen", " fourteen", "fifteen", " sixteen", " seventeen", " eighteen", " nineteen"
        };
        String ten[] = {" ", " ", " twenty", " thirty", " forty", " fifty", " sixty", " seventy", " eighty", " ninety"};
        if (n > 19) {
        	s=s+ten[n / 10] +""+ one[n % 10];
        } else {
        	s=s+one[n];
        }
        if (n > 0) {
        	s=s+ch;
        }
        return s; 
    }
	
	public ActionForward MultipleEmpPrintPP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		
		
		String 	phone		=	"";
		String empIdRange1="";
		String empIdRange2="";
		int dep = 0;
		String month = "";
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");

		try{
			HttpSession session 	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			EmployeeProfDetailsTbl bean              		=	(EmployeeProfDetailsTbl)form;
			String empid1 = request.getParameter("empIdRange1");
			bean.setEmployeeId(empid1);

			if(request.getParameter("empIdRange1")!=null && !request.getParameter("empIdRange1").equalsIgnoreCase("")){
				empIdRange1 = request.getParameter("empIdRange1");
			}
			if(request.getParameter("empIdRange2")!=null && !request.getParameter("empIdRange2").equalsIgnoreCase("")){
				empIdRange2 = request.getParameter("empIdRange2");
			}
			if(request.getParameter("Month")!=null && !request.getParameter("Month").equalsIgnoreCase("")){
				month = request.getParameter("Month");
			}  
			
			if(request.getParameter("department")!=null && !request.getParameter("department").equalsIgnoreCase("")){
				
				dep = Integer.parseInt(request.getParameter("department"));
				
			}
			   String EmployeeId="";
			   String EmpName="";
			   Double presentDays=0.0;
			   Double weekOffs=0.0;
			   Double  totalWorkedDays=0.0;
			   Double lopDays=0.0;
			   Double sl=0.0;
			   Double cl=0.0;
			   Double ml=0.0;
			   Long grandTotal=0l;
			   Long totalAmount=0l;
			   String designDesc="";
			   String deptHrDesc="";
			   String bankAccnt = "";
			   String bankBranch="";
			   Long houseRent=0l;
			   Long convAllowance=0l;
			   Long eduAllowance=0l;
			   Long medicalAllowance=0l;
			   Long transportAllowance=0l;
			   Long mealCoupon=0l;
			   Long otherAllowance=0l;
			   Long splAllowance=0l;
			   Long basicSalary=0l;
			   Long Epf=0l;
			   Long employeePf=0l;
			   Long professionalTax=0l;
			   Long insurance=0l;
			   Long tds=0l;
			   Long otherDeduction=0l;
			   String pfNo="";
			   String dateOfJoining="";
			  String  arrears = "";
			  String otherAddAllowance = "" ;
			  String extraHourAllowance = "";
				ArrayList<Object[]> list = null;
				if(dep > 0 && empIdRange2 != null && empIdRange1 != null ) {
					
					list  = dao.getEmpAttendanceAndSalaryDtlsBasedOnDept(empIdRange1,empIdRange2,month,dep);
					
					
				}else if (dep > 0) {
					
					list = dao.getEmpWithDept(dep);
				} else {
				list  = dao.getEmpAttendanceAndSalaryDetails2(empIdRange1,empIdRange2,month);
				}
				
				ArrayList empIdlist1 = new ArrayList();
				StringBuffer empIdlist = new StringBuffer();
				if (list != null && list.size() > 0) {
					for (Object[] bean1 : list) {
						if (bean1[0] != null && !bean1[0].equals("")) {
							EmployeeId=bean1[0].toString();
							empIdlist.append(EmployeeId+"@");		
							
						} else {
							EmployeeId="";
						}
						if (bean1[1] != null && !bean1[1].equals("")) {
							EmpName=bean1[1].toString();
						} else {
							EmpName="";
						}
						if (bean1[2] != null && !bean1[2].equals("")) {
							presentDays=(Double) bean1[2];
						} else {
							presentDays= 0.0 ;
						} 
						if (bean1[3] != null && !bean1[3].equals("")) {
							weekOffs=(Double) bean1[3];
						} else {
							weekOffs=0.0;
						}
						if (bean1[4] != null && !bean1[4].equals("")) {
							lopDays=(Double) bean1[4];
						} else {
							lopDays=0.0;
						}
						if (bean1[5] != null && !bean1[5].equals("")) {
						} else {
						}
						if (bean1[6] != null && !bean1[6].equals("")) {
							sl=(Double) bean1[6];
						} else {
							sl=0.0;
						}
						if (bean1[7] != null && !bean1[7].equals("")) {
							cl=(Double) bean1[7];
						}else {
							cl=0.0;
						}
						if (bean1[8] != null && !bean1[8].equals("")) {
							grandTotal=(Long) bean1[8];
						} else {
							grandTotal=0l;
						} 
						//total additional payments
						if (bean1[9] != null && !bean1[9].equals("")) {
							totalAmount=(Long) bean1[9];
						} else {
							totalAmount= 0l;
						}
						if (bean1[11] != null && !bean1[11].equals("")) {
							designDesc=bean1[11].toString();
						}else {
							designDesc="";
						}
						if (bean1[12] != null && !bean1[12].equals("")) {
							deptHrDesc=bean1[12].toString();
						}else {
							deptHrDesc="";
						}
						if (bean1[13] != null && !bean1[13].equals("")) {
							bankAccnt = bean1[13].toString();
						} else {
							bankAccnt ="";
						}
						if (bean1[14] != null && !bean1[14].equals("")) {
							bankBranch=bean1[14].toString();
						}else {
							bankBranch="";
						}
						if (bean1[15] != null && !bean1[15].equals("")) {
							totalWorkedDays=(Double) bean1[15];
						} else {
							totalWorkedDays=0.0;
						}
						if (bean1[16] != null && !bean1[16].equals("")) {
							houseRent=(Long) bean1[16];
						} else {
							houseRent=0l;
						}
						if (bean1[17] != null && !bean1[17].equals("")) {
							convAllowance=(Long) bean1[17];
						} else {
							convAllowance=0l;
						}
						if (bean1[18] != null && !bean1[18].equals("")) {
							eduAllowance=(Long) bean1[18];
						} else {
							eduAllowance=0l;
						}
						if (bean1[19] != null && !bean1[19].equals("")) {
							medicalAllowance=(Long) bean1[19];
						} else {
							medicalAllowance=0l;
						}
						if (bean1[20] != null && !bean1[20].equals("")) {
							transportAllowance=(Long) bean1[20];
						}else {
							transportAllowance=0l;
						}
						if (bean1[21] != null && !bean1[21].equals("")) {
							mealCoupon=(Long) bean1[21];
						} else {
							mealCoupon=0l;
						}
						if (bean1[22] != null && !bean1[22].equals("")) {
							otherAllowance=(Long) bean1[22];
						}  else {
						otherAllowance=0l;
					}
						if (bean1[23] != null && !bean1[23].equals("")) {
							splAllowance=(Long) bean1[23];
						} else {
						splAllowance=0l;
					}
						if (bean1[24] != null && !bean1[24].equals("")) {
							basicSalary=(Long) bean1[24];
						} else {
						basicSalary=0l;
					}
						if (bean1[25] != null && !bean1[25].equals("")) {
							Epf=(Long) bean1[25];
						} else {
						Epf=0l;
					}
						if (bean1[26] != null && !bean1[26].equals("")) {
							employeePf=(Long) bean1[26];
						}  else {
						employeePf=0l;
					}
						if (bean1[27] != null && !bean1[27].equals("")) {
							professionalTax=(Long) bean1[27];
						}  else {
						professionalTax=0l;
					}
						if (bean1[28] != null && !bean1[28].equals("")) {
							insurance=(Long) bean1[28];
						} else {
						insurance=0l;
					}
						if (bean1[29] != null && !bean1[29].equals("")) {
							tds=(Long) bean1[29];
						}  else {
						tds=0l;
					}
						if (bean1[30] != null && !bean1[30].equals("")) {
							otherDeduction=(Long) bean1[30];
						}  else {
						otherDeduction= 0l;
					}
						if (bean1[31] != null && !bean1[31].equals("")) {
							pfNo= bean1[31].toString();
						} else {
						pfNo="";
					}
						if (bean1[32] != null && !bean1[32].equals("")) {
							Date date1 = sdf.parse(bean1[32].toString());
							dateOfJoining=sdf1.format(date1);
						}else {
						dateOfJoining="";
					}
						if (bean1[33] != null && !bean1[33].equals("")) {
							ml=(Double) bean1[33];
						}  else {
							ml=0.0;
						}
						
						if (bean1[34] != null && !bean1[34].equals("")) {
							arrears = bean1[34].toString();
						} else {
							arrears ="";
						}
						if (bean1[35] != null && !bean1[35].equals("")) {
							otherAddAllowance = bean1[35].toString();
						} else {
							otherAddAllowance ="";
						}
						if (bean1[36] != null && !bean1[36].equals("")) {
							extraHourAllowance = bean1[36].toString();
						} else {
							extraHourAllowance ="";
						}
				
				com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
				String str 				=	 request.getRealPath("/");
				
				str = str+"/Prints/EmployeeReport"+EmployeeId+".pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
		    Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pForm			=	new Paragraph("SALARY FOR THE MONTH AND YEAR OF-"+month ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);
			n1M1.addElement(pa12);	
			n1M1.addElement(pForm);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
	        document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.35f,0.35f,0.25f,0.25f};
			PdfPTable table = new PdfPTable(widths);
			table.setWidthPercentage(100);
			
			Paragraph ah1  = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah2  = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah3  = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah4  = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah11 = new Paragraph("Leaves Taken" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph ah22 = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			
			table.addCell(ah1);
			table.addCell(ah2);
			table.addCell(ah3);
			table.addCell(ah4);
			table.addCell(ah11);
			table.addCell(ah22);
			
			
			table.getDefaultCell().setBorder(PdfPCell.RECTANGLE);
			Paragraph a1  =	new Paragraph("Employee ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a2  =	new  Paragraph(""+EmployeeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a3  =	new Paragraph("CTC :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a4  =	new  Paragraph(""+grandTotal,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a11 =	new Paragraph("ML :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a22 =	new  Paragraph(""+ml,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a11);
			table.addCell(a22);
			
	
			Paragraph b1 =new  Paragraph("Employee Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b2 =new  Paragraph(""+EmpName,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b3 =new  Paragraph("Date Of Joining :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b4 =new  Paragraph(""+dateOfJoining,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b11 =new  Paragraph("SL :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b22 =new  Paragraph(""+sl,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b11);
			table.addCell(b22);
			
			
			Paragraph c1 =new  Paragraph("Desgination :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new  Paragraph(""+designDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new  Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new  Paragraph(""+deptHrDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c11 =new  Paragraph("CL :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c22 =new  Paragraph(""+cl,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c11);
			table.addCell(c22);
			
			Paragraph d1 = new Paragraph("Bank A/C No. :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d2 =new  Paragraph(""+bankAccnt,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d3 = new Paragraph("Bank Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d4 = new Paragraph(""+bankBranch,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d11 = new Paragraph("Comp-Off :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d22 =new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d11);
			table.addCell(d22);
			
			
			Paragraph e1 =new  Paragraph("PF Account No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e2 =new  Paragraph(""+pfNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e3 = new Paragraph("No. of Days Present :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e4 = new Paragraph(""+presentDays,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e11 =new  Paragraph("LOP",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e22 =new  Paragraph(""+lopDays,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			table.addCell(e11);
			table.addCell(e22);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			
			//total Amount caluculation
			Double TotalDaysofpresentMonth=0.0;
			TotalDaysofpresentMonth=totalWorkedDays+weekOffs;
			Double PerDaySalary=0.0;
			PerDaySalary=grandTotal/TotalDaysofpresentMonth;//perday salary of employee
			Double totalmonthLop=0.0;
			totalmonthLop=PerDaySalary*lopDays;
			Long AMOUNT1=0l;
			AMOUNT1 = basicSalary+houseRent+convAllowance+medicalAllowance+eduAllowance+transportAllowance+mealCoupon+splAllowance+otherAllowance;
			Double AMOUNT2=0.0;
			AMOUNT2 =employeePf+totalmonthLop+professionalTax+insurance+tds+otherDeduction;
			Double NetPay=0.0;
			Long AMOUNT3 = 0l;
			AMOUNT3 = totalAmount;//+extraHourAllowance+otherAddAllowance+
			NetPay=AMOUNT1-AMOUNT2+AMOUNT3;
			Long TotalSalary=0l;
			TotalSalary= AMOUNT1+Epf;
			
			float[] widthsDR={0.15f,0.15f,0.15f,0.15f,0.15f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(Rectangle.LEFT | Rectangle.RIGHT | Rectangle.TOP | Rectangle.BOTTOM);
			table1.setWidthPercentage(100);
			
			Paragraph k1 = new Paragraph("EARNINGS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k2 = new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k3 = new Paragraph("DEDUCTIONS ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k4 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k5 = new Paragraph("Additional Payments ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k6 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			table1.addCell(k4);
			table1.addCell(k5);
			table1.addCell(k6);
			
			PdfPCell  k1a  = new PdfPCell(new Paragraph("Basic",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2a  = new PdfPCell(new Paragraph(""+basicSalary,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3a  = new PdfPCell(new Paragraph("ProvidentFund",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4a  = new PdfPCell(new Paragraph(" "+employeePf,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5a  = new PdfPCell(new Paragraph("Arreas",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6a  = new PdfPCell(new Paragraph(" "+arrears,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			k1a.disableBorderSide(Rectangle.BOX);
			k2a.disableBorderSide(Rectangle.BOX);
			k3a.disableBorderSide(Rectangle.BOX);
			k4a.disableBorderSide(Rectangle.BOX);
			k5a.disableBorderSide(Rectangle.BOX);
			k6a.disableBorderSide(Rectangle.BOX);
			k1a.setBorder(Rectangle.LEFT);
			k2a.setBorder(Rectangle.LEFT);
			k3a.setBorder(Rectangle.LEFT);
			k4a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1a);
			table1.addCell(k2a);
			table1.addCell(k3a);
			table1.addCell(k4a);
			table1.addCell(k5a);
			table1.addCell(k6a);
			
			PdfPCell  k1b  = new PdfPCell(new Paragraph("H.R.A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2b  = new PdfPCell(new Paragraph(""+houseRent,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3b  = new PdfPCell(new Paragraph("LOP",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4b  = new PdfPCell(new Paragraph(" "+Math.round(totalmonthLop),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5b  = new PdfPCell(new Paragraph("Other Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6b  = new PdfPCell(new Paragraph(" "+otherAddAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			k1b.disableBorderSide(Rectangle.BOX);
			k2b.disableBorderSide(Rectangle.BOX);
			k3b.disableBorderSide(Rectangle.BOX);
			k4b.disableBorderSide(Rectangle.BOX);
			k5b.disableBorderSide(Rectangle.BOX);
			k6b.disableBorderSide(Rectangle.BOX);
			k1b.setBorder(Rectangle.LEFT);
			k2b.setBorder(Rectangle.LEFT);
			k3b.setBorder(Rectangle.LEFT);
			k4b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1b);
			table1.addCell(k2b);
			table1.addCell(k3b);
			table1.addCell(k4b);
			table1.addCell(k5b);
			table1.addCell(k6b);
			
			PdfPCell  k1c  = new PdfPCell(new Paragraph("Conveyance Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2c  = new PdfPCell(new Paragraph(""+convAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3c  = new PdfPCell(new Paragraph("ESIC",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4c  = new PdfPCell(new Paragraph(" "+insurance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5c  = new PdfPCell(new Paragraph("Extra Hour Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6c  = new PdfPCell(new Paragraph(" "+extraHourAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			k1c.disableBorderSide(Rectangle.BOX);
			k2c.disableBorderSide(Rectangle.BOX);
			k3c.disableBorderSide(Rectangle.BOX);
			k4c.disableBorderSide(Rectangle.BOX);
			k1c.setBorder(Rectangle.LEFT);
			k2c.setBorder(Rectangle.LEFT);
			k3c.setBorder(Rectangle.LEFT);
			k4c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1c);
			table1.addCell(k2c);
			table1.addCell(k3c);
			table1.addCell(k4c);
			table1.addCell(k5c);
			table1.addCell(k6c);
			
			PdfPCell  k1d  = new PdfPCell(new Paragraph("Medical Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2d  = new PdfPCell(new Paragraph(""+medicalAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3d  = new PdfPCell(new Paragraph("Prof Tax",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4d  = new PdfPCell(new Paragraph(" "+professionalTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5d  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6d  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			k1d.disableBorderSide(Rectangle.BOX);
			k2d.disableBorderSide(Rectangle.BOX);
			k3d.disableBorderSide(Rectangle.BOX);
			k4d.disableBorderSide(Rectangle.BOX);
			k5d.disableBorderSide(Rectangle.BOX);
			k6d.disableBorderSide(Rectangle.BOX);
			k1d.setBorder(Rectangle.LEFT);
			k2d.setBorder(Rectangle.LEFT);
			k3d.setBorder(Rectangle.LEFT);
			k4d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5d.setBorder(Rectangle.LEFT | Rectangle.RIGHT );
			k6d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1d);
			table1.addCell(k2d);
			table1.addCell(k3d);
			table1.addCell(k4d);
			table1.addCell(k5d);
			table1.addCell(k6d);
			PdfPCell  k1e  = new PdfPCell(new Paragraph("Education Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2e  = new PdfPCell(new Paragraph(""+eduAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3e  = new PdfPCell(new Paragraph("TDS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4e  = new PdfPCell(new Paragraph(" "+tds,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5e  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6e  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1e.disableBorderSide(Rectangle.BOX);
			k2e.disableBorderSide(Rectangle.BOX);
			k3e.disableBorderSide(Rectangle.BOX);
			k4e.disableBorderSide(Rectangle.BOX);
			k5e.disableBorderSide(Rectangle.BOX);
			k6e.disableBorderSide(Rectangle.BOX);
			k1e.setBorder(Rectangle.LEFT);
			k2e.setBorder(Rectangle.LEFT);
			k3e.setBorder(Rectangle.LEFT);
			k4e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1e);
			table1.addCell(k2e);
			table1.addCell(k3e);
			table1.addCell(k4e);
			table1.addCell(k5e);
			table1.addCell(k6e);
			
			PdfPCell  k1f  = new PdfPCell(new Paragraph("Transport Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2f  = new PdfPCell(new Paragraph(""+Math.round(transportAllowance),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3f  = new PdfPCell(new Paragraph("OtherDeduction",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4f  = new PdfPCell(new Paragraph(" "+otherDeduction,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5f  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6f  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			k1f.disableBorderSide(Rectangle.BOX);
			k2f.disableBorderSide(Rectangle.BOX);
			k3f.disableBorderSide(Rectangle.BOX);
			k4f.disableBorderSide(Rectangle.BOX);
			k5f.disableBorderSide(Rectangle.BOX);
			k6f.disableBorderSide(Rectangle.BOX);
			k1f.setBorder(Rectangle.LEFT);
			k2f.setBorder(Rectangle.LEFT);
			k3f.setBorder(Rectangle.LEFT);
			k4f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1f);
			table1.addCell(k2f);
			table1.addCell(k3f);
			table1.addCell(k4f);
			table1.addCell(k5f);
			table1.addCell(k6f);
			PdfPCell  k1g  = new PdfPCell(new Paragraph("Meal Coupon",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2g  = new PdfPCell(new Paragraph(""+mealCoupon,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1g.disableBorderSide(Rectangle.BOX);
			k2g.disableBorderSide(Rectangle.BOX);
			k3g.disableBorderSide(Rectangle.BOX);
			k4g.disableBorderSide(Rectangle.BOX);
			k5g.disableBorderSide(Rectangle.BOX);
			k6g.disableBorderSide(Rectangle.BOX);
			k1g.setBorder(Rectangle.LEFT);
			k2g.setBorder(Rectangle.LEFT);
			k3g.setBorder(Rectangle.LEFT);
			k4g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1g);
			table1.addCell(k2g);
			table1.addCell(k3g);
			table1.addCell(k4g);
			table1.addCell(k5g);
			table1.addCell(k6g);
			
			PdfPCell  k1h  = new PdfPCell(new Paragraph("Spl. Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2h  = new PdfPCell(new Paragraph(""+splAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1h.disableBorderSide(Rectangle.BOX);
			k2h.disableBorderSide(Rectangle.BOX);
			k3h.disableBorderSide(Rectangle.BOX);
			k4h.disableBorderSide(Rectangle.BOX);
			k5h.disableBorderSide(Rectangle.BOX);
			k6h.disableBorderSide(Rectangle.BOX);
			k1h.setBorder(Rectangle.LEFT);
			k2h.setBorder(Rectangle.LEFT);
			k3h.setBorder(Rectangle.LEFT);
			k4h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1h);
			table1.addCell(k2h);
			table1.addCell(k3h);
			table1.addCell(k4h);
			table1.addCell(k5h);
			table1.addCell(k6h);
			
			PdfPCell  k1i  = new PdfPCell(new Paragraph("Other Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2i  = new PdfPCell(new Paragraph(""+otherAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1i.disableBorderSide(Rectangle.BOX);
			k2i.disableBorderSide(Rectangle.BOX);
			k3i.disableBorderSide(Rectangle.BOX);
			k4i.disableBorderSide(Rectangle.BOX);
			k5i.disableBorderSide(Rectangle.BOX);
			k6i.disableBorderSide(Rectangle.BOX);
			k1i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k2i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k3i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k4i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			
			table1.addCell(k1i);
			table1.addCell(k2i);
			table1.addCell(k3i);
			table1.addCell(k4i);
			table1.addCell(k5i);
			table1.addCell(k6i);
			
			PdfPCell  k11a  = new PdfPCell(new Paragraph("Total Gross Salary",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k22a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT1),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k33a  = new PdfPCell(new Paragraph("Total Deductions",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k44a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT2),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k55a  = new PdfPCell(new Paragraph("Extra Payments",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k66a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT3),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			table1.addCell(k11a);
			table1.addCell(k22a);
			table1.addCell(k33a);
			table1.addCell(k44a);
			table1.addCell(k55a);
			table1.addCell(k66a);
			
			PdfPCell  k11b  = new PdfPCell(new Paragraph("Empr Provident Fund",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k22b  = new PdfPCell(new Paragraph(""+Epf,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k33b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k44b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k55b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k66b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			table1.addCell(k11b);
			table1.addCell(k22b);
			table1.addCell(k33b);
			table1.addCell(k44b);
			table1.addCell(k55b);
			table1.addCell(k66b);
			
			PdfPCell  r1  = new PdfPCell(new  Paragraph("Total Salary",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  r2  = new PdfPCell(new  Paragraph(" "+TotalSalary,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  r3  = new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r4  = new PdfPCell(new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r5  = new PdfPCell(new  Paragraph("NET PAY:",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r6  = new PdfPCell(new  Paragraph(" "+Math.round(NetPay),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			r5.setBackgroundColor (new Color (255,255,128));
			r6.setBackgroundColor (new Color (255,255,128));
			table1.addCell(r1);
			table1.addCell(r2);
			table1.addCell(r3);
			table1.addCell(r4);
			table1.addCell(r5);
			table1.addCell(r6);
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));

			
			
			float[] widthsDRR={0.15f,0.15f,0.15f,0.15f,0.15f,0.30f};
			PdfPTable table22 = new PdfPTable(widthsDRR);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			
			
			Paragraph k11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k22 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k33 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k44 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k55 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k66 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			
			table22.addCell(k11);
			table22.addCell(k22);
			table22.addCell(k33);
			table22.addCell(k44);
			table22.addCell(k55);
			table22.addCell(k66);
			document.add(table22);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			String st1="THE DOCUMENT IS AUTOGENARATED BY THE SYSTEM";
			Paragraph para1 =new  Paragraph(""+st1,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para1);
			document.close();	
			}	
				
				if(empIdlist1 !=null && !empIdlist1.equals("") ){
					 if(empIdlist!=null && !empIdlist.equals("")){
						 empIdlist	=	empIdlist.append("@"+empIdlist1);
					 }else{
						 empIdlist 	= new StringBuffer();
						 empIdlist	=	empIdlist.append(empIdlist1);
					 }
				 }	
					
					if(empIdlist !=null && !empIdlist.equals("")){
						request.setAttribute("empIdlist", empIdlist.toString());
						
					}
		}else{
			request.setAttribute("status","No record found");				
		}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward MultipleEmpExcelPP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
		
		String EmployeeId="";
		   String EmpName="";
		   Double presentDays=0.0;
		   Double weekOffs=0.0;
		   Double  totalWorkedDays=0.0;
		   Double lopDays=0.0;
		   Double el=0.0;
		   Double sl=0.0;
		   Double cl=0.0;
		   Double ml=0.0;
		   Long grandTotal=0l;
		   Double totalAmount=0.0;
		   Double totalDeduction=0.0;
		   Double totalDeduction1=0.0;
		   String designDesc="";
		   String deptHrDesc="";
		   Long bankAc=0l;
		   String bankBranch="";
		   Long houseRent=0l;
		   Long convAllowance=0l;
		   Long eduAllowance=0l;
		   Long medicalAllowance=0l;
		   Long transportAllowance=0l;
		   Long mealCoupon=0l;
		   Long otherAllowance=0l;
		   Long splAllowance=0l;
		   Long basicSalary=0l;
		   Long Epf=0l;
		   Long employeePf=0l;
		   Long professionalTax=0l;
		   Long insurance=0l;
		   Long tds=0l;
		   Long otherDeduction=0l;
		   String pfNo="";
		   String dateOfJoining="";
		   Long  arrears = 0l;
		   Long otherAddAllowance = 0l ;
		   Long extraHourAllowance = 0l;
	
			Double TotalDaysofpresentMonth=0.0;
			Double PerDaySalary=0.0;
			Double totalmonthsalary=0.0;
			Double totalmonthLop=0.0;
			Long AMOUNT1=0l;
			Double AMOUNT2=0.0;
			Long AMOUNT3 = 0l;
			Double NetPay=0.0;
			Long TotalSalary=0l;
		StringBuffer empIdlist = new StringBuffer();
		String empIdRange1="";
		String empIdRange2="";
		String month = "";
		String EmplyoeeExcelReport	=	"";
		ArrayList<Object[]> list = null;
		ArrayList finalList = new ArrayList();
		EmployeeProfDetailsTbl bean              		=	(EmployeeProfDetailsTbl)form;
			String empid1 = request.getParameter("empIdRange1");
			bean.setEmployeeId(empid1);

			EmployeeDetailsVO vo 			= 		null;
		
		try{
			if(request.getParameter("empIdRange1")!=null && !request.getParameter("empIdRange1").equalsIgnoreCase("")){
				empIdRange1 = request.getParameter("empIdRange1");
			}
			if(request.getParameter("empIdRange2")!=null && !request.getParameter("empIdRange2").equalsIgnoreCase("")){
				empIdRange2 = request.getParameter("empIdRange2");
			}
			if(request.getParameter("Month")!=null && !request.getParameter("Month").equalsIgnoreCase("")){
				month = request.getParameter("Month");
			} 
			if(request.getParameter("EmplyoeeExcelReport")!=null){
				
				EmplyoeeExcelReport=request.getParameter("EmplyoeeExcelReport");
			}
			if(EmplyoeeExcelReport.equals("EmplyoeeExcelAdvanceReport")){
			    	list  = dao.getEmpAttendanceAndSalaryDetails2(empIdRange1,empIdRange2,month);
					if (list != null && list.size() > 0) {
						for (Object[] bean1 : list) {
							vo= new EmployeeDetailsVO();
							if (bean1[0] != null && !bean1[0].equals("")) {
								EmployeeId=bean1[0].toString();
							} else {
								EmployeeId="";
							}
							if (bean1[1] != null && !bean1[1].equals("")) {
								EmpName=bean1[1].toString();
							} else {
								EmpName="";
							}
							if (bean1[2] != null && !bean1[2].equals("")) {
								presentDays=(Double) bean1[2];
							}  else {
								 presentDays=0.0;
							}
							if (bean1[3] != null && !bean1[3].equals("")) {
								weekOffs=(Double) bean1[3];
							}  else {
								weekOffs=0.0;
							}
							if (bean1[4] != null && !bean1[4].equals("")) {
								lopDays=(Double) bean1[4];
							}  else {
								lopDays=0.0;
							}
							if (bean1[5] != null && !bean1[5].equals("")) {
								el=(Double) bean1[5];
							}  else {
								el=0.0;
							} 
							
							if (bean1[6] != null && !bean1[6].equals("")) {
								sl=(Double) bean1[6];
							} else {
								sl=0.0;
							} 
							if (bean1[7] != null && !bean1[7].equals("")) {
								cl=(Double) bean1[7];
							} else {
								cl=0.0;
							} 
							if (bean1[8] != null && !bean1[8].equals("")) {
								grandTotal=(Long) bean1[8];
							} 
							if (bean1[9] != null && !bean1[9].equals("")) {
								totalAmount=(Double) bean1[9];
							} 
							
							if (bean1[11] != null && !bean1[11].equals("")) {
								designDesc=bean1[11].toString();
							} else {
								designDesc="";
							} 
							if (bean1[12] != null && !bean1[12].equals("")) {
								deptHrDesc=bean1[12].toString();
							} else {
								deptHrDesc="";
							} 
							if (bean1[13] != null && !bean1[13].equals("")) {
								bankAc=(Long) bean1[13];
							} 
							if (bean1[14] != null && !bean1[14].equals("")) {
								bankBranch=bean1[14].toString();
							} else {
								bankBranch="";
							} 
							if (bean1[15] != null && !bean1[15].equals("")) {
								totalWorkedDays=(Double) bean1[15];
							} else {
								totalWorkedDays= 0.0;
							} 
							if (bean1[16] != null && !bean1[16].equals("")) {
								houseRent=(Long) bean1[16];
							} 
							if (bean1[17] != null && !bean1[17].equals("")) {
								convAllowance=(Long) bean1[17];
							} 
							if (bean1[18] != null && !bean1[18].equals("")) {
								eduAllowance=(Long) bean1[18];
							} 
							if (bean1[19] != null && !bean1[19].equals("")) {
								medicalAllowance=(Long) bean1[19];
							} 
							if (bean1[20] != null && !bean1[20].equals("")) {
								transportAllowance=(Long) bean1[20];
							} 
							if (bean1[21] != null && !bean1[21].equals("")) {
								mealCoupon=(Long) bean1[21];
							} 
							if (bean1[22] != null && !bean1[22].equals("")) {
								otherAllowance=(Long) bean1[22];
							} 
							if (bean1[23] != null && !bean1[23].equals("")) {
								splAllowance=(Long) bean1[23];
							} 
							if (bean1[24] != null && !bean1[24].equals("")) {
								basicSalary=(Long) bean1[24];
							} 
							if (bean1[25] != null && !bean1[25].equals("")) {
								Epf=(Long) bean1[25];
							} 
							if (bean1[26] != null && !bean1[26].equals("")) {
								employeePf=(Long) bean1[26];
							} 
							if (bean1[27] != null && !bean1[27].equals("")) {
								professionalTax=(Long) bean1[27];
							} 
							if (bean1[28] != null && !bean1[28].equals("")) {
								insurance=(Long) bean1[28];
							} 
							if (bean1[29] != null && !bean1[29].equals("")) {
								tds=(Long) bean1[29];
							} 
							if (bean1[30] != null && !bean1[30].equals("")) {
								otherDeduction=(Long) bean1[30];
							} 
							if (bean1[31] != null && !bean1[31].equals("")) {
								pfNo= bean1[31].toString();
							}else {
								pfNo= "";
							} 
							if (bean1[32] != null && !bean1[32].equals("")) {
								Date date1 = sdf.parse(bean1[32].toString());
								dateOfJoining=sdf1.format(date1);
							}
							//maternity leave
							if (bean1[33] != null && !bean1[33].equals("")) {
								ml=(Double) bean1[33];
							}  else {
								ml= 0.0;
							} 
							if (bean1[34] != null && !bean1[34].equals("")) {
								arrears = (Long)bean1[34];
							} 
							if (bean1[35] != null && !bean1[35].equals("")) {
								otherAddAllowance = (Long)bean1[35];
							} 
							if (bean1[36] != null && !bean1[36].equals("")) {
								extraHourAllowance =(Long) bean1[36];
							} 
						
					
					
					if(EmployeeId!=null && !EmployeeId.equals("")){
						vo.setEmployeeId(EmployeeId);
					}
					if(EmpName!=null && !EmpName.equals("")){
						vo.setEmpName(EmpName);
					}
					if(presentDays!=null && !presentDays.equals("")){
						vo.setPresentDays(presentDays);
					}
					if(weekOffs!=null && !weekOffs.equals("")){
						vo.setWeekOffs(weekOffs);
					}
					if(lopDays!=null && !lopDays.equals("")){
						vo.setLopDays(lopDays);
					}
					if(el!=null && !el.equals("")){
						vo.setEl(el);
					}
					if(sl!=null && !sl.equals("")){
						vo.setSl(sl);
					}
					if(cl!=null && !cl.equals("")){
						vo.setCl(cl);
					}
					if(ml!=null && !ml.equals("")){
						vo.setMl(ml);
					}
					if(grandTotal!=null && !grandTotal.equals("")){
						vo.setGrandTotal(grandTotal);
					}if(totalAmount!=null && !totalAmount.equals("")){
						vo.setTotalAmount(totalAmount);
					}
					if(totalDeduction!=null && !totalDeduction.equals("")){
						vo.setTotalDeduction(totalDeduction);
					}
					if(totalDeduction1!=null && !totalDeduction1.equals("")){
						vo.setTotalDeduction1(totalDeduction1);
					}
					if(designDesc!=null && !designDesc.equals("")){
						vo.setDesignDesc(designDesc);
					}
					if(deptHrDesc!=null && !deptHrDesc.equals("")){
						vo.setDeptHrDesc(deptHrDesc);
					}
					if(bankAc!=null && !bankAc.equals("")){
						vo.setBankAc(bankAc);
					}
					if(bankBranch!=null && !bankBranch.equals("")){
						vo.setBankBranch(bankBranch);
					}
					if(totalWorkedDays!=null && !totalWorkedDays.equals("")){
						vo.setTotalWorkedDays(totalWorkedDays);
					}
					if(houseRent!=null && !houseRent.equals("")){
						vo.setHouseRent(houseRent);
					}
					if(convAllowance!=null && !convAllowance.equals("")){
						vo.setConvAllowance(convAllowance);
					}
					if(eduAllowance!=null && !eduAllowance.equals("")){
						vo.setEduAllowance(eduAllowance);
					}
					if(medicalAllowance!=null && !medicalAllowance.equals("")){
						vo.setMedicalAllowance(medicalAllowance);
					}
					if(transportAllowance!=null && !transportAllowance.equals("")){
						vo.setTransportAllowance(transportAllowance);
					}
					if(mealCoupon!=null && !mealCoupon.equals("")){
						vo.setMealCoupon(mealCoupon);
					}
					if(otherAllowance!=null && !otherAllowance.equals("")){
						vo.setOtherAllowance(otherAllowance);
					}
					if(splAllowance!=null && !splAllowance.equals("")){
						vo.setSplAllowance(splAllowance);
					}
					if(basicSalary!=null && !basicSalary.equals("")){
						vo.setBasicSalary(basicSalary);
					}
					if(Epf!=null && !Epf.equals("")){
						vo.setEpf(Epf);
					}
					if(employeePf!=null && !employeePf.equals("")){
						vo.setEmployeePf(employeePf);
					}
					if(professionalTax!=null && !professionalTax.equals("")){
						vo.setProfessionalTax(professionalTax);
					}
					if(insurance!=null && !insurance.equals("")){
						vo.setInsurance(insurance);
					}
					if(tds!=null && !tds.equals("")){
						vo.setTds(tds);
					}
					if(otherDeduction!=null && !otherDeduction.equals("")){
						vo.setOtherDeduction(otherDeduction);
					}
					if(pfNo!=null && !pfNo.equals("")){
						vo.setPfNo(pfNo);
					}
					if(dateOfJoining!=null && !dateOfJoining.equals("")){
						vo.setDateOfJoining(dateOfJoining);
					}
					if(TotalDaysofpresentMonth!=null && !TotalDaysofpresentMonth.equals("")){
						TotalDaysofpresentMonth=totalWorkedDays+weekOffs;
						vo.setTotalDaysofpresentMonth(TotalDaysofpresentMonth);
					}
					if(PerDaySalary!=null && !PerDaySalary.equals("")){
						PerDaySalary=grandTotal/TotalDaysofpresentMonth;//perday salary of employee
						vo.setPerDaySalary(PerDaySalary);
					}
					if(totalmonthsalary!=null && !totalmonthsalary.equals("")){
						totalmonthsalary=PerDaySalary*TotalDaysofpresentMonth;
						vo.setTotalmonthsalary(totalmonthsalary);
					}
					if(totalmonthLop!=null && !totalmonthLop.equals("")){
						totalmonthLop=PerDaySalary*lopDays;
						vo.setTotalmonthLop(totalmonthLop);
					}
					if(AMOUNT1!=null && !AMOUNT1.equals("")){
						AMOUNT1 = basicSalary+houseRent+convAllowance+medicalAllowance+eduAllowance+transportAllowance+mealCoupon+splAllowance+otherAllowance;
						vo.setAMOUNT1(AMOUNT1);
					}
					if(AMOUNT2!=null && !AMOUNT2.equals("")){
						AMOUNT2 =employeePf+totalmonthLop+professionalTax+insurance+tds+otherDeduction;
						vo.setAMOUNT2(AMOUNT2);
					}
					if(AMOUNT3!=null && !AMOUNT3.equals("")){
						AMOUNT3 = arrears+otherAddAllowance+extraHourAllowance;
						vo.setAMOUNT3(AMOUNT3);
					}
					if(NetPay!=null && !NetPay.equals("")){
						NetPay=AMOUNT1-AMOUNT2+AMOUNT3;
						vo.setNetPay(NetPay);
					}
					if(TotalSalary!=null && !TotalSalary.equals("")){
						TotalSalary= AMOUNT1+Epf;
						vo.setTotalSalary(TotalSalary);
					}
					if(arrears!=null && !arrears.equals("")){
						vo.setArrears(arrears.toString());
					}
					if(otherAddAllowance!=null && !otherAddAllowance.equals("")){
						vo.setOtherAddAllowance(otherAddAllowance.toString());
					}
					if(extraHourAllowance!=null && !extraHourAllowance.equals("")){
						vo.setExtraHourAllowance(extraHourAllowance.toString());
					}
					
					finalList.add(vo);
					

				}
			}else{
				request.setAttribute("status","No record found");				
			}
		}
			request.setAttribute("empIdlist", empIdlist);
			request.setAttribute("empIdRange1", empIdRange1);
	    	request.setAttribute("empIdRange2", empIdRange2);
		    request.setAttribute("finalList", finalList);
	    	request.setAttribute("EmplyoeeExcelReport", EmplyoeeExcelReport);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward MultiplePrintsInSingleDoc(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		
		
		String 	phone		=	"";
		String empIdRange1="";
		String empIdRange2="";
		int dep = 0;
		String month = "";
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
		try{
			HttpSession session 	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String empid1 = request.getParameter("empIdRange1");
			if(request.getParameter("empIdRange1")!=null && !request.getParameter("empIdRange1").equalsIgnoreCase("")){
				empIdRange1 = request.getParameter("empIdRange1");
			}
			if(request.getParameter("empIdRange2")!=null && !request.getParameter("empIdRange2").equalsIgnoreCase("")){
				empIdRange2 = request.getParameter("empIdRange2");
			}
			if(request.getParameter("Month")!=null && !request.getParameter("Month").equalsIgnoreCase("")){
				month = request.getParameter("Month");
			} 
			
			if(request.getParameter("department")!=null && !request.getParameter("department").equalsIgnoreCase("")){
			
				dep = Integer.parseInt(request.getParameter("department"));
			
			}
			   
			   String EmployeeId="";
			   String EmpName="";
			   Double presentDays=0.0;
			   Double weekOffs=0.0;
			   Double  totalWorkedDays=0.0;
			   Double lopDays=0.0;
			   Double sl=0.0;
			   Double cl=0.0;
			   Double ml=0.0;
			   Long grandTotal=0l;
			   Long totalAmount=0l;
			   String designDesc="";
			   String deptHrDesc="";
			   String bankAcct ="";
			   String bankBranch="";
			   Long houseRent=0l;
			   Long convAllowance=0l;
			   Long eduAllowance=0l;
			   Long medicalAllowance=0l;
			   Long transportAllowance=0l;
			   Long mealCoupon=0l;
			   Long otherAllowance=0l;
			   Long splAllowance=0l;
			   Long basicSalary=0l;
			   Long Epf=0l;
			   Long employeePf=0l;
			   Long professionalTax=0l;
			   Long insurance=0l;
			   Long tds=0l;
			   Long otherDeduction=0l;
			   String pfNo="";
			   String dateOfJoining="";
			   String  arrears = "";
			   String otherAddAllowance = "" ;
			   String extraHourAllowance = "";
			   
			   
				ArrayList<Object[]> list = null;
				if(dep > 0 ) {
					
					list  = dao.getEmpAttendanceAndSalaryDtlsBasedOnDept(empIdRange1,empIdRange2,month,dep);
					
					
				}else {
					list  = dao.getEmpAttendanceAndSalaryDetails2(empIdRange1,empIdRange2,month);
				}
				if (list != null && list.size() > 0) {
					com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
					String str 				=	 request.getRealPath("/");
					str = str+"/Prints/EmployeeReport1.pdf";
					PdfWriter.getInstance(document,new FileOutputStream(str));
					document.open();
					for (Object[] bean1 : list) {
						if (bean1[0] != null && !bean1[0].equals("")) {
							EmployeeId=bean1[0].toString();
						} else {
							EmployeeId="";
						}
						if (bean1[1] != null && !bean1[1].equals("")) {
							EmpName=bean1[1].toString();
						} else {
							EmpName="";
						}
						if (bean1[2] != null && !bean1[2].equals("")) {
							presentDays=(Double) bean1[2];
						} else {
							presentDays= 0.0;
						} 
						if (bean1[3] != null && !bean1[3].equals("")) {
							weekOffs=(Double) bean1[3];
						} else {
							weekOffs= 0.0;
						} 
						if (bean1[4] != null && !bean1[4].equals("")) {
							lopDays=(Double) bean1[4];
						} else {
							lopDays= 0.0;
						} 
						if (bean1[5] != null && !bean1[5].equals("")) {
						} else {
						}
						if (bean1[6] != null && !bean1[6].equals("")) {
							sl=(Double) bean1[6];
						} else {
							sl = 0.0;
						}
						if (bean1[7] != null && !bean1[7].equals("")) {
							cl=(Double) bean1[7];
						} else {
							cl = 0.0;
						}
						if (bean1[8] != null && !bean1[8].equals("")) {
							grandTotal=(Long) bean1[8];
						} 
						if (bean1[9] != null && !bean1[9].equals("")) {
							totalAmount=(Long) bean1[9];
						} 
						if (bean1[11] != null && !bean1[11].equals("")) {
							designDesc=bean1[11].toString();
						} else {
							designDesc= "";
						} 
						if (bean1[12] != null && !bean1[12].equals("")) {
							deptHrDesc=bean1[12].toString();
						} else {
							deptHrDesc= "";
						} 
						if (bean1[13] != null && !bean1[13].equals("")) {
							bankAcct = bean1[13].toString();
						} else {
							bankAcct = "";
						}
						if (bean1[14] != null && !bean1[14].equals("")) {
							bankBranch=bean1[14].toString();
						} else {
							bankBranch = "";
						}
						if (bean1[15] != null && !bean1[15].equals("")) {
							totalWorkedDays=(Double) bean1[15];
						} else {
							totalWorkedDays = 0.0;
						}
						if (bean1[16] != null && !bean1[16].equals("")) {
							houseRent=(Long) bean1[16];
						} else {
							houseRent= 0l;
						}
						if (bean1[17] != null && !bean1[17].equals("")) {
							convAllowance=(Long) bean1[17];
						} else {
							convAllowance= 0l;
						}
						if (bean1[18] != null && !bean1[18].equals("")) {
							eduAllowance=(Long) bean1[18];
						} else {
							eduAllowance = 0l;
						}
						if (bean1[19] != null && !bean1[19].equals("")) {
							medicalAllowance=(Long) bean1[19];
						}  else {
							medicalAllowance = 0l;
						}
						if (bean1[20] != null && !bean1[20].equals("")) {
							transportAllowance=(Long) bean1[20];
						} else {
							transportAllowance = 0l;
						}
						if (bean1[21] != null && !bean1[21].equals("")) {
							mealCoupon=(Long) bean1[21];
						} else {
							mealCoupon = 0l;
						}
						if (bean1[22] != null && !bean1[22].equals("")) {
							otherAllowance=(Long) bean1[22];
						} else {
							otherAllowance = 0l;
						}
						if (bean1[23] != null && !bean1[23].equals("")) {
							splAllowance=(Long) bean1[23];
						} else {
							splAllowance = 0l;
						}
						if (bean1[24] != null && !bean1[24].equals("")) {
							basicSalary=(Long) bean1[24];
						} else {
							basicSalary = 0l;
						}
						if (bean1[25] != null && !bean1[25].equals("")) {
							Epf=(Long) bean1[25];
						} else {
							Epf = 0l;
						}
						if (bean1[26] != null && !bean1[26].equals("")) {
							employeePf=(Long) bean1[26];
						} else {
							employeePf = 0l;
						}
						if (bean1[27] != null && !bean1[27].equals("")) {
							professionalTax=(Long) bean1[27];
						} else {
							professionalTax = 0l;
						}
						if (bean1[28] != null && !bean1[28].equals("")) {
							insurance=(Long) bean1[28];
						} else {
							insurance = 0l;
						}
						if (bean1[29] != null && !bean1[29].equals("")) {
							tds=(Long) bean1[29];
						} else {
							tds = 0l;
						}
						if (bean1[30] != null && !bean1[30].equals("")) {
							otherDeduction=(Long) bean1[30];
						} else {
							otherDeduction = 0l;
						}
						if (bean1[31] != null && !bean1[31].equals("")) {
							pfNo= bean1[31].toString();
						} else {
							pfNo = "";
						}
						if (bean1[32] != null && !bean1[32].equals("")) {
							Date date1 = sdf.parse(bean1[32].toString());
							dateOfJoining=sdf1.format(date1);
						} else {
							dateOfJoining = "";
						}
						if (bean1[33] != null && !bean1[33].equals("")) {
							ml=(Double) bean1[33];
						} 	else {
							ml = 0.0;
						}
						if (bean1[34] != null && !bean1[34].equals("")) {
							arrears = bean1[34].toString();
						} else {
							arrears ="";
						}
						if (bean1[35] != null && !bean1[35].equals("")) {
							otherAddAllowance = bean1[35].toString();
						} else {
							otherAddAllowance ="";
						}
						if (bean1[36] != null && !bean1[36].equals("")) {
							extraHourAllowance = bean1[36].toString();
						} else {
							extraHourAllowance ="";
						}
					
		
			if(list.size()>0){
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
		    Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pForm			=	new Paragraph("SALARY FOR THE MONTH AND YEAR OF-"+month ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);
			n1M1.addElement(pa12);
			n1M1.addElement(pForm);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
	        document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.35f,0.35f,0.25f,0.25f};
			PdfPTable table = new PdfPTable(widths);
			table.setWidthPercentage(100);
			
			Paragraph ah1  = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah2  = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah3  = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah4  = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph ah11 = new Paragraph("Leaves Taken" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph ah22 = new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			
			table.addCell(ah1);
			table.addCell(ah2);
			table.addCell(ah3);
			table.addCell(ah4);
			table.addCell(ah11);
			table.addCell(ah22);
			
			
			table.getDefaultCell().setBorder(PdfPCell.RECTANGLE);
			Paragraph a1  =	new Paragraph("Employee ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a2  =	new  Paragraph(""+EmployeeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a3  =	new Paragraph("CTC :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a4  =	new  Paragraph(""+grandTotal,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a11 =	new Paragraph("ML :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph a22 =	new  Paragraph(""+ml,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a11);
			table.addCell(a22);
			
	
			Paragraph b1 =new  Paragraph("Employee Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b2 =new  Paragraph(""+EmpName,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b3 =new  Paragraph("Date Of Joining :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b4 =new  Paragraph(""+dateOfJoining,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b11 =new  Paragraph("SL :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph b22 =new  Paragraph(""+sl,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b11);
			table.addCell(b22);
			
			
			Paragraph c1 =new  Paragraph("Desgination :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new  Paragraph(""+designDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new  Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new  Paragraph(""+deptHrDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c11 =new  Paragraph("CL :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph c22 =new  Paragraph(""+cl,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c11);
			table.addCell(c22);
			
			Paragraph d1 = new Paragraph("Bank A/C No. :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d2 =new  Paragraph(""+bankAcct,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d3 = new Paragraph("Bank Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d4 = new Paragraph(""+bankBranch,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d11 = new Paragraph("Comp-Off :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph d22 =new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d11);
			table.addCell(d22);
			
			
			Paragraph e1 =new  Paragraph("PF Account No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e2 =new  Paragraph(""+pfNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e3 = new Paragraph("No. of Days Present :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e4 = new Paragraph(""+presentDays,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e11 =new  Paragraph("LOP",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			Paragraph e22 =new  Paragraph(""+lopDays,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			table.addCell(e11);
			table.addCell(e22);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			
			//total Amount caluculation
			Double TotalDaysofpresentMonth=0.0;
			TotalDaysofpresentMonth=totalWorkedDays+weekOffs;
			Double PerDaySalary=0.0;
			PerDaySalary=grandTotal/TotalDaysofpresentMonth;//perday salary of employee
			Double totalmonthLop=0.0;
			totalmonthLop=PerDaySalary*lopDays;
			Long AMOUNT1=0l;
			AMOUNT1 = basicSalary+houseRent+convAllowance+medicalAllowance+eduAllowance+transportAllowance+mealCoupon+splAllowance+otherAllowance;
			Double AMOUNT2=0.0;
			AMOUNT2 =employeePf+totalmonthLop+professionalTax+insurance+tds+otherDeduction;
			Long AMOUNT3 =0l;
			AMOUNT3 = totalAmount;
			Double NetPay=0.0;
			NetPay=AMOUNT1-AMOUNT2+AMOUNT3;
			Long TotalSalary=0l;
			TotalSalary= AMOUNT1+Epf;
			
			float[] widthsDR={0.15f,0.15f,0.15f,0.15f,0.15f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(Rectangle.LEFT | Rectangle.RIGHT | Rectangle.TOP | Rectangle.BOTTOM);
			table1.setWidthPercentage(100);
			
			Paragraph k1 = new Paragraph("EARNINGS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k2 = new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k3 = new Paragraph("DEDUCTIONS ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k4 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k5 = new Paragraph("ADDITIONAL PAYMENTS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			Paragraph k6 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			table1.addCell(k4);
			table1.addCell(k5);
			table1.addCell(k6);
			
			PdfPCell  k1a  = new PdfPCell(new Paragraph("Basic",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2a  = new PdfPCell(new Paragraph(""+basicSalary,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3a  = new PdfPCell(new Paragraph("ProvidentFund",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4a  = new PdfPCell(new Paragraph(" "+employeePf,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5a  = new PdfPCell(new Paragraph("Arrears",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6a  = new PdfPCell(new Paragraph(" "+arrears,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1a.disableBorderSide(Rectangle.BOX);
			k2a.disableBorderSide(Rectangle.BOX);
			k3a.disableBorderSide(Rectangle.BOX);
			k4a.disableBorderSide(Rectangle.BOX);
			k5a.disableBorderSide(Rectangle.BOX);
			k6a.disableBorderSide(Rectangle.BOX);
			k1a.setBorder(Rectangle.LEFT);
			k2a.setBorder(Rectangle.LEFT);
			k3a.setBorder(Rectangle.LEFT);
			k4a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6a.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1a);
			table1.addCell(k2a);
			table1.addCell(k3a);
			table1.addCell(k4a);
			table1.addCell(k5a);
			table1.addCell(k6a);
			
			PdfPCell  k1b  = new PdfPCell(new Paragraph("H.R.A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2b  = new PdfPCell(new Paragraph(""+Math.round(houseRent),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3b  = new PdfPCell(new Paragraph("LOP",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4b  = new PdfPCell(new Paragraph(" "+Math.round(totalmonthLop),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5b  = new PdfPCell(new Paragraph("Other Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6b  = new PdfPCell(new Paragraph(" "+otherAddAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1b.disableBorderSide(Rectangle.BOX);
			k2b.disableBorderSide(Rectangle.BOX);
			k3b.disableBorderSide(Rectangle.BOX);
			k4b.disableBorderSide(Rectangle.BOX);
			k5b.disableBorderSide(Rectangle.BOX);
			k6b.disableBorderSide(Rectangle.BOX);
			k1b.setBorder(Rectangle.LEFT);
			k2b.setBorder(Rectangle.LEFT);
			k3b.setBorder(Rectangle.LEFT);
			k4b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6b.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1b);
			table1.addCell(k2b);
			table1.addCell(k3b);
			table1.addCell(k4b);
			table1.addCell(k5b);
			table1.addCell(k6b);
			
			PdfPCell  k1c  = new PdfPCell(new Paragraph("Conveyance Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2c  = new PdfPCell(new Paragraph(""+Math.round(convAllowance),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3c  = new PdfPCell(new Paragraph("ESIC",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4c  = new PdfPCell(new Paragraph(" "+Math.round(insurance),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5c  = new PdfPCell(new Paragraph("Extra Hour Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6c  = new PdfPCell(new Paragraph(" "+extraHourAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1c.disableBorderSide(Rectangle.BOX);
			k2c.disableBorderSide(Rectangle.BOX);
			k3c.disableBorderSide(Rectangle.BOX);
			k4c.disableBorderSide(Rectangle.BOX);
			k5c.disableBorderSide(Rectangle.BOX);
			k6c.disableBorderSide(Rectangle.BOX);
			k1c.setBorder(Rectangle.LEFT);
			k2c.setBorder(Rectangle.LEFT);
			k3c.setBorder(Rectangle.LEFT);
			k4c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6c.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1c);
			table1.addCell(k2c);
			table1.addCell(k3c);
			table1.addCell(k4c);
			table1.addCell(k5c);
			table1.addCell(k6c);
			
			PdfPCell  k1d  = new PdfPCell(new Paragraph("Medical Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2d  = new PdfPCell(new Paragraph(""+medicalAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3d  = new PdfPCell(new Paragraph("Prof Tax",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4d  = new PdfPCell(new Paragraph(" "+professionalTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5d  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6d  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1d.disableBorderSide(Rectangle.BOX);
			k2d.disableBorderSide(Rectangle.BOX);
			k3d.disableBorderSide(Rectangle.BOX);
			k4d.disableBorderSide(Rectangle.BOX);
			k5d.disableBorderSide(Rectangle.BOX);
			k6d.disableBorderSide(Rectangle.BOX);
			k1d.setBorder(Rectangle.LEFT);
			k2d.setBorder(Rectangle.LEFT);
			k3d.setBorder(Rectangle.LEFT);
			k4d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6d.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1d);
			table1.addCell(k2d);
			table1.addCell(k3d);
			table1.addCell(k4d);
			table1.addCell(k5d);
			table1.addCell(k6d);
			
			PdfPCell  k1e  = new PdfPCell(new Paragraph("Education Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2e  = new PdfPCell(new Paragraph(""+eduAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3e  = new PdfPCell(new Paragraph("TDS",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4e  = new PdfPCell(new Paragraph(" "+tds,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5e  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6e  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1e.disableBorderSide(Rectangle.BOX);
			k2e.disableBorderSide(Rectangle.BOX);
			k3e.disableBorderSide(Rectangle.BOX);
			k4e.disableBorderSide(Rectangle.BOX);
			k5e.disableBorderSide(Rectangle.BOX);
			k6e.disableBorderSide(Rectangle.BOX);
			k1e.setBorder(Rectangle.LEFT);
			k2e.setBorder(Rectangle.LEFT);
			k3e.setBorder(Rectangle.LEFT);
			k4e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6e.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1e);
			table1.addCell(k2e);
			table1.addCell(k3e);
			table1.addCell(k4e);
			table1.addCell(k5e);
			table1.addCell(k6e);
			
			PdfPCell  k1f  = new PdfPCell(new Paragraph("Transport Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2f  = new PdfPCell(new Paragraph(""+transportAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3f  = new PdfPCell(new Paragraph("OtherDeduction",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4f  = new PdfPCell(new Paragraph(" "+Math.round(otherDeduction),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5f  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6f  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1f.disableBorderSide(Rectangle.BOX);
			k2f.disableBorderSide(Rectangle.BOX);
			k3f.disableBorderSide(Rectangle.BOX);
			k4f.disableBorderSide(Rectangle.BOX);
			k5f.disableBorderSide(Rectangle.BOX);
			k6f.disableBorderSide(Rectangle.BOX);
			k1f.setBorder(Rectangle.LEFT);
			k2f.setBorder(Rectangle.LEFT);
			k3f.setBorder(Rectangle.LEFT);
			k4f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6f.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1f);
			table1.addCell(k2f);
			table1.addCell(k3f);
			table1.addCell(k4f);
			table1.addCell(k5f);
			table1.addCell(k6f);
			
			PdfPCell  k1g  = new PdfPCell(new Paragraph("Meal Coupon",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2g  = new PdfPCell(new Paragraph(""+mealCoupon,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6g  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1g.disableBorderSide(Rectangle.BOX);
			k2g.disableBorderSide(Rectangle.BOX);
			k3g.disableBorderSide(Rectangle.BOX);
			k4g.disableBorderSide(Rectangle.BOX);
			k5g.disableBorderSide(Rectangle.BOX);
			k6g.disableBorderSide(Rectangle.BOX);
			k1g.setBorder(Rectangle.LEFT);
			k2g.setBorder(Rectangle.LEFT);
			k3g.setBorder(Rectangle.LEFT);
			k4g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6g.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1g);
			table1.addCell(k2g);
			table1.addCell(k3g);
			table1.addCell(k4g);
			table1.addCell(k5g);
			table1.addCell(k6g);
			
			PdfPCell  k1h  = new PdfPCell(new Paragraph("Spl. Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2h  = new PdfPCell(new Paragraph(""+splAllowance,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6h  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1h.disableBorderSide(Rectangle.BOX);
			k2h.disableBorderSide(Rectangle.BOX);
			k3h.disableBorderSide(Rectangle.BOX);
			k4h.disableBorderSide(Rectangle.BOX);
			k5h.disableBorderSide(Rectangle.BOX);
			k6h.disableBorderSide(Rectangle.BOX);
			k1h.setBorder(Rectangle.LEFT);
			k2h.setBorder(Rectangle.LEFT);
			k3h.setBorder(Rectangle.LEFT);
			k4h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6h.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1h);
			table1.addCell(k2h);
			table1.addCell(k3h);
			table1.addCell(k4h);
			table1.addCell(k5h);
			table1.addCell(k6h);
			
			PdfPCell  k1i  = new PdfPCell(new Paragraph("Other Allowance",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k2i  = new PdfPCell(new Paragraph(""+Math.round(otherAllowance),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k3i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k4i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k5i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  k6i  = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			k1i.disableBorderSide(Rectangle.BOX);
			k2i.disableBorderSide(Rectangle.BOX);
			k3i.disableBorderSide(Rectangle.BOX);
			k4i.disableBorderSide(Rectangle.BOX);
			k5i.disableBorderSide(Rectangle.BOX);
			k6i.disableBorderSide(Rectangle.BOX);
			k1i.setBorder(Rectangle.LEFT);
			k2i.setBorder(Rectangle.LEFT);
			k3i.setBorder(Rectangle.LEFT);
			k4i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k5i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			k6i.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			table1.addCell(k1i);
			table1.addCell(k2i);
			table1.addCell(k3i);
			table1.addCell(k4i);
			table1.addCell(k5i);
			table1.addCell(k6i);
			
			PdfPCell  k11a  = new PdfPCell(new Paragraph("Total Gross Salary",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k22a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT1),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k33a  = new PdfPCell(new Paragraph("Total Deductions",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k44a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT2),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k55a  = new PdfPCell(new Paragraph("Extra Payments",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k66a  = new PdfPCell(new Paragraph(""+Math.round(AMOUNT3),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			table1.addCell(k11a);
			table1.addCell(k22a);
			table1.addCell(k33a);
			table1.addCell(k44a);
			table1.addCell(k55a);
			table1.addCell(k66a);
			
			
			PdfPCell  k11b  = new PdfPCell(new Paragraph("Empr Provident Fund",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k22b  = new PdfPCell(new Paragraph(""+Epf,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k33b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k44b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k55b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  k66b  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			table1.addCell(k11b);
			table1.addCell(k22b);
			table1.addCell(k33b);
			table1.addCell(k44b);
			table1.addCell(k55b);
			table1.addCell(k66b);
			
			PdfPCell  r1  = new PdfPCell(new  Paragraph("Total Salary",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  r2  = new PdfPCell(new  Paragraph(" "+(TotalSalary),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  r3  = new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r4  = new PdfPCell(new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r5  = new PdfPCell(new  Paragraph("NET PAY:",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  r6  = new PdfPCell(new  Paragraph(" "+Math.round(NetPay),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			
			r5.setBackgroundColor (new Color (255,255,128));
			r6.setBackgroundColor (new Color (255,255,128));
			table1.addCell(r1);
			table1.addCell(r2);
			table1.addCell(r3);
			table1.addCell(r4);
			table1.addCell(r5);
			table1.addCell(r6);
			document.add(table1);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));

			
			
			float[] widthsDRR={0.15f,0.15f,0.15f,0.15f,0.15f,0.30f};
			PdfPTable table22 = new PdfPTable(widthsDRR);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			
			Paragraph k11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k22 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k33 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k44 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k55 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph k66 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			
			table22.addCell(k11);
			table22.addCell(k22);
			table22.addCell(k33);
			table22.addCell(k44);
			table22.addCell(k55);
			table22.addCell(k66);
			document.add(table22);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
		
			String st1="THE DOCUMENT IS AUTOGENARATED BY THE SYSTEM";
			Paragraph para1 =new  Paragraph(""+st1,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para1);
			document.newPage();
			request.setAttribute("empid1",empid1);
			}	
		}		
			document.close();	
		
				}else{
				 request.setAttribute("status","No record found");				
				}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}

	// updating the leaves of emp 
	public ActionForward updateLeavesOfEmployee(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";			
		Calendar cal 				=	Calendar.getInstance();				
		EmpLeaveQuotaTbl  empUpdtLeaveDtls =   null;
		Date date					=	new Date();  	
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
			    if(request.getParameter("empLevId")!=null && !request.getParameter("empLevId").equals("")){	
			    	empUpdtLeaveDtls 	= (EmpLeaveQuotaTbl)util.getObjectWithTwoConditions("EmpLeaveQuotaTbl", "employeeProfDetailsTbl.employeeId", request.getParameter("empLevId"), "", "");
			    }
			    if(empUpdtLeaveDtls!= null){
			    if(request.getParameter("empLevName")!=null && !request.getParameter("empLevName").equals("")) {
			    	empUpdtLeaveDtls.setEmployeeName(request.getParameter("empLevName"));	    	
				}			    
			    if(request.getParameter("casualLeave")!=null && !request.getParameter("casualLeave").equals("")) {
			    	empUpdtLeaveDtls.setCl(Double.parseDouble(request.getParameter("casualLeave")));
				}
			    if(request.getParameter("compOff")!=null && !request.getParameter("compOff").equals("")) {
			    	empUpdtLeaveDtls.setCompOff(Double.parseDouble(request.getParameter("compOff")));					
				}
			    if(request.getParameter("sickLeave")!=null && !request.getParameter("sickLeave").equals("")) {
			    	empUpdtLeaveDtls.setSl(Double.parseDouble(request.getParameter("sickLeave")));
				}
				
			    empUpdtLeaveDtls.setUpdatedBy(genBy);
			    empUpdtLeaveDtls.setUpdatedDate(date);
			    empUpdtLeaveDtls.setUpdatedTime(cal.getTime());
					boolean flag = util.update(empUpdtLeaveDtls);
				        if(flag){
					       request.setAttribute("status", "Employee Leaves Updated Successfully ");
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
	
}



