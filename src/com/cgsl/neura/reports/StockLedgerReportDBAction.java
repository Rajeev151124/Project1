package com.cgsl.neura.reports;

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
@SuppressWarnings({"rawtypes"})
public class StockLedgerReportDBAction extends DispatchAction{
	
	Utility	util				=	Utility.getInstance();
	StockLedgerReportDAO dao		= 	new StockLedgerReportDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(StockLedgerReportDBAction.class);
	
	
	public ActionForward stockLedgerReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		ArrayList list			  = 	null;
		String fromDate1		  =	     "";
		String toDate1			  =	     "";
		String storeId            =      "";
		String materialDesc       =      "";
		String materialId         =      "";
		Date fromDate             =      null;
		Date toDate               =      null;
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
			if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
				storeId		=	request.getParameter("storeId");
			}
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				materialId		=	request.getParameter("materialId");
			}
			if(request.getParameter("materialDesc")!=null && !request.getParameter("materialDesc").equals("")){
				materialDesc		=	request.getParameter("materialDesc");
			}
			
			
			if(fromDate !=  null && toDate != null && storeId != null && materialId != null) {
				list = dao.getstockLedgerReport(fromDate,toDate,storeId,materialId);
			}
			
			request.setAttribute("detailsList", list);
			request.setAttribute("fromDate", fromDate);
			request.setAttribute("toDate", toDate);
			request.setAttribute("storeId", storeId);
			request.setAttribute("materialId", materialId);
			request.setAttribute("materialDesc", materialDesc);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return mapping.findForward("success");
	}

}
