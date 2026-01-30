package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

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
import com.cgsl.neura.bean.MasterServiceMaterialTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class MaterialTypeDBAction extends DispatchAction  {
	MaterialTypeDAO dao						=	new MaterialTypeDAO();	
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(MaterialTypeDBAction.class);
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterServiceMaterialTypeTbl bean	=	(MasterServiceMaterialTypeTbl)form;
			boolean isMTAvail 					= 	dao.checkMaterialTypeAvailability(bean);	
			if(!isMTAvail) {
				boolean insert       			= 	util.save(bean);
				if(insert) {
					request.setAttribute("status","Material Type created successfully with Code : "+bean.getServiceMaterialTypeCode());
				}else {
					request.setAttribute("status","Failed to Create Material Type");
				}
			 }else{
				request.setAttribute("status","Material Type Code/Description Already Exist");
				request.setAttribute("materialTypeBean",bean);
			 }	
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("mtList",null);
		request.setAttribute("mtform",null);
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		Collection<MasterServiceMaterialTypeTbl> materialTypeList	=	new ArrayList<MasterServiceMaterialTypeTbl>();
		JQueryDataTableParamModel param 							= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		materialTypeList					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
			try {
					JsonObject jsonResponse = new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					
					for(MasterServiceMaterialTypeTbl c : materialTypeList){
						JsonArray row = new JsonArray();
						row.add(new JsonPrimitive(c.getServiceMaterialTypeId()));
						row.add(new JsonPrimitive(c.getServiceMaterialTypeCode()));
						row.add(new JsonPrimitive(c.getServiceMaterialTypeDesc()));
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
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure");
			 }
	}
		
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterServiceMaterialTypeTbl mtvo				=	(MasterServiceMaterialTypeTbl)form;
		String code="";
		if(request.getParameter("serviceMaterialTypeId")!=null && !request.getParameter("serviceMaterialTypeId").equalsIgnoreCase("")){
			mtvo.setServiceMaterialTypeId(Integer.parseInt(request.getParameter("serviceMaterialTypeId")));
			code								=	request.getParameter("serviceMaterialTypeId");
			}
		mtvo									=	dao.getMTDetails(mtvo,code);
		request.setAttribute("materialTypeBean", mtvo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("materialtype");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterServiceMaterialTypeTbl mtvo				=	(MasterServiceMaterialTypeTbl)form;
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			if(request.getParameter("serviceMaterialTypeId")!=null && !request.getParameter("serviceMaterialTypeId").equalsIgnoreCase("")){
			mtvo.setServiceMaterialTypeId(Integer.parseInt(request.getParameter("serviceMaterialTypeId")));
			}
			String serviceMaterialTypeId            =   request.getParameter("serviceMaterialTypeId");
			mtvo.setServiceMaterialTypeId(Integer.parseInt(serviceMaterialTypeId));
			String document_ID                      =   mtvo.getServiceMaterialTypeCode();  
			Object[] bean							=	dao.getMasterSerMTypeTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterServiceMaterialTypeTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterServiceMaterialTypeTbl",bean,hibernateMetadata);	
			boolean isUpdate 						=	util.update(mtvo);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterSerMTypeTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterServiceMaterialTypeTbl",bean1,hibernateMetadata);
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
						UserProfilesTbl user=null;
						HttpSession userSession							=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
					util.updateAudit(audit,updateList,request,"master_service_material_type_tbl");
				}
				request.setAttribute("status","Material Type Updated successfully with Code : "+ mtvo.getServiceMaterialTypeCode());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}

}