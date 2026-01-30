package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class RadiotheraphyWorkListDBAction  extends DispatchAction{
	org.apache.log4j.Logger log		=	Logger.getLogger(LaboratoryWorkListDBAction.class);
	RadiotheraphyWorkListDAO  dao  	= 	new RadiotheraphyWorkListDAO();
	Utility	util					=	Utility.getInstance();
	SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	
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
		EntityWithPageCount ep	=	dao.searchPRAWL(user,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				// Episode Action
				if(ed.getAction() != null) {
					row.add(new JsonPrimitive(ed.getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// 
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Episode Status
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//appointment time
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl()!=null){
					String time	=	"";
					if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl().getFromTime()!=null){
						time	=	ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl().getFromTime() ;
					}
					
					row.add(new JsonPrimitive(time));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode generated time
				if(ed.getEpisodeServiceRenderedTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime()!=null){
					row.add(new JsonPrimitive(timeFr.format(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				row.add(new JsonPrimitive(""));
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getEmployeeId()));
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
	
	public ActionForward reassignPractionar(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
	public ActionForward dwlClinicalRecordRtd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {

		return mapping.findForward("dwlcr");
	}
}
