package com.cgsl.neura.bloodBank;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import org.apache.struts.util.TokenProcessor;
import com.cgsl.neura.bean.BbComponentSplittingTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class DiscardWLDBAction extends DispatchAction {
	DiscardWLDAO	dao	=	new DiscardWLDAO();
	Utility	util				 =	Utility.getInstance();
	org.apache.log4j.Logger log	 =	Logger.getLogger(DiscardWLDBAction.class);
	SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
	
	
	public ActionForward stockAvailableDiscard(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		
		String bloodGrpType		  =	"";
		String componentId		  =	"";
		if(request.getParameter("bloodGrpType")!=null && !request.getParameter("bloodGrpType").equals("")){
			bloodGrpType	=	request.getParameter("bloodGrpType");
		}
		if(request.getParameter("componentId")!=null && !request.getParameter("componentId").equals("")){
			componentId	=	request.getParameter("componentId");
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.stockAvailableDiscard(bloodGrpType, componentId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//component Id
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//BloodGroup
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//predonor Id
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Material Desc
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//ExpiryDate
				if(ed[4]!= null) {
					row.add(new JsonPrimitive(sdfdate.format((Date)ed[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward getComponentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			BbComponentSplittingTbl sdt			 =		null;
			
			if(request.getParameter("componentId")!=null && !request.getParameter("componentId").equals("") && request.getParameter("preDonorId")!=null && !request.getParameter("preDonorId").equals("")){
				sdt		=	(BbComponentSplittingTbl) util.getObjectWithTwoConditions("BbComponentSplittingTbl", "compSplitId", request.getParameter("componentId"), "donationDetailsTbl.preDonorDetailsTbl.preDonorId",request.getParameter("preDonorId"));
			}
			if(sdt!=null){
				request.setAttribute("componentBean", sdt);
				request.setAttribute("buttonText","close");	
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}	
		return mapping.findForward("success");
	}
	
	public ActionForward discard(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			BbComponentSplittingTbl	bean		=	null;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			
			if(tp.isTokenValid(request,true)) {
				HttpSession session					=	request.getSession(false);
				if(request.getParameter("componentId")!=null && !request.getParameter("componentId").equals("") && request.getParameter("preDonorId")!=null && !request.getParameter("preDonorId").equals("")){
					bean		=	(BbComponentSplittingTbl) util.getObjectWithTwoConditions("BbComponentSplittingTbl", "compSplitId", request.getParameter("componentId"), "donationDetailsTbl.preDonorDetailsTbl.preDonorId",request.getParameter("preDonorId"));
				}
				if(request.getParameter("discardReason")!=null && !request.getParameter("discardReason").equals("")){
					bean.setDiscardReason(request.getParameter("discardReason"));
				}
				if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
					bean.setStatus(request.getParameter("status"));
				}
				bean.setQuantity(0l);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl()); 
				java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
				bean.setDiscardedBy(genBy);
				bean.setGenDateForStkDiscard(resultdate);
				boolean updateflag = util.update(bean);
				if(updateflag){
					request.setAttribute("status","Successfully Component is Discarded");
				}else{
					request.setAttribute("status","Transaction Failed");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Discard Component");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}

}
