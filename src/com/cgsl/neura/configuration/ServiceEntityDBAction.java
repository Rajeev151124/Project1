package com.cgsl.neura.configuration;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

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

import com.cgsl.neura.bean.AuditHeaderAssignmentTbl;
import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.SeGroupAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class ServiceEntityDBAction extends DispatchAction{
		ServiceEntityDAO dao 					=   new ServiceEntityDAO();
		Utility   util 							= 	Utility.getInstance();
		ArrayList list2                         =   new ArrayList();	
	/**
	 * @param  save.
	 * @return ActionForward.
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			TokenProcessor tp					=	TokenProcessor.getInstance();
			MasterServiceEntityTbl bean			=	(MasterServiceEntityTbl)form;
			MasterCountryTbl  mct         		=	new MasterCountryTbl();
			MasterStateTbl    mst         		=	new MasterStateTbl();
			MasterLanguageTbl mlt         		=	new MasterLanguageTbl();
			MasterCurrencyTbl mcut         		=	new MasterCurrencyTbl();
			String s							=	"";	
			boolean flag 						=	false;
			try{
				if(tp.isTokenValid(request,true)) {
					mct.setCountryId(Integer.parseInt(request.getParameter("countryId")));
					mst.setStateId(Integer.parseInt(request.getParameter("stateId")));
					mlt.setLanguageId(Integer.parseInt(request.getParameter("languageId")));
					mcut.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
					bean.setMasterCountryTbl(mct);
					bean.setMasterStateTbl(mst);
					bean.setMasterCurrencyTbl(mcut);
					bean.setMasterLanguageTbl(mlt);
					list2						 =   dao.checkLocationAvailability(bean);
					bean.setServiceEntityCode(bean.getServiceEntityCode().toUpperCase());
					bean.setServiceEntityDesc(bean.getServiceEntityDesc().toUpperCase());
					if(list2.size()==0){
					  flag 						 =   util.save(bean); // saving masterServiceEntityTbl
					}
					if(flag==true){
						s="Service Entity created successfully with  "+bean.getServiceEntityCode();
						request.setAttribute("message",s);
						return mapping.findForward("success");
					}else{
						s="Service Entity  already exist";
						request.setAttribute("EnityFormBean",bean);
						request.setAttribute("message",s);
						return mapping.findForward("failure");
					}
				} else {
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
			return mapping.findForward("success");
	}
	/**
     * @param  search into table.
     * @return ActionForward.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterServiceEntityTbl> list	=	new ArrayList<MasterServiceEntityTbl>();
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
			
			for(MasterServiceEntityTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getServiceEntityId()));
				row.add(new JsonPrimitive(l.getServiceEntityCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getServiceEntityDesc().toUpperCase()));
				row.add(new JsonPrimitive(l.getMasterCountryTbl().getCountryDesc().toUpperCase()));
				row.add(new JsonPrimitive(l.getMasterStateTbl().getStateDesc().toUpperCase()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}		
	/**
     * @param  display into table.
     * @return ActionForward.
     */
	 public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		 
		 try{
			 MasterServiceEntityTbl bean			=	(MasterServiceEntityTbl)form;
			 bean            		       =	dao.getServiceEntityDetails(bean);
			 request.setAttribute("buttonText",new String("update"));
			 request.setAttribute("EnityFormBean",bean);
		 }catch (Exception e) {
			 e.printStackTrace();
		}
		    return mapping.findForward("success1");
		 }
	 /**
	     * @param Update values into ServiceEntity Table .
	     * @return None.
	     */
	 public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		 TokenProcessor tp							=	TokenProcessor.getInstance();
		 String s="";	
		 try{
			 if(tp.isTokenValid(request,true)) {
				 MasterServiceEntityTbl 	bean	   =	(MasterServiceEntityTbl)form;
				 	ArrayList oldList				   =	new ArrayList();
					ArrayList newList				   =	new ArrayList();
					MasterCountryTbl  mct         	   =	new MasterCountryTbl();
					MasterStateTbl    mst         	   =	new MasterStateTbl();
					MasterLanguageTbl mlt         	   =	new MasterLanguageTbl();
					MasterCurrencyTbl mcut         	   =	new MasterCurrencyTbl();
					bean.setServiceEntityCode(bean.getServiceEntityCode());
					bean.setServiceEntityDesc(bean.getServiceEntityDesc());
					String documentID				   =	bean.getServiceEntityCode();
					if(request.getParameter("countryId") != null && !request.getParameter("countryId").equals("")) {
						mct.setCountryId(Integer.parseInt(request.getParameter("countryId")));
						bean.setMasterCountryTbl(mct);
					}if(request.getParameter("languageId") != null && !request.getParameter("languageId").equals("")) {
						mlt.setLanguageId(Integer.parseInt(request.getParameter("languageId")));
						bean.setMasterLanguageTbl(mlt);
					}if(request.getParameter("stateId") != null && !request.getParameter("stateId").equals("")) {
						mst.setStateId(Integer.parseInt(request.getParameter("stateId")));
						bean.setMasterStateTbl(mst);
					}if(request.getParameter("currencyId") != null && !request.getParameter("currencyId").equals("")) {
						mcut.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
						bean.setMasterCurrencyTbl(mcut);
					}
					Object[] objectbean					=	dao.getServiceEntityDetailsAudit(documentID);
					ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterServiceEntityTbl.class);
					oldList 							= 	util.getValuesByTableName("MasterServiceEntityTbl",objectbean,hibernateMetadata);		
					boolean isUpdate       				= 	util.update(bean);
					if(isUpdate) {
						Object[] bean1					=	dao.getServiceEntityDetailsAudit(documentID);
						newList 						= 	util.getValuesByTableName("MasterServiceEntityTbl",bean1,hibernateMetadata);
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
							util.updateAudit(audit,updateList,request,"master_service_entity_tbl");
							 s="Service Entity updated successfully "+bean.getServiceEntityCode();
							 request.setAttribute("message",s);
						}
					}
			 } else {
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			 }
		 }	catch (Exception e) {
			e.printStackTrace();
		}
		 return mapping.findForward("success");		
  }			
	 	/**
	     * @param  reset method.
	     * @return ActionForward.
	     */
	 public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {  
		  
		 try{
		          HttpSession session		 	  =    request.getSession(false);
		          
		          request.setAttribute("EnityFormBean",null);
		          session.setAttribute("EntityList",null);
			 }catch (Exception e) {
				e.printStackTrace();
			 }
		  return mapping.findForward("success");
		}	
	 
	 
	// Service Entity  to Group assignment Methods
		/**
	     * To Save Service Entity to Group Assignment.
	     * @return Action Forward object.
	     */
	 public ActionForward saveServiceEntityToGroup(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 TokenProcessor tp					=	TokenProcessor.getInstance();	
		 ArrayList list						  =		null;
		 MasterServiceEntityTbl  mst        	  =  	new  MasterServiceEntityTbl();
		 MasterGroupTbl        mgt             =   	new MasterGroupTbl();
		 try{ 
			 if(tp.isTokenValid(request,true)) {
				 SeGroupAssignmentTbl seAssignBean	= (SeGroupAssignmentTbl)form;
				 HttpSession session			=	request.getSession(false);
				 UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 	=	new java.util.Date(serverTime);
					seAssignBean.setGeneratedDate(resultdate);
					seAssignBean.setGeneratedBy(genBy);
					seAssignBean.setUpdatedBy(null);
					seAssignBean.setUpdatedDate(null);	
				 String values[] 				=	  request.getParameterValues("serviceEntity");	
				 String groupid                 =     request.getParameter("groupId");
				 if(values.length>0){
					 for(int i=0;i<values.length;i++){
						 mst.setServiceEntityId(Integer.parseInt(values[i]));
						 list =dao.checkServiceEntityAssignedPrevious(values[i]);
						 
						 if(list.size()>0){
							 request.setAttribute("message","Service Entity  Already Assigned to another Group");
							 String desc = util.getServiceDescFromID(Integer.parseInt(values[i]));
							 request.setAttribute("LocationID",desc);
							 request.setAttribute("SeToGroupAssignBean",null);	
							 break;
						 }//if end
					 }//end for
				 }//end if values			
				 if(values.length>0 && list.size()==0){
					 for(int i=0;i<values.length;i++){
						 mst.setServiceEntityId(Integer.parseInt(values[i]));
						 mgt.setGroupId(Integer.parseInt(groupid));
						 
						 seAssignBean.setMasterServiceEntityTbl(mst);
						 seAssignBean.setMasterGroupTbl(mgt);
						 util.save(seAssignBean);
					 }
					 request.setAttribute("message","Successfully assign Service Entity to group ");
					 String desc = util.getGroupDescFromID(seAssignBean.getMasterGroupTbl().getGroupId()) ;
					 request.setAttribute("LocationID",desc);
					 request.setAttribute("SeToGroupAssignBean",null);	 
				 }
			 }else {
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
			 }
		 }catch(Exception e){
			 request.setAttribute("message","Fail to assign Service Entity");
		 }
		 return mapping.findForward("success");
	 }	 
	 
	 /**
	     * To Search Service Entity to Group Assignment..
	     * @return Action Forward object.
	     */ 
	 public ActionForward searchServiceEntityToGroup(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 try{ 
				 SeGroupAssignmentTbl bean  		= 	(SeGroupAssignmentTbl)form;
					MasterGroupTbl        mgt       =   new MasterGroupTbl();
					if(request.getParameter("groupId")!=null && request.getParameter("groupId")!=""){
						mgt.setGroupId(Integer.parseInt(request.getParameter("groupId")));
						bean.setMasterGroupTbl(mgt);
					}
					String listOfParameters 		 =	dao.searchServiceEntityToGroup(bean);
					if(!listOfParameters.equals("")){
						request.setAttribute("ListOfDivisions",listOfParameters);
						request.setAttribute("buttonText",new String("update"));
					}else{
						request.setAttribute("message","There are no Service Entity for this group");
						request.setAttribute("LocationID",bean.getMasterGroupTbl().getGroupDesc());
					}
					request.setAttribute("SeToGroupAssignBean",bean);
			}catch(Exception e){
				e.printStackTrace();
			}
			return mapping.findForward("success");
		}
	
	 /**
	     * Update Service Entity to Group Assignment.
	     * @return Action Forward object.
	     */
	 public ActionForward updateServiceEntityToGroup(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 TokenProcessor tp					=	TokenProcessor.getInstance(); 
		 ArrayList list						 	  =		null;
		   try{ 
			   if(tp.isTokenValid(request,true)) {
				   SeGroupAssignmentTbl bean          =     (SeGroupAssignmentTbl)form;
				   HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDate(resultdate);
				   MasterServiceEntityTbl  mst        =     new  MasterServiceEntityTbl();
				   MasterGroupTbl        mgt          =     new MasterGroupTbl();				   
				   
				   String values[] 				      =	    request.getParameterValues("serviceEntity");
				   if(request.getParameter("groupId")!=null && request.getParameter("groupId")!=""){
					   mgt.setGroupId(Integer.parseInt(request.getParameter("groupId")));
					   bean.setMasterGroupTbl(mgt);
				   }
				   if(values!=null){
					  if(values.length>0){
						for(int i=0;i<values.length;i++){
							mst.setServiceEntityId(Integer.parseInt(values[i]));
							bean.setMasterServiceEntityTbl(mst);
							list 			=	   dao.isSeAssignedToGroupForUpdate(bean);
							if(list.size()!=0){
								request.setAttribute("message","This Service Entity Already Assigned to another Group");
								String desc =		util.getServiceDescFromID(Integer.parseInt(values[i]));
								request.setAttribute("LocationID",desc);
								request.setAttribute("SeToGroupAssignBean",null);	
								break;
							}//if end
						}//end for
					 }//end if values
				  }
				  if(list.size()==0) {	
					ArrayList oldList							=	dao.getGroupSeServiceEntityDetailsAudit(bean);
					
					 dao.delete(bean);
					 
					 if(values.length>0 && list.size()==0) {
						for(int i=0;i<values.length;i++) {
						    mst.setServiceEntityId(Integer.parseInt(values[i]));
						    bean.setMasterServiceEntityTbl(mst);
						    util.save(bean);						    
					    }
						ArrayList newList				=	dao.getGroupSeServiceEntityDetailsAudit(bean);
						AuditHeaderAssignmentTbl assign =   new AuditHeaderAssignmentTbl();						
						for(int j=0;j<oldList.size();j++) {								
							Integer oldValue		    =	(Integer)oldList.get(j);
														
							if(!newList.contains(oldValue)) {
								
								assign.setDocumentId(bean.getMasterGroupTbl().getGroupId());
								String groupDesc=util.getGroupDescFromID(bean.getMasterGroupTbl().getGroupId());
								assign.setDocumentDesc(groupDesc);
								assign.setColumnId(oldValue);
								String seName   = util.getServiceDescFromID(oldValue);
								assign.setColumnName(seName);
								assign.setAssigmentDesc("ServiceEntityName");
								util.save(assign);
							}								
						}
						request.setAttribute("message","Successfully update the Service Entity for group");
						String desc = util.getGroupDescFromID(bean.getMasterGroupTbl().getGroupId()) ;
						request.setAttribute("LocationID",desc);					
						request.setAttribute("SeToGroupAssignBean",null);
					}	
			    }
			   } else {
				   request.setAttribute("status","resubmit");
				   return mapping.findForward("reSubmit");
			   } 
			}catch(Exception e){request.setAttribute("message","Fail to update the Assignment Service Entity to group");}
			  return mapping.findForward("success");
		} 
	 
	 
}