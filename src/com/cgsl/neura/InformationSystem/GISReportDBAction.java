package com.cgsl.neura.InformationSystem;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

@SuppressWarnings({"rawtypes"})
public class GISReportDBAction extends Action {
	org.apache.log4j.Logger log	=	Logger.getLogger(GISReportDBAction.class);
	GISReportDAO dao			=	new GISReportDAO();
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request,HttpServletResponse response) {
		try{
			ArrayList list 		=	new ArrayList();
			list				=	dao.getGISValuesForDiseases();
			if(list.size()>0){
				request.setAttribute("list",list);
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("flag", 0);
			return mapping.findForward("success");
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			return mapping.findForward("failure");
		}
	}
}