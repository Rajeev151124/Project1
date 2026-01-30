package com.cgsl.neura.clinical;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.cgsl.neura.bean.TemporaryPatientTbl;
@SuppressWarnings({"unchecked"})

public class TokenManagementDBAction extends Action {
	org.apache.log4j.Logger	log			=  Logger.getLogger(TokenManagementDBAction.class);	
	TokenManagementDAO dao				=	new TokenManagementDAO();
	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		   ArrayList<TemporaryPatientTbl> listScheduleAppoint					=	   new ArrayList<TemporaryPatientTbl>();
		try {
			String activeDr = dao.getactiveDoctors();
			LinkedHashMap<String,ArrayList<String>> docMap = dao.getTokensList(activeDr);
			String viewInfo = dao.viewInfo();
			request.setAttribute("docMap", docMap);
			request.setAttribute("scheduleAppoint",listScheduleAppoint);
			request.setAttribute("viewInfo",viewInfo);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
}
