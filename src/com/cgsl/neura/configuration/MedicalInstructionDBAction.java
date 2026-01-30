package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.administration.PatientRegistrationDBAction;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMedicalInstructionTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
	
@SuppressWarnings({"unchecked"})
	
	public class MedicalInstructionDBAction  extends DispatchAction {	
	//	org.apache.log4j.Logger log				=	Logger.getLogger(SaveSignificantDBAction.class);
	    org.apache.log4j.Logger log			=	Logger.getLogger(MedicalInstructionDBAction.class);
		MedicalInstructionDAO dao     				=   new MedicalInstructionDAO();
		Utility	util							=	new Utility();
		SimpleDateFormat sdf	                =   new SimpleDateFormat("dd/MM/yyyy");

		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			MasterMedicalInstructionTbl bean	=  	null;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
			TokenProcessor tp			=	TokenProcessor.getInstance();
			String genBy				=	user.getUserName()+"-";
			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	    =	new java.util.Date(serverTime);
			
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(tp.isTokenValid(request,true)) {
				bean = new MasterMedicalInstructionTbl();
				if(request.getParameter("medicalInstructionCode")!=null && !request.getParameter("medicalInstructionCode").equals("")){
					bean.setMedicalInstructionCode(request.getParameter("medicalInstructionCode"));
				}else{
					bean.setMedicalInstructionCode("");
				}
				if(request.getParameter("medicalInstructionDesc")!=null && !request.getParameter("medicalInstructionDesc").equals("")){
					bean.setMedicalInstructionDesc(request.getParameter("medicalInstructionDesc").toUpperCase());
				}else{
					bean.setMedicalInstructionDesc("");
				}
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setIpAddress(util.getClientIpAddress(request));
				bean.setUpdatedBy(null);
				bean.setUpdatedDate(null);
				Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locId  = user.getMasterLocationTbl().getLocationId();
							MasterLocationTbl m = new MasterLocationTbl();
							m.setLocationId(locId);
							bean.setMasterLocationTbl(m);
						}
				ArrayList<MasterMedicalInstructionTbl> list	=  	dao.checkAvailable(bean);
				if(list.size() == 0) {
					boolean saveFlag					=	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","Medical Instruction Created Successfully");
						return mapping.findForward("success");
					}else{
						request.setAttribute("status","Failed to Create Medical Instruction");
						return mapping.findForward("success");
					}
		          }else{
					request.setAttribute("status","Medical Instruction Already Exist");
				}
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}
		
		/* * Search Rate.
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return
		 * @throws Exception
		*/
		
		public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
			Collection<MasterMedicalInstructionTbl> list			=	new ArrayList<MasterMedicalInstructionTbl>();
			JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
			String sEcho 									= 	param.sEcho;
			SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
			long pageNo										=	0;
			if(param.iDisplayStart==0){
				pageNo										=	1;
			}else{
				pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			Integer userLocId=0;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				userLocId  = user.getMasterLocationTbl().getLocationId();
			}
			
			EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho, null, userLocId);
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
				int i=1;
				for(MasterMedicalInstructionTbl l : list) {
					JsonArray row 				= 	new JsonArray();
					row.add(new JsonPrimitive(i));//sno
					row.add(new JsonPrimitive(l.getMedicalInstructionId()));//id
					row.add(new JsonPrimitive(l.getMedicalInstructionCode()));//code
					row.add(new JsonPrimitive(l.getMedicalInstructionDesc()));//desc
					
					if(l.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(l.getGeneratedBy()));//gen by
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));//gen date
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getUpdatedBy()!=null){
						row.add(new JsonPrimitive(l.getUpdatedBy()));//update by
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getUpdatedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));//update date
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					data.add(row);
					i++;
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

		
		public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
			Integer userLocId = 0;
			HttpSession session				    =	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				userLocId  = user.getMasterLocationTbl().getLocationId();
			}
			String medicalInstructionId					=	 request.getParameter("medicalInstructionId");
			if(medicalInstructionId != null && medicalInstructionId != "") {
				ArrayList<MasterMedicalInstructionTbl> list	=	dao.display(Integer.parseInt(medicalInstructionId));
				Iterator<MasterMedicalInstructionTbl> it		=	list.iterator();
				while(it.hasNext()) {
					MasterMedicalInstructionTbl vo			=	(MasterMedicalInstructionTbl) it.next();
					request.setAttribute("formBean", vo);
					request.setAttribute("buttonText","update");
				}
			}
			return mapping.findForward("display");
		}
				
		
			public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
				log.info("-----: update Method :-----"+LoginUserInfo.getUserInfo(request));
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				boolean flag = false ;
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);

				TokenProcessor tp			=	TokenProcessor.getInstance();
				MasterMedicalInstructionTbl mmrg  = new MasterMedicalInstructionTbl();
						
				try {
					
					if(tp.isTokenValid(request,true)) {
					  if(request.getParameter("medicalInstructionId")!=null && !request.getParameter("medicalInstructionId").equals("")){			    	
						  mmrg 	= (MasterMedicalInstructionTbl)util.getObject("MasterMedicalInstructionTbl", "medicalInstructionId", request.getParameter("medicalInstructionId"), 0, 0l);   
					  }
					 if(mmrg!=null){
				        if(request.getParameter("medicalInstructionDesc")!=null && !request.getParameter("medicalInstructionDesc").equalsIgnoreCase("")) {
				        	mmrg.setMedicalInstructionDesc(request.getParameter("medicalInstructionDesc").toUpperCase());
					    }
				        mmrg.setUpdatedBy(genBy);
				        mmrg.setUpdatedDate(resultdate);
				        Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locId  = user.getMasterLocationTbl().getLocationId();
							MasterLocationTbl m = new MasterLocationTbl();
							m.setLocationId(locId);
							mmrg.setMasterLocationTbl(m);
						}
					      ArrayList<MasterMedicalInstructionTbl> list	=  	dao.checkAvailable(mmrg);
							if(list.size() == 0) {
							    boolean saveFlag					=	util.update(mmrg);
								if(saveFlag) {
									request.setAttribute("status","Medical Instruction Updated Successfully");
									return mapping.findForward("success");
								}else{
									request.setAttribute("status","Failed To Update Medical Instruction");
									return mapping.findForward("success");
								}
					         }else{
								request.setAttribute("status","Medical Instruction Already Exist");
							}  
					 }
				      
				} else{
						request.setAttribute("status","resubmit");
						return mapping.findForward("reSubmit");
						}
				}catch (JsonIOException e) {
					util.printStackTraceMessage(e);
					log.error(e);
					return mapping.findForward("failure");
				}
				return mapping.findForward("success");
			}
	}

