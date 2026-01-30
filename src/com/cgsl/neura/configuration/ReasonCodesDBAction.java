package com.cgsl.neura.configuration;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterReasonCodesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings("unchecked")
public class ReasonCodesDBAction extends DispatchAction{
	ReasonCodesDAO rdao= new ReasonCodesDAO();
		Utility util= Utility.getInstance();
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterReasonCodesTbl reasoncodebean			=			(MasterReasonCodesTbl)form;	
		reasoncodebean.setReasonCode(reasoncodebean.getReasonCode().toUpperCase());
		reasoncodebean.setReasonDesc(reasoncodebean.getReasonDesc().toUpperCase());
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			reasoncodebean.setGeneratedBy(genBy);
			reasoncodebean.setGeneratedTime(resultdate);
			
			boolean flag								=			rdao.getSaveValidation(reasoncodebean);
			if(flag==false){   
				request.setAttribute("ReasonCodeStatus","This Reason Code Record already exist");						
				return mapping.findForward("success");		    	    
			}else{
				util.save(reasoncodebean);
				request.setAttribute("ReasonCodeStatus","Reason Codes created successfully "+ reasoncodebean.getReasonCode());		
				return mapping.findForward("success");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	 }
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("ReasonCodeFormBean",null);
		request.setAttribute("ReasonCodeFormBean",null);
		return mapping.findForward("success");
	}
	
	@SuppressWarnings("rawtypes")
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterReasonCodesTbl reasoncodebean				=	(MasterReasonCodesTbl)form;
		String reason_Id							=	request.getParameter("reasonId");
		ArrayList arrayList =util.tableDetails("MasterReasonCodesTbl", "reasonId",reason_Id );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			reasoncodebean				=	(MasterReasonCodesTbl)it.next();
		}
		request.setAttribute("ReasonCodeFormBean", reasoncodebean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("reasoncode");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterReasonCodesTbl> reasoncodeList		=	new ArrayList<MasterReasonCodesTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	rdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		reasoncodeList			=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
				JsonObject jsonResponse = new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				
				for(MasterReasonCodesTbl c : reasoncodeList){
					JsonArray row = new JsonArray();
					row.add(new JsonPrimitive(c.getReasonId()));
					row.add(new JsonPrimitive(c.getReasonCode()));
					row.add(new JsonPrimitive(c.getReasonDesc()));
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted())
			    	return mapping.findForward("success");
			    else
			    	return null;
		 } catch (JsonIOException e) {
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
		}
	} 
	@SuppressWarnings("rawtypes")
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterReasonCodesTbl reasoncodebean				=	(MasterReasonCodesTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		reasoncodebean.setReasonCode(reasoncodebean.getReasonCode().toUpperCase());
		reasoncodebean.setReasonDesc(reasoncodebean.getReasonDesc().toUpperCase());
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String reasonId                         =   request.getParameter("reasonId");
			reasoncodebean.setReasonId(Integer.parseInt(reasonId));
			String document_ID                      =   reasoncodebean.getReasonCode();  
			Object[] bean							=	rdao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterReasonCodesTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterReasonCodesTbl",bean,hibernateMetadata);
			
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			reasoncodebean.setUpdatedBy(genBy);
			reasoncodebean.setUpdatedTime(resultdate);
			
			boolean isUpdate 						=	util.update(reasoncodebean);
			if(isUpdate) {
				Object[] bean1						=	rdao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterReasonCodesTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				AuditHeaderConfigTbl  audit =  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(document_ID);
						UserProfilesTbl user1=null;
						HttpSession userSession1							=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user1									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime1 			= 	System.currentTimeMillis(); 
						Date resultdate1			= 	new Date(serverTime);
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
					util.updateAudit(audit,updateList,request,"master_reason_codes_tbl");
				}
				request.setAttribute("ReasonCodeStatus","Reason Codes Updated successfully with ID : "+ reasoncodebean.getReasonCode());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}	
 }