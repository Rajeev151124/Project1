package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DateFormat;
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

import com.cgsl.neura.bean.AnesthesiaIntraOpTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.EquipmentDetailsTbl;
import com.cgsl.neura.bean.IntraOpCheckListTbl;
import com.cgsl.neura.bean.MasterAnesthesiaPlanTbl;
import com.cgsl.neura.bean.MasterAnesthesiaTypeTbl;
import com.cgsl.neura.bean.MasterAntisialogogueTbl;
import com.cgsl.neura.bean.MasterAsaClassificationTbl;
import com.cgsl.neura.bean.MasterAssessmentTbl;
import com.cgsl.neura.bean.MasterEttSizeTbl;
import com.cgsl.neura.bean.MasterFinding1Tbl;
import com.cgsl.neura.bean.MasterFinding2Tbl;
import com.cgsl.neura.bean.MasterFinding3Tbl;
import com.cgsl.neura.bean.MasterFinding4Tbl;
import com.cgsl.neura.bean.MasterGeneralExaminationTbl;
import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterInductionAgentTbl;
import com.cgsl.neura.bean.MasterInhalationAgentTbl;
import com.cgsl.neura.bean.MasterIntraOpComplicationsTbl;
import com.cgsl.neura.bean.MasterInvasiveLineInSituTbl;
import com.cgsl.neura.bean.MasterIvcathTbl;
import com.cgsl.neura.bean.MasterMallumpattiClassessTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterMuscleRelaxantTbl;
import com.cgsl.neura.bean.MasterNarcoticsTbl;
import com.cgsl.neura.bean.MasterNeckExamTbl;
import com.cgsl.neura.bean.MasterNyhaClassificationTbl;
import com.cgsl.neura.bean.MasterOralCavityTbl;
import com.cgsl.neura.bean.MasterPatientPositionTbl;
import com.cgsl.neura.bean.MasterPeriphralPulsesTbl;
import com.cgsl.neura.bean.MasterReviewSystemsTbl;
import com.cgsl.neura.bean.MasterRosExaminationTbl;
import com.cgsl.neura.bean.MasterTransferTbl;
import com.cgsl.neura.bean.MasterVentilationTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.NursingIntraOpTbl;
import com.cgsl.neura.bean.NursingPostOpTbl;
import com.cgsl.neura.bean.NursingPreOpTbl;
import com.cgsl.neura.bean.OtPoaTbl;
import com.cgsl.neura.bean.OtProcedurePerformedTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.PacuDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientGeneralExaminationTbl;
import com.cgsl.neura.bean.PatientReviewOfSystemsTbl;
import com.cgsl.neura.bean.PreAnesthesiaCheckupTbl;
import com.cgsl.neura.bean.SurgeonNotesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class OperationTheaterDBAction extends DispatchAction {
	
	OperationTheaterDAO dao     				=   new OperationTheaterDAO();
	Utility	util								=	Utility.getInstance();
	org.apache.log4j.Logger log					=	Logger.getLogger(OperationTheaterDBAction.class);
	DateFormat timeFormatter					=	new SimpleDateFormat("hh:mm:ss");
	String currentDate							=	util.getCurrentServerDate();
	String dateFunction							=	util.getDateFunction();
	/**
	 * Getting OT Scheduled Patient In patientOTSFS
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchOTPatient(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<OtShedulingTbl> list			=	new ArrayList<OtShedulingTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
		Date fromDate							=	null;
		Date toDate								=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate							=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate								=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOT(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(OtShedulingTbl ed : list) {
				JsonArray row 		= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getPatientId() != null) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl() != null) {
				row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Type
				if(ed.getEpisodeDetailsTbl() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Gender & DOB
				if(ed.getPatientDetailsTbl() != null) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
					if(ed.getPatientDetailsTbl().getDob() != null) {
						row.add(new JsonPrimitive(util.convertDateFormat(ed.getPatientDetailsTbl().getDob())));
					} else {
						row.add(new JsonPrimitive(""));
					}
				} else {
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 		= 	response.getWriter();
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
	
	/**
	 * Fetching OT Process Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchOTProcessDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			PreAnesthesiaCheckupTbl bean		=  (PreAnesthesiaCheckupTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList pastSurgeryList			=	new ArrayList();
			ArrayList otScheduleList			=	new ArrayList();
			ArrayList rosList					=	new ArrayList();
			ArrayList generalList				=	new ArrayList();
			int isPACDoneToday					=	0;
			boolean flag						=	false;
			OtShedulingTbl otScheduleBean		=	new OtShedulingTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && request.getParameter("episodeId") != ""){
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
			}
			isPACDoneToday						=	dao.checkAnesthesiaCheckUp(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
			if(isPACDoneToday >= 1) {
				request.setAttribute("status","Already Anesthesia Checkup Done Today For This Patient");
				flag							=	true;
				bean							=	dao.getPreAnesthesiaDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId(),currentDate,dateFunction);
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				otScheduleList					=	dao.getOTSchedulePatientDetails(bean,currentDate,dateFunction);
				if(otScheduleList.size() == 0) {
					request.setAttribute("status","Scheduling Is Not Created");
				} else {
					request.setAttribute("formBean",bean);
					flag						=	true;
				}
			}
			if(flag) {
				rosList							=	dao.getROSDetails(bean.getPatientDetailsTbl().getPatientId());
				request.setAttribute("roList",rosList);
				generalList						=	dao.getGEDetails(bean.getPatientDetailsTbl().getPatientId());
				request.setAttribute("geList",generalList);
				otScheduleBean					=	dao.getPatientOTScheduleDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId(),currentDate,dateFunction);
				request.setAttribute("otScheduleBean",otScheduleBean);
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				pastSurgeryList					=	dao.getPastSurgeryDetails(bean);
				if(pastSurgeryList != null && pastSurgeryList.size() != 0) {
					request.setAttribute("pastSurgeryList",pastSurgeryList);
				}
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Save PreAnesthesiaCheckup
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward savePreAnesthesiaCheckup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PreAnesthesiaCheckupTbl bean		=  (PreAnesthesiaCheckupTbl)form;
				HttpSession userSession				=	request.getSession(false);
				int genRows							=	0;
				int rosRows							=	0;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtShedulingTbl shed					=	new OtShedulingTbl();
				if(request.getParameter("otSchedulingId") != null && request.getParameter("otSchedulingId") != "") {
					shed.setOtShedulingId(request.getParameter("otSchedulingId"));
					bean.setOtShedulingTbl(shed);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("procedureDate1") != null && !request.getParameter("procedureDate1").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("procedureDate1").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				bean.setIsPreviousAnesthesiaUsed(Boolean.valueOf(request.getParameter("previousAnesthesiaUsed")));
				bean.setIsThromboembolismRisk(Boolean.valueOf(request.getParameter("thermboemRisk")));
				bean.setIsPreviousAnestheticComplication(Boolean.valueOf(request.getParameter("previousAnestheticComplication")));
				MasterPeriphralPulsesTbl mpp		=	new MasterPeriphralPulsesTbl();
				if(request.getParameter("peripheralPulses") != null && request.getParameter("peripheralPulses") != "") {
					mpp.setPeriphralPulsesId(Integer.parseInt(request.getParameter("peripheralPulses")));
					bean.setMasterPeriphralPulsesTbl(mpp);
				}
				MasterOralCavityTbl moc				=	new MasterOralCavityTbl();
				if(request.getParameter("oralCavity") != null && request.getParameter("oralCavity") != "") {
					moc.setOralCavityId(Integer.parseInt(request.getParameter("oralCavity")));
					bean.setMasterOralCavityTbl(moc);
				}
				MasterMallumpattiClassessTbl mmc	=	new MasterMallumpattiClassessTbl();
				if(request.getParameter("mallumpatti") != null && request.getParameter("mallumpatti") != "") {
					mmc.setMallumpattiClassessId(Integer.parseInt(request.getParameter("mallumpatti")));
					bean.setMasterMallumpattiClassessTbl(mmc);
				}
				MasterNeckExamTbl mne				=	new MasterNeckExamTbl();
				if(request.getParameter("neckExam") != null && request.getParameter("neckExam") != "") {
					mne.setNeckExamId(Integer.parseInt(request.getParameter("neckExam")));
					bean.setMasterNeckExamTbl(mne);
				}
				MasterAnesthesiaPlanTbl map			=	new MasterAnesthesiaPlanTbl();
				if(request.getParameter("anesthesianPlan") != null && request.getParameter("anesthesianPlan") != "") {
					map.setAnesthesiaPlanId(Integer.parseInt(request.getParameter("anesthesianPlan")));
					bean.setMasterAnesthesiaPlanTbl(map);
				}
				MasterAsaClassificationTbl	mac		=	new MasterAsaClassificationTbl();
				if(request.getParameter("asaClassification") != null && request.getParameter("asaClassification") != "") {
					mac.setAsaClassificationId(Integer.parseInt(request.getParameter("asaClassification")));
					bean.setMasterAsaClassificationTbl(mac);
				}
				MasterNyhaClassificationTbl mnc		=	new MasterNyhaClassificationTbl();
				if(request.getParameter("nyhaClassifation") != null && request.getParameter("nyhaClassifation") != "") {
					mnc.setNyhaClassificationId(Integer.parseInt(request.getParameter("nyhaClassifation")));
					bean.setMasterNyhaClassificationTbl(mnc);
				}
				if(request.getParameter("assessmentNotes") != null && request.getParameter("assessmentNotes") != "") {
					bean.setAssessmentNotes(request.getParameter("assessmentNotes"));
				}
				if(request.getParameter("associatedNotes") != null && request.getParameter("associatedNotes") != "") {
					bean.setAssociatedNotes(request.getParameter("associatedNotes"));
				}
				if(request.getParameter("preOPInstructions") != null && request.getParameter("preOPInstructions") != "") {
					bean.setPreOpInstructions(request.getParameter("preOPInstructions"));
				}
				if(request.getParameter("previousAnestheticComplicationComments") != null && request.getParameter("previousAnestheticComplicationComments") != "") {
					bean.setPreviousAnestheticComplicationComments(request.getParameter("previousAnestheticComplicationComments"));
				}
				bean.setPacStatus(request.getParameter("pacStatus"));
				bean.setProceedFlag(Boolean.valueOf(request.getParameter("proceedFlag")));
				
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
		    	String pacId						=	"";
		    	pacId 								= 	util.getCurrentRunningNumber(1047,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setPacId(pacId);
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					if(!request.getParameter("generaltablelength").equals("")) {
						genRows						=	Integer.parseInt(request.getParameter("generaltablelength"));
					}
					ArrayList genList 				= 	new ArrayList();
					if(genRows != 0) {
						for(int i=1;i<=genRows;i++) {
							PatientGeneralExaminationTbl pge	=	new PatientGeneralExaminationTbl();
							pge.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							pge.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterGeneralExaminationTbl mge		=	new MasterGeneralExaminationTbl();
							if(request.getParameter("hgeneralExams"+i) != null && !request.getParameter("hgeneralExams"+i).equals("")) {
								mge.setGeneralExaminationId(Integer.parseInt(request.getParameter("hgeneralExams"+i)));
								pge.setMasterGeneralExaminationTbl(mge);
							}
							if(request.getParameter("built"+i) != null && !request.getParameter("built"+i).equals("")) {
								 pge.setBuilt(request.getParameter("built"+i));
							}
							if(request.getParameter("edema"+i) != null && !request.getParameter("edema"+i).equals("")) {
								 pge.setEdema(request.getParameter("edema"+i));
							}
							if(request.getParameter("decuThyr"+i) != null && !request.getParameter("decuThyr"+i).equals("")) {
								 pge.setDecubitusThyromegaly(request.getParameter("decuThyr"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								 pge.setDescription(request.getParameter("description"+i));
							}				
							if(request.getParameter("height"+i) != null && !request.getParameter("height"+i).equals("")) {
								 pge.setHeight(Double.parseDouble(request.getParameter("height"+i)));
							}
							if(request.getParameter("weight"+i) != null && !request.getParameter("weight"+i).equals("")) {
								 pge.setWeight(Double.parseDouble(request.getParameter("weight"+i)));
							}
							if(request.getParameter("bmr"+i) != null && !request.getParameter("bmr"+i).equals("")) {
								 pge.setBmr(request.getParameter("bmr"+i));
							}
							if(request.getParameter("headCircum"+i) != null && !request.getParameter("headCircum"+i).equals("")) {
								 pge.setHeadCircumference(request.getParameter("headCircum"+i));
							}
							if(request.getParameter("others"+i) != null && !request.getParameter("others"+i).equals("")) {
								 pge.setOthers(request.getParameter("others"+i));
							}
							pge.setDcId(pacId);
							pge.setCaptureFrom("PAC");
							genList.add(pge);
						}
						dao.saveGEValues(genList);
					}
					if(!request.getParameter("rostablelength").equals("")) {
						rosRows								=	Integer.parseInt(request.getParameter("rostablelength"));
					}
					ArrayList rosList 						= 	new ArrayList();
					if(rosRows != 0) {
						for(int i=1;i<=rosRows;i++) {
							PatientReviewOfSystemsTbl ros	=	new PatientReviewOfSystemsTbl();
							ros.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							ros.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterReviewSystemsTbl mrs		=	new MasterReviewSystemsTbl();
							if(request.getParameter("hross"+i) != null && !request.getParameter("hross"+i).equals("")) {
								mrs.setReviewSystemsId(Integer.parseInt(request.getParameter("hross"+i)));
								ros.setMasterReviewSystemsTbl(mrs);
							}
							MasterRosExaminationTbl mre		=	new MasterRosExaminationTbl();
							if(request.getParameter("examination"+i) != null && !request.getParameter("examination"+i).equals("")) {
								mre.setExaminationId(Integer.parseInt(request.getParameter("examination"+i)));
								ros.setMasterRosExaminationTbl(mre);
							}
							MasterAssessmentTbl mas			=	new MasterAssessmentTbl();
							if(request.getParameter("assessment"+i) != null && !request.getParameter("assessment"+i).equals("")) {
								mas.setAssesssmentId(Integer.parseInt(request.getParameter("assessment"+i)));
								ros.setMasterAssessmentTbl(mas);
							}
							MasterFinding1Tbl f1			=	new MasterFinding1Tbl();
							if(request.getParameter("finding1"+i) != null && !request.getParameter("finding1"+i).equals("")) {
								f1.setFindingId1(Integer.parseInt(request.getParameter("finding1"+i)));
								ros.setMasterFinding1Tbl(f1);
							}
							MasterFinding2Tbl f2			=	new MasterFinding2Tbl();
							if(request.getParameter("finding2"+i) != null && !request.getParameter("finding2"+i).equals("")) {
								f2.setFindingId2(Integer.parseInt(request.getParameter("finding2"+i)));
								ros.setMasterFinding2Tbl(f2);
							}
							MasterFinding3Tbl f3			=	new MasterFinding3Tbl();
							if(request.getParameter("finding3"+i) != null && !request.getParameter("finding3"+i).equals("")) {
								f3.setFindingId3(Integer.parseInt(request.getParameter("finding3"+i)));
								ros.setMasterFinding3Tbl(f3);
							}
							MasterFinding4Tbl f4			=	new MasterFinding4Tbl();
							if(request.getParameter("finding4"+i) != null && !request.getParameter("finding4"+i).equals("")) {
								f4.setFindingId4(Integer.parseInt(request.getParameter("finding4"+i)));
								ros.setMasterFinding4Tbl(f4);
							}
							if(request.getParameter("duration"+i) != null && !request.getParameter("duration"+i).equals("")) {
								ros.setDuration(request.getParameter("duration"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								ros.setDescription(request.getParameter("description"+i));
							}
							ros.setDcId(pacId);
							ros.setCaptureFrom("PAC");
							rosList.add(ros);
						}
						dao.saveROSValues(rosList);
					}
					request.setAttribute("status","PreAnesthesiaCheckup Successfully Done with Id : "+pacId);
					util.updateCurrentRunningNumber(1047,year,user.getMasterServiceEntityTbl().getServiceEntityId(),pacId);
				} else {
					request.setAttribute("status","PreAnesthesiaCheckup Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Search PreAnesthesiaCheckup
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchPreAnesthesiaCheckup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PreAnesthesiaCheckupTbl> list	=	new ArrayList<PreAnesthesiaCheckupTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
		Date fromDate							=	null;
		Date toDate								=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate							=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate								=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPAC(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse	 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PreAnesthesiaCheckupTbl pa : list) {
				JsonArray row 					= 	new JsonArray();
				//PACId
				row.add(new JsonPrimitive(pa.getPacId()));
				//patient Id
				if(pa.getPatientDetailsTbl() != null && pa.getPatientDetailsTbl().getPatientId() != null) {
					row.add(new JsonPrimitive(pa.getPatientDetailsTbl().getPatientId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				if(pa.getEpisodeDetailsTbl() != null && pa.getEpisodeDetailsTbl().getEpisodeId() != null) {
					row.add(new JsonPrimitive(pa.getEpisodeDetailsTbl().getEpisodeId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(pa.getPatientDetailsTbl() != null && !pa.getPatientDetailsTbl().getFirstName().equals("")) {
					row.add(new JsonPrimitive(pa.getPatientDetailsTbl().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Gender
				if(pa.getPatientDetailsTbl() != null && pa.getPatientDetailsTbl().getMasterGenderTbl() != null) {
					row.add(new JsonPrimitive(pa.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Service
				if(pa.getMasterMaterialServiceHeaderTbl() != null) {
					row.add(new JsonPrimitive(pa.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Anesthetist
				if(pa.getEmpDetailsTblByAnesthetistId() != null) {
					row.add(new JsonPrimitive(pa.getEmpDetailsTblByAnesthetistId().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Surgeon
				if(pa.getEmpDetailsTblBySurgeonId() != null) {
					row.add(new JsonPrimitive(pa.getEmpDetailsTblBySurgeonId().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Operation date
				if(pa.getOperationDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(pa.getOperationDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 					= 	response.getWriter();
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
	
	/**
	 * To Display PreAnesthesiaCheckup
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayPreAnesthesiaCheckup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			PreAnesthesiaCheckupTbl bean		=  	(PreAnesthesiaCheckupTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList pastSurgeryList			=	new ArrayList();
			ArrayList rosList					=	new ArrayList();
			ArrayList generalList				=	new ArrayList();
			OtShedulingTbl otScheduleBean		=	new OtShedulingTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			bean.setPacId(request.getParameter("pacId"));
			bean								=	dao.getPreAnesthesiaDetailsForDisplay(bean);
			request.setAttribute("formBean",bean);
			otScheduleBean						=	dao.getPatientOTScheduleDetailsForDisplay(bean);
			request.setAttribute("otScheduleBean",otScheduleBean);
			preOpDiagList						=	dao.getPreOPDiagnosisDetails(bean);
			if(preOpDiagList != null && preOpDiagList.size() != 0) {
				request.setAttribute("preOpDiagList",preOpDiagList);
			}
			pastSurgeryList						=	dao.getPastSurgeryDetails(bean);
			if(pastSurgeryList != null && pastSurgeryList.size() != 0) {
				request.setAttribute("pastSurgeryList",pastSurgeryList);
			}
			generalList							=	dao.getGEDetails(bean.getPatientDetailsTbl().getPatientId());
			request.setAttribute("geList",generalList);
			rosList								=	dao.getROSDetails(bean.getPatientDetailsTbl().getPatientId());
			request.setAttribute("roList",rosList);		
			request.setAttribute("buttonText","update");
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
	
	/**
	 * To Update PreAnesthesiaCheckup
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updatePreAnesthesiaCheckup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PreAnesthesiaCheckupTbl bean		=  (PreAnesthesiaCheckupTbl)form;
				HttpSession userSession				=	request.getSession(false);
				int genRows							=	0;
				int rosRows							=	0;
				bean.setPacId(request.getParameter("pacId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtShedulingTbl shed					=	new OtShedulingTbl();
				if(request.getParameter("otSchedulingId") != null && request.getParameter("otSchedulingId") != "") {
					shed.setOtShedulingId(request.getParameter("otSchedulingId"));
					bean.setOtShedulingTbl(shed);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("procedureDate1") != null && !request.getParameter("procedureDate1").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("procedureDate1").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp);
				}
				bean.setIsPreviousAnesthesiaUsed(Boolean.valueOf(request.getParameter("previousAnesthesiaUsed")));
				bean.setIsThromboembolismRisk(Boolean.valueOf(request.getParameter("thermboemRisk")));
				bean.setIsPreviousAnestheticComplication(Boolean.valueOf(request.getParameter("previousAnestheticComplication")));
				MasterPeriphralPulsesTbl mpp		=	new MasterPeriphralPulsesTbl();
				if(request.getParameter("peripheralPulses") != null && request.getParameter("peripheralPulses") != "") {
					mpp.setPeriphralPulsesId(Integer.parseInt(request.getParameter("peripheralPulses")));
					bean.setMasterPeriphralPulsesTbl(mpp);
				}
				MasterOralCavityTbl moc				=	new MasterOralCavityTbl();
				if(request.getParameter("oralCavity") != null && request.getParameter("oralCavity") != "") {
					moc.setOralCavityId(Integer.parseInt(request.getParameter("oralCavity")));
					bean.setMasterOralCavityTbl(moc);
				}
				MasterMallumpattiClassessTbl mmc	=	new MasterMallumpattiClassessTbl();
				if(request.getParameter("mallumpatti") != null && request.getParameter("mallumpatti") != "") {
					mmc.setMallumpattiClassessId(Integer.parseInt(request.getParameter("mallumpatti")));
					bean.setMasterMallumpattiClassessTbl(mmc);
				}
				MasterNeckExamTbl mne				=	new MasterNeckExamTbl();
				if(request.getParameter("neckExam") != null && request.getParameter("neckExam") != "") {
					mne.setNeckExamId(Integer.parseInt(request.getParameter("neckExam")));
					bean.setMasterNeckExamTbl(mne);
				}
				MasterAnesthesiaPlanTbl map			=	new MasterAnesthesiaPlanTbl();
				if(request.getParameter("anesthesianPlan") != null && request.getParameter("anesthesianPlan") != "") {
					map.setAnesthesiaPlanId(Integer.parseInt(request.getParameter("anesthesianPlan")));
					bean.setMasterAnesthesiaPlanTbl(map);
				}
				MasterAsaClassificationTbl	mac		=	new MasterAsaClassificationTbl();
				if(request.getParameter("asaClassification") != null && request.getParameter("asaClassification") != "") {
					mac.setAsaClassificationId(Integer.parseInt(request.getParameter("asaClassification")));
					bean.setMasterAsaClassificationTbl(mac);
				}
				MasterNyhaClassificationTbl mnc		=	new MasterNyhaClassificationTbl();
				if(request.getParameter("nyhaClassifation") != null && request.getParameter("nyhaClassifation") != "") {
					mnc.setNyhaClassificationId(Integer.parseInt(request.getParameter("nyhaClassifation")));
					bean.setMasterNyhaClassificationTbl(mnc);
				}
				if(request.getParameter("assessmentNotes") != null && request.getParameter("assessmentNotes") != "") {
					bean.setAssessmentNotes(request.getParameter("assessmentNotes"));
				}
				if(request.getParameter("associatedNotes") != null && request.getParameter("associatedNotes") != "") {
					bean.setAssociatedNotes(request.getParameter("associatedNotes"));
				}
				if(request.getParameter("preOPInstructions") != null && request.getParameter("preOPInstructions") != "") {
					bean.setPreOpInstructions(request.getParameter("preOPInstructions"));
				}
				if(request.getParameter("previousAnestheticComplicationComments") != null && request.getParameter("previousAnestheticComplicationComments") != "") {
					bean.setPreviousAnestheticComplicationComments(request.getParameter("previousAnestheticComplicationComments"));
				}
				bean.setPacStatus(request.getParameter("pacStatus"));
				bean.setProceedFlag(Boolean.valueOf(request.getParameter("proceedFlag")));
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	boolean updateFlag					=	util.update(bean);
				if(updateFlag) {
					dao.deleteGEValues(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					if(!request.getParameter("generaltablelength").equals("")) {
						genRows						=	Integer.parseInt(request.getParameter("generaltablelength"));
					}
					ArrayList genList 				= 	new ArrayList();
					if(genRows != 0) {
						for(int i=1;i<=genRows;i++) {
							PatientGeneralExaminationTbl pge	=	new PatientGeneralExaminationTbl();
							pge.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							pge.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterGeneralExaminationTbl mge		=	new MasterGeneralExaminationTbl();
							if(request.getParameter("hgeneralExams"+i) != null && !request.getParameter("hgeneralExams"+i).equals("")) {
								mge.setGeneralExaminationId(Integer.parseInt(request.getParameter("hgeneralExams"+i)));
								pge.setMasterGeneralExaminationTbl(mge);
							}
							if(request.getParameter("built"+i) != null && !request.getParameter("built"+i).equals("")) {
								 pge.setBuilt(request.getParameter("built"+i));
							}
							if(request.getParameter("edema"+i) != null && !request.getParameter("edema"+i).equals("")) {
								 pge.setEdema(request.getParameter("edema"+i));
							}
							if(request.getParameter("decuThyr"+i) != null && !request.getParameter("decuThyr"+i).equals("")) {
								 pge.setDecubitusThyromegaly(request.getParameter("decuThyr"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								 pge.setDescription(request.getParameter("description"+i));
							}				
							if(request.getParameter("height"+i) != null  && !request.getParameter("height"+i).equals("")) {
								 pge.setHeight(Double.parseDouble(request.getParameter("height"+i)));
							}
							if(request.getParameter("weight"+i) != null && !request.getParameter("weight"+i).equals("")) {
								 pge.setWeight(Double.parseDouble(request.getParameter("weight"+i)));
							}
							if(request.getParameter("bmr"+i) != null && !request.getParameter("bmr"+i).equals("")) {
								 pge.setBmr(request.getParameter("bmr"+i));
							}
							if(request.getParameter("headCircum"+i) != null && !request.getParameter("headCircum"+i).equals("")) {
								 pge.setHeadCircumference(request.getParameter("headCircum"+i));
							}
							if(request.getParameter("others"+i) != null && !request.getParameter("others"+i).equals("")) {
								 pge.setOthers(request.getParameter("others"+i));
							}
							pge.setDcId(bean.getPacId());
							pge.setCaptureFrom("PAC");
							genList.add(pge);
						}
						dao.saveGEValues(genList);
					}
					dao.deleteROSValues(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					if(!request.getParameter("rostablelength").equals("")) {
						rosRows						=	Integer.parseInt(request.getParameter("rostablelength"));
					}
					ArrayList rosList 				= 	new ArrayList();
					if(rosRows != 0) {
						for(int i=1;i<=rosRows;i++) {
							PatientReviewOfSystemsTbl ros	=	new PatientReviewOfSystemsTbl();
							ros.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							ros.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterReviewSystemsTbl mrs		=	new MasterReviewSystemsTbl();
							if(request.getParameter("hross"+i) != null && !request.getParameter("hross"+i).equals("")) {
								mrs.setReviewSystemsId(Integer.parseInt(request.getParameter("hross"+i)));
								ros.setMasterReviewSystemsTbl(mrs);
							}
							MasterRosExaminationTbl mre		=	new MasterRosExaminationTbl();
							if(request.getParameter("examination"+i) != null && !request.getParameter("examination"+i).equals("")) {
								mre.setExaminationId(Integer.parseInt(request.getParameter("examination"+i)));
								ros.setMasterRosExaminationTbl(mre);
							}
							MasterAssessmentTbl mas	=	new MasterAssessmentTbl();
							if(request.getParameter("assessment"+i) != null && !request.getParameter("assessment"+i).equals("")) {
								mas.setAssesssmentId(Integer.parseInt(request.getParameter("assessment"+i)));
								ros.setMasterAssessmentTbl(mas);
							}
							MasterFinding1Tbl f1	=	new MasterFinding1Tbl();
							if(request.getParameter("finding1"+i) != null && !request.getParameter("finding1"+i).equals("")) {
								f1.setFindingId1(Integer.parseInt(request.getParameter("finding1"+i)));
								ros.setMasterFinding1Tbl(f1);
							}
							MasterFinding2Tbl f2	=	new MasterFinding2Tbl();
							if(request.getParameter("finding2"+i) != null && !request.getParameter("finding2"+i).equals("")) {
								f2.setFindingId2(Integer.parseInt(request.getParameter("finding2"+i)));
								ros.setMasterFinding2Tbl(f2);
							}
							MasterFinding3Tbl f3	=	new MasterFinding3Tbl();
							if(request.getParameter("finding3"+i) != null && !request.getParameter("finding3"+i).equals("")) {
								f3.setFindingId3(Integer.parseInt(request.getParameter("finding3"+i)));
								ros.setMasterFinding3Tbl(f3);
							}
							MasterFinding4Tbl f4	=	new MasterFinding4Tbl();
							if(request.getParameter("finding4"+i) != null && !request.getParameter("finding4"+i).equals("")) {
								f4.setFindingId4(Integer.parseInt(request.getParameter("finding4"+i)));
								ros.setMasterFinding4Tbl(f4);
							}
							if(request.getParameter("duration"+i) != null && !request.getParameter("duration"+i).equals("")) {
								ros.setDuration(request.getParameter("duration"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								ros.setDescription(request.getParameter("description"+i));
							}
							ros.setDcId(bean.getPacId());
							ros.setCaptureFrom("PAC");
							rosList.add(ros);
						}
						dao.saveROSValues(rosList);
					}
					request.setAttribute("status","PreAnesthesiaCheckup Updated Successfully with Id : "+bean.getPacId());
				} else {
					request.setAttribute("status","PreAnesthesiaCheckup Update Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Nursing PreOP
	
	/**
	 * Fetching Nursing PreOP Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchNursingPreOP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			NursingPreOpTbl bean				=  (NursingPreOpTbl)form;
			int isNursingPreOPDone				=	0;
			int isPACDone						=	0;
			boolean isPatientFit				= 	false;
			boolean flag						=	false;
			PreAnesthesiaCheckupTbl	pacBean		=	new PreAnesthesiaCheckupTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			isNursingPreOPDone					=	dao.checkNursingPreOP(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
			if(isNursingPreOPDone >= 1) {
				request.setAttribute("status","Nursing PreOP Done Today For This Patient");
				flag							=	true;
				bean							=	dao.getNursingPreOPDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId(),currentDate,dateFunction);
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				isPACDone						=	dao.checkAnesthesiaCheckUp(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
				if(isPACDone == 0) {
					request.setAttribute("status","PAC is Not Done For This Patient");
				} else {
					isPatientFit				= 	dao.getPACProceedStatus(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
					if(isPatientFit) {
						request.setAttribute("formBean",bean);
						flag						=	true;
					} else {
						request.setAttribute("status","Patient is Unfit to continue Further");
						request.setAttribute("formBean",bean);
					}
				}
			}
			if(flag) {
				pacBean							=	dao.getPreAnesthesiaDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId(),currentDate,dateFunction);
				request.setAttribute("pacBean",pacBean);
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Save NursingPreOP
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward saveNursingPreOP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				NursingPreOpTbl bean				=  (NursingPreOpTbl)form;
				HttpSession userSession				=	request.getSession(false);
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				PreAnesthesiaCheckupTbl pac			=	new PreAnesthesiaCheckupTbl();
				if(request.getParameter("pacId") != null && request.getParameter("pacId") != "") {
					pac.setPacId(request.getParameter("pacId"));
					bean.setPreAnesthesiaCheckupTbl(pac);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("opDate") != null && !request.getParameter("opDate").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("opDate").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				EmpDetailsTbl emp2					=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					emp2.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(emp2);
				}
				if(request.getParameter("partPreparation") != null && !request.getParameter("partPreparation").equals("")) {					
					bean.setPartPreparation(request.getParameter("partPreparation"));
				}
				if(request.getParameter("npo") != null && request.getParameter("npo").equalsIgnoreCase("on")) {
					bean.setIsNpo(true);
				} else {
					bean.setIsNpo(false);
				}
				if(bean.isIsNpo()) {
					if(request.getParameter("npoStartDate") != null && !request.getParameter("npoStartDate").equals("")) {					
						bean.setStartDate(util.convertStringToDateFormat(request.getParameter("npoStartDate").trim()));
					}
					String fromHour					=	"00";
					String fromMin 					= 	"00";
					if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
						fromHour					=	request.getParameter("fromHour");
					}
					if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
						fromMin						=	request.getParameter("fromMin");
					}
					bean.setStartTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
					bean.setIsAllowedSipsOfWater(Boolean.valueOf(request.getParameter("allowedwater")));
				} else {
					bean.setStartDate(null);
					bean.setStartTime(null);
					bean.setIsAllowedSipsOfWater(false);
				}
				if(request.getParameter("enemaBowelWash") != null && !request.getParameter("enemaBowelWash").equals("")) {					
					bean.setBowelWash(request.getParameter("enemaBowelWash"));
				}
				bean.setIsValuableRemoved(Boolean.valueOf(request.getParameter("valuablesRemoved")));
				bean.setIsPatientOnLifeSupportMachine(Boolean.valueOf(request.getParameter("lifeSupportMachine")));
				if(bean.isIsPatientOnLifeSupportMachine()) {
					bean.setIsVentilator(Boolean.valueOf(request.getParameter("ventilator")));
					bean.setIsIabp(Boolean.valueOf(request.getParameter("iabp")));
					bean.setIsBipap(Boolean.valueOf(request.getParameter("bipap")));
				}
				bean.setIsTracheostomy(Boolean.valueOf(request.getParameter("tracheostomy")));
				bean.setIsTractionsPo(Boolean.valueOf(request.getParameter("tractionsPop")));
				bean.setIsDrains(Boolean.valueOf(request.getParameter("drains")));
				bean.setIsUrinaryCatheter(Boolean.valueOf(request.getParameter("urinaryCatheter")));
				bean.setIsPacemaker(Boolean.valueOf(request.getParameter("paceMaker")));
				bean.setIsOthers(Boolean.valueOf(request.getParameter("others")));
				if(request.getParameter("comments") != null && !request.getParameter("comments").equals("")) {					
					bean.setComments(request.getParameter("comments"));
				}
				
				UserProfilesTbl user2	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user2.getUserName()+"-";
				if(user2.getEmpDetailsTbl()!=null && user2.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user2.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user2.getEmpDetailsTbl()!=null && user2.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user2.getEmpDetailsTbl().getFirstName();
				}
				if(user2.getEmpDetailsTbl()!=null && user2.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user2.getEmpDetailsTbl().getMiddleName();
				}
				if(user2.getEmpDetailsTbl()!=null && user2.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user2.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String preOpId						=	"";
		    	preOpId 							= 	util.getCurrentRunningNumber(1045,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setPreOpId(preOpId);
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Nursing PreOP Successfully Done with Id : "+preOpId);
					util.updateCurrentRunningNumber(1045,year,user.getMasterServiceEntityTbl().getServiceEntityId(),preOpId);
				} else {
					request.setAttribute("status","Nursing PreOP Failed");
				}
				// saving nurse Activity
				NurseActivityTbl nurseActivityBean	=	new NurseActivityTbl();		
				nurseActivityBean.setEmpDetailsTbl(bean.getEmpDetailsTblByNurseId());
				nurseActivityBean.setProcessId(preOpId); 
				nurseActivityBean.setNurseAtivityName(request.getParameter("processName"));
				util.save(nurseActivityBean);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}		
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Search NursingPreOP
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchNursingPreOP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<NursingPreOpTbl> list			=	new ArrayList<NursingPreOpTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
		Date fromDate							=	null;
		Date toDate								=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate							=	util.convertStringToDateFormat(fromDate1);
		} if(toDate1 != null && !toDate1.equals("")) {
			toDate								=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchNPO(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(NursingPreOpTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPreOpId()));		
				row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				//patient Name
				if(l.getPatientDetailsTbl() != null && !l.getPatientDetailsTbl().getFirstName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
				row.add(new JsonPrimitive(l.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				row.add(new JsonPrimitive(l.getEmpDetailsTblBySurgeonId().getFirstName()));
				row.add(new JsonPrimitive(l.getEmpDetailsTblByAnesthetistId().getFirstName()));
				if(l.getOperationDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getOperationDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	
	/**
	 * To Display NursingPreOP
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayNursingPreOP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			NursingPreOpTbl bean			=  	(NursingPreOpTbl)form;
			PreAnesthesiaCheckupTbl pacBean	=	new PreAnesthesiaCheckupTbl();
			PatientDetailsTbl pat			=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed			=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			bean.setPreOpId(request.getParameter("preOpId"));
			bean							=	dao.getNursingPreOPDetailsForDisplay(bean);
			request.setAttribute("formBean",bean);
			pacBean							=	dao.getPreAnesthesiaDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			request.setAttribute("pacBean",pacBean);
			request.setAttribute("buttonText","update");
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
	
	/**
	 * To Update NursingPreOP
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updateNursingPreOP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				NursingPreOpTbl bean				=  (NursingPreOpTbl)form;
				HttpSession userSession				=	request.getSession(false);
				bean.setPreOpId(request.getParameter("preOpId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				PreAnesthesiaCheckupTbl pac			=	new PreAnesthesiaCheckupTbl();
				if(request.getParameter("pacId") != null && request.getParameter("pacId") != "") {
					pac.setPacId(request.getParameter("pacId"));
					bean.setPreAnesthesiaCheckupTbl(pac);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("opDate") != null && !request.getParameter("opDate").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("opDate").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				EmpDetailsTbl emp2					=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					emp2.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(emp2);
				}
				if(request.getParameter("partPreparation") != null && !request.getParameter("partPreparation").equals("")) {					
					bean.setPartPreparation(request.getParameter("partPreparation"));
				}
				if(request.getParameter("npo") != null && request.getParameter("npo").equalsIgnoreCase("on")) {
					bean.setIsNpo(true);
				} else {
					bean.setIsNpo(false);
				}
				if(bean.isIsNpo()) {
					if(request.getParameter("npoStartDate") != null && !request.getParameter("npoStartDate").equals("")) {					
						bean.setStartDate(util.convertStringToDateFormat(request.getParameter("npoStartDate").trim()));
					}
					String fromHour					=	"00";
					String fromMin 					= 	"00";
					if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
						fromHour					=	request.getParameter("fromHour");
					}
					if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
						fromMin						=	request.getParameter("fromMin");
					}
					bean.setStartTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
					bean.setIsAllowedSipsOfWater(Boolean.valueOf(request.getParameter("allowedwater")));
				} else {
					bean.setStartDate(null);
					bean.setStartTime(null);
					bean.setIsAllowedSipsOfWater(false);
				}
				if(request.getParameter("enemaBowelWash") != null && !request.getParameter("enemaBowelWash").equals("")) {					
					bean.setBowelWash(request.getParameter("enemaBowelWash"));
				}
				bean.setIsValuableRemoved(Boolean.valueOf(request.getParameter("valuablesRemoved")));
				bean.setIsPatientOnLifeSupportMachine(Boolean.valueOf(request.getParameter("lifeSupportMachine")));
				if(bean.isIsPatientOnLifeSupportMachine()) {
					bean.setIsVentilator(Boolean.valueOf(request.getParameter("ventilator")));
					bean.setIsIabp(Boolean.valueOf(request.getParameter("iabp")));
					bean.setIsBipap(Boolean.valueOf(request.getParameter("bipap")));
				}
				bean.setIsTracheostomy(Boolean.valueOf(request.getParameter("tracheostomy")));
				bean.setIsTractionsPo(Boolean.valueOf(request.getParameter("tractionsPop")));
				bean.setIsDrains(Boolean.valueOf(request.getParameter("drains")));
				bean.setIsUrinaryCatheter(Boolean.valueOf(request.getParameter("urinaryCatheter")));
				bean.setIsPacemaker(Boolean.valueOf(request.getParameter("paceMaker")));
				bean.setIsOthers(Boolean.valueOf(request.getParameter("others")));
				if(request.getParameter("comments") != null && !request.getParameter("comments").equals("")) {					
					bean.setComments(request.getParameter("comments"));
				}
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	boolean updateFlag					=	util.update(bean);
		    	if(updateFlag) {
					request.setAttribute("status","Nursing PreOP Updated Successfully Done with Id : "+bean.getPreOpId());
				} else {
					request.setAttribute("status","Nursing PreOP Updation Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			} 	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Nursing PreOP CheckList
	
	public ActionForward fetchOTPOADetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			OtPoaTbl bean						=  (OtPoaTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList pastSurgeryList			=	new ArrayList();
			ArrayList rosList					=	new ArrayList();
			ArrayList generalList				=	new ArrayList();
			int isPOCheckListDone				=	0;
			int isPoaDone						=	0;
			boolean	flag						=	false;
			PreAnesthesiaCheckupTbl pacBean		=	new PreAnesthesiaCheckupTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && request.getParameter("episodeId") != ""){
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
			}
			isPoaDone							=	dao.checkPOADone(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
			if(isPoaDone >= 1) {
				request.setAttribute("status","POA is Already Done Today For This Patient");
				flag							=	true;
				bean							=	dao.getPOADetails(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				isPOCheckListDone				=	dao.checkNursingPreOPCheckList(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
				if(isPOCheckListDone == 0) {
					request.setAttribute("status","Nursing PreopCheckList is Not Checked For This Patient");
				} else {
					request.setAttribute("formBean",bean);
					flag						=	true;
				}
			}
			if(flag) {
				rosList							=	dao.getROSDetails(bean.getPatientDetailsTbl().getPatientId());
				request.setAttribute("roList",rosList);
				generalList						=	dao.getGEDetails(bean.getPatientDetailsTbl().getPatientId());
				request.setAttribute("geList",generalList);
				pacBean							=	dao.getPreAnesthesiaDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId(),currentDate,dateFunction);
				request.setAttribute("pacBean",pacBean);
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				pastSurgeryList					=	dao.getPastSurgeryDetails(bean);
				if(pastSurgeryList != null && pastSurgeryList.size() != 0) {
					request.setAttribute("pastSurgeryList",pastSurgeryList);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Save PreOperativeAssessment
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward savePreOperativeAssessment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				OtPoaTbl bean						=  (OtPoaTbl)form;
				HttpSession userSession				=	request.getSession(false);
				int genRows							=	0;
				int rosRows							=	0;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				NursingPreOpTbl pocl				=	new NursingPreOpTbl();
				if(request.getParameter("preOpId") != null && request.getParameter("preOpId") != "") {
					pocl.setPreOpId(request.getParameter("preOpId"));
					bean.setNursingPreOpTbl(pocl);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("procedureDate1") != null && !request.getParameter("procedureDate1").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("procedureDate1").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				EmpDetailsTbl emp2					=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					emp2.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(emp2);
				}
				EmpDetailsTbl emp3					=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					emp3.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(emp3);
				}
				bean.setIsPreviousAnesthesiaUsed(Boolean.valueOf(request.getParameter("previousAnesthesiaUsed")));
				bean.setIsThromboembolismRisk(Boolean.valueOf(request.getParameter("thermboemRisk")));		
				bean.setIsPreviousAnestheticComplication(Boolean.valueOf(request.getParameter("previousAnestheticComplication")));
				MasterPeriphralPulsesTbl mpp		=	new MasterPeriphralPulsesTbl();
				if(request.getParameter("peripheralPulses") != null && request.getParameter("peripheralPulses") != "") {
					mpp.setPeriphralPulsesId(Integer.parseInt(request.getParameter("peripheralPulses")));
					bean.setMasterPeriphralPulsesTbl(mpp);
				}
				MasterOralCavityTbl moc				=	new MasterOralCavityTbl();
				if(request.getParameter("oralCavity") != null && request.getParameter("oralCavity") != "") {
					moc.setOralCavityId(Integer.parseInt(request.getParameter("oralCavity")));
					bean.setMasterOralCavityTbl(moc);
				}
				MasterMallumpattiClassessTbl mmc	=	new MasterMallumpattiClassessTbl();
				if(request.getParameter("mallumpatti") != null && request.getParameter("mallumpatti") != "") {
					mmc.setMallumpattiClassessId(Integer.parseInt(request.getParameter("mallumpatti")));
					bean.setMasterMallumpattiClassessTbl(mmc);
				}
				MasterNeckExamTbl mne				=	new MasterNeckExamTbl();
				if(request.getParameter("neckExam") != null && request.getParameter("neckExam") != "") {
					mne.setNeckExamId(Integer.parseInt(request.getParameter("neckExam")));
					bean.setMasterNeckExamTbl(mne);
				}
				MasterAnesthesiaPlanTbl map			=	new MasterAnesthesiaPlanTbl();
				if(request.getParameter("anesthesianPlan") != null && request.getParameter("anesthesianPlan") != "") {
					map.setAnesthesiaPlanId(Integer.parseInt(request.getParameter("anesthesianPlan")));
					bean.setMasterAnesthesiaPlanTbl(map);
				}
				MasterAsaClassificationTbl	mac		=	new MasterAsaClassificationTbl();
				if(request.getParameter("asaClassification") != null && request.getParameter("asaClassification") != "") {
					mac.setAsaClassificationId(Integer.parseInt(request.getParameter("asaClassification")));
					bean.setMasterAsaClassificationTbl(mac);
				}
				MasterNyhaClassificationTbl mnc		=	new MasterNyhaClassificationTbl();
				if(request.getParameter("nyhaClassifation") != null && request.getParameter("nyhaClassifation") != "") {
					mnc.setNyhaClassificationId(Integer.parseInt(request.getParameter("nyhaClassifation")));
					bean.setMasterNyhaClassificationTbl(mnc);
				}
				if(request.getParameter("assessmentNotes") != null && request.getParameter("assessmentNotes") != "") {
					bean.setAssessmentNotes(request.getParameter("assessmentNotes"));
				}
				if(request.getParameter("associatedNotes") != null && request.getParameter("associatedNotes") != "") {
					bean.setAssociatedNotes(request.getParameter("associatedNotes"));
				}
				if(request.getParameter("preOPInstructions") != null && request.getParameter("preOPInstructions") != "") {
					bean.setPreOpInstructions(request.getParameter("preOPInstructions"));
				}
				if(request.getParameter("previousAnestheticComplicationComments") != null && request.getParameter("previousAnestheticComplicationComments") != "") {
					bean.setPreviousAnestheticComplicationComments(request.getParameter("previousAnestheticComplicationComments"));
				}
				bean.setPacStatus(request.getParameter("pacStatus"));
				bean.setPoaStatus(request.getParameter("poaStatus"));
				
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String otId							=	"";
		    	otId 								= 	util.getCurrentRunningNumber(1051,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setOtId(otId);
		    	boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					dao.deleteGEValues(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					if(!request.getParameter("generaltablelength").equals("")) {
						genRows						=	Integer.parseInt(request.getParameter("generaltablelength"));
					}
					ArrayList genList 				= 	new ArrayList();
					if(genRows != 0) {
						for(int i=1;i<=genRows;i++) {
							PatientGeneralExaminationTbl pge	=	new PatientGeneralExaminationTbl();
							pge.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							pge.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterGeneralExaminationTbl mge		=	new MasterGeneralExaminationTbl();
							if(request.getParameter("hgeneralExams"+i) != null && !request.getParameter("hgeneralExams"+i).equals("")) {
								mge.setGeneralExaminationId(Integer.parseInt(request.getParameter("hgeneralExams"+i)));
								pge.setMasterGeneralExaminationTbl(mge);
							}
							if(request.getParameter("built"+i) != null && !request.getParameter("built"+i).equals("")) {
								 pge.setBuilt(request.getParameter("built"+i));
							}
							if(request.getParameter("edema"+i) != null && !request.getParameter("edema"+i).equals("")) {
								 pge.setEdema(request.getParameter("edema"+i));
							}
							if(request.getParameter("decuThyr"+i) != null && !request.getParameter("decuThyr"+i).equals("")) {
								 pge.setDecubitusThyromegaly(request.getParameter("decuThyr"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								 pge.setDescription(request.getParameter("description"+i));
							}				
							if(request.getParameter("height"+i) != null && !request.getParameter("height"+i).equals("")) {
								 pge.setHeight(Double.parseDouble(request.getParameter("height"+i)));
							}
							if(request.getParameter("weight"+i) != null && !request.getParameter("weight"+i).equals("")) {
								 pge.setWeight(Double.parseDouble(request.getParameter("weight"+i)));
							}
							if(request.getParameter("bmr"+i) != null && !request.getParameter("bmr"+i).equals("")) {
								 pge.setBmr(request.getParameter("bmr"+i));
							}
							if(request.getParameter("headCircum"+i) != null && !request.getParameter("headCircum"+i).equals("")) {
								 pge.setHeadCircumference(request.getParameter("headCircum"+i));
							}
							if(request.getParameter("others"+i) != null && !request.getParameter("others"+i).equals("")) {
								 pge.setOthers(request.getParameter("others"+i));
							}
							pge.setDcId(bean.getOtId());
							pge.setCaptureFrom("POA");
							genList.add(pge);
						}
						dao.saveGEValues(genList);
					}
					dao.deleteROSValues(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					if(!request.getParameter("rostablelength").equals("")) {
						rosRows						=	Integer.parseInt(request.getParameter("rostablelength"));
					}
					ArrayList rosList 				= 	new ArrayList();
					if(rosRows != 0) {
						for(int i=1;i<=rosRows;i++) {
							PatientReviewOfSystemsTbl ros	=	new PatientReviewOfSystemsTbl();
							ros.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							ros.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterReviewSystemsTbl mrs		=	new MasterReviewSystemsTbl();
							if(request.getParameter("hross"+i) != null && !request.getParameter("hross"+i).equals("")) {
								mrs.setReviewSystemsId(Integer.parseInt(request.getParameter("hross"+i)));
								ros.setMasterReviewSystemsTbl(mrs);
							}
							MasterRosExaminationTbl mre		=	new MasterRosExaminationTbl();
							if(request.getParameter("examination"+i) != null && !request.getParameter("examination"+i).equals("")) {
								mre.setExaminationId(Integer.parseInt(request.getParameter("examination"+i)));
								ros.setMasterRosExaminationTbl(mre);
							}
							MasterAssessmentTbl mas	=	new MasterAssessmentTbl();
							if(request.getParameter("assessment"+i) != null && !request.getParameter("assessment"+i).equals("")) {
								mas.setAssesssmentId(Integer.parseInt(request.getParameter("assessment"+i)));
								ros.setMasterAssessmentTbl(mas);
							}
							MasterFinding1Tbl f1	=	new MasterFinding1Tbl();
							if(request.getParameter("finding1"+i) != null && !request.getParameter("finding1"+i).equals("")) {
								f1.setFindingId1(Integer.parseInt(request.getParameter("finding1"+i)));
								ros.setMasterFinding1Tbl(f1);
							}
							MasterFinding2Tbl f2	=	new MasterFinding2Tbl();
							if(request.getParameter("finding2"+i) != null && !request.getParameter("finding2"+i).equals("")) {
								f2.setFindingId2(Integer.parseInt(request.getParameter("finding2"+i)));
								ros.setMasterFinding2Tbl(f2);
							}
							MasterFinding3Tbl f3	=	new MasterFinding3Tbl();
							if(request.getParameter("finding3"+i) != null && !request.getParameter("finding3"+i).equals("")) {
								f3.setFindingId3(Integer.parseInt(request.getParameter("finding3"+i)));
								ros.setMasterFinding3Tbl(f3);
							}
							MasterFinding4Tbl f4	=	new MasterFinding4Tbl();
							if(request.getParameter("finding4"+i) != null && !request.getParameter("finding4"+i).equals("")) {
								f4.setFindingId4(Integer.parseInt(request.getParameter("finding4"+i)));
								ros.setMasterFinding4Tbl(f4);
							}
							if(request.getParameter("duration"+i) != null && !request.getParameter("duration"+i).equals("")) {
								ros.setDuration(request.getParameter("duration"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								ros.setDescription(request.getParameter("description"+i));
							}
							ros.setDcId(bean.getOtId());
							ros.setCaptureFrom("POA");
							rosList.add(ros);
						}
						dao.saveROSValues(rosList);
					}
					request.setAttribute("status","PreOperativeAssessment Successfully Done with Id : "+otId);
					util.updateCurrentRunningNumber(1051,year,user.getMasterServiceEntityTbl().getServiceEntityId(),otId);
				} else {
					request.setAttribute("status","PreOperativeAssessment Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Search PreOperativeAssessment
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchPreOperativeAssessment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<OtPoaTbl> list				=	new ArrayList<OtPoaTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
		Date fromDate							=	null;
		Date toDate								=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate							=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate								=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPOA(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(OtPoaTbl po : list) {
				JsonArray row 					= 	new JsonArray();
				//OtId
				row.add(new JsonPrimitive(po.getOtId()));
				//patient Id
				if(po.getPatientDetailsTbl() != null && po.getPatientDetailsTbl().getPatientId() != null) {
					row.add(new JsonPrimitive(po.getPatientDetailsTbl().getPatientId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				if(po.getEpisodeDetailsTbl() != null && po.getEpisodeDetailsTbl().getEpisodeId() != null) {
					row.add(new JsonPrimitive(po.getEpisodeDetailsTbl().getEpisodeId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(po.getPatientDetailsTbl() != null && !po.getPatientDetailsTbl().getFirstName().equals("")) {
					row.add(new JsonPrimitive(po.getPatientDetailsTbl().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Gender
				if(po.getPatientDetailsTbl() != null && po.getPatientDetailsTbl().getMasterGenderTbl() != null) {
					row.add(new JsonPrimitive(po.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Service
				if(po.getMasterMaterialServiceHeaderTbl() != null) {
					row.add(new JsonPrimitive(po.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Anesthetist
				if(po.getEmpDetailsTblByAnesthetistId() != null) {
					row.add(new JsonPrimitive(po.getEmpDetailsTblByAnesthetistId().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Surgeon
				if(po.getEmpDetailsTblBySurgeonId() != null) {
					row.add(new JsonPrimitive(po.getEmpDetailsTblBySurgeonId().getFirstName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Operation date
				if(po.getOperationDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(po.getOperationDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 					= 	response.getWriter();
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
	
	/**
	 * To Display PreOperativeAssessment
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayPreOperativeAssessment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			OtPoaTbl bean						=  (OtPoaTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList pastSurgeryList			=	new ArrayList();
			ArrayList rosList					=	new ArrayList();
			ArrayList generalList				=	new ArrayList();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			bean.setOtId(request.getParameter("otId"));
			bean								=	dao.getPOADetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getOtId());
			request.setAttribute("formBean",bean);
			preOpDiagList						=	dao.getPreOPDiagnosisDetails(bean);
			if(preOpDiagList != null && preOpDiagList.size() != 0) {
				request.setAttribute("preOpDiagList",preOpDiagList);
			}
			pastSurgeryList						=	dao.getPastSurgeryDetails(bean);
			if(pastSurgeryList != null && pastSurgeryList.size() != 0) {
				request.setAttribute("pastSurgeryList",pastSurgeryList);
			}
			generalList							=	dao.getGEDetails(bean.getPatientDetailsTbl().getPatientId());
			request.setAttribute("geList",generalList);
			rosList								=	dao.getROSDetails(bean.getPatientDetailsTbl().getPatientId());
			request.setAttribute("roList",rosList);
			request.setAttribute("buttonText","update");
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * To Update PreOperativeAssessment
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updatePreOperativeAssessment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				OtPoaTbl bean						=  (OtPoaTbl)form;
				HttpSession userSession				=	request.getSession(false);
				int genRows							=	0;
				int rosRows							=	0;
				bean.setOtId(request.getParameter("otId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				NursingPreOpTbl pocl				=	new NursingPreOpTbl();
				if(request.getParameter("preOpId") != null && request.getParameter("preOpId") != "") {
					pocl.setPreOpId(request.getParameter("preOpId"));
					bean.setNursingPreOpTbl(pocl);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("procedureDate1") != null && !request.getParameter("procedureDate1").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("procedureDate1").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				EmpDetailsTbl emp2					=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					emp2.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(emp2);
				}
				EmpDetailsTbl emp3					=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					emp3.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(emp3);
				}
				bean.setIsPreviousAnesthesiaUsed(Boolean.valueOf(request.getParameter("previousAnesthesiaUsed")));
				bean.setIsThromboembolismRisk(Boolean.valueOf(request.getParameter("thermboemRisk")));
				bean.setIsPreviousAnestheticComplication(Boolean.valueOf(request.getParameter("previousAnestheticComplication")));
				MasterPeriphralPulsesTbl mpp		=	new MasterPeriphralPulsesTbl();
				if(request.getParameter("peripheralPulses") != null && request.getParameter("peripheralPulses") != "") {
					mpp.setPeriphralPulsesId(Integer.parseInt(request.getParameter("peripheralPulses")));
					bean.setMasterPeriphralPulsesTbl(mpp);
				}
				MasterOralCavityTbl moc				=	new MasterOralCavityTbl();
				if(request.getParameter("oralCavity") != null && request.getParameter("oralCavity") != "") {
					moc.setOralCavityId(Integer.parseInt(request.getParameter("oralCavity")));
					bean.setMasterOralCavityTbl(moc);
				}
				MasterMallumpattiClassessTbl mmc	=	new MasterMallumpattiClassessTbl();
				if(request.getParameter("mallumpatti") != null && request.getParameter("mallumpatti") != "") {
					mmc.setMallumpattiClassessId(Integer.parseInt(request.getParameter("mallumpatti")));
					bean.setMasterMallumpattiClassessTbl(mmc);
				}
				MasterNeckExamTbl mne				=	new MasterNeckExamTbl();
				if(request.getParameter("neckExam") != null && request.getParameter("neckExam") != "") {
					mne.setNeckExamId(Integer.parseInt(request.getParameter("neckExam")));
					bean.setMasterNeckExamTbl(mne);
				}
				MasterAnesthesiaPlanTbl map			=	new MasterAnesthesiaPlanTbl();
				if(request.getParameter("anesthesianPlan") != null && request.getParameter("anesthesianPlan") != "") {
					map.setAnesthesiaPlanId(Integer.parseInt(request.getParameter("anesthesianPlan")));
					bean.setMasterAnesthesiaPlanTbl(map);
				}
				MasterAsaClassificationTbl	mac		=	new MasterAsaClassificationTbl();
				if(request.getParameter("asaClassification") != null && request.getParameter("asaClassification") != "") {
					mac.setAsaClassificationId(Integer.parseInt(request.getParameter("asaClassification")));
					bean.setMasterAsaClassificationTbl(mac);
				}
				MasterNyhaClassificationTbl mnc		=	new MasterNyhaClassificationTbl();
				if(request.getParameter("nyhaClassifation") != null && request.getParameter("nyhaClassifation") != "") {
					mnc.setNyhaClassificationId(Integer.parseInt(request.getParameter("nyhaClassifation")));
					bean.setMasterNyhaClassificationTbl(mnc);
				}
				if(request.getParameter("assessmentNotes") != null && request.getParameter("assessmentNotes") != "") {
					bean.setAssessmentNotes(request.getParameter("assessmentNotes"));
				}
				if(request.getParameter("associatedNotes") != null && request.getParameter("associatedNotes") != "") {
					bean.setAssociatedNotes(request.getParameter("associatedNotes"));
				}
				if(request.getParameter("preOPInstructions") != null && request.getParameter("preOPInstructions") != "") {
					bean.setPreOpInstructions(request.getParameter("preOPInstructions"));
				}
				if(request.getParameter("previousAnestheticComplicationComments") != null && request.getParameter("previousAnestheticComplicationComments") != "") {
					bean.setPreviousAnestheticComplicationComments(request.getParameter("previousAnestheticComplicationComments"));
				}
				bean.setPacStatus(request.getParameter("pacStatus"));
				bean.setPoaStatus(request.getParameter("poaStatus"));
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	boolean updateFlag					=	util.update(bean);
				if(updateFlag) {
					dao.deleteGEValues(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					if(!request.getParameter("generaltablelength").equals("")) {
						genRows						=	Integer.parseInt(request.getParameter("generaltablelength"));
					}
					ArrayList genList 				= 	new ArrayList();
					if(genRows != 0) {
						for(int i=1;i<=genRows;i++) {
							PatientGeneralExaminationTbl pge	=	new PatientGeneralExaminationTbl();
							pge.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							pge.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterGeneralExaminationTbl mge		=	new MasterGeneralExaminationTbl();
							if(request.getParameter("hgeneralExams"+i) != null && !request.getParameter("hgeneralExams"+i).equals("")) {
								mge.setGeneralExaminationId(Integer.parseInt(request.getParameter("hgeneralExams"+i)));
								pge.setMasterGeneralExaminationTbl(mge);
							}
							if(request.getParameter("built"+i) != null && !request.getParameter("built"+i).equals("")) {
								 pge.setBuilt(request.getParameter("built"+i));
							}
							if(request.getParameter("edema"+i) != null && !request.getParameter("edema"+i).equals("")) {
								 pge.setEdema(request.getParameter("edema"+i));
							}
							if(request.getParameter("decuThyr"+i) != null && !request.getParameter("decuThyr"+i).equals("")) {
								 pge.setDecubitusThyromegaly(request.getParameter("decuThyr"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								 pge.setDescription(request.getParameter("description"+i));
							}				
							if(request.getParameter("height"+i) != null  && !request.getParameter("height"+i).equals("")) {
								 pge.setHeight(Double.parseDouble(request.getParameter("height"+i)));
							}
							if(request.getParameter("weight"+i) != null && !request.getParameter("weight"+i).equals("")) {
								 pge.setWeight(Double.parseDouble(request.getParameter("weight"+i)));
							}
							if(request.getParameter("bmr"+i) != null && !request.getParameter("bmr"+i).equals("")) {
								 pge.setBmr(request.getParameter("bmr"+i));
							}
							if(request.getParameter("headCircum"+i) != null && !request.getParameter("headCircum"+i).equals("")) {
								 pge.setHeadCircumference(request.getParameter("headCircum"+i));
							}
							if(request.getParameter("others"+i) != null && !request.getParameter("others"+i).equals("")) {
								 pge.setOthers(request.getParameter("others"+i));
							}
							pge.setDcId(bean.getOtId());
							pge.setCaptureFrom("POA");
							genList.add(pge);
						}
						dao.saveGEValues(genList);
					}
					dao.deleteROSValues(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					if(!request.getParameter("rostablelength").equals("")) {
						rosRows						=	Integer.parseInt(request.getParameter("rostablelength"));
					}
					ArrayList rosList 				= 	new ArrayList();
					if(rosRows != 0) {
						for(int i=1;i<=rosRows;i++) {
							PatientReviewOfSystemsTbl ros	=	new PatientReviewOfSystemsTbl();
							ros.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							ros.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
							MasterReviewSystemsTbl mrs		=	new MasterReviewSystemsTbl();
							if(request.getParameter("hross"+i) != null && !request.getParameter("hross"+i).equals("")) {
								mrs.setReviewSystemsId(Integer.parseInt(request.getParameter("hross"+i)));
								ros.setMasterReviewSystemsTbl(mrs);
							}
							MasterRosExaminationTbl mre		=	new MasterRosExaminationTbl();
							if(request.getParameter("examination"+i) != null && !request.getParameter("examination"+i).equals("")) {
								mre.setExaminationId(Integer.parseInt(request.getParameter("examination"+i)));
								ros.setMasterRosExaminationTbl(mre);
							}
							MasterAssessmentTbl mas	=	new MasterAssessmentTbl();
							if(request.getParameter("assessment"+i) != null && !request.getParameter("assessment"+i).equals("")) {
								mas.setAssesssmentId(Integer.parseInt(request.getParameter("assessment"+i)));
								ros.setMasterAssessmentTbl(mas);
							}
							MasterFinding1Tbl f1	=	new MasterFinding1Tbl();
							if(request.getParameter("finding1"+i) != null && !request.getParameter("finding1"+i).equals("")) {
								f1.setFindingId1(Integer.parseInt(request.getParameter("finding1"+i)));
								ros.setMasterFinding1Tbl(f1);
							}
							MasterFinding2Tbl f2	=	new MasterFinding2Tbl();
							if(request.getParameter("finding2"+i) != null && !request.getParameter("finding2"+i).equals("")) {
								f2.setFindingId2(Integer.parseInt(request.getParameter("finding2"+i)));
								ros.setMasterFinding2Tbl(f2);
							}
							MasterFinding3Tbl f3	=	new MasterFinding3Tbl();
							if(request.getParameter("finding3"+i) != null && !request.getParameter("finding3"+i).equals("")) {
								f3.setFindingId3(Integer.parseInt(request.getParameter("finding3"+i)));
								ros.setMasterFinding3Tbl(f3);
							}
							MasterFinding4Tbl f4	=	new MasterFinding4Tbl();
							if(request.getParameter("finding4"+i) != null && !request.getParameter("finding4"+i).equals("")) {
								f4.setFindingId4(Integer.parseInt(request.getParameter("finding4"+i)));
								ros.setMasterFinding4Tbl(f4);
							}
							if(request.getParameter("duration"+i) != null && !request.getParameter("duration"+i).equals("")) {
								ros.setDuration(request.getParameter("duration"+i));
							}
							if(request.getParameter("description"+i) != null && !request.getParameter("description"+i).equals("")) {
								ros.setDescription(request.getParameter("description"+i));
							}
							ros.setDcId(bean.getOtId());
							ros.setCaptureFrom("POA");
							rosList.add(ros);
						}
						dao.saveROSValues(rosList);
					}
					request.setAttribute("status","PreOperativeAssessment Updated Successfully with Id : "+bean.getOtId());
				} else {
					request.setAttribute("status","PreOperativeAssessment Update Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Nursing IntraOP CheckList
	
	/**
	 * Fetching Nursing IntraOP CheckList Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchNursingIntraOPCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			IntraOpCheckListTbl bean			=  (IntraOpCheckListTbl)form;
			int isNursingIntraOPCheckListDone	=	0;
			int isPOADone						=	0;
			boolean isPatientFit				= 	false;
			OtPoaTbl poaBean					=	new OtPoaTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	 new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			isNursingIntraOPCheckListDone		=	dao.checkNursingIntraOPCheckList(bean.getPatientDetailsTbl().getPatientId());
			if(isNursingIntraOPCheckListDone >= 1) {
				request.setAttribute("status","Nursing IntraOP CheckList Done Today For This Patient");
				bean							=	dao.getNursingIntraOPCheckListDetails(bean.getPatientDetailsTbl().getPatientId());
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				isPOADone						=	dao.checkPOADone(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
				if(isPOADone == 0) {
					request.setAttribute("status","POA is Not Done For This Patient");
				} else {
					isPatientFit				= 	dao.getPOAPatientStatus(bean.getPatientDetailsTbl().getPatientId());
					if(isPatientFit) {
						request.setAttribute("formBean",bean);
						poaBean					=	dao.getPOADetails(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
						request.setAttribute("poaBean",poaBean);
					} else {
						request.setAttribute("status","Patient is Unfit to continue Further");
						request.setAttribute("formBean",bean);
					}
				}
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
		
	/**
	 * To Save NursingIntraOP CheckList
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward saveNursingIntraOPCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				IntraOpCheckListTbl bean			=  (IntraOpCheckListTbl)form;
				HttpSession userSession				=	request.getSession(false);
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl poa						=	new OtPoaTbl();
				if(request.getParameter("otId") != null && request.getParameter("otId") != "") {
					poa.setOtId(request.getParameter("otId"));
					bean.setOtPoaTbl(poa);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("procedureDate") != null && !request.getParameter("procedureDate").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("procedureDate").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				EmpDetailsTbl emp2					=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					emp2.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(emp2);
				}
				EmpDetailsTbl emp3					=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					emp3.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(emp3);
				}
				String fromHour						=	"00";
				String fromMin 						= 	"00";
				if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
					fromHour						=	request.getParameter("fromHour");
				}
				if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
					fromMin							=	request.getParameter("fromMin");
				}
				bean.setOperationStartTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
				String toHour						=	"00";
				String toMin						=	"00";
				if(request.getParameter("toHour") != null && request.getParameter("toHour") != "") {
					toHour							=	request.getParameter("toHour");
				}
				if(request.getParameter("toMin") != null && request.getParameter("toMin") != "") {
					toMin							=	request.getParameter("toMin");
				}
				bean.setOperationEndTime(timeFormatter.parse(toHour.concat(":").concat(toMin).concat(":").concat("00")));
				if(request.getParameter("idBandon") != null && request.getParameter("idBandon").equalsIgnoreCase("on")) {
					bean.setIsIdBandOn(true);
				} else {
					bean.setIsIdBandOn(false);
				}
				if(request.getParameter("allergyBandon") != null && request.getParameter("allergyBandon").equalsIgnoreCase("on")) {
					bean.setIsAllergyBandOn(true);
				} else {
					bean.setIsAllergyBandOn(false);
				}
				if(request.getParameter("bloodArranged") != null && request.getParameter("bloodArranged").equalsIgnoreCase("on")) {
					bean.setIsBloodArranged(true);
				} else {
					bean.setIsBloodArranged(false);
				}
				if(request.getParameter("consentTaken") != null && request.getParameter("consentTaken").equalsIgnoreCase("on")) {
					bean.setIsConsentTaken(true);
				} else {
					bean.setIsConsentTaken(false);
				}
				if(request.getParameter("bowelWashGiven") != null && request.getParameter("bowelWashGiven").equalsIgnoreCase("on")) {
					bean.setIsBowelWashGiven(true);
				} else {
					bean.setIsBowelWashGiven(false);
				}
				if(request.getParameter("investigationDone") != null && request.getParameter("investigationDone").equalsIgnoreCase("on")) {
					bean.setIsInvestigationDone(true);
				} else {
					bean.setIsInvestigationDone(false);
				}
				if(request.getParameter("npo") != null && request.getParameter("npo").equalsIgnoreCase("on")) {
					bean.setIsNpo(true);
				} else {
					bean.setIsNpo(false);
				}
				if(request.getParameter("pacDone") != null && request.getParameter("pacDone").equalsIgnoreCase("on")) {
					bean.setIsPacDone(true);
				} else {
					bean.setIsPacDone(false);
				}			
				if(request.getParameter("partPreparationDone") != null && request.getParameter("partPreparationDone").equalsIgnoreCase("on")) {
					bean.setIsPartPreparationDone(true);
				} else {
					bean.setIsPartPreparationDone(false);
				}
				if(request.getParameter("medicalClearenceObtained") != null && request.getParameter("medicalClearenceObtained").equalsIgnoreCase("on")) {
					bean.setIsMedicalClearanceObtained(true);
				} else {
					bean.setIsMedicalClearanceObtained(false);
				}
				if(request.getParameter("preOPMedicationGiven") != null && request.getParameter("preOPMedicationGiven").equalsIgnoreCase("on")) {
					bean.setIsPreOpMedicationGiven(true);
				} else {
					bean.setIsPreOpMedicationGiven(false);
				}
				if(request.getParameter("siteMarkingDone") != null && request.getParameter("siteMarkingDone").equalsIgnoreCase("on")) {
					bean.setIsSiteMarkingDone(true);
				} else {
					bean.setIsSiteMarkingDone(false);
				}
				if(request.getParameter("valublesRemoved") != null && request.getParameter("valublesRemoved").equalsIgnoreCase("on")) {
					bean.setIsValuableRemoved(true);
				} else {
					bean.setIsValuableRemoved(false);
				}
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String intraOpCheckListId			=	"";
		    	intraOpCheckListId 					= 	util.getCurrentRunningNumber(1050,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setIntraOpCheckListId(intraOpCheckListId);
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Nursing IntraOP CheckList Successfully Done with Id : "+intraOpCheckListId);
					util.updateCurrentRunningNumber(1050,year,user.getMasterServiceEntityTbl().getServiceEntityId(),intraOpCheckListId);
					// saving nurse Activity
					NurseActivityTbl nurseActivityBean	=	new NurseActivityTbl();		
					nurseActivityBean.setEmpDetailsTbl(bean.getEmpDetailsTblByNurseId());
					nurseActivityBean.setProcessId(intraOpCheckListId); 
					nurseActivityBean.setNurseAtivityName(request.getParameter("processName"));
					util.save(nurseActivityBean);
				} else {
					request.setAttribute("status","Nursing IntraOP CheckList Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
		
	/**
	 * To Display NursingIntraOP CheckList
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayNursingIntraOPCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			IntraOpCheckListTbl bean			=  	(IntraOpCheckListTbl)form;
			ArrayList nioCheckList 				=	new ArrayList();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			bean.setIntraOpCheckListId(request.getParameter("intraOpCheckListId"));
			nioCheckList						=	dao.getNursingIntraOPCheckListDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			if(nioCheckList != null && nioCheckList.size() != 0) {
				Iterator itr					=	nioCheckList.iterator();
				while(itr.hasNext()) {
					IntraOpCheckListTbl nioBean	=	(IntraOpCheckListTbl)itr.next();
					request.setAttribute("formBean",nioBean);
				}
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Nursing IntraOP CheckList Not Done For This Patient");
				request.setAttribute("formBean",bean);
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update NursingPreOP CheckList
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updateNursingIntraOPCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				IntraOpCheckListTbl bean			=  (IntraOpCheckListTbl)form;
				HttpSession userSession				=	request.getSession(false);
				bean.setIntraOpCheckListId(request.getParameter("intraOpCheckListId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl poa						=	new OtPoaTbl();
				if(request.getParameter("otId") != null && request.getParameter("otId") != "") {
					poa.setOtId(request.getParameter("otId"));
					bean.setOtPoaTbl(poa);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				if(request.getParameter("procedureDate") != null && !request.getParameter("procedureDate").equals("")) {
					Date operationDate				=	util.convertStringToDateFormat(request.getParameter("procedureDate").trim());
					bean.setOperationDate(operationDate);
				}
				EmpDetailsTbl emp					=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					emp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(emp);
				}
				EmpDetailsTbl emp1					=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					emp1.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(emp1);
				}
				EmpDetailsTbl emp2					=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					emp2.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(emp2);
				}
				EmpDetailsTbl emp3					=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					emp3.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(emp3);
				}
				String fromHour						=	"00";
				String fromMin 						= 	"00";
				if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
					fromHour						=	request.getParameter("fromHour");
				}
				if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
					fromMin							=	request.getParameter("fromMin");
				}
				bean.setOperationStartTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
				String toHour						=	"00";
				String toMin						=	"00";
				if(request.getParameter("toHour") != null && request.getParameter("toHour") != "") {
					toHour							=	request.getParameter("toHour");
				}
				if(request.getParameter("toMin") != null && request.getParameter("toMin") != "") {
					toMin							=	request.getParameter("toMin");
				}
				bean.setOperationEndTime(timeFormatter.parse(toHour.concat(":").concat(toMin).concat(":").concat("00")));
				if(request.getParameter("idBandon") != null && request.getParameter("idBandon").equalsIgnoreCase("on")) {
					bean.setIsIdBandOn(true);
				} else {
					bean.setIsIdBandOn(false);
				}
				if(request.getParameter("allergyBandon") != null && request.getParameter("allergyBandon").equalsIgnoreCase("on")) {
					bean.setIsAllergyBandOn(true);
				} else {
					bean.setIsAllergyBandOn(false);
				}
				if(request.getParameter("bloodArranged") != null && request.getParameter("bloodArranged").equalsIgnoreCase("on")) {
					bean.setIsBloodArranged(true);
				} else {
					bean.setIsBloodArranged(false);
				}
				if(request.getParameter("consentTaken") != null && request.getParameter("consentTaken").equalsIgnoreCase("on")) {
					bean.setIsConsentTaken(true);
				} else {
					bean.setIsConsentTaken(false);
				}
				if(request.getParameter("bowelWashGiven") != null && request.getParameter("bowelWashGiven").equalsIgnoreCase("on")) {
					bean.setIsBowelWashGiven(true);
				} else {
					bean.setIsBowelWashGiven(false);
				}
				if(request.getParameter("investigationDone") != null && request.getParameter("investigationDone").equalsIgnoreCase("on")) {
					bean.setIsInvestigationDone(true);
				} else {
					bean.setIsInvestigationDone(false);
				}
				if(request.getParameter("npo") != null && request.getParameter("npo").equalsIgnoreCase("on")) {
					bean.setIsNpo(true);
				} else {
					bean.setIsNpo(false);
				}
				if(request.getParameter("pacDone") != null && request.getParameter("pacDone").equalsIgnoreCase("on")) {
					bean.setIsPacDone(true);
				} else {
					bean.setIsPacDone(false);
				}			
				if(request.getParameter("partPreparationDone") != null && request.getParameter("partPreparationDone").equalsIgnoreCase("on")) {
					bean.setIsPartPreparationDone(true);
				} else {
					bean.setIsPartPreparationDone(false);
				}
				if(request.getParameter("medicalClearenceObtained") != null && request.getParameter("medicalClearenceObtained").equalsIgnoreCase("on")) {
					bean.setIsMedicalClearanceObtained(true);
				} else {
					bean.setIsMedicalClearanceObtained(false);
				}
				if(request.getParameter("preOPMedicationGiven") != null && request.getParameter("preOPMedicationGiven").equalsIgnoreCase("on")) {
					bean.setIsPreOpMedicationGiven(true);
				} else {
					bean.setIsPreOpMedicationGiven(false);
				}
				if(request.getParameter("siteMarkingDone") != null && request.getParameter("siteMarkingDone").equalsIgnoreCase("on")) {
					bean.setIsSiteMarkingDone(true);
				} else {
					bean.setIsSiteMarkingDone(false);
				}
				if(request.getParameter("valublesRemoved") != null && request.getParameter("valublesRemoved").equalsIgnoreCase("on")) {
					bean.setIsValuableRemoved(true);
				} else {
					bean.setIsValuableRemoved(false);
				}
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	boolean updateFlag					=	util.update(bean);
		    	if(updateFlag) {
					request.setAttribute("status","Nursing IntraOP CheckList Updated Successfully Done with Id : "+bean.getIntraOpCheckListId());
				} else {
					request.setAttribute("status","Nursing IntraOP CheckList Updation Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Nursing IntraOP Task
	
	/**
	 * Fetching Nursing IntraOP Task Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchNursingIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			NursingIntraOpTbl bean				=	(NursingIntraOpTbl)form;
			int isIntraOPCheckListDone			=	0;
			int isNursingIntraOPTaskDone		=	0;
			boolean	flag						=	false;
			ArrayList preOpDiagList				=	new ArrayList();
			IntraOpCheckListTbl IntraOPCheckListBean=	new IntraOpCheckListTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	 new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			isNursingIntraOPTaskDone			=	dao.checkNursingIntraOPTaskDone(bean.getPatientDetailsTbl().getPatientId());
			if(isNursingIntraOPTaskDone >= 1) {
				request.setAttribute("status","Nursing Intra Operative Task Already Done For This Patient");
				bean							=	dao.getNursingIntraOPDetails(bean.getPatientDetailsTbl().getPatientId());
				flag							=	true;
				request.setAttribute("formBean",bean);
				String listOfAddtionalProcs 	= 	dao.getAdditionalProcedures(bean.getNursingIntraOp());
				request.setAttribute("listOfAddtionalProcs",listOfAddtionalProcs);
				request.setAttribute("buttonText","update");
			} else {
				isIntraOPCheckListDone			=	dao.checkNursingIntraOPCheckList(bean.getPatientDetailsTbl().getPatientId());
				if(isIntraOPCheckListDone == 0) {
					request.setAttribute("status","Nursing IntraOP CheckList is Not Done For This Patient");
				} else {
					flag						=	true;
					IntraOPCheckListBean		=	dao.getNursingIntraOPCheckListDetails(bean.getPatientDetailsTbl().getPatientId());
					request.setAttribute("intraOPCheckListBean",IntraOPCheckListBean);
				}
				request.setAttribute("formBean",bean);
			}
			if(flag) {
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	
	/**
	 * To Save NursingIntraOPTask
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward saveNursingIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				NursingIntraOpTbl bean				=	(NursingIntraOpTbl)form;
				EpisodeServiceRenderedTbl servBean	=	new EpisodeServiceRenderedTbl();
				HttpSession userSession				=	request.getSession(false);
				boolean saveFlag					=	false;	
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeon") != null && request.getParameter("assistantSurgeon") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeon")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetist") != null && request.getParameter("assistantAnesthetist") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetist")));
					bean.setEmpDetailsTblByAssistantAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByPrimaryNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("circulatoryNurse") != null && request.getParameter("circulatoryNurse") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("circulatoryNurse")));
					bean.setEmpDetailsTblByPrimaryNurseId(circulatoryNurse);
				}
				bean.setOtSetupStartDate(util.convertStringToDateFormat(request.getParameter("otSetupStartDate1").trim()));
				bean.setOtSetupEndDate(util.convertStringToDateFormat(request.getParameter("otSetupEndDate1").trim()));
				bean.setAnesthesiaStartDate(util.convertStringToDateFormat(request.getParameter("anesStartDate").trim()));
				bean.setAnesthesiaEndDate(util.convertStringToDateFormat(request.getParameter("anesEndDate").trim()));
				// OT Setup Times
				String otSetupFromHour				=	"00";
				String otSetupFromMin 				= 	"00";
				if(request.getParameter("otSetupFromHour") != null && request.getParameter("otSetupFromHour") != "") {
					otSetupFromHour					=	request.getParameter("otSetupFromHour");
				}
				if(request.getParameter("otSetupFromMin") != null && request.getParameter("otSetupFromMin") != "") {
					otSetupFromMin					=	request.getParameter("otSetupFromMin");
				}
				bean.setOtSetupStartTime(timeFormatter.parse(otSetupFromHour.concat(":").concat(otSetupFromMin).concat(":").concat("00")));
				String otSetupToHour				=	"00";
				String otSetupToMin					=	"00";
				if(request.getParameter("otSetupToHour") != null && request.getParameter("otSetupToHour") != "") {
					otSetupToHour					=	request.getParameter("otSetupToHour");
				}
				if(request.getParameter("otSetupToMin") != null && request.getParameter("otSetupToMin") != "") {
					otSetupToMin					=	request.getParameter("otSetupToMin");
				}
				bean.setOtSetupEndTime(timeFormatter.parse(otSetupToHour.concat(":").concat(otSetupToMin).concat(":").concat("00")));
				// OT Times
				String otFromHour					=	"00";
				String otFromMin 					= 	"00";
				if(request.getParameter("otFromHour") != null && request.getParameter("otFromHour") != "") {
					otFromHour						=	request.getParameter("otFromHour");
				}
				if(request.getParameter("otFromMin") != null && request.getParameter("otFromMin") != "") {
					otFromMin						=	request.getParameter("otFromMin");
				}
				bean.setOtStartTime(timeFormatter.parse(otFromHour.concat(":").concat(otFromMin).concat(":").concat("00")));
				String otToHour						=	"00";
				String otToMin						=	"00";
				if(request.getParameter("otToHour") != null && request.getParameter("otToHour") != "") {
					otToHour						=	request.getParameter("otToHour");
				}
				if(request.getParameter("otToMin") != null && request.getParameter("otToMin") != "") {
					otToMin							=	request.getParameter("otToMin");
				}
				bean.setOtEndTime(timeFormatter.parse(otToHour.concat(":").concat(otToMin).concat(":").concat("00")));
				// Anesthesia Times
				String anesthesiaFromHour			=	"00";
				String anesthesiaFromMin 			= 	"00";
				if(request.getParameter("anesthesiaFromHour") != null && request.getParameter("anesthesiaFromHour") != "") {
					anesthesiaFromHour				=	request.getParameter("anesthesiaFromHour");
				}
				if(request.getParameter("anesthesiaFromMin") != null && request.getParameter("anesthesiaFromMin") != "") {
					anesthesiaFromMin				=	request.getParameter("anesthesiaFromMin");
				}
				bean.setAnesthesiaStartTime(timeFormatter.parse(anesthesiaFromHour.concat(":").concat(anesthesiaFromMin).concat(":").concat("00")));
				String anesthesiaToHour				=	"00";
				String anesthesiaToMin				=	"00";
				if(request.getParameter("anesthesiaToHour") != null && request.getParameter("anesthesiaToHour") != "") {
					anesthesiaToHour				=	request.getParameter("anesthesiaToHour");
				}
				if(request.getParameter("anesthesiaToMin") != null && request.getParameter("anesthesiaToMin") != "") {
					anesthesiaToMin					=	request.getParameter("anesthesiaToMin");
				}
				bean.setAnesthesiaEndTime(timeFormatter.parse(anesthesiaToHour.concat(":").concat(anesthesiaToMin).concat(":").concat("00")));
				// SurgeoryTimes
				String surgeoryFromHour				=	"00";
				String surgeoryFromMin 				= 	"00";
				if(request.getParameter("surgeoryFromHour") != null && request.getParameter("surgeoryFromHour") != "") {
					surgeoryFromHour				=	request.getParameter("surgeoryFromHour");
				}
				if(request.getParameter("surgeoryFromMin") != null && request.getParameter("surgeoryFromMin") != "") {
					surgeoryFromMin					=	request.getParameter("surgeoryFromMin");
				}
				bean.setSurgeoryStartTime(timeFormatter.parse(surgeoryFromHour.concat(":").concat(surgeoryFromMin).concat(":").concat("00")));
				String surgeoryToHour				=	"00";
				String surgeoryToMin				=	"00";
				if(request.getParameter("surgeoryToHour") != null && request.getParameter("surgeoryToHour") != "") {
					surgeoryToHour					=	request.getParameter("surgeoryToHour");
				}
				if(request.getParameter("surgeoryToMin") != null && request.getParameter("surgeoryToMin") != "") {
					surgeoryToMin					=	request.getParameter("surgeoryToMin");
				}
				bean.setSurgeoryEndTime(timeFormatter.parse(surgeoryToHour.concat(":").concat(surgeoryToMin).concat(":").concat("00")));
				// Primary Procedure Times
				String primaryProcedureFromHour		=	"00";
				String primaryProcedureFromMin 		= 	"00";
				if(request.getParameter("primaryProcedureFromHour") != null && request.getParameter("primaryProcedureFromHour") != "") {
					primaryProcedureFromHour		=	request.getParameter("primaryProcedureFromHour");
				}
				if(request.getParameter("primaryProcedureFromMin") != null && request.getParameter("primaryProcedureFromMin") != "") {
					primaryProcedureFromMin			=	request.getParameter("primaryProcedureFromMin");
				}
				bean.setPrimaryProcedureStartTime(timeFormatter.parse(primaryProcedureFromHour.concat(":").concat(primaryProcedureFromMin).concat(":").concat("00")));
				String primaryProcedureToHour		=	"00";
				String primaryProcedureToMin		=	"00";
				if(request.getParameter("primaryProcedureToHour") != null && request.getParameter("primaryProcedureToHour") != "") {
					primaryProcedureToHour			=	request.getParameter("primaryProcedureToHour");
				}
				if(request.getParameter("primaryProcedureToMin") != null && request.getParameter("primaryProcedureToMin") != "") {
					primaryProcedureToMin			=	request.getParameter("primaryProcedureToMin");
				}
				bean.setPrimaryProcedureEndTime(timeFormatter.parse(primaryProcedureToHour.concat(":").concat(primaryProcedureToMin).concat(":").concat("00")));
				// Additional Procedure Times
				String additionalProcedureFromHour	=	"00";
				String additionalProcedureFromMin 	= 	"00";
				if(request.getParameter("additionalProcedureFromHour") != null && request.getParameter("additionalProcedureFromHour") != "") {
					additionalProcedureFromHour		=	request.getParameter("additionalProcedureFromHour");
				}
				if(request.getParameter("additionalProcedureFromMin") != null && request.getParameter("additionalProcedureFromMin") != "") {
					additionalProcedureFromMin		=	request.getParameter("additionalProcedureFromMin");
				}
				bean.setAdditionalProcedureStartTime(timeFormatter.parse(additionalProcedureFromHour.concat(":").concat(additionalProcedureFromMin).concat(":").concat("00")));
				String additionalProcedureToHour	=	"00";
				String additionalProcedureToMin		=	"00";
				if(request.getParameter("additionalProcedureToHour") != null && request.getParameter("additionalProcedureToHour") != "") {
					additionalProcedureToHour		=	request.getParameter("additionalProcedureToHour");
				}
				if(request.getParameter("additionalProcedureToMin") != null && request.getParameter("additionalProcedureToMin") != "") {
					additionalProcedureToMin		=	request.getParameter("additionalProcedureToMin");
				}
				bean.setAdditionalProcedureEndTime(timeFormatter.parse(additionalProcedureToHour.concat(":").concat(additionalProcedureToMin).concat(":").concat("00")));
				// OT CleanUp Times
				String otCleanupFromHour			=	"00";
				String otCleanupFromMin 			= 	"00";
				if(request.getParameter("otCleanupFromHour") != null && request.getParameter("otCleanupFromHour") != "") {
					otCleanupFromHour				=	request.getParameter("otCleanupFromHour");
				}
				if(request.getParameter("otCleanupFromMin") != null && request.getParameter("otCleanupFromMin") != "") {
					otCleanupFromMin				=	request.getParameter("otCleanupFromMin");
				}
				bean.setOtCleanupStartTime(timeFormatter.parse(otCleanupFromHour.concat(":").concat(otCleanupFromMin).concat(":").concat("00")));
				String otCleanupToHour				=	"00";
				String otCleanupToMin				=	"00";
				if(request.getParameter("otCleanupToHour") != null && request.getParameter("otCleanupToHour") != "") {
					otCleanupToHour					=	request.getParameter("otCleanupToHour");
				}
				if(request.getParameter("otCleanupToMin") != null && request.getParameter("otCleanupToMin") != "") {
					otCleanupToMin					=	request.getParameter("otCleanupToMin");
				}
				bean.setOtCleanupEndTime(timeFormatter.parse(otCleanupToHour.concat(":").concat(otCleanupToMin).concat(":").concat("00")));
				// Equipment
				EquipmentDetailsTbl equipment		=	new EquipmentDetailsTbl();
				if(request.getParameter("equipment") != null && request.getParameter("equipment") != "") {
					equipment.setEquipmentId(request.getParameter("equipment"));
					bean.setEquipmentDetailsTbl(equipment);
				}			
				// Equipment Times
				String equipmentFromHour			=	"00";
				String equipmentFromMin 			= 	"00";
				if(request.getParameter("equipmentFromHour") != null && request.getParameter("equipmentFromHour") != "") {
					equipmentFromHour				=	request.getParameter("equipmentFromHour");
				}
				if(request.getParameter("equipmentFromMin") != null && request.getParameter("equipmentFromMin") != "") {
					equipmentFromMin				=	request.getParameter("equipmentFromMin");
				}
				bean.setEquipmentStartTime(timeFormatter.parse(equipmentFromHour.concat(":").concat(equipmentFromMin).concat(":").concat("00")));
				String equipmentToHour				=	"00";
				String equipmentToMin				=	"00";
				if(request.getParameter("equipmentToHour") != null && request.getParameter("equipmentToHour") != "") {
					equipmentToHour					=	request.getParameter("equipmentToHour");
				}
				if(request.getParameter("equipmentToMin") != null && request.getParameter("equipmentToMin") != "") {
					equipmentToMin					=	request.getParameter("equipmentToMin");
				}
				bean.setEquipmentEndTime(timeFormatter.parse(equipmentToHour.concat(":").concat(equipmentToMin).concat(":").concat("00")));
				// PreProcedure Count
				bean.setIsPreProcedureCount(Boolean.valueOf(request.getParameter("preProcedureCount")));
				// PostProcedure Count
				bean.setIsPostProcedureCount(Boolean.valueOf(request.getParameter("postProcedureCount")));
				// Count Done
				bean.setIsCountDone(Boolean.valueOf(request.getParameter("countDone")));
				if(bean.isIsCountDone()) {
					bean.setIsSentToLab(Boolean.valueOf(request.getParameter("sentToLab")));
					bean.setIsSoiled(Boolean.valueOf(request.getParameter("soiled")));
					bean.setIsOthers(Boolean.valueOf(request.getParameter("others")));
					if(request.getParameter("othersComments") != null && !request.getParameter("othersComments").equals("")) {					
						bean.setOthersComments(request.getParameter("othersComments"));
					}
				}
				if(request.getParameter("comments") != null && !request.getParameter("comments").equals("")) {					
					bean.setComments(request.getParameter("comments"));
				}
				MasterTransferTbl transfer			=	new MasterTransferTbl();
				if(request.getParameter("transfer") != null && !request.getParameter("transfer").equals("")) {
					transfer.setTransferId(Integer.parseInt(request.getParameter("transfer")));
					bean.setMasterTransferTbl(transfer);
				}
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String nursingIntraOp				=	"";
		    	nursingIntraOp 						= 	util.getCurrentRunningNumber(1055,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setNursingIntraOp(nursingIntraOp);
		    	saveFlag							=	util.save(bean);
		    	if(saveFlag) {
		    		ArrayList additionalProclist	=	new ArrayList();
		    		String str[]					=	request.getParameterValues("actprob");
		    		if(request.getParameterValues("actprob") != null && (!request.getParameterValues("actprob").equals(""))) {
		    			for(int i=0;i<str.length;i++) {
		    				OtProcedurePerformedTbl otProcBean = new OtProcedurePerformedTbl();	
		    				otProcBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    				otProcBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    				otProcBean.setOtPoaTbl(bean.getOtPoaTbl());
		    				otProcBean.setProcessId(bean.getNursingIntraOp());
		    				otProcBean.setCaptureFrom("Nursing Intra OP");
		    				MasterMaterialServiceHeaderTbl mms	= new MasterMaterialServiceHeaderTbl();
		    				mms.setMaterialServiceId(Integer.parseInt(str[i]));
		    				otProcBean.setMasterMaterialServiceHeaderTbl(mms);
		    				additionalProclist		=	dao.getAdditionalProcDetails(otProcBean.getPatientDetailsTbl().getPatientId(),otProcBean.getEpisodeDetailsTbl().getEpisodeId(),otProcBean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
		    				Iterator itr			=	additionalProclist.iterator();
		    				while(itr.hasNext()) {
		    					EpisodeServiceRenderedTbl serv	= (EpisodeServiceRenderedTbl)itr.next();
		    					servBean.setMasterDepartmentTbl(serv.getMasterDepartmentTbl());
		    					servBean.setServicePrice(serv.getServicePrice());
		    					servBean.setQuantity(1);
		    					servBean.setServiceAvail((byte)1);
		    					servBean.setConfirmedQty(1);
		    					servBean.setDiscountFlag((byte)0);
		    					servBean.setDeleteFlag((byte)1);
		    					servBean.setBomId(0);
		    					servBean.setPaymentFlag((byte)0);
		    					servBean.setPriority((byte)0);
		    					servBean.setProcessId(bean.getNursingIntraOp());
		    					servBean.setCaptureFrom("Nursing Intra OP");
		    					servBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    					servBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    					servBean.setGeneratedBy(genBy);
		    					servBean.setGeneratedDate(date);
		    					servBean.setGeneratedTime(bean.getGeneratedTime());
		    				}
		    				util.save(otProcBean);
		    				util.save(servBean);
		    			}
		    		}	
		    		request.setAttribute("status","Nursing IntraOP Task Successfully Done with Id : "+nursingIntraOp);
		    		util.updateCurrentRunningNumber(1055,year,user.getMasterServiceEntityTbl().getServiceEntityId(),nursingIntraOp);
		    	} else {
		    		request.setAttribute("status","Nursing IntraOP Task Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Display NursingIntraOPTask
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayNursingIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			NursingIntraOpTbl bean				=	(NursingIntraOpTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList nioList 					=	new ArrayList();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			bean.setNursingIntraOp(request.getParameter("nursingIntraOpId"));
			nioList								=	dao.getNursingIntraOPDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			if(nioList != null && nioList.size() != 0) {
				Iterator itr					=	nioList.iterator();
				while(itr.hasNext()) {
					NursingIntraOpTbl nioBean	= 	(NursingIntraOpTbl)itr.next();
					request.setAttribute("formBean",nioBean);
					String listOfAddtionalProcs 	= 	dao.getAdditionalProcedures(nioBean.getNursingIntraOp());
					request.setAttribute("listOfAddtionalProcs",listOfAddtionalProcs);
				}
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Nursing Intra Operative Task Not Done For This Patient");
				request.setAttribute("formBean",bean);
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update NursingIntraOPTask
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updateNursingIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				NursingIntraOpTbl bean				=	(NursingIntraOpTbl)form;
				EpisodeServiceRenderedTbl servBean	=	new EpisodeServiceRenderedTbl();
				HttpSession userSession				=	request.getSession(false);
				boolean updateFlag					=	false;
				bean.setNursingIntraOp(request.getParameter("nursingIntraOpId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeon") != null && request.getParameter("assistantSurgeon") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeon")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetist") != null && request.getParameter("assistantAnesthetist") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetist")));
					bean.setEmpDetailsTblByAssistantAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByPrimaryNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("circulatoryNurse") != null && request.getParameter("circulatoryNurse") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("circulatoryNurse")));
					bean.setEmpDetailsTblByPrimaryNurseId(circulatoryNurse);
				}
				bean.setOtSetupStartDate(util.convertStringToDateFormat(request.getParameter("otSetupStartDate1").trim()));
				bean.setOtSetupEndDate(util.convertStringToDateFormat(request.getParameter("otSetupEndDate1").trim()));
				bean.setAnesthesiaStartDate(util.convertStringToDateFormat(request.getParameter("anesStartDate").trim()));
				bean.setAnesthesiaEndDate(util.convertStringToDateFormat(request.getParameter("anesEndDate").trim()));
				// OT Setup Times
				String otSetupFromHour				=	"00";
				String otSetupFromMin 				= 	"00";
				if(request.getParameter("otSetupFromHour") != null && request.getParameter("otSetupFromHour") != "") {
					otSetupFromHour					=	request.getParameter("otSetupFromHour");
				}
				if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
					otSetupFromMin					=	request.getParameter("fromMin");
				}
				bean.setOtSetupStartTime(timeFormatter.parse(otSetupFromHour.concat(":").concat(otSetupFromMin).concat(":").concat("00")));
				String otSetupToHour				=	"00";
				String otSetupToMin					=	"00";
				if(request.getParameter("otSetupToHour") != null && request.getParameter("otSetupToHour") != "") {
					otSetupToHour					=	request.getParameter("otSetupToHour");
				}
				if(request.getParameter("otSetupToMin") != null && request.getParameter("otSetupToMin") != "") {
					otSetupToMin					=	request.getParameter("otSetupToMin");
				}
				bean.setOtSetupEndTime(timeFormatter.parse(otSetupToHour.concat(":").concat(otSetupToMin).concat(":").concat("00")));
				// OT Times
				String otFromHour					=	"00";
				String otFromMin 					= 	"00";
				if(request.getParameter("otFromHour") != null && request.getParameter("otFromHour") != "") {
					otFromHour						=	request.getParameter("otFromHour");
				}
				if(request.getParameter("otFromMin") != null && request.getParameter("otFromMin") != "") {
					otFromMin						=	request.getParameter("otFromMin");
				}
				bean.setOtStartTime(timeFormatter.parse(otFromHour.concat(":").concat(otFromMin).concat(":").concat("00")));
				String otToHour						=	"00";
				String otToMin						=	"00";
				if(request.getParameter("otToHour") != null && request.getParameter("otToHour") != "") {
					otToHour						=	request.getParameter("otToHour");
				}
				if(request.getParameter("otToMin") != null && request.getParameter("otToMin") != "") {
					otToMin							=	request.getParameter("otToMin");
				}
				bean.setOtEndTime(timeFormatter.parse(otToHour.concat(":").concat(otToMin).concat(":").concat("00")));
				// Anesthesia Times
				String anesthesiaFromHour			=	"00";
				String anesthesiaFromMin 			= 	"00";
				if(request.getParameter("anesthesiaFromHour") != null && request.getParameter("anesthesiaFromHour") != "") {
					anesthesiaFromHour				=	request.getParameter("anesthesiaFromHour");
				}
				if(request.getParameter("anesthesiaFromMin") != null && request.getParameter("anesthesiaFromMin") != "") {
					anesthesiaFromMin				=	request.getParameter("anesthesiaFromMin");
				}
				bean.setAnesthesiaStartTime(timeFormatter.parse(anesthesiaFromHour.concat(":").concat(anesthesiaFromMin).concat(":").concat("00")));
				String anesthesiaToHour				=	"00";
				String anesthesiaToMin				=	"00";
				if(request.getParameter("anesthesiaToHour") != null && request.getParameter("anesthesiaToHour") != "") {
					anesthesiaToHour				=	request.getParameter("anesthesiaToHour");
				}
				if(request.getParameter("anesthesiaToMin") != null && request.getParameter("anesthesiaToMin") != "") {
					anesthesiaToMin					=	request.getParameter("anesthesiaToMin");
				}
				bean.setAnesthesiaEndTime(timeFormatter.parse(anesthesiaToHour.concat(":").concat(anesthesiaToMin).concat(":").concat("00")));
				// SurgeoryTimes
				String surgeoryFromHour				=	"00";
				String surgeoryFromMin 				= 	"00";
				if(request.getParameter("surgeoryFromHour") != null && request.getParameter("surgeoryFromHour") != "") {
					surgeoryFromHour				=	request.getParameter("surgeoryFromHour");
				}
				if(request.getParameter("surgeoryFromMin") != null && request.getParameter("surgeoryFromMin") != "") {
					surgeoryFromMin					=	request.getParameter("surgeoryFromMin");
				}
				bean.setSurgeoryStartTime(timeFormatter.parse(surgeoryFromHour.concat(":").concat(surgeoryFromMin).concat(":").concat("00")));
				String surgeoryToHour				=	"00";
				String surgeoryToMin				=	"00";
				if(request.getParameter("surgeoryToHour") != null && request.getParameter("surgeoryToHour") != "") {
					surgeoryToHour					=	request.getParameter("surgeoryToHour");
				}
				if(request.getParameter("surgeoryToMin") != null && request.getParameter("surgeoryToMin") != "") {
					surgeoryToMin					=	request.getParameter("surgeoryToMin");
				}
				bean.setSurgeoryEndTime(timeFormatter.parse(surgeoryToHour.concat(":").concat(surgeoryToMin).concat(":").concat("00")));
				// Primary Procedure Times
				String primaryProcedureFromHour		=	"00";
				String primaryProcedureFromMin 		= 	"00";
				if(request.getParameter("primaryProcedureFromHour") != null && request.getParameter("primaryProcedureFromHour") != "") {
					primaryProcedureFromHour		=	request.getParameter("primaryProcedureFromHour");
				}
				if(request.getParameter("primaryProcedureFromMin") != null && request.getParameter("primaryProcedureFromMin") != "") {
					primaryProcedureFromMin			=	request.getParameter("primaryProcedureFromMin");
				}
				bean.setPrimaryProcedureStartTime(timeFormatter.parse(primaryProcedureFromHour.concat(":").concat(primaryProcedureFromMin).concat(":").concat("00")));
				String primaryProcedureToHour		=	"00";
				String primaryProcedureToMin		=	"00";
				if(request.getParameter("primaryProcedureToHour") != null && request.getParameter("primaryProcedureToHour") != "") {
					primaryProcedureToHour			=	request.getParameter("primaryProcedureToHour");
				}
				if(request.getParameter("primaryProcedureToMin") != null && request.getParameter("primaryProcedureToMin") != "") {
					primaryProcedureToMin			=	request.getParameter("primaryProcedureToMin");
				}
				bean.setPrimaryProcedureEndTime(timeFormatter.parse(primaryProcedureToHour.concat(":").concat(primaryProcedureToMin).concat(":").concat("00")));
				// Additional Procedure Times
				String additionalProcedureFromHour	=	"00";
				String additionalProcedureFromMin 	= 	"00";
				if(request.getParameter("additionalProcedureFromHour") != null && request.getParameter("additionalProcedureFromHour") != "") {
					additionalProcedureFromHour		=	request.getParameter("additionalProcedureFromHour");
				}
				if(request.getParameter("additionalProcedureFromMin") != null && request.getParameter("additionalProcedureFromMin") != "") {
					additionalProcedureFromMin		=	request.getParameter("additionalProcedureFromMin");
				}
				bean.setAdditionalProcedureStartTime(timeFormatter.parse(additionalProcedureFromHour.concat(":").concat(additionalProcedureFromMin).concat(":").concat("00")));
				String additionalProcedureToHour	=	"00";
				String additionalProcedureToMin		=	"00";
				if(request.getParameter("additionalProcedureToHour") != null && request.getParameter("additionalProcedureToHour") != "") {
					additionalProcedureToHour		=	request.getParameter("additionalProcedureToHour");
				}
				if(request.getParameter("additionalProcedureToMin") != null && request.getParameter("additionalProcedureToMin") != "") {
					additionalProcedureToMin		=	request.getParameter("additionalProcedureToMin");
				}
				bean.setAdditionalProcedureEndTime(timeFormatter.parse(additionalProcedureToHour.concat(":").concat(additionalProcedureToMin).concat(":").concat("00")));
				// OT CleanUp Times
				String otCleanupFromHour			=	"00";
				String otCleanupFromMin 			= 	"00";
				if(request.getParameter("otCleanupFromHour") != null && request.getParameter("otCleanupFromHour") != "") {
					otCleanupFromHour				=	request.getParameter("otCleanupFromHour");
				}
				if(request.getParameter("otCleanupFromMin") != null && request.getParameter("otCleanupFromMin") != "") {
					otCleanupFromMin				=	request.getParameter("otCleanupFromMin");
				}
				bean.setOtCleanupStartTime(timeFormatter.parse(otCleanupFromHour.concat(":").concat(otCleanupFromMin).concat(":").concat("00")));
				String otCleanupToHour				=	"00";
				String otCleanupToMin				=	"00";
				if(request.getParameter("otCleanupToHour") != null && request.getParameter("otCleanupToHour") != "") {
					otCleanupToHour					=	request.getParameter("otCleanupToHour");
				}
				if(request.getParameter("otCleanupToMin") != null && request.getParameter("otCleanupToMin") != "") {
					otCleanupToMin					=	request.getParameter("otCleanupToMin");
				}
				bean.setOtCleanupEndTime(timeFormatter.parse(otCleanupToHour.concat(":").concat(otCleanupToMin).concat(":").concat("00")));
				// Equipment
				EquipmentDetailsTbl equipment		=	new EquipmentDetailsTbl();
				if(request.getParameter("equipment") != null && request.getParameter("equipment") != "") {
					equipment.setEquipmentId(request.getParameter("equipment"));
					bean.setEquipmentDetailsTbl(equipment);
				}			
				// Equipment Times
				String equipmentFromHour			=	"00";
				String equipmentFromMin 			= 	"00";
				if(request.getParameter("equipmentFromHour") != null && request.getParameter("equipmentFromHour") != "") {
					equipmentFromHour				=	request.getParameter("equipmentFromHour");
				}
				if(request.getParameter("equipmentFromMin") != null && request.getParameter("equipmentFromMin") != "") {
					equipmentFromMin				=	request.getParameter("equipmentFromMin");
				}
				bean.setEquipmentStartTime(timeFormatter.parse(equipmentFromHour.concat(":").concat(equipmentFromMin).concat(":").concat("00")));
				String equipmentToHour				=	"00";
				String equipmentToMin				=	"00";
				if(request.getParameter("equipmentToHour") != null && request.getParameter("equipmentToHour") != "") {
					equipmentToHour					=	request.getParameter("equipmentToHour");
				}
				if(request.getParameter("equipmentToMin") != null && request.getParameter("equipmentToMin") != "") {
					equipmentToMin					=	request.getParameter("equipmentToMin");
				}
				bean.setEquipmentEndTime(timeFormatter.parse(equipmentToHour.concat(":").concat(equipmentToMin).concat(":").concat("00")));
				// PreProcedure Count
				bean.setIsPreProcedureCount(Boolean.valueOf(request.getParameter("preProcedureCount")));
				// PostProcedure Count
				bean.setIsPostProcedureCount(Boolean.valueOf(request.getParameter("postProcedureCount")));
				// Count Done
				bean.setIsCountDone(Boolean.valueOf(request.getParameter("countDone")));
				if(bean.isIsCountDone()) {
					bean.setIsSentToLab(Boolean.valueOf(request.getParameter("sentToLab")));
					bean.setIsSoiled(Boolean.valueOf(request.getParameter("soiled")));
					bean.setIsOthers(Boolean.valueOf(request.getParameter("others")));
					if(request.getParameter("othersComments") != null && !request.getParameter("othersComments").equals("")) {					
						bean.setOthersComments(request.getParameter("othersComments"));
					}
				}
				if(request.getParameter("comments") != null && !request.getParameter("comments").equals("")) {					
					bean.setComments(request.getParameter("comments"));
				}
				MasterTransferTbl transfer			=	new MasterTransferTbl();
				if(request.getParameter("transfer") != null && !request.getParameter("transfer").equals("")) {
					transfer.setTransferId(Integer.parseInt(request.getParameter("transfer")));
					bean.setMasterTransferTbl(transfer);
				}
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	updateFlag							=	util.update(bean);
		    	if(updateFlag) {
		    		dao.deleteOTProcedurePerformed(bean.getNursingIntraOp());
		    		dao.deleteAdditionalServices(bean.getNursingIntraOp());
		    		ArrayList additionalProclist	=	new ArrayList();
		    		String str[]					=	request.getParameterValues("actprob");
		    		if(request.getParameterValues("actprob") != null && (!request.getParameterValues("actprob").equals(""))) {
		    			for(int i=0;i<str.length;i++) {
		    				OtProcedurePerformedTbl otProcBean = new OtProcedurePerformedTbl();	
		    				otProcBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    				otProcBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    				otProcBean.setOtPoaTbl(bean.getOtPoaTbl());
		    				otProcBean.setProcessId(bean.getNursingIntraOp());
		    				otProcBean.setCaptureFrom("Nursing Intra OP");
		    				MasterMaterialServiceHeaderTbl mms	= new MasterMaterialServiceHeaderTbl();
		    				mms.setMaterialServiceId(Integer.parseInt(str[i]));
		    				otProcBean.setMasterMaterialServiceHeaderTbl(mms);
		    				additionalProclist		=	dao.getAdditionalProcDetails(otProcBean.getPatientDetailsTbl().getPatientId(),otProcBean.getEpisodeDetailsTbl().getEpisodeId(),otProcBean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
		    				Iterator itr			=	additionalProclist.iterator();
		    				while(itr.hasNext()) {
		    					EpisodeServiceRenderedTbl serv	= (EpisodeServiceRenderedTbl)itr.next();
		    					servBean.setMasterDepartmentTbl(serv.getMasterDepartmentTbl());
		    					servBean.setServicePrice(serv.getServicePrice());
		    					servBean.setQuantity(1);
		    					servBean.setServiceAvail((byte)1);
		    					servBean.setConfirmedQty(1);
		    					servBean.setDiscountFlag((byte)0);
		    					servBean.setDeleteFlag((byte)1);
		    					servBean.setBomId(0);
		    					servBean.setPaymentFlag((byte)0);
		    					servBean.setPriority((byte)0);
		    					servBean.setProcessId(bean.getNursingIntraOp());
		    					servBean.setCaptureFrom("Nursing Intra OP");
		    					servBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    					servBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    					servBean.setGeneratedBy(genBy);
		    					servBean.setGeneratedDate(date);
		    					servBean.setGeneratedTime(bean.getGeneratedTime());
		    				}
		    				util.save(otProcBean);
		    				util.save(servBean);
		    			}
		    		}
		    		request.setAttribute("status","Nursing IntraOP Task Updated Successfully Done with Id : "+bean.getNursingIntraOp());
		    	} else {
		    		request.setAttribute("status","Nursing IntraOP Task Updation Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Anesthesia IntraOP Task
	
	/**
	 * Fetching Anesthesia IntraOP Task Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchAnesthesiaIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			AnesthesiaIntraOpTbl bean			=	(AnesthesiaIntraOpTbl)form;
			int isIntraOPCheckListDone			=	0;
			int isAnesthesiaIntraOpDone			=	0;
			boolean	flag						=	false;
			ArrayList preOpDiagList				=	new ArrayList();
			IntraOpCheckListTbl IntraOPCheckListBean=	new IntraOpCheckListTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	 new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			isAnesthesiaIntraOpDone				=	dao.checkAnesthesiaIntraOPDone(bean.getPatientDetailsTbl().getPatientId());
			if(isAnesthesiaIntraOpDone >= 1) {
				request.setAttribute("status","Anesthesia Intra Operative Task Already Done For This Patient");
				bean							=	dao.getAnesthesiaIntraOPDetails(bean.getPatientDetailsTbl().getPatientId());
				flag							=	true;
				request.setAttribute("formBean",bean);
				String listOfAddtionalProcs 	= 	dao.getAdditionalProcedures(bean.getAnesthesiaIntraOp());
				request.setAttribute("listOfAddtionalProcs",listOfAddtionalProcs);
				request.setAttribute("buttonText","update");
			} else {
				isIntraOPCheckListDone			=	dao.checkNursingIntraOPCheckList(bean.getPatientDetailsTbl().getPatientId());
				if(isIntraOPCheckListDone == 0) {
					request.setAttribute("status","Nursing IntraOP CheckList is Not Done For This Patient");
				} else {
					flag						=	true;
					IntraOPCheckListBean		=	dao.getNursingIntraOPCheckListDetails(bean.getPatientDetailsTbl().getPatientId());
					request.setAttribute("intraOPCheckListBean",IntraOPCheckListBean);
				}
				request.setAttribute("formBean",bean);
			}
			if(flag) {
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	
	/**
	 * To Save AnesthesiaIntraOp
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward saveAnesthesiaIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AnesthesiaIntraOpTbl bean			=	(AnesthesiaIntraOpTbl)form;
				EpisodeServiceRenderedTbl servBean	=	new EpisodeServiceRenderedTbl();
				HttpSession userSession				=	request.getSession(false);
				boolean saveFlag					=	false;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeon") != null && request.getParameter("assistantSurgeon") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeon")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthesiaId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetist") != null && request.getParameter("assistantAnesthetist") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetist")));
					bean.setEmpDetailsTblByAssistantAnesthesiaId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByPrimaryTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByPrimaryNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("circulatoryNurse") != null && request.getParameter("circulatoryNurse") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("circulatoryNurse")));
					bean.setEmpDetailsTblByPrimaryNurseId(circulatoryNurse);
				}
				bean.setStartDate(util.convertStringToDateFormat(request.getParameter("anesStartDate").trim()));
				bean.setEndDate(util.convertStringToDateFormat(request.getParameter("anesEndDate").trim()));
				String fromHour						=	"00";
				String fromMin 						= 	"00";
				if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
					fromHour						=	request.getParameter("fromHour");
				}
				if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
					fromMin							=	request.getParameter("fromMin");
				}
				bean.setStartTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
				String toHour						=	"00";
				String toMin						=	"00";
				if(request.getParameter("toHour") != null && request.getParameter("toHour") != "") {
					toHour							=	request.getParameter("toHour");
				}
				if(request.getParameter("toMin") != null && request.getParameter("toMin") != "") {
					toMin							=	request.getParameter("toMin");
				}
				bean.setEndTime(timeFormatter.parse(toHour.concat(":").concat(toMin).concat(":").concat("00")));
				MasterAnesthesiaTypeTbl mat			= 	new MasterAnesthesiaTypeTbl();
				if(request.getParameter("anesthesiaType") != null && request.getParameter("anesthesiaType") != "") {
					mat.setAnesthesiaTypeId(Integer.parseInt(request.getParameter("anesthesiaType")));
					bean.setMasterAnesthesiaTypeTbl(mat);
				}
				MasterAntisialogogueTbl mal			=	new MasterAntisialogogueTbl();
				if(request.getParameter("antisialogogue") != null && request.getParameter("antisialogogue") != "") {
					mal.setAntisialogogueId(Integer.parseInt(request.getParameter("antisialogogue")));
					bean.setMasterAntisialogogueTbl(mal);
				}
				MasterEttSizeTbl mes				=	new MasterEttSizeTbl();
				if(request.getParameter("ettSize") != null && request.getParameter("ettSize") != "") {
					mes.setEttSizeId(Integer.parseInt(request.getParameter("ettSize")));
					bean.setMasterEttSizeTbl(mes);
				}
				MasterInductionAgentTbl mia			=	new MasterInductionAgentTbl();
				if(request.getParameter("inductionAgent") != null && request.getParameter("inductionAgent") != "") {
					mia.setInductionAgentId(Integer.parseInt(request.getParameter("inductionAgent")));
					bean.setMasterInductionAgentTbl(mia);
				}
				MasterInhalationAgentTbl min		=	new MasterInhalationAgentTbl();
				if(request.getParameter("inhalationAgent") != null && request.getParameter("inhalationAgent") != "") {
					min.setInhalationAgentId(Integer.parseInt(request.getParameter("inhalationAgent")));
					bean.setMasterInhalationAgentTbl(min);
				}
				MasterIvcathTbl mic					=	new MasterIvcathTbl();
				if(request.getParameter("ivCath") != null && request.getParameter("ivCath") != "") {
					mic.setIvcathId(Integer.parseInt(request.getParameter("ivCath")));
					bean.setMasterIvcathTbl(mic);
				}
				MasterMuscleRelaxantTbl mmr			=	new MasterMuscleRelaxantTbl();
				if(request.getParameter("muscleRelaxant") != null && request.getParameter("muscleRelaxant") != "") {
					mmr.setMuscleRelaxantId(Integer.parseInt(request.getParameter("muscleRelaxant")));
					bean.setMasterMuscleRelaxantTbl(mmr);
				}
				MasterNarcoticsTbl mnt				=	new MasterNarcoticsTbl();
				if(request.getParameter("narcotics") != null && request.getParameter("narcotics") != "") {
					mnt.setNarcoticsId(request.getParameter("narcotics"));
					bean.setMasterNarcoticsTbl(mnt);
				}
				MasterVentilationTbl mvt			=	new MasterVentilationTbl();
				if(request.getParameter("ventilation") != null && request.getParameter("ventilation") != "") {
					mvt.setVentilationId(Integer.parseInt(request.getParameter("ventilation")));
					bean.setMasterVentilationTbl(mvt);
				}
				if(request.getParameter("o2") != null && request.getParameter("o2") != "") {
					bean.setO2(request.getParameter("o2"));
				} else {
					bean.setO2(null);
				}
				if(request.getParameter("n2o") != null && request.getParameter("n2o") != "") {
					bean.setN2o(request.getParameter("n2o"));
				} else {
					bean.setN2o(null);
				}
				if(request.getParameter("localAnesthesiaUsed") != null && request.getParameter("localAnesthesiaUsed") != "") {
					bean.setLocalAnesthesiaUsed(request.getParameter("localAnesthesiaUsed"));
				} else {
					bean.setLocalAnesthesiaUsed(null);
				}
				if(request.getParameter("lpNeedleUsed") != null && request.getParameter("lpNeedleUsed") != "") {
					bean.setLpNeedleUsed(request.getParameter("lpNeedleUsed"));
				} else {
					bean.setLpNeedleUsed(null);
				}
				if(request.getParameter("siteOfInjection") != null && request.getParameter("siteOfInjection") != "") {
					bean.setSiteOfInjection(request.getParameter("siteOfInjection"));
				} else {
					bean.setSiteOfInjection(null);
				}
				MasterPatientPositionTbl mpp		=	new MasterPatientPositionTbl();
				if(request.getParameter("patientPosition") != null && request.getParameter("patientPosition") != "") {
					mpp.setPatientPositionId(Integer.parseInt(request.getParameter("patientPosition")));
					bean.setMasterPatientPositionTbl(mpp);
				}
				MasterIntraOpComplicationsTbl mio	=	new MasterIntraOpComplicationsTbl();
				if(request.getParameter("intraOpComplications") != null && request.getParameter("intraOpComplications") != "") {
					mio.setIntraOpComplicationsId(Integer.parseInt(request.getParameter("intraOpComplications")));
					bean.setMasterIntraOpComplicationsTbl(mio);
				}
				if(request.getParameter("anesthetistNotes") != null && request.getParameter("anesthetistNotes") != "") {
					bean.setAnesthetistNotes(request.getParameter("anesthetistNotes"));
				}		
				
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String anesthesiaIntraOpId			=	"";
		    	anesthesiaIntraOpId 				= 	util.getCurrentRunningNumber(1052,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setAnesthesiaIntraOp(anesthesiaIntraOpId);
				saveFlag							=	util.save(bean);
		    	if(saveFlag) {
		    		ArrayList additionalProclist	=	new ArrayList();
		    		String str[]					=	request.getParameterValues("actprob");
		    		if(request.getParameterValues("actprob") != null && (!request.getParameterValues("actprob").equals(""))) {
		    			for(int i=0;i<str.length;i++) {
		    				OtProcedurePerformedTbl otProcBean = 	new OtProcedurePerformedTbl();	
		    				otProcBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    				otProcBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    				otProcBean.setOtPoaTbl(bean.getOtPoaTbl());
		    				otProcBean.setProcessId(bean.getAnesthesiaIntraOp());
		    				otProcBean.setCaptureFrom("Anesthesia Intra OP");
		    				MasterMaterialServiceHeaderTbl mms	= new MasterMaterialServiceHeaderTbl();
		    				mms.setMaterialServiceId(Integer.parseInt(str[i]));
		    				otProcBean.setMasterMaterialServiceHeaderTbl(mms);
		    				additionalProclist		=	dao.getAdditionalProcDetails(otProcBean.getPatientDetailsTbl().getPatientId(),otProcBean.getEpisodeDetailsTbl().getEpisodeId(),otProcBean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
		    				Iterator itr			=	additionalProclist.iterator();
		    				while(itr.hasNext()) {
		    					EpisodeServiceRenderedTbl serv	= (EpisodeServiceRenderedTbl)itr.next();
		    					servBean.setMasterDepartmentTbl(serv.getMasterDepartmentTbl());
		    					servBean.setServicePrice(serv.getServicePrice());
		    					servBean.setQuantity(1);
		    					servBean.setServiceAvail((byte)1);
		    					servBean.setConfirmedQty(1);
		    					servBean.setDiscountFlag((byte)0);
		    					servBean.setDeleteFlag((byte)1);
		    					servBean.setBomId(0);
		    					servBean.setPaymentFlag((byte)0);
		    					servBean.setPriority((byte)0);
		    					servBean.setProcessId(bean.getAnesthesiaIntraOp());
		    					servBean.setCaptureFrom("Anesthesia Intra OP");
		    					servBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    					servBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    					servBean.setGeneratedBy(genBy);
		    					servBean.setGeneratedDate(date);
		    					servBean.setGeneratedTime(bean.getGeneratedTime());
		    				}
		    				util.save(otProcBean);
		    				util.save(servBean);
		    			}
		    		}	
		    		request.setAttribute("status","Anesthesia IntraOP Task Successfully Done with Id : "+anesthesiaIntraOpId);
					util.updateCurrentRunningNumber(1052,year,user.getMasterServiceEntityTbl().getServiceEntityId(),anesthesiaIntraOpId);
		    	} else {
		    		request.setAttribute("status","Anesthesia IntraOP Task Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Display AnesthesiaIntraOp
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayAnesthesiaIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			AnesthesiaIntraOpTbl bean			=	(AnesthesiaIntraOpTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList aioList 					=	new ArrayList();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			aioList								=	dao.getAnesthesiaIntraOPDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			if(aioList != null && aioList.size() != 0) {
				Iterator itr					=	aioList.iterator();
				while(itr.hasNext()) {
					AnesthesiaIntraOpTbl aioBean= (AnesthesiaIntraOpTbl)itr.next();
					request.setAttribute("formBean",aioBean);
					String listOfAddtionalProcs = 	dao.getAdditionalProcedures(aioBean.getAnesthesiaIntraOp());
					request.setAttribute("listOfAddtionalProcs",listOfAddtionalProcs);
				}
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Anesthesia Intra Operative Task Not Done For This Patient");
				request.setAttribute("formBean",bean);
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update AnesthesiaIntraOp
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updateAnesthesiaIntraOPTask(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AnesthesiaIntraOpTbl bean			=	(AnesthesiaIntraOpTbl)form;
				EpisodeServiceRenderedTbl servBean	=	new EpisodeServiceRenderedTbl();
				HttpSession userSession				=	request.getSession(false);
				boolean updateFlag					=	false;
				DateFormat timeFormatter			=	new SimpleDateFormat("hh:mm:ss");
				bean.setAnesthesiaIntraOp(request.getParameter("anesthesiaIntraOpId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeon") != null && request.getParameter("assistantSurgeon") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeon")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthesiaId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetist") != null && request.getParameter("assistantAnesthetist") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetist")));
					bean.setEmpDetailsTblByAssistantAnesthesiaId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByPrimaryTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByPrimaryNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("circulatoryNurse") != null && request.getParameter("circulatoryNurse") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("circulatoryNurse")));
					bean.setEmpDetailsTblByPrimaryNurseId(circulatoryNurse);
				}
				bean.setStartDate(util.convertStringToDateFormat(request.getParameter("anesStartDate").trim()));
				bean.setEndDate(util.convertStringToDateFormat(request.getParameter("anesEndDate").trim()));
				String fromHour						=	"00";
				String fromMin 						= 	"00";
				if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
					fromHour						=	request.getParameter("fromHour");
				}
				if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
					fromMin							=	request.getParameter("fromMin");
				}
				String toHour						=	"00";
				String toMin						=	"00";
				bean.setStartTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
				if(request.getParameter("toHour") != null && request.getParameter("toHour") != "") {
					toHour							=	request.getParameter("toHour");
				}
				if(request.getParameter("toMin") != null && request.getParameter("toMin") != "") {
					toMin							=	request.getParameter("toMin");
				}
				bean.setEndTime(timeFormatter.parse(toHour.concat(":").concat(toMin).concat(":").concat("00")));
				MasterAnesthesiaTypeTbl mat			= 	new MasterAnesthesiaTypeTbl();
				if(request.getParameter("anesthesiaType") != null && request.getParameter("anesthesiaType") != "") {
					mat.setAnesthesiaTypeId(Integer.parseInt(request.getParameter("anesthesiaType")));
					bean.setMasterAnesthesiaTypeTbl(mat);
				}
				MasterAntisialogogueTbl mal			=	new MasterAntisialogogueTbl();
				if(request.getParameter("antisialogogue") != null && request.getParameter("antisialogogue") != "") {
					mal.setAntisialogogueId(Integer.parseInt(request.getParameter("antisialogogue")));
					bean.setMasterAntisialogogueTbl(mal);
				}
				MasterEttSizeTbl mes				=	new MasterEttSizeTbl();
				if(request.getParameter("ettSize") != null && request.getParameter("ettSize") != "") {
					mes.setEttSizeId(Integer.parseInt(request.getParameter("ettSize")));
					bean.setMasterEttSizeTbl(mes);
				}
				MasterInductionAgentTbl mia			=	new MasterInductionAgentTbl();
				if(request.getParameter("inductionAgent") != null && request.getParameter("inductionAgent") != "") {
					mia.setInductionAgentId(Integer.parseInt(request.getParameter("inductionAgent")));
					bean.setMasterInductionAgentTbl(mia);
				}
				MasterInhalationAgentTbl min		=	new MasterInhalationAgentTbl();
				if(request.getParameter("inhalationAgent") != null && request.getParameter("inhalationAgent") != "") {
					min.setInhalationAgentId(Integer.parseInt(request.getParameter("inhalationAgent")));
					bean.setMasterInhalationAgentTbl(min);
				}
				MasterIvcathTbl mic					=	new MasterIvcathTbl();
				if(request.getParameter("ivCath") != null && request.getParameter("ivCath") != "") {
					mic.setIvcathId(Integer.parseInt(request.getParameter("ivCath")));
					bean.setMasterIvcathTbl(mic);
				}
				MasterMuscleRelaxantTbl mmr			=	new MasterMuscleRelaxantTbl();
				if(request.getParameter("muscleRelaxant") != null && request.getParameter("muscleRelaxant") != "") {
					mmr.setMuscleRelaxantId(Integer.parseInt(request.getParameter("muscleRelaxant")));
					bean.setMasterMuscleRelaxantTbl(mmr);
				}
				MasterNarcoticsTbl mnt				=	new MasterNarcoticsTbl();
				if(request.getParameter("narcotics") != null && request.getParameter("narcotics") != "") {
					mnt.setNarcoticsId(request.getParameter("narcotics"));
					bean.setMasterNarcoticsTbl(mnt);
				}
				MasterVentilationTbl mvt			=	new MasterVentilationTbl();
				if(request.getParameter("ventilation") != null && request.getParameter("ventilation") != "") {
					mvt.setVentilationId(Integer.parseInt(request.getParameter("ventilation")));
					bean.setMasterVentilationTbl(mvt);
				}
				if(request.getParameter("o2") != null && request.getParameter("o2") != "") {
					bean.setO2(request.getParameter("o2"));
				} else {
					bean.setO2(null);
				}
				if(request.getParameter("n2o") != null && request.getParameter("n2o") != "") {
					bean.setN2o(request.getParameter("n2o"));
				} else {
					bean.setN2o(null);
				}
				if(request.getParameter("localAnesthesiaUsed") != null && request.getParameter("localAnesthesiaUsed") != "") {
					bean.setLocalAnesthesiaUsed(request.getParameter("localAnesthesiaUsed"));
				} else {
					bean.setLocalAnesthesiaUsed(null);
				}
				if(request.getParameter("lpNeedleUsed") != null && request.getParameter("lpNeedleUsed") != "") {
					bean.setLpNeedleUsed(request.getParameter("lpNeedleUsed"));
				} else {
					bean.setLpNeedleUsed(null);
				}
				if(request.getParameter("siteOfInjection") != null && request.getParameter("siteOfInjection") != "") {
					bean.setSiteOfInjection(request.getParameter("siteOfInjection"));
				} else {
					bean.setSiteOfInjection(null);
				}
				MasterPatientPositionTbl mpp		=	new MasterPatientPositionTbl();
				if(request.getParameter("patientPosition") != null && request.getParameter("patientPosition") != "") {
					mpp.setPatientPositionId(Integer.parseInt(request.getParameter("patientPosition")));
					bean.setMasterPatientPositionTbl(mpp);
				}
				MasterIntraOpComplicationsTbl mio	=	new MasterIntraOpComplicationsTbl();
				if(request.getParameter("intraOpComplications") != null && request.getParameter("intraOpComplications") != "") {
					mio.setIntraOpComplicationsId(Integer.parseInt(request.getParameter("intraOpComplications")));
					bean.setMasterIntraOpComplicationsTbl(mio);
				}
				if(request.getParameter("anesthetistNotes") != null && request.getParameter("anesthetistNotes") != "") {
					bean.setAnesthetistNotes(request.getParameter("anesthetistNotes"));
				}		
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	updateFlag							=	util.update(bean);
		    	if(updateFlag) {
		    		dao.deleteOTProcedurePerformed(bean.getAnesthesiaIntraOp());
		    		dao.deleteAdditionalServices(bean.getAnesthesiaIntraOp());
		    		ArrayList additionalProclist	=	new ArrayList();
		    		String str[]					=	request.getParameterValues("actprob");
		    		if(request.getParameterValues("actprob") != null && (!request.getParameterValues("actprob").equals(""))) {
		    			for(int i=0;i<str.length;i++) {
		    				OtProcedurePerformedTbl otProcBean 	= 	new OtProcedurePerformedTbl();	
		    				otProcBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    				otProcBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    				otProcBean.setOtPoaTbl(bean.getOtPoaTbl());
		    				otProcBean.setProcessId(bean.getAnesthesiaIntraOp());
		    				otProcBean.setCaptureFrom("Anesthesia Intra OP");
		    				MasterMaterialServiceHeaderTbl mms	= 	new MasterMaterialServiceHeaderTbl();
		    				mms.setMaterialServiceId(Integer.parseInt(str[i]));
		    				otProcBean.setMasterMaterialServiceHeaderTbl(mms);
		    				additionalProclist					=	dao.getAdditionalProcDetails(otProcBean.getPatientDetailsTbl().getPatientId(),otProcBean.getEpisodeDetailsTbl().getEpisodeId(),otProcBean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
		    				Iterator itr						=	additionalProclist.iterator();
		    				while(itr.hasNext()) {
		    					EpisodeServiceRenderedTbl serv	= 	(EpisodeServiceRenderedTbl)itr.next();
		    					servBean.setServicePrice(serv.getServicePrice());
		    					servBean.setQuantity(1);
		    					servBean.setServiceAvail((byte)1);
		    					servBean.setConfirmedQty(1);
		    					servBean.setDiscountFlag((byte)0);
		    					servBean.setDeleteFlag((byte)1);
		    					servBean.setBomId(0);
		    					servBean.setPaymentFlag((byte)0);
		    					servBean.setPriority((byte)0);
		    					servBean.setProcessId(bean.getAnesthesiaIntraOp());
		    					servBean.setCaptureFrom("Anesthesia Intra OP");
		    					servBean.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    					servBean.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    					servBean.setGeneratedBy(genBy);
		    					servBean.setGeneratedDate(date);
		    					servBean.setGeneratedTime(bean.getGeneratedTime());
		    				}
		    				util.save(otProcBean);
		    				util.save(servBean);
		    			}
		    		}
		    		request.setAttribute("status","Anesthesia IntraOP Task Updated Successfully with Id : "+bean.getAnesthesiaIntraOp());
		    	} else {
		    		request.setAttribute("status","Anesthesia IntraOP Task Updation Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}  	
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Surgeon Notes
	
	/**
	 * Fetching Surgeon Notes Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchSurgeonNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			SurgeonNotesTbl bean				=	(SurgeonNotesTbl)form;
			int isSurgeonNotesDone				=	0;
			int isNursingIntraOPDone			=	0;
			int isPOADone						=	0;
			boolean isPatientFit				= 	false;
			boolean	flag						=	false;
			ArrayList preOpDiagList				=	new ArrayList();
			ArrayList additionalProcList		=	new ArrayList();
			NursingIntraOpTbl nursingIntraOPBean=	new NursingIntraOpTbl();
			OtPoaTbl poaBean					=	new OtPoaTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	 new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			isSurgeonNotesDone					=	dao.checkSurgeonNotesDone(bean.getPatientDetailsTbl().getPatientId());
			if(isSurgeonNotesDone >= 1) {
				request.setAttribute("status","Surgeon Notes Already Done For This Patient");
				bean							=	dao.getSurgeonNotesDetails(bean.getPatientDetailsTbl().getPatientId());
				flag							=	true;
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				isPOADone						=	dao.checkPOADone(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
				if(isPOADone == 0) {
					request.setAttribute("status","POA is Not Done For This Patient");
				} else {
					isPatientFit				= 	dao.getPOAPatientStatus(bean.getPatientDetailsTbl().getPatientId());
					if(isPatientFit) {
						request.setAttribute("formBean",bean);
						poaBean					=	dao.getPOADetails(bean.getPatientDetailsTbl().getPatientId(),currentDate,dateFunction);
						request.setAttribute("poaBean",poaBean);
						isNursingIntraOPDone	=	dao.checkNursingIntraOPDone(bean.getPatientDetailsTbl().getPatientId());
						if(isNursingIntraOPDone != 0) {
							nursingIntraOPBean	=	dao.getNursingIntraOPDetails(bean.getPatientDetailsTbl().getPatientId());
							request.setAttribute("nursingIntraOPBean",nursingIntraOPBean);
						}
						flag					=	true;
					} else {
						request.setAttribute("status","Patient is Unfit to continue Further");
						request.setAttribute("formBean",bean);
					}
				}
			}
			if(flag) {
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				additionalProcList				=	dao.getAdditionalProcDetails(bean);
				if(additionalProcList != null && additionalProcList.size() != 0) {
					request.setAttribute("additionalProcList",additionalProcList);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	
	/**
	 * To Save Surgeon Notes
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward saveSurgeonNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SurgeonNotesTbl bean				=	(SurgeonNotesTbl)form;
				boolean saveFlag					=	false;
				HttpSession userSession				=	request.getSession(false);
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				NursingIntraOpTbl intraOp			=	new NursingIntraOpTbl();
				if(request.getParameter("nursingIntraOPId") != null && request.getParameter("nursingIntraOPId") != "") {
					intraOp.setNursingIntraOp(request.getParameter("nursingIntraOPId"));
					bean.setNursingIntraOpTbl(intraOp);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeonId") != null && request.getParameter("assistantSurgeonId") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeonId")));
					bean.setEmpDetailsTblByAsstSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetistId") != null && request.getParameter("assistantAnesthetistId") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetistId")));
					bean.setEmpDetailsTblByAsstAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("assistantNurseId") != null && request.getParameter("assistantNurseId") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("assistantNurseId")));
					bean.setEmpDetailsTblByAsstNurseId(circulatoryNurse);
				}
				MasterIcdCodesTbl icd				=	new MasterIcdCodesTbl();
				if(request.getParameter("postIcdCode") != null && request.getParameter("postIcdCode") != "") {
					icd.setIcdCodeId(Integer.parseInt(request.getParameter("postIcdCode")));
					bean.setMasterIcdCodesTbl(icd);
				}
				if(request.getParameter("operativeNotes") != null && request.getParameter("operativeNotes") != "") {
					bean.setSurgeonNoteDesc(request.getParameter("operativeNotes"));
				}
				bean.setIsBiopsyPerformed(Boolean.valueOf(request.getParameter("biopsyPerformed")));
				
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String surgeonNotesId				=	"";
		    	surgeonNotesId 						= 	util.getCurrentRunningNumber(1057,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setSurgeonNotesId(surgeonNotesId);
				saveFlag							=	util.save(bean);
		    	if(saveFlag) {
		    		if(bean.getMasterIcdCodesTbl() != null) {
		    			PatientDiagnosisTbl diag	=	new PatientDiagnosisTbl();
		    			diag.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    			diag.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    			diag.setProcessId(bean.getSurgeonNotesId());
		    			diag.setDiagnosisType("Final");
		    			diag.setMasterIcdCodesTbl(bean.getMasterIcdCodesTbl());
		    			diag.setDescription(bean.getMasterIcdCodesTbl().getIcdCodeLongDesc());
		    			diag.setCaptureFrom("Surgeon Notes");
		    			util.save(diag);
		    		}
					request.setAttribute("status","Surgeon Notes Successfully Done with Id : "+surgeonNotesId);
					util.updateCurrentRunningNumber(1057,year,user.getMasterServiceEntityTbl().getServiceEntityId(),surgeonNotesId);
		    	} else {
		    		request.setAttribute("status","Surgeon Notes Saving Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}  	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Display SurgeonNotes
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displaySurgeonNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			SurgeonNotesTbl bean				=	(SurgeonNotesTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList additionalProcList		=	new ArrayList();
			ArrayList snList 					=	new ArrayList();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			snList								=	dao.getSurgeonNotesDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			if(snList != null && snList.size() != 0) {
				Iterator itr					=	snList.iterator();
				while(itr.hasNext()) {
					SurgeonNotesTbl snBean		= (SurgeonNotesTbl)itr.next();
					request.setAttribute("formBean",snBean);
				}
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				additionalProcList				=	dao.getAdditionalProcDetails(bean);
				if(additionalProcList != null && additionalProcList.size() != 0) {
					request.setAttribute("additionalProcList",additionalProcList);
				}
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Surgeon Notes Not Done For This Patient");
				request.setAttribute("formBean",bean);
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update Surgeon Notes
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updateSurgeonNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SurgeonNotesTbl bean				=	(SurgeonNotesTbl)form;
				boolean updateFlag					=	false;
				HttpSession userSession				=	request.getSession(false);
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				bean.setSurgeonNotesId(request.getParameter("surgeonNotesId"));
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				NursingIntraOpTbl intraOp			=	new NursingIntraOpTbl();
				if(request.getParameter("nursingIntraOPId") != null && request.getParameter("nursingIntraOPId") != "") {
					intraOp.setNursingIntraOp(request.getParameter("nursingIntraOPId"));
					bean.setNursingIntraOpTbl(intraOp);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblBySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeonId") != null && request.getParameter("assistantSurgeonId") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeonId")));
					bean.setEmpDetailsTblByAsstSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetistId") != null && request.getParameter("assistantAnesthetistId") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetistId")));
					bean.setEmpDetailsTblByAsstAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("assistantNurseId") != null && request.getParameter("assistantNurseId") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("assistantNurseId")));
					bean.setEmpDetailsTblByAsstNurseId(circulatoryNurse);
				}
				MasterIcdCodesTbl icd				=	new MasterIcdCodesTbl();
				if(request.getParameter("postIcdCode") != null && request.getParameter("postIcdCode") != "") {
					icd.setIcdCodeId(Integer.parseInt(request.getParameter("postIcdCode")));
					icd.setIcdCodeLongDesc(request.getParameter("postIcdCodeLongDesc"));
					bean.setMasterIcdCodesTbl(icd);
				}
				if(request.getParameter("operativeNotes") != null && request.getParameter("operativeNotes") != "") {
					bean.setSurgeonNoteDesc(request.getParameter("operativeNotes"));
				}
				bean.setIsBiopsyPerformed(Boolean.valueOf(request.getParameter("biopsyPerformed")));
				/*String username						=	"";
				if(userSession.getAttribute("LoginUser") != null) {
					username						=	userSession.getAttribute("LoginUser").toString();
				}*/
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	updateFlag							=	util.update(bean);
		    	if(updateFlag) {
		    		dao.deleteDiagnosisValues(bean.getSurgeonNotesId());
		    		if(bean.getMasterIcdCodesTbl() != null) {
		    			PatientDiagnosisTbl diag	=	new PatientDiagnosisTbl();
		    			diag.setPatientDetailsTbl(bean.getPatientDetailsTbl());
		    			diag.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
		    			diag.setProcessId(bean.getSurgeonNotesId());
		    			diag.setDiagnosisType("Final");
		    			diag.setMasterIcdCodesTbl(bean.getMasterIcdCodesTbl());
		    			
		    			diag.setDescription(bean.getMasterIcdCodesTbl().getIcdCodeLongDesc());
		    			diag.setCaptureFrom("Surgeon Notes");
		    			util.save(diag);
		    		}
					request.setAttribute("status","Surgeon Notes Updated Successfully with Id : "+bean.getSurgeonNotesId());
		    	} else {
		    		request.setAttribute("status","Surgeon Notes Updation Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// PACU
	
	/**
	 * Fetching PACU
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchPACU(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			PacuDetailsTbl bean					=	(PacuDetailsTbl)form;
			int isPACUDone						=	0;
			int isNursingIntraOPDone			=	0;
			boolean	flag						=	false;
			ArrayList preOpDiagList				=	new ArrayList();
			ArrayList additionalProcList		=	new ArrayList();
			NursingIntraOpTbl nursingIntraOpBean=	new NursingIntraOpTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	 new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			isPACUDone							=	dao.checkPACUDone(bean.getPatientDetailsTbl().getPatientId());
			if(isPACUDone >= 1) {
				request.setAttribute("status","PACU Already Done For This Patient");
				bean							=	dao.getPACUDetails(bean.getPatientDetailsTbl().getPatientId());
				flag							=	true;
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				isNursingIntraOPDone			=	dao.checkNursingIntraOPDone(bean.getPatientDetailsTbl().getPatientId());
				if(isNursingIntraOPDone == 0) {
					request.setAttribute("status","Nursing IntraOP is Not Done For This Patient");
				} else {
					flag						=	true;
					nursingIntraOpBean				=	dao.getNursingIntraOPDetails(bean.getPatientDetailsTbl().getPatientId());
					request.setAttribute("nursingIntraOpBean",nursingIntraOpBean);
				}
				request.setAttribute("formBean",bean);
			}
			if(flag) {
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				additionalProcList				=	dao.getAdditionalProcDetails(bean);
				if(additionalProcList != null && additionalProcList.size() != 0) {
					request.setAttribute("additionalProcList",additionalProcList);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	
	/**
	 * To Save PACU
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward savePACU(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PacuDetailsTbl bean					=	(PacuDetailsTbl)form;
				boolean saveFlag					=	false;
				HttpSession userSession				=	request.getSession(false);
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTblByPrimaryProcedureId(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeonId") != null && request.getParameter("assistantSurgeonId") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeonId")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetistId") != null && request.getParameter("assistantAnesthetistId") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetistId")));
					bean.setEmpDetailsTblByAssistantAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByScrubNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("assistantNurseId") != null && request.getParameter("assistantNurseId") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("assistantNurseId")));
					bean.setEmpDetailsTblByCirculatoryNurseId(circulatoryNurse);
				}
				if(request.getParameter("comments") != null && request.getParameter("comments") != "") {
					bean.setComments(request.getParameter("comments"));
				}
				if(request.getParameter("specialInstruction") != null && request.getParameter("specialInstruction") != "") {
					bean.setSpecialInstruction(request.getParameter("specialInstruction"));
				}
				MasterTransferTbl transfer			=	new MasterTransferTbl();
				if(request.getParameter("transfer") != null && !request.getParameter("transfer").equals("")) {
					transfer.setTransferId(Integer.parseInt(request.getParameter("transfer")));
					bean.setMasterTransferTbl(transfer);
				}
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String pacuId						=	"";
		    	pacuId 								= 	util.getCurrentRunningNumber(1058,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setPacuId(pacuId);
				saveFlag							=	util.save(bean);
		    	if(saveFlag) {
		    		request.setAttribute("status","PACU Successfully Done with Id : "+pacuId);
		    		util.updateCurrentRunningNumber(1058,year,user.getMasterServiceEntityTbl().getServiceEntityId(),pacuId);
		    	} else {
		    		request.setAttribute("status","PACU saving Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Display PACU
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayPACU(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			PacuDetailsTbl bean					=	(PacuDetailsTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList additionalProcList		=	new ArrayList();
			ArrayList pacuList 					=	new ArrayList();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			pacuList								=	dao.getPACUDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			if(pacuList != null && pacuList.size() != 0) {
				Iterator itr					=	pacuList.iterator();
				while(itr.hasNext()) {
					PacuDetailsTbl pacuBean		= (PacuDetailsTbl)itr.next();
					request.setAttribute("formBean",pacuBean);
				}
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				additionalProcList				=	dao.getAdditionalProcDetails(bean);
				if(additionalProcList != null && additionalProcList.size() != 0) {
					request.setAttribute("additionalProcList",additionalProcList);
				}
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","PACU Not Done For This Patient");
				request.setAttribute("formBean",bean);
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update PACU
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updatePACU(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PacuDetailsTbl bean					=	(PacuDetailsTbl)form;
				HttpSession userSession				=	request.getSession(false);
				boolean updateFlag					=	false;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				bean.setPacuId(request.getParameter("pacuId"));
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTblByPrimaryProcedureId(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeonId") != null && request.getParameter("assistantSurgeonId") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeonId")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetistId") != null && request.getParameter("assistantAnesthetistId") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetistId")));
					bean.setEmpDetailsTblByAssistantAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByScrubNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("assistantNurseId") != null && request.getParameter("assistantNurseId") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("assistantNurseId")));
					bean.setEmpDetailsTblByCirculatoryNurseId(circulatoryNurse);
				}
				if(request.getParameter("comments") != null && request.getParameter("comments") != "") {
					bean.setComments(request.getParameter("comments"));
				}
				if(request.getParameter("specialInstruction") != null && request.getParameter("specialInstruction") != "") {
					bean.setSpecialInstruction(request.getParameter("specialInstruction"));
				}
				MasterTransferTbl transfer			=	new MasterTransferTbl();
				if(request.getParameter("transfer") != null && !request.getParameter("transfer").equals("")) {
					transfer.setTransferId(Integer.parseInt(request.getParameter("transfer")));
					bean.setMasterTransferTbl(transfer);
				}
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	updateFlag							=	util.update(bean);
		    	if(updateFlag) {
		    		request.setAttribute("status","PACU Updated Successfully with Id : "+bean.getPacuId());
		    	} else {
		    		request.setAttribute("status","PACU Updation Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}  	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Nursing PostOP Care
	
	/**
	 * Fetching NursingPostOPCare
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetchNursingPostOPCare(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			NursingPostOpTbl bean				=	(NursingPostOpTbl)form;
			int isNursingPostOPCareDone			=	0;
			int isPACUDone						=	0;
			boolean	flag						=	false;
			ArrayList preOpDiagList				=	new ArrayList();
			ArrayList additionalProcList		=	new ArrayList();
			ArrayList postOPDiagList			=	new ArrayList();
			String intraOPComplications			=	"";
			PacuDetailsTbl pacuBean				=	new PacuDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	 new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			isNursingPostOPCareDone				=	dao.checkNursingPostOPCareDone(bean.getPatientDetailsTbl().getPatientId());
			if(isNursingPostOPCareDone >= 1) {
				request.setAttribute("status","Nursing PostOP Care Already Done For This Patient");
				bean							=	dao.getNursingPostOPCareDetails(bean.getPatientDetailsTbl().getPatientId());
				flag							=	true;
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			} else {
				isPACUDone						=	dao.checkPACUDone(bean.getPatientDetailsTbl().getPatientId());
				if(isPACUDone == 0) {
					request.setAttribute("status","PACU is Not Done For This Patient");
				} else {
					flag						=	true;
					pacuBean					=	dao.getPACUDetails(bean.getPatientDetailsTbl().getPatientId());
					request.setAttribute("pacuBean",pacuBean);
				}
				request.setAttribute("formBean",bean);
			}
			if(flag) {
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				additionalProcList				=	dao.getAdditionalProcDetails(bean);
				if(additionalProcList != null && additionalProcList.size() != 0) {
					request.setAttribute("additionalProcList",additionalProcList);
				}
				postOPDiagList					=	dao.getPostOPDiagnosisDetails(bean);
				if(postOPDiagList != null && postOPDiagList.size() != 0) {
					request.setAttribute("postOPDiagList",postOPDiagList);
				}
				intraOPComplications			=	dao.getIntraOPComplications(bean);
				if(intraOPComplications != null && intraOPComplications != "") {
					request.setAttribute("intraOPComplications",intraOPComplications);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	
	/**
	 * To Save NursingPostOPCare
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward saveNursingPostOPCare(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				NursingPostOpTbl bean				=	(NursingPostOpTbl)form;
				boolean saveFlag					=	false;
				HttpSession userSession				=	request.getSession(false);
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				PacuDetailsTbl pacu					=	new PacuDetailsTbl();
				if(request.getParameter("pacuId") != null && request.getParameter("pacuId") != "") {
					pacu.setPacuId(request.getParameter("pacuId"));
					bean.setPacuDetailsTbl(pacu);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeonId") != null && request.getParameter("assistantSurgeonId") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeonId")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetistId") != null && request.getParameter("assistantAnesthetistId") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetistId")));
					bean.setEmpDetailsTblByAssistantAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByPrimaryTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByPrimaryNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("assistantNurseId") != null && request.getParameter("assistantNurseId") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("assistantNurseId")));
					bean.setEmpDetailsTblByAssistantNurseId(circulatoryNurse);
				}
				bean.setIfIntubated(Boolean.valueOf(request.getParameter("intubated")));
				if(bean.isIfIntubated()) {
					if(request.getParameter("mode") != null && request.getParameter("mode") != "") {
						bean.setMode(request.getParameter("mode"));
					}
					if(request.getParameter("expiratoryRate") != null && !request.getParameter("expiratoryRate").equals("")) {					
						bean.setExpiratoryVolume(request.getParameter("expiratoryRate"));
					}
					if(request.getParameter("minuteVolume") != null && !request.getParameter("minuteVolume").equals("")) {					
						bean.setMinVolume(request.getParameter("minuteVolume"));
					}
					if(request.getParameter("fio2") != null && !request.getParameter("fio2").equals("")) {					
						bean.setFio2(request.getParameter("fio2"));
					}
					if(request.getParameter("intubateDate") != null && !request.getParameter("intubateDate").equals("")) {					
						bean.setDate(util.convertStringToDateFormat(request.getParameter("intubateDate")));
					}
					if(request.getParameter("inspiratoryRate") != null && !request.getParameter("inspiratoryRate").equals("")) {					
						bean.setInspiratoryRate(request.getParameter("inspiratoryRate"));
					}
					if(request.getParameter("tidalVolume") != null && !request.getParameter("tidalVolume").equals("")) {					
						bean.setTidalVolume(request.getParameter("tidalVolume"));
					}
					if(request.getParameter("airwayPressure") != null && !request.getParameter("airwayPressure").equals("")) {					
						bean.setAirwayPressure(request.getParameter("airwayPressure"));
					}
					if(request.getParameter("saturation") != null && !request.getParameter("saturation").equals("")) {					
						bean.setSaturation(request.getParameter("saturation"));
					}
					// Time
					String fromHour					=	"00";
					String fromMin 					= 	"00";
					if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
						fromHour					=	request.getParameter("fromHour");
					}
					if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
						fromMin						=	request.getParameter("fromMin");
					}
					bean.setTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
					bean.setExtubation(Boolean.valueOf(request.getParameter("intubated")));
					if(bean.isExtubation()) {
						EmpDetailsTbl anaesthesist	=	new EmpDetailsTbl();
						if(request.getParameter("anaesthetistName") != null && request.getParameter("anaesthetistName") != "") {
							anaesthesist.setEmployeeId(Long.parseLong(request.getParameter("anaesthetistName")));
							bean.setEmpDetailsTblByAnesthetistId(anaesthesist);
						}
						EmpDetailsTbl nurse			=	new EmpDetailsTbl();
						if(request.getParameter("nurseName") != null && request.getParameter("nurseName") != "") {
							nurse.setEmployeeId(Long.parseLong(request.getParameter("nurseName")));
							bean.setEmpDetailsTblByNurseId(nurse);
						}
					}
				}
				MasterInvasiveLineInSituTbl invasive=	 new MasterInvasiveLineInSituTbl();
				if(request.getParameter("invasiveLine") != null && request.getParameter("invasiveLine") != "") {
					invasive.setInvasiveLineInSituId(Integer.parseInt(request.getParameter("invasiveLine")));
					bean.setMasterInvasiveLineInSituTbl(invasive);
				}
				if(request.getParameter("dressing") != null && request.getParameter("dressing") != "") {
					bean.setDressing(request.getParameter("dressing"));
				}
				MasterTransferTbl transfer			=	 new MasterTransferTbl();
				if(request.getParameter("transfer") != null && request.getParameter("transfer") != "") {
					transfer.setTransferId(Integer.parseInt(request.getParameter("transfer")));
					bean.setMasterTransferTbl(transfer);
				}
				if(request.getParameter("comments") != null && request.getParameter("comments") != "") {
					bean.setComments(request.getParameter("comments"));
				}			
				
				UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName()+"-";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		    	String nursingPostOPId				=	"";
		    	nursingPostOPId 					= 	util.getCurrentRunningNumber(1062,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				bean.setNursingPostOpId(nursingPostOPId);
				saveFlag							=	util.save(bean);
		    	if(saveFlag) {
		    		request.setAttribute("status","NursingPostOPCare Successfully Done with Id : "+nursingPostOPId);
		    		util.updateCurrentRunningNumber(1062,year,user.getMasterServiceEntityTbl().getServiceEntityId(),nursingPostOPId);
		    	} else {
		    		request.setAttribute("status","NursingPostOPCare saving Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Display NursingPostOPCare
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayNursingPostOPCare(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			NursingPostOpTbl bean				=	(NursingPostOpTbl)form;
			ArrayList preOpDiagList 			=	new ArrayList();
			ArrayList additionalProcList		=	new ArrayList();
			ArrayList nursingPostOPCareList 	=	new ArrayList();
			ArrayList postOPDiagList			=	new ArrayList();
			String intraOPComplications			=	"";
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			bean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			bean.setEpisodeDetailsTbl(ed);
			OtPoaTbl ot							=	new OtPoaTbl();
			ot.setOtId(request.getParameter("otId"));
			bean.setOtPoaTbl(ot);
			nursingPostOPCareList				=	dao.getNursingPostOPCareDetailsForDisplay(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
			if(nursingPostOPCareList != null && nursingPostOPCareList.size() != 0) {
				Iterator itr					=	nursingPostOPCareList.iterator();
				while(itr.hasNext()) {
					NursingPostOpTbl postOPBean	= 	(NursingPostOpTbl)itr.next();
					request.setAttribute("formBean",postOPBean);
				}
				preOpDiagList					=	dao.getPreOPDiagnosisDetails(bean);
				if(preOpDiagList != null && preOpDiagList.size() != 0) {
					request.setAttribute("preOpDiagList",preOpDiagList);
				}
				additionalProcList				=	dao.getAdditionalProcDetails(bean);
				if(additionalProcList != null && additionalProcList.size() != 0) {
					request.setAttribute("additionalProcList",additionalProcList);
				}
				postOPDiagList					=	dao.getPostOPDiagnosisDetails(bean);
				if(postOPDiagList != null && postOPDiagList.size() != 0) {
					request.setAttribute("postOPDiagList",postOPDiagList);
				}
				intraOPComplications			=	dao.getIntraOPComplications(bean);
				if(intraOPComplications != null && intraOPComplications != "") {
					request.setAttribute("intraOPComplications",intraOPComplications);
				}
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","NursingPostOPCare Not Done For This Patient");
				request.setAttribute("formBean",bean);
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Update NursingPostOPCare
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward updateNursingPostOPCare(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				NursingPostOpTbl bean				=	(NursingPostOpTbl)form;
				boolean updateFlag					=	false;
				HttpSession userSession				=	request.getSession(false);
				bean.setNursingPostOpId(request.getParameter("nursingPostOPCareId"));
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(ed);
				OtPoaTbl ot							=	new OtPoaTbl();
				ot.setOtId(request.getParameter("otId"));
				bean.setOtPoaTbl(ot);
				PacuDetailsTbl pacu					=	new PacuDetailsTbl();
				if(request.getParameter("pacuId") != null && request.getParameter("pacuId") != "") {
					pacu.setPacuId(request.getParameter("pacuId"));
					bean.setPacuDetailsTbl(pacu);
				}
				MasterMaterialServiceHeaderTbl msh	=	new MasterMaterialServiceHeaderTbl();
				if(request.getParameter("procedureId") != null && request.getParameter("procedureId") != "") {
					msh.setMaterialServiceId(Integer.parseInt(request.getParameter("procedureId")));
					bean.setMasterMaterialServiceHeaderTbl(msh);
				}
				EmpDetailsTbl primarySurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("surgeonId") != null && request.getParameter("surgeonId") != "") {
					primarySurgeon.setEmployeeId(Long.parseLong(request.getParameter("surgeonId")));
					bean.setEmpDetailsTblByPrimarySurgeonId(primarySurgeon);
				}
				EmpDetailsTbl assistantSurgeon		=	new EmpDetailsTbl();
				if(request.getParameter("assistantSurgeonId") != null && request.getParameter("assistantSurgeonId") != "") {
					assistantSurgeon.setEmployeeId(Long.parseLong(request.getParameter("assistantSurgeonId")));
					bean.setEmpDetailsTblByAssistantSurgeonId(assistantSurgeon);
				}
				EmpDetailsTbl primaryAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("anesthetistId") != null && request.getParameter("anesthetistId") != "") {
					primaryAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("anesthetistId")));
					bean.setEmpDetailsTblByPrimaryAnesthetistId(primaryAnesthesist);
				}
				EmpDetailsTbl assistantAnesthesist	=	new EmpDetailsTbl();
				if(request.getParameter("assistantAnesthetistId") != null && request.getParameter("assistantAnesthetistId") != "") {
					assistantAnesthesist.setEmployeeId(Long.parseLong(request.getParameter("assistantAnesthetistId")));
					bean.setEmpDetailsTblByAssistantAnesthetistId(assistantAnesthesist);
				}
				EmpDetailsTbl primaryTechnician		=	new EmpDetailsTbl();
				if(request.getParameter("technicianId") != null && request.getParameter("technicianId") != "") {
					primaryTechnician.setEmployeeId(Long.parseLong(request.getParameter("technicianId")));
					bean.setEmpDetailsTblByPrimaryTechnicianId(primaryTechnician);
				}
				EmpDetailsTbl scrubNurse			=	new EmpDetailsTbl();
				if(request.getParameter("nurseId") != null && request.getParameter("nurseId") != "") {
					scrubNurse.setEmployeeId(Long.parseLong(request.getParameter("nurseId")));
					bean.setEmpDetailsTblByPrimaryNurseId(scrubNurse);
				}
				EmpDetailsTbl circulatoryNurse		=	new EmpDetailsTbl();
				if(request.getParameter("assistantNurseId") != null && request.getParameter("assistantNurseId") != "") {
					circulatoryNurse.setEmployeeId(Long.parseLong(request.getParameter("assistantNurseId")));
					bean.setEmpDetailsTblByAssistantNurseId(circulatoryNurse);
				}			
				bean.setIfIntubated(Boolean.valueOf(request.getParameter("intubated")));
				if(bean.isIfIntubated()) {
					if(request.getParameter("mode") != null && request.getParameter("mode") != "") {
						bean.setMode(request.getParameter("mode"));
					}
					if(request.getParameter("expiratoryRate") != null && !request.getParameter("expiratoryRate").equals("")) {					
						bean.setExpiratoryVolume(request.getParameter("expiratoryRate"));
					}
					if(request.getParameter("minuteVolume") != null && !request.getParameter("minuteVolume").equals("")) {					
						bean.setMinVolume(request.getParameter("minuteVolume"));
					}
					if(request.getParameter("fio2") != null && !request.getParameter("fio2").equals("")) {					
						bean.setFio2(request.getParameter("fio2"));
					}
					if(request.getParameter("intubateDate") != null && !request.getParameter("intubateDate").equals("")) {					
						bean.setDate(util.convertStringToDateFormat(request.getParameter("intubateDate")));
					}
					if(request.getParameter("inspiratoryRate") != null && !request.getParameter("inspiratoryRate").equals("")) {					
						bean.setInspiratoryRate(request.getParameter("inspiratoryRate"));
					}
					if(request.getParameter("tidalVolume") != null && !request.getParameter("tidalVolume").equals("")) {					
						bean.setTidalVolume(request.getParameter("tidalVolume"));
					}
					if(request.getParameter("airwayPressure") != null && !request.getParameter("airwayPressure").equals("")) {					
						bean.setAirwayPressure(request.getParameter("airwayPressure"));
					}
					if(request.getParameter("saturation") != null && !request.getParameter("saturation").equals("")) {					
						bean.setSaturation(request.getParameter("saturation"));
					}
					// Time
					String fromHour					=	"00";
					String fromMin 					= 	"00";
					if(request.getParameter("fromHour") != null && request.getParameter("fromHour") != "") {
						fromHour					=	request.getParameter("fromHour");
					}
					if(request.getParameter("fromMin") != null && request.getParameter("fromMin") != "") {
						fromMin						=	request.getParameter("fromMin");
					}
					bean.setTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
					bean.setExtubation(Boolean.valueOf(request.getParameter("intubated")));
					if(bean.isExtubation()) {
						EmpDetailsTbl anaesthesist	=	new EmpDetailsTbl();
						if(request.getParameter("anaesthetistName") != null && request.getParameter("anaesthetistName") != "") {
							anaesthesist.setEmployeeId(Long.parseLong(request.getParameter("anaesthetistName")));
							bean.setEmpDetailsTblByAnesthetistId(anaesthesist);
						}
						EmpDetailsTbl nurse			=	new EmpDetailsTbl();
						if(request.getParameter("nurseName") != null && request.getParameter("nurseName") != "") {
							nurse.setEmployeeId(Long.parseLong(request.getParameter("nurseName")));
							bean.setEmpDetailsTblByNurseId(nurse);
						}
					}
				}
				MasterInvasiveLineInSituTbl invasive=	 new MasterInvasiveLineInSituTbl();
				if(request.getParameter("invasiveLine") != null && request.getParameter("invasiveLine") != "") {
					invasive.setInvasiveLineInSituId(Integer.parseInt(request.getParameter("invasiveLine")));
					bean.setMasterInvasiveLineInSituTbl(invasive);
				}
				if(request.getParameter("dressing") != null && request.getParameter("dressing") != "") {
					bean.setDressing(request.getParameter("dressing"));
				}
				MasterTransferTbl transfer			=	 new MasterTransferTbl();
				if(request.getParameter("transfer") != null && request.getParameter("transfer") != "") {
					transfer.setTransferId(Integer.parseInt(request.getParameter("transfer")));
					bean.setMasterTransferTbl(transfer);
				}
				if(request.getParameter("comments") != null && request.getParameter("comments") != "") {
					bean.setComments(request.getParameter("comments"));
				}
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				bean.setGeneratedBy(genBy);
				Date date							=	new Date();
				Calendar cal 						= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	updateFlag							=	util.update(bean);
		    	if(updateFlag) {
		    		request.setAttribute("status","NursingPostOPCare Updated Successfully with Id : "+bean.getNursingPostOpId());
		    	} else {
		    		request.setAttribute("status","NursingPostOPCare Updation Failed");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
}