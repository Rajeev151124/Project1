package com.cgsl.neura.hr;

import java.io.PrintWriter;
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

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hrBean.EmpLeaveQuotaTbl;
import com.cgsl.neura.hrBean.EmployeeAppliedLeaveTbl;
import com.cgsl.neura.hrBean.EmployeeLeaveDetailsTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class ApprovedLeaveCancellationDBAction extends DispatchAction {
	

	org.apache.log4j.Logger log			=	Logger.getLogger(ApprovedLeaveCancellationDBAction.class);
	HrUtility util						=	HrUtility.getInstance();
	Utility util1                       =   Utility.getInstance();
	ApprovedLeaveCancellationDAO dao						=	new ApprovedLeaveCancellationDAO();
	
	
	
	 public ActionForward searchLeaveCancaellationWL(ActionMapping mapping,ActionForm form, 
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
			
			EntityWithPageCount ep	=	dao.searchApproveLeaveCancellation(fromDate,toDate,departmentId,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util1.getDateFormat());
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
	 
	 public ActionForward displayLeaveCancellationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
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
	 
	 
	 public ActionForward saveCancelApproveLeave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			try{
				int tableLength							=	0;
				EmployeeLeaveDetailsTbl itemBean		= new EmployeeLeaveDetailsTbl();
				EmployeeAppliedLeaveTbl appliedLeave	= new EmployeeAppliedLeaveTbl();
				int checkCount 							= 0;
				EmpLeaveQuotaTbl	leaveQuotaBean		=	null;
				boolean	updateItemBean					=	false;
				double compoff							=	0;
				double sl								=	0;
				double cl 								=	0;
				
				
				HttpSession session						=	request.getSession(false);
				UserProfilesTbl user					=   (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy 							=   user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+user.getEmpDetailsTbl().getMiddleName()+user.getEmpDetailsTbl().getLastName();
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy;
					
				}
				if(request.getParameter("leaveTblLength")!=null && !request.getParameter("leaveTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("leaveTblLength"));
														for(int i=1; i<=tableLength; i++) {
												if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){
							//Only Checked
														if(request.getParameter("leaveItemId"+i)!=null && !request.getParameter("leaveItemId"+i).equals("")){
								
								itemBean	=	(EmployeeLeaveDetailsTbl)util1.getObjectWithTwoConditions("EmployeeLeaveDetailsTbl", "leaveId", request.getParameter("leaveItemId"+i), "", "");
							}
							itemBean.setApproveLeaveCancelDt(new Date(System.currentTimeMillis()));
							itemBean.setApproveLeaveCancelBy(genBy);
							itemBean.setStatus("Cancelled");
						}	
						if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							itemBean.setReason(request.getParameter("remarks"));
							
						}
			 updateItemBean = util1.update(itemBean);
			 if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")) {
				 if(request.getParameter("leaveItemId"+i)!=null && !request.getParameter("leaveItemId"+i).equals("")){
					 appliedLeave = (EmployeeAppliedLeaveTbl)util1.getObjectWithTwoConditions("EmployeeAppliedLeaveTbl", "id", request.getParameter("leaveHeaderId"), "", "");
				 }
				 appliedLeave.setCommonStatus("Cancelled");
			 }else {
				 checkCount++;
			 }
			 if(checkCount > 0) {
				 appliedLeave.setCommonStatus("Partial Approved");
			 }
			 util1.update(appliedLeave);
					} // for loop							
				}// if 	
				
				if(updateItemBean) {
					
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
							}
							util1.update(leaveQuotaBean);
						}
				}
					request.setAttribute("status","Cancelled Successfully");
			}
				
				
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Approve Leaves");
				log.error(e);
			}
			return mapping.findForward("success");
		} 	
	 	
	 
}
