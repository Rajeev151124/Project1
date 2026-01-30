package com.cgsl.neura.reports;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.utility.Utility;

public class MedicalandNonMedicalReportDBAction extends DispatchAction {
	
	Utility	util				 =	new Utility();
	MedicalandNonMedicalReportDAO dao		 = 	new MedicalandNonMedicalReportDAO();
	org.apache.log4j.Logger log	 =	Logger.getLogger(MedicalandNonMedicalReportDBAction.class);
	
	public ActionForward medicialNonMedicialReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: medicialNonMedicialReport Method :-----");
		String material			  =	"";
		Integer store             = 0;		
		Integer reportType 		  = 0;
		ArrayList<InventoryBatchTbl> list  =	new ArrayList();
		try{
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				   material		  =	request.getParameter("materialId");
			}
			if(request.getParameter("store")!=null && !request.getParameter("store").equals("")){
				   store		  =	Integer.parseInt(request.getParameter("store"));
			}
			if(request.getParameter("reportType")!=null && !request.getParameter("reportType").equals("")){
				reportType		  =	Integer.parseInt(request.getParameter("reportType"));
			}
			list        =      dao.searchMedicalNonMedicalReport(material,store,reportType);
			
			if(list!=null && list.size()>0) {
				request.setAttribute("list", list);
			} else {
				request.setAttribute("status","No Records Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}

}
