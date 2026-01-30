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

import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterInductionMethodTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.utility.EntityWithPageCount;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class NursingDBAction extends DispatchAction{
	org.apache.log4j.Logger log	= Logger.getLogger(NursingDBAction.class);	
	NursingDAO dao = new NursingDAO();
	PaymentDAO	payDao	=	new	PaymentDAO();
	Utility util= Utility.getInstance();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			AdmissionCheckListTbl bean=(AdmissionCheckListTbl)form;
			String patientId	=	 request.getParameter("patientId");
			String episodeId = request.getParameter("episodeId");
			PatientDetailsTbl pat	=	new PatientDetailsTbl();
			EpisodeDetailsTbl epi = new EpisodeDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				epi.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(epi);
			}
			bean=dao.selectFromPatAndEpisode(bean);
			if(bean!=null && bean.getEpisodeDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getStatus()!=null){
				String episodeType=bean.getEpisodeDetailsTbl().getEpisodeType();
				
				if(episodeType!=null && !episodeType.equals("opd")){
					
					if(bean.getMasterBedTbl()==null  ){
						String str1="For this Patient Episode is created But Bed is not booked";	
						request.setAttribute("status",str1);
					}else{
						request.setAttribute("nurseadmissionchecklist", bean);
						Utility util = Utility.getInstance();
						ArrayList bannerList = util.getBannerDetails(patientId,episodeId);
						if(bannerList.size()!=0){
							request.setAttribute("Banner","NursingAdmissionList");
							javax.servlet.http.HttpSession sess = request.getSession(true);
							sess.setAttribute("BannerList",bannerList);
						}
					}								
				}else{
					if(bean.getEmpDetailsTbl()!=null){
						if(bean.getEmpDetailsTbl().getEmployeeId().equals("")){
							EmpDetailsTbl doc = new EmpDetailsTbl();
							doc.setEmployeeId(0l);
							bean.setEmpDetailsTbl(doc);
						}
					} 	
					request.setAttribute("status","Patient should not be opd Patient");
				}
			}else {
				request.setAttribute("status","Patient status should be Open");	
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		AdmissionCheckListTbl bean=(AdmissionCheckListTbl)form;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientDetailsTbl pat	 	=	 new PatientDetailsTbl();
				EpisodeDetailsTbl episode   = 	 new EpisodeDetailsTbl();
				MasterBedTbl bed 			= 	 new MasterBedTbl();
				EmpDetailsTbl doctor 		= 	 new EmpDetailsTbl();
				String 	patientId			=	"";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId				=	request.getParameter("patientId");
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					doctor.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
					doctor.setFirstName(request.getParameter("doctorName"));
				}
				bean.setEmpDetailsTbl(doctor);
				
				if(request.getParameter("bedNumber")!=null && !request.getParameter("bedNumber").equals("")){
					bed.setBedId(Integer.parseInt(request.getParameter("bedNumber")));
					bed.setBedName(request.getParameter("bedName"));
				}
				bean.setMasterBedTbl(bed);
				if(bean.getIdentificationBand()!=null && !bean.getIdentificationBand().equals("")){
					bean.setIdentificationBand("1");
				}else{
					bean.setIdentificationBand("0");
				}
				if(bean.getConsentForAdmissionRx()!=null && !bean.getConsentForAdmissionRx().equals("")){
					bean.setConsentForAdmissionRx("1");
				}else{
					bean.setConsentForAdmissionRx("0");
				}
				if(bean.getPatientVulnerable()!=null && !bean.getPatientVulnerable().equals("")){
					bean.setPatientVulnerable("1");
				}else{
					bean.setPatientVulnerable("0");
				}
				if(bean.getHistPhysAssessment()!=null && !bean.getHistPhysAssessment().equals("")){
					bean.setHistPhysAssessment("1");
				}else{
					bean.setHistPhysAssessment("0");
				}
				if(bean.getInpatientGuideBook()!=null && !bean.getInpatientGuideBook().equals("")){
					bean.setInpatientGuideBook("1");
				}else{
					bean.setInpatientGuideBook("0");
				}
				if(bean.getPatientRightsExplained()!=null && !bean.getPatientRightsExplained().equals("")){
					bean.setPatientRightsExplained("1");
				}else{
					bean.setPatientRightsExplained("0");
				}
				if(bean.getPatRespExplained()!=null && !bean.getPatRespExplained().equals("")){
					bean.setPatRespExplained("1");
				}else{
					bean.setPatRespExplained("0");
				}
				if(bean.getPainAssessRecorded()!=null && !bean.getPainAssessRecorded().equals("")){
					bean.setPainAssessRecorded("1");
				}else{
					bean.setPainAssessRecorded("0");
				}
				if(bean.getPtAwareSurroundings()!=null && !bean.getPtAwareSurroundings().equals("")){
					bean.setPtAwareSurroundings("1");
				}else{
					bean.setPtAwareSurroundings("0");
				}
				if(bean.getExplainedSafetyMeasures()!=null && !bean.getExplainedSafetyMeasures().equals("")){
					bean.setExplainedSafetyMeasures("1");
				}else{
					bean.setExplainedSafetyMeasures("0");
				}
				if(bean.getThermometerIndented()!=null && !bean.getThermometerIndented().equals("")){
					bean.setThermometerIndented("1");
				}else{
					bean.setThermometerIndented("0");
				}

				MasterPatientcategoryTbl patCategory	=	new MasterPatientcategoryTbl();
				Integer patCategoryId					=	payDao.getPatientCategory(patientId);
				patCategory.setPatientCategoryId(patCategoryId);
				boolean flag=dao.checkAdmissionCheckListAvailability(bean);
				if(flag==false){	
					HttpSession session1			=	request.getSession(false);
					int year = Calendar.getInstance().get(Calendar.YEAR);
					UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
					Date date=new Date();
					Calendar cal = Calendar.getInstance();
					cal.getTime();
					bean.setCreatedDate(date);
					bean.setCreatedTime(cal.getTime());
					bean.setCreatedBy(genBy);
					bean.setCheckListTime(cal.getTime());
					String id = util.getCurrentRunningNumber(1035,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && id!="") {
						bean.setAdmissionCheckListId(id);
					}
					boolean saveflag = util.save(bean);		
					if(saveflag){
						util.updateCurrentRunningNumber(1035,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("status","Nurse Admission Check List succesfully saved with Admission Id:"+id);

					}else{
						request.setAttribute("status","Admission Check List failed to this patient");
					}
				}else{
					request.setAttribute("status"," for this patient  Admission CheckList is already done ");
					request.setAttribute("nurseadmissionchecklist", bean);
				}	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1=request.getParameter("fromDate1");
		String toDate1=request.getParameter("toDate1");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchACL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				//Id
				if(l.length>0 && l[0]!=null){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//PatientId
				if(l.length>1 && l[1]!=null){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Patient Name
				if(l.length>2 && l[2]!=null && !l[2].toString().equals("")){
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Gender
				if(l.length>3 && l[3]!=null && !l[3].toString().equals("")){
					if(l[3]!=null){
						row.add(new JsonPrimitive(l[3].toString()));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//EpisodeId
				if(l.length>4 && l[4]!=null){
					row.add(new JsonPrimitive(l[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Department
				if(l.length>5 && l[5]!=null && !l[5].toString().equals("")){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				//NursingStation
				if(l.length>6 && l[6]!=null && !l[6].toString().equals("")){
					row.add(new JsonPrimitive(l[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Bed
				if(l.length>7 && l[7]!=null && !l[7].toString().equals("")){
					row.add(new JsonPrimitive(l[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Doctor Name
				if(l.length>8 && l[8]!=null && !l[8].toString().equals("")){
					row.add(new JsonPrimitive(l[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Created Date
				if(l.length>9 && l[9]!=null){
					SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
					row.add(new JsonPrimitive(sdf.format((Date)l[9])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Created Time
				SimpleDateFormat sdfTime = new SimpleDateFormat("HH:mm:ss");
				if(l.length>10 && l[10]!=null){
					row.add(new JsonPrimitive(sdfTime.format(l[10])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
		
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			AdmissionCheckListTbl dvo			=	(AdmissionCheckListTbl)form;
			String admissionid							=	request.getParameter("admissionCheckListId");
			ArrayList arrayList =util.tableDetails("AdmissionCheckListTbl", "admissionCheckListId",admissionid );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				dvo					=	(AdmissionCheckListTbl)it.next();
			}
			request.setAttribute("nurseadmissionchecklist", dvo);
			request.setAttribute("buttonText",new String("update"));
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		AdmissionCheckListTbl bean = (AdmissionCheckListTbl)form;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientDetailsTbl pat	 	=	 new PatientDetailsTbl();
				EpisodeDetailsTbl episode   = 	 new EpisodeDetailsTbl();
				MasterBedTbl bed 			= 	 new MasterBedTbl();
				EmpDetailsTbl doctor 		= 	 new EmpDetailsTbl();
				SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");	
				DateFormat timeFormatter	=	new SimpleDateFormat("yyyy-MM-dd hh:mm");
				if(request.getParameter("admissionId")!=null && !request.getParameter("admissionId").equals("")){
					bean.setAdmissionCheckListId(request.getParameter("admissionId"));
				}
				if(request.getParameter("createdDate1")!=null && !request.getParameter("createdDate1").equals("") ){
					bean.setCreatedDate(sdf.parse(request.getParameter("createdDate1")));
				}
				if(request.getParameter("createdTime1")!=null && !request.getParameter("createdTime1").equals("")){
					bean.setCreatedTime(timeFormatter.parse(request.getParameter("createdTime1")));
				}
				if(request.getParameter("checkTime1")!=null && !request.getParameter("checkTime1").equals("")){
					bean.setCheckListTime(timeFormatter.parse(request.getParameter("checkTime1")));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(pat);
					}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
					bean.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					doctor.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
					doctor.setFirstName(request.getParameter("doctorName"));
					bean.setEmpDetailsTbl(doctor);
				}
				
				if(request.getParameter("bedNumber")!=null && !request.getParameter("bedNumber").equals("")){
					bed.setBedId(Integer.parseInt(request.getParameter("bedNumber")));
					bed.setBedName(request.getParameter("bedName"));
				}
				bean.setMasterBedTbl(bed);
				if(request.getParameter("identificationBand")!=null && !request.getParameter("identificationBand").equals("")){
					bean.setIdentificationBand("1");
				}else{
					bean.setIdentificationBand("0");
				}
				if(request.getParameter("consentForAdmissionRx")!=null && !request.getParameter("consentForAdmissionRx").equals("")){
					bean.setConsentForAdmissionRx("1");
				}else{
					bean.setConsentForAdmissionRx("0");
				}
				if(request.getParameter("patientVulnerable")!=null && !request.getParameter("patientVulnerable").equals("")){
					bean.setPatientVulnerable("1");
				}else{
					bean.setPatientVulnerable("0");
				}
				if(request.getParameter("histPhysAssessment")!=null && !request.getParameter("histPhysAssessment").equals("")){
					bean.setHistPhysAssessment("1");
				}else{
					bean.setHistPhysAssessment("0");
				}
				if(request.getParameter("inpatientGuideBook")!=null && !request.getParameter("inpatientGuideBook").equals("")){
					bean.setInpatientGuideBook("1");
				}else{
					bean.setInpatientGuideBook("0");
				}
				if(request.getParameter("patientRightsExplained")!=null && !request.getParameter("patientRightsExplained").equals("")){
					bean.setPatientRightsExplained("1");
				}else{
					bean.setPatientRightsExplained("0");
				}
				if(request.getParameter("patRespExplained")!=null && !request.getParameter("patRespExplained").equals("")){
					bean.setPatRespExplained("1");
				}else{
					bean.setPatRespExplained("0");
				}
				if(request.getParameter("painAssessRecorded")!=null && !request.getParameter("painAssessRecorded").equals("")){
					bean.setPainAssessRecorded("1");
				}else{
					bean.setPainAssessRecorded("0");
				}
				if(request.getParameter("ptAwareSurroundings")!=null && !request.getParameter("ptAwareSurroundings").equals("")){
					bean.setPtAwareSurroundings("1");
				}else{
					bean.setPtAwareSurroundings("0");
				}
				if(request.getParameter("explainedSafetyMeasures")!=null && !request.getParameter("explainedSafetyMeasures").equals("")){
					bean.setExplainedSafetyMeasures("1");
				}else{
					bean.setExplainedSafetyMeasures("0");
				}
				if(request.getParameter("thermometerIndented")!=null && !request.getParameter("thermometerIndented").equals("")){
					bean.setThermometerIndented("1");
				}else{
					bean.setThermometerIndented("0");
				}
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					bean.setRemarks(request.getParameter("remarks"));
				}
				 boolean flag=dao.checkAdmissionCheckListAvailabilityUP(bean);
				 if(flag==false){		
					 HttpSession session1			=	request.getSession(false);
					 UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
					 bean.setCreatedBy(genBy);
					 boolean updateflag = util.update(bean);		
					 if(updateflag){
						 request.setAttribute("status","Nurse Admission Check List succesfully updated with Admission Id:"+bean.getAdmissionCheckListId());
					 }else{
						 request.setAttribute("status","Admission Check List failed to this patient");
					 }
				 }else{
					 request.setAttribute("status"," for this patient  Admission CheckList is already done ");
					 request.setAttribute("nurseadmissionchecklist", bean);
				 }
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	 
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
	
	/*  ---------------- Nursing Vitals mehthods starts ------------------	 */	
	
	public ActionForward fetchDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list 							=	null;		
		try{
			PatientVitalsTbl vitalbean		=	(PatientVitalsTbl)form;
			String  ssss					=   "";	
			PatientDetailsTbl pdt           =   new PatientDetailsTbl();
			EpisodeDetailsTbl epd				=	null;
			if(request.getParameter("vitalType")!=null && !request.getParameter("vitalType").equalsIgnoreCase("")){
				ssss                        = 	request.getParameter("vitalType");
			}
			if(request.getParameter("episodeId")!= null && !request.getParameter("episodeId").equals("")) {
				epd=new EpisodeDetailsTbl();	
				epd.setEpisodeId(request.getParameter("episodeId"));
			}
			vitalbean.setEpisodeDetailsTbl(epd);
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
				String pat                  = request.getParameter("patientId");
				pdt.setPatientId(request.getParameter("patientId"));
				vitalbean.setPatientDetailsTbl(pdt);
				request.setAttribute("patientID12",pat);	
			}
			if(ssss.equalsIgnoreCase("maternity")){
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
					String gender 	     =  util.getGender(request.getParameter("patientId")) ; 
					if(gender.equalsIgnoreCase("Female")){
						vitalbean =	dao.selectPatientDetailsFromDb(vitalbean);
						request.setAttribute("vitalType",request.getParameter("vitalType"));
						list=dao.selectVitalDetailsFromDb(vitalbean);	
						request.setAttribute("nursevitallist", vitalbean);
					}else{
						PatientVitalsTbl viVOO	=	new PatientVitalsTbl();
						viVOO.setPatientDetailsTbl(vitalbean.getPatientDetailsTbl()); //  setPatientId(vitalbean.getPatientDetailsTbl().getPatientId());
						request.setAttribute("vitalType",ssss);
						request.setAttribute("nursevitallist", viVOO);
						request.setAttribute("Message","Select Female Patient");	
					}
				}
			}else{
				if(vitalbean.getPatientDetailsTbl()!=null){
					vitalbean					=	dao.selectPatientDetailsFromDb(vitalbean);
				}
				request.setAttribute("vitalType",request.getParameter("vitalType"));
				list							=	dao.selectVitalDetailsFromDb(vitalbean);	
				if(vitalbean.getEpisodeDetailsTbl()!=null && !vitalbean.getEpisodeDetailsTbl().equals("")){
					request.setAttribute("nursevitallist", vitalbean);
				}else{
					request.setAttribute("Message","There is no Episode for the Patient");
					//return mapping.findForward("success");
				}
			}
			if( list!=null &&  list.size()!=0){
				request.setAttribute("vitallist", list);
			}
			else{
				request.setAttribute("Message","There is no Record for the Patient");
			}
			request.setAttribute("vitalType",request.getParameter("vitalType"));
			request.setAttribute("Banner","NursingAdmissionList");
			ArrayList bannerList = util.getBannerDetails(vitalbean.getPatientDetailsTbl().getPatientId(),vitalbean.getEpisodeDetailsTbl().getEpisodeId());
			javax.servlet.http.HttpSession sess = request.getSession(true);
			sess.setAttribute("BannerList",bannerList);	
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		if(request.getParameter("clinicalRecord")!=null && !request.getParameter("clinicalRecord").equalsIgnoreCase("")){
			if(request.getParameter("clinicalRecord").equalsIgnoreCase("clinicalRecord")){
				request.setAttribute("purpose", "clinicalRecord");
				return mapping.findForward("success1");
			}
		}else {
			request.setAttribute("purpose", "clinical");
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward saveVital(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		PatientDetailsTbl pdt           =   new PatientDetailsTbl();
		EpisodeDetailsTbl edt           =   new EpisodeDetailsTbl();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientVitalsTbl bean		=	(PatientVitalsTbl)form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
					pdt.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(pdt);
				}else {
					bean.setPatientDetailsTbl(null);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					edt.setEpisodeId(request.getParameter("episodeId"));
					bean.setEpisodeDetailsTbl(edt);
				}else {
					bean.setEpisodeDetailsTbl(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equalsIgnoreCase("")){
					bean.setHeartRate(Double.parseDouble(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				//Added by srikar for vitals chart
				if(request.getParameter("cbg")!=null && !request.getParameter("cbg").equalsIgnoreCase("")){ 
					bean.setCbg(Double.parseDouble(request.getParameter("cbg")));
				}else {
					bean.setCbg(null);
				}
				if(request.getParameter("pulseRate")!=null && !request.getParameter("pulseRate").equalsIgnoreCase("")){ 
					bean.setPulseRate(Double.parseDouble(request.getParameter("pulseRate")));
				}else {
					bean.setPulseRate(null);
				}
				//End here
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equalsIgnoreCase("")){
					bean. setRespiratoryRate(Double.parseDouble(request.getParameter("respiration")));
				}else{
					bean. setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equalsIgnoreCase("")){
					bean. setBpSbp(Double.parseDouble(request.getParameter("bloodPressureSBP")));
				}else{
					bean. setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equalsIgnoreCase("")){
					bean.setBpDbp(Double.parseDouble(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equalsIgnoreCase("")){
					bean.setTemperature(Double.parseDouble(request.getParameter("temperatureC")));
				}else{
					bean.setTemperature(null);
				}
				if(request.getParameter("temperatureF")!=null && !request.getParameter("temperatureF").equalsIgnoreCase("")){
					bean.setTemperature(Double.parseDouble(request.getParameter("temperatureF")));
				}else{
					bean.setTemperature(null);
				}
				if(request.getParameter("temperatureFrom")!=null && !request.getParameter("temperatureFrom").equalsIgnoreCase("")){
					bean.setTemperatureFrom(request.getParameter("temperatureFrom"));
				}else{
					bean.setTemperatureFrom(null);
				}
				//***Sunayana Mehar ***
				if(request.getParameter("painScore")!=null && !request.getParameter("painScore").equalsIgnoreCase("")){
					bean.setPainScore(request.getParameter("painScore"));
				}else{
					bean.setPainScore(null);
				}
		
				if(request.getParameter("userName")!=null && !request.getParameter("userName").equalsIgnoreCase("")){
					bean.setGeneratedBy(request.getParameter("userName"));
				}else{
					bean.setGeneratedBy(null);
				} //***End ***
				if(request.getParameter("date")!=null && !request.getParameter("date").equalsIgnoreCase("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
					bean.setVitalDate(converteddate);
				}else {
					bean.setVitalDate(null);
				}
				if(request.getParameter("labor")!=null && !request.getParameter("labor").equalsIgnoreCase("")){
					bean.setLabor(request.getParameter("labor"));
				}else {
					bean.setLabor(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equalsIgnoreCase("")){
					bean.setSpo(Double.parseDouble(request.getParameter("spo2")));
				}
				Date date									=	new Date(System.currentTimeMillis());
				HttpSession userSession					=	request.getSession(false);
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDate(date);
				bean.setGeneratedTime(date);
				SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
			    String timeStr = timeFormat.format(date);
				String fromHour ="";
				String fromMin = "";
			    //sohaib
				if(request.getParameter("hh")!= null && request.getParameter("hh")!= "") {
					fromHour 					= 	timeStr.substring(0,2);
					//fromHour 					= 	request.getParameter("hh");
				} 
				if (request.getParameter("mm") != null && request.getParameter("mm")!= "") {
					fromMin 					=timeStr.substring(3);
					//fromMin 					=	request.getParameter("mm");
					
				} else {
					fromMin 					=	"0";
				}
				bean.setVitalTime((fromHour.concat(":").concat(fromMin)));
				String vitaltype	=	request.getParameter("vitalType");
				
				if(vitaltype!=null && !vitaltype.equals("") && vitaltype.equalsIgnoreCase("maternity")){
					MasterInductionMethodTbl mim = new MasterInductionMethodTbl();
					if(request.getParameter("inductionMethod")!=null && !request.getParameter("inductionMethod").equalsIgnoreCase("")){
						mim.setInductionMethodId(Integer.parseInt( request.getParameter("inductionMethod")));
						bean.setMasterInductionMethodTbl(mim);
					}
				}
				int year 								=	Calendar.getInstance().get(Calendar.YEAR);
				String id 								=	util.getCurrentRunningNumberAndUpdateWithYear(1018,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!=null && !id.equalsIgnoreCase("")){
					bean.setId(id) ; 
				}
				boolean saveflag						=	util.save(bean); 
				if(saveflag){
					request.setAttribute("Message","Vital Id is created successfully");
					NurseActivityTbl nbean	  				=	new NurseActivityTbl();
					nbean.setNurseAtivityName(bean.getProcessName());  
					nbean.setProcessId(id);
					nbean.setEmpDetailsTbl(user.getEmpDetailsTbl());
					util.save(nbean);
					PatientVitalsTbl vitalbean			=	new PatientVitalsTbl();
					vitalbean							=	dao.selectPatientDetailsFromDb(bean);
					ArrayList list							=	dao.selectVitalDetailsFromDb(vitalbean);	
					if(vitalbean.getEpisodeDetailsTbl()!=null && !vitalbean.getEpisodeDetailsTbl().equals("")){
						request.setAttribute("nursevitallist", vitalbean);
					}else{
						request.setAttribute("Message","There is no Episode for the Patient");
					}
					if( list!=null &&  list.size()!=0){
						request.setAttribute("vitallist", list);
					}
					
				}else{
					request.setAttribute("Message","Failed To Create Vital"); 
				}
				request.setAttribute("vitalType",vitaltype); 		
	  		 	HttpSession vitalSess 					= request.getSession(true);
	  		 	vitalSess.setAttribute("VitalID",bean.getVitalId());
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		if(request.getParameter("clinicalRecord")!=null && !request.getParameter("clinicalRecord").equals("") && request.getParameter("clinicalRecord").equalsIgnoreCase("clinicalRecord")){
			request.setAttribute("purpose","clinicalRecord");
			return mapping.findForward("success1");
		}else if(request.getParameter("clinicalRecord").equals("") &&  !request.getParameter("clinicalRecord").equals("clinical")){
			request.setAttribute("purpose","clinical");
			return mapping.findForward("success1");
		}else {
			return mapping.findForward("success");
		}
}	
	public ActionForward resetActionClinical(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list 							=	null;		
		 // modified for the vitals restart. (Anil kumar ).
		try{
				PatientVitalsTbl vitalbean		=	(PatientVitalsTbl)form;
				String  ssss					=   "";	
				PatientDetailsTbl pdt           =   new PatientDetailsTbl();
				EpisodeDetailsTbl epd				=	null;
				if(request.getParameter("vitalType")!=null && !request.getParameter("vitalType").equalsIgnoreCase("")){
					ssss                        = 	request.getParameter("vitalType");
				}
				if(request.getParameter("episodeId")!= null && !request.getParameter("episodeId").equals("")) {
					epd=new EpisodeDetailsTbl();	
					epd.setEpisodeId(request.getParameter("episodeId"));
				}
				vitalbean.setEpisodeDetailsTbl(epd);
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
					String pat                  = request.getParameter("patientId");
					pdt.setPatientId(request.getParameter("patientId"));
					vitalbean.setPatientDetailsTbl(pdt);
					request.setAttribute("patientID12",pat);	
				}
				if(ssss.equalsIgnoreCase("maternity")){
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
						String gender 	     =  util.getGender(request.getParameter("patientId")) ; 
						if(gender.equalsIgnoreCase("Female")){
							vitalbean =	dao.selectPatientDetailsFromDb(vitalbean);
							request.setAttribute("vitalType",request.getParameter("vitalType"));
							list=dao.selectVitalDetailsFromDb(vitalbean);	
							request.setAttribute("nursevitallist", vitalbean);
						}else{
							PatientVitalsTbl viVOO	=	new PatientVitalsTbl();
							viVOO.setPatientDetailsTbl(vitalbean.getPatientDetailsTbl());
							request.setAttribute("vitalType",ssss);
							request.setAttribute("nursevitallist", viVOO);
							request.setAttribute("Message","Select Female Patient");	
						}
					}
				}else{
					if(vitalbean.getPatientDetailsTbl()!=null){
						vitalbean					=	dao.selectPatientDetailsFromDb(vitalbean);
					}
					request.setAttribute("vitalType",request.getParameter("vitalType"));
					list							=	dao.selectVitalDetailsFromDb(vitalbean);	
					if(vitalbean.getEpisodeDetailsTbl()!=null && !vitalbean.getEpisodeDetailsTbl().equals("")){
						request.setAttribute("nursevitallist", vitalbean);
					}
				}
				if( list!=null &&  list.size()!=0){
					request.setAttribute("vitallist", list);
					request.setAttribute("purpose", "clinicalRecord");
				}
				request.setAttribute("vitalType",request.getParameter("vitalType"));
				request.setAttribute("Banner","NursingAdmissionList");
				ArrayList bannerList = util.getBannerDetails(vitalbean.getPatientDetailsTbl().getPatientId(),vitalbean.getEpisodeDetailsTbl().getEpisodeId());
				javax.servlet.http.HttpSession sess = request.getSession(true);
				sess.setAttribute("BannerList",bannerList);	
			} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success1");
	}
	 
	public ActionForward resetAction(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			String vitaltype=request.getParameter("vitalType");
			request.setAttribute("vitalType",vitaltype);
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}		 
		
	/* ----------- Nursing Vitals mehthods Ends  ------- */
}