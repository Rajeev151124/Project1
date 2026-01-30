package com.cgsl.neura.reports;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
@SuppressWarnings({"unchecked","rawtypes"})
public class LoginScrollReportDBAction extends DispatchAction {

	org.apache.log4j.Logger log			=	Logger.getLogger(LoginScrollReportDBAction.class);
	Utility util=Utility.getInstance();
	LoginScrollReportDAO dao=new LoginScrollReportDAO();
	
	public ActionForward searchUsers(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		String term							=	request.getParameter("term");
		list								=	dao.searchEmp(term.toUpperCase());
		try {
			JsonArray array 				= 	new JsonArray();
			if(list!=null && list.size()>0){
				for(Object[] l : list) {
					JsonObject row 		= 	new JsonObject();
					// Id
					if(l.length>0 && l[0]!=null){
						row.addProperty("id",l[0].toString());
					}else{
						row.addProperty("id",(""));
					}
					//Employee Name
					if(l.length>1 && l[1]!=null){
						if(l.length>2 && l[2]!=null){
							row.addProperty("name",l[1].toString());
						}else{
							row.addProperty("name",l[1].toString());
						}
					}else{
						row.addProperty("name",(""));
					}	
					array.add(row);
				}
				list.clear();
			}
			response.getWriter().print(array.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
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
	
	
	public ActionForward getLoginDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String reportCategory	=	"";
		String  userName        =   "";
		Integer  userId          =   0;
	    try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate				=	util.convertStringToDateFormat(toDate1);
	    	}
	    	if(request.getParameter("reportCategory")!=null){
	    		reportCategory=request.getParameter("reportCategory").trim();
	    	}
	    	if(request.getParameter("userName")!=null){
	    		userName			=	request.getParameter("userName");
	    	}
	    	if(request.getParameter("userId")!=null){
	    		userId			=	Integer.parseInt(request.getParameter("userId"));
	    	}
	    	list	=	dao.userLoginDetails(fromDate,toDate,reportCategory,userId);
	    	if(list!=null && list.size()>0){
		    	request.setAttribute("reportCategoryList", list);
	    	}else{
	    		request.setAttribute("status", "No records found");
	    	}
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("empName",userName);
	    	request.setAttribute("userId",userId);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}
	
	
}
