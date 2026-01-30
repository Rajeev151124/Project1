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
import com.cgsl.neura.bean.MasterFyVariantTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPostingPeriodVariantTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.ServiceEntityFiscalPostingVariantTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class PostingPeriodVariantDBAction extends DispatchAction {
	PostingPeriodVariantDAO dao				=	new PostingPeriodVariantDAO();
	Utility   util 							=	Utility.getInstance();
	/**
	 * To Save PostingPeriodVariant
	 * @return Action Forward object.
	*/
	public ActionForward save(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterPostingPeriodVariantTbl bean 	= 	(MasterPostingPeriodVariantTbl) form;
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList list 					= 	null;
				list 							= 	dao.checkCodeAvailability(bean);
				if (list.size() == 0) {
					util.save(bean);
					request.setAttribute("status","Posting Period Variant created succesfully with ID : "+ bean.getPostingPeriodVariantCode());
				} else if (list.size() != 0) {
					request.setAttribute("status","Posting Period Variant code Already Exist");
				} else {
					request.setAttribute("status", "Failed to Create Posting Period Variant");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	/**
     * To Search PostingPeriodVariant
     * @return Action Forward object.
    */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterPostingPeriodVariantTbl> list	 =	new ArrayList<MasterPostingPeriodVariantTbl>();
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
			for(MasterPostingPeriodVariantTbl c : list){
				JsonArray row  =  new JsonArray();
				row.add(new JsonPrimitive(c.getPostingPeriodVariantId()));
				row.add(new JsonPrimitive(c.getPostingPeriodVariantCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getPostingPeriodVariantCodeDesc().toUpperCase()));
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
     * To Display PostingPeriodVariant Details.
     * @return Action Forward object.
     */
	 public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	 	
		 MasterPostingPeriodVariantTbl bean  =    (MasterPostingPeriodVariantTbl)form;
	    try {
	    	 bean                           =    dao.getPostingPeriodVariantDetails(bean);
	    	 request.setAttribute("buttonText","update");
			 request.setAttribute("postFormBean",bean);
	     }catch (Exception e) {
	    	 log.error(e);
		}
	    return mapping.findForward("display");
	 }	
	 /**
	  * To Reset the PostingPeriodVariant Details.
	  * @return Action Forward object.
	 */
	 public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	 /**
	  * To Update the PostingPeriodVariant Details.
	  * @return Action Forward object.
	 */
	 public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		 try {
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				 MasterPostingPeriodVariantTbl bean	=	(MasterPostingPeriodVariantTbl)form;
				 ArrayList oldList				    =	new ArrayList();
				 ArrayList newList				    =	new ArrayList();
				 String documentID				    =	bean.getPostingPeriodVariantCode();
				 Object[] objectbean					=	dao.getPostingPeriodVariantDetailsAudit(documentID)  ;
				 ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterPostingPeriodVariantTbl.class);
				 oldList 							= 	util.getValuesByTableName("MasterPostingPeriodVariantTbl",objectbean,hibernateMetadata);	
				 boolean isUpdate       				= 	util.update(bean);
				 if(isUpdate) {
					 Object[] bean1					=	dao.getPostingPeriodVariantDetailsAudit(documentID);
					 newList 						= 	util.getValuesByTableName("MasterPostingPeriodVariantTbl",bean1,hibernateMetadata);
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
						 util.updateAudit(audit,updateList,request,"master_posting_period_variant_tbl");	
					 }
						 request.setAttribute("status","Posting Period Variant updated successfully "+bean.getPostingPeriodVariantCode());
				 }
			 }else{
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			 }
		 }	catch (Exception e) {
			 log.error(e);
		 }
		 return mapping.findForward("success");		
	 }
	 /**
		 * To save MasterPostingPeriodVariantTbl and MasterServiceEntityTbl assignment details  
	     * @param code object .
	     * @return string.
	     */
		public ActionForward saveAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{ 
				TokenProcessor tp		=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					ServiceEntityFiscalPostingVariantTbl bean 			= 	(ServiceEntityFiscalPostingVariantTbl)form;
					MasterServiceEntityTbl serVo						=	 new MasterServiceEntityTbl();
					MasterPostingPeriodVariantTbl fyVo					=	 new MasterPostingPeriodVariantTbl();
					MasterLocationTbl loc								=	 new MasterLocationTbl();
					MasterFyVariantTbl fy								=	 new MasterFyVariantTbl(); 
					if(request.getParameter("serviceEntityID")!=null && ! request.getParameter("serviceEntityID").equals("")){
						serVo.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
						bean.setMasterServiceEntityTbl(serVo);
					}
					if(request.getParameter("locationId")!=null && ! request.getParameter("locationId").equals("")){
						loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
						bean.setMasterLocationTbl(loc);
					}
					if(request.getParameter("fiscalYearVariantId")!=null && ! request.getParameter("fiscalYearVariantId").equals("")){
						fy.setFyVariantId(Integer.parseInt(request.getParameter("fiscalYearVariantId")));
						bean.setMasterFyVariantTbl(fy);
					}
					boolean flag 										= 	dao.checkRecordAvailability(bean);
					if(!flag){
			       		String values 								=	request.getParameter("postingVariantID");
			       		fyVo.setPostingPeriodVariantId(Integer.parseInt(values));
			       		bean.setMasterPostingPeriodVariantTbl(fyVo);
			       		util.save(bean);
			       		request.setAttribute("Success","Successfully assigned posting period variant to company: ");
			       		String desc 								= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
			       		request.setAttribute("ServiceEntityID",desc);
			       		request.setAttribute("FVAssignBean",null);	 
			       	}else{
			       		request.setAttribute("Success","Posting period Variants Exist for this Company : ");
			       		String desc 									= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
			       		request.setAttribute("ServiceEntityID",desc);
			       		request.setAttribute("pVAssignBean",null);	 
			       	}
				}else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
			}catch(Exception e){
				log.error(e);
				request.setAttribute("Success","Fail to assign company");
			}
			return mapping.findForward("success");
		}
		/**
		 * To search MasterPostingPeriodVariantTbl based on MasterServiceEntityTbl  
	     * @param code object .
	     * @return string.
	     */
		public ActionForward searchAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{ 
				ServiceEntityFiscalPostingVariantTbl bean 					= 	(ServiceEntityFiscalPostingVariantTbl)form;
				MasterServiceEntityTbl serVo						=	 new MasterServiceEntityTbl();
				MasterLocationTbl loc								=	 new MasterLocationTbl();
				MasterFyVariantTbl fy								=	 new MasterFyVariantTbl();
				if(request.getParameter("serviceEntityID")!=null && ! request.getParameter("serviceEntityID").equals("")){
					serVo.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
					bean.setMasterServiceEntityTbl(serVo);
				}
				if(request.getParameter("locationId")!=null && ! request.getParameter("locationId").equals("")){
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("fiscalYearVariantId")!=null && ! request.getParameter("fiscalYearVariantId").equals("")){
					fy.setFyVariantId(Integer.parseInt(request.getParameter("fiscalYearVariantId")));
					bean.setMasterFyVariantTbl(fy);
				}
				bean												=	dao.searchAssign(bean);
				//String listOfParameters 							= 	dao.searchAssign(bean);
				if(bean!=null){
					request.setAttribute("pVAssignBean",bean);
					request.setAttribute("update", "update");
				}else{
					request.setAttribute("Success","There are no posting period variants assigned to company : ");
					String desc 									= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
					request.setAttribute("ServiceEntityID",desc);
				}
				
			}catch(Exception e){
				log.error(e);
			}
			return mapping.findForward("success");
		}
		/**
		 * To update MasterPostingPeriodVariantTbl and MasterServiceEntityTbl assignment details  
	     * @param code object .
	     * @return string.
	     */
		public ActionForward updateAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{ 
				TokenProcessor tp		=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					ServiceEntityFiscalPostingVariantTbl bean 			= 	(ServiceEntityFiscalPostingVariantTbl)form;
					MasterServiceEntityTbl serVo						=	 new MasterServiceEntityTbl();
					MasterPostingPeriodVariantTbl fyVo					=	 new MasterPostingPeriodVariantTbl();
					MasterLocationTbl loc								=	 new MasterLocationTbl();
					MasterFyVariantTbl fy								=	 new MasterFyVariantTbl(); 
					if(request.getParameter("serviceEntityID")!=null && ! request.getParameter("serviceEntityID").equals("")){
						serVo.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
						bean.setMasterServiceEntityTbl(serVo);
					}
					if(request.getParameter("locationId")!=null && ! request.getParameter("locationId").equals("")){
						loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
						bean.setMasterLocationTbl(loc);
					}
					if(request.getParameter("fiscalYearVariantId")!=null && ! request.getParameter("fiscalYearVariantId").equals("")){
						fy.setFyVariantId(Integer.parseInt(request.getParameter("fiscalYearVariantId")));
						bean.setMasterFyVariantTbl(fy);
					}
					String values 								=	request.getParameter("postingVariantID");
		       		fyVo.setPostingPeriodVariantId(Integer.parseInt(values));
		       		bean.setMasterPostingPeriodVariantTbl(fyVo);
					boolean flag										=	dao.checkPostingPeriodAvailabilityforUpdate(bean);
					if(!flag){
						ArrayList oldList									=	dao.getSeToFyDetailsAudit(bean);
						util.update(bean);
						ArrayList newList								=	dao.getSeToFyDetailsAudit(bean);
						AuditHeaderAssignmentTbl assign 				=   new AuditHeaderAssignmentTbl();						
						for(int j=0;j<oldList.size();j++) {								
							Integer oldValue		    				=	(Integer)oldList.get(j);
							if(!newList.contains(oldValue)) {
								assign.setDocumentId(bean.getMasterServiceEntityTbl().getServiceEntityId());
								String divName							=	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
								assign.setDocumentDesc(divName);
								//assign.setColumnId(oldValue);
								String deptName							=	util.getPpvNameFromppvId(oldValue);
								assign.setColumnName(deptName);
								assign.setAssigmentDesc("PostingPeriodVarientName");
								UserProfilesTbl user					=	null;
								HttpSession userSession					=	request.getSession(false);
								if(userSession.getAttribute("LoginUser")!=null) {
									user								=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
								}
								assign.setUserProfilesTbl(user);
								long serverTime 						= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 						= 	new Date(serverTime);
								assign.setGeneratedDate(resultdate);
								util.save(assign);
							}								
						}
						request.setAttribute("Success","Successfully updated the Posting period variant to company : ");
						String desc 									= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
						request.setAttribute("ServiceEntityID",desc);	 
						request.setAttribute("pVAssignBean",null);
					}else{
						request.setAttribute("Success","Posting Period Variant Already assigned to other Entity : ");
						request.setAttribute("pVAssignBean",bean);
					}
				}else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
			}catch(Exception e){
				request.setAttribute("Success","Fail to update the Assignment Posting period variant to company : ");
				log.error(e);
			}
			return mapping.findForward("success");
		}
		/**
		 * To reset ServiceEntityFiscalPostingVariantTbl details 
	     * @return .
	     */
		public ActionForward resetAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{ 
				request.setAttribute("pVAssignBean",null);
		   	}catch(Exception e){
		   		log.error(e);
		   	}
		   	return mapping.findForward("success");
		}
	
}