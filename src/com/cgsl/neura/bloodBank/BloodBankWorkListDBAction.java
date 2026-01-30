package com.cgsl.neura.bloodBank;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.cgsl.neura.bean.BbComponentSplittingTbl;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.BloodBankCrossMatchTbl;
import com.cgsl.neura.bean.BloodBankIssueTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * Nov 3, 2012
 * @author pallavi.m
 * @version
 */
@SuppressWarnings({"unchecked"})

public class BloodBankWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(BloodBankWorkListDBAction.class);
	BloodBankWorkListDAO  dao  	= 	new BloodBankWorkListDAO();
	Utility	util				=	Utility.getInstance();
	SimpleDateFormat sdf 		= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf1 		= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat timeFormat	=	new SimpleDateFormat("HH:mm");
	
	public ActionForward searchBloodBankWLForOp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBloodBankWLForOp(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] objs : list) {
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(objs[0]!=null){
					row.add(new JsonPrimitive(objs[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Encounter Id
				if(objs[1]!=null){
					row.add(new JsonPrimitive(objs[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(objs[2]!=null){
					row.add(new JsonPrimitive(objs[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Age
				if(objs[3]!=null){
					String[] splited = util.convertDatetoAge(sdf1.format(sdf.parse(objs[3].toString()))).split("\\s+");//Split the string by Spaces
					if(splited.length>=2){
						row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//gender
				if(objs[4]!=null){
					row.add(new JsonPrimitive(objs[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Doctor name
				if(objs[5] !=null){
					row.add(new JsonPrimitive(objs[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Speciality
				if(objs[6] !=null){
					row.add(new JsonPrimitive(objs[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//BloodGroup
				if(objs[7]!=null){
						row.add(new JsonPrimitive(objs[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//BloodComponents
				if(objs[8]!=null){
					row.add(new JsonPrimitive(objs[8].toString()));
				}else{
				row.add(new JsonPrimitive(""));
				}
				//Req.Quantity
				if(objs[9]!=null){
					row.add(new JsonPrimitive(objs[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//pending.Quantity
				if(objs[10]!=null){
					row.add(new JsonPrimitive(objs[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//confirmed.Quantity
				if(objs[11]!=null ){
					row.add(new JsonPrimitive(objs[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//requiredDate
				if(objs.length>11 && objs[12]!=null){
					row.add(new JsonPrimitive(sdf2.format((Date)objs[12])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//requiredTime
				if(objs.length>12 && objs[13]!=null){
					row.add(new JsonPrimitive(timeFormat.format((Date)objs[13])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//ServiceRenderedId
				if(objs[14]!=null){
					row.add(new JsonPrimitive(objs[14].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//count of CrossMatchId
				if(objs[15]!=null && Integer.parseInt(objs[15].toString())>0){
					row.add(new JsonPrimitive(objs[15].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchBloodBankWLForIp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBloodBankWLForIp(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] objs : list) {
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(objs[0]!=null){
					row.add(new JsonPrimitive(objs[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Encounter Id
				if(objs[1]!=null){
					row.add(new JsonPrimitive(objs[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(objs[2]!=null){
					row.add(new JsonPrimitive(objs[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Age
				if(objs[3]!=null){
					String[] splited = util.convertDatetoAge(sdf1.format(sdf.parse(objs[3].toString()))).split("\\s+");//Split the string by Spaces
					if(splited.length>=2){
						row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//gender
				if(objs[4]!=null){
					row.add(new JsonPrimitive(objs[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Doctor name
				if(objs[5] !=null){
					row.add(new JsonPrimitive(objs[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Speciality
				if(objs[6] !=null){
					row.add(new JsonPrimitive(objs[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Floor
				if(objs[7] !=null){
					row.add(new JsonPrimitive(objs[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//RateType
				if(objs[8] != null) {
					row.add(new JsonPrimitive(objs[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//NursingStation
				if(objs[9] != null) {
					row.add(new JsonPrimitive(objs[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//BloodGroup
				if(objs[10]!=null){
						row.add(new JsonPrimitive(objs[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//BloodComponents
				if(objs[11]!=null){
					row.add(new JsonPrimitive(objs[11].toString()));
				}else{
				row.add(new JsonPrimitive(""));
				}
				//Req.Quantity
				if(objs[12]!=null){
					row.add(new JsonPrimitive(objs[12].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//pending.Quantity
				if(objs[13]!=null){
					row.add(new JsonPrimitive(objs[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//confirmed.Quantity
				if(objs[14]!=null ){
					row.add(new JsonPrimitive(objs[14].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//requiredDate
				if(objs.length>16 && objs[15]!=null){
					row.add(new JsonPrimitive(sdf2.format((Date)objs[15])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//requiredTime
				if(objs.length>17 && objs[16]!=null){
					row.add(new JsonPrimitive(timeFormat.format((Date)objs[16])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//ServiceRenderedId
				if(objs[17]!=null){
					row.add(new JsonPrimitive(objs[17].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//count of CrossMatchId
				if(objs[18]!=null && Integer.parseInt(objs[18].toString())>0){
					row.add(new JsonPrimitive(objs[18].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * @author Sandeep
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward crossMatch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String patientId = "";
		String episodeId = "";
		String serviceRenderedId = "";
		EpisodeDetailsTbl episodebean = null;
		EpisodeServiceRenderedTbl epServBean = null;
		ArrayList<BloodBankCrossMatchTbl> crossList = null;
		try{
			if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
				serviceRenderedId = request.getParameter("serviceRenderedId");
			}
			if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
				patientId = request.getParameter("patientId");
				episodeId = request.getParameter("episodeId");
				episodebean = (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				if(episodebean.getEpisodeType().equals("ipd") || episodebean.getEpisodeType().equals("dac") || episodebean.getEpisodeType().equals("emg")){
					String threeColumns = util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc", "masterRateTypeTbl.rateTypeDesc", "masterBedTbl.bedName", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
					if(threeColumns!=null){
						String[] splited = threeColumns.split(",");
						episodebean.setNursingStationName(splited[0]);
						episodebean.setRoomName(splited[1]);
						episodebean.setBedName(splited[2]);
					}
				}
				//For IP and DayCare Patients only
				if(episodebean.getEpisodeType()!=null && (episodebean.getEpisodeType().equals("ipd") || episodebean.getEpisodeType().equals("dac"))){
					if(episodebean.getStatus().equalsIgnoreCase("close")){
						String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "FinancialDischargeTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
						if(financeDisDate!=null && !financeDisDate.equals("")){
							episodebean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
						}
					}
				}else if(episodebean.getEpisodeType()!=null && episodebean.getEpisodeType().equals("emg") && episodebean.getStatus().equalsIgnoreCase("close")){
					String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedDateAndTime", "ErCheckoutTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
					if(financeDisDate!=null && !financeDisDate.equals("")){
						episodebean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
					}
				}
				epServBean = (EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "serviceRenderedId", serviceRenderedId, "episodeDetailsTbl.episodeId", episodeId);
				crossList = util.tableDetails("BloodBankCrossMatchTbl", "episodeDetailsTbl.episodeId", episodeId);
			}
			request.setAttribute("episodeBean",episodebean);
			request.setAttribute("episodeServBean",epServBean);
			request.setAttribute("crossMatchBean",crossList);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("crossMatch");
	}
	/**
	 * @author Sandeep
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward issue(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		EpisodeServiceRenderedTbl epServBean = null;
		EpisodeDetailsTbl episodebean = null;
		ArrayList<BloodBankCrossMatchTbl>  crossList = null;
		String episodeId = "";
		try{
			if(request.getParameter("serviceRenderedId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("serviceRenderedId").equals("") && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				epServBean = (EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "serviceRenderedId", request.getParameter("serviceRenderedId"), "episodeDetailsTbl.episodeId", episodeId);
				episodebean = epServBean.getEpisodeDetailsTbl();
				if(episodebean.getEpisodeType().equals("ipd") || episodebean.getEpisodeType().equals("dac") || episodebean.getEpisodeType().equals("emg")){
					String threeColumns = util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc", "masterRateTypeTbl.rateTypeDesc", "masterBedTbl.bedName", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", request.getParameter("patientId"));
					if(threeColumns!=null){
						String[] splited = threeColumns.split(",");
						episodebean.setNursingStationName(splited[0]);
						episodebean.setRoomName(splited[1]);
						episodebean.setBedName(splited[2]);
					}
				}
				//For IP and DayCare Patients only
				if(episodebean.getEpisodeType()!=null && (episodebean.getEpisodeType().equals("ipd") || episodebean.getEpisodeType().equals("dac"))){
					if(episodebean.getStatus().equalsIgnoreCase("close")){
						String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "FinancialDischargeTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
						if(financeDisDate!=null && !financeDisDate.equals("")){
							episodebean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
						}
					}
				}else if(episodebean.getEpisodeType()!=null && episodebean.getEpisodeType().equals("emg") && episodebean.getStatus().equalsIgnoreCase("close")){
					String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedDateAndTime", "ErCheckoutTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
					if(financeDisDate!=null && !financeDisDate.equals("")){
						episodebean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
					}
				}
				crossList = util.tableDetailsList("BloodBankCrossMatchTbl", "episodeServiceRenderedTbl.serviceRenderedId", request.getParameter("serviceRenderedId"),"issueFlag","0","","");
			}
			request.setAttribute("episodeServBean",epServBean);
			request.setAttribute("crossMatchBean",crossList);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("issue");
	}
	public ActionForward saveCrossMatch(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try{
			int tableLength = 0;
			int serviceRenderedId = 0;
			String patientId = "";
			String episodeId = "";
			String requiredComponent = "";
			String diagnosis = "";
			String message = "";
			String componentSplitId	=	"";
			boolean saveFlag = false;
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			EmpDetailsTbl emp = null;
			EpisodeServiceRenderedTbl epiServtbl = null;
			MasterBloodGroupTbl bloodGrp = null;
			BbComponentSplittingTbl componentSplittbl = null;
			DateFormat timeFormatter =	new SimpleDateFormat("HH:mm");
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
				serviceRenderedId = Integer.parseInt(request.getParameter("serviceRenderedId"));
				epiServtbl = new EpisodeServiceRenderedTbl();
				epiServtbl.setServiceRenderedId(serviceRenderedId);
			}
			if(request.getParameter("crossMatchTblLength")!=null && !request.getParameter("crossMatchTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("crossMatchTblLength"));
			}
			if(request.getParameter("patBloodComponent")!=null && !request.getParameter("patBloodComponent").equals("")){
				requiredComponent = request.getParameter("patBloodComponent");
			}
			if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
				diagnosis = request.getParameter("diagnosis");
			}
			for(int i=1; i<=tableLength; i++) {
				BloodBankCrossMatchTbl crossMatch = new BloodBankCrossMatchTbl();
				crossMatch.setPatientDetailsTbl(pat);
				crossMatch.setEpisodeDetailsTbl(episode);
				crossMatch.setEpisodeServiceRenderedTbl(epiServtbl);
				crossMatch.setComponent(requiredComponent);
				crossMatch.setDiagnosis(diagnosis);
				crossMatch.setIssueFlag((byte)0);
				if(request.getParameter("unitNumber"+i)!=null && !request.getParameter("unitNumber"+i).equals("")){
					crossMatch.setUnitNum(request.getParameter("unitNumber"+i));
				}
				if(request.getParameter("bloodGrpId"+i)!=null && !request.getParameter("bloodGrpId"+i).equals("")){
					bloodGrp = new MasterBloodGroupTbl();
					bloodGrp.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGrpId"+i)));
					crossMatch.setMasterBloodGroupTbl(bloodGrp);
				}
				if(request.getParameter("crossMatchResult"+i)!=null && !request.getParameter("crossMatchResult"+i).equals("")){
					crossMatch.setCrossMatchResult(request.getParameter("crossMatchResult"+i));
				}
				if(request.getParameter("crossMatchedById"+i)!=null && !request.getParameter("crossMatchedById"+i).equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("crossMatchedById"+i)));
					crossMatch.setEmpDetailsTbl(emp);
				}
				if(request.getParameter("componentSplitId"+i)!=null && !request.getParameter("componentSplitId"+i).equals("")){
					componentSplittbl = new BbComponentSplittingTbl();
					componentSplitId	=	request.getParameter("componentSplitId"+i);
					componentSplittbl.setCompSplitId(Long.parseLong(componentSplitId));
					crossMatch.setBbComponentSplittingTbl(componentSplittbl);
				}
				if(request.getParameter("crossMarchDate"+i)!=null && !request.getParameter("crossMarchDate"+i).equals("")){
					crossMatch.setCrossMatchDate(sdf.parse(request.getParameter("crossMarchDate"+i)));
				}
				if(request.getParameter("crossMarchTime"+i)!=null && !request.getParameter("crossMarchTime"+i).equals("")){
					crossMatch.setCrossMatchTime(timeFormatter.parse(request.getParameter("crossMarchTime"+i)));
				}
				crossMatch.setGeneratedBy(genBy);
				crossMatch.setGeneratedDate(resultdate);
				if(request.getParameter("crossMatchId"+i)!=null && !request.getParameter("crossMatchId"+i).equals("")){
				}else{
					saveFlag = util.save(crossMatch);
				}
			}
			if(saveFlag){
				if(componentSplitId!=null){
					dao.updateStatus(componentSplitId);
				}
				message = "Cross Match Details Saved Successfully";
			}else{
				message = "Please Add atleast one Component";
			}
			response.getWriter().print(message);
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward saveIssue(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		DateFormat timeFormatter =	new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session = request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy = user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
		String forward = "failure";
		Session hibernateSession = null;
		try{
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			EpisodeServiceRenderedTbl epServRendered = null;
			EmpDetailsTbl emp = null;
			String patientId = "";
			String episodeId = "";
			String issueStatus = "";
			Date issueDate = null;
			Date issueTime = null;
			int tableLength = 0;
			int count = 0;
			boolean checkFlag = false;
			String serviceRenderedId = "";
			String crossMatchIds = "";
			String bloodComponent = "";
			String componentSplitId	=	"";
			int quantity	=	1;
			BbComponentSplittingTbl componentSplittbl = null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
				serviceRenderedId = request.getParameter("serviceRenderedId");
			}
			if(request.getParameter("bloodComponent")!=null && !request.getParameter("bloodComponent").equals("")){
				bloodComponent = request.getParameter("bloodComponent");
			}
			if(request.getParameter("issueStatus")!=null && !request.getParameter("issueStatus").equals("")){
				issueStatus = request.getParameter("issueStatus");
			}
			if(request.getParameter("issueDate1")!=null && !request.getParameter("issueDate1").equals("")){
				issueDate = sdf.parse(request.getParameter("issueDate1"));
			}
			if(request.getParameter("issueTime1")!=null && !request.getParameter("issueTime1").equals("")){
				issueTime = timeFormatter.parse(request.getParameter("issueTime1"));
			}
			if(request.getParameter("issueTblLength")!=null && !request.getParameter("issueTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("issueTblLength"));
			}
			if(tableLength>0){
				if(serviceRenderedId!=null && !serviceRenderedId.equals("")){
					epServRendered = (EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "serviceRenderedId", serviceRenderedId, "", "");
				}
				hibernateSession = HibernateUtil.getSessionFactory().openSession();
				hibernateSession.beginTransaction();
				for(int i=1; i<=tableLength; i++) {
					if(request.getParameter("crossMatchCheck"+i)!=null && !request.getParameter("crossMatchCheck"+i).equals("")){
						checkFlag = true;
						count++;
						BloodBankIssueTbl issueBean = new BloodBankIssueTbl();
						issueBean.setPatientDetailsTbl(pat);
						issueBean.setEpisodeDetailsTbl(episode);
						issueBean.setComponent(bloodComponent);
						issueBean.setIssueStatus(issueStatus);
						if(request.getParameter("crossMatchId"+i)!=null && !request.getParameter("crossMatchId"+i).equals("")){
							BloodBankCrossMatchTbl crossMatch = new BloodBankCrossMatchTbl();
							crossMatch.setBbCrossMatchId(Long.parseLong(request.getParameter("crossMatchId"+i)));
							issueBean.setBloodBankCrossMatchTbl(crossMatch);
							if(crossMatchIds.equals("")){
								crossMatchIds = request.getParameter("crossMatchId"+i);
							}else{
								crossMatchIds = crossMatchIds+","+request.getParameter("crossMatchId"+i);
							}
							if(request.getParameter("componentSplitId"+i)!=null && !request.getParameter("componentSplitId"+i).equals("")){
								componentSplitId	=	request.getParameter("componentSplitId"+i);
								componentSplittbl = new BbComponentSplittingTbl();
								componentSplittbl.setCompSplitId(Long.parseLong(componentSplitId));
								issueBean.setBbComponentSplittingTbl(componentSplittbl);
							}
						}
						if(request.getParameter("crossMatchedById"+i)!=null && !request.getParameter("crossMatchedById"+i).equals("")){
							emp = new EmpDetailsTbl();
							emp.setEmployeeId(Long.parseLong(request.getParameter("crossMatchedById"+i)));
							issueBean.setEmpDetailsTbl(emp);
						}
						
						issueBean.setIssuedQty(Long.parseLong(String.valueOf(quantity)));
						issueBean.setIssueDate(issueDate);
						issueBean.setIssueTime(issueTime);
						issueBean.setGeneratedBy(genBy);
						issueBean.setGeneratedDate(resultdate);
						util.saveWithOutCommit(issueBean, hibernateSession);
					}else{
						if(request.getParameter("componentSplitId"+i)!=null && !request.getParameter("componentSplitId"+i).equals("")){
							componentSplitId	=	request.getParameter("componentSplitId"+i);
							componentSplittbl = (BbComponentSplittingTbl)util.getObjectWithTwoConditions("BbComponentSplittingTbl", "compSplitId", componentSplitId, "","");
							componentSplittbl.setStatus("Screened");
							util.update(componentSplittbl);
						}
					}
				}
				if(checkFlag){
					dao.updateCrossMatchFlag(crossMatchIds,hibernateSession);
					int totalQty = epServRendered.getQuantity();
					int confirmQty = epServRendered.getConfirmedQty();
					epServRendered.setServiceAvail((byte)1);
					epServRendered.setConfirmedQty(confirmQty+count);
					epServRendered.setPendingQty(totalQty-(confirmQty+count));
					util.updateWithOutCommit(epServRendered, hibernateSession);
					dao.updateQuantity(componentSplitId);
					request.setAttribute("status","Issue Details Saved Successfully");
					forward = "success";
				}else{
					request.setAttribute("status","Atleast one row is required to save");
				}
				hibernateSession.getTransaction().commit();
			}else{
				request.setAttribute("status","No Records to Save");
			}
			
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			hibernateSession.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
			request.setAttribute("status","Issue Details Failed");
		}finally{
			if(hibernateSession!=null && hibernateSession.isOpen()){
				hibernateSession.close();
			}
		}
		return mapping.findForward(forward);
	}
	
	//Added by Divya
	public ActionForward issueDirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session = request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy = user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
		String message = "";
		Session hibernateSession = null;
		try{
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			EpisodeServiceRenderedTbl epServRendered = null;
			EmpDetailsTbl emp = null;
			String patientId = "";
			String episodeId = "";
			int tableLength = 0;
			boolean checkFlag = false;
			String serviceRenderedId = "";
			String bloodComponent = "";
			String componentSplitId	=	"";
			int quantity	=	1;
			BbComponentSplittingTbl componentSplittbl = null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
				serviceRenderedId = request.getParameter("serviceRenderedId");
			}
			if(request.getParameter("patBloodComponent")!=null && !request.getParameter("patBloodComponent").equals("")){
				bloodComponent = request.getParameter("patBloodComponent");
			}
			if(request.getParameter("checkTblLength")!=null && !request.getParameter("checkTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("checkTblLength"));
			}
			if(tableLength>0){
				if(serviceRenderedId!=null && !serviceRenderedId.equals("")){
					epServRendered = (EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "serviceRenderedId", serviceRenderedId, "", "");
				}
				hibernateSession = HibernateUtil.getSessionFactory().openSession();
				hibernateSession.beginTransaction();
				for(int i=1; i<=tableLength; i++) {
					if(request.getParameter("issueCheck"+i)!=null && !request.getParameter("issueCheck"+i).equals("")){
						checkFlag = true;
						BloodBankIssueTbl issueBean = new BloodBankIssueTbl();
						issueBean.setPatientDetailsTbl(pat);
						issueBean.setEpisodeDetailsTbl(episode);
						issueBean.setComponent(bloodComponent);
						issueBean.setIssueStatus("Issued");
						
						if(request.getParameter("componentSplitId"+i)!=null && !request.getParameter("componentSplitId"+i).equals("")){
							componentSplitId	=	request.getParameter("componentSplitId"+i);
							componentSplittbl = new BbComponentSplittingTbl();
							componentSplittbl.setCompSplitId(Long.parseLong(componentSplitId));
							issueBean.setBbComponentSplittingTbl(componentSplittbl);
						}
						if(request.getParameter("issuedById"+i)!=null && !request.getParameter("issuedById"+i).equals("")){
							emp = new EmpDetailsTbl();
							emp.setEmployeeId(Long.parseLong(request.getParameter("issuedById"+i)));
							issueBean.setEmpDetailsTbl(emp);
						}
						
						issueBean.setIssuedQty(Long.parseLong(String.valueOf(quantity)));
						issueBean.setIssueDate(resultdate);
						issueBean.setIssueTime(resultdate);
						issueBean.setGeneratedBy(genBy);
						issueBean.setGeneratedDate(resultdate);
						 util.saveWithOutCommit(issueBean, hibernateSession);
						
						if(checkFlag){
							int totalQty = epServRendered.getQuantity();
							int confirmQty = epServRendered.getConfirmedQty();
							epServRendered.setServiceAvail((byte)1);
							epServRendered.setConfirmedQty(confirmQty+1);
							if(totalQty-confirmQty<0){
								epServRendered.setPendingQty(0);
							}else{
								epServRendered.setPendingQty(totalQty-confirmQty);	
							}
							util.updateWithOutCommit(epServRendered, hibernateSession);
							dao.updateQuantity(componentSplitId);
							message = "Issue Details Saved Successfully";
							//forward = "success";
						}else{
							message = "Atleast one row is required for saving";
						}
					}
				}
				hibernateSession.getTransaction().commit();
			}else{
				message = "No Records to Save";
			}
			response.getWriter().print(message);
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			hibernateSession.getTransaction().rollback();
			log.error(e);
			response.getWriter().print("Issue Details Failed");
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}finally{
			if(hibernateSession!=null && hibernateSession.isOpen()){
				hibernateSession.close();
			}
		}
	}

	
	//CheckAvailable
	public ActionForward checkAvailable(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String patBloodComponentId = "";
		String bloodGroups[]	=	request.getParameterValues("bloodGroupIds");
		String str = Arrays.toString(bloodGroups);
		String str1 = str.substring(1,str.length() -1);
		JsonArray ccArray		 		= 	new JsonArray();
		List<BbComponentSplittingTbl> list		=	new ArrayList<BbComponentSplittingTbl>();
		try{
			if(request.getParameter("patBloodComponentId")!=null && !request.getParameter("patBloodComponentId").equals("")){
				patBloodComponentId = request.getParameter("patBloodComponentId");
			}
			
			list			= dao.checkAvailabiltyForBlood(patBloodComponentId,str1);
			JsonObject ccRow				=	null;
			if(list!=null){
				int i=0;
				for(BbComponentSplittingTbl ccObj:list){
					ccRow			=	new JsonObject();
						ccRow.addProperty("sNo",++i);
						if(ccObj.getDonationDetailsTbl().getPreDonorDetailsTbl()!=null){
							ccRow.addProperty("unitNo",ccObj.getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId());
						}else{
							ccRow.addProperty("unitNo","");
						}
						if(ccObj.getDonationDetailsTbl().getPreDonorDetailsTbl().getDonorRegTbl().getMasterBloodGroupTbl()!=null){
							ccRow.addProperty("bloodGroup",ccObj.getDonationDetailsTbl().getPreDonorDetailsTbl().getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupDesc());
						}else{
							ccRow.addProperty("bloodGroup","");
						}
						if(ccObj.getDonationDetailsTbl().getPreDonorDetailsTbl().getDonorRegTbl().getMasterBloodGroupTbl()!=null){
							ccRow.addProperty("bloodGroupId",ccObj.getDonationDetailsTbl().getPreDonorDetailsTbl().getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupId());
						}else{
							ccRow.addProperty("bloodGroupId","");
						}
						if(ccObj.getQuantity()!=null){
							ccRow.addProperty("quantity",ccObj.getQuantity());
						}else{
							ccRow.addProperty("quantity","");
						}if(ccObj.getVolume()!=null){
							ccRow.addProperty("volume",ccObj.getVolume());
						}else{
							ccRow.addProperty("volume","");
						}
						if(ccObj.getDateOfCollection()!=null){
							ccRow.addProperty("collectionStartDate",sdf2.format(ccObj.getDateOfCollection()));
						}else{
							ccRow.addProperty("collectionStartDate","");
						}
						if(ccObj.getDateOfExpiry()!=null){
							ccRow.addProperty("expDate",sdf2.format(ccObj.getDateOfExpiry()));
						}else{
							ccRow.addProperty("expDate","");
						}
						//batchnumber
						
                        if(ccObj.getDonationDetailsTbl().getLotBatchNo()!=null){
                                
                                ccRow.addProperty("lotBatchNo",ccObj.getDonationDetailsTbl().getLotBatchNo());
                        }else{
                                ccRow.addProperty("lotBatchNo","");
                        }
						if(ccObj.getCompSplitId()!=null){
							ccRow.addProperty("componentSplitId",ccObj.getCompSplitId());
						}else{
							ccRow.addProperty("componentSplitId","");
						}if(ccObj.getMsMatServiceHeaderSpTbl()!=null){
							ccRow.addProperty("bloodComponent",ccObj.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}else{
							ccRow.addProperty("bloodComponent","");
						}
							ccArray.add(ccRow);
							}
				list.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("crossMatch");
		    } else {
		    	return null;
		    }
		}catch(JsonIOException e){
			log.error(e);
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
}

