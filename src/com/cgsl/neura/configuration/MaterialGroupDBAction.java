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
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialgroupTypeTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;
import com.cgsl.neura.bean.SgLocationAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class MaterialGroupDBAction extends DispatchAction {
	MaterialGroupDAO dao 		     		=	new MaterialGroupDAO();
    Utility	util						    =	 Utility.getInstance();	
    org.apache.log4j.Logger log				=	Logger.getLogger(MaterialGroupDBAction.class);
        	
	/**
	 * To Save Material Group.
	 * @return Action Forward object.
	 */
  public ActionForward saveMaterialGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
        
	try {	
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterServiceMaterialGroupTbl bean 			=	(MasterServiceMaterialGroupTbl) form;
			MasterMaterialgroupTypeTbl     mmg          =	new MasterMaterialgroupTypeTbl();
			if(request.getParameter("masterMaterialgroupTypeId") != null && !request.getParameter("masterMaterialgroupTypeId").equals("")) {
				mmg.setMasterMaterialgroupTypeId(Integer.parseInt(request.getParameter("masterMaterialgroupTypeId")));
			} if(request.getParameter("isStockable")!=null) {
				bean.setIsStockable((byte)1);
			} else {
				bean.setIsStockable((byte)0);
			}
			ArrayList<MasterServiceMaterialGroupTbl> list =	dao.checkAvailableMaterialGroup(bean);
			if(list.size() == 0) {
				boolean saveFlag						  =	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Material Group ID Save successfully  : "+bean.getServiceMaterialGroupCode());
					return mapping.findForward("success");
				} else {
	    			request.setAttribute("status","This Material Group Record already exist");
	    		}
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}catch (Exception e) {
		log.error(e);
	}	
	return mapping.findForward("failure");
  }    
  
  /**
   * To Search Material Group.
   * @return Action Forward object.
   */
	public ActionForward searchMaterialGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterServiceMaterialGroupTbl> list	=	new ArrayList<MasterServiceMaterialGroupTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 					=	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MasterServiceMaterialGroupTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getServiceMaterialGroupId() ));
				row.add(new JsonPrimitive(l.getServiceMaterialGroupCode() ));
				row.add(new JsonPrimitive(l.getServiceMaterialGroupDesc() ));
				if(l.getIsStockable()==1) {
					row.add(new JsonPrimitive("Yes" ));
				} else {
					row.add(new JsonPrimitive("No" ));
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
     * @param  display into table.
     * @return ActionForward.
     */
	public ActionForward displayMaterialGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
		try{
			 
			 MasterServiceMaterialGroupTbl bean			=	(MasterServiceMaterialGroupTbl)form;
			 bean            		      				=	dao.getMasterServiceMaterialGroupEntityDetails(bean);
			 request.setAttribute("buttonText","update");
			 request.setAttribute("formBean",bean);
		 } catch (Exception e) {
			 log.error(e);
		}
		    return mapping.findForward("display");
		 }
  
	public ActionForward saveMaterialType(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterMaterialgroupTypeTbl bean 				=	(MasterMaterialgroupTypeTbl) form;
				ArrayList<MasterMaterialgroupTypeTbl> list 		=	dao.checkAvailableMaterialGroupType(bean);
				if(list.size() == 0) {
					boolean saveFlag						    =	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","Material Group Type  Saved successfully  : ");
						return mapping.findForward("success");
					} 
				} else {
					request.setAttribute("status","This Material Group Type  already exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("failure");
	}    
	
	/**
     * To Update the Material Group.
     * @return Action Forward object.
     */
	public ActionForward updateMaterialGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterServiceMaterialGroupTbl bean	=	(MasterServiceMaterialGroupTbl) form;
				ArrayList<MasterServiceMaterialGroupTbl> list	=  	dao.checkAvailableMaterialGroup(bean);
				ArrayList oldList					=	new ArrayList();
				HttpSession	session					=	request.getSession(false);
				ArrayList newList					=	new ArrayList();
				String documentId					=	bean.getServiceMaterialGroupCode();	
				MasterMaterialgroupTypeTbl mmgt     =   new MasterMaterialgroupTypeTbl(); 
				if(request.getParameter("masterMaterialgroupTypeId") != null && !request.getParameter("masterMaterialgroupTypeId").equals("")) {
					mmgt.setMasterMaterialgroupTypeId(Integer.parseInt(request.getParameter("masterMaterialgroupTypeId")));
				} if(request.getParameter("isStockable")!=null) {
					bean.setIsStockable((byte)1);
				} else {
					bean.setIsStockable((byte)0);
				}
			    if(list.size() == 0) {
				    Object[] obj					=	dao.getMaterialGroupDetailsAudit(documentId);
				    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterServiceMaterialGroupTbl.class);
				    oldList 						= 	util.getValuesByTableName("MasterServiceMaterialGroupTbl",obj,hibernateMetadata);		
				    boolean isUpdate       			= 	util.update(bean);
				    if(isUpdate) {
				    	Object[] obj1				=	dao.getMaterialGroupDetailsAudit(documentId);
				    	newList 					= 	util.getValuesByTableName("MasterServiceMaterialGroupTbl",obj1,hibernateMetadata);
				    	ArrayList updateList		=	new ArrayList();			
						int length					=	0;
						if(oldList.size() >= newList.size()) {
							length					=	oldList.size();
						} if(oldList.size() < newList.size()) {
							length					=	newList.size();
						}
						AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList	=	(ArrayList)oldList.get(j);
							ArrayList newtableList	=	(ArrayList)newList.get(j);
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
							util.updateAudit(audit,updateList,request,"master_service_material_group_tbl");
						}
						request.setAttribute("status","Material Group Updated succesfully with Code : "+bean.getServiceMaterialGroupCode());	
					}
			    }else{
			    	request.setAttribute("status","Material Group Description Already Exist");
					request.setAttribute("formBean",bean);
					request.setAttribute("buttonText","update");
					return mapping.findForward("failure");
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
     * To Save Master Service Group to Location  Assignment.
     * @return Action Forward object.
     */
	public ActionForward saveMaterialGroupToLocAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		boolean flag						=	false;
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SgLocationAssignmentTbl bean	= 	(SgLocationAssignmentTbl) form;
				MasterLocationTbl loc 			= 	new MasterLocationTbl();
				MasterServiceMaterialGroupTbl mst=  new MasterServiceMaterialGroupTbl();
				if(request.getParameter("locationId")!= null && request.getParameter("locationId")!= "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				String values[] 				=	request.getParameterValues("materialSerGroupID");			
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						mst. setServiceMaterialGroupId(Integer.parseInt(values[i])); 
						bean.setMasterServiceMaterialGroupTbl(mst);
						flag					=	dao.isMaterialGroupAssignedToLocation(bean);
						if(flag) {
							request.setAttribute("status"," Material  Service Group  Already Assigned  To Another Location");							
							request.setAttribute("formBean",bean);	
							return mapping.findForward("success");
						}
					}
				}			
				if(values.length > 0 && flag == false) {
				   	for(int i=0;i<values.length;i++) {
				   		mst. setServiceMaterialGroupId(Integer.parseInt(values[i])); 
				   		bean.setMasterServiceMaterialGroupTbl(mst);
						util.save(bean);
					}
					request.setAttribute("status","Material Service Group  Assigned to Location  Sucessfully");	
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			log.error(e);
			request.setAttribute("status","Failed to assign Locations");	
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Search Location to Service Entity Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchMaterialGroupToLocAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			SgLocationAssignmentTbl bean	= 	(SgLocationAssignmentTbl) form;
			MasterLocationTbl loc 			= 	new MasterLocationTbl();
			if(request.getParameter("locationId")!= null && request.getParameter("locationId")!= "") {
				loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				bean.setMasterLocationTbl(loc);
			}
			String listOfMaterialGroup		=	dao.searchMaterialGroupToLocation(bean);
			if(!listOfMaterialGroup.equals("")) {
				request.setAttribute("listOfMaterialGroup",listOfMaterialGroup);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","ServiceMaterialGroup are not Assigned for this Location");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	 /**
     * Update MaterialGroup to Location Assignment.
     * @return Action Forward object.
     */
	public ActionForward updateMaterialGroupToLocAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	 	
	 	ArrayList list						=	null;
	 	try{ 
	 		TokenProcessor tp		=	TokenProcessor.getInstance();
	 		if(tp.isTokenValid(request,true)) {
	 			SgLocationAssignmentTbl bean     =	(SgLocationAssignmentTbl)form;
	 			MasterLocationTbl loc 			=	new MasterLocationTbl();
	 			MasterServiceMaterialGroupTbl mst=	new MasterServiceMaterialGroupTbl();
	 			
	 			String values[] 				    =	request.getParameterValues("materialSerGroupID");
	 			if(request.getParameter("locationId")!= null && request.getParameter("locationId")!= "") {
	 				loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
	 				bean.setMasterLocationTbl(loc);
	 			}
	 			if(values!=null){
	 				if(values.length>0){
	 					for(int i=0;i<values.length;i++){
	 						mst.setServiceMaterialGroupId(Integer.parseInt(values[i]));
							bean.setMasterServiceMaterialGroupTbl(mst);
							list 				=	dao.isMaterialGroupAssignedToLocationForUpdate(bean);
							if(list.size()!=0){
								request.setAttribute("status","This Material Group Already Assigned to Location");
								String desc 	=	util.getServiceMaterialDescFromID(Integer.parseInt(values[i]));
								request.setAttribute("LocationID",desc);
								request.setAttribute("formBean",null);	
								break;
							}//if end
	 					}//end for
	 				}//end if values
	 			}
	 			if(list.size()==0) {	
	 				ArrayList oldList			=	dao.getmaterialGroupToLocationDetailsAudit(bean);
	 				
	 				dao.delete(bean);
	 				
	 				if(values.length>0 && list.size()==0) {
	 					for(int i=0;i<values.length;i++) {
	 						mst.setServiceMaterialGroupId(Integer.parseInt(values[i]));
						    bean.setMasterServiceMaterialGroupTbl(mst);
						    util.save(bean);						    
	 					}
	 					ArrayList newList				=	dao.getmaterialGroupToLocationDetailsAudit(bean);
	 					AuditHeaderAssignmentTbl assign =   new AuditHeaderAssignmentTbl();						
	 					for(int j=0;j<oldList.size();j++) {								
	 						Integer oldValue		    =	(Integer)oldList.get(j);
														
							if(!newList.contains(oldValue)) {
								
								assign.setDocumentId(bean.getMasterLocationTbl().getLocationId());
								String locDesc			=	util. getLocationNameFromLocationId(bean.getMasterLocationTbl().getLocationId());
								assign.setDocumentDesc(locDesc);
								assign.setColumnId(oldValue);
								String seName   		=	util.getServiceMaterialDescFromID(oldValue);
								assign.setColumnName(seName);
								assign.setAssigmentDesc("ServiceMaterialGroupName");
								UserProfilesTbl user    =	null;
								HttpSession userSession	=	request.getSession(false);
								if(userSession.getAttribute("LoginUser")!=null) {
									user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
								}
								assign.setUserProfilesTbl(user);
								long serverTime 		=	System.currentTimeMillis(); // Get current server time.
								Date resultdate 		=	new Date(serverTime);
								assign.setGeneratedDate(resultdate);
								util.save(assign);
							}								
	 					}
	 					request.setAttribute("status","Successfully update the Material Group for Location");
						String desc = util.getLocationNameFromLocationId(bean.getMasterLocationTbl().getLocationId()) ;
						request.setAttribute("LocationID",desc);					
						request.setAttribute("formBean",null);
	 				}	
	 			}
	 		}else{
	 			request.setAttribute("status","resubmit");
	 			return mapping.findForward("reSubmit");
	 		}
	 	}catch(Exception e){
	 		log.error(e);
	 		request.setAttribute("status","Fail to update the Assignment material Group to Locaiton");
	 	}
	 	return mapping.findForward("success");
 	} 
 
 	/**
	 * To Reset the Material Group Details.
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
 }