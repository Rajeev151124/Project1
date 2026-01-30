package com.cgsl.neura.complaintTrackingSystem;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.PmsDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class PMSDetailsDBAction  extends DispatchAction{
	PMSDetailsDAO dao     			=    new PMSDetailsDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(PMSDetailsDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
				boolean saveFlag 					=	false;
				PmsDetailsTbl pms=null;
				MasterDepartmentTbl mdt=null;
				java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				boolean flag            = true;
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				synchronized (this) {
					pms	=	new PmsDetailsTbl();
					mdt =   new MasterDepartmentTbl();
					Long equipCode=0l;
					equipCode=Long.parseLong(request.getParameter("equipmentId"));
					flag=dao.getSchedule(equipCode);
					if(flag){
								
						if(request.getParameter("equipmentId") != null && !request.getParameter("equipmentId").equals("")) {
							pms.setEquipmentCode(Long.parseLong(request.getParameter("equipmentId")));
						}else{
							pms.setEquipmentCode(0l);
						}
						if(request.getParameter("equipmentDesc") != null && !request.getParameter("equipmentDesc").equals("")) {
							pms.setEquipmentDesc(request.getParameter("equipmentDesc"));
						}else{
							pms.setEquipmentDesc("");
						}
						if(request.getParameter("manufacturer") != null && !request.getParameter("manufacturer").equals("")) {
							pms.setManufacturer(request.getParameter("manufacturer"));
						}else{
							pms.setManufacturer("");
						}
						if(request.getParameter("model") != null && !request.getParameter("model").equals("")) {
							pms.setModel(request.getParameter("model"));
						}else{
							pms.setModel("");
						}
						if(request.getParameter("serialNo") != null && !request.getParameter("serialNo").equals("")) {
						pms.setSerialNo(request.getParameter("serialNo"));
						}else{
							pms.setSerialNo("");
						}
						if(request.getParameter("dealer")!=null && !request.getParameter("dealer").equals("")){
						pms.setDealer(request.getParameter("dealer"));
						}else{
							pms.setDealer("");
						}
						if(request.getParameter("equipmentCost") != null && !request.getParameter("equipmentCost").equals("")) {
							pms.setEquipmentCost(Double.parseDouble(request.getParameter("equipmentCost")));
						}else{
							pms.setEquipmentCost(0.0);
						}
						if(request.getParameter("installedDate") != null && !request.getParameter("installedDate").equals("")) {
						    Date installedDate=util.convertStringToDateFormat(request.getParameter("installedDate"));
							pms.setInstalledDate(installedDate);
						}
						if(request.getParameter("equipmentLife") != null && !request.getParameter("equipmentLife").equals("")) {
							pms.setEquipmentLife(request.getParameter("equipmentLife"));
						}else{
							pms.setEquipmentLife("");
						}
						String depDesc=request.getParameter("userDept");
						Integer deptId=0;
						MasterDepartmentTbl mt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc", depDesc, 0, 0l);
						if(mt!=null && !mt.equals("")){
							deptId=mt.getDeptId();
						}
						if(request.getParameter("userDept") != null && !request.getParameter("userDept").equals("")) {
							mdt.setDeptId(deptId);
							pms.setUserDept(mdt);
						}else{
							mdt.setDeptId(0);
							pms.setUserDept(mdt);
						}
						if(request.getParameter("contract") != null && !request.getParameter("contract").equals("")) {
							pms.setContract(request.getParameter("contract"));
						}else{
							pms.setContract("");
						}
						if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
							Date fromDate=util.convertStringToDateFormat(request.getParameter("fromDate"));
							pms.setFromDate(fromDate);
						}
						if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
							Date toDate=util.convertStringToDateFormat(request.getParameter("toDate"));
							pms.setToDate(toDate);
						}
						if(request.getParameter("contractCost") != null && !request.getParameter("contractCost").equals("")) {
							pms.setContractCost(Double.parseDouble(request.getParameter("contractCost")));
						}else{
							pms.setContractCost(0.0);
						}
						if(request.getParameter("servicedBy") != null && !request.getParameter("servicedBy").equals("")) {
							pms.setServicedBy(request.getParameter("servicedBy"));
						}else{
							pms.setServicedBy("");
						}
						if(request.getParameter("servicingCompany") != null && !request.getParameter("servicingCompany").equals("")) {
							pms.setServiceCompany(request.getParameter("servicingCompany"));
						}else{
						    pms.setServiceCompany("");
						}
						if(request.getParameter("phNo") != null && !request.getParameter("phNo").equals("")) {
							pms.setPhoneNum(request.getParameter("phNo"));
						}else{
							pms.setPhoneNum("");
						}
						if(request.getParameter("serviceEngineer") != null && !request.getParameter("serviceEngineer").equals("")) {
							pms.setServiceEngineer(request.getParameter("serviceEngineer"));
						}else{
							pms.setServiceEngineer("");
						}
						if(request.getParameter("mobileNo") != null && !request.getParameter("mobileNo").equals("")) {
							pms.setMobileNum(request.getParameter("mobileNo"));
						}else{
							pms.setMobileNum("");
						}
						if(request.getParameter("pmsSchedule") != null && !request.getParameter("pmsSchedule").equals("")) {
							    pms.setPmsSchedule(request.getParameter("pmsSchedule"));
						}else{
							pms.setPmsSchedule("");
						}	
						if(request.getParameter("serviceToBeDone") != null && !request.getParameter("serviceToBeDone").equals("")) {
							pms.setServiceToBeDone(request.getParameter("serviceToBeDone"));
						}else{
							pms.setServiceToBeDone("");
						}
						if(request.getParameter("maintainBy")!=null && !request.getParameter("maintainBy").equals("")){
							pms.setMaintainBy(request.getParameter("maintainBy"));
						}else{
							pms.setMaintainBy("");
						}
					   pms.setPmsStatus("Opened");
					   pms.setGeneratedDate(resultdate);
					   pms.setPmsDate(resultdate);
					   pms.setPmsScheduleDate(resultdate);
					   pms.setScheduleOpenDateTime(resultdate);
					   pms.setScheduleBy(genBy);
					
						saveFlag			 =	dao.save(pms);
						if(saveFlag) {    
							request.setAttribute("status","PMS Details Saved Successfully");
					     }else{
							request.setAttribute("status","Failed To Save PMS Details");
						 }
						}else{
							request.setAttribute("status", "PMS Details are Already Scheduled For This Equipment Code & Desc");
						}
				}
			}
			
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	@SuppressWarnings("unchecked")
	public ActionForward searchPmsDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchPmsDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		String maintainBy="";
		if(request.getParameter("maintainBy")!=null && !request.getParameter("maintainBy").equals("")){
			maintainBy = request.getParameter("maintainBy");
		}
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer deptID 				=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPmsDetails(fromDate, toDate, pageNo,maintainBy, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),deptID);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int i=1;
			for(Object[] ed : list) {
				
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(i+""));
				row.add(new JsonPrimitive(ed[0].toString()));
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(sdf.format(ed[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(""));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>9 && ed[9]!=null){
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}if(ed.length>10 && ed[10]!=null){
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
		
				data.add(row);
				i++;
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	@SuppressWarnings("unchecked")
	public ActionForward searchUpdatePmsDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchUpdatePmsDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer deptID 				=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		
	
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchUpdatePmsDetails(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),deptID);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int i=1;
			for(Object[] ed : list) {
				
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(i+""));
				row.add(new JsonPrimitive(ed[0].toString()));
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>5 && ed[5]!=null){
					//row.add(new JsonPrimitive(ed[5].toString()));   //sohaib
					row.add(new JsonPrimitive(sdf.format(ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(""));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(""));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				i++;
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward getStatusDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: getStatusDetails :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String completedDate=sdf.format(resultdate);
			Date completedDateTime=sdf.parse(completedDate);
			Date OpenTime=null;
			String action = "";
			if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
				action = request.getParameter("value");
			}
			int pmsId=0;
			if(request.getParameter("pmsId")!=null && !request.getParameter("pmsId").equals("")){
				pmsId	=	Integer.parseInt(request.getParameter("pmsId"));
			}
			
			PmsDetailsTbl pdt	= (PmsDetailsTbl)util.getObject1("PmsDetailsTbl", "pmsId",pmsId,0,0l); 
			if(pdt!=null){
			 OpenTime=	pdt.getScheduleOpenDateTime();
			}
			
			if(pdt!=null && action.equalsIgnoreCase("In Process")){
				pdt.setPmsStatus("In Process");
			       flag=	util.update(pdt);
			}else if(pdt!=null && action.equalsIgnoreCase("Pending")){
				pdt.setPmsStatus("Pending");
				    flag=	util.update(pdt);
			}else if(pdt!=null &&  action.equalsIgnoreCase("Completed")){
				pdt.setPmsStatus("Completed");
				pdt.setCompletedDateTime(completedDateTime);
				long diff = completedDateTime.getTime() - OpenTime.getTime(); 
				long daysBetween = (diff / (1000 * 60 * 60 * 24));
				long diffHours = diff / (60 * 60 * 1000) % 24;
				long diffMinutes = diff / (60 * 1000) % 60;
				String dh=String.valueOf(diffHours);
				String dm=String.valueOf(diffMinutes);
				String db=String.valueOf(daysBetween);
				String a=db.concat("days");
				String s=dh.concat("hrs");
				String s1=dm.concat("mins");
				String s2=a.concat(s).concat(s1);
				pdt.setDownTimeTaken(s2);
			    flag=	util.update(pdt);
			}
			
			if(flag){
				response.getWriter().print("Pms Status Changed succesfully");
			}else{
				response.getWriter().print("Failed to Change Pms Status");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward statusRemarks(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: statusRemarks :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String RemarksOfStatus	=	request.getParameter("RemarksOfStatus");
			PmsDetailsTbl pdt	= (PmsDetailsTbl)util.getObjectWithTwoConditions("PmsDetailsTbl", "pmsId",(request.getParameter("pmsId")),"",""); 
			if(pdt!=null){
				pdt.setPmsRemarks(RemarksOfStatus);
			flag=	util.update(pdt);
			}
			
			if(flag){
				response.getWriter().print("Remarks Saved succesfully");
			}else{
				response.getWriter().print("Failed to Save Remarks");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward statusCancelRemarks(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: statusCancelRemarks :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			PmsDetailsTbl pdt	= (PmsDetailsTbl)util.getObjectWithTwoConditions("PmsDetailsTbl", "pmsId",(request.getParameter("pms")),"",""); 
			if(pdt!=null){
//				pdt.setPmsStatus("Cancelled");
				pdt.setPmsStatus("Cancel");
			flag=	util.update(pdt);
			}
			
			if(flag){
				response.getWriter().print("Remarks Saved succesfully");
			}else{
				response.getWriter().print("Failed to Save Remarks");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward savePmsCompletedDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: savePmsCompletedDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean flag=false;
				
				synchronized (this) {
				
					PmsDetailsTbl pdt	= (PmsDetailsTbl)util.getObjectWithTwoConditions("PmsDetailsTbl", "pmsId",(request.getParameter("pmsId")),"",""); 
					if(pdt!=null){
						if(request.getParameter("accessoriesUsed") != null && !request.getParameter("accessoriesUsed").equals("")) {
							pdt.setAccessoriesUsed(request.getParameter("accessoriesUsed"));
						}else{
							pdt.setAccessoriesUsed("");
						}
						if(request.getParameter("sparesReplaced") != null && !request.getParameter("sparesReplaced").equals("")) {
							pdt.setSparesReplaced(request.getParameter("sparesReplaced"));
						}else{
							pdt.setSparesReplaced("");
						}
						if(request.getParameter("consumablesUsed") != null && !request.getParameter("consumablesUsed").equals("")) {
							pdt.setConsumablesUsed(request.getParameter("consumablesUsed"));
						}else{
							pdt.setConsumablesUsed("");
						}
						if(request.getParameter("downTimeTaken") != null && !request.getParameter("downTimeTaken").equals("")) {
							pdt.setDownTimeTaken(request.getParameter("downTimeTaken"));
						}else{
							pdt.setDownTimeTaken("");
						}
						if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
							pdt.setRemarks(request.getParameter("remarks"));
						}else{
							pdt.setRemarks("");
						}
						if(request.getParameter("servicesDoneBy")!=null && !request.getParameter("servicesDoneBy").equals("")){
							pdt.setServiceDoneBy(request.getParameter("servicesDoneBy"));
						}else{
							pdt.setServiceDoneBy("");
						}
						pdt.setPmsStatus("Close");
					     flag=	util.update(pdt);
					}
						if( flag) {    
							request.setAttribute("status","PMS Completed Details Saved Successfully");
					     }else{
							request.setAttribute("status","Failed To Save PMS Completed Details");
						 }
						}
			}
			
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("completed");
	}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
		PmsDetailsTbl gvo              		=	(PmsDetailsTbl)form;
		gvo										=	dao.getPmsDetails(gvo);		
		request.setAttribute("groupbean", gvo);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	public ActionForward updatePmsDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: updatePmsDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		
		try{
				HttpSession session							=	request.getSession(false);
				long serverTime 							=	System.currentTimeMillis(); 
				java.util.Date resultdate 					=	new java.util.Date(serverTime);
				boolean flag= false;
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				String currentDate					=	sdf1.format(resultdate);
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				synchronized (this) {
					PmsDetailsTbl bean	= (PmsDetailsTbl)util.getObject1("PmsDetailsTbl", "pmsId",Integer.parseInt(request.getParameter("pmsId")),0,0l); 
					if(bean.getPmsId()!=null){
						
					    if(request.getParameter("dealer")!=null && !request.getParameter("dealer").equals("")){
						bean.setDealer(request.getParameter("dealer"));
					     }else{
						  bean.setDealer("");
					      }
						if(request.getParameter("equipmentCost") != null && !request.getParameter("equipmentCost").equals("")) {
							bean.setEquipmentCost(Double.parseDouble(request.getParameter("equipmentCost")));
						}else{
							bean.setEquipmentCost(0.0);
						}
						if(request.getParameter("installedDate") != null && !request.getParameter("installedDate").equals("")) {
						    Date installedDate=util.convertStringToDateFormat(request.getParameter("installedDate"));
						    bean.setInstalledDate(installedDate);
						}
						if(request.getParameter("equipmentLife") != null && !request.getParameter("equipmentLife").equals("")) {
							bean.setEquipmentLife(request.getParameter("equipmentLife"));
						}else{
							bean.setEquipmentLife("");
						}
						
						if(request.getParameter("contract") != null && !request.getParameter("contract").equals("")) {
							bean.setContract(request.getParameter("contract"));
						}else{
							bean.setContract("");
						}
						if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
							Date fromDate=util.convertStringToDateFormat(request.getParameter("fromDate"));
							bean.setFromDate(fromDate);
						}
						if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
							Date toDate=util.convertStringToDateFormat(request.getParameter("toDate"));
							bean.setToDate(toDate);
						}
						if(request.getParameter("contractCost") != null && !request.getParameter("contractCost").equals("")) {
							bean.setContractCost(Double.parseDouble(request.getParameter("contractCost")));
						}else{
							bean.setContractCost(0.0);
						}
						if(request.getParameter("servicedBy") != null && !request.getParameter("servicedBy").equals("")) {
							bean.setServicedBy(request.getParameter("servicedBy"));
						}else{
							bean.setServicedBy("");
						}
						if(request.getParameter("servicingCompany") != null && !request.getParameter("servicingCompany").equals("")) {
							bean.setServiceCompany(request.getParameter("servicingCompany"));
						}else{
							bean.setServiceCompany("");
						}
						if(request.getParameter("phNo") != null && !request.getParameter("phNo").equals("")) {
							bean.setPhoneNum(request.getParameter("phNo"));
						}else{
							bean.setPhoneNum("");
						}
						if(request.getParameter("serviceEngineer") != null && !request.getParameter("serviceEngineer").equals("")) {
							bean.setServiceEngineer(request.getParameter("serviceEngineer"));
						}else{
							bean.setServiceEngineer("");
						}
						if(request.getParameter("mobileNo") != null && !request.getParameter("mobileNo").equals("")) {
							bean.setMobileNum(request.getParameter("mobileNo"));
						}else{
							bean.setMobileNum("");
						}
						if(request.getParameter("pmsSchedule") != null && !request.getParameter("pmsSchedule").equals("")) {
							bean.setPmsSchedule(request.getParameter("pmsSchedule"));
						}else{
							bean.setPmsSchedule("");
						}
						if(request.getParameter("serviceToBeDone") != null && !request.getParameter("serviceToBeDone").equals("")) {
							bean.setServiceToBeDone(request.getParameter("serviceToBeDone"));
						}else{
							bean.setServiceToBeDone("");
						}
						bean.setUpdateDatetime(sdf1.parse(currentDate));
						bean.setUpdatedBy(genBy);
					}
					flag	=util.update(bean);
				
		}
				if(flag){
					request.setAttribute("status", "PMS Details updated successfully");
				}else{
					request.setAttribute("status", "failed to update");
				}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward pmsCancel(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: pmsCancel :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String CancelReason	=	request.getParameter("CancelReason");
			PmsDetailsTbl eps	= (PmsDetailsTbl)util.getObject1("PmsDetailsTbl", "pmsId",Integer.parseInt(request.getParameter("pmsId")),0,0l); 
			if(eps!=null){
			eps.setCancelRemarks(CancelReason);
			eps.setPmsStatus("Cancel");
			eps.setCancelBy(genBy);
			eps.setCancelDate(resultdate);
			flag=	util.update(eps);
			}
			
			if(flag){
				response.getWriter().print("PMS Details Cancelled succesfully");
			}else{
				response.getWriter().print("Failed to Cancel PMS Details");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
}
	