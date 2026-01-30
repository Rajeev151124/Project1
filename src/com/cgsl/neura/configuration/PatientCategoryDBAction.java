package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.MsGlAccountSpTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class PatientCategoryDBAction extends DispatchAction {	
	PatientCategoryDAO dao     				=   new PatientCategoryDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PatientCategoryDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * Save Diet type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPatientcategoryTbl bean				=  	(MasterPatientcategoryTbl) form;
		MsGlAccountSpTbl glAccountSp				=	null;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterPatientcategoryTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				if(request.getParameter("glAccountSpDesc")!=null && !request.getParameter("glAccountSpDesc").equals("")){
					glAccountSp				=	new MsGlAccountSpTbl();
					glAccountSp.setGlAccountSpId(Integer.parseInt(request.getParameter("glAccountSpDesc").toUpperCase()));
					bean.setMsGlAccountSpTbl(glAccountSp);
				}
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Patient category created Successfully With desc: "+bean.getPatientCategoryDesc().toUpperCase());
					return mapping.findForward("saveSuccess");
				}
			} else {
				boolean codeExists = false;
				boolean descExists = false;
				for (MasterPatientcategoryTbl element : list) {
				    if (element.getPatientCategoryCode().equalsIgnoreCase(bean.getPatientCategoryCode().toUpperCase())) {
				        codeExists = true;
				    }
				    if (element.getPatientCategoryDesc().equalsIgnoreCase(bean.getPatientCategoryDesc().toUpperCase())) {
			            descExists = true;
			        }
				}

				if (codeExists && descExists) {
				    request.setAttribute("status", "Patient category code and description already exist");
				} else if (codeExists) {
				    request.setAttribute("status", "Patient category code already exists");
				} else if (descExists) {
				    request.setAttribute("status", "Patient category description already exists");
				} else {
				    request.setAttribute("status", "Patient category already exists");
				}

			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search Patient Category.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterPatientcategoryTbl> list				=	new ArrayList<MasterPatientcategoryTbl>();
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
			
			for(MasterPatientcategoryTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPatientCategoryId()));
				row.add(new JsonPrimitive(l.getPatientCategoryCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getPatientCategoryDesc().toUpperCase()));
				row.add(new JsonPrimitive(l.getAmount()));
				if(l.getMsGlAccountSpTbl()!=null && l.getMsGlAccountSpTbl().getGlAccountSpDesc()!=null)
					row.add(new JsonPrimitive(l.getMsGlAccountSpTbl().getGlAccountSpDesc().toUpperCase()));
				else
					row.add(new JsonPrimitive(""));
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
	 * Display Patient Category.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String patientCategoryId								=	 request.getParameter("patientCategoryId");
		if(patientCategoryId != null && patientCategoryId != "") {
			ArrayList<MasterPatientcategoryTbl> list			=	dao.display(Integer.parseInt(patientCategoryId));
			Iterator<MasterPatientcategoryTbl> it				=	list.iterator();
			while(it.hasNext()) {
				MasterPatientcategoryTbl vo						=	(MasterPatientcategoryTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update Patient Category
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterPatientcategoryTbl bean				=  	(MasterPatientcategoryTbl) form;
		MsGlAccountSpTbl glAccountSp				=	null;
		TokenProcessor tp							=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("glAccountSpDesc")!=null && !request.getParameter("glAccountSpDesc").equals("")){
					glAccountSp				=	new MsGlAccountSpTbl();
					glAccountSp.setGlAccountSpId(Integer.parseInt(request.getParameter("glAccountSpDesc").toUpperCase()));
					bean.setMsGlAccountSpTbl(glAccountSp);
				}
				boolean updateFlag			=	util.update(bean);
				if(updateFlag) {
					request.setAttribute("status","Patient Category Updated Successfully With Code: "+bean.getPatientCategoryCode().toUpperCase());
					return mapping.findForward("success");
				} else{
					request.setAttribute("status","Failure To Update Patient Category");
					return mapping.findForward("failure");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}

	/**
	 * To Reset the Patient Category.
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