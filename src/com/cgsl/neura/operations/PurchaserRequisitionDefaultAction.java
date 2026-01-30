package com.cgsl.neura.operations;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class PurchaserRequisitionDefaultAction extends Action {
	 org.apache.log4j.Logger log				=	Logger.getLogger(PurchaserRequisitionDefaultAction.class);
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		 request.setAttribute("Display","nodisplay");
		 return mapping.findForward("success");
	  }
}
