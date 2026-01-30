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
import com.cgsl.neura.bean.MasterCustomerAccountGroupTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class CustomerAccountGroupDBAction extends DispatchAction {
	CustomerAccountGroupDAO dao			=	new CustomerAccountGroupDAO();
	Utility util 						=	Utility.getInstance();
	org.apache.log4j.Logger log			=	Logger.getLogger(CustomerAccountGroupDBAction.class);
	
	/**
	 * To Save Customer Account Group
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveCustomerAccountGroup(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try {
			MasterCustomerAccountGroupTbl bean	=	(MasterCustomerAccountGroupTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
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
				boolean isCAGDescAvail				=	dao.checkCAGDescAvailable(bean);
				if(!isCAGDescAvail) {
					boolean isPrefixAvail			=	dao.checkPrefixAvailable(bean);
					if(!isPrefixAvail) {
						boolean isNRAvail			=	dao.checkNumberRangeAvailable(bean); 
						if(!isNRAvail) {
							boolean isVendorNRAvail	=	dao.checkVendorNRAvailable(bean);
							if(!isVendorNRAvail) {
								boolean isAGNRAvail	=	dao.checkAGNRAvailable(bean);
								if(!isAGNRAvail) {
								boolean saveFlag	=	util.save(bean);
									if(saveFlag) {
										request.setAttribute("status", "Customer Account Group Created Succesfully");
									} else {
										request.setAttribute("status", "Failed to Create Customer Account Group");
									}
								} else {
									request.setAttribute("status","Customer Account Group Number Range Already Exist In Account Groups");
									request.setAttribute("formBean",bean);
								}
							} else {
								request.setAttribute("status","Customer Account Group Number Range Already Exist In Vendor Account Group");
								request.setAttribute("formBean",bean);
							}
						} else {
							request.setAttribute("status","Customer Account Group Number Range Already Exist");
							request.setAttribute("formBean",bean);
						}
					} else {
						request.setAttribute("status","Customer Account Group Prefix Already Exist");
						request.setAttribute("formBean",bean);
					}
				} else {
					request.setAttribute("status","Customer Account Group Code/Description Already Exist");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	/**
	 * To Search Customer Account Group
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchCustomerAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterCustomerAccountGroupTbl> list	=	new ArrayList<MasterCustomerAccountGroupTbl>();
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
			for(MasterCustomerAccountGroupTbl c : list) {
				JsonArray row  			=  	new JsonArray();
				row.add(new JsonPrimitive(c.getCagId()));
				row.add(new JsonPrimitive(c.getCagCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getCagDesc().toUpperCase()));
				row.add(new JsonPrimitive(c.getPrefix() ));
				row.add(new JsonPrimitive(c.getFromNo()));
				row.add(new JsonPrimitive(c.getToNo()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}		

	/**
	 * To Display Customer Account Group Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayCustomerAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String cagId					=	request.getParameter("cagId");
		MasterCustomerAccountGroupTbl vo=	new MasterCustomerAccountGroupTbl();
		if(cagId != null && cagId != "") {
			vo							=	dao.displayCustomerAccountGroup(Integer.parseInt(cagId));
			request.setAttribute("formBean", vo);
			request.setAttribute("buttonText","update");
		}	
	    return mapping.findForward("display");
	 }
	
	/**
	 * To Update Customer Account Group Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateCustomerAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			MasterCustomerAccountGroupTbl bean	=	(MasterCustomerAccountGroupTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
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
			 	ArrayList oldList					=	new ArrayList();
				ArrayList newList					=	new ArrayList();
				String documentID					=	bean.getCagId().toString();
				Object[] objectbean					=	dao.getCustomerAccountGroupDetailsAudit(documentID)  ;
				ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterCustomerAccountGroupTbl.class);
				oldList 							= 	util.getValuesByTableName("MasterCustomerAccountGroupTbl",objectbean,hibernateMetadata);
				boolean isCAGDescAvail				=	dao.checkCAGDescAvailable(bean);
				if(!isCAGDescAvail) {
					boolean isPrefixAvail			=	dao.checkPrefixAvailable(bean);
					if(!isPrefixAvail) {
						boolean isNRAvail			=	dao.checkNumberRangeAvailable(bean); 
						if(!isNRAvail) {
							boolean isVendorNRAvail	=	dao.checkVendorNRAvailable(bean);
							if(!isVendorNRAvail) {
								boolean isAGNRAvail	=	dao.checkAGNRAvailable(bean);
								if(!isAGNRAvail) {
									boolean isUpdate       		= 	util.update(bean);
									if(isUpdate) {
										Object[] bean1			=	dao.getCustomerAccountGroupDetailsAudit(documentID);
										newList 				= 	util.getValuesByTableName("MasterCustomerAccountGroupTbl",bean1,hibernateMetadata);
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
											util.updateAudit(audit,updateList,request,"master_customer_account_group_tbl");
											request.setAttribute("status","Customer Account Group updated successfully");
										} else {  // for Same data updating
											request.setAttribute("status","Customer Account Group updated successfully");
										}
									} else {
										request.setAttribute("status","Failed to Update Customer Account Group");
									}
								} else {
									request.setAttribute("status","Customer Account Group Number Range Already Exist In Account Groups");
									request.setAttribute("formBean",bean);
									request.setAttribute("buttonText","update");
								}
							} else {
								request.setAttribute("status","Customer Account Group Number Range Already Exist In Vendor Account Group");
								request.setAttribute("formBean",bean);
								request.setAttribute("buttonText","update");
							}
						} else {
							request.setAttribute("status","Customer Account Group Number Range Already Exist");
							request.setAttribute("formBean",bean);
							request.setAttribute("buttonText","update");
						}
					} else {
						request.setAttribute("status","Customer Account Group Prefix Already Exist");
						request.setAttribute("formBean",bean);
						request.setAttribute("buttonText","update");
					}
				} else {
					request.setAttribute("status","Customer Account Group Code/Description Already Exist");
					request.setAttribute("formBean",bean);
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		} catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");		
	  }			
 }