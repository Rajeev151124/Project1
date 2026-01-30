package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterPackagingTbl;
import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Sunayana
 *
 */
@SuppressWarnings({"unchecked"})
public class PackagingDBAction extends DispatchAction{


	PackagingDAO dao     					=   new PackagingDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PackagingDBAction.class);
	SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	/**
	 * Save Packaging.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPackagingTbl bean			=  	(MasterPackagingTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		bean.setPackCode(bean.getPackCode().toUpperCase());
		bean.setPackDesc(bean.getPackDesc().toUpperCase());
		if(tp.isTokenValid(request,true)) {
			
			if((request.getParameter("expDate")!=null && !request.getParameter("expDate").equals("")) || request.getParameter("expDate1")!=null && !request.getParameter("expDate1").equals("")){
				 String temparature1 = request.getParameter("expDate")+" "+ request.getParameter("expDate1");
				 bean.setValidTo((temparature1));
			}
			HttpSession userSession					=	request.getSession(false);
			UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setGeneratedDate(resultdate);
			bean.setUpdatedBy(null);
			bean.setUpdatedDateTime(null);
			bean.setIpAddress(util.getClientIpAddress(request));
			ArrayList<MasterPackagingTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
	        request.setAttribute("status","Packaging Created Successfully With Cleaning Code: "+bean.getPackCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Packaging Group Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterPackagingTbl> list		=	new ArrayList<MasterPackagingTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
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
			
			for(MasterPackagingTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getPackId()!=null){
					row.add(new JsonPrimitive(l.getPackId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPackCode()!=null && !l.getPackCode().equals("")){
					row.add(new JsonPrimitive(l.getPackCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPackDesc()!=null && !l.getPackDesc().equals("")){
					row.add(new JsonPrimitive(l.getPackDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidTo()!=null && !l.getValidTo().equals("")){
					row.add(new JsonPrimitive(l.getValidTo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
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

	/**
	 * Display Packaging.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String packId						=	 request.getParameter("packId");
		if(packId != null && packId != "") {
			ArrayList<MasterPackagingTbl> list	=	dao.display(Integer.parseInt(packId));
			Iterator<MasterPackagingTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterPackagingTbl vo			=	(MasterPackagingTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Packaging.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPackagingTbl bean			=  	(MasterPackagingTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		bean.setPackCode(bean.getPackCode().toUpperCase());
		bean.setPackDesc(bean.getPackDesc().toUpperCase());
		if(tp.isTokenValid(request,true)) {
			if((request.getParameter("expDate")!=null && !request.getParameter("expDate").equals("")) || request.getParameter("expDate1")!=null && !request.getParameter("expDate1").equals("")){
				 String temparature1 = request.getParameter("expDate")+" "+ request.getParameter("expDate1");
				 bean.setValidTo((temparature1));
			}
			
			ArrayList<MasterPackagingTbl> list	=  	dao.checkAvailable(bean);
			//Added by srikar for Generatedby releated
			Long packId										    =	bean.getPackId();
			String packCode										=	bean.getPackCode();
			String packDesc										=	bean.getPackDesc();
			MasterPackagingTbl mpt = (MasterPackagingTbl)util.getObject("MasterPackagingTbl", "packId", packId.toString(), 0, 0l);//End here
			if(list.size() == 0) {
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setPackCode(bean.getPackCode().toUpperCase());
				bean.setPackDesc(bean.getPackDesc().toUpperCase());
				//Added by srikar for Generatedby releated
				String generate=mpt.getGeneratedBy();
				bean.setGeneratedBy(generate);
				java.util.Date generateDate=mpt.getGeneratedDate();
				bean.setGeneratedDate(generateDate);//End here
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDateTime(resultdate);
				bean.setIpAddress(util.getClientIpAddress(request));
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				boolean saveFlag			=	util.update(bean);
				if(saveFlag) {
					request.setAttribute("status","Packaging group Updated Successfully With Packaging Code: "+bean.getPackCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Packaging Group Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("resubmit");
		}
	}

	/**
	 * To Reset the Cleaning.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}

}

