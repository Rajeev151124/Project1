package com.cgsl.neura.hr;



import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hrBean.EmpLeaveQuotaTbl;
import com.cgsl.neura.hrBean.EmployeeAppliedLeaveTbl;
import com.cgsl.neura.hrBean.EmployeeLeaveDetailsTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class SupervisorDBAction extends DispatchAction {

	org.apache.log4j.Logger log			=	Logger.getLogger(SupervisorDBAction.class);
	HrUtility util						=	HrUtility.getInstance();
	Utility util1                       =   Utility.getInstance();
    SupervisorDAO dao						=	new SupervisorDAO();

    public ActionForward searchSupervisorWL(ActionMapping mapping,ActionForm form, 
    		HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String departmentId       =   request.getParameter("department");
   		
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util1.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util1.convertStringToDateFormat(toDate1);
		}
		Long leaveID			=	null;
		String status			=	"";
			
		
		if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
			departmentId = request.getParameter("department");
		}
		
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
		}
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchSupervisorWL(fromDate,toDate,leaveID,departmentId,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util1.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters employee by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
			 
				//leaveId				
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//from employee ID
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To employee name
				if(ed[2]!=null && !ed[2].equals("")){
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()+" "+ed[3].toString()+" "+ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(ed[2].toString()+" "+ed[4].toString()));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				// department
				if(ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// position
				if(ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//status By
				if(ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				data.add(row);
				
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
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
    
	 public ActionForward displayEmployee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			String leaveHeaderId						=	 request.getParameter("leaveHeaderId");
			ArrayList<EmployeeLeaveDetailsTbl> list			=	null;
			
			if(leaveHeaderId != null && !leaveHeaderId.equals("")) {
				list	=	dao.displayLeaveDetails(Long.parseLong(leaveHeaderId));
			}
			
			request.setAttribute("itemBean2", list);
			request.setAttribute("leaveHeaderId", leaveHeaderId);
			request.setAttribute("buttonText","Accept");
			return mapping.findForward("display");
		}
	 public ActionForward approveLeave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
		 ArrayList<EmployeeLeaveDetailsTbl> list					=	null;
			String fromDate="",toDate="";
			try{
				int tableLength							=	0;
				EmployeeLeaveDetailsTbl itemBean		=	null;
				EmployeeLeaveDetailsTbl itemBean1		=	null;
				EmployeeAppliedLeaveTbl headerBean		=	null;
				EmployeeAppliedLeaveTbl headerBean1		=	null;
				EmployeeProfDetailsTbl empProfBean		=	null;
				EmpLeaveQuotaTbl	leaveQuotaBean		=	null;
				String leaveHeaderId					= 	"";
				String date								=	"";
				String dateTime							=	"";
				boolean	updateItemBean					=	false;
				int PendingCount						=	0;
				int ApprovedCount						=	0;
				int DisapprovedCount					=	0;
				int CancelledCount					    =	0;
				Long lop								=	0l;
				double compoff							=	0;
				double sl								=	0;
				double cl 								=	0;
				double Al 								=	0;
				
				
				HttpSession session						=	request.getSession(false);
				UserProfilesTbl user					=   (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy 							=   user.getUserName()+"-";
				if(request.getParameter("leaveHeaderId")!=null && !request.getParameter("leaveHeaderId").equals("")){
					leaveHeaderId 	= request.getParameter("leaveHeaderId");
					headerBean		=	(EmployeeAppliedLeaveTbl)util1.getObjectWithTwoConditions("EmployeeAppliedLeaveTbl", "id", leaveHeaderId, "", "");
					headerBean.setId(Long.parseLong(leaveHeaderId));
				}
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					fromDate=request.getParameter("fromDate");
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					toDate=request.getParameter("toDate");
				}
				if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
					empProfBean						=	new EmployeeProfDetailsTbl();
					empProfBean.setEmployeeId(request.getParameter("employeeId"));
					
					headerBean.setEmployeeProfDetailsTbl(empProfBean);
				}
				
				if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
					 SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					 date = request.getParameter("date");
					 String time = request.getParameter("time");
					 dateTime = request.getParameter("date")+" "+ request.getParameter("time");
					 headerBean.setGeneratedTime(sd.parse(dateTime));
					
				}
				
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					headerBean.setReason(request.getParameter("remarks"));
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					headerBean.setApprovedBy(request.getParameter("loginBy"));
				}
				headerBean.setGeneratedBy(genBy);
				headerBean.setGeneratedDate(new Date(System.currentTimeMillis()));
				boolean	updateHeaderBean	=	util1.update(headerBean);
				if(updateHeaderBean){
					if(request.getParameter("leaveTblLength")!=null && !request.getParameter("leaveTblLength").equals("")){
						tableLength = Integer.parseInt(request.getParameter("leaveTblLength"));
										
						for(int i=1; i<=tableLength; i++) {
							
							if(request.getParameter("leaveItemId"+i)!=null && !request.getParameter("leaveItemId"+i).equals("")){
								leaveQuotaBean	=	(EmpLeaveQuotaTbl)util1.getObjectWithTwoConditions("EmpLeaveQuotaTbl", "employeeProfDetailsTbl.employeeId", request.getParameter("employeeId"), "", "");
							}
							if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){
								if(request.getParameter("leaveItemId"+i)!=null && !request.getParameter("leaveItemId"+i).equals("")){
									itemBean	=	(EmployeeLeaveDetailsTbl)util1.getObjectWithTwoConditions("EmployeeLeaveDetailsTbl", "leaveId", request.getParameter("leaveItemId"+i), "", "");
								}
								
								itemBean.setStatus("Approved");
								updateItemBean	=	util1.update(itemBean);
								util1.update(leaveQuotaBean);
							}
						}
						if(updateItemBean){
							headerBean1 = (EmployeeAppliedLeaveTbl)util1.getObjectWithTwoConditions("EmployeeAppliedLeaveTbl", "id", leaveHeaderId, "", "");
							if(leaveHeaderId != null && !leaveHeaderId.equals("")) {
								list	=	dao.getCreateIndentDetails(Long.parseLong(leaveHeaderId));
								if(list!=null && list.size()>0){
									for(int i=0;i<list.size();i++){
										itemBean1	=	(EmployeeLeaveDetailsTbl)list.get(i);
										if(itemBean1.getStatus().equalsIgnoreCase("Pending")){
											PendingCount++;
										}else if(itemBean1.getStatus().equalsIgnoreCase("Approved")){
											ApprovedCount++;
										}else if(itemBean1.getStatus().equalsIgnoreCase("Disapproved")){
											DisapprovedCount++;
										}else if(itemBean1.getStatus().equalsIgnoreCase("Cancelled")){
											CancelledCount++;
										}
									}
								}
								if(list.size()==ApprovedCount){
									headerBean1.setCommonStatus("Approved");
								}else if(ApprovedCount>0 && list.size()!=(DisapprovedCount+ApprovedCount+CancelledCount)){
									headerBean1.setCommonStatus("Partial Approved");
								}else if(PendingCount>0 && list.size()!=(DisapprovedCount+ApprovedCount+CancelledCount)){
									headerBean1.setCommonStatus("pending");
								}else if(list.size()==DisapprovedCount ){
									headerBean1.setCommonStatus("Disapproved");
								}else if(DisapprovedCount==(DisapprovedCount+ApprovedCount+CancelledCount)){
									headerBean1.setCommonStatus("Disapproved");
								}else{
									headerBean1.setCommonStatus("Partial Approved");
								}
								util1.update(headerBean1);
							}
						}
					}
					request.setAttribute("status"," Leaves Approved Successfully");
				}else{
					request.setAttribute("status","Failed To Approve Leaves");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Approve Leaves");
				log.error(e);
			}
			request.setAttribute("fromDate", fromDate);
			request.setAttribute("toDate", toDate);
			return mapping.findForward("success");
		} 	
	 
	 public ActionForward disApproveLeave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			ArrayList<EmployeeLeaveDetailsTbl> list					=	null;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			try{
				if(tp.isTokenValid(request,true)) {
				int tableLength							=	0;
				EmployeeLeaveDetailsTbl itemBean		=	null;
				EmployeeLeaveDetailsTbl itemBean1		=	null;
				EmployeeAppliedLeaveTbl headerBean		=	null;
				EmployeeAppliedLeaveTbl headerBean1		=	null;
				EmployeeProfDetailsTbl empProfBean		=	null;
				EmpLeaveQuotaTbl leaveQuotaBean         = null;
				String leaveHeaderId					= 	"";
				String date								=	"";
				String dateTime							=	"";
				boolean	updateItemBean					=	false;
				int PendingCount						=	0;
				int ApprovedCount						=	0;
				int DisapprovedCount					=	0;
				int CancelledCount					=	0;
				Long lop								=	0l;
				double compoff							=	0;
				double sl							   =	0;
				double cl 								=	0;
				double Al 								=	0;
				double Gl 								=	0;
				double ol 								=	0;
				
				
				HttpSession session						=	request.getSession(false);
				UserProfilesTbl user					=   (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy 							=   user.getUserName()+"-";
				if(request.getParameter("leaveHeaderId")!=null && !request.getParameter("leaveHeaderId").equals("")){
					leaveHeaderId 	= request.getParameter("leaveHeaderId");
					headerBean		=	(EmployeeAppliedLeaveTbl)util1.getObjectWithTwoConditions("EmployeeAppliedLeaveTbl", "id", leaveHeaderId, "", "");
					headerBean.setId(Long.parseLong(leaveHeaderId));
				}
				
				if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
					empProfBean						=	new EmployeeProfDetailsTbl();
					empProfBean.setEmployeeId(request.getParameter("employeeId"));
					
					headerBean.setEmployeeProfDetailsTbl(empProfBean);
				}
				
				if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
					 SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					 date = request.getParameter("date");
					 String time = request.getParameter("time");
					 dateTime = request.getParameter("date")+" "+ request.getParameter("time");
					 headerBean.setGeneratedTime(sd.parse(dateTime));
					
				}
				
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					headerBean.setReason(request.getParameter("remarks"));
				}
				headerBean.setGeneratedBy(genBy);
				headerBean.setGeneratedDate(new Date(System.currentTimeMillis()));
				boolean	updateHeaderBean	=	util1.update(headerBean);
				if(updateHeaderBean){
					if(request.getParameter("leaveTblLength")!=null && !request.getParameter("leaveTblLength").equals("")){
						tableLength = Integer.parseInt(request.getParameter("leaveTblLength"));
										
						for(int i=1; i<=tableLength; i++) {
							itemBean				=	new EmployeeLeaveDetailsTbl() ;
							if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
								leaveQuotaBean	=	(EmpLeaveQuotaTbl)util1.getObjectWithTwoConditions("EmpLeaveQuotaTbl", "employeeProfDetailsTbl.employeeId", request.getParameter("employeeId"), "", "");
							}
							if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){//Only checked
								if(request.getParameter("leaveItemId"+i)!=null && !request.getParameter("leaveItemId"+i).equals("")){
									
									itemBean	=	(EmployeeLeaveDetailsTbl)util1.getObjectWithTwoConditions("EmployeeLeaveDetailsTbl", "leaveId", request.getParameter("leaveItemId"+i), "", "");
								}
								itemBean.setStatus("Disapproved");
								if(itemBean.getLeaveDuration()!=null && !itemBean.getLeaveDuration().equalsIgnoreCase("Half Day")){
								if(itemBean.getLeaveType().equalsIgnoreCase("comp off")){
									compoff	=	leaveQuotaBean.getCompOff();
									compoff	=	compoff+1;
									leaveQuotaBean.setCompOff(compoff);
								}
								if(itemBean.getLeaveType().equalsIgnoreCase("sick leave")){
									sl	=	leaveQuotaBean.getSl();
									sl	=	sl+1;
									leaveQuotaBean.setSl(sl);
								}
								if(itemBean.getLeaveType().equalsIgnoreCase("casul leave")){
									cl	=	leaveQuotaBean.getCl();
									cl	=	cl+1;
									leaveQuotaBean.setCl(cl);
								}
								if(itemBean.getLeaveType().equalsIgnoreCase("Annual leave")){
									Al	=	leaveQuotaBean.getAl();
									Al	=	Al+1;
									leaveQuotaBean.setAl(Al);
								}if(itemBean.getLeaveType().equalsIgnoreCase("general leave")){
									Gl	=	leaveQuotaBean.getGeneralLeave();
									Gl	=	Gl+1;
									leaveQuotaBean.setGeneralLeave(Gl);
								}if(itemBean.getLeaveType().equalsIgnoreCase("optional leave")){
									ol	=	leaveQuotaBean.getOptionalLeave();
									ol	=	ol+1;
									leaveQuotaBean.setOptionalLeave(ol);
								}
								if(itemBean.getLeaveType().equalsIgnoreCase("LOP")){
								if(leaveQuotaBean.getLop()!=null && !leaveQuotaBean.getLop().equals("")){
									lop	=	leaveQuotaBean.getLop();
									lop	=	(long) (lop-1);
									leaveQuotaBean.setLop(lop);}}
								}else{
									if(itemBean.getLeaveType().equalsIgnoreCase("comp off")){
										compoff	=	leaveQuotaBean.getCompOff();
										compoff	=	compoff+0.5;
										leaveQuotaBean.setCompOff(compoff);
									}
									if(itemBean.getLeaveType().equalsIgnoreCase("sick leave")){
										sl	=	leaveQuotaBean.getSl();
										sl	=	sl+0.5;
										leaveQuotaBean.setSl(sl);
									}
									if(itemBean.getLeaveType().equalsIgnoreCase("casul leave")){
										cl	=	leaveQuotaBean.getCl();
										cl	=	cl+0.5;
										leaveQuotaBean.setCl(cl);
									}
									if(itemBean.getLeaveType().equalsIgnoreCase("Annual leave")){
										Al	=	leaveQuotaBean.getAl();
										Al	=	Al+0.5;
										leaveQuotaBean.setAl(Al);
									}if(itemBean.getLeaveType().equalsIgnoreCase("general leave")){
										Gl	=	leaveQuotaBean.getGeneralLeave();
										Gl	=	Gl+0.5;
										leaveQuotaBean.setGeneralLeave(Gl);
									}if(itemBean.getLeaveType().equalsIgnoreCase("optional leave")){
										ol	=	leaveQuotaBean.getOptionalLeave();
										ol	=	ol+0.5;
										leaveQuotaBean.setOptionalLeave(ol);
									}
									if(itemBean.getLeaveType().equalsIgnoreCase("LOP")){
									if(itemBean.getLeaveType().equalsIgnoreCase("LOP")){
										if(leaveQuotaBean.getLop()!=null && !leaveQuotaBean.getLop().equals("")){
										lop	=	leaveQuotaBean.getLop();
										lop	=	(long) (lop-0.5);
										leaveQuotaBean.setLop(lop);}
									}}
								}
								updateItemBean	=	util1.update(itemBean);
								  util1.update(leaveQuotaBean);
							}
						}
						if(updateItemBean){
							headerBean1 = (EmployeeAppliedLeaveTbl)util1.getObjectWithTwoConditions("EmployeeAppliedLeaveTbl", "id", leaveHeaderId, "", "");
							if(leaveHeaderId != null && !leaveHeaderId.equals("")) {
								list	=	dao.getCreateIndentDetails(Long.parseLong(leaveHeaderId));
								if(list!=null && list.size()>0){
									for(int i=0;i<list.size();i++){
										itemBean1	=	(EmployeeLeaveDetailsTbl)list.get(i);
										if(itemBean1.getStatus().equalsIgnoreCase("Pending")){
											PendingCount++;
										}else if(itemBean1.getStatus().equalsIgnoreCase("Approved")){
											ApprovedCount++;
										}else if(itemBean1.getStatus().equalsIgnoreCase("Disapproved")){
											DisapprovedCount++;
										}else if(itemBean1.getStatus().equalsIgnoreCase("Cancelled")){
											CancelledCount++;
										}
									}
								}
								if(list.size()==ApprovedCount){
									headerBean1.setCommonStatus("Approved");
								}else if(ApprovedCount>0 && list.size()!=(DisapprovedCount+ApprovedCount+CancelledCount)){
									headerBean1.setCommonStatus("Partial Approved");
								}else if(PendingCount>0 && list.size()!=(DisapprovedCount+ApprovedCount+CancelledCount)){
									headerBean1.setCommonStatus("pending");
								}else if(list.size()==DisapprovedCount ){
									headerBean1.setCommonStatus("Disapproved");
								}else if(DisapprovedCount==(DisapprovedCount+ApprovedCount+CancelledCount)){
									headerBean1.setCommonStatus("Disapproved");
								}else{
									headerBean1.setCommonStatus("Partial Approved");
								}
								util1.update(headerBean1);
							}
						}
					}
					request.setAttribute("status"," Leaves Disapproved");
				}else{
					request.setAttribute("status","Failed To Disapprove Leaves");
				}
			}}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Disapprove Leaves");
				log.error(e);
			}
			return mapping.findForward("success");
		}
}
