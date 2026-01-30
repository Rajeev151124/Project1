package com.cgsl.neura.checklist;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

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

import com.cgsl.neura.bean.AmbulanceConditionTbl;
import com.cgsl.neura.bean.CisfFormDetailsTbl;
import com.cgsl.neura.bean.CovidScreenDetailsTbl;
import com.cgsl.neura.bean.EssencialMedicalTbl;
import com.cgsl.neura.bean.FirstInformationReportTbl;
import com.cgsl.neura.bean.HealthRegisterDetailsTbl;
import com.cgsl.neura.bean.HivMopngReportTbl;
import com.cgsl.neura.bean.LinenChangingRegisterTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


public class LinenDBAction extends DispatchAction {

	org.apache.log4j.Logger log = Logger.getLogger(LinenDBAction.class);
	LinenDAO fdao			=	 new LinenDAO();
	Utility util			= 	 Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");

	//for linen
	public ActionForward saveLinen (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-------: saveLinen method :---------"+LoginUserInfo.getUserInfo(request));
		LinenChangingRegisterTbl bean		=   new LinenChangingRegisterTbl();
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				    =	request.getSession(false);
				String genBy				        = "";
				Integer   locID                     = 0;
				//Date genDate=null;				    
				boolean saveflag	               =	 false;
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);

				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				genBy							=	user.getUserName();
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDate(resultdate);

				if(request.getParameter("linenId")!=null && request.getParameter("linenId")!="null"  && !request.getParameter("linenId").equals("") && !request.getParameter("linenId").equals("null")){
					bean.setLinenId((Integer.parseInt(request.getParameter("linenId"))));
				}
				if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
					Date linenDate = sdf.parse(request.getParameter("dateBox"));
					bean.setLinenDate(linenDate);
				}
				if(request.getParameter("ChangedL1")!=null && !request.getParameter("ChangedL1").equalsIgnoreCase("on")) {
					bean.setManualTraumaCareTrolley("1");
				}else{
					bean.setManualTraumaCareTrolley("0");
				}

				if(request.getParameter("Not_ChangedL1")!=null && !request.getParameter("Not_ChangedL1").equalsIgnoreCase("on")) {
					bean.setManualTraumaCareTrolley("1");
				}else{
					bean.setManualTraumaCareTrolley("0");
				}
				if(request.getParameter("ChangedLT1")!=null && !request.getParameter("ChangedLT1").equalsIgnoreCase("on")) {
					bean.setManualTraumaCareTrolley(request.getParameter("ChangedLT1"));
				}      

				if(request.getParameter("ChangedL2")!=null && !request.getParameter("ChangedL2").equalsIgnoreCase("on")) {
					bean.setEmergencyBed1("1");
				}else{
					bean.setEmergencyBed1("0");
				}


				if(request.getParameter("Not_ChangedL2")!=null && !request.getParameter("Not_ChangedL2").equalsIgnoreCase("on")) {
					bean.setEmergencyBed1("1");
				}else{
					bean.setEmergencyBed1("0");
				}



				if(request.getParameter("ChangedLT2")!=null && !request.getParameter("ChangedLT2").equalsIgnoreCase("on")) {
					bean.setEmergencyBed1(request.getParameter("ChangedLT2"));
				}

				if(request.getParameter("ChangedL3")!=null && !request.getParameter("ChangedL3").equalsIgnoreCase("on")) {
					bean.setEmergencyBed2("1");
				}else{
					bean.setEmergencyBed2("0");
				}


				if(request.getParameter("Not_ChangedL3")!=null && !request.getParameter("Not_ChangedL3").equalsIgnoreCase("on")) {
					bean.setEmergencyBed2("1");
				}else{
					bean.setEmergencyBed2("0");
				}
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
					locID=user.getMasterLocationTbl().getLocationId();
					bean.setLocationId(locID);
				}

				if(request.getParameter("ChangedLT3")!=null && !request.getParameter("ChangedLT3").equalsIgnoreCase("on")) {
					bean.setEmergencyBed2(request.getParameter("ChangedLT3").replaceAll("\\r\\n|\\r|\\n", " "));
				}


				if(request.getParameter("ChangedL10")!=null && !request.getParameter("ChangedL10").equalsIgnoreCase("on")) {
					bean.setDoctorExamTable("1");
				}else{
					bean.setDoctorExamTable("0");
				}        


				if(request.getParameter("Not_ChangedL10")!=null && !request.getParameter("Not_ChangedL10").equalsIgnoreCase("on")) {
					bean.setDoctorExamTable("1");
				}else{
					bean.setDoctorExamTable("0");
				}        

				if(request.getParameter("ChangedLT10")!=null && !request.getParameter("ChangedLT10").equalsIgnoreCase("on")) {
					bean.setDoctorExamTable(request.getParameter("ChangedLT10").replaceAll("\\r\\n|\\r|\\n", " "));
				}

				if(request.getParameter("ChangedL4")!=null && !request.getParameter("ChangedL4").equalsIgnoreCase("on")) {
					bean.setRecoveryBed1("1");
				}else{
					bean.setRecoveryBed1("0");
				}        

				if(request.getParameter("Not_ChangedL4")!=null && !request.getParameter("Not_ChangedL4").equalsIgnoreCase("on")) {
					bean.setRecoveryBed1("1");
				}else{
					bean.setRecoveryBed1("0");
				}        

				if(request.getParameter("ChangedLT4")!=null && !request.getParameter("ChangedLT4").equalsIgnoreCase("on")) {
					bean.setRecoveryBed1(request.getParameter("ChangedLT4").replaceAll("\\r\\n|\\r|\\n", " "));

				}

				if(request.getParameter("Changed5")!=null && !request.getParameter("Changed5").equalsIgnoreCase("on")) {
					bean.setRecoveryBed2("1");
				}else{
					bean.setRecoveryBed2("0");
				}        


				if(request.getParameter("Not_Changed5")!=null && !request.getParameter("Not_Changed5").equalsIgnoreCase("on")) {
					bean.setRecoveryBed2("1");
				}else{
					bean.setRecoveryBed2("0");
				}   
				if(request.getParameter("Changed12")!=null && !request.getParameter("Changed12").equalsIgnoreCase("on")) {
					bean.setRecoveryBed2(request.getParameter("Changed12").replaceAll("\\r\\n|\\r|\\n", " "));

				}

				if(request.getParameter("Changed6")!=null && !request.getParameter("Changed6").equalsIgnoreCase("on")) {
					bean.setOhcTrolleyStretcher("1");
				}else{
					bean.setOhcTrolleyStretcher("0");
				}



				if(request.getParameter("Not_Changed6")!=null && !request.getParameter("Not_Changed6").equalsIgnoreCase("on")) {
					bean.setOhcTrolleyStretcher("1");
				}else{
					bean.setOhcTrolleyStretcher("0");
				}

				if(request.getParameter("Changed13")!=null && !request.getParameter("Changed13").equalsIgnoreCase("on")) {
					bean.setOhcTrolleyStretcher(request.getParameter("Changed13").replaceAll("\\r\\n|\\r|\\n", " "));
				}


				if(request.getParameter("Changed7")!=null && !request.getParameter("Changed7").equalsIgnoreCase("on")) {
					bean.setAmbulanceStretcher("1");
				}else{
					bean.setAmbulanceStretcher("0");
				}

				if(request.getParameter("Not_Changed7")!=null && !request.getParameter("Not_Changed7").equalsIgnoreCase("on")) {
					bean.setAmbulanceStretcher("1");
				}else{
					bean.setAmbulanceStretcher("0");
				}


				if(request.getParameter("Changed14")!=null && !request.getParameter("Changed14").equalsIgnoreCase("on")) {
					bean.setAmbulanceStretcher(request.getParameter("Changed14").replaceAll("\\r\\n|\\r|\\n", " "));
				}


				if(request.getParameter("ChangedL17")!=null && !request.getParameter("ChangedL17").equalsIgnoreCase("on")) {
					bean.setAnyOthers("1");
				}else{
					bean.setAnyOthers("0");
				}


				if(request.getParameter("Not_ChangedL17")!=null && !request.getParameter("Not_ChangedL17").equalsIgnoreCase("on")) {
					bean.setAnyOthers("1");
				}else{
					bean.setAnyOthers("0");
				}



				if(request.getParameter("ChangedLT17")!=null && !request.getParameter("ChangedLT17").equalsIgnoreCase("on")) {
					bean.setAnyOthers(request.getParameter("ChangedLT17").replaceAll("\\r\\n|\\r|\\n", " "));
				}



				if(request.getParameter("ChangedL8")!=null && !request.getParameter("ChangedL8").equalsIgnoreCase("on")) {
					bean.setRemarks("1");
				}else{
					bean.setRemarks("0");
				}


				if(request.getParameter("Not_ChangedL8")!=null && !request.getParameter("Not_ChangedL8").equalsIgnoreCase("on")) {
					bean.setRemarks("1");
				}else{
					bean.setRemarks("0");
				}



				if(request.getParameter("ChangedLT8")!=null && !request.getParameter("ChangedLT8").equalsIgnoreCase("on")) {
					bean.setRemarks(request.getParameter("ChangedLT8").replaceAll("\\r\\n|\\r|\\n", " "));
				}

				if(request.getParameter("temBox")!=null && !request.getParameter("temBox").equalsIgnoreCase("on")) {
					bean.setChangedBy(request.getParameter("temBox").replaceAll("\\r\\n|\\r|\\n", " "));

				}

				if(request.getParameter("temBox1")!=null && !request.getParameter("temBox1").equalsIgnoreCase("on")) {
					bean.setNsgSupervisorSign(request.getParameter("temBox1").replaceAll("\\r\\n|\\r|\\n", " "));
				}

				if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
					bean.setActFlagOne(request.getParameter("field1").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagOne("");
				}
				if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
					bean.setActFlagTwo(request.getParameter("field2").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagTwo("");
				}

				if(request.getParameter("field3")!=null && !request.getParameter("field3").equals("")){
					bean.setActFlagThr(request.getParameter("field3").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagThr("");
				}
				if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
					bean.setActFlagFou(request.getParameter("field4").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagFou("");
				}
				if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
					bean.setActFlagFiv(request.getParameter("field5").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagFiv("");
				}
				if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
					bean.setActFlagSix(request.getParameter("field6").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagSix("");
				}
				if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
					bean.setActFlagSev(request.getParameter("field7").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagSev("");
				}
				if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
					bean.setActFlagEig(request.getParameter("field8").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagEig("");
				}
				if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
					bean.setActFlagNin(request.getParameter("field9").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagNin("");
				}
				if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
					bean.setActFlagTen(request.getParameter("field10").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagTen("");
				}
				Calendar cal = Calendar.getInstance();
				Long yer =	(long) cal.get(Calendar.YEAR);
				saveflag	=	util.save(bean);
				if(saveflag) {
					request.setAttribute("status","Linen details saved successfully  : "+bean.getLinenId());
				}else{
					request.setAttribute("status","Failed to create Linen details ");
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


	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<LinenChangingRegisterTbl> list	 =	new ArrayList<LinenChangingRegisterTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session=request.getSession();
		UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;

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

			for(LinenChangingRegisterTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getLinenId()));

				if(l.getLinenDate()!=null && !l.getLinenDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getLinenDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getManualTraumaCareTrolley()!=null && !l.getManualTraumaCareTrolley().equals("")){
					row.add(new JsonPrimitive(l.getManualTraumaCareTrolley()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmergencyBed1()!=null && !l.getEmergencyBed1().equals("")){
					row.add(new JsonPrimitive(l.getEmergencyBed1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmergencyBed2()!=null && !l.getEmergencyBed2().equals("")){
					row.add(new JsonPrimitive(l.getEmergencyBed2()));
				}else{
					row.add(new JsonPrimitive(""));
				}




				if(l.getDoctorExamTable()!=null && !l.getDoctorExamTable().equals("")){
					row.add(new JsonPrimitive(l.getDoctorExamTable()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRecoveryBed1()!=null && !l.getRecoveryBed1().equals("")){
					row.add(new JsonPrimitive(l.getRecoveryBed1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRecoveryBed2()!=null && !l.getRecoveryBed2().equals("")){
					row.add(new JsonPrimitive(l.getRecoveryBed2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getOhcTrolleyStretcher()!=null && !l.getOhcTrolleyStretcher().equals("")){
					row.add(new JsonPrimitive(l.getOhcTrolleyStretcher()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAmbulanceStretcher()!=null && !l.getAmbulanceStretcher().equals("")){
					row.add(new JsonPrimitive(l.getAmbulanceStretcher()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAnyOthers()!=null && !l.getAnyOthers().equals("")){
					row.add(new JsonPrimitive(l.getAnyOthers()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRemarks()!=null && !l.getRemarks().equals("")){
					row.add(new JsonPrimitive(l.getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getChangedBy()!=null && !l.getChangedBy().equals("")){
					row.add(new JsonPrimitive(l.getChangedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNsgSupervisorSign()!=null && !l.getNsgSupervisorSign().equals("")){
					row.add(new JsonPrimitive(l.getNsgSupervisorSign()));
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
				if(l.getLocationId()!=null){
					MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l.getLocationId().toString(), 0, 0);
					row.add(new JsonPrimitive(fd.getLocationDesc()));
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
	}




	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----------dispaly call---------------"+LoginUserInfo.getUserInfo(request));
		LinenChangingRegisterTbl bean		=   new LinenChangingRegisterTbl();
		String linenId			=	request.getParameter("linenId");
		ArrayList arrayList 	=	util.tableDetails("LinenChangingRegisterTbl", "linenId",linenId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(LinenChangingRegisterTbl)it.next();
		}
		request.setAttribute("floorCodeFormBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}




	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: Iten Creation update :-----"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName();
		Integer   locID             = 0;
		boolean flag = false ;
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		try{
			if(tp.isTokenValid(request,true)) {
				LinenChangingRegisterTbl bean   	   = new LinenChangingRegisterTbl() ;
				bean.setGeneratedBy(genBy);
				boolean saveFlag = false;
				if(request.getParameter("linenId") != null && !request.getParameter("linenId").equals("")) {
					bean 	= (LinenChangingRegisterTbl)util.getObjectWithTwoConditions("LinenChangingRegisterTbl", "linenId", request.getParameter("linenId"), "", "");   
				}
				if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
					Date ajay = sdf.parse(request.getParameter("dateBox"));
					bean.setLinenDate(ajay);
				}
				if(request.getParameter("ChangedLT1")!=null && !request.getParameter("ChangedLT1").equalsIgnoreCase("on")) {
					bean.setManualTraumaCareTrolley(request.getParameter("ChangedLT1"));
				}      
				if(request.getParameter("ChangedLT2")!=null && !request.getParameter("ChangedLT2").equalsIgnoreCase("on")) {
					bean.setEmergencyBed1(request.getParameter("ChangedLT2"));
				}
				if(request.getParameter("ChangedLT3")!=null && !request.getParameter("ChangedLT3").equalsIgnoreCase("on")) {
					bean.setEmergencyBed2(request.getParameter("ChangedLT3"));
				}
				if(request.getParameter("ChangedLT10")!=null && !request.getParameter("ChangedLT10").equalsIgnoreCase("on")) {
					bean.setDoctorExamTable(request.getParameter("ChangedLT10"));
				}
				if(request.getParameter("ChangedLT4")!=null && !request.getParameter("ChangedLT4").equalsIgnoreCase("on")) {
					bean.setRecoveryBed1(request.getParameter("ChangedLT4"));
				}
				if(request.getParameter("Changed12")!=null && !request.getParameter("Changed12").equalsIgnoreCase("on")) {
					bean.setRecoveryBed2(request.getParameter("Changed12"));
				}
				if(request.getParameter("Changed13")!=null && !request.getParameter("Changed13").equalsIgnoreCase("on")) {
					bean.setOhcTrolleyStretcher(request.getParameter("Changed13"));
				}
				if(request.getParameter("Changed14")!=null && !request.getParameter("Changed14").equalsIgnoreCase("on")) {
					bean.setAmbulanceStretcher(request.getParameter("Changed14"));
				}
				if(request.getParameter("ChangedLT17")!=null && !request.getParameter("ChangedLT17").equalsIgnoreCase("on")) {
					bean.setAnyOthers(request.getParameter("ChangedLT17"));
				}
				if(request.getParameter("ChangedLT8")!=null && !request.getParameter("ChangedLT8").equalsIgnoreCase("on")) {
					bean.setRemarks(request.getParameter("ChangedLT8"));
				}
				if(request.getParameter("temBox")!=null && !request.getParameter("temBox").equalsIgnoreCase("on")) {
					bean.setChangedBy(request.getParameter("temBox").replaceAll("\\r\\n|\\r|\\n", " "));
				}
				if(request.getParameter("temBox1")!=null && !request.getParameter("temBox1").equalsIgnoreCase("on")) {
					bean.setNsgSupervisorSign(request.getParameter("temBox1").replaceAll("\\r\\n|\\r|\\n", " "));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}		    

				bean.setUpdatedBy(genBy);
				if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
					bean.setActFlagOne(request.getParameter("field1").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagOne("");
				}
				if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
					bean.setActFlagTwo(request.getParameter("field2").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagTwo("");
				}
				if(request.getParameter("field3")!=null && !request.getParameter("field3").equals("")){
					bean.setActFlagThr(request.getParameter("field3").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagThr("");
				}
				if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
					bean.setActFlagFou(request.getParameter("field4").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagFou("");
				}
				if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
					bean.setActFlagFiv(request.getParameter("field5").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagFiv("");
				}
				if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
					bean.setActFlagSix(request.getParameter("field6").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagSix("");
				}
				if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
					bean.setActFlagSev(request.getParameter("field7").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagSev("");
				}
				if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
					bean.setActFlagEig(request.getParameter("field8").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagEig("");
				}
                  if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locID=user.getMasterLocationTbl().getLocationId();
							bean.setLocationId(locID);
						}
				if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
					bean.setActFlagNin(request.getParameter("field9").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagNin("");
				}
				if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
					bean.setActFlagTen(request.getParameter("field10").replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					bean.setActFlagTen("");
				}				      
				saveFlag			=	util.update(bean);
				log.info("item Mapping Update Flag "+saveFlag);
				if(saveFlag) {
					request.setAttribute("status","  Linen Updated Successfully  : "+bean.getLinenId());
				}else{
					request.setAttribute("status","Linen Failed TO Update");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}

		}catch(Exception e){		
			log.error(e);

		}
		return mapping.findForward("success");	
	}


	public ActionForward display1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----------di1spaly call---------------"+LoginUserInfo.getUserInfo(request));
		AmbulanceConditionTbl bean		=   new AmbulanceConditionTbl();
		String ambulanceId			=	request.getParameter("linenId");
		ArrayList arrayList 	=	util.tableDetails("AmbulanceConditionTbl", "ambulanceId",ambulanceId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(AmbulanceConditionTbl)it.next();
		}
		request.setAttribute("floorCodeFormBean1", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}

	public ActionForward saveEssentialMedicalWare(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			EssencialMedicalTbl emt = new EssencialMedicalTbl();
			TokenProcessor tp = TokenProcessor.getInstance();
			Integer   locID                 = 0;
			HttpSession session				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(tp.isTokenValid(request,true)) {
				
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
				EssencialMedicalTbl emTbl=null;
				if(request.getParameter("essMedId")!=null && !request.getParameter("essMedId").equals("")){
					emTbl=(EssencialMedicalTbl)util.getObjectWithTwoConditionsUniqueResult("EssencialMedicalTbl", "essMedId", request.getParameter("essMedId"), "", "");
				}
				if(emTbl!=null && !emTbl.equals("")){

					if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("dateBox"));
						emTbl.setEssencialmeddate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						emTbl.setLocationId(locID);
					}
					if(request.getParameter("aed")!=null && !request.getParameter("aed").equals("")){
						emTbl.setAed(request.getParameter("aed").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setAed("");
					}
					if(request.getParameter("Nebulization")!=null && !request.getParameter("Nebulization").equals("")){
						emTbl.setNebulizationmachine(request.getParameter("Nebulization").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setNebulizationmachine("");
					}
					if(request.getParameter("Cardiac")!=null && !request.getParameter("Cardiac").equals("")){
						emTbl.setCardiacmonitor(request.getParameter("Cardiac").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setCardiacmonitor("");
					}
					if(request.getParameter("Steam")!=null && !request.getParameter("Steam").equals("")){
						emTbl.setStreaminheller(request.getParameter("Steam").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setStreaminheller("");
					}
					if(request.getParameter("Suction")!=null && !request.getParameter("Suction").equals("")){
						emTbl.setAsuctionappr(request.getParameter("Suction").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setAsuctionappr("");
					}
					if(request.getParameter("Glucometer")!=null && !request.getParameter("Glucometer").equals("")){
						emTbl.setGlucometerkit(request.getParameter("Glucometer").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setGlucometerkit("");
					}
					if(request.getParameter("Laryngoscope")!=null && !request.getParameter("Laryngoscope").equals("")){
						emTbl.setLaryngoscope(request.getParameter("Laryngoscope").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setLaryngoscope("");
					}
					if(request.getParameter("Weighing")!=null && !request.getParameter("Weighing").equals("")){
						emTbl.setWeighingmachine(request.getParameter("Weighing").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setWeighingmachine("");
					}
					if(request.getParameter("Oximeter")!=null && !request.getParameter("Oximeter").equals("")){
						emTbl.setPulseoximeter(request.getParameter("Oximeter").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setPulseoximeter("");
					}
					if(request.getParameter("Portable")!=null && !request.getParameter("Portable").equals("")){
						emTbl.setPortableoxygen(request.getParameter("Portable").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setPortableoxygen("");
					}
					if(request.getParameter("Fumigator")!=null && !request.getParameter("Fumigator").equals("")){
						emTbl.setFumigator(request.getParameter("Fumigator").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setFumigator("");
					}
					if(request.getParameter("Autoclave")!=null && !request.getParameter("Autoclave").equals("")){
						emTbl.setAutoclave(request.getParameter("Autoclave").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setAutoclave("");
					}
					if(request.getParameter("Infra")!=null && !request.getParameter("Infra").equals("")){
						emTbl.setInfraredlamp(request.getParameter("Infra").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setInfraredlamp("");
					}
					if(request.getParameter("cylinder")!=null && !request.getParameter("cylinder").equals("")){
						emTbl.setOxycyfacemask(request.getParameter("cylinder").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setOxycyfacemask("");
					}
					if(request.getParameter("Instrument")!=null && !request.getParameter("Instrument").equals("")){
						emTbl.setInstrumentster(request.getParameter("Instrument").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setInstrumentster("");
					}
					if(request.getParameter("Resuscitation")!=null && !request.getParameter("Resuscitation").equals("")){
						emTbl.setResuscitationkit(request.getParameter("Resuscitation").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setResuscitationkit("");
					}
					if(request.getParameter("Dressing")!=null && !request.getParameter("Dressing").equals("")){
						emTbl.setDressuturkit(request.getParameter("Dressing").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setDressuturkit("");
					}
					if(request.getParameter("Remarks")!=null && !request.getParameter("Remarks").equals("")){
						emTbl.setRemarks(request.getParameter("Remarks").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setRemarks("");
					}
					if(request.getParameter("nursingOfficer")!=null && !request.getParameter("nursingOfficer").equals("")){
						emTbl.setNursingOfficer(request.getParameter("nursingOfficer").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setNursingOfficer("");
					}
					if(request.getParameter("cmoMd")!=null && !request.getParameter("cmoMd").equals("")){
						emTbl.setCmoMd(request.getParameter("cmoMd").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setCmoMd("");
					}

					if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
						emTbl.setAedfalg(request.getParameter("field1").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setAedfalg("");
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						emTbl.setNebumachinefalg(request.getParameter("field2").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setNebumachinefalg("");
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						emTbl.setCardiacmonitorfalg(request.getParameter("field4").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setCardiacmonitorfalg("");
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						emTbl.setStreaminhellerfalg(request.getParameter("field5").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setStreaminhellerfalg("");
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						emTbl.setSuctionapprfalg(request.getParameter("field6").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setSuctionapprfalg("");
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						emTbl.setGlucokitfalg(request.getParameter("field7").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setGlucokitfalg("");
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						emTbl.setLaryngoscopefalg(request.getParameter("field8").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setLaryngoscopefalg("");
					}
					if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
						emTbl.setWeighingmachinefalg(request.getParameter("field9").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setWeighingmachinefalg("");
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						emTbl.setPulseoximeterfalg(request.getParameter("field10").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setPulseoximeterfalg("");
					}
					if(request.getParameter("field11")!=null && !request.getParameter("field11").equals("")){
						emTbl.setPortoxyfalg(request.getParameter("field11").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setPortoxyfalg("");
					}
					if(request.getParameter("field12")!=null && !request.getParameter("field12").equals("")){
						emTbl.setFumigatorfalg(request.getParameter("field12").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setFumigatorfalg("");
					}
					if(request.getParameter("field13")!=null && !request.getParameter("field13").equals("")){
						emTbl.setAutoclavefalg(request.getParameter("field13").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setAutoclavefalg("");
					}
					if(request.getParameter("field14")!=null && !request.getParameter("field14").equals("")){
						emTbl.setInfraredlampfalg(request.getParameter("field14").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setInfraredlampfalg("");
					}
					if(request.getParameter("field15")!=null && !request.getParameter("field15").equals("")){
						emTbl.setOxycyfacemaskfalg(request.getParameter("field15").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setOxycyfacemaskfalg("");
					}
					if(request.getParameter("field16")!=null && !request.getParameter("field16").equals("")){
						emTbl.setInstrumentsterfalg(request.getParameter("field16").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setInstrumentsterfalg("");
					}
					if(request.getParameter("field17")!=null && !request.getParameter("field17").equals("")){
						emTbl.setResuscitationkitfalg(request.getParameter("field17").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setResuscitationkitfalg("");
					}
					if(request.getParameter("field18")!=null && !request.getParameter("field18").equals("")){
						emTbl.setDressuturkitfalg(request.getParameter("field18").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setDressuturkitfalg("");
					}
					if(request.getParameter("field19")!=null && !request.getParameter("field19").equals("")){
						emTbl.setRemarksfalg(request.getParameter("field19").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emTbl.setRemarksfalg("");
					}
					emTbl.setGeneratedBy(genBy);
					emTbl.setGeneratedDate(date);
					boolean upFlag=util.update(emTbl);
					if(upFlag) {
						request.setAttribute("status","Essencial Medicalware details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Essencial Medicalware details ");
					}

				}else{
					if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
						java.util.Date converteddate= util.convertStringToDateFormat(request.getParameter("dateBox"));
						emt.setEssencialmeddate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						emt.setLocationId(locID);
					}
					if(request.getParameter("aed")!=null && !request.getParameter("aed").equals("")){
						emt.setAed(request.getParameter("aed").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setAed("");
					}
					if(request.getParameter("Nebulization")!=null && !request.getParameter("Nebulization").equals("")){
						emt.setNebulizationmachine(request.getParameter("Nebulization").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setNebulizationmachine("");
					}
					if(request.getParameter("Cardiac")!=null && !request.getParameter("Cardiac").equals("")){
						emt.setCardiacmonitor(request.getParameter("Cardiac").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setCardiacmonitor("");
					}
					if(request.getParameter("Steam")!=null && !request.getParameter("Steam").equals("")){
						emt.setStreaminheller(request.getParameter("Steam").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setStreaminheller("");
					}
					if(request.getParameter("Suction")!=null && !request.getParameter("Suction").equals("")){
						emt.setAsuctionappr(request.getParameter("Suction").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setAsuctionappr("");
					}
					if(request.getParameter("Glucometer")!=null && !request.getParameter("Glucometer").equals("")){
						emt.setGlucometerkit(request.getParameter("Glucometer").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setGlucometerkit("");
					}
					if(request.getParameter("Laryngoscope")!=null && !request.getParameter("Laryngoscope").equals("")){
						emt.setLaryngoscope(request.getParameter("Laryngoscope").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setLaryngoscope("");
					}
					if(request.getParameter("Weighing")!=null && !request.getParameter("Weighing").equals("")){
						emt.setWeighingmachine(request.getParameter("Weighing").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setWeighingmachine("");
					}
					if(request.getParameter("Oximeter")!=null && !request.getParameter("Oximeter").equals("")){
						emt.setPulseoximeter(request.getParameter("Oximeter").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setPulseoximeter("");
					}
					if(request.getParameter("Portable")!=null && !request.getParameter("Portable").equals("")){
						emt.setPortableoxygen(request.getParameter("Portable").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setPortableoxygen("");
					}
					if(request.getParameter("Fumigator")!=null && !request.getParameter("Fumigator").equals("")){
						emt.setFumigator(request.getParameter("Fumigator").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setFumigator("");
					}
					if(request.getParameter("Autoclave")!=null && !request.getParameter("Autoclave").equals("")){
						emt.setAutoclave(request.getParameter("Autoclave").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setAutoclave("");
					}
					if(request.getParameter("Infra")!=null && !request.getParameter("Infra").equals("")){
						emt.setInfraredlamp(request.getParameter("Infra").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setInfraredlamp("");
					}
					if(request.getParameter("cylinder")!=null && !request.getParameter("cylinder").equals("")){
						emt.setOxycyfacemask(request.getParameter("cylinder").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setOxycyfacemask("");
					}
					if(request.getParameter("Instrument")!=null && !request.getParameter("Instrument").equals("")){
						emt.setInstrumentster(request.getParameter("Instrument").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setInstrumentster("");
					}
					if(request.getParameter("Resuscitation")!=null && !request.getParameter("Resuscitation").equals("")){
						emt.setResuscitationkit(request.getParameter("Resuscitation").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setResuscitationkit("");
					}
					if(request.getParameter("Dressing")!=null && !request.getParameter("Dressing").equals("")){
						emt.setDressuturkit(request.getParameter("Dressing").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setDressuturkit("");
					}
					if(request.getParameter("Remarks")!=null && !request.getParameter("Remarks").equals("")){
						emt.setRemarks(request.getParameter("Remarks").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setRemarks("");
					}
					if(request.getParameter("nursingOfficer")!=null && !request.getParameter("nursingOfficer").equals("")){
						emt.setNursingOfficer(request.getParameter("nursingOfficer").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setNursingOfficer("");
					}
					if(request.getParameter("cmoMd")!=null && !request.getParameter("cmoMd").equals("")){
						emt.setCmoMd(request.getParameter("cmoMd").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setCmoMd("");
					}

					if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
						emt.setAedfalg(request.getParameter("field1").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setAedfalg("");
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						emt.setNebumachinefalg(request.getParameter("field2").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setNebumachinefalg("");
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						emt.setCardiacmonitorfalg(request.getParameter("field4").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setCardiacmonitorfalg("");
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						emt.setStreaminhellerfalg(request.getParameter("field5").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setStreaminhellerfalg("");
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						emt.setSuctionapprfalg(request.getParameter("field6").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setSuctionapprfalg("");
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						emt.setGlucokitfalg(request.getParameter("field7").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setGlucokitfalg("");
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						emt.setLaryngoscopefalg(request.getParameter("field8").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setLaryngoscopefalg("");
					}
					if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
						emt.setWeighingmachinefalg(request.getParameter("field9").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setWeighingmachinefalg("");
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						emt.setPulseoximeterfalg(request.getParameter("field10").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setPulseoximeterfalg("");
					}
					if(request.getParameter("field11")!=null && !request.getParameter("field11").equals("")){
						emt.setPortoxyfalg(request.getParameter("field11").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setPortoxyfalg("");
					}
					if(request.getParameter("field12")!=null && !request.getParameter("field12").equals("")){
						emt.setFumigatorfalg(request.getParameter("field12").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setFumigatorfalg("");
					}
					if(request.getParameter("field13")!=null && !request.getParameter("field13").equals("")){
						emt.setAutoclavefalg(request.getParameter("field13").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setAutoclavefalg("");
					}
					if(request.getParameter("field14")!=null && !request.getParameter("field14").equals("")){
						emt.setInfraredlampfalg(request.getParameter("field14").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setInfraredlampfalg("");
					}
					if(request.getParameter("field15")!=null && !request.getParameter("field15").equals("")){
						emt.setOxycyfacemaskfalg(request.getParameter("field15").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setOxycyfacemaskfalg("");
					}
					if(request.getParameter("field16")!=null && !request.getParameter("field16").equals("")){
						emt.setInstrumentsterfalg(request.getParameter("field16").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setInstrumentsterfalg("");
					}
					if(request.getParameter("field17")!=null && !request.getParameter("field17").equals("")){
						emt.setResuscitationkitfalg(request.getParameter("field17").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setResuscitationkitfalg("");
					}
					if(request.getParameter("field18")!=null && !request.getParameter("field18").equals("")){
						emt.setDressuturkitfalg(request.getParameter("field18").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setDressuturkitfalg("");
					}
					if(request.getParameter("field19")!=null && !request.getParameter("field19").equals("")){
						emt.setRemarksfalg(request.getParameter("field19").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						emt.setRemarksfalg("");
					}
					emt.setGeneratedBy(genBy);
					emt.setGeneratedDate(date);
					boolean saveflag =util.save(emt);
					if(saveflag) {
						request.setAttribute("status","Essencial Medicalware details saved successfully  : "+emt.getEssMedId());
					}else{
						request.setAttribute("status","Failed to create Essencial Medicalware details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	

	public ActionForward searchEssenMedData(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("-----: searchDischargeDetails Method :-----");
		String success="";
		try{
			ArrayList list=new ArrayList();
			EssencialMedicalTbl bean=null;
			String essMedId	=	request.getParameter("essMedId");
			bean	=	(EssencialMedicalTbl)util.getObjectWithTwoConditionsUniqueResult("EssencialMedicalTbl", "essMedId", essMedId, "", "");
			request.setAttribute("essMedBean", bean);
			success="pending";
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			success="failure";
		}
		return mapping.findForward("display");
	}	

/*	public ActionForward searchEssesMed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchInitiatePatients :-------"+LoginUserInfo.getUserInfo(request));
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Collection<EssencialMedicalTbl> list	=	new ArrayList<EssencialMedicalTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=null;	
		//dao.searchInitiatePatients(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		//list					=	util.search("EssencialMedicalTbl");
		list					=	util.searchByOrder("EssencialMedicalTbl","essMedId");
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for(EssencialMedicalTbl ed : list) {
					JsonArray row 	= 	new JsonArray();
					//Medical Ware Date
					if(ed.getEssencialmeddate()!=null && !ed.getEssencialmeddate().equals(""))
						row.add(new JsonPrimitive(sdf.format(ed.getEssencialmeddate())));
					//row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
					else
						row.add(new JsonPrimitive(""));
					//Medical Ware Id
					if(ed.getEssMedId()!=null)
						row.add(new JsonPrimitive(ed.getEssMedId()));
					else
						row.add(new JsonPrimitive(""));
					//aed
					if(ed.getAed()!=null)
						row.add(new JsonPrimitive(ed.getAed().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Nebulization
					if(ed.getNebulizationmachine()!=null)
						row.add(new JsonPrimitive(ed.getNebulizationmachine().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Cardiac Monitor
					if(ed.getCardiacmonitor()!=null)
						row.add(new JsonPrimitive(ed.getCardiacmonitor().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Steam Inhaler
					if(ed.getStreaminheller()!=null)
						row.add(new JsonPrimitive(ed.getStreaminheller().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Suction apparatus
					if(ed.getAsuctionappr()!=null)
						row.add(new JsonPrimitive(ed.getAsuctionappr().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Glucometer Kit
					if(ed.getGlucometerkit()!=null)
						row.add(new JsonPrimitive(ed.getGlucometerkit().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Pulse Oximter
					if(ed.getPulseoximeter()!=null)
						row.add(new JsonPrimitive(ed.getPulseoximeter().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Weighting Machine
					if(ed.getWeighingmachine()!=null)
						row.add(new JsonPrimitive(ed.getWeighingmachine().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					//Portable Oxygen Kit
					if(ed.getPortableoxygen()!=null)
						row.add(new JsonPrimitive(ed.getWeighingmachine().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					
					if(ed.getAutoclave()!=null)
						row.add(new JsonPrimitive(ed.getAutoclave().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					
					if(ed.getCmoMd()!=null)
						row.add(new JsonPrimitive(ed.getCmoMd().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					if(ed.getDressuturkit()!=null)
						row.add(new JsonPrimitive(ed.getDressuturkit().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					if(ed.getFumigator()!=null)
						row.add(new JsonPrimitive(ed.getFumigator().replaceAll("\\r\\n|\\r|\\n", " ")));
					else
						row.add(new JsonPrimitive(""));
					
						row.add(new JsonPrimitive(""));
					//Generated Date
					if(ed.getGeneratedDate()!=null)
						row.add(new JsonPrimitive(sdf1.format(ed.getGeneratedDate())));
					else
						row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
					data.add(row);
				}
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
	public ActionForward searchEssesMed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<EssencialMedicalTbl> list	 =	new ArrayList<EssencialMedicalTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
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
		EntityWithPageCount ep	=	fdao.searchEssesMed(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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

			for(EssencialMedicalTbl ed : list) {
				JsonArray row 				= 	new JsonArray();
				//Medical Ware Date
				if(ed.getEssencialmeddate()!=null && !ed.getEssencialmeddate().equals(""))
					row.add(new JsonPrimitive(sdf.format(ed.getEssencialmeddate())));
				//row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
				else
					row.add(new JsonPrimitive(""));
				//Medical Ware Id
				if(ed.getEssMedId()!=null)
					row.add(new JsonPrimitive(ed.getEssMedId()));
				else
					row.add(new JsonPrimitive(""));
				//aed
				if(ed.getAedfalg()!=null){
				//	if(ed.getAedfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getAedfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
				}
				else{
					row.add(new JsonPrimitive(""));
				}
				//Nebulization
				if(ed.getNebumachinefalg()!=null){
				//	if(ed.getNebumachinefalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getNebumachinefalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
				}
				else{
					row.add(new JsonPrimitive(""));
				}
				//Cardiac Monitor
				if(ed.getCardiacmonitorfalg()!=null){
				//	if(ed.getCardiacmonitorfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getCardiacmonitorfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
				}else{
					row.add(new JsonPrimitive(""));
				//Steam Inhaler
				}if(ed.getStreaminhellerfalg()!=null){
			//		if(ed.getStreaminhellerfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getStreaminhellerfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
					}else{
					row.add(new JsonPrimitive(""));
				//Suction apparatus
				}if(ed.getSuctionapprfalg()!=null){
				//	if(ed.getSuctionapprfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getSuctionapprfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
				}else{
					row.add(new JsonPrimitive(""));
				//Glucometer Kit
				}if(ed.getGlucokitfalg()!=null){
				//	if(ed.getGlucokitfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getGlucokitfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
				}else{
					row.add(new JsonPrimitive(""));
				//Pulse Oximter
				}if(ed.getPulseoximeterfalg()!=null){
				//	if(ed.getPulseoximeterfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getPulseoximeterfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
					}else{
					row.add(new JsonPrimitive(""));
				//Weighting Machine
				}if(ed.getWeighingmachinefalg()!=null){
				//	if(ed.getWeighingmachinefalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getWeighingmachinefalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					}else{
					row.add(new JsonPrimitive(""));
				//Portable Oxygen Kit
				}if(ed.getPortoxyfalg()!=null){
				//	if(ed.getPortoxyfalg().equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(ed.getPortoxyfalg().replaceAll("\\r\\n|\\r|\\n", " ")));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(ed.getAutoclave()!=null)
					row.add(new JsonPrimitive(ed.getAutoclave().replaceAll("\\r\\n|\\r|\\n", " ")));
				else
					row.add(new JsonPrimitive(""));
				
				if(ed.getCmoMd()!=null)
					row.add(new JsonPrimitive(ed.getCmoMd().replaceAll("\\r\\n|\\r|\\n", " ")));
				else
					row.add(new JsonPrimitive(""));
				if(ed.getDressuturkit()!=null)
					row.add(new JsonPrimitive(ed.getDressuturkit().replaceAll("\\r\\n|\\r|\\n", " ")));
				else
					row.add(new JsonPrimitive(""));
				if(ed.getFumigator()!=null)
					row.add(new JsonPrimitive(ed.getFumigator().replaceAll("\\r\\n|\\r|\\n", " ")));
				else
					row.add(new JsonPrimitive(""));
				
					row.add(new JsonPrimitive(""));*/
				//Generated Date
				if(ed.getGeneratedDate()!=null)
					row.add(new JsonPrimitive(sdf1.format(ed.getGeneratedDate())));
				else
					row.add(new JsonPrimitive(""));
				
				if(ed.getLocationId()!=null){
					MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", ed.getLocationId().toString(), 0, 0);
					row.add(new JsonPrimitive(fd.getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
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
	public ActionForward saveCsd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			CovidScreenDetailsTbl csdbl = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			Integer   locID                 = 0;
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy					=	user.getUserName()+"-";
				String empId = "";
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
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
					empId						=	user.getEmpDetailsTbl().getEmployeeId().toString();
					
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("csdId")!=null && !request.getParameter("csdId").equals("") && !request.getParameter("csdId").equalsIgnoreCase("null")){
					csdbl=(CovidScreenDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("CovidScreenDetailsTbl", "covidDetailId", request.getParameter("csdId"), "", "");
				}
				if(csdbl!=null && !csdbl.equals("")){

					if(request.getParameter("screeningDate")!=null && !request.getParameter("screeningDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("screeningDate"));
						csdbl.setCovidDate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						csdbl.setLocationId(locID);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						csdbl.setPatName(request.getParameter("patName"));
					}else{
						csdbl.setPatName("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						csdbl.setAge(request.getParameter("age"));
					}else{
						csdbl.setAge("");
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						csdbl.setGender(request.getParameter("gender"));
					}else{
						csdbl.setGender("");
					}
					if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
						csdbl.setMobile(request.getParameter("mobileNo"));
					}else{
						csdbl.setMobile("");
					}
					if(request.getParameter("aadharNo")!=null && !request.getParameter("aadharNo").equals("")){
						csdbl.setAadharNo(request.getParameter("aadharNo"));
					}else{
						csdbl.setAadharNo("");
					}
					if(request.getParameter("locAddress")!=null && !request.getParameter("locAddress").equals("")){
						csdbl.setLocalAddress(request.getParameter("locAddress").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setLocalAddress("");
					}
					if(request.getParameter("conName")!=null && !request.getParameter("conName").equals("")){
						csdbl.setContractName(request.getParameter("conName"));
					}else{
						csdbl.setContractName("");
					}
					if(request.getParameter("supName")!=null && !request.getParameter("supName").equals("")){
						csdbl.setSuperviserName(request.getParameter("supName"));
					}else{
						csdbl.setSuperviserName("");
					}
					if(request.getParameter("supMob")!=null && !request.getParameter("supMob").equals("")){
						csdbl.setSupMobileNo(request.getParameter("supMob"));
					}else{
						csdbl.setSupMobileNo("");
					}
					if(request.getParameter("newPass")!=null && !request.getParameter("newPass").equals("")){
						csdbl.setNewPass(request.getParameter("newPass"));
					}else{
						csdbl.setNewPass("");
					}
					if(request.getParameter("shutdown")!=null && !request.getParameter("shutdown").equals("")){
						csdbl.setShutdown(request.getParameter("shutdown"));
					}else{
						csdbl.setShutdown("");
					}
					if(request.getParameter("Symptomatic")!=null && !request.getParameter("Symptomatic").equals("")){
						csdbl.setSympamatic(request.getParameter("Symptomatic"));
					}else{
						csdbl.setSympamatic("");
					}
					if(request.getParameter("traHistory")!=null && !request.getParameter("traHistory").equals("")){
						csdbl.setTravelHistory(request.getParameter("traHistory").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setTravelHistory("");
					}
					if(request.getParameter("rtPcrDet")!=null && !request.getParameter("rtPcrDet").equals("")){
						csdbl.setRtpcrDetails(request.getParameter("rtPcrDet").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setRtpcrDetails("");
					}
					if(request.getParameter("vacciDetails")!=null && !request.getParameter("vacciDetails").equals("")){
						csdbl.setVaccineDetais(request.getParameter("vacciDetails").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setVaccineDetais("");
					}
					if(request.getParameter("leaveType")!=null && !request.getParameter("leaveType").equals("")){
						csdbl.setLeaveType(request.getParameter("leaveType"));
					}else{
						csdbl.setLeaveType("");
					}
					if(request.getParameter("leaveFrom")!=null && !request.getParameter("leaveFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveFrom"));
						csdbl.setLeaveFrom(converteddate);
					}
					if(request.getParameter("leaveTo")!=null && !request.getParameter("leaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveTo"));
						csdbl.setLeaveTo(converteddate);
					}
					if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
						csdbl.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
					}else{
						csdbl.setHeartRate(null);
					}
					if(request.getParameter("spO2")!=null && !request.getParameter("spO2").equals("")){
						csdbl.setSpO2(Integer.parseInt(request.getParameter("spO2")));
					}else{
						csdbl.setSpO2(null);
					}
					if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
						csdbl.setTemp(Float.parseFloat(request.getParameter("temp")));
					}else{
						csdbl.setTemp(null);
					}
					csdbl.setGeneratedBy(genBy);
					csdbl.setGeneratedDate(date);
					csdbl.setGeneratedTime(date);
					boolean upFlag=util.update(csdbl);
					if(upFlag) {
						request.setAttribute("status","Covid Screen details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Covid Screen details ");
					}

				}else{

					csdbl = new CovidScreenDetailsTbl();
					if(request.getParameter("screeningDate")!=null && !request.getParameter("screeningDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("screeningDate"));
						csdbl.setCovidDate(converteddate);
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						csdbl.setLocationId(locID);
					}
					if(request.getParameter("patName")!=null && !request.getParameter("patName").equals("")){
						csdbl.setPatName(request.getParameter("patName"));
					}else{
						csdbl.setPatName("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						csdbl.setAge(request.getParameter("age"));
					}else{
						csdbl.setAge("");
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						csdbl.setGender(request.getParameter("gender"));
					}else{
						csdbl.setGender("");
					}
					if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
						csdbl.setMobile(request.getParameter("mobileNo"));
					}else{
						csdbl.setMobile("");
					}
					if(request.getParameter("aadharNo")!=null && !request.getParameter("aadharNo").equals("")){
						csdbl.setAadharNo(request.getParameter("aadharNo"));
					}else{
						csdbl.setAadharNo("");
					}
					if(request.getParameter("locAddress")!=null && !request.getParameter("locAddress").equals("")){
						csdbl.setLocalAddress(request.getParameter("locAddress").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setLocalAddress("");
					}
					if(request.getParameter("conName")!=null && !request.getParameter("conName").equals("")){
						csdbl.setContractName(request.getParameter("conName"));
					}else{
						csdbl.setContractName("");
					}
					if(request.getParameter("supName")!=null && !request.getParameter("supName").equals("")){
						csdbl.setSuperviserName(request.getParameter("supName"));
					}else{
						csdbl.setSuperviserName("");
					}
					if(request.getParameter("supMob")!=null && !request.getParameter("supMob").equals("")){
						csdbl.setSupMobileNo(request.getParameter("supMob"));
					}else{
						csdbl.setSupMobileNo("");
					}
					if(request.getParameter("newPass")!=null && !request.getParameter("newPass").equals("")){
						csdbl.setNewPass(request.getParameter("newPass"));
					}else{
						csdbl.setNewPass("");
					}
					if(request.getParameter("shutdown")!=null && !request.getParameter("shutdown").equals("")){
						csdbl.setShutdown(request.getParameter("shutdown"));
					}else{
						csdbl.setShutdown("");
					}
					if(request.getParameter("Symptomatic")!=null && !request.getParameter("Symptomatic").equals("")){
						csdbl.setSympamatic(request.getParameter("Symptomatic"));
					}else{
						csdbl.setSympamatic("");
					}
					if(request.getParameter("traHistory")!=null && !request.getParameter("traHistory").equals("")){
						csdbl.setTravelHistory(request.getParameter("traHistory").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setTravelHistory("");
					}
					if(request.getParameter("rtPcrDet")!=null && !request.getParameter("rtPcrDet").equals("")){
						csdbl.setRtpcrDetails(request.getParameter("rtPcrDet").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setRtpcrDetails("");
					}
					if(request.getParameter("vacciDetails")!=null && !request.getParameter("vacciDetails").equals("")){
						csdbl.setVaccineDetais(request.getParameter("vacciDetails").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						csdbl.setVaccineDetais("");
					}
					if(request.getParameter("leaveType")!=null && !request.getParameter("leaveType").equals("")){
						csdbl.setLeaveType(request.getParameter("leaveType"));
					}else{
						csdbl.setLeaveType("");
					}
					if(request.getParameter("leaveFrom")!=null && !request.getParameter("leaveFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveFrom"));
						csdbl.setLeaveFrom(converteddate);
					}
					if(request.getParameter("leaveTo")!=null && !request.getParameter("leaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveTo"));
						csdbl.setLeaveTo(converteddate);
					}
					if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
						csdbl.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
					}else{
						csdbl.setHeartRate(null);
					}
					if(request.getParameter("spO2")!=null && !request.getParameter("spO2").equals("")){
						csdbl.setSpO2(Integer.parseInt(request.getParameter("spO2")));
					}else{
						csdbl.setSpO2(null);
					}
					if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
						csdbl.setTemp(Float.parseFloat(request.getParameter("temp")));
					}else{
						csdbl.setTemp(null);
					}
					csdbl.setGeneratedBy(genBy);
					csdbl.setGeneratedDate(date);
					csdbl.setGeneratedTime(date);
					boolean saveflag =util.save(csdbl);
					if(saveflag) {
						request.setAttribute("status","Covid Screen Details Saved Successfully  : "+csdbl.getCovidDetailId());
					}else{
						request.setAttribute("status","Failed To Create Covid Screen Details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward signOffUser(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			CovidScreenDetailsTbl csdbl = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String empId = "";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
					empId						=	user.getEmpDetailsTbl().getEmployeeId().toString();
					
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("csdId")!=null && !request.getParameter("csdId").equals("") && !request.getParameter("csdId").equalsIgnoreCase("null")){
					csdbl=(CovidScreenDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("CovidScreenDetailsTbl", "covidDetailId", request.getParameter("csdId"), "", "");
				}
				if(csdbl!=null && !csdbl.equals("")){

					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("")){
						csdbl.setSignOff("1");
						csdbl.setEmployeeId(empId);
						
					}else{
						csdbl.setSignOff("0");
						csdbl.setEmployeeId("");
					}
					
					boolean upFlag=util.update(csdbl);
					if(upFlag) {
						request.setAttribute("status","SignOff  successfully ");
						
						
					}

				}			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward signOffUserCisf(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			CisfFormDetailsTbl cfdt = null;
			TokenProcessor tp = TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String empId = "";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
					empId						=	user.getEmpDetailsTbl().getEmployeeId().toString();
					
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("cvdformId")!=null && !request.getParameter("cvdformId").equals("") && !request.getParameter("cvdformId").equalsIgnoreCase("null")){
					cfdt=(CisfFormDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("CisfFormDetailsTbl", "cvdFormId", request.getParameter("cvdformId"), "", "");
				}
				if(cfdt!=null && !cfdt.equals("")){

					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("")){
						cfdt.setSignOff("1");
						cfdt.setEmployeeId(empId);
						
					}else{
						cfdt.setSignOff("0");
						cfdt.setEmployeeId("");
					}
					
					boolean upFlag=util.update(cfdt);
					if(upFlag) {
						request.setAttribute("status","SignOff  successfully ");
						
						
					}

				}			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward saveHR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			HealthRegisterDetailsTbl hrdbl = null;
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
				if(request.getParameter("HealthRegisterId")!=null && !request.getParameter("HealthRegisterId").equals("") && !request.getParameter("HealthRegisterId").equalsIgnoreCase("null")){
					hrdbl=(HealthRegisterDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("HealthRegisterDetailsTbl", "HealthRegisterId", request.getParameter("HealthRegisterId"), "", "");
				}
				if(hrdbl!=null && !hrdbl.equals("")){

					if(request.getParameter("wkrName")!=null && !request.getParameter("wkrName").equals("")){
						hrdbl.setWkrName(request.getParameter("wkrName"));
					}else{
						hrdbl.setWkrName("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						hrdbl.setLocationId(locID);
					}
					if(request.getParameter("consName")!=null && !request.getParameter("consName").equals("")){
						hrdbl.setConsName(request.getParameter("consName"));
					}else{
						hrdbl.setConsName("");
					}
					if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
						hrdbl.setDepartment(request.getParameter("deptId"));
					}else{
						hrdbl.setDepartment("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						hrdbl.setAge(request.getParameter("age"));
						
					}else{
						hrdbl.setAge("");
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						hrdbl.setGender(request.getParameter("gender"));
					}else{
						hrdbl.setGender("");
					}
					if(request.getParameter("depw")!=null && !request.getParameter("depw").equals("")){
						java.util.Date condepwdate=util.convertStringToDateFormat(request.getParameter("depw"));
						hrdbl.setDepw(condepwdate);
					}
					if(request.getParameter("distransferDate")!=null && !request.getParameter("distransferDate").equals("")){
						java.util.Date condistransdate=util.convertStringToDateFormat(request.getParameter("distransferDate"));
						hrdbl.setDistransferDate(condistransdate);
					}
					if(request.getParameter("distransfer")!=null && !request.getParameter("distransfer").equals("")){
						hrdbl.setDistransfer(request.getParameter("distransfer"));
					}else{
						hrdbl.setDistransfer("");
					}
					if(request.getParameter("jobNature")!=null && !request.getParameter("jobNature").equals("")){
						hrdbl.setJobNature(request.getParameter("jobNature"));
					}else{
						hrdbl.setJobNature("");
					}
					if(request.getParameter("rawMaterials")!=null && !request.getParameter("rawMaterials").equals("")){
						hrdbl.setRawMaterials(request.getParameter("rawMaterials"));
					}else{
						hrdbl.setRawMaterials("");
					}
					if(request.getParameter("medExamDate")!=null && !request.getParameter("medExamDate").equals("")){
						java.util.Date conmedexamdate=util.convertStringToDateFormat(request.getParameter("medExamDate"));
						hrdbl.setMedExamDate(conmedexamdate);
					}
					if(request.getParameter("result")!=null && !request.getParameter("result").equals("")){
						hrdbl.setResult(request.getParameter("result"));
					}else{
						hrdbl.setResult("");
					}
					if(request.getParameter("signSymtoms")!=null && !request.getParameter("signSymtoms").equals("")){
						hrdbl.setSignSymtoms(request.getParameter("signSymtoms"));
					}else{
						hrdbl.setSignSymtoms("");
					}
					if(request.getParameter("testResults")!=null && !request.getParameter("testResults").equals("")){
						hrdbl.setTestResults(request.getParameter("testResults"));
					}else{
						hrdbl.setTestResults("");
					}
					if(request.getParameter("reason")!=null && !request.getParameter("reason").equals("")){
						hrdbl.setReason(request.getParameter("reason"));
					}else{
						hrdbl.setReason("");
					}
					if(request.getParameter("fitWork")!=null && !request.getParameter("fitWork").equals("")){
						hrdbl.setFitWork(request.getParameter("fitWork"));
					}else{
						hrdbl.setFitWork("");
					}
					if(request.getParameter("resDate")!=null && !request.getParameter("resDate").equals("")){
						java.util.Date conresdate=util.convertStringToDateFormat(request.getParameter("resDate"));
						hrdbl.setMedExamDate(conresdate);
					}


					boolean upFlag=util.update(hrdbl);
					if(upFlag) {
						request.setAttribute("status","Health Register details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Health Register details ");
					}

				}//end of update logic

				else{				
					hrdbl= new HealthRegisterDetailsTbl();
					if(request.getParameter("wkrName")!=null && !request.getParameter("wkrName").equals("")){
						hrdbl.setWkrName(request.getParameter("wkrName"));
					}else{
						hrdbl.setWkrName("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						hrdbl.setLocationId(locID);
					}
					if(request.getParameter("consName")!=null && !request.getParameter("consName").equals("")){
						hrdbl.setConsName(request.getParameter("consName"));
					}else{
						hrdbl.setConsName("");
					}
					if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
						hrdbl.setDepartment(request.getParameter("deptId"));
					}else{
						hrdbl.setDepartment("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						hrdbl.setAge(request.getParameter("age"));
					}else{
						hrdbl.setAge("");
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						hrdbl.setGender(request.getParameter("gender"));
					}else{
						hrdbl.setGender("");
					}
					if(request.getParameter("depw")!=null && !request.getParameter("depw").equals("")){
						java.util.Date condepwdate=util.convertStringToDateFormat(request.getParameter("depw"));
						hrdbl.setDepw(condepwdate);
					}
					if(request.getParameter("distransferDate")!=null && !request.getParameter("distransferDate").equals("")){
						java.util.Date condistransdate=util.convertStringToDateFormat(request.getParameter("distransferDate"));
						hrdbl.setDistransferDate(condistransdate);
					}
					if(request.getParameter("distransfer")!=null && !request.getParameter("distransfer").equals("")){
						hrdbl.setDistransfer(request.getParameter("distransfer"));
					}else{
						hrdbl.setDistransfer("");
					}
					if(request.getParameter("jobNature")!=null && !request.getParameter("jobNature").equals("")){
						hrdbl.setJobNature(request.getParameter("jobNature"));
					}else{
						hrdbl.setJobNature("");
					}
					if(request.getParameter("rawMaterials")!=null && !request.getParameter("rawMaterials").equals("")){
						hrdbl.setRawMaterials(request.getParameter("rawMaterials"));
					}else{
						hrdbl.setRawMaterials("");
					}
					if(request.getParameter("medExamDate")!=null && !request.getParameter("medExamDate").equals("")){
						java.util.Date conmedexamdate=util.convertStringToDateFormat(request.getParameter("medExamDate"));
						hrdbl.setMedExamDate(conmedexamdate);
					}
					if(request.getParameter("result")!=null && !request.getParameter("result").equals("")){
						hrdbl.setResult(request.getParameter("result"));
					}else{
						hrdbl.setResult("");
					}
					if(request.getParameter("signSymtoms")!=null && !request.getParameter("signSymtoms").equals("")){
						hrdbl.setSignSymtoms(request.getParameter("signSymtoms"));
					}else{
						hrdbl.setSignSymtoms("");
					}
					if(request.getParameter("testResults")!=null && !request.getParameter("testResults").equals("")){
						hrdbl.setTestResults(request.getParameter("testResults"));
					}else{
						hrdbl.setTestResults("");
					}
					if(request.getParameter("reason")!=null && !request.getParameter("reason").equals("")){
						hrdbl.setReason(request.getParameter("reason"));
					}else{
						hrdbl.setReason("");
					}
					if(request.getParameter("fitWork")!=null && !request.getParameter("fitWork").equals("")){
						hrdbl.setFitWork(request.getParameter("fitWork"));
					}else{
						hrdbl.setFitWork("");
					}
					if(request.getParameter("resDate")!=null && !request.getParameter("resDate").equals("")){
						java.util.Date conresdate=util.convertStringToDateFormat(request.getParameter("resDate"));
						hrdbl.setResDate(conresdate);
					}
						hrdbl.setGeneratedBy(genBy);
						hrdbl.setGeneratedDate(date);
						hrdbl.setGeneratedTime(date);
					boolean saveflag =util.save(hrdbl);
					if(saveflag) {
						request.setAttribute("status","Health Register Details Saved Successfully  : "+hrdbl.getHealthRegisterId());
					}else{
						request.setAttribute("status","Failed To Create Health Register Details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward searchCSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<CovidScreenDetailsTbl> list	 =	new ArrayList<CovidScreenDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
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
		EntityWithPageCount ep	=	fdao.searchCSD(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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

			for(CovidScreenDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCovidDetailId()));

				if(l.getCovidDate()!=null && !l.getCovidDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getCovidDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatName()!=null && !l.getPatName().equals("")){
					row.add(new JsonPrimitive(l.getPatName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					row.add(new JsonPrimitive(l.getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGender()!=null && !l.getGender().equals("")){
					row.add(new JsonPrimitive(l.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMobile()!=null && !l.getMobile().equals("")){
					row.add(new JsonPrimitive(l.getMobile()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAadharNo()!=null && !l.getAadharNo().equals("")){
					row.add(new JsonPrimitive(l.getAadharNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getContractName()!=null && !l.getContractName().equals("")){
					row.add(new JsonPrimitive(l.getContractName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSuperviserName()!=null && !l.getSuperviserName().equals("")){
					row.add(new JsonPrimitive(l.getSuperviserName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSupMobileNo()!=null && !l.getSupMobileNo().equals("")){
					row.add(new JsonPrimitive(l.getSupMobileNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNewPass()!=null && !l.getNewPass().equals("")){
					row.add(new JsonPrimitive(l.getNewPass()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getShutdown()!=null && !l.getShutdown().equals("")){
					row.add(new JsonPrimitive(l.getShutdown()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getSympamatic()!=null && !l.getSympamatic().equals("")){
					row.add(new JsonPrimitive(l.getSympamatic()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String traHis="";
				if(l.getTravelHistory()!=null && !l.getTravelHistory().equals("")){
					traHis=l.getTravelHistory().replaceAll("\\r\\n|\\r|\\n", " ");
					row.add(new JsonPrimitive(traHis));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String rtpcrDet="";
				if(l.getRtpcrDetails()!=null && !l.getRtpcrDetails().equals("")){
					rtpcrDet=l.getRtpcrDetails().replaceAll("\\r\\n|\\r|\\n", " ");
					row.add(new JsonPrimitive(rtpcrDet));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String vacDet="";
				if(l.getVaccineDetais()!=null && !l.getVaccineDetais().equals("")){
					vacDet=l.getVaccineDetais().replaceAll("\\r\\n|\\r|\\n", " ");
					row.add(new JsonPrimitive(vacDet));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String locAdd="";
				if(l.getLocalAddress()!=null && !l.getLocalAddress().equals("")){
					locAdd=l.getLocalAddress().replaceAll("\\r\\n|\\r|\\n", " ");
					row.add(new JsonPrimitive(locAdd));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*String leaveType="";
				if(l.getLeaveType()!=null && !l.getLeaveType().equals("")){
					leaveType=l.getLeaveType().replaceAll("\\r\\n|\\r|\\n", " ");
					row.add(new JsonPrimitive(leaveType));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
			/*	if(l.getLeaveFrom()!=null && !l.getLeaveFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getLeaveFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*	if(l.getLeaveTo()!=null && !l.getLeaveTo().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getLeaveTo())));
			}else{
				row.add(new JsonPrimitive(""));
			}*/
				/*if(l.getHeartRate()!=null){
					row.add(new JsonPrimitive(l.getHeartRate()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSpO2()!=null ){
					row.add(new JsonPrimitive(l.getSpO2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTemp()!=null ){
					row.add(new JsonPrimitive(l.getTemp()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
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

	public ActionForward displayForCSD(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		CovidScreenDetailsTbl bean		=   new CovidScreenDetailsTbl();
		String covidDetailId			=	request.getParameter("csdId");
		ArrayList arrayList 	=	util.tableDetails("CovidScreenDetailsTbl", "covidDetailId",covidDetailId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(CovidScreenDetailsTbl)it.next();
		}
		request.setAttribute("covidDetailBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}	


	public ActionForward searchHR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<HealthRegisterDetailsTbl> list	 =	new ArrayList<HealthRegisterDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf2=new SimpleDateFormat(util.getDateFormat());
		Date fromDate			=	null;
		Date toDate				=	null;
		HttpSession session=request.getSession();
		UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer locId=0;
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
		EntityWithPageCount ep	=	fdao.searchHR(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(HealthRegisterDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getHealthRegisterId().toString()));

				if(l.getWkrName()!=null && !l.getWkrName().equals("")){
					row.add(new JsonPrimitive(l.getWkrName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getConsName()!=null && !l.getConsName().equals("")){
					row.add(new JsonPrimitive(l.getConsName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDepartment()!=null && !l.getDepartment().equals("")){
					row.add(new JsonPrimitive(l.getDepartment()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					Date d =new SimpleDateFormat("dd/mm/yyyy").parse(l.getAge());
					String age=util.convertDatetoAge(sdf2.format(d));
					row.add(new JsonPrimitive(age));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGender()!=null && !l.getGender().equals("")){
					row.add(new JsonPrimitive(l.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDepw()!=null && !l.getDepw().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDepw())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDistransferDate()!=null && !l.getDistransferDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getDistransferDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}

				if(l.getDistransfer()!=null && !l.getDistransfer().equals("")){
					row.add(new JsonPrimitive(l.getDistransfer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getJobNature()!=null && !l.getJobNature().equals("")){
					row.add(new JsonPrimitive(l.getJobNature()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRawMaterials()!=null && !l.getRawMaterials().equals("")){
					row.add(new JsonPrimitive(l.getRawMaterials()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMedExamDate()!=null && !l.getMedExamDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getMedExamDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}

				if(l.getResult()!=null && !l.getResult().equals("")){
					row.add(new JsonPrimitive(l.getResult()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSignSymtoms()!=null && !l.getSignSymtoms().equals("")){
					row.add(new JsonPrimitive(l.getSignSymtoms()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTestResults()!=null && !l.getTestResults().equals("")){
					row.add(new JsonPrimitive(l.getTestResults()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReason()!=null && !l.getReason().equals("")){
					row.add(new JsonPrimitive(l.getReason()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFitWork()!=null && !l.getFitWork().equals("")){
					row.add(new JsonPrimitive(l.getFitWork()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getResDate()!=null && !l.getResDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getResDate())));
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
	public ActionForward displayForHR(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		HealthRegisterDetailsTbl bean		=   new HealthRegisterDetailsTbl();
		String HealthRegisterId			=	request.getParameter("HealthRegisterId");
		ArrayList arrayList 	=	util.tableDetails("HealthRegisterDetailsTbl", "HealthRegisterId",HealthRegisterId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(HealthRegisterDetailsTbl)it.next();
		}
		request.setAttribute("HealthRegisterDetailBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}	

	public ActionForward saveHMR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			HivMopngReportTbl hmrt = null;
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
				if(request.getParameter("hivReportId")!=null && !request.getParameter("hivReportId").equals("") && !request.getParameter("hivReportId").equalsIgnoreCase("null")){
					hmrt=(HivMopngReportTbl)util.getObjectWithTwoConditionsUniqueResult("HivMopngReportTbl", "hivReportId", request.getParameter("hivReportId"), "", "");
				}
				if(hmrt!=null && !hmrt.equals("")){

					if(request.getParameter("repyear")!=null && !request.getParameter("repyear").equals("")){
						hmrt.setReportingYear(request.getParameter("repyear"));
					}else{
						hmrt.setReportingYear("");
					}

                     if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locID=user.getMasterLocationTbl().getLocationId();
							hmrt.setLocationId(locID);
						}
					if(request.getParameter("rq1")!=null && !request.getParameter("rq1").equals("")){
						hmrt.setRq1(request.getParameter("rq1"));
					}else{
						hmrt.setRq1("");
					}
					if(request.getParameter("rq2")!=null && !request.getParameter("rq2").equals("")){
						hmrt.setRq2(request.getParameter("rq2"));
					}else{
						hmrt.setRq2("");
					}
					if(request.getParameter("rq3")!=null && !request.getParameter("rq3").equals("")){
						hmrt.setRq3(request.getParameter("rq3"));
					}else{
						hmrt.setRq3("");
					}
					if(request.getParameter("rq4")!=null && !request.getParameter("rq4").equals("")){
						hmrt.setRq4(request.getParameter("rq4"));
					}else{
						hmrt.setRq4("");
					}
					if(request.getParameter("rq5")!=null && !request.getParameter("rq5").equals("")){
						hmrt.setRq5(request.getParameter("rq5"));
					}else{
						hmrt.setRq5("");
					}
					if(request.getParameter("cn1")!=null && !request.getParameter("cn1").equals("")){
						hmrt.setCn1(request.getParameter("cn1"));
					}else{
						hmrt.setCn1("");
					}
					if(request.getParameter("cn2")!=null && !request.getParameter("cn2").equals("")){
						hmrt.setCn2(request.getParameter("cn2"));
					}else{
						hmrt.setCn2("");
					}
					if(request.getParameter("cn3")!=null && !request.getParameter("cn3").equals("")){
						hmrt.setCn3(request.getParameter("cn3"));
					}else{
						hmrt.setCn3("");
					}
					if(request.getParameter("cn4")!=null && !request.getParameter("cn4").equals("")){
						hmrt.setCn4(request.getParameter("cn4"));
					}else{
						hmrt.setCn4("");
					}
					if(request.getParameter("cn5")!=null && !request.getParameter("cn5").equals("")){
						hmrt.setCn5(request.getParameter("cn5"));
					}else{
						hmrt.setCn5("");
					}

					hmrt.setGeneratedBy(genBy);
					hmrt.setGeneratedDate(date);
					hmrt.setGeneratedTime(date);
					boolean upFlag=util.update(hmrt);
					if(upFlag) {
						request.setAttribute("status"," details Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update details ");
					}

				}//end of update logic

				else{				
					hmrt= new HivMopngReportTbl();
					if(request.getParameter("repyear")!=null && !request.getParameter("repyear").equals("")){
						hmrt.setReportingYear(request.getParameter("repyear"));
					}else{
						hmrt.setReportingYear("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						hmrt.setLocationId(locID);
					}
					if(request.getParameter("rq1")!=null && !request.getParameter("rq1").equals("")){
						hmrt.setRq1(request.getParameter("rq1"));
					}else{
						hmrt.setRq1("");
					}
					if(request.getParameter("rq2")!=null && !request.getParameter("rq2").equals("")){
						hmrt.setRq2(request.getParameter("rq2"));
					}else{
						hmrt.setRq2("");
					}
					if(request.getParameter("rq3")!=null && !request.getParameter("rq3").equals("")){
						hmrt.setRq3(request.getParameter("rq3"));
					}else{
						hmrt.setRq3("");
					}
					if(request.getParameter("rq4")!=null && !request.getParameter("rq4").equals("")){
						hmrt.setRq4(request.getParameter("rq4"));
					}else{
						hmrt.setRq4("");
					}
					if(request.getParameter("rq5")!=null && !request.getParameter("rq5").equals("")){
						hmrt.setRq5(request.getParameter("rq5"));
					}else{
						hmrt.setRq5("");
					}
					if(request.getParameter("cn1")!=null && !request.getParameter("cn1").equals("")){
						hmrt.setCn1(request.getParameter("cn1"));
					}else{
						hmrt.setCn1("");
					}
					if(request.getParameter("cn2")!=null && !request.getParameter("cn2").equals("")){
						hmrt.setCn2(request.getParameter("cn2"));
					}else{
						hmrt.setCn2("");
					}
					if(request.getParameter("cn3")!=null && !request.getParameter("cn3").equals("")){
						hmrt.setCn3(request.getParameter("cn3"));
					}else{
						hmrt.setCn3("");
					}
					if(request.getParameter("cn4")!=null && !request.getParameter("cn4").equals("")){
						hmrt.setCn4(request.getParameter("cn4"));
					}else{
						hmrt.setCn4("");
					}
					if(request.getParameter("cn5")!=null && !request.getParameter("cn5").equals("")){
						hmrt.setCn5(request.getParameter("cn5"));
					}else{
						hmrt.setCn5("");
					}

					hmrt.setGeneratedBy(genBy);
					hmrt.setGeneratedDate(date);
					hmrt.setGeneratedTime(date);
					boolean saveflag =util.save(hmrt);
					if(saveflag) {
						request.setAttribute("status","HIV Mpong Report Details Saved Successfully  : "+hmrt.getHivReportId());
					}else{
						request.setAttribute("status","Failed To Create HIV Mpong Report Details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward searchHMR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<HivMopngReportTbl> list	 =	new ArrayList<HivMopngReportTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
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
		EntityWithPageCount ep	=	fdao.searchHMR(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(HivMopngReportTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getHivReportId()));
				if(l.getReportingYear()!=null && !l.getReportingYear().equals("")){
					row.add(new JsonPrimitive(l.getReportingYear()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null && !l.getGeneratedDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null && !l.getGeneratedTime().equals("")){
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
	public ActionForward displayForHMR(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		HivMopngReportTbl bean		=   new HivMopngReportTbl();
		String hivReportId			=	request.getParameter("hivReportId");
		ArrayList arrayList 	=	util.tableDetails("HivMopngReportTbl", "hivReportId",hivReportId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(HivMopngReportTbl)it.next();
		}
		request.setAttribute("HivMopngReportBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}	

	public ActionForward saveCisfForm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			CisfFormDetailsTbl cfdt = null;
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
				if(request.getParameter("cvdformId")!=null && !request.getParameter("cvdformId").equals("") && !request.getParameter("cvdformId").equalsIgnoreCase("null")){
					cfdt=(CisfFormDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("CisfFormDetailsTbl", "cvdFormId", request.getParameter("cvdformId"), "", "");
				}
				
				if(cfdt!=null && !cfdt.equals("")){

					if(request.getParameter("name")!=null && !request.getParameter("name").equals("")){
						cfdt.setName(request.getParameter("name").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setName("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						cfdt.setLocationId(locID);
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						cfdt.setGender(request.getParameter("gender"));
					}else{
						cfdt.setGender("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						cfdt.setAge(request.getParameter("age"));
					}else{
						cfdt.setAge("");
					}
					if(request.getParameter("empType")!=null && !request.getParameter("empType").equals("")){
						cfdt.setEmpType(request.getParameter("empType").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setEmpType("");
					}
					if(request.getParameter("idno")!=null && !request.getParameter("idno").equals("")){
						cfdt.setIdNo(request.getParameter("idno").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setIdNo("");
					}
					if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equals("")){
						cfdt.setMobile(request.getParameter("mobile").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setMobile("");
					}
					if(request.getParameter("cvdtestdateon")!=null && !request.getParameter("cvdtestdateon").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("cvdtestdateon"));
						cfdt.setCvdTestDateOn(converteddate);
					}
					if(request.getParameter("cvdteststatus")!=null && !request.getParameter("cvdteststatus").equals("")){
						cfdt.setCvdTestStatus(request.getParameter("cvdteststatus").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setCvdTestStatus("");
					}
					if(request.getParameter("vaccineDetails")!=null && !request.getParameter("vaccineDetails").equals("")){
						cfdt.setVaccineDetails(request.getParameter("vaccineDetails").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setVaccineDetails("");
					}
					if(request.getParameter("quarfrom")!=null && !request.getParameter("quarfrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("quarfrom"));
						cfdt.setQuarFrom(converteddate);
					}
					if(request.getParameter("quarto")!=null && !request.getParameter("quarto").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("quarto"));
						cfdt.setQuarTo(converteddate);
					}
					if(request.getParameter("testpositiveon")!=null && !request.getParameter("testpositiveon").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("testpositiveon"));
						cfdt.setTestPositiveOn(converteddate);
					}
					if(request.getParameter("testpostive")!=null && !request.getParameter("testpostive").equals("")){
						cfdt.setTestStatus(request.getParameter("testpostive").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setTestStatus("");
					}
					if(request.getParameter("reteston")!=null && !request.getParameter("reteston").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("reteston"));
						cfdt.setRetestOn(converteddate);
					}
					if(request.getParameter("retest")!=null && !request.getParameter("retest").equals("")){
						cfdt.setReTest(request.getParameter("retest").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setReTest("");
					}
					if(request.getParameter("quarperiod")!=null && !request.getParameter("quarperiod").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("quarperiod").replaceAll("\\r\\n|\\r|\\n", " "));
						cfdt.setQuarPeriod(converteddate);
					}
					if(request.getParameter("leaveFrom")!=null && !request.getParameter("leaveFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveFrom"));
						cfdt.setLeaveFrom(converteddate);
					}
					if(request.getParameter("leaveTo")!=null && !request.getParameter("leaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveTo"));
						cfdt.setLeaveTo(converteddate);
					}
					if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
						cfdt.setTemp(request.getParameter("temp").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setTemp("");
					}
					if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
						cfdt.setSpo2(request.getParameter("spo2").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setSpo2("");
					}
					if(request.getParameter("pr")!=null && !request.getParameter("pr").equals("")){
						cfdt.setPr(request.getParameter("pr").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setPr("");
					}
					if(request.getParameter("asympto")!=null && !request.getParameter("asympto").equals("")){
						cfdt.setAsympto(request.getParameter("asympto").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setAsympto("");
					}
					if(request.getParameter("traHistory")!=null && !request.getParameter("traHistory").equals("")){
						cfdt.setTravelHistory(request.getParameter("traHistory").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setTravelHistory("");
					}
					if(request.getParameter("fitduty")!=null && !request.getParameter("fitduty").equals("")){
						cfdt.setFitDuty(request.getParameter("fitduty").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setFitDuty("");
					}
					
					cfdt.setGeneratedBy(genBy);
					cfdt.setGeneratedDate(date);
					cfdt.setGeneratedTime(date);
					boolean upFlag=util.update(cfdt);
					if(upFlag) {
						request.setAttribute("status","Covid Screening Form Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update Covid Screening Form ");
					}

				}else{
					cfdt		=	new	CisfFormDetailsTbl();
					if(request.getParameter("name")!=null && !request.getParameter("name").equals("")){
						cfdt.setName(request.getParameter("name").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setName("");
					}
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locID=user.getMasterLocationTbl().getLocationId();
						cfdt.setLocationId(locID);
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						cfdt.setGender(request.getParameter("gender").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setGender("");
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						cfdt.setAge(request.getParameter("age").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setAge("");
					}
					if(request.getParameter("empType")!=null && !request.getParameter("empType").equals("")){
						cfdt.setEmpType(request.getParameter("empType").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setEmpType("");
					}
					if(request.getParameter("idno")!=null && !request.getParameter("idno").equals("")){
						cfdt.setIdNo(request.getParameter("idno").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setIdNo("");
					}
					if(request.getParameter("mobile")!=null && !request.getParameter("mobile").equals("")){
						cfdt.setMobile(request.getParameter("mobile").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setMobile("");
					}
					if(request.getParameter("cvdtestdateon")!=null && !request.getParameter("cvdtestdateon").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("cvdtestdateon"));
						cfdt.setCvdTestDateOn(converteddate);
					}
					if(request.getParameter("cvdteststatus")!=null && !request.getParameter("cvdteststatus").equals("")){
						cfdt.setCvdTestStatus(request.getParameter("cvdteststatus").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setCvdTestStatus("");
					}
					if(request.getParameter("vaccineDetails")!=null && !request.getParameter("vaccineDetails").equals("")){
						cfdt.setVaccineDetails(request.getParameter("vaccineDetails").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setVaccineDetails("");
					}
					if(request.getParameter("quarfrom")!=null && !request.getParameter("quarfrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("quarfrom"));
						cfdt.setQuarFrom(converteddate);
					}
					if(request.getParameter("quarto")!=null && !request.getParameter("quarto").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("quarto"));
						cfdt.setQuarTo(converteddate);
					}
					if(request.getParameter("testpositiveon")!=null && !request.getParameter("testpositiveon").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("testpositiveon"));
						cfdt.setTestPositiveOn(converteddate);
					}
					if(request.getParameter("testpostive")!=null && !request.getParameter("testpostive").equals("")){
						cfdt.setTestStatus(request.getParameter("testpostive").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setTestStatus("");
					}
					if(request.getParameter("reteston")!=null && !request.getParameter("reteston").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("reteston"));
						cfdt.setRetestOn(converteddate);
					}
					if(request.getParameter("retest")!=null && !request.getParameter("retest").equals("")){
						cfdt.setReTest(request.getParameter("retest").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setReTest("");
					}
					if(request.getParameter("quarperiod")!=null && !request.getParameter("quarperiod").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("quarperiod"));
						cfdt.setQuarPeriod(converteddate);
					}
					if(request.getParameter("leaveFrom")!=null && !request.getParameter("leaveFrom").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveFrom"));
						cfdt.setLeaveFrom(converteddate);
					}
					if(request.getParameter("leaveTo")!=null && !request.getParameter("leaveTo").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("leaveTo"));
						cfdt.setLeaveTo(converteddate);
					}
					if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
						cfdt.setTemp(request.getParameter("temp").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setTemp("");
					}
					if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
						cfdt.setSpo2(request.getParameter("spo2").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setSpo2("");
					}
					if(request.getParameter("pr")!=null && !request.getParameter("pr").equals("")){
						cfdt.setPr(request.getParameter("pr").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setPr("");
					}
					if(request.getParameter("asympto")!=null && !request.getParameter("asympto").equals("")){
						cfdt.setAsympto(request.getParameter("asympto").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setAsympto("");
					}
					if(request.getParameter("traHistory")!=null && !request.getParameter("traHistory").equals("")){
						cfdt.setTravelHistory(request.getParameter("traHistory").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setTravelHistory("");
					}
					if(request.getParameter("fitduty")!=null && !request.getParameter("fitduty").equals("")){
						cfdt.setFitDuty(request.getParameter("fitduty").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						cfdt.setFitDuty("");
					}
					cfdt.setGeneratedBy(genBy);
					cfdt.setGeneratedDate(date);
					cfdt.setGeneratedTime(date);
					boolean saveflag =util.save(cfdt);
					if(saveflag) {
						request.setAttribute("status","Covid Screening Form Saved Successfully  : "+cfdt.getCvdFormId());
					}else{
						request.setAttribute("status","Failed to Update Covid Screening Form");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward searchCisf(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<CisfFormDetailsTbl> list	 =	new ArrayList<CisfFormDetailsTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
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
		EntityWithPageCount ep	=	fdao.searchCisf(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(CisfFormDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i.toString()));
				row.add(new JsonPrimitive(l.getCvdFormId()));

				if(l.getName()!=null && !l.getName().equals("")){
					row.add(new JsonPrimitive(l.getName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGender()!=null && !l.getGender().equals("")){
					row.add(new JsonPrimitive(l.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					row.add(new JsonPrimitive(l.getAge()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIdNo()!=null && !l.getIdNo().equals("")){
					row.add(new JsonPrimitive(l.getIdNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMobile()!=null && !l.getMobile().equals("")){
					row.add(new JsonPrimitive(l.getMobile()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCvdTestDateOn()!=null && !l.getCvdTestDateOn().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getCvdTestDateOn())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCvdTestStatus()!=null && !l.getCvdTestStatus().equals("")){
					row.add(new JsonPrimitive(l.getCvdTestStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getVaccineDetails()!=null && !l.getVaccineDetails().equals("")){
					row.add(new JsonPrimitive(l.getVaccineDetails()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*if(l.getQuarFrom()!=null && !l.getQuarFrom().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getQuarFrom())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getQuarTo()!=null && !l.getQuarTo().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getQuarTo())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTestPositiveOn()!=null && !l.getTestPositiveOn().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getTestPositiveOn())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTestStatus()!=null && !l.getTestStatus().equals("")){
					row.add(new JsonPrimitive(l.getTestStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRetestOn()!=null && !l.getRetestOn().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getRetestOn())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReTest()!=null && !l.getReTest().equals("")){
					row.add(new JsonPrimitive(l.getReTest()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getQuarPeriod()!=null && !l.getQuarPeriod().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getQuarPeriod())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getTemp()!=null && !l.getTemp().equals("")){
					row.add(new JsonPrimitive(l.getTemp()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSpo2()!=null && !l.getSpo2().equals("")){
					row.add(new JsonPrimitive(l.getSpo2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPr()!=null && !l.getPr().equals("")){
					row.add(new JsonPrimitive(l.getPr()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAsympto()!=null && !l.getAsympto().equals("")){
					row.add(new JsonPrimitive(l.getAsympto()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFitDuty()!=null && !l.getFitDuty().equals("")){
					row.add(new JsonPrimitive(l.getFitDuty()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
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
	public ActionForward displayForCisf(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		CisfFormDetailsTbl bean		=   new CisfFormDetailsTbl();
		String cvdformid			="";
		if(request.getParameter("cvdformId")!=null && !request.getParameter("cvdformId").equalsIgnoreCase("")){
			cvdformid	=	request.getParameter("cvdformId");
		}
		ArrayList arrayList 	=	util.tableDetails("CisfFormDetailsTbl", "cvdFormId",cvdformid );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(CisfFormDetailsTbl)it.next();
		}
		request.setAttribute("CisfFormDetailsBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward saveFIR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			FirstInformationReportTbl firt = null;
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
				long serverTime 				=	System.currentTimeMillis();
				Date date		 				=	new Date(serverTime);
				if(request.getParameter("firId")!=null && !request.getParameter("firId").equals("") && !request.getParameter("firId").equalsIgnoreCase("null")){
					firt=(FirstInformationReportTbl)util.getObjectWithTwoConditionsUniqueResult("FirstInformationReportTbl", "firId", request.getParameter("firId"), "", "");
				}
				
				if(firt!=null && !firt.equals("")){
					if(request.getParameter("head")!=null && !request.getParameter("head").equals("")){
						firt.setHead(request.getParameter("head"));
					}else{
						firt.setHead("");
					}

                        if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locID=user.getMasterLocationTbl().getLocationId();
							firt.setLocationId(locID);
						}

					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						firt.setPatientId(request.getParameter("patientId"));
					}else{
						firt.setPatientId("");
					}

					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
						firt.setPatientName(request.getParameter("patientName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setPatientName("");
					}
					if(request.getParameter("printDate")!=null && !request.getParameter("printDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("printDate"));
						firt.setPrintDate(converteddate);
					}
					if(request.getParameter("desg")!=null && !request.getParameter("desg").equals("")){
						firt.setDesg(request.getParameter("desg").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setDesg("");
					}
					if(request.getParameter("empCode")!=null && !request.getParameter("empCode").equals("")){
						firt.setEmpCode(request.getParameter("empCode").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setEmpCode("");
					}
					if(request.getParameter("contrName")!=null && !request.getParameter("contrName").equals("")){
						firt.setContrName(request.getParameter("contrName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setContrName("");
					}
					if(request.getParameter("reportTimeOhc")!=null && !request.getParameter("reportTimeOhc").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("reportTimeOhc"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						firt.setReportTimeOhc(d1);
					}else{
						firt.setReportTimeOhc(null);
					}
					if(request.getParameter("dept")!=null && !request.getParameter("dept").equals("")){
						firt.setDepartment(request.getParameter("dept").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setDepartment("");
					}
					
					
					  if(request.getParameter("others1")!=null && !request.getParameter("others1").equals("")){
						  firt.setOthers1(request.getParameter("others1"));
					  }else{
						  firt.setOthers1("");
					  }


					if(request.getParameter("section")!=null && !request.getParameter("section").equals("")){
						firt.setSection(request.getParameter("section").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setSection("");
					}
					if(request.getParameter("arrivalTime")!=null && !request.getParameter("arrivalTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("arrivalTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						firt.setHospArrivalTime(d2);
					}else{
						firt.setHospArrivalTime(null);
					}
					
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						firt.setAge(request.getParameter("age"));
					}else{
						firt.setAge("");
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						firt.setGender(request.getParameter("gender"));
					}else{
						firt.setGender("");
					}
				
					if(request.getParameter("addr")!=null && !request.getParameter("addr").equals("")){
						firt.setAddress(request.getParameter("addr").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setAddress("");
					}
					if(request.getParameter("how")!=null && !request.getParameter("how").equals("")){
						firt.setHow(request.getParameter("how").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setHow("");
					}
					if(request.getParameter("where")!=null && !request.getParameter("where").equals("")){
						firt.setWhere(request.getParameter("where").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setWhere("");
					}
					if(request.getParameter("when")!=null && !request.getParameter("when").equals("")){
						firt.setWhen(request.getParameter("when").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setWhen("");
					}
					if(request.getParameter("idMark1")!=null && !request.getParameter("idMark1").equals("")){
						firt.setIdentificationMarks1(request.getParameter("idMark1").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setIdentificationMarks1("");
					}
					if(request.getParameter("idMark2")!=null && !request.getParameter("idMark2").equals("")){
						firt.setIdentificationMarks2(request.getParameter("idMark2").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setIdentificationMarks2("");
					}
					if(request.getParameter("bystanderName")!=null && !request.getParameter("bystanderName").equals("")){
						firt.setByStander(request.getParameter("bystanderName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setByStander("");
					}
					if(request.getParameter("caseDetails")!=null && !request.getParameter("caseDetails").equals("")){
						firt.setCaseDetails(request.getParameter("caseDetails").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setCaseDetails("");
					}
					if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
						firt.setStatus(request.getParameter("status").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setStatus("");
					}
					if(request.getParameter("restAdvised")!=null && !request.getParameter("restAdvised").equals("")){
						firt.setAdvisedRest(request.getParameter("restAdvised").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setAdvisedRest("");
					}
					if(request.getParameter("provDiag")!=null && !request.getParameter("provDiag").equals("")){
						firt.setProvisionalDiagnosis(request.getParameter("provDiag").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setProvisionalDiagnosis("");
					}
					if(request.getParameter("givenTreatment")!=null && !request.getParameter("givenTreatment").equals("")){
						firt.setGivenTreatment(request.getParameter("givenTreatment").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setGivenTreatment("");
					}
					if(request.getParameter("referTo")!=null && !request.getParameter("referTo").equals("")){
						firt.setReferTo(request.getParameter("referTo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setReferTo("");
					}
					
					firt.setGeneratedBy(genBy);
					firt.setGeneratedDate(date);
					firt.setGeneratedTime(date);
					boolean upFlag=util.update(firt);
					if(upFlag) {
						request.setAttribute("status","FIR Updated successfully ");
					}else{
						request.setAttribute("status","Failed to Update FIR details ");
					}

				}else{
					firt=new FirstInformationReportTbl();
					if(request.getParameter("head")!=null && !request.getParameter("head").equals("")){
						firt.setHead(request.getParameter("head"));
					}else{
						firt.setHead("");
					}
					 if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
							locID=user.getMasterLocationTbl().getLocationId();
							firt.setLocationId(locID);
						}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						firt.setPatientId(request.getParameter("patientId"));
					}else{
						firt.setPatientId("");
					}
					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
						firt.setPatientName(request.getParameter("patientName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setPatientName("");
					}
					if(request.getParameter("printDate")!=null && !request.getParameter("printDate").equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("printDate"));
						firt.setPrintDate(converteddate);
					}
					if(request.getParameter("desg")!=null && !request.getParameter("desg").equals("")){
						firt.setDesg(request.getParameter("desg").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setDesg("");
					}
					if(request.getParameter("empCode")!=null && !request.getParameter("empCode").equals("")){
						firt.setEmpCode(request.getParameter("empCode").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setEmpCode("");
					}
					if(request.getParameter("contrName")!=null && !request.getParameter("contrName").equals("")){
						firt.setContrName(request.getParameter("contrName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setContrName("");
					}
					if(request.getParameter("reportTimeOhc")!=null && !request.getParameter("reportTimeOhc").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("reportTimeOhc"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						firt.setReportTimeOhc(d1);
					}else{
						firt.setReportTimeOhc(null);
					}
					if(request.getParameter("dept")!=null && !request.getParameter("dept").equals("")){
						firt.setDepartment(request.getParameter("dept").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setDepartment("");
					}
					
					 if(request.getParameter("others")!=null && request.getParameter("others").equalsIgnoreCase("on")) {
						  firt.setOther(request.getParameter("others"));
							}else{
								firt.setOther("");
							}

					  		
					  if(request.getParameter("others1")!=null && !request.getParameter("others1").equals("")){
						  firt.setOthers1(request.getParameter("others1"));
					  }else{
						  firt.setOthers1("");
					  }
					  
					if(request.getParameter("section")!=null && !request.getParameter("section").equals("")){
						firt.setSection(request.getParameter("section").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setSection("");
					}
					if(request.getParameter("arrivalTime")!=null && !request.getParameter("arrivalTime").equals("")){
						SimpleDateFormat sdfForMinHours=new SimpleDateFormat("HH:mm");
						sdfForMinHours.applyPattern("HH:mm");
						Date d1=sdfForMinHours.parse(request.getParameter("arrivalTime"));
						String rt=new SimpleDateFormat("HH:mm").format(d1);
						Date d2=sdfForMinHours.parse(rt);
						firt.setHospArrivalTime(d2);
					}else{
						firt.setHospArrivalTime(null);
					}
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						firt.setAge(request.getParameter("age"));
					}else{
						firt.setAge("");
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						firt.setGender(request.getParameter("gender"));
					}else{
						firt.setGender("");
					}
				
					if(request.getParameter("addr")!=null && !request.getParameter("addr").equals("")){
						firt.setAddress(request.getParameter("addr").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setAddress("");
					}
					if(request.getParameter("how")!=null && !request.getParameter("how").equals("")){
						firt.setHow(request.getParameter("how").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setHow("");
					}
					if(request.getParameter("where")!=null && !request.getParameter("where").equals("")){
						firt.setWhere(request.getParameter("where").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setWhere("");
					}
					if(request.getParameter("when")!=null && !request.getParameter("when").equals("")){
						firt.setWhen(request.getParameter("when").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setWhen("");
					}
					if(request.getParameter("idMark1")!=null && !request.getParameter("idMark1").equals("")){
						firt.setIdentificationMarks1(request.getParameter("idMark1").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setIdentificationMarks1("");
					}
					if(request.getParameter("idMark2")!=null && !request.getParameter("idMark2").equals("")){
						firt.setIdentificationMarks2(request.getParameter("idMark2").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setIdentificationMarks2("");
					}
					if(request.getParameter("bystanderName")!=null && !request.getParameter("bystanderName").equals("")){
						firt.setByStander(request.getParameter("bystanderName").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setByStander("");
					}
					if(request.getParameter("caseDetails")!=null && !request.getParameter("caseDetails").equals("")){
						firt.setCaseDetails(request.getParameter("caseDetails").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setCaseDetails("");
					}
					if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
						firt.setStatus(request.getParameter("status").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setStatus("");
					}
					if(request.getParameter("restAdvised")!=null && !request.getParameter("restAdvised").equals("")){
						firt.setAdvisedRest(request.getParameter("restAdvised").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setAdvisedRest("");
					}
					if(request.getParameter("provDiag")!=null && !request.getParameter("provDiag").equals("")){
						firt.setProvisionalDiagnosis(request.getParameter("provDiag").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setProvisionalDiagnosis("");
					}
					if(request.getParameter("givenTreatment")!=null && !request.getParameter("givenTreatment").equals("")){
						firt.setGivenTreatment(request.getParameter("givenTreatment").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setGivenTreatment("");
					}
					if(request.getParameter("referTo")!=null && !request.getParameter("referTo").equals("")){
						firt.setReferTo(request.getParameter("referTo").replaceAll("\\r\\n|\\r|\\n", " "));
					}else{
						firt.setReferTo("");
					}
					firt.setGeneratedBy(genBy);
					firt.setGeneratedDate(date);
					firt.setGeneratedTime(date);
					boolean saveflag =util.save(firt);
					if(saveflag) {
						request.setAttribute("status","FIR Saved successfully  : "+firt.getFirId());
					}else{
						request.setAttribute("status","Failed to Save FIR details ");
					}
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward searchFIR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Collection<FirstInformationReportTbl> list	 =	new ArrayList<FirstInformationReportTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf3=new SimpleDateFormat(util.getDateFormat());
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
		EntityWithPageCount ep	=	fdao.searchFIR(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			for(FirstInformationReportTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getFirId()));
				
				if(l.getPatientId()!=null && !l.getPatientId().equals("")){
					row.add(new JsonPrimitive(l.getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatientName()!=null && !l.getPatientName().equals("")){
					row.add(new JsonPrimitive(l.getPatientName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPrintDate()!=null && !l.getPrintDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getPrintDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDesg()!=null && !l.getDesg().equals("")){
					row.add(new JsonPrimitive(l.getDesg()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpCode()!=null && !l.getEmpCode().equals("")){
					row.add(new JsonPrimitive(l.getEmpCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReportTimeOhc()!=null && !l.getReportTimeOhc().equals("")){
					row.add(new JsonPrimitive(sdf2.format(l.getReportTimeOhc())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDepartment()!=null && !l.getDepartment().equals("")){
					row.add(new JsonPrimitive(l.getDepartment().toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSection()!=null && !l.getSection().equals("")){
					row.add(new JsonPrimitive(l.getSection()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getHospArrivalTime()!=null && !l.getHospArrivalTime().equals("")){
					row.add(new JsonPrimitive(sdf2.format(l.getHospArrivalTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAge()!=null && !l.getAge().equals("")){
					//Date d= new SimpleDateFormat("dd/mm/yyyy").parse(l.getAge());
					Date d1= new SimpleDateFormat("dd/MM/yyyy").parse(l.getAge());
					String age=util.convertDatetoAge(sdf3.format(d1));
					row.add(new JsonPrimitive(age));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGender()!=null && !l.getGender().equals("")){
					row.add(new JsonPrimitive(l.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAddress()!=null && !l.getAddress().equals("")){
					row.add(new JsonPrimitive(l.getAddress()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				/*if(l.getOther()!=null && !l.getOther().equals("")){
					row.add(new JsonPrimitive(l.getOther()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				
				/*if(l.getOthers1()!=null && !l.getOthers1().equals("")){
					row.add(new JsonPrimitive(l.getOthers1()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				
				/*if(l.getHow()!=null && !l.getHow().equals("")){
					row.add(new JsonPrimitive(l.getHow()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getWhere()!=null && !l.getWhere().equals("")){
					row.add(new JsonPrimitive(l.getWhere()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getWhen()!=null && !l.getWhen().equals("")){
					row.add(new JsonPrimitive(l.getWhen()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIdentificationMarks1()!=null && !l.getIdentificationMarks1().equals("")){
					row.add(new JsonPrimitive(l.getIdentificationMarks1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIdentificationMarks2()!=null && !l.getIdentificationMarks2().equals("")){
					row.add(new JsonPrimitive(l.getIdentificationMarks2()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getByStander()!=null && !l.getByStander().equals("")){
					row.add(new JsonPrimitive(l.getByStander()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getCaseDetails()!=null && !l.getCaseDetails().equals("")){
					row.add(new JsonPrimitive(l.getCaseDetails()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getStatus()!=null && !l.getStatus().equals("")){
					row.add(new JsonPrimitive(l.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAdvisedRest()!=null && !l.getAdvisedRest().equals("")){
					row.add(new JsonPrimitive(l.getAdvisedRest()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getProvisionalDiagnosis()!=null && !l.getProvisionalDiagnosis().equals("")){
					row.add(new JsonPrimitive(l.getProvisionalDiagnosis()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getGivenTreatment()!=null && !l.getGivenTreatment().equals("")){
					row.add(new JsonPrimitive(l.getGivenTreatment()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(l.getReferTo()!=null && !l.getReferTo().equals("")){
					row.add(new JsonPrimitive(l.getReferTo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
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
	public ActionForward displayForFIR(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		FirstInformationReportTbl bean		=   new FirstInformationReportTbl();
		String firId			="";
		if(request.getParameter("firId")!=null && !request.getParameter("firId").equalsIgnoreCase("")){
			firId	=	request.getParameter("firId");
		}
		ArrayList arrayList 	=	util.tableDetails("FirstInformationReportTbl", "firId",firId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(FirstInformationReportTbl)it.next();
		}
		request.setAttribute("FirstInformationReportTblBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}

}