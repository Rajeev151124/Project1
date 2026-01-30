package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterMethodologySpTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
	
@SuppressWarnings({"unchecked"})
	
	public class MethodologySpDBAction  extends DispatchAction {	
		org.apache.log4j.Logger log				=	Logger.getLogger(MethodologySpDBAction.class);
		MethodologySpDAO dao     				=   new MethodologySpDAO();
		Utility	util							=	Utility.getInstance();
		SimpleDateFormat sdf	                =   new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		 /** 
		  * Save Rate.
		  * @param mapping
		  * @param form
		  * @param request
		  * @param response
		  * @return
		  * @throws Exception bean.setUpdatedBy(null);
		  **/

		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			try{
				TokenProcessor tp			=	TokenProcessor.getInstance();
				MasterMethodologySpTbl bean	=	(MasterMethodologySpTbl) form;
				if(tp.isTokenValid(request,true)) {
					HttpSession userSession		=	request.getSession(false);
					bean.setMethodologySpId(null);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 	=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					bean.setUpdatedBy(null);
					bean.setUpdatedDatetime(null);
					boolean flag 			    = 	dao.checkAvailable(bean);
					if(flag) {
						bean.setMethodologySpCode(bean.getMethodologySpCode().toUpperCase());
						bean.setMethodologySpDesc(bean.getMethodologySpDesc().toUpperCase());
						boolean saveflag       	= 	util.save(bean);
						
						if(saveflag) {
							request.setAttribute("status","Methodology created successfully with Code : "+bean.getMethodologySpCode());
						}else{
							request.setAttribute("status","Failed To Create Methodology");
						}
					 }else{
						request.setAttribute("status","Methodology Code/Description Already Exist");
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
		
		/* * Search Rate.
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return
		 * @throws Exception
		*/
		
		public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			Collection<MasterMethodologySpTbl> list		=	new ArrayList<MasterMethodologySpTbl>();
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
				
				for(MasterMethodologySpTbl s : list) {
					JsonArray row 				= 	new JsonArray();
					row.add(new JsonPrimitive(s.getMethodologySpId()));
					if(s.getMethodologySpCode()!=null){
						row.add(new JsonPrimitive(s.getMethodologySpCode().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(s.getMethodologySpDesc()!=null){
						row.add(new JsonPrimitive(s.getMethodologySpDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(s.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(s.getGeneratedBy().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(s.getUpdatedBy()!=null){
						row.add(new JsonPrimitive(s.getUpdatedBy().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(s.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(s.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(s.getUpdatedDatetime()!=null){
						row.add(new JsonPrimitive(sdf.format(s.getUpdatedDatetime())));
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
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}


		/* * Display Methodology.
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return
		 * @throws Exception*/
		
			public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
				MasterMethodologySpTbl bean	=  null;
				if(request.getParameter("methodologySpId")	 != null && !request.getParameter("methodologySpId").equals("")) {
					 bean	=	(MasterMethodologySpTbl) util.getObject("MasterMethodologySpTbl","methodologySpId", "", Integer.parseInt(request.getParameter("methodologySpId")), 0);
				}
				request.setAttribute("MethodologySpBean", bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("display");
			}
				
			
		/* * Update the Rate.
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return
		 * @throws Exception*/
		
		public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
			try{
				MasterMethodologySpTbl bean			   =  	(MasterMethodologySpTbl) form;
				 TokenProcessor tp				   =	TokenProcessor.getInstance();
				 if(tp.isTokenValid(request,true)) {
					if(request.getParameter("methodologySpId") != null && !request.getParameter("methodologySpId").equals("")) {
						bean.setMethodologySpId(Integer.parseInt(request.getParameter("methodologySpId")));
					}
					boolean flag	=  	dao.checkAvailable(bean);
					if(flag) {
						HttpSession userSession		=	request.getSession(false);
						UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
						long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDatetime(resultdate);
						if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
							bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
						}
						if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
							bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
						}
						if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
							bean.setGeneratedBy(request.getParameter("genBy"));
						}
						bean.setMethodologySpCode(bean.getMethodologySpCode().toUpperCase());
						bean.setMethodologySpDesc(bean.getMethodologySpDesc().toUpperCase());
						boolean saveFlag			=	util.update(bean);
						
						if(saveFlag) {
							request.setAttribute("status","Methodology Updated Successfully With methodologySpCode: "+bean.getMethodologySpCode());
						}else{
							request.setAttribute("status","Methodology Failed TO Update");
						}
					} else {
						request.setAttribute("status","Methodology Group Already Exist");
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


		/* * To Reset the rate.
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

