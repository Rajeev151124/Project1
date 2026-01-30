package com.cgsl.neura.reports;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.RtFractionIssueDetalisTbl;
import com.cgsl.neura.utility.Utility;

public class RadiotheraphyFractionReportDBAction extends DispatchAction{
	
	
	org.apache.log4j.Logger log			=	Logger.getLogger(RadiotheraphyFractionReportDBAction.class);
	Utility util 			= 	Utility.getInstance();
	RadiotheraphyFractionReportDAO dao= new RadiotheraphyFractionReportDAO();
	ArrayList<RtFractionIssueDetalisTbl> list=	null;
	String adjCategory		=	"";

	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response){
		
		String rtNo="";
		String orderIdNo="";
		
		if(request.getParameter("radiotheraphyNo")!=null && !request.getParameter("radiotheraphyNo").equals(" ")){
			rtNo=request.getParameter("radiotheraphyNo");		
						
		}
		
		if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals(" ")){
			orderIdNo=request.getParameter("orderId");		
						
		}
		
		list=dao.getRadiotherpahyFractionReport(rtNo,orderIdNo);

		if(request.getParameter("AdjCategory")!=null){
    		adjCategory=request.getParameter("AdjCategory");
    	}
		
			request.setAttribute("radiotheraphyNo", request.getParameter("radiotheraphyNo"));
			request.setAttribute("radiotheraphyList", list);
			request.setAttribute("AdjDetCategory", adjCategory);
			return mapping.findForward("success");


}
}