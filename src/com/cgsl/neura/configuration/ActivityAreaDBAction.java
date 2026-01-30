package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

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

import com.cgsl.neura.bean.ActivityAreaWardAssignmentTbl;
import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDivisionTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class ActivityAreaDBAction extends DispatchAction {	
	ActivityAreaDAO dao     				=   new ActivityAreaDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(ActivityAreaDBAction.class);
	
	/**
	 * Save Activity Area.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveActivityArea(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterActivityAreaTbl bean			=  	(MasterActivityAreaTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		HttpSession session = request.getSession(false);
	    UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
	    String fullName = util.getDoctorFullName(user.getEmpDetailsTbl());
	    long serverTime = System.currentTimeMillis();
	    java.util.Date now = new java.util.Date(serverTime);
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterActivityAreaTbl> list	=  	dao.checkAvailableActivityArea(bean);
			if(list.size() == 0) {
				bean.setGeneratedBy(fullName);
			    bean.setGeneratedTime(new java.sql.Timestamp(now.getTime()));
			    bean.setUpdatedBy(null);
			    bean.setUpdatedTime(null);
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Activity Area Created Successfully with Code : "+bean.getActivityAreaCode().toUpperCase());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Activity Area Code/Description Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search Activity Area.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchActivityArea(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterActivityAreaTbl> list	=	new ArrayList<MasterActivityAreaTbl>();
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
			
			for(MasterActivityAreaTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getActivityAreaId()));
				row.add(new JsonPrimitive(l.getActivityAreaCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getActivityAreaDesc().toUpperCase()));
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
	 * Display Activity Area Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayActivityArea(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String activityAreaId =	 request.getParameter("activityAreaId");
		try {
			if(activityAreaId != null && activityAreaId != "") {
				ArrayList<MasterActivityAreaTbl> list	=	dao.displayActivityArea(Integer.parseInt(activityAreaId));
				Iterator<MasterActivityAreaTbl> it		=	list.iterator();
				while(it.hasNext()) {
					MasterActivityAreaTbl vo	=	(MasterActivityAreaTbl) it.next();
					request.setAttribute("formBean", vo);
					request.setAttribute("buttonText","update");
				}
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Activity Area.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateActivityArea(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterActivityAreaTbl bean			=	(MasterActivityAreaTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		HttpSession session1 = request.getSession(false);
	    UserProfilesTbl user1 = (UserProfilesTbl) session1.getAttribute("LoginDetails");
	    String fullName = util.getDoctorFullName(user1.getEmpDetailsTbl());
	    long serverTime1 = System.currentTimeMillis();
	    java.util.Date now = new java.util.Date(serverTime1);
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterActivityAreaTbl> list	=  	dao.checkAvailableActivityArea(bean);
			ArrayList oldList					=	new ArrayList();
			HttpSession	session					=	request.getSession(false);
			ArrayList newList					=	new ArrayList();
			String documentId					=	bean.getActivityAreaCode();	
			if(list.size() == 0) {
			    Object[] obj					=	dao.getActivityAreaDetailsAudit(documentId);
			    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterActivityAreaTbl.class);
			    oldList 						= 	util.getValuesByTableName("MasterActivityAreaTbl",obj,hibernateMetadata);		
			    bean.setUpdatedBy(fullName);
			    bean.setUpdatedTime(new java.sql.Timestamp(now.getTime()));
			    boolean isUpdate       			= 	util.update(bean);
			    if(isUpdate) {
			    	Object[] obj1				=	dao.getActivityAreaDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("MasterActivityAreaTbl",obj1,hibernateMetadata);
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
						util.updateAudit(audit,updateList,request,"master_activity_area_tbl");
					}
					request.setAttribute("status","Activity Area Updated succesfully with Code : "+bean.getActivityAreaCode());	
				}
			} else {
		    	request.setAttribute("status","Activity Area Description Already Exist");
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("failure");
		    }    
			return mapping.findForward("success");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}

	/**
	 * To Reset the Activity Area Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
	
	// Activity Area to Ward Assignment Methods

	/**
	 * To Save Activity Area to Ward Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveAaToWardAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		boolean flag						=	false;
		try { 
			ActivityAreaWardAssignmentTbl bean 	= 	(ActivityAreaWardAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterServiceEntityTbl se		=	new MasterServiceEntityTbl();
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterDivisionTbl div 			=	new MasterDivisionTbl();
				MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
				MasterWardTbl wrd				= 	new MasterWardTbl();
				MasterActivityAreaTbl aa		=	new MasterActivityAreaTbl();
				if(request.getParameter("serviceEntityId") != null && request.getParameter("serviceEntityId") != "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				} if(request.getParameter("locationId") != null && request.getParameter("locationId") != "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				} if(request.getParameter("divisionId") != null && request.getParameter("divisionId") != "") {
					div.setDivisionId(Integer.parseInt(request.getParameter("divisionId")));
					bean.setMasterDivisionTbl(div);
				} if(request.getParameter("departmentId") != null && request.getParameter("departmentId") != "") {
					dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
					bean.setMasterDepartmentTbl(dep);
				} if(request.getParameter("wardId") != null && request.getParameter("wardId") != "") {
					wrd.setWardId(Integer.parseInt(request.getParameter("wardId")));
					bean.setMasterWardTbl(wrd);
				}
				String values[] 				=	request.getParameterValues("activityAreaId");
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						aa.setActivityAreaId(Integer.parseInt(values[i]));
						bean.setMasterActivityAreaTbl(aa);
						flag					=	dao.isAaAssignedToWard(bean);
						if(flag) {
							request.setAttribute("status","Activity Area Already Assigned To Ward");							
							request.setAttribute("formBean",bean);	
							return mapping.findForward("success");
						}
					}
				}			
				if(values.length > 0 && flag == false) {
				   	for(int i=0;i<values.length;i++) {
				   		aa.setActivityAreaId(Integer.parseInt(values[i]));
				   		bean.setMasterActivityAreaTbl(aa);
						util.save(bean);
					}
					request.setAttribute("status","Activity Area Assigned to Ward Sucessfully");	
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Activity Areas");	
		}
		return mapping.findForward("success");
	}

	/**
	 * To Search Activity Area to Ward Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchAaToWardAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try { 
			ActivityAreaWardAssignmentTbl bean  = 	(ActivityAreaWardAssignmentTbl)form;
			MasterServiceEntityTbl se		=	new MasterServiceEntityTbl();
			MasterLocationTbl loc 			= 	new MasterLocationTbl();
			MasterDivisionTbl div 			=	new MasterDivisionTbl();
			MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
			MasterWardTbl wrd				= 	new MasterWardTbl();
			if(request.getParameter("serviceEntityId") != null 
					   && !request.getParameter("serviceEntityId").equals("") 
					   && !request.getParameter("serviceEntityId").equalsIgnoreCase("Select")) {
				se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				bean.setMasterServiceEntityTbl(se);
			} if(request.getParameter("locationId") != null 
					   && !request.getParameter("locationId").equals("") 
					   && !request.getParameter("locationId").equalsIgnoreCase("Select")) {
				loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				bean.setMasterLocationTbl(loc);
			} if(request.getParameter("divisionId") != null 
					   && !request.getParameter("divisionId").equals("") 
					   && !request.getParameter("divisionId").equalsIgnoreCase("Select")){
				div.setDivisionId(Integer.parseInt(request.getParameter("divisionId")));
				bean.setMasterDivisionTbl(div);
			} if(request.getParameter("departmentId") != null 
					   && !request.getParameter("departmentId").equals("") 
					   && !request.getParameter("departmentId").equalsIgnoreCase("Select")){
				dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				bean.setMasterDepartmentTbl(dep);
			} if(request.getParameter("wardId") != null 
					   && !request.getParameter("wardId").equals("") 
					   && !request.getParameter("wardId").equalsIgnoreCase("Select")){
				wrd.setWardId(Integer.parseInt(request.getParameter("wardId")));
				bean.setMasterWardTbl(wrd);
			}
			String listOfActivityAreas 		= 	dao.searchAaToWardAssign(bean);
			if(!listOfActivityAreas.equals("")) {
				request.setAttribute("listOfActivityAreas",listOfActivityAreas);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Activity Areas are not Assigned for this Ward");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update Activity Area to Ward Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateAaToWardAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try { 
			ActivityAreaWardAssignmentTbl bean 	= 	(ActivityAreaWardAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterServiceEntityTbl se		=	new MasterServiceEntityTbl();
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterDivisionTbl div 			=	new MasterDivisionTbl();
				MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
				MasterWardTbl wrd				= 	new MasterWardTbl();
				MasterActivityAreaTbl aa		=	new MasterActivityAreaTbl();
				if(request.getParameter("tempServiceEntityId") != null && request.getParameter("tempServiceEntityId") != "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("tempServiceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				} if(request.getParameter("tempLocationId") != null && request.getParameter("tempLocationId") != "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("tempLocationId")));
					bean.setMasterLocationTbl(loc);
				} if(request.getParameter("tempDivisionId") != null && request.getParameter("tempDivisionId") != "") {
					div.setDivisionId(Integer.parseInt(request.getParameter("tempDivisionId")));
					bean.setMasterDivisionTbl(div);
				} if(request.getParameter("tempDepartmentId") != null && request.getParameter("tempDepartmentId") != "") {
					dep.setDeptId(Integer.parseInt(request.getParameter("tempDepartmentId")));
					bean.setMasterDepartmentTbl(dep);
				} if(request.getParameter("tempWardId") != null && request.getParameter("tempWardId") != "") {
					wrd.setWardId(Integer.parseInt(request.getParameter("tempWardId")));
					bean.setMasterWardTbl(wrd);
				}
				boolean updateFlag									=	false;
				String values[] 				=	request.getParameterValues("activityAreaId");
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							aa.setActivityAreaId(Integer.parseInt(values[i]));
							bean.setMasterActivityAreaTbl(aa);
							updateFlag			=	dao.isWardAssignToOtherAa(bean);
							
							if(!updateFlag){
								 request.setAttribute("status","Activity Area Exist for Other Wards ");
								 return mapping.findForward("success");
							 }
						}
					}
				}
				if(updateFlag){
					dao.deleteAaToWardAssign(bean);
					if(values != null) {
						if(values.length > 0) {
							for(int i=0;i<values.length;i++) {
								aa.setActivityAreaId(Integer.parseInt(values[i]));
								bean.setMasterActivityAreaTbl(aa);
								util.save(bean);
							}
						}
					}	
					request.setAttribute("status","Successfully Updated the Activity Areas to Ward");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
			request.setAttribute("status","Fail to assign Activity Areas");
		}
		return mapping.findForward("success");
	}
	
}