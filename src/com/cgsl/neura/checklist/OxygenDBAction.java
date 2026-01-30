package com.cgsl.neura.checklist;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Calendar;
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

import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.OxygenCheckingStatusTbl;
import com.cgsl.neura.bean.OxygenCheckingStatusTbl1;
import com.cgsl.neura.bean.RefrigeratorTemperatureRecordingTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.WaterCoolerCleaningTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class OxygenDBAction extends DispatchAction {
	
	org.apache.log4j.Logger log = Logger.getLogger(OxygenDBAction.class);
	OxygenDAO fdao			=	 new OxygenDAO();
	Utility util			= 	 Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
	
	
	public ActionForward saveOxygen (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		 OxygenCheckingStatusTbl bean		=   new OxygenCheckingStatusTbl();
		try{
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
				
				OxygenCheckingStatusTbl beanOne		=  null;
				boolean saveflag=false;
				HttpSession session				    =	request.getSession(false);
				String genBy				        = "";
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				genBy							=	user.getUserName();
				Integer   locID                 = 0;
						if(request.getParameter("dateOfOxy")!=null && !request.getParameter("dateOfOxy").equals("")){
							beanOne								=	new OxygenCheckingStatusTbl();
							SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat  sdf         		=   new SimpleDateFormat(util.getDateFormat());				
							String date1                        =   sdf.format(formatter.parse(request.getParameter("dateOfOxy")));
							beanOne	=(OxygenCheckingStatusTbl)util.getObject("OxygenCheckingStatusTbl", "oxygenDate", date1, 0, 0);	
						}
					if(beanOne==null){
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locID=user.getMasterLocationTbl().getLocationId();
							bean.setLocationId(locID);
						}
						if(request.getParameter("dateOfOxy")!=null && !request.getParameter("dateOfOxy").equals("")){
							bean.setOxygenDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("dateOfOxy")));
						}
						if(request.getParameter("radAmCy1")!=null && !request.getParameter("radAmCy1").equals("")){
							bean.setReadingAmbulanceCylinder1(request.getParameter("radAmCy1"));
						}
						
						if(request.getParameter("radAmCy2")!=null && !request.getParameter("radAmCy2").equals("")){
							bean.setReadingAmbulanceCylinder2(request.getParameter("radAmCy2"));
						}
						if(request.getParameter("ohcCy1")!=null && !request.getParameter("ohcCy1").equals("")){
							bean.setOhcCylinder1(request.getParameter("ohcCy1"));
						}
						if(request.getParameter("OhcCy2")!=null && !request.getParameter("OhcCy2").equals("")){
							bean.setOhcCylinder2(request.getParameter("OhcCy2"));
						}
						if(request.getParameter("portaLif2")!=null && !request.getParameter("portaLif2").equals("")){
							bean.setPortableLifeKit(request.getParameter("portaLif2"));
						}
						if(request.getParameter("nurOff")!=null && !request.getParameter("nurOff").equals("")){
							bean.setNursingOfficerName(request.getParameter("nurOff"));
						}
						if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
							bean.setCmoMoName(request.getParameter("cmoName"));
						}
						bean.setGeneratedBy(genBy);
						bean.setGeneratedDate(resultdate);
						saveflag= util.save(bean);
				
						 if(saveflag) {
		                     request.setAttribute("status","Oxygen Status Details Saved Successfully  : "+bean.getOxygenId());
						 }else{
							 request.setAttribute("status","Failed To Create Oxygen Status Details ");
						 }
					}else{
						 request.setAttribute("status","Oxygen Status Details Already Exists For This Date!");
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
		}finally{
			bean = null;
		}
		return mapping.findForward("success");
	}
	public ActionForward saveWccsr (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		WaterCoolerCleaningTbl bean		=   new WaterCoolerCleaningTbl();
		try{
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
				
				WaterCoolerCleaningTbl beanOne		=  null;
				boolean saveflag=false;
				HttpSession session				    =	request.getSession(false);
				Integer   locID                     = 0;
				String genBy				        = "";
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				genBy							=	user.getUserName();
						if(request.getParameter("cleanedDate")!=null && !request.getParameter("cleanedDate").equals("")){
							beanOne								=	new WaterCoolerCleaningTbl();
							SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat  sdf         		=   new SimpleDateFormat(util.getDateFormat());				
							String date1                        =   sdf.format(formatter.parse(request.getParameter("cleanedDate")));
							beanOne	=(WaterCoolerCleaningTbl)util.getObject("WaterCoolerCleaningTbl", "cleanedDate", date1, 0, 0);	
						}
					if(beanOne==null){
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locID=user.getMasterLocationTbl().getLocationId();
							bean.setLocationId(locID);
						}
						if(request.getParameter("cleanedDate")!=null && !request.getParameter("cleanedDate").equals("")){
							bean.setCleanedDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("cleanedDate")));
						}
						if(request.getParameter("cleanedBy")!=null && !request.getParameter("cleanedBy").equals("")){
							bean.setCleanedBy(request.getParameter("cleanedBy"));
						}
						if(request.getParameter("nextDue")!=null && !request.getParameter("nextDue").equals("")){
							bean.setNextDue(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("nextDue")));
						}
						if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							bean.setRemarks(request.getParameter("remarks"));
						}
						if(request.getParameter("nsgSign")!=null && !request.getParameter("nsgSign").equals("")){
							bean.setNsgOfficerSign(request.getParameter("nsgSign"));
						}
						if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
							bean.setCmoSign(request.getParameter("cmoName"));
						}
						bean.setGeneratedBy(genBy);
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedTime(resultdate);
						saveflag= util.save(bean);
				
						 if(saveflag) {
		                     request.setAttribute("status","Water Cooler Cleaning Details Saved Successfully  : "+bean.getWaterCoolerId());
						 }else{
							 request.setAttribute("status","Failed To Create Water Cooler Cleaning Details ");
						 }
					}else{
						 request.setAttribute("status","Water Cooler Cleaning Details Already Exists For This Date!");
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
		}finally{
			bean = null;
		}
		return mapping.findForward("success");
	}
	public ActionForward saveRtrr (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		RefrigeratorTemperatureRecordingTbl bean		=   new RefrigeratorTemperatureRecordingTbl();
		try{
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
				RefrigeratorTemperatureRecordingTbl beanOne		=  null;
				MasterLocationTbl location=null;
				boolean saveflag=false;
				HttpSession session				    =	request.getSession(false);
				String genBy				        = "";
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				genBy							=	user.getUserName();
						if(request.getParameter("refrDate")!=null && !request.getParameter("refrDate").equals("")){
							beanOne								=	new RefrigeratorTemperatureRecordingTbl();
							SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat  sdf         		=   new SimpleDateFormat(util.getDateFormat());	
							String locationId = request.getParameter("locationId");
							String date1                        =   sdf.format(formatter.parse(request.getParameter("refrDate")));
							String shftTime =request.getParameter("shftTime");
							//beanOne	=(RefrigeratorTemperatureRecordingTbl)util.getObject("RefrigeratorTemperatureRecordingTbl", "refrDate", date1, 0, 0);
							//beanOne	=(RefrigeratorTemperatureRecordingTbl)util.getObjectWithTwoConditions("RefrigeratorTemperatureRecordingTbl", "refrDate", date1, "shftTime", shftTime);
							beanOne	=(RefrigeratorTemperatureRecordingTbl)util.getObjectWithFourConditions("RefrigeratorTemperatureRecordingTbl", "masterLocationTbl.locationId", locationId, "refrDate", date1, "shftTime", shftTime, "", "");
						}
					if(beanOne==null){
						if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
							location = new MasterLocationTbl();
							location.setLocationId(Integer.parseInt(request.getParameter("locationId")));
						}
						bean.setMasterLocationTbl(location);
						if(request.getParameter("refrDate")!=null && !request.getParameter("refrDate").equals("")){
							bean.setRefrDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("refrDate")));
						}
						if(request.getParameter("shftTime")!=null && !request.getParameter("shftTime").equals("")){
							bean.setShftTime(request.getParameter("shftTime"));
						}
						if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
							bean.setTemp(Double.parseDouble(request.getParameter("temp")));
						}
						if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							bean.setRemarks(request.getParameter("remarks"));
						}
						if(request.getParameter("nsgName")!=null && !request.getParameter("nsgName").equals("")){
							bean.setNsgName(request.getParameter("nsgName"));
						}
						if(request.getParameter("shftType")!=null && !request.getParameter("shftType").equals("")){
							bean.setShftType(request.getParameter("shftType"));
						}
						if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
							bean.setCmoName(request.getParameter("cmoName"));
						}
						bean.setGeneratedBy(genBy);
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedTime(resultdate);
						saveflag= util.save(bean);
				
						 if(saveflag) {
		                     request.setAttribute("status","Refrigerator Temperature Details Saved Successfully  : "+bean.getRefrigeratorTempId());
						 }else{
							 request.setAttribute("status","Failed To Create Refrigerator Temperature Details ");
						 }
					}else{
						 request.setAttribute("status","Refrigerator Temperature Details Already Exists For This Date!");
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
		}finally{
			bean = null;
		}
		return mapping.findForward("success");
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<OxygenCheckingStatusTbl> list	 =	new ArrayList<OxygenCheckingStatusTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session=request.getSession();
		UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(user!=null && user.getMasterLocationTbl() !=null && user.getMasterLocationTbl().getLocationId()!=null){
			locId=user.getMasterLocationTbl().getLocationId();
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	fdao.search1(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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
			Integer i =1;
			for(OxygenCheckingStatusTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				if(l.getOxygenId()!=null){
					row.add(new JsonPrimitive(l.getOxygenId().toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getOxygenDate()!=null && !l.getOxygenDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getOxygenDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReadingAmbulanceCylinder1()!=null && !l.getReadingAmbulanceCylinder1().equals("")){
					row.add(new JsonPrimitive(l.getReadingAmbulanceCylinder1().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReadingAmbulanceCylinder2()!=null && !l.getReadingAmbulanceCylinder2().equals("")){
					row.add(new JsonPrimitive(l.getReadingAmbulanceCylinder2().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getOhcCylinder1()!=null && !l.getOhcCylinder1().equals("")){
					row.add(new JsonPrimitive(l.getOhcCylinder1().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getOhcCylinder2()!=null && !l.getOhcCylinder2().equals("")){
					row.add(new JsonPrimitive(l.getOhcCylinder2().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPortableLifeKit()!=null && !l.getPortableLifeKit().equals("")){
					row.add(new JsonPrimitive(l.getPortableLifeKit().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNursingOfficerName()!=null && !l.getNursingOfficerName().equals("")){
					row.add(new JsonPrimitive(l.getNursingOfficerName().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCmoMoName()!=null && !l.getCmoMoName().equals("")){
					row.add(new JsonPrimitive(l.getCmoMoName().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getLocationId()!=null){
					MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
					row.add(new JsonPrimitive(fd.getLocationDesc()));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
		
	@SuppressWarnings("unchecked")
	public ActionForward searchWccsr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<WaterCoolerCleaningTbl> list	 =	new ArrayList<WaterCoolerCleaningTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		HttpSession session=request.getSession();
		UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;

	if(user!=null && user.getMasterLocationTbl() !=null && user.getMasterLocationTbl().getLocationId()!=null){
			locId=user.getMasterLocationTbl().getLocationId();
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	fdao.searchWccsr(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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
			Integer i =1;
			for(WaterCoolerCleaningTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				if(l.getWaterCoolerId()!=null){
					row.add(new JsonPrimitive(l.getWaterCoolerId().toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCleanedDate()!=null && !l.getCleanedDate().equals("")){
					row.add(new JsonPrimitive(sdf1.format(l.getCleanedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCleanedBy()!=null && !l.getCleanedBy().equals("")){
					row.add(new JsonPrimitive(l.getCleanedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNextDue()!=null && !l.getNextDue().equals("")){
					row.add(new JsonPrimitive(sdf1.format(l.getNextDue())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					row.add(new JsonPrimitive(l.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNsgOfficerSign()!=null && !l.getNsgOfficerSign().equals("")){
					row.add(new JsonPrimitive(l.getNsgOfficerSign()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCmoSign()!=null && !l.getCmoSign().equals("")){
					row.add(new JsonPrimitive(l.getCmoSign()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getLocationId()!=null){
					MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
					row.add(new JsonPrimitive(fd.getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward searchRtrr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<RefrigeratorTemperatureRecordingTbl> list	 =	new ArrayList<RefrigeratorTemperatureRecordingTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session=request.getSession();
		UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(user!=null && user.getMasterLocationTbl() !=null && user.getMasterLocationTbl().getLocationId()!=null){
			locId=user.getMasterLocationTbl().getLocationId();
		}

		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	fdao.searchRtrr(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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
			Integer i =1;
			for(RefrigeratorTemperatureRecordingTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				if(l.getRefrigeratorTempId()!=null){
					row.add(new JsonPrimitive(l.getRefrigeratorTempId().toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRefrDate()!=null && !l.getRefrDate().equals("")){
					row.add(new JsonPrimitive(sdf1.format(l.getRefrDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTemp()!=null && !l.getTemp().equals("")){
					row.add(new JsonPrimitive(l.getTemp()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getShftTime()!=null && !l.getShftTime().equals("")){
					row.add(new JsonPrimitive(l.getShftTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					row.add(new JsonPrimitive(l.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNsgName()!=null && !l.getNsgName().equals("")){
					row.add(new JsonPrimitive(l.getNsgName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getShftType()!=null && !l.getShftType().equals("")){
					row.add(new JsonPrimitive(l.getShftType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCmoName()!=null && !l.getCmoName().equals("")){
					row.add(new JsonPrimitive(l.getCmoName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getMasterLocationTbl()!=null && l.getMasterLocationTbl().getLocationDesc()!=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	@SuppressWarnings("rawtypes")
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----------dispaly call---------------"+LoginUserInfo.getUserInfo(request));
		OxygenCheckingStatusTbl bean		=   new OxygenCheckingStatusTbl();
		String oxygenId			=	request.getParameter("oxygenId");
		ArrayList arrayList 	=	util.tableDetails("OxygenCheckingStatusTbl", "oxygenId",oxygenId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(OxygenCheckingStatusTbl)it.next();
		}
		request.setAttribute("oxygenStatusBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}

	@SuppressWarnings("rawtypes")
	public ActionForward displayForWccsr(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		WaterCoolerCleaningTbl bean		=   new WaterCoolerCleaningTbl();
		String waterCoolerId			=	request.getParameter("waterCoolerId");
		ArrayList arrayList 	=	util.tableDetails("WaterCoolerCleaningTbl", "waterCoolerId",waterCoolerId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(WaterCoolerCleaningTbl)it.next();
		}
		request.setAttribute("WaterCoolerCleaningBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	@SuppressWarnings("rawtypes")
	public ActionForward displayForRtrr(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		RefrigeratorTemperatureRecordingTbl bean		=   new RefrigeratorTemperatureRecordingTbl();
		String refrigeratorTempId			=	request.getParameter("refrigeratorTempId");
		ArrayList arrayList 	=	util.tableDetails("RefrigeratorTemperatureRecordingTbl", "refrigeratorTempId",refrigeratorTempId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(RefrigeratorTemperatureRecordingTbl)it.next();
		}
		request.setAttribute("RefrigeratorTemperatureRecordingBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			OxygenCheckingStatusTbl bean		=   new OxygenCheckingStatusTbl();
			boolean updateFlag=false;
			HttpSession session				    =	request.getSession(false);
			String genBy				        = "";
			Integer   locID                 = 0;
			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	    =	new java.util.Date(serverTime);
			UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			genBy							=	user.getUserName();
			if(request.getParameter("oxygenId")!=null && !request.getParameter("oxygenId").equals("")){
				bean	=(OxygenCheckingStatusTbl)util.getObject("OxygenCheckingStatusTbl", "oxygenId", request.getParameter("oxygenId"), 0, 0);	
			}
			if(bean!=null && !bean.equals("")){
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
					locID=user.getMasterLocationTbl().getLocationId();
					bean.setLocationId(locID);
				}
				if(request.getParameter("radAmCy1")!=null && !request.getParameter("radAmCy1").equals("")){
					bean.setReadingAmbulanceCylinder1(request.getParameter("radAmCy1"));
				}
				if(request.getParameter("dateOfOxy")!=null && !request.getParameter("dateOfOxy").equals("")){
					bean.setOxygenDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("dateOfOxy")));
				}
				if(request.getParameter("radAmCy2")!=null && !request.getParameter("radAmCy2").equals("")){
					bean.setReadingAmbulanceCylinder2(request.getParameter("radAmCy2"));
				}
				if(request.getParameter("ohcCy1")!=null && !request.getParameter("ohcCy1").equals("")){
					bean.setOhcCylinder1(request.getParameter("ohcCy1"));
				}
				if(request.getParameter("OhcCy2")!=null && !request.getParameter("OhcCy2").equals("")){
					bean.setOhcCylinder2(request.getParameter("OhcCy2"));
				}
				if(request.getParameter("portaLif2")!=null && !request.getParameter("portaLif2").equals("")){
					bean.setPortableLifeKit(request.getParameter("portaLif2"));
				}
				if(request.getParameter("nurOff")!=null && !request.getParameter("nurOff").equals("")){
					bean.setNursingOfficerName(request.getParameter("nurOff"));
				}
				if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
					bean.setCmoMoName(request.getParameter("cmoName"));
				}
					bean.setGeneratedBy(genBy);
					bean.setGeneratedDate(resultdate);
					updateFlag= util.update(bean);
			
					 if(updateFlag) {
	                     request.setAttribute("status","Oxygen Status Details Updated Successfully  : "+bean.getOxygenId());
					 }else{
						 request.setAttribute("status","Failed To Update Oxygen Status Details ");
					 }
				}else{
					request.setAttribute("status","Failed To Find The Oxygen Status Details ");
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			return mapping.findForward("failure");
	}
		return mapping.findForward("success");
	}
public ActionForward updateRtrr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			RefrigeratorTemperatureRecordingTbl bean		=   new RefrigeratorTemperatureRecordingTbl();
			MasterLocationTbl location=null;
			boolean updateFlag=false;
			HttpSession session				    =	request.getSession(false);
			String genBy				        = "";
			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	    =	new java.util.Date(serverTime);
			UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			genBy							=	user.getUserName();
			if(request.getParameter("refrigeratorTempId")!=null && !request.getParameter("refrigeratorTempId").equals("")){
				bean	=(RefrigeratorTemperatureRecordingTbl)util.getObject("RefrigeratorTemperatureRecordingTbl", "refrigeratorTempId", request.getParameter("refrigeratorTempId"), 0, 0);	
			}
			boolean update=false;
			if(request.getParameter("refrDate")!=null && !request.getParameter("refrDate").equals("") && request.getParameter("shftTime")!=null && !request.getParameter("shftTime").equals("")){
				if(request.getParameter("refrDate")!=null && !request.getParameter("refrDate").equals("")){
					
					//String date1                        =   new SimpleDateFormat("dd/MM/yyyy").format(bean.getRefrDate());
					//String shftTime1 =bean.getShftTime();
					String locationId = request.getParameter("locationId");
				//	String date2=(request.getParameter("refrDate").toString());
					
					String shiftTime2=request.getParameter("shftTime").toString();
					//SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
					//String date2                        =   sdf.format(formatter.parse(request.getParameter("refrDate")));
					
					SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat  sdf         		=   new SimpleDateFormat(util.getDateFormat());	
					String date2                        =   sdf.format(formatter.parse(request.getParameter("refrDate")));
					//RefrigeratorTemperatureRecordingTbl beanOne	=(RefrigeratorTemperatureRecordingTbl)util.getObjectWithTwoConditions("RefrigeratorTemperatureRecordingTbl", "refrDate", date2, "shftTime", shiftTime2);
					RefrigeratorTemperatureRecordingTbl beanOne	=(RefrigeratorTemperatureRecordingTbl)util.getObjectWithFourConditions("RefrigeratorTemperatureRecordingTbl", "masterLocationTbl.locationId", locationId, "refrDate", date2, "shftTime", shiftTime2, "", "");
					if(beanOne!=null && !beanOne.equals("")){
						update=true;
					}
				}
			}
			if(update && bean!=null && !bean.equals("")){
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					location = new MasterLocationTbl();
					location.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				}
				bean.setMasterLocationTbl(location);
				if(request.getParameter("refrDate")!=null && !request.getParameter("refrDate").equals("")){
					bean.setRefrDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("refrDate")));
				}
				if(request.getParameter("shftTime")!=null && !request.getParameter("shftTime").equals("")){
					bean.setShftTime(request.getParameter("shftTime"));
				}
				if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
					bean.setTemp(Double.parseDouble(request.getParameter("temp")));
				}
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					bean.setRemarks(request.getParameter("remarks"));
				}
				if(request.getParameter("nsgName")!=null && !request.getParameter("nsgName").equals("")){
					bean.setNsgName(request.getParameter("nsgName"));
				}
				if(request.getParameter("shftType")!=null && !request.getParameter("shftType").equals("")){
					bean.setShftType(request.getParameter("shftType"));
				}
				if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
					bean.setCmoName(request.getParameter("cmoName"));
				}
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
					updateFlag= util.update(bean);
			
					 if(updateFlag) {
	                     request.setAttribute("status","Refrigerator Temperature Details Updated Successfully  : "+bean.getRefrigeratorTempId());
					 }else{
						 request.setAttribute("status","Failed To Update Refrigerator Temperature Details ");
					 }
				}else{
					request.setAttribute("status","Refrigerator Temperature Details Already Exist");
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			return mapping.findForward("failure");
	}
		return mapping.findForward("success");
	}
public ActionForward updateWccsr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	try{
		TokenProcessor tp					=	TokenProcessor.getInstance();
		Integer   locID                 = 0;
		if(tp.isTokenValid(request,true)) {
		WaterCoolerCleaningTbl bean		=   new WaterCoolerCleaningTbl();
		boolean updateFlag=false;
		HttpSession session				    =	request.getSession(false);
		String genBy				        = "";
		long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	    =	new java.util.Date(serverTime);
		UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		genBy							=	user.getUserName();
		if(request.getParameter("waterCoolerId")!=null && !request.getParameter("waterCoolerId").equals("")){
			bean	=(WaterCoolerCleaningTbl)util.getObject("WaterCoolerCleaningTbl", "waterCoolerId", request.getParameter("waterCoolerId"), 0, 0);	
		}
		if(bean!=null && !bean.equals("")){
			if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locID=user.getMasterLocationTbl().getLocationId();
				bean.setLocationId(locID);
			}
			if(request.getParameter("cleanedDate")!=null && !request.getParameter("cleanedDate").equals("")){
				bean.setCleanedDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("cleanedDate")));
			}
			if(request.getParameter("cleanedBy")!=null && !request.getParameter("cleanedBy").equals("")){
				bean.setCleanedBy(request.getParameter("cleanedBy"));
			}
			if(request.getParameter("nextDue")!=null && !request.getParameter("nextDue").equals("")){
				bean.setNextDue(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("nextDue")));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				bean.setRemarks(request.getParameter("remarks"));
			}
			if(request.getParameter("nsgSign")!=null && !request.getParameter("nsgSign").equals("")){
				bean.setNsgOfficerSign(request.getParameter("nsgSign"));
			}
			if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
				bean.setCmoSign(request.getParameter("cmoName"));
			}
			bean.setGeneratedBy(genBy);
			bean.setGeneratedTime(resultdate);
				updateFlag= util.update(bean);
		
				 if(updateFlag) {
                     request.setAttribute("status","Water Cooler Cleaning Details Updated Successfully  : "+bean.getWaterCoolerId());
				 }else{
					 request.setAttribute("status","Failed To Update Water Cooler Cleaning Details ");
				 }
			}else{
				request.setAttribute("status","Failed To Find The Water Cooler Cleaning Details ");
			}
		}
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
		return mapping.findForward("failure");
}
	return mapping.findForward("success");
}






//Oxygen cylinder ohc1
public ActionForward saveOxygen1 (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	 OxygenCheckingStatusTbl1 bean		=   new OxygenCheckingStatusTbl1();
	try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			
			OxygenCheckingStatusTbl1 beanOne		=  null;
			boolean saveflag=false;
			HttpSession session				    =	request.getSession(false);
			String genBy				        = "";
			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	    =	new java.util.Date(serverTime);
			UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			genBy							=	user.getUserName();
			Integer locID                    =   0;
					if(request.getParameter("dateOfOxy")!=null && !request.getParameter("dateOfOxy").equals("")){
						beanOne								=	new OxygenCheckingStatusTbl1();
						SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat  sdf         		=   new SimpleDateFormat(util.getDateFormat());				
						String date1                        =   sdf.format(formatter.parse(request.getParameter("dateOfOxy")));
						beanOne	=(OxygenCheckingStatusTbl1)util.getObject("OxygenCheckingStatusTbl1", "oxygenDate", date1, 0, 0);	
					}
				if(beanOne==null){
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						bean.setLocationId(locID);
					}
					if(request.getParameter("dateOfOxy")!=null && !request.getParameter("dateOfOxy").equals("")){
						bean.setOxygenDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("dateOfOxy")));
					}
					if(request.getParameter("radAmCy1")!=null && !request.getParameter("radAmCy1").equals("")){
						bean.setReadingAmbulanceCylinder1(request.getParameter("radAmCy1"));
					}
					
					if(request.getParameter("radAmCy2")!=null && !request.getParameter("radAmCy2").equals("")){
						bean.setReadingAmbulanceCylinder2(request.getParameter("radAmCy2"));
					}
					if(request.getParameter("ohcCy1")!=null && !request.getParameter("ohcCy1").equals("")){
						bean.setOhcCylinder1(request.getParameter("ohcCy1"));
					}
					if(request.getParameter("OhcCy2")!=null && !request.getParameter("OhcCy2").equals("")){
						bean.setOhcCylinder2(request.getParameter("OhcCy2"));
					}
					if(request.getParameter("portaLif2")!=null && !request.getParameter("portaLif2").equals("")){
						bean.setPortableLifeKit(request.getParameter("portaLif2"));
					}
					if(request.getParameter("nurOff")!=null && !request.getParameter("nurOff").equals("")){
						bean.setNursingOfficerName(request.getParameter("nurOff"));
					}
					if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
						bean.setCmoMoName(request.getParameter("cmoName"));
					}
					bean.setGeneratedBy(genBy);
					bean.setGeneratedDate(resultdate);
					saveflag= util.save(bean);
			
					 if(saveflag) {
	                     request.setAttribute("status","Oxygen Status Details Saved Successfully  : "+bean.getOxygenIdOHC1());
					 }else{
						 request.setAttribute("status","Failed To Create Oxygen Status Details ");
					 }
				}else{
					 request.setAttribute("status","Oxygen Status Details Already Exists For This Date!");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
	}finally{
		bean = null;
	}
	return mapping.findForward("success");
}





@SuppressWarnings("unchecked")
public ActionForward search1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
	HttpSession session=request.getSession();
	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
	Integer locId=0;
	Collection<OxygenCheckingStatusTbl1> list	 =	new ArrayList<OxygenCheckingStatusTbl1>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date fromDate			=	null;
	Date toDate				=	null;
	if(user!=null && user.getMasterLocationTbl() !=null && user.getMasterLocationTbl().getLocationId()!=null){
		locId=user.getMasterLocationTbl().getLocationId();
	}
	if(fromDate1 != null && !fromDate1.equals("")) {
		fromDate			=	util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1 != null && !toDate1.equals("")) {
		toDate				=	util.convertStringToDateFormat(toDate1);
	}
	JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	fdao.search2(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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
		Integer i =1;
		for(OxygenCheckingStatusTbl1 l : list) {
			JsonArray row 				= 	new JsonArray();
			row.add(new JsonPrimitive(i.toString()));
			if(l.getOxygenIdOHC1()!=null){
				row.add(new JsonPrimitive(l.getOxygenIdOHC1().toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getOxygenDate()!=null && !l.getOxygenDate().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getOxygenDate())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getReadingAmbulanceCylinder1()!=null && !l.getReadingAmbulanceCylinder1().equals("")){
				row.add(new JsonPrimitive(l.getReadingAmbulanceCylinder1().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getReadingAmbulanceCylinder2()!=null && !l.getReadingAmbulanceCylinder2().equals("")){
				row.add(new JsonPrimitive(l.getReadingAmbulanceCylinder2().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getOhcCylinder1()!=null && !l.getOhcCylinder1().equals("")){
				row.add(new JsonPrimitive(l.getOhcCylinder1().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getOhcCylinder2()!=null && !l.getOhcCylinder2().equals("")){
				row.add(new JsonPrimitive(l.getOhcCylinder2().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getPortableLifeKit()!=null && !l.getPortableLifeKit().equals("")){
				row.add(new JsonPrimitive(l.getPortableLifeKit().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getNursingOfficerName()!=null && !l.getNursingOfficerName().equals("")){
				row.add(new JsonPrimitive(l.getNursingOfficerName().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getCmoMoName()!=null && !l.getCmoMoName().equals("")){
				row.add(new JsonPrimitive(l.getCmoMoName().replaceAll("\\r\\n|\\r|\\n", " ")));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
				row.add(new JsonPrimitive(l.getGeneratedBy()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getGeneratedDate()!=null){
				row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getLocationId()!=null){
				MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
				row.add(new JsonPrimitive(fd.getLocationDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			/*if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
				row.add(new JsonPrimitive(l.getUpdatedBy()));
			}else{
				row.add(new JsonPrimitive(""));
			}*/
			/*if(l.getUpdatedDate()!=null){
				row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
			}else{
				row.add(new JsonPrimitive(""));
			}*/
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
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
	
@SuppressWarnings("rawtypes")
public ActionForward display1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	log.info("-----------dispaly call---------------"+LoginUserInfo.getUserInfo(request));
	OxygenCheckingStatusTbl1 bean		=   new OxygenCheckingStatusTbl1();
	String oxygenIdOHC1			=	request.getParameter("oxygenIdOHC1");
	ArrayList arrayList 	=	util.tableDetails("OxygenCheckingStatusTbl1", "oxygenIdOHC1",oxygenIdOHC1 );
	Iterator it				=	arrayList.iterator();
	while(it.hasNext()) {
		bean				=	(OxygenCheckingStatusTbl1)it.next();
	}
	request.setAttribute("oxygenStatusBean", bean);
	request.setAttribute("buttonText",new String("update"));						
	return mapping.findForward("display1");
}


public ActionForward update1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	try{
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
		OxygenCheckingStatusTbl1 bean		=   new OxygenCheckingStatusTbl1();
		boolean updateFlag=false;
		HttpSession session				    =	request.getSession(false);
		String genBy				        = "";
		Integer locID                       = 0;
		long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	    =	new java.util.Date(serverTime);
		UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		genBy							=	user.getUserName();
		if(request.getParameter("oxygenId")!=null && !request.getParameter("oxygenId").equals("")){
			bean	=(OxygenCheckingStatusTbl1)util.getObject("OxygenCheckingStatusTbl1", "oxygenIdOHC1", request.getParameter("oxygenId"), 0, 0);	
		}
		if(bean!=null && !bean.equals("")){
			if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locID=user.getMasterLocationTbl().getLocationId();
				bean.setLocationId(locID);
			}
			if(request.getParameter("radAmCy1")!=null && !request.getParameter("radAmCy1").equals("")){
				bean.setReadingAmbulanceCylinder1(request.getParameter("radAmCy1"));
			}
			if(request.getParameter("dateOfOxy")!=null && !request.getParameter("dateOfOxy").equals("")){
				bean.setOxygenDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("dateOfOxy")));
			}
			if(request.getParameter("radAmCy2")!=null && !request.getParameter("radAmCy2").equals("")){
				bean.setReadingAmbulanceCylinder2(request.getParameter("radAmCy2"));
			}
			if(request.getParameter("ohcCy1")!=null && !request.getParameter("ohcCy1").equals("")){
				bean.setOhcCylinder1(request.getParameter("ohcCy1"));
			}
			if(request.getParameter("OhcCy2")!=null && !request.getParameter("OhcCy2").equals("")){
				bean.setOhcCylinder2(request.getParameter("OhcCy2"));
			}
			if(request.getParameter("portaLif2")!=null && !request.getParameter("portaLif2").equals("")){
				bean.setPortableLifeKit(request.getParameter("portaLif2"));
			}
			if(request.getParameter("nurOff")!=null && !request.getParameter("nurOff").equals("")){
				bean.setNursingOfficerName(request.getParameter("nurOff"));
			}
			if(request.getParameter("cmoName")!=null && !request.getParameter("cmoName").equals("")){
				bean.setCmoMoName(request.getParameter("cmoName"));
			}
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDate(resultdate);
				updateFlag= util.update(bean);
		
				 if(updateFlag) {
                     request.setAttribute("status","Oxygen Status Details Updated Successfully  : "+bean.getOxygenIdOHC1());
				 }else{
					 request.setAttribute("status","Failed To Update Oxygen Status Details ");
				 }
			}else{
				request.setAttribute("status","Failed To Find The Oxygen Status Details ");
			}
		}
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
		return mapping.findForward("failure");
}
	return mapping.findForward("success");
}
	
}	