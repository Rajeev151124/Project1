package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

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
import com.cgsl.neura.bean.MasterControlAreaTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterProfitCenterGroupTbl;
import com.cgsl.neura.bean.MasterProfitCenterHierarchyTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.ProfitCenterAssignmentTbl;
import com.cgsl.neura.bean.ProfitCenterGroupAssignmentTbl;
import com.cgsl.neura.bean.ProfitCenterHierarchyAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class ProfitCenterDBAction extends DispatchAction {
	ProfitCenterDAO dao     				=   new ProfitCenterDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(ProfitCenterDBAction.class);
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	
	/**
     * To Save Profit Center Hierarchy.
     * @return Action Forward object.
     */
	public ActionForward saveProfitCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterProfitCenterHierarchyTbl bean	=	(MasterProfitCenterHierarchyTbl)form;
				bean.setProfitCenterHierarchyId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				boolean flag 			    = 	dao.checkAvailableProfitCenterHierarchy(bean);
				if(flag) {
					bean.setProfitCenterHierarchyCode(bean.getProfitCenterHierarchyCode().toUpperCase());
					bean.setProfitCenterHierarchyDesc(bean.getProfitCenterHierarchyDesc().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Profit Center Hierarchy Created Successfullywith Code : "+bean.getProfitCenterHierarchyCode());
					}else{
						request.setAttribute("status","Failed To Profit Center Hierarchy");
					}
				 }else{
					request.setAttribute("status","Profit Center Hierarchy Code/Description Already Exist");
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
     * To Search Profit Center Hierarchy.
     * @return Action Forward object.
     */
	public ActionForward searchProfitCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterProfitCenterHierarchyTbl> list	 =	new ArrayList<MasterProfitCenterHierarchyTbl>();
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPCH(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		List<MasterProfitCenterHierarchyTbl> profitCenterHierarchys	= 	new LinkedList<MasterProfitCenterHierarchyTbl>();
		for(MasterProfitCenterHierarchyTbl p : list) {
			if(	p.getProfitCenterHierarchyCode().toLowerCase().contains(param.sSearch.toUpperCase())
				||	p.getProfitCenterHierarchyDesc().toLowerCase().contains(param.sSearch.toUpperCase())) {
				profitCenterHierarchys.add(p); // add Profit Center Hierarchies that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	profitCenterHierarchys.size(); // number of profitCenterHierarchys that match search criterion should be returned
		final int sortColumnIndex 			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(profitCenterHierarchys, new Comparator<MasterProfitCenterHierarchyTbl>() {
			//@Override
			public int compare(MasterProfitCenterHierarchyTbl p1, MasterProfitCenterHierarchyTbl p2) {	
				switch(sortColumnIndex) {
					case 1:
						return p1.getProfitCenterHierarchyCode().compareTo(p2.getProfitCenterHierarchyCode()) * sortDirection;
					case 2:
						return p1.getProfitCenterHierarchyDesc().compareTo(p2.getProfitCenterHierarchyDesc()) * sortDirection;
				}
				return 0;
			}
		});
		if(profitCenterHierarchys.size() < param.iDisplayStart + param.iDisplayLength) {
			profitCenterHierarchys 			= 	profitCenterHierarchys.subList(param.iDisplayStart, profitCenterHierarchys.size());
		} else {
			profitCenterHierarchys 			= 	profitCenterHierarchys.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterProfitCenterHierarchyTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getProfitCenterHierarchyId()));
				
				if(l.getProfitCenterHierarchyCode()!=null){
					row.add(new JsonPrimitive(l.getProfitCenterHierarchyCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getProfitCenterHierarchyDesc()!=null){
					row.add(new JsonPrimitive(l.getProfitCenterHierarchyDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	
	/**
     * To Display Profit Center Hierarchy Details.
     * @return Action Forward object.
     */
	public ActionForward displayProfitCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String profitCenterHierarchyId		=	 request.getParameter("profitCenterHierarchyId");
		if(profitCenterHierarchyId != null && profitCenterHierarchyId != "") {
			ArrayList<MasterProfitCenterHierarchyTbl> list	=	dao.displayProfitCenterHierarchy(Integer.parseInt(profitCenterHierarchyId));
			Iterator<MasterProfitCenterHierarchyTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterProfitCenterHierarchyTbl vo	=	(MasterProfitCenterHierarchyTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
     * To Update the Profit Center Hierarchy.
     * @return Action Forward object.
     */
	public ActionForward updateProfitCenterHierarchy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterProfitCenterHierarchyTbl bean			   =  	(MasterProfitCenterHierarchyTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("profitCenterHierarchyId") != null && !request.getParameter("profitCenterHierarchyId").equals("")) {
					bean.setProfitCenterHierarchyId(Integer.parseInt(request.getParameter("profitCenterHierarchyId")));
				}
				boolean flag	=  	dao.checkAvailableProfitCenterHierarchy(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					bean.setProfitCenterHierarchyCode(bean.getProfitCenterHierarchyCode().toUpperCase());
					bean.setProfitCenterHierarchyDesc(bean.getProfitCenterHierarchyDesc().toUpperCase());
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
						request.setAttribute("status","Profit Center Hierarchy Updated succesfully with Code : "+bean.getProfitCenterHierarchyCode());
					}else{
						request.setAttribute("status","Profit Center HierarchyFailed TO Update");
					}
				} else {
					
					request.setAttribute("status","Profit Center Hierarchy Already Exist");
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
	/**
     * To Reset the Profit Center Details.
     * @return Action Forward object.
     */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	
	// Profit Center Hierarchy to Group Assignment Methods
	
	/**
     * To Save Profit Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward savePchToGroupAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ProfitCenterHierarchyAssignmentTbl bean = 	(ProfitCenterHierarchyAssignmentTbl) form;
				MasterProfitCenterHierarchyTbl pch 		=	new MasterProfitCenterHierarchyTbl();
				MasterGroupTbl grp 				= 	new MasterGroupTbl();
				if(request.getParameter("groupId") != null && request.getParameter("groupId") != "") {
					grp.setGroupId(Integer.parseInt(request.getParameter("groupId")));
					bean.setMasterGroupTbl(grp);
				}
				String values[] 				=	request.getParameterValues("profitCenterHierarchyId");			
				if(values.length > 0) {
				   	for(int i=0;i<values.length;i++) {
				   		pch.setProfitCenterHierarchyId(Integer.parseInt(values[i]));
				   		bean.setMasterProfitCenterHierarchyTbl(pch);
						util.save(bean);
					}
					request.setAttribute("status","Profit Center Hierarchy Assigned to Group Sucessfully");	
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Profit Center Hierarchies");	
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Search Profit Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchPchToGroupAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			ProfitCenterHierarchyAssignmentTbl bean  = 	(ProfitCenterHierarchyAssignmentTbl) form;
			MasterGroupTbl grp 				= 	new MasterGroupTbl();
			if(request.getParameter("groupId") != null && request.getParameter("groupId") != "") {
				grp.setGroupId(Integer.parseInt(request.getParameter("groupId")));
				bean.setMasterGroupTbl(grp);
			}
			String listOfPchs 				=	dao.searchPchToGroupAssign(bean);
			if(!listOfPchs.equals("")) {
				request.setAttribute("listOfPchs",listOfPchs);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Profit Center Hierarchies are not Assigned for this Group");	
			}
			request.setAttribute("formBean",bean);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Update Profit Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward updatePchToGroupAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				ProfitCenterHierarchyAssignmentTbl bean	=	(ProfitCenterHierarchyAssignmentTbl) form;
				MasterGroupTbl grp 				= 	new MasterGroupTbl();
				MasterProfitCenterHierarchyTbl pch 			=	new MasterProfitCenterHierarchyTbl();
				if(request.getParameter("groupId") != null && request.getParameter("groupId") != "") {
					grp.setGroupId(Integer.parseInt(request.getParameter("groupId")));
					bean.setMasterGroupTbl(grp);
				}
				String values[] 				= 	request.getParameterValues("profitCenterHierarchyId");
				dao.deletePchToGroupAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							pch.setProfitCenterHierarchyId(Integer.parseInt(values[i]));
					   		bean.setMasterProfitCenterHierarchyTbl(pch);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Profit Center Hierarchies to Group");
				request.setAttribute("formBean",bean);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Profit Center Hierarchies");
		}
		return mapping.findForward("success");
	}
	
	// Profit Center Group
	
	/**
     * To Save Profit Center Group.
     * @return Action Forward object.
     */
	public ActionForward saveProfitCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterProfitCenterGroupTbl bean	=  	(MasterProfitCenterGroupTbl) form;
			ArrayList<MasterProfitCenterGroupTbl> list	=  	dao.checkAvailableProfitCenterGroup(bean);
			bean.setProfitCenterGroupCode(bean.getProfitCenterGroupCode().toUpperCase());
			bean.setProfitCenterGroupDesc(bean.getProfitCenterGroupDesc().toUpperCase());
			if(list.size() == 0) {
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Profit Center Group Created Successfully with Code : "+bean.getProfitCenterGroupCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Profit Center Group Code/Description Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
     * To Search Profit Center Group.
     * @return Action Forward object.
     */
	public ActionForward searchProfitCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterProfitCenterGroupTbl> list	=	new ArrayList<MasterProfitCenterGroupTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPCG(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterProfitCenterGroupTbl p : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(p.getProfitCenterGroupId()));
				row.add(new JsonPrimitive(p.getProfitCenterGroupCode().toUpperCase()));
				row.add(new JsonPrimitive(p.getProfitCenterGroupDesc().toUpperCase()));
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
     * To Display Profit Center Group Details.
     * @return Action Forward object.
     */
	public ActionForward displayProfitCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String profitCenterGroupId			=	 request.getParameter("profitCenterGroupId");
		if(profitCenterGroupId != null && profitCenterGroupId != "") {
			ArrayList<MasterProfitCenterGroupTbl> list	=	dao.displayProfitCenterGroup(Integer.parseInt(profitCenterGroupId));
			Iterator<MasterProfitCenterGroupTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterProfitCenterGroupTbl vo	=	(MasterProfitCenterGroupTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
     * To Update the Profit Center Group.
     * @return Action Forward object.
     */
	public ActionForward updateProfitCenterGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterProfitCenterGroupTbl bean	=	(MasterProfitCenterGroupTbl) form;
			bean.setProfitCenterGroupCode(bean.getProfitCenterGroupCode().toUpperCase());
			bean.setProfitCenterGroupDesc(bean.getProfitCenterGroupDesc().toUpperCase());
			ArrayList<MasterProfitCenterGroupTbl> list	=  	dao.checkAvailableProfitCenterGroup(bean);
			ArrayList oldList					=	new ArrayList();
			HttpSession	session					=	request.getSession(false);
			ArrayList newList					=	new ArrayList();
			String documentId					=	bean.getProfitCenterGroupCode();	
			if(list.size() == 0) {
			    Object[] obj					=	dao.getProfitCenterGroupDetailsAudit(documentId);
			    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterProfitCenterGroupTbl.class);
			    oldList 						= 	util.getValuesByTableName("MasterProfitCenterGroupTbl",obj,hibernateMetadata);		
			    boolean isUpdate       			= 	util.update(bean);
			    if(isUpdate) {
			    	Object[] obj1				=	dao.getProfitCenterGroupDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("MasterProfitCenterGroupTbl",obj1,hibernateMetadata);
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
						util.updateAudit(audit,updateList,request,"master_profit_center_group_tbl");
					}
					request.setAttribute("status","Profit Center Group Updated succesfully with Code : "+bean.getProfitCenterGroupCode());	
				}
			} else {
		    	request.setAttribute("status","Profit Center Group Description Already Exist");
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
	
	// Profit Center Group to Profit Center Hierarchy Assignment Methods
	
	/**
     * To Save Profit Center Group to Profit Center Hierarchy Assignment.
     * @return Action Forward object.
     */
	public ActionForward savePcgToPchAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		boolean flag						=	false;
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				ProfitCenterGroupAssignmentTbl bean = 	(ProfitCenterGroupAssignmentTbl) form;
				MasterProfitCenterGroupTbl pcg		=	new MasterProfitCenterGroupTbl();
				MasterProfitCenterHierarchyTbl pch 	=	new MasterProfitCenterHierarchyTbl();
				if(request.getParameter("profitCenterHierarchyId") != null && request.getParameter("profitCenterHierarchyId") != "") {
					pch.setProfitCenterHierarchyId(Integer.parseInt(request.getParameter("profitCenterHierarchyId")));
					bean.setMasterProfitCenterHierarchyTbl(pch);
				}
				String values[] 				=	request.getParameterValues("profitCenterGroupId");			
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						pcg.setProfitCenterGroupId(Integer.parseInt(values[i]));
						bean.setMasterProfitCenterGroupTbl(pcg);
						flag					=	dao.isPcgAssignedToPch(bean);
						if(flag) {
							request.setAttribute("status","Profit Center Group Already Assigned To Profit Center Hierarchy");							
							request.setAttribute("formBean",bean);	
							return mapping.findForward("success");
						}
					}
				}			
				if(values.length > 0 && flag == false) {
				   	for(int i=0;i<values.length;i++) {
				   		pcg.setProfitCenterGroupId(Integer.parseInt(values[i]));
						bean.setMasterProfitCenterGroupTbl(pcg);
						util.save(bean);
					}
					request.setAttribute("status","Profit Center Group Assigned to Profit Center Hierarchy Sucessfully");	
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Profit Center Groups");	
		}
	    return mapping.findForward("success");
	}
	
	/**
     * To Search Profit Center Group to Profit Center Hierarchy Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchPcgToPchAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			ProfitCenterGroupAssignmentTbl bean  = 	(ProfitCenterGroupAssignmentTbl) form;
			MasterProfitCenterHierarchyTbl pch 	=	new MasterProfitCenterHierarchyTbl();
			if(request.getParameter("profitCenterHierarchyId") != null && request.getParameter("profitCenterHierarchyId") != "") {
				pch.setProfitCenterHierarchyId(Integer.parseInt(request.getParameter("profitCenterHierarchyId")));
				bean.setMasterProfitCenterHierarchyTbl(pch);
			}
			String listOfPcgs 				=	dao.searchPcgToPchAssign(bean);
			if(!listOfPcgs.equals("")) {
				request.setAttribute("listOfPcgs",listOfPcgs);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Profit Center Groups are not Assigned for this Profit Center Hierarchy");	
			}
			request.setAttribute("formBean",bean);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
     * To Update Profit Center Hierarchy to Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward updatePcgToPchAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ProfitCenterGroupAssignmentTbl bean	=	(ProfitCenterGroupAssignmentTbl) form;
				MasterProfitCenterGroupTbl pcg		=	new MasterProfitCenterGroupTbl();
				MasterProfitCenterHierarchyTbl pch 	=	new MasterProfitCenterHierarchyTbl();
				if(request.getParameter("profitCenterHierarchyId") != null && request.getParameter("profitCenterHierarchyId") != "") {
					pch.setProfitCenterHierarchyId(Integer.parseInt(request.getParameter("profitCenterHierarchyId")));
					bean.setMasterProfitCenterHierarchyTbl(pch);
				}
				String values[] 				= 	request.getParameterValues("profitCenterGroupId");
				dao.deletePcgToPchAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							pcg.setProfitCenterGroupId(Integer.parseInt(values[i]));
							bean.setMasterProfitCenterGroupTbl(pcg);
							util.save(bean);
						}
					}
				}
				request.setAttribute("status","Successfully Updated the Profit Center Groups to Profit Center Hierarchies");
				request.setAttribute("formBean",bean);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Profit Center Groups");
		}
		return mapping.findForward("success");
	}
	
	//save profit center
	
	public ActionForward saveProfitCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
			String generatedBy = util.getDoctorFullName(user.getEmpDetailsTbl());
			java.util.Date now = new java.util.Date();
			if(tp.isTokenValid(request,true)) {
				MasterProfitCenterTbl bean	=  	(MasterProfitCenterTbl) form;
				MasterProfitCenterGroupTbl pcg = new MasterProfitCenterGroupTbl();
				MasterServiceEntityTbl serviceEntity = new MasterServiceEntityTbl();
				MasterControlAreaTbl controllingArea = new MasterControlAreaTbl();
				SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
				if(request.getParameter("profitCenterGroupID") != null && request.getParameter("profitCenterGroupID") != "") {
					pcg.setProfitCenterGroupId(Integer.parseInt(request.getParameter("profitCenterGroupID")));
					bean.setMasterProfitCenterGroupTbl(pcg);
				}
				if(request.getParameter("controlAreaID")!= null && request.getParameter("controlAreaID")!= ""){
					controllingArea.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaID")));
					bean.setMasterControlAreaTbl(controllingArea);
				}
				if(request.getParameter("serviceEntityID")!= null && request.getParameter("serviceEntityID")!=""){
					serviceEntity.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
					bean.setMasterServiceEntityTbl(serviceEntity);
				}
				if(request.getParameter("fromDate")!= null && request.getParameter("fromDate")!=""){
					bean.setValidFrom(sdf.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate")!= null && request.getParameter("toDate")!=""){
					bean.setValidTo(sdf.parse(request.getParameter("toDate")));
				}
				bean.setProfitCenterCode(bean.getProfitCenterCode().toUpperCase());
				bean.setProfitCenterLongDesc(bean.getProfitCenterLongDesc().toUpperCase());
				bean.setProfitCenterShortDesc(bean.getProfitCenterShortDesc().toUpperCase());
				ArrayList<MasterProfitCenterTbl> list	=  	dao.checkAvailableProfitCenter(bean);
				if(list.size() == 0) {
					bean.setGeneratedBy(generatedBy);
					bean.setGeneratedDate(now);
					boolean saveFlag				=	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","Profit Center Created Successfully with Code : "+bean.getProfitCenterCode());
						return mapping.findForward("success");
					}else{
						request.setAttribute("formBean",bean);
						request.setAttribute("status","Profit Center not created with Code : "+bean.getProfitCenterCode());
					}
				} else {
					request.setAttribute("formBean",bean);
					request.setAttribute("status","Profit Center Code/Description Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			request.setAttribute("status", "Fail to create Profit Center");
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward updateProfitCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			 HttpSession session = request.getSession(false);
			 UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
			  String updatedBy = util.getDoctorFullName(user.getEmpDetailsTbl());
		      java.util.Date now = new java.util.Date();
		      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			if(tp.isTokenValid(request,true)) {
				MasterProfitCenterTbl bean	=  	(MasterProfitCenterTbl) form;
				MasterProfitCenterGroupTbl pcg = new MasterProfitCenterGroupTbl();
				MasterServiceEntityTbl serviceEntity = new MasterServiceEntityTbl();
				MasterControlAreaTbl controllingArea = new MasterControlAreaTbl();
			//	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
				if(request.getParameter("profitCenterGroupID") != null && request.getParameter("profitCenterGroupID") != "") {
					pcg.setProfitCenterGroupId(Integer.parseInt(request.getParameter("profitCenterGroupID")));
					bean.setMasterProfitCenterGroupTbl(pcg);
				}
				if(request.getParameter("controlAreaID")!= null && request.getParameter("controlAreaID")!= ""){
					controllingArea.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaID")));
					bean.setMasterControlAreaTbl(controllingArea);
				}
				if(request.getParameter("serviceEntityID")!= null && request.getParameter("serviceEntityID")!=""){
					serviceEntity.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
					bean.setMasterServiceEntityTbl(serviceEntity);
				}
				if(request.getParameter("fromDate")!= null && request.getParameter("fromDate")!=""){
					bean.setValidFrom(sdf.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate")!= null && request.getParameter("toDate")!=""){
					bean.setValidTo(sdf.parse(request.getParameter("toDate")));
				}
				
				bean.setUpdatedBy(updatedBy);
				bean.setUpdatedDate(now); 
				ArrayList<MasterProfitCenterTbl> list	=  	dao.checkAvailableProfitCenter(bean);
				bean.setProfitCenterCode(bean.getProfitCenterCode().toUpperCase());
				bean.setProfitCenterLongDesc(bean.getProfitCenterLongDesc().toUpperCase());
				bean.setProfitCenterShortDesc(bean.getProfitCenterShortDesc().toUpperCase());
				if(list.size() == 0) {
					boolean saveFlag				=	util.update(bean);
					if(saveFlag) {
						request.setAttribute("status","Profit Center Updated Successfully with Code : "+bean.getProfitCenterCode());
						return mapping.findForward("success");
					}else{
						request.setAttribute("formBean",bean);
						request.setAttribute("status","Profit Center not updated with Code : "+bean.getProfitCenterCode());
					}
				} else {
					request.setAttribute("formBean",bean);
					request.setAttribute("status","Profit Center Code/Description Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			request.setAttribute("status", "Fail to create Profit Center");
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward searchProfitCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterProfitCenterTbl> list	=	new ArrayList<MasterProfitCenterTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPC(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				
			for(MasterProfitCenterTbl p : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(p.getProfitCenterId()));
				row.add(new JsonPrimitive(p.getProfitCenterCode().toUpperCase()));
				row.add(new JsonPrimitive(p.getProfitCenterShortDesc().toUpperCase()));
				data.add(row);
				//list.clear();
			}
		//	list.clear();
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
	
	
	public ActionForward displayProfitCenter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String profitCenterId			=	 request.getParameter("profitCenterId");
		if(profitCenterId != null && profitCenterId != "") {
			ArrayList<MasterProfitCenterTbl> list	=	dao.displayProfitCenter(Integer.parseInt(profitCenterId));
			Iterator<MasterProfitCenterTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterProfitCenterTbl vo	=	(MasterProfitCenterTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	
	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ProfitCenterAssignmentTbl pca = (ProfitCenterAssignmentTbl)form;
				HttpSession session							=	request.getSession(false);
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
			   	UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			   	String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				MasterServiceEntityTbl ser=new MasterServiceEntityTbl();
				MasterLocationTbl loc= new MasterLocationTbl();
				MasterProfitCenterGroupTbl pcg = new MasterProfitCenterGroupTbl();
				MasterProfitCenterHierarchyTbl pch = new MasterProfitCenterHierarchyTbl();
				if(request.getParameter("profitCenterHeirarchyId")!=null && request.getParameter("profitCenterHeirarchyId")!=""){
					String pchId = request.getParameter("profitCenterHeirarchyId");
					pch.setProfitCenterHierarchyId(Integer.parseInt(pchId));
					pca.setMasterProfitCenterHierarchyTbl(pch);
				}
				if(request.getParameter("profitCenterGroupId")!=null && request.getParameter("profitCenterGroupId")!=""){
					String pcgId = request.getParameter("profitCenterGroupId");
					pcg.setProfitCenterGroupId(Integer.parseInt(pcgId));
					String pcgDesc = util.getProfitCenterGroupNameFromprofitCenterGroupId(pca.getMasterProfitCenterGroupTbl().getProfitCenterGroupId());
					pcg.setProfitCenterGroupDesc(pcgDesc);
					pca.setMasterProfitCenterGroupTbl(pcg);
				}
				if(request.getParameter("serviceEntity")!=null && request.getParameter("serviceEntity")!=""){
					String seId = request.getParameter("serviceEntity");
					ser.setServiceEntityId(Integer.parseInt(seId));
					pca.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("location")!=null && request.getParameter("location")!=""){
					String locId = request.getParameter("location");
					loc.setLocationId(Integer.parseInt(locId));
					String locDesc=util.getLocationNameFromLocationId(loc.getLocationId());
					loc.setLocationDesc(locDesc);
					pca.setMasterLocationTbl(loc);
				}	
				boolean flag = dao.checkRecordAvailability(pca);
			    if(!flag){
					String values[] =request.getParameterValues("profitCenterId");
					if(values.length>0){
				    	for(int i=0;i<values.length;i++){
				    		MasterProfitCenterTbl pro=new MasterProfitCenterTbl();
				    		pro.setProfitCenterId(Integer.parseInt(values[i]));
				    		pca.setMasterProfitCenterTbl(pro);
				    		pca.setGeneratedBy(genBy);
				            pca.setGeneratedTime(resultdate);
				            pca.setUpdatedBy(null);
				            pca.setUpdatedTime(null);
							util.save(pca);
						}
						request.setAttribute("status","Successfully Assigned Profit Center to Profit Center Group");
						String desc = util.getProfitCenterGroupNameFromprofitCenterGroupId(pca.getMasterProfitCenterGroupTbl().getProfitCenterGroupId());
						request.setAttribute("LocationID",desc);
						request.setAttribute("ProfitCenterAssignBean",null);	 
					}
			   	}else{
					request.setAttribute("status","Already Profit Center assigned to Profit Center Group");
					Utility util = Utility.getInstance();
					String desc = util.getProfitCenterGroupNameFromprofitCenterGroupId(pca.getMasterProfitCenterGroupTbl().getProfitCenterGroupId());
					request.setAttribute("LocationID",desc);
					request.setAttribute("ProfitCenterAssignBean",pca);	 
			   	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			request.setAttribute("Success","Failed to assign Profit Center to Profit Center Group");
		}
		return mapping.findForward("success");
	}
	/**
     * To Search Profit Center to Profit Center Group Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchPcToPcgAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			ProfitCenterAssignmentTbl pca = (ProfitCenterAssignmentTbl)form;
			MasterServiceEntityTbl ser=new MasterServiceEntityTbl();
			MasterLocationTbl loc= new MasterLocationTbl();
			MasterProfitCenterGroupTbl pcg = new MasterProfitCenterGroupTbl();
			MasterProfitCenterHierarchyTbl pch = new MasterProfitCenterHierarchyTbl();
			if(request.getParameter("profitCenterHeirarchyId")!=null && request.getParameter("profitCenterHeirarchyId")!=""){
				String pchId = request.getParameter("profitCenterHeirarchyId");
				pch.setProfitCenterHierarchyId(Integer.parseInt(pchId));
				pca.setMasterProfitCenterHierarchyTbl(pch);
			}
			if(request.getParameter("profitCenterGroupId")!=null && request.getParameter("profitCenterGroupId")!=""){
				String pcgId = request.getParameter("profitCenterGroupId");
				pcg.setProfitCenterGroupId(Integer.parseInt(pcgId));
				String desc = util.getProfitCenterGroupNameFromprofitCenterGroupId(pcg.getProfitCenterGroupId());
				pcg.setProfitCenterGroupDesc(desc);
				pca.setMasterProfitCenterGroupTbl(pcg);
			}
			if(request.getParameter("serviceEntity")!=null && request.getParameter("serviceEntity")!=""){
				String seId = request.getParameter("serviceEntity");
				ser.setServiceEntityId(Integer.parseInt(seId));
				pca.setMasterServiceEntityTbl(ser);
			}
			if(request.getParameter("location")!=null && request.getParameter("location")!=""){
				String locId = request.getParameter("location");
				loc.setLocationId(Integer.parseInt(locId));
				String locDesc=util.getLocationNameFromLocationId(loc.getLocationId());
				loc.setLocationDesc(locDesc);
				pca.setMasterLocationTbl(loc);
			}	
			String listOfPcs 				=	dao.searchPcToPcgAssign(pca);
			if(!listOfPcs.equals("")) {
				request.setAttribute("ListOfProfitCenters",listOfPcs);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Profit Center are not Assigned for this Profit Center |Group");	
			}
			request.setAttribute("ProfitCenterAssignBean",pca);
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward updateProfitCenterAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
			   	UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			   	String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				ProfitCenterAssignmentTbl pca = (ProfitCenterAssignmentTbl)form;
				MasterServiceEntityTbl ser=new MasterServiceEntityTbl();
				MasterLocationTbl loc= new MasterLocationTbl();
				MasterProfitCenterGroupTbl pcg = new MasterProfitCenterGroupTbl();
				MasterProfitCenterHierarchyTbl pch = new MasterProfitCenterHierarchyTbl();
				if(request.getParameter("profitCenterHeirarchyId")!=null && request.getParameter("profitCenterHeirarchyId")!=""){
					String pchId = request.getParameter("profitCenterHeirarchyId");
					pch.setProfitCenterHierarchyId(Integer.parseInt(pchId));
					pca.setMasterProfitCenterHierarchyTbl(pch);
				}
				if(request.getParameter("profitCenterGroupId")!=null && request.getParameter("profitCenterGroupId")!=""){
					String pcgId = request.getParameter("profitCenterGroupId");
					pcg.setProfitCenterGroupId(Integer.parseInt(pcgId));
					String desc = util.getProfitCenterGroupNameFromprofitCenterGroupId(pca.getMasterProfitCenterGroupTbl().getProfitCenterGroupId());
					pcg.setProfitCenterGroupDesc(desc);
					pca.setMasterProfitCenterGroupTbl(pcg);
				}
				if(request.getParameter("serviceEntity")!=null && request.getParameter("serviceEntity")!=""){
					String seId = request.getParameter("serviceEntity");
					ser.setServiceEntityId(Integer.parseInt(seId));
					pca.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("location")!=null && request.getParameter("location")!=""){
					String locId = request.getParameter("location");
					loc.setLocationId(Integer.parseInt(locId));
					String locDesc=util.getLocationNameFromLocationId(loc.getLocationId());
					loc.setLocationDesc(locDesc);
					pca.setMasterLocationTbl(loc);
				}
				boolean flag=dao.deleteProfitCenterAssign(pca);
				if(flag){
					String values[] =request.getParameterValues("profitCenterId");
					if(values.length>0){
						for(int i=0;i<values.length;i++){
							MasterProfitCenterTbl pro=new MasterProfitCenterTbl();
				    		pro.setProfitCenterId(Integer.parseInt(values[i]));
				    		pca.setMasterProfitCenterTbl(pro);
				    		pca.setUpdatedBy(genBy);
				    		pca.setUpdatedTime(resultdate);
				    		util.save(pca);	    	
						}
						request.setAttribute("status","Successfully updated");
						String desc = util.getProfitCenterGroupNameFromprofitCenterGroupId(pca.getMasterProfitCenterGroupTbl().getProfitCenterGroupId());			
						request.setAttribute("LocationID",desc);	 
					}
				}else{
					request.setAttribute("status","Failed to update");
					request.setAttribute("ProfitCenterAssignBean",pca);
				}
				request.setAttribute("ProfitCenterAssignBean",null);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			request.setAttribute("Success","FUR");
		}
		return mapping.findForward("success");
	}
}
	