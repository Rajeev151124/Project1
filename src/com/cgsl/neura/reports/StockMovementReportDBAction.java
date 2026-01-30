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
public class StockMovementReportDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(IpdFinalPayReportsDBAction.class);
	StockMovementReportDAO dao			=	new StockMovementReportDAO();
	Utility util 			= 	Utility.getInstance();
	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		
		
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		ArrayList list			=	null;
		String storeId            =      "";
		String materialId         =      "";
		String materialDesc       =      "";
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
	    		list	=	dao.dailyWiseIpdFinalReport(fromDate,toDate,storeId,materialId);
			}
			request.setAttribute("fromDate", fromDate);
	    	request.setAttribute("toDate", toDate);
	    	request.setAttribute("paymentCategoryList", list);
	    	request.setAttribute("displayTable", "displayTable");
	    	request.setAttribute("storeId", storeId);
			request.setAttribute("materialId", materialId);
			request.setAttribute("materialDesc", materialDesc);
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
}
