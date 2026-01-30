package com.cgsl.neura.administration;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * @author Sandeep kumar
 * @version
 */
@SuppressWarnings({"rawtypes"})
public class BedCountDBAction extends Action{
	org.apache.log4j.Logger	log			=  Logger.getLogger(BedCountDBAction.class);	
	BookBedDAO dao 						= 	new BookBedDAO();
	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			ArrayList list = dao.getBedsCount();
			request.setAttribute("list", list);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
