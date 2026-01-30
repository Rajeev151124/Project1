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

import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.bean.MasterSterilizationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author shravani
 *
 */
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class SetDBAction extends DispatchAction {	
	SetDAO dao     						=   new SetDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(SetDBAction.class);
	
	/**
	 * Save set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		MasterSetTbl bean			=  	(MasterSetTbl) form;
		MasterSterilizationTbl strlbean	=	new MasterSterilizationTbl();
		TokenProcessor tp			=	TokenProcessor.getInstance();
		String typeofstrl			=	"";
		try{
			if(tp.isTokenValid(request,true)) {
				
				if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
					typeofstrl	=	request.getParameter("typeSterilization");
					strlbean.setSterlId(Long.parseLong(typeofstrl));
					bean.setMasterSterilizationTbl(strlbean);
				}
				
				ArrayList<MasterSetTbl> list	=  	dao.checkAvailable(bean);
				HttpSession userSession					=	request.getSession(false);
				UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
				bean.setGeneratedBy(genBy);
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setGeneratedDate(resultdate);
			    bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				bean.setSetDesc(bean.getSetDesc().toUpperCase());
				bean.setSetCode(bean.getSetCode().toUpperCase());
				if(list.size() == 0) {
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Set Material Created Successfully With  Code: "+bean.getSetCode());
					}
				} else {
					request.setAttribute("status","Set Details Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
	 * Search set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSetTbl> list		=	new ArrayList<MasterSetTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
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
			
			for(MasterSetTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getSetId()!=null){
					row.add(new JsonPrimitive(l.getSetId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSetCode()!=null && !l.getSetCode().equals("")){
					row.add(new JsonPrimitive(l.getSetCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSetDesc()!=null && !l.getSetDesc().equals("")){
					row.add(new JsonPrimitive(l.getSetDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterSterilizationTbl()!=null && !l.getMasterSterilizationTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterSterilizationTbl().getSterlDesc().toUpperCase()));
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * Update set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSetTbl bean			=  	(MasterSetTbl) form;
		MasterSterilizationTbl strlbean	=	new MasterSterilizationTbl();
		TokenProcessor tp			=	TokenProcessor.getInstance();
		SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String strltype				=	"";
		if(tp.isTokenValid(request,true)) {
			
			if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
				strltype	=	request.getParameter("typeSterilization");
				strlbean.setSterlId(Long.parseLong(strltype));
				bean.setMasterSterilizationTbl(strlbean);
			}
			/*bean.setSetDesc(bean.getSetDesc().toUpperCase());
			bean.setSetCode(bean.getSetCode().toUpperCase());*/
			
			ArrayList<MasterSetTbl> list	=  	dao.checkAvailable(bean);
			//Added by srikar for Generatedby releated
			Long setId										    =	bean.getSetId();
			String setDesc										=	bean.getSetDesc();
			String setCode										=	bean.getSetCode();
			MasterSetTbl mst = (MasterSetTbl)util.getObject("MasterSetTbl", "setId", setId.toString(), 0, 0l);//End here
			if(list.size() == 0) {
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setSetDesc(bean.getSetDesc().toUpperCase());
				bean.setSetCode(bean.getSetCode().toUpperCase());
				//Added by srikar for Generatedby releated
				String generate=mst.getGeneratedBy();
				bean.setGeneratedBy(generate);
				java.util.Date generateDate=mst.getGeneratedDate();//End here
				bean.setGeneratedDate(generateDate);
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDateTime(resultdate);
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				boolean saveFlag			=	util.update(bean);
				if(saveFlag) {
					request.setAttribute("status","Set Details Updated Successfully With  Code: "+bean.getSetCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Set Details Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("resubmit");
		}
	}

	/**
	 * Display set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String setId						=	 request.getParameter("setId");
		if(setId != null && setId != "") {
			ArrayList<MasterSetTbl> list	=	dao.display(Integer.parseInt(setId));
			Iterator<MasterSetTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterSetTbl vo			=	(MasterSetTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	
	/**
	 * To Reset the set.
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

	