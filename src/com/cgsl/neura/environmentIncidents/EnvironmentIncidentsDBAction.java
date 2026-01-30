package com.cgsl.neura.environmentIncidents;

import java.io.IOException;
import java.io.PrintWriter;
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

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.IncidentDetailsTbl;
import com.cgsl.neura.bean.IncidentTypeCatagoryTbl;
import com.cgsl.neura.bean.MasterBuildingTbl;
import com.cgsl.neura.bean.MasterCompanyTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterIncidentTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterPriorityTbl;
import com.cgsl.neura.bean.MasterStatusTbl;
import com.cgsl.neura.bean.PhysicalManagementVo;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.WorkOrderRequestTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class EnvironmentIncidentsDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(EnvironmentIncidentsDBAction.class);
	EnvironmentIncidentsDAO dao 							= 	new EnvironmentIncidentsDAO();
	Utility util 								= 	Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	log.info("---------:save:-----------"+LoginUserInfo.getUserInfo(request));
    	try{
    		TokenProcessor tp					=	TokenProcessor.getInstance();
    		IncidentDetailsTbl idt = null;
    		MasterIncidentTypeTbl mst = null;
    		IncidentTypeCatagoryTbl itct =null;
    		
    		if(tp.isTokenValid(request,true)) {
    			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
    			java.util.Date resultdate 			=	new java.util.Date(serverTime);
    			HttpSession session				=	request.getSession(false);
    			boolean flag = false;
    			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("incidentId")!=null && !request.getParameter("incidentId").equals("")){
					 idt = (IncidentDetailsTbl)util.getObject("IncidentDetailsTbl", "incidentDetailsId", request.getParameter("incidentId"), 0, 0l);
					 idt.setUpDate(resultdate);
					 idt.setUpdatedBy(genBy);
				}else{
					idt = new IncidentDetailsTbl();
					idt.setGenDate(resultdate);
					idt.setGeneratedBy(genBy);
				}
				
				if(request.getParameter("IncidentType")!=null && !request.getParameter("IncidentType").equals("")){
					mst = new MasterIncidentTypeTbl();
					mst.setIncidentTypeId(Integer.parseInt(request.getParameter("IncidentType")));
					idt.setMasterIncidentTypeTbl(mst);
				}
				if(request.getParameter("IncidentCategory")!=null && !request.getParameter("IncidentCategory").equals("")){
					itct = new IncidentTypeCatagoryTbl();
					itct.setIncidentTypeCatagoryId(Integer.parseInt(request.getParameter("IncidentCategory")));
					idt.setIncidentTypeCatagoryTbl(itct);
				}
				if(request.getParameter("ReportedBy")!=null && !request.getParameter("ReportedBy").equals("")){
					idt.setIncidentReportedBy(request.getParameter("ReportedBy"));
				}
				if(request.getParameter("resForInc")!=null && !request.getParameter("resForInc").equals("")){
					idt.setPersonResponcible(request.getParameter("resForInc"));
				}
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					idt.setDescriptionOfIncident(request.getParameter("remarks"));
				}
				if(request.getParameter("mes_taken")!=null && !request.getParameter("mes_taken").equals("")){
					idt.setPrecasionaryMeasuresTaken(request.getParameter("mes_taken"));
				}
				if(request.getParameter("takenBy")!=null && !request.getParameter("takenBy").equals("")){
					idt.setPrecasionaryMeasuresTakenBy(request.getParameter("takenBy"));
				}
				if(request.getParameter("incRepDate")!=null && !request.getParameter("incRepDate").equals("")){
					idt.setIncidentReportedDate(sdf.parse(request.getParameter("incRepDate")));
				}
				if(request.getParameter("IndcidentDate")!=null && !request.getParameter("IndcidentDate").equals("")){
					idt.setDateOfIncident(sdf.parse(request.getParameter("IndcidentDate")));
				}
				flag  = util.update(idt);
				if(request.getParameter("incidentId")!=null && !request.getParameter("incidentId").equals("")){
					if(flag){
						request.setAttribute("status","Updated Successfully");
					}else {
						request.setAttribute("status","fail to Update");
					}
				}else{
					if(flag){
						request.setAttribute("status","Saved Successfully");
					}else {
						request.setAttribute("status","fail to Save");
					}
				}
    		}
    	}catch(Exception e){
    		util.printStackTraceMessage(e);
    		log.error(e);
    	}
		return mapping.findForward("success");
	} 
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----:Department search Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<IncidentDetailsTbl> list	=	new ArrayList<IncidentDetailsTbl>();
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
			
			for(IncidentDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getIncidentDetailsId()!=null && !l.getIncidentDetailsId().equals("")){
					row.add(new JsonPrimitive(l.getIncidentDetailsId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(l.getMasterIncidentTypeTbl().getIncidentTypeDesc()));
				row.add(new JsonPrimitive(l.getIncidentTypeCatagoryTbl().getIncidentTypeCatagoryDesc()));
				if(l.getDescriptionOfIncident()!=null && !l.getDescriptionOfIncident().equals("")){
				row.add(new JsonPrimitive(l.getDescriptionOfIncident()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIncidentReportedBy()!=null && !l.getIncidentReportedBy().equals("")){
				row.add(new JsonPrimitive(l.getIncidentReportedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPersonResponcible()!=null && !l.getPersonResponcible().equals("")){
				row.add(new JsonPrimitive(l.getPersonResponcible()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPrecasionaryMeasuresTaken()!=null && !l.getPrecasionaryMeasuresTaken().equals("")){
				row.add(new JsonPrimitive(l.getPrecasionaryMeasuresTaken()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPrecasionaryMeasuresTakenBy()!=null && !l.getPrecasionaryMeasuresTakenBy().equals("")){
				row.add(new JsonPrimitive(l.getPrecasionaryMeasuresTakenBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDateOfIncident()!=null && !l.getDateOfIncident().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getDateOfIncident())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIncidentReportedDate()!=null && !l.getIncidentReportedDate().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getIncidentReportedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGenDate()!=null && !l.getGenDate().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getGenDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
				row.add(new JsonPrimitive(l.getGeneratedBy()));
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
		    	return mapping.findForward("searchsuccess");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("searchfailure");
		}
		
	}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			if(request.getParameter("Id")!=null && !request.getParameter("Id").equals("")){
				IncidentDetailsTbl idt = (IncidentDetailsTbl)util.getObject("IncidentDetailsTbl", "incidentDetailsId", request.getParameter("Id"), 0, 0l);
				if(idt!=null){
					request.setAttribute("Bean", idt);
				}
				request.setAttribute("buttonText","update");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward saveManagement(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
    	log.info("---------:saveManagement:-----------"+LoginUserInfo.getUserInfo(request));
    	try{
    		TokenProcessor tp					=	TokenProcessor.getInstance();
    		PhysicalManagementVo vo = (PhysicalManagementVo)form;
    		WorkOrderRequestTbl idt = null;
    		MasterCompanyTbl mct = null;
    		MasterLocationTbl mlt = null;
    		//NursingCategoryAssgnTbl ncat = null;
    		MasterNursingStationTbl test = null;
    		MasterFloorTbl mft = null;
    		MasterBuildingTbl mbt = null;
    		MasterPriorityTbl mpt = null;
    		EmpDetailsTbl edt = null;
    		MasterStatusTbl mst = null;
    		
    		if(tp.isTokenValid(request,true)) {
    			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
    			java.util.Date resultdate 			=	new java.util.Date(serverTime);
    			HttpSession session				=	request.getSession(false);
    			boolean flag = false;
    			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("workOrderRequestId")!=null && !request.getParameter("workOrderRequestId").equals("")){
					 idt = (WorkOrderRequestTbl)util.getObject("WorkOrderRequestTbl", "workOrderRequestId", request.getParameter("workOrderRequestId"), 0, 0l);
					 idt.setUpDate(resultdate);
					 idt.setUpdatedBy(genBy);
				}else{
					idt = new WorkOrderRequestTbl();
					idt.setGenDate(resultdate);
					idt.setGeneratedBy(genBy);
				}
				if(vo.getCostEst()!=null && !vo.getCostEst().equals("")){
					idt.setCostEstimation(Double.parseDouble(vo.getCostEst()));
				}
				
				idt.setWorkOrderName(vo.getOrderName());
				if(vo.getDesc()!=null && !vo.getDesc().equals("")){
					idt.setDescription(vo.getDesc());
				}
				if(vo.getReqBy()!=null && !vo.getReqBy().equals("")){
					idt.setRequestedBy(vo.getReqBy());
				}
				
				if(vo.getLocationId()!=null && !vo.getLocationId().equals("")){
					mlt = new MasterLocationTbl();
					mlt.setLocationId(Integer.parseInt(vo.getLocationId()));
					idt.setMasterLocationTbl(mlt);
				}
				if(vo.getRoom()!=null && !vo.getRoom().equals("")){
					//ncat = new NursingCategoryAssgnTbl();
					test = new MasterNursingStationTbl();
					test.setNursingStationId(Integer.parseInt(vo.getRoom()));
					idt.setMasterNursingStationTbl(test);
				}
				if(vo.getFloorId()!=null && !vo.getFloorId().equals("")){
					mft = new MasterFloorTbl();
					mft.setFloorId(Integer.parseInt(vo.getFloorId()));
					idt.setMasterFloorTbl(mft);
				}
				if(vo.getBuildingId()!=null && !vo.getBuildingId().equals("")){
					mbt = new MasterBuildingTbl();
					mbt.setBuildingId(Integer.parseInt(vo.getBuildingId()));
					idt.setMasterBuildingTbl(mbt);
				}
				if(vo.getCompany()!=null && !vo.getCompany().equals("")){
					mct = new MasterCompanyTbl();
					mct.setCompanyId(Integer.parseInt(vo.getCompany()));
					idt.setMasterCompanyTbl(mct);
				}
				if(vo.getPriority()!=null && !vo.getPriority().equals("")){
					mpt = new MasterPriorityTbl();
					mpt.setPriorityId(Integer.parseInt(vo.getPriority()));
					idt.setMasterPriorityTbl(mpt);
				}
				if(vo.getEmp()!=null && !vo.getEmp().equals("")){
					edt = new EmpDetailsTbl();
					edt.setEmployeeId(Long.parseLong(vo.getEmp()));
					idt.setEmpDetailsTbl(edt);
				}
				if(vo.getCreatedDate()!=null && !vo.getCreatedDate().equals("")){
					idt.setCreatedDate(sdf.parse(vo.getCreatedDate()));
				}
				
				if(vo.getUpdateDate()!=null && !vo.getUpdateDate().equals("")){
					idt.setUpDate(sdf.parse(vo.getUpdateDate()));	
				}
			  if(vo.getStatus()!=null && !vo.getStatus().equals("")){
				  mst = new MasterStatusTbl();
				  mst.setMasterStatusId(Integer.parseInt(vo.getStatus()));
				  idt.setMasterStatusTbl(mst);
			  }
				
				flag  = util.update(idt);
				if(request.getParameter("workOrderRequestId")!=null && !request.getParameter("workOrderRequestId").equals("")){
					if(flag){
						request.setAttribute("status","Updated Successfully");
					}else {
						request.setAttribute("status","fail to Update");
					}
				}else{
					if(flag){
						request.setAttribute("status","Saved Successfully");
					}else {
						request.setAttribute("status","fail to Save");
					}
				}
    		}
    	}catch(Exception e){
    		util.printStackTraceMessage(e);
    		log.error(e);
    	}
		return mapping.findForward("successPhysicalManagement");
	}
	public ActionForward displayPhysicalManagment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: displayPhysicalManagment :-----"+LoginUserInfo.getUserInfo(request));
		try{
			if(request.getParameter("workOrderRequestId")!=null && !request.getParameter("workOrderRequestId").equals("")){
				WorkOrderRequestTbl	idt = (WorkOrderRequestTbl)util.getObject("WorkOrderRequestTbl", "workOrderRequestId", request.getParameter("workOrderRequestId"), 0, 0l);
				if(idt!=null){
					request.setAttribute("Bean", idt);
				}
				request.setAttribute("buttonText","update");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("successPhysicalManagement");
	}
	public ActionForward searchPhysicalManagement(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----:searchPhysicalManagement :-----"+LoginUserInfo.getUserInfo(request));
		Collection<WorkOrderRequestTbl> list	=	new ArrayList<WorkOrderRequestTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPhysicalManagement(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(WorkOrderRequestTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				//id
				row.add(new JsonPrimitive(l.getWorkOrderRequestId()));
				if(l.getWorkOrderName()!=null && !l.getWorkOrderName().equals("")){
					row.add(new JsonPrimitive(l.getWorkOrderName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//location
				if(l.getMasterLocationTbl()!=null && !l.getMasterLocationTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//building
				if(l.getMasterBuildingTbl()!=null && !l.getMasterBuildingTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterBuildingTbl().getBuildingDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//floor
				if(l.getMasterFloorTbl()!=null && !l.getMasterFloorTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterFloorTbl().getFloorDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Room
				if(l.getMasterNursingStationTbl()!=null && !l.getMasterNursingStationTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterNursingStationTbl().getNursingStationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//company
				if(l.getMasterCompanyTbl()!=null && !l.getMasterCompanyTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterCompanyTbl().getCompanyDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//priority
				if(l.getMasterPriorityTbl()!=null && !l.getMasterPriorityTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterPriorityTbl().getPriorityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//emp
				if(l.getEmpDetailsTbl()!=null && !l.getEmpDetailsTbl().equals("")){
					row.add(new JsonPrimitive(l.getEmpDetailsTbl().getFirstName()+" "+l.getEmpDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Desc				
				if(l.getDescription()!=null && !l.getDescription().equals("")){
					row.add(new JsonPrimitive(l.getDescription()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//req by
				if(l.getRequestedBy()!=null && !l.getRequestedBy().equals("")){
					row.add(new JsonPrimitive(l.getRequestedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//create date
				if(l.getCreatedDate()!=null && !l.getCreatedDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getCreatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//status
				if(l.getMasterStatusTbl()!=null && !l.getMasterStatusTbl().equals("")){
					row.add(new JsonPrimitive(l.getMasterStatusTbl().getMasterStatusDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//cost estimation
				if(l.getCostEstimation()!=null && !l.getCostEstimation().equals("")){
					row.add(new JsonPrimitive(l.getCostEstimation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(l.getGeneratedBy()));
					data.add(row);
				}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("searchsuccess");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("searchfailure");
		}
		
	}
}
