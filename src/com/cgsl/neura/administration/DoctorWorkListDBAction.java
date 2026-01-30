
package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CardiologyPatientResultTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDWorkListVO;
import com.cgsl.neura.bean.LabOrganResultTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.OutPatientToInPatientTransferTbl;
import com.cgsl.neura.bean.PatientAccessTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
//import com.cgsl.neura.bean.RadiologyPatResTbl;
import com.cgsl.neura.bean.RadiologyPatientResultTbl;
import com.cgsl.neura.bean.SecTriageDtlsErTbl;
import com.cgsl.neura.bean.TeleConsultationTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.EpisodeDAO;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.ExpiryDateCheck;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.TeleUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class DoctorWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(DoctorWorkListDBAction.class);
	DoctorWorkListDAO  dao  	= 	new DoctorWorkListDAO();
	Utility	util				=	 Utility.getInstance();
	TeleUtility teleutil 				= 	TeleUtility.getInstance();

	/**
	 * @param mappingo
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchOpdPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2 	= 	new SimpleDateFormat("dd/MM/yyyy");
		String deptArr1			= 	"1282,1278,1010,1011,1012";
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOpdDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		boolean refFlag = false;
		boolean greenFlag = false; 
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(TurnAroundConsTbl ed : list) {
				Integer departIdOfEncounter=0;
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					if(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
						departIdOfEncounter	=	ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
					}
				}
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(sdf1.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));	
				row.add(new JsonPrimitive(ed.getTatId()));
				if(ed.getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTokenNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName = "";
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl()!=null){
					patName = ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName();
				}
				row.add(new JsonPrimitive(patName));
				
				//Age
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getDob()!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(ed.getPatientDetailsTbl().getDob().toString())));
					if(deptArr1.contains(departIdOfEncounter.toString())){
						row.add(new JsonPrimitive(str));
					}else{
						String[] splited = str.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}	
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Gender
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getMasterGenderTbl()!=null &&ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				// Episode Action
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					if(ed.getEmpDetailsTbl().getEmployeeId()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){					  
						if(ed.getEmpDetailsTbl().getEmployeeId()!=ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()){
							refFlag = true;
							row.add(new JsonPrimitive(refFlag));
						}else{
							refFlag = false;
							row.add(new JsonPrimitive(refFlag));
						}
					}else{
						refFlag = false;
						row.add(new JsonPrimitive(refFlag));
					}
				}else{
					refFlag = false;
					row.add(new JsonPrimitive(refFlag));
				}
				
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					if(ed.getEmpDetailsTbl().getEmployeeId()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){					  
						if(ed.getEmpDetailsTbl().getEmployeeId()!=ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()){
							long count = util.IsDoctorIdentifiedReferalPatient(ed.getTatId().toString());
							if(count>0){
								greenFlag = true;
							}else{
								greenFlag = false;
							}
						}else{
							greenFlag = false;
						}
					}
					row.add(new JsonPrimitive(greenFlag));
				}else{
					row.add(new JsonPrimitive(false));
				}
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(sdf2.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
                //visit type
				
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()));
					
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRecentOpdPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		String deptArr1	= "1282,1278,1010,1011,1012";
		Collection<PatientAccessTbl> list	=	new ArrayList<PatientAccessTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRecentOpdDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(PatientAccessTbl ed : list) {
				if(ed.getTurnAroundConsTbl()!=null){
					Integer departIdOfEncounter=0;
					if(ed.getTurnAroundConsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
						if(ed.getTurnAroundConsTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
							departIdOfEncounter	=	ed.getTurnAroundConsTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
						}
					}
					JsonArray row 	= 	new JsonArray();
					row.add(new JsonPrimitive(sdf1.format(ed.getTurnAroundConsTbl().getEpisodeDetailsTbl().getGeneratedDate())));	
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getTatId()));
					if(ed.getTurnAroundConsTbl().getTokenNo()!=null){
						row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getTokenNo()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Id
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
						row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					String patName = "";
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl()!=null){
						patName = ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null){
						patName = patName+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName();
					}
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null){
						patName = patName+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName();
					}
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null){
						patName = patName+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName();
					}
					row.add(new JsonPrimitive(patName));
					
					//Age
					if(ed.getTurnAroundConsTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getPatientDetailsTbl().getDob()!=null){
						String str = util.convertDatetoAge(sdf1.format(sdf.parse(ed.getTurnAroundConsTbl().getPatientDetailsTbl().getDob().toString())));
						if(deptArr1.contains(departIdOfEncounter.toString())){
							row.add(new JsonPrimitive(str));
						}else{
							String[] splited = str.split("\\s+");//Split the string by Spaces
							if(splited.length>=2){
								row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
							}else {
								row.add(new JsonPrimitive("0 yrs"));
							}
						}	
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gender
					if(ed.getTurnAroundConsTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && ed.getTurnAroundConsTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
						row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
					// Episode Action
					if(ed.getTurnAroundConsTbl().getAction() != null) {
						row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getAction()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getTurnAroundConsTbl().getStatus() != null) {
						row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Status
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus() != null) {
						row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchIpdPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<IPDWorkListVO> list	=	new ArrayList<IPDWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIpdDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(IPDWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getGeneratedDate()));
				row.add(new JsonPrimitive(ed.getPatientId()));
				String patName="";
				if(ed.getTitle()!=null && !ed.getTitle().equalsIgnoreCase("")){
					patName=ed.getTitle();
				}
				if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
					patName = patName+" "+ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
					if(patName.equalsIgnoreCase("")){
						patName=ed.getLastName();
					}else{
						patName=patName+" "+ed.getLastName();
					}
				}
				row.add(new JsonPrimitive(patName));
				row.add(new JsonPrimitive(ed.getDob()));
				row.add(new JsonPrimitive(ed.getGender()));
				row.add(new JsonPrimitive(ed.getNursinStationName()));
				row.add(new JsonPrimitive(ed.getRoomName()));
				row.add(new JsonPrimitive(ed.getBedName()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				String status=dao.getOtDetails(ed.getEpisodeId());
				if(status!=null && !status.equalsIgnoreCase("")){
					row.add(new JsonPrimitive(status));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(ed.getTatId()));
				row.add(new JsonPrimitive(ed.isDocFlag()));
				row.add(new JsonPrimitive(ed.isGreenFlag()));
				row.add(new JsonPrimitive(ed.getGeneratedDate()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRecentIpdPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<IPDWorkListVO> list	=	new ArrayList<IPDWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRecentIpdDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(IPDWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getGeneratedDate()));
				row.add(new JsonPrimitive(ed.getPatientId()));
				String patName="";
				if(ed.getTitle()!=null && !ed.getTitle().equalsIgnoreCase("")){
					patName=ed.getTitle();
				}
				if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
					patName = patName+" "+ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
					if(patName.equalsIgnoreCase("")){
						patName=ed.getLastName();
					}else{
						patName=patName+" "+ed.getLastName();
					}
				}
				row.add(new JsonPrimitive(patName));
				row.add(new JsonPrimitive(ed.getDob()));
				row.add(new JsonPrimitive(ed.getGender()));
				row.add(new JsonPrimitive(ed.getNursinStationName()));
				row.add(new JsonPrimitive(ed.getRoomName()));
				row.add(new JsonPrimitive(ed.getBedName()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				String status=dao.getOtDetails(ed.getEpisodeId());
				if(status!=null && !status.equalsIgnoreCase("")){
					row.add(new JsonPrimitive(status));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(ed.getTatId()));
				row.add(new JsonPrimitive(ed.getStatus()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchEmgPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<IPDWorkListVO> list	=	new ArrayList<IPDWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchEmgDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(IPDWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getGeneratedDate()));
				row.add(new JsonPrimitive(ed.getPatientId()));
				String patName="";
				if(ed.getTitle()!=null && !ed.getTitle().equalsIgnoreCase("")){
					patName = ed.getTitle();
				}
				if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
					patName = patName+" "+ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
					if(patName.equalsIgnoreCase("")){
						patName=ed.getLastName();
					}else{
						patName=patName+" "+ed.getLastName();
					}
				}
				row.add(new JsonPrimitive(patName));
				row.add(new JsonPrimitive(ed.getDob()));
				row.add(new JsonPrimitive(ed.getGender()));
				row.add(new JsonPrimitive(ed.getPriorityZone()));
				row.add(new JsonPrimitive(ed.getRoomName()));
				row.add(new JsonPrimitive(ed.getBedName()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getTatId()));
				row.add(new JsonPrimitive(ed.getTatStatus()));
				row.add(new JsonPrimitive(ed.isDocFlag()));
				row.add(new JsonPrimitive(ed.isGreenFlag()));
				row.add(new JsonPrimitive(ed.getGeneratedDate()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRecentEmgPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<IPDWorkListVO> list	=	new ArrayList<IPDWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRecentEmgDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(IPDWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getGeneratedDate()));
				row.add(new JsonPrimitive(ed.getPatientId()));
				String patName="";
				if(ed.getTitle()!=null && !ed.getTitle().equalsIgnoreCase("")){
					patName = ed.getTitle();
				}
				if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
					patName = patName+" "+ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
					if(patName.equalsIgnoreCase("")){
						patName=ed.getLastName();
					}else{
						patName=patName+" "+ed.getLastName();
					}
				}
				row.add(new JsonPrimitive(patName));
				row.add(new JsonPrimitive(ed.getDob()));
				row.add(new JsonPrimitive(ed.getGender()));
				row.add(new JsonPrimitive(ed.getPriorityZone()));
				row.add(new JsonPrimitive(ed.getRoomName()));
				row.add(new JsonPrimitive(ed.getBedName()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getTatId()));
				row.add(new JsonPrimitive(ed.getTatStatus()));
				row.add(new JsonPrimitive(ed.getStatus()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward praSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPRAWL(user,0,0, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(TurnAroundConsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getTatId()));
				if(ed.getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTokenNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				if(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getFirstName()+" "+ed.getEmpDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Action
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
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
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	public ActionForward praSearchUpdate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			int id = Integer.parseInt(request.getParameter("id"));
			
			String action = request.getParameter("value");
			TurnAroundConsTbl turn				=	(TurnAroundConsTbl)util.getObject("TurnAroundConsTbl","tatId","", id, 0);
			String message="";
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			if(action.equalsIgnoreCase("arrived")){
				message="Arrived";
				turn.setArrivedTat(resultdate);
			}else{
				message="Pending";
			}
			
			turn.setStatus(message);
			turn.setAction(action);
			
			util.update(turn);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(action);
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
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward paSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		SimpleDateFormat timeFr	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		int deptId=0;
		int docId=0;
		String patientId="";
		int medicalDisciplineId=0;
		if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")) {
			
			patientId	=		request.getParameter("patId");
		}
		if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equalsIgnoreCase("")){
			deptId=Integer.parseInt(request.getParameter("deptId"));
		}
		if(request.getParameter("docId")!=null && !request.getParameter("docId").equalsIgnoreCase("")){
			docId=Integer.parseInt(request.getParameter("docId"));
		}
		if(request.getParameter("medicalDisciplineId")!=null && !request.getParameter("medicalDisciplineId").equalsIgnoreCase("")){
			medicalDisciplineId=Integer.parseInt(request.getParameter("medicalDisciplineId"));
		}
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPRAWL1(user,deptId,docId,medicalDisciplineId,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,patientId);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(TurnAroundConsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getTatId()));//0
				if(ed.getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTokenNo()));//1
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id 2
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name 3
				if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null &&  ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc() +" "+ ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id4
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				// department desc 5
				if(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null && ed.getEmpDetailsTbl().getMiddleName()!=null){ //6
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ed.getEmpDetailsTbl().getFirstName()+" "+ed.getEmpDetailsTbl().getMiddleName() +" "+ed.getEmpDetailsTbl().getLastName()));
				}else if(ed.getEmpDetailsTbl()!=null ){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ed.getEmpDetailsTbl().getFirstName()+" "+ed.getEmpDetailsTbl().getLastName()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Action 7
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// 8
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Episode Status 9
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//appointment time 10
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl()!=null){
					String time	=	"";
					if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl().getFromTime()!=null){
						time	=	ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl().getFromTime() ;
					}
					
					row.add(new JsonPrimitive(time));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode generated time 11
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime()!=null){
					row.add(new JsonPrimitive(timeFr.format(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//visit type
				//added by kapil 12
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				row.add(new JsonPrimitive("")); //13
				row.add(new JsonPrimitive("")); //14
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){ //15
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDeptId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getEmployeeId())); //16
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMedicalDisciplineId()!=null){
					row.add(new JsonPrimitive(ed.getMedicalDisciplineId().getMedicalDisciplineId())); //17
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward paSearchUpdate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			int id = Integer.parseInt(request.getParameter("id"));
			String action = request.getParameter("value");
			String message="";
			String currentAction="";
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			TurnAroundConsTbl turn				=	(TurnAroundConsTbl)util.getObject("TurnAroundConsTbl","tatId","", id, 0);
			String previousAction = "";
			if(turn.getAction()!=null && !"".equals(turn.getAction())) {
				previousAction = turn.getAction();
			}
			if(action.equalsIgnoreCase("arrived")){
				message="Arrived";
				currentAction="Arrived";
				turn.setArrivedTat(resultdate);
			}else if(action.equalsIgnoreCase("preConsultation")){
				message="Record vitals and Allergies ";
				currentAction="Pre-consultation Evaluation";
				turn.setPreConsTat(resultdate);
			}else if(action.equalsIgnoreCase("inProgress")){
				message="Start Consultation ";
				currentAction="Consultation in progress";
				turn.setConsTat(resultdate);
				dao.confirmService(turn.getEpisodeServiceRenderedTbl().getServiceRenderedId());
			}else if(action.equalsIgnoreCase("checkOut")){
				message="Check Out";
				currentAction="Check out";
				turn.setCheckOutTat(resultdate);
				dao.confirmService(turn.getEpisodeServiceRenderedTbl().getServiceRenderedId());
			}else if(action.equalsIgnoreCase("pending")){
				currentAction="Pending";
				message="Pending";
			}else if(action.equalsIgnoreCase("crossReferral")){
				//currentAction=previousAction;
				if(previousAction.equalsIgnoreCase("preConsultation")) {
					message="Record vitals and Allergies ";
					currentAction="Pre-consultation Evaluation";
				}else if(previousAction.equalsIgnoreCase("Consultation in progress")) {
					message="Start Consultation ";
					currentAction="Consultation in progress";
				}else if(previousAction.equalsIgnoreCase("Pre-consultation Evaluation")) {
					message="Record vitals and Allergies ";
					currentAction="Pre-consultation Evaluation";
				}else {
					currentAction=previousAction;
					message=previousAction;
				}
			}
			turn.setStatus(message);
			turn.setAction(currentAction);
			util.update(turn);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print("success");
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
	
	
	public ActionForward reassignPractionar(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		//boolean flag;
		try{
			int id = Integer.parseInt(request.getParameter("id"));
			long docId = Long.parseLong(request.getParameter("value"));
			dao.updateDoctor(id,docId);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print("success");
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
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward confirmEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String episodeId	=	request.getParameter("episodeId");
			String remarks		=	request.getParameter("remarks");
			boolean flag		=	dao.closeEpisode(episodeId,remarks);
			if(flag){
				request.setAttribute("status","Confirmed Successfully");
			}else{
				request.setAttribute("status","Failed to Confirm");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward dwlClinicalRecord(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String episodeId = "";
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			ArrayList linksList				=	new ArrayList();	
			EpisodeDetailsTbl epBean		=	new EpisodeDetailsTbl();
			PatientDetailsTbl pd			=	new PatientDetailsTbl();
			EpisodeDetailsTbl epd 			=	null;
			java.util.Date resultdate 		=	new java.util.Date(System.currentTimeMillis());
			String patId=request.getParameter("patientId");
			String teleType=request.getParameter("teleType");
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			Integer userId = 0;
			if(request.getParameter("userId")!=null && !request.getParameter("userId").equals("")){
				userId = Integer.parseInt(request.getParameter("userId"));
			}
			if(teleType!=null && !teleType.equals("") && teleType.equals("tc")) {
				saveTeleConsultationDetails(patId,episodeId,userId,request);
			    sendMsgEmailToPatient(patId,episodeId);
			}
			ArrayList pvTbl=null;
			PatientVitalsTbl pvtbl1 =null;
			
			if(patId!=null && !patId.equals("")){
				//episodeId = request.getParameter("episodeId");
				Session session1  				=	HibernateUtil.getSessionFactory().openSession();
				String id = "";
				try{
					session1.beginTransaction(); 
				String qry						=	"select max(e.id) from  PatientVitalsTbl e where e.patientDetailsTbl.patientId='" +patId+"' and e.episodeDetailsTbl.episodeId='" +episodeId+"'"; 
				String val						=	  (String)session1.createQuery(qry) .uniqueResult();
				
				if(val!=null){
					id = val.toString();
				}
				session1.getTransaction().commit();
				}catch (Exception e) {	
					util.printStackTraceMessage(e);
					log.error(e);
					session1.getTransaction().rollback();
			    }finally{
					if(session1.isOpen()){session1.close();}
				}
				//if(id != null && !id.equals(""))
					//pvTbl=(ArrayList)util.getTableDetailsOrderBy("PatientVitalsTbl", "id", id, "id",0);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					String episode=request.getParameter("episodeId");
					pvTbl=(ArrayList)util.getTableDetailsOrderBy("PatientVitalsTbl", "episodeDetailsTbl.episodeId", episode, "id",0);
				}
				if(pvTbl!=null){
					Iterator itr = pvTbl.iterator();
					while(itr.hasNext()){
						PatientVitalsTbl pvtbl = (PatientVitalsTbl)itr.next();
						if(pvtbl!=null){
							pvtbl1= new PatientVitalsTbl();
							pvtbl1.setBmi(pvtbl.getBmi());
							pvtbl1.setBpDbp(pvtbl.getBpDbp());
							pvtbl1.setBpSbp(pvtbl.getBpSbp());
							pvtbl1.setHeartRate(pvtbl.getHeartRate());
							pvtbl1.setHeight(pvtbl.getHeight());
							pvtbl1.setPulseRate(pvtbl.getPulseRate());
							pvtbl1.setRespiratoryRate(pvtbl.getRespiratoryRate());
							pvtbl1.setSpo(pvtbl.getSpo());
							pvtbl1.setWeight(pvtbl.getWeight());
							pvtbl1.setTemperature(pvtbl.getTemperature());
							pvtbl1.setCbg(pvtbl.getCbg());//Added by srikar for vitals chart
							pvtbl1.setGeneratedTime(pvtbl.getGeneratedTime());
							//break;
						}
					}
				}
			}
			
			String category = util.getPatientPayerType(patId, episodeId);
			
			pd.setPatientId(request.getParameter("patientId"));
			epBean.setPatientDetailsTbl(pd);
			epBean.setEpisodeId(episodeId);
			epBean					=	dao.getEpisodeDetails(epBean);
			if(epBean!=null){
				if(epBean.getEpisodeType().equals("ipd") || epBean.getEpisodeType().equals("dac") || epBean.getEpisodeType().equals("emg")){
					String bedDetails = util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc", "masterRateTypeTbl.rateTypeDesc", "masterBedTbl.bedName", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
					if(bedDetails!=null && !bedDetails.equals("")){
						String[] splited = bedDetails.split(",");
						if(splited.length>=1 && splited[0]!=null ){
							epBean.setNursingStationName(splited[0].toString());
						}
						if(splited.length>=2 && splited[1]!=null ){
							epBean.setRoomName(splited[1].toString());
						}
						if(splited.length>=3 && splited[2]!=null ){
							epBean.setBedName(splited[2].toString());
						}
					}
				}
				//For IP and DayCare Patients only
				if(epBean.getEpisodeType()!=null && (epBean.getEpisodeType().equals("ipd") || epBean.getEpisodeType().equals("dac"))){
					String medDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
					if(medDisDate!=null && !medDisDate.equals("")){
						epBean.setMedDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate));
					}
					if(epBean.getStatus().equalsIgnoreCase("close")){
						String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "FinancialDischargeTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
						if(financeDisDate!=null && !financeDisDate.equals("")){
							epBean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
						}
					}
				}else if(epBean.getEpisodeType()!=null && epBean.getEpisodeType().equals("emg") && epBean.getStatus().equalsIgnoreCase("close")){
					String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedDateAndTime", "ErCheckoutTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
					if(financeDisDate!=null && !financeDisDate.equals("")){
						epBean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
					}
				}
				TurnAroundConsTbl turn=null;
				if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("") && !request.getParameter("tatId").equalsIgnoreCase("undefined")){
					epBean.setTatId(Integer.parseInt(request.getParameter("tatId")));
					turn=new TurnAroundConsTbl();
					turn=(TurnAroundConsTbl)util.getObject("TurnAroundConsTbl", "tatId", "", Integer.parseInt(request.getParameter("tatId")), 0);
					if(turn!=null){
						if(turn.getUserProfilesTbl()!=null){
							epBean.setTatSignOffUser(turn.getUserProfilesTbl());
						}
						if(turn.getSignOffTime()!=null){
							epBean.setTatSignOffTime(turn.getSignOffTime());
						}
					}
				}
				
				//For setting of recently access patients
				if(turn!=null){
					synchronized (this) {
						PatientAccessTbl pat	=	(PatientAccessTbl)util.getObjectWithTwoConditions("PatientAccessTbl", "turnAroundConsTbl.tatId", turn.getTatId().toString(), "userProfilesTbl.userId", user.getUserId().toString());
						if(pat!=null){
							pat.setGeneratedTime(resultdate);
							util.update(pat);
						}else{
							pat	=	new PatientAccessTbl();
							pat.setTurnAroundConsTbl(turn);
							pat.setUserProfilesTbl(user);
							pat.setGeneratedTime(resultdate);
							dao.save(pat);
						}
					}
				}
			}
			
			linksList				=	dao.getClinicalRecordLinks(user);
			request.setAttribute("linksList",linksList);
			request.setAttribute("episodeBean",epBean);
			request.setAttribute("patientCategory", category);
			request.setAttribute("PatientVitalsTbl",pvtbl1);
			request.setAttribute("patientId",pd.getPatientId());
		/*	if(user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
				String empId	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
				if(empId.equals("1086") || empId.equals("1106") || empId.equals("1039") ||  empId.equals("1107")){
					doctorsFlag	=	true;
				}
			}*/
			if(epd!=null && !epd.equals(""))
				request.setAttribute("ipdEpisodeStatus","open");
			else
				request.setAttribute("ipdEpisodeStatus","close");
			
		}catch(Exception e){
			log.error(e);
		}
		/*if(doctorsFlag){
			return mapping.findForward("dwlcrDoctor");
		}else{
			
		}*/
		return mapping.findForward("dwlcr");
	}
	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward dwlClinicalRecordForIPNWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String episodeId = "";
			EpisodeDAO edao			=	new EpisodeDAO();	
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			ArrayList linksList					=	new ArrayList();	
			EpisodeDetailsTbl epBean		=	new EpisodeDetailsTbl();
			PatientDetailsTbl pd			=	new PatientDetailsTbl();
			ArrayList pvTbl=null;
			PatientVitalsTbl pvtbl1 =null;
			pd.setPatientId(request.getParameter("patientId"));
			epBean.setPatientDetailsTbl(pd);
			String patId=request.getParameter("patientId");
			OutPatientToInPatientTransferTbl outPatientToInPatientTransferTbl=null;
			java.util.Date resultdate 		=	new java.util.Date(System.currentTimeMillis());
			if(patId!=null && !patId.equals("")){
				episodeId = request.getParameter("episodeId");

				Integer opVitalFlag= 0;
				// Added By anilkumar for fetch the IP Vitals...
				outPatientToInPatientTransferTbl = (OutPatientToInPatientTransferTbl)util.getObjectWithTwoConditions("OutPatientToInPatientTransferTbl", "ipVisitId", request.getParameter("episodeId"), "opVitalFlag", opVitalFlag.toString());
				if(outPatientToInPatientTransferTbl!=null) {
					pvTbl=(ArrayList)util.getTableDetailsOrderBy("PatientVitalsTbl", "episodeDetailsTbl.episodeId", outPatientToInPatientTransferTbl.getOpVisitId(), "id",0);
					//outPatientToInPatientTransferTbl.setOpVitalFlag((byte)1);
					//util.update(outPatientToInPatientTransferTbl);
				}else {
					pvTbl=(ArrayList)util.getTableDetailsOrderBy("PatientVitalsTbl", "episodeDetailsTbl.episodeId", episodeId, "id",0);	
				}
				Session session1  				=	HibernateUtil.getSessionFactory().openSession();
				String id = "";
				try{
					session1.beginTransaction(); 
				String qry						=	"select max(e.id) from  PatientVitalsTbl e where e.patientDetailsTbl.patientId='" +patId+"' and e.episodeDetailsTbl.episodeId='" +episodeId+"'"; 
				String val						=	  (String)session1.createQuery(qry) .uniqueResult();
				
				if(val!=null){
					id = val.toString();
				}
				session1.getTransaction().commit();
				}catch (Exception e) {	
					util.printStackTraceMessage(e);
					log.error(e);
					session1.getTransaction().rollback();
			    }finally{
					if(session1.isOpen()){session1.close();}
				}
				//if(id != null && !id.equals(""))
					//pvTbl=(ArrayList)util.getTableDetailsOrderBy("PatientVitalsTbl", "id", id, "id",0);

				if(pvTbl!=null){
					Iterator itr = pvTbl.iterator();
					while(itr.hasNext()){
						PatientVitalsTbl pvtbl = (PatientVitalsTbl)itr.next();
						if(pvtbl!=null){
							pvtbl1= new PatientVitalsTbl();
							pvtbl1.setBmi(pvtbl.getBmi());
							pvtbl1.setBpDbp(pvtbl.getBpDbp());
							pvtbl1.setBpSbp(pvtbl.getBpSbp());
							pvtbl1.setHeartRate(pvtbl.getHeartRate());
							pvtbl1.setHeight(pvtbl.getHeight());
							pvtbl1.setPulseRate(pvtbl.getPulseRate());
							pvtbl1.setRespiratoryRate(pvtbl.getRespiratoryRate());
							pvtbl1.setSpo(pvtbl.getSpo());
							pvtbl1.setWeight(pvtbl.getWeight());
							pvtbl1.setTemperature(pvtbl.getTemperature());
							pvtbl1.setCbg(pvtbl.getCbg());//Added by srikar for vitals chart
							//break;
						}
					}
				}
			}
			String category = util.getPatientPayerType(patId, episodeId);
			
			epBean.setEpisodeId(episodeId);
			epBean					=	dao.getEpisodeDetailsWithOutStatusCondition(epBean);
			if(epBean!=null){
				if(epBean.getEpisodeType().equals("ipd") || epBean.getEpisodeType().equals("dac") || epBean.getEpisodeType().equals("emg")){
					BookBedTbl book			=	edao.getBedDetailsWithPatIdEpId(request.getParameter("patientId"), request.getParameter("episodeId"),"");
					if(book!=null){
						epBean.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
						epBean.setRoomName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc());
						epBean.setBedName(book.getMasterBedTbl().getBedName());
						epBean.setMasterBedTbl(book.getMasterBedTbl());
						if(request.getParameter("criteria")!=null && request.getParameter("criteria").equals("ipwl")){
							synchronized (this) {
								PatientAccessTbl pat	=	(PatientAccessTbl)util.getObjectWithTwoConditions("PatientAccessTbl", "bookBedTbl.bookingId", book.getBookingId(), "userProfilesTbl.userId", user.getUserId().toString());
								if(pat!=null){
									pat.setGeneratedTime(resultdate);
									util.update(pat);
								}else{
									pat	=	new PatientAccessTbl();
									pat.setBookBedTbl(book);
									pat.setUserProfilesTbl(user);
									pat.setGeneratedTime(resultdate);
									dao.save(pat);
								}
							}
						}
					}
				}
				//For IP and DayCare Patients only
				if(epBean.getEpisodeType()!=null && (epBean.getEpisodeType().equals("ipd") || epBean.getEpisodeType().equals("dac"))){
					String medDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
					if(medDisDate!=null && !medDisDate.equals("")){
						epBean.setMedDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate));
					}
					
					if(category.equalsIgnoreCase("CASH") && epBean.getStatus().equalsIgnoreCase("close")){
						String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "FinancialDischargeTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
						if(financeDisDate!=null && !financeDisDate.equals("")){
							epBean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
						}
					}else if(!category.equalsIgnoreCase("CASH")){
						if(medDisDate!=null && !medDisDate.equals("")){
							epBean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate));
						}
					}
				}else if(epBean.getEpisodeType()!=null && epBean.getEpisodeType().equals("emg") && epBean.getStatus().equalsIgnoreCase("close")){
					String financeDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedDateAndTime", "ErCheckoutTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
					if(financeDisDate!=null && !financeDisDate.equals("")){
						epBean.setFinanceDischargeDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(financeDisDate));
					}
				}
				TurnAroundConsTbl turn=null;
				
				if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("") && !request.getParameter("tatId").equalsIgnoreCase("undefined")){
					epBean.setTatId(Integer.parseInt(request.getParameter("tatId")));
					turn=new TurnAroundConsTbl();
					turn=(TurnAroundConsTbl)util.getObject("TurnAroundConsTbl", "tatId", "", Integer.parseInt(request.getParameter("tatId")), 0);
					if(turn!=null){
						if(turn.getUserProfilesTbl()!=null){
							epBean.setTatSignOffUser(turn.getUserProfilesTbl());
						}
						if(turn.getSignOffTime()!=null){
							epBean.setTatSignOffTime(turn.getSignOffTime());
						}
					}
				}
				
				if(request.getParameter("encounterStatus")!=null && !request.getParameter("encounterStatus").equals("")){
					request.setAttribute("encounterStatus",request.getParameter("encounterStatus"));
				}else{
					if(turn!=null){
						synchronized (this) {
							PatientAccessTbl pat	=	(PatientAccessTbl)util.getObjectWithTwoConditions("PatientAccessTbl", "turnAroundConsTbl.tatId", turn.getTatId().toString(), "userProfilesTbl.userId", user.getUserId().toString());
							if(pat!=null){
								pat.setGeneratedTime(resultdate);
								util.update(pat);
							}else{
								pat	=	new PatientAccessTbl();
								pat.setTurnAroundConsTbl(turn);
								pat.setUserProfilesTbl(user);
								pat.setGeneratedTime(resultdate);
								dao.save(pat);
							}
						}
					}
				}
			}
			linksList				=	dao.getClinicalRecordLinks(user);
			request.setAttribute("linksList",linksList);
			request.setAttribute("episodeBean",epBean);
			request.setAttribute("patientCategory", category);
			request.setAttribute("PatientVitalsTbl",pvtbl1);
			request.setAttribute("patientId",pd.getPatientId());
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("dwlcr");
	}
	
	
	public ActionForward clinicalRecordImages(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			EpisodeDAO edao			=	new EpisodeDAO();	
			EpisodeDetailsTbl epBean		=	new EpisodeDetailsTbl();
			PatientDetailsTbl pd			=	new PatientDetailsTbl();
			pd.setPatientId(request.getParameter("patientId"));
			epBean.setPatientDetailsTbl(pd);
			epBean.setEpisodeId(request.getParameter("episodeId"));
			epBean					=	dao.getEpisodeDetails(epBean);
			if(epBean!=null){
				BookBedTbl book			=	edao.getBedDetailsWithPatIdEpId(request.getParameter("patientId"), request.getParameter("episodeId"),"");
				if(book!=null){
					epBean.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
					epBean.setRoomName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc());
					epBean.setBedName(book.getMasterBedTbl().getBedName());
				}
				MedicalDischargeDetailsTbl med=(MedicalDischargeDetailsTbl)util.getObjectWithTwoConditions("MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", request.getParameter("episodeId"), "cancelFlag", "0");
				if(med!=null){
					if(med.getGeneratedDate()!=null){
						epBean.setMedDischargeDate(med.getGeneratedDate());
					}
				}
				request.setAttribute("episodeBean",epBean);
			}
			request.setAttribute("patientId",pd.getPatientId());
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("uploadImages");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchForAdmin(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchForAdmin(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			Iterator al = list.iterator();
			while(al.hasNext()){
				JsonArray row 	= 	new JsonArray();
				//patient Id
				Object[] bean = (Object[])al.next();
				if(bean[0]!= null && bean[0]!=""){
					row.add(new JsonPrimitive(bean[0].toString()));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				String name="";
				if(bean[1]!= null && bean[1]!=""){
					name=bean[1].toString();
				}
				if(bean[5]!= null && bean[5]!="") {
					name=name +" "+bean[5].toString();
				}
				if(bean[6]!= null && bean[6]!="") {
					name=name +" "+bean[6].toString();
				}
				if(name!=null && !name.equals("")){
					row.add(new JsonPrimitive(name));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[2]!= null && bean[2]!=""){
					row.add(new JsonPrimitive(bean[2].toString()));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[3]!= null && bean[3]!=""){
					row.add(new JsonPrimitive(bean[3].toString()));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				if(bean[4]!= null && bean[4]!=""){
					row.add(new JsonPrimitive(bean[4].toString()));	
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchForRegistration(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<PatientDetailsTbl> list	=	new ArrayList<PatientDetailsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchForRegistration(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(PatientDetailsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(ed!=null && ed.getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed!= null && ed.getFirstName()!=null && !ed.getFirstName().equals("") && ed.getMiddleName() != null && !ed.getMiddleName().equals("") && ed.getLastName() != null && !ed.getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getFirstName()+" "+ed.getMiddleName()+" "+ed.getLastName()));
				} else if(ed != null && ed.getFirstName()!=null && !ed.getFirstName().equals("") && ed.getMiddleName() != null && !ed.getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getFirstName()+" "+ed.getMiddleName()));
				} else if(ed != null && ed. getFirstName()!=null &&  !ed.getFirstName().equals("") && ed.getLastName() != null && !ed. getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getFirstName()+" "+ed.getLastName()));
				} else if(ed != null && ed.getMiddleName()!=null && !ed.getMiddleName().equals("") && ed.getLastName() != null && !ed. getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getMiddleName()+" "+ed.getLastName()));
				} else if(ed != null && ed.getFirstName()!=null && !ed.getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getFirstName()));
				} else if(ed != null && ed.getMiddleName()!=null && !ed.getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getMiddleName()));
				} else if(ed != null && ed.getLastName()!=null && !ed.getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getMasterPatientcategoryTbl() != null) {
					row.add(new JsonPrimitive(ed.getMasterPatientcategoryTbl().getPatientCategoryDesc()));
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
	public ActionForward secondaryTriage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			SecTriageDtlsErTbl secList = null;
			if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
				secList	=	(SecTriageDtlsErTbl) util.getObjectWithTwoConditions("SecTriageDtlsErTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeDetailsTbl.episodeId", request.getParameter("episodeId"));
				if(secList!=null){
					request.setAttribute("formBean", secList);
					request.setAttribute("buttonText", "close");
				}else{
					BookBedTbl	bed	=	null;
					bed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeDetailsTbl.episodeId", request.getParameter("episodeId"));
					request.setAttribute("bedBean", bed);
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("sndTriage");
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
	public ActionForward erCheckOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			EpisodeDetailsTbl epBean = new EpisodeDetailsTbl();
			PatientDetailsTbl pd = new PatientDetailsTbl();
			pd.setPatientId(request.getParameter("patientId"));
			epBean.setPatientDetailsTbl(pd);
			epBean.setEpisodeId(request.getParameter("episodeId"));
			epBean = dao.getEpisodeDetailsWithOutStatusCondition(epBean);
			request.setAttribute("episodeBean",epBean);
			request.setAttribute("patientId",pd.getPatientId());
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("erChkOut");
	}
	
	
	
	public ActionForward getDashboardReferralValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			JsonArray countArr			=	new JsonArray();
			JsonArray finalArray 		= 	new JsonArray();
			JsonObject object			= 	new JsonObject();
			long opRefCount				= 	dao.getOPReferralEpisodeCount();
			long ipRefCount				= 	dao.getIPReferralEpisodeCount();
			/*opRefCount = 0L;
			ipRefCount = 1L;*/
			countArr.add(new JsonPrimitive(opRefCount));
			countArr.add(new JsonPrimitive(ipRefCount));
			object.add("count", countArr);
			finalArray.add(object);
			response.setContentType("text/html");
			response.getWriter().print("{\"Dashboard\":"+finalArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (Exception e) {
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
	public ActionForward checkSndryTriageStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			SecTriageDtlsErTbl secList = null;
			if(request.getParameter("id")!=null && request.getParameter("value")!=null && !request.getParameter("id").equals("") && !request.getParameter("value").equals("")){
				secList	=	(SecTriageDtlsErTbl) util.getObjectWithTwoConditions("SecTriageDtlsErTbl", "patientDetailsTbl.patientId", request.getParameter("id"), "episodeDetailsTbl.episodeId", request.getParameter("value"));
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(secList!=null){
				response.getWriter().print("success");
			}else{
				response.getWriter().print("failure");
			}
			if(!response.isCommitted()) {
				return mapping.findForward("dwlcr");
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
	public ActionForward checkPatientChartStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String patientId="";
			String episodeId="";
			ArrayList list = null;
			if(request.getParameter("id")!=null && request.getParameter("value")!=null && !request.getParameter("id").equals("") && !request.getParameter("value").equals("")){
				patientId = request.getParameter("id");
				episodeId = request.getParameter("value");
				list = dao.checkConsultingService(patientId, episodeId);
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(list!=null && list.size()>0){
				response.getWriter().print("success");
			}else{
				response.getWriter().print("failure");
			}
			if(!response.isCommitted()) {
				return mapping.findForward("erChkOut");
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
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward futureAppointmentSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		int deptId=0;
		int docId=0;
		String fromDate1		=	"";
		String toDate1			=	"";
		Date fromDate			=	null;
		Date toDate				=	null;
		String  patientId		=   "";
		 Pattern pattern = Pattern.compile("([a-zA-Z]+)(\\d+)");
		 String stringPart     =   "";
		
		if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equalsIgnoreCase("")){
			deptId=Integer.parseInt(request.getParameter("deptId"));
		}
		if(request.getParameter("docId")!=null && !request.getParameter("docId").equalsIgnoreCase("")){
			docId=Integer.parseInt(request.getParameter("docId"));
		}else if(request.getParameter("purpose")==null ){
			if(user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()==1086 || user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()==1106 ){//Doctor or DoctorCumSurgeon
				docId = user.getEmpDetailsTbl().getEmployeeId().intValue();
			}else{
				docId = user.getEmpDetailsTbl().getEmployeeId().intValue();
			 }
		}
		if(request.getParameter("fromDate")!=null){
    		fromDate1		=	request.getParameter("fromDate");
    	}
    	if(request.getParameter("toDate")!=null){
    		toDate1			=	request.getParameter("toDate");
    	}
    	if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchFutureAppointment(fromDate,toDate,deptId,docId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					//shedulingId
					if(ed.length>0&& ed[0]!=null){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));	
					}
					//patient Id
					if(ed.length>1&& ed[1]!=null){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else if(ed.length>1&& ed[1]!=null){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else {
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(ed.length>2&& ed[2]!=null){
						patientId =ed[1].toString(); 
						PatientDetailsTbl PatientDetailsTbl =new PatientDetailsTbl();
						PatientDetailsTbl		=	(PatientDetailsTbl) util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0);
						if(PatientDetailsTbl!=null && PatientDetailsTbl.getPatientId()!=null && !PatientDetailsTbl.getPatientId(). equals("") ) {  //equals("")
						  row.add(new JsonPrimitive(ed[2].toString()));
						}else {
							row.add(new JsonPrimitive(ed[2].toString()));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Mobile
					if(ed.length>3&& ed[3]!=null){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else if(ed[3]!=null){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//ShedulingDate
					if(ed.length>4&& ed[4]!=null){
						row.add(new JsonPrimitive(util.convertDateFormat((Date)ed[4])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//FromTime
					if(ed.length>5&& ed[5]!=null){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//To time
					if(ed.length>6&& ed[6]!=null){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//docName
					if(ed.length>7&& ed[7]!=null){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//Department
					if(ed.length>8&& ed[8]!=null && !ed[8].toString().equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}	
					//Generated Date
					if(ed.length>9&& ed[9]!=null && !ed[9].toString().equals("")){
						row.add(new JsonPrimitive(sdf2.format((Date)ed[9])));
					}else{
						row.add(new JsonPrimitive(""));
					}	
					//Gen By
					if(ed.length>10&& ed[10]!=null && !ed[10].toString().equals("")){
						row.add(new JsonPrimitive(ed[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Print
					row.add(new JsonPrimitive(""));
					patientId =ed[1].toString(); 
					if(patientId!=null) {
					Matcher matcher = pattern.matcher(patientId);
					  if (matcher.matches()) {
					 stringPart = matcher.group(1);
					}
				}
		           row.add(new JsonPrimitive(stringPart));
		           stringPart="";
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
	public ActionForward getRadiologyResult(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		RadiologyPatientResultTbl radiology = null;
		String patientId = "";
		String episodeId = "";
		String patResId = "" ;
		try{
			if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
				patientId = request.getParameter("patientId");
				episodeId = request.getParameter("episodeId");//patientResultId
				patResId = request.getParameter("id");
				radiology = (RadiologyPatientResultTbl)util.getObjectWithTwoConditions("RadiologyPatientResultTbl", "patientResultId",patResId,"patientDetailsTbl.patientId",patientId);
				if(radiology!=null){
					request.setAttribute("patientId",patientId);
					request.setAttribute("episodeId",episodeId);
					if(radiology.getFinalRadResult()!=null){
						request.setAttribute("result", radiology.getFinalRadResult().replaceAll("[\n]", "<br/>"));
					}else{
						request.setAttribute("result", "");
					}
					
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("radiology");
	}
	public ActionForward getCardiologyResult(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getCardiologyResult Method :-----");
		//CardiologyResultTbl cardiology = null;
		CardiologyPatientResultTbl cardiology = null;
		String patientId = "";
		String episodeId = "";
		String cardId = "";
		try{
			if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
				patientId = request.getParameter("patientId");
				episodeId = request.getParameter("episodeId");
				//servId = request.getParameter("servId");
				cardId = request.getParameter("cardId");
				cardiology = (CardiologyPatientResultTbl)util.getObjectWithTwoConditions("CardiologyPatientResultTbl", "patientResultId",cardId, "", "");
				if(cardiology!=null){
					request.setAttribute("patientId",patientId);
					request.setAttribute("episodeId",episodeId);
					if(cardiology.getFinalRadResult()!=null)
					request.setAttribute("result", cardiology.getFinalRadResult());
					else
						request.setAttribute("result", "");
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("cardiology");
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
	// *** Modified by Sunayana Mehar***
	public ActionForward getLabTemplateResult(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		LabResultMcTbl labresult = null;
		ArrayList<LabOrganResultTbl> labOrganList = null;
		String resultId = "";
		try{
			if(request.getParameter("resultId")!=null  && !request.getParameter("resultId").equals("")){
				resultId = request.getParameter("resultId");
				labresult = (LabResultMcTbl)util.getObjectWithTwoConditions("LabResultMcTbl", "resultId",resultId, "", "");
				if(labresult!=null){
					request.setAttribute("result", labresult.getManualResult());
					if(labresult.getMicrocheck()!=null && labresult.getMicrocheck()==1){
						labOrganList = util.tableDetails("LabOrganResultTbl", "labResultMcTbl.resultId", resultId);
						request.setAttribute("labOrganList", labOrganList);
					}
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("labResultTemplate");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 * author Govindaraju V
	 */
	public ActionForward getLabDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			int pendingTotal 				=	0;
			int resTotal 					=	0;
			int authoTotal 					=	0;
			int ackTotal					=	0;
			JsonArray authCount				=	new JsonArray();
			JsonArray resCount				=	new JsonArray();
			JsonArray ackCount				=	new JsonArray();
			JsonArray pendingCount			=	new JsonArray();
			JsonArray authConsultingDr		=	new JsonArray();
			JsonArray resConsultingDr		=	new JsonArray();
			JsonArray ackConsultingDr		=	new JsonArray();
			JsonArray pendingConsultingDr	=	new JsonArray();
			JsonArray epType				=	new JsonArray();
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			ArrayList<Object[]> authoList 	=	 (ArrayList<Object[]>)session.createQuery(" select   r.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc, count(distinct r.episodeServiceRenderedTbl.serviceRenderedId) from LabResultMcTbl r where  r.authorization=1  and  "+util.getDateFunction()+"(r.generatedDate) = :currServerDate and  reVerification=0 group by r.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc  " ).setDate("currServerDate", new Date(System.currentTimeMillis())).list();
			if(authoList	!=	null && authoList.size()>0){
				Iterator<Object[]> authoIt 	= 	authoList.iterator();
				while(authoIt.hasNext()){
					Object[] obj 	= 	(Object[])authoIt.next();
					if(obj!=null && obj.length>0){
						authoTotal 	= 	authoTotal+Integer.parseInt(obj[1].toString());
						authConsultingDr.add(new JsonPrimitive(obj[0].toString()));
						authCount.add(new JsonPrimitive(Integer.parseInt(obj[1].toString())));
					}
				}
			}
			ArrayList<Object[]> resultList = (ArrayList<Object[]>)session.createQuery("select   r.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc, count(distinct r.episodeServiceRenderedTbl.serviceRenderedId) from LabResultMcTbl r where  r.authorization=0 and r.deAuthorization=0   and  "+util.getDateFunction()+"(r.generatedDate) =:currServerDate and  reVerification=0 group by r.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc  " ).setDate("currServerDate", new Date(System.currentTimeMillis())).list();
			if(resultList!=null && resultList.size()>0){
				Iterator<Object[]> resultIt 	= 	resultList.iterator();
				while(resultIt.hasNext()){
					Object[] obj 	= 	(Object[])resultIt.next();
					if(obj!=null && obj.length>0){
						resTotal 	= 	resTotal+Integer.parseInt(obj[1].toString());
						resConsultingDr.add(new JsonPrimitive(obj[0].toString()));
						resCount.add(new JsonPrimitive(Integer.parseInt(obj[1].toString())));
					}
				}
			}
			ArrayList<Object[]> acklist =(ArrayList<Object[]>)session.createQuery("select s.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc, count(distinct s.episodeServiceRenderedTbl.serviceRenderedId) from LabSampleMcTbl s where  s.isAcknowledged=1 and s.episodeServiceRenderedTbl.serviceRenderedId not in (select r.episodeServiceRenderedTbl.serviceRenderedId from LabResultMcTbl r where "+util.getDateFunction()+"r.generatedDate = :subCurrServerDate )   and  "+util.getDateFunction()+"(s.dateOfCollection) = :currServerDate  group by s.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc  " )
					.setDate("subCurrServerDate", new Date(System.currentTimeMillis()))
					.setDate("currServerDate", new Date(System.currentTimeMillis())).list();
			if(acklist!=null && acklist.size()>0){
				Iterator<Object[]> ackIt 	= 	acklist.iterator();
				while(ackIt.hasNext()){
					Object[] obj 	= 	(Object[])ackIt.next();
					if(obj!=null && obj.length>0){
						ackTotal 	= 	ackTotal+Integer.parseInt(obj[1].toString());
						ackConsultingDr.add(new JsonPrimitive(obj[0].toString()));
						ackCount.add(new JsonPrimitive(Integer.parseInt(obj[1].toString())));
					}
				}
			}
			ArrayList<Object[]> pendinglist =(ArrayList<Object[]>)session.createQuery("select s.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc, count(distinct s.episodeServiceRenderedTbl.serviceRenderedId) from LabSampleMcTbl s where  s.isAcknowledged=0 and s.episodeServiceRenderedTbl.serviceRenderedId not in (select r.episodeServiceRenderedTbl.serviceRenderedId from LabResultMcTbl r where "+util.getDateFunction()+"r.generatedDate = :subCurrServerDate )   and  "+util.getDateFunction()+"(s.dateOfCollection) = :currServerDate  group by s.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc  " )
					.setDate("subCurrServerDate", new Date(System.currentTimeMillis()))
					.setDate("currServerDate", new Date(System.currentTimeMillis())).list();
			if(pendinglist!=null && pendinglist.size()>0){
				Iterator<Object[]> pendingIt 	= 	pendinglist.iterator();
				while(pendingIt.hasNext()){
					Object[] obj 	= 	(Object[])pendingIt.next();
					if(obj!=null && obj.length>0){
						pendingTotal 	= 	pendingTotal+Integer.parseInt(obj[1].toString());
						pendingConsultingDr.add(new JsonPrimitive(obj[0].toString()));
						pendingCount.add(new JsonPrimitive(Integer.parseInt(obj[1].toString())));
					}
				}
			}
			
			session.getTransaction().commit();
			JsonArray finalArray 						= 	new JsonArray();
			JsonObject object						= 	new JsonObject();
			object.addProperty("authoTotal", authoTotal);
			object.addProperty("resTotal", resTotal);
			object.addProperty("pendingTotal", pendingTotal);
			object.addProperty("ackTotal", ackTotal);
			
			object.add("authCount", authCount);
			object.add("resCount", resCount);
			object.add("ackCount", ackCount);
			object.add("pendingCount", pendingCount);
			
			object.add("authConsultingDr", authConsultingDr);
			object.add("resConsultingDr", resConsultingDr);
			object.add("ackConsultingDr", ackConsultingDr);
			object.add("pendingConsultingDr", pendingConsultingDr);
			
			object.add("episodeType", epType);
			finalArray.add(object);
			response.setContentType("text/html");
			response.getWriter().print("{\"Dashboard\":"+finalArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (Exception e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 * author Govindaraju V
	 */
	public ActionForward searchOrderList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOrderList(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(EpisodeServiceRenderedTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null &&  !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
				if(ed.getMsMatServiceHeaderSpTbl() != null) {
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDepartmentTbl() != null) {
					row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDepartmentDesc()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward getDashboardValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			int opTotal 			=	0;
			int ipTotal 			=	0;
			int dacTotal 			=	0;
			int emTotal 			=	0;
			int hlckTotal 			=	0;
			int procTotal 			=	0;
			int diagTotal 			=	0;
			JsonArray opCount			=	new JsonArray();
			JsonArray ipCount			=	new JsonArray();
			JsonArray dacCount			=	new JsonArray();
			JsonArray emCount			=	new JsonArray();
			JsonArray hlckCount			=	new JsonArray();
			JsonArray procCount			=	new JsonArray();
			JsonArray diagCount			=	new JsonArray();
			JsonArray opConsultingDr			=	new JsonArray();
			JsonArray ipConsultingDr			=	new JsonArray();
			JsonArray dacConsultingDr			=	new JsonArray();
			JsonArray emConsultingDr			=	new JsonArray();
			JsonArray hlckConsultingDr			=	new JsonArray();
			JsonArray procConsultingDr			=	new JsonArray();
			JsonArray diagConsultingDr			=	new JsonArray();
			JsonArray epType			=	new JsonArray();
			String episodeType		=	"";
			ArrayList dbList	= 	dao.getDashBoardValues();
			Iterator itr 		= 	dbList.iterator();
			while(itr.hasNext()) {
				Object[] obj 	= 	(Object[])itr.next();
				if(obj[0]!=null){
					episodeType 	= 	obj[0].toString();
					epType.add(new JsonPrimitive(obj[0].toString()));
					
					if(episodeType.equals("opd")) {
						if(obj[1]!=null){
							opConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						opCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						opTotal 	= 	opTotal+Integer.parseInt(obj[2].toString());
					} else if(episodeType.equals("ipd")) {
						if(obj[1]!=null){
							ipConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						ipCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						ipTotal 	= 	ipTotal+Integer.parseInt(obj[2].toString());
					} else if(episodeType.equals("emg")) {
						if(obj[1]!=null){
							emConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						emCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						emTotal 	= 	emTotal+Integer.parseInt(obj[2].toString());
					} else if(episodeType.equals("dac")) {
						if(obj[1]!=null){
							dacConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						dacCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						dacTotal 	= 	dacTotal+Integer.parseInt(obj[2].toString());
					} else if(episodeType.equals("hlck")) {
						if(obj[1]!=null){
							hlckConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						hlckCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						hlckTotal 	= 	hlckTotal+Integer.parseInt(obj[2].toString());
					} else if(episodeType.equals("proc")) {
						if(obj[1]!=null){
							procConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						procCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						procTotal 	= 	procTotal+Integer.parseInt(obj[2].toString());
					} else if(episodeType.equals("diag")) {
						if(obj[1]!=null){
							diagConsultingDr.add(new JsonPrimitive(obj[1].toString()));
						}
						diagCount.add(new JsonPrimitive(Integer.parseInt(obj[2].toString())));
						diagTotal 	= 	diagTotal+Integer.parseInt(obj[2].toString());
					}
				}
				
			}
			JsonArray finalArray 	= 	new JsonArray();
			JsonObject object		= 	new JsonObject();
			object.addProperty("opTotal", opTotal);
			object.addProperty("ipTotal", ipTotal);
			object.addProperty("dacTotal", dacTotal);
			object.addProperty("emTotal", emTotal);
			object.addProperty("hlckTotal", hlckTotal);
			object.addProperty("procTotal", procTotal);
			object.addProperty("diagTotal", diagTotal);
			object.add("opCount", opCount);
			object.add("ipCount", ipCount);
			object.add("dacCount", dacCount);
			object.add("emCount", emCount);
			object.add("hlckCount", hlckCount);
			object.add("procCount", procCount);
			object.add("diagCount", diagCount);
			object.add("opConsultingDr", opConsultingDr);
			object.add("ipConsultingDr", ipConsultingDr);
			object.add("dacConsultingDr", dacConsultingDr);
			object.add("emConsultingDr", emConsultingDr);
			object.add("hlckConsultingDr", hlckConsultingDr);
			object.add("procConsultingDr", procConsultingDr);
			object.add("diagConsultingDr", diagConsultingDr);
			object.add("episodeType", epType);
			finalArray.add(object);
			response.setContentType("text/html");
			response.getWriter().print("{\"Dashboard\":"+finalArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (Exception e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	//added from Biach by venky
	public ActionForward getCeoDashboardValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1				=	"";
		String toDate1					=	"";
		Date fromDate					=	null;
		Date toDate						=	null;
		try {
			if(request.getParameter("fromDate")!=null){
				fromDate1		=	request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null){
				toDate1			=	request.getParameter("toDate");
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			// registrations
			double CashTotal 				=	0.0;
			double ArsTotal 				=	0.0;
			double EhsTotal 				=	0.0;
			double OtherCreditsTotal 		=	0.0;
			double ForiegnTotal 			=	0.0;
			// adminissions
			double ipCashTotal 				=	0.0;
			double ipArsTotal 				=	0.0;
			double ipEhsTotal 				=	0.0;
			double ipOtherCreditsTotal 		=	0.0;
			double ipForiegnTotal 			=	0.0;
			// discrages
			double disCashTotal 			=	0.0;
			double disArsTotal 				=	0.0;
			double disEhsTotal 				=	0.0;
			double disOtherCreditsTotal		=	0.0;
			double disForiegnTotal 			=	0.0;
			// bedoccupancy
			double bedCashTotal 			=	0.0;
			double bedArsTotal 				=	0.0;
			double bedEhsTotal 				=	0.0;
			double bedOtherCreditsTotal 	=	0.0;
			double bedForiegnTotal 			=	0.0;
			// op collections
			double opcCashTotal				=	0.0;
			double opcArsTotal 				=	0.0;
			double opcEhsTotal 				=	0.0;
			double opcOtherCreditsTotal 	=	0.0;
			double opcForiegnTotal 			=	0.0;
			//ip collections
			double ipcCashTotal				=	0.0;
			double ipcArsTotal 				=	0.0;
			double ipcEhsTotal 				=	0.0;
			double ipcOtherCreditsTotal	 	=	0.0;
			double ipcForiegnTotal 			=	0.0;
			// pharmcay total
			double phCashTotal				=	0.0;
			double phArsTotal 				=	0.0;
			double phEhsTotal 				=	0.0;
			double phOtherCreditsTotal 		= 	0.0;
			double phForiegnTotal 			=	0.0;
			
			// all totals
			double RegTotal					=	0.0;
			double IPTotal					=	0.0;
			double disTotal					=	0.0;
			double BedTotal					=	0.0;
			// collections total
			double OpdTotal					=	0.0;
			double IpdTotal					=	0.0;
			double PhrmacyTotal				=	0.0;
			double SurgeryTotal             =   0.0;
			double DischargeTotal           =   0.0;
			double RegistrationTotal        =   0.0;
			
			
			JsonArray CashCount				=	new JsonArray();
			JsonArray ArsCount				=	new JsonArray();
			JsonArray EhsCount				=	new JsonArray();
			JsonArray OtherCreditsCount		=	new JsonArray();
			JsonArray ForiegnCount			=	new JsonArray();
			JsonArray disCashCount			=	new JsonArray();
			JsonArray disArsCount			=	new JsonArray();
			JsonArray disEhsCount			=	new JsonArray();
			JsonArray disOtherCreditsCount	=	new JsonArray();
			JsonArray disForiegnCount		=	new JsonArray();
			JsonArray bedCashCount			=	new JsonArray();
			JsonArray bedArsCount			=	new JsonArray();
			JsonArray bedEhsCount			=	new JsonArray();
			JsonArray bedOtherCreditsCount	=	new JsonArray();
			JsonArray bedForiegnCount		=	new JsonArray();
			JsonArray opcCashCount			=	new JsonArray();
			JsonArray opcArsCount			=	new JsonArray();
			JsonArray opcEhsCount			=	new JsonArray();
			JsonArray opcOtherCreditsCount	=	new JsonArray();
			JsonArray opcForiegnCount		=	new JsonArray();
			JsonArray ipCashCount			=	new JsonArray();
			JsonArray ipArsCount			=	new JsonArray();
			JsonArray ipEhsCount			=	new JsonArray();
			JsonArray ipOtherCreditsCount	=	new JsonArray();
			JsonArray ipForiegnCount		=	new JsonArray();
			
			JsonArray ipcCashCount			=	new JsonArray();
			JsonArray ipcArsCount			=	new JsonArray();
			JsonArray ipcEhsCount			=	new JsonArray();
			JsonArray ipcOtherCreditsCount	=	new JsonArray();
			JsonArray ipcForiegnCount		=	new JsonArray();
			
			JsonArray phCashCount			=	new JsonArray();
			JsonArray phArsCount			=	new JsonArray();
			JsonArray phEhsCount			=	new JsonArray();
			JsonArray phOtherCreditsCount	=	new JsonArray();
			JsonArray phForiegnCount		=	new JsonArray();
			
			JsonArray patType				=	new JsonArray();
			String patCatType				=	"";
			JsonArray patType1				=	new JsonArray();
			String patCatType1				=	"";
			JsonArray patType2				=	new JsonArray();
			String patCatType2				=	"";
			JsonArray patType3				=	new JsonArray();
			String patCatType3				=	"";
			JsonArray patType4				=	new JsonArray();
			String patCatType4				=	"";
			JsonArray patType5				=	new JsonArray();
			String patCatType5				=	"";
			JsonArray patType6				=	new JsonArray();
			String patCatType6				=	"";
			
			ArrayList dbList				= 	dao.getCeoDashBoardValues();
			ArrayList dbList1				= 	dao.getIpCeoDashBoardValues();
			ArrayList dbList2				= 	dao.getdisCeoDashBoardValues();
			ArrayList dbList3				= 	dao.getbedCeoDashBoardValues();
			ArrayList dbList4				=	dao.getOpcCeoDashBoardValues();
			ArrayList dbList5				=	dao.getIpcCeoDashBoardValues();
			ArrayList dbList6				=	dao.getPharmacyCeoDashBoardValues();
			
			boolean flagCheckForCurrentDate =   true;
			ArrayList<Object[]> dbList7		=	new ArrayList<Object[]>();
			long dateDiff    				=   0l;
			if(fromDate!=null){
				dateDiff                    =  ExpiryDateCheck.dateDifferenceWithOrderDate(fromDate, new Date(System.currentTimeMillis()));
			}
			if(dateDiff>0){
				 dbList7		            =	dao.getMonthlyCeoDashBoardValues(fromDate,toDate);
			}
			long dateDiff1      = 0l;
			if(toDate!=null){
				dateDiff1                    =  ExpiryDateCheck.dateDifferenceWithOrderDate(toDate, new Date(System.currentTimeMillis()));
			}
			if(dateDiff1>0){
				flagCheckForCurrentDate 	= false;
			}
		
			if(flagCheckForCurrentDate){
				
				Iterator itr 					= 	dbList.iterator();
				Iterator itr1 					= 	dbList1.iterator();
				Iterator itr2 					= 	dbList2.iterator();
				Iterator itr3 					= 	dbList3.iterator();
				Iterator itr4					=	dbList4.iterator();
				Iterator itr5					=	dbList5.iterator();
				Iterator itr6					=	dbList6.iterator();
				
				while(itr.hasNext()) {
					Object[] obj 	= 	(Object[])itr.next();
					if(obj[0]!=null){
						patCatType 	= 	obj[0].toString();
						patType.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType.equals("CASH")) {
							CashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							CashTotal 	= 	CashTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType.equals("ARS")) {
							ArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ArsTotal 	= 	ArsTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType.equals("EHS")) {
							EhsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							EhsTotal 	= 	EhsTotal+Double.parseDouble(obj[1].toString());
						}else if(patCatType.equals("Foriegn National")) { 
							ForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ForiegnTotal 	= 	ForiegnTotal+Double.parseDouble(obj[1].toString());
						}else if((patCatType)!="CASH" && (patCatType)!="ARS" && (patCatType)!="EHS" && (patCatType)!="Foriegn National") {
							OtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							OtherCreditsTotal 	= 	OtherCreditsTotal+Double.parseDouble(obj[1].toString());
						} 
						RegTotal=CashTotal+ArsTotal+EhsTotal+OtherCreditsTotal+ForiegnTotal;
					}
					
				}
				while(itr1.hasNext()) {
					Object[] obj 	= 	(Object[])itr1.next();
					if(obj[0]!=null){
						patCatType1 	= 	obj[0].toString();
						patType1.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType1.equals("CASH")) {
							ipCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipCashTotal 	= 	ipCashTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType1.equals("ARS")) {
							ipArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipArsTotal 	= 	ipArsTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType1.equals("EHS")) {
							ipEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipEhsTotal 	= 	ipEhsTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType1.equals("Foriegn National")) {
							ipForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipForiegnTotal 	= 	ipForiegnTotal+Double.parseDouble(obj[1].toString());
						}
						else if((patCatType1)!="CASH" && (patCatType1)!="ARS" && (patCatType1)!="EHS" && (patCatType1)!="Foriegn National") {
							ipOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipOtherCreditsTotal 	= 	ipOtherCreditsTotal+Double.parseDouble(obj[1].toString());
						}
						IPTotal=ipCashTotal+ipArsTotal+ipEhsTotal+ipOtherCreditsTotal+ipForiegnTotal;
					}
					
				}
				while(itr2.hasNext()) {
					Object[] obj 	= 	(Object[])itr2.next();
					if(obj[0]!=null){
						patCatType2 	= 	obj[0].toString();
						patType2.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType2.equals("CASH")) {
							disCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							disCashTotal 	= 	disCashTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType2.equals("ARS")) {
							disArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							disArsTotal 	= 	disArsTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType2.equals("EHS")) {
							disEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							disEhsTotal 	= 	disEhsTotal+Double.parseDouble(obj[1].toString());
						}else if(patCatType2.equals("Foriegn National")) {
							disForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							disForiegnTotal 	= 	disForiegnTotal+Double.parseDouble(obj[1].toString());
						} else if((patCatType2)!="CASH" && (patCatType2)!="ARS" && (patCatType2)!="EHS" && (patCatType2)!="Foriegn National" ) {
							disOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							disOtherCreditsTotal 	= 	disOtherCreditsTotal+Double.parseDouble(obj[1].toString());
						} 
						disTotal=disCashTotal+disArsTotal+disEhsTotal+disOtherCreditsTotal+disForiegnTotal;
					}	
				}
				while(itr3.hasNext()) {
					Object[] obj 	= 	(Object[])itr3.next();
					if(obj[0]!=null){
						patCatType3 	= 	obj[0].toString();
						patType3.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType3.equals("CASH")) {
							bedCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							bedCashTotal 	= 	bedCashTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType3.equals("ARS")) {
							bedArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							bedArsTotal 	= 	bedArsTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType3.equals("EHS")) {
							bedEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							bedEhsTotal 	= 	bedEhsTotal+Double.parseDouble(obj[1].toString());
						}  else if(patCatType3.equals("Foriegn National")) {
							bedForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							bedForiegnTotal 	= 	bedForiegnTotal+Double.parseDouble(obj[1].toString());
						}else if((patCatType3)!="CASH" && (patCatType3)!="ARS" && (patCatType3)!="EHS" && (patCatType3)!="Foriegn National" ) {
							bedOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							bedOtherCreditsTotal 	= 	bedOtherCreditsTotal+Double.parseDouble(obj[1].toString());
						}
						BedTotal=bedCashTotal+bedArsTotal+bedEhsTotal+bedOtherCreditsTotal+bedForiegnTotal;
					}
				}
				while(itr4.hasNext()) {
					Object[] obj 	= 	(Object[])itr4.next();
					if(obj[0]!=null){
						patCatType4 	= 	obj[0].toString();
						patType4.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType4.equals("CASH")) {
							opcCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							opcCashTotal 	= 	opcCashTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType4.equals("ARS")) {
							opcArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							opcArsTotal 	= 	opcArsTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType4.equals("EHS")) {
							opcEhsCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							opcEhsTotal 	= 	opcEhsTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType4.equals("Foriegn National")) {
							opcForiegnCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							opcForiegnTotal 	= 	opcForiegnTotal+Double.parseDouble((obj[1].toString()));
						}else if((patCatType4)!="CASH" && (patCatType4)!="ARS" && (patCatType4)!="EHS" && (patCatType4)!="Foriegn National" ) {
							opcOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							opcOtherCreditsTotal 	= 	opcOtherCreditsTotal+Double.parseDouble((obj[1].toString()));
						} 
						OpdTotal=opcCashTotal+opcArsTotal+opcEhsTotal+opcOtherCreditsTotal+opcForiegnTotal;
						
					}
				}
				while(itr5.hasNext()) {
					Object[] obj 	= 	(Object[])itr5.next();
					if(obj[0]!=null){
						patCatType5 	= 	obj[0].toString();
						patType5.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType5.equals("CASH")) {
							ipcCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipcCashTotal 	= 	ipcCashTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType5.equals("ARS")) {
							ipcArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipcArsTotal 	= 	ipcArsTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType5.equals("EHS")) {
							ipcEhsCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							ipcEhsTotal 	= 	ipcEhsTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType5.equals("Foriegn National")) {
							ipcForiegnCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							ipcForiegnTotal 	= 	ipcForiegnTotal+Double.parseDouble((obj[1].toString()));
						}
						else if((patCatType5)!="CASH" && (patCatType5)!="ARS" && (patCatType5)!="EHS" && (patCatType5)!="Foriegn National" ) {
							ipcOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							ipcOtherCreditsTotal 	= 	ipcOtherCreditsTotal+Double.parseDouble((obj[1].toString()));
						} 
						IpdTotal=ipcCashTotal+ipcArsTotal+ipcEhsTotal+ipcOtherCreditsTotal+ipcForiegnTotal;
					}
				}
				while(itr6.hasNext()) {
					Object[] obj 	= 	(Object[])itr6.next();
					if(obj[0]!=null){
						patCatType6 	= 	obj[0].toString();
						patType6.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType6.equals("CASH")) {
							phCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							phCashTotal 	= 	phCashTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType6.equals("ARS")) {
							phArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							phArsTotal 	= 	phArsTotal+Double.parseDouble(obj[1].toString());
						} else if(patCatType6.equals("EHS")) {
							phEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							phEhsTotal 	= 	phEhsTotal+Double.parseDouble(obj[1].toString());
						} 
						else if(patCatType6.equals("Foriegn National")) {
							phForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							phForiegnTotal 	= 	phForiegnTotal+Double.parseDouble(obj[1].toString());
						}
						else if((patCatType6)!="CASH" && (patCatType6)!="ARS" && (patCatType6)!="EHS" && (patCatType6)!="Foriegn National") {
							phOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							phOtherCreditsTotal 	= 	phOtherCreditsTotal+Double.parseDouble(obj[1].toString());
						} 
						PhrmacyTotal=phCashTotal+phArsTotal+phEhsTotal+phOtherCreditsTotal+phForiegnTotal;
					}
				}
			}	
			//except current date data below 
			if(dbList7!= null && dbList7.size()>0){
				for (Object[] obj : dbList7) {
					if(obj[0].equals("Patient Registration")){
						if(obj[1].equals("CASH")){
							CashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							CashTotal	= CashTotal+Double.parseDouble(obj[2].toString());
						}else if(obj[1].equals("ARS")) {
							ArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ArsTotal 	= 	ArsTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("EHS")) {
							EhsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							EhsTotal 	= 	EhsTotal+Double.parseDouble(obj[2].toString());
						}else if(obj[1].equals("Foriegn National")) {
							ForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ForiegnTotal 	= 	ForiegnTotal+Double.parseDouble(obj[2].toString());
						}else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National")) {
							OtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							OtherCreditsTotal 	= 	OtherCreditsTotal+Double.parseDouble(obj[2].toString());
						} 
						RegTotal=CashTotal+ArsTotal+EhsTotal+OtherCreditsTotal+ForiegnTotal;
						
					}else if(obj[0].equals("Patient Admissions")){
						
						if(obj[1].equals("CASH")) {
							ipCashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipCashTotal 	= 	ipCashTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("ARS")) {
							ipArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipArsTotal 	= 	ipArsTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("EHS")) {
							ipEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipEhsTotal 	= 	ipEhsTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("Foriegn National")) {
							ipForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipForiegnTotal 	= 	ipForiegnTotal+Double.parseDouble(obj[2].toString());
						}
						else if(!obj[1].equals("CASH") &&! obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National")) {
							ipOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipOtherCreditsTotal 	= 	ipOtherCreditsTotal+Double.parseDouble(obj[2].toString());
							
						}
						IPTotal=ipCashTotal+ipArsTotal+ipEhsTotal+ipOtherCreditsTotal+ipForiegnTotal;
					
					}else if(obj[0].equals("patient Discharge")){
						if(obj[1].equals("CASH")) {
							disCashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							disCashTotal 	= 	disCashTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("ARS")) {
							disArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							disArsTotal 	= 	disArsTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("EHS")) {
							disEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							disEhsTotal 	= 	disEhsTotal+Double.parseDouble(obj[2].toString());
						}else if(obj[1].equals("Foriegn National")) {
							disForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							disForiegnTotal 	= 	disForiegnTotal+Double.parseDouble(obj[2].toString());
						}else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National")) {
							disOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							disOtherCreditsTotal 	= 	disOtherCreditsTotal+Double.parseDouble(obj[2].toString());
						} 
						disTotal=disCashTotal+disArsTotal+disEhsTotal+disOtherCreditsTotal+disForiegnTotal;
					
					}else if(obj[0].equals("patient Bed Occupancy")){
						if(obj[1].equals("CASH")) {
							bedCashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							bedCashTotal 	= 	bedCashTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("ARS")) {
							bedArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							bedArsTotal 	= 	bedArsTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[1].equals("EHS")) {
							bedEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							bedEhsTotal 	= 	bedEhsTotal+Double.parseDouble(obj[2].toString());
						}  else if(obj[1].equals("Foriegn National")) {
							bedForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							bedForiegnTotal 	= 	bedForiegnTotal+Double.parseDouble(obj[2].toString());
						}else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National") ) {
							bedOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							bedOtherCreditsTotal 	= 	bedOtherCreditsTotal+Double.parseDouble(obj[2].toString());
							
						}
						BedTotal=bedCashTotal+bedArsTotal+bedEhsTotal+bedOtherCreditsTotal+bedForiegnTotal;
					}else if(obj[0].equals("patient OP Collection")){
						
						if(obj[1].equals("CASH")) {
							opcCashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							opcCashTotal 	= 	opcCashTotal+Double.parseDouble((obj[2].toString()));
							
						} else if(obj[1].equals("ARS")) {
							opcArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							opcArsTotal 	= 	opcArsTotal+Double.parseDouble((obj[2].toString()));
						} else if(obj[1].equals("EHS")) {
							opcEhsCount.add(new JsonPrimitive(Double.parseDouble((obj[2].toString()))));
							opcEhsTotal 	= 	opcEhsTotal+Double.parseDouble((obj[2].toString()));
						} else if(obj[1].equals("Foriegn National")) {
							opcForiegnCount.add(new JsonPrimitive(Double.parseDouble((obj[2].toString()))));
							opcForiegnTotal 	= 	opcForiegnTotal+Double.parseDouble((obj[2].toString()));
						}else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National") ) {
							opcOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble((obj[2].toString()))));
							opcOtherCreditsTotal 	= 	opcOtherCreditsTotal+Double.parseDouble((obj[2].toString()));
							
						} 
						OpdTotal=opcCashTotal+opcArsTotal+opcEhsTotal+opcOtherCreditsTotal+opcForiegnTotal;
					
					}else if(obj[0].equals("patient IP Collection")){
						if(patCatType5.equals("CASH")) {
							ipcCashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipcCashTotal 	= 	ipcCashTotal+Double.parseDouble((obj[2].toString()));
						} else if(obj[1].equals("ARS")) {
							ipcArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							ipcArsTotal 	= 	ipcArsTotal+Double.parseDouble((obj[2].toString()));
						} else if(obj[1].equals("EHS")) {
							ipcEhsCount.add(new JsonPrimitive(Double.parseDouble((obj[2].toString()))));
							ipcEhsTotal 	= 	ipcEhsTotal+Double.parseDouble((obj[2].toString()));
						} else if(obj[1].equals("Foriegn National")) {
							ipcForiegnCount.add(new JsonPrimitive(Double.parseDouble((obj[2].toString()))));
							ipcForiegnTotal 	= 	ipcForiegnTotal+Double.parseDouble((obj[2].toString()));
						}
						else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National") ) {
							ipcOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble((obj[2].toString()))));
							ipcOtherCreditsTotal 	= 	ipcOtherCreditsTotal+Double.parseDouble((obj[2].toString()));
						} 
						IpdTotal=ipcCashTotal+ipcArsTotal+ipcEhsTotal+ipcOtherCreditsTotal+ipcForiegnTotal;
					}else if(obj[0].equals("patient Pharmacy Collection")){
						patType6.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType6.equals("CASH")) {
							phCashCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							phCashTotal 	= 	phCashTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[0].equals("ARS")) {
							phArsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							phArsTotal 	= 	phArsTotal+Double.parseDouble(obj[2].toString());
						} else if(obj[0].equals("EHS")) {
							phEhsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							phEhsTotal 	= 	phEhsTotal+Double.parseDouble(obj[2].toString());
						} 
						else if(obj[0].equals("Foriegn National")) {
							phForiegnCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							phForiegnTotal 	= 	phForiegnTotal+Double.parseDouble(obj[2].toString());
						}
						else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National")) {
							phOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
							phOtherCreditsTotal 	= 	phOtherCreditsTotal+Double.parseDouble(obj[2].toString());
							
						} 
						PhrmacyTotal=phCashTotal+phArsTotal+phEhsTotal+phOtherCreditsTotal+phForiegnTotal;
					}
				}
				dbList7.clear();
			}
			
			
			JsonArray finalArray 		= 	new JsonArray();
			JsonObject object			= 	new JsonObject();
			object.addProperty("CashTotal", CashTotal);
			object.addProperty("ArsTotal", ArsTotal);
			object.addProperty("EhsTotal", EhsTotal);
			object.addProperty("OtherCreditsTotal", OtherCreditsTotal);
			object.addProperty("ForiegnTotal", ForiegnTotal);
			object.addProperty("regTotal", RegTotal);
			object.addProperty("ipCashTotal", ipCashTotal);
			object.addProperty("ipArsTotal", ipArsTotal);
			object.addProperty("ipEhsTotal", ipEhsTotal);
			object.addProperty("ipOtherCreditsTotal", ipOtherCreditsTotal);
			object.addProperty("ipForiegnTotal", ipForiegnTotal);
			object.addProperty("ipTotal", IPTotal);
			object.addProperty("disCashTotal", disCashTotal);
			object.addProperty("disArsTotal", disArsTotal);
			object.addProperty("disEhsTotal", disEhsTotal);
			object.addProperty("disOtherCreditsTotal", disOtherCreditsTotal);
			object.addProperty("disForiegnTotal", disForiegnTotal);
			object.addProperty("disTotal", disTotal);
			object.addProperty("bedCashTotal", bedCashTotal);
			object.addProperty("bedArsTotal", bedArsTotal);
			object.addProperty("bedEhsTotal", bedEhsTotal);
			object.addProperty("bedOtherCreditsTotal", bedOtherCreditsTotal);
			object.addProperty("bedForiegnTotal", bedForiegnTotal);
			object.addProperty("bedTotal", BedTotal);
			object.addProperty("opcCashTotal", opcCashTotal);
			object.addProperty("opcArsTotal", opcArsTotal);
			object.addProperty("opcEhsTotal", opcEhsTotal);
			object.addProperty("opcOtherCreditsTotal", opcOtherCreditsTotal);
			object.addProperty("opcForiegnTotal", opcForiegnTotal);
			object.addProperty("opcTotal", OpdTotal);
			object.addProperty("ipcCashTotal", ipcCashTotal);
			object.addProperty("ipcArsTotal", ipcArsTotal);
			object.addProperty("ipcEhsTotal", ipcEhsTotal);
			object.addProperty("ipcOtherCreditsTotal", ipcOtherCreditsTotal);
			object.addProperty("ipcForiegnTotal", ipcForiegnTotal);
			object.addProperty("IpdTotal", IpdTotal);
			object.addProperty("phCashTotal", phCashTotal);
			object.addProperty("phArsTotal", phArsTotal);
			object.addProperty("phEhsTotal", phEhsTotal);
			object.addProperty("phOtherCreditsTotal", phOtherCreditsTotal);
			object.addProperty("phForiegnTotal", phForiegnTotal);
			object.addProperty("PhrmacyTotal", PhrmacyTotal);
			object.addProperty("SurgeryTotal", SurgeryTotal);
			object.addProperty("DischargeTotal", DischargeTotal);
			object.addProperty("RegistrationTotal", RegistrationTotal);
			object.add("CashCount", CashCount);
			object.add("ArsCount", ArsCount);
			object.add("EhsCount", EhsCount);
			object.add("OtherCreditsCount", OtherCreditsCount);
			object.add("ForiegnCount", ForiegnCount);
			object.add("ipCashCount", ipCashCount);
			object.add("ipArsCount", ipArsCount);
			object.add("ipEhsCount", ipEhsCount);
			object.add("ipOtherCreditsCount", ipOtherCreditsCount);
			object.add("ipForiegnCount", ipForiegnCount);
			object.add("disCashCount", disCashCount);
			object.add("disArsCount", disArsCount);
			object.add("disEhsCount", disEhsCount);
			object.add("disOtherCreditsCount", disOtherCreditsCount);
			object.add("disForiegnCount", disForiegnCount);
			object.add("bedCashCount", bedCashCount);
			object.add("bedArsCount", bedArsCount);
			object.add("bedEhsCount", bedEhsCount);
			object.add("bedOtherCreditsCount", bedOtherCreditsCount);
			object.add("bedForiegnCount", bedForiegnCount);
			object.add("opcCashCount", opcCashCount);
			object.add("opcArsCount", opcArsCount);
			object.add("opcEhsCount", opcEhsCount);
			object.add("opcOtherCreditsCount", opcOtherCreditsCount);
			object.add("opcForiegnCount", opcForiegnCount);
			object.add("ipcCashCount", ipcCashCount);
			object.add("ipcArsCount", ipcArsCount);
			object.add("ipcEhsCount", ipcEhsCount);
			object.add("ipcOtherCreditsCount", ipcOtherCreditsCount);
			object.add("ipcForiegnCount", ipcForiegnCount);
			object.add("phCashCount", phCashCount);
			object.add("phArsCount", phArsCount);
			object.add("phEhsCount", phEhsCount);
			object.add("phOtherCreditsCount", phOtherCreditsCount);
			object.add("phForiegnCount",phForiegnCount);
			object.add("patCatType", patType);
			object.add("patCatType1", patType1);
			object.add("patCatType2", patType2);
			object.add("patCatType3", patType3);
			object.add("patCatType4",patType4);
			object.add("patCatType5",patType5);
			object.add("patCatType6",patType6);
			finalArray.add(object);
			response.setContentType("text/html");
			response.getWriter().print("{\"Dashboard\":"+finalArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward dwlClinicalRecordRtd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String episodeId = "";
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			ArrayList linksList				=	new ArrayList();	
			EpisodeDetailsTbl epBean		=	new EpisodeDetailsTbl();
			PatientDetailsTbl pd			=	new PatientDetailsTbl();
			String patId=request.getParameter("patientId");
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			String category = util.getPatientPayerType(patId, episodeId);
			pd.setPatientId(request.getParameter("patientId"));
			epBean.setPatientDetailsTbl(pd);
			epBean.setEpisodeId(episodeId);
			epBean					=	dao.getEpisodeDetails(epBean);
			if(epBean!=null){
				
				linksList =	dao.getClinicalRecordLinks(user);
				request.setAttribute("linksList",linksList);
				request.setAttribute("episodeBean",epBean);
				request.setAttribute("patientCategory", category);
				request.setAttribute("patientId",pd.getPatientId());
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("dwlcr");
	}
	public ActionForward getDoctorwiseCeoDashBoardValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1				=	"";
		String toDate1					=	"";
		Date fromDate					=	null;
		Date toDate						=	null;
		String days 					= "";
		Integer days1					=0;
		try {
			if(request.getParameter("fromDate")!=null){
				fromDate1		=	request.getParameter("fromDate");
			}
			else
			{
				fromDate1    =util.getCurrentServerDate();
			}
			if(request.getParameter("toDate")!=null){
				toDate1			=	request.getParameter("toDate");
			}
			else
			{
				toDate1		=util.getCurrentServerDate();
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("days")!=null){
				days		= request.getParameter("days");
			}
			if(days!=null && days!=""){
				days1 = Integer.parseInt(days);
			}else{
				days1 = 0;
			}

			ArrayList dbList10				=   dao.getBedArrivalCount();
			ArrayList dbList11				=   dao.getIpArrivalCount();
			ArrayList dbList12				=   dao.getOpArrivalCount();
			ArrayList dbList13              =   dao.getAtidhiCollectionsValues();
			//ArrayList dbList14              =   dao.getCeoWebMonitorform();
			ArrayList dbList15              =   dao.getMedicalDischargeCount();
			ArrayList dbList16              =   dao.getSurgeryCount();
			ArrayList dbList17              =   dao.getDischargeTypeCount();
			ArrayList dbList18              =   dao.getBloodBankCount();
			ArrayList dbList19              =   dao.getRegistrationCategoryCount();
			ArrayList dbList20              =   dao.getDeptRevenueCount();
			ArrayList dbList21              =   dao.getPharmRevenue();
			ArrayList dbList22              =   dao.getPharmRevenueExpired(days1);
			ArrayList dbList23              =   dao.getRTCollection();
			ArrayList dbList24              =   dao.getTatCollection();
		
			boolean flagCheckForCurrentDate =   true;
			ArrayList<Object[]> dbList9		=	new ArrayList<Object[]>();
			ArrayList<Object[]> dbList8	   =	new ArrayList<Object[]>();
			long dateDiff    				=   0l;
			if(fromDate!=null){
				dateDiff                    =  ExpiryDateCheck.dateDifferenceWithOrderDate(fromDate, new Date(System.currentTimeMillis()));
			}
			if(dateDiff>0){
				dbList9		                =	dao.getMonthlyCeoDashBoardValues(fromDate,toDate);
				dbList8		                =	dao.getCeoDashBoardTimeValues(fromDate,toDate);
			}
			long dateDiff1                  =   0l;
			if(toDate!=null){
				dateDiff1                   =   ExpiryDateCheck.dateDifferenceWithOrderDate(toDate, new Date(System.currentTimeMillis()));
			}
			if(dateDiff1>0){
				flagCheckForCurrentDate 	= false;
			}
	
			JsonArray deptName1			=	new JsonArray();
			JsonArray empCount1			=	new JsonArray();
			double BedArrivalCount		=  0.0;
			double BedArrivalCount10	=  0.0;
			double BedArrivalCount15	=  0.0;
			double BedArrivalCount20	=  0.0;
			double IpArrivalCount		=  0.0;
			double IpArrivalCount10		=  0.0;
			double IpArrivalCount15		=  0.0;
			double IpArrivalCount20		=  0.0;
			double OpArrivalCount		=  0.0;
			double OpArrivalCount10		=  0.0;
			double OpArrivalCount15		=  0.0;
			double OpArrivalCount20		=  0.0;
		
			JsonArray deptTatName1			=	new JsonArray();
			JsonArray empTatCount1			=	new JsonArray();
			
	      //*** Added by Sunayana Mehar for Atidhi collections total ***
			double CashTotal1				=	0.0;
			double ArsTotal1 				=	0.0;
			double EhsTotal1 				=	0.0;
			double OtherCreditsTotal1 	    =	0.0;
			double ForiegnTotal1 			=	0.0;
			double RefundAmount				=   0.0;
			double RefundAmount2			=   0.0;
			double RefundAmount3			=   0.0;
			double RefundAmount4			=   0.0;
			double refundGrandTotal			=   0.0;
			double RefundAmount1 			=	0.0;
			String BedArrival			    =   "";
			String IpArrival			    =   "";
			String OpArrival			    =   "";
			String AtidhiMode               =   "";
			
			JsonArray patType5				=	new JsonArray();
			String patCatType5				=	"";
			// *** FeedBack form by Sunayana Mehar ***
			double Satisfied1				=	0.0;
			double Neutral1			        =   0.0;
			double VeryUnsatisfied1         =   0.0;
			double VerySatisfied1           =   0.0;
			double Unsatisfied1             =   0.0;
			
			// *** MedicalDischarge Count by Sunayana Mehar ***
			String MedicalDischarge         =   "";
			double MedicalDischargeCount    =   0.0;
			//double MedicalDischargeCount1   =   0.0;
			double MedicalDischargeCount10  =   0.0;
			double MedicalDischargeCount15  =   0.0;
			double MedicalDischargeCount20  =   0.0;
			
			// *** SurgeryCount  by Sunayana Mehar ***
			String SurgeryMode              =   "";
		    double SurgeryTotal             =   0.0;
			double CashTotal12				=	0.0;
			double ArsTotal12 				=	0.0;
			double EhsTotal12 				=	0.0;
			double OtherCreditsTotal12 	    =	0.0;
			double ForiegnTotal12 			=	0.0;
			
			// *** DischargeTypeCount  by Sunayana Mehar ***
			String DischargeTypeMode        =   "";   
			double completeRecoveryCount1   =   0.0;
			double LAMATotal1				=	0.0;
			double DAMATotal1 				=	0.0;
			double AbscondingCount1         =   0.0;
			double DeceasedCount1           =   0.0;
			double OtherDischargeTotal1     =   0.0;
			double DischargeTotal           =   0.0;
			
			// *** BloodBankCount  by Sunayana Mehar ***
			String BloodBankMode            =   "";   
			double RDPCount1                =   0.0;

			// *** RegistrationCategoryCount  by Sunayana Mehar ***
			String RegCatMode               =   "";   
			double TempCount1               =   0.0;
			double PermTotal1				=	0.0;
			double FNTotal1 				=	0.0;
			double NonCancerCount1          =   0.0;
			double OtherRegTotal1           =   0.0;
			double RegistrationTotal        =   0.0;

			// *** DeptRevenue Count  by Sunayana Mehar ***
			//String DeptMode                 =   "";   
			double Count                    =   0.0;
			//sreevidya
			double IpdTotal					=	0.0;
			double ipcCashTotal				=	0.0;
			double ipcArsTotal 				=	0.0;
			double ipcEhsTotal 				=	0.0;
			double ipcOtherCreditsTotal	 	=	0.0;
			double ipcForiegnTotal 			=	0.0;
			
			JsonArray vi                    =   new JsonArray();
			JsonArray BedArrivalCount1		=	new JsonArray();
			JsonArray BedArrival10Count		=	new JsonArray();
			JsonArray BedArrival15Count		=	new JsonArray();
			JsonArray BedArrival20Count		=	new JsonArray();
			JsonArray IpArrivalCount1		=	new JsonArray();
			JsonArray IpArrival10Count		=	new JsonArray();
			JsonArray IpArrival15Count		=	new JsonArray();
			JsonArray IpArrival20Count		=	new JsonArray();
			JsonArray OpArrivalCount1		=	new JsonArray();
			JsonArray OpArrival10Count		=	new JsonArray();
			JsonArray OpArrival15Count		=	new JsonArray();
			JsonArray OpArrival20Count		=	new JsonArray();
			
		   // ***For Atithi Collections ***
			JsonArray CashCount10		    =	new JsonArray();
			JsonArray ArsCount10		    =	new JsonArray();
			JsonArray EhsCount10		    =	new JsonArray();
			JsonArray OtherCreditsCount100  =	new JsonArray();
			JsonArray ForiegnCount10	    =	new JsonArray();
			//JsonArray RefundAmount10	    =	new JsonArray();
			
			// ***For MedicalDischarge Count*** 
			JsonArray MedicalDischarge10Count    =	 new JsonArray();
			JsonArray MedicalDischarge15Count    =	 new JsonArray();
			//JsonArray MedicalDischarge20Count    =	 new JsonArray();
			JsonArray MedicalDischargeCount111   =	 new JsonArray();
			
			//***For SurgeryCollections***
			JsonArray CashCount100		    =	new JsonArray();
			JsonArray ArsCount100		    =	new JsonArray();
			JsonArray EhsCount100		    =	new JsonArray();
			JsonArray OtherCreditsCount1000 =	new JsonArray();
			JsonArray ForiegnCount100	    =	new JsonArray();
			
			// ***For RT Collections ***
			
			JsonArray ipcCashCount			=	new JsonArray();
			JsonArray ipcArsCount			=	new JsonArray();
			JsonArray ipcEhsCount			=	new JsonArray();
			JsonArray ipcOtherCreditsCount	=	new JsonArray();
			JsonArray ipcForiegnCount		=	new JsonArray();
			
			
			//***For RegistrationCategoryCount Count***
			JsonArray TempCount10		      =	 new JsonArray();
			JsonArray PermTotal10		      =	 new JsonArray();
			JsonArray FNTotal10		          =	 new JsonArray();
			JsonArray NonCancerCount10		  =	 new JsonArray();
			JsonArray OtherRegTotal10		  =	 new JsonArray();
			
			//***For RegistrationCategoryCount Count***
			//JsonArray Count1	             =	 new JsonArray();
			JsonArray deptWiseRevArray       =   null;
			JsonArray deptWiseTatArray       =   null;
            JsonArray pharmRevArray       =   null;
			JsonArray pharmRevArrayExp       =   null;
		
			
			if(flagCheckForCurrentDate){
				deptWiseRevArray = new JsonArray();
				deptWiseTatArray = new JsonArray();
            pharmRevArray = new JsonArray();
			pharmRevArrayExp = new JsonArray();
				Iterator itr10					=   dbList10.iterator();
				Iterator itr11					=   dbList11.iterator();
				Iterator itr12					=   dbList12.iterator();
				Iterator itr13                  =   dbList13.iterator();
				Iterator itr15                  =   dbList15.iterator();
				Iterator itr16                  =   dbList16.iterator();
				Iterator itr17                  =   dbList17.iterator();
				Iterator itr18                  =   dbList18.iterator();
				Iterator itr19                  =   dbList19.iterator();
				Iterator itr20                  =   dbList20.iterator();
				Iterator itr21                  =   dbList21.iterator();
				Iterator itr22                  =   dbList22.iterator();
				Iterator itr23                  =   dbList23.iterator();
				Iterator itr24                  =   dbList24.iterator();
					
				
				while(itr10.hasNext())
				{
					Object[] obj 	= 	(Object[])itr10.next();
					if(obj[1]!=null){
						
						BedArrival = obj[1].toString();
						if(BedArrival.equals("5 MIn"))
						{
							BedArrivalCount1.add(new JsonPrimitive(obj[0].toString()));
							BedArrivalCount=BedArrivalCount+Double.parseDouble(obj[0].toString());	
						}
						else if(BedArrival.equals("10 MIn")) {
							BedArrival10Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							BedArrivalCount10 	= 	BedArrivalCount10+Double.parseDouble(obj[0].toString());
						} else if(BedArrival.equals("15 MIn")) {
							BedArrival15Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							BedArrivalCount15 	= 	BedArrivalCount15+Double.parseDouble(obj[0].toString());
						} 
						else if(BedArrival.equals(">15 MIn")) {
							BedArrival20Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							BedArrivalCount20 	= 	BedArrivalCount20+Double.parseDouble(obj[0].toString());
						}
					}	
				}
				while(itr11.hasNext())
				{
					Object[] obj 	= 	(Object[])itr11.next();
					if(obj[1]!=null){
						IpArrival = obj[1].toString();
						if(IpArrival.equals("5 Min"))
						{
							IpArrivalCount1.add(new JsonPrimitive(obj[0].toString()));
							IpArrivalCount=IpArrivalCount+Double.parseDouble(obj[0].toString());	
						}
						else if(IpArrival.equals("10 Min")) {
							IpArrival10Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							IpArrivalCount10 	= 	IpArrivalCount10+Double.parseDouble(obj[0].toString());
						} else if(IpArrival.equals("15 Min")) {
							IpArrival15Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							IpArrivalCount15 	= 	IpArrivalCount15+Double.parseDouble(obj[0].toString());
						} 
						else if(IpArrival.equals(">15 Min")) {
							IpArrival20Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							IpArrivalCount20 	= 	IpArrivalCount20+Double.parseDouble(obj[0].toString());
						}
					}	
				}
				while(itr12.hasNext())
				{
					Object[] obj 	= 	(Object[])itr12.next();
					if(obj[1]!=null){
						OpArrival = obj[1].toString();
						if(OpArrival.equals("5 Min"))
						{
							OpArrivalCount1.add(new JsonPrimitive(obj[0].toString()));
							OpArrivalCount=OpArrivalCount+Double.parseDouble(obj[0].toString());	
						}
						else if(OpArrival.equals("10 Min")) {
							OpArrival10Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							OpArrivalCount10 	= 	OpArrivalCount10+Double.parseDouble(obj[0].toString());
						} else if(OpArrival.equals("15 Min")) {
							OpArrival15Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							OpArrivalCount15 	= 	OpArrivalCount15+Double.parseDouble(obj[0].toString());
						} 
						else if(OpArrival.equals(">15 Min")) {
							OpArrival20Count.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							OpArrivalCount20 	= 	OpArrivalCount20+Double.parseDouble(obj[0].toString());
						}
					}	
				}
				
				while(itr13.hasNext())
				{
					Object[] obj 	= 	(Object[])itr13.next();
					if(obj[0]!=null){
						AtidhiMode = obj[0].toString();
						if(AtidhiMode.equals("CASH"))
						{
							CashCount10.add(new JsonPrimitive(obj[1].toString()));
							CashTotal1=CashTotal1+Double.parseDouble(obj[1].toString());	
							RefundAmount=RefundAmount+Double.parseDouble(obj[2].toString());
						}
						else if(AtidhiMode.equals("ARS")) {
							ArsCount10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ArsTotal1 = ArsTotal1+Double.parseDouble(obj[2].toString());
							RefundAmount1=RefundAmount1+Double.parseDouble(obj[2].toString());
						} else if(AtidhiMode.equals("EHS")) {
							EhsCount10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							EhsTotal1 = EhsTotal1+Double.parseDouble(obj[2].toString());
							RefundAmount2=RefundAmount2+Double.parseDouble(obj[2].toString());
						} 
						else if(AtidhiMode.equals("Foriegn National")) {
							ForiegnCount10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ForiegnTotal1 	= 	ForiegnTotal1+Double.parseDouble(obj[2].toString());
							RefundAmount3=RefundAmount3+Double.parseDouble(obj[2].toString());
						}
						
						else if(!obj[0].equals("CASH") && !obj[0].equals("ARS") && !obj[0].equals("EHS") && !obj[0].equals("Foriegn National") && !obj[0].equals("Refund Amount")) {
							OtherCreditsCount100.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							OtherCreditsTotal1 	= 	OtherCreditsTotal1+Double.parseDouble(obj[2].toString());
							RefundAmount4=RefundAmount4+Double.parseDouble(obj[2].toString());
						} 
					}
					refundGrandTotal = (RefundAmount3+RefundAmount2+RefundAmount1+RefundAmount+RefundAmount4);
				}
				
				while(itr15.hasNext())
				{
					Object[] obj 	= 	(Object[])itr15.next();
					if(obj[0]!=null){
						MedicalDischarge= obj[3].toString();
						if(MedicalDischarge.equals("60 Mins"))
						{
							MedicalDischargeCount111.add(new JsonPrimitive(obj[0].toString()));
							MedicalDischargeCount=MedicalDischargeCount+Double.parseDouble(obj[1].toString());	
						}
						else if(MedicalDischarge.equals("90 Mins")) {
							MedicalDischarge10Count.add(new JsonPrimitive(obj[0].toString()));
							MedicalDischargeCount10 	= 	MedicalDischargeCount10+Double.parseDouble(obj[1].toString());
						} else if(MedicalDischarge.equals("120 Mins")) {
							MedicalDischarge15Count.add(new JsonPrimitive(obj[0].toString()));
							MedicalDischargeCount15 	= 	MedicalDischargeCount15+Double.parseDouble(obj[1].toString());
						} 
					}	
				}
				while(itr16.hasNext())
				{
					Object[] obj 	= 	(Object[])itr16.next();
					if(obj[0]!=null){
						SurgeryMode = obj[0].toString();
						if(SurgeryMode.equalsIgnoreCase("CASH"))
						{
							CashCount100.add(new JsonPrimitive(obj[0].toString()));
							CashTotal12=CashTotal12+Double.parseDouble(obj[1].toString());	
						}
						else if(SurgeryMode.equalsIgnoreCase("ARS")) {
							ArsCount100.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							ArsTotal12 = ArsTotal12+Double.parseDouble(obj[1].toString());
							
						} else if(SurgeryMode.equalsIgnoreCase("EHS")) {
							EhsCount100.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							EhsTotal12 = EhsTotal12+Double.parseDouble(obj[1].toString());
						} 
						else if(SurgeryMode.equalsIgnoreCase("Foriegn National")) {
							ForiegnCount100.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							ForiegnTotal12 	= 	ForiegnTotal12+Double.parseDouble(obj[1].toString());
						}
						else if(!obj[0].equals("CASH") && !obj[0].equals("ARS") && !obj[0].equals("EHS") && !obj[0].equals("Foriegn National")) {
							OtherCreditsCount1000.add(new JsonPrimitive(Double.parseDouble(obj[0].toString())));
							OtherCreditsTotal12 	= 	OtherCreditsTotal12+Double.parseDouble(obj[1].toString());
						} 
					}
					SurgeryTotal=CashTotal12+ArsTotal12+EhsTotal12+OtherCreditsTotal12+ForiegnTotal12;
				}
				
				while(itr17.hasNext())
				{
					Object[] obj 	= 	(Object[])itr17.next();
					if(obj[0]!=null){
						DischargeTypeMode = obj[0].toString();
						if(DischargeTypeMode.equalsIgnoreCase("CompleteRecovery"))
						{
							completeRecoveryCount1=completeRecoveryCount1+Double.parseDouble(obj[1].toString());	
						}
						else if(DischargeTypeMode.equalsIgnoreCase("LAMA")) {
							LAMATotal1 = LAMATotal1+Double.parseDouble(obj[1].toString());
						} else if(DischargeTypeMode.equalsIgnoreCase("DAMA")) {
							DAMATotal1 = DAMATotal1+Double.parseDouble(obj[1].toString());
						} 
						else if(DischargeTypeMode.equalsIgnoreCase("Absconding")) {
							AbscondingCount1 	= 	AbscondingCount1+Double.parseDouble(obj[1].toString());
						}
						else if(DischargeTypeMode.equalsIgnoreCase("Deceased")) {
							DeceasedCount1 	= 	DeceasedCount1+Double.parseDouble(obj[1].toString());
						}
						else if(!obj[0].equals("CompleteRecovery") && !obj[0].equals("LAMA") && !obj[0].equals("DAMA") && !obj[0].equals("Absconding") && !obj[0].equals("Deceased")) {
							OtherDischargeTotal1 	= 	OtherDischargeTotal1+Double.parseDouble(obj[1].toString());
						} 
					}
				
					DischargeTotal=completeRecoveryCount1+LAMATotal1+DAMATotal1+AbscondingCount1+DeceasedCount1+OtherDischargeTotal1;
				}
				
				while(itr18.hasNext())
				{
					Object[] obj 	= 	(Object[])itr18.next();
					if(obj[0]!=null){
						BloodBankMode = obj[1].toString();
						if(BloodBankMode.equalsIgnoreCase("discard"))
						{
							RDPCount1=RDPCount1+Double.parseDouble(obj[0].toString());	
							
						}
					}
				
				}
				while(itr19.hasNext())
				{
					Object[] obj 	= 	(Object[])itr19.next();
					if(obj[0]!=null){
						RegCatMode = obj[0].toString();
						if(RegCatMode.equalsIgnoreCase("TEMP"))
						{
							TempCount10.add(new JsonPrimitive(obj[1].toString()));
							TempCount1=TempCount1+Double.parseDouble(obj[1].toString());	
						}
						else if(RegCatMode.equalsIgnoreCase("Permanent")) {
							PermTotal10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							PermTotal1 = PermTotal1+Double.parseDouble(obj[1].toString());
							
						} else if(RegCatMode.equalsIgnoreCase("Foriegn National")) {
							FNTotal10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							FNTotal1 = FNTotal1+Double.parseDouble(obj[1].toString());
						} 
						else if(RegCatMode.equalsIgnoreCase("Non Cancer")) {
							NonCancerCount10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							NonCancerCount1 	= 	NonCancerCount1+Double.parseDouble(obj[1].toString());
						}
						else if(!obj[0].equals("TEMP") && !obj[0].equals("Foriegn National") && !obj[0].equals("Non Cancer") && !obj[0].equals("Permanent") ) {
							OtherRegTotal10.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							OtherRegTotal1 	= 	OtherRegTotal1+Double.parseDouble(obj[1].toString());
						} 
					}
					RegistrationTotal=TempCount1+LAMATotal1+PermTotal1+FNTotal1+NonCancerCount1+OtherRegTotal1;
				}
				while(itr20.hasNext()) {
					Object[] obj 	= 	(Object[])itr20.next();
					if(obj[0]!=null){
							deptName1.add(new JsonPrimitive(obj[0].toString()));
							empCount1.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							JsonObject go = new JsonObject();
							go.addProperty("name",obj[0].toString()+"("+Double.parseDouble(obj[1].toString())+")");
							go.addProperty("y", Double.parseDouble(obj[1].toString()));
							deptWiseRevArray.add(go);
					}
				}
             while(itr21.hasNext()) {
					Object[] obj 	= 	(Object[])itr21.next();
					if(obj[0]!=null){
							deptName1.add(new JsonPrimitive(obj[0].toString()));
							empCount1.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							JsonObject go = new JsonObject();
							go.addProperty("name",obj[0].toString()+"("+Math.round(Double.parseDouble(obj[1].toString()))+")");
							go.addProperty("y", Math.round(Double.parseDouble(obj[1].toString())));
							pharmRevArray.add(go);
					}
				}
				while(itr22.hasNext()) {
					Object[] obj 	= 	(Object[])itr22.next();
					if(obj[0]!=null){
							deptName1.add(new JsonPrimitive(obj[0].toString()));
							empCount1.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							JsonObject go = new JsonObject();
							go.addProperty("name",obj[0].toString()+"("+Math.round(Double.parseDouble(obj[1].toString()))+")");
							go.addProperty("y", Math.round(Double.parseDouble(obj[1].toString())));
							pharmRevArrayExp.add(go);
					}
				}
				while(itr23.hasNext()) {
					Object[] obj 	= 	(Object[])itr23.next();
					if(obj[0]!=null){
						patCatType5 	= 	obj[0].toString();
						patType5.add(new JsonPrimitive(obj[0].toString()));
						if(patCatType5.equals("CASH")) {
							ipcCashCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipcCashTotal 	= 	ipcCashTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType5.equals("ARS")) {
							ipcArsCount.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							ipcArsTotal 	= 	ipcArsTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType5.equals("EHS")) {
							ipcEhsCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							ipcEhsTotal 	= 	ipcEhsTotal+Double.parseDouble((obj[1].toString()));
						} else if(patCatType5.equals("Foriegn National")) {
							ipcForiegnCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							ipcForiegnTotal 	= 	ipcForiegnTotal+Double.parseDouble((obj[1].toString()));
						}
						else if((patCatType5)!="CASH" && (patCatType5)!="ARS" && (patCatType5)!="EHS" && (patCatType5)!="Foriegn National" ) {
							ipcOtherCreditsCount.add(new JsonPrimitive(Double.parseDouble((obj[1].toString()))));
							ipcOtherCreditsTotal 	= 	ipcOtherCreditsTotal+Double.parseDouble((obj[1].toString()));
						} 
						IpdTotal=ipcCashTotal+ipcArsTotal+ipcEhsTotal+ipcOtherCreditsTotal+ipcForiegnTotal;
					}
				}
				while(itr24.hasNext()) {
					Object[] obj 	= 	(Object[])itr24.next();
					if(obj[0]!=null){
							deptTatName1.add(new JsonPrimitive(obj[0].toString()));
							empTatCount1.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
							JsonObject go = new JsonObject();
							go.addProperty("name",obj[0].toString()+"("+Double.parseDouble(obj[1].toString())+")");
							go.addProperty("y", Double.parseDouble(obj[1].toString()));
							deptWiseTatArray.add(go);
					}
				}
				
			}	
			
			//except current date data below 
				if(dbList9!= null && dbList9.size()>0){
					deptWiseRevArray = new JsonArray();
					for (Object[] obj : dbList9) {
						//itr13
						 if(obj[0].equals("Athiti Collection")){
									AtidhiMode = obj[1].toString();
									if(AtidhiMode.equals("CASH"))
									{
										CashCount10.add(new JsonPrimitive(obj[2].toString()));
										CashTotal1=CashTotal1+Double.parseDouble(obj[2].toString());	
										RefundAmount=RefundAmount+Double.parseDouble(obj[2].toString());
									}
									else if(AtidhiMode.equals("ARS")) {
										ArsCount10.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										ArsTotal1 = ArsTotal1+Double.parseDouble(obj[2].toString());
										RefundAmount1=RefundAmount1+Double.parseDouble(obj[2].toString());
									} else if(AtidhiMode.equals("EHS")) {
										EhsCount10.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										EhsTotal1 = EhsTotal1+Double.parseDouble(obj[2].toString());
										RefundAmount2=RefundAmount2+Double.parseDouble(obj[2].toString());
									} 
									else if(AtidhiMode.equals("Foriegn National")) {
										ForiegnCount10.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										ForiegnTotal1 	= 	ForiegnTotal1+Double.parseDouble(obj[2].toString());
										RefundAmount3=RefundAmount3+Double.parseDouble(obj[2].toString());
									}
									
									else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National") && !obj[1].equals("Refund Amount")) {
										OtherCreditsCount100.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										OtherCreditsTotal1 	= 	OtherCreditsTotal1+Double.parseDouble(obj[2].toString());
										RefundAmount4=RefundAmount4+Double.parseDouble(obj[2].toString());
									} 
									refundGrandTotal = (RefundAmount3+RefundAmount2+RefundAmount1+RefundAmount+RefundAmount4);		
						}
						//itr16
						else if(obj[0].equals("Surgery Collection")){
									SurgeryMode = obj[1].toString();
									if(SurgeryMode.equalsIgnoreCase("CASH"))
									{
										CashCount100.add(new JsonPrimitive(obj[2].toString()));
										CashTotal12=CashTotal12+Double.parseDouble(obj[2].toString());	
									}
									else if(SurgeryMode.equalsIgnoreCase("ARS")) {
										ArsCount100.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										ArsTotal12 = ArsTotal12+Double.parseDouble(obj[2].toString());
										
									} else if(SurgeryMode.equalsIgnoreCase("EHS")) {
										EhsCount100.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										EhsTotal12 = EhsTotal12+Double.parseDouble(obj[2].toString());
									} 
									else if(SurgeryMode.equalsIgnoreCase("Foriegn National")) {
										ForiegnCount100.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										ForiegnTotal12 	= 	ForiegnTotal12+Double.parseDouble(obj[2].toString());
									}
									else if(!obj[1].equals("CASH") && !obj[1].equals("ARS") && !obj[1].equals("EHS") && !obj[1].equals("Foriegn National")) {
										OtherCreditsTotal12 	= 	OtherCreditsTotal12+Double.parseDouble(obj[2].toString());
									} 
								SurgeryTotal=CashTotal12+ArsTotal12+EhsTotal12+OtherCreditsTotal12+ForiegnTotal12;
						}
						//itr17
						else if(obj[0].equals("Patient Discharge Type")){
									DischargeTypeMode = obj[1].toString();
									if(DischargeTypeMode.equalsIgnoreCase("CompleteRecovery"))
									{
										completeRecoveryCount1=completeRecoveryCount1+Double.parseDouble(obj[2].toString());	
									}
									else if(DischargeTypeMode.equalsIgnoreCase("LAMA")) {
										LAMATotal1 = LAMATotal1+Double.parseDouble(obj[2].toString());
									} else if(DischargeTypeMode.equalsIgnoreCase("DAMA")) {
										DAMATotal1 = DAMATotal1+Double.parseDouble(obj[2].toString());
									} 
									else if(DischargeTypeMode.equalsIgnoreCase("Absconding")) {
										AbscondingCount1 	= 	AbscondingCount1+Double.parseDouble(obj[2].toString());
									}
									else if(DischargeTypeMode.equalsIgnoreCase("Deceased")) {
										DeceasedCount1 	= 	DeceasedCount1+Double.parseDouble(obj[2].toString());
									}
									else if(!obj[1].equals("CompleteRecovery") && !obj[1].equals("LAMA") && !obj[1].equals("DAMA") && !obj[1].equals("Absconding") && !obj[1].equals("Deceased")) {
										OtherDischargeTotal1 	= 	OtherDischargeTotal1+Double.parseDouble(obj[2].toString());
									} 
							
								DischargeTotal=completeRecoveryCount1+LAMATotal1+DAMATotal1+AbscondingCount1+DeceasedCount1+OtherDischargeTotal1;
						}
						//itr18
						else if(obj[0].equals("Discarded Blood")){
							if(obj[0]!=null){
								BloodBankMode = obj[0].toString();
								if(BloodBankMode.equalsIgnoreCase("discard"))
								{
									RDPCount1=RDPCount1+Double.parseDouble(obj[1].toString());	
								}
							}
						}
						
						//itr19
						else if(obj[0].equals("Patient Category")){
									RegCatMode = obj[1].toString();
									if(RegCatMode.equalsIgnoreCase("TEMP"))
									{
										TempCount10.add(new JsonPrimitive(obj[2].toString()));
										TempCount1=TempCount1+Double.parseDouble(obj[2].toString());	
									}
									else if(RegCatMode.equalsIgnoreCase("Permanent")) {
										PermTotal10.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										PermTotal1 = PermTotal1+Double.parseDouble(obj[2].toString());
										
									} else if(RegCatMode.equalsIgnoreCase("Foriegn National")) {
										FNTotal10.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										FNTotal1 = FNTotal1+Double.parseDouble(obj[2].toString());
									} 
									else if(RegCatMode.equalsIgnoreCase("Non Cancer")) {
										NonCancerCount10.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
										NonCancerCount1 	= 	NonCancerCount1+Double.parseDouble(obj[2].toString());
									}
									else if(!obj[1].equals("TEMP") && !obj[1].equals("Foriegn National") && !obj[1].equals("Non Cancer") && !obj[1].equals("Permanent") ) {
									} 
								
								RegistrationTotal=TempCount1+LAMATotal1+PermTotal1+FNTotal1+NonCancerCount1+OtherRegTotal1;
						}
						//itr20
						else if(obj[0].equals("Material Group Revenue")){
								deptName1.add(new JsonPrimitive(obj[1].toString()));
								empCount1.add(new JsonPrimitive(Double.parseDouble(obj[2].toString())));
								JsonObject go = new JsonObject();
								go.addProperty("name",obj[1].toString()+"("+Double.parseDouble(obj[2].toString())+")");
								go.addProperty("y", Double.parseDouble(obj[2].toString()));
								deptWiseRevArray.add(go);
						}
					}
					dbList9.clear();
				}
				//except current date data below 
				if(dbList8!= null && dbList8.size()>0){
					for (Object[] obj : dbList8) {
						if(obj[4].equals("Medical Discharge")){
							MedicalDischarge= obj[3].toString();
							if(MedicalDischarge.equals("60 Mins"))
							{
								MedicalDischargeCount=MedicalDischargeCount+Double.parseDouble(obj[1].toString());	
							}
							else if(MedicalDischarge.equals("90 Mins")) {
								MedicalDischargeCount10 	= 	MedicalDischargeCount10+Double.parseDouble(obj[1].toString());
							} else if(MedicalDischarge.equals("120 Mins")) {
								MedicalDischargeCount15 	= 	MedicalDischargeCount15+Double.parseDouble(obj[1].toString());
							} 
						}else if(obj[4].equals("Arrival to Bed")){
							BedArrival = obj[3].toString();
							if(BedArrival.equals("5 MIn"))
							{
								BedArrivalCount1.add(new JsonPrimitive(obj[1].toString()));
								BedArrivalCount=BedArrivalCount+Double.parseDouble(obj[1].toString());	
							}
							else if(BedArrival.equals("10 MIn")) {
								BedArrival10Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								BedArrivalCount10 	= 	BedArrivalCount10+Double.parseDouble(obj[1].toString());
							} else if(BedArrival.equals("15 MIn")) {
								BedArrival15Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								BedArrivalCount15 	= 	BedArrivalCount15+Double.parseDouble(obj[1].toString());
							} 
							else if(BedArrival.equals(">15 MIn")) {
								BedArrival20Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								BedArrivalCount20 	= 	BedArrivalCount20+Double.parseDouble(obj[1].toString());
							}
						}else if(obj[4].equals("Arrival to IP Physician")){
							IpArrival = obj[3].toString();
							if(IpArrival.equals("5 Min"))
							{
								IpArrivalCount1.add(new JsonPrimitive(obj[1].toString()));
								IpArrivalCount=IpArrivalCount+Double.parseDouble(obj[1].toString());	
							}
							else if(IpArrival.equals("10 Min")) {
								IpArrival10Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								IpArrivalCount10 	= 	IpArrivalCount10+Double.parseDouble(obj[1].toString());
							} else if(IpArrival.equals("15 Min")) {
								IpArrival15Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								IpArrivalCount15 	= 	IpArrivalCount15+Double.parseDouble(obj[1].toString());
							} 
							else if(IpArrival.equals(">15 Min")) {
								IpArrival20Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								IpArrivalCount20 	= 	IpArrivalCount20+Double.parseDouble(obj[1].toString());
							}
						}else if(obj[4].equals("Arrival to OP Physician")){
							OpArrival = obj[3].toString();
							if(OpArrival.equals("5 Min"))
							{
								OpArrivalCount1.add(new JsonPrimitive(obj[1].toString()));
								OpArrivalCount=OpArrivalCount+Double.parseDouble(obj[1].toString());	
							}
							else if(OpArrival.equals("10 Min")) {
								OpArrival10Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								OpArrivalCount10 	= 	OpArrivalCount10+Double.parseDouble(obj[1].toString());
							} else if(OpArrival.equals("15 Min")) {
								OpArrival15Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								OpArrivalCount15 	= 	OpArrivalCount15+Double.parseDouble(obj[1].toString());
							} 
							else if(OpArrival.equals(">15 Min")) {
								OpArrival20Count.add(new JsonPrimitive(Double.parseDouble(obj[1].toString())));
								OpArrivalCount20 	= 	OpArrivalCount20+Double.parseDouble(obj[1].toString());
							}
						}
					}
					dbList8.clear();
				}
			JsonObject dwlist			= 	new JsonObject();
			
			dwlist.addProperty("BedArrivalCount", BedArrivalCount);
			dwlist.addProperty("BedArrivalCount10", BedArrivalCount10);
			dwlist.addProperty("BedArrivalCount15", BedArrivalCount15);
			dwlist.addProperty("BedArrivalCount20", BedArrivalCount20);
			
			dwlist.addProperty("IpArrivalCount", IpArrivalCount);
			dwlist.addProperty("IpArrivalCount10", IpArrivalCount10);
			dwlist.addProperty("IpArrivalCount15", IpArrivalCount15);
			dwlist.addProperty("IpArrivalCount20", IpArrivalCount20);
			
			dwlist.addProperty("OpArrivalCount", OpArrivalCount);
			dwlist.addProperty("OpArrivalCount10", OpArrivalCount10);
			dwlist.addProperty("OpArrivalCount15", OpArrivalCount15);
			dwlist.addProperty("OpArrivalCount20", OpArrivalCount20);
 
			
			dwlist.addProperty("CashTotal1", CashTotal1);
			dwlist.addProperty("ArsTotal1", ArsTotal1);
			dwlist.addProperty("EhsTotal1", EhsTotal1);
			dwlist.addProperty("OtherCreditsTotal1", OtherCreditsTotal1);
			dwlist.addProperty("ForiegnTotal1", ForiegnTotal1);
			dwlist.addProperty("refundGrandTotal", refundGrandTotal);
			
			
			dwlist.addProperty("Satisfied1", Satisfied1);
			dwlist.addProperty("Neutral1", Neutral1);
			dwlist.addProperty("VeryUnsatisfied1", VeryUnsatisfied1);
			dwlist.addProperty("VerySatisfied1", VerySatisfied1);
			dwlist.addProperty("Unsatisfied1", Unsatisfied1);
			
			dwlist.addProperty("MedicalDischargeCount", MedicalDischargeCount);
			dwlist.addProperty("MedicalDischargeCount10", MedicalDischargeCount10);
			dwlist.addProperty("MedicalDischargeCount15", MedicalDischargeCount15);
			dwlist.addProperty("MedicalDischargeCount20", MedicalDischargeCount20);
			
			dwlist.add("MedicalDischargeCount111",MedicalDischargeCount111);
			dwlist.add("MedicalDischarge10Count",MedicalDischarge10Count);
			dwlist.add("MedicalDischarge15Count",MedicalDischarge15Count);
			
			dwlist.addProperty("CashTotal12", CashTotal12);
			dwlist.addProperty("ArsTotal12", ArsTotal12);
			dwlist.addProperty("EhsTotal12", EhsTotal12);
			dwlist.addProperty("OtherCreditsTotal12", OtherCreditsTotal12);
			dwlist.addProperty("ForiegnTotal12", ForiegnTotal12);
			dwlist.addProperty("SurgeryTotal", SurgeryTotal);
			
			dwlist.addProperty("completeRecoveryCount1", completeRecoveryCount1);
			dwlist.addProperty("LAMATotal1", LAMATotal1);
			dwlist.addProperty("DAMATotal1", DAMATotal1);
			dwlist.addProperty("AbscondingCount1", AbscondingCount1);
			dwlist.addProperty("DeceasedCount1", DeceasedCount1);
			dwlist.addProperty("OtherDischargeTotal1", OtherDischargeTotal1);
			dwlist.addProperty("DischargeTotal", DischargeTotal);
			
			
			dwlist.addProperty("RDPCount1", RDPCount1);
			
			dwlist.addProperty("TempCount1", TempCount1);
			dwlist.addProperty("PermTotal1", PermTotal1);
			dwlist.addProperty("FNTotal1", FNTotal1);
			dwlist.addProperty("NonCancerCount1", NonCancerCount1);
			dwlist.addProperty("OtherRegTotal1", OtherRegTotal1);
			dwlist.addProperty("RegistrationTotal", RegistrationTotal);
			
			dwlist.addProperty("Count", Count);
			dwlist.addProperty("deptWiseRevArray",deptWiseRevArray.toString());
            dwlist.addProperty("pharmRevArray",pharmRevArray.toString());
			dwlist.addProperty("pharmRevArrayExp",pharmRevArrayExp.toString());
			
			dwlist.add("patCatType5",patType5);
			dwlist.addProperty("ipcCashTotal", ipcCashTotal);
			dwlist.addProperty("ipcArsTotal", ipcArsTotal);
			dwlist.addProperty("ipcEhsTotal", ipcEhsTotal);
			dwlist.addProperty("ipcOtherCreditsTotal", ipcOtherCreditsTotal);
			dwlist.addProperty("ipcForiegnTotal", ipcForiegnTotal);
			dwlist.addProperty("IpdTotal", IpdTotal);
			
			//sreevidya for tat report
			dwlist.addProperty("deptWiseTatArray",deptWiseTatArray.toString());
			
			vi.add(dwlist);
	
			response.setContentType("text/html");
			response.getWriter().print(vi.toString());
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		 }
	
			
	}
	public ActionForward patClear(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		SimpleDateFormat timeFr	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		int deptId=0;
		int docId=0;
		
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPATCLEARWL(user,deptId,docId,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(TurnAroundConsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getTatId()));
				if(ed.getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTokenNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null &&  ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				
				if(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getFirstName()+" "+ed.getEmpDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Mobile No
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMobile()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime()!=null){
					row.add(new JsonPrimitive(timeFr.format(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime())));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchRtdPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2 	= 	new SimpleDateFormat("dd/MM/yyyy");
		String deptArr1			= 	"1282,1278,1010,1011,1012";
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		String unit = "";
		if(request.getParameter("unit")!=null && !request.getParameter("unit").equals("")){
			unit = (request.getParameter("unit").toString());
		}
		EntityWithPageCount ep	=	dao.searchRtdDWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,unit);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		boolean refFlag = false;
		boolean greenFlag = false; 
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(TurnAroundConsTbl ed : list) {
				Integer departIdOfEncounter=0;
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					if(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
						departIdOfEncounter	=	ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
					}
				}
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(sdf1.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));	
				row.add(new JsonPrimitive(ed.getTatId()));
				if(ed.getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTokenNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String patName = "";
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl()!=null){
					patName = ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName();
				}
				row.add(new JsonPrimitive(patName));
				
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getDob()!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(ed.getPatientDetailsTbl().getDob().toString())));
					if(deptArr1.contains(departIdOfEncounter.toString())){
						row.add(new JsonPrimitive(str));
					}else{
						String[] splited = str.split("\\s+");
						if(splited.length>=2){
							row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}	
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getMasterGenderTbl()!=null &&ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					if(ed.getEmpDetailsTbl().getEmployeeId()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){					  
						if(ed.getEmpDetailsTbl().getEmployeeId()!=ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()){
							refFlag = true;
							row.add(new JsonPrimitive(refFlag));
						}else{
							refFlag = false;
							row.add(new JsonPrimitive(refFlag));
						}
					}else{
						refFlag = false;
						row.add(new JsonPrimitive(refFlag));
					}
				}else{
					refFlag = false;
					row.add(new JsonPrimitive(refFlag));
				}
				
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					if(ed.getEmpDetailsTbl().getEmployeeId()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){					  
						if(ed.getEmpDetailsTbl().getEmployeeId()!=ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()){
							long count = util.IsDoctorIdentifiedReferalPatient(ed.getTatId().toString());
							if(count>0){
								greenFlag = true;
							}else{
								greenFlag = false;
							}
						}else{
							greenFlag = false;
						}
					}
					row.add(new JsonPrimitive(greenFlag));
				}else{
					row.add(new JsonPrimitive(false));
				}
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(sdf2.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String episodeID1=ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId();
				boolean captureFrom=false;
				captureFrom=dao.getCaptureFrom(episodeID1);
				if(captureFrom==true){
					row.add(new JsonPrimitive("true"));
				}else{
					row.add(new JsonPrimitive("false"));
				}
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					String empname = "";
					if(ed.getEmpDetailsTbl().getFirstName()!=null && !ed.getEmpDetailsTbl().getFirstName().equals("")){
						empname = ed.getEmpDetailsTbl().getFirstName();
					}
					if(ed.getEmpDetailsTbl().getMiddleName()!=null && !ed.getEmpDetailsTbl().getMiddleName().equals("")){
						empname = empname+ed.getEmpDetailsTbl().getMiddleName();
					}
					if(ed.getEmpDetailsTbl().getLastName()!=null && !ed.getEmpDetailsTbl().getLastName().equals("")){
						empname = empname+ed.getEmpDetailsTbl().getLastName();
					}
					row.add(new JsonPrimitive(empname));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//added by varshini
	public ActionForward getJimsDashboardValues( ActionMapping mapping,  ActionForm form,  HttpServletRequest request,  HttpServletResponse response) throws Exception {
	      //  DoctorWorkListDBAction.log.info((Object)"-----: getDashboardValues Method :-----");
		 log.info("-----: getDashboardValues Method :-----");
		 try {
	            int alTotal = 0;
	            int hoTotal = 0;
	            int ayTotal = 0;
	            int dTotal = 0;
	            int phyTotal = 0;
	            int dietTotal=0;
	             JsonArray alCount = new JsonArray();
	             JsonArray hoCount = new JsonArray();
	             JsonArray ayCount = new JsonArray();
	             JsonArray dCount = new JsonArray();
	             JsonArray phyCount = new JsonArray();
	             JsonArray dietCount = new JsonArray();
	             JsonArray alConsultingDr = new JsonArray();
	             JsonArray hoConsultingDr = new JsonArray();
	             JsonArray ayConsultingDr = new JsonArray();
	             JsonArray dConsultingDr = new JsonArray();
	             JsonArray dietConsultingDr = new JsonArray();
	             JsonArray phyConsultingDr = new JsonArray();
	             JsonArray epType = new JsonArray();
	            String medDispline = "";
	             ArrayList dbList = this.dao.getJimsDashBoardValues();
	            Iterator it=dbList.iterator();
					while(it.hasNext()){
						Object[] obj=(Object[])it.next();
	                medDispline = obj[0].toString();
	                epType.add((JsonElement)new JsonPrimitive(obj[0].toString()));
	                if (medDispline.equals("Allopathy")) {
	                    if (obj[1] != null) {
	                        alConsultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
	                    }
	                    alCount.add((JsonElement)new JsonPrimitive((Number)Integer.parseInt(obj[2].toString())));
	                    alTotal += Integer.parseInt(obj[2].toString());
	                }
	                else if (medDispline.equals("Homeopathy")) {
	                    if (obj[1] != null) {
	                        hoConsultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
	                    }
	                    hoCount.add((JsonElement)new JsonPrimitive((Number)Integer.parseInt(obj[2].toString())));
	                    hoTotal += Integer.parseInt(obj[2].toString());
	                }
	                else if (medDispline.equals("Ayurveda")) {
	                    if (obj[1] != null) {
	                        ayConsultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
	                    }
	                    ayCount.add((JsonElement)new JsonPrimitive((Number)Integer.parseInt(obj[2].toString())));
	                    ayTotal += Integer.parseInt(obj[2].toString());
	                }
	                else if (medDispline.equals("Diet and Yoga")) {
	                    if (obj[1] != null) {
	                    	dietConsultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
	                    }
	                    dietCount.add((JsonElement)new JsonPrimitive((Number)Integer.parseInt(obj[2].toString())));
	                    dietTotal+= Integer.parseInt(obj[2].toString());
	                }
	                else if (medDispline.equals("Physiotherapy")) {
	                    if (obj[1] != null) {
	                        phyConsultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
	                    }
	                    phyCount.add((JsonElement)new JsonPrimitive((Number)Integer.parseInt(obj[2].toString())));
	                    phyTotal += Integer.parseInt(obj[2].toString());
	                }
	                else {
	                    if (!medDispline.equals("Dental")) {
	                        continue;
	                    }
	                    if (obj[1] != null) {
	                        dConsultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
	                    }
	                    dCount.add((JsonElement)new JsonPrimitive((Number)Integer.parseInt(obj[2].toString())));
	                    dTotal += Integer.parseInt(obj[2].toString());
	                }
	            }
	             JsonArray finalArray = new JsonArray();
	             JsonObject object = new JsonObject();
	            object.addProperty("alTotal", (Number)alTotal);
	            object.addProperty("hoTotal", (Number)hoTotal);
	            object.addProperty("ayTotal", (Number)ayTotal);
	            object.addProperty("dietTotal", (Number)dietTotal);
	            object.addProperty("phyTotal", (Number)phyTotal);
	            object.addProperty("dTotal", (Number)dTotal);
	            object.add("alCount", (JsonElement)alCount);
	            object.add("hoCount", (JsonElement)hoCount);
	            object.add("ayCount", (JsonElement)ayCount);
	            object.add("dietCount", (JsonElement)dietCount);
	            object.add("phyCount", (JsonElement)phyCount);
	            object.add("dCount", (JsonElement)dCount);
	            object.add("alConsultingDr", (JsonElement)alConsultingDr);
	            object.add("hoConsultingDr", (JsonElement)hoConsultingDr);
	            object.add("ayConsultingDr", (JsonElement)ayConsultingDr);
	            object.add("dConsultingDr", (JsonElement)dConsultingDr);
	            object.add("dietConsultingDr", (JsonElement)dietConsultingDr);
	            object.add("phyConsultingDr", (JsonElement)phyConsultingDr);
	            object.add("medDispline", (JsonElement)epType);
	            finalArray.add((JsonElement)object);
	            response.setContentType("text/html");
	            response.getWriter().print("{\"Dashboard\":" + finalArray.toString() + "}");
	             PrintWriter out = response.getWriter();
	            out.flush();
	            if (!response.isCommitted()) {
	                return mapping.findForward("success");
	            }
	            return null;
	        }
	        catch (JsonIOException e) {
	            e.printStackTrace();
	            response.setContentType("text/html");
	            response.getWriter().print(e.getMessage());
	            return mapping.findForward("failure");
	        }
	    }
	//varshini
	public ActionForward searchForJimsAdmin( ActionMapping mapping,  ActionForm form,  HttpServletRequest request,  HttpServletResponse response) throws Exception {
	       // DoctorWorkListDBAction.log.info((Object)"-----: searchForAdmin Method :-----");
	        ArrayList<EpisodeDetailsTbl> list = new ArrayList<EpisodeDetailsTbl>();
	        list = (ArrayList<EpisodeDetailsTbl>)this.dao.searchForJimsAdmin();
	         JQueryDataTableParamModel param = DataTablesParamUtility.getParam(request);
	         String sEcho = param.sEcho;
	         JsonArray data = new JsonArray();
	         int iTotalRecords = list.size();
	        List<EpisodeDetailsTbl> episode = new LinkedList<EpisodeDetailsTbl>();
	        for ( EpisodeDetailsTbl ed : list) {
	        	//Added By Ashok 
	        	if(ed.getTokenNo()!=null && ed.getTokenNo()>0) {
		            if ((ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getPatientId().toLowerCase().contains(param.sSearch.toLowerCase())) || (ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName().toLowerCase().contains(param.sSearch.toLowerCase())) || ed.getEpisodeId().toLowerCase().contains(param.sSearch.toLowerCase()) || ed.getMasterMedicalDisciplineTbl().getMedicalDisciplineDesc().toLowerCase().contains(param.sSearch.toLowerCase()) || ed.getStatus().toLowerCase().contains(param.sSearch.toLowerCase()) || ed.getEpisodeType().toLowerCase().contains(param.sSearch.toLowerCase()) || ed.getTokenNo().toString().toLowerCase().contains(param.sSearch.toLowerCase()) || (ed.getEmpDetailsTbl() != null && ed.getEmpDetailsTbl().getFirstName() != null && ed.getEmpDetailsTbl().getLastName() != null && (ed.getEmpDetailsTbl().getFirstName() + " " + ed.getEmpDetailsTbl().getLastName()).toLowerCase().contains(param.sSearch.toLowerCase()))) {
		                episode.add(ed);
		            }
	        	}
	        }
	         int iTotalDisplayRecords = episode.size();
	         final int sortColumnIndex = param.iSortColumnIndex;
	         final int sortDirection = param.sSortDirection.equals("asc") ? -1 : 1;
	        Collections.sort(episode, new Comparator<EpisodeDetailsTbl>() {
				//@Override
				public int compare(EpisodeDetailsTbl ed1, EpisodeDetailsTbl ed2) {	
					switch(sortColumnIndex) {
						case 0:
						//	return ed1.getTokenNo().compareTo(ed1.getTokenNo()) * sortDirection;
							 if (ed1 == null || ed1.getTokenNo() == null) return -1 * sortDirection;
						        return ed1.getTokenNo().compareTo(ed2.getTokenNo()) * sortDirection;
						case 1:
							return ed1.getPatientDetailsTbl().getPatientId().compareTo(ed2.getPatientDetailsTbl().getPatientId()) * sortDirection;
						case 2:
							if(ed1.getPatientDetailsTbl().getFirstName() == null) {
								ed1.getPatientDetailsTbl().setFirstName("");
							}
							if(ed2.getPatientDetailsTbl().getFirstName() == null) {
								ed2.getPatientDetailsTbl().setFirstName("");
							}
							return ed1.getPatientDetailsTbl().getFirstName().compareTo(ed2.getPatientDetailsTbl().getFirstName()) * sortDirection;
						case 3:
							return ed1.getEpisodeId().compareTo(ed2.getEpisodeId()) * sortDirection;
						case 4:
							return ed1.getEpisodeType().compareTo(ed2.getEpisodeType()) * sortDirection;
						case 5:
							return ed1.getMasterMedicalDisciplineTbl().getMedicalDisciplineDesc().compareTo(ed2.getMasterMedicalDisciplineTbl().getMedicalDisciplineDesc()) * sortDirection;
						case 6:
							return (ed1.getEmpDetailsTbl().getFirstName()+" "+ed1.getEmpDetailsTbl().getLastName()).compareTo((ed2.getEmpDetailsTbl().getFirstName()+" "+ed2.getEmpDetailsTbl().getLastName())) * sortDirection;
						case 7:
							return ed1.getStatus().compareTo(ed2.getStatus()) * sortDirection;
					}
					return 0;
				}
			});
	        if (episode.size() < param.iDisplayStart + param.iDisplayLength) {
	            episode = episode.subList(param.iDisplayStart, episode.size());
	        }
	        else {
	            episode = episode.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
	        }
	        try {
	             JsonObject jsonResponse = new JsonObject();
	            jsonResponse.addProperty("sEcho", sEcho);
	            jsonResponse.addProperty("iTotalRecords", (Number)iTotalRecords);
	            jsonResponse.addProperty("iTotalDisplayRecords", (Number)iTotalDisplayRecords);
	            for ( EpisodeDetailsTbl ed2 : episode) {
	                 JsonArray row = new JsonArray();
	                 if(ed2.getTokenNo()!=null){
	                    row.add((JsonElement)new JsonPrimitive((Number)ed2.getTokenNo()));
	                 }else{
	                	 row.add((JsonElement)new JsonPrimitive(""));
	                 }
	                if (ed2.getPatientDetailsTbl() != null && ed2.getPatientDetailsTbl().getPatientId() != null) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getPatientId()));
	                }
	                else {
	                    row.add((JsonElement)new JsonPrimitive(""));
	                }
	                if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getFirstName().equals("") && ed2.getPatientDetailsTbl().getMiddleName() != null && !ed2.getPatientDetailsTbl().getMiddleName().equals("") && ed2.getPatientDetailsTbl().getLastName() != null && !ed2.getPatientDetailsTbl().getLastName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getFirstName() + " " + ed2.getPatientDetailsTbl().getMiddleName() + " " + ed2.getPatientDetailsTbl().getLastName()));
	                }
	                else if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getFirstName().equals("") && ed2.getPatientDetailsTbl().getMiddleName() != null && !ed2.getPatientDetailsTbl().getMiddleName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getFirstName() + " " + ed2.getPatientDetailsTbl().getMiddleName()));
	                }
	                else if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getFirstName().equals("") && ed2.getPatientDetailsTbl().getLastName() != null && !ed2.getPatientDetailsTbl().getLastName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getFirstName() + " " + ed2.getPatientDetailsTbl().getLastName()));
	                }
	                else if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getMiddleName().equals("") && ed2.getPatientDetailsTbl().getLastName() != null && !ed2.getPatientDetailsTbl().getLastName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getMiddleName() + " " + ed2.getPatientDetailsTbl().getLastName()));
	                }
	                else if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getFirstName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getFirstName()));
	                }
	                else if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getMiddleName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getMiddleName()));
	                }
	                else if (ed2.getPatientDetailsTbl() != null && !ed2.getPatientDetailsTbl().getLastName().equals("")) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getPatientDetailsTbl().getLastName()));
	                }
	                else {
	                    row.add((JsonElement)new JsonPrimitive(""));
	                }
	                row.add((JsonElement)new JsonPrimitive(ed2.getEpisodeId()));
	                row.add((JsonElement)new JsonPrimitive(ed2.getEpisodeType()));
	                if (ed2.getMasterMedicalDisciplineTbl() != null) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getMasterMedicalDisciplineTbl().getMedicalDisciplineDesc()));
	                }
	                else {
	                    row.add((JsonElement)new JsonPrimitive(""));
	                }
	                if (ed2.getEmpDetailsTbl() != null) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getEmpDetailsTbl().getFirstName() + " " + ed2.getEmpDetailsTbl().getLastName()));
	                }
	                else {
	                    row.add((JsonElement)new JsonPrimitive(""));
	                }
	                if (ed2.getStatus() != null) {
	                    row.add((JsonElement)new JsonPrimitive(ed2.getStatus()));
	                }
	                else {
	                    row.add((JsonElement)new JsonPrimitive(""));
	                }
	                data.add((JsonElement)row);
	            }
	            jsonResponse.add("aaData", (JsonElement)data);
	            response.getWriter().print(jsonResponse.toString());
	            response.setContentType("text/html");
	             PrintWriter out = response.getWriter();
	            out.flush();
	            if (!response.isCommitted()) {
	                return mapping.findForward("success");
	            }
	            return null;
	        }
	        catch (JsonIOException e) {
	            e.printStackTrace();
	            response.setContentType("text/html");
	            response.getWriter().print(e.getMessage());
	            return mapping.findForward("failure");
	        }
	    }
	public ActionForward getReportForDashboard( ActionMapping mapping,  ActionForm form,  HttpServletRequest request,  HttpServletResponse response) throws Exception {
        //DoctorWorkListDBAction.log.info((Object)"-----: getReportForDashboard Method :-----");
        try {
            long epTotal = 0L;
            long coTotal = 0L;
            long peTotal = 0L;
             JsonArray epCount = new JsonArray();
             JsonArray coCount = new JsonArray();
             JsonArray peCount = new JsonArray();
             JsonArray consultingDr = new JsonArray();
             ArrayList list = this.dao.getDoctorList();
            Iterator it=list.iterator();
				while(it.hasNext()){
					Object[] obj=(Object[])it.next();
                consultingDr.add((JsonElement)new JsonPrimitive(obj[1].toString()));
                 long epTCount = this.dao.getTotalCountByDoctor(Long.parseLong(obj[0].toString()));
                epTotal += epTCount;
                 long epCCount = this.dao.getCompletedCountByDoctor(Long.parseLong(obj[0].toString()));
                coTotal += epCCount;
                 long epPCount = this.dao.getPendingCountByDoctor(Long.parseLong(obj[0].toString()));
                peTotal += epPCount;
                epCount.add((JsonElement)new JsonPrimitive((Number)epTCount));
                coCount.add((JsonElement)new JsonPrimitive((Number)epCCount));
                peCount.add((JsonElement)new JsonPrimitive((Number)epPCount));
            }
             JsonArray finalArray = new JsonArray();
             JsonObject object = new JsonObject();
            object.addProperty("epTotal", (Number)epTotal);
            object.addProperty("coTotal", (Number)coTotal);
            object.addProperty("peTotal", (Number)peTotal);
            object.add("epCount", (JsonElement)epCount);
            object.add("coCount", (JsonElement)coCount);
            object.add("peCount", (JsonElement)peCount);
            object.add("consultingDr", (JsonElement)consultingDr);
            finalArray.add((JsonElement)object);
            response.setContentType("text/html");
            response.getWriter().print("{\"CountReport\":" + finalArray.toString() + "}");
             PrintWriter out = response.getWriter();
            out.flush();
            if (!response.isCommitted()) {
                return mapping.findForward("success");
            }
            return null;
        }
        catch (JsonIOException e) {
            e.printStackTrace();
            response.setContentType("text/html");
            response.getWriter().print(e.getMessage());
            return mapping.findForward("failure");
        }
    }
	public ActionForward searchTeleConsultationPatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2 	= 	new SimpleDateFormat("dd/MM/yyyy");
		String deptArr1			= 	"1282,1278,1010,1011,1012";
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		EntityWithPageCount ep	=	dao.searchTCWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		boolean refFlag = false;
		boolean greenFlag = false; 
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(TurnAroundConsTbl ed : list) {
				Integer departIdOfEncounter=0;
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					if(ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
						departIdOfEncounter	=	ed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
					}
				}
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(sdf1.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));	
				row.add(new JsonPrimitive(ed.getTatId()));
				if(ed.getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTokenNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName = "";
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl()!=null){
					patName = ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName();
				}
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null){
					patName = patName+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName();
				}
				row.add(new JsonPrimitive(patName));
				
				//Age
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getDob()!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(ed.getPatientDetailsTbl().getDob().toString())));
					if(deptArr1.contains(departIdOfEncounter.toString())){
						row.add(new JsonPrimitive(str));
					}else{
						String[] splited = str.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}	
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Gender
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getMasterGenderTbl()!=null &&ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				//visit type
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//visit date
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(sdf2.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				 //CAMP LOCATION
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMasterCampLocationTbl()!=null && ed.getEpisodeDetailsTbl().getMasterCampLocationTbl().getCampDescription()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getMasterCampLocationTbl().getCampDescription()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//gen by 
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Action
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					if(ed.getEmpDetailsTbl().getEmployeeId()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){					  
						if(ed.getEmpDetailsTbl().getEmployeeId()!=ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()){
							refFlag = true;
							row.add(new JsonPrimitive(refFlag));
						}else{
							refFlag = false;
							row.add(new JsonPrimitive(refFlag));
						}
					}else{
						refFlag = false;
						row.add(new JsonPrimitive(refFlag));
					}
				}else{
					refFlag = false;
					row.add(new JsonPrimitive(refFlag));
				}
				
				if(ed.getEmpDetailsTbl()!= null && ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					if(ed.getEmpDetailsTbl().getEmployeeId()!=null && ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){					  
						if(ed.getEmpDetailsTbl().getEmployeeId()!=ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()){
							long count = util.IsDoctorIdentifiedReferalPatient(ed.getTatId().toString());
							if(count>0){
								greenFlag = true;
							}else{
								greenFlag = false;
							}
						}else{
							greenFlag = false;
						}
					}
					row.add(new JsonPrimitive(greenFlag));
				}else{
					row.add(new JsonPrimitive(false));
				}
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeType()!=null) {//18
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null && ed.getEmpDetailsTbl().getEmployeeId()!=null) {
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String doctorName = "";
				if(ed.getEmpDetailsTbl().getMasterTitleTbl()!=null && ed.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
					doctorName = ed.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}if(ed.getEmpDetailsTbl().getFirstName()!=null){
					doctorName = doctorName+" "+ed.getEmpDetailsTbl().getFirstName();
				}if(ed.getEmpDetailsTbl().getMiddleName()!=null){
					doctorName = doctorName+" "+ed.getEmpDetailsTbl().getMiddleName();
				}if(ed.getEmpDetailsTbl().getLastName()!=null){
					doctorName = doctorName+" "+ed.getEmpDetailsTbl().getLastName();
				}
				row.add(new JsonPrimitive(doctorName));
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getMedDischargeDate()!=null) {
					row.add(new JsonPrimitive(sdfvt.format(ed.getEpisodeDetailsTbl().getMedDischargeDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getFinanceDischargeDate()!=null) {
					row.add(new JsonPrimitive(sdfvt.format(ed.getEpisodeDetailsTbl().getFinanceDischargeDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//23
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getUserProfilesTbl1()!=null && ed.getEpisodeDetailsTbl().getUserProfilesTbl1().getUserId()!=null) {
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getUserProfilesTbl1().getUserId().toString()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public String sendMsgEmailToPatient(String patId,String epiId)throws Exception {
		log.info("------------: sendMsgEmailToPatient method:---------------");
		String teleMsg="";
		try{
				Long docId=0l;String email="";
				EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", epiId, 0, 0l);
				if(e!=null && e.getEmpDetailsTbl()!=null) {
					if(e.getEmpDetailsTbl().getEmployeeId()!=null)
						docId = e.getEmpDetailsTbl().getEmployeeId();
					if(e.getUserProfilesTbl1()!=null && e.getUserProfilesTbl1().getEmpDetailsTbl()!=null && e.getUserProfilesTbl1().getEmpDetailsTbl().getEmail()!=null)
						email = e.getUserProfilesTbl1().getEmpDetailsTbl().getEmail();
				}
			    String s=patId+"/"+epiId+"/"+docId;
				boolean teleFlag  =	teleutil.sendEmailToPatient(s,email,patId);
				
				if(teleFlag){
					teleMsg="Email Sent Successfully";
				}else{
					teleMsg="Incorrect authentication data";
				}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return teleMsg;
	}
  
	public String saveTeleConsultationDetails(String patId,String epiId,Integer userId,HttpServletRequest request)throws Exception {
		log.info("------------: saveTeleConsultationDetails method:---------------");
		String teleMsg="";
		try{
				Long docId=0l;
				TeleConsultationTbl tct = new TeleConsultationTbl();
				PatientDetailsTbl pdt   = new PatientDetailsTbl();
				EmpDetailsTbl emp       = new EmpDetailsTbl();
				EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", epiId, 0, 0l);
				if(e!=null && e.getEmpDetailsTbl()!=null) {
					if(e.getEmpDetailsTbl().getEmployeeId()!=null)
						docId = e.getEmpDetailsTbl().getEmployeeId();
					emp.setEmployeeId(docId);
				}
				UserProfilesTbl u = (UserProfilesTbl)util.getObject("UserProfilesTbl", "userId", "", userId, 0l);
				if(patId!=null && !patId.equals(""))
					pdt.setPatientId(patId);
				HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				long serverTime 					=	System.currentTimeMillis();
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				tct.setGeneratedBy(genBy);
				tct.setGeneratedDate(resultdate);
				tct.setGeneratedDateTime(resultdate);
				tct.setPatientDetailsTbl(pdt);
				tct.setEmpDetailsTbl(emp);
				tct.setUserProfilesTbl(u);
				tct.setEpisodeDetailsTbl(e);
				tct.setTeleFlag((byte)1);
				tct.setStatus("Active");
				boolean flag  =	util.save(tct);
				
				if(flag){
					teleMsg="Saved Successfully.";
				}else {
					teleMsg = "Failed to save.";
				}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return teleMsg;
	}
}
