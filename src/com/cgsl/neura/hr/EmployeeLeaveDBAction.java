package com.cgsl.neura.hr;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.hrBean.EmpLeaveQuotaTbl;
import com.cgsl.neura.hrBean.EmployeeAppliedLeaveTbl;
import com.cgsl.neura.hrBean.EmployeeLeaveDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
@SuppressWarnings({"unchecked"})
public class EmployeeLeaveDBAction extends DispatchAction {

	Utility    util                         =   Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(HrEmployeeDBAction.class);
	EmployeeLeaveDAO  dao					=   new EmployeeLeaveDAO();
	SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
	public ActionForward getLeaveDetailsOfEmp(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		try {			
			 	String empId						=	"";
			 	EmpLeaveQuotaTbl empLeaveDtls	    =	null;
			 	if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")) {			 		
			    	empId	=	request.getParameter("employeeId");
			    }
			 	empLeaveDtls 	= 	(EmpLeaveQuotaTbl)util.getObjectWithTwoConditions("EmpLeaveQuotaTbl", "employeeProfDetailsTbl.employeeId", empId, "", "");			   
			    if(empLeaveDtls!=null){
					request.setAttribute("empLeaveBean",empLeaveDtls);
				}else{
					request.setAttribute("status","No Leaves were found");				
				}				
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	
	
	public ActionForward saveLeavesOfEmployee(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		HttpSession session			=	request.getSession(false);
		TokenProcessor tp					=	TokenProcessor.getInstance();
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean check               =   true ; 		
		EmployeeLeaveDetailsTbl  empLeave =  new EmployeeLeaveDetailsTbl();	
		EmployeeAppliedLeaveTbl  empApplyLeave = new EmployeeAppliedLeaveTbl();
		EmpLeaveQuotaTbl	leaveQuotaBean		=	null;
		Long lop								=	0l;
		double compoff							=	0;
		double sl							    =	0;
		double cl 								=	0;
		double Al 								=	0;
		double Gl 								=	0;
		double ol 								=	0;
		Calendar cal 				=	Calendar.getInstance();
		Date date					=	new Date();  
		int tableLength				=	0;
		EmployeeProfDetailsTbl  empprof = null;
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
			if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equalsIgnoreCase("")) {
				empprof = new EmployeeProfDetailsTbl();
				empprof.setEmployeeId(request.getParameter("employeeId"));
				empApplyLeave.setEmployeeProfDetailsTbl(empprof);
			}
			if(request.getParameter("reasonForLeave")!=null && !request.getParameter("reasonForLeave").equalsIgnoreCase("")) {
				empApplyLeave.setReason(request.getParameter("reasonForLeave"));
			}			
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
				 empApplyLeave.setFromDate(util.convertStringToDateFormat(request.getParameter("fromDate")));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equalsIgnoreCase("")) {
				 empApplyLeave.setFromDate(util.convertStringToDateFormat(request.getParameter("toDate")));
			}
			empApplyLeave.setGeneratedBy(genBy);
			empApplyLeave.setGeneratedDate(date);
			empApplyLeave.setGeneratedTime(cal.getTime());
			empApplyLeave.setCommonStatus("pending");
			boolean flag = util.save(empApplyLeave);
			if(flag) {
							 
				if(request.getParameter("leaveTblLength")!=null && !request.getParameter("leaveTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("leaveTblLength"));
					for(int i=1; i<=tableLength; i++) {
						
						if(request.getParameter("checkBox"+i)!=null && request.getParameter("checkBox"+i).equals("on")){
							if(request.getParameter("day"+i)!=null && !request.getParameter("day"+i).equalsIgnoreCase("")) {
								empLeave.setLeaveDay(request.getParameter("day"+i));
							} if(request.getParameter("date"+i)!=null && !request.getParameter("date"+i).equalsIgnoreCase("")){
								empLeave.setLeaveDt(util.convertStringToDateFormat(request.getParameter("date"+i)));
							} if(request.getParameter("leaveType"+i)!=null && !request.getParameter("leaveType"+i).equalsIgnoreCase("")){
								empLeave.setLeaveType(request.getParameter("leaveType"+i));
							} 
							if(request.getParameter("leaveDuration"+i)!=null && !request.getParameter("leaveDuration"+i).equalsIgnoreCase("")){
								empLeave.setLeaveDuration(request.getParameter("leaveDuration"+i));
							}
							if(request.getParameter("reasonForLeave")!=null && !request.getParameter("reasonForLeave").equalsIgnoreCase("")) {
								empLeave.setReason(request.getParameter("reasonForLeave"));
							}	
						    empLeave.setEmployeeProfDetailsTbl(empprof);
							empLeave.setStatus("Pending");
							empLeave.setGeneratedBy(genBy);
							empLeave.setGeneratedDate(date);
							empLeave.setGeneratedTime(cal.getTime());
							Long id= empApplyLeave.getId();				
							if(id!=null && id>0){
								empApplyLeave.setId(id);
								empLeave.setEmployeeAppliedLeave(empApplyLeave);
								boolean flag1 = util.save(empLeave);
						        if(flag1){
							      request.setAttribute("status", "Employee Leave Apply Successfully");	       
							      if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
										leaveQuotaBean	=	(EmpLeaveQuotaTbl)util.getObjectWithTwoConditions("EmpLeaveQuotaTbl", "employeeProfDetailsTbl.employeeId", request.getParameter("employeeId"), "", "");
									}
							      if(empLeave.getLeaveDuration()!=null && !empLeave.getLeaveDuration().equalsIgnoreCase("Half Day")){
										if(empLeave.getLeaveType().equalsIgnoreCase("comp off")){
											compoff	=	leaveQuotaBean.getCompOff();
											compoff	=	compoff-1;
											leaveQuotaBean.setCompOff(compoff);
										}
										if(empLeave.getLeaveType().equalsIgnoreCase("sick leave")){
											sl	=	leaveQuotaBean.getSl();
											sl	=	sl-1;
											leaveQuotaBean.setSl(sl);
										}
										if(empLeave.getLeaveType().equalsIgnoreCase("casul leave")){
											cl	=	leaveQuotaBean.getCl();
											cl	=	cl-1;
											leaveQuotaBean.setCl(cl);
										}
										if(empLeave.getLeaveType().equalsIgnoreCase("Annual leave")){
											Al	=	leaveQuotaBean.getAl();
											Al	=	Al-1;
											leaveQuotaBean.setAl(Al);
										}if(empLeave.getLeaveType().equalsIgnoreCase("general leave")){
											Gl	=	leaveQuotaBean.getGeneralLeave();
											Gl	=	Gl-1;
											leaveQuotaBean.setGeneralLeave(Gl);
										}if(empLeave.getLeaveType().equalsIgnoreCase("optional leave")){
											ol	=	leaveQuotaBean.getOptionalLeave();
											ol	=	ol-1;
											leaveQuotaBean.setOptionalLeave(ol);
										}
										if(empLeave.getLeaveType().equalsIgnoreCase("LOP")){
											if(leaveQuotaBean.getLop()!=null && !leaveQuotaBean.getLop().equals("")){
											lop	=	leaveQuotaBean.getLop();
											lop	=	lop+1;
											leaveQuotaBean.setLop(lop);}else{
												lop=(long) 1;
												leaveQuotaBean.setLop(lop);
											}
										}}else{
											if(empLeave.getLeaveType().equalsIgnoreCase("comp off")){
												compoff	=	leaveQuotaBean.getCompOff();
												compoff	=	compoff-0.5;
												leaveQuotaBean.setCompOff(compoff);
											}
											if(empLeave.getLeaveType().equalsIgnoreCase("sick leave")){
												sl	=	leaveQuotaBean.getSl();
												sl	=	sl-0.5;
												leaveQuotaBean.setSl(sl);
											}
											if(empLeave.getLeaveType().equalsIgnoreCase("casul leave")){
												cl	=	leaveQuotaBean.getCl();
												cl	=	cl-0.5;
												leaveQuotaBean.setCl(cl);
											}
											if(empLeave.getLeaveType().equalsIgnoreCase("Annual leave")){
												Al	=	leaveQuotaBean.getAl();
												Al	=	Al-0.5;
												leaveQuotaBean.setAl(Al);
											}
											if(empLeave.getLeaveType().equalsIgnoreCase("general leave")){
												Gl	=	leaveQuotaBean.getGeneralLeave();
												Gl	=	Gl-0.5;
												leaveQuotaBean.setGeneralLeave(Gl);
											}if(empLeave.getLeaveType().equalsIgnoreCase("optional leave")){
												ol	=	leaveQuotaBean.getOptionalLeave();
												ol	=	ol-0.5;
												leaveQuotaBean.setOptionalLeave(ol);
											}
											if(empLeave.getLeaveType().equalsIgnoreCase("LOP")){
												if(leaveQuotaBean.getLop()!=null && !leaveQuotaBean.getLop().equals("")){
												lop	=	leaveQuotaBean.getLop();
												lop	=	(long) (lop+0.5);
												leaveQuotaBean.setLop(lop);}else{
													lop=(long) 0.5;
													leaveQuotaBean.setLop(lop);
												}
											}
										}
							      util.update(leaveQuotaBean);
							      request.setAttribute("status", "Employee Leave Apply Successfully");
						         } else{
						           request.setAttribute("status", "Fail in Applying Leave");	  
						         }				
							}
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
	public ActionForward checkLeaveDates(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			try {
				Date frmDate						=	null;
				Date toDate							=	null;
				String employeeId					=	"";
				
				if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equals("")) {
					frmDate	=	formatter.parse(request.getParameter("fromDate"));    
				}
				if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equals("")) {
					toDate	=	formatter.parse(request.getParameter("toDate"));
				}
				if(request.getParameter("employeeId")!= null && !request.getParameter("employeeId").equals("")) {
					employeeId	=	(request.getParameter("employeeId"));
				}
				ArrayList<Object[]> list	=	new ArrayList<Object[]>();
				list						=		dao.getLeaveDatesList(frmDate, toDate, employeeId);
				JsonArray ccArray		 		= 	new JsonArray();
				JsonObject ccRow				=	null;
				StringBuilder sb = new StringBuilder();
				//String sb		=	"";
				sb.append("Leave Already Applied For These Dates: ");
				if(list!=null){
					for(Object[] ccObj:list){
						ccRow			=	new JsonObject();
						if(ccObj.length>0 &&  ccObj[0]!=null){
							ccRow.addProperty("employeeId",ccObj[0].toString());
						}else{
							ccRow.addProperty("employeeId","");
						}
						if(ccObj.length>1 &&  ccObj[1]!=null){
							ccRow.addProperty("leaveDate",formatter.format(ccObj[1]));
							sb.append("\t");
							sb.append(formatter.format(ccObj[1]));
							sb.append(",");
						}else{
							ccRow.addProperty("leaveDate","");
						}
						ccArray.add(ccRow);
					}
				}
				sb.deleteCharAt(sb.length()-1);
				
				response.setContentType("text/html");
			    PrintWriter out 				= 	response.getWriter();
			    out.flush();
			    if(list!=null && list.size()>0){
			    	response.getWriter().print(sb);
			    	list.clear();
			    }else{
			    	response.getWriter().print("No Data");
			    }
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
	public ActionForward searchEmployeeLeaveDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		String term							=	request.getParameter("term");
		list								=	dao.searchEmployeeLeaveDetails(term.toUpperCase());
		try {
			JsonArray array 				= 	new JsonArray();
			if(list!=null && list.size()>0){
				for(Object[] l : list) {
					JsonObject row 		= 	new JsonObject();
					//Employee Id
					if(l.length>0 && l[0]!=null){
						row.addProperty("id",l[0].toString());
					}else{
						row.addProperty("id",(""));
					}
					//Employee Name
					if(l.length>1 && l[1]!=null){
						if(l.length>2 && l[2]!=null){
							row.addProperty("name",l[1].toString()+" "+l[2].toString()+" "+l[3].toString());
						}else{
							row.addProperty("name",l[1].toString()+" "+l[3].toString());
						}
					}else{
						row.addProperty("name",(""));
					}
					//Department
					if(l.length>4 && l[4]!=null){
						row.addProperty("departmentId",l[4].toString());
					}else{
						row.addProperty("departmentId",(""));
					}
					//Position
					if(l.length>5 && l[5]!=null){
						row.addProperty("positionId",l[5].toString());
					}else{
						row.addProperty("positionId",(""));
					}
					//StartDate
					if(l.length>6 && l[6]!=null){
						row.addProperty("startDate",formatter.format((Date)l[6]));
					}else{
						row.addProperty("startDate",(""));
					}
					//EndDate
					if(l.length>7 && l[7]!=null){
						row.addProperty("endDate",formatter.format((Date)l[7]));
					}else{
						row.addProperty("endDate",(""));
					}
					//Casual Leave
					if(l.length>8 && l[8]!=null){
						row.addProperty("casualLeave",l[8].toString());
					}else{
						row.addProperty("casualLeave",(""));
					}
					//Sick Leave
					if(l.length>9 && l[9]!=null){
						row.addProperty("sickLeave",l[9].toString());
					}else{
						row.addProperty("sickLeave",(""));
					}
					//Compoff
					if(l.length>10 && l[10]!=null){
						row.addProperty("compoff",l[10].toString());
					}else{
						row.addProperty("compoff",(""));
					}
					if(l.length>11 && l[11]!=null){
						row.addProperty("annualLeave",l[11].toString());
					}else{
						row.addProperty("annualLeave",(""));
					}
					if(l.length>12 && l[12]!=null){
						row.addProperty("optionalLeave",l[12].toString());
					}else{
						row.addProperty("optionalLeave",(""));
					}
					if(l.length>13 && l[13]!=null){
						row.addProperty("generalLeave",l[13].toString());
					}else{
						row.addProperty("generalLeave",(""));
					}
					array.add(row);
				}
				list.clear();
			}
			response.getWriter().print(array.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
}
