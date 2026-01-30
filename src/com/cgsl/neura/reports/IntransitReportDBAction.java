package com.cgsl.neura.reports;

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
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class IntransitReportDBAction extends DispatchAction {
	
	org.apache.log4j.Logger log	= Logger.getLogger(IntransitReportDBAction.class);
	IntransitReportDAO dao = new IntransitReportDAO();
	Utility util = Utility.getInstance();
	
	/*public ActionForward searchInTransitStockReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		SimpleDateFormat  sdf2=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchInTransitStock(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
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
				//material id
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//material Desc
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//from store
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//to store
				if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//req qty
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//req by
				if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//req time
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(sdf2.format((Date)ed[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//issue qty 
				if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//issued by
				if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//issued time
				if(ed.length>9 && ed[9]!=null){
					row.add(new JsonPrimitive(sdf2.format((Date)ed[9])));
				} else {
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	
	}*/
public ActionForward searchInTransitStockReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
	log.info("***searchInTransitStockReport***");
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String reportCategory	=	"";
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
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
	    	Integer isAdmin=0, userLocId=0;
			Long empId=0l;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		if(user!=null){
			if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				userLocId  = user.getMasterLocationTbl().getLocationId();
			}if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
				empId=user.getEmpDetailsTbl().getEmployeeId();
			}
			EmpDetailsTbl edt = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", empId.toString(), 0, 0l);
			if(edt!=null && edt.getIsAdmin()!=null){
				isAdmin=edt.getIsAdmin();
			}
		}
            String masterLocationListSize=util.getLocationListSize();
			String locationIds[];
			Integer locationId= 0;
	  		Integer locationId1=0;
	  		Integer locationSize=0;
	  		if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
				String locset="";
				String locations[]=request.getParameterValues("locationId");
				locationSize = locations.length;
				if(locations.length > 1 ) {
				   	for(int i=0;i<locations.length;i++) {
				   		locset=locset+(locations[i])+"@";
					}
				}else{
					locationId=Integer.parseInt(request.getParameter("locationId"));
				}
				if(locset!=null & !locset.equals("")){
					locationIds=locset.split("@");
					if(locationIds!=null && locationIds.length>=1){
						locationId=Integer.parseInt(locationIds[0]);
					}
					if(locationIds!=null && locationIds.length>=2){
						locationId1=Integer.parseInt(locationIds[1]);
					}
					
				}
  			}
	    	list	=	dao.searchInTransitStockReport(fromDate,toDate,locationId,locationId1,userLocId,isAdmin,locationSize,masterLocationListSize);
	    	if(list!=null && list.size()>0){
		    	request.setAttribute("reportCategoryList", list);
	    	}else{
	    		request.setAttribute("status", "No records found");
	    	}
	    	request.setAttribute("reportCategory", reportCategory);
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("failure");
	}
}
