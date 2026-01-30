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

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderAssignmentTbl;
import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterCompanyFyAssgnmtTbl;
import com.cgsl.neura.bean.MasterFyVariantTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * @author Anil Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class FiscalVariantDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(FiscalVariantDBAction.class);
	FiscalVariantDAO dao =  new FiscalVariantDAO();
	Utility util		 = 	Utility.getInstance();
	/**
	 * To save MasterFyVariantTbl details 
     * @param code object .
     * @return string.
     */
	public ActionForward fvSave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterFyVariantTbl fvvo   							= 	(MasterFyVariantTbl)form;	
				String fromMonth									=   request.getParameter("fromMonth");
				String toMonth 										=   request.getParameter("toMonth");
				String variantDesc									=	fromMonth+"-"+toMonth;
				fvvo.setFyVariantDesc(variantDesc);
				ArrayList list           							= 	dao.checkAvailableFV(fvvo.getFyVariantCode());
				if(list.size() == 0){
					boolean insert     								= 	util.save(fvvo);
					if(insert) {
						String id 									= 	fvvo.getFyVariantCode();					
						request.setAttribute("Status","Fiscal Variant Created Successfully ");
						request.setAttribute("id",id);
					}
				}else {
					request.setAttribute("Status","Record already exist.");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	/**
	 * To reset MasterFyVariantTbl details 
     * @return .
     */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception{
		
		try{
			request.setAttribute("ccList",null);
			request.setAttribute("ccform",null);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * To search MasterFyVariantTbl details 
     * @return list.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		 Collection<MasterFyVariantTbl> list	 =	new ArrayList<MasterFyVariantTbl>();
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
				for(MasterFyVariantTbl c : list){
					JsonArray row  =  new JsonArray();
					row.add(new JsonPrimitive(c.getFyVariantId()));
					row.add(new JsonPrimitive(c.getFyVariantCode().toUpperCase()));
					row.add(new JsonPrimitive(c.getFyVariantDesc().toUpperCase()));
					row.add(new JsonPrimitive(c.getNoOfPostingPeriods()));
					row.add(new JsonPrimitive(c.getNoOfSpecialPeriods()));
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
	 * To display MasterFyVariantTbl details by sending FyId 
     * @param code integer .
     * @return string.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterFyVariantTbl ffvo								=	(MasterFyVariantTbl)form;
			ffvo												=	dao.getFVDetails(ffvo);		
			request.setAttribute("ccform", ffvo);
			request.setAttribute("buttonText",new String("update"));
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * To update MasterFyVariantTbl details  
     * @param code object .
     * @return string.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterFyVariantTbl ffvo								=	(MasterFyVariantTbl)form;		
				HttpSession	session									=	request.getSession(false);
				String fromMonth									=   request.getParameter("fromMonth");
				String toMonth 										=   request.getParameter("toMonth");
				String variantDesc									=	fromMonth+"-"+toMonth;
				ffvo.setFyVariantDesc(variantDesc);
				ArrayList oldList									=	new ArrayList();
				ArrayList newList									=	new ArrayList();
				String documentID									=	ffvo.getFyVariantCode();
				Object[] obj										=	dao.getFyVarientDetailsAudit(documentID);
			    ClassMetadata hibernateMetadata						= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterFyVariantTbl.class);
			    oldList 											= 	util.getValuesByTableName("MasterFyVariantTbl",obj,hibernateMetadata);		
			    boolean flag2 										=	util.update(ffvo);
				if(flag2){
					Object[] obj1									=	dao.getFyVarientDetailsAudit(documentID);
			    	newList 										= 	util.getValuesByTableName("MasterFyVariantTbl",obj1,hibernateMetadata);
			    	ArrayList updateList							=	new ArrayList();			
					int length										=	0;
					if(oldList.size()>=newList.size()) {
						length										=	oldList.size();
					}if(oldList.size()<newList.size()) {
						length										=	newList.size();
					}
					AuditHeaderConfigTbl audit 						=	new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList						=	(ArrayList)oldList.get(j);
						ArrayList newtableList						=	(ArrayList)newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(documentID);
							UserProfilesTbl user					=	null;
							if(session.getAttribute("LoginUser")!=null){
								user								=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							}
							audit.setUserProfilesTbl(user);
							long serverTime 						= 	System.currentTimeMillis(); // Get current server time.
							Date resultdate 						= 	new Date(serverTime);
							audit.setGeneratedDate(resultdate);	
							if(oldtableList.get(0).equals(newtableList.get(0))) {						
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]				=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc				=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
									updateList.add(detailDesc);
								}
							}else {						
								String detailDesc					=	(oldtableList.get(k)).toString()+"#delete#";	 
								updateList.add(detailDesc);
							}
						}
					}
					if(updateList.size()>0) {
						util.updateAudit(audit,updateList,request,"master_fy_variant_tbl");
					}
					request.setAttribute("Status","Fiscal Variant Updated Successfully ");
					request.setAttribute("id",ffvo.getFyVariantCode());
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * To save MasterFyVariantTbl and MasterServiceEntityTbl assignment details  
     * @param code object .
     * @return string.
     */
	public ActionForward saveAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCompanyFyAssgnmtTbl bean 						= 	(MasterCompanyFyAssgnmtTbl)form;
				MasterServiceEntityTbl serVo						=	 new MasterServiceEntityTbl();
				MasterFyVariantTbl fyVo								=	 new MasterFyVariantTbl();
				if(request.getParameter("serviceEntityID")!=null && ! request.getParameter("serviceEntityID").equals("")){
					serVo.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
					bean.setMasterServiceEntityTbl(serVo);
				}
				boolean flag 										= 	dao.checkRecordAvailability(bean);
				if(!flag){
					String values[] 								=	request.getParameterValues("fiscalVariantID");
					if(values.length>0){
						for(int i=0;i<values.length;i++){
							fyVo.setFyVariantId(Integer.parseInt(values[i]));
		       				bean.setMasterFyVariantTbl(fyVo);
		       				util.save(bean);
		       			}
		       			request.setAttribute("Success","Successfully assigned fiscal year variant to company: ");
		       			String desc 								= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
		       			request.setAttribute("ServiceEntityID",desc);
		       			request.setAttribute("FVAssignBean",null);	 
					}
				}else{
					request.setAttribute("Success","Fiscal Year Variants Exist for this Company : ");
		       		String desc 									= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
		       		request.setAttribute("ServiceEntityID",desc);
		       		request.setAttribute("FVAssignBean",null);	 
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			request.setAttribute("Success","Fail to assign company");
		}
		return mapping.findForward("success");
	}
	/**
	 * To search MasterFyVariantTbl based on MasterServiceEntityTbl  
     * @param code object .
     * @return string.
     */
	public ActionForward searchAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			MasterCompanyFyAssgnmtTbl bean 						= 	(MasterCompanyFyAssgnmtTbl)form;
			MasterServiceEntityTbl serVo						=	 new MasterServiceEntityTbl();
			if(request.getParameter("serviceEntityID")!=null && ! request.getParameter("serviceEntityID").equals("")){
				serVo.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
				bean.setMasterServiceEntityTbl(serVo);
			}
			String listOfParameters 							= 	dao.searchAssign(bean);
			if(!listOfParameters.equals("")){
				request.setAttribute("listOfParameters",listOfParameters);
				request.setAttribute("update", "update");
			}else{
				request.setAttribute("Success","There are no fiscal year variants assigned to company : ");
				String desc 									= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
				request.setAttribute("ServiceEntityID",desc);
			}
			request.setAttribute("FVAssignBean",bean);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * To update MasterFyVariantTbl and MasterServiceEntityTbl assignment details  
     * @param code object .
     * @return string.
     */
	public ActionForward updateAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCompanyFyAssgnmtTbl bean 						= 	(MasterCompanyFyAssgnmtTbl)form;
				MasterServiceEntityTbl serVo						=	 new MasterServiceEntityTbl();
				MasterFyVariantTbl fyVo								=	 new MasterFyVariantTbl();
				if(request.getParameter("serviceEntityID")!=null && ! request.getParameter("serviceEntityID").equals("")){
					serVo.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
					bean.setMasterServiceEntityTbl(serVo);
				}
				ArrayList oldList									=	dao.getSeToFyDetailsAudit(bean);
				dao.delete(bean);
				String values[] 									=	request.getParameterValues("fiscalVariantID");
				if(values.length>0){
					for(int i=0;i<values.length;i++){
						fyVo.setFyVariantId(Integer.parseInt(values[i]));
						bean.setMasterFyVariantTbl(fyVo);
						util.save(bean);
		    		}
					ArrayList newList								=	dao.getSeToFyDetailsAudit(bean);
					AuditHeaderAssignmentTbl assign 				=   new AuditHeaderAssignmentTbl();						
					for(int j=0;j<oldList.size();j++) {								
						Integer oldValue		    				=	(Integer)oldList.get(j);
						if(!newList.contains(oldValue)) {
							assign.setDocumentId(bean.getMasterServiceEntityTbl().getServiceEntityId());
							String divName							=	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
							assign.setDocumentDesc(divName);
							String deptName							=	util.getFyNameFromFyId(oldValue);
							assign.setColumnName(deptName);
							assign.setAssigmentDesc("FiscalVarientName");
							UserProfilesTbl user					=	null;
							HttpSession userSession					=	request.getSession(false);
							if(userSession.getAttribute("LoginUser")!=null){
								user								=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
							assign.setUserProfilesTbl(user);
							long serverTime 						= 	System.currentTimeMillis(); // Get current server time.
							Date resultdate 						= 	new Date(serverTime);
							assign.setGeneratedDate(resultdate);
							util.save(assign);
						}								
					}
					request.setAttribute("Success","Successfully updated the fiscal year variant to company : ");
					String desc 									= 	util.getServiceDescFromID(bean.getMasterServiceEntityTbl().getServiceEntityId());
					request.setAttribute("ServiceEntityID",desc);	 
				}
				request.setAttribute("FVAssignBean",null);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			request.setAttribute("Success","Fail to update the Assignment fiscal year variant to company : ");
		}
	   	return mapping.findForward("success");
	}
	/**
	 * To reset MasterCompanyFyAssgnmtTbl details 
     * @return .
     */
	public ActionForward resetAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			request.setAttribute("FVAssignBean",null);
	   	}catch(Exception e){
	   		log.error(e);
	   	}
	   	return mapping.findForward("success");
	}
}
