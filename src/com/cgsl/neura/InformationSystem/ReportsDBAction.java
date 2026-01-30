package com.cgsl.neura.InformationSystem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.PatientFeedbackOutputTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class ReportsDBAction extends DispatchAction {
	
	ReportsDao dao     			=   new ReportsDao();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PMRDBAction.class);
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
	public ActionForward searchPatientSatisfacton(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		String fromDate		=   "";
		String toDate		=	"";
		if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
			fromDate		=  sdf1.format(sdf.parse(request.getParameter("fromDate")));
		}
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate		=  sdf1.format(sdf.parse(request.getParameter("toDate")));
		}
		dao.callProcedurePatSatisfaction(fromDate,toDate);
		ArrayList<PatientFeedbackOutputTbl> list  = null;
		list	=	dao.getPatientSatisfactionList();
		request.setAttribute("patSatisfactionList", list);
		request.setAttribute("FromDate",fromDate );
		request.setAttribute("ToDate",toDate );
		return mapping.findForward("success");
	}
	public ActionForward searchBedOccupancy(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		String toDate		=	"";
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate		=  sdf1.format(sdf.parse(request.getParameter("toDate")));
		}
		ArrayList 	list   =  null;
		list			   =  dao.getAssignedWardsTotalAvailableBed();
		request.setAttribute("bedOccupancyList", list);
		request.setAttribute("ToDate",toDate );
		return mapping.findForward("success");
	}
	
	public ActionForward searchAverageLengthStay(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		String fromDate		=   "";
		String toDate		=	"";
		if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
			fromDate		=  sdf1.format(sdf.parse(request.getParameter("fromDate")));
		}
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate		=  sdf1.format(sdf.parse(request.getParameter("toDate")));
		}
		Integer lessThanFour		=	dao.getAvgLengthStayLessFour(fromDate,toDate);
		Integer greaterThanFour		=	dao.getAvgLengthStayGreaterFour(fromDate,toDate);
		ArrayList deptlist 			=	dao.getDeptwisePatientCount(fromDate, toDate);
		ArrayList patientDetails 	=	dao.getDeptwisePatientDetails(fromDate, toDate);
		request.setAttribute("lessThanFour", lessThanFour);
		request.setAttribute("greaterThanFour", greaterThanFour);
		request.setAttribute("deptlist", deptlist);
		request.setAttribute("patientDetails", patientDetails);
		request.setAttribute("epsiodeTypeAtReload","IPD");
		request.setAttribute("FromDate",fromDate );
		request.setAttribute("ToDate",toDate );
		return mapping.findForward("success");
	}
	public ActionForward searchPatientCount(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		String fromDate		=   "";
		String toDate		=	"";
		String episodeType	=	"";
		ArrayList episodeDetails 	=	null;
		if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
			fromDate		=  sdf1.format(sdf.parse(request.getParameter("fromDate")));
		}
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate		=  sdf1.format(sdf.parse(request.getParameter("toDate")));
		}
		if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
			episodeType		=  request.getParameter("episodeType");
		}
		if(!fromDate.equals("") && !toDate.equals("") && !episodeType.equals("")){
			episodeDetails 	=	dao.getPatientCountList(fromDate, toDate,episodeType);
		}
		
		request.setAttribute("episodeDetails", episodeDetails);
		request.setAttribute("FromDate",fromDate );
		request.setAttribute("ToDate",toDate );
		request.setAttribute("episodeType",episodeType );
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		return mapping.findForward("success");
	}
		
}