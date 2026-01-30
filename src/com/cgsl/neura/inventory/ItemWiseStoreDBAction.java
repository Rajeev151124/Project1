package com.cgsl.neura.inventory;

import java.text.SimpleDateFormat;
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

public class ItemWiseStoreDBAction extends DispatchAction {
	Utility	util				=	new Utility();
	ItemWiseStoreDAOction dao		= 	new ItemWiseStoreDAOction();
	org.apache.log4j.Logger log	=	Logger.getLogger(ItemWiseStoreDBAction.class);
	
	
	public ActionForward Reports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		ArrayList list			  = 	null;
		String fromDate1		  =	     "";
		String toDate1			  =	     "";
		String fromStore       =      "";
		String toStore         =      "";
		Date fromDate             =      null;
		Date toDate               =      null;
		SimpleDateFormat sdf1	  =	new SimpleDateFormat("dd/MM/yyyy");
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
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore		=	request.getParameter("fromStore");
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStore		=	request.getParameter("toStore");
			}
			if(fromDate !=  null && toDate != null ) {
				list = dao.Report(fromDate,toDate,fromStore,toStore);
			}
			if(list!=null && list.size()>0){
		    	request.setAttribute("detailsList1", list);
	    	}else{
	    		request.setAttribute("status", "No records found");
	    	}
			request.setAttribute("detailsList1", list);
			request.setAttribute("fromDate", fromDate);
			request.setAttribute("toDate", toDate);
			request.setAttribute("fromStore", fromStore);
			request.setAttribute("toStore", toStore);
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return mapping.findForward("success");
	}

}
