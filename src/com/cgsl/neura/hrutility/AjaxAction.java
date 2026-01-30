package com.cgsl.neura.hrutility;

import java.text.SimpleDateFormat;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
/*
 * author rajababu
 */

public class AjaxAction  extends DispatchAction {
	HrUtility hrutil 				= 	HrUtility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(AjaxAction.class);
	SimpleDateFormat df 		= 	new SimpleDateFormat("dd/MM/yyyy");
	/** 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward getStates(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			
		} catch(Exception e) {
			hrutil.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward(null);
	}  
}