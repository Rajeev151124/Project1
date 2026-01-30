package com.cgsl.neura.checklist;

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

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CovidScreenDetailsTbl;
import com.cgsl.neura.bean.EmergencyCallDetailsTbl;
import com.cgsl.neura.bean.EmpMedRecordNoteTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterDiagDiseaseTbl;
import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPersonalHistoryTbl;
import com.cgsl.neura.bean.NurseShiftHandOverFormTbl;
import com.cgsl.neura.bean.PatientClinicalImagesTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientPersonalHistoryTbl;
import com.cgsl.neura.bean.UploadCalibrationReportTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.WaterCoolerCleaningTbl;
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


public class EmergencyDBAction extends DispatchAction {

	org.apache.log4j.Logger log = Logger.getLogger(EmergencyDBAction.class);
	EmergencyDAO edao			=	 new EmergencyDAO();
	Utility util			= 	 Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");

	public ActionForward saveEcd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			EmergencyCallDetailsTbl ecdbl = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			Integer   locID                 = 0;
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
				if(request.getParameter("ecdId")!=null && !request.getParameter("ecdId").equals("") && !request.getParameter("ecdId").equalsIgnoreCase("null")){
					ecdbl=(EmergencyCallDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EmergencyCallDetailsTbl", "ecdId", request.getParameter("ecdId"), "", "");
				}
				if(ecdbl!=null && !ecdbl.equals("")){
					
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						ecdbl.setLocationId(locID);
					}

					if(request.getParameter("crDate")!=null && !request.getParameter("crDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("crDate"));
						ecdbl.setCallRecvDate(converteddate);
					}
					if(request.getParameter("crTime")!=null && !request.getParameter("crTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("crTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setCallRecvTime(d1);
					}else{
						ecdbl.setCallRecvTime(null);
					}
					if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						ecdbl.setLocation(request.getParameter("location").replaceAll("\\r\\n|\\r|\\n", " "));	
						}else{
							ecdbl.setLocation("");
						}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						ecdbl.setPatId(request.getParameter("patientId").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setPatId("");
					}
					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
						ecdbl.setPatName(request.getParameter("patientName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setPatName("");
					}
					if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
						ecdbl.setMobileNo(request.getParameter("mobileNo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setMobileNo("");
					}
					if(request.getParameter("emrgncyType")!=null && !request.getParameter("emrgncyType").equals("")){
						ecdbl.setEmrgncyType(request.getParameter("emrgncyType").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setEmrgncyType("");
					}
					if(request.getParameter("numbCslties")!=null && !request.getParameter("numbCslties").equals("")){
						ecdbl.setNumbCslties(request.getParameter("numbCslties").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setNumbCslties("");
					}
					if(request.getParameter("natInjury")!=null && !request.getParameter("natInjury").equals("")){
						ecdbl.setNatInjury(request.getParameter("natInjury").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setNatInjury("");
					}
					if(request.getParameter("locSite")!=null && !request.getParameter("locSite").equals("")){
						ecdbl.setLocSite(request.getParameter("locSite").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setLocSite("");
					}
					if(request.getParameter("dnStaff")!=null && !request.getParameter("dnStaff").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("dnStaff"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setDnStaff(d1);
					}else{
						ecdbl.setDnStaff(null);
					}
					if(request.getParameter("ambDeprt")!=null && !request.getParameter("ambDeprt").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("ambDeprt"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setAmbDeprt(d1);
					}else{
						ecdbl.setAmbDeprt(null);
					}
					if(request.getParameter("infoMrpl")!=null && !request.getParameter("infoMrpl").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("infoMrpl"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setInfoMrpl(d1);
					}else{
						ecdbl.setInfoMrpl(null);
					}
					if(request.getParameter("ambreachSite")!=null && !request.getParameter("ambreachSite").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("ambreachSite"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setAmbreachSite(d1);
					}else{
						ecdbl.setAmbreachSite(null);
					}
					if(request.getParameter("info")!=null && !request.getParameter("info").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("info"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setInfo(d1);
					}else{
						ecdbl.setInfo(null);
					}
					if(request.getParameter("ambreachOhc")!=null && !request.getParameter("ambreachOhc").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("ambreachOhc"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setAmbreachOhc(d1);
					}else{
						ecdbl.setAmbreachOhc(null);
					}
					if(request.getParameter("infoFire")!=null && !request.getParameter("infoFire").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("infoFire"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setInfoFire(d1);
					}else{
						ecdbl.setInfoFire(null);
					}
					if(request.getParameter("safeDept")!=null && !request.getParameter("safeDept").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("safeDept"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setSafeDept(d1);
					}else{
						ecdbl.setSafeDept(null);
					}
					
					if(request.getParameter("infoHosDoc")!=null && !request.getParameter("infoHosDoc").equals("")){
						ecdbl.setInfoHosDoc(request.getParameter("infoHosDoc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setInfoHosDoc("");
					}
					if(request.getParameter("stableInfo")!=null && !request.getParameter("stableInfo").equals("")){
						ecdbl.setStableInfo(request.getParameter("stableInfo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setStableInfo("");
					}
					
					ecdbl.setGeneratedBy(genBy);
					ecdbl.setGeneratedDate(date);
					ecdbl.setGeneratedTime(date);
					boolean upFlag=util.update(ecdbl);
					if(upFlag) {
						request.setAttribute("status","Emergency Call details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Emergency Call details ");
					}

				}else{

					ecdbl = new EmergencyCallDetailsTbl();
					if(request.getParameter("crDate")!=null && !request.getParameter("crDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("crDate"));
						ecdbl.setCallRecvDate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						ecdbl.setLocationId(locID);
					}
					if(request.getParameter("crTime")!=null && !request.getParameter("crTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("crTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setCallRecvTime(d1);
					}else{
						ecdbl.setCallRecvTime(null);
					}
					if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						ecdbl.setLocation(request.getParameter("location").replaceAll("\\r\\n|\\r|\\n", " "));	
						}else{
							ecdbl.setLocation("");
						}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						ecdbl.setPatId(request.getParameter("patientId").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setPatId("");
					}
					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
						ecdbl.setPatName(request.getParameter("patientName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setPatName("");
					}
					if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
						ecdbl.setMobileNo(request.getParameter("mobileNo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setMobileNo("");
					}
					if(request.getParameter("emrgncyType")!=null && !request.getParameter("emrgncyType").equals("")){
						ecdbl.setEmrgncyType(request.getParameter("emrgncyType").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setEmrgncyType("");
					}
					if(request.getParameter("numbCslties")!=null && !request.getParameter("numbCslties").equals("")){
						ecdbl.setNumbCslties(request.getParameter("numbCslties").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setNumbCslties("");
					}
					if(request.getParameter("natInjury")!=null && !request.getParameter("natInjury").equals("")){
						ecdbl.setNatInjury(request.getParameter("natInjury").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setNatInjury("");
					}
					if(request.getParameter("locSite")!=null && !request.getParameter("locSite").equals("")){
						ecdbl.setLocSite(request.getParameter("locSite").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setLocSite("");
					}
					if(request.getParameter("dnStaff")!=null && !request.getParameter("dnStaff").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("dnStaff"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setDnStaff(d1);
					}else{
						ecdbl.setDnStaff(null);
					}
					if(request.getParameter("ambDeprt")!=null && !request.getParameter("ambDeprt").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("ambDeprt"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setAmbDeprt(d1);
					}else{
						ecdbl.setAmbDeprt(null);
					}
					if(request.getParameter("infoMrpl")!=null && !request.getParameter("infoMrpl").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("infoMrpl"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setInfoMrpl(d1);
					}else{
						ecdbl.setInfoMrpl(null);
					}
					if(request.getParameter("ambreachSite")!=null && !request.getParameter("ambreachSite").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("ambreachSite"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setAmbreachSite(d1);
					}else{
						ecdbl.setAmbreachSite(null);
					}
					if(request.getParameter("info")!=null && !request.getParameter("info").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("info"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setInfo(d1);
					}else{
						ecdbl.setInfo(null);
					}
					if(request.getParameter("ambreachOhc")!=null && !request.getParameter("ambreachOhc").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("ambreachOhc"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setAmbreachOhc(d1);
					}else{
						ecdbl.setAmbreachOhc(null);
					}
					if(request.getParameter("infoFire")!=null && !request.getParameter("infoFire").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("infoFire"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setInfoFire(d1);
					}else{
						ecdbl.setInfoFire(null);
					}
					if(request.getParameter("safeDept")!=null && !request.getParameter("safeDept").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("safeDept"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						ecdbl.setSafeDept(d1);
					}else{
						ecdbl.setSafeDept(null);
					}
					
					if(request.getParameter("infoHosDoc")!=null && !request.getParameter("infoHosDoc").equals("")){
						ecdbl.setInfoHosDoc(request.getParameter("infoHosDoc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setInfoHosDoc("");
					}
					if(request.getParameter("stableInfo")!=null && !request.getParameter("stableInfo").equals("")){
						ecdbl.setStableInfo(request.getParameter("stableInfo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						ecdbl.setStableInfo("");
					}
					ecdbl.setGeneratedBy(genBy);
					ecdbl.setGeneratedDate(date);
					ecdbl.setGeneratedTime(date);
					boolean saveflag =util.save(ecdbl);
					if(saveflag) {
						request.setAttribute("status","Emergency Call Details Saved Successfully  : "+ecdbl.getEcdId());
					}else{
						request.setAttribute("status","Failed To Create Emergency Call Details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	public ActionForward searchECD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<EmergencyCallDetailsTbl> list	 =	new ArrayList<EmergencyCallDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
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
		EntityWithPageCount ep	=	edao.searchECD(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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

			for(EmergencyCallDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getEcdId()));
				
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMobileNo()!=null && !l.getMobileNo().equals("")){
					row.add(new JsonPrimitive(l.getMobileNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCallRecvDate()!=null && !l.getCallRecvDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getCallRecvDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCallRecvTime()!=null && !l.getCallRecvTime().equals("")){
					row.add(new JsonPrimitive(sdf2.format(l.getCallRecvTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getLocation()!=null && !l.getLocation().equals("")){
					row.add(new JsonPrimitive(l.getLocation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}

            if(l.getLocationId()!=null){
				MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
				row.add(new JsonPrimitive(fd.getLocationDesc()));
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

	public ActionForward displayForECD(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		EmergencyCallDetailsTbl bean		=   new EmergencyCallDetailsTbl();
		String ecdId			=	request.getParameter("ecdId");
		ArrayList arrayList 	=	util.tableDetails("EmergencyCallDetailsTbl", "ecdId",ecdId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(EmergencyCallDetailsTbl)it.next();
		}
		request.setAttribute("EmergencyCallDetailsBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	public ActionForward saveNurseShiftHandOver(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			NurseShiftHandOverFormTbl nshoft = null;
			String message			    = "failure";
             Integer   locID                 = 0;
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
				if(request.getParameter("shiftHandoverId")!=null && !request.getParameter("shiftHandoverId").equals("") && !request.getParameter("shiftHandoverId").equalsIgnoreCase("null")){
					nshoft=(NurseShiftHandOverFormTbl)util.getObjectWithTwoConditionsUniqueResult("NurseShiftHandOverFormTbl", "shiftHandoverId", request.getParameter("shiftHandoverId"), "", "");
				}
				if(nshoft!=null && !nshoft.equals("")){
					if(request.getParameter("shiftType")!=null && !request.getParameter("shiftType").equals("")){
						nshoft.setShiftType(request.getParameter("shiftType"));
					}else{
						nshoft.setShiftType("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						nshoft.setLocationId(locID);
					}
					if(request.getParameter("shiftDate")!=null && !request.getParameter("shiftDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("shiftDate"));
						nshoft.setShiftDate(converteddate);
					}
					if(request.getParameter("fir")!=null && !request.getParameter("fir").equals("")){
						nshoft.setFir(request.getParameter("fir"));
					}else{
						nshoft.setFir("");
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						nshoft.setRemarks(request.getParameter("remarks").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setRemarks("");
					}
					if(request.getParameter("dressingMaterials")!=null && !request.getParameter("dressingMaterials").equals("")){
						nshoft.setDressingMaterials(request.getParameter("dressingMaterials").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setDressingMaterials("");
					}
					if(request.getParameter("medStock")!=null && !request.getParameter("medStock").equals("")){
						nshoft.setMedStock(request.getParameter("medStock").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setMedStock("");
					}
					if(request.getParameter("logiService")!=null && !request.getParameter("logiService").equals("")){
						nshoft.setLogiService(request.getParameter("logiService").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setLogiService("");
					}
					if(request.getParameter("letterDoc")!=null && !request.getParameter("letterDoc").equals("")){
						nshoft.setLetterDoc(request.getParameter("letterDoc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setLetterDoc("");
					}
					if(request.getParameter("complaints")!=null && !request.getParameter("complaints").equals("")){
						nshoft.setComplaints(request.getParameter("complaints").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setComplaints("");
					}
					if(request.getParameter("callEmail")!=null && !request.getParameter("callEmail").equals("")){
						nshoft.setCallEmail(request.getParameter("callEmail").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setCallEmail("");
					}
					if(request.getParameter("dutyChange")!=null && !request.getParameter("dutyChange").equals("")){
						nshoft.setDutyChange(request.getParameter("dutyChange").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setDutyChange("");
					}
					if(request.getParameter("laundry")!=null && !request.getParameter("laundry").equals("")){
						nshoft.setLaundry(request.getParameter("laundry").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setLaundry("");
					}
					if(request.getParameter("ambulanceCall")!=null && !request.getParameter("ambulanceCall").equals("")){
						nshoft.setAmbulanceCall(request.getParameter("ambulanceCall").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setAmbulanceCall("");
					}
					if(request.getParameter("deathInfo")!=null && !request.getParameter("deathInfo").equals("")){
						nshoft.setDeathInfo(request.getParameter("deathInfo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setDeathInfo("");
					}
					if(request.getParameter("infoDoc")!=null && !request.getParameter("infoDoc").equals("")){
						nshoft.setInfoDoc(request.getParameter("infoDoc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setInfoDoc("");
					}
					if(request.getParameter("givenName")!=null && !request.getParameter("givenName").equals("")){
						nshoft.setGivenName(request.getParameter("givenName"));
					}else{
						nshoft.setGivenName("");
					}
					if(request.getParameter("givenTime")!=null && !request.getParameter("givenTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("givenTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						nshoft.setGivenTime(d1);
					}else{
						nshoft.setGivenTime(null);
					}
					if(request.getParameter("recName")!=null && !request.getParameter("recName").equals("")){
						nshoft.setRecName(request.getParameter("recName"));
					}else{
						nshoft.setRecName("");
					}
					if(request.getParameter("recTime")!=null && !request.getParameter("recTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("recTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						nshoft.setRecTime(d1);
					}else{
						nshoft.setRecTime(null);
					}
					nshoft.setGeneratedBy(genBy);
					nshoft.setGeneratedDate(date);
					nshoft.setGeneratedTime(date);
					boolean upFlag=util.update(nshoft);
					if(upFlag) {
						message="Shift details Updated successfully";
						NurseShiftHandOverFormTbl nshovft = new NurseShiftHandOverFormTbl();
						nshovft=(NurseShiftHandOverFormTbl)util.getObjectWithTwoConditionsUniqueResult("NurseShiftHandOverFormTbl", "shiftHandoverId", request.getParameter("shiftHandoverId"), "", "");
						String shiftHandoverId=request.getParameter("shiftHandoverId");
						String shiftType=request.getParameter("shiftType");
						String shiftDate=request.getParameter("shiftDate");
						String fir=request.getParameter("fir");
						String remarks=request.getParameter("remarks");
						String dressingMaterials=request.getParameter("dressingMaterials");
						String medStock=request.getParameter("medStock");
						String logiService=request.getParameter("logiService");
						String letterDoc=request.getParameter("letterDoc");
						String complaints=request.getParameter("complaints");
						String callEmail=request.getParameter("callEmail");
						String dutyChange=request.getParameter("dutyChange");
						String laundry=request.getParameter("laundry");
						String ambulanceCall=request.getParameter("ambulanceCall");
						String deathInfo=request.getParameter("deathInfo");
						String infoDoc=request.getParameter("infoDoc");
						String givenName=request.getParameter("givenName");
						String givenTime=request.getParameter("givenTime");
						String recName=request.getParameter("recName");
						String recTime=request.getParameter("recTime");
						String generatedBy="";
						String generatedDate="";
						String generatedTime="";
						
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str1 				=	 request.getRealPath("/");
						String str="";
						Path path3 =Paths.get(".");
						if(!Files.exists(path3)){
				        	Files.createDirectory(path3);
				        }else{
				        	System.out.println("REPORTS DIRECTORY ELSE 4");
				        }
					
							str=path3+"/NurseShiftHandOverForm"+"_"+shiftHandoverId+".pdf";
						str1 					=	 str1+"/Prints/NurseShiftHandOverForm"+shiftHandoverId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						PdfWriter.getInstance(document,new FileOutputStream(str1));
						document.open();
						float[] widthsH={0.15f,0.35f,0.1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				         float[] headerWidths={1f};
						PdfPTable taHead = new PdfPTable(headerWidths);
						taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						taHead.setWidthPercentage(100);
						PdfPCell cellHeader = new PdfPCell();
						PdfPTable taHeader = new PdfPTable(1);
				    	Image qrimgHead;
						qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						qrimgHead.scaleToFit(500,500);
						qrimgHead.setAlignment(Image.MIDDLE);
						PdfPCell n11HeadImg = new PdfPCell();
						n11HeadImg.setBorder(PdfPCell.NO_BORDER);
						n11HeadImg.setFixedHeight(70f);
						n11HeadImg.addElement(qrimgHead);
						taHeader.addCell(n11HeadImg);
						n11HeadImg.setPadding(0);
						n11HeadImg.setPaddingLeft(0);
						n11HeadImg.setPaddingTop(15);
				    	cellHeader.addElement(taHeader);
				    	cellHeader.setPadding(0);
				    	cellHeader.setPaddingLeft(0);
				    	cellHeader.setBorder(PdfPCell.NO_BORDER);
				    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				    	taHead.addCell(cellHeader);
						document.add(taHead);
							/*Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);*/
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							//n1M1.addElement(pa);	
							//n1M1.addElement(pa11);	
							//n1M1.addElement(pa12);
							tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
				        document.add(tableH);
				  
				      //start 
				       // float[] widths123={0.20f,0.28f,0.20f,0.32f};
				        float[] widths123={1f};
						float[] widths1={0.50f,0.03f,0.54f};
						PdfPTable table123 = new PdfPTable(widths123);
						//table123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table123.setWidthPercentage(100);
						
						
						Paragraph pForm			=	new Paragraph("");
						
			        	pForm			=	new Paragraph("NURSE SHIFT HAND OVER FORM" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			        
			        pForm.setAlignment(Paragraph.ALIGN_CENTER);
					document.add(pForm);
					document.add(new Paragraph("\n"));
				        
				        PdfPTable table31 = new PdfPTable(widths1);
				        table31.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table31.setWidthPercentage(100);
				        Paragraph pp21 =	new Paragraph("Shift Type " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph pp22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph pp3 =	new Paragraph();
				        if(shiftType!=null && nshovft.getShiftType()!=null)
				        pp3 =	new Paragraph(""+shiftType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(shiftType!=null && nshovft.getShiftType()!=null){
				        table31.addCell(pp21);
				        table31.addCell(pp22);
				        table31.addCell(pp3);
				        }
				        document.add(table31);
				        
				        PdfPTable table30 = new PdfPTable(widths1);
				        table30.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table30.setWidthPercentage(100);
				        Paragraph ff21 =	new Paragraph("Shift Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ff22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ff3 =	new Paragraph();
				        if(shiftDate!=null && nshovft.getShiftDate()!=null)
				        ff3 =	new Paragraph(""+shiftDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(shiftDate!=null && nshovft.getShiftDate()!=null){
				        table30.addCell(ff21);
				        table30.addCell(ff22);
				        table30.addCell(ff3);
				        }
				        document.add(table30);
				        
				        PdfPTable table29 = new PdfPTable(widths1);
				        table29.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table29.setWidthPercentage(100);
				        Paragraph ee21 =	new Paragraph("FIR " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ee22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ee3 =	new Paragraph();
				        if(fir!=null && nshovft.getFir()!=null)
				        ee3 =	new Paragraph(""+fir,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(fir!=null && nshovft.getFir()!=null){
				        table29.addCell(ee21);
				        table29.addCell(ee22);
				        table29.addCell(ee3);
				        }
				        document.add(table29);
				        
				        
				        
				        PdfPTable table27 = new PdfPTable(widths1);
				        table27.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table27.setWidthPercentage(100);
				        Paragraph kk21 =	new Paragraph("Dressing Materials " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph kk22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph kk3 =	new Paragraph();
				        if(dressingMaterials!=null && nshovft.getDressingMaterials()!=null)
				        kk3 =	new Paragraph(""+dressingMaterials,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(dressingMaterials!=null && nshovft.getDressingMaterials()!=null){
				        table27.addCell(kk21);
				        table27.addCell(kk22);
				        table27.addCell(kk3);
				        }
				        document.add(table27);
				        
				        PdfPTable table26 = new PdfPTable(widths1);
						table26.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table26.setWidthPercentage(100);
						Paragraph bb21 =	new Paragraph("Medicine Stock " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph bb22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph bb3 =	new Paragraph();
						if(medStock!=null && nshovft.getMedStock()!=null)
						bb3 =	new Paragraph(""+medStock,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(medStock!=null && nshovft.getMedStock()!=null){
						table26.addCell(bb21);
						table26.addCell(bb22);
						table26.addCell(bb3);
						}
						document.add(table26);
				        
				        PdfPTable table25 = new PdfPTable(widths1);
						table25.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table25.setWidthPercentage(100);
						Paragraph aa21 =	new Paragraph("Anything Related To Logistics-Indent Or Service " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph aa22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph aa3 =	new Paragraph();
						if(logiService!=null && nshovft.getLogiService()!=null)
						aa3 =	new Paragraph(""+logiService,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(logiService!=null && nshovft.getLogiService()!=null){
						table25.addCell(aa21);
						table25.addCell(aa22);
						table25.addCell(aa3);
						}
						document.add(table25);
				        
				        PdfPTable table3 = new PdfPTable(widths1);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						Paragraph sa21 =	new Paragraph("Any Official Letter Or Documents To Be Signed Or Forwarded " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph sa22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph sa3 =	new Paragraph();
						if(letterDoc!=null && nshovft.getLetterDoc()!=null)
						sa3 =	new Paragraph(""+letterDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(letterDoc!=null && nshovft.getLetterDoc()!=null){
						table3.addCell(sa21);
						table3.addCell(sa22);
						table3.addCell(sa3);
						}
						document.add(table3);
				        
				        PdfPTable table4 = new PdfPTable(widths1);
						table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table4.setWidthPercentage(100);
						Paragraph ta21 =	new Paragraph("Any Complaints Electric Or Civil " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ta22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ta3 =	new Paragraph();
						if(complaints!=null && nshovft.getComplaints()!=null)
						ta3 =	new Paragraph(""+complaints,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(complaints!=null && nshovft.getComplaints()!=null){
						table4.addCell(ta21);
						table4.addCell(ta22);
						table4.addCell(ta3);
						}
						document.add(table4);
				        
				        PdfPTable table5 = new PdfPTable(widths1);
						table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table5.setWidthPercentage(100);
						Paragraph t21 =	new Paragraph("Letter or Call or E-mail " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph t222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph te3 =	new Paragraph();
						if(callEmail!=null &&nshovft.getCallEmail()!=null)
						te3 =	new Paragraph(""+callEmail,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(callEmail!=null &&nshovft.getCallEmail()!=null){
						table5.addCell(t21);
						table5.addCell(t222);
						table5.addCell(te3);
						}
						document.add(table5);
				        
				        PdfPTable table6 = new PdfPTable(widths1);
						table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table6.setWidthPercentage(100);
						Paragraph s21 =	new Paragraph("Duty Change " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph s222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph se3 =	new Paragraph();
						if(dutyChange!=null && nshovft.getDutyChange()!=null)
						se3 =	new Paragraph(""+dutyChange,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(dutyChange!=null && nshovft.getDutyChange()!=null){
						table6.addCell(s21);
						table6.addCell(s222);
						table6.addCell(se3);
						}
						document.add(table6);
				        
				        PdfPTable table7 = new PdfPTable(widths1);
						table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table7.setWidthPercentage(100);
						Paragraph k21 =	new Paragraph("Laundry " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph k222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ke3 =	new Paragraph();
						if(laundry!=null && nshovft.getLaundry()!=null)
						ke3 =	new Paragraph(""+laundry,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(laundry!=null && nshovft.getLaundry()!=null){
						table7.addCell(k21);
						table7.addCell(k222);
						table7.addCell(ke3);
						}
						document.add(table7);
				        
				        PdfPTable table8 = new PdfPTable(widths1);
						table8.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table8.setWidthPercentage(100);
						Paragraph c21 =	new Paragraph("Ambulance Call " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph c222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ce3 =	new Paragraph();
						if(ambulanceCall!=null && nshovft.getAmbulanceCall()!=null)
						ce3 =	new Paragraph(""+ambulanceCall,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(ambulanceCall!=null && nshovft.getAmbulanceCall()!=null){
						table8.addCell(c21);
						table8.addCell(c222);
						table8.addCell(ce3);
						}
						document.add(table8);
				        
				        PdfPTable table9 = new PdfPTable(widths1);
						table9.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table9.setWidthPercentage(100);
						Paragraph dee1 =	new Paragraph("Any Death Information " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dee2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dee3 =	new Paragraph();
						if(deathInfo!=null && nshovft.getDeathInfo()!=null)
						dee3 =	new Paragraph(""+deathInfo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(deathInfo!=null && nshovft.getDeathInfo()!=null){
						table9.addCell(dee1);
						table9.addCell(dee2);
						table9.addCell(dee3);
						}
						document.add(table9);
				        
				        PdfPTable table10 = new PdfPTable(widths1);
						table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table10.setWidthPercentage(100);
						Paragraph dde1 =	new Paragraph("Any Official Information From Doctor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dde2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dde3 =	new Paragraph();
						if(infoDoc!=null && nshovft.getInfoDoc()!=null)
						dde3 =	new Paragraph(""+infoDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(infoDoc!=null && nshovft.getInfoDoc()!=null){
						table10.addCell(dde1);
						table10.addCell(dde2);
						table10.addCell(dde3);
						}
						document.add(table10);
						
						PdfPTable table28 = new PdfPTable(widths1);
				        table28.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table28.setWidthPercentage(100);
				        Paragraph cc21 =	new Paragraph("Remarks " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph cc22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph cc3 =	new Paragraph();
				        if(remarks!=null && nshovft.getRemarks()!=null)
				        cc3 =	new Paragraph(""+remarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(remarks!=null && nshovft.getRemarks()!=null){
				        table28.addCell(cc21);
				        table28.addCell(cc22);
				        table28.addCell(cc3);
				        }
				        document.add(table28);
				        
				        PdfPTable table11 = new PdfPTable(widths1);
						table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11.setWidthPercentage(100);
						Paragraph dd1 =	new Paragraph("Hand Over Given Name " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dd2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dd3 =	new Paragraph();
						if(givenName!=null && nshovft.getGivenName()!=null)
						dd3 =	new Paragraph(""+givenName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(givenName!=null && nshovft.getGivenName()!=null){
						table11.addCell(dd1);
						table11.addCell(dd2);
						table11.addCell(dd3);
						}
						document.add(table11);
				        
				        PdfPTable table12 = new PdfPTable(widths1);
						table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table12.setWidthPercentage(100);
						Paragraph d456 =	new Paragraph("Time " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d475 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d978 =	new Paragraph();
						if(givenTime!=null && nshovft.getGivenTime()!=null)
						d978 =	new Paragraph(""+givenTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(givenTime!=null && nshovft.getGivenTime()!=null){
						table12.addCell(d456);
						table12.addCell(d475);
						table12.addCell(d978);
						}
						document.add(table12);
				        
				        PdfPTable table13 = new PdfPTable(widths1);
						table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table13.setWidthPercentage(100);
						Paragraph d11 =	new Paragraph("Hand Over Receiver Name " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dot12 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d242 =	new Paragraph();
						if(recName!=null && nshovft.getRecName()!=null)
							d242 =	new Paragraph(""+recName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(recName!=null && nshovft.getRecName()!=null){
						table13.addCell(d11);
						table13.addCell(dot12);
						table13.addCell(d242);
						}
						document.add(table13);
				        
				        PdfPTable table14 = new PdfPTable(widths1);
						table14.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table14.setWidthPercentage(100);
						Paragraph d14 =	new Paragraph("Time " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dot1 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d24 =	new Paragraph();
						if(recTime!=null && nshovft.getRecTime()!=null)
							d24 =	new Paragraph(""+recTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(recTime!=null && nshovft.getRecTime()!=null){
						table14.addCell(d14);
						table14.addCell(dot1);
						table14.addCell(d24);
						}
						document.add(table14);
				        
				       //end
					
						document.close();
						request.setAttribute("message","Shift details Updated successfully ");
					}else{
						request.setAttribute("message","Failed to Update Shift details");
					}
					/*response.getWriter().print(message);
					response.setContentType("text/html");
					PrintWriter out = response.getWriter();
					out.flush();
					if(!response.isCommitted()){
						return mapping.findForward("success");
					}else{
						return mapping.findForward("success");
					}*/

				}else{

					int count = util.checkShiftType(request.getParameter("shiftType"), request.getParameter("shiftDate"));
					if(count==0){
					nshoft = new NurseShiftHandOverFormTbl();
					if(request.getParameter("shiftType")!=null && !request.getParameter("shiftType").equals("")){
						nshoft.setShiftType(request.getParameter("shiftType"));
					}else{
						nshoft.setShiftType("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						nshoft.setLocationId(locID);
					}
					if(request.getParameter("shiftDate")!=null && !request.getParameter("shiftDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("shiftDate"));
						nshoft.setShiftDate(converteddate);
					}
					if(request.getParameter("fir")!=null && !request.getParameter("fir").equals("")){
						nshoft.setFir(request.getParameter("fir"));
					}else{
						nshoft.setFir("");
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						nshoft.setRemarks(request.getParameter("remarks").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setRemarks("");
					}
					if(request.getParameter("dressingMaterials")!=null && !request.getParameter("dressingMaterials").equals("")){
						nshoft.setDressingMaterials(request.getParameter("dressingMaterials").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setDressingMaterials("");
					}
					if(request.getParameter("medStock")!=null && !request.getParameter("medStock").equals("")){
						nshoft.setMedStock(request.getParameter("medStock").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setMedStock("");
					}
					if(request.getParameter("logiService")!=null && !request.getParameter("logiService").equals("")){
						nshoft.setLogiService(request.getParameter("logiService").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setLogiService("");
					}
					if(request.getParameter("letterDoc")!=null && !request.getParameter("letterDoc").equals("")){
						nshoft.setLetterDoc(request.getParameter("letterDoc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setLetterDoc("");
					}
					if(request.getParameter("complaints")!=null && !request.getParameter("complaints").equals("")){
						nshoft.setComplaints(request.getParameter("complaints").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setComplaints("");
					}
					if(request.getParameter("callEmail")!=null && !request.getParameter("callEmail").equals("")){
						nshoft.setCallEmail(request.getParameter("callEmail").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setCallEmail("");
					}
					if(request.getParameter("dutyChange")!=null && !request.getParameter("dutyChange").equals("")){
						nshoft.setDutyChange(request.getParameter("dutyChange").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setDutyChange("");
					}
					if(request.getParameter("laundry")!=null && !request.getParameter("laundry").equals("")){
						nshoft.setLaundry(request.getParameter("laundry").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setLaundry("");
					}
					if(request.getParameter("ambulanceCall")!=null && !request.getParameter("ambulanceCall").equals("")){
						nshoft.setAmbulanceCall(request.getParameter("ambulanceCall").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setAmbulanceCall("");
					}
					if(request.getParameter("deathInfo")!=null && !request.getParameter("deathInfo").equals("")){
						nshoft.setDeathInfo(request.getParameter("deathInfo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setDeathInfo("");
					}
					if(request.getParameter("infoDoc")!=null && !request.getParameter("infoDoc").equals("")){
						nshoft.setInfoDoc(request.getParameter("infoDoc").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						nshoft.setInfoDoc("");
					}
					if(request.getParameter("givenName")!=null && !request.getParameter("givenName").equals("")){
						nshoft.setGivenName(request.getParameter("givenName"));
					}else{
						nshoft.setGivenName("");
					}
					if(request.getParameter("givenTime")!=null && !request.getParameter("givenTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("givenTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						nshoft.setGivenTime(d1);
					}else{
						nshoft.setGivenTime(null);
					}
					if(request.getParameter("recName")!=null && !request.getParameter("recName").equals("")){
						nshoft.setRecName(request.getParameter("recName"));
					}else{
						nshoft.setRecName("");
					}
					if(request.getParameter("recTime")!=null && !request.getParameter("recTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("recTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						nshoft.setRecTime(d1);
					}else{
						nshoft.setRecTime(null);
					}
					nshoft.setGeneratedBy(genBy);
					nshoft.setGeneratedDate(date);
					nshoft.setGeneratedTime(date);
					boolean saveflag =util.save(nshoft);
					if(saveflag) {
						message = "Shift Details Saved Successfully";
						NurseShiftHandOverFormTbl nshovft = new NurseShiftHandOverFormTbl();
						nshovft=(NurseShiftHandOverFormTbl)util.getObjectWithTwoConditionsUniqueResult("NurseShiftHandOverFormTbl", "shiftHandoverId", nshoft.getShiftHandoverId().toString(), "", "");
						
						String shiftHandoverId="";
						if(nshovft!=null && nshovft.getShiftHandoverId()!=null){
						shiftHandoverId=nshoft.getShiftHandoverId().toString();
						}
						String shiftType="";
						if(nshovft!=null && nshovft.getShiftType()!=null){
						shiftType=nshovft.getShiftType().toString();
						}
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						String shiftDate="";
						if(nshovft!=null && nshovft.getShiftDate()!=null){
						shiftDate=dateFormat.format(nshovft.getShiftDate());
						}
						String fir="";
						if(nshovft!=null && nshovft.getFir()!=null){
						fir=nshovft.getFir().toString();
						}
						String remarks="";
						if(nshovft!=null && nshovft.getRemarks()!=null){
						remarks=nshovft.getRemarks().toString();
						}
						String dressingMaterials="";
						if(nshovft!=null && nshovft.getDressingMaterials()!=null){
						dressingMaterials=nshovft.getDressingMaterials().toString();
						}
						String medStock="";
						if(nshovft!=null && nshovft.getMedStock()!=null){
						medStock=nshovft.getMedStock().toString();
						}
						String logiService="";
						if(nshovft!=null && nshovft.getLogiService()!=null){
						logiService=nshovft.getLogiService().toString();
						}
						String letterDoc="";
						if(nshovft!=null && nshovft.getLetterDoc()!=null){
						letterDoc=nshovft.getLetterDoc().toString();
						}
						String complaints="";
						if(nshovft!=null && nshovft.getComplaints()!=null){
							complaints=nshovft.getComplaints().toString();
						}
						String callEmail="";
						if(nshovft!=null && nshovft.getCallEmail()!=null){
						callEmail=nshovft.getCallEmail().toString();
						}
						String dutyChange="";
						if(nshovft!=null && nshovft.getDutyChange()!=null){
						dutyChange=nshovft.getDutyChange().toString();
						}
						String laundry="";
						if(nshovft!=null && nshovft.getLaundry()!=null){
						laundry=nshovft.getLaundry().toString();
						}
						String ambulanceCall="";
						if(nshovft!=null && nshovft.getAmbulanceCall()!=null){
						ambulanceCall=nshovft.getAmbulanceCall().toString();
						}
						String deathInfo="";
						if(nshovft!=null && nshovft.getDeathInfo()!=null){
							deathInfo=nshovft.getDeathInfo().toString();
						}
						String infoDoc="";
						if(nshovft!=null && nshovft.getInfoDoc()!=null){
						infoDoc=nshovft.getInfoDoc().toString();
						}
						String givenName="";
						if(nshovft!=null && nshovft.getGivenName()!=null){
							givenName=nshovft.getGivenName().toString();
						}
						SimpleDateFormat conGivTime=new SimpleDateFormat("HH:mm");
						String givenTime="";
						if(nshovft!=null && nshovft.getGivenTime()!=null){
							givenTime=conGivTime.format(nshovft.getGivenTime());
						}
						String recName="";
						if(nshovft!=null && nshovft.getRecName()!=null){
							recName=nshovft.getRecName().toString();
						}
						SimpleDateFormat conRecTime=new SimpleDateFormat("HH:mm");
						String recTime="";
						if(nshovft!=null && nshovft.getRecTime()!=null){
							recTime=conRecTime.format(nshovft.getRecTime());
						}
						String generatedBy="";
						String generatedDate="";
						String generatedTime="";
						
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str1 				=	 request.getRealPath("/");
						/*String str="";
						Path path3 =Paths.get(".");*/
						/*if(!Files.exists(path3)){
				        	Files.createDirectory(path3);
				        }else{
				        	System.out.println("REPORTS DIRECTORY ELSE 4");
				        }
							str=path3+"/NurseShiftHandOverForm"+"_"+shiftHandoverId+".pdf";*/
						str1 					=	 str1+"/Prints/NurseShiftHandOverForm"+shiftHandoverId+".pdf";
						//PdfWriter.getInstance(document,new FileOutputStream(str));
						PdfWriter.getInstance(document,new FileOutputStream(str1));
						document.open();
						float[] widthsH={0.15f,0.35f,0.1f};	
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				         float[] headerWidths={1f};
						PdfPTable taHead = new PdfPTable(headerWidths);
						taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						taHead.setWidthPercentage(100);
						PdfPCell cellHeader = new PdfPCell();
						PdfPTable taHeader = new PdfPTable(1);
				    	Image qrimgHead;
						qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						qrimgHead.scaleToFit(500,500);
						qrimgHead.setAlignment(Image.MIDDLE);
						PdfPCell n11HeadImg = new PdfPCell();
						n11HeadImg.setBorder(PdfPCell.NO_BORDER);
						n11HeadImg.setFixedHeight(70f);
						n11HeadImg.addElement(qrimgHead);
						taHeader.addCell(n11HeadImg);
						n11HeadImg.setPadding(0);
						n11HeadImg.setPaddingLeft(0);
						n11HeadImg.setPaddingTop(15);
				    	cellHeader.addElement(taHeader);
				    	cellHeader.setPadding(0);
				    	cellHeader.setPaddingLeft(0);
				    	cellHeader.setBorder(PdfPCell.NO_BORDER);
				    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				    	taHead.addCell(cellHeader);
						document.add(taHead);
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
				        document.add(tableH);
				    
				        
				        
				        //start 
					       // float[] widths123={0.20f,0.28f,0.20f,0.32f};
					        float[] widths123={1f};
							float[] widths1={0.50f,0.03f,0.54f};
							PdfPTable table123 = new PdfPTable(widths123);
							//table123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table123.setWidthPercentage(100);
							
							Paragraph pForm			=	new Paragraph("");
							
					        	pForm			=	new Paragraph("NURSE SHIFT HAND OVER FORM" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
					        
					        pForm.setAlignment(Paragraph.ALIGN_CENTER);
							document.add(pForm);
							document.add(new Paragraph("\n"));
							
							 PdfPTable table31 = new PdfPTable(widths1);
						        table31.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						        table31.setWidthPercentage(100);
						        Paragraph pp21 =	new Paragraph("Shift Type " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph pp22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph pp3 =	new Paragraph();
						        if(shiftType!=null && nshovft.getShiftType()!=null)
						        pp3 =	new Paragraph(""+shiftType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						        if(shiftType!=null && nshovft.getShiftType()!=null){
						        table31.addCell(pp21);
						        table31.addCell(pp22);
						        table31.addCell(pp3);
						        }
						        document.add(table31);
						        
						        PdfPTable table30 = new PdfPTable(widths1);
						        table30.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						        table30.setWidthPercentage(100);
						        Paragraph ff21 =	new Paragraph("Shift Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph ff22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph ff3 =	new Paragraph();
						        if(shiftDate!=null && nshovft.getShiftDate()!=null)
						        ff3 =	new Paragraph(""+shiftDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						        
						        if(shiftDate!=null && nshovft.getShiftDate()!=null){
						        table30.addCell(ff21);
						        table30.addCell(ff22);
						        table30.addCell(ff3);
						        }
						        document.add(table30);
						        
						        PdfPTable table29 = new PdfPTable(widths1);
						        table29.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						        table29.setWidthPercentage(100);
						        Paragraph ee21 =	new Paragraph("FIR " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph ee22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph ee3 =	new Paragraph();
						        if(fir!=null && nshovft.getFir()!=null)
						        ee3 =	new Paragraph(""+fir,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						        
						        if(fir!=null && nshovft.getFir()!=null){
						        table29.addCell(ee21);
						        table29.addCell(ee22);
						        table29.addCell(ee3);
						        }
						        document.add(table29);
						        
						       
						        
						        PdfPTable table27 = new PdfPTable(widths1);
						        table27.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						        table27.setWidthPercentage(100);
						        Paragraph kk21 =	new Paragraph("Dressing Materials " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph kk22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						        Paragraph kk3 =	new Paragraph();
						        if(dressingMaterials!=null && nshovft.getDressingMaterials()!=null)
						        kk3 =	new Paragraph(""+dressingMaterials,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						        
						        if(dressingMaterials!=null && nshovft.getDressingMaterials()!=null){
						        table27.addCell(kk21);
						        table27.addCell(kk22);
						        table27.addCell(kk3);
						        }
						        document.add(table27);
						        
						        PdfPTable table26 = new PdfPTable(widths1);
								table26.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table26.setWidthPercentage(100);
								Paragraph bb21 =	new Paragraph("Medicine Stock " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph bb22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph bb3 =	new Paragraph();
								if(medStock!=null && nshovft.getMedStock()!=null)
								bb3 =	new Paragraph(""+medStock,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(medStock!=null && nshovft.getMedStock()!=null){
								table26.addCell(bb21);
								table26.addCell(bb22);
								table26.addCell(bb3);
								}
								document.add(table26);
						        
						        PdfPTable table25 = new PdfPTable(widths1);
								table25.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table25.setWidthPercentage(100);
								Paragraph aa21 =	new Paragraph("Anything Related To Logistics-Indent Or Service " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph aa22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph aa3 =	new Paragraph();
								if(logiService!=null && nshovft.getLogiService()!=null)
								aa3 =	new Paragraph(""+logiService,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(logiService!=null && nshovft.getLogiService()!=null){
								table25.addCell(aa21);
								table25.addCell(aa22);
								table25.addCell(aa3);
								}
								document.add(table25);
						        
						        PdfPTable table3 = new PdfPTable(widths1);
								table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table3.setWidthPercentage(100);
								Paragraph sa21 =	new Paragraph("Any Official Letter Or Documents To Be Signed Or Forwarded " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph sa22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph sa3 =	new Paragraph();
								if(letterDoc!=null && nshovft.getLetterDoc()!=null)
								sa3 =	new Paragraph(""+letterDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(letterDoc!=null && nshovft.getLetterDoc()!=null){
								table3.addCell(sa21);
								table3.addCell(sa22);
								table3.addCell(sa3);
								}
								document.add(table3);
						        
						        PdfPTable table4 = new PdfPTable(widths1);
								table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								Paragraph ta21 =	new Paragraph("Any Complaints Electric Or Civil " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph ta22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph ta3 =	new Paragraph();
								if(complaints!=null && nshovft.getComplaints()!=null)
								ta3 =	new Paragraph(""+complaints,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(complaints!=null && nshovft.getComplaints()!=null){
								table4.addCell(ta21);
								table4.addCell(ta22);
								table4.addCell(ta3);
								}
								document.add(table4);
						        
						        PdfPTable table5 = new PdfPTable(widths1);
								table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table5.setWidthPercentage(100);
								Paragraph t21 =	new Paragraph("Letter or Call or E-mail " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph t222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph te3 =	new Paragraph();
								if(callEmail!=null && nshovft.getCallEmail()!=null)
								te3 =	new Paragraph(""+callEmail,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(callEmail!=null && nshovft.getCallEmail()!=null){
								table5.addCell(t21);
								table5.addCell(t222);
								table5.addCell(te3);
								}
								document.add(table5);
						        
						        PdfPTable table6 = new PdfPTable(widths1);
								table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table6.setWidthPercentage(100);
								Paragraph s21 =	new Paragraph("Duty Change " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph s222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph se3 =	new Paragraph();
								if(dutyChange!=null && nshovft.getDutyChange()!=null)
								se3 =	new Paragraph(""+dutyChange,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(dutyChange!=null && nshovft.getDutyChange()!=null){
								table6.addCell(s21);
								table6.addCell(s222);
								table6.addCell(se3);
								}
								document.add(table6);
						        
						        PdfPTable table7 = new PdfPTable(widths1);
								table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table7.setWidthPercentage(100);
								Paragraph k21 =	new Paragraph("Laundry " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph k222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph ke3 =	new Paragraph();
								if(laundry!=null && nshovft.getLaundry()!=null)
								ke3 =	new Paragraph(""+laundry,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(laundry!=null && nshovft.getLaundry()!=null){
								table7.addCell(k21);
								table7.addCell(k222);
								table7.addCell(ke3);
								}
								document.add(table7);
						        
						        PdfPTable table8 = new PdfPTable(widths1);
								table8.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table8.setWidthPercentage(100);
								Paragraph c21 =	new Paragraph("Ambulance Call " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph c222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph ce3 =	new Paragraph();
								if(ambulanceCall!=null && nshovft.getAmbulanceCall()!=null)
								ce3 =	new Paragraph(""+ambulanceCall,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(ambulanceCall!=null && nshovft.getAmbulanceCall()!=null){
								table8.addCell(c21);
								table8.addCell(c222);
								table8.addCell(ce3);
								}
								document.add(table8);
						        
						        PdfPTable table9 = new PdfPTable(widths1);
								table9.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table9.setWidthPercentage(100);
								Paragraph dee1 =	new Paragraph("Any Death Information " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dee2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dee3 =	new Paragraph();
								if(deathInfo!=null && nshovft.getDeathInfo()!=null)
								dee3 =	new Paragraph(""+deathInfo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(deathInfo!=null && nshovft.getDeathInfo()!=null){
								table9.addCell(dee1);
								table9.addCell(dee2);
								table9.addCell(dee3);
								}
								document.add(table9);
						        
						        PdfPTable table10 = new PdfPTable(widths1);
								table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table10.setWidthPercentage(100);
								Paragraph dde1 =	new Paragraph("Any Official Information From Doctor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dde2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dde3 =	new Paragraph();
								if(infoDoc!=null && nshovft.getInfoDoc()!=null)
								dde3 =	new Paragraph(""+infoDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								if(infoDoc!=null && nshovft.getInfoDoc()!=null){
								table10.addCell(dde1);
								table10.addCell(dde2);
								table10.addCell(dde3);
								}
								document.add(table10);
								
								 PdfPTable table28 = new PdfPTable(widths1);
							        table28.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							        table28.setWidthPercentage(100);
							        Paragraph cc21 =	new Paragraph("Remarks " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
							        Paragraph cc22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
							        Paragraph cc3 =	new Paragraph();
							        if(remarks!=null && nshovft.getRemarks()!=null)
							        cc3 =	new Paragraph(""+remarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
							        
							        if(remarks!=null && nshovft.getRemarks()!=null){
							        table28.addCell(cc21);
							        table28.addCell(cc22);
							        table28.addCell(cc3);
							        }
							        document.add(table28);
						        
						        PdfPTable table11 = new PdfPTable(widths1);
								table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table11.setWidthPercentage(100);
								Paragraph dd1 =	new Paragraph("Hand Over Given Name " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dd2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dd3 =	new Paragraph();
								 if(givenName!=null && nshovft.getGivenName()!=null)
								dd3 =	new Paragraph(""+givenName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								 if(givenName!=null && nshovft.getGivenName()!=null){
								table11.addCell(dd1);
								table11.addCell(dd2);
								table11.addCell(dd3);
								 }
								document.add(table11);
						        
						        PdfPTable table12 = new PdfPTable(widths1);
								table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table12.setWidthPercentage(100);
								Paragraph d456 =	new Paragraph("Time " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph d475 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph d978 =	new Paragraph();
								 if(givenTime!=null && nshovft.getGivenTime()!=null)
								d978 =	new Paragraph(""+givenTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								 if(givenTime!=null && nshovft.getGivenTime()!=null){
								table12.addCell(d456);
								table12.addCell(d475);
								table12.addCell(d978);
								 }
								document.add(table12);
						        
						        PdfPTable table13 = new PdfPTable(widths1);
								table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table13.setWidthPercentage(100);
								Paragraph d11 =	new Paragraph("Hand Over Receiver Name " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dot12 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph d242 =	new Paragraph();
								 if(recName!=null && nshovft.getRecName()!=null)
									d242 =	new Paragraph(""+recName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								 if(recName!=null && nshovft.getRecName()!=null){
								table13.addCell(d11);
								table13.addCell(dot12);
								table13.addCell(d242);
								 }
								document.add(table13);
						        
						        PdfPTable table14 = new PdfPTable(widths1);
								table14.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table14.setWidthPercentage(100);
								Paragraph d14 =	new Paragraph("Time " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph dot1 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
								Paragraph d24 =	new Paragraph();
								 if(recTime!=null && nshovft.getRecTime()!=null)
									d24 =	new Paragraph(""+recTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								
								 if(recTime!=null && nshovft.getRecTime()!=null){
								table14.addCell(d14);
								table14.addCell(dot1);
								table14.addCell(d24);
								 }
								document.add(table14);
						        
						       //end
							
								document.close();
							
							
						request.setAttribute("message","Shift Details Saved Successfully  : "+nshoft.getShiftHandoverId());
					}else{
						
						request.setAttribute("message","Failed To Create Shift Details ");
					}
				}else{
					request.setAttribute("message","Shift Already Exist ");
						}
					
					/*response.getWriter().print(message);
					response.setContentType("text/html");
					PrintWriter out = response.getWriter();
					out.flush();
					if(!response.isCommitted()){
						return mapping.findForward("success");
					}
					else{
						return null;
						//request.setAttribute("status","Failed To Create Shift Details ");
					}*/
				
			}// end of save logic
		} //token
		}catch (Exception e) {
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
		//return null;
	}
	
	public ActionForward printNurseShiftHandOverForm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			NurseShiftHandOverFormTbl nshoft = null;
			String shiftHandoverId=request.getParameter("shiftHandoverId");
			String shiftType="";
			String shiftDate="";
			String fir="";
			String remarks="";
			String dressingMaterials="";
			String medStock="";
			String logiService="";
			String letterDoc="";
			String complaints="";
			String callEmail="";
			String dutyChange="";
			String laundry="";
			String ambulanceCall="";
			String deathInfo="";
			String infoDoc="";
			String givenName="";
			String givenTime="";
			String recName="";
			String recTime="";
			//String generatedBy="";
			//String generatedDate="";
			//String generatedTime="";
				if(request.getParameter("shiftHandoverId")!=null && !request.getParameter("shiftHandoverId").equals("") && !request.getParameter("shiftHandoverId").equalsIgnoreCase("null")){
					nshoft=(NurseShiftHandOverFormTbl)util.getObjectWithTwoConditionsUniqueResult("NurseShiftHandOverFormTbl", "shiftHandoverId", request.getParameter("shiftHandoverId"), "", "");
				}
						if(nshoft.getShiftType()!=null){
						shiftType=nshoft.getShiftType();
						}
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						if(nshoft.getShiftDate()!=null){
						shiftDate=dateFormat.format(nshoft.getShiftDate());
						}
						if(nshoft.getFir()!=null ){
						fir=nshoft.getFir();
						}
						if(nshoft.getRemarks()!=null){
						remarks=nshoft.getRemarks();
						}
						if(nshoft.getDressingMaterials()!=null){
						dressingMaterials=nshoft.getDressingMaterials();
						}
						if(nshoft.getMedStock()!=null){
						medStock=nshoft.getMedStock();
						}
						if(nshoft.getLogiService()!=null){
						logiService=nshoft.getLogiService();
						}
						if(nshoft.getLetterDoc()!=null){
						letterDoc=nshoft.getLetterDoc();
						}
						if(nshoft.getComplaints()!=null){
						complaints=nshoft.getComplaints();
						}
						if(nshoft.getCallEmail()!=null){
						callEmail=nshoft.getCallEmail();
						}
						if(nshoft.getDutyChange()!=null){
						dutyChange=nshoft.getDutyChange();
						}
						if(nshoft.getLaundry()!=null){
						laundry=nshoft.getLaundry();
						}
						if(nshoft.getAmbulanceCall()!=null){
						ambulanceCall=nshoft.getAmbulanceCall();
						}
						if(nshoft.getDeathInfo()!=null){
						deathInfo=nshoft.getDeathInfo();
						}
						if(nshoft.getInfoDoc()!=null){
						infoDoc=nshoft.getInfoDoc();
						}
						if(nshoft.getGivenName()!=null){
						givenName=nshoft.getGivenName();
						}
						SimpleDateFormat conGivTime=new SimpleDateFormat("HH:mm");
						if(nshoft.getGivenTime()!=null){
						givenTime=conGivTime.format(nshoft.getGivenTime());
						}
						if(nshoft.getRecName()!=null){
						recName=nshoft.getRecName();
						}
						SimpleDateFormat conRecTime=new SimpleDateFormat("HH:mm");
						if(nshoft.getRecTime()!=null){
						recTime=conRecTime.format(nshoft.getRecTime());
						}
						//generatedBy=nshoft.getGeneratedBy();
						//generatedDate=nshoft.getGeneratedDate().toString();
						//generatedTime=nshoft.getGeneratedTime().toString();
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str1 				=	 request.getRealPath("/");
						String str="";
						Path path3 =Paths.get(".");
						if(!Files.exists(path3)){
				        	Files.createDirectory(path3);
				        }else{
				        	System.out.println("REPORTS DIRECTORY ELSE 4");
				        }
					
							str=path3+"/NurseShiftHandOverForm"+"_"+shiftHandoverId+".pdf";
						str1 					=	 str1+"/Prints/NurseShiftHandOverForm"+shiftHandoverId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						PdfWriter.getInstance(document,new FileOutputStream(str1));
						document.open();
						float[] widthsH={0.15f,0.35f,0.1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				         float[] headerWidths={1f};
						PdfPTable taHead = new PdfPTable(headerWidths);
						taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						taHead.setWidthPercentage(100);
						PdfPCell cellHeader = new PdfPCell();
						PdfPTable taHeader = new PdfPTable(1);
				    	Image qrimgHead;
						qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						qrimgHead.scaleToFit(500,500);
						qrimgHead.setAlignment(Image.MIDDLE);
						PdfPCell n11HeadImg = new PdfPCell();
						n11HeadImg.setBorder(PdfPCell.NO_BORDER);
						n11HeadImg.setFixedHeight(70f);
						n11HeadImg.addElement(qrimgHead);
						taHeader.addCell(n11HeadImg);
						n11HeadImg.setPadding(0);
						n11HeadImg.setPaddingLeft(0);
						n11HeadImg.setPaddingTop(15);
				    	cellHeader.addElement(taHeader);
				    	cellHeader.setPadding(0);
				    	cellHeader.setPaddingLeft(0);
				    	cellHeader.setBorder(PdfPCell.NO_BORDER);
				    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				    	taHead.addCell(cellHeader);
						document.add(taHead);
							/*Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);*/
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							//n1M1.addElement(pa);	
							//n1M1.addElement(pa11);	
							//n1M1.addElement(pa12);
							tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
				        document.add(tableH);
				  
				      //start 
				       // float[] widths123={0.20f,0.28f,0.20f,0.32f};
				        float[] widths123={1f};
						float[] widths1={0.50f,0.03f,0.54f};
						PdfPTable table123 = new PdfPTable(widths123);
						//table123.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table123.setWidthPercentage(100);
						
						
						Paragraph pForm			=	new Paragraph("");
						
			        	pForm			=	new Paragraph("NURSE SHIFT HAND OVER FORM" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			        
			        pForm.setAlignment(Paragraph.ALIGN_CENTER);
					document.add(pForm);
					document.add(new Paragraph("\n"));
				        
				        PdfPTable table31 = new PdfPTable(widths1);
				        table31.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table31.setWidthPercentage(100);
				        Paragraph pp21 =	new Paragraph("Shift Type " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph pp22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph pp3 =	new Paragraph();
				        if(shiftType!=null && nshoft.getShiftType()!=null)
				        pp3 =	new Paragraph(""+shiftType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(shiftType!=null && nshoft.getShiftType()!=null){
				        table31.addCell(pp21);
				        table31.addCell(pp22);
				        table31.addCell(pp3);
				        }
				        document.add(table31);
				        
				        PdfPTable table30 = new PdfPTable(widths1);
				        table30.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table30.setWidthPercentage(100);
				        Paragraph ff21 =	new Paragraph("Shift Date " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ff22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ff3 =	new Paragraph();
				        if(shiftDate!=null && nshoft.getShiftDate()!=null)
				        ff3 =	new Paragraph(""+shiftDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(shiftDate!=null && nshoft.getShiftDate()!=null){
				        table30.addCell(ff21);
				        table30.addCell(ff22);
				        table30.addCell(ff3);
				        }
				        document.add(table30);
				        
				        PdfPTable table29 = new PdfPTable(widths1);
				        table29.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table29.setWidthPercentage(100);
				        Paragraph ee21 =	new Paragraph("FIR " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ee22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph ee3 =	new Paragraph();
				        if(fir!=null && nshoft.getFir()!=null)
				        ee3 =	new Paragraph(""+fir,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(fir!=null && nshoft.getFir()!=null){
				        table29.addCell(ee21);
				        table29.addCell(ee22);
				        table29.addCell(ee3);
				        }
				        document.add(table29);
				        
				        
				        
				        PdfPTable table27 = new PdfPTable(widths1);
				        table27.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table27.setWidthPercentage(100);
				        Paragraph kk21 =	new Paragraph("Dressing Materials " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph kk22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph kk3 =	new Paragraph();
				        if(dressingMaterials!=null && nshoft.getDressingMaterials()!=null)
				        kk3 =	new Paragraph(""+dressingMaterials,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(dressingMaterials!=null && nshoft.getDressingMaterials()!=null){
				        table27.addCell(kk21);
				        table27.addCell(kk22);
				        table27.addCell(kk3);
				        }
				        document.add(table27);
				        
				        PdfPTable table26 = new PdfPTable(widths1);
						table26.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table26.setWidthPercentage(100);
						Paragraph bb21 =	new Paragraph("Medicine Stock " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph bb22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph bb3 =	new Paragraph();
						if(medStock!=null && nshoft.getMedStock()!=null)
						bb3 =	new Paragraph(""+medStock,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(medStock!=null && nshoft.getMedStock()!=null){
						table26.addCell(bb21);
						table26.addCell(bb22);
						table26.addCell(bb3);
						}
						document.add(table26);
				        
				        PdfPTable table25 = new PdfPTable(widths1);
						table25.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table25.setWidthPercentage(100);
						Paragraph aa21 =	new Paragraph("Anything Related To Logistics-Indent Or Service " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph aa22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph aa3 =	new Paragraph();
						if(logiService!=null && nshoft.getLogiService()!=null)
						aa3 =	new Paragraph(""+logiService,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(logiService!=null && nshoft.getLogiService()!=null){
						table25.addCell(aa21);
						table25.addCell(aa22);
						table25.addCell(aa3);
						}
						document.add(table25);
				        
				        PdfPTable table3 = new PdfPTable(widths1);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						Paragraph sa21 =	new Paragraph("Any Official Letter Or Documents To Be Signed Or Forwarded " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph sa22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph sa3 =	new Paragraph();
						if(letterDoc!=null && nshoft.getLetterDoc()!=null)
						sa3 =	new Paragraph(""+letterDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(letterDoc!=null && nshoft.getLetterDoc()!=null){
						table3.addCell(sa21);
						table3.addCell(sa22);
						table3.addCell(sa3);
						}
						document.add(table3);
				        
				        PdfPTable table4 = new PdfPTable(widths1);
						table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table4.setWidthPercentage(100);
						Paragraph ta21 =	new Paragraph("Any Complaints Electric Or Civil " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ta22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ta3 =	new Paragraph();
						if(complaints!=null && nshoft.getComplaints()!=null)
						ta3 =	new Paragraph(""+complaints,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(complaints!=null && nshoft.getComplaints()!=null){
						table4.addCell(ta21);
						table4.addCell(ta22);
						table4.addCell(ta3);
						}
						document.add(table4);
				        
				        PdfPTable table5 = new PdfPTable(widths1);
						table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table5.setWidthPercentage(100);
						Paragraph t21 =	new Paragraph("Letter or Call or E-mail " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph t222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph te3 =	new Paragraph();
						if(callEmail!=null && nshoft.getCallEmail()!=null)
						te3 =	new Paragraph(""+callEmail,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(callEmail!=null && nshoft.getCallEmail()!=null){
						table5.addCell(t21);
						table5.addCell(t222);
						table5.addCell(te3);
						}
						document.add(table5);
				        
				        PdfPTable table6 = new PdfPTable(widths1);
						table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table6.setWidthPercentage(100);
						Paragraph s21 =	new Paragraph("Duty Change " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph s222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph se3 =	new Paragraph();
						if(dutyChange!=null && nshoft.getDutyChange()!=null)
						se3 =	new Paragraph(""+dutyChange,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(dutyChange!=null && nshoft.getDutyChange()!=null){
						table6.addCell(s21);
						table6.addCell(s222);
						table6.addCell(se3);
						}
						document.add(table6);
				        
				        PdfPTable table7 = new PdfPTable(widths1);
						table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table7.setWidthPercentage(100);
						Paragraph k21 =	new Paragraph("Laundry " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph k222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ke3 =	new Paragraph();
						if(laundry!=null && nshoft.getLaundry()!=null)
						ke3 =	new Paragraph(""+laundry,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(laundry!=null && nshoft.getLaundry()!=null){
						table7.addCell(k21);
						table7.addCell(k222);
						table7.addCell(ke3);
						}
						document.add(table7);
				        
				        PdfPTable table8 = new PdfPTable(widths1);
						table8.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table8.setWidthPercentage(100);
						Paragraph c21 =	new Paragraph("Ambulance Call " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph c222 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph ce3 =	new Paragraph();
						if(ambulanceCall!=null && nshoft.getAmbulanceCall()!=null)
						ce3 =	new Paragraph(""+ambulanceCall,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(ambulanceCall!=null && nshoft.getAmbulanceCall()!=null){
						table8.addCell(c21);
						table8.addCell(c222);
						table8.addCell(ce3);
						}
						document.add(table8);
				        
				        PdfPTable table9 = new PdfPTable(widths1);
						table9.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table9.setWidthPercentage(100);
						Paragraph dee1 =	new Paragraph("Any Death Information " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dee2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dee3 =	new Paragraph();
						if(deathInfo!=null && nshoft.getDeathInfo()!=null)
						dee3 =	new Paragraph(""+deathInfo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(deathInfo!=null && nshoft.getDeathInfo()!=null){
						table9.addCell(dee1);
						table9.addCell(dee2);
						table9.addCell(dee3);
						}
						document.add(table9);
				        
				        PdfPTable table10 = new PdfPTable(widths1);
						table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table10.setWidthPercentage(100);
						Paragraph dde1 =	new Paragraph("Any Official Information From Doctor " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dde2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dde3 =	new Paragraph();
						if(infoDoc!=null && nshoft.getInfoDoc()!=null)
						dde3 =	new Paragraph(""+infoDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(infoDoc!=null && nshoft.getInfoDoc()!=null){
						table10.addCell(dde1);
						table10.addCell(dde2);
						table10.addCell(dde3);
						}
						document.add(table10);
						
						PdfPTable table28 = new PdfPTable(widths1);
				        table28.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        table28.setWidthPercentage(100);
				        Paragraph cc21 =	new Paragraph("Remarks " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph cc22 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				        Paragraph cc3 =	new Paragraph();
				        if(remarks!=null && nshoft.getRemarks()!=null)
				        cc3 =	new Paragraph(""+remarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				        
				        if(remarks!=null && nshoft.getRemarks()!=null){
				        table28.addCell(cc21);
				        table28.addCell(cc22);
				        table28.addCell(cc3);
				        }
				        document.add(table28);
				        
				        PdfPTable table11 = new PdfPTable(widths1);
						table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11.setWidthPercentage(100);
						Paragraph dd1 =	new Paragraph("Hand Over Given Name " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dd2 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dd3 =	new Paragraph();
						if(givenName!=null && nshoft.getGivenName()!=null)
						dd3 =	new Paragraph(""+givenName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(givenName!=null && nshoft.getGivenName()!=null){
						table11.addCell(dd1);
						table11.addCell(dd2);
						table11.addCell(dd3);
						}
						document.add(table11);
				        
				        PdfPTable table12 = new PdfPTable(widths1);
						table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table12.setWidthPercentage(100);
						Paragraph d456 =	new Paragraph("Time " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d475 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d978 =	new Paragraph();
						if(givenTime!=null && nshoft.getGivenTime()!=null)
						d978 =	new Paragraph(""+givenTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(givenTime!=null && nshoft.getGivenTime()!=null){
						table12.addCell(d456);
						table12.addCell(d475);
						table12.addCell(d978);
						}
						document.add(table12);
				        
				        PdfPTable table13 = new PdfPTable(widths1);
						table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table13.setWidthPercentage(100);
						Paragraph d11 =	new Paragraph("Hand Over Receiver Name " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dot12 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d242 =	new Paragraph();
						if(recName!=null && nshoft.getRecName()!=null)
							d242 =	new Paragraph(""+recName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(recName!=null && nshoft.getRecName()!=null){
						table13.addCell(d11);
						table13.addCell(dot12);
						table13.addCell(d242);
						}
						document.add(table13);
				        
				        PdfPTable table14 = new PdfPTable(widths1);
						table14.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table14.setWidthPercentage(100);
						Paragraph d14 =	new Paragraph("Time " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph dot1 =	new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d24 =	new Paragraph();
						if(recTime!=null && nshoft.getRecTime()!=null)
							d24 =	new Paragraph(""+recTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if(recTime!=null && nshoft.getRecTime()!=null){
						table14.addCell(d14);
						table14.addCell(dot1);
						table14.addCell(d24);
						}
						document.add(table14);
				        
				       //end
					
						document.close();
						request.setAttribute("shiftHandoverId", shiftHandoverId);
						//response.setContentType("APPLICATION/pdf");
					/*response.getWriter().print(message);
					response.setContentType("text/html");
					PrintWriter out = response.getWriter();
					out.flush();
					if(!response.isCommitted()){
						return mapping.findForward("success");
					}else{
						return mapping.findForward("success");
					}*/

				
	
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			
		}
		return mapping.findForward("success");
		
		
	}
	
	public ActionForward searchNurseShiftHandover(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<NurseShiftHandOverFormTbl> list	 =	new ArrayList<NurseShiftHandOverFormTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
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
		EntityWithPageCount ep	=	edao.searchNurseShiftHandover(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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

			for(NurseShiftHandOverFormTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getShiftHandoverId()));
				
				if(l.getShiftType()!=null && !l.getShiftType().equals("")){
					row.add(new JsonPrimitive(l.getShiftType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getShiftDate()!=null && !l.getShiftDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getShiftDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getFir()!=null && !l.getFir().equals("")){
					row.add(new JsonPrimitive(l.getFir()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					row.add(new JsonPrimitive(l.getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDressingMaterials()!=null && !l.getDressingMaterials().equals("")){
					row.add(new JsonPrimitive(l.getDressingMaterials()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMedStock()!=null && !l.getMedStock().equals("")){
					row.add(new JsonPrimitive(l.getMedStock()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getLogiService()!=null && !l.getLogiService().equals("")){
					row.add(new JsonPrimitive(l.getLogiService()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getLetterDoc()!=null && !l.getLetterDoc().equals("")){
					row.add(new JsonPrimitive(l.getLetterDoc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getComplaints()!=null && !l.getComplaints().equals("")){
					row.add(new JsonPrimitive(l.getComplaints()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCallEmail()!=null && !l.getCallEmail().equals("")){
					row.add(new JsonPrimitive(l.getCallEmail()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDutyChange()!=null && !l.getDutyChange().equals("")){
					row.add(new JsonPrimitive(l.getDutyChange()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getLaundry()!=null && !l.getLaundry().equals("")){
					row.add(new JsonPrimitive(l.getLaundry()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAmbulanceCall()!=null && !l.getAmbulanceCall().equals("")){
					row.add(new JsonPrimitive(l.getAmbulanceCall()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDeathInfo()!=null && !l.getDeathInfo().equals("")){
					row.add(new JsonPrimitive(l.getDeathInfo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getInfoDoc()!=null && !l.getInfoDoc().equals("")){
					row.add(new JsonPrimitive(l.getInfoDoc()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getGivenName()!=null && !l.getGivenName().equals("")){
					row.add(new JsonPrimitive(l.getGivenName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getGivenTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGivenTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getRecName()!=null && !l.getRecName().equals("")){
					row.add(new JsonPrimitive(l.getRecName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getRecTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getRecTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null && !l.getGeneratedDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}if(l.getLocationId()!=null){
					MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
					row.add(new JsonPrimitive(fd.getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf1.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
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
	public ActionForward displayForNurseShiftHandover(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		NurseShiftHandOverFormTbl bean		=   new NurseShiftHandOverFormTbl();
		String shiftHandoverId			=	request.getParameter("shiftHandoverId");
		ArrayList arrayList 	=	util.tableDetails("NurseShiftHandOverFormTbl", "shiftHandoverId",shiftHandoverId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(NurseShiftHandOverFormTbl)it.next();
		}
		request.setAttribute("NurseShiftHandOverFormTblBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	
}