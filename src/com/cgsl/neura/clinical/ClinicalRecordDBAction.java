package com.cgsl.neura.clinical;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;
import java.util.Map;
import java.util.HashMap;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.hibernate.Session;

import com.cgsl.neura.bean.AncNoteHeaderTbl;
import com.cgsl.neura.bean.AncNoteItemTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.ClinicalRecordDashBoardVO;
import com.cgsl.neura.bean.ClinicalRecordInputVO;
import com.cgsl.neura.bean.CovidScreenTbl;
import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.DischargeHeaderTbl;
import com.cgsl.neura.bean.DocCrossReferralTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.ExternalReferralHeaderTbl;
import com.cgsl.neura.bean.HamiltonAnxietyTbl;
import com.cgsl.neura.bean.MasterAssessmentTbl;
import com.cgsl.neura.bean.MasterBedManagementReasonTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterCareTypeTbl;
import com.cgsl.neura.bean.MasterCheifComplaintsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEcogTbl;
import com.cgsl.neura.bean.MasterFinding1Tbl;
import com.cgsl.neura.bean.MasterFinding2Tbl;
import com.cgsl.neura.bean.MasterFinding3Tbl;
import com.cgsl.neura.bean.MasterFinding4Tbl;
import com.cgsl.neura.bean.MasterGeneralExaminationTbl;
import com.cgsl.neura.bean.MasterHistoryChiefComplaintsTbl;
import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterMenstrualHistoryTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterOccupationalHistoryTbl;
import com.cgsl.neura.bean.MasterPastMedicalSurgicalHistoryTbl;
import com.cgsl.neura.bean.MasterPayerPlanTbl;
import com.cgsl.neura.bean.MasterPersonalHistoryTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterReviewSystemsTbl;
import com.cgsl.neura.bean.MasterRosExaminationTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MealPlanTbl;
import com.cgsl.neura.bean.MedicalAdmissionRecordTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.OpFollowupNoteTbl;
import com.cgsl.neura.bean.OpPrescriptionTemplateTbl;
import com.cgsl.neura.bean.PatHistPresentIllnessTbl;
import com.cgsl.neura.bean.PatientBannerNotesTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientChildBirthDetailsTbl;
import com.cgsl.neura.bean.PatientClinicalImagesTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientEcogTbl;
import com.cgsl.neura.bean.PatientFamilyHistoryTbl;
import com.cgsl.neura.bean.PatientGeneralExaminationTbl;
import com.cgsl.neura.bean.PatientImmunizationsTbl;
import com.cgsl.neura.bean.PatientMedicationHistoryTbl;
import com.cgsl.neura.bean.PatientMenstrualHistoryTbl;
import com.cgsl.neura.bean.PatientObstetricHistoryTbl;
import com.cgsl.neura.bean.PatientOccupationalHistoryTbl;
import com.cgsl.neura.bean.PatientPersonalHistoryTbl;
import com.cgsl.neura.bean.PatientPhysicianAdviceTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PatientProceduresTbl;
import com.cgsl.neura.bean.PatientReviewOfSystemsTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.PatientSocialHistoryTbl;
import com.cgsl.neura.bean.PatientSurgicalHistoryTbl;
import com.cgsl.neura.bean.PhysiotherapyTbl;
import com.cgsl.neura.bean.ReferralConsultantsTbl;
import com.cgsl.neura.bean.RylesTubeTbl;
import com.cgsl.neura.bean.TransferBedTbl;
import com.cgsl.neura.bean.TreatmentHistoryTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.ZungDepressionTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.ClinicalRecordAjaxAction;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.ExcellCreator;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfCell;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.sun.enterprise.util.StringUtils;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})

public class ClinicalRecordDBAction extends DispatchAction{
	org.apache.log4j.Logger log	=	Logger.getLogger(ClinicalRecordDBAction.class);	
	ClinicalRecordDAO 		dao =	new ClinicalRecordDAO();
	Utility util				=	Utility.getInstance();
	UtilityDAO		utilDao		=	UtilityDAO.getInstance();
	ClinicalRecordAjaxAction ClinicalRecordAjaxAction = new ClinicalRecordAjaxAction();

	SimpleDateFormat sdfd		=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfd1		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfGlobal	 	=	new SimpleDateFormat(util.getDateFormat());


	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward showClinicalRecord(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String patId			=	request.getParameter("patientId");
		String epiId			=	request.getParameter("episodeId");
		String tempId			=	request.getParameter("templateId");
		EpisodeDetailsTbl ed	=	dao.getEpisodeDetails(patId,epiId);
		TurnAroundConsTbl turn	=	null;
		if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("") && !request.getParameter("tatId").equalsIgnoreCase("undefined")){
			ed.setTatId(Integer.parseInt(request.getParameter("tatId")));
			turn	=	new TurnAroundConsTbl();
			turn	=	(TurnAroundConsTbl)util.getObject("TurnAroundConsTbl", "tatId", "", Integer.parseInt(request.getParameter("tatId")), 0);
			if(turn!=null) {
				ed.setEmpDetailsTbl(turn.getEmpDetailsTbl());
			}
		}
		String opFollowUpNoteId = "";
		if(request.getParameter("opFollowUpNoteId")!=null && !request.getParameter("opFollowUpNoteId").equalsIgnoreCase("") && !request.getParameter("opFollowUpNoteId").equalsIgnoreCase("undefined")){
			opFollowUpNoteId = request.getParameter("opFollowUpNoteId");
		}
		if(request.getParameter("encounterStatus")!=null && !request.getParameter("encounterStatus").equals("")){
			request.setAttribute("encounterStatus",request.getParameter("encounterStatus"));
		}
		request.setAttribute("episodeBean",ed);
		if(tempId.equalsIgnoreCase("dischargeNote")){
			DischargeHeaderTbl dis = (DischargeHeaderTbl)util.getObjectWithTwoConditions("DischargeHeaderTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epiId);
			if(dis!=null){
				request.setAttribute("formBean", dis);
				request.setAttribute("buttonText", "Reprint");
			}
			return mapping.findForward("dischargeNote");
		}else if (tempId.equalsIgnoreCase("opFollowUpNote")){
			OpFollowupNoteTbl followUpNote = null;
			if(opFollowUpNoteId!=null && !opFollowUpNoteId.equals("")){
				followUpNote = (OpFollowupNoteTbl)util.getObjectWithTwoConditions("OpFollowupNoteTbl", "opFollowupNoteId", opFollowUpNoteId, "episodeDetailsTbl.episodeId", epiId);
			}else{
				followUpNote = (OpFollowupNoteTbl)util.getObjectWithTwoConditions("OpFollowupNoteTbl", "turnAroundConsTbl.tatId", request.getParameter("tatId"), "episodeDetailsTbl.episodeId", epiId);
			}
			String medListForOpFollowUp="";  
			if(followUpNote!=null){
				ArrayList<PatientPrescribeDrugsTbl> patientPrescriptionDrugsTbl =(ArrayList<PatientPrescribeDrugsTbl>)util.getListObjectWithTwoConditions("PatientPrescribeDrugsTbl", "episodeDetailsTbl.episodeId", epiId, "", "");
				if(patientPrescriptionDrugsTbl!=null && !patientPrescriptionDrugsTbl.equals("")){
					Iterator it =patientPrescriptionDrugsTbl.iterator();
					while(it.hasNext()){
						PatientPrescribeDrugsTbl patPresDrugTbl =(PatientPrescribeDrugsTbl)it.next();
						if(patPresDrugTbl!=null && !patPresDrugTbl.equals("")){
								medListForOpFollowUp=medListForOpFollowUp+patPresDrugTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc();
							if(patPresDrugTbl.getMedInsts()!=null && !patPresDrugTbl.getMedInsts().equals(""))
								medListForOpFollowUp=medListForOpFollowUp+"* "+patPresDrugTbl.getMedInsts();
							if(patPresDrugTbl.getDosesPeriod()!=null && !patPresDrugTbl.getDosesPeriod().equals(""))
								medListForOpFollowUp=medListForOpFollowUp+","+patPresDrugTbl.getDosesPeriod();
						}
						medListForOpFollowUp=medListForOpFollowUp+"</br>";
					}
				}
				
				request.setAttribute("formBean", followUpNote);
				request.setAttribute("medListForOpFollowUp", medListForOpFollowUp);
				request.setAttribute("buttonText", "Reprint");
			}
			return mapping.findForward("opFollowUpNote");
		}else if(tempId.equalsIgnoreCase("PrescriptionNote")){	
			return mapping.findForward("PrescriptionNote");	
		}else if(tempId.equalsIgnoreCase("opFollowUpNote")){
			return mapping.findForward("opFollowUpNote");	
		}else if(tempId.equalsIgnoreCase("neuroClinicalNote")){
			return mapping.findForward("neuroClinicalNote");
		}else{
			return mapping.findForward("success");
		}
	}
	public ActionForward showClosedEpisodeDischargePrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String patId			=	request.getParameter("patientId");
		String epiId			=	request.getParameter("episodeId");
		String tempId			=	request.getParameter("templateId");
		EpisodeDetailsTbl ed	=	dao.getEpisodeDetails(patId,epiId);
		request.setAttribute("episodeBean",ed);
		if(tempId.equalsIgnoreCase("dischargeNote")){
			DischargeHeaderTbl dis = (DischargeHeaderTbl)util.getObjectWithTwoConditions("DischargeHeaderTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epiId);
			if(dis != null){
				request.setAttribute("formBean", dis);
				request.setAttribute("buttonText", "Reprint");
			}
			return mapping.findForward("closedEpisodeDischargeNote");
		}else{
			return mapping.findForward("success");
		}
	}
	
	public ActionForward multipleImageSave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			LocalTime currentTime = LocalTime.now();
			Long employeeId=0l;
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
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
				employeeId						=	user.getEmpDetailsTbl().getEmployeeId();
			}
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			Date date		 				=	new Date(serverTime);	
			PatientDetailsTbl pat			=	null;
			EpisodeDetailsTbl epd			=	null;
			MasterDepartmentTbl masterDepartmentTbl =null;
			EmpDetailsTbl emp =null;
			boolean flag					=	false;
			String patId= "";
			String EpisodeIds="";
			String  department="";
			PatientClinicalRecordTbl  hvo  	=  (PatientClinicalRecordTbl)form;
			List myFiles 			=	(List) hvo.getUploads();
			if(myFiles.isEmpty()){
            	util.setUploadFilesWhenDataNotFilledWithPredefined(form, hvo, myFiles);
				}
				for(int i=0;i<myFiles.size();i++){
				if(myFiles.get(i)!= null) {
					PatientClinicalImagesTbl pci 	= 	new PatientClinicalImagesTbl();
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
						pat				=	new PatientDetailsTbl();
						patId = request.getParameter("patientId");
						pat.setPatientId(request.getParameter("patientId"));
					}
					pci.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
						epd				=	new EpisodeDetailsTbl();
						EpisodeIds      = request.getParameter("episodeId");
						epd.setEpisodeId(request.getParameter("episodeId"));
					}
					if(request.getParameter("userId"+i)!=null && !request.getParameter("userId"+i).equalsIgnoreCase("")){
						masterDepartmentTbl				=	new MasterDepartmentTbl();
						department  =request.getParameter("userId"+i);
						masterDepartmentTbl.setDeptId(Integer.parseInt(request.getParameter("userId"+i)));
					}
					pci.setEpisodeDetailsTbl(epd);
					pci.setMasterDepartmentTbl(masterDepartmentTbl);
					pci.setGeneratedDate(date);
					pci.setGeneratedTime(date);
					pci.setGeneratedBy(genBy);
					if(employeeId!=null && !employeeId.equals("")) {
						emp = new EmpDetailsTbl();
						emp.setEmployeeId(employeeId);
						pci.setEmpDetailsTbl(emp);
					}
					
					
					final Properties imgProperty = new Properties();
					 final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
					 try {
                       imgProperty.load(inStream);
                   }
                   catch (IOException e) {
                       e.printStackTrace();
                   }
                   final String imgPath = imgProperty.getProperty("patientClinicalimages");
                   final File master = new File(imgPath);
                   if (!master.exists()) {
                       master.mkdir();
                   }
                   
                   final String patPath = imgPath;
                   final File f = new File(patPath);
                   if (!f.exists()) {
                       f.mkdir();
                   }
                   		FormFile myFile =	(FormFile)myFiles.get(i);
						if(myFile != null && !myFile.getFileName().equals("")) {
							final String uploadFileName = myFile.getFileName();
                               final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
                               String fileName = "";
                               if (fileExt.equals(".jpg")) {
                            	  fileName = myFile.getFileName() ;
                               }
                               else {
                                   fileName = myFile.getFileName();
                               }
                               if (fileName.endsWith(".jsp")) {
                                   fileName = fileName.substring(0, fileName.lastIndexOf(".jsp"));
                               } else if (fileName.endsWith(".pdf")) {
                                  // fileName = fileName.substring(0, fileName.lastIndexOf(".pdf"));
                            	   fileName = fileName;
                               }
                                 if (!fileName.equals("")) {
                                   final File fileToCreate = new File(patPath, fileName);
                                   final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
                                   fileOutStream.write(myFile.getFileData());
                                   fileOutStream.flush();
                                   fileOutStream.close();
                               }
					
					if(myFile.getFileData().length != 0) {
						//pci.setClinicalImage(myFile.getFileData());
						pci.setImageName(myFile.getFileName());
						flag		=	util.save(pci);
					}
				}
			}
			if(flag){
				request.setAttribute("status","Image(s)/PDF uploaded successfully");
			}else{
				request.setAttribute("status","Failed to upload Image(s)");
			}
		}}catch(Exception e){
			e.printStackTrace();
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
	public ActionForward getClinicalRecordsDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<ClinicalRecordDashBoardVO> list	=	new ArrayList<ClinicalRecordDashBoardVO>();
		String patId			=	request.getParameter("patId");
		list					=	dao.searchClinicalRecordsDetails(patId);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		List<ClinicalRecordDashBoardVO> crdb 	= 	new LinkedList<ClinicalRecordDashBoardVO>();
		for(ClinicalRecordDashBoardVO ed : list){
			if((ed.getPatientId() != null && ed.getPatientId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getEpisodeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getCrDate().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getCrId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getProvisionalDiagnosis().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getFinalDiagnosis().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getServices().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getDrugs().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getRisks().toLowerCase().contains(param.sSearch.toLowerCase())) ) {
						crdb.add(ed); // add crdb that matches given search criterion
					}
		}
		iTotalDisplayRecords 	= 	crdb.size(); // number of episodes that match search criterion should be returned
		final int sortColumnIndex	= 	param.iSortColumnIndex;
		final int sortDirection = 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(crdb, new Comparator<ClinicalRecordDashBoardVO>() {
			//@Override
			public int compare(ClinicalRecordDashBoardVO ed1, ClinicalRecordDashBoardVO ed2) {
				switch(sortColumnIndex) {
					case 0:
						return ed1.getCrDate().compareTo(ed2.getCrDate()) * sortDirection;
					case 1:
						return ed1.getCrId().compareTo(ed2.getCrId()) * sortDirection;
					case 2:
						return ed1.getEpisodeId().compareTo(ed2.getEpisodeId()) * sortDirection;
					case 3:
						return ed1.getProvisionalDiagnosis().compareTo(ed2.getProvisionalDiagnosis()) * sortDirection;
					case 4:
						return ed1.getFinalDiagnosis().compareTo(ed2.getFinalDiagnosis()) * sortDirection;
					case 5:
						return ed1.getServices().compareTo(ed2.getServices()) * sortDirection;
					case 6:
						return ed1.getDrugs().compareTo(ed2.getDrugs()) * sortDirection;
					case 7:
						return ed1.getRisks().compareTo(ed2.getRisks()) * sortDirection;
				}
				return 0;
			}
		});
		if(crdb.size() < param.iDisplayStart + param.iDisplayLength) {
			crdb 			= 	crdb.subList(param.iDisplayStart, crdb.size());
		} else {
			crdb 			= 	crdb.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 	    =  null;   
			for(ClinicalRecordDashBoardVO ed : crdb) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getCrDate()));
				row.add(new JsonPrimitive(ed.getCrId()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getProvisionalDiagnosis()));
				row.add(new JsonPrimitive(ed.getFinalDiagnosis()));
				row.add(new JsonPrimitive(ed.getServices()));
				row.add(new JsonPrimitive(ed.getDrugs()));
				row.add(new JsonPrimitive(ed.getRisks()));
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
	
	public ActionForward saveClinicalRecord(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
				int ccRows			=	0 ;
				int medRows		    =	0 ;
				int famRows		    =	0 ; 
				int perRows			=	0 ;
				int occRows			=	0 ;
				int menRows			=	0 ;
				int obsRows			=	0 ;
				int preRows			=	0 ;
				int genRows			=	0 ;
				int rosRows			=	0 ;
				int pdaigRows		=	0 ;
				int fdaigRows		=	0 ; 
				int ipInstRows		=	0 ;
				int serRows			=	0 ;
				int drugRows		=	0 ;
				String dcID 		=	"";
				PatientDetailsTbl  pat            			=	new PatientDetailsTbl();
				EpisodeDetailsTbl  ept            			=	new EpisodeDetailsTbl();
				MasterHistoryChiefComplaintsTbl mchc  		=   new MasterHistoryChiefComplaintsTbl();
				MasterCheifComplaintsTbl    mcc       		=   new MasterCheifComplaintsTbl();
				MasterPastMedicalSurgicalHistoryTbl mmsh 	= 	new MasterPastMedicalSurgicalHistoryTbl();
				MasterMenstrualHistoryTbl  mmh  			=	new MasterMenstrualHistoryTbl();
				MasterGeneralExaminationTbl  mge   			=	new MasterGeneralExaminationTbl();
				MasterOccupationalHistoryTbl  moh 			=	new MasterOccupationalHistoryTbl();
				MasterIcdCodesTbl  mic 						=	new MasterIcdCodesTbl();
				MasterPersonalHistoryTbl  mph 				=	new MasterPersonalHistoryTbl();
				MasterReviewSystemsTbl  mrs 	 			=	new MasterReviewSystemsTbl();
				MasterAssessmentTbl     mat     			=	new MasterAssessmentTbl();
				MasterFinding1Tbl       mft     			=	new MasterFinding1Tbl();
				MasterFinding2Tbl       mft2    			=	new MasterFinding2Tbl();
				MasterFinding3Tbl       mft3     			=	new MasterFinding3Tbl();
				MasterFinding4Tbl       mft4    			=	new MasterFinding4Tbl();
				SimpleDateFormat formatter 	 				= 	new SimpleDateFormat("dd/MM/yyyy");
				DateFormat timeFormatter					=	new SimpleDateFormat("hh:mm:ss");
				try{
					PatientClinicalRecordTbl  hvo  =  (PatientClinicalRecordTbl)form;
					if(!request.getParameter("tablelength").equals("")){
						ccRows					   =	Integer.parseInt(request.getParameter("tablelength"));
						if(ccRows>0){
							hvo.setIsChiefComplaints((byte)1);  //  setChiefComplaintsFlag(true);
						}
					}
					if(!request.getParameter("medicaltablelength").equals("")){
						medRows					   =	Integer.parseInt(request.getParameter("medicaltablelength"));
						if(medRows>0){
							hvo.setIsPastMedicalSurgicalHistory((byte)1);  //  setMedicalHistoryFlag((byte)1);
						}
					}
					if(!request.getParameter("familytablelength").equals("")){
						famRows					  =	Integer.parseInt(request.getParameter("familytablelength"));
						if(famRows>0){
							hvo.setIsFamilyHistory((byte)1);    //setFamilyHistoryFlag(true);
						}
					}
					if(!request.getParameter("personaltablelength").equals("")){
						perRows					  =	Integer.parseInt(request.getParameter("personaltablelength"));
						if(perRows>0){
							hvo.setIsPersonalHistory((byte)1);   //  setPersonalHistoryFlag(true);
						}
					}
					if(!request.getParameter("occupationaltablelength").equals("")){
						occRows					  =	Integer.parseInt(request.getParameter("occupationaltablelength"));
						if(occRows>0){
							hvo.setIsOccupationalHistory((byte)1) ;   //setOccupationalHistoryFlag(true);
						}
					}
					if(request.getParameter("menstrualtablelength")!=null){
						if(!request.getParameter("menstrualtablelength").equals("")){
							menRows				  =	Integer.parseInt(request.getParameter("menstrualtablelength"));
							if(menRows>0){
								hvo.setIsMenstrualHistory((byte)1) ;     // setMenstrualHistoryFlag(true);
							}
						}
					}
					if(request.getParameter("obstretictablelength")!=null){
						if(!request.getParameter("obstretictablelength").equals("")){
							obsRows	=	Integer.parseInt(request.getParameter("obstretictablelength"));
							if(obsRows>0){
								hvo.setIsObstreticHistory((byte)1) ;  //  setObstreticHistoryFlag(true);
							}
						}
						if(!request.getParameter("pbirthtablelength").equals("")){
							preRows	=	Integer.parseInt(request.getParameter("pbirthtablelength"));
							if(preRows>0){
								hvo. setIsChildBirth((byte)1) ;      //setPreviousBirthFlag(true);
							}
						}
					}		
					if(!request.getParameter("generaltablelength").equals("")){
						genRows		=	Integer.parseInt(request.getParameter("generaltablelength"));
						if(genRows>0){
							hvo.setIsGeneralExaminations((byte)1) ;   //setGeneralExaminationFlag(true);
						}
					}  
					if(!request.getParameter("rostablelength").equals("")){
						rosRows		=	Integer.parseInt(request.getParameter("rostablelength"));
						if(rosRows>0){
							hvo.setIsReviewOfSystems((byte)1) ;  //setRosFlag(true);
						}
					}		
					if(!request.getParameter("provisionaltablelength").equals("")){
						pdaigRows	=	Integer.parseInt(request.getParameter("provisionaltablelength"));
						if(pdaigRows>0){
							hvo.setIsDiagonisis((byte)1) ;      //setDiagnosisFlag(true);
						}
					}	
					if(!request.getParameter("finaltablelength").equals("")){
						fdaigRows	=	Integer.parseInt(request.getParameter("finaltablelength"));
						if(fdaigRows>0){
							hvo.setIsDiagonisis((byte)1) ;              //setDiagnosisFlag(true);
						}
					}
					if(request.getParameter("ipinsttablelength")!=null){	
						if(!request.getParameter("ipinsttablelength").equals("")){
							ipInstRows	=	Integer.parseInt(request.getParameter("ipinsttablelength"));
							if(ipInstRows>0){
								hvo.setIsIpInstructions((byte)1) ;    //setIpInstFlag(true);
							}
						}		
					}	
					if(!request.getParameter("serviceTblLength").equals("")){
						serRows		=	Integer.parseInt(request.getParameter("serviceTblLength"));
						if(serRows>0){
							hvo.setIsServices((byte)1);   //setServicesFlag(true);
						}	
					}
					if(!request.getParameter("drugstablelength").equals("")){
						drugRows	=	Integer.parseInt(request.getParameter("drugstablelength"));
						if(drugRows>0){
							hvo.setIsDrugs((byte)1) ;    //setDrugsFlag(true);
						}
					}
					if(!request.getParameter("patientID").equals("")&&request.getParameter("patientID")!=null ){
							pat.setPatientId(request.getParameter("patientID"));
							hvo.setPatientDetailsTbl(pat);
					}
					if(!request.getParameter("episodeID").equals("")&&request.getParameter("episodeID")!=null ){
						    ept.setEpisodeId(request.getParameter("episodeID"));
							hvo.setEpisodeDetailsTbl(ept);    
					}
					// String username						=	"";
					 HttpSession session					=	request.getSession(false);
					 UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					 String genBy							=	user.getUserName()+"-";
					 if(user.getEmpDetailsTbl()	!=	null && user.getEmpDetailsTbl().getMasterTitleTbl()	!=	null){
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
					 int year = Calendar.getInstance().get(Calendar.YEAR);
					HttpSession userSession				=	request.getSession(false);
					if(userSession.getAttribute("LoginUser") != null) {
							hvo.setGeneratedBy(genBy);
							Date date						=	new Date();
							hvo.setGeneratedDate(date);  
							hvo.setEmpDetailsTbl(user.getEmpDetailsTbl());
					}
					Calendar cal 							= 	Calendar.getInstance();
					cal.getTime();
					hvo.setGeneratedTime(cal.getTime());
					String id 								= 	util.getCurrentRunningNumber(1019,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					hvo.setDcId(id);
					dcID									= 	id;
					if(id!=null){
						boolean saveflag					= 	util.save(hvo);
						if(saveflag){
							util.updateCurrentRunningNumber(1019,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							request.setAttribute("conStatus",dcID);	
						}
					}
					if( id!=null && !id.equalsIgnoreCase("")){
						PatientCheifComplaintsTbl pcc =  null;
						for(int i=1;i<=ccRows;i++) {
							
							pcc = new PatientCheifComplaintsTbl();
							pcc.setPatientDetailsTbl(pat);
							pcc.setEpisodeDetailsTbl(ept);
							pcc.setDcId(hvo.getDcId());
							if(request.getParameter("hcheifComplaints"+i)!=null && !request.getParameter("hcheifComplaints"+i).equals("")){
								mcc.setChiefComplaintId(Integer.parseInt(request.getParameter("hcheifComplaints"+i)));
								pcc.setMasterCheifComplaintsTbl(mcc);
							}
							pcc.setId(Long.parseLong(request.getParameter("hcheifComplaints"+i)));
							if(request.getParameter("history"+i)!=null && !request.getParameter("history"+i).equals("")){
								mchc.setHistoryChiefComplaintId(Integer.parseInt(request.getParameter("history"+i)));
								pcc.setMasterHistoryChiefComplaintsTbl(mchc);    //   setMasterHistoryChiefComplaintsTbl(mchc);
							}
							pcc.setDescription(request.getParameter("description"+i));
							if(request.getParameter("startDate"+i)!=null && !request.getParameter("startDate"+i).equals("")){
								pcc.setStartDate(formatter.parse(request.getParameter("startDate"+i)));
							}
							pcc.setStartTime(timeFormatter.parse((request.getParameter("startHH"+i)+":"+request.getParameter("startMM"+i)+":00")));
							if(request.getParameter("endDate"+i)!=null && !request.getParameter("endDate"+i).equals("")){
								pcc.setEndDate(formatter.parse(request.getParameter("endDate"+i)));
							}
							pcc.setEndTime(timeFormatter.parse((request.getParameter("endHH"+i)+":"+request.getParameter("endMM"+i)+":00")));
							util.save(pcc);
						}
						PatientSurgicalHistoryTbl  pmh  = null;
						for(int i=1;i<=medRows;i++){
							
							pmh  =	new PatientSurgicalHistoryTbl();
							pmh.setPatientDetailsTbl(pat);
							pmh.setEpisodeDetailsTbl(ept);
							pmh.setProcessId(hvo.getDcId());
							if(request.getParameter("hsurgicalHistorys"+i)!=null && !request.getParameter("hsurgicalHistorys"+i).equals("")){
								mmsh.setPastMedicalSurgicalHistoryId(Integer.parseInt(request.getParameter("hsurgicalHistorys"+i)));
								pmh.setMasterPastMedicalSurgicalHistoryTbl(mmsh);
							}
							if(request.getParameter("mdescription"+i)!=null && !request.getParameter("mdescription"+i).equals("")){
								pmh.setDescription(request.getParameter("mdescription"+i)) ;
							}
							if(request.getParameter("mstartDate"+i)!=null && !request.getParameter("mstartDate"+i).equals("")){
								pmh.setStartDate(formatter.parse(request.getParameter("mstartDate"+i)));
							}
							pmh.setStartTime(timeFormatter.parse(request.getParameter("mstartHH"+i)+":"+request.getParameter("mstartHH"+i)+":00"));
							if(request.getParameter("mendDate"+i)!=null && !request.getParameter("mendDate"+i).equals("")){
								pmh.setEndDate(formatter.parse(request.getParameter("mendDate"+i)));
							}
							pmh.setEndTime(timeFormatter.parse(request.getParameter("mendHH"+i)+":"+request.getParameter("mendHH"+i)+":00"));
							pmh.setCaptureFrom("ClinicalRecord");
							util.save(pmh);
						}
						PatientFamilyHistoryTbl  pfh   = null;
						for(int i=1;i<=famRows;i++){
							
							pfh  = new PatientFamilyHistoryTbl();
							pfh.setPatientDetailsTbl(pat);
							pfh.setEpisodeDetailsTbl(ept);
							pfh.setDcId(hvo.getDcId());
							if(request.getParameter("hfamilyHistorys"+i)!=null && !request.getParameter("hfamilyHistorys"+i).equals("")){
								mic.setIcdCodeId(Integer.parseInt(request.getParameter("hfamilyHistorys"+i)));
								pfh.setMasterIcdCodesTbl(mic);
							}
							if(request.getParameter("fdescription"+i)!=null && !request.getParameter("fdescription"+i).equals("")){
								pfh.setDescription(request.getParameter("fdescription"+i)) ;
							}
							if(request.getParameter("relation"+i)!=null && !request.getParameter("relation"+i).equals("")){
								pfh. setRelation(request.getParameter("relation"+i)) ;
							}
							util.save(pfh);
						}
						PatientPersonalHistoryTbl  pph  = null;
						for(int i=1;i<=perRows;i++){
							
							pph = new PatientPersonalHistoryTbl();
							pph.setPatientDetailsTbl(pat);
							pph.setEpisodeDetailsTbl(ept);
							pph.setDcId(hvo.getDcId());
							if(request.getParameter("hpersonalHistorys"+i)!=null && !request.getParameter("hpersonalHistorys"+i).equals("")){
								mph.setPersonalHistoryId(Integer.parseInt(request.getParameter("hpersonalHistorys"+i)));
								pph.setMasterPersonalHistoryTbl(mph);
							}
							if(request.getParameter("permonths"+i)!=null && !request.getParameter("permonths"+i).equals("")){
								pph.setMonths(Integer.parseInt(request.getParameter("permonths"+i)));	
							}
							if(request.getParameter("peryears"+i)!=null && !request.getParameter("peryears"+i).equals("")){
								pph.setYears(Integer.parseInt(request.getParameter("peryears"+i)));
							}
							if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
								pph.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));  
							}
							if(request.getParameter("diet"+i)!=null && !request.getParameter("diet"+i).equals("")){
								pph.setDietType(request.getParameter("diet"+i));	
							}
							if(request.getParameter("pdescription"+i)!=null && !request.getParameter("pdescription"+i).equals("")){
								pph.setDescription(request.getParameter("pdescription"+i));
							}
							util.save(pph);
						}
						PatientOccupationalHistoryTbl  pch  = null;
						for(int i=1;i<=occRows;i++){
							
							pch = new PatientOccupationalHistoryTbl();
							pch.setPatientDetailsTbl(pat);
							pch.setEpisodeDetailsTbl(ept);
							pch.setDcId(hvo.getDcId());
							if(request.getParameter("hoccupationalHistorys"+i)!=null && !request.getParameter("hoccupationalHistorys"+i).equals("")){
								moh.setOccupationalHistoryId(Integer.parseInt(request.getParameter("hoccupationalHistorys"+i)));
								pch.setMasterOccupationalHistoryTbl(moh);
							}
							if(request.getParameter("ocdescription"+i)!=null && !request.getParameter("ocdescription"+i).equals("")){
								pch.setDescription(request.getParameter("ocdescription"+i)) ;
							}
							util.save(pch);
						}
						PatientMenstrualHistoryTbl pmh1  = null;
						for(int i=1;i<=menRows;i++){
							
							pmh1 = new PatientMenstrualHistoryTbl();
							pmh1.setPatientDetailsTbl(pat);
							pmh1.setEpisodeDetailsTbl(ept);
							pmh1.setDcId(hvo.getDcId());
							if(request.getParameter("hmenstrualHistorys"+i)!=null && !request.getParameter("hmenstrualHistorys"+i).equals("")){
								mmh.setMenstrualHistoryId(Integer.parseInt(request.getParameter("hmenstrualHistorys"+i)));
								pmh1.setMasterMenstrualHistoryTbl(mmh);
							}
							if(request.getParameter("menmonths"+i)!=null && !request.getParameter("menmonths"+i).equals("")){
								pmh1.setMonths(Integer.parseInt(request.getParameter("menmonths"+i)));
							}
							if(request.getParameter("menyears"+i)!=null && !request.getParameter("menyears"+i).equals("")){
								pmh1.setYears(Integer.parseInt(request.getParameter("menyears"+i)));	
							}
							if(request.getParameter("date"+i)!=null && !request.getParameter("date"+i).equals("")){
								pmh1.setDate(formatter.parse(request.getParameter("date"+i)));
							}
							if(request.getParameter("contraception"+i)!=null && !request.getParameter("contraception"+i).equals("")){
								pmh1.setContraception(request.getParameter("contraception")); 
							}
							if(request.getParameter("menstrualCycle"+i)!=null && !request.getParameter("menstrualCycle"+i).equals("")){
								pmh1.setMenstrualCyle(request.getParameter("menstrualCycle")); 
							}
							if(request.getParameter("edd"+i)!=null && !request.getParameter("edd"+i).equals("")){
								pmh1.setEdd(request.getParameter("edd")); 
							}
							if(request.getParameter("daysCycle"+i)!=null && !request.getParameter("daysCycle"+i).equals("")){
								pmh1.setDaysCycle(Integer.parseInt(request.getParameter("daysCycle"+i)));
							}
							if(request.getParameter("periodOfGestation"+i)!=null && !request.getParameter("periodOfGestation"+i).equals("")){
								pmh1.setPeriodOfGestation(request.getParameter("periodOfGestation"+i));
							}
							if(request.getParameter("msdescription"+i)!=null && !request.getParameter("msdescription"+i).equals("")){
								pmh1.setDescription(request.getParameter("msdescription"+i));
							}
							util.save(pmh1);
						}
						PatientObstetricHistoryTbl pob = null;
						for(int i=1;i<=obsRows;i++){
							
							pob = new PatientObstetricHistoryTbl();
							pob.setPatientDetailsTbl(pat);
							pob.setEpisodeDetailsTbl(ept);
							pob.setDcId(hvo.getDcId());
							if(request.getParameter("maritalStatus"+i)!=null && !request.getParameter("maritalStatus"+i).equals("")){
								pob.setMaritialStatus(request.getParameter("maritalStatus"+i));
							}
							if(request.getParameter("obsmonths"+i)!=null && !request.getParameter("obsmonths"+i).equals("")){
								pob.setMonths(Integer.parseInt(request.getParameter("obsmonths"+i)));
							}
							if(request.getParameter("obsyears"+i)!=null && !request.getParameter("obsyears"+i).equals("")){
								pob.setYears(Integer.parseInt(request.getParameter("obsyears"+i)));
							}
							if(request.getParameter("gravida"+i)!=null && !request.getParameter("gravida"+i).equals("")){
								pob.setGravida(request.getParameter("gravida"+i)); 
							}
							if(request.getParameter("parity"+i)!=null && !request.getParameter("parity"+i).equals("")){
								pob.setParity(request.getParameter("parity"+i)); 
							}
							if(request.getParameter("gpla"+i)!=null && !request.getParameter("gpla"+i).equals("")){
								pob.setGPLA(request.getParameter("gpla"+i)); 
							}
							util.save(pob);
						}
						// Previous birth details VO
						PatientChildBirthDetailsTbl  pcb  = null;
						for(int i=1;i<=preRows;i++){
							 
							pcb = new PatientChildBirthDetailsTbl();
							pcb.setPatientDetailsTbl(pat);
							pcb.setEpisodeDetailsTbl(ept);
							pcb.setDcId(hvo.getDcId());
							int month			=	0;
							int yer			=	0;
							if(request.getParameter("mths"+i)!=null && !request.getParameter("mths"+i).equals("")){
								month	=	Integer.parseInt(request.getParameter("mths"+i));	
							}
							if(request.getParameter("yrs"+i)!=null && !request.getParameter("yrs"+i).equals("")){
								yer	=   Integer.parseInt(request.getParameter("yrs"+i))*12;	
							}
							pcb.setMonthYear(month+yer);
							if(request.getParameter("methodOfDelivery"+i)!=null && !request.getParameter("methodOfDelivery"+i).equals("")){
								pcb.setMethodOfDelivery(request.getParameter("methodOfDelivery"+i));
							}
							if(request.getParameter("babyGender"+i)!=null && !request.getParameter("babyGender"+i).equals("")){
								pcb.setBabyGender(request.getParameter("babyGender"+i));
							}
							util.save(pcb);
						}
						PatientGeneralExaminationTbl  pge  = null; 
						for(int i=1;i<=genRows;i++){
							
							pge = new PatientGeneralExaminationTbl();
							pge.setPatientDetailsTbl(pat);
							pge.setEpisodeDetailsTbl(ept);
							pge.setDcId(hvo.getDcId());
							if(request.getParameter("hgeneralExams"+i)!=null && !request.getParameter("hgeneralExams"+i).equals("")){
								mge.setGeneralExaminationId(Integer.parseInt(request.getParameter("hgeneralExams"+i)));
								pge.setMasterGeneralExaminationTbl(mge);
							}
							if(request.getParameter("built"+i)!=null && !request.getParameter("built"+i).equals("")){
								pge.setBuilt(request.getParameter("built"+i));
							}
							if(request.getParameter("edema"+i)!=null && !request.getParameter("edema"+i).equals("")){
								pge.setEdema(request.getParameter("edema"+i));
							}
							if(request.getParameter("decuThyr"+i)!=null && !request.getParameter("decuThyr"+i).equals("")){
								pge.setDecubitusThyromegaly(request.getParameter("decuThyr"+i));
							}
							if(request.getParameter("gedescription"+i)!=null && !request.getParameter("gedescription"+i).equals("")){
								pge.setDescription(request.getParameter("gedescription"+i));
							}
							if(request.getParameter("height"+i)!=null && !request.getParameter("height"+i).equals("")){
								pge.setHeight(Double.parseDouble((request.getParameter("height"+i))));
							}
							if(request.getParameter("weight"+i)!=null && !request.getParameter("weight"+i).equals("")){
								pge.setWeight(Double.parseDouble(request.getParameter("weight"+i)));
							}
							if(request.getParameter("bmr"+i)!=null && !request.getParameter("bmr"+i).equals("")){
								pge.setBmr(request.getParameter("bmr"+i));
							}
							if(request.getParameter("bmi"+i)!=null && !request.getParameter("bmi"+i).equals("")){
								pge.setBmi(request.getParameter("bmi"+i));
							}
							if(request.getParameter("headCircum"+i)!=null && !request.getParameter("headCircum"+i).equals("")){
								pge.setHeadCircumference(request.getParameter("headCircum"+i));
							}
							if(request.getParameter("others"+i)!=null && !request.getParameter("others"+i).equals("")){
								pge.setOthers(request.getParameter("others"+i));
							}
							pge.setCaptureFrom("ClinicalRecord");
							util.save(pge);
						}
						PatientReviewOfSystemsTbl   pros  = null;
						for(int i=1;i<=rosRows;i++){
							
							pros  = new PatientReviewOfSystemsTbl();
							pros.setPatientDetailsTbl(pat);
							pros.setEpisodeDetailsTbl(ept);
							pros.setDcId(hvo.getDcId());
							if(request.getParameter("hross"+i)!=null && !request.getParameter("hross"+i).equals("")){
								mrs.setReviewSystemsId(Integer.parseInt(request.getParameter("hross"+i)));
								pros.setMasterReviewSystemsTbl(mrs);
							}
							MasterRosExaminationTbl mre	=	new MasterRosExaminationTbl();
							if(request.getParameter("examination"+i) != null && !request.getParameter("examination"+i).equals("")) {
								mre.setExaminationId(Integer.parseInt(request.getParameter("examination"+i)));
								pros.setMasterRosExaminationTbl(mre);
							}
							if(request.getParameter("assessment"+i)!=null && !request.getParameter("assessment"+i).equals("")){
								mat.setAssesssmentId(Integer.parseInt(request.getParameter("assessment"+i)));
								pros.setMasterAssessmentTbl(mat);
							}
							if(request.getParameter("finding1"+i)!=null && !request.getParameter("finding1"+i).equals("")&& !request.getParameter("finding1"+i).equalsIgnoreCase("0") ){
								mft.setFindingId1(Integer.parseInt(request.getParameter("finding1"+i)));
								pros.setMasterFinding1Tbl(mft);
							}
							if(request.getParameter("finding2"+i)!=null && !request.getParameter("finding2"+i).equals("") && !request.getParameter("finding2"+i).equalsIgnoreCase("0") ){
								mft2.setFindingId2(Integer.parseInt(request.getParameter("finding2"+i)));
								pros.setMasterFinding2Tbl(mft2);
							}
							if(request.getParameter("finding3"+i)!=null && !request.getParameter("finding3"+i).equals("") && !request.getParameter("finding3"+i).equalsIgnoreCase("0")){
								mft3.setFindingId3(Integer.parseInt(request.getParameter("finding3"+i)));
								pros.setMasterFinding3Tbl(mft3);
							}
							if(request.getParameter("finding4"+i)!=null && !request.getParameter("finding4"+i).equals("") && !request.getParameter("finding4"+i).equals("0") ){
								mft4.setFindingId4(Integer.parseInt(request.getParameter("finding4"+i)));
								pros.setMasterFinding4Tbl(mft4);
							}
							if(request.getParameter("durationn"+i)!=null && !request.getParameter("durationn"+i).equals("")){
								pros.setDuration(request.getParameter("durationn"+i));
							}
							if(request.getParameter("redescription"+i)!=null && !request.getParameter("redescription"+i).equals("")){
								pros.setDescription(request.getParameter("redescription"+i));
							}
							pros.setCaptureFrom("ClinicalRecord");
							util.save(pros);
						}
						PatientDiagnosisTbl  pdt  = null;
						for(int i=1;i<=pdaigRows;i++){
							 
							pdt   = new PatientDiagnosisTbl();
							pdt.setPatientDetailsTbl(pat);
							pdt.setEpisodeDetailsTbl(ept);
							pdt.setProcessId(hvo.getDcId());
							if(request.getParameter("hprovisionalDiagnosiss"+i)!=null && !request.getParameter("hprovisionalDiagnosiss"+i).equals("")){
								mic.setIcdCodeId(Integer.parseInt(request.getParameter("hprovisionalDiagnosiss"+i)));
								pdt.setMasterIcdCodesTbl(mic);
							}
							if(request.getParameter("Provisional")!=null && !request.getParameter("Provisional").equals("")){
								pdt.setDiagnosisType(request.getParameter("Provisional"));
							}
							if(request.getParameter("pddescription"+i)!=null && !request.getParameter("pddescription"+i).equals("")){
								pdt.setDescription(request.getParameter("pddescription"+i));
							} else {
								pdt.setDescription(request.getParameter("pddescriptionn"+i));
							}
							pdt.setDiagnosisType("Provisional");
							pdt.setCaptureFrom("ClinicalRecord");
							util.save(pdt);
						}
						for(int i=1;i<=fdaigRows;i++){
							
							pdt    = new PatientDiagnosisTbl();
							pdt.setPatientDetailsTbl(pat);
							pdt.setEpisodeDetailsTbl(ept);
							pdt.setProcessId(hvo.getDcId());
							if(request.getParameter("hfinalDiagnosiss"+i)!=null && !request.getParameter("hfinalDiagnosiss"+i).equals("")){
								mic.setIcdCodeId(Integer.parseInt(request.getParameter("hfinalDiagnosiss"+i)));
								pdt.setMasterIcdCodesTbl(mic);
							}
							pdt.setDiagnosisType("Final");
							if(request.getParameter("fddescription"+i)!=null && !request.getParameter("fddescription"+i).equals("")){
								pdt.setDescription(request.getParameter("fddescription"+i)) ;
							}  else {
								pdt.setDescription(request.getParameter("fddescriptionn"+i));
							}
							pdt.setCaptureFrom("ClinicalRecord");
							util.save(pdt);
						}
						// IP Instruction to nurse VO
						MasterCareTypeTbl  mct = 	new MasterCareTypeTbl();
						MasterUomTbl       mut = 	new MasterUomTbl();
						SimpleDateFormat sdf1  =	new SimpleDateFormat("dd/MM/yyyy");
						NurseIpInstructionTbl  niit    = null;
						for(int i=1;i<=ipInstRows;i++){
							
							Calendar startSQL = Calendar.getInstance();
							Calendar endSQL   = Calendar.getInstance();
							if(request.getParameter("ipstartDate"+i)!=null && !request.getParameter("ipstartDate"+i).equals("")){
								String arrStart[] = request.getParameter("ipstartDate"+i).split("/");
								startSQL.set(Integer.parseInt(arrStart[2]),Integer.parseInt(arrStart[1])-1,Integer.parseInt(arrStart[0]));
							}
							if(request.getParameter("ipendDate"+i)!=null && !request.getParameter("ipendDate"+i).equals("")){
								String arrend[] = request.getParameter("ipendDate"+i).split("/");
								endSQL.set(Integer.parseInt(arrend[2]),Integer.parseInt(arrend[1])-1,Integer.parseInt(arrend[0]));
							}
							long days = util.getDateDiffInDays(startSQL.getTimeInMillis(),endSQL.getTimeInMillis());
							int diffdays = (int)days;
							int interval = Integer.parseInt(request.getParameter("interval"+i));
							int noOfRows = (diffdays+1) * interval;
							Date dt      = startSQL.getTime();
							int cinterval = interval;
							
							for(int j=1;j<=noOfRows;j++){
								niit = new NurseIpInstructionTbl();
								niit.setPatientDetailsTbl(pat);
								niit.setEpisodeDetailsTbl(ept);
								niit.setProcessId(hvo.getDcId());
								if(request.getParameter("hipInstructions"+i)!=null && !request.getParameter("hipInstructions"+i).equals("")){
									mct.setCareId(Integer.parseInt(request.getParameter("hipInstructions"+i)));
									niit.setMasterCareTypeTbl(mct);
								}
								if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
									mut.setUomId(Integer.parseInt(request.getParameter("uom"+i)));
									niit.setMasterUomTbl(mut);
								}
								if(request.getParameter("interval"+i)!=null && !request.getParameter("interval"+i).equals("")){
									niit.setIntervals(Integer.parseInt(request.getParameter("interval"+i)));
								}
								niit.setNoOfEntries(j);
								niit.setIsCareGiven((byte)0);
								Calendar date = Calendar.getInstance();
								date.setTime(dt);
								if(request.getParameter("ipstartDate"+i)!=null && !request.getParameter("ipstartDate"+i).equals("")){
									niit.setStartDate(sdf1.parse(request.getParameter("ipstartDate"+i)));
								}
								if(request.getParameter("ipendDate"+i)!=null && !request.getParameter("ipendDate"+i).equals("")){
									niit.setEndDate(sdf1.parse(request.getParameter("ipendDate"+i))); //  ( setStartDate(sdf1.parse(request.getParameter("ipendDate"+i)));
								}
								niit.setNurseIpDate(date.getTime());
								niit.setLineItemId(0);
								niit.setDescription(request.getParameter("ipdescription"+i));
								niit.setCaptureFrom("ClinicalRecord");
								util.save(niit);
								if(j>=cinterval){
									Calendar c = Calendar.getInstance();
									c.setTime(dt);
									c.add(Calendar.DATE,1);
									dt = c.getTime();
									cinterval = cinterval + interval;
								}
							}
						}
						MasterServiceMaterialGroupTbl  msm 		= 	null;
						MasterDepartmentTbl            mdt 		= 	new MasterDepartmentTbl();
						MasterMaterialServiceHeaderTbl  mmsht 	= 	new MasterMaterialServiceHeaderTbl();
						MsMatServiceHeaderSpTbl msMat			=	new MsMatServiceHeaderSpTbl();
						EpisodeServiceRenderedTbl  esr          =   null;
						for(int i=1;i<=serRows;i++){
							
							int noOfRows = 1,frequency = 1, duration =1;
							if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
								frequency =Integer.parseInt(request.getParameter("frequency"+i));
							}
							if(request.getParameter("durationS"+i)!=null && !request.getParameter("durationS"+i).equals("")){
								duration = Integer.parseInt(request.getParameter("durationS"+i));
							}
							noOfRows = frequency * duration;
							for(int j=1;j<=noOfRows;j++){
								esr  = new EpisodeServiceRenderedTbl();
								esr.setPatientDetailsTbl(pat);
								esr.setEpisodeDetailsTbl(ept);
								esr.setProcessId(hvo.getDcId());
								if(request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equals("")){
									msm 		= 	new MasterServiceMaterialGroupTbl();
									msm.setServiceMaterialGroupId(Integer.parseInt(request.getParameter("serviceGroup"+i)));
								}
								if(request.getParameter("department"+i)!=null && !request.getParameter("department"+i).equals("")){
									mdt.setDeptId(Integer.parseInt(request.getParameter("department"+i)));
									esr.setMasterDepartmentTbl(mdt);
								}
								if(request.getParameter("service"+i)!=null && !request.getParameter("service"+i).equals("")){
									mmsht.setMaterialServiceId(Integer.parseInt(request.getParameter("service"+i)));
								}
								if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
									esr.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
								} else {
									esr.setServicePrice(0d);
								}
								esr.setQuantity(1);
								esr.setServiceAvail((byte)0)  ; 
								MasterPayerPlanTbl pp	=	new MasterPayerPlanTbl();
								if(request.getParameter("payerPlan"+i)!=null && !request.getParameter("payerPlan"+i).equals("")){
									pp.setPayerPlanId(Integer.parseInt(request.getParameter("payerPlan"+i)));
								}
								esr.setDeleteFlag((byte)1);
								if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
									esr.setDosage(request.getParameter("frequency"+i));  
								}
								if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
									esr.setDurationUom(request.getParameter("uom"+i));
								}
								if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
									esr.setPharmacyDuration(request.getParameter("duration"+i)); 
								}
								if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
									esr.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
								}
								esr.setGeneratedTime(cal.getTime());
								esr.setConfirmedQty(0);
								esr.setPriority((byte)0);
								esr.setDiscountFlag((byte)0);
								esr.setPaymentFlag((byte)0);
								esr.setDeleteFlag((byte)1);
								esr.setBomId(0);
								esr.setCaptureFrom("ClinicalRecord");
								esr.setGeneratedBy(genBy);
								Date date						=	new Date();
								esr.setGeneratedDate(date);
								//by default refund flag set to '0'
								esr.setRefundFlag((byte)0);
								util.save(esr);
							}
						}
						for(int i=1;i<=drugRows;i++){
							
							if(hvo.getEpisodeDetailsTbl().getEpisodeId().substring(0, 4).equals("OPED")){
								PatientPrescribeDrugsTbl drugs = new PatientPrescribeDrugsTbl();
								drugs.setPatientDetailsTbl(pat);
								drugs.setEpisodeDetailsTbl(ept);
								drugs.setProcessId(hvo.getDcId());
								if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
									mmsht.setMaterialServiceId(Integer.parseInt(request.getParameter("hdrugss"+i)));
									msMat.setMaterialServiceSpId(request.getParameter("hdrugss"+i));
									drugs.setMsMatServiceHeaderSpTbl(msMat);
								}
								if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
									drugs.setDurationUom(request.getParameter("durationUom"+i));
								}
								if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
									drugs.setDuration(request.getParameter("duration"+i));
								}
								if(request.getParameter("predescription"+i)!=null && !request.getParameter("predescription"+i).equalsIgnoreCase("")){
									drugs.setDescription(request.getParameter("predescription"+i));
								}
								if(request.getParameter("hQuantity"+i)!=null && !request.getParameter("hQuantity"+i).equalsIgnoreCase("")){
									drugs.setQuantity(Integer.parseInt(request.getParameter("hQuantity"+i)));
								}
								drugs.setCaptureFrom("ClinicalRecord");
								drugs.setPaymentFlag((byte)0);
								drugs.setGeneratedDate(hvo.getGeneratedDate());
								util.save(drugs);
							} else {
								// For inserting into episode service rendered table
								EpisodeServiceRenderedTbl  espd = new EpisodeServiceRenderedTbl();
								MasterDepartmentTbl  mdtd 		= new MasterDepartmentTbl();
								espd.setPatientDetailsTbl(pat);
								espd.setEpisodeDetailsTbl(ept);
								espd.setProcessId(hvo.getDcId());
								if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
									mmsht.setMaterialServiceId(Integer.parseInt(request.getParameter("hdrugss"+i)));
									msm.setServiceMaterialGroupId(util.getSerGroupFromSerId(Integer.parseInt(request.getParameter("hdrugss"+i))));
									mdtd.setDeptId(util.getDeptIdFromMaterialID(Integer.parseInt(request.getParameter("hdrugss"+i))));
									espd.setMasterDepartmentTbl(mdtd);
								}
								double serPrice = util.getSerPriceFromSerId(Integer.parseInt(request.getParameter("hdrugss"+i)),hvo.getPatientDetailsTbl().getPatientId(),hvo.getEpisodeDetailsTbl().getEpisodeId());
								espd.setServicePrice(serPrice);
								espd.setServiceAvail((byte )0);
								String dosages	=	"";
								if(request.getParameter("dosages"+i)!=null && !request.getParameter("dosages"+i).equalsIgnoreCase("")){
									espd.setDosage(request.getParameter("dosages"+i));
									dosages     = request.getParameter("dosages"+i);
								}
								String durationUom    = "";
								if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
									espd.setDurationUom(request.getParameter("durationUom"+i));
									durationUom        = request.getParameter("durationUom"+i);
								}
								String duration	=	"";
								if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
									espd.setPharmacyDuration(request.getParameter("duration"+i));
									duration    = request.getParameter("duration"+i);
								}
								int quant 		=	0;
								if(dosages!=null && !dosages.equals("")){
									int calDosage = 0;
									if(dosages.equals("OD") || dosages.equals("HS") || dosages.equals("SOS") || dosages.equals("STAT")){
										calDosage 	= 	1;
									} else if(dosages.equals("BD")){
										calDosage 	= 	2;
									} else if(dosages.equals("TD")){
										calDosage 	= 	3;
									} else if(dosages.equals("QD")){
										calDosage 	= 	4;
									}
									if(duration!=null && !duration.equals("")){
										int dur =	Integer.parseInt(duration);
										int calDUom = 0;												
										if(durationUom!=null && !durationUom.equals("")){
											if(durationUom.equals("Days")) {
												calDUom = 	1;
											} else if(durationUom.equals("Weeks")) {
												calDUom = 	7;
											} else if(durationUom.equals("Months")) {
												calDUom = 	30;
											} else if(durationUom.equals("Years")) {
												calDUom = 	365;
											}
											quant = calDosage * dur * calDUom;
										}
									}
								}
								Date date		=	new Date();
								espd.setQuantity(quant);
								espd.setConfirmedQty(0);
								espd.setPriority((byte)0);
								espd.setBomId(0);
								espd.setDiscountFlag((byte)0);
								espd.setPaymentFlag((byte)0);
								espd.setDeleteFlag((byte)1);
								espd.setGeneratedBy(genBy);
								espd.setGeneratedDate(date);
								espd.setGeneratedTime(cal.getTime());
								espd.setCaptureFrom("ClinicalRecord");
								//by default refund flag set to '0'
								espd.setRefundFlag((byte)0);
								util.save(espd);
							}
						}
						// saving Clinical Images
						if(request.getParameter("jsonImg")!=null && !request.getParameter("jsonImg").equalsIgnoreCase("")){
							JsonParser parser	=	new JsonParser();
							String jsonImg 		= 	request.getParameter("jsonImg");
							Object obj 			= 	parser.parse(jsonImg);
							JsonArray array 	= 	(JsonArray)obj;
					        for(int i=0;i<array.size();i++){
					        	PatientClinicalImagesTbl pci 	= 	new PatientClinicalImagesTbl();
					        	pci.setPatientClinicalRecordTbl(hvo);
					        	
					        	JsonObject jsonObject = (JsonObject)array.get(i) ;
					        	String png 		= 	new String(jsonObject.get("imgVal").toString());
								String s[]		=	png.split(",");
								png				=	 s[1];
								String decoded 	= 	StringUtils.replace(png, "%2F", "/");
								byte[] imgBytes = 	Base64.decodeBase64(decoded);
								pci.setClinicalImage(imgBytes);
					        	util.save(pci);
					        }
						}
						// 	saving Uploaded Images
						List myFiles 			=	(List) hvo.getUploads();
						for(int i=0;i<myFiles.size();i++){
							if(myFiles.get(i)!= null) {
								PatientClinicalImagesTbl pci 	= 	new PatientClinicalImagesTbl();
								pci.setPatientClinicalRecordTbl(hvo);
								FormFile myFile =	(FormFile)myFiles.get(i);
								if(myFile.getFileData().length != 0) {
									pci.setClinicalImage(myFile.getFileData());
									util.save(pci);
								}
							}
						}
					}
					dao.updateClinicalFlag(pat.getPatientId(),ept.getEpisodeId());
				}catch (Exception e) {
					e.printStackTrace();
					log.error(e);
				}
		return mapping.findForward("success");
	}
	
	
	public ActionForward searchClinicalRecord(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientClinicalRecordTbl> list	=	new ArrayList<PatientClinicalRecordTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRecord(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row   = null;
			for(PatientClinicalRecordTbl ed : list) {
				row 	= 	new JsonArray();
				if(ed.getDcId()!=null){
					row.add(new JsonPrimitive(ed.getDcId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl()!=null){
					row.add(new JsonPrimitive(util.getPatientFullName(ed.getPatientDetailsTbl())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl()!=null ){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
				if(ed.getGeneratedDate() !=null ){
					row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			ClinicalRecordInputVO vo = new ClinicalRecordInputVO();
			if(!request.getParameter("docID").equals("")&&request.getParameter("docID")!=null ){
				vo=	dao.getConsultationDetails(request.getParameter("docID"));
				request.setAttribute("CRInputVO",vo);
			}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward printPrescription(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sd		=	new SimpleDateFormat("yyyy-MM-dd");
			String consultationId 	= 	request.getParameter("tempId");
			ClinicalRecordInputVO inputvo = dao.getConsultationDetails(consultationId);
			PatientClinicalRecordTbl hvo = inputvo.getPcr();	
			String patientid		=	"";
			String patientName		=	"";
			String gender			=	"";
			String age				=	"";
			String contactNo		=	"";
			String hno				=	"";
			String locSt			=	"";
			String state			=	"";
			String country			=	"";
			//String pinCode		=	"";
			String city				=	"";
			String episodeid		=	"";
			String consultantName	=	"";
			String bed				=	"";
			String ward				=	"";
			String  referrelSource  =  	"";
			String  refSourceName	=  	"";
			if(hvo!=null && !hvo.equals("")){
				if(hvo!=null && hvo.getPatientDetailsTbl().getCorrHsno()!=null && !hvo.getPatientDetailsTbl().getCorrHsno().equals("")){
					hno					=	hvo.getPatientDetailsTbl().getCorrHsno()+",";
				}
				if(hvo!=null && hvo.getPatientDetailsTbl().getCorrStreet()!=null && !hvo.getPatientDetailsTbl().getCorrStreet().equals("")){
					locSt				=	hvo.getPatientDetailsTbl().getCorrStreet()+",";
				}
				if(hvo!=null && hvo.getPatientDetailsTbl().getCorrCity()!=null && !hvo.getPatientDetailsTbl().getCorrCity().equals("")){
					city				=	hvo.getPatientDetailsTbl().getCorrCity()+",";
				}
				
				if(hvo!=null && hvo.getPatientDetailsTbl().getMasterStateTbl()!=null){
					state				=	hvo.getPatientDetailsTbl().getMasterStateTbl().getStateDesc()+",";
				}
				if(hvo!=null && hvo.getPatientDetailsTbl().getMasterCountryTbl()!=null){
					country					=	hvo.getPatientDetailsTbl().getMasterCountryTbl().getCountryDesc()+".";
				}
				if(hvo!=null && hvo.getPatientDetailsTbl()!=null && hvo.getPatientDetailsTbl().getFirstName()!=null){
					patientName			=	hvo.getPatientDetailsTbl().getFirstName();
				}
				if(hvo!=null && hvo.getPatientDetailsTbl()!=null && hvo.getPatientDetailsTbl().getDob()!=null){
					age 				= util.convertDatetoAgeForIDCard(sd.format(hvo.getPatientDetailsTbl().getDob()));
				}
				if(hvo!=null && hvo.getPatientDetailsTbl()!=null){
					if(hvo.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender			=	hvo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
				}
				if(hvo!=null && hvo.getPatientDetailsTbl()!=null){
					if(hvo.getPatientDetailsTbl().getMobile()!=null){
						contactNo		=	hvo.getPatientDetailsTbl().getMobile();
					}
				}
				if(hvo!=null && hvo.getPatientDetailsTbl()!=null){
					patientid			=	hvo.getPatientDetailsTbl().getPatientId();
				}
				if(hvo!=null && hvo.getEpisodeDetailsTbl()!=null){
					episodeid			=	hvo.getEpisodeDetailsTbl().getEpisodeId();
				}
				if(hvo!=null && hvo.getEpisodeDetailsTbl()!=null){
					if(hvo.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && hvo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
						consultantName	=	hvo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
					}
				}
				if(hvo.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && hvo.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
					referrelSource		=		hvo.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
					
				}
				if(hvo.getEpisodeDetailsTbl().getRefDoctor()!=null && !hvo.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
					refSourceName		= hvo.getEpisodeDetailsTbl().getRefDoctor()		;
				}
				BookBedTbl book			=	null;
				try{
					book					=	(BookBedTbl)dao.getAnyObject("BookBedTbl", patientid, episodeid);
					if(book!=null && book.getMasterBedTbl()!=null){
						if(book.getMasterBedTbl()!=null && book.getMasterBedTbl().getBedName()!=null){
							bed				=	 book.getMasterBedTbl().getBedName();
						}
					}
				
				}catch(Exception e){
					e.printStackTrace();
				}
			}
			Document document = new Document(PageSize.A4, 50, 50, 30, 30);
			String str = request.getRealPath("/");
			str = str+"/Prints/Prescription"+consultationId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph cls			=	new Paragraph("CLINICAL RECORD SUMMARY",FontFactory.getFont(FontFactory.COURIER_BOLD,16,Font.UNDERLINE));
			cls.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(cls);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Particulars of the Patient	:",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
            float[] widths={0.3f,0.3f,0.3f,0.3f};
            PdfPTable table = new PdfPTable(widths);
            table.setWidthPercentage(100);
            table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			Paragraph p1 = new Paragraph("Registration No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p2 =new  Paragraph(": "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p3 =new  Paragraph("Episode ID",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p4 =new  Paragraph(": "+episodeid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(": "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Ward Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(": "+ward,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			Paragraph a1 = new Paragraph("Age" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a2 =new Paragraph(": "+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a3 =new Paragraph("Bed Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 =new Paragraph(": "+bed,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			Paragraph g1 = new Paragraph("Gender" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph g2 =new Paragraph(": "+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph g3 =new Paragraph("Primary Consultant",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph g4 =new Paragraph(": "+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(g1);
			table.addCell(g2);
			table.addCell(g3);
			table.addCell(g4);
			Paragraph c1 = new Paragraph("Address" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new Paragraph(": "+hno+locSt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new Paragraph("Contact No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new Paragraph(": "+contactNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			Paragraph cc1 = new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph cc2 =new Paragraph(" "+city+state+country,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph cc3 =new Paragraph("  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph cc4 =new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(cc1);
			table.addCell(cc2);
			table.addCell(cc3);
			table.addCell(cc4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("Chief Complaints",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
			ArrayList cclist= inputvo.getChiefComList();
			if(cclist!=null && cclist.size()>0 ){
				float[] widthsC={0.05f,0.5f};
				PdfPTable table1 = new PdfPTable(widthsC);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				Iterator it = cclist.iterator();
				DateFormat timeFormatter				=	new SimpleDateFormat("HH:mm:SS");
				int i=1;
				PatientCheifComplaintsTbl addVO = null;
				while(it.hasNext()){
					addVO = (PatientCheifComplaintsTbl)it.next();
					String chiefcom =	 "";
					if(addVO.getMasterCheifComplaintsTbl()!=null && addVO.getMasterCheifComplaintsTbl().getChiefComplaintId()!=null){
						chiefcom = util.getCcNameFromCcId(addVO.getMasterCheifComplaintsTbl().getChiefComplaintId());
					}
					String hchiefcom = 	"";
					if(addVO.getMasterHistoryChiefComplaintsTbl()!=null && addVO.getMasterHistoryChiefComplaintsTbl().getHistoryChiefComplaintId()!=null){
						hchiefcom = util.getHccNameFromHccId(addVO.getMasterHistoryChiefComplaintsTbl().getHistoryChiefComplaintId());
					}
					String strDate ="";
					if(addVO.getStartDate()!=null && !addVO.getStartDate().equals("")){
						strDate	=	sdf.format(addVO.getStartDate());
					}
					String endate	=	"";
					if(addVO.getEndDate()!=null && !addVO.getEndDate().equals("")){
						endate	=	sdf.format(addVO.getEndDate());
					}
					String strtime	=	"";
			 		if(addVO.getStartTime()!=null && !addVO.getStartTime().equals("")){
						strtime 	=	timeFormatter.format(addVO.getStartTime());
					}
					String endtime 	=	"";
					if(addVO.getEndTime()!=null && !addVO.getEndTime().equals("")){
						endtime 	=	timeFormatter.format(addVO.getEndTime());
					}
					String desc	=	"";
					if(addVO.getDescription()!=null && !addVO.getDescription().equals("")){
						desc	=	"( "+addVO.getDescription()+" )";
					}
					Paragraph ch1 = new Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph ch2 = new Paragraph(chiefcom+"-"+hchiefcom+ desc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph ch3 = new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph ch4 = new Paragraph("     Started on "+strDate+"   "+strtime+" and Ended on "+endate+"   "+endtime ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table1.addCell(ch1);
					table1.addCell(ch2);
					table1.addCell(ch3);
					table1.addCell(ch4);
					i++;
				}
				document.add(table1);
			}
			document.add(new Paragraph("Review Of System",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
			ArrayList relist= inputvo.getRosList();
			if(relist!=null && relist.size()>0 ){
				float[] widthsRR={0.05f,0.5f};
				PdfPTable tabler = new PdfPTable(widthsRR);
				tabler.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tabler.setWidthPercentage(100);
				Iterator itr = relist.iterator();
				int i=1;
				while(itr.hasNext()){
					float[] widthsRRR={0.25f,0.25f,0.25f,0.25f,0.25f};
					PdfPTable tab = new PdfPTable(widthsRRR);
					tab.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					tab.setWidthPercentage(100);
					float[] widthsRRRR={0.25f,0.25f,0.25f,0.25f,0.25f};
					PdfPTable tb = new PdfPTable(widthsRRRR);
					tb.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					tb.setWidthPercentage(100);
					String  rev		=	"";
					String  exam	=	"";
					String assemt	=	"";
					String fing1	=	"";
					String fing2	=	"";
					String duration	=	"";
					String desc		=	"";
					PatientReviewOfSystemsTbl rVO = (PatientReviewOfSystemsTbl)itr.next();
					if(rVO.getMasterReviewSystemsTbl()!=null && rVO.getMasterReviewSystemsTbl().getReviewSystemsId()!=null){
						rev 		= 	rVO.getMasterReviewSystemsTbl().getReviewSystemsDesc();
					}
					if(rVO.getMasterRosExaminationTbl()!=null && rVO.getMasterRosExaminationTbl()!=null){
						exam 		= 	rVO.getMasterRosExaminationTbl().getExaminationDesc();
					}
					if(rVO.getMasterAssessmentTbl()!=null && rVO.getMasterAssessmentTbl()!=null){
						assemt		=	rVO.getMasterAssessmentTbl().getAssesssmentDesc();
					}
					if(rVO.getMasterFinding1Tbl()!=null && rVO.getMasterFinding1Tbl()!=null){
						fing1		=	rVO.getMasterFinding1Tbl().getFindingDesc1();
					}
					if(rVO.getMasterFinding2Tbl()!=null && rVO.getMasterFinding2Tbl()!=null){
						fing2		=	rVO.getMasterFinding2Tbl().getFindingDesc2();
					}
					if(rVO.getDescription()!=null && !rVO.getDescription().equals("")){
						desc		=	"( "+rVO.getDescription()+" )";
					}
					if(rVO.getDuration()!=null && !rVO.getDuration().equals("")){
						duration	=	rVO.getDuration();
					}
					Paragraph r1 = new Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph r2 = new Paragraph(rev+desc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph r3 = new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w1 = new Paragraph("Examination",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w2 = new Paragraph("Assessment",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w3 = new Paragraph("Finding1",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w4 = new Paragraph("Finding2",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w5 = new Paragraph("Duration",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph r4 = new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w11 = new Paragraph(exam,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w22 = new Paragraph(assemt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w33 = new Paragraph(fing1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w44 = new Paragraph(fing2,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph w55 = new Paragraph(duration,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					tab.addCell(w1);
					tab.addCell(w2);
					tab.addCell(w3);
					tab.addCell(w4);
					tab.addCell(w5);
					tb.addCell(w11);
					tb.addCell(w22);
					tb.addCell(w33);
					tb.addCell(w44);
					tb.addCell(w55);
					tabler.addCell(r1);
					tabler.addCell(r2);
					tabler.addCell(r3);
					tabler.addCell(tab);
					tabler.addCell(r4);
					tabler.addCell(tb);
					i++;
				}
				document.add(tabler);
			}	
			ArrayList plist= inputvo.getProDiagList();
			if(plist!=null && plist.size()>0 ){
				float[] widthsP={0.1f,0.5f};
				PdfPTable table2 = new PdfPTable(widthsP);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				Iterator itp = plist.iterator();
				int k=0;
				while(itp.hasNext()){
					PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)itp.next();
					if(addVO.getDiagnosisType()!=null && addVO.getDiagnosisType().equalsIgnoreCase("Provisional")){
						k++;
						if(k==1){
							document.add(new Paragraph("Provisional Diagnosis  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
							document.add(new Paragraph("\n"));
						}
						String prgdesc	=	"";
						if(addVO.getDescription()!=null && !addVO.getDescription().equals("")){
							prgdesc		=	addVO.getDescription();
						}
						String proDiag =  util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
						Paragraph h1 = new Paragraph(proDiag,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph h2 = new Paragraph(prgdesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table2.addCell(h1);
						table2.addCell(h2);
					}
				}
				document.add(table2);
			}	
			ArrayList flist= inputvo.getFinDiagList();
			if(flist!=null && flist.size()>0 ){
				float[] widthsF={0.1f,0.5f};
				PdfPTable table3 = new PdfPTable(widthsF);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				Iterator itf = flist.iterator();
				int f=0;
				while(itf.hasNext()){
					PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)itf.next();
					if(addVO.getCaptureFrom()!=null && !addVO.getCaptureFrom().equalsIgnoreCase("") && addVO.getCaptureFrom().equalsIgnoreCase("ClinicalRecord")){
						if(addVO.getDiagnosisType()!=null && addVO.getDiagnosisType().equalsIgnoreCase("Final")){
							f++;
							if(f==1){
								document.add(new Paragraph("Final Diagnosis  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
								document.add(new Paragraph("\n"));
							}
							String figdesc	=	"";
							if(addVO.getDescription()!=null && !addVO.getDescription().equals("")){
								figdesc	=	addVO.getDescription();
							}
							String finDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
							Paragraph ff1 = new Paragraph(finDiag,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							Paragraph ff2 = new Paragraph(figdesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							table3.addCell(ff1);
							table3.addCell(ff2);
						}
					}
				}
				document.add(table3);
			}
			document.add(new Paragraph("Investigations Ordered",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
			ArrayList sclist= inputvo.getServicesList();
			if(sclist!=null && sclist.size()>0 ){
				float[] widthsCDI={0.1f,0.5f};
				PdfPTable table4 = new PdfPTable(widthsCDI);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				document.add(table4);
			}
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Drugs Prescribed",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
			ArrayList dclist= inputvo.getDrugsList();
			if(inputvo.getPcr().getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")){
				if(dclist!=null && dclist.size()>0 ){
					float[] widthsCD={0.1f,0.5f};
					PdfPTable table5 = new PdfPTable(widthsCD);
					table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table5.setWidthPercentage(100);
					Iterator itd = dclist.iterator();
					int i=1;
					while(itd.hasNext()){
						PatientPrescribeDrugsTbl addVO = (PatientPrescribeDrugsTbl)itd.next();
						String desc			=	"";
						String 	drg			=	"";
						String  route		=	"";
						String  dosage		=	"";
						String  duration	=	"";
						String  uom			=	"";
						if(addVO.getMsMatServiceHeaderSpTbl()!=null && !addVO.getMsMatServiceHeaderSpTbl().equals("")){
							desc		=	util.getMasterPharmacyMedical(addVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							String[] arr	=	desc.split(",");	
							if(arr[0]!=null){
								drg		=	arr[0];
							}
							if(arr[1]!=null){
								dosage		=	arr[1];
							}
							if(arr[3]!=null){
								route		=	arr[3];	
							}
						}
						if(addVO.getDurationUom()!=null){
							uom			=	addVO.getDurationUom();
						}
						if(addVO.getDuration()!=null){
							duration	=	addVO.getDuration();
						}	
						Paragraph d1 = new Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph d2 = new Paragraph(drg+"  "+route+"  "+dosage+"  "+duration+"  "+ uom,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table5.addCell(d1);
						table5.addCell(d2);
						i++;
					}
					document.add(table5);
				}
			} else {
				if(dclist!=null && dclist.size()>0 ){
					float[] widthsCD={0.1f,0.5f};
					PdfPTable table5 = new PdfPTable(widthsCD);
					table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table5.setWidthPercentage(100);
					Iterator itd = dclist.iterator();
					int i=1;
					while(itd.hasNext()){
						EpisodeServiceRenderedTbl addVO = (EpisodeServiceRenderedTbl)itd.next();
						String 	drg			=	"";
						String  route		=	"";
						String  dosage		=	"";
						String  duration	=	"";
						String  uom			=	"";
					
						if(addVO.getDurationUom()!=null){
							uom			=	addVO.getDurationUom();
						}
						if(addVO.getPharmacyDuration()!=null){
							duration	=	addVO.getPharmacyDuration();
						}
						if(addVO.getDosage()!=null){
							route	=	addVO.getDosage();
						}
						Paragraph d1 = new Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph d2 = new Paragraph(drg+"  "+route+"  "+dosage+"  "+duration+"  "+ uom,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table5.addCell(d1);
						table5.addCell(d2);
						i++;
					}
					document.add(table5);
				}
			}
			document.close();
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("ConsultationId",consultationId);
		}
		catch (Exception e) { 
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
 
 	public ActionForward resetAction(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
 		return mapping.findForward("success");
 	}
 	
 	public ActionForward searchDiagnosis(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientDiagnosisTbl> list	=	new ArrayList<PatientDiagnosisTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDiagnosis(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1) id
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2)EncounterId
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-ICD Short Desc
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-Description
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//5-Type
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-ICD Code Id
					if(obj.length>5 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>6 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>7 && obj[7]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[7])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientBannerNotesTbl> list	=	new ArrayList<PatientBannerNotesTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		EntityWithPageCount ep	=	dao.searchNotes(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"),request.getParameter("episodeId"),fromDate,toDate);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(PatientBannerNotesTbl ed : list) {
				row 			= 	new JsonArray();
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl()!=null){
					row.add(new JsonPrimitive(util.getPatientFullName(ed.getPatientDetailsTbl())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				row.add(new JsonPrimitive(ed.getPatientBannerNotesDesc()));
				if(ed.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getFirstName()+" "+ed.getEmpDetailsTbl().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf1.format(ed.getGeneratedDate())));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
 	public ActionForward searchProcedure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientProceduresTbl> list	=	new ArrayList<PatientProceduresTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchProcedure(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null; 
			for(PatientProceduresTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterCptCodeTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterCptCodeTbl().getCptCodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDateOfProcedure()!=null){
					row.add(new JsonPrimitive(sdfd1.format(ed.getDateOfProcedure())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getUserProfilesTbl()!=null){
					row.add(new JsonPrimitive(ed.getUserProfilesTbl().getUserName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdfd1.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchGeneralInstruction(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		List<NurseIpInstructionTbl> list	=	new ArrayList<NurseIpInstructionTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchGeneralInstruction(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	(ArrayList<NurseIpInstructionTbl>)ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		Map<String, Integer> careIDCounter = new HashMap<>();
		if(list!= null && list.size()>0){
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object obj[] = (Object[])it.next();
				
				String careIntervalKey = "";
				
				if(obj.length>=8 && obj[7]!=null){
					careIntervalKey=careIntervalKey+obj[7].toString();
				}
				if(obj.length>=14 && obj[13]!=null){
					careIntervalKey=careIntervalKey+obj[13].toString();
				}
				if(obj.length>=13 && obj[12]!=null){
					Date createdDate = (Date) obj[12];
					careIntervalKey=careIntervalKey+sdf.format(createdDate);
				}
				if(careIDCounter.containsKey(careIntervalKey)){
					
					careIDCounter.put(careIntervalKey, careIDCounter.get(careIntervalKey)+1);
					it.remove();
					
				}else{
					careIDCounter.put(careIntervalKey, 1);
				}
			}
		}
		iTotalRecords = list.size();
		iTotalDisplayRecords = list.size();
		
		if(list.size()>=param.iDisplayLength){
			int startIndex = param.iDisplayStart;
			int recordsIndesx=  list.size() - (param.iDisplayStart+param.iDisplayLength);
			int endIndex = param.iDisplayLength;
			if(recordsIndesx<0){
				endIndex = list.size();
			}
			list = list.subList(startIndex, endIndex);
		}
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			jsonResponse.addProperty("sPagingnationType", "full_numbers");
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					String careInterval = "";
					row = new JsonArray();
					//row.add(new JsonPrimitive(""));//1
					//2)EncounterId
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3)Care Desc
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//item name
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//instructions
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//roa
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//dosage
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4 interval
					if(obj.length>=8 && obj[7]!=null){
						int interval = Integer.parseInt(obj[7].toString()+"");
						if(interval == 24) {
							row.add(new JsonPrimitive(interval+" (Once in a day)"));
						}else if(interval == 12) {
							row.add(new JsonPrimitive(interval+" (Twice in a day)"));
						}else if(interval == 8) {
							row.add(new JsonPrimitive(interval+" (Thrice in a day)"));
						}else if(interval == 6) {
							row.add(new JsonPrimitive(interval+" (Four times a day)"));
						}else if(interval == 4) {
							row.add(new JsonPrimitive(interval+" (Six times a day)"));
						}else if(interval == 3) {
							row.add(new JsonPrimitive(interval+" (Eight times a day)"));
						}else if(interval == 2) {
							row.add(new JsonPrimitive(interval+" (Twevle times a day)"));
						}else if(interval == 1) {
							row.add(new JsonPrimitive(interval+" (Twenty four times a day)"));
						}else {
							row.add(new JsonPrimitive(interval));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//5 startdate
					if(obj.length>=9 && obj[8]!=null){
						Date startDate = (Date) obj[8];
						row.add(new JsonPrimitive(sdf1.format(startDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6 end date
					if(obj.length>=10 && obj[9]!=null){
						Date endDate = (Date) obj[9];
						row.add(new JsonPrimitive(sdf1.format(endDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//7 Descrption
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//8)Emp name
					if(obj.length>=12 && obj[11]!=null){
						row.add(new JsonPrimitive(obj[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//9)Generated Time
					if(obj.length>=13 && obj[12]!=null){
						Date createdDate = (Date) obj[12];
						row.add(new JsonPrimitive(sdf.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//10)care Id
					if(obj.length>=14 && obj[13]!=null){
						row.add(new JsonPrimitive(obj[13].toString()));
						Date createdDate = (Date) obj[12];
						careInterval=careInterval+obj[13].toString()+sdf.format(createdDate);
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=14 && obj[13]!=null && obj[12]!=null && obj[7]!=null) {
						Date createdDate = (Date) obj[12];
						careInterval=obj[7]+obj[13].toString()+sdf.format(createdDate);
					}
					//11 delete	
					if(obj.length>=14 && obj[13]!=null  && ((obj[14] !=null && "1".equals(obj[14].toString()))
												|| (careInterval != null && careIDCounter != null && careIDCounter.get(careInterval)>1))){
							row.add(new JsonPrimitive("delete_provision_disable"));
					}else{
						row.add(new JsonPrimitive("delete_provision_enable")); 
					}
					if(obj.length>=16 && obj[15]!=null){
						row.add(new JsonPrimitive(obj[15].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchRefferals(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<DocCrossReferralTbl> list	=	new ArrayList<DocCrossReferralTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRefferals(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(DocCrossReferralTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				//EncounterId
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Department
				if(ed.getMasterDepartmentTblByFrmSpeciality()!=null){
					row.add(new JsonPrimitive(ed.getMasterDepartmentTblByFrmSpeciality().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//From Doc name
				if(ed.getEmpDetailsTblByFromDoctor()!=null){
					row.add(new JsonPrimitive(util.getDoctorFullName(ed.getEmpDetailsTblByFromDoctor())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To Splty Dept Desc
				if(ed.getMasterDepartmentTblByToSpeciality()!=null){
					row.add(new JsonPrimitive(ed.getMasterDepartmentTblByToSpeciality().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To Doc name
				if(ed.getEmpDetailsTblByToDoctor()!=null){
					row.add(new JsonPrimitive(util.getDoctorFullName(ed.getEmpDetailsTblByToDoctor())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Ref Notes
				if(ed.getRefNotes()!=null){
					row.add(new JsonPrimitive(ed.getRefNotes()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Is Ack
				if(ed.isIsAcknowledged()!=null ){
					row.add(new JsonPrimitive(ed.isIsAcknowledged()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//From Splty Dept Id
				if(ed.getMasterDepartmentTblByFrmSpeciality()!=null){
					row.add(new JsonPrimitive(ed.getMasterDepartmentTblByFrmSpeciality().getDeptId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//From Doc Id
				if(ed.getEmpDetailsTblByFromDoctor()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByFromDoctor().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To Splty Dept Id
				if(ed.getMasterDepartmentTblByToSpeciality()!=null){
					row.add(new JsonPrimitive(ed.getMasterDepartmentTblByToSpeciality().getDeptId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To Doc Id
				if(ed.getEmpDetailsTblByToDoctor()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTblByToDoctor().getEmployeeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Gen By
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Gen Date
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdfd1.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	//Addad by spandana for external referral screen to get search data
public ActionForward searchExternalRefferals(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<ExternalReferralHeaderTbl> list	=	new ArrayList<ExternalReferralHeaderTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchExternalRefferals(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(ExternalReferralHeaderTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getPatientDetailsTbl().getPatientId()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getReferralTo()!=null){
					row.add(new JsonPrimitive(ed.getReferralTo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getHospital()!=null){
					row.add(new JsonPrimitive(ed.getHospital()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getReferralReason()!=null){
					row.add(new JsonPrimitive(ed.getReferralReason()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(ed.getName()!=null){
					row.add(new JsonPrimitive(ed.getName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAge() > 0){
					row.add(new JsonPrimitive(ed.getAge()));
				}else{
					row.add(new JsonPrimitive("0"));
				}
				if(ed.getGender()!=null){
					row.add(new JsonPrimitive(ed.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*if(ed.getCardNumber()!=null ){
					row.add(new JsonPrimitive(ed.getCardNumber()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDesignation()!=null){
					row.add(new JsonPrimitive(ed.getDesignation()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(ed.getClinicalNotes()!=null){
					row.add(new JsonPrimitive(ed.getClinicalNotes()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(ed.getInvestigationsAttached()!=null){
					row.add(new JsonPrimitive(ed.getInvestigationsAttached()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedTime()!=null){
					SimpleDateFormat sdfd		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getExternalReferralId()!=null){
					row.add(new JsonPrimitive(ed.getExternalReferralId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getFormType()!=null){
					row.add(new JsonPrimitive(ed.getFormType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
	public ActionForward searchChiefComplaints(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientCheifComplaintsTbl> list	=	new ArrayList<PatientCheifComplaintsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchChiefComplaints(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-ChiefComplaintDesc
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Descrption
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-ChiefComplaint Id
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//5-Gen By
					if(obj.length>=5 && obj[4]!=null){
						 String  chiefcomplent ="";
						 String chiefcomplent2 ="";
						 String chiefcomplent1="";
						 
						if(obj[1]!=null  && obj[4]!=null ) {
							  chiefcomplent =obj[1].toString();
						   chiefcomplent2 =obj[4].toString();
						  row.add(new JsonPrimitive(chiefcomplent+"--"+chiefcomplent2));
						}else  if(obj[1]!=null  && obj[4]!=null && obj[3]!=null){
							    chiefcomplent1 = obj[3].toString();
                           row.add(new JsonPrimitive(chiefcomplent +"--"+ chiefcomplent1+"--"+ chiefcomplent2));
						}else {
							row.add(new JsonPrimitive(""));
						}
						
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>=6 && obj[5]!=null){
						//Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=7 && obj[6]!=null){
						//Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive( obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=8 && obj[7]!=null){
						//Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive(sdfd.format( obj[7])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	
 	public ActionForward searchGeneralExamination(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientGeneralExaminationTbl> list	=	new ArrayList<PatientGeneralExaminationTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchGeneralExamination(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen Exam Desc
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Desc
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}
					//Gen Exam Id
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>=6 && obj[5]!=null){
						Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive(sdfd1.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchReviewofSystems(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientReviewOfSystemsTbl> list	=	new ArrayList<PatientReviewOfSystemsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchReviewofSystems(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-ReviewSystemsDesc
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Description
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-ReviewSystemsId
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>=6 && obj[5]!=null){
						Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive(sdfd1.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchMedicalAndSurgicalHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientSurgicalHistoryTbl> list	=	new ArrayList<PatientSurgicalHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMedicalAndSurgicalHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-PastMedicalSurgicalHistoryDesc
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Description
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-PastMedicalSurgicalHistoryId
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>=6 && obj[5]!=null){
						Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive(sdfd1.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
	public ActionForward searcOnlySurgicalHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientSurgicalHistoryTbl> list	=	new ArrayList<PatientSurgicalHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSurgicalHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-PastMedicalSurgicalHistoryDesc
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Description
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-PastMedicalSurgicalHistoryId
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	
 	public ActionForward searchFamilyHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientFamilyHistoryTbl> list	=	new ArrayList<PatientFamilyHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFamilyHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-IcdCodeLongDesc
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Relation
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-Description
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-ICD ID
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>5 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>6 && obj[6]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[6])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchPersonalHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientPersonalHistoryTbl> list	=	new ArrayList<PatientPersonalHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPersonalHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-PersonalHistoryDesc
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Description
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-PersonalHistoryId
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>5 && obj[5]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	
 	public ActionForward searchSocilHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientSocialHistoryTbl> list	=	new ArrayList<PatientSocialHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSocilHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(PatientSocialHistoryTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdfd1.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchMedicationHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientMedicationHistoryTbl> list	=	new ArrayList<PatientMedicationHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMedicationHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-Description
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[3])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchOccupationalHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientOccupationalHistoryTbl> list	=	new ArrayList<PatientOccupationalHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOccupationalHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					row.add(new JsonPrimitive(""));
					//1)EncounterId
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2-OccupationalHistoryDesc
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3-Description
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-OccupationalHistoryId
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gen By
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-Gen Date
					if(obj.length>5 && obj[5]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 	
 	public ActionForward searchIllnessHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatHistPresentIllnessTbl> list	=	new ArrayList<PatHistPresentIllnessTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIllnessHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object[] obj	=	(Object[])it.next();
					row 			= 	new JsonArray();
					row.add(new JsonPrimitive(""));
					//Episode Id
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String desc="";
					//Cheif complaint name
					if(obj.length>1 && obj[1]!=null){
						desc	=	obj[1].toString();
					}
					//Comments
					if(obj.length>2 && obj[2]!=null){
						desc	=	desc + " " +obj[2].toString();
					}
					row.add(new JsonPrimitive(desc));
					//Generated By
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Generated Date
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[4])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchImmunizationHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientImmunizationsTbl> list	=	new ArrayList<PatientImmunizationsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchImmunizationHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(PatientImmunizationsTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getImmunizationsDesc()!=null){
					row.add(new JsonPrimitive(ed.getImmunizationsDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchMenstrualHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientMenstrualHistoryTbl> list	=	new ArrayList<PatientMenstrualHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMenstrualHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(PatientMenstrualHistoryTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMenstrualHistoryTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterMenstrualHistoryTbl().getMenstrualHistoryDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterMenstrualHistoryTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterMenstrualHistoryTbl().getMenstrualHistoryId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchObstetricHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientObstetricHistoryTbl> list	=	new ArrayList<PatientObstetricHistoryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchObestitricHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(PatientObstetricHistoryTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMaritialStatus()!=null){
					row.add(new JsonPrimitive(ed.getMaritialStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getYears()!=null){
					row.add(new JsonPrimitive(ed.getYears()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMonths()!=null){
					row.add(new JsonPrimitive(ed.getMonths()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGravida()!=null){
					row.add(new JsonPrimitive(ed.getGravida()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getParity()!=null){
					row.add(new JsonPrimitive(ed.getParity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchPatServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		//String episodeType= (String) request.getAttribute("episodeId");
		String sEcho 			= 	param.sEcho;    
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatServices(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("episodeId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list.size()>0){
				for(EpisodeServiceRenderedTbl ed : list) {
					row 			= 	new JsonArray();
					row.add(new JsonPrimitive(""));
					if(ed.getEpisodeDetailsTbl()!=null){
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getOrderId()!=null){
						row.add(new JsonPrimitive(ed.getOrderId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMasterMaterialGroupSpTbl()!=null){
						row.add(new JsonPrimitive(ed.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMsMatServiceHeaderSpTbl()!=null){
						String docName="";
						if(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
							if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
								docName				=	docName+ed.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
							}
							if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
								docName				=	docName+" "+ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
							}
							if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
								docName				=	docName+" "+ed.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
							}
							if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
								docName				=	docName+" "+ed.getEmpDetailsTblOnBehalfOrderBy().getLastName();
							}
							if(!docName.equalsIgnoreCase("")){
								docName="("+docName+")";
							}
						}
						row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()+docName));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMasterDepartmentTbl()!=null){
						row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDepartmentDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getReasonForProcedures()!=null){
						row.add(new JsonPrimitive(ed.getReasonForProcedures()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getRemarks()!=null){
						row.add(new JsonPrimitive(ed.getRemarks()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getPageId()!=null){
						row.add(new JsonPrimitive(ed.getPageId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMasterMaterialGroupSpTbl()!=null){
						row.add(new JsonPrimitive(ed.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMsMatServiceHeaderSpTbl()!=null){
						row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMasterDepartmentTbl()!=null){
						row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDeptId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(ed.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getGeneratedTime()!=null){
						row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					row.add(new JsonPrimitive(""));
					if(ed.getServiceAvail()!=null){
						row.add(new JsonPrimitive(ed.getServiceAvail()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					ed.getEpisodeDetailsTbl().getSignOfTime();
					row.add(new JsonPrimitive(""));
					data.add(row);
				}
			}
			
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchPatServicesForBloodBank(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatBloodBankServices(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(Object[] ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				//EncounterId
				if(ed.length>1 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//GroupDesc
				if(ed.length>2 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Material Desc
				if(ed.length>3 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Quantity
				if(ed.length>4 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Req Date
				if(ed.length>5 && ed[4]!=null){
					row.add(new JsonPrimitive(sdfd1.format((Date)ed[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Req Time
				if(ed.length>6 && ed[5]!=null){
					row.add(new JsonPrimitive(timeFormat.format((Date)ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Remarks
				if(ed.length>7 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//genBy
				if(ed.length>8 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//GenDate
				if(ed.length>7 && ed[8]!=null){
					row.add(new JsonPrimitive(sdfd1.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchPatIpdDrugs(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat sdfdT		=	new SimpleDateFormat("HH:mm");

		Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatIpdDrugs(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list.size()>0){
				for(EpisodeServiceRenderedTbl ed : list) {
					row 			= 	new JsonArray();
					row.add(new JsonPrimitive(""));
					if(ed.getEpisodeDetailsTbl()!=null){
						row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getOrderId()!=null){
						row.add(new JsonPrimitive(ed.getOrderId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					String matDesc = "";
					if(ed.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId()!=null){
						matDesc = ed.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialDesc()+"/";
					}
					if(ed.getMsMatServiceHeaderSpTbl()!=null){
						if(matDesc!=null && !matDesc.equals("")){
							matDesc = matDesc+ed.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}else{
							matDesc = ed.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
					}
					row.add(new JsonPrimitive(matDesc));
					
					if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl()!=null){
						row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl().getLaboratorySpDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!=null){
						row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getRemarks()!=null){
						row.add(new JsonPrimitive(ed.getRemarks()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMsMatServiceHeaderSpTbl()!=null){
						row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl()!=null){
						row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl().getLaboratorySpId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(ed.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getGeneratedTime()!=null){
						row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getMarStartTime()!=null){
						row.add(new JsonPrimitive(sdfdT.format(ed.getMarStartTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getServiceRenderedId()!=null){
						row.add(new JsonPrimitive(ed.getServiceRenderedId()));
					}else{
						row.add(new JsonPrimitive(""));
					}  row.add(new JsonPrimitive(""));
					if(ed.getServiceAvail()!=null){
						row.add(new JsonPrimitive(ed.getServiceAvail()));
					}else{
						row.add(new JsonPrimitive(""));
					} 
					if(ed.getServiceRenderedId()!=null) {
						boolean medicalAdmissionServiceRenderedId = false;
						medicalAdmissionServiceRenderedId = util.getMedicalAdmissionServiceRenderedId(ed.getServiceRenderedId());
						row.add(new JsonPrimitive(medicalAdmissionServiceRenderedId+""));
					}
					data.add(row);
				}
			}
			
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward searchPatOpdDrugs(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientPrescribeDrugsTbl> list	=	new ArrayList<PatientPrescribeDrugsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatOpdDrugs(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(PatientPrescribeDrugsTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getOrderId()!=null){
					row.add(new JsonPrimitive(ed.getOrderId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl().getLaboratorySpDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String matDesc = "";
				if(ed.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId()!=null){
					matDesc = ed.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialDesc()+"/";
				}
				if(ed.getMsMatServiceHeaderSpTbl()!=null){
					if(matDesc!=null && !matDesc.equals("")){
						matDesc = matDesc+ed.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}else{
						matDesc = ed.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
				}
				row.add(new JsonPrimitive(matDesc));
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDescription()!=null){
					row.add(new JsonPrimitive(ed.getDescription()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMsLaboratorySpTbl().getLaboratorySpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(ed.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				row.add(new JsonPrimitive(""));
				if(ed.getPaymentFlag()!=null){
					row.add(new JsonPrimitive(ed.getPaymentFlag()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
			
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward searchPatDiet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<DieticianWorklistTbl> list	=	new ArrayList<DieticianWorklistTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatDiet(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(DieticianWorklistTbl diet : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				if(diet.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(diet.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(diet.getMealType()!=null){
					row.add(new JsonPrimitive(diet.getMealType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(diet.getMasterDietTypeTbl()!=null && diet.getMasterDietTypeTbl().getDietTypeDesc()!=null){
					row.add(new JsonPrimitive(diet.getMasterDietTypeTbl().getDietTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(diet.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(diet.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(diet.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdfd1.format(diet.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward searchPatPhysicianAdv(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientPhysicianAdviceTbl> list	=	new ArrayList<PatientPhysicianAdviceTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatPhysicianAdv(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it 	=	list.iterator();
				while(it.hasNext()){
					Object[] obj	=	(Object[])it.next();
					row 			= 	new JsonArray();
					
					row.add(new JsonPrimitive(""));
					//Patient Id
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Episode Id
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Remarks
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//User Name
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()+"-"+util.getEmpNameFromEmpId(Integer.parseInt(obj[5].toString()))));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Generated Date
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(sdfd1.format((Date)obj[4])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward searchPatMAR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<MedicalAdmissionRecordTbl> list	=	new ArrayList<MedicalAdmissionRecordTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPatMAR(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"),fromDate,toDate);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			JsonArray row 		=	null;
			String drugName	=	"";
			String isDate		=	"";
			for(MedicalAdmissionRecordTbl ed : list) {
				row 			= 	new JsonArray();
				if(!isDate.equals(sdf.format(ed.getGeneratedDate()))){
					isDate	=	sdf.format(ed.getGeneratedDate());
					row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(!drugName.equals(ed.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc())){
					drugName	=	ed.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDilution()!=null){
					row.add(new JsonPrimitive(ed.getDilution()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getActualSlotTime()!=null){
					row.add(new JsonPrimitive(ed.getActualSlotTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getSlotTime()!=null){
					row.add(new JsonPrimitive(ed.getSlotTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getRemarks()!=null){
					row.add(new JsonPrimitive(ed.getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getDrugAction()!=null){
					row.add(new JsonPrimitive(ed.getDrugAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getRemarksTime()!=null){
					row.add(new JsonPrimitive(ed.getRemarksTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getUserProfilesTbl()!=null){
					row.add(new JsonPrimitive(ed.getUserProfilesTbl().getUserName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchBedView(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {
			String episodeId = "";
			int floorId = 0;
			if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
				floorId = Integer.parseInt(request.getParameter("floorId"));
			}else{
				
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId			=	request.getParameter("episodeId");
				}
				floorId = Integer.parseInt(util.getSingleColumnFromTblWithTwoConditions("masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "", ""));
			}
			ArrayList list = dao.searchBedView(floorId);
			JsonArray array = new JsonArray();
			Iterator it=list.iterator();
			JsonObject nurseObject 			= 	null;
			MasterNursingStationTbl nurse 	=  	null;
			JsonObject catObject 			= 	null;
			NursingCategoryAssgnTbl nur 	= 	null;
			JsonObject bedObject			= 	null;
			MasterBedTbl bed 				=   null;
			while(it.hasNext()){
				nurseObject	=	new JsonObject();
				nurse = (MasterNursingStationTbl)it.next();
				nurseObject.addProperty("nuractivityId", nurse.getNursingStationId());
				nurseObject.addProperty("nuractivityDesc",nurse.getNursingStationDesc());
				JsonArray cArray = new JsonArray();
				ArrayList catSet = nurse.getNurseCat();
				ArrayList catList = new ArrayList(catSet);
				Iterator catIt = catList.iterator();
				while(catIt.hasNext()){
					catObject = new JsonObject();
					nur = (NursingCategoryAssgnTbl)catIt.next();
					catObject.addProperty("catId", nur.getMasterRateTypeTbl().getRateTypeId());
					catObject.addProperty("catDesc", nur.getMasterRateTypeTbl().getRateTypeDesc());
					catObject.addProperty("catCode", nur.getMasterRateTypeTbl().getRateTypeCode());
					catObject.addProperty("floorDesc", nur.getMasterFloorTbl().getFloorDesc());
					cArray.add(catObject);
					JsonArray bedArray = new JsonArray();
					ArrayList bedSet = nur.getBed();
					ArrayList bedList = new ArrayList(bedSet);
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						bedObject = new JsonObject();
						bed = (MasterBedTbl)bedIt.next();
						bedObject.addProperty("bedId",bed.getBedId());
						bedObject.addProperty("bedName",bed.getBedName());						
						bedObject.addProperty("bedStatus",bed.getCurrentStatus());
						if(bed.getPat()!=null && bed.getPat().getFirstName()!=null && bed.getPat().getLastName()!=null){
							bedObject.addProperty("patName",bed.getPat().getFirstName()+" "+bed.getPat().getLastName()+"/");
						}else{
							bedObject.addProperty("patName","");
						}
						if(bed.getPat()!=null && bed.getPat().getPatientId()!=null){
							bedObject.addProperty("patId",bed.getPat().getPatientId()+"/");
						}else{
							bedObject.addProperty("patId","");
						}
						if(bed.getPat()!=null && bed.getPat().getMasterGenderTbl()!=null){
							bedObject.addProperty("gender",bed.getPat().getMasterGenderTbl().getGenderDesc());
						}else{
							bedObject.addProperty("gender","");
						}
						bedArray.add(bedObject);
					}
					catObject.add("bedArray", bedArray);
				}
				nurseObject.add("catArray", cArray);
				array.add(nurseObject);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward transferBed(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		Session hibernateSession = null;
		try {
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Date genDate = new Date(System.currentTimeMillis());
			BookBedTbl bedBean = null;
			MasterBedTbl bed = 	null;
			int previousRateTypeId = 0;
			int currentRateTypeId = 0;
			
			int currentBedId = 0;
			int oldBedId = 0;
			String oldBedStatus = "";
			String episodeId = "";
			String message	=	"failure";
			String patientId = "";
			String episodeType = "";
			EpisodeDetailsTbl epi = null;
			PatientDetailsTbl pat = null;
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				epi = new EpisodeDetailsTbl();
				epi.setEpisodeId(episodeId);
			}
			if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
				currentBedId = Integer.parseInt(request.getParameter("bedID"));
				bed = new MasterBedTbl();
				bed.setBedId(currentBedId);
			}
			
			 episodeType = util.getSingleColumnFromTblWithTwoConditions("episodeType", "EpisodeDetailsTbl", "episodeId", episodeId, "", "");
			 
			 String donotAssignBed = util.getSingleColumnFromTblWithTwoConditions("donotAssignBed", "SecTriageDtlsErTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId",patientId);
				if(!donotAssignBed.equals("1")) {
			boolean bedFlag = dao.checkBedStatus(currentBedId);
			if(bedFlag){
				if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					bedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeDetailsTbl.episodeId", episodeId);
				}
				oldBedId = bedBean.getMasterBedTbl().getBedId();
				// INSERTING INTO tbl_transfer_bed
				HttpSession session=request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				int year = Calendar.getInstance().get(Calendar.YEAR);
				TransferBedTbl tvo					= 	new TransferBedTbl();
				MasterRateTypeTbl rate 				= 	null;
				MasterBedManagementReasonTbl reason	=	null;
				MasterDepartmentTbl dept 			= 	null;
				MasterMaterialGroupSpTbl mmgrp 		= 	null;	
				
				tvo.setBookBedTbl(bedBean);						
				tvo.setPatientDetailsTbl(bedBean.getPatientDetailsTbl());
				tvo.setEpisodeDetailsTbl(bedBean.getEpisodeDetailsTbl());
				tvo.setMasterDepartmentTbl(bedBean.getEpisodeDetailsTbl().getMasterDepartmentTbl());
				tvo.setMasterNursingStationTbl(bedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl());
				tvo.setDateFrom(bedBean.getDateFrom());
				tvo.setDateTo(genDate);
				tvo.setMasterBedTbl(bedBean.getMasterBedTbl());
				tvo.setEmpDetailsTbl(bedBean.getEmpDetailsTbl());
				tvo.setGeneratedBy(genBy);
				tvo.setGeneratedDate(genDate);
				tvo.setGeneratedTime(genDate);
				oldBedStatus = bedBean.getMasterBedTbl().getCurrentStatus();
				previousRateTypeId = bedBean.getMasterRateTypeTbl().getRateTypeId();
				String oldBedAndRoomName = bedBean.getMasterBedTbl().getBedName()+"/"+bedBean.getMasterRateTypeTbl().getRateTypeDesc();
				if(request.getParameter("reasonForTransfer")!=null && !request.getParameter("reasonForTransfer").equals("")){
					reason	=	new MasterBedManagementReasonTbl();
					reason.setReasonId(Integer.parseInt(request.getParameter("reasonForTransfer")));
				}
				tvo.setMasterBedManagementReasonTbl(reason);
				//Payer getting
				EpisodePayerPlanTbl epPlan = util.getActivePayerPlanForPatient(request.getParameter("patientId"),episodeId);	
				String payer	=	"";
				String cusAcGrp	=	"";
				String payerTarrif	=	"";
				int ratetype	=	0;
				int rateType	=	0;
				MsCustomerSpTbl custObj=new MsCustomerSpTbl();
				if(epPlan!=null){
					custObj		=	epPlan.getMsCustomerSpTbl();
					payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
					cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
					payerTarrif	=	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
					ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
				}
				Double interPatCat	=0.00;
				if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
					interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
				}
				
				if(request.getParameter("checkUnAvailability")!=null && !request.getParameter("checkUnAvailability").equals("") && request.getParameter("checkUnAvailability").equals("on")){
						if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
							rateType = Integer.parseInt(request.getParameter("rateTypeId"));
						}
				}else{
					rateType = Integer.parseInt(request.getParameter("catID"));
					
				}
			
				//Checked whether price is defined or not
				ArrayList list = new ArrayList();
				list	= utilDao.getBedPriceForService(cusAcGrp, "BEDC000001",payer,payerTarrif, "",rateType,interPatCat,custObj);
				if(list!=null && list.size()>0){
					String cid = util.getCurrentRunningNumber(1015,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(cid!=null && cid!=""){
						tvo.setTransferingId(cid);
						hibernateSession = HibernateUtil.getSessionFactory().openSession();
						hibernateSession.beginTransaction();
						boolean flag = util.saveWithOutCommit(tvo,hibernateSession);
						if(flag){
							util.updateCurrentRunningNumber(1015,year,user.getMasterServiceEntityTbl().getServiceEntityId(),cid);
							request.setAttribute("transferId",cid);
							// UPDATING BookBedTbl	
							SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
							Calendar cal 	= 	Calendar.getInstance();
							cal.setTime(genDate);
							cal.add(Calendar.DAY_OF_YEAR, 1);
							String fromDate = sdf.format(genDate);
							String toDate = sdf.format(cal.getTime());						
							if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
								bedBean.setCheckUnAvailability("1");
								rate = new MasterRateTypeTbl();
								currentRateTypeId = Integer.parseInt(request.getParameter("rateTypeId"));
								rate.setRateTypeId(currentRateTypeId);
								if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
									bedBean.setRemarks(request.getParameter("remarks"));
								}
							}else{
								if(request.getParameter("catID")!=null && !request.getParameter("catID").equals("")){
									bedBean.setCheckUnAvailability("0");
									rate = new MasterRateTypeTbl();
									currentRateTypeId = Integer.parseInt(request.getParameter("catID"));
									rate.setRateTypeId(currentRateTypeId);
								}
							}						
							bedBean.setMasterBedTbl(bed);
							bedBean.setMasterRateTypeTbl(rate);
							bedBean.setLineId(2);
							bedBean.setDateFrom(sdf.parse(fromDate));
							bedBean.setDateTo(sdf.parse(toDate));
							boolean updateFlag = util.updateWithOutCommit(bedBean,hibernateSession);
							if(updateFlag){
						//		if(previousRateTypeId != currentRateTypeId){// comment by spandana for in-patient billing issue after transfer bed.
									//deleting old bed on current date 
									//ICU TO OTHER WARD 
									if(previousRateTypeId == 1017){
										dao.updateDeleteFlagOfPreviousBed(episodeId,hibernateSession);
										
									}else{
										//OTHER WARDS TO ICU
										if(previousRateTypeId!=1017){
											dao.updateDeleteFlagOfPreviousBed1(episodeId,hibernateSession);
										}
										
									}
									
									//For IPD Patients only
									//inserting record into EpisodeServiceRenderdTbl when transfer to different ratetype
									Iterator it			=	list.iterator();
									EpisodeServiceRenderedTbl epiSrvRndr = null;
									PatientServiceWiseGstTbl epiSrvRndrGst = null;
									MsServicePackRateTbl con             = null;
									while (it.hasNext()) {
										con = 	(MsServicePackRateTbl)it.next();
										epiSrvRndr = new EpisodeServiceRenderedTbl();
										epiSrvRndrGst = new PatientServiceWiseGstTbl();
										if(con!=null){
											epiSrvRndr.setMsServicePackRateTbl(con);
										}
										if(con.getMsMatServiceHeaderSpTbl()!=null){
											epiSrvRndr.setMsMatServiceHeaderSpTbl(con.getMsMatServiceHeaderSpTbl());
										}
										if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
											dept 	=	new MasterDepartmentTbl();
											dept.setDeptId(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId());
										}
										epiSrvRndr.setMasterDepartmentTbl(dept);
										if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null ){
											mmgrp = new MasterMaterialGroupSpTbl();
											mmgrp.setMaterialGroupSpId(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
										}
										epiSrvRndr.setMasterMaterialGroupSpTbl(mmgrp);
										if(epiSrvRndr.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && con.getCharge()>4999 && !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("ICU") 
												&& !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
												!epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
											epiSrvRndrGst.setCgstPercentage(con.getCharge()*0.025);
											epiSrvRndrGst.setSgstPercentage(con.getCharge()*0.025);
										}else{
											epiSrvRndrGst.setCgstPercentage(0);
											epiSrvRndrGst.setSgstPercentage(0);
										}
										if(con.getCharge()!=null){
											epiSrvRndr.setServicePrice(con.getCharge());
										}
										if(con.getMsCustomerSpTbl()!=null){
											epiSrvRndr.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
										}
										String matSerDesc="";
										if(con.getServicePackageAlias()!=null && !con.getServicePackageAlias().equals("")){
											matSerDesc		=	con.getServicePackageAlias();
										}else{
											if(con.getMsMatServiceHeaderSpTbl()!=null){
												matSerDesc		= con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
											}
										}
										epiSrvRndr.setServiceAlias(matSerDesc);
										epiSrvRndr.setBomId(0);
										epiSrvRndr.setQuantity(1);
										epiSrvRndr.setDeleteFlag((byte)1);
										epiSrvRndr.setPatientDetailsTbl(bedBean.getPatientDetailsTbl());
										epiSrvRndr.setEpisodeDetailsTbl(bedBean.getEpisodeDetailsTbl());
										epiSrvRndr.setMasterBedTbl(bed);
										epiSrvRndr.setEmpDetailsTblOnBehalfOrderBy(bedBean.getEpisodeDetailsTbl().getEmpDetailsTbl());
										epiSrvRndr.setServiceAvail((byte)1);
										epiSrvRndr.setCaptureFrom("ClinicalRecord TransferBed");
										epiSrvRndr.setProcessId(request.getParameter("episodeId"));
										epiSrvRndr.setGeneratedBy(genBy);
										epiSrvRndr.setGeneratedDate(genDate);
										epiSrvRndr.setGeneratedTime(genDate);
										epiSrvRndrGst.setGeneratedBy(genBy);
										epiSrvRndrGst.setGeneratedDate(genDate);
										epiSrvRndrGst.setGeneratedTime(genDate);
										epiSrvRndr.setServiceStatus((byte)0);
										epiSrvRndr.setIsCompletelyPaid((byte)0);
										epiSrvRndr.setPriority((byte)0);
										epiSrvRndr.setConfirmedQty(1);
										epiSrvRndr.setDiscountFlag((byte)0);
										epiSrvRndr.setPaymentFlag((byte)0);
										epiSrvRndr.setAuthorizeFlag((byte)0);
										epiSrvRndr.setRoomCharges(con.getRoomCharges());
										epiSrvRndr.setNursingCare(con.getNursingCare());
										epiSrvRndr.setMedicalSupportFacility(con.getMedicalSupportFacility());
										epiSrvRndr.setAddnlNursingCare(con.getAddnlNursingCare());
										epiSrvRndr.setAddnlMedicalSupportFacility(con.getAddnlMedicalSupportFacility());
										epiSrvRndr.setLuxuryTaxAmount(con.getLuxuryTaxAmount());
										boolean epiSrvRndrFlag	=	util.saveWithOutCommit(epiSrvRndr,hibernateSession);
										if(epiSrvRndrFlag){
											epiSrvRndrGst.setEpisodeServiceRenderedTbl(epiSrvRndr);
											if(epiSrvRndr.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && con.getCharge()>4999 && !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("ICU") 
													&& !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
													!epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
												util.saveWithOutCommit(epiSrvRndrGst,hibernateSession);
											}
											
										}
									}//while
									dao.updateEpisodePayerPlan(request.getParameter("patientId"), request.getParameter("episodeId"), currentRateTypeId,hibernateSession);//updating ratetype in Episode PayerPlanTbl
									//ADDING ECLECTRODE AND INTENSIVIST FEES
									byte isCommonServicesFeeApplicable = 0;
									if(epPlan!=null){
										custObj		=	epPlan.getMsCustomerSpTbl();
										if(custObj!=null && custObj.getIsCommonServicesFeeApplicable()!=null){
											isCommonServicesFeeApplicable = custObj.getIsCommonServicesFeeApplicable();
										}
										payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
										cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
										ratetype	=	currentRateTypeId;
										payerTarrif =	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
										if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
											interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
										}
									}
									if(previousRateTypeId!=1017 && isCommonServicesFeeApplicable==1){
									//ICU Patients only
											//Intensivist Fee
											ArrayList<MsServicePackRateTbl> intvList = util.getPriceForService(cusAcGrp,"INTV00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
											if(intvList!=null && intvList.size()>0){
												for(MsServicePackRateTbl ms:intvList){
													
													EpisodeServiceRenderedTbl ep1=new EpisodeServiceRenderedTbl();
													ep1.setGeneratedDate(new Date(System.currentTimeMillis()));
													ep1.setGeneratedTime(new Date(System.currentTimeMillis()));
													ep1.setGeneratedBy(genBy);
													ep1.setServiceAvail((byte)1);
													ep1.setConfirmedQty(1);
													ep1.setQuantity(1);
													ep1.setDeleteFlag((byte)1);
													ep1.setMasterDepartmentTbl(ms.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
													ep1.setMasterMaterialGroupSpTbl(ms.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
													ep1.setMsMatServiceHeaderSpTbl(ms.getMsMatServiceHeaderSpTbl());
													ep1.setMsCustomerSpTbl(ms.getMsCustomerSpTbl());
													ep1.setServicePrice(ms.getCharge());
													if(ms.getServicePackageAlias()!=null){
														ep1.setServiceAlias(ms.getServicePackageAlias());
													}else{
														ep1.setServiceAlias(ms.getMsMatServiceHeaderSpTbl().getMaterialDesc());
													}
													ep1.setAuthorizeFlag((byte)0);
													ep1.setIsCompletelyPaid((byte)0);
													ep1.setProcessId(episodeId);
													ep1.setPatientDetailsTbl(pat);
													ep1.setEpisodeDetailsTbl(epi);
													ep1.setServiceStatus((byte)0);
													ep1.setPaymentFlag((byte)0);
													ep1.setDiscountFlag((byte)0);
													ep1.setBomId(0);
													ep1.setPriority((byte)0);
													ep1.setCaptureFrom("transfer bed");
													ep1.setMsServicePackRateTbl(ms);
													ep1.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
													util.saveWithOutCommit(ep1,hibernateSession);
												}
											}
											//Electrode Charge
											ArrayList<MsServicePackRateTbl> dmList= util.getPriceForService(cusAcGrp,"FEES00055",payer,payerTarrif,"",ratetype,interPatCat,custObj);
											if(dmList!=null && dmList.size()>0){
												for(MsServicePackRateTbl dep:dmList){
													
													EpisodeServiceRenderedTbl dp=new EpisodeServiceRenderedTbl();
													dp.setGeneratedDate(new Date(System.currentTimeMillis()));
													dp.setGeneratedTime(new Date(System.currentTimeMillis()));
													dp.setGeneratedBy(genBy);
													dp.setServiceAvail((byte)1);
													dp.setConfirmedQty(1);
													dp.setQuantity(1);
													dp.setDeleteFlag((byte)1);
													if(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
														dp.setMasterDepartmentTbl(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
													}
													dp.setMasterMaterialGroupSpTbl(dep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
													dp.setMsMatServiceHeaderSpTbl(dep.getMsMatServiceHeaderSpTbl());
													dp.setMsCustomerSpTbl(dep.getMsCustomerSpTbl());
													dp.setServicePrice(dep.getCharge());
													if(dep.getServicePackageAlias()!=null){
														dp.setServiceAlias(dep.getServicePackageAlias());
													}else{
														dp.setServiceAlias(dep.getMsMatServiceHeaderSpTbl().getMaterialDesc());
													}
													dp.setAuthorizeFlag((byte)0);
													dp.setIsCompletelyPaid((byte)0);
													dp.setProcessId(episodeId);
													dp.setPatientDetailsTbl(pat);
													dp.setEpisodeDetailsTbl(epi);
													dp.setServiceStatus((byte)0);
													dp.setPaymentFlag((byte)0);
													dp.setDiscountFlag((byte)0);
													dp.setBomId(0);
													dp.setCaptureFrom("transfer bed");
													dp.setMsServicePackRateTbl(dep);
													dp.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
													util.saveWithOutCommit(dp,hibernateSession);
												}
											}//Electrode Charge end
											
										}//For ICU Ratetypes nly
									
							//	}//if
								
								dao.updateBedStatus(Integer.parseInt(request.getParameter("bedID")), oldBedStatus,hibernateSession);
								//dao.updateBedStatus(oldBedId, "M",hibernateSession);
								dao.updateBedStatus(oldBedId, "A",hibernateSession);
								hibernateSession.getTransaction().commit();
								//getting Current Bed and Room Details
								String currentBedAndRoom = util.getTwoColumnsFromTblWithTwoConditions("masterBedTbl.bedName", "masterRateTypeTbl.rateTypeDesc", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
								if(currentBedAndRoom!=null && !currentBedAndRoom.equals("")){
									String[] splited = currentBedAndRoom.split(",");
									if(splited[0]!=null && splited[1]!=null){
										currentBedAndRoom = "";
										currentBedAndRoom = splited[0]+"/"+splited[1];
									}
								}
							   	String  docName = "";
								String	fullName = "";
				            	if(bedBean.getEmpDetailsTbl()!=null){
				            		fullName = util.getPatientFullName(tvo.getPatientDetailsTbl());
				            		if(tvo.getEmpDetailsTbl().getFirstName()!=null && !tvo.getEmpDetailsTbl().getFirstName().equals("")){
	    		            			docName         = tvo.getEmpDetailsTbl().getFirstName();
	    		            		}
	    		            		if(tvo.getEmpDetailsTbl().getMiddleName()!=null && !tvo.getEmpDetailsTbl().getMiddleName().equals("")){
	    		            			docName= docName+" "+tvo.getEmpDetailsTbl().getMiddleName();
	    		            		}
	    		            		if(tvo.getEmpDetailsTbl().getLastName()!=null && !tvo.getEmpDetailsTbl().getLastName().equals("")){
	    		            			docName= docName+" "+tvo.getEmpDetailsTbl().getLastName();
	    		            		}
		            					
		            			}
				            	String sms = "Dear Dr "+ docName+ ",Patient "+fullName+" has been transferred from "+oldBedAndRoomName+" to "+currentBedAndRoom+" on "+sdf1.format(genDate);
				            	String[]  numbers  = {"8584022023","9433548977","8584830829","8584022013","9339297141","9831535223"};
				            	if(!episodeType.equals("dac")){
				            		
				            		String tempId="1707160171453092174";
				            		 for(String st: numbers){
							   	    	 util.smsMethod2(st, sms,tempId);
							   	     }
										if(bedBean!=null && bedBean.getPatientDetailsTbl()!=null && bedBean.getPatientDetailsTbl().getEmergencyNo()!=null){
											util.smsMethod2(bedBean.getPatientDetailsTbl().getEmergencyNo(), sms,tempId);
										}
									if(bedBean!=null && bedBean.getEpisodeDetailsTbl()!=null && bedBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && bedBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmergencyNo()!=null && !bedBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmergencyNo().equals("0")){
										util.smsMethod2(bedBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmergencyNo().toString(), sms,tempId);
									}
				            	}
								message = "Bed Transfered Successfully";
							}
						}else{
							message = "Bed Transfer failed";
						}
					}else{
						message = "Bed Transfer number generation failed";
					}
				}else{
					String rateTypeDesc = util.getDescFromId("rateTypeId", "rateTypeDesc", "MasterRateTypeTbl", rateType);
					message = "Bed Price is not defined for "+rateTypeDesc+" ";
				}
			}else{
				message = "Bed is already booked by another person";
			}}else {
				message = "Bed is Not assigned to patient ";
			}
			response.getWriter().print(message);
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			e.printStackTrace();
			hibernateSession.getTransaction().rollback();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}finally{
			if(hibernateSession!=null && hibernateSession.isOpen()){
				hibernateSession.close();
			}
		}
	}
	
	public ActionForward searchServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MsMatServiceHeaderSpTbl> list	=	new ArrayList<MsMatServiceHeaderSpTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchServicesForSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("purpose"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(MsMatServiceHeaderSpTbl ed : list) {
				row 			= 	new JsonArray();
				row.add(new JsonPrimitive(""));
				
				if(ed.getMaterialServiceSpId()!=null){
					row.add(new JsonPrimitive(ed.getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Description
				if(ed.getMaterialDesc()!=null){
					row.add(new JsonPrimitive(ed.getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward searchAdmissionAdvice(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientPhysicianAdviceTbl> list	=	new ArrayList<PatientPhysicianAdviceTbl>();
		JQueryDataTableParamModel param 	        = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchAdmissionAdvice(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row 	= 	new JsonArray();
					//Gen Date
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Patient Id
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Pat Name
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//EpisodeId
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Age
					if(obj.length>=5 && obj[4]!=null){
						Date createdDate = (Date) obj[4];
						row.add(new JsonPrimitive(util.convertDatetoAge(sdf.format(createdDate))));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gender
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Department
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(obj[11].toString()));
						//row.add(new JsonPrimitive(""));
					}
					//Doctor Name
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(obj[12].toString()));
						
						//row.add(new JsonPrimitive(""));
					}
					//User Name
					if(obj.length>=9 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//genDate
					if(obj.length>=1 && obj[0]!=null){
						Date createdDate = (Date) obj[0];
						row.add(new JsonPrimitive(sdfd1.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Remarks
					if(obj.length>=10 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//admissionAdvice
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	
	
	public ActionForward saveDischargeSummaryForRePrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String message	 =	"failure";
			String patientId = "";
			String episodeId = "";
			long doctorId;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			EmpDetailsTbl emp 			= null;
			Long dischargeId = dao.getDischargeId(request.getParameter("patientId"),request.getParameter("episodeId"));
			if(dischargeId!=null && dischargeId!=0l){
				//Update scenerio
				DischargeHeaderTbl discharge = (DischargeHeaderTbl) form;
				if(request.getParameter("dischargeHeaderId")!=null && !request.getParameter("dischargeHeaderId").equals("")){
					discharge.setDischargeHeaderId(Long.parseLong(request.getParameter("dischargeHeaderId")));
				}else{
					discharge.setDischargeHeaderId(dischargeId);
				}
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				discharge.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				discharge.setEpisodeDetailsTbl(episode);
				if(request.getParameter("practioner")!=null && !request.getParameter("practioner").equals("")){
					doctorId = Long.parseLong(request.getParameter("practioner"));
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(doctorId);
				}
				discharge.setEmpDetailsTbl(emp);
				if(request.getParameter("dateOfSurgery1")!=null && !request.getParameter("dateOfSurgery1").equals("")){
					discharge.setDateOfSurgery(sdf.parse(request.getParameter("dateOfSurgery1")));
				}
				if(request.getParameter("appointment1")!=null && !request.getParameter("appointment1").equals("")){
					discharge.setAppointment(sdf.parse(request.getParameter("appointment1")));
				}
				//added by varshini for omega
				if(request.getParameter("description")!=null && !request.getParameter("description").equals("")){
					discharge.setDescription(request.getParameter("description"));
				}
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					discharge.setSignOff("1");
				}else{
					discharge.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				discharge.setGeneratedBy(genBy);
				discharge.setGeneratedDate(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(discharge);
				if(updateFlag){
					
					message= "Discharge Summary Recorded Successfully..";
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
			}else{
				//Saving scenerio
				DischargeHeaderTbl discharge = (DischargeHeaderTbl) form;
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				discharge.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				discharge.setEpisodeDetailsTbl(episode);
				if(request.getParameter("practioner")!=null && !request.getParameter("practioner").equals("")){
					doctorId = Long.parseLong(request.getParameter("practioner"));
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(doctorId);
				}
				discharge.setEmpDetailsTbl(emp);
				if(request.getParameter("dateOfSurgery1")!=null && !request.getParameter("dateOfSurgery1").equals("")){
					discharge.setDateOfSurgery(sdf.parse(request.getParameter("dateOfSurgery1")));
				}
				if(request.getParameter("appointment1")!=null && !request.getParameter("appointment1").equals("")){
					discharge.setAppointment(sdf.parse(request.getParameter("appointment1")));
				}
				//added by varshini for omega
				if(request.getParameter("description")!=null && !request.getParameter("description").equals("")){
					discharge.setDescription(request.getParameter("description"));
				}
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					discharge.setSignOff("1");
				}else{
					discharge.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				discharge.setGeneratedBy(genBy);
				discharge.setGeneratedDate(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					Long dischargeId1 = dao.getDischargeId(request.getParameter("patientId"),request.getParameter("episodeId"));
					if(dischargeId1!=null && dischargeId1>0){
						message = "Discharge Summary saved already by another person";
					}else{
						saveFlag = util.save(discharge);
						if(saveFlag){
							
							message = "Discharge Summary Recorded successfully";
						}
					}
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
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward getDischargeSummary(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String episodeId = request.getParameter("episodeId");
			String patientId = request.getParameter("patientId");
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 				= 	new JsonArray();
			DischargeHeaderTbl  dList = (DischargeHeaderTbl)util.getObjectWithTwoConditions("DischargeHeaderTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(dList!=null){
				row = new JsonObject();
				//PatientId
				if(dList.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",dList.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(dList.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",dList.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//Discharge Header Id
				if(dList.getDischargeHeaderId()!=null){
					row.addProperty("dischargeHeaderId",dList.getDischargeHeaderId());
				}else{
					row.addProperty("dischargeHeaderId","");
				}
				//surgeon Date
				if(dList.getDateOfSurgery()!=null){
					row.addProperty("dateOfSurgery",sdf.format(dList.getDateOfSurgery()));
				}else{
					row.addProperty("dateOfSurgery","");
				}
				//Consultants
				if(dList.getReferringDoctor()!=null){
					row.addProperty("consultants",dList.getReferringDoctor());
				}else{
					row.addProperty("consultants","");
				}
				//Reason for Adm
				if(dList.getReasonForAdm()!=null){
					row.addProperty("reasonForAdm",dList.getReasonForAdm());
				}else{
					row.addProperty("reasonForAdm","");
				}
				//Diag at Discharge
				if(dList.getFinalDiag()!=null){
					row.addProperty("diagAtDischarge",dList.getFinalDiag());
				}else{
					row.addProperty("diagAtDischarge","");
				}
				//ProceduresAndSurg
				if(dList.getProcedure()!=null){
					row.addProperty("procAndSurg",dList.getProcedure());
				}else{
					row.addProperty("procAndSurg","");
				}
				//Hx of Presentation
				if(dList.getPresentation()!=null){
					row.addProperty("presentation",dList.getPresentation());
				}else{
					row.addProperty("presentation","");
				}
				//Past Med/Surg Hx
				if(dList.getPastMedical()!=null){
					row.addProperty("pastMedical",dList.getPastMedical());
				}else{
					row.addProperty("pastMedical","");
				}
				//Allergies
				if(dList.getAllergies()!=null){
					row.addProperty("allergies",dList.getAllergies());
				}else{
					row.addProperty("allergies","");
				}
				//Physical / Systemic Examination
				if(dList.getPhysicalExam()!=null){
					row.addProperty("physicalExam",dList.getPhysicalExam());
				}else{
					row.addProperty("physicalExam","");
				}
				//Hospital course/Treatment Given
				if(dList.getHospitalCourse()!=null){
					row.addProperty("hospitalCourse",dList.getHospitalCourse());
				}else{
					row.addProperty("hospitalCourse","");
				}
				//Lab Results
				if(dList.getLabResults()!=null){
					row.addProperty("labResults",dList.getLabResults());
				}else{
					row.addProperty("labResults","");
				}
				//Radiology Results
				if(dList.getRadResults()!=null){
					row.addProperty("radResults",dList.getRadResults());
				}else{
					row.addProperty("radResults","");
				}
				//Other Diagnostic Tests
				if(dList.getDiagTests()!=null){
					row.addProperty("diagTests",dList.getDiagTests());
				}else{
					row.addProperty("diagTests","");
				}
				//Condition at Discharge
				if(dList.getConditionAtDischarge()!=null){
					row.addProperty("conditionAtDischarge",dList.getConditionAtDischarge());
				}else{
					row.addProperty("conditionAtDischarge","");
				}
				//Medications
				if(dList.getMedications()!=null){
					row.addProperty("medications",dList.getMedications());
				}else{
					row.addProperty("medications","");
				}
				//Dietary/Activity/Others
				if(dList.getDietary()!=null){
					row.addProperty("dietary",dList.getDietary());
				}else{
					row.addProperty("dietary","");
				}
				//Remarks
				if(dList.getRemarks()!=null){
					row.addProperty("remarks",dList.getRemarks());
				}else{
					row.addProperty("remarks","");
				}
				//Pending Investigations
				if(dList.getPendingInvest()!=null){
					row.addProperty("pendingInvest",dList.getPendingInvest());
				}else{
					row.addProperty("pendingInvest","");
				}
				//Follow up Appointment
				if(dList.getAppointment()!=null){
					row.addProperty("appointment",sdf.format(dList.getAppointment()));
				}else{
					row.addProperty("appointment","");
				}
				//Note is Signed By
				if(dList.getEmpDetailsTbl()!=null){
					row.addProperty("practioner",dList.getEmpDetailsTbl().getEmployeeId());
				}else{
					row.addProperty("practioner","");
				}
				//SignOff
				if(dList.getSignOff()!=null){
					row.addProperty("signOff",dList.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(dList.getGeneratedBy()!=null){
					row.addProperty("genBy",dList.getGeneratedBy());
				}else{
					row.addProperty("genBy","");
				}
				//genTime
				if(dList.getGeneratedDate()!=null){
					row.addProperty("genDate",sdft.format(dList.getGeneratedDate()));
				}else{
					row.addProperty("genDate","");
				}
				//description
				if(dList.getDescription()!=null){
					row.addProperty("description",dList.getDescription());
				}else{
					row.addProperty("description","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"DischargeSummary\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward saveEcogData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			Date date =	new Date(System.currentTimeMillis());
			String message = "Failed to save";
			boolean flag = false;
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			MasterEcogTbl ecog = null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat = new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(request.getParameter("episodeId"));
			}
			if(request.getParameter("ecogId")!=null && !request.getParameter("ecogId").equals("")){
				ecog = new MasterEcogTbl();
				ecog.setEcogId(Long.parseLong(request.getParameter("ecogId")));
			}
			PatientEcogTbl bean = new PatientEcogTbl();
			bean.setPatientDetailsTbl(pat);
			bean.setEpisodeDetailsTbl(episode);
			bean.setMasterEcogTbl(ecog);
			bean.setGeneratedBy(genBy);
			bean.setGenertedDate(date);
			flag = util.save(bean);
			if(flag){
				message="Saved successfully";
			}
			response.getWriter().print(message);
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchEcog(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientEcogTbl> list	=	new ArrayList<PatientEcogTbl>();
		String patientId = "";
		String episodeId = "";
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
		}
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchEcog(patientId,episodeId,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			String status = "";
			if(list!=null && list.size()>0){
				for (PatientEcogTbl ecog : list) {
					row = new JsonArray();
					row.add(new JsonPrimitive(ecog.getPatientDetailsTbl().getPatientId()));
					row.add(new JsonPrimitive(ecog.getEpisodeDetailsTbl().getEpisodeId()));
					status = "";
					if(ecog.getMasterEcogTbl()!=null && ecog.getMasterEcogTbl().getEcogShortDesc()!=null){
						status = ecog.getMasterEcogTbl().getEcogShortDesc();
					}
					if(ecog.getMasterEcogTbl()!=null && ecog.getMasterEcogTbl().getEcogLongDesc()!=null){
						status = status+":"+ecog.getMasterEcogTbl().getEcogLongDesc();
					}
					row.add(new JsonPrimitive(status));
					row.add(new JsonPrimitive(ecog.getGeneratedBy()));
					row.add(new JsonPrimitive(sdfd.format(ecog.getGenertedDate())));
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward saveOpFollowUpNote(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
 			String message	 =	"failure";
			String patientId = "";
			String tatId = "";
			String episodeId = "";
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			TurnAroundConsTbl tat		= null;
			Long opFollowUpNoteId 		= 0l;
			if(request.getParameter("opFollowUpNoteId")!=null && !request.getParameter("opFollowUpNoteId").equals("")){
				opFollowUpNoteId = Long.parseLong(request.getParameter("opFollowUpNoteId"));
			}
			if(opFollowUpNoteId!=null && opFollowUpNoteId>0l){
				//Update scenerio
				
				
				OpFollowupNoteTbl followUp = (OpFollowupNoteTbl) form;
				
				Integer treatmentHistoryLen	 =0;
				if(request.getParameter("treatmentHistoryLen")!=null && !request.getParameter("treatmentHistoryLen").equals("")){
				treatmentHistoryLen	=	Integer.parseInt(request.getParameter("treatmentHistoryLen"));
				
				for(int i=1;i<=treatmentHistoryLen;i++){
					TreatmentHistoryTbl treatHis = null;
					if(request.getParameter("treatmentHistoryId"+i)!=null && !request.getParameter("treatmentHistoryId"+i).equals("")){
						treatHis = (TreatmentHistoryTbl) util.getObjectWithTwoConditions("TreatmentHistoryTbl", "treatmentHistoryId", request.getParameter("treatmentHistoryId"+i), "", "");
					}
					if(treatHis==null){
						treatHis=new TreatmentHistoryTbl();
					}
					
					if(request.getParameter("opFollowUpNoteId")!=null && !request.getParameter("opFollowUpNoteId").equals("")){
						followUp.setOpFollowupNoteId(Integer.parseInt(request.getParameter("opFollowUpNoteId")));
						
						treatHis.setOpFollowupNoteTbl(followUp);
					}
					  if(request.getParameter("drugName"+i)!=null && !request.getParameter("drugName"+i).equals("")){
						  treatHis.setDrug(request.getParameter("drugName"+i));
						}
					  if(request.getParameter("freQuency"+i)!=null && !request.getParameter("freQuency"+i).equals("")){
						treatHis.setFrequency(request.getParameter("freQuency"+i));
						}
					  if(request.getParameter("lastDoseTaken"+i)!=null && !request.getParameter("lastDoseTaken"+i).equals("")){
						treatHis.setLastDoseTaken(request.getParameter("lastDoseTaken"+i));
						}
					  util.update(treatHis);
				 }
				}
				
				Integer referralConsultantLen	 =0;
				if(request.getParameter("referralConsultantLen")!=null && !request.getParameter("referralConsultantLen").equals("")){
					referralConsultantLen	=	Integer.parseInt(request.getParameter("referralConsultantLen"));
				for(int i=1;i<=referralConsultantLen;i++){
					ReferralConsultantsTbl referral 	= null;
					if(request.getParameter("referralConsultantsId"+i)!=null && !request.getParameter("referralConsultantsId"+i).equals("")){
						referral = (ReferralConsultantsTbl) util.getObjectWithTwoConditions("ReferralConsultantsTbl", "referralConsultantsId", request.getParameter("referralConsultantsId"+i), "", "");
					}
					if(referral==null){
						referral=new ReferralConsultantsTbl();
					}
					
					if(request.getParameter("opFollowUpNoteId")!=null && !request.getParameter("opFollowUpNoteId").equals("")){
						followUp.setOpFollowupNoteId(Integer.parseInt(request.getParameter("opFollowUpNoteId")));
						referral.setOpFollowupNoteTbl(followUp);
					}
					
					  if(request.getParameter("DrName"+i)!=null && !request.getParameter("DrName"+i).equals("")){
						  referral.setDrName(request.getParameter("DrName"+i));
						}
					 
			              if(request.getParameter("InformedTime"+i)!=null && !request.getParameter("InformedTime"+i).equals("")){
                              
                              String tim[]=request.getParameter("InformedTime"+i).split(":");
                              Calendar cal = Calendar.getInstance();
                              cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
                              cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
                              cal.set(Calendar.SECOND,0);
                              cal.set(Calendar.MILLISECOND,0);
                              referral.setInformedTime(cal.getTime());
                              
			              	}
			              	if(request.getParameter("ReviewedTime"+i)!=null && !request.getParameter("ReviewedTime"+i).equals("")){
			                              
			                              String tim[]=request.getParameter("ReviewedTime"+i).split(":");
			                              Calendar cal = Calendar.getInstance();
			                              cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
			                              cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
			                              cal.set(Calendar.SECOND,0);
			                              cal.set(Calendar.MILLISECOND,0);
			                              referral.setReviewedTime(cal.getTime());
			                              
			                      }  
			              
			           
					  if(request.getParameter("Department"+i)!=null && !request.getParameter("Department"+i).equals("")){
						  referral.setDepartment(request.getParameter("Department"+i));
						}
					  if(request.getParameter("AdviseGiven"+i)!=null && !request.getParameter("AdviseGiven"+i).equals("")){
						  referral.setAdviseGiven(request.getParameter("AdviseGiven"+i));
						}
					  util.update(referral);
				 }
				}
				if(request.getParameter("opFollowUpNoteId")!=null && !request.getParameter("opFollowUpNoteId").equals("")){
					followUp.setOpFollowupNoteId(Integer.parseInt(request.getParameter("opFollowUpNoteId")));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				followUp.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				followUp.setEpisodeDetailsTbl(episode);
				if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equals("")){
					tatId = request.getParameter("tatId");
					tat = new TurnAroundConsTbl();
					tat.setTatId(Integer.parseInt(tatId));
				}
				followUp.setTurnAroundConsTbl(tat);
				if(request.getParameter("date1")!=null && !request.getParameter("date1").equals("")){
					followUp.setFollowUpDate(sdf.parse(request.getParameter("date1")));
				}
				
				if(request.getParameter("followupAdvice")!=null && !request.getParameter("followupAdvice").equals("")){
					followUp.setFollowUpAdvice(request.getParameter("followupAdvice"));
				}
				
				
	if(request.getParameter("shiftingTimeSet")!=null && !request.getParameter("shiftingTimeSet").equals("")){
                    
                    String tim[]=request.getParameter("shiftingTimeSet").split(":");
                    Calendar cal = Calendar.getInstance();
                    cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
                    cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
                    cal.set(Calendar.SECOND,0);
                    cal.set(Calendar.MILLISECOND,0);
                    followUp.setShiftingTime(cal.getTime());
                    
            } 
				if(request.getParameter("yes1")!=null &&  request.getParameter("yes1").equalsIgnoreCase("Yes")) {
					followUp.setSmoking("1");
				}else if(request.getParameter("yes1")!=null &&  request.getParameter("yes1").equalsIgnoreCase("No")){
					followUp.setSmoking("0");
				}
				if(request.getParameter("yes2")!=null && request.getParameter("yes2").equalsIgnoreCase("Yes")) {
					followUp.setAlcohol("1");
				}else if(request.getParameter("yes2")!=null &&  request.getParameter("yes2").equalsIgnoreCase("No")){
					followUp.setAlcohol("0");
				}
				if(request.getParameter("yes3")!=null &&  request.getParameter("yes3").equalsIgnoreCase("Yes")) {
					followUp.setApetite("1");
				}else if(request.getParameter("yes3")!=null &&  request.getParameter("yes3").equalsIgnoreCase("No")){
					followUp.setApetite("0");
				}
				if(request.getParameter("yes4")!=null && request.getParameter("yes4").equalsIgnoreCase("Yes")) {
					followUp.setSleep("1");
				}else if(request.getParameter("yes4")!=null &&  request.getParameter("yes4").equalsIgnoreCase("No")){
					followUp.setSleep("0");
				}
				if(request.getParameter("yes5")!=null && request.getParameter("yes5").equalsIgnoreCase("Yes")) {
					followUp.setBowelBladder("1");
				}else if(request.getParameter("yes5")!=null &&  request.getParameter("yes5").equalsIgnoreCase("No")){
					followUp.setBowelBladder("0");
				}
				
				
				if(request.getParameter("pAllor")!=null &&  request.getParameter("pAllor").equalsIgnoreCase("Yes")) {
					followUp.setPallor("1");
				}else if(request.getParameter("pAllor")!=null &&  request.getParameter("pAllor").equalsIgnoreCase("No")){
					followUp.setPallor("0");
				}
				if(request.getParameter("iCterus")!=null && request.getParameter("iCterus").equalsIgnoreCase("Yes")) {
					followUp.setIcterus("1");
				}else if(request.getParameter("iCterus")!=null &&  request.getParameter("iCterus").equalsIgnoreCase("No")){
					followUp.setIcterus("0");
				}
				if(request.getParameter("cYanosis")!=null &&  request.getParameter("cYanosis").equalsIgnoreCase("Yes")) {
					followUp.setCyanosis("1");
				}else if(request.getParameter("cYanosis")!=null &&  request.getParameter("cYanosis").equalsIgnoreCase("No")){
					followUp.setCyanosis("0");
				}
				if(request.getParameter("cLubbing")!=null && request.getParameter("cLubbing").equalsIgnoreCase("Yes")) {
					followUp.setClubbing("1");
				}else if(request.getParameter("cLubbing")!=null &&  request.getParameter("cLubbing").equalsIgnoreCase("No")){
					followUp.setClubbing("0");
				}
				if(request.getParameter("lympHadenoPathy")!=null && request.getParameter("lympHadenoPathy").equalsIgnoreCase("Yes")) {
					followUp.setLympHadenopathy("1");
				}else if(request.getParameter("lympHadenoPathy")!=null &&  request.getParameter("lympHadenoPathy").equalsIgnoreCase("No")){
					followUp.setLympHadenopathy("0");
				}
				if(request.getParameter("eDema")!=null && request.getParameter("eDema").equalsIgnoreCase("Yes")) {
					followUp.setEdema("1");
				}else if(request.getParameter("eDema")!=null &&  request.getParameter("eDema").equalsIgnoreCase("No")){
					followUp.setEdema("0");
				}
				if(request.getParameter("pr1")!=null && !request.getParameter("pr1").equals("")){
					followUp.setPastMedicaHistory(request.getParameter("pr1"));
					
				}
				if(request.getParameter("pr111")!=null && !request.getParameter("pr111").equals("")){
					followUp.setPastSurgicalHistory(request.getParameter("pr111"));
					
				}
				if(request.getParameter("pd11")!=null && !request.getParameter("pd11").equals("")){
					followUp.setProvisionalDiagnosis(request.getParameter("pd11"));
					
				}if(request.getParameter("pd1111")!=null && !request.getParameter("pd1111").equals("")){
					followUp.setSurgicalIntervention(request.getParameter("pd1111"));
					
				}
				
				EpisodeDetailsTbl edt = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0l);
				if(edt!=null){
					if(edt.getMasterDepartmentTbl()!=null && edt.getMasterDepartmentTbl().getDeptId()!=null){
					}
					if(edt.getMsUnitTbl()!=null && edt.getMsUnitTbl().getUnitId()!=null){
					}
				}
				
				//Rahiman added code end here 
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					followUp.setSignOff("1");
				}else{
					followUp.setSignOff("0");
				}
				
				followUp.setGeneratedBy(genBy);
				followUp.setGeneratedDate(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(followUp);
				if(updateFlag){
					message = "OP Follow Up Note Recorded successfully";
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
			}else{
				//Rahiman start here
				OpFollowupNoteTbl followUp = (OpFollowupNoteTbl) form;
				Integer treatmentHistoryLen	 =0;
				
				Integer referralConsultantLen	 =0;
				
				//Saving scenerio
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				followUp.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				EpisodeDetailsTbl edt = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0l);
				if(edt!=null){
					if(edt.getMasterDepartmentTbl()!=null && edt.getMasterDepartmentTbl().getDeptId()!=null){
					}
					if(edt.getMsUnitTbl()!=null && edt.getMsUnitTbl().getUnitId()!=null){
					}
				}
				followUp.setEpisodeDetailsTbl(episode);
				if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equals("")){
					tatId = request.getParameter("tatId");
					tat = new TurnAroundConsTbl();
					tat.setTatId(Integer.parseInt(tatId));
				}
				followUp.setTurnAroundConsTbl(tat);
				if(request.getParameter("date1")!=null && !request.getParameter("date1").equals("")){
					followUp.setFollowUpDate(sdf.parse(request.getParameter("date1")));
				}
				
			 	if(request.getParameter("shiftingTimeSet")!=null && !request.getParameter("shiftingTimeSet").equals("")){
                    
                    String tim[]=request.getParameter("shiftingTimeSet").split(":");
                    Calendar cal = Calendar.getInstance();
                    cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
                    cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
                    cal.set(Calendar.SECOND,0);
                    cal.set(Calendar.MILLISECOND,0);
                    followUp.setShiftingTime(cal.getTime());
                    
            } 
			 	if(request.getParameter("followupAdvice")!=null && !request.getParameter("followupAdvice").equals("")){
					followUp.setFollowUpAdvice(request.getParameter("followupAdvice"));
				}
			 	if(request.getParameter("yes1")!=null &&  request.getParameter("yes1").equalsIgnoreCase("Yes")) {
					followUp.setSmoking("1");
				}else if(request.getParameter("yes1")!=null &&  request.getParameter("yes1").equalsIgnoreCase("No")){
					followUp.setSmoking("0");
				}
				if(request.getParameter("yes2")!=null && request.getParameter("yes2").equalsIgnoreCase("Yes")) {
					followUp.setAlcohol("1");
				}else if(request.getParameter("yes2")!=null &&  request.getParameter("yes2").equalsIgnoreCase("No")){
					followUp.setAlcohol("0");
				}
				if(request.getParameter("yes3")!=null &&  request.getParameter("yes3").equalsIgnoreCase("Yes")) {
					followUp.setApetite("1");
				}else if(request.getParameter("yes3")!=null &&  request.getParameter("yes3").equalsIgnoreCase("No")){
					followUp.setApetite("0");
				}
				if(request.getParameter("yes4")!=null && request.getParameter("yes4").equalsIgnoreCase("Yes")) {
					followUp.setSleep("1");
				}else if(request.getParameter("yes4")!=null &&  request.getParameter("yes4").equalsIgnoreCase("No")){
					followUp.setSleep("0");
				}
				if(request.getParameter("yes5")!=null && request.getParameter("yes5").equalsIgnoreCase("Yes")) {
					followUp.setBowelBladder("1");
				}else if(request.getParameter("yes5")!=null &&  request.getParameter("yes5").equalsIgnoreCase("No")){
					followUp.setBowelBladder("0");
				}
				
				if(request.getParameter("pAllor")!=null &&  request.getParameter("pAllor").equalsIgnoreCase("Yes")) {
					followUp.setPallor("1");
				}else if(request.getParameter("pAllor")!=null &&  request.getParameter("pAllor").equalsIgnoreCase("No")){
					followUp.setPallor("0");
				}
				if(request.getParameter("iCterus")!=null && request.getParameter("iCterus").equalsIgnoreCase("Yes")) {
					followUp.setIcterus("1");
				}else if(request.getParameter("iCterus")!=null &&  request.getParameter("iCterus").equalsIgnoreCase("No")){
					followUp.setIcterus("0");
				}
				if(request.getParameter("cYanosis")!=null &&  request.getParameter("cYanosis").equalsIgnoreCase("Yes")) {
					followUp.setCyanosis("1");
				}else if(request.getParameter("cYanosis")!=null &&  request.getParameter("cYanosis").equalsIgnoreCase("No")){
					followUp.setCyanosis("0");
				}
				if(request.getParameter("cLubbing")!=null && request.getParameter("cLubbing").equalsIgnoreCase("Yes")) {
					followUp.setClubbing("1");
				}else if(request.getParameter("cLubbing")!=null &&  request.getParameter("cLubbing").equalsIgnoreCase("No")){
					followUp.setClubbing("0");
				}
				if(request.getParameter("lympHadenoPathy")!=null && request.getParameter("lympHadenoPathy").equalsIgnoreCase("Yes")) {
					followUp.setLympHadenopathy("1");
				}else if(request.getParameter("lympHadenoPathy")!=null &&  request.getParameter("lympHadenoPathy").equalsIgnoreCase("No")){
					followUp.setLympHadenopathy("0");
				}
				if(request.getParameter("eDema")!=null && request.getParameter("eDema").equalsIgnoreCase("Yes")) {
					followUp.setEdema("1");
				}else if(request.getParameter("eDema")!=null &&  request.getParameter("eDema").equalsIgnoreCase("No")){
					followUp.setEdema("0");
				}
				if(request.getParameter("pr1")!=null && !request.getParameter("pr1").equals("")){
					followUp.setPastMedicaHistory(request.getParameter("pr1"));
					
				}
				if(request.getParameter("pr111")!=null && !request.getParameter("pr111").equals("")){
					followUp.setPastSurgicalHistory(request.getParameter("pr111"));
					
				}
				if(request.getParameter("pd11")!=null && !request.getParameter("pd11").equals("")){
					followUp.setProvisionalDiagnosis(request.getParameter("pd11"));
					
				}if(request.getParameter("pd1111")!=null && !request.getParameter("pd1111").equals("")){
					followUp.setSurgicalIntervention(request.getParameter("pd1111"));
					
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					followUp.setSignOff("1");
				}else{
					followUp.setSignOff("0");
				}
				
				followUp.setGeneratedBy(genBy);
				followUp.setGeneratedDate(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					Integer followUpId = dao.getOpFollowUpNoteId(request.getParameter("patientId"),request.getParameter("episodeId"),tatId);
					if(followUpId!=null && followUpId>0){
						message = "OP Follow Up Note saved already by another person";
					}else{
						saveFlag = util.save(followUp);
						if(saveFlag){
							message = "OP Follow Up Note Recorded successfully";
						}
					}
				}
			
				//Rahiman start here here
				if(request.getParameter("treatmentHistoryLen")!=null && !request.getParameter("treatmentHistoryLen").equals("")){
					treatmentHistoryLen	=	Integer.parseInt(request.getParameter("treatmentHistoryLen"));
					
					for(int i=1;i<=treatmentHistoryLen;i++){
						TreatmentHistoryTbl treatHis = null;
						if(request.getParameter("treatmentHistoryId"+i)!=null && !request.getParameter("treatmentHistoryId"+i).equals("")){
							treatHis = (TreatmentHistoryTbl) util.getObjectWithTwoConditions("TreatmentHistoryTbl", "treatmentHistoryId", request.getParameter("treatmentHistoryId"+i), "", "");
						}
						if(treatHis==null){
							treatHis=new TreatmentHistoryTbl();
						}
						
						if(followUp!=null && followUp.getOpFollowupNoteId()!=null){
							followUp.setOpFollowupNoteId(followUp.getOpFollowupNoteId());
							treatHis.setOpFollowupNoteTbl(followUp);
						}
						  if(request.getParameter("drugName"+i)!=null && !request.getParameter("drugName"+i).equals("")){
							  treatHis.setDrug(request.getParameter("drugName"+i));
							}
						  if(request.getParameter("freQuency"+i)!=null && !request.getParameter("freQuency"+i).equals("")){
							treatHis.setFrequency(request.getParameter("freQuency"+i));
							}
						  if(request.getParameter("lastDoseTaken"+i)!=null && !request.getParameter("lastDoseTaken"+i).equals("")){
							treatHis.setLastDoseTaken(request.getParameter("lastDoseTaken"+i));
							}
						  util.save(treatHis);
					 }
					}
				if(request.getParameter("referralConsultantLen")!=null && !request.getParameter("referralConsultantLen").equals("")){
					referralConsultantLen	=	Integer.parseInt(request.getParameter("referralConsultantLen"));
				for(int i=1;i<=referralConsultantLen;i++){
					ReferralConsultantsTbl referral 	= null;
					if(request.getParameter("referralConsultantsId"+i)!=null && !request.getParameter("referralConsultantsId"+i).equals("")){
						referral = (ReferralConsultantsTbl) util.getObjectWithTwoConditions("ReferralConsultantsTbl", "referralConsultantsId", request.getParameter("referralConsultantsId"+i), "", "");
					}
					if(referral==null){
						referral=new ReferralConsultantsTbl();
					}
					
					if(followUp!=null && followUp.getOpFollowupNoteId()!=null){
						followUp.setOpFollowupNoteId(followUp.getOpFollowupNoteId());
						referral.setOpFollowupNoteTbl(followUp);
					}
					  if(request.getParameter("DrName"+i)!=null && !request.getParameter("DrName"+i).equals("")){
						  referral.setDrName(request.getParameter("DrName"+i));
						}
			              if(request.getParameter("InformedTime"+i)!=null && !request.getParameter("InformedTime"+i).equals("")){
                              
                              String tim[]=request.getParameter("InformedTime"+i).split(":");
                              Calendar cal = Calendar.getInstance();
                              cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
                              cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
                              cal.set(Calendar.SECOND,0);
                              cal.set(Calendar.MILLISECOND,0);
                              referral.setInformedTime(cal.getTime());
			              	}
			              	if(request.getParameter("ReviewedTime"+i)!=null && !request.getParameter("ReviewedTime"+i).equals("")){
			                              
			                              String tim[]=request.getParameter("ReviewedTime"+i).split(":");
			                              Calendar cal = Calendar.getInstance();
			                              cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
			                              cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
			                              cal.set(Calendar.SECOND,0);
			                              cal.set(Calendar.MILLISECOND,0);
			                              referral.setReviewedTime(cal.getTime());
			                      }  
			              
					  if(request.getParameter("Department"+i)!=null && !request.getParameter("Department"+i).equals("")){
						  referral.setDepartment(request.getParameter("Department"+i));
						}
					  if(request.getParameter("AdviseGiven"+i)!=null && !request.getParameter("AdviseGiven"+i).equals("")){
						  referral.setAdviseGiven(request.getParameter("AdviseGiven"+i));
						}
					  util.save(referral);
				 }
				}
				//Rahiman end here
				
				
				response.getWriter().print(message);
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward getOpFollowUpNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String episodeId = request.getParameter("episodeId");
			String tatId = request.getParameter("tatId");
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 				= 	new JsonArray();
			OpFollowupNoteTbl  dList = (OpFollowupNoteTbl)util.getObjectWithTwoConditions("OpFollowupNoteTbl", "episodeDetailsTbl.episodeId", episodeId,"turnAroundConsTbl.tatId",tatId);
			JsonObject row = null;
			if(dList!=null){
				row = new JsonObject();
				//PatientId
				if(dList.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",dList.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(dList.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",dList.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				if(dList.getTurnAroundConsTbl()!=null){
					row.addProperty("tatId",dList.getTurnAroundConsTbl().getTatId());
				}else{
					row.addProperty("tatId","");
				}
				//opFollowUpNoteId  Id
				if(dList.getOpFollowupNoteId()!=null){
					row.addProperty("opFollowUpNoteId",dList.getOpFollowupNoteId());
				}else{
					row.addProperty("opFollowUpNoteId","");
				}
				//follow Up date
				if(dList.getFollowUpDate()!=null){
					row.addProperty("followUpDate",sdf.format(dList.getFollowUpDate()));
				}else{
					row.addProperty("followUpDate","");
				}
				if(dList.getPatientsCondition()!=null){
					row.addProperty("patientCondition",dList.getPatientsCondition());
				}else{
					row.addProperty("patientCondition","");
				}
				if(dList.getGeneralExamination()!=null){
					row.addProperty("generalExamination",dList.getGeneralExamination());
				}else{
					row.addProperty("generalExamination","");
				}
				if(dList.getHeadAndNeck()!=null){
					row.addProperty("headAndNeck",dList.getHeadAndNeck());
				}else{
					row.addProperty("headAndNeck","");
				}
				if(dList.getEyes()!=null){
					row.addProperty("eyes",dList.getEyes());
				}else{
					row.addProperty("eyes","");
				}
				if(dList.getEnt()!=null){
					row.addProperty("ent",dList.getEnt());
				}else{
					row.addProperty("ent","");
				}
				if(dList.getLungs()!=null){
					row.addProperty("lungs",dList.getLungs());
				}else{
					row.addProperty("lungs","");
				}
				if(dList.getHeart()!=null){
					row.addProperty("heart",dList.getHeart());
				}else{
					row.addProperty("heart","");
				}
				if(dList.getAbdomen()!=null){
					row.addProperty("abdomen",dList.getAbdomen());
				}else{
					row.addProperty("abdomen","");
				}
				if(dList.getRectal()!=null){
					row.addProperty("rectal",dList.getRectal());
				}else{
					row.addProperty("rectal","");
				}
				if(dList.getPelvis()!=null){
					row.addProperty("pelvis",dList.getPelvis());
				}else{
					row.addProperty("pelvis","");
				}
				if(dList.getExtremities()!=null){
					row.addProperty("extremities",dList.getExtremities());
				}else{
					row.addProperty("extremities","");
				}
				if(dList.getNeurological()!=null){
					row.addProperty("neurological",dList.getNeurological());
				}else{
					row.addProperty("neurological","");
				}
				//Vital Parameters
				if(dList.getTemp()!=null){
					row.addProperty("temp",dList.getTemp());
				}else{
					row.addProperty("temp","");
				}
				if(dList.getPr()!=null){
					row.addProperty("pr",dList.getPr());
				}else{
					row.addProperty("pr","");
				}
				if(dList.getRr()!=null){
					row.addProperty("rr",dList.getRr());
				}else{
					row.addProperty("rr","");
				}
				if(dList.getBp()!=null){
					row.addProperty("bp",dList.getBp());
				}else{
					row.addProperty("bp","");
				}
				if(dList.getWeight()!=null){
					row.addProperty("weight",dList.getWeight());
				}else{
					row.addProperty("weight","");
				}
				if(dList.getHeight()!=null){
					row.addProperty("height",dList.getHeight());
				}else{
					row.addProperty("height","");
				}
				if(dList.getBmi()!=null){
					row.addProperty("bmi",dList.getBmi());
				}else{
					row.addProperty("bmi","");
				}
				if(dList.getSpo2()!=null){
					row.addProperty("spo2",dList.getSpo2());
				}else{
					row.addProperty("spo2","");
				}
				//Plan of Care
				if(dList.getLaboratory()!=null){
					row.addProperty("laboratory",dList.getLaboratory());
				}else{
					row.addProperty("laboratory","");
				}
				if(dList.getRadiology()!=null){
					row.addProperty("radiology",dList.getRadiology());
				}else{
					row.addProperty("radiology","");
				}
				if(dList.getOthers()!=null){
					row.addProperty("others",dList.getOthers());
				}else{
					row.addProperty("others","");
				}
				if(dList.getImpression()!=null){
					row.addProperty("impression",dList.getImpression());
				}else{
					row.addProperty("impression","");
				}
				if(dList.getPrevInvestigations()!=null){
					row.addProperty("prevInvestigations",dList.getPrevInvestigations());
				}else{
					row.addProperty("prevInvestigations","");
				}
				if(dList.getMedications()!=null){
					row.addProperty("medications",dList.getMedications());
				}else{
					row.addProperty("medications","");
				}
				if(dList.getFollowUpAdvice()!=null){
					row.addProperty("followUpAdvice",dList.getFollowUpAdvice());
				}else{
					row.addProperty("followUpAdvice","");
				}
				if(dList.getRemarks()!=null){
					row.addProperty("remarks",dList.getRemarks());
				}else{
					row.addProperty("remarks","");
				}
				// added By anil kumar for op prescription note.
				if(dList.getGrbs()!=null){
					row.addProperty("grbs",dList.getGrbs());
				}else{
					row.addProperty("grbs","");
				}
				if(dList.getSmoking()!=null){
					row.addProperty("smoking",dList.getSmoking());
				}else{
					row.addProperty("smoking","");
				}
				if(dList.getAlcohol()!=null){
					row.addProperty("alcohol",dList.getAlcohol());
				}else{
					row.addProperty("alcohol","");
				}
				if(dList.getApetite()!=null){
					row.addProperty("apetite",dList.getApetite());
				}else{
					row.addProperty("apetite","");
				}
				if(dList.getSleep()!=null){
					row.addProperty("sleep",dList.getSleep());
				}else{
					row.addProperty("sleep","");
				}
				if(dList.getBowelBladder()!=null){
					row.addProperty("bowelBladder",dList.getBowelBladder());
				}else{
					row.addProperty("bowelBladder","");
				}
				if(dList.getPallor()!=null){
					row.addProperty("pallor",dList.getPallor());
				}else{
					row.addProperty("pallor","");
				}
				if(dList.getIcterus()!=null){
					row.addProperty("icterus",dList.getIcterus());
				}else{
					row.addProperty("icterus","");
				}
				if(dList.getCyanosis()!=null){
					row.addProperty("cyanosis",dList.getCyanosis());
				}else{
					row.addProperty("cyanosis","");
				}
				if(dList.getClubbing()!=null){
					row.addProperty("clubbing",dList.getClubbing());
				}else{
					row.addProperty("clubbing","");
				}
				if(dList.getLympHadenopathy()!=null){
					row.addProperty("lympHadenopathy",dList.getLympHadenopathy());
				}else{
					row.addProperty("lympHadenopathy","");
				}
				if(dList.getEdema()!=null){
					row.addProperty("edema",dList.getEdema());
				}else{
					row.addProperty("edema","");
				}
				if(dList.getCVS()!=null){
					row.addProperty("CVS",dList.getCVS());
				}else{
					row.addProperty("CVS","");
				}
				if(dList.getRS()!=null){
					row.addProperty("RS",dList.getRS());
				}else{
					row.addProperty("RS","");
				}
				if(dList.getPA()!=null){
					row.addProperty("PA",dList.getPA());
				}else{
					row.addProperty("PA","");
				}
				if(dList.getCNS()!=null){
					row.addProperty("CNS",dList.getCNS());
				}else{
					row.addProperty("CNS","");
				}
				if(dList.getShiftedTo()!=null){
					row.addProperty("shiftedTo",dList.getShiftedTo());
				}else{
					row.addProperty("shiftedTo","");
				}
				if(dList.getHandOverGivenTo()!=null){
					row.addProperty("handOverGivenTo",dList.getHandOverGivenTo());
				}else{
					row.addProperty("handOverGivenTo","");
				}
				
				if(dList.getShiftingTime()!=null){
					row.addProperty("shiftingTime",(sdf.format(dList.getShiftingTime())));
				}else{
					row.addProperty("shiftingTime","");
				}
				if(dList.getShiftingVitals()!=null){
					row.addProperty("shiftingVitals",dList.getShiftingVitals());
				}else{
					row.addProperty("shiftingVitals","");
				}
				 // end 
				
				if(dList.getSignedBy()!=null){
					row.addProperty("signedBy",dList.getSignedBy());
				}else{
					row.addProperty("signedBy","");
				}
				//SignOff
				if(dList.getSignOff()!=null){
					row.addProperty("signOff",dList.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(dList.getGeneratedBy()!=null){
					row.addProperty("genBy",dList.getGeneratedBy());
				}else{
					row.addProperty("genBy","");
				}
				//genTime
				if(dList.getGeneratedDate()!=null){
					row.addProperty("genDate",sdft.format(dList.getGeneratedDate()));
				}else{
					row.addProperty("genDate","");
				}
				
				if(dList.getPastMedicaHistory()!=null){
					row.addProperty("pr1",dList.getPastMedicaHistory());
				}else{
					row.addProperty("pr1","");
				}
				
				if(dList.getPastSurgicalHistory()!=null){
					row.addProperty("pr111",dList.getPastSurgicalHistory());
				}else{
					row.addProperty("pr111","");
				}
				
				if(dList.getProvisionalDiagnosis()!=null){
					row.addProperty("pd11",dList.getProvisionalDiagnosis());
				}else{
					row.addProperty("pd11","");
				}
				
				if(dList.getSurgicalIntervention()!=null){
					row.addProperty("pd1111",dList.getSurgicalIntervention());
				}else{
					row.addProperty("pd1111","");
				}
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"OpFollowUpNote\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	
	//Added by vijaykumar.t
	public ActionForward saveDischargeSummaryForExcelPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String patientId  =  "";
		String episodeId  =  "";
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") )
		{
			patientId    =  request.getParameter("patientId").toString();
		}
		
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("") )
		{
			episodeId    =  request.getParameter("episodeId").toString();
		}
		
		ExcellCreator creteExcell=new ExcellCreator();
		Workbook wb=creteExcell.DischargeSummaryExcell(patientId,episodeId,request);
		response.setHeader("Content-Disposition", "attachment; filename=Details.xls");
		ServletOutputStream out = response.getOutputStream();
		wb.write(out);
		return mapping.findForward("SUCCESS");
	}
	//Added by varshini for meal note
	public ActionForward saveMealPlanForPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String message	 =	"failure";
			String patientId = "";
			String episodeId = "";
			Integer mealPlanId = 0;
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			mealPlanId = dao.getMealPlanId(request.getParameter("patientId"),request.getParameter("episodeId"));
			if(mealPlanId!=null && mealPlanId!=0){
				//Update scenerio
				MealPlanTbl meal = (MealPlanTbl) form;
				if(request.getParameter("mealPlanId")!=null && !request.getParameter("mealPlanId").equals("")){
					meal.setMealPlanId(Integer.parseInt(request.getParameter("mealPlanId")));
				}else{
					meal.setMealPlanId(mealPlanId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				meal.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				meal.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					meal.setSignOff("1");
				}else{
					meal.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				meal.setGeneratedBy(genBy);
				meal.setGeneratedDate(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(meal);
				if(updateFlag){
					message= "Meal Note Recorded Successfully..";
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
			}else{
				//Saving scenerio
				MealPlanTbl meal = (MealPlanTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				meal.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				meal.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					meal.setSignOff("1");
				}else{
					meal.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				meal.setGeneratedBy(genBy);
				meal.setGeneratedDate(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					mealPlanId = dao.getMealPlanId(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(mealPlanId!=null && mealPlanId>0){
						message = "Meal Note saved already by another person";
					}else{
						saveFlag = util.save(meal);
						if(saveFlag){
							message = "Meal Note Recorded successfully";
						}
					}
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
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//Added by varshini for meal note
    public ActionForward getMealNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String episodeId = request.getParameter("episodeId");
			String patientId = request.getParameter("patientId");
			SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 				= 	new JsonArray();
			MealPlanTbl  mList = (MealPlanTbl)util.getObjectWithTwoConditions("MealPlanTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(mList!=null){
				row = new JsonObject();
				//PatientId
				if(mList.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",mList.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(mList.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",mList.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//Meal plan Id
				if(mList.getMealPlanId() != 0){
					row.addProperty("mealPlanId",mList.getMealPlanId());
				}else{
					row.addProperty("mealPlanId","");
				}
				//Diet Prescription
				if(mList.getDietPresc()!=null && !mList.getDietPresc().equals("")){
					row.addProperty("dietPresc",mList.getDietPresc());
				}else{
					row.addProperty("dietPresc","");
				}
				//Mrng Coffee
				if(mList.getMrngCoffee()!=null && !mList.getMrngCoffee().equals("") ){
					row.addProperty("mrngCoffee",mList.getMrngCoffee());
				}else{
					row.addProperty("mrngCoffee","");
				}
				//Idly
				if(mList.getIdly()!=null && !mList.getIdly().equals("")){
					row.addProperty("idly",mList.getIdly());
				}else{
					row.addProperty("idly","");
				}
				//Upma
				if(mList.getUpma()!=null && !mList.getUpma().equals("")){
					row.addProperty("upma",mList.getUpma());
				}else{
					row.addProperty("upma","");
				}
				//curry
				if(mList.getCurry()!=null && !mList.getCurry().equals("")){
					row.addProperty("curry",mList.getCurry());
				}else{
					row.addProperty("curry","");
				}
				//soup
				if(mList.getSoup()!=null && !mList.getSoup().equals("")){
					row.addProperty("soup",mList.getSoup());
				}else{
					row.addProperty("soup","");
				}
				//biscuits
				if(mList.getBiscuits()!=null && !mList.getBiscuits().equals("")){
					row.addProperty("biscuits",mList.getBiscuits());
				}else{
					row.addProperty("biscuits","");
				}
				//cupRice
				if(mList.getCupRice()!=null && !mList.getCupRice().equals("") ){
					row.addProperty("cupRice",mList.getCupRice());
				}else{
					row.addProperty("cupRice","");
				}
				//ricePhulka
				if(mList.getRicePhulka()!=null && !mList.getRicePhulka().equals("") ){
					row.addProperty("ricePhulka",mList.getRicePhulka());
				}else{
					row.addProperty("ricePhulka","");
				}
				//rice
				if(mList.getRice()!=null && !mList.getRice().equals("") ){
					row.addProperty("rice",mList.getRice());
				}else{
					row.addProperty("rice","");
				}
				//phulka
				if(mList.getPhulka()!=null && !mList.getPhulka().equals("")){
					row.addProperty("phulka",mList.getPhulka());
				}else{
					row.addProperty("phulka","");
				}
				//dal
				if(mList.getDal()!=null && !mList.getDal().equals("")){
					row.addProperty("dal",mList.getDal());
				}else{
					row.addProperty("dal","");
				}
				//vegetables
				if(mList.getVegetables()!=null && !mList.getVegetables().equals("")){
					row.addProperty("vegetables",mList.getVegetables());
				}else{
					row.addProperty("vegetables","");
				}
				//curd
				if(mList.getCurd()!=null && !mList.getCurd().equals("") ){
					row.addProperty("curd",mList.getCurd());
				}else{
					row.addProperty("curd","");
				}
				//salad
				if(mList.getSalad()!=null && !mList.getSalad().equals("") ){
					row.addProperty("salad",mList.getSalad());
				}else{
					row.addProperty("salad","");
				}
				//fruits
				if(mList.getFruits()!=null && !mList.getFruits().equals("") ){
					row.addProperty("fruits",mList.getFruits());
				}else{
					row.addProperty("fruits","");
				}
				//chicken
				if(mList.getChicken()!=null && !mList.getChicken().equals("") ){
					row.addProperty("chicken",mList.getChicken());
				}else{
					row.addProperty("chicken","");
				}
				//egg
				if(mList.getEgg()!=null && !mList.getEgg().equals("")){
					row.addProperty("egg",mList.getEgg());
				}else{
					row.addProperty("egg","");
				}
				//evngCoffee
				if(mList.getEvngCoffee()!=null && !mList.getEvngCoffee().equals("")){
					row.addProperty("evngCoffee",mList.getEvngCoffee());
				}else{
					row.addProperty("evngCoffee","");
				}
				//evngFruit
				if(mList.getEvngFruit()!=null && !mList.getEvngFruit().equals("")){
					row.addProperty("evngFruit",mList.getEvngFruit());
				}else{
					row.addProperty("evngFruit","");
				}
				//sprouts
				if(mList.getCupSprouts()!=null && !mList.getCupSprouts().equals("")){
					row.addProperty("cupSprouts",mList.getCupSprouts());
				}else{
					row.addProperty("cupSprouts","");
				}
				//bedTimeMilk
				if(mList.getBedTimeMilk()!=null && !mList.getBedTimeMilk().equals("")){
					row.addProperty("bedTimeMilk",mList.getBedTimeMilk());
				}else{
					row.addProperty("bedTimeMilk","");
				}
				//note
				if(mList.getNote()!=null && !mList.getNote().equals("")){
					row.addProperty("note",mList.getNote());
				}else{
					row.addProperty("note","");
				}
				//sugar
				if(mList.getSugar()!=null && !mList.getSugar().equals("")){
					row.addProperty("sugar",mList.getSugar());
				}else{
					row.addProperty("sugar","");
				}
				//oil
				if(mList.getOil()!=null && !mList.getOil().equals("")){
					row.addProperty("oil",mList.getOil());
				}else{
					row.addProperty("oil","");
				}
				//fluid
				if(mList.getFluid()!=null && !mList.getFluid().equals("")){
					row.addProperty("fluid",mList.getFluid());
				}else{
					row.addProperty("fluid","");
				}
				//salt
				if(mList.getSalt()!=null && !mList.getSalt().equals("")){
					row.addProperty("salt",mList.getSalt());
				}else{
					row.addProperty("salt","");
				}
				//supplement
				if(mList.getSupplement()!=null && !mList.getSupplement().equals("")){
					row.addProperty("supplement",mList.getSupplement());
				}else{
					row.addProperty("supplement","");
				}
				//SignOff
				if(mList.getSignOff()!=null){
					row.addProperty("signOff",mList.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(mList.getGeneratedBy()!=null && !mList.getGeneratedBy().equals("")){
					row.addProperty("genBy",mList.getGeneratedBy());
				}else{
					row.addProperty("genBy","");
				}
				//genTime
				if(mList.getGeneratedDate()!=null){
					row.addProperty("genDate",sdft.format(mList.getGeneratedDate()));
				}else{
					row.addProperty("genDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"mealPlanNote\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	//Added by varshini for Ryles Tube feed note
	public ActionForward saveRylesTubeForPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				String message	 =	"failure";
				String patientId = "";
				String episodeId = "";
				Integer rylesTubeId = 0;
				PatientDetailsTbl pat 		= null;
				EpisodeDetailsTbl episode 	= null;
				rylesTubeId = dao.getRylesTubeId(request.getParameter("patientId"),request.getParameter("episodeId"));
				if(rylesTubeId!=null && rylesTubeId!=0){
					//Update scenerio
					RylesTubeTbl ryles = (RylesTubeTbl) form;
					if(request.getParameter("rylesTubeId")!=null && !request.getParameter("rylesTubeId").equals("")){
						ryles.setRylesTubeId(Integer.parseInt(request.getParameter("rylesTubeId")));
					}else{
						ryles.setRylesTubeId(rylesTubeId);
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					ryles.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					ryles.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
						ryles.setSignOff("1");
					}else{
						ryles.setSignOff("0");
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					ryles.setGeneratedBy(genBy);
					ryles.setGeneratedDate(new Date(System.currentTimeMillis()));			
					boolean updateFlag = util.update(ryles);
					if(updateFlag){
						message= "Ryles Tube Feed Note Recorded Successfully..";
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
				}else{
					//Saving scenerio
					RylesTubeTbl ryles = (RylesTubeTbl) form;
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					ryles.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					ryles.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
						ryles.setSignOff("1");
					}else{
						ryles.setSignOff("0");
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					ryles.setGeneratedBy(genBy);
					ryles.setGeneratedDate(new Date(System.currentTimeMillis()));
					boolean saveFlag = false;
					synchronized (this) {
						rylesTubeId = dao.getRylesTubeId(request.getParameter("patientId"),request.getParameter("episodeId"));
						if(rylesTubeId!=null && rylesTubeId>0){
							message = "Ryles Tube feed Note saved already by another person";
						}else{
							saveFlag = util.save(ryles);
							if(saveFlag){
								message = "Ryles Tube feed Note Recorded successfully";
							}
						}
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
				}
			}catch(Exception e){
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
	}
	//added by varshini for ryles tube
	public ActionForward getRylesTubeNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String episodeId = request.getParameter("episodeId");
			String patientId = request.getParameter("patientId");
			SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 				= 	new JsonArray();
			RylesTubeTbl  rlist = (RylesTubeTbl)util.getObjectWithTwoConditions("RylesTubeTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(rlist!=null){
				row = new JsonObject();
				//PatientId
				if(rlist.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",rlist.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(rlist.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",rlist.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//ryles tube Id
				if(rlist.getRylesTubeId() != 0){
					row.addProperty("rylesTubeId",rlist.getRylesTubeId());
				}else{
					row.addProperty("rylesTubeId","");
				}
				//SixAmFeeds
				if(rlist.getSixAmFeeds()!=null && !rlist.getSixAmFeeds().equals("")){
					row.addProperty("sixamFeeds",rlist.getSixAmFeeds());
				}else{
					row.addProperty("sixamFeeds","");
				}
				//SixAmEnergy
				if(rlist.getSixAmEnergy()!=null && !rlist.getSixAmEnergy().equals("") ){
					row.addProperty("sixamEnergy",rlist.getSixAmEnergy());
				}else{
					row.addProperty("sixamEnergy","");
				}
				//SixAmProtein
				if(rlist.getSixAmProtein()!=null && !rlist.getSixAmProtein().equals("")){
					row.addProperty("sixamProtein",rlist.getSixAmProtein());
				}else{
					row.addProperty("sixamProtein","");
				}
				//EightAmFeeds
				if(rlist.getEightAmFeeds()!=null && !rlist.getEightAmFeeds().equals("")){
					row.addProperty("eightamFeeds",rlist.getEightAmFeeds());
				}else{
					row.addProperty("eightamFeeds","");
				}
				//EightAmEnergy
				if(rlist.getEightAmEnergy()!=null && !rlist.getEightAmEnergy().equals("")){
					row.addProperty("eightamEnergy",rlist.getEightAmEnergy());
				}else{
					row.addProperty("eightamEnergy","");
				}
				//EightAmProtein
				if(rlist.getEightAmProtein()!=null && !rlist.getEightAmProtein().equals("")){
					row.addProperty("eightamProtein",rlist.getEightAmProtein());
				}else{
					row.addProperty("eightamProtein","");
				}
				//TenAmFeeds
				if(rlist.getTenAmFeeds()!=null && !rlist.getTenAmFeeds().equals("")){
					row.addProperty("tenamFeeds",rlist.getTenAmFeeds());
				}else{
					row.addProperty("tenamFeeds","");
				}
				//TenAmEnergy
				if(rlist.getTenAmEnergy()!=null && !rlist.getTenAmEnergy().equals("") ){
					row.addProperty("tenamEnergy",rlist.getTenAmEnergy());
				}else{
					row.addProperty("tenamEnergy","");
				}
				//TenAmProtein
				if(rlist.getTenAmProtein()!=null && !rlist.getTenAmProtein().equals("") ){
					row.addProperty("tenamProtein",rlist.getTenAmProtein());
				}else{
					row.addProperty("tenamProtein","");
				}
				//twelvepmFeeds
				if(rlist.getTwelvePmFeeds()!=null && !rlist.getTwelvePmFeeds().equals("") ){
					row.addProperty("twelvepmFeeds",rlist.getTwelvePmFeeds());
				}else{
					row.addProperty("twelvepmFeeds","");
				}
				//TwoPmFeeds
				if(rlist.getTwoPmFeeds()!=null && !rlist.getTwoPmFeeds().equals("")){
					row.addProperty("twopmFeeds",rlist.getTwoPmFeeds());
				}else{
					row.addProperty("twopmFeeds","");
				}
				//TwoPmEnergy
				if(rlist.getTwoPmEnergy()!=null && !rlist.getTwoPmEnergy().equals("")){
					row.addProperty("twopmEnergy",rlist.getTwoPmEnergy());
				}else{
					row.addProperty("twopmEnergy","");
				}
				//TwoPmProtein
				if(rlist.getTwoPmProtein()!=null && !rlist.getTwoPmProtein().equals("")){
					row.addProperty("twopmProtein",rlist.getTwoPmProtein());
				}else{
					row.addProperty("twopmProtein","");
				}
				//FourPmFeeds
				if(rlist.getFourPmFeeds()!=null && !rlist.getFourPmFeeds().equals("") ){
					row.addProperty("fourpmFeeds",rlist.getFourPmFeeds());
				}else{
					row.addProperty("fourpmFeeds","");
				}
				//FourPmEnergy
				if(rlist.getFourPmEnergy()!=null && !rlist.getFourPmEnergy().equals("") ){
					row.addProperty("fourpmEnergy",rlist.getFourPmEnergy());
				}else{
					row.addProperty("fourpmEnergy","");
				}
				//FourPmProtein
				if(rlist.getFourPmProtein()!=null && !rlist.getFourPmProtein().equals("") ){
					row.addProperty("fourpmProtein",rlist.getFourPmProtein());
				}else{
					row.addProperty("fourpmProtein","");
				}
				//SixPmFeeds
				if(rlist.getSixPmFeeds()!=null && !rlist.getSixPmFeeds().equals("") ){
					row.addProperty("sixpmFeeds",rlist.getSixPmFeeds());
				}else{
					row.addProperty("sixpmFeeds","");
				}
				//sixpmEnergy
				if(rlist.getSixPmEnergy()!=null && !rlist.getSixPmEnergy().equals("")){
					row.addProperty("sixpmEnergy",rlist.getSixPmEnergy());
				}else{
					row.addProperty("sixpmEnergy","");
				}
				//SixPmProtein
				if(rlist.getSixPmProtein()!=null && !rlist.getSixPmProtein().equals("")){
					row.addProperty("sixpmProtein",rlist.getSixPmProtein());
				}else{
					row.addProperty("sixpmProtein","");
				}
				//eightpmFeeds
				if(rlist.getEightPmFeeds()!=null && !rlist.getEightPmFeeds().equals("")){
					row.addProperty("eightpmFeeds",rlist.getEightPmFeeds());
				}else{
					row.addProperty("eightpmFeeds","");
				}
				//eightpmEnergy
				if(rlist.getEightPmEnergy()!=null && !rlist.getEightPmEnergy().equals("")){
					row.addProperty("eightpmEnergy",rlist.getEightPmEnergy());
				}else{
					row.addProperty("eightpmEnergy","");
				}
				//EightPmEnergy
				if(rlist.getEightPmEnergy()!=null && !rlist.getEightPmEnergy().equals("")){
					row.addProperty("eightpmEnergy",rlist.getEightPmEnergy());
				}else{
					row.addProperty("eightpmEnergy","");
				}
				//EightPmProtein
				if(rlist.getEightPmProtein()!=null && !rlist.getEightPmProtein().equals("")){
					row.addProperty("eightpmProtein",rlist.getEightPmProtein());
				}else{
					row.addProperty("eightpmProtein","");
				}
				//TenPmFeeds
				if(rlist.getTenPmFeeds()!=null && !rlist.getTenPmFeeds().equals("")){
					row.addProperty("tenpmFeeds",rlist.getTenPmFeeds());
				}else{
					row.addProperty("tenpmFeeds","");
				}
				//TenPmEnergy
				if(rlist.getTenPmEnergy()!=null && !rlist.getTenPmEnergy().equals("")){
					row.addProperty("tenpmEnergy",rlist.getTenPmEnergy());
				}else{
					row.addProperty("tenpmEnergy","");
				}
				//TenPmProtein
				if(rlist.getTenPmProtein()!=null && !rlist.getTenPmProtein().equals("")){
					row.addProperty("tenpmProtein",rlist.getTenPmProtein());
				}else{
					row.addProperty("tenpmProtein","");
				}
				//TwelvePmFeeds
				if(rlist.getTwelvePmFeeds()!=null && !rlist.getTwelvePmFeeds().equals("")){
					row.addProperty("twelvepmFeeds",rlist.getTwelvePmFeeds());
				}else{
					row.addProperty("twelvepmFeeds","");
				}
				//TwelvePmEnergy
				if(rlist.getTwelvePmEnergy()!=null && !rlist.getTwelvePmEnergy().equals("")){
					row.addProperty("twelvepmEnergy",rlist.getTwelvePmEnergy());
				}else{
					row.addProperty("twelvepmEnergy","");
				}
				//TwelvePmProtein
				if(rlist.getTwelvePmProtein()!=null && !rlist.getTwelvePmProtein().equals("")){
					row.addProperty("twelvepmProtein",rlist.getTwelvePmProtein());
				}else{
					row.addProperty("twelvepmProtein","");
				}
				//supplement
				if(rlist.getSupplement()!=null && !rlist.getSupplement().equals("")){
					row.addProperty("supplement",rlist.getSupplement());
				}else{
					row.addProperty("supplement","");
				}
				//toatal energy
				if(rlist.getTotalEnergy()!=null && !rlist.getTotalEnergy().equals("")){
					row.addProperty("totalEnergy",rlist.getTotalEnergy());
				}else{
					row.addProperty("totalEnergy","");
				}
				//total protein
				if(rlist.getTotalProtein()!=null && !rlist.getTotalProtein().equals("")){
					row.addProperty("totalProtein",rlist.getTotalProtein());
				}else{
					row.addProperty("totalProtein","");
				}
				//SignOff
				if(rlist.getSignOff()!=null){
					row.addProperty("signOff",rlist.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(rlist.getGeneratedBy()!=null && !rlist.getGeneratedBy().equals("")){
					row.addProperty("genBy",rlist.getGeneratedBy());
				}else{
					row.addProperty("genBy","");
				}
				//genTime
				if(rlist.getGeneratedDate()!=null){
					row.addProperty("genDate",sdft.format(rlist.getGeneratedDate()));
				}else{
					row.addProperty("genDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"rylesTubeFeedNote\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	//added by varshini for physiotherapy
	public ActionForward savePhysiotherapyForPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer physiotherapyId		= 0;
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			physiotherapyId = dao.getPhysiotherapyId(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(physiotherapyId!=null && physiotherapyId!=0){
				//Update scenerio
				
				PhysiotherapyTbl physio = (PhysiotherapyTbl) form;
				if(request.getParameter("physioId")!=null && !request.getParameter("physioId").equals("")){
					physio.setPhysioId(Integer.parseInt(request.getParameter("physioId")));
				}else{
					physio.setPhysioId(physiotherapyId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				physio.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				physio.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					physio.setSignOff("1");
				}else{
					physio.setSignOff("0");
				}
				if(request.getParameter("gradeOneCheck")!=null && !request.getParameter("gradeOneCheck").equals("")){
				   physio.setGradeOneCheck("1");
				}else{
					physio.setGradeOneCheck("0");
				}
				if(request.getParameter("gradeTwoCheck")!=null && !request.getParameter("gradeTwoCheck").equals("")){
					   physio.setGradeTwoCheck("1");
				}else{
						physio.setGradeTwoCheck("0");
				}
				if(request.getParameter("gradeThreeCheck")!=null && !request.getParameter("gradeThreeCheck").equals("")){
					   physio.setGradeThreeCheck ("1");
				}else{
						physio.setGradeThreeCheck("0");
				}
				if(request.getParameter("gradeFourCheck")!=null && !request.getParameter("gradeFourCheck").equals("")){
					   physio.setGradeFourCheck("1");
				}else{
						physio.setGradeFourCheck("0");
				}
				if(request.getParameter("gradeFiveCheck")!=null && !request.getParameter("gradeFiveCheck").equals("")){
					   physio.setGradeFiveCheck("1");
				}else{
						physio.setGradeFiveCheck("0");
				}
				if(request.getParameter("gradeSixCheck")!=null && !request.getParameter("gradeSixCheck").equals("")){
					   physio.setGradeSixCheck("1");
				}else{
						physio.setGradeSixCheck("0");
				}
				if(request.getParameter("rankinScaleCheck")!=null && !request.getParameter("rankinScaleCheck").equals("")){
					   physio.setRankinScaleCheck("1");
				}else{
						physio.setRankinScaleCheck("0");
				}
				if(request.getParameter("barthelIndexCheck")!=null && !request.getParameter("barthelIndexCheck").equals("")){
					   physio.setBarthelIndexCheck("1");
				}else{
						physio.setBarthelIndexCheck("0");
				}
				if(request.getParameter("brackmannCheck")!=null && !request.getParameter("brackmannCheck").equals("")){
					   physio.setBrackmannCheck("1");
				}else{
						physio.setBrackmannCheck("0");
				}
				if(request.getParameter("saraGaitCheck")!=null && !request.getParameter("saraGaitCheck").equals("")){
					   physio.setSaraGaitCheck("1");
				}else{
						physio.setSaraGaitCheck("0");
				}
				if(request.getParameter("updrsMoodCheck")!=null && !request.getParameter("updrsMoodCheck").equals("")){
					   physio.setUpdrsMoodCheck("1");
				}else{
						physio.setUpdrsMoodCheck("0");
				}
				if(request.getParameter("nihStrokeCheck")!=null && !request.getParameter("nihStrokeCheck").equals("")){
					   physio.setNihStrokeCheck("1");
				}else{
						physio.setNihStrokeCheck("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				physio.setGeneratedBy(genBy);
				physio.setGeneratedDate(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(physio);
				if(updateFlag){
					message= "Physiotherapy Note Recorded Successfully..";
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
			}else{
				//Saving scenerio
				
				PhysiotherapyTbl physio = (PhysiotherapyTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				physio.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				physio.setEpisodeDetailsTbl(episode);
				if(request.getParameter("gradeOneCheck")!=null && !request.getParameter("gradeOneCheck").equals("")){
				   physio.setGradeOneCheck("1");
				}else{
					physio.setGradeOneCheck("0");
				}
				if(request.getParameter("gradeTwoCheck")!=null && !request.getParameter("gradeTwoCheck").equals("")){
					   physio.setGradeTwoCheck("1");
				}else{
						physio.setGradeTwoCheck("0");
				}
				if(request.getParameter("gradeThreeCheck")!=null && !request.getParameter("gradeThreeCheck").equals("")){
					   physio.setGradeThreeCheck ("1");
				}else{
						physio.setGradeThreeCheck("0");
				}
				if(request.getParameter("gradeFourCheck")!=null && !request.getParameter("gradeFourCheck").equals("")){
					   physio.setGradeFourCheck("1");
				}else{
						physio.setGradeFourCheck("0");
				}
				if(request.getParameter("gradeFiveCheck")!=null && !request.getParameter("gradeFiveCheck").equals("")){
					   physio.setGradeFiveCheck("1");
				}else{
						physio.setGradeFiveCheck("0");
				}
				if(request.getParameter("gradeSixCheck")!=null && !request.getParameter("gradeSixCheck").equals("")){
					   physio.setGradeSixCheck("1");
				}else{
						physio.setGradeSixCheck("0");
				}
				if(request.getParameter("rankinScaleCheck")!=null && !request.getParameter("rankinScaleCheck").equals("")){
					   physio.setRankinScaleCheck("1");
				}else{
						physio.setRankinScaleCheck("0");
				}
				if(request.getParameter("barthelIndexCheck")!=null && !request.getParameter("barthelIndexCheck").equals("")){
					   physio.setBarthelIndexCheck("1");
				}else{
						physio.setBarthelIndexCheck("0");
				}
				if(request.getParameter("brackmannCheck")!=null && !request.getParameter("brackmannCheck").equals("")){
					   physio.setBrackmannCheck("1");
				}else{
						physio.setBrackmannCheck("0");
				}
				if(request.getParameter("saraGaitCheck")!=null && !request.getParameter("saraGaitCheck").equals("")){
					   physio.setSaraGaitCheck("1");
				}else{
						physio.setSaraGaitCheck("0");
				}
				if(request.getParameter("updrsMoodCheck")!=null && !request.getParameter("updrsMoodCheck").equals("")){
					   physio.setUpdrsMoodCheck("1");
				}else{
						physio.setUpdrsMoodCheck("0");
				}
				if(request.getParameter("nihStrokeCheck")!=null && !request.getParameter("nihStrokeCheck").equals("")){
					   physio.setNihStrokeCheck("1");
				}else{
						physio.setNihStrokeCheck("0");
				}
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
					physio.setSignOff("1");
				}else{
					physio.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				physio.setGeneratedBy(genBy);
				physio.setGeneratedDate(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					physiotherapyId = dao.getPhysiotherapyId(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(physiotherapyId!=null && physiotherapyId>0){
						message = "Physiotherapy Note saved already by another person";
					}else{
						saveFlag = util.save(physio);
						if(saveFlag){
							message = "Physiotherapy Note Recorded successfully";
						}
					}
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
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//added by varshini for physiotherapy
	public ActionForward getPhysiotherapyNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			PhysiotherapyTbl  plist = (PhysiotherapyTbl)util.getObjectWithTwoConditions("PhysiotherapyTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(plist!=null){
				row = new JsonObject();
				//PatientId
				if(plist.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",plist.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(plist.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",plist.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//physioId
				if(plist.getPhysioId() != 0){
					row.addProperty("physioId",plist.getPhysioId());
				}else{
					row.addProperty("physioId","");
				}
				//rankinScaleDrop
				if(plist.getRankinScaleDrop()!=null && !plist.getRankinScaleDrop().equals("")){
					row.addProperty("rankinScaleDrop",plist.getRankinScaleDrop());
				}else{
					row.addProperty("rankinScaleDrop","");
				}
				//feeding
				if(plist.getFeeding()!=null && !plist.getFeeding().equals("") ){
					row.addProperty("feeding",plist.getFeeding());
				}else{
					row.addProperty("feeding","");
				}
				//bathing
				if(plist.getBathing()!=null && !plist.getBathing().equals("")){
					row.addProperty("bathing",plist.getBathing());
				}else{
					row.addProperty("bathing","");
				}
				//grooming
				if(plist.getGrooming()!=null && !plist.getGrooming().equals("")){
					row.addProperty("grooming",plist.getGrooming());
				}else{
					row.addProperty("grooming","");
				}
				//dressing
				if(plist.getDressing()!=null && !plist.getDressing().equals("")){
					row.addProperty("dressing",plist.getDressing());
				}else{
					row.addProperty("dressing","");
				}
				//bowels
				if(plist.getBowels()!=null && !plist.getBowels().equals("")){
					row.addProperty("bowels",plist.getBowels());
				}else{
					row.addProperty("bowels","");
				}
				//bladder
				if(plist.getBladder()!=null && !plist.getBladder().equals("")){
					row.addProperty("bladder",plist.getBladder());
				}else{
					row.addProperty("bladder","");
				}
				//toiletUse
				if(plist.getToiletUse()!=null && !plist.getToiletUse().equals("") ){
					row.addProperty("toiletUse",plist.getToiletUse());
				}else{
					row.addProperty("toiletUse","");
				}
				//transfers
				if(plist.getTransfers()!=null && !plist.getTransfers().equals("") ){
					row.addProperty("transfers",plist.getTransfers());
				}else{
					row.addProperty("transfers","");
				}
				//mobility
				if(plist.getMobility()!=null && !plist.getMobility().equals("") ){
					row.addProperty("mobility",plist.getMobility());
				}else{
					row.addProperty("mobility","");
				}
				//stairs
				if(plist.getStairs()!=null && !plist.getStairs().equals("")){
					row.addProperty("stairs",plist.getStairs());
				}else{
					row.addProperty("stairs","");
				}
				//consciousness
				if(plist.getConsciousness()!=null && !plist.getConsciousness().equals("")){
					row.addProperty("consciousness",plist.getConsciousness());
				}else{
					row.addProperty("consciousness","");
				}
				//patientAge
				if(plist.getPatientAge()!=null && !plist.getPatientAge().equals("")){
					row.addProperty("patientAge",plist.getPatientAge());
				}else{
					row.addProperty("patientAge","");
				}
				//patientEyes
				if(plist.getPatientEyes()!=null && !plist.getPatientEyes().equals("") ){
					row.addProperty("patientEyes",plist.getPatientEyes());
				}else{
					row.addProperty("patientEyes","");
				}
				//gaze
				if(plist.getGaze()!=null && !plist.getGaze().equals("") ){
					row.addProperty("gaze",plist.getGaze());
				}else{
					row.addProperty("gaze","");
				}
				//visualField
				if(plist.getVisualField()!=null && !plist.getVisualField().equals("") ){
					row.addProperty("visualField",plist.getVisualField());
				}else{
					row.addProperty("visualField","");
				}
				//facialParesis
				if(plist.getFacialParesis()!=null && !plist.getFacialParesis().equals("") ){
					row.addProperty("facialParesis",plist.getFacialParesis());
				}else{
					row.addProperty("facialParesis","");
				}
				//rightArm
				if(plist.getRightArm()!=null && !plist.getRightArm().equals("")){
					row.addProperty("rightArm",plist.getRightArm());
				}else{
					row.addProperty("rightArm","");
				}
				//lefttArm
				if(plist.getLefttArm()!=null && !plist.getLefttArm().equals("")){
					row.addProperty("lefttArm",plist.getLefttArm());
				}else{
					row.addProperty("lefttArm","");
				}
				//rightLeg
				if(plist.getRightLeg()!=null && !plist.getRightLeg().equals("")){
					row.addProperty("rightLeg",plist.getRightLeg());
				}else{
					row.addProperty("rightLeg","");
				}
				//leftLeg
				if(plist.getLeftLeg()!=null && !plist.getLeftLeg().equals("")){
					row.addProperty("leftLeg",plist.getLeftLeg());
				}else{
					row.addProperty("leftLeg","");
				}
				//limbAtaxia
				if(plist.getLimbAtaxia()!=null && !plist.getLimbAtaxia().equals("")){
					row.addProperty("limbAtaxia",plist.getLimbAtaxia());
				}else{
					row.addProperty("limbAtaxia","");
				}
				//pinprick
				if(plist.getPinprick()!=null && !plist.getPinprick().equals("")){
					row.addProperty("pinprick",plist.getPinprick());
				}else{
					row.addProperty("pinprick","");
				}
				//language
				if(plist.getLanguage()!=null && !plist.getLanguage().equals("")){
					row.addProperty("language",plist.getLanguage());
				}else{
					row.addProperty("language","");
				}
				//dysarthria
				if(plist.getDysarthria()!=null && !plist.getDysarthria().equals("")){
					row.addProperty("dysarthria",plist.getDysarthria());
				}else{
					row.addProperty("dysarthria","");
				}
				//inattention
				if(plist.getInattention()!=null && !plist.getInattention().equals("")){
					row.addProperty("inattention",plist.getInattention());
				}else{
					row.addProperty("inattention","");
				}
				//impairment
				if(plist.getImpairment()!=null && !plist.getImpairment().equals("")){
					row.addProperty("impairment",plist.getImpairment());
				}else{
					row.addProperty("impairment","");
				}
				//disorder
				if(plist.getDisorder()!=null && !plist.getDisorder().equals("")){
					row.addProperty("disorder",plist.getDisorder());
				}else{
					row.addProperty("disorder","");
				}
				//depression
				if(plist.getDepression()!=null && !plist.getDepression().equals("")){
					row.addProperty("depression",plist.getDepression());
				}else{
					row.addProperty("depression","");
				}
				//motivation
				if(plist.getMotivation()!=null && !plist.getMotivation().equals("")){
					row.addProperty("motivation",plist.getMotivation());
				}else{
					row.addProperty("motivation","");
				}
				//speech
				if(plist.getSpeech()!=null && !plist.getSpeech().equals("")){
					row.addProperty("speech",plist.getSpeech());
				}else{
					row.addProperty("speech","");
				}
				//salivation
				if(plist.getSalivation()!=null && !plist.getSalivation().equals("")){
					row.addProperty("salivation",plist.getSalivation());
				}else{
					row.addProperty("salivation","");
				}
				//swallowing
				if(plist.getSwallowing()!=null && !plist.getSwallowing().equals("")){
					row.addProperty("swallowing",plist.getSwallowing());
				}else{
					row.addProperty("swallowing","");
				}
				//handwriting
				if(plist.getHandwriting() !=null && ! plist.getHandwriting().equals("")){
					row.addProperty("handwriting",plist.getHandwriting());
				}else{
					row.addProperty("handwriting","");
				}
				//utensils
				if(plist.getUtensils()!=null && !plist.getUtensils().equals("")){
					row.addProperty("utensils",plist.getUtensils());
				}else{
					row.addProperty("utensils","");
				}
				//updrsDressing
				if(plist.getUpdrsDressing()!=null && !plist.getUpdrsDressing().equals("") ){
					row.addProperty("updrsDressing",plist.getUpdrsDressing());
				}else{
					row.addProperty("updrsDressing","");
				}
				//hygiene
				if(plist.getHygiene()!=null && !plist.getHygiene().equals("")){
					row.addProperty("hygiene",plist.getHygiene());
				}else{
					row.addProperty("hygiene","");
				}
				//bedClothes
				if(plist.getBedClothes()!=null && !plist.getBedClothes().equals("")){
					row.addProperty("bedClothes",plist.getBedClothes());
				}else{
					row.addProperty("bedClothes","");
				}
				//falling
				if(plist.getFalling()!=null && !plist.getFalling().equals("")){
					row.addProperty("falling",plist.getFalling());
				}else{
					row.addProperty("falling","");
				}
				//freezing
				if(plist.getFreezing()!=null && !plist.getFreezing().equals("")){
					row.addProperty("freezing",plist.getFreezing());
				}else{
					row.addProperty("freezing","");
				}
				//walking
				if(plist.getWalking()!=null && !plist.getWalking().equals("")){
					row.addProperty("walking",plist.getWalking());
				}else{
					row.addProperty("walking","");
				}
				//tremor
				if(plist.getTremor()!=null && !plist.getTremor().equals("") ){
					row.addProperty("tremor",plist.getTremor());
				}else{
					row.addProperty("tremor","");
				}
				//parkinsonism
				if(plist.getParkinsonism()!=null && !plist.getParkinsonism().equals("") ){
					row.addProperty("parkinsonism",plist.getParkinsonism());
				}else{
					row.addProperty("parkinsonism","");
				}
				//motorSpeech
				if(plist.getMotorSpeech()!=null && !plist.getMotorSpeech().equals("") ){
					row.addProperty("motorSpeech",plist.getMotorSpeech());
				}else{
					row.addProperty("motorSpeech","");
				}
				//motorExpression
				if(plist.getMotorExpression()!=null && !plist.getMotorExpression().equals("")){
					row.addProperty("motorExpression",plist.getMotorExpression());
				}else{
					row.addProperty("motorExpression","");
				}
				//motorTremor
				if(plist.getMotorTremor()!=null && !plist.getMotorTremor().equals("")){
					row.addProperty("motorTremor",plist.getMotorTremor());
				}else{
					row.addProperty("motorTremor","");
				}
				//motorHands
				if(plist.getMotorHands()!=null && !plist.getMotorHands().equals("")){
					row.addProperty("motorHands",plist.getMotorHands());
				}else{
					row.addProperty("motorHands","");
				}
				//motorRigidity
				if(plist.getMotorRigidity()!=null && !plist.getMotorRigidity().equals("") ){
					row.addProperty("motorRigidity",plist.getMotorRigidity());
				}else{
					row.addProperty("motorRigidity","");
				}
				//motorFinger
				if(plist.getMotorFinger()!=null && !plist.getMotorFinger().equals("") ){
					row.addProperty("motorFinger",plist.getMotorFinger());
				}else{
					row.addProperty("motorFinger","");
				}
				//motorMovements
				if(plist.getMotorMovements()!=null && !plist.getMotorMovements().equals("") ){
					row.addProperty("motorMovements",plist.getMotorMovements());
				}else{
					row.addProperty("motorMovements","");
				}
				//motorRapid
				if(plist.getMotorRapid()!=null && !plist.getMotorRapid().equals("") ){
					row.addProperty("motorRapid",plist.getMotorRapid());
				}else{
					row.addProperty("motorRapid","");
				}
				//motorLeg
				if(plist.getMotorLeg()!=null && !plist.getMotorLeg().equals("")){
					row.addProperty("motorLeg",plist.getMotorLeg());
				}else{
					row.addProperty("motorLeg","");
				}
				//motorChair
				if(plist.getMotorChair()!=null && !plist.getMotorChair().equals("")){
					row.addProperty("motorChair",plist.getMotorChair());
				}else{
					row.addProperty("motorChair","");
				}
				//motorPosture
				if(plist.getMotorPosture()!=null && !plist.getMotorPosture().equals("")){
					row.addProperty("motorPosture",plist.getMotorPosture());
				}else{
					row.addProperty("motorPosture","");
				}
				//motorGait
				if(plist.getMotorGait()!=null && !plist.getMotorGait().equals("")){
					row.addProperty("motorGait",plist.getMotorGait());
				}else{
					row.addProperty("motorGait","");
				}
				//motorStability
				if(plist.getMotorStability()!=null && !plist.getMotorStability().equals("")){
					row.addProperty("motorStability",plist.getMotorStability());
				}else{
					row.addProperty("motorStability","");
				}
				//motorHypokinesia
				if(plist.getMotorHypokinesia()!=null && !plist.getMotorHypokinesia().equals("")){
					row.addProperty("motorHypokinesia",plist.getMotorHypokinesia());
				}else{
					row.addProperty("motorHypokinesia","");
				}
				//dyskinesiasDuration
				if(plist.getDyskinesiasDuration()!=null && !plist.getDyskinesiasDuration().equals("")){
					row.addProperty("dyskinesiasDuration",plist.getDyskinesiasDuration());
				}else{
					row.addProperty("dyskinesiasDuration","");
				}
				//dyskinesiasDisability
				if(plist.getDyskinesiasDisability()!=null && !plist.getDyskinesiasDisability().equals("")){
					row.addProperty("dyskinesiasDisability",plist.getDyskinesiasDisability());
				}else{
					row.addProperty("dyskinesiasDisability","");
				}
				//dyskinesiasPainful
				if(plist.getDyskinesiasPainful()!=null && !plist.getDyskinesiasPainful().equals("")){
					row.addProperty("dyskinesiasPainful",plist.getDyskinesiasPainful());
				}else{
					row.addProperty("dyskinesiasPainful","");
				}
				//dyskinesiasDystonia
				if(plist.getDyskinesiasDystonia()!=null && !plist.getDyskinesiasDystonia().equals("")){
					row.addProperty("dyskinesiasDystonia",plist.getDyskinesiasDystonia());
				}else{
					row.addProperty("dyskinesiasDystonia","");
				}
				//periodsPredictable
				if(plist.getPeriodsPredictable()!=null && !plist.getPeriodsPredictable().equals("")){
					row.addProperty("periodsPredictable",plist.getPeriodsPredictable());
				}else{
					row.addProperty("periodsPredictable","");
				}
				//periodsUnpredictable
				if(plist.getPeriodsUnpredictable()!=null && !plist.getPeriodsUnpredictable().equals("")){
					row.addProperty("periodsUnpredictable",plist.getPeriodsUnpredictable());
				}else{
					row.addProperty("periodsUnpredictable","");
				}
				//periodsComeonSudden
				if(plist.getPeriodsComeonSudden()!=null && !plist.getPeriodsComeonSudden().equals("")){
					row.addProperty("periodsComeonSudden",plist.getPeriodsComeonSudden());
				}else{
					row.addProperty("periodsComeonSudden","");
				}
				//patientWalking
				if(plist.getPatientWalking()!=null && !plist.getPatientWalking().equals("")){
					row.addProperty("patientWalking",plist.getPatientWalking());
				}else{
					row.addProperty("patientWalking","");
				}
				//insomnia
				if(plist.getInsomnia()!=null && !plist.getInsomnia().equals("")){
					row.addProperty("insomnia",plist.getInsomnia());
				}else{
					row.addProperty("insomnia","");
				}
				//anorexia
				if(plist.getAnorexia()!=null && !plist.getAnorexia().equals("")){
					row.addProperty("anorexia",plist.getAnorexia());
				}else{
					row.addProperty("anorexia","");
				}
				//orthostasis
				if(plist.getOrthostasis() !=null && !plist.getOrthostasis().equals("")){
					row.addProperty("orthostasis",plist.getOrthostasis());
				}else{
					row.addProperty("orthostasis","");
				}
				//hoehnAndYahrstaging
				if(plist.getHoehnAndYahrstaging()!=null && !plist.getHoehnAndYahrstaging().equals("")){
					row.addProperty("hoehnAndYahrstaging",plist.getHoehnAndYahrstaging());
				}else{
					row.addProperty("hoehnAndYahrstaging","");
				}
				//rankinTotal
				if(plist.getRankinTotal()!=null && !plist.getRankinTotal().equals("") ){
					row.addProperty("rankinTotal",plist.getRankinTotal());
				}else{
					row.addProperty("rankinTotal","");
				}
				//barthelIndexTotal
				if(plist.getBarthelIndexTotal()!=null && !plist.getBarthelIndexTotal().equals("")){
					row.addProperty("barthelIndexTotal",plist.getBarthelIndexTotal());
				}else{
					row.addProperty("barthelIndexTotal","");
				}
				//nihStrokeScaleTotal
				if(plist.getNihStrokeScaleTotal()!=null && !plist.getNihStrokeScaleTotal().equals("")){
					row.addProperty("nihStrokeScaleTotal",plist.getNihStrokeScaleTotal());
				}else{
					row.addProperty("nihStrokeScaleTotal","");
				}
				//updrsMoodTotal
				if(plist.getUpdrsMoodTotal()!=null && !plist.getUpdrsMoodTotal().equals("")){
					row.addProperty("updrsMoodTotal",plist.getUpdrsMoodTotal());
				}else{
					row.addProperty("updrsMoodTotal","");
				}
				//updrsDailylivingTotal
				if(plist.getUpdrsDailylivingTotal()!=null && !plist.getUpdrsDailylivingTotal().equals("")){
					row.addProperty("updrsDailylivingTotal",plist.getUpdrsDailylivingTotal());
				}else{
					row.addProperty("updrsDailylivingTotal","");
				}
				//updrsMotorexamTotal
				if(plist.getUpdrsMotorexamTotal()!=null && !plist.getUpdrsMotorexamTotal().equals("")){
					row.addProperty("updrsMotorexamTotal",plist.getUpdrsMotorexamTotal());
				}else{
					row.addProperty("updrsMotorexamTotal","");
				}
				//updrsDyskinesiasTotal
				if(plist.getUpdrsDyskinesiasTotal()!=null && !plist.getUpdrsDyskinesiasTotal().equals("") ){
					row.addProperty("updrsDyskinesiasTotal",plist.getUpdrsDyskinesiasTotal());
				}else{
					row.addProperty("updrsDyskinesiasTotal","");
				}
				//updrsClinicalTotal
				if(plist.getUpdrsClinicalTotal()!=null && !plist.getUpdrsClinicalTotal().equals("") ){
					row.addProperty("updrsClinicalTotal",plist.getUpdrsClinicalTotal());
				}else{
					row.addProperty("updrsClinicalTotal","");
				}
				//updrsOtherclinicalTotal
				if(plist.getUpdrsOtherclinicalTotal()!=null && !plist.getUpdrsOtherclinicalTotal().equals("") ){
					row.addProperty("updrsOtherclinicalTotal",plist.getUpdrsOtherclinicalTotal());
				}else{
					row.addProperty("updrsOtherclinicalTotal","");
				}
				//updrsHoehnandyahrTotal
				if(plist.getUpdrsHoehnandyahrTotal()!=null && !plist.getUpdrsHoehnandyahrTotal().equals("")){
					row.addProperty("updrsHoehnandyahrTotal",plist.getUpdrsHoehnandyahrTotal());
				}else{
					row.addProperty("updrsHoehnandyahrTotal","");
				}
				//saraGait
				if(plist.getSaraGait()!=null && !plist.getSaraGait().equals("")){
					row.addProperty("saraGait",plist.getSaraGait());
				}else{
					row.addProperty("saraGait","");
				}
				//saraStance
				if(plist.getSaraStance()!=null && !plist.getSaraStance().equals("")){
					row.addProperty("saraStance",plist.getSaraStance());
				}else{
					row.addProperty("saraStance","");
				}
				//saraSitting
				if(plist.getSaraSitting()!=null && !plist.getSaraSitting().equals("")){
					row.addProperty("saraSitting",plist.getSaraSitting());
				}else{
					row.addProperty("saraSitting","");
				}
				//saraSpeechDisturbance
				if(plist.getSaraSpeechDisturbance()!=null && !plist.getSaraSpeechDisturbance().equals("")){
					row.addProperty("saraSpeechDisturbance",plist.getSaraSpeechDisturbance());
				}else{
					row.addProperty("saraSpeechDisturbance","");
				}
				//saraFingerChase
				if(plist.getSaraFingerChase()!=null && !plist.getSaraFingerChase().equals("")){
					row.addProperty("saraFingerChase",plist.getSaraFingerChase());
				}else{
					row.addProperty("saraFingerChase","");
				}
				//saraNoseFinger
				if(plist.getSaraNoseFinger()!=null && !plist.getSaraNoseFinger().equals("")){
					row.addProperty("saraNoseFinger",plist.getSaraNoseFinger());
				}else{
					row.addProperty("saraNoseFinger","");
				}
				//saraHandMovements
				if(plist.getSaraHandMovements()!=null && !plist.getSaraHandMovements().equals("")){
					row.addProperty("saraHandMovements",plist.getSaraHandMovements());
				}else{
					row.addProperty("saraHandMovements","");
				}
				//saraHeelShin
				if(plist.getSaraHeelShin()!=null && !plist.getSaraHeelShin().equals("")){
					row.addProperty("saraHeelShin",plist.getSaraHeelShin());
				}else{
					row.addProperty("saraHeelShin","");
				}
				//saraGainTotal
				if(plist.getSaraGainTotal()!=null && !plist.getSaraGainTotal().equals("")){
					row.addProperty("saraGainTotal",plist.getSaraGainTotal());
				}else{
					row.addProperty("saraGainTotal","");
				}
				if(plist.getGradeOneCheck()!=null){
					row.addProperty("gradeOneCheck",plist.getGradeOneCheck());
				}else{
					row.addProperty("gradeOneCheck","");
				}
				if(plist.getGradeTwoCheck()!=null){
					row.addProperty("gradeTwoCheck",plist.getGradeTwoCheck());
				}else{
					row.addProperty("gradeTwoCheck","");
				}
				if(plist.getGradeThreeCheck()!=null){
					row.addProperty("gradeThreeCheck",plist.getGradeThreeCheck());
				}else{
					row.addProperty("gradeThreeCheck","");
				}
				if(plist.getGradeFourCheck()!=null){
					row.addProperty("gradeFourCheck",plist.getGradeFourCheck());
				}else{
					row.addProperty("gradeFourCheck","");
				}
				if(plist.getGradeFiveCheck()!=null){
					row.addProperty("gradeFiveCheck",plist.getGradeFiveCheck());
				}else{
					row.addProperty("gradeFiveCheck","");
				}
				if(plist.getGradeSixCheck()!=null){
					row.addProperty("gradeSixCheck",plist.getGradeSixCheck());
				}else{
					row.addProperty("gradeSixCheck","");
				}
				
				if(plist.getRankinScaleCheck()!=null){
					row.addProperty("rankinScaleCheck",plist.getRankinScaleCheck());
				}else{
					row.addProperty("rankinScaleCheck","");
				}
				if(plist.getBarthelIndexCheck()!=null){
					row.addProperty("barthelIndexCheck",plist.getBarthelIndexCheck());
				}else{
					row.addProperty("barthelIndexCheck","");
				}
				if(plist.getBrackmannCheck()!=null){
					row.addProperty("brackmannCheck",plist.getBrackmannCheck());
				}else{
					row.addProperty("brackmannCheck","");
				}
				if(plist.getSaraGaitCheck()!=null){
					row.addProperty("saraGaitCheck",plist.getSaraGaitCheck());
				}else{
					row.addProperty("saraGaitCheck","");
				}
				if(plist.getUpdrsMoodCheck()!=null){
					row.addProperty("updrsMoodCheck",plist.getUpdrsMoodCheck());
				}else{
					row.addProperty("updrsMoodCheck","");
				}
				if(plist.getNihStrokeCheck()!=null){
					row.addProperty("nihStrokeCheck",plist.getNihStrokeCheck());
				}else{
					row.addProperty("nihStrokeCheck","");
				}	
				//SignOff
				if(plist.getSignOff()!=null){
					row.addProperty("signOff",plist.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(plist.getGeneratedBy()!=null && !plist.getGeneratedBy().equals("")){
					row.addProperty("genBy",plist.getGeneratedBy());
				}else{
					row.addProperty("genBy","");
				}
				//genTime
				if(plist.getGeneratedDate()!=null){
					row.addProperty("genDate",sdft.format(plist.getGeneratedDate()));
				}else{
					row.addProperty("genDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"physiotherapyNote\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	       //Added Code For Save Template in OP Prescription Note 
			public ActionForward patientsConditions(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
				
				OpPrescriptionTemplateTbl opp				= 	new OpPrescriptionTemplateTbl(); //form
					boolean flag							=	false;
					String data  = request.getParameter("textareaDate");
					if( request.getParameter("textareaDate").contains("jio") ||  request.getParameter("textareaDate").contains("airtel") ||  request.getParameter("textareaDate").contains("voda")){
						data= request.getParameter("textareaDate").replaceAll("jio", "&");
						data=data.replaceAll("airtel", "#");
						 data=data.replaceAll("voda", "%");
					}
					if(request.getParameter("textareaDate")!=null && !request.getParameter("textareaDate").equalsIgnoreCase("")){
						opp.setTextArea(data);
					}
					if(request.getParameter("templateName")!=null && !request.getParameter("templateName").equalsIgnoreCase("")){
						opp.setTempleteName(request.getParameter("templateName").toUpperCase());			
					}
					if(request.getParameter("templateTypeHeader")!=null && !request.getParameter("templateTypeHeader").equalsIgnoreCase("")){
						opp.setHeader(request.getParameter("templateTypeHeader"));			
					}
					OpPrescriptionTemplateTbl treatHis = null;
					if(request.getParameter("templateName")!=null && !request.getParameter("templateName").equalsIgnoreCase("")){
						treatHis = (OpPrescriptionTemplateTbl) util.getObjectWithTwoConditions("OpPrescriptionTemplateTbl","templeteName",request.getParameter(("templateName")).toUpperCase(),"Header",request.getParameter("templateTypeHeader"));
					}
				 try{
					 if(treatHis!=null && !treatHis.equals("")){
						 request.setAttribute("DataExists", "Record Already Exists");
					 }	 
						flag =  util.save(opp);
						if(flag){
						request.setAttribute("Status", "Record Save Succesfully");
						}else{
							request.setAttribute("Status", "Record Save Not Succesfully");
						}
					
				 }catch(Exception e){
						log.error(e);
						util.printStackTraceMessage(e);
				}
				return mapping.findForward("success");
			}
			
			 //  delete for service in OP Prescription note 
			public ActionForward deleteService(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
				try{
					
					 boolean update=false;
					String orderId = null;
					String serviceId=null;
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
						genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String msg = "Failed to Delete";
					if(request.getParameter("service")!=null && !request.getParameter("service").equals("")){
						serviceId = request.getParameter("service");
					}
					if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
						orderId = request.getParameter("orderId");
					}
					if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
					}
					List<EpisodeServiceRenderedTbl> epsdServiveRendredList = (ArrayList<EpisodeServiceRenderedTbl>)util.getObjectListWithTwoConditions("EpisodeServiceRenderedTbl","orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", serviceId);
					for(EpisodeServiceRenderedTbl reservedDrug:epsdServiveRendredList){
						if(reservedDrug != null){
							 reservedDrug.setDelete((byte)1);
							 reservedDrug.setDeleteFlag((byte)0);
							 reservedDrug.setCancelledByWhom(genBy);
							 reservedDrug.setCancelledDate(resultdate);
							 reservedDrug.setCancelledRemarks("NA");
							   update=util.updateDS(reservedDrug);
									if(update)
										msg = "Deleted Service succesfully";
									else
										msg = "Failed to Delete";
								}
					}
					response.getWriter().print(msg);
					response.setContentType("text/html");
				    PrintWriter out = response.getWriter();
				    out.flush();
				    if(!response.isCommitted()){
				    	return mapping.findForward("success");
				    } else {
				    	return null;
				    }
				}catch(Exception e){
					log.error(e);
					return mapping.findForward("failure");
				}
			}
			
			// added by Srikar for deleted drugs.
			  public ActionForward deleteDrug(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
					try{
						
						 boolean update=false;
						String drugId = null;
						String orderId = null;
						String episodeId= null;
						String patientId= null;
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
							genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						String msg = "Failed to Delete";
						if(request.getParameter("drugId")!=null && !request.getParameter("drugId").equals("")){
							drugId = request.getParameter("drugId");
						}
						if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
							orderId = request.getParameter("orderId");
						}
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episodeId = request.getParameter("episodeId");
						}
						if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
							patientId = request.getParameter("patId");
						}
						if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
						}
						List<PatientPrescribeDrugsTbl> reservedDrugList = (ArrayList<PatientPrescribeDrugsTbl>)util.getObjectListWithTwoConditions("PatientPrescribeDrugsTbl", "orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", drugId);
						for(PatientPrescribeDrugsTbl reservedDrug:reservedDrugList){
							if(reservedDrug != null){
								 reservedDrug.setIsDeleted((byte)1);
									 update=util.updateDS(reservedDrug);
									   // Added By Anil kumar 
									 ClinicalRecordAjaxAction.printForIPDPrescriptionFormat(patientId, episodeId, "", request);
										if(update)
											msg = "Deleted succesfully";
										else
											msg = "Failed to Delete";
									}
						}
						
						
						response.getWriter().print(msg);
						response.setContentType("text/html");
					    PrintWriter out = response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
					    	return mapping.findForward("success");
					    } else {
					    	return null;
					    }
					}catch(Exception e){
						log.error(e);
						return mapping.findForward("failure");
					}
				}
			 // added by Anil kumar for delete the IPD drugs from IP admission.
			  
			  public ActionForward deleteDrugsIPAdmission(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
					try{
						 boolean update=false;
						String orderId = null;
						String serviceId=null;
						String episodeId= null;
						String patientId= null;
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
							genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						String msg = "Failed to Delete";
						if(request.getParameter("service")!=null && !request.getParameter("service").equals("")){
							serviceId = request.getParameter("service");
						}
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episodeId = request.getParameter("episodeId");
						}
						if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
							patientId = request.getParameter("patId");
						}
						if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
							orderId = request.getParameter("orderId");
						}
						if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
						}
						List<EpisodeServiceRenderedTbl> epsdServiveRendredList = (ArrayList<EpisodeServiceRenderedTbl>)util.getObjectListWithTwoConditions("EpisodeServiceRenderedTbl","orderId", orderId, "serviceRenderedId", serviceId);
						for(EpisodeServiceRenderedTbl reservedDrug:epsdServiveRendredList){
							if(reservedDrug != null){
								 reservedDrug.setDeleteFlag((byte)0);
									 update=util.updateDS(reservedDrug);
									 // added By Anil Kumar 
									 ClinicalRecordAjaxAction.printForIPDPrescriptionFormat(patientId, episodeId, "", request);
										if(update)
											msg = "Deleted Service succesfully";
										else
											msg = "Failed to Delete";
									}
						}
						response.getWriter().print(msg);
						response.setContentType("text/html");
					    PrintWriter out = response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
					    	return mapping.findForward("success");
					    } else {
					    	return null;
					    }
					}catch(Exception e){
						log.error(e);
						return mapping.findForward("failure");
					}
				}
			  
			  //Added by srikar for Psychiatric Notes
			  public ActionForward getHamiltonAnxietyNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
					log.info("-----: getHamiltonAnxietyNote Method :-----");
					try {
						String episodeId = request.getParameter("episodeId");
						String patientId = request.getParameter("patientId");
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						JsonArray array 				= 	new JsonArray();
						HamiltonAnxietyTbl  ham = (HamiltonAnxietyTbl)util.getObjectWithTwoConditions("HamiltonAnxietyTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
						JsonObject row = null;
						if(ham!=null){
							row = new JsonObject();
							//PatientId
							if(ham.getPatientDetailsTbl()!=null){
								row.addProperty("patientId",ham.getPatientDetailsTbl().getPatientId());
							}else{
								row.addProperty("patientId","");
							}
							//EpisodeId
							if(ham.getEpisodeDetailsTbl()!=null){
								row.addProperty("episodeId",ham.getEpisodeDetailsTbl().getEpisodeId());
							}else{
								row.addProperty("episodeId","");
							}
							//Hamilton Anxiety Id
							if(ham.getHamiltonAnxietyId() !=null){
								row.addProperty("hamiltonId",ham.getHamiltonAnxietyId());
							}else{
								row.addProperty("hamiltonId","");
							}
							//score1
							if(ham.getAnxiousScore()!= null){
								row.addProperty("anxiousScore",ham.getAnxiousScore());
							}else{
								row.addProperty("anxiousScore","");
							}
							//score2
							if(ham.getTensionScore()!= null){
								row.addProperty("tensionScore",ham.getTensionScore());
							}else{
								row.addProperty("tensionScore","");
							}
							//score3
							if(ham.getFearScore()!= null){
								row.addProperty("fearScore",ham.getFearScore());
							}else{
								row.addProperty("fearScore","");
							}
							//score4
							if(ham.getInsomniaScore()!= null){
								row.addProperty("insomniaScore",ham.getInsomniaScore());
							}else{
								row.addProperty("insomniaScore","");
							}
							//score5
							if(ham.getIntellectualScore()!= null){
								row.addProperty("intellectualScore",ham.getIntellectualScore());
							}else{
								row.addProperty("intellectualScore","");
							}
							//score6
							if(ham.getDepressedScore()!= null){
								row.addProperty("depressedScore",ham.getDepressedScore());
							}else{
								row.addProperty("depressedScore","");
							}
							//score7
							if(ham.getSomaticMuscularScore()!= null){
								row.addProperty("somaticMuscularScore",ham.getSomaticMuscularScore());
							}else{
								row.addProperty("somaticMuscularScore","");
							}
							//score8
							if(ham.getSomaticSensoryScore()!= null){
								row.addProperty("somaticSensoryScore",ham.getSomaticSensoryScore());
							}else{
								row.addProperty("somaticSensoryScore","");
							}
							//score9
							if(ham.getCardiovascularScore()!= null){
								row.addProperty("cardiovascularScore",ham.getCardiovascularScore());
							}else{
								row.addProperty("cardiovascularScore","");
							}
							//score10
							if(ham.getRespiratoryScore()!= null){
								row.addProperty("respiratoryScore",ham.getRespiratoryScore());
							}else{
								row.addProperty("respiratoryScore","");
							}
							//score11
							if(ham.getGastointestinalScore()!= null){
								row.addProperty("gastointestinalScore",ham.getGastointestinalScore());
							}else{
								row.addProperty("gastointestinalScore","");
							}
							//score12
							if(ham.getGenitourinary()!= null){
								row.addProperty("genitourinary",ham.getGenitourinary());
							}else{
								row.addProperty("genitourinary","");
							}
							//score13
							if(ham.getAutomaticSymptomScore()!= null){
								row.addProperty("automaticSymptomScore",ham.getAutomaticSymptomScore());
							}else{
								row.addProperty("automaticSymptomScore","");
							}
							//score14
							if(ham.getBehaviorScore()!= null){
								row.addProperty("behaviorScore",ham.getBehaviorScore());
							}else{
								row.addProperty("behaviorScore","");
							}
							//score15 
							if(ham.getTotalScore()!= null){
								row.addProperty("totalScore",ham.getTotalScore());
							}else{
								row.addProperty("totalScore","");
							}
							//signOff
							if(ham.getSignOff()!= null){
								row.addProperty("signOff",ham.getSignOff());
							}else{
								row.addProperty("signOff","");
							}
							//generated By
							if(ham.getGeneratedBy()!= null){
								row.addProperty("genetaredBy",ham.getGeneratedBy());
							}else{
								row.addProperty("genetaredBy","");
							}
							//generated Date 
							if(ham.getGeneratedDateTime()!= null){
								row.addProperty("genetaredDateTime",sdft.format(ham.getGeneratedDateTime()));
							}else{
								row.addProperty("genetaredDateTime","");
							}
							array.add(row);
						}
						response.setContentType("text/html");
						response.getWriter().print("{\"hamiltonAnxietyNote\":"+array.toString()+"}");
					    PrintWriter out 				= 	response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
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
			  //End here
			  
			//Added by srikar for Psychiatric Notes
			  public ActionForward saveHamiltonAnxiety(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
					log.info("---: saveHamiltonAnxiety method :---");
					try{
						String message	 =	"failure";
						String patientId = "";
						String episodeId = "";
						Integer hamiltonAnxietyId = 0;
						SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
						PatientDetailsTbl pat 		= null;
						EpisodeDetailsTbl episode 	= null;
						//JsonObject row = null;
						hamiltonAnxietyId = dao.getHamiltonAnxietyId(request.getParameter("patientId"),request.getParameter("episodeId"));
						if(hamiltonAnxietyId!=null && hamiltonAnxietyId!=0){
							//Update scenerio
							//HamiltonAnxietyTbl hat = (HamiltonAnxietyTbl) form;
							HamiltonAnxietyTbl hat=new HamiltonAnxietyTbl();
							if(request.getParameter("hamiltonAnxietyId")!=null && !request.getParameter("hamiltonAnxietyId").equals("")){
								hat.setHamiltonAnxietyId(Integer.parseInt(request.getParameter("hamiltonAnxietyId")));
							}else{
								hat.setHamiltonAnxietyId(hamiltonAnxietyId);
							}
							//adding json data
							//row=new JsonObject();
							//row.addProperty("HamiltonAnxietyId",hamiltonAnxietyId);
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								patientId = request.getParameter("patientId");
								pat = new PatientDetailsTbl();
								pat.setPatientId(patientId);
							}
							hat.setPatientDetailsTbl(pat);
							if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
								episodeId = request.getParameter("episodeId");
								episode = new EpisodeDetailsTbl();
								episode.setEpisodeId(episodeId);
							}
							hat.setEpisodeDetailsTbl(episode);
							if(request.getParameter("activityTask")!=null && !request.getParameter("activityTask").equals("")){
								Integer anxiousScore=Integer.parseInt(request.getParameter("activityTask"));
								hat.setAnxiousScore(anxiousScore);
							}
							if(request.getParameter("respirationTask")!=null && !request.getParameter("respirationTask").equals("")){
								Integer tensionScore=Integer.parseInt(request.getParameter("respirationTask"));
								hat.setTensionScore(tensionScore);
							}
							if(request.getParameter("circulationTask")!=null && !request.getParameter("circulationTask").equals("")){
								Integer fearScore=Integer.parseInt(request.getParameter("circulationTask"));
								hat.setFearScore(fearScore);
							}
							if(request.getParameter("consciousnessTask")!=null && !request.getParameter("consciousnessTask").equals("")){
								Integer insomniaScore=Integer.parseInt(request.getParameter("consciousnessTask"));
								hat.setInsomniaScore(insomniaScore);
							}
							if(request.getParameter("o2SatTask")!=null && !request.getParameter("o2SatTask").equals("")){
								Integer intellectualScore=Integer.parseInt(request.getParameter("o2SatTask"));
								hat.setIntellectualScore(intellectualScore);
							}
							if(request.getParameter("depressed")!=null && !request.getParameter("depressed").equals("")){
								Integer depressedScore=Integer.parseInt(request.getParameter("depressed"));
								hat.setDepressedScore(depressedScore);
							}
							if(request.getParameter("somatic")!=null && !request.getParameter("somatic").equals("")){
								Integer somaticMuscularScore=Integer.parseInt(request.getParameter("somatic"));
								hat.setSomaticMuscularScore(somaticMuscularScore);
							}
							if(request.getParameter("sensory")!=null && !request.getParameter("sensory").equals("")){
								Integer somaticSensoryScore=Integer.parseInt(request.getParameter("sensory"));
								hat.setSomaticSensoryScore(somaticSensoryScore);
							}
							if(request.getParameter("cardiovascular")!=null && !request.getParameter("cardiovascular").equals("")){
								Integer cardiovascularScore=Integer.parseInt(request.getParameter("cardiovascular"));
								hat.setCardiovascularScore(cardiovascularScore);
							}
							if(request.getParameter("respiratory")!=null && !request.getParameter("respiratory").equals("")){
								Integer respiratoryScore=Integer.parseInt(request.getParameter("respiratory"));
								hat.setRespiratoryScore(respiratoryScore);
							}
							if(request.getParameter("gastointestinal")!=null && !request.getParameter("gastointestinal").equals("")){
								Integer gastointestinalScore=Integer.parseInt(request.getParameter("gastointestinal"));
								hat.setGastointestinalScore(gastointestinalScore);
							}
							if(request.getParameter("gentiourinary")!=null && !request.getParameter("gentiourinary").equals("")){
								Integer genitourinary=Integer.parseInt(request.getParameter("gentiourinary"));
								hat.setGenitourinary(genitourinary);
							}
							if(request.getParameter("automatic")!=null && !request.getParameter("automatic").equals("")){
								Integer automaticSymptomScore=Integer.parseInt(request.getParameter("automatic"));
								hat.setAutomaticSymptomScore(automaticSymptomScore);
							}
							if(request.getParameter("behavior")!=null && !request.getParameter("behavior").equals("")){
								Integer behaviorScore=Integer.parseInt(request.getParameter("behavior"));
								hat.setBehaviorScore(behaviorScore);
							}
							if(request.getParameter("totalScore")!=null && !request.getParameter("totalScore").equals("")){
								Byte totalScore=Byte.parseByte(request.getParameter("totalScore"));
								hat.setTotalScore(totalScore);
							}
							if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
								hat.setSignOff(1);
							}else{
								hat.setSignOff(0);
							}
							HttpSession session		=	request.getSession(false);
							UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							String genBy			=	user.getUserName()+"-";
							if(user.getEmpDetailsTbl()!=null){
								genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							}
							hat.setGeneratedBy(genBy);
							hat.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
							boolean updateFlag = util.update(hat);
							if(updateFlag){
								message= "Hamilton Anxiety Note Recorded Successfully..";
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
						}else{
							//Saving scenerio
							HamiltonAnxietyTbl hat = new HamiltonAnxietyTbl() ;
							//HamiltonAnxietyTbl hat=new HamiltonAnxietyTbl();
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								 patientId =request.getParameter("patientId");
								pat = new PatientDetailsTbl();
								pat.setPatientId(patientId);
							}
							hat.setPatientDetailsTbl(pat);
							if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
								episodeId = request.getParameter("episodeId");
								episode = new EpisodeDetailsTbl();
								episode.setEpisodeId(episodeId);
							}
							hat.setEpisodeDetailsTbl(episode);
							if(request.getParameter("activityTask")!=null && !request.getParameter("activityTask").equals("")){
								Integer anxiousScore=Integer.parseInt(request.getParameter("activityTask"));
								hat.setAnxiousScore(anxiousScore);
							}
							if(request.getParameter("respirationTask")!=null && !request.getParameter("respirationTask").equals("")){
								Integer tensionScore=Integer.parseInt(request.getParameter("respirationTask"));
								hat.setTensionScore(tensionScore);
							}
							if(request.getParameter("circulationTask")!=null && !request.getParameter("circulationTask").equals("")){
								Integer fearScore=Integer.parseInt(request.getParameter("circulationTask"));
								hat.setFearScore(fearScore);
							}
							if(request.getParameter("consciousnessTask")!=null && !request.getParameter("consciousnessTask").equals("")){
								Integer insomniaScore=Integer.parseInt(request.getParameter("consciousnessTask"));
								hat.setInsomniaScore(insomniaScore);
							}
							if(request.getParameter("o2SatTask")!=null && !request.getParameter("o2SatTask").equals("")){
								Integer intellectualScore=Integer.parseInt(request.getParameter("o2SatTask"));
								hat.setIntellectualScore(intellectualScore);
							}
							if(request.getParameter("depressed")!=null && !request.getParameter("depressed").equals("")){
								Integer depressedScore=Integer.parseInt(request.getParameter("depressed"));
								hat.setDepressedScore(depressedScore);
							}
							if(request.getParameter("somatic")!=null && !request.getParameter("somatic").equals("")){
								Integer somaticMuscularScore=Integer.parseInt(request.getParameter("somatic"));
								hat.setSomaticMuscularScore(somaticMuscularScore);
							}
							if(request.getParameter("sensory")!=null && !request.getParameter("sensory").equals("")){
								Integer somaticSensoryScore=Integer.parseInt(request.getParameter("sensory"));
								hat.setSomaticSensoryScore(somaticSensoryScore);
							}
							if(request.getParameter("cardiovascular")!=null && !request.getParameter("cardiovascular").equals("")){
								Integer cardiovascularScore=Integer.parseInt(request.getParameter("cardiovascular"));
								hat.setCardiovascularScore(cardiovascularScore);
							}
							if(request.getParameter("respiratory")!=null && !request.getParameter("respiratory").equals("")){
								Integer respiratoryScore=Integer.parseInt(request.getParameter("respiratory"));
								hat.setRespiratoryScore(respiratoryScore);
							}
							if(request.getParameter("gastointestinal")!=null && !request.getParameter("gastointestinal").equals("")){
								Integer gastointestinalScore=Integer.parseInt(request.getParameter("gastointestinal"));
								hat.setGastointestinalScore(gastointestinalScore);
							}else{
								hat.setGastointestinalScore(null);
							}
							if(request.getParameter("gentiourinary")!=null && !request.getParameter("gentiourinary").equals("")){
								Integer genitourinary=Integer.parseInt(request.getParameter("gentiourinary"));
								hat.setGenitourinary(genitourinary);
							}
							if(request.getParameter("automatic")!=null && !request.getParameter("automatic").equals("")){
								Integer automaticSymptomScore=Integer.parseInt(request.getParameter("automatic"));
								hat.setAutomaticSymptomScore(automaticSymptomScore);
							}
							if(request.getParameter("behavior")!=null && !request.getParameter("behavior").equals("")){
								Integer behaviorScore=Integer.parseInt(request.getParameter("behavior"));
								hat.setBehaviorScore(behaviorScore);
							}
							if(request.getParameter("totalScore")!=null && !request.getParameter("totalScore").equals("")){
								Byte totalScore=Byte.parseByte(request.getParameter("totalScore"));
								hat.setTotalScore(totalScore);
							}
							if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
								hat.setSignOff(1);
							}else{
								hat.setSignOff(0);
							}
							HttpSession session		=	request.getSession(false);
							UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							String genBy			=	user.getUserName()+"-";
							if(user.getEmpDetailsTbl()!=null){
								genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							}
							hat.setGeneratedBy(genBy);
							hat.setGeneratedDateTime(new Date(System.currentTimeMillis()));
							boolean saveFlag = false;
							synchronized (this) {
								hamiltonAnxietyId = dao.getHamiltonAnxietyId(request.getParameter("patientId"),request.getParameter("episodeId"));
								
								if(hamiltonAnxietyId!=null && hamiltonAnxietyId>0){
									message = "Hamilton Note saved already by another person";
								}else{
									saveFlag = util.save(hat);
									if(saveFlag){
										message = "Hamilton Note Recorded successfully";
									}
								}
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
						}
					}catch(Exception e){
						log.error(e);
						e.printStackTrace();
						response.setContentType("text/html");
						response.getWriter().print(e.getMessage());
						return mapping.findForward("failure");
					}
				}
			  //End here
			  
			//Added by srikar for Psychiatric Notes
			  public ActionForward saveZungDepression(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
					log.info("---: saveZungDepression method :---");
					try{
						String message	 =	"failure";
						String patientId = "";
						String episodeId = "";
						Integer zungDepressionId = 0;
						SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
						PatientDetailsTbl pat 		= null;
						EpisodeDetailsTbl episode 	= null;
						//JsonObject row = null;
						zungDepressionId = dao.getZungDepressionId(request.getParameter("patientId"),request.getParameter("episodeId"));
						if(zungDepressionId!=null && zungDepressionId!=0){
							//Update scenerio
							ZungDepressionTbl zdt=new ZungDepressionTbl();
							if(request.getParameter("zungDepressionId")!=null && !request.getParameter("zungDepressionId").equals("")){
								zdt.setZungDepressionId(Integer.parseInt(request.getParameter("zungDepressionId")));
							}else{
								zdt.setZungDepressionId(zungDepressionId);
							}
							//adding json data
							//row=new JsonObject();
							//row.addProperty("HamiltonAnxietyId",hamiltonAnxietyId);
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								patientId = request.getParameter("patientId");
								pat = new PatientDetailsTbl();
								pat.setPatientId(patientId);
							}
							zdt.setPatientDetailsTbl(pat);
							if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
								episodeId = request.getParameter("episodeId");
								episode = new EpisodeDetailsTbl();
								episode.setEpisodeId(episodeId);
							}
							zdt.setEpisodeDetailsTbl(episode);
							if(request.getParameter("firstTask")!=null && !request.getParameter("firstTask").equals("")){
								Byte firstTaskScore=Byte.parseByte(request.getParameter("firstTask"));
								zdt.setFirstTaskScore(firstTaskScore);
							}
							if(request.getParameter("secondTask")!=null && !request.getParameter("secondTask").equals("")){
								Byte secondTaskScore=Byte.parseByte(request.getParameter("secondTask"));
								zdt.setSecondTaskScore(secondTaskScore);
							}
							if(request.getParameter("thirdTask")!=null && !request.getParameter("thirdTask").equals("")){
								Byte thirdTaskScore=Byte.parseByte(request.getParameter("thirdTask"));
								zdt.setThirdTaskScore(thirdTaskScore);
							}
							if(request.getParameter("fourthTask")!=null && !request.getParameter("fourthTask").equals("")){
								Byte fourthTaskScore=Byte.parseByte(request.getParameter("fourthTask"));
								zdt.setFourthTaskScore(fourthTaskScore);
							}
							if(request.getParameter("fifthTask")!=null && !request.getParameter("fifthTask").equals("")){
								Byte fifthTaskScore=Byte.parseByte(request.getParameter("fifthTask"));
								zdt.setFifthTaskScore(fifthTaskScore);
							}
							if(request.getParameter("sixthTask")!=null && !request.getParameter("sixthTask").equals("")){
								Byte sixthTaskScore=Byte.parseByte(request.getParameter("sixthTask"));
								zdt.setSixthTaskScore(sixthTaskScore);
							}
							if(request.getParameter("seventhTask")!=null && !request.getParameter("seventhTask").equals("")){
								Byte sevenTaskScore=Byte.parseByte(request.getParameter("seventhTask"));
								zdt.setSevenTaskScore(sevenTaskScore);
							}
							if(request.getParameter("eigthTask")!=null && !request.getParameter("eigthTask").equals("")){
								Byte eightTaskScore=Byte.parseByte(request.getParameter("eigthTask"));
								zdt.setEightTaskScore(eightTaskScore);
							}
							if(request.getParameter("ninthTask")!=null && !request.getParameter("ninthTask").equals("")){
								Byte nineTakScore=Byte.parseByte(request.getParameter("ninthTask"));
								zdt.setNineTaskScore(nineTakScore);
							}
							if(request.getParameter("tenthTask")!=null && !request.getParameter("tenthTask").equals("")){
								Byte tenTaskScore=Byte.parseByte(request.getParameter("tenthTask"));
								zdt.setTenTaskScore(tenTaskScore);
							}
							if(request.getParameter("elevenTask")!=null && !request.getParameter("elevenTask").equals("")){
								Byte elevenTaskScore=Byte.parseByte(request.getParameter("elevenTask"));
								zdt.setElevenTaskScore(elevenTaskScore);
							}
							if(request.getParameter("tweleTask")!=null && !request.getParameter("tweleTask").equals("")){
								Byte tweleTaskScore=Byte.parseByte(request.getParameter("tweleTask"));
								zdt.setTweleTaskScore(tweleTaskScore);
							}
							if(request.getParameter("thirteenTask")!=null && !request.getParameter("thirteenTask").equals("")){
								Byte thirteenTaskScore=Byte.parseByte(request.getParameter("thirteenTask"));
								zdt.setThirteenTaskScore(thirteenTaskScore);
							}
							if(request.getParameter("fourteenTask")!=null && !request.getParameter("fourteenTask").equals("")){
								Byte fourteenTaskScore=Byte.parseByte(request.getParameter("fourteenTask"));
								zdt.setFourteenTaskScore(fourteenTaskScore);
							}
							if(request.getParameter("fifteenTask")!=null && !request.getParameter("fifteenTask").equals("")){
								Byte fifteenTaskScore=Byte.parseByte(request.getParameter("fifteenTask"));
								zdt.setFifteenTaskScore(fifteenTaskScore);
							}
							if(request.getParameter("sixteenTask")!=null && !request.getParameter("sixteenTask").equals("")){
								Byte sixteenTaskScore=Byte.parseByte(request.getParameter("sixteenTask"));
								zdt.setSixteenTaskScore(sixteenTaskScore);
							}
							if(request.getParameter("seventeenTask")!=null && !request.getParameter("seventeenTask").equals("")){
								Byte seventeenTaskScore=Byte.parseByte(request.getParameter("seventeenTask"));
								zdt.setSeventeenTaskScore(seventeenTaskScore);
							}
							if(request.getParameter("eighteenTask")!=null && !request.getParameter("eighteenTask").equals("")){
								Byte sixteenTaskScore=Byte.parseByte(request.getParameter("eighteenTask"));
								zdt.setSixteenTaskScore(sixteenTaskScore);
							}
							if(request.getParameter("ninteenTask")!=null && !request.getParameter("ninteenTask").equals("")){
								Byte ninteenTaskScore=Byte.parseByte(request.getParameter("ninteenTask"));
								zdt.setNinteenTaskScore(ninteenTaskScore);
							}
							if(request.getParameter("twentyTask")!=null && !request.getParameter("twentyTask").equals("")){
								Byte twentyTaskScore=Byte.parseByte(request.getParameter("twentyTask"));
								zdt.setTwentyTaskScore(twentyTaskScore);
							}
							if(request.getParameter("totalScore")!=null && !request.getParameter("totalScore").equals("")){
								Byte totalScore=Byte.parseByte(request.getParameter("totalScore"));
								zdt.setTotalScore(totalScore);
							}
							if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
								zdt.setSignOff((byte) 1);
							}else{
								zdt.setSignOff((byte) 0);
							}
							HttpSession session		=	request.getSession(false);
							UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							String genBy			=	user.getUserName()+"-";
							if(user.getEmpDetailsTbl()!=null){
								genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							}
							zdt.setGeneratedBy(genBy);
							zdt.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
							boolean updateFlag = util.update(zdt);
							if(updateFlag){
								message= "Zung Depression Note Recorded Successfully..";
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
						}else{
							//Saving scenerio
							ZungDepressionTbl zdt=new ZungDepressionTbl();
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								 patientId =request.getParameter("patientId");
								pat = new PatientDetailsTbl();
								pat.setPatientId(patientId);
							}
							zdt.setPatientDetailsTbl(pat);
							if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
								episodeId = request.getParameter("episodeId");
								episode = new EpisodeDetailsTbl();
								episode.setEpisodeId(episodeId);
							}
							zdt.setEpisodeDetailsTbl(episode);
							if(request.getParameter("firstTask")!=null && !request.getParameter("firstTask").equals("")){
								Byte firstTaskScore=Byte.parseByte(request.getParameter("firstTask"));
								zdt.setFirstTaskScore(firstTaskScore);
							}
							if(request.getParameter("secondTask")!=null && !request.getParameter("secondTask").equals("")){
								Byte secondTaskScore=Byte.parseByte(request.getParameter("secondTask"));
								zdt.setSecondTaskScore(secondTaskScore);
							}
							if(request.getParameter("thirdTask")!=null && !request.getParameter("thirdTask").equals("")){
								Byte thirdTaskScore=Byte.parseByte(request.getParameter("thirdTask"));
								zdt.setThirdTaskScore(thirdTaskScore);
							}
							if(request.getParameter("fourthTask")!=null && !request.getParameter("fourthTask").equals("")){
								Byte fourthTaskScore=Byte.parseByte(request.getParameter("fourthTask"));
								zdt.setFourthTaskScore(fourthTaskScore);
							}
							if(request.getParameter("fifthTask")!=null && !request.getParameter("fifthTask").equals("")){
								Byte fifthTaskScore=Byte.parseByte(request.getParameter("fifthTask"));
								zdt.setFifthTaskScore(fifthTaskScore);
							}
							if(request.getParameter("sixthTask")!=null && !request.getParameter("sixthTask").equals("")){
								Byte sixthTaskScore=Byte.parseByte(request.getParameter("sixthTask"));
								zdt.setSixthTaskScore(sixthTaskScore);
							}
							if(request.getParameter("seventhTask")!=null && !request.getParameter("seventhTask").equals("")){
								Byte sevenTaskScore=Byte.parseByte(request.getParameter("seventhTask"));
								zdt.setSevenTaskScore(sevenTaskScore);
							}
							if(request.getParameter("eigthTask")!=null && !request.getParameter("eigthTask").equals("")){
								Byte eightTaskScore=Byte.parseByte(request.getParameter("eigthTask"));
								zdt.setEightTaskScore(eightTaskScore);
							}
							if(request.getParameter("ninthTask")!=null && !request.getParameter("ninthTask").equals("")){
								Byte nineTakScore=Byte.parseByte(request.getParameter("ninthTask"));
								zdt.setNineTaskScore(nineTakScore);
							}
							if(request.getParameter("tenthTask")!=null && !request.getParameter("tenthTask").equals("")){
								Byte tenTaskScore=Byte.parseByte(request.getParameter("tenthTask"));
								zdt.setTenTaskScore(tenTaskScore);
							}
							if(request.getParameter("elevenTask")!=null && !request.getParameter("elevenTask").equals("")){
								Byte elevenTaskScore=Byte.parseByte(request.getParameter("elevenTask"));
								zdt.setElevenTaskScore(elevenTaskScore);
							}
							if(request.getParameter("tweleTask")!=null && !request.getParameter("tweleTask").equals("")){
								Byte tweleTaskScore=Byte.parseByte(request.getParameter("tweleTask"));
								zdt.setTweleTaskScore(tweleTaskScore);
							}
							if(request.getParameter("thirteenTask")!=null && !request.getParameter("thirteenTask").equals("")){
								Byte thirteenTaskScore=Byte.parseByte(request.getParameter("thirteenTask"));
								zdt.setThirteenTaskScore(thirteenTaskScore);
							}
							if(request.getParameter("fourteenTask")!=null && !request.getParameter("fourteenTask").equals("")){
								Byte fourteenTaskScore=Byte.parseByte(request.getParameter("fourteenTask"));
								zdt.setFourteenTaskScore(fourteenTaskScore);
							}
							if(request.getParameter("fifteenTask")!=null && !request.getParameter("fifteenTask").equals("")){
								Byte fifteenTaskScore=Byte.parseByte(request.getParameter("fifteenTask"));
								zdt.setFifteenTaskScore(fifteenTaskScore);
							}
							if(request.getParameter("sixteenTask")!=null && !request.getParameter("sixteenTask").equals("")){
								Byte sixteenTaskScore=Byte.parseByte(request.getParameter("sixteenTask"));
								zdt.setSixteenTaskScore(sixteenTaskScore);
							}
							if(request.getParameter("seventeenTask")!=null && !request.getParameter("seventeenTask").equals("")){
								Byte seventeenTaskScore=Byte.parseByte(request.getParameter("seventeenTask"));
								zdt.setSeventeenTaskScore(seventeenTaskScore);
							}
							if(request.getParameter("eighteenTask")!=null && !request.getParameter("eighteenTask").equals("")){
								Byte sixteenTaskScore=Byte.parseByte(request.getParameter("eighteenTask"));
								zdt.setSixteenTaskScore(sixteenTaskScore);
							}
							if(request.getParameter("ninteenTask")!=null && !request.getParameter("ninteenTask").equals("")){
								Byte ninteenTaskScore=Byte.parseByte(request.getParameter("ninteenTask"));
								zdt.setNinteenTaskScore(ninteenTaskScore);
							}
							if(request.getParameter("twentyTask")!=null && !request.getParameter("twentyTask").equals("")){
								Byte twentyTaskScore=Byte.parseByte(request.getParameter("twentyTask"));
								zdt.setTwentyTaskScore(twentyTaskScore);
							}
							if(request.getParameter("totalScore")!=null && !request.getParameter("totalScore").equals("")){
								Byte totalScore=Byte.parseByte(request.getParameter("totalScore"));
								zdt.setTotalScore(totalScore);
							}
							if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes")){
								zdt.setSignOff((byte) 1);
							}else{
								zdt.setSignOff((byte) 0);
							}
							HttpSession session		=	request.getSession(false);
							UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
							String genBy			=	user.getUserName()+"-";
							if(user.getEmpDetailsTbl()!=null){
								genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							}
							zdt.setGeneratedBy(genBy);
							zdt.setGeneratedDateTime(new Date(System.currentTimeMillis()));
							boolean saveFlag = false;
							synchronized (this) {
								zungDepressionId = dao.getZungDepressionId(request.getParameter("patientId"),request.getParameter("episodeId"));
								
								if(zungDepressionId!=null && zungDepressionId>0){
									message = "Zung Depression Note saved already by another person";
								}else{
									saveFlag = util.save(zdt);
									if(saveFlag){
										message = "Zung Depression Note Recorded successfully";
									}
								}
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
						}
					}catch(Exception e){
						log.error(e);
						e.printStackTrace();
						response.setContentType("text/html");
						response.getWriter().print(e.getMessage());
						return mapping.findForward("failure");
					}
				}
			  //End here
			  
			//Added by srikar for Psychiatric Notes
			  public ActionForward getZungDepressionNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
					log.info("-----: getZungDepressionNote Method :-----");
					try {
						String episodeId = request.getParameter("episodeId");
						String patientId = request.getParameter("patientId");
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						JsonArray array 				= 	new JsonArray();
						ZungDepressionTbl  zList = (ZungDepressionTbl)util.getObjectWithTwoConditions("ZungDepressionTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
						JsonObject row = null;
						if(zList!=null){
							row = new JsonObject();
							//PatientId
							if(zList.getPatientDetailsTbl()!=null){
								row.addProperty("patientId",zList.getPatientDetailsTbl().getPatientId());
							}else{
								row.addProperty("patientId","");
							}
							//EpisodeId
							if(zList.getEpisodeDetailsTbl()!=null){
								row.addProperty("episodeId",zList.getEpisodeDetailsTbl().getEpisodeId());
							}else{
								row.addProperty("episodeId","");
							}
							//zung depression Id
							if(zList.getZungDepressionId()!=null){
								row.addProperty("zungDepressionId",zList.getZungDepressionId());
							}else{
								row.addProperty("zungDepressionId","");
							}
							//score1
							if(zList.getFirstTaskScore()!= null){
								row.addProperty("firstTaskScore",zList.getFirstTaskScore());
							}else{
								row.addProperty("firstTaskScore","");
							}
							//score2
							if(zList.getSecondTaskScore()!= null){
								row.addProperty("secondTaskScore",zList.getSecondTaskScore());
							}else{
								row.addProperty("secondTaskScore","");
							}
							//score3
							if(zList.getThirdTaskScore()!= null){
								row.addProperty("thirdTaskScore",zList.getThirdTaskScore());
							}else{
								row.addProperty("thirdTaskScore","");
							}
							//score4
							if(zList.getFourthTaskScore()!= null){
								row.addProperty("fourthTaskScore",zList.getFourthTaskScore());
							}else{
								row.addProperty("fourthTaskScore","");
							}
							//score5
							if(zList.getFifthTaskScore()!= null){
								row.addProperty("fifthTaskScore",zList.getFifthTaskScore());
							}else{
								row.addProperty("fifthTaskScore","");
							}
							//score6
							if(zList.getSixthTaskScore()!= null){
								row.addProperty("sixthTaskScore",zList.getSixthTaskScore());
							}else{
								row.addProperty("sixthTaskScore","");
							}
							//score7
							if(zList.getSevenTaskScore()!= null){
								row.addProperty("sevenTaskScore",zList.getSevenTaskScore());
							}else{
								row.addProperty("sevenTaskScore","");
							}
							//score8
							if(zList.getEightTaskScore()!= null){
								row.addProperty("eightTaskScore",zList.getEightTaskScore());
							}else{
								row.addProperty("eightTaskScore","");
							}
							//score9
							if(zList.getNineTaskScore()!= null){
								row.addProperty("nineTaskScore",zList.getNineTaskScore());
							}else{
								row.addProperty("nineTaskScore","");
							}
							//score10
							if(zList.getTenTaskScore()!= null){
								row.addProperty("tenTaskScore",zList.getTenTaskScore());
							}else{
								row.addProperty("tenTaskScore","");
							}
							//score11
							if(zList.getElevenTaskScore()!= null){
								row.addProperty("elevenTaskScore",zList.getElevenTaskScore());
							}else{
								row.addProperty("elevenTaskScore","");
							}
							//score12
							if(zList.getTweleTaskScore()!= null){
								row.addProperty("tweleTaskScore",zList.getTweleTaskScore());
							}else{
								row.addProperty("tweleTaskScore","");
							}
							//score13
							if(zList.getThirteenTaskScore()!= null){
								row.addProperty("thirteenTaskScore",zList.getThirteenTaskScore());
							}else{
								row.addProperty("thirteenTaskScore","");
							}
							//score14
							if(zList.getFourteenTaskScore()!= null){
								row.addProperty("fourteenTaskScore",zList.getFourteenTaskScore());
							}else{
								row.addProperty("fourteenTaskScore","");
							}
							//score15 
							if(zList.getFifteenTaskScore()!= null){
								row.addProperty("fifteenTaskScore",zList.getFifteenTaskScore());
							}else{
								row.addProperty("fifteenTaskScore","");
							}
							if(zList.getSixteenTaskScore()!= null){
								row.addProperty("sixteenTaskScore",zList.getSixteenTaskScore());
							}else{
								row.addProperty("sixteenTaskScore","");
							}
							//score17
							if(zList.getSeventeenTaskScore()!= null){
								row.addProperty("seventeenTaskScore",zList.getSeventeenTaskScore());
							}else{
								row.addProperty("seventeenTaskScore","");
							}
							//score18
							if(zList.getEighteenTaskScore()!= null){
								row.addProperty("eighteenTaskScore",zList.getEighteenTaskScore());
							}else{
								row.addProperty("eighteenTaskScore","");
							}
							//score19
							if(zList.getNinteenTaskScore()!= null){
								row.addProperty("nineteenTaskScore",zList.getNinteenTaskScore());
							}else{
								row.addProperty("nineteenTaskScore","");
							}
							//score20
							if(zList.getTwentyTaskScore()!= null){
								row.addProperty("twentyTaskScore",zList.getTwentyTaskScore());
							}else{
								row.addProperty("twentyTaskScore","");
							}
							if(zList.getTotalScore()!= null){
								row.addProperty("totalScore",zList.getTotalScore());
							}else{
								row.addProperty("totalScore","");
							}
							if(zList.getSignOff()!= null){
								row.addProperty("signOff",zList.getSignOff());
							}else{
								row.addProperty("signOff","");
							}
							//generatedBy
							if(zList.getGeneratedBy()!= null){
								row.addProperty("generatedBy",zList.getGeneratedBy());
							}else{
								row.addProperty("generatedBy","");
							}
							//generated date
							if(zList.getGeneratedDateTime()!= null){
								row.addProperty("generatedDate",sdft.format(zList.getGeneratedDateTime()));
							}else{
								row.addProperty("generatedDate","");
							}
							array.add(row);
						}
						response.setContentType("text/html");
						response.getWriter().print("{\"ZungDepressionNote\":"+array.toString()+"}");
					    PrintWriter out 				= 	response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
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
			  //End here
			  
			  public ActionForward searchPatServicesfromOPtoIPtransfer(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
					
					Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
					JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
					//String episodeType= (String) request.getAttribute("episodeId");
					String sEcho 			= 	param.sEcho;    
					long pageNo				=	0;
					if(param.iDisplayStart==0){
						pageNo				=	1;
					}else{
						pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
					}
					EntityWithPageCount ep	=	dao.searchPatServicesfromOPtoIPtransfer(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
					list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
					int iTotalRecords; // total number of records (unfiltered)
					int iTotalDisplayRecords; //value will be set when code filters patient by keyword
					JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
					iTotalRecords 			= 	ep.getPageCount();//list.size();
					iTotalDisplayRecords 	= 	ep.getPageCount();
					try {
						JsonObject jsonResponse 		= 	new JsonObject();			
						jsonResponse.addProperty("sEcho", sEcho);
						jsonResponse.addProperty("iTotalRecords", iTotalRecords);
						jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
						JsonArray row 		=	null;
						if(list.size()>0){
							for(EpisodeServiceRenderedTbl ed : list) {
								row 			= 	new JsonArray();
								row.add(new JsonPrimitive(""));
								if(ed.getEpisodeDetailsTbl()!=null){
									row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getOrderId()!=null){
									row.add(new JsonPrimitive(ed.getOrderId()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getMasterMaterialGroupSpTbl()!=null){
									row.add(new JsonPrimitive(ed.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getMsMatServiceHeaderSpTbl()!=null){
									String docName="";
									if(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
										if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
											docName				=	docName+ed.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
										}
										if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
											docName				=	docName+" "+ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
										}
										if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
											docName				=	docName+" "+ed.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
										}
										if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
											docName				=	docName+" "+ed.getEmpDetailsTblOnBehalfOrderBy().getLastName();
										}
										if(!docName.equalsIgnoreCase("")){
											docName="("+docName+")";
										}
									}
									row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()+docName));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getMasterDepartmentTbl()!=null){
									row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDepartmentDesc()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getReasonForProcedures()!=null){
									row.add(new JsonPrimitive(ed.getReasonForProcedures()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getRemarks()!=null){
									row.add(new JsonPrimitive(ed.getRemarks()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getPageId()!=null){
									row.add(new JsonPrimitive(ed.getPageId()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getMasterMaterialGroupSpTbl()!=null){
									row.add(new JsonPrimitive(ed.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getMsMatServiceHeaderSpTbl()!=null){
									row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getMasterDepartmentTbl()!=null){
									row.add(new JsonPrimitive(ed.getMasterDepartmentTbl().getDeptId()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getGeneratedBy()!=null){
									row.add(new JsonPrimitive(ed.getGeneratedBy()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								if(ed.getGeneratedTime()!=null){
									row.add(new JsonPrimitive(sdfd.format(ed.getGeneratedTime())));
								}else{
									row.add(new JsonPrimitive(""));
								}
								
								row.add(new JsonPrimitive(""));
								if(ed.getServiceAvail()!=null){
									row.add(new JsonPrimitive(ed.getServiceAvail()));
								}else{
									row.add(new JsonPrimitive(""));
								}
								ed.getEpisodeDetailsTbl().getSignOfTime();
								row.add(new JsonPrimitive(""));
								data.add(row);
							}
						}
						
						list.clear();
						jsonResponse.add("aaData", data);
						response.getWriter().print(jsonResponse.toString());
						response.setContentType("text/html");
					    PrintWriter out 				= 	response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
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
			  
			  // ADDED by Anuilkumar for CoviCheckList
			  public ActionForward saveCoviCheckListForPdf(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
					HttpSession sessionL						=	request.getSession(false);
					UserProfilesTbl userL					=	(UserProfilesTbl)sessionL.getAttribute("LoginDetails");
					String patientId="";
					String episodeId="";
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") )
					{
						patientId    =  request.getParameter("patientId").toString();
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("") )
					{
						episodeId    =  request.getParameter("episodeId").toString();
					}
					
					try{
						CovidScreenTbl covScTbl= new CovidScreenTbl();	
						if(patientId!=null && episodeId!=null){
							covScTbl=(CovidScreenTbl)util.getObjectWithTwoConditionsUniqueResult("CovidScreenTbl","episodeDetailsTbl.episodeId", episodeId,"","");
						}	
						String fName="";
						String pTitle="";
						String lName="";
						String patName="";
						String age="";
						String genderSingleL="";
						String genderDesc="";
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getMasterTitleTbl()!=null && covScTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							pTitle	=	covScTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(covScTbl.getPatientDetailsTbl()!=null && covScTbl.getPatientDetailsTbl().getFirstName()!=null){
							fName	=	covScTbl.getPatientDetailsTbl().getFirstName();
							fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
						}if( covScTbl.getPatientDetailsTbl()!=null && covScTbl.getPatientDetailsTbl().getLastName()!=null){
							lName	=	 covScTbl.getPatientDetailsTbl().getLastName();
						}
						patName	=	pTitle+" "+fName+" "+lName;	
						
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getDob()!=null){
							String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(covScTbl.getPatientDetailsTbl().getDob()));
							if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
								String[] splited = agefull.split("Y");//Split the string by spaces
								if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
									age	=	splited[0]+"Y";
								}
							}else{
								age	=	agefull;
							}
						}
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							genderDesc	=	covScTbl.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							if(genderDesc.equalsIgnoreCase("Male")){
								genderSingleL	=	"M";
							}else{
								genderSingleL	=	"F";
							}
						}
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str1 				=	 request.getRealPath("/");
						String str="";
						Path path3 =Paths.get(".");
						boolean flagExe=true;
						String envPath=System.getenv("HMIS_REPORTS_LOC");
						if(envPath!=null && !envPath.equals("")){boolean isEmpDependent	 = false;// true if not an direct employee
						String parentEmpId		 = null;
						//Added By Vignesh Korvi@Dependency Patient's data documents uploading in server reports.
						
						PatientDetailsTbl doc	 =	null;
						EpisodeDetailsTbl epdtbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
						/*ArrayList<PatientDetailsTbl> depEmpList=(ArrayList<PatientDetailsTbl>)util.tableDetails("PatientDetailsTbl", "depEmpId", patientId);
						Iterator dept=depEmpList.iterator();
						while(dept.hasNext()){
							doc=(PatientDetailsTbl)dept.next();
						}*/
						if(epdtbl.getPatientDetailsTbl().getDepEmpId()!=null && !epdtbl.getPatientDetailsTbl().getDepEmpId().equalsIgnoreCase("")){
							isEmpDependent = true;
							parentEmpId	   = epdtbl.getPatientDetailsTbl().getDepEmpId();
						}
						
						episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(epdtbl.getGeneratedDate());
						if(isEmpDependent){
							Path path = Paths.get(envPath+"/");
							Path path1 = Paths.get(envPath+"/"+parentEmpId);
							Path path1a = Paths.get(envPath+"/"+parentEmpId+"/"+patientId);
							Path path2 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId);
							path3 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId+"/Certificates");
							if (!Files.exists(path)) {
								Files.createDirectory(path);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 0");
							} 
							if(!Files.exists(path1)) {
								Files.createDirectory(path1);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1");
							}
							if(!Files.exists(path1a)) {
								Files.createDirectory(path1a);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1a");
							}
							if(!Files.exists(path2)){
					        	Files.createDirectory(path2);
					        }else{
					        	System.out.println("REPORTS DIRECTORY ELSE 2");
					        }
							if(!Files.exists(path3)){
								Files.createDirectory(path3);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 3");
							}
						}else{

							Path path = Paths.get(envPath+"/");
							Path path1 = Paths.get(envPath+"/"+patientId);
							Path path1a = Paths.get(envPath+"/"+patientId+"/"+patientId);
							Path path2 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId);
							path3 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId+"/Certificates");
							if (!Files.exists(path)) {
								Files.createDirectory(path);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 0");
							} 
							if(!Files.exists(path1)) {
								Files.createDirectory(path1);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1");
							}
							if(!Files.exists(path1a)) {
								Files.createDirectory(path1a);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1a");
							}
							if(!Files.exists(path2)){
					        	Files.createDirectory(path2);
					        }else{
					        	System.out.println("REPORTS DIRECTORY ELSE 2");
					        }
							if(!Files.exists(path3)){
								Files.createDirectory(path3);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 3");
							}
							
						}
					}else{
						flagExe=false;
						
					}
							if(flagExe)
							str = path3 + "/CovidScreenChecklist"+"_"+episodeId+".pdf";
							str1 					=	 str1+"/Prints/CovidScreenChecklist_"+episodeId+".pdf";
						if(flagExe)
						PdfWriter.getInstance(document,new FileOutputStream(str));
						PdfWriter.getInstance(document,new FileOutputStream(str1));
						document.open();
					
						//document.add(new Paragraph("\n"));
						float[] widthsH={0.15f,0.35f,0.1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				        
				        float[] headerWidths={1f};
						PdfPTable taHead = new PdfPTable(headerWidths);
						taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						taHead.setWidthPercentage(100);
						//Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						PdfPCell cellHeader = new PdfPCell();
						PdfPTable taHeader = new PdfPTable(1);
				    	Image qrimgHead;
				    	//Rahiman code start here
						if(userL.getMasterLocationTbl().getLocationId() == 1001){
							qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						}else{
							qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						}
						//Rahiman code end here
						//qrimgF.scaleToFit(50, 50);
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
							
							Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							
							
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							//n1M1.addElement(pa1);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
						    //document.add(new Paragraph("\n"));
						    
				        document.add(tableH);
				       
						
				        document.add(new Paragraph("\n"));
				        document.add(new Paragraph("\n"));
				        
						float[] widths={0.20f,0.28f,0.20f,0.32f};
						//float[] widths1={0.32f,0.68f};
						float[] widths1={0.45f,0.05f,0.50f};
						
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.getDefaultCell().disableBorderSide(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Gender:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+genderSingleL,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						PdfPCell  c1 = new PdfPCell(new Paragraph("Admission No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Visit Type:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null){
							String visitType="";
							if(covScTbl.getEpisodeDetailsTbl().getEpisodeType()!=null && covScTbl.getEpisodeDetailsTbl().getEpisodeType().equals("hlck")){
								visitType="Health Check";
							}else{
								visitType =covScTbl.getEpisodeDetailsTbl().getEpisodeType();
							}
							c4 = new PdfPCell(new Paragraph(""+visitType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						}else{
							c4 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						}
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						
						PdfPCell  dd1 = new PdfPCell(new Paragraph("Speciality:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  dd2 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null && covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null)
							dd2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						else
							dd2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  dd3 = new PdfPCell(new Paragraph("Consultant:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  dd4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null && covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null)
							dd4 = new PdfPCell(new Paragraph("Dr."+covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getFirstName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(dd1);
						table.addCell(dd2);
						table.addCell(dd3);
						table.addCell(dd4);
						
						PdfPCell  e1 = new PdfPCell(new Paragraph("Admission Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null)
							e2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getGeneratedTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("Regd.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null)
							e4 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						
						String dj="";
						String empNo="";
						String dept="";
						String bloodGp="";
						String design="";
						String address=" ";
						if(covScTbl.getPatientDetailsTbl()!=null){
							if(covScTbl.getPatientDetailsTbl().getCorrHsno()!=null ){
								address=covScTbl.getPatientDetailsTbl().getCorrHsno();
							}
							if(covScTbl.getPatientDetailsTbl().getCorrCity()!=null ){
								if(address!=null && !address.equals("")){
								address=address +","+ covScTbl.getPatientDetailsTbl().getCorrCity();
								}else{
									address=covScTbl.getPatientDetailsTbl().getCorrCity();
								}
							}
							/*if( covScTbl.getPatientDetailsTbl().getEmpDateOfJoin()!=null){
								dj=covScTbl.getPatientDetailsTbl().getEmpDateOfJoin().toString().substring(0,10);
							}
							if(covScTbl.getPatientDetailsTbl().getEmpPassNo()!=null){
								empNo=covScTbl.getPatientDetailsTbl().getEmpPassNo();
							}
							if(covScTbl.getPatientDetailsTbl().getEmpMasterDepartmentTbl()!=null){
								dept=covScTbl.getPatientDetailsTbl().getEmpMasterDepartmentTbl().getEmpMasterDepartmentDesc();
							}
							if(covScTbl.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null){
								bloodGp=covScTbl.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc();
							}
							if(covScTbl.getPatientDetailsTbl().getEmpDesignation()!=null){
								design=covScTbl.getPatientDetailsTbl().getEmpDesignation();
							}*/
						}
							
						PdfPCell  f1 = new PdfPCell(new Paragraph("Date Of Joining :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f2 = new PdfPCell(new Paragraph(""+dj,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f3 = new PdfPCell(new Paragraph("Emp No/Dept:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f4 = new PdfPCell(new Paragraph(""+empNo+"/"+dept,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(f3);
						table.addCell(f4);
						
						PdfPCell  f11 = new PdfPCell(new Paragraph("Address :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f22 = new PdfPCell(new Paragraph(""+address,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f33 = new PdfPCell(new Paragraph("Blood Group :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f44 = new PdfPCell(new Paragraph(""+bloodGp,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(f11);
						table.addCell(f22);
						table.addCell(f33);
						table.addCell(f44);
						
						/*PdfPCell  f111 = new PdfPCell(new Paragraph("Address :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f221= new PdfPCell(new Paragraph(""+address,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						
						table.addCell(f111);
						table.addCell(f221);*/
						
						document.add(table);
						
						 Paragraph pForm			=	new Paragraph("");
					        	pForm			=	new Paragraph("COVID SCREENING CHECK-LIST" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
					        pForm.setAlignment(Paragraph.ALIGN_CENTER);
							document.add(pForm);
						document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						Paragraph d1 =	new Paragraph("History of travel",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d2 =	new Paragraph();
						Paragraph dc1 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getHisTraFlag()!=null)
							d2 =	new Paragraph(covScTbl.getHisTraFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getHistoryOfTravel()!=null && !covScTbl.getHistoryOfTravel().equals("")){
							table1.addCell(d1);
							table1.addCell(dc1);
							table1.addCell(d2);
						}
						
						document.add(table1);
						//traveling date and place
						PdfPTable table1T = new PdfPTable(widths1);
						table1T.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1T.setWidthPercentage(100);
						Paragraph d1T =	new Paragraph("Travel Place",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d2T =	new Paragraph();
						Paragraph dc1T =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						String travelDate="";
						if(covScTbl.getTravelDate()!=null){
							travelDate=covScTbl.getTravelDate().toString().substring(0,10);
						}
						if(covScTbl!=null && covScTbl.getHistoryOfTravel()!=null)
							d2T =	new Paragraph(""+covScTbl.getHistoryOfTravel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d3T =	new Paragraph("Travel end Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d4T =	new Paragraph();
						Paragraph dc2T =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && travelDate!=null)
							d4T =	new Paragraph(""+travelDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d4T =	new Paragraph(""+covScTbl.getAnyCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2T.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getHisTraFlag()!=null && covScTbl.getHisTraFlag().equals("Yes")){
						if(covScTbl.getHistoryOfTravel()!=null && !covScTbl.getHistoryOfTravel().equals("")){
							table1T.addCell(d1T);
							table1T.addCell(dc1T);
							table1T.addCell(d2T);
						}
						if(travelDate!=null && !travelDate.equals("")){
							table1T.addCell(d3T);
							table1T.addCell(dc2T);
							table1T.addCell(d4T);
						}
						}
						document.add(table1T);
						
						//document.add(new Paragraph("\n"));
						
						PdfPTable table1H = new PdfPTable(widths1);
						table1H.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1H.setWidthPercentage(100);
						Paragraph d3H =	new Paragraph("Any COVID testing was done prior or was a COVID positive patient",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d4H =	new Paragraph();
						Paragraph dc2H =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getAnyCovidTesting()!=null)
							d4H =	new Paragraph(covScTbl.getAnyCovidFlag()+","+covScTbl.getAnyCovidTesting(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d4H =	new Paragraph(""+covScTbl.getAnyCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if((covScTbl.getAnyCovidTesting()!=null && !covScTbl.getAnyCovidTesting().equals("")) || (covScTbl.getAnyCovidFlag()!=null && !covScTbl.getAnyCovidFlag().equals(""))){
							table1H.addCell(d3H);
							table1H.addCell(dc2H);
							table1H.addCell(d4H);
						}
						document.add(table1H);
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table10 = new PdfPTable(widths1);
						table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table10.setWidthPercentage(100);
						Paragraph d10 =	new Paragraph("Contact with COVID-19 positive cases",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d20 =	new Paragraph();
						Paragraph dc10 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getContactWithCovid()!=null)
							d20 =	new Paragraph(covScTbl.getContCovidFlag()+","+covScTbl.getContactWithCovid(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d20 =	new Paragraph(""+covScTbl.getContCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d30 =	new Paragraph("Whether stayed under same roof where COVID-19 positve case was quarantine or as a caretaker of COVID-19 positive case",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d40 =	new Paragraph();
						Paragraph dc20 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getQuarantienedCareTaker()!=null)
							d40 =	new Paragraph(covScTbl.getStayCovidPatFlag()+","+covScTbl.getQuarantienedCareTaker(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d40 =	new Paragraph(""+covScTbl.getStayCovidPatFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getContactWithCovid()!=null && !covScTbl.getContactWithCovid().equals("")) || (covScTbl.getContCovidFlag()!=null && !covScTbl.getContCovidFlag().equals(""))){
							table10.addCell(d10);
							table10.addCell(dc10);
							table10.addCell(d20);
						}
						if((covScTbl.getQuarantienedCareTaker()!=null && !covScTbl.getQuarantienedCareTaker().equals("")) || (covScTbl.getStayCovidPatFlag()!=null && !covScTbl.getStayCovidPatFlag().equals(""))){
							table10.addCell(d30);
							table10.addCell(dc20);
							table10.addCell(d40);
						}
						document.add(table10);
						
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table11 = new PdfPTable(widths1);
						table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11.setWidthPercentage(100);
						Paragraph d11 =	new Paragraph("Contact with any forgien traveler",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d21 =	new Paragraph();
						Paragraph dc11 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getForeignTraveler()!=null)
							d21 =	new Paragraph(covScTbl.getConForgienFlag()+","+covScTbl.getForeignTraveler(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d21 =	new Paragraph(""+covScTbl.getConForgienFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						document.add(new Paragraph("\n"));
						float[] widths1H={1f};
						PdfPTable table11H = new PdfPTable(widths1H);
						table11H.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11H.setWidthPercentage(100);
						Paragraph d11Head =	new Paragraph("Clinical Signs & Symptoms",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
						d11Head.setAlignment(Paragraph.ALIGN_LEFT);
						table11H.addCell(d11Head);
						document.add(table11H);
						//document.add(new Paragraph("\n"));
						Paragraph d31 =	new Paragraph("Fever",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d41 =	new Paragraph();
						Paragraph dc21 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getFever()!=null)
							d41 =	new Paragraph(covScTbl.getFeverFlag()+","+covScTbl.getFever(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d41 =	new Paragraph(""+covScTbl.getFeverFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d21.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getForeignTraveler()!=null && !covScTbl.getForeignTraveler().equals("")) || (covScTbl.getConForgienFlag()!=null && !covScTbl.getConForgienFlag().equals(""))){
							table11.addCell(d11);
							table11.addCell(dc11);
							table11.addCell(d21);
						}
						if((covScTbl.getFever()!=null && !covScTbl.getFever().equals("")) || (covScTbl.getFeverFlag()!=null && !covScTbl.getFeverFlag().equals(""))){
							table11.addCell(d31);
							table11.addCell(dc21);
							table11.addCell(d41);
						}
						document.add(table11);

						PdfPTable table12 = new PdfPTable(widths1);
						table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table12.setWidthPercentage(100);
						Paragraph d12 =	new Paragraph("Dry cought",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d22 =	new Paragraph();
						Paragraph dc12 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getDryCough()!=null)
							d22 =	new Paragraph(covScTbl.getDryCoughFlag()+","+covScTbl.getDryCough(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d22 =	new Paragraph(""+covScTbl.getDryCoughFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d32 =	new Paragraph("Running nose",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d42 =	new Paragraph();
						Paragraph dc22 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getRunningNose()!=null)
							d42 =	new Paragraph(covScTbl.getRunNoseFlag()+","+covScTbl.getRunningNose(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d42 =	new Paragraph(""+covScTbl.getRunNoseFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getDryCough()!=null && !covScTbl.getDryCough().equals("")) || (covScTbl.getDryCoughFlag()!=null && !covScTbl.getDryCoughFlag().equals(""))){
							table12.addCell(d12);
							table12.addCell(dc12);
							table12.addCell(d22);
						}
						if(covScTbl.getRunningNose()!=null && !covScTbl.getRunningNose().equals("")|| (covScTbl.getRunNoseFlag()!=null && !covScTbl.getRunNoseFlag().equals(""))){
							table12.addCell(d32);
							table12.addCell(dc22);
							table12.addCell(d42);
						}
						document.add(table12);
						
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table13 = new PdfPTable(widths1);
						table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table13.setWidthPercentage(100);
						Paragraph d13 =	new Paragraph("Sore Throat",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d23 =	new Paragraph();
						Paragraph dc13 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getSoreThroat()!=null)
							d23 =	new Paragraph(covScTbl.getSoreThroFlag()+","+covScTbl.getSoreThroat(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d23 =	new Paragraph(""+covScTbl.getSoreThroFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d33 =	new Paragraph("Shortness of breath",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d43 =	new Paragraph();
						Paragraph dc23 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getShortnessOfBreath()!=null)
							d43 =	new Paragraph(covScTbl.getShortBreatFlag()+","+covScTbl.getShortnessOfBreath(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d43 =	new Paragraph(""+covScTbl.getShortBreatFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d23.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getSoreThroat()!=null && !covScTbl.getSoreThroat().equals(""))|| (covScTbl.getSoreThroFlag()!=null && !covScTbl.getSoreThroFlag().equals(""))){
							table13.addCell(d13);
							table13.addCell(dc13);
							table13.addCell(d23);
						}
						if((covScTbl.getShortnessOfBreath()!=null && !covScTbl.getShortnessOfBreath().equals("")) || (covScTbl.getShortBreatFlag()!=null && !covScTbl.getShortBreatFlag().equals(""))){
							table13.addCell(d33);
							table13.addCell(dc23);
							table13.addCell(d43);
						}
						document.add(table13);
						
						PdfPTable table14 = new PdfPTable(widths1);
						table14.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table14.setWidthPercentage(100);
						Paragraph d14 =	new Paragraph("Temperature",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d24 =	new Paragraph();
						Paragraph dc14 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getTemperature()!=null)
							d24 =	new Paragraph(""+covScTbl.getTemperature()+"/F",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d34 =	new Paragraph("SPO2",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d44 =	new Paragraph();
						Paragraph dc24 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getSpo2()!=null)
							d44 =	new Paragraph(""+covScTbl.getSpo2()+"/%",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d24.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getTemperature()!=null && !covScTbl.getTemperature().equals("")){
							table14.addCell(d14);
							table14.addCell(dc14);
							table14.addCell(d24);
						}
						if(covScTbl.getSpo2()!=null && !covScTbl.getSpo2().equals("")){
							table14.addCell(d34);
							table14.addCell(dc24);
							table14.addCell(d44);
						}
						document.add(table14);
						
						PdfPTable table15 = new PdfPTable(widths1);
						table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table15.setWidthPercentage(100);
						Paragraph d15 =	new Paragraph("PR",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d25 =	new Paragraph();
						Paragraph dc15 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getPrBox()!=null)
							d25 =	new Paragraph(""+covScTbl.getPrBox()+"/pmt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d25.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getPrBox()!=null && !covScTbl.getPrBox().equals("")){
							table15.addCell(d15);
							table15.addCell(dc15);
							table15.addCell(d25);
						}
						document.add(table15);
						
						byte[] secLvlAuthSig = null;
						HttpSession session				=	request.getSession(false);
						UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy					=	user.getUserName()+"-";
						String digiSign="";
						if(user.getEmpDetailsTbl()!=null){
							//genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							digiSign = util.getDoctorFullName(user.getEmpDetailsTbl());
						}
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
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						 if(user.getEmpDetailsTbl().getDigitalSignature()!=null){
								secLvlAuthSig=user.getEmpDetailsTbl().getDigitalSignature();
							}
						 if(covScTbl.getSignOff()!=null && (covScTbl.getSignOff().equalsIgnoreCase("1")|| covScTbl.getSignOff().equals("1"))){ 
						 float[] widthsDR1={1f};
						 PdfPTable table41 = new PdfPTable(widthsDR1);
							table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table41.setWidthPercentage(100);
							if(secLvlAuthSig != null && secLvlAuthSig.length>0){
								Image qrimg	    					=	Image.getInstance(secLvlAuthSig);
								qrimg.scaleToFit(90, 70);
								qrimg.setAlignment(Image.ALIGN_RIGHT);
								PdfPCell n11HHImg = new PdfPCell();
								//n11HHImg.setColspan(2);
								n11HHImg.setBorder(PdfPCell.NO_BORDER);
						    	n11HHImg.setFixedHeight(50f);
						    	n11HHImg.addElement(qrimg);
						    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						    	table41.addCell(n11HHImg);
							}else{
								table41.addCell("");
							}
							PdfPCell n1GN13 =new PdfPCell(new Paragraph("\n"));
							n1GN13.setBorder(PdfPCell.NO_BORDER);
							n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table41.addCell(n1GN13);
							document.add(table41);
							
							Paragraph pForm2			=	new Paragraph("");
				        	pForm2			=	new Paragraph(digiSign,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.NORMAL,Color.BLACK));
				        	pForm2.setAlignment(Paragraph.ALIGN_RIGHT);
				        	document.add(pForm2);
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
							 float[] widths11={1f};
							PdfPTable table1N15 = new PdfPTable(widths11);
							table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table1N15.setWidthPercentage(100);
							Paragraph d1N15 =	new Paragraph("This Note Is Electronically Signed By :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
							d1N15.setAlignment(Paragraph.ALIGN_LEFT);
							table1N15.addCell(d1N15);
							document.add(table1N15);
						 }else{
							 	document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								float[] widths11={1f};
								PdfPTable table1N15 = new PdfPTable(widths11);
								table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table1N15.setWidthPercentage(100);
								Paragraph d1N15 =	new Paragraph("This Note Is Electronically Recorded By :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								d1N15.setAlignment(Paragraph.ALIGN_LEFT);
								table1N15.addCell(d1N15);
								document.add(table1N15);
							}
							document.close();
					}catch(Exception e){
						util.printStackTraceMessage(e);
						log.error(e);
					}
					return mapping.findForward("SUCCESS");
				}
			  
			  //Added By Anil kumar s for the covide .
			  
			  public ActionForward getCovidNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
					log.info("-----: getPhysiotherapyNote Method :-----");
					try {
						String episodeId 		= request.getParameter("episodeId");
						String patientId 		= request.getParameter("patientId");
						SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
						JsonArray array 		= 	new JsonArray();
						CovidScreenTbl  plist = (CovidScreenTbl)util.getObjectWithTwoConditions("CovidScreenTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
						JsonObject row = null;
						if(plist!=null){
							row = new JsonObject();
							//PatientId
							if(plist.getPatientDetailsTbl()!=null){
								row.addProperty("patientId",plist.getPatientDetailsTbl().getPatientId());
							}else{
								row.addProperty("patientId","");
							}
							//EpisodeId
							if(plist.getEpisodeDetailsTbl()!=null){
								row.addProperty("episodeId",plist.getEpisodeDetailsTbl().getEpisodeId());
							}else{
								row.addProperty("episodeId","");
							}
							//physioId
							if(plist.getCovidScreenId()!=0){
								row.addProperty("getCovidScreenId",plist.getCovidScreenId());
							}else{
								row.addProperty("getCovidScreenId","");
							}
							//rankinScaleDrop
							if(plist.getTravelDate()!=null && !plist.getTravelDate().equals("")){
								row.addProperty("getTravelDate",sdf.format(plist.getTravelDate()));
							}else{
								row.addProperty("getTravelDate","");
							}
							//speech
							if(plist.getSoreThroat()!=null && !plist.getSoreThroat().equals("")){
								row.addProperty("getSoreThroat",plist.getSoreThroat());
							}else{
								row.addProperty("getSoreThroat","");
							}
							
							//SignOff
							if(plist.getSignOff()!=null){
								row.addProperty("signOff",plist.getSignOff());
							}else{
								row.addProperty("signOff","");
							}
							//genDate
							if(plist.getGeneratedBy()!=null && !plist.getGeneratedBy().equals("")){
								row.addProperty("getGeneratedBy",plist.getGeneratedBy());
							}else{
								row.addProperty("getGeneratedBy","");
							}
							//genTime
							if(plist.getGeneratedDate()!=null){
								row.addProperty("getGeneratedDate",sdft.format(plist.getGeneratedDate()));
							}else{
								row.addProperty("getGeneratedDate","");
							}
							if(plist.getHistoryOfTravel()!=null && !plist.getHistoryOfTravel().equals("")){
								row.addProperty("getHistoryOfTravel",plist.getHistoryOfTravel());
							}else{
								row.addProperty("getHistoryOfTravel","");
							}
							if(plist.getAnyCovidTesting()!=null && !plist.getAnyCovidTesting().equals("")){
								row.addProperty("getAnyCovidTesting",plist.getAnyCovidTesting());
							}else{
								row.addProperty("getAnyCovidTesting","");
							}
							if(plist.getContactWithCovid()!=null && !plist.getContactWithCovid().equals("")){
								row.addProperty("getContactWithCovid",plist.getContactWithCovid());
							}else{
								row.addProperty("getContactWithCovid","");
							}
							if(plist.getQuarantienedCareTaker()!=null && !plist.getQuarantienedCareTaker().equals("")){
								row.addProperty("getQuarantienedCareTaker",plist.getQuarantienedCareTaker());
							}else{
								row.addProperty("getQuarantienedCareTaker","");
							}
							if(plist.getForeignTraveler()!=null && !plist.getForeignTraveler().equals("")){
								row.addProperty("getForeignTraveler",plist.getForeignTraveler());
							}else{
								row.addProperty("getForeignTraveler","");
							}
							if(plist.getFever()!=null && !plist.getFever().equals("")){
								row.addProperty("getFever",plist.getFever());
							}else{
								row.addProperty("getFever","");
							}
							if(plist.getDryCough()!=null && !plist.getDryCough().equals("")){
								row.addProperty("getDryCough",plist.getDryCough());
							}else{
								row.addProperty("getDryCough","");
							}
							if(plist.getRunningNose()!=null && !plist.getRunningNose().equals("")){
								row.addProperty("getRunningNose",plist.getRunningNose());
							}else{
								row.addProperty("getRunningNose","");
							}
							if(plist.getShortnessOfBreath()!=null && !plist.getShortnessOfBreath().equals("")){
								row.addProperty("getShortnessOfBreath",plist.getShortnessOfBreath());
							}else{
								row.addProperty("getShortnessOfBreath","");
							}
							if(plist.getTemperature()!=null && !plist.getTemperature().equals("")){
								row.addProperty("getTemperature",plist.getTemperature());
							}else{
								row.addProperty("getTemperature","");
							}
							if(plist.getSpo2()!=null && !plist.getSpo2().equals("")){
								row.addProperty("getSpo2",plist.getSpo2());
							}else{
								row.addProperty("getSpo2","");
							}
							if(plist.getPrBox()!=null && !plist.getPrBox().equals("")){
								row.addProperty("getPrBox",plist.getPrBox());
							}else{
								row.addProperty("getPrBox","");
							}
							if(plist.getDoctorSign()!=null && !plist.getDoctorSign().equals("")){
								row.addProperty("getDoctorSign",plist.getDoctorSign());
							}else{
								row.addProperty("getDoctorSign","");
							}
							//load for yes or no data
							if(plist.getHisTraFlag()!=null && !plist.getHisTraFlag().equals("")){
								row.addProperty("field",plist.getHisTraFlag());
							}else{
								row.addProperty("field","");
							}
							if(plist.getAnyCovidFlag()!=null && !plist.getAnyCovidFlag().equals("")){
								row.addProperty("field1",plist.getAnyCovidFlag());
							}else{
								row.addProperty("field1","");
							}
							if(plist.getContCovidFlag()!=null && !plist.getContCovidFlag().equals("")){
								row.addProperty("field2",plist.getContCovidFlag());
							}else{
								row.addProperty("field2","");
							}
							if(plist.getStayCovidPatFlag()!=null && !plist.getStayCovidPatFlag().equals("")){
								row.addProperty("field3",plist.getStayCovidPatFlag());
							}else{
								row.addProperty("field3","");
							}
							if(plist.getConForgienFlag()!=null && !plist.getConForgienFlag().equals("")){
								row.addProperty("field4",plist.getConForgienFlag());
							}else{
								row.addProperty("field4","");
							}
							if(plist.getShortBreatFlag()!=null && !plist.getShortBreatFlag().equals("")){
								row.addProperty("field5",plist.getShortBreatFlag());
							}else{
								row.addProperty("field5","");
							}
							if(plist.getSoreThroFlag()!=null && !plist.getSoreThroFlag().equals("")){
								row.addProperty("field6",plist.getSoreThroFlag());
							}else{
								row.addProperty("field6","");
							}
							if(plist.getRunNoseFlag()!=null && !plist.getRunNoseFlag().equals("")){
								row.addProperty("field7",plist.getRunNoseFlag());
							}else{
								row.addProperty("field7","");
							}
							if(plist.getDryCoughFlag()!=null && !plist.getDryCoughFlag().equals("")){
								row.addProperty("field8",plist.getDryCoughFlag());
							}else{
								row.addProperty("field8","");
							}
							if(plist.getFeverFlag()!=null && !plist.getFeverFlag().equals("")){
								row.addProperty("field10",plist.getFeverFlag());
							}else{
								row.addProperty("field10","");
							}
							
							array.add(row);
						}
						response.setContentType("text/html");
						response.getWriter().print("{\"physiotherapyNote\":"+array.toString()+"}");
					    PrintWriter out 				= 	response.getWriter();
					    out.flush();
					    if(!response.isCommitted()){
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
			  // Added by Anil kumar for covide screen.
			  
	public ActionForward saveCovidCheckList(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			log.info("---: saveCovidCheckList method :---");
             try {
				String message			    = "failure";
				String patientId 		    = "";
				String episodeId 		    = "";
				String episodeOnly 			= "";
				Integer covidScreenId		= 0;
				SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
				PatientDetailsTbl pat 		= null;
				EpisodeDetailsTbl episode 	= null;
				
				covidScreenId = dao.getCovidScreenId(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(covidScreenId!=null && covidScreenId!=0){
					//Update scenerio
					
					CovidScreenTbl csTbl = (CovidScreenTbl) form;
					
					
					if(request.getParameter("covidScreenId")!=null && !request.getParameter("covidScreenId").equals("")){
						csTbl.setCovidScreenId(Integer.parseInt(request.getParameter("covidScreenId")));
					}else{
						csTbl.setCovidScreenId(covidScreenId);
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					csTbl.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					csTbl.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						csTbl.setSignOff("1");
					}else{
						csTbl.setSignOff("0");
					}
					/*if(request.getParameter("radio1")!=null && !request.getParameter("radio1").equals("")){
					   csTbl.setHistoryOfTravel("1");
					}else{
						csTbl.setHistoryOfTravel("0");
					}*/
					if(request.getParameter("placeBox")!=null && !request.getParameter("placeBox").equals("")){
						   csTbl.setHistoryOfTravel(request.getParameter("placeBox"));
					}
					//yes or no data
					if(request.getParameter("field")!=null && !request.getParameter("field").equals("")){
						   csTbl.setHisTraFlag(request.getParameter("field"));
					}
					if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
						   csTbl.setAnyCovidFlag(request.getParameter("field1"));
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						   csTbl.setContCovidFlag(request.getParameter("field2"));
					}
					if(request.getParameter("field3")!=null && !request.getParameter("field3").equals("")){
						   csTbl.setStayCovidPatFlag(request.getParameter("field3"));
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						   csTbl.setConForgienFlag(request.getParameter("field10"));
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						   csTbl.setDryCoughFlag(request.getParameter("field5"));
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						   csTbl.setRunNoseFlag(request.getParameter("field6"));
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						   csTbl.setSoreThroFlag(request.getParameter("field7"));
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						   csTbl.setShortBreatFlag(request.getParameter("field8"));
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						   csTbl.setFeverFlag(request.getParameter("field4"));
					}
					if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
						   csTbl.setTravelDate(new Date(request.getParameter("dateBox")));
					}
					if(request.getParameter("AnyCovidTesting")!=null && !request.getParameter("AnyCovidTesting").equals("")){
						   csTbl.setAnyCovidTesting(request.getParameter("AnyCovidTesting"));
					}
					if(request.getParameter("ContactWithCovid")!=null && !request.getParameter("ContactWithCovid").equals("")){
						   csTbl.setContactWithCovid(request.getParameter("ContactWithCovid"));
					}
					if(request.getParameter("QuarantienedCareTaker")!=null && !request.getParameter("QuarantienedCareTaker").equals("")){
						   csTbl.setQuarantienedCareTaker(request.getParameter("QuarantienedCareTaker"));
					}
					if(request.getParameter("ForeignTraveler")!=null && !request.getParameter("ForeignTraveler").equals("")){
						   csTbl.setForeignTraveler(request.getParameter("ForeignTraveler"));
					}
					if(request.getParameter("Fever")!=null && !request.getParameter("Fever").equals("")){
						   csTbl.setFever(request.getParameter("Fever"));
					}
					if(request.getParameter("DryCough")!=null && !request.getParameter("DryCough").equals("")){
						   csTbl.setDryCough(request.getParameter("DryCough"));
					}
					if(request.getParameter("RunningNose")!=null && !request.getParameter("RunningNose").equals("")){
						   csTbl.setRunningNose(request.getParameter("RunningNose"));
					}
					if(request.getParameter("SoreThroat")!=null && !request.getParameter("SoreThroat").equals("")){
						   csTbl.setSoreThroat(request.getParameter("SoreThroat"));
					}
					if(request.getParameter("ShortnessOfBreath")!=null && !request.getParameter("ShortnessOfBreath").equals("")){
						   csTbl.setShortnessOfBreath(request.getParameter("ShortnessOfBreath"));
					}
					if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
						csTbl.setTemperature(Double.parseDouble(request.getParameter("temp")));
					}
					if(request.getParameter("sp02")!=null && !request.getParameter("sp02").equals("")){
						csTbl.setSpo2(request.getParameter("sp02"));
					}
					if(request.getParameter("prBox")!=null && !request.getParameter("prBox").equals("")){
						csTbl.setPrBox(request.getParameter("prBox"));
					}
					if(request.getParameter("doctorSign")!=null && !request.getParameter("doctorSign").equals("")){
						csTbl.setDoctorSign(request.getParameter("doctorSign"));
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					String digiSign="";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						digiSign = util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					csTbl.setGeneratedBy(genBy);
					csTbl.setGeneratedDate(new Date(System.currentTimeMillis()));			
					boolean updateFlag = util.update(csTbl);
					if(updateFlag){
						if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
							message= "Covid Screen Checklist SignOff Successfully";
						}else{
							message= "Covid Screen Checklist Recorded Successfully";
						}
					}
					try{
						CovidScreenTbl covScTbl= new CovidScreenTbl();	
						if(patientId!=null && episodeId!=null){
							covScTbl=(CovidScreenTbl)util.getObjectWithTwoConditionsUniqueResult("CovidScreenTbl","episodeDetailsTbl.episodeId", episodeId,"","");
						}	
						String fName="";
						String pTitle="";
						String lName="";
						String patName="";
						String age="";
						String gender="";
						String genderSingleL="";
						String genderDesc="";
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getMasterTitleTbl()!=null && covScTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							pTitle	=	covScTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(covScTbl.getPatientDetailsTbl()!=null && covScTbl.getPatientDetailsTbl().getFirstName()!=null){
							fName	=	covScTbl.getPatientDetailsTbl().getFirstName();
							fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
						}if( covScTbl.getPatientDetailsTbl()!=null && covScTbl.getPatientDetailsTbl().getLastName()!=null){
							lName	=	 covScTbl.getPatientDetailsTbl().getLastName();
						}
						patName	=	pTitle+" "+fName+" "+lName;	
						
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getDob()!=null){
							String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(covScTbl.getPatientDetailsTbl().getDob()));
							if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
								String[] splited = agefull.split("Y");//Split the string by spaces
								if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
									age	=	splited[0]+"Y";
								}
							}else{
								age	=	agefull;
							}
						}
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							genderDesc	=	covScTbl.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							if(genderDesc.equalsIgnoreCase("Male")){
								genderSingleL	=	"M";
							}else{
								genderSingleL	=	"F";
							}
						}
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str1 				=	 request.getRealPath("/");
						String str="";
						Path path3 =Paths.get(".");
						boolean flagExe=true;
						String envPath=System.getenv("HMIS_REPORTS_LOC");
						if(envPath!=null && !envPath.equals("")){boolean isEmpDependent	 = false;// true if not an direct employee
						String parentEmpId		 = null;
						//Added By Vignesh Korvi@Dependency Patient's data documents uploading in server reports.
						
						PatientDetailsTbl doc	 =	null;
						EpisodeDetailsTbl epdtbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
						/*ArrayList<PatientDetailsTbl> depEmpList=(ArrayList<PatientDetailsTbl>)util.tableDetails("PatientDetailsTbl", "depEmpId", patientId);
						Iterator dept=depEmpList.iterator();
						while(dept.hasNext()){
							doc=(PatientDetailsTbl)dept.next();
						}*/
						if(epdtbl.getPatientDetailsTbl().getDepEmpId()!=null && !epdtbl.getPatientDetailsTbl().getDepEmpId().equalsIgnoreCase("")){
							isEmpDependent = true;
							parentEmpId	   = epdtbl.getPatientDetailsTbl().getDepEmpId();
						}
						
						episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(epdtbl.getGeneratedDate());
						if(isEmpDependent){
							Path path = Paths.get(envPath+"/");
							Path path1 = Paths.get(envPath+"/"+parentEmpId);
							Path path1a = Paths.get(envPath+"/"+parentEmpId+"/"+patientId);
							Path path2 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId);
							path3 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId+"/Certificates");
							if (!Files.exists(path)) {
								Files.createDirectory(path);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 0");
							} 
							if(!Files.exists(path1)) {
								Files.createDirectory(path1);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1");
							}
							if(!Files.exists(path1a)) {
								Files.createDirectory(path1a);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1a");
							}
							if(!Files.exists(path2)){
					        	Files.createDirectory(path2);
					        }else{
					        	System.out.println("REPORTS DIRECTORY ELSE 2");
					        }
							if(!Files.exists(path3)){
								Files.createDirectory(path3);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 3");
							}
						}else{

							Path path = Paths.get(envPath+"/");
							Path path1 = Paths.get(envPath+"/"+patientId);
							Path path1a = Paths.get(envPath+"/"+patientId+"/"+patientId);
							Path path2 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId);
							path3 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId+"/Certificates");
							if (!Files.exists(path)) {
								Files.createDirectory(path);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 0");
							} 
							if(!Files.exists(path1)) {
								Files.createDirectory(path1);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1");
							}
							if(!Files.exists(path1a)) {
								Files.createDirectory(path1a);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1a");
							}
							if(!Files.exists(path2)){
					        	Files.createDirectory(path2);
					        }else{
					        	System.out.println("REPORTS DIRECTORY ELSE 2");
					        }
							if(!Files.exists(path3)){
								Files.createDirectory(path3);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 3");
							}
							
						}
					}else{
						flagExe=false;
					}
							if(flagExe)
							str = path3 + "/CovidScreenChecklist"+"_"+episodeId+".pdf";
							str1 					=	 str1+"/Prints/CovidScreenChecklist_"+episodeId+".pdf";
						if(flagExe)
						PdfWriter.getInstance(document,new FileOutputStream(str));
						PdfWriter.getInstance(document,new FileOutputStream(str1));
						document.open();
					
						//document.add(new Paragraph("\n"));
						float[] widthsH={0.15f,0.35f,0.1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				        
				        float[] headerWidths={1f};
						PdfPTable taHead = new PdfPTable(headerWidths);
						taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						taHead.setWidthPercentage(100);
						//Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						PdfPCell cellHeader = new PdfPCell();
						PdfPTable taHeader = new PdfPTable(1);
				    	Image qrimgHead;
				    	//Rahiman code start here
						if(user.getMasterLocationTbl().getLocationId() == 1001){
							qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/pdf/logoAndAddress.png");
						}else{
							qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/pdf/logoAndAddress.png");
						}
						//Rahiman code end here
						//qrimgF.scaleToFit(50, 50);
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
							
							Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							
							
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							//n1M1.addElement(pa1);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
						    //document.add(new Paragraph("\n"));
						    
				        document.add(tableH);
				       
						
				        document.add(new Paragraph("\n"));
				        document.add(new Paragraph("\n"));
				        
						float[] widths={0.20f,0.28f,0.20f,0.32f};
						//float[] widths1={0.32f,0.68f};
						float[] widths1={0.45f,0.05f,0.50f};
						PdfPTable table = new PdfPTable(widths);
						//table.getDefaultCell().disableBorderSide(PdfPCell.NO_BORDER);
						table.getDefaultCell().setBorder(0);
						table.setWidthPercentage(100);
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Gender:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+genderSingleL,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						PdfPCell  c1 = new PdfPCell(new Paragraph("Admission No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Visit Type:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null){
							String visitType="";
							if(covScTbl.getEpisodeDetailsTbl().getEpisodeType()!=null && covScTbl.getEpisodeDetailsTbl().getEpisodeType().equals("hlck")){
								visitType="Health Check";
							}else{
								visitType =covScTbl.getEpisodeDetailsTbl().getEpisodeType();
							}
							c4 = new PdfPCell(new Paragraph(""+visitType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						}else{
							c4 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						}
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						
						PdfPCell  dd1 = new PdfPCell(new Paragraph("Speciality:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  dd2 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null && covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null)
							dd2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						else
							dd2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  dd3 = new PdfPCell(new Paragraph("Consultant:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  dd4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null && covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null)
							dd4 = new PdfPCell(new Paragraph("Dr."+covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getFirstName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(dd1);
						table.addCell(dd2);
						table.addCell(dd3);
						table.addCell(dd4);
						
						PdfPCell  e1 = new PdfPCell(new Paragraph("Admission Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null)
							e2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getGeneratedTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("Regd.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null)
							e4 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						
						String dj="";
						String empNo="";
						String dept="";
						String bloodGp="";
						String design="";
						String address=" ";
						if(covScTbl.getPatientDetailsTbl()!=null){
							if(covScTbl.getPatientDetailsTbl().getCorrHsno()!=null ){
								address=covScTbl.getPatientDetailsTbl().getCorrHsno();
							}
							if(covScTbl.getPatientDetailsTbl().getCorrCity()!=null ){

								if(address!=null && !address.equals("")){
								address=address +","+ covScTbl.getPatientDetailsTbl().getCorrCity();
								}else{
									address=covScTbl.getPatientDetailsTbl().getCorrCity();
								}
							
							}
							/*if( covScTbl.getPatientDetailsTbl().getEmpDateOfJoin()!=null){
								dj=covScTbl.getPatientDetailsTbl().getEmpDateOfJoin().toString().substring(0,10);
							}
							if(covScTbl.getPatientDetailsTbl().getEmpPassNo()!=null){
								empNo=covScTbl.getPatientDetailsTbl().getEmpPassNo();
							}
							if(covScTbl.getPatientDetailsTbl().getEmpMasterDepartmentTbl()!=null){
								dept=covScTbl.getPatientDetailsTbl().getEmpMasterDepartmentTbl().getEmpMasterDepartmentDesc();
							}
							if(covScTbl.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null){
								bloodGp=covScTbl.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc();
							}
							if(covScTbl.getPatientDetailsTbl().getEmpDesignation()!=null){
								design=covScTbl.getPatientDetailsTbl().getEmpDesignation();
							}*/
						}
							
						PdfPCell  f1 = new PdfPCell(new Paragraph("Date Of Joining :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f2 = new PdfPCell(new Paragraph(""+dj,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f3 = new PdfPCell(new Paragraph("Emp No/Dept:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f4 = new PdfPCell(new Paragraph(""+empNo+"/"+dept,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(f3);
						table.addCell(f4);
						
						PdfPCell  f11 = new PdfPCell(new Paragraph("Address :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f22 = new PdfPCell(new Paragraph(""+address,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f33 = new PdfPCell(new Paragraph("Blood Group :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f44 = new PdfPCell(new Paragraph(""+bloodGp,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(f11);
						table.addCell(f22);
						table.addCell(f33);
						table.addCell(f44);
						
						/*PdfPCell  f111 = new PdfPCell(new Paragraph("Address :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f221= new PdfPCell(new Paragraph(""+address,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						
						table.addCell(f111);
						table.addCell(f221);*/
						
						document.add(table);
						
						 Paragraph pForm			=	new Paragraph("");
					        	pForm			=	new Paragraph("COVID SCREENING CHECK-LIST" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
					        pForm.setAlignment(Paragraph.ALIGN_CENTER);
							document.add(pForm);
						document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						Paragraph d1 =	new Paragraph("History of travel",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d2 =	new Paragraph();
						Paragraph dc1 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getHisTraFlag()!=null)
							d2 =	new Paragraph(covScTbl.getHisTraFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						d2.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getHistoryOfTravel()!=null && !covScTbl.getHistoryOfTravel().equals("")){
							table1.addCell(d1);
							table1.addCell(dc1);
							table1.addCell(d2);
						}
						
						document.add(table1);
						//traveling date and place
						PdfPTable table1T = new PdfPTable(widths1);
						table1T.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1T.setWidthPercentage(100);
						Paragraph d1T =	new Paragraph("Travel Place",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d2T =	new Paragraph();
						Paragraph dc1T =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						String travelDate="";
						if(covScTbl.getTravelDate()!=null){
							travelDate=covScTbl.getTravelDate().toString().substring(0,10);
						}
						if(covScTbl!=null && covScTbl.getHistoryOfTravel()!=null)
							d2T =	new Paragraph(""+covScTbl.getHistoryOfTravel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d3T =	new Paragraph("Travel end Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d4T =	new Paragraph();
						Paragraph dc2T =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && travelDate!=null)
							d4T =	new Paragraph(""+travelDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d4T =	new Paragraph(""+covScTbl.getAnyCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2T.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getHisTraFlag()!=null && covScTbl.getHisTraFlag().equals("Yes")){
						if(covScTbl.getHistoryOfTravel()!=null && !covScTbl.getHistoryOfTravel().equals("")){
							table1T.addCell(d1T);
							table1T.addCell(dc1T);
							table1T.addCell(d2T);
						}
						if(travelDate!=null && !travelDate.equals("")){
							table1T.addCell(d3T);
							table1T.addCell(dc2T);
							table1T.addCell(d4T);
						}
						}
						document.add(table1T);
						
						//document.add(new Paragraph("\n"));
						
						PdfPTable table1H = new PdfPTable(widths1);
						table1H.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1H.setWidthPercentage(100);
						
						Paragraph d3H =	new Paragraph("Any COVID testing was done prior or was a COVID positive patient",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d4H =	new Paragraph();
						Paragraph dc2H =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getAnyCovidTesting()!=null)
							d4H =	new Paragraph(covScTbl.getAnyCovidFlag()+","+covScTbl.getAnyCovidTesting(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d4H =	new Paragraph(""+covScTbl.getAnyCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						if((covScTbl.getAnyCovidTesting()!=null && !covScTbl.getAnyCovidTesting().equals("")) || (covScTbl.getAnyCovidFlag()!=null && !covScTbl.getAnyCovidFlag().equals(""))){
							table1H.addCell(d3H);
							table1H.addCell(dc2H);
							table1H.addCell(d4H);
						}
						document.add(table1H);
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table10 = new PdfPTable(widths1);
						table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table10.setWidthPercentage(100);
						Paragraph d10 =	new Paragraph("Contact with COVID-19 positive cases",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d20 =	new Paragraph();
						Paragraph dc10 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getContactWithCovid()!=null)
							d20 =	new Paragraph(covScTbl.getContCovidFlag()+","+covScTbl.getContactWithCovid(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d20 =	new Paragraph(""+covScTbl.getContCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d30 =	new Paragraph("Whether stayed under same roof where COVID-19 positve case was quarantine or as a caretaker of COVID-19 positive case",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d40 =	new Paragraph();
						Paragraph dc20 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getQuarantienedCareTaker()!=null)
							d40 =	new Paragraph(covScTbl.getStayCovidPatFlag()+","+covScTbl.getQuarantienedCareTaker(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d40 =	new Paragraph(""+covScTbl.getStayCovidPatFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getContactWithCovid()!=null && !covScTbl.getContactWithCovid().equals("")) || (covScTbl.getContCovidFlag()!=null && !covScTbl.getContCovidFlag().equals(""))){
							table10.addCell(d10);
							table10.addCell(dc10);
							table10.addCell(d20);
						}
						if((covScTbl.getQuarantienedCareTaker()!=null && !covScTbl.getQuarantienedCareTaker().equals("")) || (covScTbl.getStayCovidPatFlag()!=null && !covScTbl.getStayCovidPatFlag().equals(""))){
							table10.addCell(d30);
							table10.addCell(dc20);
							table10.addCell(d40);
						}
						document.add(table10);
						
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table11 = new PdfPTable(widths1);
						table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11.setWidthPercentage(100);
						Paragraph d11 =	new Paragraph("Contact with any forgien traveler",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d21 =	new Paragraph();
						Paragraph dc11 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getForeignTraveler()!=null)
							d21 =	new Paragraph(covScTbl.getConForgienFlag()+","+covScTbl.getForeignTraveler(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d21 =	new Paragraph(""+covScTbl.getConForgienFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						
						/*
						 * document.add(new Paragraph("\n"));
					 float[] widths11={1f};
					PdfPTable table1N15 = new PdfPTable(widths11);
					table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1N15.setWidthPercentage(100);
					Paragraph d1N15 =	new Paragraph("This note is electronically signed by :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					d1N15.setAlignment(Paragraph.ALIGN_LEFT);
					table1N15.addCell(d1N15);
					document.add(table1N15);
						 * */
						document.add(new Paragraph("\n"));
						float[] widths1H={1f};
						PdfPTable table11H = new PdfPTable(widths1H);
						table11H.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11H.setWidthPercentage(100);
						Paragraph d11Head =	new Paragraph("Clinical Signs & Symptoms",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
						d11Head.setAlignment(Paragraph.ALIGN_LEFT);
						table11H.addCell(d11Head);
						document.add(table11H);
						Paragraph d31 =	new Paragraph("Fever",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d41 =	new Paragraph();
						Paragraph dc21 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getFever()!=null)
							d41 =	new Paragraph(covScTbl.getFeverFlag()+","+covScTbl.getFever(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d41 =	new Paragraph(""+covScTbl.getFeverFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d21.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getForeignTraveler()!=null && !covScTbl.getForeignTraveler().equals("")) || (covScTbl.getConForgienFlag()!=null && !covScTbl.getConForgienFlag().equals(""))){
							table11.addCell(d11);
							table11.addCell(dc11);
							table11.addCell(d21);
						}
						if((covScTbl.getFever()!=null && !covScTbl.getFever().equals("")) || (covScTbl.getFeverFlag()!=null && !covScTbl.getFeverFlag().equals(""))){
							table11.addCell(d31);
							table11.addCell(dc21);
							table11.addCell(d41);
						}
						document.add(table11);
						
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table12 = new PdfPTable(widths1);
						table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table12.setWidthPercentage(100);
						Paragraph d12 =	new Paragraph("Dry cough",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d22 =	new Paragraph();
						Paragraph dc12 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getDryCough()!=null)
							d22 =	new Paragraph(covScTbl.getDryCoughFlag()+","+covScTbl.getDryCough(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d22 =	new Paragraph(""+covScTbl.getDryCoughFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d32 =	new Paragraph("Running nose",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d42 =	new Paragraph();
						Paragraph dc22 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getRunningNose()!=null)
							d42 =	new Paragraph(covScTbl.getRunNoseFlag()+","+covScTbl.getRunningNose(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d42 =	new Paragraph(""+covScTbl.getRunNoseFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d2.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getDryCough()!=null && !covScTbl.getDryCough().equals("")) || (covScTbl.getDryCoughFlag()!=null && !covScTbl.getDryCoughFlag().equals(""))){
							table12.addCell(d12);
							table12.addCell(dc12);
							table12.addCell(d22);
						}
						if(covScTbl.getRunningNose()!=null && !covScTbl.getRunningNose().equals("")|| (covScTbl.getRunNoseFlag()!=null && !covScTbl.getRunNoseFlag().equals(""))){
							table12.addCell(d32);
							table12.addCell(dc22);
							table12.addCell(d42);
						}
						document.add(table12);
						
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table13 = new PdfPTable(widths1);
						table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table13.setWidthPercentage(100);
						Paragraph d13 =	new Paragraph("Sore Throat",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d23 =	new Paragraph();
						Paragraph dc13 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getSoreThroat()!=null)
							d23 =	new Paragraph(covScTbl.getSoreThroFlag()+","+covScTbl.getSoreThroat(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d23 =	new Paragraph(""+covScTbl.getSoreThroFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d33 =	new Paragraph("Shortness of breath",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d43 =	new Paragraph();
						Paragraph dc23 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getShortnessOfBreath()!=null)
							d43 =	new Paragraph(covScTbl.getShortBreatFlag()+","+covScTbl.getShortnessOfBreath(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						else
							d43 =	new Paragraph(""+covScTbl.getShortBreatFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d23.setAlignment(Paragraph.ALIGN_LEFT);
						if((covScTbl.getSoreThroat()!=null && !covScTbl.getSoreThroat().equals(""))|| (covScTbl.getSoreThroFlag()!=null && !covScTbl.getSoreThroFlag().equals(""))){
							table13.addCell(d13);
							table13.addCell(dc13);
							table13.addCell(d23);
						}
						if((covScTbl.getShortnessOfBreath()!=null && !covScTbl.getShortnessOfBreath().equals("")) || (covScTbl.getShortBreatFlag()!=null && !covScTbl.getShortBreatFlag().equals(""))){
							table13.addCell(d33);
							table13.addCell(dc23);
							table13.addCell(d43);
						}
						document.add(table13);
						
						//document.add(new Paragraph("\n"));
						//document.add(new Paragraph("\n"));
						PdfPTable table14 = new PdfPTable(widths1);
						table14.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table14.setWidthPercentage(100);
						Paragraph d14 =	new Paragraph("Temperature",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d24 =	new Paragraph();
						Paragraph dc14 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getTemperature()!=null)
							d24 =	new Paragraph(""+covScTbl.getTemperature()+"/F",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						Paragraph d34 =	new Paragraph("Spo2",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d44 =	new Paragraph();
						Paragraph dc24 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						if(covScTbl!=null && covScTbl.getSpo2()!=null)
							d44 =	new Paragraph(""+covScTbl.getSpo2()+"/%",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d24.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getTemperature()!=null && !covScTbl.getTemperature().equals("")){
							table14.addCell(d14);
							table14.addCell(dc14);
							table14.addCell(d24);
						}
						if(covScTbl.getSpo2()!=null && !covScTbl.getSpo2().equals("")){
							table14.addCell(d34);
							table14.addCell(dc24);
							table14.addCell(d44);
						}
						document.add(table14);

						PdfPTable table15 = new PdfPTable(widths1);
						table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table15.setWidthPercentage(100);
						Paragraph d15 =	new Paragraph("PR",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						Paragraph d25 =	new Paragraph();
						Paragraph dc15 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						
						if(covScTbl!=null && covScTbl.getPrBox()!=null)
							d25 =	new Paragraph(""+covScTbl.getPrBox()+"/pmt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						
						d25.setAlignment(Paragraph.ALIGN_LEFT);
						if(covScTbl.getPrBox()!=null && !covScTbl.getPrBox().equals("")){
							table15.addCell(d15);
							table15.addCell(dc15);
							table15.addCell(d25);
						}
						
						document.add(table15);
					if(covScTbl.getSignOff()!=null && (covScTbl.getSignOff().equalsIgnoreCase("1")|| covScTbl.getSignOff().equals("1"))){
						byte[] secLvlAuthSig = null;
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						 if(user.getEmpDetailsTbl().getDigitalSignature()!=null){
								secLvlAuthSig=user.getEmpDetailsTbl().getDigitalSignature();
							}
						 float[] widthsDR1={1f};
						 PdfPTable table41 = new PdfPTable(widthsDR1);
							table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table41.setWidthPercentage(100);
							if(secLvlAuthSig != null && secLvlAuthSig.length>0){
								Image qrimg	    					=	Image.getInstance(secLvlAuthSig);
								qrimg.scaleToFit(90, 70);
								qrimg.setAlignment(Image.ALIGN_RIGHT);
								PdfPCell n11HHImg = new PdfPCell();
								//n11HHImg.setColspan(2);
								n11HHImg.setBorder(PdfPCell.NO_BORDER);
						    	n11HHImg.setFixedHeight(50f);
						    	n11HHImg.addElement(qrimg);
						    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						    	table41.addCell(n11HHImg);
							}else{
								table41.addCell("");
							}
							PdfPCell n1GN13 =new PdfPCell(new Paragraph("\n"));
							n1GN13.setBorder(PdfPCell.NO_BORDER);
							n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table41.addCell(n1GN13);
							document.add(table41);
							
							Paragraph pForm2			=	new Paragraph("");
				        	pForm2			=	new Paragraph(digiSign,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.NORMAL,Color.BLACK));
				        	pForm2.setAlignment(Paragraph.ALIGN_RIGHT);
				        	document.add(pForm2);
				        	document.add(new Paragraph("\n"));
							 float[] widths11={1f};
							PdfPTable table1N15 = new PdfPTable(widths11);
							table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table1N15.setWidthPercentage(100);
							Paragraph d1N15 =	new Paragraph("This Note Is Electronically Signed By :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
							d1N15.setAlignment(Paragraph.ALIGN_LEFT);
							table1N15.addCell(d1N15);
							document.add(table1N15);
					}else{
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						float[] widths11={1f};
						PdfPTable table1N15 = new PdfPTable(widths11);
						table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1N15.setWidthPercentage(100);
						Paragraph d1N15 =	new Paragraph("This Note Is Electronically Recorded By :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						d1N15.setAlignment(Paragraph.ALIGN_LEFT);
						table1N15.addCell(d1N15);
						document.add(table1N15);
					}
					document.close();
					}catch(Exception e){
						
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
					
				}else{
					//Saving scenerio
					CovidScreenTbl csTbl = (CovidScreenTbl) form;
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					csTbl.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episodeOnly = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					csTbl.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						csTbl.setSignOff("1");
					}else{
						csTbl.setSignOff("0");
					}
					//yes or no data
					if(request.getParameter("field")!=null && !request.getParameter("field").equals("")){
						   csTbl.setHisTraFlag(request.getParameter("field"));
					}
					if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
						   csTbl.setAnyCovidFlag(request.getParameter("field"));
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						   csTbl.setContCovidFlag(request.getParameter("field2"));
					}
					if(request.getParameter("field3")!=null && !request.getParameter("field3").equals("")){
						   csTbl.setStayCovidPatFlag(request.getParameter("field3"));
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						   csTbl.setConForgienFlag(request.getParameter("field10"));
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						   csTbl.setDryCoughFlag(request.getParameter("field5"));
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						   csTbl.setRunNoseFlag(request.getParameter("field6"));
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						   csTbl.setSoreThroFlag(request.getParameter("field7"));
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						   csTbl.setShortBreatFlag(request.getParameter("field8"));
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						   csTbl.setFeverFlag(request.getParameter("field4"));
					}
					if(request.getParameter("placeBox")!=null && !request.getParameter("placeBox").equals("")){
						   csTbl.setHistoryOfTravel(request.getParameter("placeBox"));
					}
					if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
						   csTbl.setTravelDate(new Date(request.getParameter("dateBox")));
					}
					if(request.getParameter("AnyCovidTesting")!=null && !request.getParameter("AnyCovidTesting").equals("")){
						   csTbl.setAnyCovidTesting(request.getParameter("AnyCovidTesting"));
					}
					if(request.getParameter("ContactWithCovid")!=null && !request.getParameter("ContactWithCovid").equals("")){
						   csTbl.setContactWithCovid(request.getParameter("ContactWithCovid"));
					}
					if(request.getParameter("QuarantienedCareTaker")!=null && !request.getParameter("QuarantienedCareTaker").equals("")){
						   csTbl.setQuarantienedCareTaker(request.getParameter("QuarantienedCareTaker"));
					}
					if(request.getParameter("ForeignTraveler")!=null && !request.getParameter("ForeignTraveler").equals("")){
						   csTbl.setForeignTraveler(request.getParameter("ForeignTraveler"));
					}
					if(request.getParameter("Fever")!=null && !request.getParameter("Fever").equals("")){
						   csTbl.setFever(request.getParameter("Fever"));
					}
					if(request.getParameter("DryCough")!=null && !request.getParameter("DryCough").equals("")){
						   csTbl.setDryCough(request.getParameter("DryCough"));
					}
					if(request.getParameter("RunningNose")!=null && !request.getParameter("RunningNose").equals("")){
						   csTbl.setRunningNose(request.getParameter("RunningNose"));
					}
					if(request.getParameter("SoreThroat")!=null && !request.getParameter("SoreThroat").equals("")){
						   csTbl.setSoreThroat(request.getParameter("SoreThroat"));
					}
					if(request.getParameter("ShortnessOfBreath")!=null && !request.getParameter("ShortnessOfBreath").equals("")){
						   csTbl.setShortnessOfBreath(request.getParameter("ShortnessOfBreath"));
					}
					if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
						csTbl.setTemperature(Double.parseDouble(request.getParameter("temp")));
					}
					if(request.getParameter("sp02")!=null && !request.getParameter("sp02").equals("")){
						csTbl.setSpo2(request.getParameter("sp02"));
					}
					if(request.getParameter("prBox")!=null && !request.getParameter("prBox").equals("")){
						csTbl.setPrBox(request.getParameter("prBox"));
					}
					if(request.getParameter("doctorSign")!=null && !request.getParameter("doctorSign").equals("")){
						csTbl.setDoctorSign(request.getParameter("doctorSign"));
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					String digiSign="";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						digiSign = util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					csTbl.setGeneratedBy(genBy);
					csTbl.setGeneratedDate(new Date(System.currentTimeMillis()));
					boolean saveFlag = false;
					synchronized (this) {
						covidScreenId = dao.getCovidScreenId(request.getParameter("patientId"),request.getParameter("episodeId"));
						if(covidScreenId!=null && covidScreenId>0){
							message = "Covid Screen Checklist saved already by another person";
						}else{
							saveFlag = util.save(csTbl);
							if(saveFlag){
								message = "Covid Screen Checklist Note Recorded successfully";
							}
						}
					}

					try{
						CovidScreenTbl covScTbl= new CovidScreenTbl();	
						if(patientId!=null && episodeId!=null){
							covScTbl=(CovidScreenTbl)util.getObjectWithTwoConditionsUniqueResult("CovidScreenTbl","episodeDetailsTbl.episodeId", episodeId,"","");
						}	
						String fName="";
						String pTitle="";
						String lName="";
						String patName="";
						String age="";
						String gender="";
						String genderSingleL="";
						String genderDesc="";
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getMasterTitleTbl()!=null && covScTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							pTitle	=	covScTbl.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(covScTbl.getPatientDetailsTbl()!=null && covScTbl.getPatientDetailsTbl().getFirstName()!=null){
							fName	=	covScTbl.getPatientDetailsTbl().getFirstName();
							fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
						}if( covScTbl.getPatientDetailsTbl()!=null && covScTbl.getPatientDetailsTbl().getLastName()!=null){
							lName	=	 covScTbl.getPatientDetailsTbl().getLastName();
						}
						patName	=	pTitle+" "+fName+" "+lName;	
						
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getDob()!=null){
							String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(covScTbl.getPatientDetailsTbl().getDob()));
							if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
								String[] splited = agefull.split("Y");//Split the string by spaces
								if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
									age	=	splited[0]+"Y";
								}
							}else{
								age	=	agefull;
							}
						}
						if(covScTbl!=null && covScTbl.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							genderDesc	=	covScTbl.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							if(genderDesc.equalsIgnoreCase("Male")){
								genderSingleL	=	"M";
							}else{
								genderSingleL	=	"F";
							}
						}
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str1 				=	 request.getRealPath("/");
						String str="";
						Path path3 =Paths.get(".");
						boolean flagExe=true;
						String envPath=System.getenv("HMIS_REPORTS_LOC");
						if(envPath!=null && !envPath.equals("")){boolean isEmpDependent	 = false;// true if not an direct employee
						String parentEmpId		 = null;
						//Added By Vignesh Korvi@Dependency Patient's data documents uploading in server reports.
						
						PatientDetailsTbl doc	 =	null;
						EpisodeDetailsTbl epdtbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
						/*ArrayList<PatientDetailsTbl> depEmpList=(ArrayList<PatientDetailsTbl>)util.tableDetails("PatientDetailsTbl", "depEmpId", patientId);
						Iterator dept=depEmpList.iterator();
						while(dept.hasNext()){
							doc=(PatientDetailsTbl)dept.next();
						}*/
						if(epdtbl.getPatientDetailsTbl().getDepEmpId()!=null && !epdtbl.getPatientDetailsTbl().getDepEmpId().equalsIgnoreCase("")){
							isEmpDependent = true;
							parentEmpId	   = epdtbl.getPatientDetailsTbl().getDepEmpId();
						}
						
						episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(epdtbl.getGeneratedDate());
						if(isEmpDependent){
							Path path = Paths.get(envPath+"/");
							Path path1 = Paths.get(envPath+"/"+parentEmpId);
							Path path1a = Paths.get(envPath+"/"+parentEmpId+"/"+patientId);
							Path path2 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId);
							path3 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId+"/Certificates");
							if (!Files.exists(path)) {
								Files.createDirectory(path);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 0");
							} 
							if(!Files.exists(path1)) {
								Files.createDirectory(path1);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1");
							}
							if(!Files.exists(path1a)) {
								Files.createDirectory(path1a);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1a");
							}
							if(!Files.exists(path2)){
					        	Files.createDirectory(path2);
					        }else{
					        	System.out.println("REPORTS DIRECTORY ELSE 2");
					        }
							if(!Files.exists(path3)){
								Files.createDirectory(path3);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 3");
							}
						}else{

							Path path = Paths.get(envPath+"/");
							Path path1 = Paths.get(envPath+"/"+patientId);
							Path path1a = Paths.get(envPath+"/"+patientId+"/"+patientId);
							Path path2 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId);
							path3 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId+"/Certificates");
							if (!Files.exists(path)) {
								Files.createDirectory(path);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 0");
							} 
							if(!Files.exists(path1)) {
								Files.createDirectory(path1);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1");
							}
							if(!Files.exists(path1a)) {
								Files.createDirectory(path1a);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 1a");
							}
							if(!Files.exists(path2)){
					        	Files.createDirectory(path2);
					        }else{
					        	System.out.println("REPORTS DIRECTORY ELSE 2");
					        }
							if(!Files.exists(path3)){
								Files.createDirectory(path3);
							}else{
								System.out.println("REPORTS DIRECTORY ELSE 3");
							}
							
						}
					}else{
						flagExe=false;
						
					}
						
							if(flagExe)
							str = path3 + "/CovidScreenChecklist"+"_"+episodeId+".pdf";
							str1 					=	 str1+"/Prints/CovidScreenChecklist_"+episodeOnly+".pdf";
						if(flagExe)
						PdfWriter.getInstance(document,new FileOutputStream(str));
						PdfWriter.getInstance(document,new FileOutputStream(str1));
						document.open();
					
						//document.add(new Paragraph("\n"));
						float[] widthsH={0.15f,0.35f,0.1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				        
				        float[] headerWidths={1f};
						PdfPTable taHead = new PdfPTable(headerWidths);
						taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						taHead.setWidthPercentage(100);
						//Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
						PdfPCell cellHeader = new PdfPCell();
						PdfPTable taHeader = new PdfPTable(1);
				    	Image qrimgHead;
				    	//Rahiman code start here
						if(user.getMasterLocationTbl().getLocationId() == 1001){
							qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						}else{
							qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						}
						//Rahiman code end here
						//qrimgF.scaleToFit(50, 50);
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
							
							Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							
							
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							//n1M1.addElement(pa1);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
						    //document.add(new Paragraph("\n"));
						    
				        document.add(tableH);
				       
						
				        document.add(new Paragraph("\n"));
				        document.add(new Paragraph("\n"));
				        
						float[] widths={0.20f,0.28f,0.20f,0.32f};
						//float[] widths1={0.32f,0.68f};
						float[] widths1={0.45f,0.05f,0.50f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(0);
						table.setWidthPercentage(100);
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Gender:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+genderSingleL,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						PdfPCell  c1 = new PdfPCell(new Paragraph("Admission No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Visit Type:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null){
							String visitType="";
							if(covScTbl.getEpisodeDetailsTbl().getEpisodeType()!=null && covScTbl.getEpisodeDetailsTbl().getEpisodeType().equals("hlck")){
								visitType="Health Check";
							}else{
								visitType =covScTbl.getEpisodeDetailsTbl().getEpisodeType();
							}
							c4 = new PdfPCell(new Paragraph(""+visitType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						}else{
							c4 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						}
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						
						PdfPCell  dd1 = new PdfPCell(new Paragraph("Speciality:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  dd2 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null && covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null)
							dd2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						else
							dd2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  dd3 = new PdfPCell(new Paragraph("Consultant:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  dd4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null && covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null)
							dd4 = new PdfPCell(new Paragraph("Dr."+covScTbl.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getFirstName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(dd1);
						table.addCell(dd2);
						table.addCell(dd3);
						table.addCell(dd4);
						
						PdfPCell  e1 = new PdfPCell(new Paragraph("Admission Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl()!=null)
							e2 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getGeneratedTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("Regd.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph());
						if(covScTbl!=null && covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null)
							e4 = new PdfPCell(new Paragraph(""+covScTbl.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpRegNum(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						
						String dj="";
						String empNo="";
						String dept="";
						String bloodGp="";
						String design="";
						String address=" ";
						if(covScTbl.getPatientDetailsTbl()!=null){
							if(covScTbl.getPatientDetailsTbl().getCorrHsno()!=null ){
								address=covScTbl.getPatientDetailsTbl().getCorrHsno();
							}
							if(covScTbl.getPatientDetailsTbl().getCorrCity()!=null ){

								if(address!=null && !address.equals("")){
								address=address +","+ covScTbl.getPatientDetailsTbl().getCorrCity();
								}else{
									address=covScTbl.getPatientDetailsTbl().getCorrCity();
								}
							
							}
							/*if( covScTbl.getPatientDetailsTbl().getEmpDateOfJoin()!=null){
								dj=covScTbl.getPatientDetailsTbl().getEmpDateOfJoin().toString().substring(0,10);
							}
							if(covScTbl.getPatientDetailsTbl().getEmpPassNo()!=null){
								empNo=covScTbl.getPatientDetailsTbl().getEmpPassNo();
							}
							if(covScTbl.getPatientDetailsTbl().getEmpMasterDepartmentTbl()!=null){
								dept=covScTbl.getPatientDetailsTbl().getEmpMasterDepartmentTbl().getEmpMasterDepartmentDesc();
							}
							if(covScTbl.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null){
								bloodGp=covScTbl.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc();
							}
							if(covScTbl.getPatientDetailsTbl().getEmpDesignation()!=null){
								design=covScTbl.getPatientDetailsTbl().getEmpDesignation();
							}*/
						}
							
						PdfPCell  f1 = new PdfPCell(new Paragraph("Date Of Joining :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f2 = new PdfPCell(new Paragraph(""+dj,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f3 = new PdfPCell(new Paragraph("Emp No/Dept:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f4 = new PdfPCell(new Paragraph(""+empNo+"/"+dept,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(f3);
						table.addCell(f4);
						
						PdfPCell  f11 = new PdfPCell(new Paragraph("Address :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f22 = new PdfPCell(new Paragraph(""+address,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f33 = new PdfPCell(new Paragraph("Blood Group :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f44 = new PdfPCell(new Paragraph(""+bloodGp,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						table.addCell(f11);
						table.addCell(f22);
						table.addCell(f33);
						table.addCell(f44);
						
						/*PdfPCell  f111 = new PdfPCell(new Paragraph("Address :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  f221= new PdfPCell(new Paragraph(""+address,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						
						table.addCell(f111);
						table.addCell(f221);*/
						
						document.add(table);
						
						Paragraph pForm			=	new Paragraph("");
			        	pForm			=	new Paragraph("COVID SCREENING CHECK-LIST" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			        pForm.setAlignment(Paragraph.ALIGN_CENTER);
					document.add(pForm);
				document.add(new Paragraph("\n"));
				//document.add(new Paragraph("\n"));
				//document.add(new Paragraph("\n"));
				PdfPTable table1 = new PdfPTable(widths1);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				Paragraph d1 =	new Paragraph("History of travel",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d2 =	new Paragraph();
				Paragraph dc1 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getHisTraFlag()!=null)
					d2 =	new Paragraph(covScTbl.getHisTraFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				
				d2.setAlignment(Paragraph.ALIGN_LEFT);
				if(covScTbl.getHistoryOfTravel()!=null && !covScTbl.getHistoryOfTravel().equals("")){
					table1.addCell(d1);
					table1.addCell(dc1);
					table1.addCell(d2);
				}
				
				document.add(table1);
				//traveling date and place
				PdfPTable table1T = new PdfPTable(widths1);
				table1T.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1T.setWidthPercentage(100);
				Paragraph d1T =	new Paragraph("Travel Place",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d2T =	new Paragraph();
				Paragraph dc1T =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				String travelDate="";
				if(covScTbl.getTravelDate()!=null){
					travelDate=covScTbl.getTravelDate().toString().substring(0,10);
				}
				if(covScTbl!=null && covScTbl.getHistoryOfTravel()!=null)
					d2T =	new Paragraph(""+covScTbl.getHistoryOfTravel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph d3T =	new Paragraph("Travel end Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d4T =	new Paragraph();
				Paragraph dc2T =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && travelDate!=null)
					d4T =	new Paragraph(""+travelDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d4T =	new Paragraph(""+covScTbl.getAnyCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d2T.setAlignment(Paragraph.ALIGN_LEFT);
				if(covScTbl.getHisTraFlag()!=null && covScTbl.getHisTraFlag().equals("Yes")){
				if(covScTbl.getHistoryOfTravel()!=null && !covScTbl.getHistoryOfTravel().equals("")){
					table1T.addCell(d1T);
					table1T.addCell(dc1T);
					table1T.addCell(d2T);
				}
				if(travelDate!=null && !travelDate.equals("")){
					table1T.addCell(d3T);
					table1T.addCell(dc2T);
					table1T.addCell(d4T);
				}
				}
				document.add(table1T);
				
				//document.add(new Paragraph("\n"));
				
				PdfPTable table1H = new PdfPTable(widths1);
				table1H.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1H.setWidthPercentage(100);
				
				Paragraph d3H =	new Paragraph("Any COVID testing was done prior or was a COVID positive patient",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d4H =	new Paragraph();
				Paragraph dc2H =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && covScTbl.getAnyCovidTesting()!=null)
					d4H =	new Paragraph(covScTbl.getAnyCovidFlag()+","+covScTbl.getAnyCovidTesting(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d4H =	new Paragraph(""+covScTbl.getAnyCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				
				if((covScTbl.getAnyCovidTesting()!=null && !covScTbl.getAnyCovidTesting().equals("")) || (covScTbl.getAnyCovidFlag()!=null && !covScTbl.getAnyCovidFlag().equals(""))){
					table1H.addCell(d3H);
					table1H.addCell(dc2H);
					table1H.addCell(d4H);
				}
				document.add(table1H);

				PdfPTable table10 = new PdfPTable(widths1);
				table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table10.setWidthPercentage(100);
				Paragraph d10 =	new Paragraph("Contact with COVID-19 positive cases",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d20 =	new Paragraph();
				Paragraph dc10 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getContactWithCovid()!=null)
					d20 =	new Paragraph(covScTbl.getContCovidFlag()+","+covScTbl.getContactWithCovid(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d20 =	new Paragraph(""+covScTbl.getContCovidFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph d30 =	new Paragraph("Whether stayed under same roof where COVID-19 positve case was quarantine or as a caretaker of COVID-19 positive case",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d40 =	new Paragraph();
				Paragraph dc20 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && covScTbl.getQuarantienedCareTaker()!=null)
					d40 =	new Paragraph(covScTbl.getStayCovidPatFlag()+","+covScTbl.getQuarantienedCareTaker(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d40 =	new Paragraph(""+covScTbl.getStayCovidPatFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d2.setAlignment(Paragraph.ALIGN_LEFT);
				if((covScTbl.getContactWithCovid()!=null && !covScTbl.getContactWithCovid().equals("")) || (covScTbl.getContCovidFlag()!=null && !covScTbl.getContCovidFlag().equals(""))){
					table10.addCell(d10);
					table10.addCell(dc10);
					table10.addCell(d20);
				}
				if((covScTbl.getQuarantienedCareTaker()!=null && !covScTbl.getQuarantienedCareTaker().equals("")) || (covScTbl.getStayCovidPatFlag()!=null && !covScTbl.getStayCovidPatFlag().equals(""))){
					table10.addCell(d30);
					table10.addCell(dc20);
					table10.addCell(d40);
				}
				document.add(table10);
				
				PdfPTable table11 = new PdfPTable(widths1);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				Paragraph d11 =	new Paragraph("Contact with any forgien traveler",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d21 =	new Paragraph();
				Paragraph dc11 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getForeignTraveler()!=null)
					d21 =	new Paragraph(covScTbl.getConForgienFlag()+","+covScTbl.getForeignTraveler(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d21 =	new Paragraph(""+covScTbl.getConForgienFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				document.add(new Paragraph("\n"));
				float[] widths1H={1f};
				PdfPTable table11H = new PdfPTable(widths1H);
				table11H.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11H.setWidthPercentage(100);
				Paragraph d11Head =	new Paragraph("Clinical Signs & Symptoms",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				d11Head.setAlignment(Paragraph.ALIGN_LEFT);
				table11H.addCell(d11Head);
				document.add(table11H);
				Paragraph d31 =	new Paragraph("Fever",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d41 =	new Paragraph();
				Paragraph dc21 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && covScTbl.getFever()!=null)
					d41 =	new Paragraph(covScTbl.getFeverFlag()+","+covScTbl.getFever(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d41 =	new Paragraph(""+covScTbl.getFeverFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d21.setAlignment(Paragraph.ALIGN_LEFT);
				if((covScTbl.getForeignTraveler()!=null && !covScTbl.getForeignTraveler().equals("")) || (covScTbl.getConForgienFlag()!=null && !covScTbl.getConForgienFlag().equals(""))){
					table11.addCell(d11);
					table11.addCell(dc11);
					table11.addCell(d21);
				}
				if((covScTbl.getFever()!=null && !covScTbl.getFever().equals("")) || (covScTbl.getFeverFlag()!=null && !covScTbl.getFeverFlag().equals(""))){
					table11.addCell(d31);
					table11.addCell(dc21);
					table11.addCell(d41);
				}
				document.add(table11);
				
				PdfPTable table12 = new PdfPTable(widths1);
				table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table12.setWidthPercentage(100);
				Paragraph d12 =	new Paragraph("Dry cough",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d22 =	new Paragraph();
				Paragraph dc12 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getDryCough()!=null)
					d22 =	new Paragraph(covScTbl.getDryCoughFlag()+","+covScTbl.getDryCough(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d22 =	new Paragraph(""+covScTbl.getDryCoughFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph d32 =	new Paragraph("Running nose",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d42 =	new Paragraph();
				Paragraph dc22 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && covScTbl.getRunningNose()!=null)
					d42 =	new Paragraph(covScTbl.getRunNoseFlag()+","+covScTbl.getRunningNose(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d42 =	new Paragraph(""+covScTbl.getRunNoseFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d2.setAlignment(Paragraph.ALIGN_LEFT);
				if((covScTbl.getDryCough()!=null && !covScTbl.getDryCough().equals("")) || (covScTbl.getDryCoughFlag()!=null && !covScTbl.getDryCoughFlag().equals(""))){
					table12.addCell(d12);
					table12.addCell(dc12);
					table12.addCell(d22);
				}
				if(covScTbl.getRunningNose()!=null && !covScTbl.getRunningNose().equals("")|| (covScTbl.getRunNoseFlag()!=null && !covScTbl.getRunNoseFlag().equals(""))){
					table12.addCell(d32);
					table12.addCell(dc22);
					table12.addCell(d42);
				}
				document.add(table12);
				
				PdfPTable table13 = new PdfPTable(widths1);
				table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table13.setWidthPercentage(100);
				Paragraph d13 =	new Paragraph("Sore Throat",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d23 =	new Paragraph();
				Paragraph dc13 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getSoreThroat()!=null)
					d23 =	new Paragraph(covScTbl.getSoreThroFlag()+","+covScTbl.getSoreThroat(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d23 =	new Paragraph(""+covScTbl.getSoreThroFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph d33 =	new Paragraph("Shortness of breath",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d43 =	new Paragraph();
				Paragraph dc23 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && covScTbl.getShortnessOfBreath()!=null)
					d43 =	new Paragraph(covScTbl.getShortBreatFlag()+","+covScTbl.getShortnessOfBreath(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				else
					d43 =	new Paragraph(""+covScTbl.getShortBreatFlag(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d23.setAlignment(Paragraph.ALIGN_LEFT);
				if((covScTbl.getSoreThroat()!=null && !covScTbl.getSoreThroat().equals(""))|| (covScTbl.getSoreThroFlag()!=null && !covScTbl.getSoreThroFlag().equals(""))){
					table13.addCell(d13);
					table13.addCell(dc13);
					table13.addCell(d23);
				}
				if((covScTbl.getShortnessOfBreath()!=null && !covScTbl.getShortnessOfBreath().equals("")) || (covScTbl.getShortBreatFlag()!=null && !covScTbl.getShortBreatFlag().equals(""))){
					table13.addCell(d33);
					table13.addCell(dc23);
					table13.addCell(d43);
				}
				document.add(table13);
				
				PdfPTable table14 = new PdfPTable(widths1);
				table14.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table14.setWidthPercentage(100);
				Paragraph d14 =	new Paragraph("Temperature",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d24 =	new Paragraph();
				Paragraph dc14 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getTemperature()!=null)
					d24 =	new Paragraph(""+covScTbl.getTemperature()+"/F",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph d34 =	new Paragraph("SPO2",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d44 =	new Paragraph();
				Paragraph dc24 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				if(covScTbl!=null && covScTbl.getSpo2()!=null)
					d44 =	new Paragraph(""+covScTbl.getSpo2()+"/%",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d24.setAlignment(Paragraph.ALIGN_LEFT);
				if(covScTbl.getTemperature()!=null && !covScTbl.getTemperature().equals("")){
					table14.addCell(d14);
					table14.addCell(dc14);
					table14.addCell(d24);
				}
				if(covScTbl.getSpo2()!=null && !covScTbl.getSpo2().equals("")){
					table14.addCell(d34);
					table14.addCell(dc24);
					table14.addCell(d44);
				}
				document.add(table14);
				
				PdfPTable table15 = new PdfPTable(widths1);
				table15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table15.setWidthPercentage(100);
				Paragraph d15 =	new Paragraph("PR",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph d25 =	new Paragraph();
				Paragraph dc15 =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				
				if(covScTbl!=null && covScTbl.getPrBox()!=null)
					d25 =	new Paragraph(""+covScTbl.getPrBox()+"/pmt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				d25.setAlignment(Paragraph.ALIGN_LEFT);
				if(covScTbl.getPrBox()!=null && !covScTbl.getPrBox().equals("")){
					table15.addCell(d15);
					table15.addCell(dc15);
					table15.addCell(d25);
				}
				
				document.add(table15);	
				
						byte[] secLvlAuthSig = null;
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						 if(user.getEmpDetailsTbl().getDigitalSignature()!=null){
								secLvlAuthSig=user.getEmpDetailsTbl().getDigitalSignature();
							}
					if(covScTbl.getSignOff()!=null && (covScTbl.getSignOff().equalsIgnoreCase("1")|| covScTbl.getSignOff().equals("1"))){
						 float[] widthsDR1={1f};
						 PdfPTable table41 = new PdfPTable(widthsDR1);
							table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table41.setWidthPercentage(100);
							if(secLvlAuthSig != null && secLvlAuthSig.length>0){
								Image qrimg	    					=	Image.getInstance(secLvlAuthSig);
								qrimg.scaleToFit(90, 70);
								qrimg.setAlignment(Image.ALIGN_RIGHT);
								PdfPCell n11HHImg = new PdfPCell();
								//n11HHImg.setColspan(2);
								n11HHImg.setBorder(PdfPCell.NO_BORDER);
						    	n11HHImg.setFixedHeight(50f);
						    	n11HHImg.addElement(qrimg);
						    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						    	table41.addCell(n11HHImg);
							}else{
								table41.addCell("");
							}
							PdfPCell n1GN13 =new PdfPCell(new Paragraph("\n"));
							n1GN13.setBorder(PdfPCell.NO_BORDER);
							n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table41.addCell(n1GN13);
							document.add(table41);
							
							Paragraph pForm2			=	new Paragraph("");
				        	pForm2			=	new Paragraph(digiSign,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.NORMAL,Color.BLACK));
				        	pForm2.setAlignment(Paragraph.ALIGN_RIGHT);
				        	document.add(pForm2);
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
							 float[] widths11={1f};
							PdfPTable table1N15 = new PdfPTable(widths11);
							table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table1N15.setWidthPercentage(100);
							Paragraph d1N15 =	new Paragraph("This Note Is Electronically Signed By :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
							d1N15.setAlignment(Paragraph.ALIGN_LEFT);
							table1N15.addCell(d1N15);
							document.add(table1N15);
					}else{
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
								float[] widths11={1f};
								PdfPTable table1N15 = new PdfPTable(widths11);
								table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table1N15.setWidthPercentage(100);
								Paragraph d1N15 =	new Paragraph("This Note Is Electronically Recorded By :"+genBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
								d1N15.setAlignment(Paragraph.ALIGN_LEFT);
								table1N15.addCell(d1N15);
								document.add(table1N15);
							}
							document.close();
					}catch(Exception e){
						}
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
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	public ActionForward saveAncNote(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		//log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		PatientDetailsTbl pdt	=	null;
		EpisodeDetailsTbl edt	=	null;
		AncNoteItemTbl item = null;
		MasterLocationTbl mlt= null;
		AncNoteHeaderTbl hdr =null;
		AncNoteHeaderTbl header=null;
		//TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean saveFlag					=	false;
		boolean str					=	false;
		Integer locId=0;
		try{
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId  = user.getMasterLocationTbl().getLocationId();
			}
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			Date date		 				=	new Date(serverTime);
			//if(tp.isTokenValid(request,true)) {
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("pregnancy")!=null && !request.getParameter("pregnancy").equals("")){
				 header=(AncNoteHeaderTbl)util.getObjectWithTwoConditions("AncNoteHeaderTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "pregnancy", request.getParameter("pregnancy"));
                  if(header!=null){
                	  mlt=new MasterLocationTbl();
                	  mlt.setLocationId(locId);
                	  header.setMasterLocationTbl(mlt);
                	  if(request.getParameter("lmpDate")!=null && !request.getParameter("lmpDate").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("lmpDate"));
							header.setLmpDate(converteddate);
						}else{
							header.setLmpDate(null);
						}
						if(request.getParameter("edDate")!=null && !request.getParameter("edDate").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("edDate"));
							header.setEdDate(converteddate);
						}else{
							header.setEdDate(null);
						}
						if(request.getParameter("pregnancy")!=null && !request.getParameter("pregnancy").equals("") ){
							header.setPregnancy(request.getParameter("pregnancy"));
						}else{
							header.setPregnancy("");
						}
						if(request.getParameter("tt1")!=null && !request.getParameter("tt1").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("tt1"));
							header.setTt1(converteddate);
						}else{
							header.setTt1(null);
						}
						if(request.getParameter("tt2")!=null && !request.getParameter("tt2").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("tt2"));
							header.setTt2(converteddate);
						}else{
							header.setTt2(null);
						}
						if(request.getParameter("obstHistory")!=null && !request.getParameter("obstHistory").equals("")){
							header.setObstHistory(request.getParameter("obstHistory"));
						}else{
							header.setObstHistory("");
						}
						str = util.update(header);
                  }else{
                	  mlt=new MasterLocationTbl();
                	  mlt.setLocationId(locId);
                	    hdr = new AncNoteHeaderTbl();
                	    hdr.setMasterLocationTbl(mlt);
                	    hdr.setGeneratedDate(date);
                	    hdr.setGeneratedTime(date);
                	    hdr.setGeneratedBy(genBy);
      				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") ){
      					pdt	=	new PatientDetailsTbl();
      					pdt.setPatientId(request.getParameter("patientId"));
      					hdr.setPatientDetailsTbl(pdt);
      				}
      				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("") ){
      					edt	=	new EpisodeDetailsTbl();
      					edt.setEpisodeId(request.getParameter("episodeId"));
      					hdr.setEpisodeDetailsTbl(edt);
      				}
      				if(request.getParameter("lmpDate")!=null && !request.getParameter("lmpDate").equals("")){
      					java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("lmpDate"));
      					hdr.setLmpDate(converteddate);
      				}else{
      					hdr.setLmpDate(null);
      				}
      				if(request.getParameter("edDate")!=null && !request.getParameter("edDate").equals("")){
      					java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("edDate"));
      					hdr.setEdDate(converteddate);
      				}else{
      					hdr.setEdDate(null);
      				}
      				if(request.getParameter("pregnancy")!=null && !request.getParameter("pregnancy").equals("") ){
      					hdr.setPregnancy(request.getParameter("pregnancy"));
      				}else{
      					hdr.setPregnancy("");
      				}
      				if(request.getParameter("tt1")!=null && !request.getParameter("tt1").equals("")){
      					java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("tt1"));
      					hdr.setTt1(converteddate);
      				}else{
      					hdr.setTt1(null);
      				}
      				if(request.getParameter("tt2")!=null && !request.getParameter("tt2").equals("")){
      					java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("tt2"));
      					hdr.setTt2(converteddate);
      				}else{
      					hdr.setTt2(null);
      				}
      				if(request.getParameter("obstHistory")!=null && !request.getParameter("obstHistory").equals("")){
      					hdr.setObstHistory(request.getParameter("obstHistory"));
      				}else{
      					hdr.setObstHistory("");
      				}
      				if(request.getParameter("signOffBtn")!=null && !request.getParameter("signOffBtn").equals("")){
      					hdr.setSignOff("1");
      				}else{
      					hdr.setSignOff("0");
      				}
      				str	= util.save(hdr);
                  }
			}
			
			if(str){
				int tokenTblLength	=	Integer.parseInt(request.getParameter("fileTableLength"));
				for(int i=0;i<tokenTblLength;i++){
				
				if(request.getParameter("ancNoteItemId"+i)!=null && !request.getParameter("ancNoteItemId"+i).equals("")){
					//item 	= (AncNoteItemTbl)util.getObject("AncNoteItemTbl", "ancNoteItemId", request.getParameter("ancNoteItemId"+i), 0, 0l);
					item 	= (AncNoteItemTbl)util.getObjectWithTwoConditions("AncNoteItemTbl", "ancNoteItemId", request.getParameter("ancNoteItemId"+i), "", "");
				}
				if(item!=null && !item.equals("")){
					if((request.getParameter("ancWt"+i)!=null && !request.getParameter("ancWt"+i).equals("")) || (request.getParameter("ancBp"+i)!=null && !request.getParameter("ancBp"+i).equals("")) || (request.getParameter("ancPallor"+i)!=null && !request.getParameter("ancPallor"+i).equals("")) || (request.getParameter("gestationalAge"+i)!=null && !request.getParameter("gestationalAge"+i).equals("")) || (request.getParameter("usg"+i)!=null && !request.getParameter("usg"+i).equals("")) || (request.getParameter("clinically"+i)!=null && !request.getParameter("clinically"+i).equals("")) || (request.getParameter("fhs"+i)!=null && !request.getParameter("fhs"+i).equals("")) || (request.getParameter("pp"+i)!=null && !request.getParameter("pp"+i).equals("")) || (request.getParameter("fm"+i)!=null && !request.getParameter("fm"+i).equals("")) || (request.getParameter("adv"+i)!=null && !request.getParameter("adv"+i).equals("")) ){
						if(request.getParameter("episodeVal"+i)!=null && !request.getParameter("episodeVal"+i).equals("") ){
							edt	=	new EpisodeDetailsTbl();
							edt.setEpisodeId(request.getParameter("episodeVal"+i));
							item.setEpisodeDetailsTbl(edt);
						}
						if(request.getParameter("ancDate"+i)!=null && !request.getParameter("ancDate"+i).equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("ancDate"+i));
							item.setAncDate(converteddate);
						}else{
							item.setAncDate(null);
						}
						if(request.getParameter("pregnancy")!=null && !request.getParameter("pregnancy").equals("") ){
							item.setPregnancy(request.getParameter("pregnancy"));
						}else{
							item.setPregnancy("");
						}
						if(request.getParameter("ancWt"+i)!=null && !request.getParameter("ancWt"+i).equals("")){
						 item.setAncWt(request.getParameter("ancWt"+i));
						}else{
							 item.setAncWt("");
						}
						if(request.getParameter("ancBp"+i)!=null && !request.getParameter("ancBp"+i).equals("")){
							 item.setAncBp((request.getParameter("ancBp"+i)));
						}else{
							 item.setAncBp("");
						}
						if(request.getParameter("ancPallor"+i)!=null && !request.getParameter("ancPallor"+i).equals("")){
							 item.setAncPallor((request.getParameter("ancPallor"+i)));
						}else{
							 item.setAncPallor("");
						}
						if(request.getParameter("gestationalAge"+i)!=null && !request.getParameter("gestationalAge"+i).equals("")){
							item.setGestationalAge((request.getParameter("gestationalAge"+i)));
						}else{
						    item.setGestationalAge("");
						}
						if(request.getParameter("usg"+i)!=null && !request.getParameter("usg"+i).equals("")){
							item.setUsg((request.getParameter("usg"+i)));
						}else{
							 item.setUsg("");
						}
						if(request.getParameter("clinically"+i)!=null && !request.getParameter("clinically"+i).equals("")){
							item.setClinically((request.getParameter("clinically"+i)));
						}else{
							 item.setClinically("");
						}
						if(request.getParameter("fhs"+i)!=null && !request.getParameter("fhs"+i).equals("")){
							item.setFhs((request.getParameter("fhs"+i)));
						}else{
							 item.setFhs("");
						}
						if(request.getParameter("pp"+i)!=null && !request.getParameter("pp"+i).equals("")){
							item.setPp((request.getParameter("pp"+i)));
						}else{
							 item.setPp("");
						}
						if(request.getParameter("fm"+i)!=null && !request.getParameter("fm"+i).equals("")){
							item.setFm((request.getParameter("fm"+i)));
						}else{
							 item.setFm("");
						}
						if(request.getParameter("adv"+i)!=null && !request.getParameter("adv"+i).equals("")){
							item.setAdv((request.getParameter("adv"+i)));
						}else{
							 item.setAdv("");
						}
						 mlt=new MasterLocationTbl();
	                	 mlt.setLocationId(locId);
	                	 item.setMasterLocationTbl(mlt);
						if(request.getParameter("ancNoteItemId"+i)!=null && !request.getParameter("ancNoteItemId"+i).equals("")){
						     saveFlag			=	util.update(item);
						}else{
							if(hdr!=null){
							    item.setAncNoteHeaderTbl(hdr);
							}else if(header!=null){
								item.setAncNoteHeaderTbl(header);	
							}
							item.setGeneratedDate(date);
							item.setGeneratedTime(date);
							item.setGeneratedBy(genBy);
							saveFlag			=	util.save(item);
					   }
				 }
				}else{
					if((request.getParameter("ancWt"+i)!=null && !request.getParameter("ancWt"+i).equals("")) || (request.getParameter("ancBp"+i)!=null && !request.getParameter("ancBp"+i).equals("")) || (request.getParameter("ancPallor"+i)!=null && !request.getParameter("ancPallor"+i).equals("")) || (request.getParameter("gestationalAge"+i)!=null && !request.getParameter("gestationalAge"+i).equals("")) || (request.getParameter("usg"+i)!=null && !request.getParameter("usg"+i).equals("")) || (request.getParameter("clinically"+i)!=null && !request.getParameter("clinically"+i).equals("")) || (request.getParameter("fhs"+i)!=null && !request.getParameter("fhs"+i).equals("")) || (request.getParameter("pp"+i)!=null && !request.getParameter("pp"+i).equals("")) || (request.getParameter("fm"+i)!=null && !request.getParameter("fm"+i).equals("")) || (request.getParameter("adv"+i)!=null && !request.getParameter("adv"+i).equals("")) ){
					item = new AncNoteItemTbl();
					if(request.getParameter("episodeVal"+i)!=null && !request.getParameter("episodeVal"+i).equals("") ){
						edt	=	new EpisodeDetailsTbl();
						edt.setEpisodeId(request.getParameter("episodeVal"+i));
						item.setEpisodeDetailsTbl(edt);
					}
					if(request.getParameter("ancDate"+i)!=null && !request.getParameter("ancDate"+i).equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("ancDate"+i));
						item.setAncDate(converteddate);
					}else{
						item.setAncDate(null);
					}
					if(request.getParameter("pregnancy")!=null && !request.getParameter("pregnancy").equals("") ){
						item.setPregnancy(request.getParameter("pregnancy"));
					}else{
						item.setPregnancy("");
					}
					if(request.getParameter("ancWt"+i)!=null && !request.getParameter("ancWt"+i).equals("")){
					 item.setAncWt(request.getParameter("ancWt"+i));
					}else{
						 item.setAncWt("");
					}
					if(request.getParameter("ancBp"+i)!=null && !request.getParameter("ancBp"+i).equals("")){
						 item.setAncBp((request.getParameter("ancBp"+i)));
					}else{
						 item.setAncBp("");
					}
					if(request.getParameter("ancPallor"+i)!=null && !request.getParameter("ancPallor"+i).equals("")){
						 item.setAncPallor((request.getParameter("ancPallor"+i)));
					}else{
						 item.setAncPallor("");
					}
					if(request.getParameter("gestationalAge"+i)!=null && !request.getParameter("gestationalAge"+i).equals("")){
						item.setGestationalAge((request.getParameter("gestationalAge"+i)));
					}else{
						 item.setGestationalAge("");
					}
					if(request.getParameter("usg"+i)!=null && !request.getParameter("usg"+i).equals("")){
						item.setUsg((request.getParameter("usg"+i)));
					}else{
						 item.setUsg("");
					}
					if(request.getParameter("clinically"+i)!=null && !request.getParameter("clinically"+i).equals("")){
						item.setClinically((request.getParameter("clinically"+i)));
					}else{
						 item.setClinically("");
					}
					if(request.getParameter("fhs"+i)!=null && !request.getParameter("fhs"+i).equals("")){
						item.setFhs((request.getParameter("fhs"+i)));
					}else{
						 item.setFhs("");
					}
					if(request.getParameter("pp"+i)!=null && !request.getParameter("pp"+i).equals("")){
						item.setPp((request.getParameter("pp"+i)));
					}else{
						 item.setPp("");
					}
					if(request.getParameter("fm"+i)!=null && !request.getParameter("fm"+i).equals("")){
						item.setFm((request.getParameter("fm"+i)));
					}else{
						 item.setFm("");
					}
					if(request.getParameter("adv"+i)!=null && !request.getParameter("adv"+i).equals("")){
						item.setAdv((request.getParameter("adv"+i)));
					}else{
						 item.setAdv("");
					}
					mlt=new MasterLocationTbl();
                	mlt.setLocationId(locId);
                	item.setMasterLocationTbl(mlt);
					item.setAncNoteHeaderTbl(hdr);
					item.setGeneratedDate(date);
					item.setGeneratedTime(date);
					item.setGeneratedBy(genBy);
					saveFlag			=	util.save(item);
					}
				}
				}
				}
			/*else{
					item = new AncNoteItemTbl();
					if(request.getParameter("ancDate"+i)!=null && !request.getParameter("ancDate"+i).equals("")){
						java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("ancDate"+i));
						item.setAncDate(converteddate);
						
					}
					if(request.getParameter("ancWt"+i)!=null && !request.getParameter("ancWt"+i).equals("")){
					 item.setAncWt(request.getParameter("ancWt"+i));
					}
					if(request.getParameter("ancBp"+i)!=null && !request.getParameter("ancBp"+i).equals("")){
						 item.setAncBp((request.getParameter("ancBp"+i)));
					}
					if(request.getParameter("ancPallor"+i)!=null && !request.getParameter("ancPallor"+i).equals("")){
						 item.setAncPallor((request.getParameter("ancPallor"+i)));
					}
					if(request.getParameter("gestationalAge"+i)!=null && !request.getParameter("gestationalAge"+i).equals("")){
						item.setGestationalAge((request.getParameter("gestationalAge"+i)));
					}
					if(request.getParameter("usg"+i)!=null && !request.getParameter("usg"+i).equals("")){
						item.setUsg((request.getParameter("usg"+i)));
					}
					if(request.getParameter("clinically"+i)!=null && !request.getParameter("clinically"+i).equals("")){
						item.setClinically((request.getParameter("clinically"+i)));
					}
					if(request.getParameter("fhs"+i)!=null && !request.getParameter("fhs"+i).equals("")){
						item.setFhs((request.getParameter("fhs"+i)));
					}
					if(request.getParameter("pp"+i)!=null && !request.getParameter("pp"+i).equals("")){
						item.setPp((request.getParameter("pp"+i)));
					}
					if(request.getParameter("fm"+i)!=null && !request.getParameter("fm"+i).equals("")){
						item.setFm((request.getParameter("fm"+i)));
					}
					if(request.getParameter("adv"+i)!=null && !request.getParameter("adv"+i).equals("")){
						item.setAdv((request.getParameter("adv"+i)));
					}
					item.setAncNoteHeaderTbl(header);
					saveFlag			=	util.save(item);
					
				}*/
			//}
			if(str && saveFlag){
				//request.setAttribute("status","ANC Note submitted Successfully");
				response.getWriter().print("Record(s) saved succssfully");
			}else{
				//request.setAttribute("status","Failed to Save");
				response.getWriter().print("Failed to save record(s)");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
			//}
			//}
		}
		catch(Exception e){
			//log.error(e);
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		//return mapping.findForward("failure");
		}
	public ActionForward signOffForAncNote(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		//log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		AncNoteHeaderTbl header =null;
		//TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean saveFlag					=	false;
		try{
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			Date date		 				=	new Date(serverTime);
			//if(tp.isTokenValid(request,true)) {
				header = (AncNoteHeaderTbl)util.getObject("AncNoteHeaderTbl", "ancNoteHeadId", request.getParameter("ancNoteHeadId"), 0, 0l);
				//Date date				=	new Date();
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("")){
					header.setSignOff("1");
				}else{
					header.setSignOff("0");
				}
				util.update(header);
			
			if(saveFlag){
				//request.setAttribute("status","ANC Note submitted Successfully");
				response.getWriter().print("Record(s) saved succssfully");
			}else{
				//request.setAttribute("status","Failed to Save");
				response.getWriter().print("Failed to save record(s)");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
			
			//}
		}
		catch(Exception e){
			//log.error(e);
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		//return mapping.findForward("failure");
		}
	public ActionForward getAncNote(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getPhysiotherapyNote Method :-----");
		try {
			String episodeId 		= "";
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			String preg             = request.getParameter("preg");
			String patientId 		= request.getParameter("patientId");
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			JsonArray array 		= 	new JsonArray();
			JsonObject row = null;
			String status="";
			List<AncNoteItemTbl> anit = null;
			Integer ancNoteId =0;
			//PhysiotherapyTbl  plist = (PhysiotherapyTbl)util.getObjectWithTwoConditions("PhysiotherapyTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
	//		List<AncNoteItemTbl> anit =(List<AncNoteItemTbl>)util.getObjectListWithTwoConditions("AncNoteItemTbl", "ancNoteHeaderTbl.patientDetailsTbl.patientId", patientId, "ANCNOTE", "");
			if(preg!=null && preg!=""){
			     anit =(List<AncNoteItemTbl>)util.getObjectListWithThreeConditionsAnc("AncNoteItemTbl", "ancNoteHeaderTbl.patientDetailsTbl.patientId", patientId, "ANCNOTE","", "pregnancy",preg);
			}else{
				   ancNoteId = util.getLatestAncNote(episodeId,"episodeId");
				if(ancNoteId!=null && ancNoteId!=0){
					AncNoteItemTbl a = (AncNoteItemTbl)util.getObject("AncNoteItemTbl", "ancNoteItemId", "", ancNoteId, 0l);
					if(a!=null){
						preg = a.getPregnancy();
					}
				}else{
					ancNoteId = util.getLatestAncNote(patientId,"patientId");
					if(ancNoteId!=null && ancNoteId!=0){
						AncNoteItemTbl a = (AncNoteItemTbl)util.getObject("AncNoteItemTbl", "ancNoteItemId", "", ancNoteId, 0l);
						if(a!=null){
							preg = a.getPregnancy();
						}
					}
				}
			     anit =(List<AncNoteItemTbl>)util.getObjectListWithThreeConditionsAnc("AncNoteItemTbl", "ancNoteHeaderTbl.patientDetailsTbl.patientId", patientId, "ANCNOTE","", "pregnancy",preg);
			}
		if(anit!=null && anit.size()>0){
			for(AncNoteItemTbl anit1:anit){
				row = new JsonObject();
				//PatientId
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getAncNoteHeadId()!=null){
					row.addProperty("ancNoteHeadId",anit1.getAncNoteHeaderTbl().getAncNoteHeadId());
				}else{
					row.addProperty("ancNoteHeadId","");
				}
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getLmpDate()!=null){
					row.addProperty("lmpDate",sdf.format(anit1.getAncNoteHeaderTbl().getLmpDate()));
				}else{
					row.addProperty("lmpDate","");
				}
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getEdDate()!=null){
					row.addProperty("edDate",sdf.format(anit1.getAncNoteHeaderTbl().getEdDate()));
				}else{
					row.addProperty("edDate","");
				}
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getObstHistory()!=null){
					row.addProperty("obstHistory",anit1.getAncNoteHeaderTbl().getObstHistory().replaceAll("\\r\\n|\\r|\\n", " "));
				}else{
					row.addProperty("obstHistory","");
				}
				if(anit1.getAncNoteItemId()!=null){
					row.addProperty("ancNoteItemId",anit1.getAncNoteItemId());
				}else{
					row.addProperty("ancNoteItemId","");
				}
				if(anit1.getAncDate()!=null){
					row.addProperty("ancDate",sdf.format(anit1.getAncDate()));
				}else{
					row.addProperty("ancDate","");
				}
				if(anit1.getAncWt()!=null){
					row.addProperty("ancWt",anit1.getAncWt());
				}else{
					row.addProperty("ancWt","");
				}
				if(anit1.getAncBp()!=null){
					row.addProperty("ancBp",anit1.getAncBp());
				}else{
					row.addProperty("ancBp","");
				}
				if(anit1.getAncPallor()!=null){
					row.addProperty("ancPallor",anit1.getAncPallor());
				}else{
					row.addProperty("ancPallor","");
				}
				if(anit1.getGestationalAge()!=null){
					row.addProperty("gestationalAge",anit1.getGestationalAge());
				}else{
					row.addProperty("gestationalAge","");
				}
				if(anit1.getUsg()!=null){
					row.addProperty("usg",anit1.getUsg());
				}else{
					row.addProperty("usg","");
				}
				if(anit1.getClinically()!=null){
					row.addProperty("clinically",anit1.getClinically());
				}else{
					row.addProperty("clinically","");
				}
				if(anit1.getFhs()!=null){
					row.addProperty("fhs",anit1.getFhs());
				}else{
					row.addProperty("fhs","");
				}
				if(anit1.getPp()!=null){
					row.addProperty("pp",anit1.getPp());
				}else{
					row.addProperty("pp","");
				}
				if(anit1.getFm()!=null){
					row.addProperty("fm",anit1.getFm());
				}else{
					row.addProperty("fm","");
				}
				if(anit1.getAdv()!=null){
					row.addProperty("adv",anit1.getAdv());
				}else{
					row.addProperty("adv","");
				}
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getSignOff()!=null){
					row.addProperty("signOff",anit1.getAncNoteHeaderTbl().getSignOff());
				}else{
					row.addProperty("signOff","");
				}
			    if(anit1.getEpisodeDetailsTbl()!=null && anit1.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.addProperty("episodeId",anit1.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
			    EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0l);
				   if(e!=null){
					  status = e.getStatus();
				   }
				row.addProperty("status",status);
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getPregnancy()!=null){
					row.addProperty("pregnancy",anit1.getAncNoteHeaderTbl().getPregnancy());
				}else{
					row.addProperty("pregnancy","");
				}
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getTt1()!=null){
					row.addProperty("tt1",sdf.format(anit1.getAncNoteHeaderTbl().getTt1()));
				}else{
					row.addProperty("tt1","");
				}
				if(anit1.getAncNoteHeaderTbl()!=null && anit1.getAncNoteHeaderTbl().getTt2()!=null){
					row.addProperty("tt2",sdf.format(anit1.getAncNoteHeaderTbl().getTt2()));
				}else{
					row.addProperty("tt2","");
				}
				array.add(row);
			}
		}
		/*	if(plist!=null){
				row = new JsonObject();
				//PatientId
				if(plist.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",plist.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(plist.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",plist.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//physioId
				if(plist.getPhysioId() != 0){
					row.addProperty("physioId",plist.getPhysioId());
				}else{
					row.addProperty("physioId","");
				}
				//rankinScaleDrop
				if(plist.getRankinScaleDrop()!=null && !plist.getRankinScaleDrop().equals("")){
					row.addProperty("rankinScaleDrop",plist.getRankinScaleDrop());
				}else{
					row.addProperty("rankinScaleDrop","");
				}
				//feeding
				if(plist.getFeeding()!=null && !plist.getFeeding().equals("") ){
					row.addProperty("feeding",plist.getFeeding());
				}else{
					row.addProperty("feeding","");
				}
				//bathing
				if(plist.getBathing()!=null && !plist.getBathing().equals("")){
					row.addProperty("bathing",plist.getBathing());
				}else{
					row.addProperty("bathing","");
				}
				//grooming
				if(plist.getGrooming()!=null && !plist.getGrooming().equals("")){
					row.addProperty("grooming",plist.getGrooming());
				}else{
					row.addProperty("grooming","");
				}
				//dressing
				if(plist.getDressing()!=null && !plist.getDressing().equals("")){
					row.addProperty("dressing",plist.getDressing());
				}else{
					row.addProperty("dressing","");
				}
				//bowels
				if(plist.getBowels()!=null && !plist.getBowels().equals("")){
					row.addProperty("bowels",plist.getBowels());
				}else{
					row.addProperty("bowels","");
				}
				//bladder
				if(plist.getBladder()!=null && !plist.getBladder().equals("")){
					row.addProperty("bladder",plist.getBladder());
				}else{
					row.addProperty("bladder","");
				}
				//toiletUse
				if(plist.getToiletUse()!=null && !plist.getToiletUse().equals("") ){
					row.addProperty("toiletUse",plist.getToiletUse());
				}else{
					row.addProperty("toiletUse","");
				}
				//transfers
				if(plist.getTransfers()!=null && !plist.getTransfers().equals("") ){
					row.addProperty("transfers",plist.getTransfers());
				}else{
					row.addProperty("transfers","");
				}
				//mobility
				if(plist.getMobility()!=null && !plist.getMobility().equals("") ){
					row.addProperty("mobility",plist.getMobility());
				}else{
					row.addProperty("mobility","");
				}
				//stairs
				if(plist.getStairs()!=null && !plist.getStairs().equals("")){
					row.addProperty("stairs",plist.getStairs());
				}else{
					row.addProperty("stairs","");
				}
				//consciousness
				if(plist.getConsciousness()!=null && !plist.getConsciousness().equals("")){
					row.addProperty("consciousness",plist.getConsciousness());
				}else{
					row.addProperty("consciousness","");
				}
				//patientAge
				if(plist.getPatientAge()!=null && !plist.getPatientAge().equals("")){
					row.addProperty("patientAge",plist.getPatientAge());
				}else{
					row.addProperty("patientAge","");
				}
				//patientEyes
				if(plist.getPatientEyes()!=null && !plist.getPatientEyes().equals("") ){
					row.addProperty("patientEyes",plist.getPatientEyes());
				}else{
					row.addProperty("patientEyes","");
				}
				//gaze
				if(plist.getGaze()!=null && !plist.getGaze().equals("") ){
					row.addProperty("gaze",plist.getGaze());
				}else{
					row.addProperty("gaze","");
				}
				//visualField
				if(plist.getVisualField()!=null && !plist.getVisualField().equals("") ){
					row.addProperty("visualField",plist.getVisualField());
				}else{
					row.addProperty("visualField","");
				}
				//facialParesis
				if(plist.getFacialParesis()!=null && !plist.getFacialParesis().equals("") ){
					row.addProperty("facialParesis",plist.getFacialParesis());
				}else{
					row.addProperty("facialParesis","");
				}
				//rightArm
				if(plist.getRightArm()!=null && !plist.getRightArm().equals("")){
					row.addProperty("rightArm",plist.getRightArm());
				}else{
					row.addProperty("rightArm","");
				}
				//lefttArm
				if(plist.getLefttArm()!=null && !plist.getLefttArm().equals("")){
					row.addProperty("lefttArm",plist.getLefttArm());
				}else{
					row.addProperty("lefttArm","");
				}
				//rightLeg
				if(plist.getRightLeg()!=null && !plist.getRightLeg().equals("")){
					row.addProperty("rightLeg",plist.getRightLeg());
				}else{
					row.addProperty("rightLeg","");
				}
				//leftLeg
				if(plist.getLeftLeg()!=null && !plist.getLeftLeg().equals("")){
					row.addProperty("leftLeg",plist.getLeftLeg());
				}else{
					row.addProperty("leftLeg","");
				}
				//limbAtaxia
				if(plist.getLimbAtaxia()!=null && !plist.getLimbAtaxia().equals("")){
					row.addProperty("limbAtaxia",plist.getLimbAtaxia());
				}else{
					row.addProperty("limbAtaxia","");
				}
				//pinprick
				if(plist.getPinprick()!=null && !plist.getPinprick().equals("")){
					row.addProperty("pinprick",plist.getPinprick());
				}else{
					row.addProperty("pinprick","");
				}
				//language
				if(plist.getLanguage()!=null && !plist.getLanguage().equals("")){
					row.addProperty("language",plist.getLanguage());
				}else{
					row.addProperty("language","");
				}
				//dysarthria
				if(plist.getDysarthria()!=null && !plist.getDysarthria().equals("")){
					row.addProperty("dysarthria",plist.getDysarthria());
				}else{
					row.addProperty("dysarthria","");
				}
				//inattention
				if(plist.getInattention()!=null && !plist.getInattention().equals("")){
					row.addProperty("inattention",plist.getInattention());
				}else{
					row.addProperty("inattention","");
				}
				//impairment
				if(plist.getImpairment()!=null && !plist.getImpairment().equals("")){
					row.addProperty("impairment",plist.getImpairment());
				}else{
					row.addProperty("impairment","");
				}
				//disorder
				if(plist.getDisorder()!=null && !plist.getDisorder().equals("")){
					row.addProperty("disorder",plist.getDisorder());
				}else{
					row.addProperty("disorder","");
				}
				//depression
				if(plist.getDepression()!=null && !plist.getDepression().equals("")){
					row.addProperty("depression",plist.getDepression());
				}else{
					row.addProperty("depression","");
				}
				//motivation
				if(plist.getMotivation()!=null && !plist.getMotivation().equals("")){
					row.addProperty("motivation",plist.getMotivation());
				}else{
					row.addProperty("motivation","");
				}
				//speech
				if(plist.getSpeech()!=null && !plist.getSpeech().equals("")){
					row.addProperty("speech",plist.getSpeech());
				}else{
					row.addProperty("speech","");
				}
				//salivation
				if(plist.getSalivation()!=null && !plist.getSalivation().equals("")){
					row.addProperty("salivation",plist.getSalivation());
				}else{
					row.addProperty("salivation","");
				}
				//swallowing
				if(plist.getSwallowing()!=null && !plist.getSwallowing().equals("")){
					row.addProperty("swallowing",plist.getSwallowing());
				}else{
					row.addProperty("swallowing","");
				}
				//handwriting
				if(plist.getHandwriting() !=null && ! plist.getHandwriting().equals("")){
					row.addProperty("handwriting",plist.getHandwriting());
				}else{
					row.addProperty("handwriting","");
				}
				//utensils
				if(plist.getUtensils()!=null && !plist.getUtensils().equals("")){
					row.addProperty("utensils",plist.getUtensils());
				}else{
					row.addProperty("utensils","");
				}
				//updrsDressing
				if(plist.getUpdrsDressing()!=null && !plist.getUpdrsDressing().equals("") ){
					row.addProperty("updrsDressing",plist.getUpdrsDressing());
				}else{
					row.addProperty("updrsDressing","");
				}
				//hygiene
				if(plist.getHygiene()!=null && !plist.getHygiene().equals("")){
					row.addProperty("hygiene",plist.getHygiene());
				}else{
					row.addProperty("hygiene","");
				}
				//bedClothes
				if(plist.getBedClothes()!=null && !plist.getBedClothes().equals("")){
					row.addProperty("bedClothes",plist.getBedClothes());
				}else{
					row.addProperty("bedClothes","");
				}
				//falling
				if(plist.getFalling()!=null && !plist.getFalling().equals("")){
					row.addProperty("falling",plist.getFalling());
				}else{
					row.addProperty("falling","");
				}
				//freezing
				if(plist.getFreezing()!=null && !plist.getFreezing().equals("")){
					row.addProperty("freezing",plist.getFreezing());
				}else{
					row.addProperty("freezing","");
				}
				//walking
				if(plist.getWalking()!=null && !plist.getWalking().equals("")){
					row.addProperty("walking",plist.getWalking());
				}else{
					row.addProperty("walking","");
				}
				//tremor
				if(plist.getTremor()!=null && !plist.getTremor().equals("") ){
					row.addProperty("tremor",plist.getTremor());
				}else{
					row.addProperty("tremor","");
				}
				//parkinsonism
				if(plist.getParkinsonism()!=null && !plist.getParkinsonism().equals("") ){
					row.addProperty("parkinsonism",plist.getParkinsonism());
				}else{
					row.addProperty("parkinsonism","");
				}
				//motorSpeech
				if(plist.getMotorSpeech()!=null && !plist.getMotorSpeech().equals("") ){
					row.addProperty("motorSpeech",plist.getMotorSpeech());
				}else{
					row.addProperty("motorSpeech","");
				}
				//motorExpression
				if(plist.getMotorExpression()!=null && !plist.getMotorExpression().equals("")){
					row.addProperty("motorExpression",plist.getMotorExpression());
				}else{
					row.addProperty("motorExpression","");
				}
				//motorTremor
				if(plist.getMotorTremor()!=null && !plist.getMotorTremor().equals("")){
					row.addProperty("motorTremor",plist.getMotorTremor());
				}else{
					row.addProperty("motorTremor","");
				}
				//motorHands
				if(plist.getMotorHands()!=null && !plist.getMotorHands().equals("")){
					row.addProperty("motorHands",plist.getMotorHands());
				}else{
					row.addProperty("motorHands","");
				}
				//motorRigidity
				if(plist.getMotorRigidity()!=null && !plist.getMotorRigidity().equals("") ){
					row.addProperty("motorRigidity",plist.getMotorRigidity());
				}else{
					row.addProperty("motorRigidity","");
				}
				//motorFinger
				if(plist.getMotorFinger()!=null && !plist.getMotorFinger().equals("") ){
					row.addProperty("motorFinger",plist.getMotorFinger());
				}else{
					row.addProperty("motorFinger","");
				}
				//motorMovements
				if(plist.getMotorMovements()!=null && !plist.getMotorMovements().equals("") ){
					row.addProperty("motorMovements",plist.getMotorMovements());
				}else{
					row.addProperty("motorMovements","");
				}
				//motorRapid
				if(plist.getMotorRapid()!=null && !plist.getMotorRapid().equals("") ){
					row.addProperty("motorRapid",plist.getMotorRapid());
				}else{
					row.addProperty("motorRapid","");
				}
				//motorLeg
				if(plist.getMotorLeg()!=null && !plist.getMotorLeg().equals("")){
					row.addProperty("motorLeg",plist.getMotorLeg());
				}else{
					row.addProperty("motorLeg","");
				}
				//motorChair
				if(plist.getMotorChair()!=null && !plist.getMotorChair().equals("")){
					row.addProperty("motorChair",plist.getMotorChair());
				}else{
					row.addProperty("motorChair","");
				}
				//motorPosture
				if(plist.getMotorPosture()!=null && !plist.getMotorPosture().equals("")){
					row.addProperty("motorPosture",plist.getMotorPosture());
				}else{
					row.addProperty("motorPosture","");
				}
				//motorGait
				if(plist.getMotorGait()!=null && !plist.getMotorGait().equals("")){
					row.addProperty("motorGait",plist.getMotorGait());
				}else{
					row.addProperty("motorGait","");
				}
				//motorStability
				if(plist.getMotorStability()!=null && !plist.getMotorStability().equals("")){
					row.addProperty("motorStability",plist.getMotorStability());
				}else{
					row.addProperty("motorStability","");
				}
				//motorHypokinesia
				if(plist.getMotorHypokinesia()!=null && !plist.getMotorHypokinesia().equals("")){
					row.addProperty("motorHypokinesia",plist.getMotorHypokinesia());
				}else{
					row.addProperty("motorHypokinesia","");
				}
				//dyskinesiasDuration
				if(plist.getDyskinesiasDuration()!=null && !plist.getDyskinesiasDuration().equals("")){
					row.addProperty("dyskinesiasDuration",plist.getDyskinesiasDuration());
				}else{
					row.addProperty("dyskinesiasDuration","");
				}
				//dyskinesiasDisability
				if(plist.getDyskinesiasDisability()!=null && !plist.getDyskinesiasDisability().equals("")){
					row.addProperty("dyskinesiasDisability",plist.getDyskinesiasDisability());
				}else{
					row.addProperty("dyskinesiasDisability","");
				}
				//dyskinesiasPainful
				if(plist.getDyskinesiasPainful()!=null && !plist.getDyskinesiasPainful().equals("")){
					row.addProperty("dyskinesiasPainful",plist.getDyskinesiasPainful());
				}else{
					row.addProperty("dyskinesiasPainful","");
				}
				//dyskinesiasDystonia
				if(plist.getDyskinesiasDystonia()!=null && !plist.getDyskinesiasDystonia().equals("")){
					row.addProperty("dyskinesiasDystonia",plist.getDyskinesiasDystonia());
				}else{
					row.addProperty("dyskinesiasDystonia","");
				}
				//periodsPredictable
				if(plist.getPeriodsPredictable()!=null && !plist.getPeriodsPredictable().equals("")){
					row.addProperty("periodsPredictable",plist.getPeriodsPredictable());
				}else{
					row.addProperty("periodsPredictable","");
				}
				//periodsUnpredictable
				if(plist.getPeriodsUnpredictable()!=null && !plist.getPeriodsUnpredictable().equals("")){
					row.addProperty("periodsUnpredictable",plist.getPeriodsUnpredictable());
				}else{
					row.addProperty("periodsUnpredictable","");
				}
				//periodsComeonSudden
				if(plist.getPeriodsComeonSudden()!=null && !plist.getPeriodsComeonSudden().equals("")){
					row.addProperty("periodsComeonSudden",plist.getPeriodsComeonSudden());
				}else{
					row.addProperty("periodsComeonSudden","");
				}
				//patientWalking
				if(plist.getPatientWalking()!=null && !plist.getPatientWalking().equals("")){
					row.addProperty("patientWalking",plist.getPatientWalking());
				}else{
					row.addProperty("patientWalking","");
				}
				//insomnia
				if(plist.getInsomnia()!=null && !plist.getInsomnia().equals("")){
					row.addProperty("insomnia",plist.getInsomnia());
				}else{
					row.addProperty("insomnia","");
				}
				//anorexia
				if(plist.getAnorexia()!=null && !plist.getAnorexia().equals("")){
					row.addProperty("anorexia",plist.getAnorexia());
				}else{
					row.addProperty("anorexia","");
				}
				//orthostasis
				if(plist.getOrthostasis() !=null && !plist.getOrthostasis().equals("")){
					row.addProperty("orthostasis",plist.getOrthostasis());
				}else{
					row.addProperty("orthostasis","");
				}
				//hoehnAndYahrstaging
				if(plist.getHoehnAndYahrstaging()!=null && !plist.getHoehnAndYahrstaging().equals("")){
					row.addProperty("hoehnAndYahrstaging",plist.getHoehnAndYahrstaging());
				}else{
					row.addProperty("hoehnAndYahrstaging","");
				}
				//rankinTotal
				if(plist.getRankinTotal()!=null && !plist.getRankinTotal().equals("") ){
					row.addProperty("rankinTotal",plist.getRankinTotal());
				}else{
					row.addProperty("rankinTotal","");
				}
				//barthelIndexTotal
				if(plist.getBarthelIndexTotal()!=null && !plist.getBarthelIndexTotal().equals("")){
					row.addProperty("barthelIndexTotal",plist.getBarthelIndexTotal());
				}else{
					row.addProperty("barthelIndexTotal","");
				}
				//nihStrokeScaleTotal
				if(plist.getNihStrokeScaleTotal()!=null && !plist.getNihStrokeScaleTotal().equals("")){
					row.addProperty("nihStrokeScaleTotal",plist.getNihStrokeScaleTotal());
				}else{
					row.addProperty("nihStrokeScaleTotal","");
				}
				//updrsMoodTotal
				if(plist.getUpdrsMoodTotal()!=null && !plist.getUpdrsMoodTotal().equals("")){
					row.addProperty("updrsMoodTotal",plist.getUpdrsMoodTotal());
				}else{
					row.addProperty("updrsMoodTotal","");
				}
				//updrsDailylivingTotal
				if(plist.getUpdrsDailylivingTotal()!=null && !plist.getUpdrsDailylivingTotal().equals("")){
					row.addProperty("updrsDailylivingTotal",plist.getUpdrsDailylivingTotal());
				}else{
					row.addProperty("updrsDailylivingTotal","");
				}
				//updrsMotorexamTotal
				if(plist.getUpdrsMotorexamTotal()!=null && !plist.getUpdrsMotorexamTotal().equals("")){
					row.addProperty("updrsMotorexamTotal",plist.getUpdrsMotorexamTotal());
				}else{
					row.addProperty("updrsMotorexamTotal","");
				}
				//updrsDyskinesiasTotal
				if(plist.getUpdrsDyskinesiasTotal()!=null && !plist.getUpdrsDyskinesiasTotal().equals("") ){
					row.addProperty("updrsDyskinesiasTotal",plist.getUpdrsDyskinesiasTotal());
				}else{
					row.addProperty("updrsDyskinesiasTotal","");
				}
				//updrsClinicalTotal
				if(plist.getUpdrsClinicalTotal()!=null && !plist.getUpdrsClinicalTotal().equals("") ){
					row.addProperty("updrsClinicalTotal",plist.getUpdrsClinicalTotal());
				}else{
					row.addProperty("updrsClinicalTotal","");
				}
				//updrsOtherclinicalTotal
				if(plist.getUpdrsOtherclinicalTotal()!=null && !plist.getUpdrsOtherclinicalTotal().equals("") ){
					row.addProperty("updrsOtherclinicalTotal",plist.getUpdrsOtherclinicalTotal());
				}else{
					row.addProperty("updrsOtherclinicalTotal","");
				}
				//updrsHoehnandyahrTotal
				if(plist.getUpdrsHoehnandyahrTotal()!=null && !plist.getUpdrsHoehnandyahrTotal().equals("")){
					row.addProperty("updrsHoehnandyahrTotal",plist.getUpdrsHoehnandyahrTotal());
				}else{
					row.addProperty("updrsHoehnandyahrTotal","");
				}
				//saraGait
				if(plist.getSaraGait()!=null && !plist.getSaraGait().equals("")){
					row.addProperty("saraGait",plist.getSaraGait());
				}else{
					row.addProperty("saraGait","");
				}
				//saraStance
				if(plist.getSaraStance()!=null && !plist.getSaraStance().equals("")){
					row.addProperty("saraStance",plist.getSaraStance());
				}else{
					row.addProperty("saraStance","");
				}
				//saraSitting
				if(plist.getSaraSitting()!=null && !plist.getSaraSitting().equals("")){
					row.addProperty("saraSitting",plist.getSaraSitting());
				}else{
					row.addProperty("saraSitting","");
				}
				//saraSpeechDisturbance
				if(plist.getSaraSpeechDisturbance()!=null && !plist.getSaraSpeechDisturbance().equals("")){
					row.addProperty("saraSpeechDisturbance",plist.getSaraSpeechDisturbance());
				}else{
					row.addProperty("saraSpeechDisturbance","");
				}
				//saraFingerChase
				if(plist.getSaraFingerChase()!=null && !plist.getSaraFingerChase().equals("")){
					row.addProperty("saraFingerChase",plist.getSaraFingerChase());
				}else{
					row.addProperty("saraFingerChase","");
				}
				//saraNoseFinger
				if(plist.getSaraNoseFinger()!=null && !plist.getSaraNoseFinger().equals("")){
					row.addProperty("saraNoseFinger",plist.getSaraNoseFinger());
				}else{
					row.addProperty("saraNoseFinger","");
				}
				//saraHandMovements
				if(plist.getSaraHandMovements()!=null && !plist.getSaraHandMovements().equals("")){
					row.addProperty("saraHandMovements",plist.getSaraHandMovements());
				}else{
					row.addProperty("saraHandMovements","");
				}
				//saraHeelShin
				if(plist.getSaraHeelShin()!=null && !plist.getSaraHeelShin().equals("")){
					row.addProperty("saraHeelShin",plist.getSaraHeelShin());
				}else{
					row.addProperty("saraHeelShin","");
				}
				//saraGainTotal
				if(plist.getSaraGainTotal()!=null && !plist.getSaraGainTotal().equals("")){
					row.addProperty("saraGainTotal",plist.getSaraGainTotal());
				}else{
					row.addProperty("saraGainTotal","");
				}
				if(plist.getGradeOneCheck()!=null){
					row.addProperty("gradeOneCheck",plist.getGradeOneCheck());
				}else{
					row.addProperty("gradeOneCheck","");
				}
				if(plist.getGradeTwoCheck()!=null){
					row.addProperty("gradeTwoCheck",plist.getGradeTwoCheck());
				}else{
					row.addProperty("gradeTwoCheck","");
				}
				if(plist.getGradeThreeCheck()!=null){
					row.addProperty("gradeThreeCheck",plist.getGradeThreeCheck());
				}else{
					row.addProperty("gradeThreeCheck","");
				}
				if(plist.getGradeFourCheck()!=null){
					row.addProperty("gradeFourCheck",plist.getGradeFourCheck());
				}else{
					row.addProperty("gradeFourCheck","");
				}
				if(plist.getGradeFiveCheck()!=null){
					row.addProperty("gradeFiveCheck",plist.getGradeFiveCheck());
				}else{
					row.addProperty("gradeFiveCheck","");
				}
				if(plist.getGradeSixCheck()!=null){
					row.addProperty("gradeSixCheck",plist.getGradeSixCheck());
				}else{
					row.addProperty("gradeSixCheck","");
				}
				
				if(plist.getRankinScaleCheck()!=null){
					row.addProperty("rankinScaleCheck",plist.getRankinScaleCheck());
				}else{
					row.addProperty("rankinScaleCheck","");
				}
				if(plist.getBarthelIndexCheck()!=null){
					row.addProperty("barthelIndexCheck",plist.getBarthelIndexCheck());
				}else{
					row.addProperty("barthelIndexCheck","");
				}
				if(plist.getBrackmannCheck()!=null){
					row.addProperty("brackmannCheck",plist.getBrackmannCheck());
				}else{
					row.addProperty("brackmannCheck","");
				}
				if(plist.getSaraGaitCheck()!=null){
					row.addProperty("saraGaitCheck",plist.getSaraGaitCheck());
				}else{
					row.addProperty("saraGaitCheck","");
				}
				if(plist.getUpdrsMoodCheck()!=null){
					row.addProperty("updrsMoodCheck",plist.getUpdrsMoodCheck());
				}else{
					row.addProperty("updrsMoodCheck","");
				}
				if(plist.getNihStrokeCheck()!=null){
					row.addProperty("nihStrokeCheck",plist.getNihStrokeCheck());
				}else{
					row.addProperty("nihStrokeCheck","");
				}	
				//SignOff
				if(plist.getSignOff()!=null){
					row.addProperty("signOff",plist.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(plist.getGeneratedBy()!=null && !plist.getGeneratedBy().equals("")){
					row.addProperty("genBy",plist.getGeneratedBy());
				}else{
					row.addProperty("genBy","");
				}
				//genTime
				if(plist.getGeneratedDate()!=null){
					row.addProperty("genDate",sdft.format(plist.getGeneratedDate()));
				}else{
					row.addProperty("genDate","");
				}
				
				array.add(row);
			}*/
			response.setContentType("text/html");
			response.getWriter().print("{\"physiotherapyNote\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward printBill(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		HttpSession sessionL						=	request.getSession(false);
		UserProfilesTbl userL					=	(UserProfilesTbl)sessionL.getAttribute("LoginDetails");
		String patientId="";
		String episodeId="";
		String headerId="";
		ArrayList list=null;
	//	String template="";
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") )
		{
			patientId    =  request.getParameter("patientId").toString();
		}
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("") )
		{
			episodeId    =  request.getParameter("episodeId").toString();
		}/*
		if(request.getParameter("template")!=null && !request.getParameter("template").equals("") && request.getParameter("template").equals("ANC") ){
			template = request.getParameter("template");
		}
		*/
		String pregnancy="";
		
		try{
			AncNoteItemTbl covScTbl= new AncNoteItemTbl();	
			if(patientId!=null){
				covScTbl=(AncNoteItemTbl)util.getObjectWithTwoConditionsUniqueResult("AncNoteItemTbl","episodeDetailsTbl.episodeId", episodeId,"ANCNOTE","");
				if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl()!=null && covScTbl.getAncNoteHeaderTbl().getAncNoteHeadId()!=null){
					Integer noteHeadId = covScTbl.getAncNoteHeaderTbl().getAncNoteHeadId();
					AncNoteHeaderTbl a = (AncNoteHeaderTbl)util.getObject("AncNoteHeaderTbl", "ancNoteHeadId", "", noteHeadId, 0l);
					if(a!=null){
						pregnancy = a.getPregnancy();
					}
				}
			}/*else if(episodeId!=null)	{
				EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0l);
				if(e!=null && e.getStatus()!=null && e.getStatus()!="" && e.getStatus().equals("close")){
					covScTbl=(AncNoteHeaderTbl)util.getObjectWithTwoConditionsUniqueResult("AncNoteHeaderTbl","episodeDetailsTbl.episodeId", episodeId,"ANCNOTE","");
				}else{
					covScTbl=(AncNoteHeaderTbl)util.getObjectWithTwoConditionsUniqueResult("AncNoteHeaderTbl","patientDetailsTbl.patientId", patientId,"ANCNOTE","");
				}
			}*/
			String fName="";
			String pTitle="";
			String lName="";
			String patName="";
			String age="";
			String genderSingleL="";
			String genderDesc="";
			String lmpDate="";
			String tt1="";
			String tt2="";
		
			String eddDate="";
			String obstHistory="";
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl()!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
				pTitle	=	covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl()!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getFirstName()!=null){
				fName	=	covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getFirstName();
				fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
			}if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl()!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getLastName()!=null){
				lName	=	 covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getLastName();
			}
			patName	=	pTitle+" "+fName+" "+lName;	
			
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getDob()!=null){
				String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getDob()));
				if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
					String[] splited = agefull.split("Y");//Split the string by spaces
					if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
						age	=	splited[0]+"Y";
					}
				}else{
					age	=	agefull;
				}
			}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null){
				genderDesc	=	covScTbl.getAncNoteHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
				if(genderDesc.equalsIgnoreCase("Male")){
					genderSingleL	=	"M";
				}else{
					genderSingleL	=	"F";
				}
			}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getLmpDate()!=null){
			lmpDate = sdfd1.format(covScTbl.getAncNoteHeaderTbl().getLmpDate());
			}
			/*if(covScTbl!=null && covScTbl.getPregnancy()!=null){
				pregnancy = covScTbl.getPregnancy();
			}*/
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getTt1()!=null){
				tt1 = sdfd1.format(covScTbl.getAncNoteHeaderTbl().getTt1());
				}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getTt2()!=null){
				tt2 = sdfd1.format(covScTbl.getAncNoteHeaderTbl().getTt2());
				}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getLmpDate()!=null){
				eddDate = sdfd1.format(covScTbl.getAncNoteHeaderTbl().getEdDate());
				}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getObstHistory()!=null){
				obstHistory = covScTbl.getAncNoteHeaderTbl().getObstHistory();
			}
			if(covScTbl!=null && covScTbl.getAncNoteHeaderTbl().getAncNoteHeadId()!=null){
			headerId=covScTbl.getAncNoteHeaderTbl().getAncNoteHeadId().toString();
			}
			//list=(ArrayList<Object>)util.getObject("AncNoteItemTbl", "ancNoteHeaderTbl.ancNoteHeadId", headerId, 0, 0l);
			if(patientId!=null){
			    list=util.tableDetailsOrderBy("AncNoteItemTbl", "ancNoteHeaderTbl.patientDetailsTbl.patientId", patientId,"pregnancy",pregnancy,"ANC_NOTE_ITEM_ID");
			}/*else if(episodeId!=null){
				EpisodeDetailsTbl e = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0l);
				if(e!=null && e.getStatus()!=null && e.getStatus()!="" && e.getStatus().equals("close")){
			     	list=util.tableDetailsOrderBy("AncNoteItemTbl", "episodeDetailsTbl.episodeId", episodeId,"pregnancy",pregnancy,"ANC_NOTE_ITEM_ID");
				}else{
				    list=util.tableDetailsOrderBy("AncNoteItemTbl", "ancNoteHeaderTbl.patientDetailsTbl.patientId", patientId,"pregnancy",pregnancy,"ANC_NOTE_ITEM_ID");
				}
			}*/
			if(list!=null){
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str1 				=	 request.getRealPath("/");
			String str="";
			Path path3 =Paths.get(".");
			boolean flagExe=true;
			String envPath=System.getenv("HMIS_REPORTS_LOC");
			if(envPath!=null && !envPath.equals("")){boolean isEmpDependent	 = false;// true if not an direct employee
			String parentEmpId		 = null;
			//Added By Vignesh Korvi@Dependency Patient's data documents uploading in server reports.
			
			PatientDetailsTbl doc	 =	null;
			EpisodeDetailsTbl epdtbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditionsUniqueResult("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			/*ArrayList<PatientDetailsTbl> depEmpList=(ArrayList<PatientDetailsTbl>)util.tableDetails("PatientDetailsTbl", "depEmpId", patientId);
			Iterator dept=depEmpList.iterator();
			while(dept.hasNext()){
				doc=(PatientDetailsTbl)dept.next();
			}*/
			if(epdtbl.getPatientDetailsTbl().getDepEmpId()!=null && !epdtbl.getPatientDetailsTbl().getDepEmpId().equalsIgnoreCase("")){
				isEmpDependent = true;
				parentEmpId	   = epdtbl.getPatientDetailsTbl().getDepEmpId();
			}
			
			episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(epdtbl.getGeneratedDate());
			if(isEmpDependent){
				Path path = Paths.get(envPath+"/");
				Path path1 = Paths.get(envPath+"/"+parentEmpId);
				Path path1a = Paths.get(envPath+"/"+parentEmpId+"/"+patientId);
				Path path2 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId);
				path3 = Paths.get(envPath+"/"+parentEmpId+"/"+patientId+"/"+episodeId+"/Certificates");
				if (!Files.exists(path)) {
					Files.createDirectory(path);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 0");
				} 
				if(!Files.exists(path1)) {
					Files.createDirectory(path1);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 1");
				}
				if(!Files.exists(path1a)) {
					Files.createDirectory(path1a);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 1a");
				}
				if(!Files.exists(path2)){
		        	Files.createDirectory(path2);
		        }else{
		        	System.out.println("REPORTS DIRECTORY ELSE 2");
		        }
				if(!Files.exists(path3)){
					Files.createDirectory(path3);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 3");
				}
			}else{

				Path path = Paths.get(envPath+"/");
				Path path1 = Paths.get(envPath+"/"+patientId);
				Path path1a = Paths.get(envPath+"/"+patientId+"/"+patientId);
				Path path2 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId);
				path3 = Paths.get(envPath+"/"+patientId+"/"+patientId+"/"+episodeId+"/Certificates");
				if (!Files.exists(path)) {
					Files.createDirectory(path);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 0");
				} 
				if(!Files.exists(path1)) {
					Files.createDirectory(path1);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 1");
				}
				if(!Files.exists(path1a)) {
					Files.createDirectory(path1a);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 1a");
				}
				if(!Files.exists(path2)){
		        	Files.createDirectory(path2);
		        }else{
		        	System.out.println("REPORTS DIRECTORY ELSE 2");
		        }
				if(!Files.exists(path3)){
					Files.createDirectory(path3);
				}else{
					System.out.println("REPORTS DIRECTORY ELSE 3");
				}
				
			}
		}else{
			flagExe=false;
			
		}
				if(flagExe)
				str = path3 + "/AncNote"+"_"+episodeId+".pdf";
				str1 					=	 str1+"/Prints/AncNote_"+episodeId+".pdf";
			if(flagExe)
			PdfWriter.getInstance(document,new FileOutputStream(str));
			PdfWriter.getInstance(document,new FileOutputStream(str1));
			document.open();
		
			//document.add(new Paragraph("\n"));
			float[] widthsH={0.15f,0.35f,0.1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(100);
	        
	        float[] headerWidths={1f};
			PdfPTable taHead = new PdfPTable(headerWidths);
			taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			taHead.setWidthPercentage(100);
			//Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			PdfPCell cellHeader = new PdfPCell();
			PdfPTable taHeader = new PdfPTable(1);
	    	Image qrimgHead;
	    	//Rahiman code start here
			if(userL.getMasterLocationTbl().getLocationId() == 1001){
				qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			}else{
				qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			}
			//Rahiman code end here
			//qrimgF.scaleToFit(50, 50);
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
				
				Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);
				
				
				Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				//n1M1.addElement(pa1);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
			    //document.add(new Paragraph("\n"));
			    
	        document.add(tableH);
	       
			
	        document.add(new Paragraph("\n"));
	        document.add(new Paragraph("\n"));
	        
			float[] widths={0.30f,0.28f,0.20f,0.32f,0.20f,0.32f};
			//float[] widths1={0.32f,0.68f};
			float[] widths1={0.45f,0.05f,0.50f};
			
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.getDefaultCell().disableBorderSide(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a3 = new PdfPCell(new Paragraph("LMP :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  a4 = new PdfPCell(new Paragraph(""+lmpDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a5 = new PdfPCell(new Paragraph("Pregnancy:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  a6 = new PdfPCell(new Paragraph(""+pregnancy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.setBorder(Rectangle.NO_BORDER);  
			a2.setBorder(Rectangle.NO_BORDER);
			a3.setBorder(Rectangle.NO_BORDER);
			a4.setBorder(Rectangle.NO_BORDER);
			a5.setBorder(Rectangle.NO_BORDER);
			a6.setBorder(Rectangle.NO_BORDER);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph(""+patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph("EDD :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph(""+eddDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph("TT1 :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph(""+tt1,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.setBorder(Rectangle.NO_BORDER);  
			b2.setBorder(Rectangle.NO_BORDER);
			b3.setBorder(Rectangle.NO_BORDER);
			b4.setBorder(Rectangle.NO_BORDER);
			b5.setBorder(Rectangle.NO_BORDER);
			b6.setBorder(Rectangle.NO_BORDER);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			table.addCell(b6);
			
			PdfPCell  c1 = new PdfPCell(new Paragraph("Age/Gender :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  c2 = new PdfPCell(new Paragraph(age+"/"+genderSingleL,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 = new PdfPCell(new Paragraph("OBST History:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  c4 = new PdfPCell(new Paragraph(""+obstHistory,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c5 = new PdfPCell(new Paragraph("TT2 :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  c6 = new PdfPCell(new Paragraph(""+tt2,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.setBorder(Rectangle.NO_BORDER);  
			c2.setBorder(Rectangle.NO_BORDER);
			c3.setBorder(Rectangle.NO_BORDER);
			c4.setBorder(Rectangle.NO_BORDER);
			c5.setBorder(Rectangle.NO_BORDER);
			c6.setBorder(Rectangle.NO_BORDER);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c5);
			table.addCell(c6);
			document.add(table);
			
			 Paragraph pForm			=	new Paragraph("");
		        	pForm			=	new Paragraph("Antenatal Care Note (ANC)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		        pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
			document.add(new Paragraph("\n"));
			PdfPTable table5;
			float[] widths5							=	{0.2f,0.2f,0.25f,0.25f,0.25f,0.45f,0.2f,0.35f,0.2f,0.2f,0.2f,0.2f};	
			 table5 						=	new PdfPTable(widths5);
			 table5.getDefaultCell().setBorder(PdfCell.BOX);
			table5.setWidthPercentage(100);
			
			PdfPCell cell31 =new PdfPCell(new Paragraph("SI No",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell32 =new PdfPCell(new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell34 =new PdfPCell(new Paragraph("Wt(in Kgs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell35 =new PdfPCell(new Paragraph("BP(mm Hg)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell36 =new PdfPCell(new Paragraph("Pallor (HB)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell37 =new PdfPCell(new Paragraph("Gestational Age in Wks",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell38 =new PdfPCell(new Paragraph("USG",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell39 =new PdfPCell(new Paragraph("Clinically",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell40 =new PdfPCell(new Paragraph("FHS",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell41 =new PdfPCell(new Paragraph("PP",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell42 =new PdfPCell(new Paragraph("FM",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			PdfPCell cell43 =new PdfPCell(new Paragraph("ADV",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
			cell31.setPaddingBottom(5);
			cell32.setPaddingBottom(5);
			cell34.setPaddingBottom(5);
			cell35.setPaddingBottom(5);
			cell36.setPaddingBottom(5);
			cell37.setPaddingBottom(5);
			cell38.setPaddingBottom(5);
			cell39.setPaddingBottom(5);
			cell40.setPaddingBottom(5);
			cell41.setPaddingBottom(5);
			cell42.setPaddingBottom(5);
			cell43.setPaddingBottom(5);
			table5.addCell(cell31);
			table5.addCell(cell32);
			table5.addCell(cell34);
            table5.addCell(cell35);
 			table5.addCell(cell36);
  			table5.addCell(cell37);
   			table5.addCell(cell38);
   			table5.addCell(cell39);
   			table5.addCell(cell40);
   			table5.addCell(cell41);
   			table5.addCell(cell42);
   			table5.addCell(cell43);
			
			
			 int i									=	1;
			 Date ancDate =null;
			 Iterator itlist				=	list.iterator();
				while(itlist.hasNext()) {
					AncNoteItemTbl item=(AncNoteItemTbl)itlist.next();
	        		//if(i==1) {
	        			
	        			PdfPCell  one;
	        			PdfPCell  two;
	        			PdfPCell  three;
	        			PdfPCell  four;
	        			PdfPCell  five;
	        			PdfPCell  six;
	        			PdfPCell  seven;
	        			PdfPCell  eight;
	        			PdfPCell  nine;
	        			PdfPCell  ten;
	        			PdfPCell  eleven;
	        			PdfPCell  twelve;
	        	
	        		
	        			  one = new PdfPCell(new Paragraph(""+i ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	     
	        			if(item.getAncDate()!=null){
	        				ancDate =item.getAncDate();
	        			  two = new PdfPCell(new Paragraph(sdfd1.format(ancDate) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				two = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getAncWt()!=null){
	        			three = new PdfPCell(new Paragraph(item.getAncWt() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				three = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getAncBp()!=null){
	        			four = new PdfPCell(new Paragraph(item.getAncBp() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				four = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getAncPallor()!=null){
	        			five = new PdfPCell(new Paragraph(item.getAncPallor() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				five = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getGestationalAge()!=null){
	        			six = new PdfPCell(new Paragraph(item.getGestationalAge() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				six = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getUsg()!=null){
	        			seven = new PdfPCell(new Paragraph(item.getUsg() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				seven = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getClinically()!=null){
	        			eight = new PdfPCell(new Paragraph(item.getClinically() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				eight = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getFhs()!=null){
	        			nine = new PdfPCell(new Paragraph(item.getFhs() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				nine = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getPp()!=null){
	        			ten = new PdfPCell(new Paragraph(item.getPp() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				ten = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getFm()!=null){
	        			eleven = new PdfPCell(new Paragraph(item.getFm() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				eleven = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(item.getAdv()!=null){
	        			twelve = new PdfPCell(new Paragraph(item.getAdv() ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}else{
	        				twelve = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
	        			}
	        			if(twelve!=null){
	        			table5.addCell(one);
	        			}
	        			table5.addCell(two);
	        			table5.addCell(three);
	        			table5.addCell(four);
	        			table5.addCell(five);
	        			table5.addCell(six);
	        			table5.addCell(seven);
	        			table5.addCell(eight);
	        			table5.addCell(nine);
	        			table5.addCell(ten);
	        			table5.addCell(eleven);
	        			table5.addCell(twelve);
	        			
	        		//}
	        	
	        		i++;
				}
	        		document.add(table5);
		
			HttpSession session				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy					=	user.getUserName()+"-";
			String digiSign="";
			String name ="";
			String title="";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				title						=	user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null){
				//genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				digiSign = util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			name = genBy+" "+digiSign;
		
				 	document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					float[] widths11={1f};
					PdfPTable table1N15 = new PdfPTable(widths11);
					table1N15.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1N15.setWidthPercentage(100);
					Paragraph d1N15 =	new Paragraph("This Note Is Electronically Recorded By :"+name ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					d1N15.setAlignment(Paragraph.ALIGN_LEFT);
					table1N15.addCell(d1N15);
					document.add(table1N15);
				//}
				document.close();
				response.setContentType("APPLICATION/pdf");
				response.getWriter().print("AncNote_"+episodeId);
				 PrintWriter out 				= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()){
				    	return mapping.findForward("success");
				    } else {
				    	return null;
				    }
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("SUCCESS");
	}
	public ActionForward fetchForCrossReferral(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		//log.info("-------------- fetchForCrossReferral method start "+LoginUserInfo.getUserInfo(request));
		
		String payrCategory = "";
		try{
			EpisodeDetailsTbl epsBean		=	null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
				
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
				String episodeId	=	request.getParameter("episodeId");
				epsBean	=	(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "", "");
			}
			request.setAttribute("epsBean",epsBean);
			
		
			EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			request.setAttribute("epPlan",epPlan);
			if(request.getParameter("payrCategory")!=null)
			{
				payrCategory=request.getParameter("payrCategory");
			}
            request.setAttribute("payrCategory",payrCategory);

            String category = util.getPatientPayerType(request.getParameter("patientId"),request.getParameter("episodeId"));
            request.setAttribute("patientCategory", category);
				
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}// telecom
	public ActionForward telecConsultatnt(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			
			 boolean update=false;
			String orderId = null;
			String serviceId=null;
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String msg = "Failed to Delete";
			if(request.getParameter("service")!=null && !request.getParameter("service").equals("")){
				serviceId = request.getParameter("service");
			}
			if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
				orderId = request.getParameter("orderId");
			}
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
			}
			List<EpisodeServiceRenderedTbl> epsdServiveRendredList = (ArrayList<EpisodeServiceRenderedTbl>)util.getObjectListWithTwoConditions("EpisodeServiceRenderedTbl","orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", serviceId);
			for(EpisodeServiceRenderedTbl reservedDrug:epsdServiveRendredList){
				if(reservedDrug != null){
					 reservedDrug.setDelete((byte)1);
					 reservedDrug.setDeleteFlag((byte)0);
					 reservedDrug.setCancelledByWhom(genBy);
					 reservedDrug.setCancelledDate(resultdate);
					 reservedDrug.setCancelledRemarks("NA");
					   update=util.updateDS(reservedDrug);
							if(update)
								msg = "Deleted Service succesfully";
							else
								msg = "Failed to Delete";
						}
			}
			response.getWriter().print(msg);
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
 }