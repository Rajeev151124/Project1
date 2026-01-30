package com.cgsl.neura.clinical;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

@SuppressWarnings("rawtypes")
public class ShowPackageServicesAction extends Action {
	org.apache.log4j.Logger log	=	Logger.getLogger(ShowPackageServicesAction.class);
	EpisodeDAO dao     			=   new EpisodeDAO();
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,	HttpServletRequest request,	HttpServletResponse response) throws Exception {
		
		try {
			int serID 				=	0;
			ArrayList serList 		= 	new ArrayList();
			if(request.getParameter("serID")!=null){
				serID 				= 	Integer.parseInt(request.getParameter("serID"));
			}
			serList 				= 	dao.showServices(serID);
			request.setAttribute("SerList",serList);
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
}