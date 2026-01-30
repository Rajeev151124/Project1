package com.cgsl.neura.configuration;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AuditHeaderAssignmentTbl;
import com.cgsl.neura.bean.DepartmentDivisionAssignmentTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDivisionTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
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
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class DepartmentDBAction extends DispatchAction{
	org.apache.log4j.Logger log			=	Logger.getLogger(DepartmentDBAction.class);
	DepartmentDAO dao		    		= 	new DepartmentDAO();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
     * @param saving department .
     * @return String message.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		           =	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterDepartmentTbl bean   	   =	(MasterDepartmentTbl)form;
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				EmpDetailsTbl emp			   =	null;
				MasterMaterialGroupSpTbl  grp  =    null;
				if(request.getParameter("hod")!=null && !request.getParameter("hod").equals("")){
					emp			=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("hod").toString()));
				}
				bean.setEmpDetailsTbl(emp);
				if(request.getParameter("materialGroup")!=null && !request.getParameter("materialGroup").equals("")){
					grp =new MasterMaterialGroupSpTbl();
					grp.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup").toString()));
				}
				bean.setMasterMaterialGroupSpTbl(grp);
				//added by sagar
				if(request.getParameter("clinicalDeptY")!=null && !request.getParameter("clinicalDeptY").equals("")){
					bean.setIsClinicalFlag(1);
				}
				else{
					bean.setIsClinicalFlag(0);
				}
				 boolean flag 			    = 	dao.checkAvailability(bean);
				if(flag) {
					// Added by Anilkumar 
					final Properties imgProperty = new Properties();
					 final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
					 try {
	                   imgProperty.load(inStream);
	               }
	               catch (IOException e) {
	                   e.printStackTrace();
	               }
					 final String imgPath = imgProperty.getProperty("departmentImages");
	                 final File master = new File(imgPath);
	                 if (!master.exists()) {
	                     master.mkdir();
	                 }
	                 final String patPath = imgPath;
	                 final File f = new File(patPath);
	                 if (!f.exists()) {
	                     f.mkdir();
	                 }
	             	final FormFile myFile 					= 	bean.getFile1();
	             	if(myFile != null && !myFile.getFileName().equals("")) {
	             		  
						  final String uploadFileName = myFile.getFileName();
	                      final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
	                      final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
	                      bean.setEmpImage(myFile.getFileData());
						  bean.getFile1().destroy();
	                      String fileName = "";
	                      if (fileExt2.equals(".jpeg")) {
	                          fileName = bean.getDeptId() + fileExt2;
	                      }
	                      else {
	                          fileName = bean.getDepartmentDesc() + fileExt;
	                      }
	                      if (!fileName.equals("")) {
	                          final File fileToCreate = new File(patPath, fileName);
	                    //      fileToCreate.deleteOnExit();
	                          final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
	                          fileOutStream.write(myFile.getFileData());
	                          fileOutStream.flush();
	                          fileOutStream.close();
	                      }
	                     
					} 
					bean.setDepartmentCode(bean.getDepartmentCode().toUpperCase());
					bean.setDepartmentDesc(bean.getDepartmentDesc().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Department created successfully with Code : "+bean.getDepartmentCode());
					}else{
						request.setAttribute("status","Failed To Create Department");
					}
				 }else{
					request.setAttribute("status","Department Code/Description Already Exist");
				 }	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			request.setAttribute("Success","Transaction Failed");
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");	
				
		}
	/**
     * @param search departments .
     * @return list.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterDepartmentTbl> list	=	new ArrayList<MasterDepartmentTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDept(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterDepartmentTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getDeptId()));
				if(l.getDepartmentCode()!=null){
					row.add(new JsonPrimitive(l.getDepartmentCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDepartmentDesc()!=null){
					row.add(new JsonPrimitive(l.getDepartmentDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTbl()!=null && l.getEmpDetailsTbl().getFirstName()!=null){
					row.add(new JsonPrimitive(l.getEmpDetailsTbl().getFirstName().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterMaterialGroupSpTbl()!=null ){
					row.add(new JsonPrimitive(l.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}if(l.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
						row.add(new JsonPrimitive(""));
				}if(l.getUpdatedBy()!=null){
						row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
						row.add(new JsonPrimitive(""));
				}if(l.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
						row.add(new JsonPrimitive(""));
				}if(l.getUpdatedDateTime()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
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
		    if(!response.isCommitted()){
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
     * @param display selected department.
     * @return MasterDepartmentTbl.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterDepartmentTbl bean	=  null;
		try{
		    if(request.getParameter("deptId")	 != null && !request.getParameter("deptId").equals("")) {
			 bean	=	(MasterDepartmentTbl) util.getObject("MasterDepartmentTbl","deptId", "",0, Long.parseLong(request.getParameter("deptId")));
		     }
		     request.setAttribute("departmentFormBean", bean);
		     request.setAttribute("buttonText","update");
		
		 }catch(Exception e){
			log.error(e);
		   }
	    return mapping.findForward("display");
	 }
	/**
     * @param updating department .
     * @return String message.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
			MasterDepartmentTbl bean       =	(MasterDepartmentTbl)form;
			if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
				bean.setDeptId(Integer.parseInt(request.getParameter("deptId")));
			}
			EmpDetailsTbl emp			   =	null;
			MasterMaterialGroupSpTbl  grp  =    null;
			if(request.getParameter("hod")!=null && !request.getParameter("hod").equals("")){
				emp			=	new EmpDetailsTbl();
				emp.setEmployeeId(Long.parseLong(request.getParameter("hod").toString()));
			}
			bean.setEmpDetailsTbl(emp);
			if(request.getParameter("materialGroup")!=null && !request.getParameter("materialGroup").equals("")){
				grp =new MasterMaterialGroupSpTbl();
				grp.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup").toString()));
			}
			bean.setMasterMaterialGroupSpTbl(grp);
			//added by sagar
			if(request.getParameter("clinicalDeptY")!=null && !request.getParameter("clinicalDeptY").equals("")){
				bean.setIsClinicalFlag(1);
			}
			else{
				bean.setIsClinicalFlag(0);
			}
			if(bean.getFile1()!=null && !bean.getFile1().equals("")){
				FormFile myFile 					= 	bean.getFile1();
				if(myFile != null && !myFile.getFileName().equals("")) {
				    bean.setEmpImage(myFile.getFileData());
				    bean.getFile1().destroy();
				}
			}else{
				bean.setFile1(null);
			}
			boolean flag	=  	dao.checkAvailability(bean);
			if(flag) {
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		  		String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setDepartmentCode(bean.getDepartmentCode().toUpperCase());
				bean.setDepartmentDesc(bean.getDepartmentDesc().toUpperCase());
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
					request.setAttribute("status","Department Updated Successfully With Department Code: "+bean.getDepartmentCode());
				}else{
					request.setAttribute("status","Department Failed TO Update");
				}
			} else {
				
				request.setAttribute("status","Department Already Exist");
			} 
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		     }
	   }catch(Exception e){
		request.setAttribute("Success","Transaction Failed");
		log.error(e);
		return mapping.findForward("failure");
	}
	}
				
	/* Department Division assignment methods*/
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward divisionDepartmentSave(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		  try{ 
			  TokenProcessor tp		=	TokenProcessor.getInstance();
			  if(tp.isTokenValid(request,true)) {
				  DepartmentDivisionAssignmentTbl deptDivVo 	= 	new DepartmentDivisionAssignmentTbl();
				  MasterDepartmentTbl deptTbl					=	new MasterDepartmentTbl();
				  MasterDivisionTbl divTbl					    =	new MasterDivisionTbl();
				  MasterServiceEntityTbl serTbl				    =	new MasterServiceEntityTbl();
				  MasterLocationTbl locTbl					    =	new MasterLocationTbl();
				  Integer serviceEntityId						=	0;
				  Integer locationId							=	0;
				  Integer divisionId							=	0;
				  if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					  serviceEntityId							=	Integer.parseInt(request.getParameter("serviceEntity"));
					  serTbl.setServiceEntityId(serviceEntityId);
				  }
				  if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					  locationId								=	Integer.parseInt(request.getParameter("locationId"));
					  locTbl.setLocationId(locationId);
				  }
				  if(request.getParameter("divisionID")!=null && !request.getParameter("divisionID").equals("")){
					  divisionId								=	Integer.parseInt(request.getParameter("divisionID"));
					  divTbl.setDivisionId(divisionId);
				  }
				  deptDivVo.setMasterServiceEntityTbl(serTbl);
				  deptDivVo.setMasterLocationTbl(locTbl);
				  deptDivVo.setMasterDivisionTbl(divTbl);
				  boolean flag = dao.checkRecordAvailability(deptDivVo);
				  if(!flag){
					  String values[] 						=	request.getParameterValues("departmentId");
					  if(values.length>0){
						  for(int i=0;i<values.length;i++){
							  deptTbl.setDeptId(Integer.parseInt(values[i]));
							  deptDivVo.setMasterDepartmentTbl(deptTbl);
							  util.save(deptDivVo);
						  }
						  request.setAttribute("Success","Successfully assigned Departments to Division");
						  String desc 						= 	util.getDivisionNameFromDivisionId(deptDivVo.getMasterDivisionTbl().getDivisionId());
						  request.setAttribute("divName",desc);
						  request.setAttribute("departmentAssignBean",null);	 
					  }
				  }	  
				  else{
					  request.setAttribute("Success"," Departments Exist for this Division : ");
					  String desc 							= 	util.getDivisionNameFromDivisionId(deptDivVo.getMasterDivisionTbl().getDivisionId());
					  request.setAttribute("divName",desc);
					  request.setAttribute("departmentAssignBean",null);	 
				  }
			  }else{
				  request.setAttribute("status","resubmit");
				  return mapping.findForward("reSubmit");
			  }
		  }catch(Exception e){
			  request.setAttribute("Success","Transaction Failed");
			  log.error(e);
		  }
		  return mapping.findForward("success");
	}
		/**
		 * @param paramVO
		 * returns 
		 */
		public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{ 
			 request.setAttribute("departmentAssignBean",null);
		   	}catch(Exception e){
		   		request.setAttribute("Success","Transaction Failed");
				log.error(e);
		   	}
		 return mapping.findForward("success");
	   }
		/**
		 * @param paramVO
		 * returns list 
		 */
	   public ActionForward divisionDepartmentSearch(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		   
		   try{
			  DepartmentDivisionAssignmentTbl deptDivVo = 	new DepartmentDivisionAssignmentTbl();
			  MasterDivisionTbl divTbl					=	new MasterDivisionTbl();
			  MasterServiceEntityTbl serTbl				=	new MasterServiceEntityTbl();
			  MasterLocationTbl locTbl					=	new MasterLocationTbl();
			  Integer serviceEntityId					=	0;
			  Integer locationId						=	0;
			  Integer divisionId						=	0;
			  if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
				  serviceEntityId						=	Integer.parseInt(request.getParameter("serviceEntity"));
				  serTbl.setServiceEntityId(serviceEntityId);
			  }
			  if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
				  locationId							=	Integer.parseInt(request.getParameter("locationId"));
				  locTbl.setLocationId(locationId);
			  }
			  if(request.getParameter("divisionID")!=null && !request.getParameter("divisionID").equals("")){
				  divisionId							=	Integer.parseInt(request.getParameter("divisionID"));
				  divTbl.setDivisionId(divisionId);
			  }
			  deptDivVo.setMasterServiceEntityTbl(serTbl);
			  deptDivVo.setMasterLocationTbl(locTbl);
			  deptDivVo.setMasterDivisionTbl(divTbl);
			  String listOfParameters 					= 	dao.search(deptDivVo);
			  if(!listOfParameters.equals("")){
				  request.setAttribute("ListOfDepartments",listOfParameters);
				  request.setAttribute("update","update");
			  }else{
				  request.setAttribute("Success","There are no Departments for this Division : ");
				  String desc 							= 	util.getDivisionNameFromDivisionId(deptDivVo.getMasterDivisionTbl().getDivisionId());
				  request.setAttribute("divName",desc);
			  }
			  request.setAttribute("departmentAssignBean",deptDivVo);
		  }catch(Exception e){
			  request.setAttribute("Success","Transaction Failed");
			  log.error(e);
		  }
		  return mapping.findForward("success");
		}
	   /**
		 * @param paramVO
		 * returns Sting 
		 */
	   	public ActionForward divisionDepartmentUpdate(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	   		
	   		try{
	   			TokenProcessor tp		=	TokenProcessor.getInstance();
	   			if(tp.isTokenValid(request,true)) {
		   			  DepartmentDivisionAssignmentTbl deptDivVo = new DepartmentDivisionAssignmentTbl();
					  MasterDepartmentTbl deptTbl				=	new MasterDepartmentTbl();
					  MasterDivisionTbl divTbl					=	new MasterDivisionTbl();
					  MasterServiceEntityTbl serTbl				=	new MasterServiceEntityTbl();
					  MasterLocationTbl locTbl					=	new MasterLocationTbl();
					  Integer serviceEntityId					=	0;
					  Integer locationId						=	0;
					  Integer divisionId						=	0;
					  if(request.getParameter("tempServiceEntity")!=null && !request.getParameter("tempServiceEntity").equals("")){
						  serviceEntityId						=	Integer.parseInt(request.getParameter("tempServiceEntity"));
						  serTbl.setServiceEntityId(serviceEntityId);
					  }
					  if(request.getParameter("tempLocation")!=null && !request.getParameter("tempLocation").equals("")){
						  locationId							=	Integer.parseInt(request.getParameter("tempLocation"));
						  locTbl.setLocationId(locationId);
					  }
					  if(request.getParameter("tempDivision")!=null && !request.getParameter("tempDivision").equals("")){
						  divisionId							=	Integer.parseInt(request.getParameter("tempDivision"));
						  divTbl.setDivisionId(divisionId);
					  }
					  deptDivVo.setMasterServiceEntityTbl(serTbl);
					  deptDivVo.setMasterLocationTbl(locTbl);
					  deptDivVo.setMasterDivisionTbl(divTbl);
					  ArrayList oldList							=	dao.getDivtoDeptDetailsAudit(deptDivVo);
					  dao.delete(deptDivVo);
					  String values[] 							=	request.getParameterValues("departmentId");
					  if(values.length>0){
						  for(int i=0;i<values.length;i++){
							  deptTbl.setDeptId(Integer.parseInt(values[i]));
							  deptDivVo.setMasterDepartmentTbl(deptTbl);
							  util.save(deptDivVo);
						  }
						  ArrayList newList						=	dao.getDivtoDeptDetailsAudit(deptDivVo);
							AuditHeaderAssignmentTbl assign 	=   new AuditHeaderAssignmentTbl();						
							for(int j=0;j<oldList.size();j++) {								
								Integer oldValue		    	=	(Integer)oldList.get(j);
								if(!newList.contains(oldValue)) {
									assign.setDocumentId(deptDivVo.getMasterDivisionTbl().getDivisionId());
									String divName				=	util.getDivisionNameFromDivisionId(deptDivVo.getMasterDivisionTbl().getDivisionId());
									assign.setDocumentDesc(divName);
									//assign.setColumnId(oldValue);
									String deptName				=	util.getDepartmentNameFromDepartmentId(oldValue);
									assign.setColumnName(deptName);
									assign.setAssigmentDesc("DepartmentName");
									UserProfilesTbl user		=	null;
									HttpSession userSession		=	request.getSession(false);
									if(userSession.getAttribute("LoginUser")!=null){
										user					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
									}
									assign.setUserProfilesTbl(user);
									long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
									Date resultdate 			= 	new Date(serverTime);
									assign.setGeneratedDate(resultdate);
									util.save(assign);
								}								
							}
						  request.setAttribute("Success","Successfully updated the Departments for Division");
						  String desc 							= 	util.getDivisionNameFromDivisionId(deptDivVo.getMasterDivisionTbl().getDivisionId());
						  request.setAttribute("divName",desc);	 
					  }
					  request.setAttribute("departmentAssignBean",null);
	   			}else{
	   				request.setAttribute("status","resubmit");
	   				return mapping.findForward("reSubmit");
	   			}
	   		}catch(Exception e){
	   			request.setAttribute("Success","Transaction Failed");
	   			log.error(e);
	   		}
	   		return mapping.findForward("success");
	   	}
}