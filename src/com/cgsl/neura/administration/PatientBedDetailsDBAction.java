package com.cgsl.neura.administration;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.BookBedTbl;

public class PatientBedDetailsDBAction extends Action{
	org.apache.log4j.Logger log			=	Logger.getLogger(PatientBedDetailsDBAction.class);
	BookBedDAO dao 						= 	new BookBedDAO();
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String bedID 					= 	request.getParameter("bedID");	
			String patientID 				= 	request.getParameter("patientID");
			BookBedTbl bvo					=	dao.getPatientBedDetails(bedID,patientID);
			AdmissionCheckListTbl admission	=	dao.getAdmissionDetails(bedID,patientID);
			if(admission!=null){
				if(admission.getCreatedDate()!=null){
					bvo.setGeneratedDate(admission.getCreatedDate());
				}
			}
			request.setAttribute("bookbedvo",bvo);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
