package com.cgsl.neura.hr;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.hrBean.MasterHrHolidayCalendarTbl;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonIOException;
@SuppressWarnings({"unchecked"})
public class HolidayCalendarDBAction extends DispatchAction {
	Utility    util                         =   Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(HolidayCalendarDBAction.class);
	HolidayCalendarDAO  dao					=   new HolidayCalendarDAO();
	

	public ActionForward saveHolidays(ActionMapping mapping,ActionForm form,
		HttpServletRequest request,HttpServletResponse response) throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		MasterHrHolidayCalendarTbl mstrHoliTbl = null;
		int tableLength				=	0;
		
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
					
		if(request.getParameter("holidayTblLength")!=null && !request.getParameter("holidayTblLength").equals("")){
			tableLength = Integer.parseInt(request.getParameter("holidayTblLength"));
			
			for(int i=0; i<=tableLength; i++) {
				
				if(request.getParameter("holidayId"+i)!=null && !request.getParameter("holidayId"+i).equalsIgnoreCase("")) {
					mstrHoliTbl	=	(MasterHrHolidayCalendarTbl)util.getObjectWithTwoConditions("MasterHrHolidayCalendarTbl", "holidayId", request.getParameter("holidayId"+i), "","");
				}else{
					mstrHoliTbl	=	new MasterHrHolidayCalendarTbl();
				}
				
				
				if(mstrHoliTbl.getHolidayId()==null){
						
											
					if(request.getParameter("holidayDesc"+i)!=null && !request.getParameter("holidayDesc"+i).equalsIgnoreCase("")) {
						 mstrHoliTbl.setHolidayDesc(request.getParameter("holidayDesc"+i));
					}				
					if(request.getParameter("holidayDate"+i)!=null && !request.getParameter("holidayDate"+i).equalsIgnoreCase("")) {
						 mstrHoliTbl.setHolidayDt(util.convertStringToDateFormat(request.getParameter("holidayDate"+i)));
					}
					if(request.getParameter("holidayDay"+i)!=null && !request.getParameter("holidayDay"+i).equalsIgnoreCase("")) {
						 mstrHoliTbl.setHolidayDay(request.getParameter("holidayDay"+i));
					}			
					boolean flag = util.update(mstrHoliTbl);
			        if(flag){
				      request.setAttribute("status", "Holiday Calendar Created Successfully");	       
			         } else{
			           request.setAttribute("status", "Failed in Creation of Holiday Calendar");	  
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
	
	

	public ActionForward getHolidaysData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<MasterHrHolidayCalendarTbl> list					=	   new ArrayList<MasterHrHolidayCalendarTbl>();
		    list	=	dao.getHolidays();
		    
		    
			request.setAttribute("HolidayList",list);			
			request.setAttribute("buttonText","update");			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward deleteHolidayDate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String holidayId = request.getParameter("holiday").toString(); 
			dao.deleteHolidayRecord("MasterHrHolidayCalendarTbl",holidayId);
           request.setAttribute("status", "Selected Date Deleted Successfully");	       
	      
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	 
}
