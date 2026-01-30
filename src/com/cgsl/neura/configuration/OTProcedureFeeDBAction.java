package com.cgsl.neura.configuration;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterOtProcedureFeesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class OTProcedureFeeDBAction extends DispatchAction{
	Utility util=Utility.getInstance();
	OTProcedureFeeDAO dao = new OTProcedureFeeDAO();
	org.apache.log4j.Logger log				=	Logger.getLogger(OTProcedureFeeDBAction.class);
	/**
     * @param Insert values into MasterBedTbl Table .
     * @return None.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterOtProcedureFeesTbl otFeesBean	=	(MasterOtProcedureFeesTbl)form;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean checkAvailFlag=	true;
				boolean flag		= 	false;
				checkAvailFlag		=	dao.checkAvailabilityForFees();
				if(checkAvailFlag){
					flag			=	util.save(otFeesBean);
					if(flag){
						request.setAttribute("status","Configuration defined successfully for Continuous OT Procedure");
					}else{
						request.setAttribute("status","Failure to create configuration for Continuous OT Procedure");
					}
				}else{
					request.setAttribute("status","Configuration already defined for Continuous OT Procedure");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchOTProcedureFee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterOtProcedureFeesTbl> list		=	new ArrayList<MasterOtProcedureFeesTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOTProcedureFee(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterOtProcedureFeesTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getOtProcedureFeesId()));
				if(l.getFirstProcPer()!=null){
					row.add(new JsonPrimitive(l.getFirstProcPer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSecondProcPer()!=null){
					row.add(new JsonPrimitive(l.getSecondProcPer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getThirdProcPer()!=null){
					row.add(new JsonPrimitive(l.getThirdProcPer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String otProcedureFeesId					=	 request.getParameter("otProcedureFeesId");
		if(otProcedureFeesId != null && otProcedureFeesId != "") {
			ArrayList<MasterOtProcedureFeesTbl> list	=	dao.display(otProcedureFeesId);
			Iterator<MasterOtProcedureFeesTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterOtProcedureFeesTbl vo				=	(MasterOtProcedureFeesTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String otProcFeeId					=	request.getParameter("assignmentId");
		boolean flag						=	false;
		if(otProcFeeId != null && otProcFeeId != "") {
			MasterOtProcedureFeesTbl otFeesBean	=	(MasterOtProcedureFeesTbl)form;
			otFeesBean.setOtProcedureFeesId(Integer.parseInt(otProcFeeId));
			flag	=	util.update(otFeesBean);
			if(flag){
				request.setAttribute("status","OT Continuous Procedure fee configuration Updated successfully");
			}else{
				request.setAttribute("status","Failure To Update OT Continuous Procedure Fee configuration");
			}
		}else{
			request.setAttribute("status","Failure To Update OT Continuous Procedure Fee configuration");
		}
		return mapping.findForward("success");
	}
	
} 
