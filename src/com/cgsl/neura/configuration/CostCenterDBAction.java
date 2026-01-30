package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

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

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.CcGroupHierarchyAssignmentTbl;
import com.cgsl.neura.bean.CcHierarchyGroupAssignmentTbl;
import com.cgsl.neura.bean.CostCenterAssignmentTbl;
import com.cgsl.neura.bean.MasterControlAreaTbl;
import com.cgsl.neura.bean.MasterCostCenterGroupTbl;
import com.cgsl.neura.bean.MasterCostCenterHierarchyTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class CostCenterDBAction extends DispatchAction {
	CostCenterDAO dao     					=   new CostCenterDAO();
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	org.apache.log4j.Logger log				=	Logger.getLogger(CostCenterDBAction.class);
	
	/**
     * To Save Cost Center Hierarchy.
     * @return Action Forward object.
     */
	public ActionForward saveCostCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCostCenterHierarchyTbl bean	=  	(MasterCostCenterHierarchyTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterCostCenterHierarchyTbl> list	=  	dao.checkAvailableCostCenterHierarchy(bean);
			bean.setCostCenterHierarchyCode(bean.getCostCenterHierarchyCode().toUpperCase());
			bean.setCostCenterHierarchyDesc(bean.getCostCenterHierarchyDesc().toUpperCase());
			if(list.size() == 0) {
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Cost Center Hierarchy Created Successfully with Code : "+bean.getCostCenterHierarchyCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Cost Center Hierarchy Code/Description Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("failure");
	}
	
	/**
     * To Search Cost Center Hierarchy.
     * @return Action Forward object.
     */
	public ActionForward searchCostCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterCostCenterHierarchyTbl> list	=	new ArrayList<MasterCostCenterHierarchyTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCCH(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterCostCenterHierarchyTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getCostCenterHierarchyId()));
				row.add(new JsonPrimitive(c.getCostCenterHierarchyCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getCostCenterHierarchyDesc().toUpperCase()));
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
     * To Display Cost Center Hierarchy Details.
     * @return Action Forward object.
     */
	public ActionForward displayCostCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String costCenterHierarchyId		=	 request.getParameter("costCenterHierarchyId");
		if(costCenterHierarchyId != null && costCenterHierarchyId != "") {
			ArrayList<MasterCostCenterHierarchyTbl> list	=	dao.displayCostCenterHierarchy(Integer.parseInt(costCenterHierarchyId));
			Iterator<MasterCostCenterHierarchyTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterCostCenterHierarchyTbl vo	=	(MasterCostCenterHierarchyTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
     * To Update the Cost Center Hierarchy.
     * @return Action Forward object.
     */
	public ActionForward updateCostCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCostCenterHierarchyTbl bean	=	(MasterCostCenterHierarchyTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterCostCenterHierarchyTbl> list	=  	dao.checkAvailableCostCenterHierarchy(bean);
			ArrayList oldList					=	new ArrayList();
			HttpSession	session					=	request.getSession(false);
			ArrayList newList					=	new ArrayList();
			String documentId					=	bean.getCostCenterHierarchyCode();	
			bean.setCostCenterHierarchyCode(bean.getCostCenterHierarchyCode().toUpperCase());
			bean.setCostCenterHierarchyDesc(bean.getCostCenterHierarchyDesc().toUpperCase());
			if(list.size() == 0) {
			    Object[] obj					=	dao.getCostCenterHierarchyDetailsAudit(documentId);
			    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterCostCenterHierarchyTbl.class);
			    oldList 						= 	util.getValuesByTableName("MasterCostCenterHierarchyTbl",obj,hibernateMetadata);		
			    boolean isUpdate       			= 	util.update(bean);
			    if(isUpdate) {
			    	Object[] obj1				=	dao.getCostCenterHierarchyDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("MasterCostCenterHierarchyTbl",obj1,hibernateMetadata);
			    	ArrayList updateList		=	new ArrayList();			
					int length					=	0;
					if(oldList.size() >= newList.size()) {
						length					=	oldList.size();
					} if(oldList.size() < newList.size()) {
						length					=	newList.size();
					}
					AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList	=	(ArrayList) oldList.get(j);
						ArrayList newtableList	=	(ArrayList) newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(documentId);
							UserProfilesTbl user=	null;
							if(session.getAttribute("LoginUser") != null) {
								user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							}
							audit.setUserProfilesTbl(user);
							long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
							Date resultDate 	= 	new Date(serverTime);
							audit.setGeneratedDate(resultDate);	
							if(oldtableList.get(0).equals(newtableList.get(0))) {						
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";	 
									updateList.add(detailDesc);
								}
							} else {						
								String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
								updateList.add(detailDesc);
							}
						}
					}
					if(updateList.size() > 0) {
						util.updateAudit(audit,updateList,request,"master_cost_center_hierarchy_tbl");
					}
					request.setAttribute("status","Cost Center Hierarchy Updated succesfully with Code : "+bean.getCostCenterHierarchyCode());	
			    }
			}else {
				request.setAttribute("status","Cost Center Hierarchy Description Already Exist");
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("failure");
			}   
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Reset the Cost Center Details.
     * @return Action Forward object.
     */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		return mapping.findForward("success");
	}
	
	// Cost Center Hierarchy to Group Assignment Methods
	
	/**
     * To Save Cost Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward saveCchToGroupAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			CcHierarchyGroupAssignmentTbl bean 	= 	(CcHierarchyGroupAssignmentTbl) form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCostCenterHierarchyTbl cch 	=	new MasterCostCenterHierarchyTbl();
				MasterGroupTbl grp 				= 	new MasterGroupTbl();
				if(request.getParameter("groupId") != null && request.getParameter("groupId") != "") {
					grp.setGroupId(Integer.parseInt(request.getParameter("groupId")));
					bean.setMasterGroupTbl(grp);
				}
				String values[] 				=	request.getParameterValues("costCenterHierarchyId");			
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						cch.setCostCenterHierarchyId(Integer.parseInt(values[i]));
				   		bean.setMasterCostCenterHierarchyTbl(cch);
				   		util.save(bean);
					}
					request.setAttribute("status","Cost Center Hierarchy Assigned to Group Sucessfully");	
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Failed to assign Cost Center Hierarchies");	
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Search Cost Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchCchToGroupAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			CcHierarchyGroupAssignmentTbl bean  = 	(CcHierarchyGroupAssignmentTbl) form;
			MasterGroupTbl grp 				= 	new MasterGroupTbl();
			if(request.getParameter("groupId") != null && request.getParameter("groupId") != "") {
				grp.setGroupId(Integer.parseInt(request.getParameter("groupId")));
				bean.setMasterGroupTbl(grp);
			}
			String listOfCchs 				=	dao.searchCchToGroupAssign(bean);
			if(!listOfCchs.equals("")) {
				request.setAttribute("listOfCchs",listOfCchs);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Cost Center Hierarchies are not Assigned for this Group");	
			}
			request.setAttribute("formBean",bean);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Update Cost Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward updateCchToGroupAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			CcHierarchyGroupAssignmentTbl bean	=	(CcHierarchyGroupAssignmentTbl) form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterGroupTbl grp 				= 	new MasterGroupTbl();
				MasterCostCenterHierarchyTbl cch 			=	new MasterCostCenterHierarchyTbl();
				if(request.getParameter("groupId") != null && request.getParameter("groupId") != "") {
					grp.setGroupId(Integer.parseInt(request.getParameter("groupId")));
					bean.setMasterGroupTbl(grp);
				}
				String values[] 				= 	request.getParameterValues("costCenterHierarchyId");
				dao.deleteCchToGroupAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							cch.setCostCenterHierarchyId(Integer.parseInt(values[i]));
					   		bean.setMasterCostCenterHierarchyTbl(cch);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Cost Center Hierarchies to Group");
				request.setAttribute("formBean",bean);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Cost Center Hierarchies");
		}
		return mapping.findForward("success");
	}
	
	// Cost Center Group
	
	/**
     * To Save Cost Center Group.
     * @return Action Forward object.
     */
	public ActionForward saveCostCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCostCenterGroupTbl bean		=  	(MasterCostCenterGroupTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				bean.setCostCenterGroupId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				boolean flag 			    = 	dao.checkAvailableCostCenterGroup(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","cost center Group created successfully with Code : "+bean.getCostCenterGroupCode());
					}else{
						request.setAttribute("status","Failed To Create cost center Groupe");
					}
				 }else{
					request.setAttribute("status","Unit Of Measure Code/Description Already Exist");
				 }	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	
	/**
     * To Search Cost Center Group.
     * @return Action Forward object.
     */
	public ActionForward searchCostCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterCostCenterGroupTbl> list	=	new ArrayList<MasterCostCenterGroupTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCCG(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterCostCenterGroupTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getCostCenterGroupId()));
				if(c.getCostCenterGroupCode()!=null){
					row.add(new JsonPrimitive(c.getCostCenterGroupCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getCostCenterGroupDesc()!=null){
					row.add(new JsonPrimitive(c.getCostCenterGroupDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(c.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(c.getUpdatedBy()));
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
     * To Display Cost Center Group Details.
     * @return Action Forward object.
     */
	public ActionForward displayCostCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String costCenterGroupId			=	 request.getParameter("costCenterGroupId");
		if(costCenterGroupId != null && costCenterGroupId != "") {
			ArrayList<MasterCostCenterGroupTbl> list	=	dao.displayCostCenterGroup(Integer.parseInt(costCenterGroupId));
			Iterator<MasterCostCenterGroupTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterCostCenterGroupTbl vo	=	(MasterCostCenterGroupTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
     * To Update the Cost Center Group.
     * @return Action Forward object.
     */
	public ActionForward updateCostCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCostCenterGroupTbl bean		=	(MasterCostCenterGroupTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("uomSpId") != null && !request.getParameter("uomSpId").equals("")) {
					bean.setCostCenterGroupId(Integer.parseInt(request.getParameter("uomSpId")));
				}
				boolean flag	=  	dao.checkAvailableCostCenterGroup(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","cost center group Updated Successfully With cost center groupcode: "+bean.getCostCenterGroupCode());
					}else{
						request.setAttribute("status","cost center group Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","cost center group Already Exist");
				} 
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			     }
		}catch(Exception e){
             util.printStackTraceMessage(e);
             log.error(e);
		}
		return mapping.findForward("success");
}
	
	// Cost Center Group to Cost Center Hierarchy Assignment Methods
	
	/**
     * To Save Cost Center Group to Cost Center Hierarchy Assignment.
     * @return Action Forward object.
     */
	public ActionForward saveCcgToCchAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		boolean flag						=	false;
		try { 
			CcGroupHierarchyAssignmentTbl bean 	= 	(CcGroupHierarchyAssignmentTbl) form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCostCenterGroupTbl ccg		=	new MasterCostCenterGroupTbl();
				MasterCostCenterHierarchyTbl cch 	=	new MasterCostCenterHierarchyTbl();
				if(request.getParameter("costCenterHierarchyId") != null && request.getParameter("costCenterHierarchyId") != "") {
					cch.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
					bean.setMasterCostCenterHierarchyTbl(cch);
				}
				String values[] 				=	request.getParameterValues("costCenterGroupId");			
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						ccg.setCostCenterGroupId(Integer.parseInt(values[i]));
						bean.setMasterCostCenterGroupTbl(ccg);
						flag					=	dao.isCcgAssignedToCch(bean);
						if(flag) {
							request.setAttribute("status","Cost Center Group Already Assigned To Cost Center Hierarchy");							
							request.setAttribute("formBean",bean);	
							return mapping.findForward("success");
						}
					}
				}			
				if(values.length > 0 && flag == false) {
					for(int i=0;i<values.length;i++) {
						ccg.setCostCenterGroupId(Integer.parseInt(values[i]));
						bean.setMasterCostCenterGroupTbl(ccg);
						util.save(bean);
					}
					request.setAttribute("status","Cost Center Group Assigned to Cost Center Hierarchy Sucessfully");	
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Cost Center Groups");	
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Search Cost Center Group to Cost Center Hierarchy Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchCcgToCchAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			CcGroupHierarchyAssignmentTbl bean  = 	(CcGroupHierarchyAssignmentTbl) form;
			MasterCostCenterHierarchyTbl cch 	=	new MasterCostCenterHierarchyTbl();
			if(request.getParameter("costCenterHierarchyId") != null && request.getParameter("costCenterHierarchyId") != "") {
				cch.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
				bean.setMasterCostCenterHierarchyTbl(cch);
			}
			String listOfCcgs 				=	dao.searchCcgToCchAssign(bean);
			if(!listOfCcgs.equals("")) {
				request.setAttribute("listOfCcgs",listOfCcgs);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Cost Center Groups are not Assigned for this Cost Center Hierarchy");	
			}
			request.setAttribute("formBean",bean);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Update Cost Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward updateCcgToCchAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			CcGroupHierarchyAssignmentTbl bean	=	(CcGroupHierarchyAssignmentTbl) form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCostCenterGroupTbl ccg		=	new MasterCostCenterGroupTbl();
				MasterCostCenterHierarchyTbl cch 	=	new MasterCostCenterHierarchyTbl();
				if(request.getParameter("costCenterHierarchyId") != null && request.getParameter("costCenterHierarchyId") != "") {
					cch.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
					bean.setMasterCostCenterHierarchyTbl(cch);
				}
				String values[] 				= 	request.getParameterValues("costCenterGroupId");
				dao.deleteCcgToCchAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							ccg.setCostCenterGroupId(Integer.parseInt(values[i]));
							bean.setMasterCostCenterGroupTbl(ccg);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Cost Center Groups to Cost Center Hierarchies");
				request.setAttribute("formBean",bean);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Cost Center Groups");
		}
		return mapping.findForward("success");
	}
	
	//Cost Center Methods
	
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward saveCostCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCostCenterTbl bean			=  	(MasterCostCenterTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterControlAreaTbl con			=	new MasterControlAreaTbl();
			MasterCostCenterHierarchyTbl costCh	=	new MasterCostCenterHierarchyTbl();
			MasterProfitCenterTbl profit		=	new MasterProfitCenterTbl();
			MasterCurrencyTbl curr				=	new MasterCurrencyTbl();
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			if(request.getParameter("controlAreaID")!=null && !request.getParameter("controlAreaID").equals("")){
				con.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaID")));
				bean.setMasterControlAreaTbl(con);
			}
			if(request.getParameter("costCenterHierarchyId")!=null && !request.getParameter("costCenterHierarchyId").equals("")){
				costCh.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
				bean.setMasterCostCenterHierarchyTbl(costCh);
			}
			if(request.getParameter("profitCenterId")!=null && !request.getParameter("profitCenterId").equals("")){
				profit.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenterId")));
				bean.setMasterProfitCenterTbl(profit);
			}
			if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
				curr.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
				bean.setMasterCurrencyTbl(curr);
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				bean.setValidFrom(sdf.parse(request.getParameter("fromDate")));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				bean.setValidTo(sdf.parse(request.getParameter("toDate")));
			}
			ArrayList<MasterCostCenterTbl> list	=  	dao.checkAvailableCostCenter(bean);
			if(list.size() == 0) {
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Cost Center Created Successfully with Code : "+bean.getCostCenterCode());
					return mapping.findForward("success");
				}else{
					request.setAttribute("status","Cost Center Creation failed with Code : "+bean.getCostCenterCode());
					request.setAttribute("formBean", bean);
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Cost Center Code/Description Already Exist");
				request.setAttribute("formBean", bean);
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return Cost Center object
	 * @throws Exception
	 */
	public ActionForward displayCostCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String costCenterId			=	 request.getParameter("costCenterId");
		if(costCenterId != null && costCenterId != "") {
			MasterCostCenterTbl cost	=	dao.displayCostCenter(Integer.parseInt(costCenterId));
			request.setAttribute("formBean", cost);
			request.setAttribute("buttonText","update");
		}
		return mapping.findForward("display");
	}
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateCostCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCostCenterTbl bean			=  	(MasterCostCenterTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterControlAreaTbl con			=	new MasterControlAreaTbl();
			MasterCostCenterHierarchyTbl costCh	=	new MasterCostCenterHierarchyTbl();
			MasterProfitCenterTbl profit		=	new MasterProfitCenterTbl();
			MasterCurrencyTbl curr				=	new MasterCurrencyTbl();
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			if(request.getParameter("controlAreaID")!=null && !request.getParameter("controlAreaID").equals("")){
				con.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaID")));
				bean.setMasterControlAreaTbl(con);
			}
			if(request.getParameter("costCenterHierarchyId")!=null && !request.getParameter("costCenterHierarchyId").equals("")){
				costCh.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
				bean.setMasterCostCenterHierarchyTbl(costCh);
			}
			if(request.getParameter("profitCenterId")!=null && !request.getParameter("profitCenterId").equals("")){
				profit.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenterId")));
				bean.setMasterProfitCenterTbl(profit);
			}
			if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
				curr.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
				bean.setMasterCurrencyTbl(curr);
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				bean.setValidFrom(sdf.parse(request.getParameter("fromDate")));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				bean.setValidTo(sdf.parse(request.getParameter("toDate")));
			}
			ArrayList<MasterCostCenterTbl> list	=  	dao.checkAvailableCostCenter(bean);
			if(list.size() == 0) {
				boolean updateFlag				=	util.update(bean);
				if(updateFlag) {
					request.setAttribute("status","Cost Center updated Successfully with Code : "+bean.getCostCenterCode());
					return mapping.findForward("success");
				}else{
					request.setAttribute("status","Cost Center updation failed with Code : "+bean.getCostCenterCode());
					request.setAttribute("formBean", bean);
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Cost Center Code/Description Already Exist");
				request.setAttribute("formBean", bean);
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	// Cost Center to Cost Center Group Assignment
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveCostCenterAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 		
			CostCenterAssignmentTbl cca = (CostCenterAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCostCenterHierarchyTbl costHie=new MasterCostCenterHierarchyTbl();
				MasterCostCenterGroupTbl costGr=new MasterCostCenterGroupTbl();
				MasterServiceEntityTbl ser=new MasterServiceEntityTbl();
				MasterLocationTbl loc= new MasterLocationTbl();
				if(request.getParameter("costCenterHeirarchyId")!=null && request.getParameter("costCenterHeirarchyId")!=""){
					costHie.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHeirarchyId")));
					cca.setMasterCostCenterHierarchyTbl(costHie);
				}
				if(request.getParameter("costCenterGroupId")!=null && request.getParameter("costCenterGroupId")!=""){
					costGr.setCostCenterGroupId(Integer.parseInt(request.getParameter("costCenterGroupId")));
					String ccgDesc = util.getCostCenterGroupNameFromCostCenterGroupId(costGr.getCostCenterGroupId());
					costGr.setCostCenterGroupDesc(ccgDesc);
					cca.setMasterCostCenterGroupTbl(costGr);
				}
				if(request.getParameter("serviceEntity")!=null && request.getParameter("serviceEntity")!=""){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					cca.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("location")!=null && request.getParameter("location")!=""){
					loc.setLocationId(Integer.parseInt(request.getParameter("location")));
					String locDesc=util.getLocationNameFromLocationId(loc.getLocationId());
					loc.setLocationDesc(locDesc);
					cca.setMasterLocationTbl(loc);
				}	
				boolean flag = dao.checkRecordAvailabilityForCostCenterAssignment(cca);
			    if(!flag){
					String values[] =request.getParameterValues("costCenterId");
					if(values.length>0){
				    	for(int i=0;i<values.length;i++){
				    		MasterCostCenterTbl pro=new MasterCostCenterTbl();
				    		pro.setCostCenterId(Integer.parseInt(values[i]));
				    		cca.setMasterCostCenterTbl(pro);
							util.save(cca);
						}
						request.setAttribute("status","Successfully Assigned Cost Center to Cost Center Group");
						String desc = util.getCostCenterGroupNameFromCostCenterGroupId(cca.getMasterCostCenterGroupTbl().getCostCenterGroupId());
						request.setAttribute("LocationID",desc);
						request.setAttribute("CostCenterAssignBean",null);	 
					}
			   	}else{
					request.setAttribute("status","Alterady Cost Center assigned to Cost Center Group");
					String desc = util.getCostCenterGroupNameFromCostCenterGroupId(cca.getMasterCostCenterGroupTbl().getCostCenterGroupId());
					request.setAttribute("LocationID",desc);
					request.setAttribute("CostCenterAssignBean",cca);	 
			   	}	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){request.setAttribute("Success","Failed to assign Cost Center to Cost Center Group");}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchCostCenterToCcGroupgAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			CostCenterAssignmentTbl cca = (CostCenterAssignmentTbl)form;
			MasterCostCenterHierarchyTbl costHie=new MasterCostCenterHierarchyTbl();
			MasterCostCenterGroupTbl costGr=new MasterCostCenterGroupTbl();
			MasterServiceEntityTbl ser=new MasterServiceEntityTbl();
			MasterLocationTbl loc= new MasterLocationTbl();
			if(request.getParameter("costCenterHeirarchyId")!=null && request.getParameter("costCenterHeirarchyId")!=""){
				costHie.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHeirarchyId")));
				cca.setMasterCostCenterHierarchyTbl(costHie);
			}
			if(request.getParameter("costCenterGroupId")!=null && request.getParameter("costCenterGroupId")!=""){
				costGr.setCostCenterGroupId(Integer.parseInt(request.getParameter("costCenterGroupId")));
				String ccgDesc = util.getCostCenterGroupNameFromCostCenterGroupId(costGr.getCostCenterGroupId());
				costGr.setCostCenterGroupDesc(ccgDesc);
				cca.setMasterCostCenterGroupTbl(costGr);
			}
			if(request.getParameter("serviceEntity")!=null && request.getParameter("serviceEntity")!=""){
				ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				cca.setMasterServiceEntityTbl(ser);
			}
			if(request.getParameter("location")!=null && request.getParameter("location")!=""){
				loc.setLocationId(Integer.parseInt(request.getParameter("location")));
				String locDesc=util.getLocationNameFromLocationId(loc.getLocationId());
				loc.setLocationDesc(locDesc);
				cca.setMasterLocationTbl(loc);
			}	
			String listOfPcs 				=	dao.searchCostCenterToCcGroupgAssign(cca);
			if(!listOfPcs.equals("")) {
				request.setAttribute("ListOfCostCenters",listOfPcs);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Cost Center are not Assigned for this Cost Center Group");	
			}
			request.setAttribute("CostCenterAssignBean",cca);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateCostCenterAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			CostCenterAssignmentTbl cca = (CostCenterAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCostCenterHierarchyTbl costHie=new MasterCostCenterHierarchyTbl();
				MasterCostCenterGroupTbl costGr=new MasterCostCenterGroupTbl();
				MasterServiceEntityTbl ser=new MasterServiceEntityTbl();
				MasterLocationTbl loc= new MasterLocationTbl();
				if(request.getParameter("costCenterHeirarchyId")!=null && request.getParameter("costCenterHeirarchyId")!=""){
					costHie.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHeirarchyId")));
					cca.setMasterCostCenterHierarchyTbl(costHie);
				}
				if(request.getParameter("costCenterGroupId")!=null && request.getParameter("costCenterGroupId")!=""){
					costGr.setCostCenterGroupId(Integer.parseInt(request.getParameter("costCenterGroupId")));
					String ccgDesc = util.getCostCenterGroupNameFromCostCenterGroupId(costGr.getCostCenterGroupId());
					costGr.setCostCenterGroupDesc(ccgDesc);
					cca.setMasterCostCenterGroupTbl(costGr);
				}
				if(request.getParameter("serviceEntity")!=null && request.getParameter("serviceEntity")!=""){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					cca.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("location")!=null && request.getParameter("location")!=""){
					loc.setLocationId(Integer.parseInt(request.getParameter("location")));
					String locDesc=util.getLocationNameFromLocationId(loc.getLocationId());
					loc.setLocationDesc(locDesc);
					cca.setMasterLocationTbl(loc);
				}
				boolean flag=dao.deleteCostCenterAssign(cca);
				if(flag){
					String values[] =request.getParameterValues("costCenterId");
					if(values.length>0){
				    	for(int i=0;i<values.length;i++){
				    		MasterCostCenterTbl pro=new MasterCostCenterTbl();
				    		pro.setCostCenterId(Integer.parseInt(values[i]));
				    		cca.setMasterCostCenterTbl(pro);
							util.save(cca);
						}
						request.setAttribute("status","Successfully Updated Cost Center to Cost Center Group");
						String desc = util.getCostCenterGroupNameFromCostCenterGroupId(cca.getMasterCostCenterGroupTbl().getCostCenterGroupId());
						request.setAttribute("LocationID",desc);
						request.setAttribute("CostCenterAssignBean",null);	 
					}else{
						request.setAttribute("status","Successfully Updated Cost Center to Cost Center Group");
					}
				}else{
					request.setAttribute("status","Failed to update");
					request.setAttribute("CostCenterAssignBean",cca);
				}
				
				request.setAttribute("CostCenterAssignBean",null);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward searchCostCenter1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterCostCenterTbl> list	=	new ArrayList<MasterCostCenterTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCC1(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterCostCenterTbl p : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(p.getCostCenterId()));
				row.add(new JsonPrimitive(p.getCostCenterCode().toUpperCase()));
				row.add(new JsonPrimitive(p.getCostCenterShortDesc().toUpperCase()));
				//row.add(new JsonPrimitive(p.getMasterControlAreaTbl().getControlAreaDesc()));
				//row.add(new JsonPrimitive(p.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyDesc()));
				//row.add(new JsonPrimitive(p.getMasterProfitCenterTbl().getProfitCenterShortDesc()));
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
}