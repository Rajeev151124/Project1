package com.cgsl.neura.checklist;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import com.cgsl.neura.bean.AmbulanceLogSheetTbl;
//import com.cgsl.neura.bean.BMWFloorwiseHeaderTbl;
//import com.cgsl.neura.bean.LinenChangingRegisterTbl;
//import com.cgsl.neura.bean.OxygenCheckingStatusTbl;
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

public class AmbulanceLogSheetDBAction extends DispatchAction {
	
	//org.apache.log4j.Logger log = Logger.getLogger(OxygenDBAction.class);
	AmbulanceLogSheetDAO alsdao			=	 new AmbulanceLogSheetDAO();
	//OxygenDAO fdao			=	 new OxygenDAO();
	Utility util			= 	 Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
	
	
	public ActionForward saveAls (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-------: saveOxygen method :---------"+LoginUserInfo.getUserInfo(request));
		
		AmbulanceLogSheetTbl bean		=   new AmbulanceLogSheetTbl();
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl());
				
			if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
				
				int tableLength	=	Integer.parseInt(request.getParameter("serviceTblLength"));
				
				 for(int i=1;i<=tableLength-1;i++){
					 if (request.getParameter("vehicleNo"+i) != null && !request.getParameter("vehicleNo"+i).equals("")) {
					 bean		=   new AmbulanceLogSheetTbl();
					/* if(request.getParameter("ambulanceId") != null && !request.getParameter("ambulanceId").equals("")) {
						 bean.setAmbulanceId(Integer.parseInt(request.getParameter("ambulanceId")));
						}*/
						 if(request.getParameter("alsDate"+i)!=null && !request.getParameter("alsDate"+i).equals("")){
							 Date d = sdf.parse(request.getParameter("alsDate"+i));
							 bean.setAmbulanceDate(d);
							}
						 if (request.getParameter("vehicleNo"+i) != null && !request.getParameter("vehicleNo"+i).equals("")) {
								bean.setVehicleNo(request.getParameter("vehicleNo"+i));
							}
							if (request.getParameter("tripDetails"+i) != null && !request.getParameter("tripDetails"+i).equals("")) {
								bean.setTripDetails(request.getParameter("tripDetails"+i));
							}
							if (request.getParameter("openKms"+i) != null && !request.getParameter("openKms"+i).equals("")) {
								bean.setOpeningKM(request.getParameter("openKms"+i));
							}
							if (request.getParameter("closeKms"+i) != null && !request.getParameter("closeKms"+i).equals("")) {
								bean.setClosingKM(request.getParameter("closeKms"+i));
							}
							if (request.getParameter("departTime"+i) != null && !request.getParameter("departTime"+i).equals("")) {
								SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
								sdfForMinHours.applyPattern("HH:mm");
								Date d1=sdfForMinHours.parse(request.getParameter("departTime"+i));
								String rt=new SimpleDateFormat("HH:mm").format(d1);
								Date d2=sdfForMinHours.parse(rt);
								bean.setDepartedTime(d2);
							}
							if (request.getParameter("returnTime"+i) != null && !request.getParameter("returnTime"+i).equals("")) {
								SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
								sdfForMinHours.applyPattern("HH:mm");
								Date d1=sdfForMinHours.parse(request.getParameter("returnTime"+i));
								String rt=new SimpleDateFormat("HH:mm").format(d1);
								Date d2=sdfForMinHours.parse(rt);
								bean.setReturnTime(d2);
							}
							if (request.getParameter("driverName"+i) != null && !request.getParameter("driverName"+i).equals("")) {
								bean.setDriversSign(request.getParameter("driverName"+i));
							}
							if (request.getParameter("nsgName"+i) != null && !request.getParameter("nsgName"+i).equals("")) {
								bean.setNsgOfficerSign(request.getParameter("nsgName"+i));
							}
							if (request.getParameter("cmoName"+i) != null && !request.getParameter("cmoName"+i).equals("")) {
								bean.setCmoName(request.getParameter("cmoName"+i));
							}
							if (request.getParameter("remarks"+i) != null && !request.getParameter("remarks"+i).equals("")) {
								bean.setRemarks(request.getParameter("remarks"+i));
							}
							if((request.getParameter("delete"+i) != null && request.getParameter("delete"+i).equalsIgnoreCase("on"))||(request.getParameter("delete"+i) != null && request.getParameter("delete"+i).equalsIgnoreCase("on"))) {
								bean.setDeleteFlag((byte)1);
							} else {
								bean.setDeleteFlag((byte)0);
							}
							bean.setGeneratedBy(genBy);
							java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
							java.sql.Timestamp sq = new java.sql.Timestamp(resultdate.getTime());
							
							bean.setGeneratedDate(resultdate);
							boolean saveflag = util.save(bean);
							 if(saveflag) {
								 request.setAttribute("status","Ambulance log details saved successfully  : "+bean.getAmbulanceId());
							 }else{
								 request.setAttribute("status","Failed to create Ambulance log details ");
							 }
							
				 		} //end of for loop
			}
					}
			else{
					 bean		=   new AmbulanceLogSheetTbl();
						/* if(request.getParameter("ambulanceId") != null && !request.getParameter("ambulanceId").equals("")) {
							 bean.setAmbulanceId(Integer.parseInt(request.getParameter("ambulanceId")));
							}*/
							 if(request.getParameter("alsDate1")!=null && !request.getParameter("alsDate1").equals("")){
								 Date d = sdf.parse(request.getParameter("alsDate1"));
								 bean.setAmbulanceDate(d);
								}
							 if (request.getParameter("vehicleNo1") != null && !request.getParameter("vehicleNo1").equals("")) {
									bean.setVehicleNo(request.getParameter("vehicleNo1"));
								}
								if (request.getParameter("tripDetails1") != null && !request.getParameter("tripDetails1").equals("")) {
									bean.setTripDetails(request.getParameter("tripDetails1"));
								}
								if (request.getParameter("openKms1") != null && !request.getParameter("openKms1").equals("")) {
									bean.setOpeningKM(request.getParameter("openKms1"));
								}
								if (request.getParameter("closeKms1") != null && !request.getParameter("closeKms1").equals("")) {
									bean.setClosingKM(request.getParameter("closeKms1"));
								}
								if (request.getParameter("departTime1") != null && !request.getParameter("departTime1").equals("")) {
									SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
									sdfForMinHours.applyPattern("HH:mm");
									Date d1=sdfForMinHours.parse(request.getParameter("departTime1"));
									String rt=new SimpleDateFormat("HH:mm").format(d1);
									Date d2=sdfForMinHours.parse(rt);
									bean.setDepartedTime(d2);
								}
								if (request.getParameter("returnTime1") != null && !request.getParameter("returnTime1").equals("")) {
									SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
									sdfForMinHours.applyPattern("HH:mm");
									Date d1=sdfForMinHours.parse(request.getParameter("returnTime1"));
									String rt=new SimpleDateFormat("HH:mm").format(d1);
									Date d2=sdfForMinHours.parse(rt);
									bean.setReturnTime(d2);
								}
								if (request.getParameter("driverName1") != null && !request.getParameter("driverName1").equals("")) {
									bean.setDriversSign(request.getParameter("driverName1"));
								}
								if (request.getParameter("nsgName1") != null && !request.getParameter("nsgName1").equals("")) {
									bean.setNsgOfficerSign(request.getParameter("nsgName1"));
								}
								if (request.getParameter("cmoName1") != null && !request.getParameter("cmoName1").equals("")) {
									bean.setCmoName(request.getParameter("cmoName1"));
								}
								if (request.getParameter("remarks1") != null && !request.getParameter("remarks1").equals("")) {
									bean.setRemarks(request.getParameter("remarks1"));
								}
								if((request.getParameter("delete") != null && request.getParameter("delete").equalsIgnoreCase("on"))||(request.getParameter("delete") != null && request.getParameter("delete").equalsIgnoreCase("on"))) {
									bean.setDeleteFlag((byte)1);
								} else {
									bean.setDeleteFlag((byte)0);
								}
								bean.setGeneratedBy(genBy);
								java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
								java.sql.Timestamp sq = new java.sql.Timestamp(resultdate.getTime());
								
								bean.setGeneratedDate(resultdate);
								boolean saveflag	=	util.save(bean);
								 if(saveflag) {
									 request.setAttribute("status","Ambulance log details saved successfully  : "+bean.getAmbulanceId());
								 }else{
									 request.setAttribute("status","Failed to create Ambulance log details ");
								 }
				}
			}
			}// end of try
		catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To create Ambulance log details");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchAls(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<AmbulanceLogSheetTbl> list	 =	new ArrayList<AmbulanceLogSheetTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	alsdao.searchAls(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(AmbulanceLogSheetTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getAmbulanceId()));
				
				//Ambulance Date
				if(l.getAmbulanceDate()!=null && !l.getAmbulanceDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getAmbulanceDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//vehicle no
				if(l.getVehicleNo()!=null && !l.getVehicleNo().equals("")){
					row.add(new JsonPrimitive(l.getVehicleNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//trip details
				if(l.getTripDetails()!=null && !l.getTripDetails().equals("")){
					row.add(new JsonPrimitive(l.getTripDetails()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//opening kms
				if(l.getOpeningKM()!=null && !l.getOpeningKM().equals("")){
					row.add(new JsonPrimitive(l.getOpeningKM()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//closing kms
				if(l.getClosingKM()!=null && !l.getClosingKM().equals("")){
					row.add(new JsonPrimitive(l.getClosingKM()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Departed time
				if(l.getDepartedTime()!=null && !l.getDepartedTime().equals("")){
					row.add(new JsonPrimitive(sdf2.format(l.getDepartedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//return time
				if(l.getReturnTime()!=null && !l.getReturnTime().equals("")){
					row.add(new JsonPrimitive(sdf2.format(l.getReturnTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//driver sign
				if(l.getDriversSign()!=null && !l.getDriversSign().equals("")){
					row.add(new JsonPrimitive(l.getDriversSign()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//nsg officer sign
				if(l.getNsgOfficerSign()!=null && !l.getNsgOfficerSign().equals("")){
					row.add(new JsonPrimitive(l.getNsgOfficerSign()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//cmo name
				if(l.getCmoName()!=null && !l.getCmoName().equals("")){
					row.add(new JsonPrimitive(l.getCmoName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//remarks
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					row.add(new JsonPrimitive(l.getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//generated by
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//generated date
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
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
	public ActionForward displayforAls(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----------dispaly call---------------"+LoginUserInfo.getUserInfo(request));
		AmbulanceLogSheetTbl bean		=   new AmbulanceLogSheetTbl();
		String ambulanceId			=	request.getParameter("ambulanceId");
		ArrayList arrayList 	=	util.tableDetails("AmbulanceLogSheetTbl", "ambulanceId",ambulanceId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(AmbulanceLogSheetTbl)it.next();
		}
		request.setAttribute("AmbulanceLogSheetTblBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward updateAls (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-------: saveOxygen method :---------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl()); 
		AmbulanceLogSheetTbl bean =null;
		try{
			
			if(request.getParameter("ambulanceId")!= null && !request.getParameter("ambulanceId").equals("")) {
				bean 	= (AmbulanceLogSheetTbl)util.getObjectWithTwoConditions("AmbulanceLogSheetTbl", "ambulanceId", request.getParameter("ambulanceId"), "", "");
		}
			/*if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
				int tableLength	=	Integer.parseInt(request.getParameter("serviceTblLength"));
				
				 for(int i=1;i<tableLength;i++){
					 //bean		=   new AmbulanceLogSheetTbl();
					 if(request.getParameter("ambulanceId"+i) != null && !request.getParameter("ambulanceId"+i).equals("")) {
						 bean.setAmbulanceId(Integer.parseInt(request.getParameter("ambulanceId"+i)));
						}
						 if(request.getParameter("alsDate"+i)!=null && !request.getParameter("alsDate"+i).equals("")){
							 Date d = sdf.parse(request.getParameter("alsDate"+i));
							 bean.setAmbulanceDate(d);
							}
							if (request.getParameter("tripDetails"+i) != null && !request.getParameter("tripDetails"+i).equals("")) {
								bean.setTripDetails(request.getParameter("tripDetails"+i));
							}
							if (request.getParameter("openKms"+i) != null && !request.getParameter("openKms"+i).equals("")) {
								bean.setOpeningKM(request.getParameter("openKms"+i));
							}
							if (request.getParameter("closeKms"+i) != null && !request.getParameter("closeKms"+i).equals("")) {
								bean.setClosingKM(request.getParameter("closeKms"+i));
							}
							if (request.getParameter("departTime"+i) != null && !request.getParameter("departTime"+i).equals("")) {
								SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
								sdfForMinHours.applyPattern("HH:mm");
								Date d1=sdfForMinHours.parse(request.getParameter("departTime"+i));
								String rt=new SimpleDateFormat("HH:mm").format(d1);
								Date d2=sdfForMinHours.parse(rt);
								bean.setDepartedTime(d2);
							}
							if (request.getParameter("returnTime"+i) != null && !request.getParameter("returnTime"+i).equals("")) {
								SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
								sdfForMinHours.applyPattern("HH:mm");
								Date d1=sdfForMinHours.parse(request.getParameter("returnTime"+i));
								String rt=new SimpleDateFormat("HH:mm").format(d1);
								Date d2=sdfForMinHours.parse(rt);
								bean.setReturnTime(d2);
							}
							if (request.getParameter("driverName"+i) != null && !request.getParameter("driverName"+i).equals("")) {
								bean.setDriversSign(request.getParameter("driverName"+i));
							}
							if (request.getParameter("nsgName"+i) != null && !request.getParameter("nsgName"+i).equals("")) {
								bean.setNsgOfficerSign(request.getParameter("nsgName"+i));
							}
							if (request.getParameter("cmoName"+i) != null && !request.getParameter("cmoName"+i).equals("")) {
								bean.setCmoName(request.getParameter("cmoName"+i));
							}
							if (request.getParameter("remarks"+i) != null && !request.getParameter("remarks"+i).equals("")) {
								bean.setRemarks(request.getParameter("remarks"+i));
							}
							
							//System.out.println("------genBy-------"+genBy+i);
							bean.setGeneratedBy(genBy);
							java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
							java.sql.Timestamp sq = new java.sql.Timestamp(resultdate.getTime());
							
							bean.setGeneratedDate(resultdate);
							//bean.setGeneratedTime(sq);
							 boolean saveflag	=	util.update(bean);
							 if(saveflag) {
								 request.setAttribute("status","Ambulance log details Updated successfully  : "+bean.getAmbulanceId());
							 }else{
								 request.setAttribute("status","Failed to create Update Ambulance log details ");
							 }
				 	}// end of for loop
				}
			else{
				
				 if(request.getParameter("ambulanceId") != null && !request.getParameter("ambulanceId").equals("")) {
					 bean.setAmbulanceId(Integer.parseInt(request.getParameter("ambulanceId")));
					}*/
					 if(request.getParameter("alsDate1")!=null && !request.getParameter("alsDate1").equals("")){
						 Date d = sdf.parse(request.getParameter("alsDate1"));
						 bean.setAmbulanceDate(d);
						}
						if (request.getParameter("tripDetails1") != null && !request.getParameter("tripDetails1").equals("")) {
							bean.setTripDetails(request.getParameter("tripDetails1"));
						}
						if (request.getParameter("openKms1") != null && !request.getParameter("openKms1").equals("")) {
							bean.setOpeningKM(request.getParameter("openKms1"));
						}
						if (request.getParameter("closeKms1") != null && !request.getParameter("closeKms1").equals("")) {
							bean.setClosingKM(request.getParameter("closeKms1"));
						}
						if (request.getParameter("departTime1") != null && !request.getParameter("departTime1").equals("")) {
							SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
							sdfForMinHours.applyPattern("HH:mm");
							Date d1=sdfForMinHours.parse(request.getParameter("departTime1"));
							String rt=new SimpleDateFormat("HH:mm").format(d1);
							Date d2=sdfForMinHours.parse(rt);
							bean.setDepartedTime(d2);
						}
						if (request.getParameter("returnTime1") != null && !request.getParameter("returnTime1").equals("")) {
							SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
							sdfForMinHours.applyPattern("HH:mm");
							Date d1=sdfForMinHours.parse(request.getParameter("returnTime1"));
							String rt=new SimpleDateFormat("HH:mm").format(d1);
							Date d2=sdfForMinHours.parse(rt);
							bean.setReturnTime(d2);
						}
						if (request.getParameter("driverName1") != null && !request.getParameter("driverName1").equals("")) {
							bean.setDriversSign(request.getParameter("driverName1"));
						}
						if (request.getParameter("nsgName1") != null && !request.getParameter("nsgName1").equals("")) {
							bean.setNsgOfficerSign(request.getParameter("nsgName1"));
						}
						if (request.getParameter("cmoName1") != null && !request.getParameter("cmoName1").equals("")) {
							bean.setCmoName(request.getParameter("cmoName1"));
						}
						if (request.getParameter("remarks1") != null && !request.getParameter("remarks1").equals("")) {
							bean.setRemarks(request.getParameter("remarks1"));
						}
						bean.setGeneratedBy(genBy);
						java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
						java.sql.Timestamp sq = new java.sql.Timestamp(resultdate.getTime());
						
						bean.setGeneratedDate(resultdate);
						boolean saveflag	=	util.update(bean);
						 if(saveflag) {
							 request.setAttribute("status","Ambulance log details Updated successfully  : "+bean.getAmbulanceId());
						 }else{
							 request.setAttribute("status","Failed to create Ambulance log details ");
						 }
					//}
				}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To create Ambulance log details");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/*public ActionForward saveOxygen (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-------: saveOxygen method :---------"+LoginUserInfo.getUserInfo(request));
		OxygenCheckingStatusTbl bean		=   new OxygenCheckingStatusTbl();
		try{
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
				HttpSession session				    =	request.getSession(false);
				String genBy				        = "";
				Date genDate=null;				    
				boolean saveflag	               =	 false;
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				
				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				genBy							=	user.getUserName();
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDate(genDate);
				// String fromDate1=request.getParameter("dateBox");
               //  java.util.Date dateBox=null;
				

				if(saveflag){
					OxygenCheckingStatusTbl bean2 = null;
					bean2=new OxygenCheckingStatusTbl();
					String serviceAlias = null;
					String serviceTableLength ="";
					Integer len=0;
					if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
						serviceTableLength =request.getParameter("serviceTblLength");
						len=Integer.parseInt(serviceTableLength);
					}
				
					for(int i=1;i<=len;i++){
						
						OxygenCheckingStatusTbl dis=new OxygenCheckingStatusTbl();
						
						if(request.getParameter("oxygenId"+i)!=null && !request.getParameter("oxygenId"+i).equals("")){
		                     bean.setOxygenId((Integer.parseInt(request.getParameter("oxygenId"+i))));
		                     }
						 
						 if(request.getParameter("temBoxD1"+i)!=null && !request.getParameter("temBoxD1"+i).equals("")){
							 Date ajay = sdf.parse(request.getParameter("temBoxD1"+i));
							 bean.setOxygenDate(ajay);
							}
						
							if (request.getParameter("temBoxRC"+i) != null && !request.getParameter("temBoxRC"+i).equals("")) {
								bean2.setReadingAmbulanceCylinder1(request.getParameter("temBoxRC"+i));
							}
							if (request.getParameter("temBoxRCT"+i) != null && !request.getParameter("temBoxRCT"+i).equals("")) {
								bean2.setReadingAmbulanceCylinder2(request.getParameter("temBoxRCT"+i));
							}
							if (request.getParameter("temBoxOHC"+i) != null && !request.getParameter("temBoxOHC"+i).equals("")) {
								bean2.setOhcCylinder1(request.getParameter("temBoxOHC"+i));
							}
							if (request.getParameter("temBoxOHCT"+i) != null && !request.getParameter("temBoxOHCT"+i).equals("")) {
								bean2.setOhcCylinder2(request.getParameter("temBoxOHCT"+i));
							}
							
							if (request.getParameter("temBoxPK"+i) != null && !request.getParameter("temBoxPK"+i).equals("")) {
								bean2.setPortableLifeKit(request.getParameter("temBoxPK"+i));
							}
							
							if (request.getParameter("temBoxNON"+i) != null && !request.getParameter("temBoxNON"+i).equals("")) {
								bean2.setNursingOfficerName(request.getParameter("temBoxNON"+i));
							}
							
							if (request.getParameter("temBoxCMO"+i) != null && !request.getParameter("temBoxCMO"+i).equals("")) {
								bean2.setCmoMoName(request.getParameter("temBoxCMO"+i));
							}
							
							if (request.getParameter("generatedBy"+i) != null && !request.getParameter("generatedBy"+i).equals("")) {
								bean2.setGeneratedBy(request.getParameter("generatedBy"+i));
							}
							if (request.getParameter("generatedDate"+i) != null && !request.getParameter("generatedDate"+i).equals("")) {
								bean2.setGeneratedDate(sdf.parse(request.getParameter("generatedDate"+i)));
							}else{
								bean2.setGeneratedDate(new Date(System.currentTimeMillis()));
							}
							if((request.getParameter("delete"+i) != null && request.getParameter("delete"+i).equalsIgnoreCase("on"))||(request.getParameter("delete"+i) != null && request.getParameter("delete"+i).equalsIgnoreCase("on"))) {
								bean2.setDeleteFlag((byte)1);
							} else {
								bean2.setDeleteFlag((byte)0);
							}
}
					
				Calendar cal = Calendar.getInstance();
				Long yer =	(long) cal.get(Calendar.YEAR);
				
				
				 saveflag	=	util.save(bean);
				 if(saveflag) {
                     request.setAttribute("status","Ambulance details saved successfully  : "+bean.getOxygenId());
             }else{
                     request.setAttribute("status","Failed to create Ambulance details ");
             }
				}}
				}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			bean = null;
		}
		return mapping.findForward("success");
	}*/
	
	
	/*public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<OxygenCheckingStatusTbl> list	 =	new ArrayList<OxygenCheckingStatusTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		Integer locId=0;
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
			
			for(OxygenCheckingStatusTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getOxygenId()));
				
				
				if(l.getOxygenDate()!=null && !l.getOxygenDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getOxygenDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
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
		
	
	
	
	/*public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----------dispaly call---------------"+LoginUserInfo.getUserInfo(request));
		OxygenCheckingStatusTbl bean		=   new OxygenCheckingStatusTbl();
		String oxygenId			=	request.getParameter("oxygenId");
		ArrayList arrayList 	=	util.tableDetails("OxygenCheckingStatusTbl", "oxygenId",oxygenId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(OxygenCheckingStatusTbl)it.next();
		}
		request.setAttribute("floorCodeFormBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}*/


	
	
	
	
	/*public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: update :-----"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName();
		boolean flag = false ;
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		
		
		try{
			if(tp.isTokenValid(request,true)) {

				OxygenCheckingStatusTbl bean   	   = new OxygenCheckingStatusTbl() ;
				bean.setGeneratedBy(genBy);
			
			boolean saveFlag = false;
				
				
				// String fromDate1=request.getParameter("dateBox");
               //  java.util.Date dateBox=null;
				
				if(flag){
					int tableLength	=	0;
					if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
						tableLength	=	Integer.parseInt(request.getParameter("serviceTblLength"));
					}
				 for(int i=1;i<=tableLength;i++){
						if(request.getParameter("oxygenId"+i)!=null && !request.getParameter("oxygenId"+i).equals("")){
		                     bean.setOxygenId((Integer.parseInt(request.getParameter("oxygenId"+i))));
		                     }
						 
					 if(request.getParameter("oxygenId"+i)!=null && !request.getParameter("oxygenId"+i).equals("")){
	                     bean.setOxygenId((Integer.parseInt(request.getParameter("oxygenId"+i))));
	                     }
					 
						 if(request.getParameter("temBoxD1"+i)!=null && !request.getParameter("temBoxD1"+i).equals("")){
							 Date ajay = sdf.parse(request.getParameter("temBoxD1"+i));
							 bean.setOxygenDate(ajay);
							}
						
							if (request.getParameter("temBoxRC"+i) != null && !request.getParameter("temBoxRC"+i).equals("")) {
								bean.setReadingAmbulanceCylinder1(request.getParameter("temBoxRC"+i));
							}
							if (request.getParameter("temBoxRCT"+i) != null && !request.getParameter("temBoxRCT"+i).equals("")) {
								bean.setReadingAmbulanceCylinder2(request.getParameter("temBoxRCT"+i));
							}
							if (request.getParameter("temBoxOHC"+i) != null && !request.getParameter("temBoxOHC"+i).equals("")) {
								bean.setOhcCylinder1(request.getParameter("temBoxOHC"+i));
							}
							if (request.getParameter("temBoxOHCT"+i) != null && !request.getParameter("temBoxOHCT"+i).equals("")) {
								bean.setOhcCylinder2(request.getParameter("temBoxOHCT"+i));
							}
							
							if (request.getParameter("temBoxPK"+i) != null && !request.getParameter("temBoxPK"+i).equals("")) {
								bean.setPortableLifeKit(request.getParameter("temBoxPK"+i));
							}
							
							if (request.getParameter("temBoxNON"+i) != null && !request.getParameter("temBoxNON"+i).equals("")) {
								bean.setNursingOfficerName(request.getParameter("temBoxNON"+i));
							}
							
							if (request.getParameter("temBoxCMO"+i) != null && !request.getParameter("temBoxCMO"+i).equals("")) {
								bean.setCmoMoName(request.getParameter("temBoxCMO"+i));
							}
							
							if (request.getParameter("generatedBy"+i) != null && !request.getParameter("generatedBy"+i).equals("")) {
								bean.setGeneratedBy(request.getParameter("generatedBy"+i));
							}
							if (request.getParameter("generatedDate"+i) != null && !request.getParameter("generatedDate"+i).equals("")) {
								bean.setGeneratedDate(sdf.parse(request.getParameter("generatedDate"+i)));
							}else{
								bean.setGeneratedDate(new Date(System.currentTimeMillis()));
							}
							if((request.getParameter("delete"+i) != null && request.getParameter("delete"+i).equalsIgnoreCase("on"))||(request.getParameter("delete"+i) != null && request.getParameter("delete"+i).equalsIgnoreCase("on"))) {
								bean.setDeleteFlag((byte)1);
							} else {
								bean.setDeleteFlag((byte)0);
							}
}
				}
			    
			      bean.setUpdatedBy(genBy);
			   //   bean.setUpdatedDate(resultdate);
				
				//HttpSession userSession		=	request.getSession(false);
				//UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				//long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				
				 saveFlag			=	util.update(bean);
				log.info("oxygen Mapping Update Flag "+saveFlag);
				if(saveFlag) {
					request.setAttribute("status","  oxygen Updated Successfully  : "+bean.getOxygenId());
				}else{
					request.setAttribute("status","oxygen Failed TO Update");
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		 }
	   
	   }catch(Exception e){		
		log.error(e);
		return mapping.findForward("failure");
	}
		return mapping.findForward("success");
	}*/

	
}	
