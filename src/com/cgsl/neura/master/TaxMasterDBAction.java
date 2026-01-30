package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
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
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTaxTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class TaxMasterDBAction extends DispatchAction {	
	TaxMasterDAO dao     					=   new TaxMasterDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(TaxMasterDBAction.class);

	/**
	 * To create Tax Master
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward createTaxMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterTaxTbl bean					=  	(MasterTaxTbl) form;
			MasterServiceEntityTbl mse			=	new MasterServiceEntityTbl();
			if(request.getParameter("serviceEntity") != null && request.getParameter("serviceEntity") != "") {
				mse.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				bean.setMasterServiceEntityTbl(mse);
			}
			if(request.getParameter("taxFromDate") != null && request.getParameter("taxFromDate") != "") {
				bean.setFromDate(util.convertStringToDateFormat(request.getParameter("taxFromDate")));
			}
			if(request.getParameter("taxToDate") != null && request.getParameter("taxToDate") != "") {
				bean.setToDate(util.convertStringToDateFormat(request.getParameter("taxToDate")));
			}
			ArrayList<MasterTaxTbl> list		=  	dao.checkAvailableTax(bean);
			if(list.size() == 0) {
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Tax Created Successfully with Id : "+bean.getTaxId());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Tax Code/Description Already Exist");
				request.setAttribute("formBean",bean);
			}	
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("failure");
	}
	
	/**
	 * To Search Tax Master.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchTaxMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterTaxTbl> list		=	new ArrayList<MasterTaxTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchTM(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(MasterTaxTbl t : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(t.getTaxId()));
				row.add(new JsonPrimitive(t.getTaxName()));
				row.add(new JsonPrimitive(t.getTaxRate()));
				row.add(new JsonPrimitive(t.getTaxExemptionLimit()));
				row.add(new JsonPrimitive(t.getMasterServiceEntityTbl().getServiceEntityDesc()));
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
	 * To Display Tax Master Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayTaxMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String taxId					=	 request.getParameter("taxId");
		if(taxId != null && taxId != "") {
			ArrayList<MasterTaxTbl> list=	dao.displayTaxMaster(taxId);
			Iterator<MasterTaxTbl> it	=	list.iterator();
			while(it.hasNext()) {
				MasterTaxTbl vo			=	(MasterTaxTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}

	/**
	 * To Update the Tax Master.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateTaxMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterTaxTbl bean				=	(MasterTaxTbl) form;
			bean.setTaxId(Integer.parseInt(request.getParameter("taxId")));
			MasterServiceEntityTbl mse			=	new MasterServiceEntityTbl();
			if(request.getParameter("serviceEntity") != null && request.getParameter("serviceEntity") != "") {
				mse.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				bean.setMasterServiceEntityTbl(mse);
			}
			if(request.getParameter("taxFromDate") != null && request.getParameter("taxFromDate") != "") {
				bean.setFromDate(util.convertStringToDateFormat(request.getParameter("taxFromDate")));
			}
			if(request.getParameter("taxToDate") != null && request.getParameter("taxToDate") != "") {
				bean.setToDate(util.convertStringToDateFormat(request.getParameter("taxToDate")));
			}
			ArrayList<MasterTaxTbl> list		=  	dao.checkAvailableTax(bean);
			ArrayList oldList					=	new ArrayList();
			HttpSession	session					=	request.getSession(false);
			ArrayList newList					=	new ArrayList();
			String documentId					=	bean.getTaxId().toString();	
			if(list.size() == 0) {
			    Object[] obj					=	dao.getTaxDetailsAudit(documentId);
			    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterTaxTbl.class);
			    oldList 						= 	util.getValuesByTableName("MasterTaxTbl",obj,hibernateMetadata);		
			    boolean isUpdate       			= 	util.update(bean);
			    if(isUpdate) {
			    	Object[] obj1				=	dao.getTaxDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("MasterTaxTbl",obj1,hibernateMetadata);
			    	ArrayList updateList		=	new ArrayList();			
					int length					=	0;
					if(oldList.size() >= newList.size()) {
						length					=	oldList.size();
					} if(oldList.size() < newList.size()) {
						length					=	newList.size();
					}
					AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList	=	(ArrayList)oldList.get(j);
						ArrayList newtableList	=	(ArrayList)newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(documentId);
							UserProfilesTbl user=	null;
							if(session.getAttribute("LoginUser") != null) {
								user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							}
							audit.setUserProfilesTbl(user);
							long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
							Date resultDate 	= 	new Date(serverTime);
							audit.setGeneratedDate(resultDate);	
							if(oldtableList.get(4).equals(newtableList.get(4))) {						
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";	 
									updateList.add(detailDesc);
								}
							} else {						
								String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
								updateList.add(detailDesc);
							}
						}
					}
					if(updateList.size() > 0) {
						util.updateAudit(audit,updateList,request,"master_tax_tbl");
					}
					request.setAttribute("status","Tax Updated succesfully with Id : "+bean.getTaxId());	
				}
			} else {
			   	request.setAttribute("status","Tax Description Already Exist");
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("failure");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("failure");
	}

	/**
	 * To Reset the Tax Master Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		return mapping.findForward("success");
	}
}