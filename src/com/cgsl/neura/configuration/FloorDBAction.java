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

import com.cgsl.neura.bean.MasterBuildingTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked",	"rawtypes"})
	public class FloorDBAction extends DispatchAction {
		org.apache.log4j.Logger log = Logger.getLogger(FloorDBAction.class);
		FloorDAO fdao			=	 new FloorDAO();
		Utility util			= 	 Utility.getInstance();
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			try{
				MasterFloorTbl bean		=			(MasterFloorTbl)form;
				TokenProcessor tp			=			TokenProcessor.getInstance();
				MasterBuildingTbl build = new MasterBuildingTbl();
				if(request.getParameter("buildingId") != null && !request.getParameter("buildingId").equals("")) {
					build.setBuildingId(Integer.parseInt(request.getParameter("buildingId")));
					bean.setMasterBuildingTbl(build);
				}
				if(tp.isTokenValid(request,true)) {
					HttpSession session			=	request.getSession(false);
					boolean flag 			    = 	fdao.getSaveValidation(bean);
					bean.setFloorId(null);
					UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 	=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					bean.setUpdatedBy(null);
					bean.setUpdatedDatetime(null);
					if(flag) {
						bean.setFloorCode(bean.getFloorCode().toUpperCase());
						bean.setFloorDesc(bean.getFloorDesc().toUpperCase());
						boolean saveflag       	= 	util.save(bean);
						
						if(saveflag) {
							request.setAttribute("status","Floor Code created successfully "+ bean.getFloorCode());	
						}else{
							request.setAttribute("status","Failed To Create Floor Code");
						}
					 }else{
						request.setAttribute("status","Floor Code/Description Already Exist");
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
		
		Collection<MasterFloorTbl> list	 =	new ArrayList<MasterFloorTbl>();
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	fdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterFloorTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getFloorId()));
				
				if(l.getFloorCode()!=null && !l.getFloorCode().equals("")){
					row.add(new JsonPrimitive(l.getFloorCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFloorDesc()!=null && !l.getFloorDesc().equals("")){
					row.add(new JsonPrimitive(l.getFloorDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterBuildingTbl()!=null && l.getMasterBuildingTbl().getBuildingDesc()!=null ){
					row.add(new JsonPrimitive(l.getMasterBuildingTbl().getBuildingDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDatetime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDatetime())));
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
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterFloorTbl bean		=	(MasterFloorTbl)form;
		String floorId			=	request.getParameter("floorId");
		ArrayList arrayList 	=	util.tableDetails("MasterFloorTbl", "floorId",floorId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(MasterFloorTbl)it.next();
		}
		request.setAttribute("floorCodeFormBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
		    MasterFloorTbl bean			   =  	(MasterFloorTbl) form;
		    TokenProcessor tp				   =	TokenProcessor.getInstance();
			String floorId                       =   request.getParameter("floorId");
			bean.setFloorId(Integer.parseInt(floorId));
			bean.setFloorCode(bean.getFloorCode().toUpperCase());
			bean.setFloorDesc(bean.getFloorDesc().toUpperCase());
			MasterBuildingTbl build = new MasterBuildingTbl();
			if(request.getParameter("buildingId") != null && !request.getParameter("buildingId").equals("")) {
				build.setBuildingId(Integer.parseInt(request.getParameter("buildingId")));
				bean.setMasterBuildingTbl(build);
			}
		 if(tp.isTokenValid(request,true)) {
			if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
				bean.setFloorId(Integer.parseInt(request.getParameter("floorId")));
			}
			boolean flag	=  	fdao.getSaveValidation(bean);
				if(flag) {			
					HttpSession userSession					=	request.getSession(false);
					UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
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
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Floor Updated Successfully With floor code: "+bean.getFloorCode());
					}else{
						request.setAttribute("status","Floor Failed TO Update");
					}
				} else {
					request.setAttribute("status","Floor Group Already Exist");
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