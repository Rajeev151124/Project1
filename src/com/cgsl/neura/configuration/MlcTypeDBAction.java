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
import com.cgsl.neura.bean.MasterMlcTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Ajay Kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class MlcTypeDBAction extends DispatchAction {	
	MlcTypeDAO dao     						=   new MlcTypeDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(MlcTypeDBAction.class);
	
	/**
	 * Save Mlc Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterMlcTypeTbl bean			=  	(MasterMlcTypeTbl) form;
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		bean.setGeneratedBy(genBy);
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		bean.setGeneratedDate(resultdate);	
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterMlcTypeTbl> list	=  	dao.saveCheckAvailable(bean);
				if(list.size() == 0) {
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Mlc Created Successfully: "+bean.getMlcTypeDesc());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Description Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search Mlc Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterMlcTypeTbl> list		=	new ArrayList<MasterMlcTypeTbl>();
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
			JsonArray row 				=	null;
			for(MasterMlcTypeTbl l : list) {
				 row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMlcTypeId()));
				if(l.getMlcTypeCode() != null){
					row.add(new JsonPrimitive(l.getMlcTypeCode().toUpperCase()));	
				}
				else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMlcTypeDesc() != null){
					row.add(new JsonPrimitive(l.getMlcTypeDesc().toUpperCase()));	
				}
				else{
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
	 * Display Mlc Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String mlcid						=	 request.getParameter("mlcTypeId");
		if(mlcid != null && mlcid != "") {
			ArrayList<MasterMlcTypeTbl> list	=	dao.display(Integer.parseInt(mlcid));
			Iterator<MasterMlcTypeTbl> it		=	list.iterator();
			MasterMlcTypeTbl vo					=	null;
			while(it.hasNext()) {
				 vo								=	(MasterMlcTypeTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Mlc Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterMlcTypeTbl savediasasterbean				=	(MasterMlcTypeTbl)form;
		HttpSession userSession	=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		savediasasterbean.setGeneratedBy(genBy);
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		savediasasterbean.setGeneratedDate(resultdate);
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String TypeId                         	=   request.getParameter("mlcTypeId");
			savediasasterbean.setMlcTypeId(Integer.parseInt(TypeId));
			ArrayList<MasterMlcTypeTbl> list	=  	dao.checkAvailable(savediasasterbean);
			if(list.size() == 0) {
			String document_ID                      =   savediasasterbean.getMlcTypeCode();  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterMlcTypeTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterMlcTypeTbl",bean,hibernateMetadata);	
			boolean isUpdate 						=	util.update(savediasasterbean);
			AuditHeaderConfigTbl  audit 			= 	null;
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterMlcTypeTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				  audit 							=  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(document_ID);
						UserProfilesTbl user1=null;
						HttpSession userSession1							=	request.getSession(false);
						if(userSession1.getAttribute("LoginUser")!=null){
							user1									=	(UserProfilesTbl)userSession1.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user1);
						long serverTime1 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate1 			= 	new Date(serverTime1);
						audit.setGeneratedDate(resultdate1);	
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
					util.updateAudit(audit,updateList,request,"master_mlc_type_tbl");
				}
				request.setAttribute("status","Mlc Type Updated successfully with ID : "+ savediasasterbean.getMlcTypeDesc());
			}
			}else {
				request.setAttribute("status","Description Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the Mlc Type.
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