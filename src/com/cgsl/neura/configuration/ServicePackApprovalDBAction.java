package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterRateTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsServicePackAprvTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class ServicePackApprovalDBAction extends DispatchAction {
	ServicePackApprovalDAO dao     				=    new ServicePackApprovalDAO();
	Utility	util								=    Utility.getInstance();
	org.apache.log4j.Logger log					=	 Logger.getLogger(ServicePackApprovalDBAction.class);
	SimpleDateFormat 		formatter 			=	 new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MsServicePackAprvTbl bean				=  	(MsServicePackAprvTbl) form;
		try{	
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean saveFlag 				=	false;
				MsServicePackRateTbl mspt 		=	null;
				MasterRateTbl mrt				=	null;
				MsCustomerSpTbl mcust			=	null;		
				if(request.getParameter("servicePackRateId") != null && !request.getParameter("servicePackRateId").equals("")) {
					mspt 			=	new MsServicePackRateTbl();
					mspt.setServicePackRateId(Integer.parseInt(request.getParameter("servicePackRateId")));
					bean.setMsServicePackRateTbl(mspt);
				}
				if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
					mrt				=	new MasterRateTbl();
					mrt.setRateId(Integer.parseInt(request.getParameter("rateId")));
					bean.setMasterRateTbl(mrt);
				}else{
					bean.setMasterRateTbl(null);
				}
				
				if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
					mcust	=	new MsCustomerSpTbl();
					mcust.setCustomerSpCode(request.getParameter("payerId"));
					bean.setMsCustomerSpTbl(mcust);
				}else{
					bean.setMsCustomerSpTbl(null);
				}
				
				if(request.getParameter("approved") != null) {
					bean.setIsApproved(request.getParameter("approved"));
				}
				ArrayList<MsServicePackAprvTbl> plist	=  	dao.checkAvailableServApprvDetails(bean);
				if(plist.size() == 0) {
					saveFlag						=	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","Service Pack Approv Created Successfully");
					} else {
						request.setAttribute("status","Failed To Create Service Pack Approv");
					}
				}else{
					request.setAttribute("status","Service Pack Approv Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MsServicePackAprvTbl> list			=	new ArrayList<MsServicePackAprvTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MsServicePackAprvTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getServicePackAprvId()));
				if(l.getMsServicePackRateTbl() != null) {
					row.add(new JsonPrimitive(l.getMsServicePackRateTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsCustomerSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterRateTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterRateTbl().getRateDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getIsApproved() != null) {
					row.add(new JsonPrimitive(l.getIsApproved()));
				} else {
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

	/**
	 * Display scheme details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MsServicePackAprvTbl bean		=	new MsServicePackAprvTbl();
			String servicePackAprvId		=	 request.getParameter("servicePackAppId");
			if(servicePackAprvId != null && !servicePackAprvId.equals("")) {
				bean	=	(MsServicePackAprvTbl)util.getObject("MsServicePackAprvTbl", "servicePackAprvId", servicePackAprvId, 0, 0);
			}
			request.setAttribute("formBean", bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the scheme details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MsServicePackAprvTbl bean				=  	(MsServicePackAprvTbl) form;
		try{	
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean updateFlag 				=	false;
				MsServicePackRateTbl mspt 		=	null;
				MasterRateTbl mrt				=	null;
				MsCustomerSpTbl mcust			=	null;		
				if(request.getParameter("servicePackAppId") != null && !request.getParameter("servicePackAppId").equals("")) {
					bean.setServicePackAprvId(Integer.parseInt(request.getParameter("servicePackAppId")));
				}
				if(request.getParameter("servicePackRateId") != null && !request.getParameter("servicePackRateId").equals("")) {
					mspt 			=	new MsServicePackRateTbl();
					mspt.setServicePackRateId(Integer.parseInt(request.getParameter("servicePackRateId")));
					bean.setMsServicePackRateTbl(mspt);
				}
				if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
					mrt				=	new MasterRateTbl();
					mrt.setRateId(Integer.parseInt(request.getParameter("rateId")));
					bean.setMasterRateTbl(mrt);
				}else{
					bean.setMasterRateTbl(null);
				}
				if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
					mcust	=	new MsCustomerSpTbl();
					mcust.setCustomerSpCode(request.getParameter("payerId"));
					bean.setMsCustomerSpTbl(mcust);
				}else{
					bean.setMsCustomerSpTbl(null);
				}
				if(request.getParameter("approved") != null) {
					bean.setIsApproved(request.getParameter("approved"));
				}
				
				ArrayList<MsServicePackAprvTbl> plist	=  	dao.checkAvailableServApprvUpdateDetails(bean);
				if(plist.size() == 0) {
					updateFlag						=	util.update(bean);
					if(updateFlag) {
						request.setAttribute("status","Service Pack Approv Updated Successfully");
					} else {
						request.setAttribute("status","Failed To Updated Service Pack Approv");
					}
				}else{
					request.setAttribute("status","Service Pack Approv Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
