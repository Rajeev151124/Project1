package com.cgsl.neura.operations;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

//import com.cgsl.neura.utility.JCOUtility;
public class GoodsDefaultAction extends Action {
	 org.apache.log4j.Logger log				=	Logger.getLogger(GoodsDefaultAction.class);
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		HttpSession session	=	request.getSession(false);
		// Removing cancel bed attributes from session
		session.removeAttribute("CancelList");	
		session.removeAttribute("CancelFormBean");
		// Removing CSSD attributes from session
		session.removeAttribute("mlcreport");			
		session.removeAttribute("SearchCssdVO");
		session.removeAttribute("issueList");				
		session.removeAttribute("CssdIssueVO");	
		// Removing Inventory attributes from session
		session.removeAttribute("transactionitem");
		session.removeAttribute("transactionspecification");
		session.removeAttribute("refdoctype");
		session.removeAttribute("invoiceno");
		session.removeAttribute("gdsreceived");
		session.removeAttribute("valuationClass");
		session.removeAttribute("MovementTypeList");
		session.removeAttribute("ProfitCenterList");
		session.removeAttribute("StockTypeList");
		session.removeAttribute("CostCenterList");
		session.removeAttribute("glaccountList");
		return mapping.findForward("success");
	}
	
	
}
