package com.cgsl.neura.clinical;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.NuclearMedPatientResultTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})

public class NecularMdResultDBAction extends DispatchAction {
	org.apache.log4j.Logger log					=	Logger.getLogger(NecularMdResultDBAction.class);	
	NuclearMdResultDAO   nmdDao                     =	new NuclearMdResultDAO();
	Utility util								=	Utility.getInstance();
	

	public ActionForward searchResultPending(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			ArrayList<NuclearMedPatientResultTbl>  samplenuclearMdList	=	new ArrayList<NuclearMedPatientResultTbl>();
			ArrayList<NuclearMedPatientResultTbl> samplenuclearMdListExt	=	new ArrayList<NuclearMedPatientResultTbl>();
			String patID	=	"";
			Date fDate	=	null;
			Date tDate	=	null;
			String deptID	=	"";
			String testName = "";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				deptID		=	request.getParameter("deptId");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
			if(status.equalsIgnoreCase("Pending")){
				samplenuclearMdList	=	nmdDao.searchNuclearMdResultPending(patID, fDate, tDate, deptID,testName, status);
			}else if(status.equalsIgnoreCase("Complete")){
				samplenuclearMdList  =	nmdDao.searchNecularMdResult(patID, fDate, tDate, deptID,testName, status);
			}else if(status.equalsIgnoreCase("All")){
				samplenuclearMdListExt = nmdDao.searchNuclearMdResultPending(patID, fDate, tDate, deptID,testName, status);
				samplenuclearMdList  =	nmdDao.searchNecularMdResult(patID, fDate, tDate, deptID,testName, status);
				for(NuclearMedPatientResultTbl rprTbl:samplenuclearMdListExt){
					samplenuclearMdList.add(rprTbl);
				}
			}
			
			if(samplenuclearMdList!=null && samplenuclearMdList.size()>0){
				request.setAttribute("NuclearMedSampList", samplenuclearMdList);
				
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("nuclearMdfromDate",fDate);
			request.setAttribute("nuclearMdtoDate", tDate);
			request.setAttribute("nuclearMddeptID", deptID);
			request.setAttribute("testName", testName);
			
			request.setAttribute("statusType", request.getParameter("status"));
			request.setAttribute("RES","RES");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}


}



