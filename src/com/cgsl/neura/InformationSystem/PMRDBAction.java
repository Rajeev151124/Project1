package com.cgsl.neura.InformationSystem;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.AnesthesiaIntraOpTbl;
import com.cgsl.neura.bean.DietPlanTbl;
import com.cgsl.neura.bean.DietServicePlanMaterialTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IntraOpCheckListTbl;
import com.cgsl.neura.bean.LabResultTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.NursingIntraOpTbl;
import com.cgsl.neura.bean.NursingPostOpTbl;
import com.cgsl.neura.bean.NursingPreOpTbl;
import com.cgsl.neura.bean.OtPoaTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.PacuDetailsTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PatientReviewOfSystemsTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.bean.PmrTbl;
import com.cgsl.neura.bean.RadiologyPatientResultTbl;
import com.cgsl.neura.bean.SurgeonNotesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unlikely-arg-type"})
public class PMRDBAction extends DispatchAction {
	
	PMRDAO dao     			=   new PMRDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PMRDBAction.class);
	DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");

	public ActionForward searchPMR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<PmrTbl> list	=	new ArrayList<PmrTbl>();
		String patientid		=   "";
		String episodeid		=	"";
		boolean procFlag	=	false;
		try{
			procFlag			=	dao.callProcedurePMR();
		}catch(Exception e){
			e.printStackTrace();
		}
		if(request.getParameter("patientid")!=null && !request.getParameter("patientid").equals("")){
			patientid		=	request.getParameter("patientid");
		}
		if(request.getParameter("episodeid")!=null && !request.getParameter("episodeid").equals("")){
			episodeid		=	request.getParameter("episodeid");
		}
		if(procFlag){
			list					=	dao.searchPmr(patientid,episodeid);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		List<PmrTbl> pMR 	= 	new LinkedList<PmrTbl>();
		for(PmrTbl ed : list){
			if((ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getPatientId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getEpisodeDetailsTbl() != null && ed.getEpisodeDetailsTbl().getEpisodeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getPatientClinicalRecordTbl()!=null && ed.getPatientClinicalRecordTbl().getDcId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getAntiCoagulantChartTbl()!=null && ed.getAntiCoagulantChartTbl().getAntiCoagulantChartId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getNursingNotesTbl()!=null && ed.getNursingNotesTbl().getNursingNotesId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getMasterTestTbl()!=null && ed.getMasterTestTbl().getTestId().toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getMedicalDischargeDetailsTbl()!=null && ed.getMedicalDischargeDetailsTbl().getDischargeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getAdmissionCheckListTbl()!=null && ed.getAdmissionCheckListTbl().getAdmissionCheckListId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getOtShedulingTbl()!=null && ed.getOtShedulingTbl().getOtShedulingId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getOtShedulingTbl()!=null && ed.getOtShedulingTbl().getOtShedulingId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getDiabeticChartTbl()!=null && ed.getDiabeticChartTbl().getDiabeticChartId().toLowerCase().contains(param.sSearch.toLowerCase()))
					
					||(ed.getRadiologyPatientResultTbl()!=null && ed.getRadiologyPatientResultTbl().getPatientResultId()!=null && ed.getRadiologyPatientResultTbl().getPatientResultId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getLabResultTbl()!=null && ed.getLabResultTbl().getResultId()!=null && ed.getLabResultTbl().getResultId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getTestName()!=null && ed.getTestName().toLowerCase().contains(param.sSearch.toLowerCase()))
						
					||(ed.getDietPlanTbl()!=null && ed.getDietPlanTbl().getDietPlanId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getFinancialDischargeTbl()!=null && ed.getFinancialDischargeTbl().getFinancialDischargeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getNurseAssessmentFormTbl()!=null && ed.getNurseAssessmentFormTbl().getNurseAssessmentId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getDob()!=null && util.convertDateFormat(ed.getPatientDetailsTbl().getDob()).toLowerCase().contains(param.sSearch.toLowerCase()))) {
					pMR.add(ed); // add pMR that matches given search criterion
					}
		}
		iTotalDisplayRecords 	= 	pMR.size(); // number of episodes that match search criterion should be returned
		
		if(pMR.size() < param.iDisplayStart + param.iDisplayLength) {
			pMR 			= 	pMR.subList(param.iDisplayStart, pMR.size());
		} else {
			pMR 			= 	pMR.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			String patId	=	"";
			String epId		=	"";
			String cliID	=	"";
			String admiID	=	"";
			String dietID	=	"";
			String otscID	=	"";
			String mediId	=	"";
			for(PmrTbl ed : pMR) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					if(!patId.equals(ed.getPatientDetailsTbl().getPatientId())){
						patId	=	ed.getPatientDetailsTbl().getPatientId();
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId() !=null){
					if(!epId.equals(ed.getEpisodeDetailsTbl().getEpisodeId())){
						epId	=	ed.getEpisodeDetailsTbl().getEpisodeId();
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPatientClinicalRecordTbl()!=null && ed.getPatientClinicalRecordTbl().getDcId()!=null){
					if(!cliID.equals(ed.getPatientClinicalRecordTbl().getDcId())){
						cliID	=	ed.getPatientClinicalRecordTbl().getDcId();	
						row.add(new JsonPrimitive(ed.getPatientClinicalRecordTbl().getDcId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAdmissionCheckListTbl()!=null && ed.getAdmissionCheckListTbl().getAdmissionCheckListId() !=null){
					if(!admiID.equals(ed.getAdmissionCheckListTbl().getAdmissionCheckListId())){
						admiID	=	ed.getAdmissionCheckListTbl().getAdmissionCheckListId();
						row.add(new JsonPrimitive(ed.getAdmissionCheckListTbl().getAdmissionCheckListId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				if(ed.getDietPlanTbl()!=null && ed.getDietPlanTbl().getDietPlanId() !=null){
					if(!dietID.equals(ed.getDietPlanTbl().getDietPlanId())){
						dietID	=	ed.getDietPlanTbl().getDietPlanId();
						row.add(new JsonPrimitive(ed.getDietPlanTbl().getDietPlanId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getOtShedulingTbl()!=null && ed.getOtShedulingTbl().getOtShedulingId() !=null){
					if(!otscID.equals(ed.getOtShedulingTbl().getOtShedulingId())){
						otscID	=	ed.getOtShedulingTbl().getOtShedulingId();
						row.add(new JsonPrimitive(ed.getOtShedulingTbl().getOtShedulingId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getMasterTestTbl()!=null && ed.getMasterTestTbl().getTestId() !=null){
					row.add(new JsonPrimitive(ed.getMasterTestTbl().getTestId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getTestName()!=null){
					row.add(new JsonPrimitive(ed.getTestName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getMedicalDischargeDetailsTbl()!=null && ed.getMedicalDischargeDetailsTbl().getDischargeId() !=null){
					if(!mediId.equals(ed.getMedicalDischargeDetailsTbl().getDischargeId())){
						mediId	=	ed.getMedicalDischargeDetailsTbl().getDischargeId();
						row.add(new JsonPrimitive(ed.getMedicalDischargeDetailsTbl().getDischargeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getLabResultTbl()!=null && ed.getLabResultTbl().getResultId() !=null){
					row.add(new JsonPrimitive(ed.getLabResultTbl().getResultId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getRadiologyPatientResultTbl()!=null && ed.getRadiologyPatientResultTbl().getPatientResultId() !=null){
					row.add(new JsonPrimitive(ed.getRadiologyPatientResultTbl().getPatientResultId()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchPatientDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String patientid		=   "";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientid		=	request.getParameter("patientId");
			}
			JsonArray row 	= 	new JsonArray();
			JsonObject jsonResponse = 	new JsonObject();
			JsonArray data 			= 	new JsonArray();
			PatientDetailsTbl pat	=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientid, 0, 0);
			row.add(new JsonPrimitive(pat.getPatientId()));
			row.add(new JsonPrimitive(pat.getMasterPatientTypeTbl().getPatientTypeDesc()));
			row.add(new JsonPrimitive(pat.getMasterPatientcategoryTbl().getPatientCategoryDesc()));
			if(pat.getFirstName()!=null && pat.getLastName()!=null){
				row.add(new JsonPrimitive(pat.getFirstName()+" "+pat.getLastName()));
			}else {
				row.add(new JsonPrimitive(""));
			}
			if(pat.getDob()!=null){
				row.add(new JsonPrimitive(util.convertDateFormat(pat.getDob())));
			}else {
				row.add(new JsonPrimitive(""));
			}
			if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null){
				row.add(new JsonPrimitive(pat.getMasterGenderTbl().getGenderDesc()));
			}else {
				row.add(new JsonPrimitive(""));
			}
			if(pat.getMasterBloodGroupTbl()!=null && pat.getMasterBloodGroupTbl().getBloodGroupDesc()!=null){
				row.add(new JsonPrimitive(pat.getMasterBloodGroupTbl().getBloodGroupDesc()));
			}else {
				row.add(new JsonPrimitive(""));
			}
			if(pat.getSpouseName()!=null){
				row.add(new JsonPrimitive(pat.getSpouseName()));
			}else {
				row.add(new JsonPrimitive(""));
			}
			if(pat.getMaritalStatus()!=null){
				row.add(new JsonPrimitive(pat.getMaritalStatus()));
			}else {
				row.add(new JsonPrimitive(""));
			}
			data.add(row);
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchEpisodeDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		String episodeid		=	"";
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeid		=	request.getParameter("episodeId");
		}
		list					=	dao.searchEpisodeRendered(episodeid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(EpisodeServiceRenderedTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeType() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getGeneratedDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDepartmentTbl()!=null && ed.getMasterDepartmentTbl().getDepartmentDesc() !=null){
					row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				if(ed.getQuantity()!=null){
					row.add(new JsonPrimitive(ed.getQuantity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getConfirmedQty()!=null && ed.getConfirmedQty() !=null){
					row.add(new JsonPrimitive(ed.getConfirmedQty()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/*
	 * Clinical Search Grid
	 */
	
	public ActionForward searchChiefComplaintsDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<PatientCheifComplaintsTbl> list	=	new ArrayList<PatientCheifComplaintsTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		list					=	dao.searchChiefComplaints(clnicalid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PatientCheifComplaintsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMasterCheifComplaintsTbl()!=null && ed.getMasterCheifComplaintsTbl().getChiefComplaintDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterCheifComplaintsTbl().getChiefComplaintDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterHistoryChiefComplaintsTbl()!=null && ed.getMasterHistoryChiefComplaintsTbl().getHistoryChiefComplaintDesc() !=null){
					row.add(new JsonPrimitive(ed.getMasterHistoryChiefComplaintsTbl().getHistoryChiefComplaintDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getStartDate()!=null && !ed.getStartDate().equals("")){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getStartDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getStartTime()!=null && !ed.getStartTime().equals("")){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEndDate()!=null && !ed.getEndDate().equals("")){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getEndDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEndTime()!=null && !ed.getEndTime().equals("")){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getEndTime())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	public ActionForward searchReviewSysDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<PatientReviewOfSystemsTbl> list	=	new ArrayList<PatientReviewOfSystemsTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		list					=	dao.searchReviewSystems(clnicalid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PatientReviewOfSystemsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMasterReviewSystemsTbl()!=null && ed.getMasterReviewSystemsTbl().getReviewSystemsDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterReviewSystemsTbl().getReviewSystemsDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterRosExaminationTbl()!=null && ed.getMasterRosExaminationTbl().getExaminationDesc() !=null){
					row.add(new JsonPrimitive(ed.getMasterRosExaminationTbl().getExaminationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterAssessmentTbl()!=null && ed.getMasterAssessmentTbl().getAssesssmentDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterAssessmentTbl().getAssesssmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterFinding1Tbl()!=null && ed.getMasterFinding1Tbl().getFindingDesc1() !=null){
					row.add(new JsonPrimitive(ed.getMasterFinding1Tbl().getFindingDesc1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterFinding2Tbl()!=null && ed.getMasterFinding2Tbl().getFindingDesc2() !=null){
					row.add(new JsonPrimitive(ed.getMasterFinding2Tbl().getFindingDesc2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchProvisionalDiagDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<PatientDiagnosisTbl> list	=	new ArrayList<PatientDiagnosisTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		list					=	dao.searchPreDiag(clnicalid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PatientDiagnosisTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMasterIcdCodesTbl()!=null && ed.getMasterIcdCodesTbl().getIcdCodeShortDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterIcdCodesTbl().getIcdCodeShortDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchFinalDiagDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<PatientDiagnosisTbl> list	=	new ArrayList<PatientDiagnosisTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		list					=	dao.searchFinalDiag(clnicalid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PatientDiagnosisTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMasterIcdCodesTbl()!=null && ed.getMasterIcdCodesTbl().getIcdCodeShortDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterIcdCodesTbl().getIcdCodeShortDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchNurseIPDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<NurseIpInstructionTbl> list	=	new ArrayList<NurseIpInstructionTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		list					=	dao.searchNurseIp(clnicalid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(NurseIpInstructionTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMasterCareTypeTbl()!=null && ed.getMasterCareTypeTbl().getCareDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterCareTypeTbl().getCareDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterUomTbl()!=null && ed.getMasterUomTbl().getUomDesc() !=null){
					row.add(new JsonPrimitive(ed.getMasterUomTbl().getUomDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getIntervals()!=null){
					row.add(new JsonPrimitive(ed.getIntervals()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getStartDate()!=null && !ed.getStartDate().equals("")){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getStartDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEndDate()!=null && !ed.getEndDate().equals("")){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getEndDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getNoOfEntries()!=null){
					row.add(new JsonPrimitive(ed.getNoOfEntries()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchVitalsDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<PatientVitalsTbl> list	=	new ArrayList<PatientVitalsTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		PatientClinicalRecordTbl  pcr	= (PatientClinicalRecordTbl)util.getObject("PatientClinicalRecordTbl", "dcId", clnicalid, 0, 0);
		if(pcr!=null && !pcr.equals("")){
			list					=	dao.searchVitals(pcr);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PatientVitalsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getVitalDate()!=null && !ed.getVitalDate().equals("")){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getVitalDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getVitalTime()!=null && ed.getVitalTime() !=null){
					row.add(new JsonPrimitive(ed.getVitalTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getComments()!=null){
					row.add(new JsonPrimitive(ed.getComments()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPulseRate()!=null){
					row.add(new JsonPrimitive(ed.getPulseRate()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getHeartRate()!=null && !ed.getHeartRate().equals("")){
					row.add(new JsonPrimitive(ed.getHeartRate()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getTemperatureFrom()!=null ){
					row.add(new JsonPrimitive(ed.getTemperatureFrom()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getTemperature()!=null){
					row.add(new JsonPrimitive(ed.getTemperature()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchPharmacyDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<PatientPrescribeDrugsTbl> list	=	new ArrayList<PatientPrescribeDrugsTbl>();
		String clnicalid		=	"";
		if(request.getParameter("clnicalid")!=null && !request.getParameter("clnicalid").equals("")){
			clnicalid		=	request.getParameter("clnicalid");
		}
		list					=	dao.searchPharmacy(clnicalid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PatientPrescribeDrugsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDurationUom()!=null){
					row.add(new JsonPrimitive(ed.getDurationUom()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDuration()!=null){
					row.add(new JsonPrimitive(ed.getDuration()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchDietPlanDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<DietPlanTbl> list	=	new ArrayList<DietPlanTbl>();
		String dietplanid		=	"";
		if(request.getParameter("dietplanid")!=null && !request.getParameter("dietplanid").equals("")){
			dietplanid		=	request.getParameter("dietplanid");
		}
		list					=	dao.searchDietPlan(dietplanid);
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			for(DietPlanTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getFirstName()!=null && ed.getPatientDetailsTbl().getLastName()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterWardTbl()!=null && ed.getMasterWardTbl().getWardName()!=null){
					row.add(new JsonPrimitive(ed.getMasterWardTbl().getWardName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterBedTbl()!=null && ed.getMasterBedTbl().getBedName()!=null){
					row.add(new JsonPrimitive(ed.getMasterBedTbl().getBedName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getGeneratedDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAllergies()!=null){
					row.add(new JsonPrimitive(ed.getAllergies()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDietProfileTbl()!=null && ed.getMasterDietProfileTbl().getDietProfileDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterDietProfileTbl().getDietProfileDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDietTypeTbl()!=null && ed.getMasterDietTypeTbl().getDietTypeDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterDietTypeTbl().getDietTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDietPreferenceTbl()!=null && ed.getMasterDietPreferenceTbl().getDietPreferenceDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterDietPreferenceTbl().getDietPreferenceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDietModifierTbl()!=null && ed.getMasterDietModifierTbl().getDietModifierDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterDietModifierTbl().getDietModifierDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getFromDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getFromDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getToDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getToDate())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchDietPlanSubDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<DietServicePlanMaterialTbl> list	=	new ArrayList<DietServicePlanMaterialTbl>();
		String dietplanid		=	"";
		if(request.getParameter("dietplanid")!=null && !request.getParameter("dietplanid").equals("")){
			dietplanid		=	request.getParameter("dietplanid");
		}
		list					=	dao.searchDietPlanSub(dietplanid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 			= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 			= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(DietServicePlanMaterialTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getDietPlanTbl()!=null && ed.getDietPlanTbl().getDietPlanId()!=null){
					row.add(new JsonPrimitive(ed.getDietPlanTbl().getDietPlanId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterDietServiceTimeTbl()!=null && ed.getMasterDietServiceTimeTbl().getServiceTimeDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterDietServiceTimeTbl().getServiceTimeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterPayerPlanTbl()!=null && ed.getMasterPayerPlanTbl().getPayerPlan()!=null){
					row.add(new JsonPrimitive(ed.getMasterPayerPlanTbl().getPayerPlan()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMaterialServiceHeaderTbl()!=null && ed.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getServiceAmount()!=null){
					row.add(new JsonPrimitive(ed.getServiceAmount()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getQuantity()!=null){
					row.add(new JsonPrimitive(ed.getQuantity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCalories()!=null){
					row.add(new JsonPrimitive(ed.getCalories()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMinAmount()!=null){
					row.add(new JsonPrimitive(ed.getMinAmount()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchMedicalDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<MedicalDischargeDetailsTbl> list	=	new ArrayList<MedicalDischargeDetailsTbl>();
		String medicalid		=	"";
		if(request.getParameter("medicalid")!=null && !request.getParameter("medicalid").equals("")){
			medicalid		    =	request.getParameter("medicalid");
		}
		list					=	dao.searchMedical(medicalid);
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			
			for(MedicalDischargeDetailsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDischargeId()!=null){
					row.add(new JsonPrimitive(ed.getDischargeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDischargeDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getDischargeDate())));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDischargeTime()!=null){
					row.add(new JsonPrimitive(ed.getDischargeTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDeathDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getDeathDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDeathTime()!=null){
					//row.add(new JsonPrimitive(ed.getDeathTime()));
					row.add(new JsonPrimitive(new SimpleDateFormat("HH:mm").format(ed.getDeathTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCauseOfDeath()!=null){
					row.add(new JsonPrimitive(ed.getCauseOfDeath()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAdmissionDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getAdmissionDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByPrimaryConsultantId()!=null && ed.getEmpDetailsTblByPrimaryConsultantId().getEmployeeId()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByPrimaryConsultantId().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByPrimaryConsultantId()!=null && ed.getEmpDetailsTblByPrimaryConsultantId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByPrimaryConsultantId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterPatientStatusTbl()!=null && ed.getMasterPatientStatusTbl().getPatientStatusDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterPatientStatusTbl().getPatientStatusDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getProgressOfStay()!=null){
					row.add(new JsonPrimitive(ed.getProgressOfStay()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getReferalDoctor()!=null){
					row.add(new JsonPrimitive(ed.getReferalDoctor()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDuration()!=null){
					row.add(new JsonPrimitive(ed.getDuration()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getTimeFrame()!=null){
					row.add(new JsonPrimitive(ed.getTimeFrame()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAppointmentDate()!=null ){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getAppointmentDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getHospitalCourse()!=null){
					row.add(new JsonPrimitive(ed.getHospitalCourse()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAdvice()!=null){
					row.add(new JsonPrimitive(ed.getAdvice()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchAdmiChecListkDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<AdmissionCheckListTbl> list	=	new ArrayList<AdmissionCheckListTbl>();
		String admissionid		=	"";
		if(request.getParameter("admissionid")!=null && !request.getParameter("admissionid").equals("")){
			admissionid		    =	request.getParameter("admissionid");
		}
		list					=	dao.searchADDCheckList(admissionid);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(AdmissionCheckListTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getAdmissionCheckListId()!=null){
					row.add(new JsonPrimitive(ed.getAdmissionCheckListId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null && ed.getEmpDetailsTbl().getEmployeeId()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getEmployeeId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTbl()!=null && ed.getEmpDetailsTbl().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getFirstName()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null  && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null &&  ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null  && ed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null &&  ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}

				if(ed.getCreatedBy()!=null){
					row.add(new JsonPrimitive(ed.getCreatedBy()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCreatedDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getCreatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCreatedTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getCreatedTime())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchAnesthetistDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<AnesthesiaIntraOpTbl> list	=	new ArrayList<AnesthesiaIntraOpTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchAnesthesiaIntraOp(otsc);
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(AnesthesiaIntraOpTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getStartDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getStartDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEndDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getEndDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterAnesthesiaTypeTbl()!=null && ed.getMasterAnesthesiaTypeTbl().getAnesthesiaTypeDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterAnesthesiaTypeTbl().getAnesthesiaTypeDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterPatientPositionTbl()!=null && ed.getMasterPatientPositionTbl().getPatientPositionDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterPatientPositionTbl().getPatientPositionDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterAntisialogogueTbl()!=null  && ed.getMasterAntisialogogueTbl().getAntisialogogueDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterAntisialogogueTbl().getAntisialogogueDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterEttSizeTbl()!=null  && ed.getMasterEttSizeTbl().getEttSizeDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterEttSizeTbl().getEttSizeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterInductionAgentTbl()!=null  && ed.getMasterInductionAgentTbl().getInductionAgentDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterInductionAgentTbl().getInductionAgentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterInhalationAgentTbl()!=null  && ed.getMasterInhalationAgentTbl().getInhalationAgentDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterInhalationAgentTbl().getInhalationAgentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterIvcathTbl()!=null  && ed.getMasterIvcathTbl().getIvcathDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterIvcathTbl().getIvcathDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMuscleRelaxantTbl()!=null  && ed.getMasterMuscleRelaxantTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterMuscleRelaxantTbl().getMuscleRelaxantDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterNarcoticsTbl()!=null  && ed.getMasterNarcoticsTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterNarcoticsTbl().getNarcoticsDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterVentilationTbl()!=null  && ed.getMasterVentilationTbl().getVentilationDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterVentilationTbl().getVentilationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getO2()!=null){
					row.add(new JsonPrimitive(ed.getO2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getN2o()!=null){
					row.add(new JsonPrimitive(ed.getN2o()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getLocalAnesthesiaUsed()!=null){
					row.add(new JsonPrimitive(ed.getLocalAnesthesiaUsed()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getLpNeedleUsed()!=null){
					row.add(new JsonPrimitive(ed.getLpNeedleUsed()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getSiteOfInjection()!=null){
					row.add(new JsonPrimitive(ed.getSiteOfInjection()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterIntraOpComplicationsTbl()!=null && ed.getMasterIntraOpComplicationsTbl().getIntraOpComplicationsDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterIntraOpComplicationsTbl().getIntraOpComplicationsDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAnesthetistNotes()!=null){
					row.add(new JsonPrimitive(ed.getAnesthetistNotes()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchSurgeonNotesDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<SurgeonNotesTbl> list	=	new ArrayList<SurgeonNotesTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchSurgeonNotes(otsc);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(SurgeonNotesTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtPoaTbl()!=null && ed.getOtPoaTbl().getOtId()!=null){
					row.add(new JsonPrimitive(ed.getOtPoaTbl().getOtId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblBySurgeonId()!=null && ed.getEmpDetailsTblBySurgeonId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblBySurgeonId().getFirstName()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByAsstSurgeonId()!=null && ed.getEmpDetailsTblByAsstSurgeonId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByAsstSurgeonId().getFirstName()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByAnesthetistId()!=null  && ed.getEmpDetailsTblByAnesthetistId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByAnesthetistId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByAsstAnesthetistId()!=null  && ed.getEmpDetailsTblByAsstAnesthetistId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByAsstAnesthetistId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByNurseId()!=null  && ed.getEmpDetailsTblByNurseId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByNurseId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByAsstNurseId()!=null  && ed.getEmpDetailsTblByAsstNurseId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByAsstNurseId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByTechnicianId()!=null  && ed.getEmpDetailsTblByTechnicianId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByTechnicianId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getSurgeonNoteDesc()!=null){
					row.add(new JsonPrimitive(ed.getSurgeonNoteDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsBiopsyPerformed()){
					row.add(new JsonPrimitive("yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchIntraOperativeTaskDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<NursingIntraOpTbl> list	=	new ArrayList<NursingIntraOpTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchNursingIntraOp(otsc);
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(NursingIntraOpTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getOtSetupStartDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getOtSetupStartDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtSetupStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOtSetupStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtSetupEndDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getOtSetupEndDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtSetupEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOtSetupEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOtStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOtEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAnesthesiaStartDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getAnesthesiaStartDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAnesthesiaStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getAnesthesiaStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAnesthesiaEndDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getAnesthesiaEndDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAnesthesiaEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getAnesthesiaEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getSurgeoryStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getSurgeoryStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getSurgeoryEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getSurgeoryEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPrimaryProcedureStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getPrimaryProcedureStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPrimaryProcedureEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getPrimaryProcedureEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAdditionalProcedureStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getAdditionalProcedureStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAdditionalProcedureEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getAdditionalProcedureEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtCleanupStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOtCleanupStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOtCleanupEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOtCleanupEndTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsPreProcedureCount()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsPostProcedureCount()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsCountDone()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsSentToLab()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsSoiled()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getComments()!=null){
					row.add(new JsonPrimitive(ed.getComments()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchPreOperativeAssesmentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<OtPoaTbl> list	=	new ArrayList<OtPoaTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchOtPoa(otsc);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(OtPoaTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getOperationDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getOperationDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsPreviousAnesthesiaUsed()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsPreviousAnestheticComplication()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getMasterPeriphralPulsesTbl()!=null && ed.getMasterPeriphralPulsesTbl().getPeriphralPulsesDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterPeriphralPulsesTbl().getPeriphralPulsesDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterOralCavityTbl()!=null && ed.getMasterOralCavityTbl().getOralCavityDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterOralCavityTbl().getOralCavityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterNeckExamTbl()!=null && ed.getMasterNeckExamTbl().getNeckExamDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterNeckExamTbl().getNeckExamDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsThromboembolismRisk()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getAssessmentNotes()!=null){
					row.add(new JsonPrimitive(ed.getAssessmentNotes()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAssociatedNotes()!=null){
					row.add(new JsonPrimitive(ed.getAssociatedNotes()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterAnesthesiaPlanTbl()!=null && ed.getMasterAnesthesiaPlanTbl().getAnesthesiaPlanDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterAnesthesiaPlanTbl().getAnesthesiaPlanDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPreOpInstructions()!=null){
					row.add(new JsonPrimitive(ed.getPreOpInstructions()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchAnesthesiaCareUnitDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otscheduleid		=	"";
		List<PacuDetailsTbl> list	=	new ArrayList<PacuDetailsTbl>();
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchOtPacu(otsc);
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PacuDetailsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMasterMaterialServiceHeaderTblByPrimaryProcedureId()!=null && ed.getMasterMaterialServiceHeaderTblByPrimaryProcedureId().getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterMaterialServiceHeaderTblByPrimaryProcedureId().getMaterialServiceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMaterialServiceHeaderTblBySecondaryProcedureId()!=null && ed.getMasterMaterialServiceHeaderTblBySecondaryProcedureId().getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterMaterialServiceHeaderTblBySecondaryProcedureId().getMaterialServiceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getSpecialInstruction()!=null){
					row.add(new JsonPrimitive(ed.getSpecialInstruction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterTransferTbl()!=null && ed.getMasterTransferTbl().getTransferDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterTransferTbl().getTransferDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getComments()!=null){
					row.add(new JsonPrimitive(ed.getComments()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchPostOperativeTaskDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<NursingPostOpTbl> list	=	new ArrayList<NursingPostOpTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchOtNrPostOp(otsc);
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(NursingPostOpTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getOtPoaTbl()!=null && ed.getOtPoaTbl().getOtId()!=null){
					String intraOPComplications		=	"";
					intraOPComplications			=	dao.getIntraOPComplications(ed.getOtPoaTbl().getOtId());
					row.add(new JsonPrimitive(intraOPComplications));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIfIntubated()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getInspiratoryRate()!=null){
					row.add(new JsonPrimitive(ed.getInspiratoryRate()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getExpiratoryVolume()!=null){
					row.add(new JsonPrimitive(ed.getExpiratoryVolume()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getTidalVolume()!=null){
					row.add(new JsonPrimitive(ed.getTidalVolume()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMinVolume()!=null){
					row.add(new JsonPrimitive(ed.getMinVolume()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAirwayPressure()!=null){
					row.add(new JsonPrimitive(ed.getAirwayPressure()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getFio2()!=null){
					row.add(new JsonPrimitive(ed.getFio2()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getSaturation()!=null){
					row.add(new JsonPrimitive(ed.getSaturation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isExtubation()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getEmpDetailsTblByAnesthetistId()!=null && ed.getEmpDetailsTblByAnesthetistId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByAnesthetistId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEmpDetailsTblByNurseId()!=null && ed.getEmpDetailsTblByNurseId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByNurseId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterInvasiveLineInSituTbl()!=null && ed.getMasterInvasiveLineInSituTbl().getInvasiveLineInSituDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterInvasiveLineInSituTbl().getInvasiveLineInSituDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDressing()!=null){
					row.add(new JsonPrimitive(ed.getDressing()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterTransferTbl()!=null && ed.getMasterTransferTbl().getTransferDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterTransferTbl().getTransferDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getComments()!=null){
					row.add(new JsonPrimitive(ed.getComments()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchPreOperativeTaskDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<NursingPreOpTbl> list	=	new ArrayList<NursingPreOpTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchOtNrPreOp(otsc);
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(NursingPreOpTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getPreAnesthesiaCheckupTbl()!=null && ed.getPreAnesthesiaCheckupTbl().getPacId()!=null){
					row.add(new JsonPrimitive(ed.getPreAnesthesiaCheckupTbl().getPacId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMaterialServiceHeaderTbl()!=null && ed.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPartPreparation()!=null){
					row.add(new JsonPrimitive(ed.getPartPreparation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsNpo()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getStartDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getStartDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsAllowedSipsOfWater()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getBowelWash()!=null){
					row.add(new JsonPrimitive(ed.getBowelWash()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsValuableRemoved()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsPatientOnLifeSupportMachine()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsTracheostomy()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsTractionsPo()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsDrains()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsUrinaryCatheter()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsPacemaker()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getEmpDetailsTblByNurseId()!=null && ed.getEmpDetailsTblByNurseId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByNurseId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getComments()!=null){
					row.add(new JsonPrimitive(ed.getComments()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchIntraOPCheckListDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		List<IntraOpCheckListTbl> list	=	new ArrayList<IntraOpCheckListTbl>();
		String otscheduleid		=	"";
		if(request.getParameter("otscheduleid")!=null && !request.getParameter("otscheduleid").equals("")){
			otscheduleid		    =	request.getParameter("otscheduleid");
		}
		OtShedulingTbl otsc		=	(OtShedulingTbl)util.getObject("OtShedulingTbl", "otShedulingId", otscheduleid, 0, 0);
		if(otsc!=null && !otsc.equals("")){
			list					=	dao.searchIntraOpCheckList(otsc);
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		iTotalDisplayRecords 	= 	list.size(); // number of episodes that match search criterion should be returned
		if(list.size() < param.iDisplayStart + param.iDisplayLength) {
			list 				= 	list.subList(param.iDisplayStart, list.size());
		} else {
			list 				= 	list.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(IntraOpCheckListTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getEmpDetailsTblByNurseId()!=null && ed.getEmpDetailsTblByNurseId().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByNurseId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMaterialServiceHeaderTbl()!=null && ed.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.isIsConsentTaken()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsBowelWashGiven()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsBloodArranged()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsPreOpMedicationGiven()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsSiteMarkingDone()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsPartPreparationDone()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsInvestigationDone()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsValuableRemoved()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsIdBandOn()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.isIsAllergyBandOn()){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(ed.getOperationDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getOperationDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOperationStartTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOperationStartTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOperationEndTime()!=null){
					row.add(new JsonPrimitive(timeFormatter.format(ed.getOperationEndTime())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchLabDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String resultid		=   "";
			if(request.getParameter("resultid")!=null && !request.getParameter("resultid").equals("")){
				resultid		=	request.getParameter("resultid");
			}
			JsonArray row 	= 	new JsonArray();
			JsonObject jsonResponse = 	new JsonObject();
			JsonArray data 			= 	new JsonArray();
			LabResultTbl lab	=	(LabResultTbl)util.getObject("LabResultTbl", "resultId", resultid, 0, 0);
			if(lab!=null){
			
				if(lab.getLabSampleTbl()!=null && lab.getLabSampleTbl().getSampleId()!=null){
					row.add(new JsonPrimitive(lab.getLabSampleTbl().getSampleId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				
				if(lab.getLabSampleTbl()!=null && lab.getLabSampleTbl().getMasterSpecimenSpTbl()!=null && lab.getLabSampleTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc()!=null){
					row.add(new JsonPrimitive(lab.getLabSampleTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getLabSampleTbl()!=null && lab.getLabSampleTbl().getDateOfCollection()!=null ){
					row.add(new JsonPrimitive(util.convertDateFormat(lab.getLabSampleTbl().getDateOfCollection())));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getMasterTestTbl()!=null && lab.getMasterTestTbl().getTestId()!=null){
					row.add(new JsonPrimitive(lab.getMasterTestTbl().getTestId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getMasterTestTbl()!=null && lab.getMasterTestTbl().getTestDesc()!=null){
					row.add(new JsonPrimitive(lab.getMasterTestTbl().getTestDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getParameterLongDesc()!=null){
					row.add(new JsonPrimitive(lab.getMasterTestParametersTbl().getParameterLongDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getResult()!=null){
					row.add(new JsonPrimitive(lab.getResult()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getLowerLimit()!=null){
					row.add(new JsonPrimitive(lab.getLowerLimit()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getUpperLimit()!=null){
					row.add(new JsonPrimitive(lab.getUpperLimit()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getComments()!=null ){
					row.add(new JsonPrimitive(lab.getComments()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getFinalComments()!=null && lab.getFinalComments()!=null){
					row.add(new JsonPrimitive(lab.getFinalComments()));
				}else {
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchRadDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String resultid		=   "";
			if(request.getParameter("resultid")!=null && !request.getParameter("resultid").equals("")){
				resultid		=	request.getParameter("resultid");
			}
			JsonArray row 	= 	new JsonArray();
			JsonObject jsonResponse = 	new JsonObject();
			JsonArray data 			= 	new JsonArray();
			RadiologyPatientResultTbl lab	=	(RadiologyPatientResultTbl)util.getObject("RadiologyPatientResultTbl", "patientResultId", resultid, 0, 0);
			if(lab!=null){
				if(lab.getPatientResultId()!=null ){
					row.add(new JsonPrimitive(lab.getPatientResultId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getRadiologyPatientAcknowledgementTbl()!=null && lab.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId()!=null){
					row.add(new JsonPrimitive(lab.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getResult()!=null){
					row.add(new JsonPrimitive(lab.getResult()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.isSensitiveResult()){
					row.add(new JsonPrimitive("Yes"));
				}else {
					row.add(new JsonPrimitive("No"));
				}
				if(lab.getStatus()!=null ){
					row.add(new JsonPrimitive(lab.getStatus()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getProcedural()!=null){
					row.add(new JsonPrimitive(lab.getProcedural()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getMasterPostProcedureComplicationsTbl()!=null && lab.getMasterPostProcedureComplicationsTbl().getComplicationDesc()!=null){
					row.add(new JsonPrimitive(lab.getMasterPostProcedureComplicationsTbl().getComplicationDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(lab.getGeneratedBy()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(lab.getGeneratedDate())));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(lab.getComments()!=null ){
					row.add(new JsonPrimitive(lab.getComments()));
				}else {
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		return mapping.findForward("success");
	}
	
	
}