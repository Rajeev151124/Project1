package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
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
import com.cgsl.neura.bean.MasterVendorAccountGroupTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class VendorAccountGroupDBAction extends DispatchAction {
	VendorAccountGroupDAO dao			=	new VendorAccountGroupDAO();
	Utility util 						=	Utility.getInstance();
	org.apache.log4j.Logger log			=	Logger.getLogger(VendorAccountGroupDBAction.class);
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
	 * To Save Vendor Account Group
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveVendorAccountGroup(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterVendorAccountGroupTbl bean	=	(MasterVendorAccountGroupTbl)form;
				HttpSession session					=	request.getSession(false);
				UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy						=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				if(request.getParameter("prefix") != null && request.getParameter("prefix") != "") {
					bean.setPrefix(request.getParameter("prefix").toUpperCase());
				}
				if(request.getParameter("fromNo") != null && request.getParameter("fromNo") != "") {
					bean.setFromNo(Long.parseLong(request.getParameter("fromNo")));
					bean.setCurrentNo(Long.parseLong(request.getParameter("fromNo")));
				}
				if(request.getParameter("toNo") != null && request.getParameter("toNo") != "") {
					bean.setToNo(Long.parseLong(request.getParameter("toNo")));
				}
				boolean isVAGDescAvail		=	dao.checkVAGDescAvailable(bean);
				if(!isVAGDescAvail) {
					boolean isPrefixAvail	=	dao.checkPrefixAvailable(bean);
					if(!isPrefixAvail) {
						boolean isNRAvail		=	dao.checkNumberRangeAvailable(bean); 
						if(!isNRAvail) {
							boolean isCustomerNRAvail	=	dao.checkCustomerNRAvailable(bean);
							if(!isCustomerNRAvail) {
								boolean isAGNRAvail		=	dao.checkAGNRAvailable(bean);
								if(!isAGNRAvail) {
								boolean saveFlag		=	util.save(bean);
									if(saveFlag) {
										request.setAttribute("status", "Vendor Account Group Created Succesfully");
									} else {
										request.setAttribute("status", "Failed to Create Vendor Account Group");
									}
								} else {
									request.setAttribute("status","Vendor Account Group Number Range Already Exist In Account Groups");
									request.setAttribute("formBean",bean);
								}
							} else {
								request.setAttribute("status","Vendor Account Group Number Range Already Exist In Customer Account Group");
								request.setAttribute("formBean",bean);
							}
						} else {
							request.setAttribute("status","Vendor Account Group Number Range Already Exist");
							request.setAttribute("formBean",bean);
						}
					} else {
						request.setAttribute("status","Vendor Account Group Prefix Already Exist");
						request.setAttribute("formBean",bean);
					}
				} else {
					request.setAttribute("status","Vendor Account Group Code/Description Already Exist");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");	
	}
	
	/**
	 * To Search Vendor Account Group
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchVendorAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterVendorAccountGroupTbl> list	=	new ArrayList<MasterVendorAccountGroupTbl>();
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
			JsonObject jsonResponse     =	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MasterVendorAccountGroupTbl c : list) {
				JsonArray row  			=  	new JsonArray();
				row.add(new JsonPrimitive(c.getVagId()));
				if(c.getVagCode()!=null){
					row.add(new JsonPrimitive(c.getVagCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getVagDesc()!=null){
					row.add(new JsonPrimitive(c.getVagDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getPrefix()!=null){
					row.add(new JsonPrimitive(c.getPrefix()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getFromNo()!=null){
					row.add(new JsonPrimitive(c.getFromNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getToNo()!=null){
					row.add(new JsonPrimitive(c.getToNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(c.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(c.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(c.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(c.getUpdatedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out   			=	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		} catch(JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}		

	/**
	 * To Display Vendor Account Group Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayVendorAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String vagId					=	request.getParameter("vagId");
		MasterVendorAccountGroupTbl vo  =	new MasterVendorAccountGroupTbl();
		if(vagId != null && vagId != "") {
			vo							=	dao.displayVendorAccountGroup(Integer.parseInt(vagId));
			request.setAttribute("formBean", vo);
			request.setAttribute("buttonText","update");
		}	
	    return mapping.findForward("display");
	 }
	
	/**
	 * To Update Vendor Account Group Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateVendorAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterVendorAccountGroupTbl bean	=	(MasterVendorAccountGroupTbl)form;
				if(request.getParameter("prefix") != null && request.getParameter("prefix") != "") {
					bean.setPrefix(request.getParameter("prefix").toUpperCase());
				}
				if(request.getParameter("fromNo") != null && request.getParameter("fromNo") != "") {
					bean.setFromNo(Long.parseLong(request.getParameter("fromNo")));
				}
				if(request.getParameter("toNo") != null && request.getParameter("toNo") != "") {
					bean.setToNo(Long.parseLong(request.getParameter("toNo")));
				}
				if(request.getParameter("currentNum") != null && request.getParameter("currentNum") != "") {
					bean.setCurrentNo(Long.parseLong(request.getParameter("currentNum")));
				}
				HttpSession usersession		=	request.getSession(false);
				UserProfilesTbl user1		=	(UserProfilesTbl)usersession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user1.getEmpDetailsTbl());
				long servertime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resltdate 			= 	new Date(servertime);
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDateTime(resltdate);
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
			 	ArrayList oldList					=	new ArrayList();
				ArrayList newList					=	new ArrayList();
				String documentID					=	bean.getVagId().toString();
				Object[] objectbean					=	dao.getVendorAccountGroupDetailsAudit(documentID)  ;
				ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterVendorAccountGroupTbl.class);
				oldList 							= 	util.getValuesByTableName("MasterVendorAccountGroupTbl",objectbean,hibernateMetadata);
				boolean isVAGDescAvail				=	dao.checkVAGDescAvailable(bean);
				if(!isVAGDescAvail) {
					boolean isPrefixAvail			=	dao.checkPrefixAvailable(bean);
					if(!isPrefixAvail) {
						boolean isNRAvail			=	dao.checkNumberRangeAvailable(bean); 
						if(!isNRAvail) {
							boolean isCustomerNRAvail			=	dao.checkCustomerNRAvailable(bean);
							if(!isCustomerNRAvail) {
								boolean isAGNRAvail				=	dao.checkAGNRAvailable(bean);
								if(!isAGNRAvail) {
									boolean isUpdate       		= 	util.update(bean);
									if(isUpdate) {
										Object[] bean1			=	dao.getVendorAccountGroupDetailsAudit(documentID);
										newList 				= 	util.getValuesByTableName("MasterVendorAccountGroupTbl",bean1,hibernateMetadata);
										ArrayList updateList	=	new ArrayList();			
										int length				=	0;
										if(oldList.size() >= newList.size()) {
											length				=	oldList.size();
										}if(oldList.size() < newList.size()) {
											length				=	newList.size();
										}
										AuditHeaderConfigTbl audit		=  new AuditHeaderConfigTbl();
										for(int j=0;j<length;j++) {
											ArrayList oldtableList		=	(ArrayList)oldList.get(j);
											ArrayList newtableList		=	(ArrayList)newList.get(j);
											for(int k=0;k<newtableList.size();k++) {					
											    audit.setDocumentId(documentID);
												UserProfilesTbl user	=	null;
												HttpSession userSession	=	request.getSession(false);
												if(userSession.getAttribute("LoginUser") != null) {
													user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
												}
												audit.setUserProfilesTbl(user);
												long serverTime 		= 	System.currentTimeMillis(); // Get current server time.
												Date resultdate 		= 	new Date(serverTime);
												audit.setGeneratedDate(resultdate);	
												if(oldtableList.get(0).equals(newtableList.get(0))) {						
													if(!oldtableList.get(k).equals(newtableList.get(k))) {							
														String spliting[]  =	String.valueOf(newtableList.get(k)).split("#");
														String detailDesc  =	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
														updateList.add(detailDesc);
													}
												} else {						
													String detailDesc	=	(oldtableList.get(k)).toString()+"#delete#";	 
													updateList.add(detailDesc);
												}
											}
										}					
										if(updateList.size() > 0) {
											util.updateAudit(audit,updateList,request,"master_vendor_account_group_tbl");
											request.setAttribute("status","Vendor Account Group updated successfully");
										} else {  // for Same data updating
											request.setAttribute("status","Vendor Account Group updated successfully");
										}
									} else {
										request.setAttribute("status", "Failed to Update Vendor Account Group");
									}
								} else {
									request.setAttribute("status","Vendor Account Group Number Range Already Exist In Account Groups");
									request.setAttribute("formBean",bean);
									request.setAttribute("buttonText","update");
								}
							} else {
								request.setAttribute("status","Vendor Account Group Number Range Already Exist In Customer Account Group");
								request.setAttribute("formBean",bean);
								request.setAttribute("buttonText","update");
							}
						} else {
							request.setAttribute("status","Vendor Account Group Number Range Already Exist");
							request.setAttribute("formBean",bean);
							request.setAttribute("buttonText","update");
						}
					} else {
						request.setAttribute("status","Vendor Account Group Prefix Already Exist");
						request.setAttribute("formBean",bean);
						request.setAttribute("buttonText","update");
					}
				} else {
					request.setAttribute("status","Vendor Account Group Code/Description Already Exist");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");		
	  }			
 }