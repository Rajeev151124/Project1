package com.cgsl.neura.ambulanceManagement;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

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
import org.hibernate.Session;

import com.cgsl.neura.bean.AmbulanceFuelRefillingTbl;
import com.cgsl.neura.bean.AmbulanceServiceManagementTbl;
import com.cgsl.neura.bean.BookBedTbl;

import com.cgsl.neura.bean.EpisodeDetailsTbl;

import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPersonalHistoryTbl;
import com.cgsl.neura.bean.PatientClinicalImagesTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientPersonalHistoryTbl;

import com.cgsl.neura.bean.UserProfilesTbl;

import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;


public class AmbulanceMgmtDBAction extends DispatchAction {

	org.apache.log4j.Logger log = Logger.getLogger(AmbulanceMgmtDBAction.class);
	AmbulanceMgmtDAO edao			=	 new AmbulanceMgmtDAO();
	Utility util			= 	 Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");

	public ActionForward saveAfr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			AmbulanceFuelRefillingTbl afrt = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy					=	user.getUserName()+"-";
				
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("fuelRefillId")!=null && !request.getParameter("fuelRefillId").equals("") && !request.getParameter("fuelRefillId").equalsIgnoreCase("null")){
					afrt=(AmbulanceFuelRefillingTbl)util.getObjectWithTwoConditionsUniqueResult("AmbulanceFuelRefillingTbl", "fuelRefillId", request.getParameter("fuelRefillId"), "", "");
				}
				if(afrt!=null && !afrt.equals("")){

					if(request.getParameter("refillDate")!=null && !request.getParameter("refillDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("refillDate"));
						afrt.setRefillDate(converteddate);
					}
					if(request.getParameter("vehicleNo")!=null && !request.getParameter("vehicleNo").equals("")){
						afrt.setVehicleNo(request.getParameter("vehicleNo"));	
						}else{
							afrt.setVehicleNo("");
						}
					if(request.getParameter("openingKms")!=null && !request.getParameter("openingKms").equals("")){
						afrt.setOpeningKms(request.getParameter("openingKms"));	
						}else{
							afrt.setOpeningKms("");
						}
					if(request.getParameter("closingKms")!=null && !request.getParameter("closingKms").equals("")){
						afrt.setClosingKms(request.getParameter("closingKms"));
					}else{
						afrt.setClosingKms("");
					}
					if(request.getParameter("totalKms")!=null && !request.getParameter("totalKms").equals("")){
						afrt.setTotalKms(request.getParameter("totalKms"));
					}else{
						afrt.setTotalKms("");
					}
					if(request.getParameter("fuelRefilled")!=null && !request.getParameter("fuelRefilled").equals("")){
						afrt.setFuelRefilled(Double.parseDouble(request.getParameter("fuelRefilled")));
					}else{
						afrt.setFuelRefilled(null);
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						afrt.setRemarks(request.getParameter("remarks"));
					}else{
						afrt.setRemarks("");
					}
					
					afrt.setUpdatedBy(genBy);
					afrt.setUpdatedDateTime(date);
					boolean upFlag=util.update(afrt);
					if(upFlag) {
						request.setAttribute("status","Ambulance Fuel Refilling details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Ambulance Fuel Refilling details ");
					}

				}else{

					afrt = new AmbulanceFuelRefillingTbl();
					if(request.getParameter("refillDate")!=null && !request.getParameter("refillDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("refillDate"));
						afrt.setRefillDate(converteddate);
					}
					if(request.getParameter("vehicleNo")!=null && !request.getParameter("vehicleNo").equals("")){
						afrt.setVehicleNo(request.getParameter("vehicleNo"));	
						}else{
							afrt.setVehicleNo("");
						}
					if(request.getParameter("openingKms")!=null && !request.getParameter("openingKms").equals("")){
						afrt.setOpeningKms(request.getParameter("openingKms"));	
						}else{
							afrt.setOpeningKms("");
						}
					if(request.getParameter("closingKms")!=null && !request.getParameter("closingKms").equals("")){
						afrt.setClosingKms(request.getParameter("closingKms"));
					}else{
						afrt.setClosingKms("");
					}
					if(request.getParameter("totalKms")!=null && !request.getParameter("totalKms").equals("")){
						afrt.setTotalKms(request.getParameter("totalKms"));
					}else{
						afrt.setTotalKms("");
					}
					if(request.getParameter("fuelRefilled")!=null && !request.getParameter("fuelRefilled").equals("")){
						afrt.setFuelRefilled(Double.parseDouble(request.getParameter("fuelRefilled")));
					}else{
						afrt.setFuelRefilled(null);
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						afrt.setRemarks(request.getParameter("remarks"));
					}else{
						afrt.setRemarks("");
					}
					afrt.setGeneratedBy(genBy);
					afrt.setGeneratedDateTime(date);
					boolean saveflag =util.save(afrt);
					if(saveflag) {
						request.setAttribute("status","Ambulance Fuel Refilling details Saved Successfully  : "+afrt.getFuelRefillId());
					}else{
						request.setAttribute("status","Failed To Create Ambulance Fuel Refilling details");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/*public ActionForward searchAfr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<AmbulanceFuelRefillingTbl> list	 =	new ArrayList<AmbulanceFuelRefillingTbl>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	edao.searchAfr(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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

			for(AmbulanceFuelRefillingTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getFuelRefillId()));
				if(l.getRefillDate()!=null && !l.getRefillDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getRefillDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getOpeningKms()!=null && !l.getOpeningKms().equals("")){
					row.add(new JsonPrimitive(l.getOpeningKms()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getClosingKms()!=null && !l.getClosingKms().equals("")){
					row.add(new JsonPrimitive(l.getClosingKms()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTotalKms()!=null && !l.getTotalKms().equals("")){
					row.add(new JsonPrimitive(l.getTotalKms()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFuelRefilled()!=null && !l.getFuelRefilled().equals("")){
					row.add(new JsonPrimitive(l.getFuelRefilled()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					row.add(new JsonPrimitive(l.getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDateTime()!=null && !l.getGeneratedDateTime().equals("")){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedDateTime())));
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
	}*/
	public ActionForward searchAfr(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<Object[]> list	   =	new ArrayList<Object[]>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	edao.searchAfr(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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

			for(Object[] a : list) {
				JsonArray row 				= 	new JsonArray();
				//id
				if(a.length>0 && a[0]!=null && !a[0].toString().equals("")){
					row.add(new JsonPrimitive(a[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Date
				if(a.length>1 && a[1]!=null){
					row.add(new JsonPrimitive(sdf.format(a[1])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//vehicle no
				if(a.length>2 && a[2]!=null && !a[2].toString().equals("")){
					row.add(new JsonPrimitive(a[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Opening Kms
				if(a.length>3 && a[3]!=null && !a[3].toString().equals("")){
					row.add(new JsonPrimitive(a[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Closing Kms
				if(a.length>4 && a[4]!=null && !a[4].toString().equals("")){
					row.add(new JsonPrimitive(a[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//fuelRefilled
				if(a.length>5 && a[5]!=null && !a[5].toString().equals("")){
					row.add(new JsonPrimitive(a[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(a.length>6 && a[6]!=null && !a[6].toString().equals("")){
					row.add(new JsonPrimitive(a[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(a.length>7 && a[7]!=null && !a[7].toString().equals("")){
					row.add(new JsonPrimitive(a[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(a.length>8 && a[8]!=null && !a[8].toString().equals("")){
					row.add(new JsonPrimitive(a[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(a.length>9 && a[9]!=null){
					row.add(new JsonPrimitive(sdf1.format(a[9])));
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

	public ActionForward displayForAfr(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		AmbulanceFuelRefillingTbl bean		=   new AmbulanceFuelRefillingTbl();
		String fuelRefillId			=	request.getParameter("fuelRefillId");
		ArrayList arrayList 	=	util.tableDetails("AmbulanceFuelRefillingTbl", "fuelRefillId",fuelRefillId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(AmbulanceFuelRefillingTbl)it.next();
		}
		request.setAttribute("AmbulanceFuelRefillingTblBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	
	public ActionForward saveAsm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			AmbulanceServiceManagementTbl asmt = null;
			MasterLocationTbl location=null;
			TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy					=	user.getUserName()+"-";
				
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("asmId")!=null && !request.getParameter("asmId").equals("") && !request.getParameter("asmId").equalsIgnoreCase("null")){
					asmt=(AmbulanceServiceManagementTbl)util.getObjectWithTwoConditionsUniqueResult("AmbulanceServiceManagementTbl", "asmId", request.getParameter("asmId"), "", "");
				}
				if(asmt!=null && !asmt.equals("")){

					if(request.getParameter("vehicleNumber")!=null && !request.getParameter("vehicleNumber").equals("")){
						asmt.setVehicleNumber(request.getParameter("vehicleNumber"));	
						}else{
							asmt.setVehicleNumber("");
						}
					if(request.getParameter("itemName")!=null && !request.getParameter("itemName").equals("")){
						asmt.setItemName(request.getParameter("itemName"));	
						}else{
							asmt.setItemName("");
						}
					if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						location = new MasterLocationTbl();
						location.setLocationId(Integer.parseInt(request.getParameter("location")));
					}
					asmt.setMasterLocationTbl(location);
					if(request.getParameter("model")!=null && !request.getParameter("model").equals("")){
						asmt.setModel(request.getParameter("model"));
					}else{
						asmt.setModel("");
					}
					if(request.getParameter("company")!=null && !request.getParameter("company").equals("")){
						asmt.setCompany(request.getParameter("company"));
					}else{
						asmt.setCompany("");
					}
					if(request.getParameter("serviceProviderNo")!=null && !request.getParameter("serviceProviderNo").equals("")){
						asmt.setServiceProviderNo(request.getParameter("serviceProviderNo"));
					}else{
						asmt.setServiceProviderNo("");
					}
					if(request.getParameter("insuranceUpto")!=null && !request.getParameter("insuranceUpto").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("insuranceUpto"));
						asmt.setInsuranceUpto(converteddate);
					}
					if(request.getParameter("fcUpto")!=null && !request.getParameter("fcUpto").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("fcUpto"));
						asmt.setFcUpto(converteddate);
					}
					if(request.getParameter("servicedOn")!=null && !request.getParameter("servicedOn").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("servicedOn"));
						asmt.setServicedOn(converteddate);
					}
					if(request.getParameter("nextServiceDue")!=null && !request.getParameter("nextServiceDue").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("nextServiceDue"));
						asmt.setNextServiceDue(converteddate);
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						asmt.setRemarks(request.getParameter("remarks"));
					}else{
						asmt.setRemarks("");
					}
					
					boolean upFlag=util.update(asmt);
					if(upFlag) {
						request.setAttribute("status","Ambulance Service Management details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Ambulance Service Management details ");
					}

				}else{

					asmt = new AmbulanceServiceManagementTbl();
					if(request.getParameter("vehicleNumber")!=null && !request.getParameter("vehicleNumber").equals("")){
						asmt.setVehicleNumber(request.getParameter("vehicleNumber"));	
						}else{
							asmt.setVehicleNumber("");
						}
					if(request.getParameter("itemName")!=null && !request.getParameter("itemName").equals("")){
						asmt.setItemName(request.getParameter("itemName"));	
						}else{
							asmt.setItemName("");
						}
					if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						location = new MasterLocationTbl();
						location.setLocationId(Integer.parseInt(request.getParameter("location")));
					}
					asmt.setMasterLocationTbl(location);
					if(request.getParameter("model")!=null && !request.getParameter("model").equals("")){
						asmt.setModel(request.getParameter("model"));
					}else{
						asmt.setModel("");
					}
					if(request.getParameter("company")!=null && !request.getParameter("company").equals("")){
						asmt.setCompany(request.getParameter("company"));
					}else{
						asmt.setCompany("");
					}
					if(request.getParameter("serviceProviderNo")!=null && !request.getParameter("serviceProviderNo").equals("")){
						asmt.setServiceProviderNo(request.getParameter("serviceProviderNo"));
					}else{
						asmt.setServiceProviderNo("");
					}
					if(request.getParameter("insuranceUpto")!=null && !request.getParameter("insuranceUpto").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("insuranceUpto"));
						asmt.setInsuranceUpto(converteddate);
					}
					if(request.getParameter("fcUpto")!=null && !request.getParameter("fcUpto").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("fcUpto"));
						asmt.setFcUpto(converteddate);
					}
					if(request.getParameter("servicedOn")!=null && !request.getParameter("servicedOn").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("servicedOn"));
						asmt.setServicedOn(converteddate);
					}
					if(request.getParameter("nextServiceDue")!=null && !request.getParameter("nextServiceDue").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("nextServiceDue"));
						asmt.setNextServiceDue(converteddate);
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						asmt.setRemarks(request.getParameter("remarks"));
					}else{
						asmt.setRemarks("");
					}
					asmt.setGeneratedBy(genBy);
					asmt.setGeneratedDate(date);
					asmt.setGeneratedTime(date);
					boolean saveflag =util.save(asmt);
					if(saveflag) {
						request.setAttribute("status","Ambulance Service Management details Saved Successfully  : "+asmt.getAsmId());
					}else{
						request.setAttribute("status","Failed To Create Ambulance Service Management details");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward searchASM(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<Object[]> list	 =	new ArrayList<Object[]>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	edao.searchASM(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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

			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				//asmId
				if(l.length>0 && l[0]!=null && !l[0].toString().equals("")){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Vehicle Number
				if(l.length>1 && l[1]!=null && !l[1].toString().equals("")){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Item Name
				if(l.length>2 && l[2]!=null && !l[2].toString().equals("")){
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Location
				if(l.length>3 && l[3]!=null && !l[3].toString().equals("")){
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Model
				if(l.length>4 && l[4]!=null && !l[4].toString().equals("")){
					row.add(new JsonPrimitive(l[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Company
				if(l.length>5 && l[5]!=null && !l[5].toString().equals("")){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Service provider No
				if(l.length>6 && l[6]!=null && !l[6].toString().equals("")){
					row.add(new JsonPrimitive(l[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Insurance Up to
				if(l.length>7 && l[7]!=null){
					row.add(new JsonPrimitive(sdf.format(l[7])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//F C Up To
				if(l.length>8 && l[8]!=null){
					row.add(new JsonPrimitive(sdf.format(l[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Serviced on
				if(l.length>9 && l[9]!=null){
					row.add(new JsonPrimitive(sdf.format(l[9])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Next Service due
				if(l.length>10 && l[10]!=null){
					row.add(new JsonPrimitive(sdf.format(l[10])));
				}else{
					row.add(new JsonPrimitive(""));
				}
			/*	//Remarks
				if(l.length>11 && l[11]!=null && !l[11].toString().equals("")){
					row.add(new JsonPrimitive(l[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				//Generated By
				if(l.length>12 && l[12]!=null && !l[12].toString().equals("")){
					row.add(new JsonPrimitive(l[12].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Generated Date
				if(l.length>13 && l[13]!=null){
					row.add(new JsonPrimitive(sdf.format(l[13])));
				}else{
					row.add(new JsonPrimitive(""));
				}//Generated DateTime
				if(l.length>13 && l[13]!=null){
					row.add(new JsonPrimitive(sdf1.format(l[13])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*row.add(new JsonPrimitive(l.getAsmId()));
				
				if(l.getVehicleNumber()!=null && !l.getVehicleNumber().equals("")){
					row.add(new JsonPrimitive(l.getVehicleNumber()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getItemName()!=null && !l.getItemName().equals("")){
					row.add(new JsonPrimitive(l.getItemName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl().getLocationDesc()!=null && !l.getMasterLocationTbl().getLocationDesc().equals("")){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getModel()!=null && !l.getModel().equals("")){
					row.add(new JsonPrimitive(l.getModel()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCompany()!=null && !l.getCompany().equals("")){
					row.add(new JsonPrimitive(l.getCompany()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getServiceProviderNo()!=null && !l.getServiceProviderNo().equals("")){
					row.add(new JsonPrimitive(l.getServiceProviderNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getInsuranceUpto()!=null && !l.getInsuranceUpto().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getInsuranceUpto())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFcUpto()!=null && !l.getFcUpto().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getFcUpto())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getServicedOn()!=null && !l.getServicedOn().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getServicedOn())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNextServiceDue()!=null && !l.getNextServiceDue().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getNextServiceDue())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String remarks="";
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					remarks=l.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ");
					row.add(new JsonPrimitive(remarks));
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
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));*/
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

	public ActionForward displayForASM(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		AmbulanceServiceManagementTbl bean		=   new AmbulanceServiceManagementTbl();
		String asmId			=	request.getParameter("asmId");
		ArrayList arrayList 	=	util.tableDetails("AmbulanceServiceManagementTbl", "asmId",asmId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(AmbulanceServiceManagementTbl)it.next();
		}
		request.setAttribute("AmbulanceServiceManagementTblBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
}