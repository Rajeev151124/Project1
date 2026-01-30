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
import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;




@SuppressWarnings({"unchecked","rawtypes"})
public class AccountKeyDBAction extends DispatchAction {
	org.apache.log4j.Logger log	= Logger.getLogger(AccountKeyDBAction.class);
	AccountKeyDAO dao						=	new AccountKeyDAO();
	Utility   util 							=	Utility.getInstance();
	/**
	 * To Save AccountKey
	 * @return Action Forward object.
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterAccountKeyTbl bean				=	(MasterAccountKeyTbl)form;
		bean.setAccountKeyCode(bean.getAccountKeyCode().toUpperCase());
		bean.setAccountKeyDesc(bean.getAccountKeyDesc().toUpperCase());
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList  list                 	=	null;
				list								=	dao.checkAKCodeAvailability(bean);	
				if(list.size()==0){
					util.save(bean);
					request.setAttribute("status","Account Key created succesfully with ID : "+bean. getAccountKeyCode());
				}else if (list.size()!=0){
					request.setAttribute("status","Account Key code Already Exist");
				}else{
					request.setAttribute("status","Failed to Create Account Key");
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
     * To Search accountKey
     * @return Action Forward object.
     */
	public ActionForward searchAccountKey(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
		Collection<MasterAccountKeyTbl> list	 =	new ArrayList<MasterAccountKeyTbl>();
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
				JsonObject jsonResponse      =	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				for(MasterAccountKeyTbl c : list){
					JsonArray row  =  new JsonArray();
					row.add(new JsonPrimitive(c.getAccountKeyId()));
					row.add(new JsonPrimitive(c.getAccountKeyCode().toUpperCase()));
					row.add(new JsonPrimitive(c.getAccountKeyDesc().toUpperCase()));
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out   =	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    }else{
			    	return null;
			    }
			}catch (JsonIOException e) {
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
	}		
	
	/**
     * To Display Account Key Details.
     * @return Action Forward object.
     */
	 public ActionForward displayAccountKey(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		 	
		 MasterAccountKeyTbl bean 		   =    (MasterAccountKeyTbl)form;
		    try{
		    	 bean                              =  dao.getAccountKeyDetails(bean);
		    	 request.setAttribute("buttonText",new String("update"));
				 request.setAttribute("akform",bean);
		     }catch (Exception e) {
		    	 log.error(e);
			}
		    return mapping.findForward("display");
		 }
	
	 /**
	     * To Reset the Account Key Details.
	     * @return Action Forward object.
	     */
	 public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			return mapping.findForward("success");
		}
	 
	 public ActionForward updateAccountKey(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			 String s="";	
			 try{
				 TokenProcessor tp		=	TokenProcessor.getInstance();
				 if(tp.isTokenValid(request,true)) {
				 	MasterAccountKeyTbl 	bean	    =	(MasterAccountKeyTbl)form;
				 	ArrayList oldList				    =	new ArrayList();
					ArrayList newList				    =	new ArrayList();
					String documentID				    =	bean.getAccountKeyCode();
					Object[] objectbean					=	dao.getAccountKeyDetailsAudit(documentID)  ;
					ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterAccountKeyTbl.class);
					oldList 							= 	util.getValuesByTableName("MasterAccountKeyTbl",objectbean,hibernateMetadata);	
					bean.setAccountKeyCode(bean.getAccountKeyCode().toUpperCase());
					bean.setAccountKeyDesc(bean.getAccountKeyDesc().toUpperCase());
					boolean isUpdate       				= 	util.update(bean);
					if(isUpdate) {
						Object[] bean1					=	dao.getAccountKeyDetailsAudit(documentID);
						newList 						= 	util.getValuesByTableName("MasterAccountKeyTbl",bean1,hibernateMetadata);
						ArrayList updateList			=	new ArrayList();			
						int length						=	0;
						if(oldList.size()>=newList.size()) {
							length						=	oldList.size();
						}if(oldList.size()<newList.size()) {
							length						=	newList.size();
						}
						AuditHeaderConfigTbl  audit		=  new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList		=	(ArrayList)oldList.get(j);
							ArrayList newtableList		=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID);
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
										String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
										updateList.add(detailDesc);
									}
								}else {						
									String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
									updateList.add(detailDesc);
								}
							}
						}					
						if(updateList.size()>0) {
							util.updateAudit(audit,updateList,request,"master_account_key_tbl");
							 s="Account Key updated successfully "+bean.getAccountKeyCode();
							 request.setAttribute("status",s);
						}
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
	
}