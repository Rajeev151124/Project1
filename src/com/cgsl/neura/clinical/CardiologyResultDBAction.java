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

import com.cgsl.neura.bean.CardiologyPatientResultTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})

public class CardiologyResultDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(CardiologyResultDBAction.class);	
	CardiologyResultDAO   radioDao                     =	new CardiologyResultDAO();
	Utility util								=	Utility.getInstance();
	

	public ActionForward searchResultPending(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
		try{
			ArrayList<CardiologyPatientResultTbl>  sampleradiologyList	=	new ArrayList<CardiologyPatientResultTbl>();
			ArrayList<CardiologyPatientResultTbl> sampleradiologyListExt	=	new ArrayList<CardiologyPatientResultTbl>();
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
				sampleradiologyList	=	radioDao.searchCardilogyResultPending(patID, fDate, tDate, deptID,testName, status);
			}else if(status.equalsIgnoreCase("Complete")){
				sampleradiologyList  =	radioDao.searchCardilogyResult(patID, fDate, tDate, deptID,testName, status);
			}else if(status.equalsIgnoreCase("All")){
				sampleradiologyListExt = radioDao.searchCardilogyResultPending(patID, fDate, tDate, deptID,testName, status);
				sampleradiologyList  =	radioDao.searchCardilogyResult(patID, fDate, tDate, deptID,testName, status);
				for(CardiologyPatientResultTbl rprTbl:sampleradiologyListExt){
					sampleradiologyList.add(rprTbl);
				}
			}
			
			if(sampleradiologyList!=null && sampleradiologyList.size()>0){
				request.setAttribute("radiologySampList", sampleradiologyList);
				
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("radiologyfromDate",fDate);
			request.setAttribute("radiologytoDate", tDate);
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
