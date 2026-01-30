package com.cgsl.neura.configuration;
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
import com.cgsl.neura.bean.BedActivityAreaAssignmentTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDivisionTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class BedDBAction extends DispatchAction{
	Utility util=Utility.getInstance();
	BedDAO dao = new BedDAO();
	org.apache.log4j.Logger log				=	Logger.getLogger(BedDBAction.class);
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
     * @param Insert values into MasterBedTbl Table .
     * @return None.
     */
	public ActionForward saveBed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterBedTbl bean           			=	(MasterBedTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				NursingCategoryAssgnTbl nurseCategory = new NursingCategoryAssgnTbl();
				if(request.getParameter("nursingCategoryAssgnId")!=null && !request.getParameter("nursingCategoryAssgnId").equals("")){
					nurseCategory.setNursingCategoryAssgnId(Integer.parseInt(request.getParameter("nursingCategoryAssgnId")));
					bean.setNursingCategoryTbl(nurseCategory);
				}
				HttpSession session			=	request.getSession(false);
				bean.setBedId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				bean.setCurrentStatus("A");
				bean.setBedStatus("Active");
				boolean flag 			    = 	dao.checkAvailability(bean);
				if(flag) {
					bean.setBedCode(bean.getBedCode().toUpperCase());
					bean.setBedName(bean.getBedName().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Bed Creation created successfully with Code : "+bean.getBedCode());
					}else{
						request.setAttribute("status","Failed To Create Bed Creation");
					}
				 }else{
					request.setAttribute("status","Bed Creation Code/Name Already Exist");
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
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		request.setAttribute("bedbean",null);
		request.setAttribute("list",null);
		return mapping.findForward("success");
	}
	/**
     * To Search MasterBedTbl.
     * @return Action Forward object.
     */
	
	public ActionForward searchBed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterBedTbl> bedList	 =	new ArrayList<MasterBedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		bedList					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(MasterBedTbl c : bedList){
				JsonArray row  =  new JsonArray();
				row.add(new JsonPrimitive(c.getBedId()));
				if(c.getBedCode()!=null){
					row.add(new JsonPrimitive(c.getBedCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getBedName()!=null){
					row.add(new JsonPrimitive(c.getBedName().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				StringBuffer strBuff = new StringBuffer("");
				if(c.getNursingCategoryTbl()!=null && c.getNursingCategoryTbl().getMasterFloorTbl()!=null && c.getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
					strBuff = strBuff.append(c.getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc().toUpperCase()+"-->");
				}
				if(c.getNursingCategoryTbl()!=null && c.getNursingCategoryTbl().getMasterNursingStationTbl()!=null && c.getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null){
					strBuff = strBuff.append(c.getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc().toUpperCase()+"-->");
				}
				if(c.getNursingCategoryTbl()!=null && c.getNursingCategoryTbl().getMasterRateTypeTbl()!=null && c.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc()!=null){
					strBuff = strBuff.append(c.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc().toUpperCase());
				}
				if(strBuff != null ){
					row.add(new JsonPrimitive(strBuff.toString().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(c.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(c.getUpdatedBy().toUpperCase()));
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
	 * @param Update values into MasterBedTbl Table .
	 * @return None.
	 */
	public ActionForward updateBed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		 
		NursingCategoryAssgnTbl nurseCategory =null;
		String bedId  =  "";
		String barCode = "";
		String bedName = "";
		MasterBedTbl bean1 = new MasterBedTbl();
		try{
			MasterBedTbl bean			   =  	(MasterBedTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("bedId") != null && !request.getParameter("bedId").equals("")) {
					bedId = request.getParameter("bedId");
					bean.setBedId(Integer.parseInt(request.getParameter("bedId")));
				}
				boolean flag	=  	dao.checkAvailability(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					 if(request.getParameter("nursingCategoryAssgnId")!=null && !request.getParameter("nursingCategoryAssgnId").equals("")){
						 nurseCategory = new NursingCategoryAssgnTbl();
						 nurseCategory.setNursingCategoryAssgnId(Integer.parseInt(request.getParameter("nursingCategoryAssgnId")));
						 bean.setNursingCategoryTbl(nurseCategory);
					 }
					 barCode=bean.getBedCode().toUpperCase();
					 bedName = bean.getBedName().toUpperCase();
					 bean1 =(MasterBedTbl)util.getObject("MasterBedTbl", "bedId", bedId, 0, 0l);
					 if(bean1!=null){
						 bean1.setBedCode(barCode);
						 bean1.setBedName(bedName);
						 bean1.setNursingCategoryTbl(nurseCategory);
						 bean1.setUpdatedBy(genBy);
						bean1.setUpdatedDateTime(resultdate);
					 }
					boolean saveFlag			=	util.update(bean1);
					
					if(saveFlag) {
						request.setAttribute("status","Bed Creation Updated Successfully With Bed Code: "+bean.getBedCode());
					}else{
						request.setAttribute("status","Bed Creation Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Bed Creation Already Exist");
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
	 * To Save Bed to Activity Assignment.
	 * @return Action Forward object.
	 */
	public ActionForward saveBedToActivityAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list                      =	new ArrayList();
		boolean flag 						=	false;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				BedActivityAreaAssignmentTbl bean	=	(BedActivityAreaAssignmentTbl)form;
				MasterServiceEntityTbl mse       	=	new MasterServiceEntityTbl();
				MasterLocationTbl      mlt      	=	new MasterLocationTbl();
				MasterDivisionTbl      mdt      	=	new MasterDivisionTbl();
				MasterDepartmentTbl    mdet     	=	new MasterDepartmentTbl();
				MasterWardTbl          mwt     		=	new MasterWardTbl();
				MasterActivityAreaTbl  maa       	=	new MasterActivityAreaTbl();
				MasterBedTbl           mbt       	=	new MasterBedTbl();
				if(request.getParameter("serviceEntity")!= null && !request.getParameter("serviceEntity").equals("")){
					mse.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(mse);
				}if(request.getParameter("location") != null && !request.getParameter("location").equals("")){
					mlt.setLocationId(Integer.parseInt(request.getParameter("location")));
					bean.setMasterLocationTbl(mlt);
				}if(request.getParameter("division") != null && !request.getParameter("division").equals("")){
					mdt.setDivisionId(Integer.parseInt(request.getParameter("division")));
					bean.setMasterDivisionTbl(mdt);
				}if(request.getParameter("department") != null && !request.getParameter("department").equals("")){
					mdet.setDeptId(Integer.parseInt(request.getParameter("department")));
					bean.setMasterDepartmentTbl(mdet);
				}if(request.getParameter("actiArea") != null && !request.getParameter("actiArea").equals("")){
					maa.setActivityAreaId(Integer.parseInt(request.getParameter("actiArea")));
					bean.setMasterActivityAreaTbl(maa);
				}if(request.getParameter("bedId") != null && !request.getParameter("bedId").equals("")){
					mbt.setBedId(Integer.parseInt(request.getParameter("bedId")));
					bean.setMasterBedTbl(mbt);
				}if(request.getParameter("wardId") != null && !request.getParameter("wardId").equals("")){
					mwt.setWardId((Integer.parseInt(request.getParameter("wardId"))));
					bean.setMasterWardTbl(mwt);
				}
				list						        =	dao.checkBedToActivityAssignAvailability(bean);
				if(list.size()==0){
					flag 					 		=	util.save(bean); 
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			log.error(e);
		}if(flag==true){
			request.setAttribute("Message"," Successfully Bed Assigned To ActivityArea");
		}else{
			request.setAttribute("Message","Bed already Exists");
		}
		return mapping.findForward("success");
	} 
	 /**
     * To Search Bed to Activity Assignment..
     * @return Action Forward object.
     */ 
	 public ActionForward searchBedToActiveAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
   try	{
	   		
   			BedActivityAreaAssignmentTbl bean   =	(BedActivityAreaAssignmentTbl)form;
   			MasterDepartmentTbl    mdet     	=	new MasterDepartmentTbl();
   			MasterActivityAreaTbl  maa       	=	new MasterActivityAreaTbl();
   			MasterServiceEntityTbl mse       	=	new MasterServiceEntityTbl();
   			MasterDivisionTbl      mdt      	=	new MasterDivisionTbl();
   			MasterLocationTbl      mlt      	=	new MasterLocationTbl();
   			MasterWardTbl          mwt     		=	new MasterWardTbl();
   			if(request.getParameter("serviceEntity") != null && !request.getParameter("serviceEntity").equals("")){
				mse.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				bean.setMasterServiceEntityTbl(mse);
			}if(request.getParameter("location") != null && !request.getParameter("location").equals("")){
				mlt.setLocationId(Integer.parseInt(request.getParameter("location")));
				bean.setMasterLocationTbl(mlt);
			}if(request.getParameter("division") != null && !request.getParameter("division").equals("")){
				mdt.setDivisionId(Integer.parseInt(request.getParameter("division")));
				bean.setMasterDivisionTbl(mdt);
			}if(request.getParameter("department") != null && !request.getParameter("department").equals("")){
   				mdet.setDeptId(Integer.parseInt(request.getParameter("department")));
   				bean.setMasterDepartmentTbl(mdet);
			}if(request.getParameter("actiArea") != null && !request.getParameter("actiArea").equals("")){
				maa.setActivityAreaId(Integer.parseInt(request.getParameter("actiArea")));
				bean.setMasterActivityAreaTbl(maa);
			}if(request.getParameter("wardId") != null && !request.getParameter("wardId").equals("")){
				mwt.setWardId((Integer.parseInt(request.getParameter("wardId"))));
				bean.setMasterWardTbl(mwt);
			}
			String listOfParameters                = 	dao.searchBedAssign(bean);
   			request.setAttribute("searchCriteria",bean);
   			if(!listOfParameters.equals("")){
			   request.setAttribute("listOfParameters",listOfParameters);
			   request.setAttribute("buttonText",new String("update"));
		   }else{
			   request.setAttribute("Message","There are no Bed  for this Activity Area");
		   }
		  }catch(Exception e){
			  	log.error(e);
		  }
		 return mapping.findForward("success");
	 }		
	 /**
	     * Update  Bed to Activity Assignment.
	     * @return Action Forward object.
	 */	
	 public ActionForward updateBedToActivity(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws ServletException{
		 
		 try{
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				 ArrayList list                      =	null;
				 BedActivityAreaAssignmentTbl bean	=	(BedActivityAreaAssignmentTbl)form;
				 MasterServiceEntityTbl mse       	=	new MasterServiceEntityTbl();
				 MasterLocationTbl      mlt      	=	new MasterLocationTbl();
				 MasterDivisionTbl      mdt      	=	new MasterDivisionTbl();
				 MasterDepartmentTbl    mdet     	=	new MasterDepartmentTbl();
				 MasterWardTbl          mwt     		=	new MasterWardTbl();
				 MasterActivityAreaTbl  maa       	=	new MasterActivityAreaTbl();
				 MasterBedTbl           mbt       	=	new MasterBedTbl();
				 if(request.getParameter("tempServiceEntity") != null && !request.getParameter("tempServiceEntity").equals("")){
					 mse.setServiceEntityId(Integer.parseInt(request.getParameter("tempServiceEntity")));
					 bean.setMasterServiceEntityTbl(mse);
				 }if(request.getParameter("templocation") != null && !request.getParameter("templocation").equals("")){
					 mlt.setLocationId(Integer.parseInt(request.getParameter("templocation")));
					 bean.setMasterLocationTbl(mlt);
				 }if(request.getParameter("tempDivision") != null && !request.getParameter("tempDivision").equals("")){
					 mdt.setDivisionId(Integer.parseInt(request.getParameter("tempDivision")));
					 bean.setMasterDivisionTbl(mdt);
				 }if(request.getParameter("tempDepartment") != null && !request.getParameter("tempDepartment").equals("")){
					 mdet.setDeptId(Integer.parseInt(request.getParameter("tempDepartment")));
					 bean.setMasterDepartmentTbl(mdet);
				 }if(request.getParameter("tempActiArea") != null && !request.getParameter("tempActiArea").equals("")){
					 maa.setActivityAreaId(Integer.parseInt(request.getParameter("tempActiArea")));
					 bean.setMasterActivityAreaTbl(maa);
				 }if(request.getParameter("tempWardId") != null && !request.getParameter("tempWardId").equals("")){
					 mwt.setWardId(Integer.parseInt(request.getParameter("tempWardId")));
					 bean.setMasterWardTbl(mwt);
				 }if(request.getParameter("bedId") != null && !request.getParameter("bedId").equals("")){
					 mbt.setBedId(Integer.parseInt(request.getParameter("bedId")));
					 bean.setMasterBedTbl(mbt);
				 }
				 String values[] 				    =	request.getParameterValues("bedId");
				 if(values!=null){
					 if(values.length>0){
						 for(int i=0;i<values.length;i++){
							 mbt.setBedId(Integer.parseInt(values[i]));
							 bean.setMasterBedTbl(mbt);
							 list						=	dao.checkBedToActivityAssignAvailability(bean);
							 if(list.size()!=0){
								 request.setAttribute("Message","Bed already Exists");
								 break;
							 }
						 }
					 }
				 }
				 if(list !=null){
					 if(list.size()==0) {
						 ArrayList oldList				=	dao.getBedToActivityAreaDetailsAudit(bean); 
						 dao.delete(bean);
						 
						 for(int i=0;i<values.length;i++) {
							 mbt.setBedId(Integer.parseInt(values[i]));
							 bean.setMasterBedTbl(mbt);
							 util.save(bean);						    
						 }
						 ArrayList newList	               =	dao.getBedToActivityAreaDetailsAudit(bean);
						 AuditHeaderAssignmentTbl assign    =	new AuditHeaderAssignmentTbl();	
						 for(int j=0;j<oldList.size();j++) {								
							 Integer oldValue		       =	(Integer)oldList.get(j);
							 							
							 if(!newList.contains(oldValue)) {
								 
								 assign.setDocumentId(bean.getMasterActivityAreaTbl().getActivityAreaId());
								 String activityAreaDesc	   =	util.getActivityAreaNameFromActivityAreaId(bean.getMasterActivityAreaTbl().getActivityAreaId());
								 assign.setDocumentDesc(activityAreaDesc);
								String bedName  		   =	util.getBedDescFromID(oldValue);
								assign.setColumnName(bedName);
								assign.setAssigmentDesc("BedName");
								UserProfilesTbl user       =	null;
								HttpSession userSession	   =	request.getSession(false);
								if(userSession.getAttribute("LoginUser")!=null) {
									user				   =	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
								}
								assign.setUserProfilesTbl(user);
								long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 			= 	new Date(serverTime);
								assign.setGeneratedDate(resultdate);
								util.save(assign);
							 }								
						 }
						 request.setAttribute("Message","Successfully Updated Bed Assigned To ActivityArea");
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
	 
	 /**
	  * @param  display into table.
	  * @return ActionForward.
	  */
	  public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		  	
		  	MasterBedTbl bean 		 		   =    new MasterBedTbl();
	 	    try{
	 	    	 String bedID	 		   =	request.getParameter("bedId");
	 	    	 bean            		       =	dao. getBedDetails(bedID);
	 	    	 request.setAttribute("buttonText",new String("update"));
	 			 request.setAttribute("FormBean",bean);
	 	     }catch (Exception e) {
	 			log.error(e);
	 		}
	 	    return mapping.findForward("display");
	 	 }

}
	 
