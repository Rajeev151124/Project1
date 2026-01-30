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

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.hrBean.MasterDesignationTbl;
import com.cgsl.neura.hrBean.MasterHrDepartmentTbl;
import com.cgsl.neura.hrBean.TrainingCardTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class TrainingCardDBAction extends DispatchAction { 
	org.apache.log4j.Logger log			=	Logger.getLogger(TrainingCardDBAction.class);
	HrUtility util						=	HrUtility.getInstance();
	Utility util1                       =   Utility.getInstance();
	TrainingCardDAO dao					=	new TrainingCardDAO();
	SimpleDateFormat df 		        = 	new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward searchEmpTraining(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		String term							=	request.getParameter("term");
		list								=	dao.search(term.toUpperCase());
		try {
			JsonArray array 				= 	new JsonArray();
			if(list!=null && list.size()>0){
				for(Object[] l : list) {
					JsonObject row 		= 	new JsonObject();
					//Employee Id
					if(l.length>0 && l[0]!=null){
						row.addProperty("employeeId",l[0].toString());
					}else{
						row.addProperty("employeeId",(""));
					}
					//Employee Name
					if(l.length>1 && l[1]!=null){
						if(l.length>2 && l[2]!=null){
							row.addProperty("employeeName",l[1].toString()+" "+l[2].toString()+" "+l[3].toString());
						}else{
							row.addProperty("employeeName",l[1].toString()+" "+l[3].toString());
						}
					}else{
						row.addProperty("employeeName",(""));
					}
					//Department
					if(l.length>4 && l[4]!=null){
						row.addProperty("dept",l[4].toString());
					}else{
						row.addProperty("dept",(""));
					}
					//Design
					if(l.length>5 && l[5]!=null){
						row.addProperty("designation",l[5].toString());
					}else{
						row.addProperty("designation",(""));
					}					
					//doj
					if(l.length>6 && l[6]!=null){
						row.addProperty("doj",df.format((Date)l[6]));
					}else{
						row.addProperty("doj",(""));
					}
					if(l.length>7 && l[7]!=null){
						row.addProperty("designId",l[7].toString());
					}else{
						row.addProperty("designId",(""));
					}
					if(l.length>8 && l[8]!=null){
						row.addProperty("deptHrId",l[8].toString());
					}else{
						row.addProperty("deptHrId",(""));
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
	
	 public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		 
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		
		 try {
				TrainingCardTbl trainBean   = 	new TrainingCardTbl();				
				String genBy				=	user.getUserName()+"-";
				int tableLength				=	0;
				EmployeeProfDetailsTbl	prof= null;
				MasterDesignationTbl desig  = null;
				MasterHrDepartmentTbl dep   =  null;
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
				if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equalsIgnoreCase("")){
					prof	=	new EmployeeProfDetailsTbl();
					prof.setEmployeeId(request.getParameter("employeeId"));
				}
				trainBean.setEmployeeProfDetailsTbl(prof);
				if(request.getParameter("doj")!=null && !request.getParameter("doj").equalsIgnoreCase("")){
					
					trainBean.setDoj(df.parse(request.getParameter("doj")));
					
				}
				if(request.getParameter("designationId")!=null && !request.getParameter("designationId").equalsIgnoreCase("")){
					desig = new MasterDesignationTbl();
					desig.setDesignId(Long.parseLong(request.getParameter("designationId")));
				}
				trainBean.setMasterDesignationTbl(desig);
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equalsIgnoreCase("")){
					dep = new MasterHrDepartmentTbl();
				    dep.setDeptHrId(Integer.parseInt(request.getParameter("deptId")));
				}
				trainBean.setMasterHrDepartmentTbl(dep);				
				if(request.getParameter("trainTblLength")!=null && !request.getParameter("trainTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("trainTblLength"));
					for(int i=0; i<=tableLength; i++) {
						if(request.getParameter("trainDate"+i)!=null && !request.getParameter("trainDate"+i).equals("")){
							
							trainBean.setDot(df.parse(request.getParameter("trainDate"+i)));
							
						}
						if(request.getParameter("time"+i)!=null && !request.getParameter("time"+i).equals("")){
							trainBean.setTiming(request.getParameter("time"+i));
						}
						if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
							trainBean.setLocation(request.getParameter("location"+i));
						}
						if(request.getParameter("topics"+i)!=null && !request.getParameter("topics"+i).equals("")){
							trainBean.setTopic(request.getParameter("topics"+i));
						}
						if(request.getParameter("trainer"+i)!=null && !request.getParameter("trainer"+i).equals("")){
							trainBean.setTrainer(request.getParameter("trainer"+i));
						}
						if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
							trainBean.setRemarks(request.getParameter("remarks"+i));
						}	
						long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						trainBean.setGeneratedBy(genBy);
						trainBean.setGeneratedDate(resultdate);
						trainBean.setGeneratedTime(resultdate);
						boolean flag = util1.save(trainBean);
				        if(flag){
					      request.setAttribute("status", "Training Details Saved Successfully ");
				        }else{
				           request.setAttribute("status", "Failed To Save Training Details ");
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
	 
	 
	 public ActionForward searchTrainedEmp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			Collection<Object[]> list	   =	new ArrayList<Object[]>();
			String fromDate1=request.getParameter("fromDate");
			String toDate1=request.getParameter("toDate");
			Date fromDate=null;
			Date toDate=null;
			SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
			if(fromDate1!=null && !fromDate1.equals("")){
				fromDate=util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1!=null && !toDate1.equals("")){
				toDate=util.convertStringToDateFormat(toDate1);
			}
			JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
			String sEcho 									= 	param.sEcho;
			long pageNo										=	0;
			if(param.iDisplayStart==0){
				pageNo										=	1;
			}else{
				pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchTrainedEmployees(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				
				for(Object[] c : list) {
					JsonArray row 				= 	new JsonArray();
					// employee id 
					if(c.length>0 && c[0]!=null && !c[0].toString().equals("")){
						row.add(new JsonPrimitive(c[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// name 
					if(c.length>1 && c[1]!=null && !c[1].toString().equals("")){
						row.add(new JsonPrimitive(c[1].toString() +" "+ c[3].toString() ));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//design
					if(c.length>4 && c[4]!=null && !c[4].toString().equals("")){
						row.add(new JsonPrimitive(c[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// dept 
					if(c.length>5 && c[5]!=null && !c[5].toString().equals("")){
						row.add(new JsonPrimitive(c[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// date 
					if(c.length>6 && c[6]!=null && !c[6].toString().equals("")){
						row.add(new JsonPrimitive(sdf.format((Date)c[6])));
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
	 
	 public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		 			
			String empId								=	 request.getParameter("employeeId");
			
			ArrayList<TrainingCardTbl> list		= new ArrayList<TrainingCardTbl>();
			if(empId != null && empId != "") {
				list	=	dao.display(empId);
			}
			request.setAttribute("empId", empId);
			request.setAttribute("empName", request.getParameter("employeeName"));
			request.setAttribute("dep",request.getParameter("dept"));
			request.setAttribute("design",request.getParameter("designation"));
			request.setAttribute("dojoin", request.getParameter("doj"));
			
			request.setAttribute("formBean", list);
			return mapping.findForward("display");
		}
}
