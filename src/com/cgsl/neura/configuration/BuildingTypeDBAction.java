package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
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

import com.cgsl.neura.bean.MasterBuildingTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
	public class BuildingTypeDBAction extends DispatchAction {
		org.apache.log4j.Logger log 	=		Logger.getLogger(BuildingTypeDBAction.class);
		BuildingTypeDAO bdao			=		new BuildingTypeDAO();
		Utility util					=		Utility.getInstance();
		SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			MasterBuildingTbl bean			=			(MasterBuildingTbl)form;
			try{
				TokenProcessor tp		    =	TokenProcessor.getInstance();
				MasterLocationTbl loc       =    new MasterLocationTbl();
				MasterServiceEntityTbl ser  =    new MasterServiceEntityTbl();
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("serviceEntityId") != null && !request.getParameter("serviceEntityId").equals("")) {
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(tp.isTokenValid(request,true)) {
						HttpSession session			=	request.getSession(false);
						bean.setBuildingId(null);
						UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
						long serverTime 			=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 	=	new java.util.Date(serverTime);
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedBy(genBy);
						bean.setGeneratedTime(resultdate);
						bean.setUpdatedBy(null);
						bean.setUpdatedDateTime(null);
						boolean flag 			    = 	bdao.checkAvailability(bean);
						if(flag) {
							bean.setBuildingCode(bean.getBuildingCode().toUpperCase());
							bean.setBuildingDesc(bean.getBuildingDesc().toUpperCase());
							boolean saveflag       	= 	util.save(bean);
							
							if(saveflag) {
								request.setAttribute("status","Building created successfully with Code : "+bean.getBuildingCode());
							}else{
								request.setAttribute("status","Failed To Create Building");
							}
						 }else{
							request.setAttribute("status","Building Code/Description Already Exist");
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

	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterBuildingTbl> buildingtypecodeList		=	new ArrayList<MasterBuildingTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	bdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		buildingtypecodeList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
				
				for(MasterBuildingTbl c : buildingtypecodeList){
					JsonArray row = new JsonArray();
						row.add(new JsonPrimitive(c.getBuildingId()));
					if(c.getBuildingCode() !=null ){
						row.add(new JsonPrimitive(c.getBuildingCode().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getBuildingDesc()!=null ){
						row.add(new JsonPrimitive(c.getBuildingDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterServiceEntityTbl()!=null && c.getMasterServiceEntityTbl().getServiceEntityDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterLocationTbl()!=null && c.getMasterLocationTbl().getLocationDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterLocationTbl().getLocationDesc().toUpperCase()));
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
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted())
			    	return mapping.findForward("success");
			    else
			    	return null;
		 } catch (JsonIOException e) {
			 	log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
		}
	}
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterBuildingTbl bean			=	(MasterBuildingTbl)form;
		String buildingId				=	request.getParameter("buildingId");
		ArrayList arrayList 			=	util.tableDetails("MasterBuildingTbl", "buildingId",buildingId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(MasterBuildingTbl)it.next();
		}
		request.setAttribute("buildingTypeCodeFormBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterBuildingTbl 	bean		=	(MasterBuildingTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				String buildingId                       =   request.getParameter("buildingId");
				bean.setBuildingCode(bean.getBuildingCode().toUpperCase());
				bean.setBuildingDesc(bean.getBuildingDesc().toUpperCase());
				bean.setBuildingId(Integer.parseInt(buildingId));
				MasterLocationTbl loc = new MasterLocationTbl();
				MasterServiceEntityTbl ser = new MasterServiceEntityTbl();
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("serviceEntityId") != null && !request.getParameter("serviceEntityId").equals("")) {
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(ser);
				}
				boolean flag	=  	bdao.checkAvailability(bean);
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
						request.setAttribute("status","Building Updated Successfully With Code: "+bean.getBuildingCode());
					}else{
						request.setAttribute("status","Building Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Building Already Exist");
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
	}
	