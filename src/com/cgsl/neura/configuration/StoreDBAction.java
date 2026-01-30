package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.AuditHeaderAssignmentTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDeptDocWardTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.StoreAssignmentTbl;
import com.cgsl.neura.bean.StoreUserAssignTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.WardDeptAssignmentTbl;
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
@SuppressWarnings({"unchecked","rawtypes"})
public class StoreDBAction extends DispatchAction{
	public boolean updateFlag 				= 	false;
	Utility util 							= 	Utility.getInstance();
	StoreDAO  dao					    	=	new StoreDAO();
	org.apache.log4j.Logger log				=	Logger.getLogger(StoreDBAction.class);
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
	 * To save store details 
     * @param code object .
     * @return string.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				MasterStoreTbl storevo			=	(MasterStoreTbl)form;			
				MasterCountryTbl countyrVo		=	new MasterCountryTbl();
				MasterStateTbl stateVo			=	new MasterStateTbl();
				MasterLanguageTbl languageVo	=	new MasterLanguageTbl();
				MasterTitleTbl titleVo			=	new MasterTitleTbl();
				HttpSession session			    =	request.getSession(false);
				storevo.setStoreId(null);
				UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				storevo.setGeneratedDate(resultdate);
				storevo.setGeneratedBy(genBy);
				storevo.setGeneratedTime(resultdate);
				storevo.setUpdatedBy(null);
				storevo.setUpdatedDateTime(null);
				if(request.getParameter("countryid")!=null && !request.getParameter("countryid").equals("")){
					countyrVo.setCountryId(Integer.parseInt(request.getParameter("countryid")));
					storevo.setMasterCountryTbl(countyrVo);
				}
				if(request.getParameter("state")!=null && !request.getParameter("state").equals("")){
					stateVo.setStateId(Integer.parseInt(request.getParameter("state")));
					storevo.setMasterStateTbl(stateVo);
				}
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					languageVo.setLanguageId(Integer.parseInt(request.getParameter("language")));
					storevo.setMasterLanguageTbl(languageVo);
				}
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					titleVo.setTitleId(Integer.parseInt(request.getParameter("title")));
					storevo.setMasterTitleTbl(titleVo);
				}
				if(request.getParameter("centeralStore")!=null && !request.getParameter("centeralStore").equals("")){
					storevo.setCenteralStore((byte)1);
				}else{
					storevo.setCenteralStore((byte)0);
				}
				if(request.getParameter("isAssign")!=null && !request.getParameter("isAssign").equals("") ){
					if( storevo.getCenteralStore()==0){
						storevo.setIsAssign((byte)1);
					}else{
						storevo.setIsAssign((byte)0);
					}
				}else{
					storevo.setIsAssign((byte)0);
				}
				
				boolean flag 			    = 	dao.checkAvailability(storevo);
				if(flag) {
					storevo.setStoreCode(storevo.getStoreCode().toUpperCase());
					storevo.setStoreDesc(storevo.getStoreDesc().toUpperCase());
					boolean saveflag       	= 	util.save(storevo);
					
					if(saveflag) {
						request.setAttribute("status","Store created successfully with Code : "+storevo.getStoreCode());
					}else{
						request.setAttribute("status","Failed To Create Store");
					}
				 }else{
					request.setAttribute("status","Store Code/Description Already Exist");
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
	 * To search store details 
     * @return list.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterStoreTbl> storeList									=	new ArrayList<MasterStoreTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		storeList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MasterStoreTbl l : storeList){
				boolean cFlag=false;
				boolean iFlag=false;
				if(l.getCenteralStore()==1){
					cFlag=true;
				}
				if(l.getIsAssign()==1){
					iFlag=true;
				}
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(l.getStoreId()));
				if(l.getStoreCode()!=null){
					row.add(new JsonPrimitive(l.getStoreCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getStoreDesc()!=null){
					row.add(new JsonPrimitive(l.getStoreDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(cFlag));
				row.add(new JsonPrimitive(iFlag));
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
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
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted())
		    	return mapping.findForward("success");
		    else
		    	return null;
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To delete store details by sending storeId
     * @param code integer .
     * @return string.
     */
	public ActionForward delete(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			
			ArrayList list										=	new ArrayList();
			MasterStoreTbl bean									=	(MasterStoreTbl)form;
			StoreDAO dao										=	new StoreDAO();	
			String id											=	request.getParameter("storeId");
			bean.setStoreId(Integer.parseInt(id));
			bean=dao.getStoreDetails(bean);
			util.delete(bean);
			list												= 	util.search("MasterStoreTbl");
			request.setAttribute("storeList",list);		
			request.setAttribute("formBean",bean);
			String s											=	"";
			s													=	"Store Id deleted successfully"+bean.getStoreDesc();
			request.setAttribute("storeStatus",s);	
		}catch(Exception e){
		  e.printStackTrace();
		}
		return mapping.findForward("success");	   
	}
	
	/**
	 * To display store details by sending storeId 
     * @param code integer .
     * @return string.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterStoreTbl bean									=	(MasterStoreTbl)form;
			StoreDAO dao										=	new StoreDAO();	
			String storeid										=	request.getParameter("storeId");
			bean.setStoreId(Integer.parseInt(storeid));
			bean=dao.getStoreDetails(bean);
			request.setAttribute("buttonText",new String("update"));
			request.setAttribute("formBean",bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
	
	/**
	 * To update store details  
     * @param code object .
     * @return string.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{	
				
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterStoreTbl vo									=	(MasterStoreTbl)form;
				StoreDAO  dao										=	new StoreDAO();
				MasterCountryTbl countyrVo							=	new MasterCountryTbl();
				MasterStateTbl stateVo								=	new MasterStateTbl();
				MasterLanguageTbl languageVo						=	new MasterLanguageTbl();
				MasterTitleTbl titleVo								=	new MasterTitleTbl();
				vo.setStoreCode(vo.getStoreCode().toUpperCase());
				vo.setStoreDesc(vo.getStoreDesc().toUpperCase());
				if(request.getParameter("countryid")!=null && !request.getParameter("countryid").equals("")){
					countyrVo.setCountryId(Integer.parseInt(request.getParameter("countryid")));
					vo.setMasterCountryTbl(countyrVo);
				}
				if(request.getParameter("state")!=null && !request.getParameter("state").equals("")){
					stateVo.setStateId(Integer.parseInt(request.getParameter("state")));
					vo.setMasterStateTbl(stateVo);
				}
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					languageVo.setLanguageId(Integer.parseInt(request.getParameter("language")));
					vo.setMasterLanguageTbl(languageVo);
				}
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					titleVo.setTitleId(Integer.parseInt(request.getParameter("title")));
					vo.setMasterTitleTbl(titleVo);
				}
				if(request.getParameter("centeralStore")!=null && !request.getParameter("centeralStore").equals("")){
					vo.setCenteralStore((byte)1);
				}else{
					vo.setCenteralStore((byte)0);
				}
				if(request.getParameter("isAssign")!=null && !request.getParameter("isAssign").equals("") ){
					if( vo.getCenteralStore()==0){
						vo.setIsAssign((byte)1);
					}else{
						vo.setIsAssign((byte)0);
					}
				}else{
					vo.setIsAssign((byte)0);
				}
				boolean flag	=  	dao.checkAvailability(vo);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					vo.setUpdatedBy(genBy);
					vo.setUpdatedDateTime(resultdate);
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						vo.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						vo.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						vo.setGeneratedBy(request.getParameter("genBy"));
					}
					boolean saveFlag			=	util.update(vo);
					
					if(saveFlag) {
						request.setAttribute("status","Store Updated Successfully With Code: "+vo.getStoreCode());
					}else{
						request.setAttribute("status","Store Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Store Already Exist");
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
	/*Assignment of store and location methods*/
	/**
	 * To save store and location assignment details  
     * @param code object .
     * @return string.
     */
	public ActionForward savestore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
   		
   		try{ 
   			TokenProcessor tp		=	TokenProcessor.getInstance();
   			if(tp.isTokenValid(request,true)) {
	   			StoreAssignmentTbl storeAssignVo			 		=	new StoreAssignmentTbl();
	   			MasterLocationTbl location							=	new MasterLocationTbl();
	   			MasterStoreTbl store								=	new MasterStoreTbl();
	   			Integer locationId									=	0;
	   			int len												=	0;
	   			boolean	centralFlag									=	false;
	   			if(request.getParameter("locid")!=null && !request.getParameter("locid").equals("")){
	   				locationId=Integer.parseInt(request.getParameter("locid"));
	   				location.setLocationId(locationId);
	   			}
	   			storeAssignVo.setMasterLocationTbl(location);
				boolean flag 										= 	dao.checkRecordAvailability(storeAssignVo);
				if(!flag) {
					String values[] 								=	request.getParameterValues("storeId");
					if(values.length>1) {
						for(int i=0;i<values.length;i++) {
							store.setStoreId(Integer.parseInt((values[i])));
							centralFlag 							= 	dao.checkCentralStore(store);
							if(centralFlag) {
								len									=	len+1;
							}
						}
						if(len > 1) {
							request.setAttribute("Success","Only One Central Store to be Assigned for Location");
							return mapping.findForward("success");
						}
					}
					if(values.length>0) {
						for(int i=0;i<values.length;i++) {
							store.setStoreId(Integer.parseInt((values[i])));
							storeAssignVo.setMasterStoreTbl(store);
							util.save(storeAssignVo);
							dao.updateStoreStatus(store);
						}
						request.setAttribute("Success","Successfully assign Stores to Location : ");
						String desc 								= 	util.getLocationNameFromLocationId(storeAssignVo.getMasterLocationTbl().getLocationId());
						request.setAttribute("locationId",desc);
						request.setAttribute("divisionAssignBean",null);	 
					}	
				} else {
					request.setAttribute("Success","Stores Already Assigned To Location");							
					request.setAttribute("divisionAssignBean",storeAssignVo);	
					return mapping.findForward("success");
				}
   			}else{
   				request.setAttribute("status","resubmit");
   				return mapping.findForward("reSubmit");
   			}
   		} catch(Exception e) {
			e.printStackTrace();
			request.setAttribute("Success","Fail to assign Stores");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To search store based on location  
     * @param code object .
     * @return string.
     */
	public ActionForward searchstore(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			StoreAssignmentTbl storeAssignVo 					= 	new StoreAssignmentTbl();
			MasterLocationTbl location							=	new MasterLocationTbl();
			Integer locationId									=	0;
			if(request.getParameter("locid")!=null && !request.getParameter("locid").equals("")){
				locationId=Integer.parseInt(request.getParameter("locid"));
				location.setLocationId(locationId);
			}
			storeAssignVo.setMasterLocationTbl(location);
			String listOfParameters 							= 	dao.searchAssignedStores(storeAssignVo);
			if(!listOfParameters.equals("")){
				request.setAttribute("ListOfDivisions",listOfParameters);
				request.setAttribute("update","update");
			}else{
			  request.setAttribute("Success","There are no Stores for this Location :");
			  String desc 										= 	util.getLocationNameFromLocationId(storeAssignVo.getMasterLocationTbl().getLocationId());
			  request.setAttribute("locationId",desc);
		  }
		  request.setAttribute("divisionAssignBean",storeAssignVo);
			}catch(Exception e){e.printStackTrace();}
		 return mapping.findForward("success");
	} 
	
	/**
	 * To update store and location assignment details  
     * @param code object .
     * @return string.
     */
	public ActionForward updatestore(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				StoreAssignmentTbl  storeAssignVo 					= 	new StoreAssignmentTbl();
				MasterLocationTbl location							=	new MasterLocationTbl();
				MasterStoreTbl store								=	new MasterStoreTbl();
				Integer locationId									=	0;
				int len												=	0;
	   			boolean	centralFlag									=	false;
				if(request.getParameter("locid")!=null && !request.getParameter("locid").equals("")){
					locationId										=	Integer.parseInt(request.getParameter("locid"));
					location.setLocationId(locationId);
				}
				storeAssignVo.setMasterLocationTbl(location);
				ArrayList oldList									=	dao.getLoctoStoreDetailsAudit(storeAssignVo);
				dao.delete(storeAssignVo);
				String values[] 									=	request.getParameterValues("storeId");
				if(values.length>1) {
					for(int i=0;i<values.length;i++) {
						store.setStoreId(Integer.parseInt((values[i])));
						centralFlag 							= 	dao.checkCentralStore(store);
						if(centralFlag) {
							len									=	len+1;
						}
					}
					if(len > 1) {
						request.setAttribute("Success","Only One Central Store to be Assigned for Location");
						return mapping.findForward("success");
					}
				}
				if(values.length>0){
					for(int i=0;i<values.length;i++){
						store.setStoreId(Integer.parseInt(values[i]));
						storeAssignVo.setMasterStoreTbl(store);
						util.save(storeAssignVo);
					}
					ArrayList newList								=	dao.getLoctoStoreDetailsAudit(storeAssignVo);
					AuditHeaderAssignmentTbl assign 				=   new AuditHeaderAssignmentTbl();						
					for(int j=0;j<oldList.size();j++) {								
						Integer oldValue		    				=	(Integer)oldList.get(j);
						if(!newList.contains(oldValue)) {
							assign.setDocumentId(storeAssignVo.getMasterLocationTbl().getLocationId());
							String locName							=	util.getLocationNameFromLocationId(storeAssignVo.getMasterLocationTbl().getLocationId());
							assign.setDocumentDesc(locName);
							//assign.setColumnId(oldValue);
							String storeName						=	util.getStoreDescFromStoreId(oldValue);
							assign.setColumnName(storeName);
							assign.setAssigmentDesc("StoreName");
							UserProfilesTbl user=null;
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
					request.setAttribute("Success","Successfully assign Stores  to Location : ");
					String desc 									= 	util.getLocationNameFromLocationId(storeAssignVo.getMasterLocationTbl().getLocationId());
					request.setAttribute("locationId",desc);	 
				}
				request.setAttribute("divisionAssignBean",null);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
			request.setAttribute("Success","Fail to assign Stores");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To reset store and location assignment page  
     * @param code object .
     * @return divisionAssignBean.
     */
	public ActionForward resetstore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			request.setAttribute("divisionAssignBean",null);
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/*Assignment of ward to department assignment methods*/
	/**
	 * To save ward and department assignment details  
     * @param code object .
     * @return string.
     */
	public ActionForward saveWardAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				WardDeptAssignmentTbl wardAssignVo 					= 	new WardDeptAssignmentTbl();
				MasterDepartmentTbl deptVo							=	new MasterDepartmentTbl();
				MasterWardTbl wardVo								=	new MasterWardTbl();
				Integer wardId										=	null;
				if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
					wardId											=	Integer.parseInt(request.getParameter("wardID"));
				}
				
				wardVo.setWardId(wardId);
				wardAssignVo.setMasterWardTbl(wardVo);
				boolean deptFlag									=	false;
				String values[] 									=	request.getParameterValues("department");
					if(values.length>0){
						for(int i=0;i<values.length;i++){
							deptFlag=dao.checkWardFlag(wardId,Integer.parseInt(values[i]));
							if(!deptFlag){
								break;
							}
						}  
					}
				if(deptFlag){
					if(values.length>0){
						for(int i=0;i<values.length;i++){
							deptVo.setDeptId(Integer.parseInt(values[i]));
							wardAssignVo.setMasterDepartmentTbl(deptVo);
							util.save(wardAssignVo);
						}  
						request.setAttribute("Success","Successfully Assigned  Departments To Ward ");
						request.setAttribute("departmentAssignBean",null);	
					}
				}else{
					request.setAttribute("Success","Ward Assignment Already Done");
					request.setAttribute("departmentAssignBean",null);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
			request.setAttribute("Success","Fail to assign Divisions");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To search ward based on department  
     * @param code object .
     * @return string.
     */
	public ActionForward searchWardAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 try{
			 WardDeptAssignmentTbl wardAssignVo 				= 	new WardDeptAssignmentTbl();
			 MasterWardTbl deptVo								=	new MasterWardTbl();
			 Integer deptId										=	0;
			 if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
				 deptId											=	Integer.parseInt(request.getParameter("wardID"));
			 }
			 deptVo.setWardId(deptId);
			 wardAssignVo.setMasterWardTbl(deptVo);
			 String listOfParameters 							= 	dao.searchWardAssignment(wardAssignVo);
			 
			 if(!listOfParameters.equals("")){				
				 request.setAttribute("ListOfDivisions",listOfParameters);
				 request.setAttribute("update","update");
			 }else{
				 request.setAttribute("Success","There Are No Departments For Ward");
			 }
			 request.setAttribute("departmentAssignBean",wardAssignVo);
		 }catch(Exception e){e.printStackTrace();}
		 return mapping.findForward("success");
	}
	
	/**
	 * To update ward and department assignment details  
     * @param code object .
     * @return string.
     */
	 public ActionForward updateWardAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 try{ 	
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) { 
				 WardDeptAssignmentTbl wardAssignVo 				= 	new WardDeptAssignmentTbl();
				 MasterDepartmentTbl deptVo							=	new MasterDepartmentTbl();
				 MasterWardTbl wardVo								=	null;
				 Integer wardId										=	0;
				 if(request.getParameter("wardID")!=null && !request.getParameter("wardID").equals("")){
					 wardVo				=	new MasterWardTbl();
					 wardId				=	Integer.parseInt(request.getParameter("wardID"));
					 wardVo.setWardId(wardId);
				 }
				 wardAssignVo.setMasterWardTbl(wardVo);
				 String values[]	 								=	request.getParameterValues("department");
				boolean updateFlag									=	true;
				
				 if(updateFlag){
					 ArrayList oldList									=	dao.getDepttoWardDetailsAudit(wardAssignVo);
					 dao.deleteWardAssignment(wardAssignVo);
					 if(values.length>0){
						 for(int i=0;i<values.length;i++){
							 deptVo.setDeptId(Integer.parseInt(values[i]));
							 wardAssignVo.setMasterDepartmentTbl(deptVo);
							 util.save(wardAssignVo);
						 }
						 ArrayList newList								=	dao.getDepttoWardDetailsAudit(wardAssignVo);
							AuditHeaderAssignmentTbl assign 			=   new AuditHeaderAssignmentTbl();						
							for(int j=0;j<oldList.size();j++) {								
								Integer oldValue		    			=	(Integer)oldList.get(j);
								if(!newList.contains(oldValue)) {
									assign.setDocumentId(wardAssignVo.getMasterDepartmentTbl().getDeptId());
									String deptName						=	util.getDepartmentNameFromDepartmentId(wardAssignVo.getMasterDepartmentTbl().getDeptId());
									assign.setDocumentDesc(deptName);
									String oldDept						=	util.getDepartmentNameFromDepartmentId(oldValue);
									assign.setColumnName(oldDept);
									assign.setAssigmentDesc("WardName");
									UserProfilesTbl user=null;
									HttpSession userSession				=	request.getSession(false);
									if(userSession.getAttribute("LoginUser")!=null){
										user							=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
									}
									assign.setUserProfilesTbl(user);
									long serverTime 					= 	System.currentTimeMillis(); // Get current server time.
									Date resultdate 					= 	new Date(serverTime);
									assign.setGeneratedDate(resultdate);
									util.save(assign);
								}								
							}
						 request.setAttribute("Success"," Updated Successfully Assigned Departments To Ward");
					}
					 request.setAttribute("departmentAssignBean",null);
				 }
			 }else{
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			 }
		 }catch(Exception e){
			 e.printStackTrace();
			 request.setAttribute("Success","Failed To Assign Departments");
		 }
		 return mapping.findForward("success");
	 }
	 
	 /**
	 * To reset ward and department assignment page  
     * @param code object .
     * @return divisionAssignBean.
     */
	public ActionForward resetWard(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			request.setAttribute("departmentAssignBean",null);
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Employee To Ward Assignment
	/**
	 * To Save Employee to Ward Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveEmployeeToWardAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		boolean flag						=	false;
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				MasterDeptDocWardTbl bean 		= 	(MasterDeptDocWardTbl)form;
				EmpDetailsTbl emp				=	new EmpDetailsTbl();
				MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
				MasterWardTbl wrd				= 	new MasterWardTbl();
				if(request.getParameter("employeeId") != null && request.getParameter("employeeId") != "") {
					emp			=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
				} 
				bean.setEmpDetailsTbl(emp);
				if(request.getParameter("departmentId") != null && request.getParameter("departmentId") != "") {
					dep			=	new MasterDepartmentTbl();
					dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				}
				bean.setMasterDepartmentTbl(dep);
				String values[] 				=	request.getParameterValues("wardId");
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						wrd.setWardId(Integer.parseInt(values[i]));
						bean.setMasterWardTbl(wrd);
						flag					=	dao.isWardAssignedToEmp(bean);
						if(flag) {
							request.setAttribute("status","Ward Already Assigned To Employee");							
							//request.setAttribute("formBean",bean);	
							return mapping.findForward("success");
						}
					}
				}			
				if(values.length > 0 && flag == false) {
				   	for(int i=0;i<values.length;i++) {
				   		wrd.setWardId(Integer.parseInt(values[i]));
				   		bean.setMasterWardTbl(wrd);
				   		bean.setGeneratedBy(genBy);
						util.save(bean);
					}
					request.setAttribute("status","Wards Assigned to Employee Sucessfully");	
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Failed to assign Wards To Employee");	
		}
		return mapping.findForward("success");
	}

	/**
	 * To Search Employee to Ward Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchEmployeeToWardAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try { 
			MasterDeptDocWardTbl bean 		= 	(MasterDeptDocWardTbl)form;
			EmpDetailsTbl emp				=	new EmpDetailsTbl();
			MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
			if(request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
				emp.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
				bean.setEmpDetailsTbl(emp);
			} if(request.getParameter("departmentId") != null && !request.getParameter("departmentId").equals("")) {
				dep.setDeptId(Integer.parseInt(request.getParameter("departmentId")));
				bean.setMasterDepartmentTbl(dep);
			}
			String listOfWards 				= 	dao.searchEmployeeToWardAssign(bean);
			
			if(!listOfWards.equals("")) {
				request.setAttribute("listOfWards",listOfWards);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Wards Are Not Assigned For This Employee");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e) {
			e.printStackTrace();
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
	public ActionForward updateEmployeeToWardAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				MasterDeptDocWardTbl bean 		= 	(MasterDeptDocWardTbl)form;
				EmpDetailsTbl emp				=	new EmpDetailsTbl();
				MasterDepartmentTbl dep			=	new MasterDepartmentTbl();
				MasterWardTbl wrd				= 	new MasterWardTbl();
				if(request.getParameter("tempEmployeeId") != null && !request.getParameter("tempEmployeeId").equals("")) {
					emp				=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("tempEmployeeId")));
				}
				bean.setEmpDetailsTbl(emp);
				if(request.getParameter("tempDepartmentId") != null && !request.getParameter("tempDepartmentId").equals("")) {
					dep			=	new MasterDepartmentTbl();
					dep.setDeptId(Integer.parseInt(request.getParameter("tempDepartmentId")));
				}
				bean.setMasterDepartmentTbl(dep);
				String values[] 				=	request.getParameterValues("wardId");
				dao.deleteEmployeeToWardAssign(bean);
				if(values != null) {
					if(values.length > 0) {
						for(int i=0;i<values.length;i++) {
							wrd.setWardId(Integer.parseInt(values[i]));
							bean.setMasterWardTbl(wrd);
							bean.setGeneratedBy(genBy);
							util.save(bean);
						}
					}
				}	
				request.setAttribute("status","Successfully Updated the Wards to Employee");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Fail to assign Wards");
		}
		return mapping.findForward("success");
	}
	

	public ActionForward updateUserWiseStore(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try {
			
			Integer userId=Integer.parseInt(request.getParameter("userId"));
			Integer storeId=Integer.parseInt(request.getParameter("storeId"));
			
			
			if(userId!=null && storeId!=null){
				int a = dao.updateStoreUser(userId,storeId);
				if(a==1){
					request.setAttribute("status","User Sucessfully Updated");
				}
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Failed to Update");
		}
		
		return mapping.findForward("success");
	}
	//added by saipriya for save update and search assign user store
public ActionForward saveStoreUser(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
   		
   		try{ 
   			HttpSession session			=	request.getSession(false);
   			boolean		itemflag			    =	false;
   			UserProfilesTbl user1	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
   			TokenProcessor tp		=	TokenProcessor.getInstance();
   			String genBy				=	user1.getUserName()+"-";
   			if(user1.getEmpDetailsTbl()!=null ){
   				genBy				=	util.getDoctorFullName(user1.getEmpDetailsTbl());
   			}
   			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
   			java.util.Date resultdate 	    =	new java.util.Date(serverTime);
   			if(tp.isTokenValid(request,true)) {
	   			StoreUserAssignTbl bean			 		=	new StoreUserAssignTbl();
	   			UserProfilesTbl user							=	new UserProfilesTbl();
	   			MasterStoreTbl store								=	new MasterStoreTbl();
	   			request.getParameter("storeId");
	   			if(request.getParameter("storeId") != null && !request.getParameter("storeId").equals("")){
	   					
	   			}
	   			String values[] 								=	request.getParameterValues("storeId");
				if(values.length>0) {
					for(int i=0;i<values.length;i++) {
						store.setStoreId(Integer.parseInt((values[i])));
						bean.setMasterStoreTbl(store);
					}
				}
	   			if(request.getParameter("userId") != null && !request.getParameter("userId").equals("")) {
					user = new UserProfilesTbl();
					user.setUserId(Integer.parseInt(request.getParameter("userId")));
				}
				bean.setUserProfilesTbl(user);
				bean.setIpAddress(util.getClientIpAddress(request));
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setUpdatedBy(null);
				bean.setUpdatedDate(null);
				boolean flag		= 	true;
				flag				=	dao.checkAvailability1(bean);
				if(!flag){
					itemflag=util.save(bean);
					if(itemflag){
						request.setAttribute("status","Successfully assign Stores to User");
						request.setAttribute("formBean",null);	
					}else{
						request.setAttribute("status","Failed to assign Stores to User");
					}
				}else{
					
					request.setAttribute("status","Stores Already Assigned To User");
					request.setAttribute("formBean",bean);	
					return mapping.findForward("success");
					}
   			}else{
   				request.setAttribute("status","resubmit");
   				return mapping.findForward("reSubmit");
   			}
   		} catch(Exception e) {
			e.printStackTrace();
			request.setAttribute("status","Fail to assign User");
		}
		return mapping.findForward("success");
	}
public ActionForward updateStoreToUserAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	
	try { 
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user1	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user1.getUserName()+"-";
		if(user1.getEmpDetailsTbl()!=null ){
			genBy				=	util.getDoctorFullName(user1.getEmpDetailsTbl());
		}
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		TokenProcessor tp						=	TokenProcessor.getInstance(); 
		if(tp.isTokenValid(request,true)) {
			StoreUserAssignTbl bean = new StoreUserAssignTbl();
			UserProfilesTbl user = null;
			MasterStoreTbl str = null;
			if(request.getParameter("userId") != null && !request.getParameter("userId").equals("")) {
				user = new UserProfilesTbl();
				user.setUserId(Integer.parseInt(request.getParameter("userId")));
			}
			bean.setUserProfilesTbl(user);
			bean.setUpdatedBy(genBy);
			bean.setUpdatedDate(resultdate);
			String values[] 				= 	request.getParameterValues("storeId");
			dao.deleteStoreToUserAssign(bean);
			if(values != null) {
				if(values.length > 0) {
					for(int i=0;i<values.length;i++) {
						str = new MasterStoreTbl();
						str.setStoreId(Integer.parseInt(values[i]));
						bean.setMasterStoreTbl(str);
						util.save(bean);
					}
				}
			}
			request.setAttribute("status","Successfully Updated the Store to User");
			request.setAttribute("formBean",bean);	
			
		} else {
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	} catch(Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
		request.setAttribute("status","Failed to update Store");
	}
	return mapping.findForward("assignStoreToUser");
}
public ActionForward searchStoreUser(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	
	try{ 
		StoreUserAssignTbl bean	= 	new StoreUserAssignTbl();
		UserProfilesTbl user = null;
		if(request.getParameter("userId") != null && !request.getParameter("userId").equals("")) {
			user = new UserProfilesTbl();
			user.setUserId(Integer.parseInt(request.getParameter("userId")));
		}
		bean.setUserProfilesTbl(user);
		String listOfParameters			=	dao.searchStoreToUserAssign(bean);
		if(!listOfParameters.equals("")) {
			request.setAttribute("listOfParamVec",listOfParameters);
			request.setAttribute("buttonText","update");
		} else {
			request.setAttribute("status","Stores are not Assigned to this User");	
		}
		request.setAttribute("formBean",bean);
	} catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("assignStoreToUser");
}
//end
}