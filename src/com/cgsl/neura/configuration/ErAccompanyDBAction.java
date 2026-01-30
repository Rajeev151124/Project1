package com.cgsl.neura.configuration;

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
import com.cgsl.neura.bean.MasterErAccompanyTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author DIvya Ch
 *
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class ErAccompanyDBAction extends DispatchAction {	
	ErAccompanyDAO dao     						=   new ErAccompanyDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(ErAccompanyDBAction.class);
	
	/**
	 * Save erAccompany.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterErAccompanyTbl bean			=  	(MasterErAccompanyTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterErAccompanyTbl> list	=  	dao.saveCheckAvailable(bean);
			if(list.size() == 0) {
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","ErAccompany Created Successfully With ErAccompany Code: "+bean.getErAccompanyCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","ErAccompany Group Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search erAccompany.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterErAccompanyTbl> list		=	new ArrayList<MasterErAccompanyTbl>();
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
			JsonArray row 				=null;
			for(MasterErAccompanyTbl l : list) {
				row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getErAccompanyId()));
				if(l.getErAccompanyCode() !=null){
					row.add(new JsonPrimitive(l.getErAccompanyCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getErAccompanyDesc() !=null){
					row.add(new JsonPrimitive(l.getErAccompanyDesc().toUpperCase()));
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
	 * Display ERAccompany.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String erAccompanyId						=	 request.getParameter("erAccompanyId");
		if(erAccompanyId != null && erAccompanyId != "") {
			ArrayList<MasterErAccompanyTbl> list	=	dao.display(Integer.parseInt(erAccompanyId));
			Iterator<MasterErAccompanyTbl> it		=	list.iterator();
			MasterErAccompanyTbl vo			=null;
			while(it.hasNext()) {
				vo			=	(MasterErAccompanyTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the ERAccompany.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterErAccompanyTbl eraccompanybean				=	(MasterErAccompanyTbl)form;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String eraccompanyId                    =   request.getParameter("erAccompanyId");
			eraccompanybean.setErAccompanyId(Integer.parseInt(eraccompanyId));
			String document_ID                      =   eraccompanybean.getErAccompanyCode();  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterErAccompanyTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterErAccompanyTbl",bean,hibernateMetadata);	
			ArrayList<MasterErAccompanyTbl> list	=  	dao.checkAvailable(eraccompanybean);
			if(list.size() == 0) {
			boolean isUpdate 						=	util.update(eraccompanybean);
			AuditHeaderConfigTbl  audit 			= null;
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterErAccompanyTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				audit 		=  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(document_ID);
						UserProfilesTbl user=null;
						HttpSession userSession		=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						audit.setGeneratedDate(resultdate);	
						if(oldtableList.get(0).equals(newtableList.get(0))) {						
							if(!oldtableList.get(k).equals(newtableList.get(k))) {							
								String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
								String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+document_ID+"#Update";	 
								updateList.add(detailDesc);
							}
						}else {						
							String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
							updateList.add(detailDesc);
						}
					}
				}					
				if(updateList.size()>0) {
					util.updateAudit(audit,updateList,request,"master_er_accompany_tbl");
				}
				request.setAttribute("status","ER Accompany Updated successfully with ID : "+ eraccompanybean.getErAccompanyCode());
			}
			} else {
				request.setAttribute("status","ErAccompany Group Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the ERAccompany.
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