package com.cgsl.neura.operations;

import java.util.ArrayList;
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
import com.cgsl.neura.utility.Utility;

public class DiscardedItemsReportDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(DiscardedItemsReportDBAction.class);
	DiscardedItemsReportDBActionDAO dao	=	new DiscardedItemsReportDBActionDAO();
	Utility util 			= 	Utility.getInstance();
	@SuppressWarnings("rawtypes")
	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		
		String fromDate1		=	"";
		String toDate1			=	"";
		Integer store          =   0;
		String discardMethod    =   "";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		
	    try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate		=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate			=	util.convertStringToDateFormat(toDate1);
	    	}
	    	if(request.getParameter("store")!=null && !request.getParameter("store").equals("")){
	    		store		  =	Integer.parseInt(request.getParameter("store"));
			}
	    	if(request.getParameter("discardMethod")!=null && !request.getParameter("discardMethod").equals("")){
	    		discardMethod   =	request.getParameter("discardMethod");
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
	    	list	=	dao.discardedItemsReport(fromDate,toDate,locationId,locationId1,userLocId,isAdmin,locationSize,masterLocationListSize,store,discardMethod);
	    	
	    	request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("store", store);
	    	request.setAttribute("discardMethod", discardMethod);
	    	request.setAttribute("discardedItemsReportList", list);
	    	request.setAttribute("displayTable", "displayTable");
	    	
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    return mapping.findForward("success");
	}
	
}