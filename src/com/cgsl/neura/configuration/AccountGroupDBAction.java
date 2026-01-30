package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.ServletException;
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
import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.MasterAccountGroupAssignmentTbl;
import com.cgsl.neura.bean.MasterAccountGroupTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})

public class AccountGroupDBAction extends DispatchAction {
	AccountGroupDAO dao									=	new AccountGroupDAO();
	Utility   util 										= 	Utility.getInstance();
	/**
     * To Save MasterAccountGroupTbl
     * @return Action Forward object.
     */
	public ActionForward saveAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterAccountGroupTbl bean					=	(MasterAccountGroupTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean isAGAvail							=	dao.checkAccountGroupAvailability(bean);
			if(!isAGAvail) {	
				boolean isNRAvail 					= 	dao.checkAvailableNumRange(bean);
				
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				
				if(!isNRAvail) {
					boolean insert       		= 	util.save(bean);
					if(insert) {
						request.setAttribute("status","Account Group created succesfully with ID : "+bean.getAccountGroupCode());
					}
				}else {
					request.setAttribute("status","Account Group Number Range Already Exist");
					request.setAttribute("AccountBean",bean);
				}
			}else {
				request.setAttribute("status","Account Group ID Already Exist");
				request.setAttribute("AccountBean",bean);
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}	
		return mapping.findForward("success");
	}
	/**
     * To Search MasterAccountGroupTbl.
     * @return Action Forward object.
     */
	public ActionForward searchAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterAccountGroupTbl> list			=	new ArrayList<MasterAccountGroupTbl>();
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
			JsonObject jsonResponse = new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MasterAccountGroupTbl c : list){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getAccountGroupId()));
				row.add(new JsonPrimitive(c.getAccountGroupCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getAccountGroupDesc().toUpperCase()));
				row.add(new JsonPrimitive(c.getFromNo()));
				row.add(new JsonPrimitive(c.getToNo()));
				row.add(new JsonPrimitive(c.getAccountType()));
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
	
	/**
     * To Display MasterAccountGroupTbl Details.
     * @return Action Forward object.
     */
	public ActionForward displayAccountGroup(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			MasterAccountGroupTbl  agvo				=	(MasterAccountGroupTbl)form;
			AccountGroupDAO dao 					= 	new AccountGroupDAO();
			String addId 							=	request.getParameter("accountGroupId");
			agvo 									= 	dao.getAccountGroupDetails(addId);
			request.setAttribute("AccountForm",agvo);
			if(agvo.getAccountType().equalsIgnoreCase("Balance Sheet")){
				request.setAttribute("BalanceSheet",new String("Balance Sheet"));
			}
			request.setAttribute("buttonText",new String("update"));
		}catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("display");
	}
	 /**
     * @param Update values into accountGroup Table .
     * @return None.
     */
 public ActionForward updateAccountGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	
	 	try{
		 	MasterAccountGroupTbl 	bean	  	   	=	(MasterAccountGroupTbl)form;
		 	TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			 	ArrayList oldList				   		=	new ArrayList();
				ArrayList newList				   		=	new ArrayList();
				String documentID				   		=	bean.getAccountGroupCode();
				Object[] Objectbean				        =	dao.getMasterAccountGroupDetailsAudit(documentID);
				ClassMetadata hibernateMetadata		    = 	HibernateUtil.getSessionFactory().getClassMetadata(MasterAccountGroupTbl.class);
				oldList 							    = 	util.getValuesByTableName("MasterAccountGroupTbl",Objectbean,hibernateMetadata);		
				boolean isNRAvail 						= 	dao.checkAvailableNumRangeUpdate(bean);
				
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setUpdatedBy(genBy);
				bean.setUpdatedTime(resultdate);
				
				if(!isNRAvail) {
					boolean isUpdate       				    = 	util.update(bean);
					if(isUpdate) {
						Object[] bean1					    =	 dao.getMasterAccountGroupDetailsAudit(documentID);
						newList 						    = 	 util.getValuesByTableName("MasterAccountGroupTbl",bean1,hibernateMetadata);
						ArrayList updateList		     	=	 new ArrayList();			
						int length						    =	 0;
						if(oldList.size()>=newList.size()) {
							length						    =	 oldList.size();
						}if(oldList.size()<newList.size()) {
							length						    =	 newList.size();
						}
						AuditHeaderConfigTbl  audit		    =    new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList		    =	 (ArrayList)oldList.get(j);
							ArrayList newtableList		    =	 (ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID);
								UserProfilesTbl user1=null;
								HttpSession userSession1	    =	 request.getSession(false);
								if(userSession.getAttribute("LoginUser")!=null){
									user1				    =	 (UserProfilesTbl)userSession.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime1 		    = 	 System.currentTimeMillis(); // Get current server time.
								Date resultdate1 		    = 	 new Date(serverTime);
								audit.setGeneratedDate(resultdate);	
								if(oldtableList.get(0).equals(newtableList.get(0))) {	
									if(!oldtableList.get(k).equals(newtableList.get(k))) {		
										String spliting[]	=	 String.valueOf(newtableList.get(k)).split("#");
										String detailDesc	=	 (oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
										updateList.add(detailDesc);
									}
								}else {	
									String detailDesc		=	 (oldtableList.get(k)).toString()+"#delete#";	 
									updateList.add(detailDesc);
								}
							}
						}
						request.setAttribute("status","Account Group Updated succesfully with ID : "+bean.getAccountGroupCode());
						if(updateList.size()>0) {
							util.updateAudit(audit,updateList,request,"master_account_group_tbl");
						}
					}
				}else {
					request.setAttribute("status","Account Group Number Range Already Exist");
				}	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
	 	}catch (Exception e) {
	 		log.error(e);
	 	}
	 	return mapping.findForward("success");		
 }			
 /**
  * To Save AccountGroups To GL Assignment.
  * @return Action Forward object.
  */
 public ActionForward saveAccountGroupsToGLAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	 	
		try{ 
			MasterAccountGroupAssignmentTbl bean  	   = 	(MasterAccountGroupAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList list							   =    null;
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	 			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
	 			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
	 			java.util.Date resultdate 	=	new java.util.Date(serverTime);
				
				ChartOfAccountsTbl     mgl                 = new ChartOfAccountsTbl();
				MasterAccountGroupTbl  mag                 = new  MasterAccountGroupTbl();
				String desc                                = "";
				if(request.getParameter("generalLedgerId")!=null && request.getParameter("generalLedgerId")!=""){
					mgl.setChartOfAccountsId(Integer.parseInt(request.getParameter("generalLedgerId")));
					desc = util.getCOANameFromId(Integer.parseInt(request.getParameter("generalLedgerId")));
					bean.setChartOfAccountsTbl(mgl);
				}
				list                 					  = dao.checkRecordAvailability(bean.getChartOfAccountsTbl().getChartOfAccountsId());
		       	if(list.size()==0) {
		       		String values[] 					  =	request.getParameterValues("AccountgroupId");
		       		ChartOfAccountsTbl ch                 = dao.getChartOfAccountById(Integer.parseInt(request.getParameter("generalLedgerId"))) ;                
		       		if(values.length>0) {
		       			for(int i=0;i<values.length;i++) {
		       				MasterAccountGroupTbl account               = dao.getAccountGroupById(Integer.parseInt(values[i]));
		       				String xx=account.getToNo()+"";
		       				if(xx.length()==ch.getLengthOfGlAccount()){
		       				mag.setAccountGroupId(Integer.parseInt(values[i]));
		       				bean.setMasterAccountGroupTbl(mag);		       			
			 				bean.setGeneratedDate(resultdate);
			 				bean.setGeneratedBy(genBy);
			 				bean.setGeneratedTime(resultdate);
			 				bean.setUpdatedBy(null);
			 				bean.setUpdatedDatetime(null);	
		       				util.save(bean);
		       				request.setAttribute("message","Successfully assigned Account groups to chart of Accounts :"+desc);
		       				}else{
		       					request.setAttribute("message","Length Of Chart Of Not Matched to Account Group : "+desc);
		       				}
		       			}
		       			
		       		}
		       	}else {
		       		request.setAttribute("message","Account Groups Exist for this chart of Accounts : "+desc);
		       		request.setAttribute("AccountGroupAssignBean",bean);	 
		       	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
 	}
 /**
  * To Save AccountGroup to GL Assignment.
  * @return Action Forward object.
  */
 public ActionForward searchAccountGroupsToGLAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	 
		try { 
			MasterAccountGroupAssignmentTbl bean 		= 	(MasterAccountGroupAssignmentTbl)form;
			ChartOfAccountsTbl  mgl                     = new ChartOfAccountsTbl();
			String desc                                 = "";
			if(request.getParameter("generalLedgerId")!=null && request.getParameter("generalLedgerId")!=""){
				mgl.setChartOfAccountsId(Integer.parseInt(request.getParameter("generalLedgerId")));
				bean.setChartOfAccountsTbl(mgl);
				desc = util.getChartOfAccountDescFromID(Integer.parseInt(request.getParameter("generalLedgerId")));
				desc = util.getChartOfAccountDescFromID(Integer.parseInt(request.getParameter("generalLedgerId")));
			}
			String listOfParameters 		 			=		dao.searchAccountGroupToChartOfAccounts(bean);
			if(!listOfParameters.equals("")) {
				request.setAttribute("listOfParameters",listOfParameters);
				request.setAttribute("buttonText",new String("update"));
			}else {
				request.setAttribute("message","Account groups not Assigned for Chart Of Account: "+desc);
			}
			request.setAttribute("AccountGroupAssignBean",bean);
		}catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
 /**
  * To Update AccountGroupToGL  Assignment.
  * @return Action Forward object.
  */
 public ActionForward updateAccountGroupsToGLAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	 
		  ArrayList list						 	  	 =	null;
		 try{ 
			 MasterAccountGroupAssignmentTbl bean 		 =	(MasterAccountGroupAssignmentTbl)form;
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				 ChartOfAccountsTbl  mgl                 	 =	new ChartOfAccountsTbl();
				 MasterAccountGroupTbl  mag                  =	new  MasterAccountGroupTbl();
				 String desc                                 =	"";
				 HttpSession userSession		=	request.getSession(false);
				 UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				 String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				 long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				 Date resultdate 			= 	new Date(serverTime);
				 bean.setUpdatedBy(genBy);
				 bean.setUpdatedDatetime(resultdate);
				 if(request.getParameter("generalLedgerId")!=null && request.getParameter("generalLedgerId")!=""){
					 mgl.setChartOfAccountsId(Integer.parseInt(request.getParameter("generalLedgerId")));
					 bean.setChartOfAccountsTbl(mgl);
				 }
				 String values[] 					         =	request.getParameterValues("AccountgroupId");
				 if(values!=null){
					 if(values.length>0){
						 for(int i=0;i<values.length;i++){
							 mag.setAccountGroupId(Integer.parseInt(values[i]));
							 bean.setMasterAccountGroupTbl(mag);
							 list 			 =	dao.isAccountGroupAssignedToGLForUpdate(bean);
							 if(list.size()!=0){
								 request.setAttribute("message","This Account Group Already Assigned to Chart Of Accounts "+desc);
								 request.setAttribute("AccountGroupAssignBean",null);	
								 break;
							 }//if end
						 }//end for
					 }//end if values
				 }
				 if(list.size()==0){	
					 dao.delete(bean);
					 
					 if(values.length>0 && list.size()==0){
						 for(int i=0;i<values.length;i++){
							 ChartOfAccountsTbl ch                 = dao.getChartOfAccountById(Integer.parseInt(request.getParameter("generalLedgerId"))) ;
							 MasterAccountGroupTbl account         = dao.getAccountGroupById(Integer.parseInt(values[i]));
							 String xx=account.getToNo()+"";
							 if(xx.length()==ch.getLengthOfGlAccount()){
								 mag.setAccountGroupId(Integer.parseInt(values[i]));
								 bean.setMasterAccountGroupTbl(mag);
								 util.save(bean);
								 request.setAttribute("message","Successfully updated Account Groups for Chart Of Accounts"+desc);
							 }else{
								 request.setAttribute("message","Account groups not Assigned for Chart Of Account: "+desc);
							 }
							 request.setAttribute("LocationID",desc);	 
						 }
						 request.setAttribute("AccountGroupAssignBean",null);
					 }
				 }
			 }else{
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			 }
		 }catch(Exception e){
			 request.setAttribute("message","Fail to update the Assignment Chart Of Accounts to group");
		 }
		 return mapping.findForward("success");
 	}
 /**
  * To Reset the accountGroups Details.
  * @return Action Forward object.
  */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		request.setAttribute("AccountGroupAssignBean",null);
		request.setAttribute("AccountBean",null);
		return mapping.findForward("success");
	}
	
	
}