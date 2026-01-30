package com.cgsl.neura.hrutility;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
/*
 * author rajababu
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class HrAjaxAction  extends DispatchAction {
	HrUtility hrutil 				= 	HrUtility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(HrAjaxAction.class);
	SimpleDateFormat df 		= 	new SimpleDateFormat("dd/MM/yyyy");
	/** 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward getStates(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			
		} catch(Exception e) {
			hrutil.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward(null);
	} 
	
	public ActionForward searchEmployeeDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		String term							=	request.getParameter("term");
		list								=	hrutil.searchEmployeeDetails(term.toUpperCase());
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
						row.addProperty("startDate",df.format((Date)l[6]));
					}else{
						row.addProperty("startDate",(""));
					}
					//EndDate
					if(l.length>7 && l[7]!=null){
						row.addProperty("endDate",df.format((Date)l[7]));
					}else{
						row.addProperty("endDate",(""));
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
			//util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//Added By Dharani
	public ActionForward getEmpTypeByDeptForHrEmployeeRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache"); 
		try {
			String str			=	"";
			if(request.getParameter("deptID") != "") {
				Hashtable ht		= 	hrutil.getEmpList(Integer.parseInt(request.getParameter("deptID")));
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				String id			=	"";
				String desc			=	"";
				for(int i=0;i<listOfIds.size();i++) {
					id 				= 	listOfIds.get(i).toString();
					desc 			= 	ht.get(id).toString();
					if(!str.equals("")) {
						str			=	str+","+id;
					} else {
						str			=	id.toString();
					}	
					str 			= 	str +","+desc;  	   
				}
				response.getWriter().write("<tag>"+str+"</tag>");
			}
		}catch(Exception e) {
			log.error(" error in  getEmpTypeByDeptForHrEmployeeRoster method  !", e);
		}
		return mapping.findForward(null);
	}
	public ActionForward getShiftByDeptForHrEmployeeRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache"); 
		try {
			String str			=	"";
			if(request.getParameter("deptID") != "") {
				Hashtable ht		= 	hrutil.getShiftsList(Integer.parseInt(request.getParameter("deptID")));
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				Integer id			=	0; 
				String desc			=	"";
				for(int i=0;i<listOfIds.size();i++) {
					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
					desc 			= 	ht.get(id).toString();
					if(!str.equals("")) {
						str			=	str+","+id;
					} else {
						str			=	id.toString();
					}	
					str 			= 	str +","+desc;  	   
				}
				response.getWriter().write("<tag>"+str+"</tag>");
			}
		}catch(Exception e) {
			log.error(" error in  getShiftByDeptForHrEmployeeRoster method  !", e);
		}
		return mapping.findForward(null);
	}
	public ActionForward getEmpByShiftForHrEmployeeRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache"); 
		try {
			String str			=	"";
			if(request.getParameter("deptID") != "") {
				Hashtable ht		= 	hrutil.getEmployeesList(Integer.parseInt(request.getParameter("shiftID")),Integer.parseInt(request.getParameter("deptID")));
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				String id			=	""; 
				String desc			=	"";
				for(int i=0;i<listOfIds.size();i++) {
					id 				= 	listOfIds.get(i).toString();
					desc 			= 	ht.get(id).toString();
					if(!str.equals("")) {
						str			=	str+","+id;
					} else {
						str			=	id;
					}	
					str 			= 	str +","+desc;  	   
				}
				response.getWriter().write("<tag>"+str+"</tag>");
			}
		}catch(Exception e) {
			log.error(" error in  getEmpByShiftForHrEmployeeRoster method  !", e);
		}
		return mapping.findForward(null);
	}
	
	public ActionForward searchEmployeeFromHR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		String term							=	request.getParameter("term");
		list								=	hrutil.searchEmployeeFromHR(term.toUpperCase());
		try {
			JsonArray array 				= 	new JsonArray();
			if(list!=null && list.size()>0){
				for(Object[] l : list) {
					JsonObject row 		= 	new JsonObject();
					//Employee first name
					if(l.length>0 && l[0]!=null){
						row.addProperty("fName",l[0].toString());
					}else{
						row.addProperty("fName",(""));
					}
					//Employee last Name
					if(l.length>1 && l[1]!=null){
						row.addProperty("lName",l[1].toString());
					}else{
						row.addProperty("lName",(""));
					}
					//middle name
					if(l.length>2 && l[2]!=null){
						row.addProperty("mName",l[2].toString());
					}else{
						row.addProperty("mName",(""));
					}
					//pan card 
					if(l.length>3 && l[3]!=null){
						row.addProperty("panCard",l[3].toString());
					}else{
						row.addProperty("panCard",(""));
					}
					// employee Id
					if(l.length>4 && l[4]!=null){
						row.addProperty("empId",l[4].toString());
					}else{
						row.addProperty("empId",(""));
					}
					//date of Join
					if(l.length>5 && l[5]!=null){
						row.addProperty("doj",df.format((Date)l[5]));
					}else{
						row.addProperty("doj",(""));
					}
					//gender
					if(l.length>6 && l[6]!=null){
						row.addProperty("gender",l[6].toString());
					}else{
						row.addProperty("gender",(""));
					}
					//date of Birth
					if(l.length>7 && l[7]!=null){
						row.addProperty("dob",df.format((Date)l[7]));
					}else{
						row.addProperty("dob",(""));
					}
					//position 
					if(l.length>8 && l[8]!=null){
						row.addProperty("position",l[8].toString());
					}else{
						row.addProperty("position",(""));
					}
					//mail id
					if(l.length>9 && l[9]!=null){
						row.addProperty("mail",l[9].toString());
					}else{
						row.addProperty("mail",(""));
					}					
					//designation 
					
					if(l.length>10 && l[10]!=null){
						row.addProperty("designation",l[10].toString());
					}else{
						row.addProperty("designation",(""));
					}
					//title
					if(l.length>11 && l[11]!=null){
						row.addProperty("title",l[11].toString());
					}else{
						row.addProperty("title",(""));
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
