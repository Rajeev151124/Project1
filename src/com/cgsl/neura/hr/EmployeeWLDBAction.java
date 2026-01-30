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

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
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
public class EmployeeWLDBAction extends DispatchAction {

	org.apache.log4j.Logger log			=	Logger.getLogger(EmployeeWLDBAction.class);
	HrUtility util						=	HrUtility.getInstance();
	Utility util1                       =   Utility.getInstance();
    EmployeeWLDAO dao						=	new EmployeeWLDAO();
    SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");	
    public ActionForward searchEmployeeWL(ActionMapping mapping,ActionForm form, 
    		HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String department1       =   request.getParameter("department");
		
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
			department1 = request.getParameter("department");
			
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
		Integer loginUserId=0;
		/*HttpSession userSession	=	request.getSession(false);
		if(userSession.getAttribute("LoginDetails") != null) {
			UserProfilesTbl userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
			loginUserId = userForm.getUserId();
		}*/
		UserProfilesTbl upt =(UserProfilesTbl)util1.getObject("UserProfilesTbl", "userId", loginUserId.toString(), 0, 0l);
		EmpDetailsTbl edt =(EmpDetailsTbl)util1.getObject("EmpDetailsTbl", "employeeId", upt.getEmpDetailsTbl().getEmployeeId().toString(), 0, 0l);
		EntityWithPageCount ep	=	dao.searchEmployeeWL(fromDate,toDate,leaveID,department1,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util1.getDateFormat(), edt, upt);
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
    
    public ActionForward cancelEmpLeave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String leaveHeaderId						=	 request.getParameter("leaveHeaderId");
		EmployeeAppliedLeaveTbl	headerBean1			=	null;
		EmployeeLeaveDetailsTbl	itemBean1			=	null;
		ArrayList<EmployeeLeaveDetailsTbl> list					=	null;
		
		if(leaveHeaderId != null && !leaveHeaderId.equals("")) {
			headerBean1 = (EmployeeAppliedLeaveTbl)util1.getObjectWithTwoConditions("EmployeeAppliedLeaveTbl", "id", leaveHeaderId, "", "");
		}
		if(headerBean1!=null){
			headerBean1.setReason(request.getParameter("reasonForCancellation"));
			headerBean1.setCommonStatus("Cancelled");
			list	=	dao.displayLeaveDetails(Long.parseLong(leaveHeaderId));
			if(list!=null && list.size()>0){
				for(int i=0;i<list.size();i++){
					itemBean1	=	(EmployeeLeaveDetailsTbl)list.get(i);
					itemBean1.setStatus("Cancelled");
					util1.update(itemBean1);
				}
			}
			util1.update(headerBean1);
		}
		request.setAttribute("leaveHeaderId", leaveHeaderId);
		request.setAttribute("buttonText","Accept");
		return mapping.findForward("failure");
	}
    
}
