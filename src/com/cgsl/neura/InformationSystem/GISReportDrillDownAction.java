package com.cgsl.neura.InformationSystem;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
@SuppressWarnings({"rawtypes"})
public class GISReportDrillDownAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(GISReportDrillDownAction.class);
	GISReportDAO dao			=	new GISReportDAO();
	public ActionForward drillDown(ActionMapping mapping, ActionForm form,HttpServletRequest request,HttpServletResponse response) {
		try{
			ArrayList list 		=	new ArrayList();
			String disease1		=	request.getParameter("disease");
			String state1		=	request.getParameter("state");
			list				=	dao.getCityCountForDiseases(state1,disease1);
			if(list.size()>0){
				request.setAttribute("list",list);
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("flag", 1);
			return mapping.findForward("success");
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward rollUp(ActionMapping mapping, ActionForm form,HttpServletRequest request,HttpServletResponse response) {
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
