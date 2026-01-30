package com.cgsl.neura.operations;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;


public class ServiceEntryShtDefaultAction extends DispatchAction{
	org.apache.log4j.Logger log=Logger.getLogger(ServiceEntryShtDefaultAction.class);
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		 HttpSession session2=request.getSession(false);
		 session2.setAttribute("servicefetchedlist",null);
		 session2.setAttribute("servicesheetfetchedlist",null);
		return mapping.findForward("success");
	}

}
