package com.cgsl.neura.clinical;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AbnormalInvoluntaryMovementTbl;
import com.cgsl.neura.bean.AdultSelfReportTbl;
import com.cgsl.neura.bean.AgeingMaleSymptomsQuestionnaireTbl;
import com.cgsl.neura.bean.AlcoholTestSelfTbl;
import com.cgsl.neura.bean.BarnessAkathisiaTbl;
import com.cgsl.neura.bean.BehavioralApproachSystemTbl;
import com.cgsl.neura.bean.BriefPyschiarticTbl;
import com.cgsl.neura.bean.ClinicalGlobalImpressionTbl;
import com.cgsl.neura.bean.ClinicalOpiateTbl;
import com.cgsl.neura.bean.CognitiveFabAtBedsideTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FolsteinMiniMentalTbl;
import com.cgsl.neura.bean.HamiltonDepressionRatingTbl;
import com.cgsl.neura.bean.InternationalHivDementiaTbl;
import com.cgsl.neura.bean.LiebowitzSocialPhobiaTbl;
import com.cgsl.neura.bean.MantgomeryAsbergDepressionRatingTbl;
import com.cgsl.neura.bean.MontrealCognitiveAssessmentTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SimpsonAngusExtraPyramidalTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.YaleBrownObsessionCompulsiveTbl;
import com.cgsl.neura.bean.YoungManiaRatingScaleTbl;
import com.cgsl.neura.utility.PropertiesCache;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;


public class MentalHealthFlowDBAction extends DispatchAction {
	MentalHealthFlowDAO dao     				=   new MentalHealthFlowDAO();
	PropertiesCache propertiesCache=PropertiesCache.getInstance();
	Utility util=Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(MentalHealthFlowDBAction.class);
	
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 */
	public ActionForward saveAdultSelfReportScale(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveAdultSelfReportScale method :---");
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer adultSelfReportId		= null;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			adultSelfReportId = dao.getAdultSelfReportScale(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(adultSelfReportId!=null && adultSelfReportId!=0){
				//Update scenerio
				//System.out.println("****************Update scenario*********");
				AdultSelfReportTbl bean = (AdultSelfReportTbl) form;
				if(request.getParameter("adultSelfReportId")!=null && !request.getParameter("adultSelfReportId").equals("")){
					bean.setAdultSelfReportId(Integer.parseInt(request.getParameter("adultSelfReportId")));
				}else{
					bean.setAdultSelfReportId(adultSelfReportId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					bean.setSignOff("1");
				}else{
					bean.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(bean);
				if(updateFlag){
					message= "Adult ADHD Self-Report(ASRS-V1.1)Sympton Checklist Note Recorded Successfully..";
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
				else{
				//Saving scenerio
				//System.out.println("****************saving scenario*********");
				AdultSelfReportTbl bean = (AdultSelfReportTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				bean.setEpisodeDetailsTbl(episode);
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					bean.setSignOff("1");
				}else{
					bean.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDateTime(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					adultSelfReportId = dao.getAdultSelfReportScale(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(adultSelfReportId!=null && adultSelfReportId>0){
						message = " Note saved already by another person";
					}else{
						saveFlag = util.save(bean);
						if(saveFlag){
							message = "Adult ADHD Self-Report(ASRS-V1.1)Sympton Checklist Note Recorded successfully";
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
	//get Adult
	public ActionForward getAdultSelfReportScale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getAdultSelfReportScale Method :-----");
		try {
			String episodeId = null;
			String patientId = null;

			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				
			}
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 				= 	new JsonArray();
			AdultSelfReportTbl  aList = (AdultSelfReportTbl)util.getObjectWithTwoConditions("AdultSelfReportTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(aList!=null){
				row = new JsonObject();
				//PatientId
				if(aList.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",aList.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(aList.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",aList.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//Adult Report Id
				if(aList.getAdultSelfReportId()!=null){
					row.addProperty("adultSelfReportId",aList.getAdultSelfReportId());
				}else{
					row.addProperty("adultSelfReportId","");
				}
				//score1
				if(aList.getFirstTaskScore()!= null){
					row.addProperty("firstTaskScore",aList.getFirstTaskScore());
				}else{
					row.addProperty("firstTaskScore","");
				}
				//score2
				if(aList.getSecondTaskScore()!= null){
					row.addProperty("secondTaskScore",aList.getSecondTaskScore());
				}else{
					row.addProperty("secondTaskScore","");
				}
				//score3
				if(aList.getThirdTaskScore()!= null){
					row.addProperty("thirdTaskScore",aList.getThirdTaskScore());
				}else{
					row.addProperty("thirdTaskScore","");
				}
				//score4
				if(aList.getFourthTaskScore()!= null){
					row.addProperty("fourthTaskScore",aList.getFourthTaskScore());
				}else{
					row.addProperty("fourthTaskScore","");
				}
				//score5
				if(aList.getFifthTaskScore()!= null){
					row.addProperty("fifthTaskScore",aList.getFifthTaskScore());
				}else{
					row.addProperty("fifthTaskScore","");
				}
				//score6
				if(aList.getSixthTaskScore()!= null){
					row.addProperty("sixthTaskScore",aList.getSixthTaskScore());
				}else{
					row.addProperty("sixthTaskScore","");
				}
				//score7
				if(aList.getSevenTaskScore()!= null){
					row.addProperty("sevenTaskScore",aList.getSevenTaskScore());
				}else{
					row.addProperty("sevenTaskScore","");
				}
				//score8
				if(aList.getEightTaskScore()!= null){
					row.addProperty("eightTaskScore",aList.getEightTaskScore());
				}else{
					row.addProperty("eightTaskScore","");
				}
				//score9
				if(aList.getNineTaskScore()!= null){
					row.addProperty("nineTaskScore",aList.getNineTaskScore());
				}else{
					row.addProperty("nineTaskScore","");
				}
				//score10
				if(aList.getTenTaskScore()!= null){
					row.addProperty("tenTaskScore",aList.getTenTaskScore());
				}else{
					row.addProperty("tenTaskScore","");
				}
				//score11
				if(aList.getElevenTaskScore()!= null){
					row.addProperty("elevenTaskScore",aList.getElevenTaskScore());
				}else{
					row.addProperty("elevenTaskScore","");
				}
				//score12
				if(aList.getTwelveTaskScore()!= null){
					row.addProperty("twelveTaskScore",aList.getTwelveTaskScore());
				}else{
					row.addProperty("twelveTaskScore","");
				}
				//score13
				if(aList.getThirteenTaskScore()!= null){
					row.addProperty("thirteenTaskScore",aList.getThirteenTaskScore());
				}else{
					row.addProperty("thirteenTaskScore","");
				}
				//score14
				if(aList.getFourteenTaskScore()!= null){
					row.addProperty("fourteenTaskScore",aList.getFourteenTaskScore());
				}else{
					row.addProperty("fourteenTaskScore","");
				}
				//score15 
				if(aList.getFifteenTaskScore()!= null){
					row.addProperty("fifteenTaskScore",aList.getFifteenTaskScore());
				}else{
					row.addProperty("fifteenTaskScore","");
				}
				if(aList.getSixteenTaskScore()!= null){
					row.addProperty("sixteenTaskScore",aList.getSixteenTaskScore());
				}else{
					row.addProperty("sixteenTaskScore","");
				}
				//score17
				if(aList.getSeventeenTaskScore()!= null){
					row.addProperty("seventeenTaskScore",aList.getSeventeenTaskScore());
				}else{
					row.addProperty("seventeenTaskScore","");
				}
				//score18
				if(aList.getEighteenTaskScore()!= null){
					row.addProperty("eighteenTaskScore",aList.getEighteenTaskScore());
				}else{
					row.addProperty("eighteenTaskScore","");
				}
				if(aList.getTotal()!= null){
					row.addProperty("total",aList.getTotal());
				}else{
					row.addProperty("total","");
				}
				if(aList.getSignOff()!= null){
					row.addProperty("signOff",aList.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				if(aList.getGeneratedBy()!= null){
					row.addProperty("generatedBy",aList.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//generated date
				if(aList.getGeneratedDateTime()!= null){
					row.addProperty("generatedDate",sdft.format(aList.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"AdultSelfReportScale\":"+array.toString()+"}");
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
		/*	response.setContentType("text/html");
			response.getWriter().print(e.getMessage());*/
			return mapping.findForward("failure");
		}
	}
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 */
public ActionForward saveAgeingMaleSymptomsQuestionnaire(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveAgeingMaleSymptoms method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer ageingSymptomsId		= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		String otherSymptomsDescription="";
		ageingSymptomsId = dao.getAgeingMaleSymptoms(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		if(ageingSymptomsId!=null && ageingSymptomsId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			AgeingMaleSymptomsQuestionnaireTbl ageing = (AgeingMaleSymptomsQuestionnaireTbl) form;
			if(request.getParameter("ageingSymptomsId")!=null && !request.getParameter("ageingSymptomsId").equals("")){
				ageing.setAgeingSymptomsId(Integer.parseInt(request.getParameter("ageingSymptomsId")));
			}else{
				ageing.setAgeingSymptomsId(ageingSymptomsId);
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			ageing.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			ageing.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				ageing.setSignOff("1");
			}else{
				ageing.setSignOff("0");
			}
			if(request.getParameter("otherSymptomsDescription")!=null && !request.getParameter("otherSymptomsDescription").equals("")){
				otherSymptomsDescription = request.getParameter("otherSymptomsDescription");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			ageing.setGeneratedBy(genBy);
			ageing.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(ageing);
			if(updateFlag){
				message= "Ageing Male's Symptoms (AMS) Questionnaire Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				AgeingMaleSymptomsQuestionnaireTbl ageing = (AgeingMaleSymptomsQuestionnaireTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			ageing.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			ageing.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				ageing.setSignOff("1");
			}else{
				ageing.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			ageing.setGeneratedBy(genBy);
			ageing.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				ageingSymptomsId = dao.getAgeingMaleSymptoms(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(ageingSymptomsId!=null && ageingSymptomsId>0){
					message = " Note saved already by another person";
				}else{
					saveFlag = util.save(ageing);
					if(saveFlag){
						message = "Ageing Male's Symptoms (AMS) Questionnaire Note Recorded successfully";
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
public ActionForward getAgeingMaleSymptomsQuestionnaire(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getAgeingMaleSymptomsQuestionnaire Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		AgeingMaleSymptomsQuestionnaireTbl  aList = (AgeingMaleSymptomsQuestionnaireTbl)util.getObjectWithTwoConditions("AgeingMaleSymptomsQuestionnaireTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		JsonObject row = null;
		if(aList!=null){
			row = new JsonObject();
			//PatientId
			if(aList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",aList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(aList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",aList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//Ageing Symptoms Id
			if(aList.getAgeingSymptomsId()!=null){
				row.addProperty("ageingSymptomsId",aList.getAgeingSymptomsId());
			}else{
				row.addProperty("ageingSymptomsId","");
			}
			//generalWellBeing
			if(aList.getGeneralWellBeing()!= null){
				row.addProperty("generalWellBeing",aList.getGeneralWellBeing());
			}else{
				row.addProperty("generalWellBeing","");
			}
			//jointMuscularPain
			if(aList.getJointMuscularPain()!= null){
				row.addProperty("jointMuscularPain",aList.getJointMuscularPain());
			}else{
				row.addProperty("jointMuscularPain","");
			}
			//excessiveSweating
			if(aList.getExcessiveSweating()!= null){
				row.addProperty("excessiveSweating",aList.getExcessiveSweating());
			}else{
				row.addProperty("excessiveSweating","");
			}
			//sleepProblems
			if(aList.getSleepProblems()!= null){
				row.addProperty("sleepProblems",aList.getSleepProblems());
			}else{
				row.addProperty("sleepProblems","");
			}
			//feelingTired
			if(aList.getFeelingTired()!= null){
				row.addProperty("feelingTired",aList.getFeelingTired());
			}else{
				row.addProperty("feelingTired","");
			}
			//irritability
			if(aList.getIrritability()!= null){
				row.addProperty("irritability",aList.getIrritability());
			}else{
				row.addProperty("irritability","");
			}
			//nervousness
			if(aList.getNervousness()!= null){
				row.addProperty("nervousness",aList.getNervousness());
			}else{
				row.addProperty("nervousness","");
			}
			//anxiety
			if(aList.getAnxiety()!= null){
				row.addProperty("anxiety",aList.getAnxiety());
			}else{
				row.addProperty("anxiety","");
			}
			//physicalExhaustion
			if(aList.getPhysicalExhaustion()!= null){
				row.addProperty("physicalExhaustion",aList.getPhysicalExhaustion());
			}else{
				row.addProperty("physicalExhaustion","");
			}
			//muscularStrength
			if(aList.getMuscularStrength()!= null){
				row.addProperty("muscularStrength",aList.getMuscularStrength());
			}else{
				row.addProperty("muscularStrength","");
			}
			//depressiveMood
			if(aList.getDepressiveMood()!= null){
				row.addProperty("depressiveMood",aList.getDepressiveMood());
			}else{
				row.addProperty("depressiveMood","");
			}
			//feelingPeak
			if(aList.getFeelingPeak()!= null){
				row.addProperty("feelingPeak",aList.getFeelingPeak());
			}else{
				row.addProperty("feelingPeak","");
			}
			//feelingBurntOut
			if(aList.getFeelingBurntOut()!= null){
				row.addProperty("feelingBurntOut",aList.getFeelingBurntOut());
			}else{
				row.addProperty("feelingBurntOut","");
			}
			//beardGrowth
			if(aList.getBeardGrowth()!= null){
				row.addProperty("beardGrowth",aList.getBeardGrowth());
			}else{
				row.addProperty("beardGrowth","");
			}
			//decreaseInAbility 
			if(aList.getDecreaseInAbility()!= null){
				row.addProperty("decreaseInAbility",aList.getDecreaseInAbility());
			}else{
				row.addProperty("decreaseInAbility","");
			}
			//morningErections
			if(aList.getMorningErections()!= null){
				row.addProperty("morningErections",aList.getMorningErections());
			}else{
				row.addProperty("morningErections","");
			}
			//sexualDesire
			if(aList.getSexualDesire()!= null){
				row.addProperty("sexualDesire",aList.getSexualDesire());
			}else{
				row.addProperty("sexualDesire","");
			}
			//otherSymptomsFlag
			if(aList.getOtherSymptomsFlag()!= null){
				row.addProperty("otherSymptomsFlag",aList.getOtherSymptomsFlag());
			}else{
				row.addProperty("otherSymptomsFlag","");
			}
			//otherSymptomsDescription
			if(aList.getOtherSymptomsDescription()!= null){
				row.addProperty("otherSymptomsDescription",aList.getOtherSymptomsDescription());
			}else{
				row.addProperty("otherSymptomsDescription","");
			}
			if(aList.getTotal()!= null){
				row.addProperty("total",aList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(aList.getSignOff()!= null){
				row.addProperty("signOff",aList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(aList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",aList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(aList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(aList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"AgeingMaleSymptomsQuestionnaire\":"+array.toString()+"}");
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
	/*	response.setContentType("text/html");
		response.getWriter().print(e.getMessage());*/
		return mapping.findForward("failure");
	}
}
	public ActionForward saveYoungMania(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveYoungMania :---");
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer youngManiaId		= null;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			youngManiaId = dao.getYoungMania(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(youngManiaId!=null && youngManiaId!=0){
				//Update scenerio
				//System.out.println("****************Update scenario*********");
				YoungManiaRatingScaleTbl young = (YoungManiaRatingScaleTbl) form;
				if(request.getParameter("youngManiaId")!=null && !request.getParameter("youngManiaId").equals("")){
					young.setYoungManiaId(Integer.parseInt(request.getParameter("youngManiaId")));
				}else{
					young.setYoungManiaId(youngManiaId);
				}
				//patient Id
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				young.setPatientDetailsTbl(pat);
				//episodeId
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				young.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					young.setSignOff("1");
				}else{
					young.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				young.setGeneratedBy(genBy);
				young.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(young);
				if(updateFlag){
					message= " Young Mania Recorded Successfully..";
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
				//System.out.println("****************saving scenario*********");
				YoungManiaRatingScaleTbl young = (YoungManiaRatingScaleTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				young.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				young.setEpisodeDetailsTbl(episode);
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					young.setSignOff("1");
				}else{
					young.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				young.setGeneratedBy(genBy);
				young.setGeneratedDateTime(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					youngManiaId = dao.getYoungMania(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(youngManiaId!=null && youngManiaId>0){
						message = " Young Mania Note saved already by another person";
					}else{
						saveFlag = util.save(young);
						if(saveFlag){
							message = "Young Mania Note Recorded successfully";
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
	/**
	 * @author spandana
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward getYoungMania(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getYoungMania Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer youngManiaId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			YoungManiaRatingScaleTbl  young = (YoungManiaRatingScaleTbl)util.getObjectWithTwoConditions("YoungManiaRatingScaleTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(young!=null){
				row = new JsonObject();
				//PatientId
				if(young.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",young.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(young.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",young.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//Young Mania
				if(young.getYoungManiaId() != 0){
					row.addProperty("youngManiaId",young.getYoungManiaId());
				}else{
					row.addProperty("youngManiaId","");
				}
				//Elevated Mood
				if(young.getElevatedMood()!=null && !young.getElevatedMood().equals("")){
					row.addProperty("elevated",young.getElevatedMood());
				}else{
					row.addProperty("elevated","");
				}
				//Increased
				if(young.getIncreasedMotor()!=null && !young.getIncreasedMotor().equals("") ){
					row.addProperty("increased",young.getIncreasedMotor());
				}else{
					row.addProperty("increased","");
				}
				//interest
				if(young.getSexualInterest()!=null && !young.getSexualInterest().equals("")){
					row.addProperty("interest",young.getSexualInterest());
				}else{
					row.addProperty("interest","");
				}
				//sleep
				if(young.getSleep()!=null && !young.getSleep().equals("")){
					row.addProperty("sleepTask",young.getSleep());
				}else{
					row.addProperty("sleepTask","");
				}
				//irritableTask
				if(young.getIrritability()!=null && !young.getIrritability().equals("")){
					row.addProperty("irritableTask",young.getIrritability());
				}else{
					row.addProperty("irritableTask","");
				}
				//speech
				if(young.getSpeech()!=null && !young.getSpeech().equals("")){
					row.addProperty("speechTask",young.getSpeech());
				}else{
					row.addProperty("speechTask","");
				}
				//LANGUAGE-THOUGHT DISORDER
				if(young.getLanguageDisorder()!=null && !young.getLanguageDisorder().equals("")){
					row.addProperty("languageTask",young.getLanguageDisorder());
				}else{
					row.addProperty("languageTask","");
				}
				//contentTask
				if(young.getContentscore()!=null && !young.getContentscore().equals("") ){
					row.addProperty("contentTask",young.getContentscore());
				}else{
					row.addProperty("contentTask","");
				}
				//DISRUPTIVE-AGGRESSIVE BEHAVIOUR
				if(young.getDisruptiveAggressive()!=null && !young.getDisruptiveAggressive().equals("") ){
					row.addProperty("behaviour",young.getDisruptiveAggressive());
				}else{
					row.addProperty("behaviour","");
				}
				//apperance
				if(young.getAppearance()!=null && !young.getAppearance().equals("") ){
					row.addProperty("apperanceTask",young.getAppearance());
				}else{
					row.addProperty("apperanceTask","");
				}
				//insight
				if(young.getInsight()!=null && !young.getInsight().equals("")){
					row.addProperty("insightTask",young.getInsight());
				}else{
					row.addProperty("insightTask","");
				}
				//Total
				if(young.getTotal()!=null && !young.getTotal().equals("")){
					row.addProperty("total",young.getTotal());
				}else{
					row.addProperty("total","");
				}
				//SignOff
				if(young.getSignOff()!=null){
					row.addProperty("signOff",young.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(young.getGeneratedBy()!=null && !young.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",young.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(young.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(young.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"youngManiaRatingScale\":"+array.toString()+"}");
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
	/**
	 * @author spandana
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 */
	public ActionForward savemantgomeryAsberg(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: savemantgomeryAsberg method :---");
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer mantgomeryId		= null;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			mantgomeryId = dao.getMantgoAsberg(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(mantgomeryId!=null && mantgomeryId!=0){
				//Update scenerio
				//System.out.println("****************Update scenario*********");
				MantgomeryAsbergDepressionRatingTbl asberg = (MantgomeryAsbergDepressionRatingTbl) form;
				if(request.getParameter("mantgomeryId")!=null && !request.getParameter("mantgomeryId").equals("")){
					asberg.setMantgomeryId(Integer.parseInt(request.getParameter("mantgomeryId")));
				}else{
					asberg.setMantgomeryId(mantgomeryId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				asberg.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				asberg.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					asberg.setSignOff("1");
				}else{
					asberg.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				asberg.setGeneratedBy(genBy);
				asberg.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(asberg);
				if(updateFlag){
					message= "mantomery Asberg DepressionNote Recorded Successfully..";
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
				//System.out.println("****************saving scenario*********");
				MantgomeryAsbergDepressionRatingTbl asberg = (MantgomeryAsbergDepressionRatingTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				asberg.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				asberg.setEpisodeDetailsTbl(episode);
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					asberg.setSignOff("1");
				}else{
					asberg.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				asberg.setGeneratedBy(genBy);
				asberg.setGeneratedDateTime(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					mantgomeryId = dao.getMantgoAsberg(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(mantgomeryId!=null && mantgomeryId>0){
						message = " mantomery Asberg Depression Note saved already by another person";
					}else{
						saveFlag = util.save(asberg);
						if(saveFlag){
							message = "mantomery Asberg Depression Note Recorded successfully";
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
	/**
	 * @author Spandana
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return Message
	 */
	public ActionForward getmantgomeryAsberg(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getmantgomeryAsberg Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer mantgomeryId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			MantgomeryAsbergDepressionRatingTbl  asberg = (MantgomeryAsbergDepressionRatingTbl)util.getObjectWithTwoConditions("MantgomeryAsbergDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(asberg!=null){
				row = new JsonObject();
				//PatientId
				if(asberg.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",asberg.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(asberg.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",asberg.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//Mantgomery Id
				if(asberg.getMantgomeryId()!= 0){
					row.addProperty("mantgomeryId",asberg.getMantgomeryId());
				}else{
					row.addProperty("mantgomeryId","");
				}
				//apprentTask
				if(asberg.getApparentSadness()!=null && !asberg.getApparentSadness().equals("")){
					row.addProperty("apprentTask",asberg.getApparentSadness());
				}else{
					row.addProperty("apprentTask","");
				}
				//Reported Sadness 	
				if(asberg.getReportedSadness()!=null && !asberg.getReportedSadness().equals("") ){
					row.addProperty("reportedTask",asberg.getReportedSadness());
				}else{
					row.addProperty("reportedTask","");
				}
				//innerTensionTask
				if(asberg.getInnerTension()!=null && !asberg.getInnerTension().equals("")){
					row.addProperty("innerTensionTask",asberg.getInnerTension());
				}else{
					row.addProperty("innerTensionTask","");
				}
				//Reduced Sleep
				if(asberg.getReducedSleep()!=null && !asberg.getReducedSleep().equals("")){
					row.addProperty("reducedSleepTask",asberg.getReducedSleep());
				}else{
					row.addProperty("reducedSleepTask","");
				}
				//Reduced Appetite
				if(asberg.getReducedAppetite()!=null && !asberg.getReducedAppetite().equals("")){
					row.addProperty("reducedAppetiteTask",asberg.getReducedAppetite());
				}else{
					row.addProperty("reducedAppetiteTask","");
				}
				//Concentration Difficulties
				if(asberg.getConcentrationDifficulties()!=null && !asberg.getConcentrationDifficulties().equals("")){
					row.addProperty("concentrationTask",asberg.getConcentrationDifficulties());
				}else{
					row.addProperty("concentrationTask","");
				}
				//Lassitude
				if(asberg.getLassitudeScore()!=null && !asberg.getLassitudeScore().equals("")){
					row.addProperty("lassitudeTask",asberg.getLassitudeScore());
				}else{
					row.addProperty("lassitudeTask","");
				}
				//Inability to feel
				if(asberg.getInabilityToFeel()!=null && !asberg.getInabilityToFeel().equals("") ){
					row.addProperty("inabilityToFeelTask",asberg.getInabilityToFeel());
				}else{
					row.addProperty("inabilityToFeelTask","");
				}
				//Pessimistic Thoughts
				if(asberg.getPessimisticThoughts()!=null && !asberg.getPessimisticThoughts().equals("") ){
					row.addProperty("pessimisticTask",asberg.getPessimisticThoughts());
				}else{
					row.addProperty("pessimisticTask","");
				}
				//Suicidal Thoughts
				if(asberg.getSuicidalThoughts()!=null && !asberg.getSuicidalThoughts().equals("") ){
					row.addProperty("suicidalTask",asberg.getSuicidalThoughts());
				}else{
					row.addProperty("suicidalTask","");
				}
				//Total
				if(asberg.getTotalScore()!=null && !asberg.getTotalScore().equals("")){
					row.addProperty("totalScore",asberg.getTotalScore());
				}else{
					row.addProperty("totalScore","");
				}
				//SignOff
				if(asberg.getSignOff()!=null){
					row.addProperty("signOff",asberg.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(asberg.getGeneratedBy()!=null && !asberg.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",asberg.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(asberg.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(asberg.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"mantgomeryRatingScale\":"+array.toString()+"}");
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

//get Ageing

/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 * @throws ServletException
 */
public ActionForward saveHamiltonDepressionRating(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveHamiltonDepressionRating method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer hamiltonDepressionId		= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		hamiltonDepressionId = dao.getHamiltonDepression(request.getParameter("patientId"),request.getParameter("episodeId"));
		//String qry			=	"select a.hamiltonDepressionId from HamiltonDepressionRatingTbl a  where a.episodeDetailsTbl.episodeId='"+episodeId+"' and  a.patientDetailsTbl.patientId='"+patientId+"'" ;
		//hamiltonDepressionId = util.getSingleColumnFromTblWithTwoConditions("hamiltonDepressionId", "HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
		
		if(hamiltonDepressionId!=null && hamiltonDepressionId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			HamiltonDepressionRatingTbl hamilton = (HamiltonDepressionRatingTbl) form;
			if(request.getParameter("hamiltonDepressionId")!=null && !request.getParameter("hamiltonDepressionId").equals("")){
				hamilton.setHamiltonDepressionId(Integer.parseInt(request.getParameter("hamiltonDepressionId")));
			}else{
				hamilton.setHamiltonDepressionId(hamiltonDepressionId);;
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			hamilton.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			hamilton.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				hamilton.setSignOff("1");
			}else{
				hamilton.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			hamilton.setGeneratedBy(genBy);
			hamilton.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(hamilton);
			if(updateFlag){
				message= "Hamilton Depression Rating Scale Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				HamiltonDepressionRatingTbl hamilton = (HamiltonDepressionRatingTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			hamilton.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			hamilton.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				hamilton.setSignOff("1");
			}else{
				hamilton.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			hamilton.setGeneratedBy(genBy);
			hamilton.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				hamiltonDepressionId = dao.getHamiltonDepression(request.getParameter("patientId"),request.getParameter("episodeId"));
				//hamiltonDepressionId = util.getSingleColumnFromTblWithTwoConditions("hamiltonDepressionId", "HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				
				if(hamiltonDepressionId!=null && hamiltonDepressionId!=0){
					message = "Hamilton Depression Rating Scale Note saved already by another person";
				}else{
					saveFlag = util.save(hamilton);
					if(saveFlag){
						message = "Hamilton Depression Rating Scale Note Recorded successfully";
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
//get Hamilton Depression
public ActionForward getHamiltonDepressionRating(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getHamiltonDepressionRating Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		HamiltonDepressionRatingTbl  hList = (HamiltonDepressionRatingTbl)util.getObjectWithTwoConditions("HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		
		//HamiltonDepressionRatingTbl  hList = (HamiltonDepressionRatingTbl)util.getObjectWithTwoConditions("HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		JsonObject row = null;
		if(hList!=null){
			row = new JsonObject();
			//PatientId
			if(hList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",hList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(hList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",hList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//Hamilton Depression Id
			if(hList.getHamiltonDepressionId()!=null){
				row.addProperty("hamiltonDepressionId",hList.getHamiltonDepressionId());
			}else{
				row.addProperty("hamiltonDepressionId","");
			}
			//Depressed Mood
			if(hList.getDepressedMood()!= null){
				row.addProperty("depressedMood",hList.getDepressedMood());
			}else{
				row.addProperty("depressedMood","");
			}
			//Feelings Of Guilt
			if(hList.getFeelingsOfGuilt()!= null){
				row.addProperty("feelingsOfGuilt",hList.getFeelingsOfGuilt());
			}else{
				row.addProperty("feelingsOfGuilt","");
			}
			//suicide
			if(hList.getSuicide()!= null){
				row.addProperty("suicide",hList.getSuicide());
			}else{
				row.addProperty("suicide","");
			}
			//Insomnia Early
			if(hList.getInsomniaEarly()!= null){
				row.addProperty("insomniaEarly",hList.getInsomniaEarly());
			}else{
				row.addProperty("insomniaEarly","");
			}
			//Insomnia Middle
			if(hList.getInsomniaMiddle()!= null){
				row.addProperty("insomniaMiddle",hList.getInsomniaMiddle());
			}else{
				row.addProperty("insomniaMiddle","");
			}
			//Insomnia Late
			if(hList.getInsomniaLate()!= null){
				row.addProperty("insomniaLate",hList.getInsomniaLate());
			}else{
				row.addProperty("insomniaLate","");
			}
			//Work And Activities
			if(hList.getWorkAndActivities()!= null){
				row.addProperty("workAndActivities",hList.getWorkAndActivities());
			}else{
				row.addProperty("workAndActivities","");
			}
			//retardation
			if(hList.getRetardation()!= null){
				row.addProperty("retardation",hList.getRetardation());
			}else{
				row.addProperty("retardation","");
			}
			//agitation
			if(hList.getAgitation()!= null){
				row.addProperty("agitation",hList.getAgitation());
			}else{
				row.addProperty("agitation","");
			}
			//anxiety Psychic
			if(hList.getAnxietyPsychic()!= null){
				row.addProperty("anxietyPsychic",hList.getAnxietyPsychic());
			}else{
				row.addProperty("anxietyPsychic","");
			}
			//anxiety Somatic
			if(hList.getAnxietySomatic()!= null){
				row.addProperty("anxietySomatic",hList.getAnxietySomatic());
			}else{
				row.addProperty("anxietySomatic","");
			}
			//somatic Symptoms Gastrointestinal
			if(hList.getSomaticSymptomsGastrointestinal()!= null){
				row.addProperty("somaticSymptomsGastrointestinal",hList.getSomaticSymptomsGastrointestinal());
			}else{
				row.addProperty("somaticSymptomsGastrointestinal","");
			}
			//somatic Symptoms General
			if(hList.getSomaticSymptomsGeneral()!= null){
				row.addProperty("somaticSymptomsGeneral",hList.getSomaticSymptomsGeneral());
			}else{
				row.addProperty("somaticSymptomsGeneral","");
			}
			//genital Symptoms
			if(hList.getGenitalSymptoms()!= null){
				row.addProperty("genitalSymptoms",hList.getGenitalSymptoms());
			}else{
				row.addProperty("genitalSymptoms","");
			}
			//hypochondriasis 
			if(hList.getHypochondriasis()!= null){
				row.addProperty("hypochondriasis",hList.getHypochondriasis());
			}else{
				row.addProperty("hypochondriasis","");
			}
			//ratingByHistory
			if(hList.getRatingByHistory()!= null){
				row.addProperty("ratingByHistory",hList.getRatingByHistory());
			}else{
				row.addProperty("ratingByHistory","");
			}
			//ratingByWard
			if(hList.getRatingByWard()!= null){
				row.addProperty("ratingByWard",hList.getRatingByWard());
			}else{
				row.addProperty("ratingByWard","");
			}
			//insight
			if(hList.getInsight()!= null){
				row.addProperty("insight",hList.getInsight());
			}else{
				row.addProperty("insight","");
			}
			//symptoms Morning Evening
			if(hList.getSymptomsMorningEvening()!= null){
				row.addProperty("symptomsMorningEvening",hList.getSymptomsMorningEvening());
			}else{
				row.addProperty("symptomsMorningEvening","");
			}
			//Rate Severity
			if(hList.getRateSeverity()!= null){
				row.addProperty("rateSeverity",hList.getRateSeverity());
			}else{
				row.addProperty("rateSeverity","");
			}
			//Depersonalization And Derealization
			if(hList.getDepersonalizationAndDerealization()!= null){
				row.addProperty("depersonalizationAndDerealization",hList.getDepersonalizationAndDerealization());
			}else{
				row.addProperty("depersonalizationAndDerealization","");
			}
			//Paranoid Symptoms
			if(hList.getParanoidSymptoms()!= null){
				row.addProperty("paranoidSymptoms",hList.getParanoidSymptoms());
			}else{
				row.addProperty("paranoidSymptoms","");
			}
			//Obsessional Symptoms
			if(hList.getObsessionalSymptoms()!= null){
				row.addProperty("obsessionalSymptoms",hList.getObsessionalSymptoms());
			}else{
				row.addProperty("obsessionalSymptoms","");
			}
			if(hList.getTotal()!= null){
				row.addProperty("total",hList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(hList.getSignOff()!= null){
				row.addProperty("signOff",hList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(hList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",hList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(hList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(hList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"HamiltonDepressionRating\":"+array.toString()+"}");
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
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return
 * @throws IOException
 * @throws ServletException
 */
// Save Alcohol Test Self
public ActionForward saveAlcoholTestSelf(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveAlcoholTestSelf method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer alcoholTestSelfId	= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		alcoholTestSelfId = dao.getAlcoholSelf(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		if(alcoholTestSelfId!=null && alcoholTestSelfId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			AlcoholTestSelfTbl alcohol = (AlcoholTestSelfTbl) form;
			if(request.getParameter("alcoholTestSelfId")!=null && !request.getParameter("alcoholTestSelfId").equals("")){
				alcohol.setAlcoholTestSelfId(Integer.parseInt(request.getParameter("alcoholTestSelfId")));
			}else{
				alcohol.setAlcoholTestSelfId(alcoholTestSelfId);;
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			alcohol.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			alcohol.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				alcohol.setSignOff("1");
			}else{
				alcohol.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			alcohol.setGeneratedBy(genBy);
			alcohol.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(alcohol);
			if(updateFlag){
				message= "The Alcohol Use Disorders Identification Test: Self-Report Version Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				AlcoholTestSelfTbl alcohol = (AlcoholTestSelfTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			alcohol.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			alcohol.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				alcohol.setSignOff("1");
			}else{
				alcohol.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			alcohol.setGeneratedBy(genBy);
			alcohol.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				alcoholTestSelfId = dao.getAlcoholSelf(request.getParameter("patientId"),request.getParameter("episodeId"));
				//hamiltonDepressionId = util.getSingleColumnFromTblWithTwoConditions("hamiltonDepressionId", "HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				
				if(alcoholTestSelfId!=null && alcoholTestSelfId!=0){
					message = "The Alcohol Use Disorders Identification Test: Self-Report Version Note saved already by another person";
				}else{
					saveFlag = util.save(alcohol);
					if(saveFlag){
						message = "The Alcohol Use Disorders Identification Test: Self-Report Version Note Recorded successfully";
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
//get Alcohol Test Self Report
public ActionForward getAlcoholTestSelf(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getAlcoholTestSelf Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		AlcoholTestSelfTbl  aList = (AlcoholTestSelfTbl)util.getObjectWithTwoConditions("AlcoholTestSelfTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		
		//HamiltonDepressionRatingTbl  hList = (HamiltonDepressionRatingTbl)util.getObjectWithTwoConditions("HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		JsonObject row = null;
		if(aList!=null){
			row = new JsonObject();
			//PatientId
			if(aList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",aList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(aList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",aList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//alcoholTestSelfId
			if(aList.getAlcoholTestSelfId()!=null){
				row.addProperty("alcoholTestSelfId",aList.getAlcoholTestSelfId());
			}else{
				row.addProperty("alcoholTestSelfId","");
			}
			//Drink Containing Alcohol
			if(aList.getDrinkContainingAlcohol()!= null){
				row.addProperty("drinkContainingAlcohol",aList.getDrinkContainingAlcohol());
			}else{
				row.addProperty("drinkContainingAlcohol","");
			}
			//TypicalDayDrinking
			if(aList.getTypicalDayDrinking()!= null){
				row.addProperty("typicalDayDrinking",aList.getTypicalDayDrinking());
			}else{
				row.addProperty("typicalDayDrinking","");
			}
			//MoreDrinks
			if(aList.getMoreDrinks()!= null){
				row.addProperty("moreDrinks",aList.getMoreDrinks());
			}else{
				row.addProperty("moreDrinks","");
			}
			//StopDrinking
			if(aList.getStopDrinking()!= null){
				row.addProperty("stopDrinking",aList.getStopDrinking());
			}else{
				row.addProperty("stopDrinking","");
			}
			//ExpectedDrinking
			if(aList.getExpectedDrinking()!= null){
				row.addProperty("expectedDrinking",aList.getExpectedDrinking());
			}else{
				row.addProperty("expectedDrinking","");
			}
			//FirstDrinkMorning
			if(aList.getFirstDrinkMorning()!= null){
				row.addProperty("firstDrinkMorning",aList.getFirstDrinkMorning());
			}else{
				row.addProperty("firstDrinkMorning","");
			}
			//GuiltAfterDrinking
			if(aList.getGuiltAfterDrinking()!= null){
				row.addProperty("guiltAfterDrinking",aList.getGuiltAfterDrinking());
			}else{
				row.addProperty("guiltAfterDrinking","");
			}
			//NightBeforeDrinking
			if(aList.getNightBeforeDrinking()!= null){
				row.addProperty("nightBeforeDrinking",aList.getNightBeforeDrinking());
			}else{
				row.addProperty("nightBeforeDrinking","");
			}
			//SomeoneInjuredDrinking
			if(aList.getSomeoneInjuredDrinking()!= null){
				row.addProperty("someoneInjuredDrinking",aList.getSomeoneInjuredDrinking());
			}else{
				row.addProperty("someoneInjuredDrinking","");
			}
			//ConcernedAboutDrinking
			if(aList.getConcernedAboutDrinking()!= null){
				row.addProperty("concernedAboutDrinking",aList.getConcernedAboutDrinking());
			}else{
				row.addProperty("concernedAboutDrinking","");
			}
			if(aList.getTotal()!= null){
				row.addProperty("total",aList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(aList.getSignOff()!= null){
				row.addProperty("signOff",aList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(aList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",aList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(aList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(aList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"AlcoholTestSelfReport\":"+array.toString()+"}");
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
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 * @throws ServletException
 */
//save Clinical Opiate
public ActionForward saveClinicalOpiate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveClinicalOpiate method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer clinicalOpiateId	= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		clinicalOpiateId = dao.getClinicalOpiate(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		if(clinicalOpiateId!=null && clinicalOpiateId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			ClinicalOpiateTbl clinical = (ClinicalOpiateTbl) form;
			if(request.getParameter("clinicalOpiateId")!=null && !request.getParameter("clinicalOpiateId").equals("")){
				clinical.setClinicalOpiateId(Integer.parseInt(request.getParameter("clinicalOpiateId")));
			}else{
				clinical.setClinicalOpiateId(clinicalOpiateId);;
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			clinical.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			clinical.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				clinical.setSignOff("1");
			}else{
				clinical.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			clinical.setGeneratedBy(genBy);
			clinical.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(clinical);
			if(updateFlag){
				message= "Clinical Opiate Withdrawal Scale  Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				ClinicalOpiateTbl clinical = (ClinicalOpiateTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			clinical.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			clinical.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				clinical.setSignOff("1");
			}else{
				clinical.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			clinical.setGeneratedBy(genBy);
			clinical.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				clinicalOpiateId = dao.getClinicalOpiate(request.getParameter("patientId"),request.getParameter("episodeId"));
				//hamiltonDepressionId = util.getSingleColumnFromTblWithTwoConditions("hamiltonDepressionId", "HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				
				if(clinicalOpiateId!=null && clinicalOpiateId!=0){
					message = "Clinical Opiate Withdrawal Scale Note saved already by another person";
				}else{
					saveFlag = util.save(clinical);
					if(saveFlag){
						message = "Clinical Opiate Withdrawal Scale Note Recorded successfully";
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
//get ClinicalOpiate
public ActionForward getClinicalOpiate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getClinicalOpiate Method :-----");
	try {
	String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		ClinicalOpiateTbl  cList = (ClinicalOpiateTbl)util.getObjectWithTwoConditions("ClinicalOpiateTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		
		//HamiltonDepressionRatingTbl  hList = (HamiltonDepressionRatingTbl)util.getObjectWithTwoConditions("HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		JsonObject row = null;
		if(cList!=null){
			row = new JsonObject();
			//PatientId
			if(cList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",cList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(cList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",cList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//clinicalOpiateId
			if(cList.getClinicalOpiateId()!=null){
				row.addProperty("clinicalOpiateId",cList.getClinicalOpiateId());
			}else{
				row.addProperty("clinicalOpiateId","");
			}
			//restingPulse
			if(cList.getRestingPulse()!= null){
				row.addProperty("restingPulse",cList.getRestingPulse());
			}else{
				row.addProperty("restingPulse","");
			}
			//sweating
			if(cList.getSweating()!= null){
				row.addProperty("sweating",cList.getSweating());
			}else{
				row.addProperty("sweating","");
			}
			//restlessness
			if(cList.getRestlessness()!= null){
				row.addProperty("restlessness",cList.getRestlessness());
			}else{
				row.addProperty("restlessness","");
			}
			//pupilSize
			if(cList.getPupilSize()!= null){
				row.addProperty("pupilSize",cList.getPupilSize());
			}else{
				row.addProperty("pupilSize","");
			}
			//boneAches
			if(cList.getBoneAches()!= null){
				row.addProperty("boneAches",cList.getBoneAches());
			}else{
				row.addProperty("boneAches","");
			}
			//runnyNose
			if(cList.getRunnyNose()!= null){
				row.addProperty("runnyNose",cList.getRunnyNose());
			}else{
				row.addProperty("runnyNose","");
			}
			//giUpset
			if(cList.getGiUpset()!= null){
				row.addProperty("giUpset",cList.getGiUpset());
			}else{
				row.addProperty("giUpset","");
			}
			//tremor
			if(cList.getTremor()!= null){
				row.addProperty("tremor",cList.getTremor());
			}else{
				row.addProperty("tremor","");
			}
			//yawning
			if(cList.getYawning()!= null){
				row.addProperty("yawning",cList.getYawning());
			}else{
				row.addProperty("yawning","");
			}
			//anxiety
			if(cList.getAnxiety()!= null){
				row.addProperty("anxiety",cList.getAnxiety());
			}else{
				row.addProperty("anxiety","");
			}
			//GooseFleshSkin
			if(cList.getGooseFleshSkin()!= null){
				row.addProperty("gooseFleshSkin",cList.getGooseFleshSkin());
			}else{
				row.addProperty("gooseFleshSkin","");
			}
			if(cList.getTotal()!= null){
				row.addProperty("total",cList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(cList.getSignOff()!= null){
				row.addProperty("signOff",cList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(cList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",cList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(cList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(cList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"ClinicalOpiate\":"+array.toString()+"}");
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
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 * @throws ServletException
 */
public ActionForward saveBarnessAkathisia(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveBarnessAkathisia method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer barnesId	= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		barnesId = dao.getBarnessAkathisia(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		if(barnesId!=null && barnesId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			BarnessAkathisiaTbl barness = (BarnessAkathisiaTbl) form;
			if(request.getParameter("barnesId")!=null && !request.getParameter("barnesId").equals("")){
				barness.setBarnesId(Integer.parseInt(request.getParameter("barnesId")));
			}else{
				barness.setBarnesId(barnesId);;
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			barness.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			barness.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				barness.setSignOff("1");
			}else{
				barness.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			barness.setGeneratedBy(genBy);
			barness.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(barness);
			if(updateFlag){
				message= "Barnes Akathisia Rating Scale (BAS) Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				BarnessAkathisiaTbl barness = (BarnessAkathisiaTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			barness.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			barness.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				barness.setSignOff("1");
			}else{
				barness.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			barness.setGeneratedBy(genBy);
			barness.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				barnesId = dao.getBarnessAkathisia(request.getParameter("patientId"),request.getParameter("episodeId"));
				//hamiltonDepressionId = util.getSingleColumnFromTblWithTwoConditions("hamiltonDepressionId", "HamiltonDepressionRatingTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				
				if(barnesId!=null && barnesId!=0){
					message = " Barnes Akathisia Rating Scale (BAS) Note saved already by another person";
				}else{
					saveFlag = util.save(barness);
					if(saveFlag){
						message = "Barnes Akathisia Rating Scale (BAS) Note Recorded successfully";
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
//get ClinicalOpiate
public ActionForward getBarnessAkathisia(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getBarnessAkathisia Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		BarnessAkathisiaTbl  bList = (BarnessAkathisiaTbl)util.getObjectWithTwoConditions("BarnessAkathisiaTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		
		JsonObject row = null;
		if(bList!=null){
			row = new JsonObject();
			//PatientId
			if(bList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",bList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(bList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",bList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//barnesId
			if(bList.getBarnesId()!=null){
				row.addProperty("barnesId",bList.getBarnesId());
			}else{
				row.addProperty("barnesId","");
			}
			//objective
			if(bList.getObjective()!= null){
				row.addProperty("objective",bList.getObjective());
			}else{
				row.addProperty("objective","");
			}
			//subjective
			if(bList.getSubjective()!= null){
				row.addProperty("subjective",bList.getSubjective());
			}else{
				row.addProperty("subjective","");
			}
			//distressRelated
			if(bList.getDistressRelated()!= null){
				row.addProperty("distressRelated",bList.getDistressRelated());
			}else{
				row.addProperty("distressRelated","");
			}
			//globalClinical
			if(bList.getGlobalClinical()!= null){
				row.addProperty("globalClinical",bList.getGlobalClinical());
			}else{
				row.addProperty("globalClinical","");
			}
				if(bList.getTotal()!= null){
				row.addProperty("total",bList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(bList.getSignOff()!= null){
				row.addProperty("signOff",bList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(bList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",bList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(bList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(bList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"BarnessAkathisia\":"+array.toString()+"}");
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
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 * @throws ServletException
 */
//save Clinical Global Impression
public ActionForward saveClinicalGlobalImpression(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveClinicalGlobalImpression method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer clinicalId			= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		clinicalId = dao.getClinicalGlobal(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		if(clinicalId!=null && clinicalId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			ClinicalGlobalImpressionTbl clinical = (ClinicalGlobalImpressionTbl) form;
			if(request.getParameter("clinicalId")!=null && !request.getParameter("clinicalId").equals("")){
				clinical.setClinicalId(Integer.parseInt(request.getParameter("clinicalId")));
			}else{
				clinical.setClinicalId(clinicalId);;
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			clinical.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			clinical.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				clinical.setSignOff("1");
			}else{
				clinical.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			clinical.setGeneratedBy(genBy);
			clinical.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(clinical);
			if(updateFlag){
				message= "Clinical Global Impression (CGI) Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				ClinicalGlobalImpressionTbl clinical = (ClinicalGlobalImpressionTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			clinical.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			clinical.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				clinical.setSignOff("1");
			}else{
				clinical.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			clinical.setGeneratedBy(genBy);
			clinical.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				clinicalId = dao.getClinicalGlobal(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(clinicalId!=null && clinicalId!=0){
					message = "Clinical Global Impression (CGI) Note saved already by another person";
				}else{
					saveFlag = util.save(clinical);
					if(saveFlag){
						message = "Clinical Global Impression (CGI) Note Recorded successfully";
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
//get Clinical Global Impression
public ActionForward getClinicalGlobalImpression(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getClinicalGlobalImpression Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		ClinicalGlobalImpressionTbl  cList = (ClinicalGlobalImpressionTbl)util.getObjectWithTwoConditions("ClinicalGlobalImpressionTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		
		JsonObject row = null;
		if(cList!=null){
			row = new JsonObject();
			//PatientId
			if(cList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",cList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(cList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",cList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//clinicalId
			if(cList.getClinicalId()!=null){
				row.addProperty("clinicalId",cList.getClinicalId());
			}else{
				row.addProperty("clinicalId","");
			}
			//severityIllness
			if(cList.getSeverityIllness()!= null){
				row.addProperty("severityIllness",cList.getSeverityIllness());
			}else{
				row.addProperty("severityIllness","");
			}
			//globalImprove
			if(cList.getGlobalImprove()!= null){
				row.addProperty("globalImprove",cList.getGlobalImprove());
			}else{
				row.addProperty("globalImprove","");
			}
			//marked
			if(cList.getMarked()!= null){
				row.addProperty("marked",cList.getMarked());
			}else{
				row.addProperty("marked","");
			}
			//moderate
			if(cList.getModerate()!= null){
				row.addProperty("moderate",cList.getModerate());
			}else{
				row.addProperty("moderate","");
			}
			//minimal
			if(cList.getMinimal()!= null){
				row.addProperty("minimal",cList.getMinimal());
			}else{
				row.addProperty("minimal","");
			}
			//unchangedWorse
			if(cList.getUnchangedWorse()!= null){
				row.addProperty("unchangedWorse",cList.getUnchangedWorse());
			}else{
				row.addProperty("unchangedWorse","");
			}
				if(cList.getTotal()!= null){
				row.addProperty("total",cList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(cList.getSignOff()!= null){
				row.addProperty("signOff",cList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(cList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",cList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(cList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(cList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"ClinicalGlobal\":"+array.toString()+"}");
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
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 * @throws ServletException
 */
//save Liebowitz Social hobia symptom scale
public ActionForward saveLiebowitzSocial(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveLiebowitzSocial method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer liebowitzSocialId		= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		liebowitzSocialId = dao.getLiebowitzSocial(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		
		if(liebowitzSocialId!=null && liebowitzSocialId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			LiebowitzSocialPhobiaTbl liebowitz = (LiebowitzSocialPhobiaTbl) form;
			if(request.getParameter("liebowitzSocialId")!=null && !request.getParameter("liebowitzSocialId").equals("")){
				liebowitz.setLiebowitzSocialId(Integer.parseInt(request.getParameter("liebowitzSocialId")));
			}else{
				liebowitz.setLiebowitzSocialId(liebowitzSocialId);;
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			liebowitz.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			liebowitz.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				liebowitz.setSignOff("1");
			}else{
				liebowitz.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			liebowitz.setGeneratedBy(genBy);
			liebowitz.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(liebowitz);
			if(updateFlag){
				message= "Liebowitz Social Phobia Symptom Scale Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
				LiebowitzSocialPhobiaTbl liebowitz = (LiebowitzSocialPhobiaTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			liebowitz.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			liebowitz.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				liebowitz.setSignOff("1");
			}else{
				liebowitz.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			liebowitz.setGeneratedBy(genBy);
			liebowitz.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				liebowitzSocialId = dao.getLiebowitzSocial(request.getParameter("patientId"),request.getParameter("episodeId"));
				//liebowitzSocialId = util.getSingleColumnFromTblWithTwoConditions("liebowitzSocialId", "LiebowitzSocialPhobiaTbl", "episodeDetailsTbl.episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				
				if(liebowitzSocialId!=null && liebowitzSocialId!=0){
					message = "Liebowitz Social Phobia Symptom Scale Note saved already by another person";
				}else{
					saveFlag = util.save(liebowitz);
					if(saveFlag){
						message = "Liebowitz Social Phobia Symptom Scale Note Recorded successfully";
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
//get Liebowitz Social phobia symptom scale
public ActionForward getLiebowitzSocial(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getLiebowitzSocial Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		LiebowitzSocialPhobiaTbl  lList = (LiebowitzSocialPhobiaTbl)util.getObjectWithTwoConditions("LiebowitzSocialPhobiaTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		
		//LiebowitzSocialPhobiaTbl  lList = (LiebowitzSocialPhobiaTbl)util.getObjectWithTwoConditions("LiebowitzSocialPhobiaTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		JsonObject row = null;
		if(lList!=null){
			row = new JsonObject();
			//PatientId
			if(lList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",lList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(lList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",lList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//liebowitzSocialId
			if(lList.getLiebowitzSocialId()!=null){
				row.addProperty("liebowitzSocialId",lList.getLiebowitzSocialId());
			}else{
				row.addProperty("liebowitzSocialId","");
			}
			//fearOne
			if(lList.getFearOne()!= null){
				row.addProperty("fearOne",lList.getFearOne());
			}else{
				row.addProperty("fearOne","");
			}
			//avoidanceOne
			if(lList.getAvoidanceOne()!= null){
				row.addProperty("avoidanceOne",lList.getAvoidanceOne());
			}else{
				row.addProperty("avoidanceOne","");
			}
			//fearTwo
			if(lList.getFearTwo()!= null){
				row.addProperty("fearTwo",lList.getFearTwo());
			}else{
				row.addProperty("fearTwo","");
			}
			//avoidanceTwo
			if(lList.getAvoidanceTwo()!= null){
				row.addProperty("avoidanceTwo",lList.getAvoidanceTwo());
			}else{
				row.addProperty("avoidanceTwo","");
			}
			//fearThree
			if(lList.getFearThree()!= null){
				row.addProperty("fearThree",lList.getFearThree());
			}else{
				row.addProperty("fearThree","");
			}
			//avoidanceThree
			if(lList.getAvoidanceThree()!= null){
				row.addProperty("avoidanceThree",lList.getAvoidanceThree());
			}else{
				row.addProperty("avoidanceThree","");
			}
			//fearFour
			if(lList.getFearFour()!= null){
				row.addProperty("fearFour",lList.getFearFour());
			}else{
				row.addProperty("fearFour","");
			}
			//avoidanceFour
			if(lList.getAvoidanceFour()!= null){
				row.addProperty("avoidanceFour",lList.getAvoidanceFour());
			}else{
				row.addProperty("avoidanceFour","");
			}
			//fearFive
			if(lList.getFearFive()!= null){
				row.addProperty("fearFive",lList.getFearFive());
			}else{
				row.addProperty("fearFive","");
			}
			//avoidanceFive
			if(lList.getAvoidanceFive()!= null){
				row.addProperty("avoidanceFive",lList.getAvoidanceFive());
			}else{
				row.addProperty("avoidanceFive","");
			}
			//fearSix
			if(lList.getFearSix()!= null){
				row.addProperty("fearSix",lList.getFearSix());
			}else{
				row.addProperty("fearSix","");
			}
			//avoidanceSix
			if(lList.getAvoidanceSix()!= null){
				row.addProperty("avoidanceSix",lList.getAvoidanceSix());
			}else{
				row.addProperty("avoidanceSix","");
			}
			//fearSeven
			if(lList.getFearSeven()!= null){
				row.addProperty("fearSeven",lList.getFearSeven());
			}else{
				row.addProperty("fearSeven","");
			}
			//avoidanceSeven
			if(lList.getAvoidanceSeven()!= null){
				row.addProperty("avoidanceSeven",lList.getAvoidanceSeven());
			}else{
				row.addProperty("avoidanceSeven","");
			}
			//fearEight
			if(lList.getFearEight()!= null){
				row.addProperty("fearEight",lList.getFearEight());
			}else{
				row.addProperty("fearEight","");
			}
			//avoidanceEight
			if(lList.getAvoidanceEight()!= null){
				row.addProperty("avoidanceEight",lList.getAvoidanceEight());
			}else{
				row.addProperty("avoidanceEight","");
			}
			//fearNine
			if(lList.getFearNine()!= null){
				row.addProperty("fearNine",lList.getFearNine());
			}else{
				row.addProperty("fearNine","");
			}
			//avoidanceNine
			if(lList.getAvoidanceNine()!= null){
				row.addProperty("avoidanceNine",lList.getAvoidanceNine());
			}else{
				row.addProperty("avoidanceNine","");
			}
			//fearTen
			if(lList.getFearTen()!= null){
				row.addProperty("fearTen",lList.getFearTen());
			}else{
				row.addProperty("fearTen","");
			}
			//avoidanceTen
			if(lList.getAvoidanceTen()!= null){
				row.addProperty("avoidanceTen",lList.getAvoidanceTen());
			}else{
				row.addProperty("avoidanceTen","");
			}
			if(lList.getFearEleven()!= null){
				row.addProperty("fearEleven",lList.getFearEleven());
			}else{
				row.addProperty("fearEleven","");
			}

			if(lList.getAvoidanceEleven()!= null){
				row.addProperty("avoidanceEleven",lList.getAvoidanceEleven());
			}else{
				row.addProperty("avoidanceEleven","");
			}
	
			if(lList.getFearTwelve()!= null){
				row.addProperty("fearTwelve",lList.getFearTwelve());
			}else{
				row.addProperty("fearTwelve","");
			}
					if(lList.getAvoidanceTwelve()!= null){
						row.addProperty("avoidanceTwelve",lList.getAvoidanceTwelve());
					}else{
						row.addProperty("avoidanceTwelve","");
					}
				
					if(lList.getFearThirteen()!= null){
						row.addProperty("fearThirteen",lList.getFearThirteen());
					}else{
						row.addProperty("fearThirteen","");
					}
				
					if(lList.getAvoidanceThirteen()!= null){
						row.addProperty("avoidanceThirteen",lList.getAvoidanceThirteen());
					}else{
						row.addProperty("avoidanceThirteen","");
					}
				
					if(lList.getFearFourteen()!= null){
						row.addProperty("fearFourteen",lList.getFearFourteen());
					}else{
						row.addProperty("fearFourteen","");
					}
				
					if(lList.getAvoidanceFourteen()!= null){
						row.addProperty("avoidanceFourteen",lList.getAvoidanceFourteen());
					}else{
						row.addProperty("avoidanceFourteen","");
					}
				
					if(lList.getFearFfifteen()!= null){
						row.addProperty("fearFfifteen",lList.getFearFfifteen());
					}else{
						row.addProperty("fearFfifteen","");
					}
				
					if(lList.getAvoidanceFifteen()!= null){
						row.addProperty("avoidanceFifteen",lList.getAvoidanceFifteen());
					}else{
						row.addProperty("avoidanceFifteen","");
					}
			
					if(lList.getFearSixteen()!= null){
						row.addProperty("fearSixteen",lList.getFearSixteen());
					}else{
						row.addProperty("fearSixteen","");
					}
				
					if(lList.getAvoidanceSixteen()!= null){
						row.addProperty("avoidanceSixteen",lList.getAvoidanceSixteen());
					}else{
						row.addProperty("avoidanceSixteen","");
					}
			
					if(lList.getFearSeventeen()!= null){
						row.addProperty("fearSeventeen",lList.getFearSeventeen());
					}else{
						row.addProperty("fearSeventeen","");
					}

					if(lList.getAvoidanceSeventeen()!= null){
						row.addProperty("avoidanceSeventeen",lList.getAvoidanceSeventeen());
					}else{
						row.addProperty("avoidanceSeventeen","");
					}
				
					if(lList.getFearEighteen()!= null){
						row.addProperty("fearEighteen",lList.getFearEighteen());
					}else{
						row.addProperty("fearEighteen","");
					}
				
					if(lList.getAvoidanceEighteen()!= null){
						row.addProperty("avoidanceEighteen",lList.getAvoidanceEighteen());
					}else{
						row.addProperty("avoidanceEighteen","");
					}
			
					if(lList.getFearNineteen()!= null){
						row.addProperty("fearNineteen",lList.getFearNineteen());
					}else{
						row.addProperty("fearNineteen","");
					}
				
					if(lList.getAvoidanceNineteen()!= null){
						row.addProperty("avoidanceNineteen",lList.getAvoidanceNineteen());
					}else{
						row.addProperty("avoidanceNineteen","");
					}
			
					if(lList.getFearTwenty()!= null){
						row.addProperty("fearTwenty",lList.getFearTwenty());
					}else{
						row.addProperty("fearTwenty","");
					}
				
					if(lList.getAvoidanceTwenty()!= null){
						row.addProperty("avoidanceTwenty",lList.getAvoidanceTwenty());
					}else{
						row.addProperty("avoidanceTwenty","");
					}
			
					if(lList.getFearTwentyOne()!= null){
						row.addProperty("fearTwentyOne",lList.getFearTwentyOne());
					}else{
						row.addProperty("fearTwentyOne","");
					}
				
					if(lList.getAvoidanceTwentyOne()!= null){
						row.addProperty("avoidanceTwentyOne",lList.getAvoidanceTwentyOne());
					}else{
						row.addProperty("avoidanceTwentyOne","");
					}
			
					if(lList.getFearTwentyTwo()!= null){
						row.addProperty("fearTwentyTwo",lList.getFearTwentyTwo());
					}else{
						row.addProperty("fearTwentyTwo","");
					}
				
					if(lList.getAvoidanceTwentyTwo()!= null){
						row.addProperty("avoidanceTwentyTwo",lList.getAvoidanceTwentyTwo());
					}else{
						row.addProperty("avoidanceTwentyTwo","");
					}

					if(lList.getFearTwentyThree()!= null){
						row.addProperty("fearTwentyThree",lList.getFearTwentyThree());
					}else{
						row.addProperty("fearTwentyThree","");
					}
			
					if(lList.getAvoidanceTwentyThree()!= null){
						row.addProperty("avoidanceTwentyThree",lList.getAvoidanceTwentyThree());
					}else{
						row.addProperty("avoidanceTwentyThree","");
					}
					
					if(lList.getFearTwentyFour()!= null){
						row.addProperty("fearTwentyFour",lList.getFearTwentyFour());
					}else{
						row.addProperty("fearTwentyFour","");
					}
			
					if(lList.getAvoidanceTwentyFour()!= null){
						row.addProperty("avoidanceTwentyFour",lList.getAvoidanceTwentyFour());
					}else{
						row.addProperty("avoidanceTwentyFour","");
					}
					
			if(lList.getTotalFear()!= null){
				row.addProperty("totalFear",lList.getTotalFear());
			}else{
				row.addProperty("totalFear","");
			}
			if(lList.getTotalAvoidance()!= null){
				row.addProperty("totalAvoidance",lList.getTotalAvoidance());
			}else{
				row.addProperty("totalAvoidance","");
			}
			if(lList.getSignOff()!= null){
				row.addProperty("signOff",lList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(lList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",lList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(lList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(lList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"LiebowitzSocialPhobia\":"+array.toString()+"}");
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
/**
 * @author rasheed.m
 * @param mapping
 * @param form
 * @param request
 * @param response
 * @return message
 * @throws IOException
 * @throws ServletException
 */
public ActionForward saveFolsteinMiniMental(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("---: saveFolsteinMiniMental method :---");
	try{
		String message			    = "failure";
		String patientId 		    = "";
		String episodeId 		    = "";
		Integer miniMentalId		= null;
		SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
		PatientDetailsTbl pat 		= null;
		EpisodeDetailsTbl episode 	= null;
		miniMentalId = dao.getFolsteinMiniMental(request.getParameter("patientId"),request.getParameter("episodeId"));
		
		if(miniMentalId!=null && miniMentalId!=0){
			//Update scenerio
			//System.out.println("****************Update scenario*********");
			FolsteinMiniMentalTbl mini = (FolsteinMiniMentalTbl) form;
			if(request.getParameter("miniMentalId")!=null && !request.getParameter("miniMentalId").equals("")){
				mini.setMiniMentalId(Integer.parseInt(request.getParameter("miniMentalId")));
			}else{
				mini.setMiniMentalId(miniMentalId);
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			mini.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			mini.setEpisodeDetailsTbl(episode);
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				mini.setSignOff("1");
			}else{
				mini.setSignOff("0");
			}
			
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			mini.setGeneratedBy(genBy);
			mini.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
			boolean updateFlag = util.update(mini);
			if(updateFlag){
				message= "Folstein Mini-Mental State Examination(MMSE) Note Recorded Successfully..";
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
			else{
			//Saving scenerio
			//System.out.println("****************saving scenario*********");
			FolsteinMiniMentalTbl mini = (FolsteinMiniMentalTbl) form;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			mini.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			mini.setEpisodeDetailsTbl(episode);
			
			if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
				mini.setSignOff("1");
			}else{
				mini.setSignOff("0");
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			mini.setGeneratedBy(genBy);
			mini.setGeneratedDateTime(new Date(System.currentTimeMillis()));
			boolean saveFlag = false;
			synchronized (this) {
				miniMentalId = dao.getFolsteinMiniMental(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(miniMentalId!=null && miniMentalId>0){
					message = "Folstein Mini-Mental State Examination(MMSE) Note saved already by another person";
				}else{
					saveFlag = util.save(mini);
					if(saveFlag){
						message = "Folstein Mini-Mental State Examination(MMSE) Note Recorded successfully";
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
//get Adult
public ActionForward getFolsteinMiniMental(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getFolsteinMiniMental Method :-----");
	try {
		String episodeId = null;
		String patientId = null;

		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeId = request.getParameter("episodeId");
			
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId");
			
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JsonArray array 				= 	new JsonArray();
		FolsteinMiniMentalTbl  fList = (FolsteinMiniMentalTbl)util.getObjectWithTwoConditions("FolsteinMiniMentalTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
		JsonObject row = null;
		if(fList!=null){
			row = new JsonObject();
			//PatientId
			if(fList.getPatientDetailsTbl()!=null){
				row.addProperty("patientId",fList.getPatientDetailsTbl().getPatientId());
			}else{
				row.addProperty("patientId","");
			}
			//EpisodeId
			if(fList.getEpisodeDetailsTbl()!=null){
				row.addProperty("episodeId",fList.getEpisodeDetailsTbl().getEpisodeId());
			}else{
				row.addProperty("episodeId","");
			}
			//Adult Report Id
			if(fList.getMiniMentalId()!=null){
				row.addProperty("miniMentalId",fList.getMiniMentalId());
			}else{
				row.addProperty("miniMentalId","");
			}
			//score1
			if(fList.getFirstTaskScore()!= null){
				row.addProperty("firstTaskScore",fList.getFirstTaskScore());
			}else{
				row.addProperty("firstTaskScore","");
			}
			//score2
			if(fList.getSecondTaskScore()!= null){
				row.addProperty("secondTaskScore",fList.getSecondTaskScore());
			}else{
				row.addProperty("secondTaskScore","");
			}
			//score3
			if(fList.getThirdTaskScore()!= null){
				row.addProperty("thirdTaskScore",fList.getThirdTaskScore());
			}else{
				row.addProperty("thirdTaskScore","");
			}
			//score4
			if(fList.getFourthTaskScore()!= null){
				row.addProperty("fourthTaskScore",fList.getFourthTaskScore());
			}else{
				row.addProperty("fourthTaskScore","");
			}
			//score5
			if(fList.getFifthTaskScore()!= null){
				row.addProperty("fifthTaskScore",fList.getFifthTaskScore());
			}else{
				row.addProperty("fifthTaskScore","");
			}
			//score6
			if(fList.getSixthTaskScore()!= null){
				row.addProperty("sixthTaskScore",fList.getSixthTaskScore());
			}else{
				row.addProperty("sixthTaskScore","");
			}
			//score7
			if(fList.getSevenTaskScore()!= null){
				row.addProperty("sevenTaskScore",fList.getSevenTaskScore());
			}else{
				row.addProperty("sevenTaskScore","");
			}
			//score8
			if(fList.getEightTaskScore()!= null){
				row.addProperty("eightTaskScore",fList.getEightTaskScore());
			}else{
				row.addProperty("eightTaskScore","");
			}
			//score9
			if(fList.getNineTaskScore()!= null){
				row.addProperty("nineTaskScore",fList.getNineTaskScore());
			}else{
				row.addProperty("nineTaskScore","");
			}
			//score10
			if(fList.getTenTaskScore()!= null){
				row.addProperty("tenTaskScore",fList.getTenTaskScore());
			}else{
				row.addProperty("tenTaskScore","");
			}
			//score11
			if(fList.getElevenTaskScore()!= null){
				row.addProperty("elevenTaskScore",fList.getElevenTaskScore());
			}else{
				row.addProperty("elevenTaskScore","");
			}
			if(fList.getTotal()!= null){
				row.addProperty("total",fList.getTotal());
			}else{
				row.addProperty("total","");
			}
			if(fList.getSignOff()!= null){
				row.addProperty("signOff",fList.getSignOff());
			}else{
				row.addProperty("signOff","");
			}
			if(fList.getGeneratedBy()!= null){
				row.addProperty("generatedBy",fList.getGeneratedBy());
			}else{
				row.addProperty("generatedBy","");
			}
			//generated date
			if(fList.getGeneratedDateTime()!= null){
				row.addProperty("generatedDate",sdft.format(fList.getGeneratedDateTime()));
			}else{
				row.addProperty("generatedDate","");
			}
			array.add(row);
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"FolsteinMiniMental\":"+array.toString()+"}");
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
	/*	response.setContentType("text/html");
		response.getWriter().print(e.getMessage());*/
		return mapping.findForward("failure");
	}
}

	/**
	 * @author Spandana
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return Message
	 */
	public ActionForward saveBriefpsychiatric(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveBriefpsychiatric :---");
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer briefPsychiatricId		= null;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			briefPsychiatricId = dao.getBriefpsychiatric(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(briefPsychiatricId!=null && briefPsychiatricId!=0){
				//Update scenerio
				//System.out.println("****************Update scenario*********");
				BriefPyschiarticTbl brief = (BriefPyschiarticTbl) form;
				if(request.getParameter("briefPsychiatricId")!=null && !request.getParameter("briefPsychiatricId").equals("")){
					brief.setBriefPsychiatricId(Integer.parseInt(request.getParameter("briefPsychiatricId")));
				}else{
					brief.setBriefPsychiatricId(briefPsychiatricId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				brief.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				brief.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					brief.setSignOff("1");
				}else{
					brief.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				brief.setGeneratedBy(genBy);
				brief.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(brief);
				if(updateFlag){
					message= "Brief Psychiatric Note Recorded Successfully..";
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
				//System.out.println("****************saving scenario*********");
				BriefPyschiarticTbl brief = (BriefPyschiarticTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				brief.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				brief.setEpisodeDetailsTbl(episode);
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					brief.setSignOff("1");
				}else{
					brief.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				brief.setGeneratedBy(genBy);
				brief.setGeneratedDateTime(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					briefPsychiatricId = dao.getBriefpsychiatric(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(briefPsychiatricId!=null && briefPsychiatricId>0){
						message = "Brief Psychiatric Note saved already by another person";
					}else{
						saveFlag = util.save(brief);
						if(saveFlag){
							message = "Brief PsychiatricNote Recorded successfully";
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
	public ActionForward getbreifPsychiatric(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getbreifPsychiatric Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer briefPsychiatricId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			BriefPyschiarticTbl  breif = (BriefPyschiarticTbl)util.getObjectWithTwoConditions("BriefPyschiarticTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			//BriefPyschiarticTbl  breif = (BriefPyschiarticTbl)util.getObjectWithTwoConditions("BriefPyschiarticTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(breif!=null){
				row = new JsonObject();
				//PatientId
				if(breif.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",breif.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(breif.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",breif.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//briefPsychiatricId
				if(breif.getBriefPsychiatricId() != 0){
					row.addProperty("briefPsychiatricId",breif.getBriefPsychiatricId());
				}else{
					row.addProperty("briefPsychiatricId","");
				}
				//SOMATIC CONCERN
				if(breif.getSomaticConcern()!=null && !breif.getSomaticConcern().equals("")){
					row.addProperty("somaticTask",breif.getSomaticConcern());
				}else{
					row.addProperty("somaticTask","");
				}
				//ANXIETY
				if(breif.getAnxietyScore()!=null && !breif.getAnxietyScore().equals("") ){
					row.addProperty("anxietyTask",breif.getAnxietyScore());
				}else{
					row.addProperty("anxietyTask","");
				}
				//EMOTIONAL WITHDRAWAL
				if(breif.getEmotionWithdrawal()!=null && !breif.getEmotionWithdrawal().equals("")){
					row.addProperty("emotionTask",breif.getEmotionWithdrawal());
				}else{
					row.addProperty("emotionTask","");
				}
				//CONCEPTUAL DISORGANIZATION
				if(breif.getConceptualDisorg()!=null && !breif.getConceptualDisorg().equals("")){
					row.addProperty("conceptualTask",breif.getConceptualDisorg());
				}else{
					row.addProperty("conceptualTask","");
				}
				//GUILT FEELINGS
				if(breif.getGuiltFeeling()!=null && !breif.getGuiltFeeling().equals("")){
					row.addProperty("guiltFeelingTask",breif.getGuiltFeeling());
				}else{
					row.addProperty("guiltFeelingTask","");
				}
				//TENSION
				if(breif.getTensionScore()!=null && !breif.getTensionScore().equals("")){
					row.addProperty("tensionTask",breif.getTensionScore());
				}else{
					row.addProperty("tensionTask","");
				}
				//MANNERISMS AND POSTURING
				if(breif.getMannerismsPosturing()!=null && !breif.getMannerismsPosturing().equals("")){
					row.addProperty("mannerismsTask",breif.getMannerismsPosturing());
				}else{
					row.addProperty("mannerismsTask","");
				}
				//GRANDIOSITY
				if(breif.getGrandiosityScore()!=null && !breif.getGrandiosityScore().equals("") ){
					row.addProperty("grandiosityTask",breif.getGrandiosityScore());
				}else{
					row.addProperty("grandiosityTask","");
				}
				//DEPRESSIVE MOOD
				if(breif.getDepressiveMood()!=null && !breif.getDepressiveMood().equals("") ){
					row.addProperty("depressiveTask",breif.getDepressiveMood());
				}else{
					row.addProperty("depressiveTask","");
				}
				//HOSTILITY
				if(breif.getHostilityScore()!=null && !breif.getHostilityScore().equals("") ){
					row.addProperty("hostilityTask",breif.getHostilityScore());
				}else{
					row.addProperty("hostilityTask","");
				}
				//SUSPICIOUSNESS
				if(breif.getSuspiciousScore()!=null && !breif.getSuspiciousScore().equals("")){
					row.addProperty("suspiciousTask",breif.getSuspiciousScore());
				}else{
					row.addProperty("suspiciousTask","");
				}
				//HALLUCINATORY BEHAVIOR
				if(breif.getHallucinatoryBehaviour()!=null && !breif.getHallucinatoryBehaviour().equals("")){
					row.addProperty("hallucinatoryTask",breif.getHallucinatoryBehaviour());
				}else{
					row.addProperty("hallucinatoryTask","");
				}
				//MOTOR RETARDATION
				if(breif.getMotorRetardation()!=null && !breif.getMotorRetardation().equals("")){
					row.addProperty("motorRetardationTask",breif.getMotorRetardation());
				}else{
					row.addProperty("motorRetardationTask","");
				}
				//UNCOOPERATIVENESS
				if(breif.getUncoooperativeScore()!=null && !breif.getUncoooperativeScore().equals("")){
					row.addProperty("uncoooperativeTask",breif.getUncoooperativeScore());
				}else{
					row.addProperty("uncoooperativeTask","");
				}
				//UNUSUAL THOUGHT CONTENT
				if(breif.getUnusalThroughContent()!=null && !breif.getUnusalThroughContent().equals("")){
					row.addProperty("unusalThroughTask",breif.getUnusalThroughContent());
				}else{
					row.addProperty("unusalThroughTask","");
				}
				//BLUNTED AFFECT
				if(breif.getBluntedAffect()!=null && !breif.getBluntedAffect().equals("")){
					row.addProperty("bluntedTask",breif.getBluntedAffect());
				}else{
					row.addProperty("bluntedTask","");
				}
				//EXCITEMENT
				if(breif.getExcitementScore()!=null && !breif.getExcitementScore().equals("")){
					row.addProperty("excitementTask",breif.getExcitementScore());
				}else{
					row.addProperty("excitementTask","");
				}
				//DISORIENTATION
				if(breif.getDisorientedScore()!=null && !breif.getDisorientedScore().equals("")){
					row.addProperty("disorientedTask",breif.getDisorientedScore());
				}else{
					row.addProperty("disorientedTask","");
				}
				
				//total
				if(breif.getTotalScore()!=null && !breif.getTotalScore().equals("")){
					row.addProperty("totalScore",breif.getTotalScore());
				}else{
					row.addProperty("totalScore","");
				}
				//SignOff
				if(breif.getSignOff()!=null){
					row.addProperty("signOff",breif.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(breif.getGeneratedBy()!=null && !breif.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",breif.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(breif.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(breif.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				if(breif.getGeneratedBy()!= null){
					row.addProperty("generatedBy",breif.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//generated date
				if(breif.getGeneratedDateTime()!= null){
					row.addProperty("generatedDate",sdft.format(breif.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"breifpsychiatric\":"+array.toString()+"}");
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
	/**
	 * @author Spandana
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return Message
	 */
	public ActionForward saveYaleBrown(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveYaleBrown method :---");
			try{
				String message			    = "failure";
				String patientId 		    = "";
				String episodeId 		    = "";
				Integer yaleBrownId		= null;
				SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
				PatientDetailsTbl pat 		= null;
				EpisodeDetailsTbl episode 	= null;
				yaleBrownId = dao.getYaleBrown(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(yaleBrownId!=null && yaleBrownId!=0){
					//Update scenerio
					//System.out.println("****************Update scenario*********");
					YaleBrownObsessionCompulsiveTbl yale = (YaleBrownObsessionCompulsiveTbl) form;
					if(request.getParameter("yaleBrownId")!=null && !request.getParameter("yaleBrownId").equals("")){
						yale.setYaleBrownId(Integer.parseInt(request.getParameter("yaleBrownId")));
					}else{
						yale.setYaleBrownId(yaleBrownId);
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					yale.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					yale.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						yale.setSignOff("1");
					}else{
						yale.setSignOff("0");
					}
					
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					yale.setGeneratedBy(genBy);
					yale.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
					boolean updateFlag = util.update(yale);
					if(updateFlag){
						message= "Yale Brown Obsessive Compulsive Note Recorded Successfully..";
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
					//System.out.println("****************saving scenario*********");
					YaleBrownObsessionCompulsiveTbl yale = (YaleBrownObsessionCompulsiveTbl) form;
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					yale.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					yale.setEpisodeDetailsTbl(episode);
					
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						yale.setSignOff("1");
					}else{
						yale.setSignOff("0");
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					yale.setGeneratedBy(genBy);
					yale.setGeneratedDateTime(new Date(System.currentTimeMillis()));
					boolean saveFlag = false;
					synchronized (this) {
						yaleBrownId = dao.getYaleBrown(request.getParameter("patientId"),request.getParameter("episodeId"));
						
						if(yaleBrownId!=null && yaleBrownId>0){
							message = "Yale Brown Obsessive Compulsive Note saved already by another person";
						}else{
							saveFlag = util.save(yale);
							if(saveFlag){
								message = "Yale Brown Obsessive Compulsive Note Recorded successfully";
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
		
		public ActionForward getYaleBrown(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: getYaleBrown Method :-----");
			try {
				String episodeId 		= request.getParameter("episodeId");
				String patientId 		= request.getParameter("patientId");
				Integer yaleBrownId     = null;
				SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
				JsonArray array 		= 	new JsonArray();
				YaleBrownObsessionCompulsiveTbl  yale = (YaleBrownObsessionCompulsiveTbl)util.getObjectWithTwoConditions("YaleBrownObsessionCompulsiveTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
				JsonObject row = null;
				if(yale!=null){
					row = new JsonObject();
					//PatientId
					if(yale.getPatientDetailsTbl()!=null){
						row.addProperty("patientId",yale.getPatientDetailsTbl().getPatientId());
					}else{
						row.addProperty("patientId","");
					}
					//EpisodeId
					if(yale.getEpisodeDetailsTbl()!=null){
						row.addProperty("episodeId",yale.getEpisodeDetailsTbl().getEpisodeId());
					}else{
						row.addProperty("episodeId","");
					}
					// yale Brown Id
					if(yale.getYaleBrownId()!= 0){
						row.addProperty("yaleBrownId",yale.getYaleBrownId());
					}else{
						row.addProperty("yaleBrownId","");
					}
					//TIME Occuoied by obsessive Thoughts
					if(yale.getTimeOccupied()!=null && !yale.getTimeOccupied().equals("")){
						row.addProperty("timeOccupiedTask",yale.getTimeOccupied());
					}else{
						row.addProperty("timeOccupiedTask","");
					}
					//Interfence Due to Obsessive Thoughts
					if(yale.getInterferenceObsessive()!=null && !yale.getInterferenceObsessive().equals("") ){
						row.addProperty("interferenceTask",yale.getInterferenceObsessive());
					}else{
						row.addProperty("interferenceTask","");
					}
					//INTERFERENCE DUE TO OBSESSIVE THOUGHTS
					if(yale.getDistressObsessive()!=null && !yale.getDistressObsessive().equals("")){
						row.addProperty("distressObsessiveTask",yale.getDistressObsessive());
					}else{
						row.addProperty("distressObsessiveTask","");
					}
					//RESISTANCE AGAINST OBSESSIONS
					if(yale.getResistanceObsessions()!=null && !yale.getResistanceObsessions().equals("")){
						row.addProperty("resistanceTask",yale.getResistanceObsessions());
					}else{
						row.addProperty("resistanceTask","");
					}
					//DEGREE OF CONTROL OVER OBSESSIVE THOUGHTS
					if(yale.getDegreeControlObsessive()!=null && !yale.getDegreeControlObsessive().equals("")){
						row.addProperty("degreeObsTask",yale.getDegreeControlObsessive());
					}else{
						row.addProperty("degreeObsTask","");
					}
					//Time Spent Performing Compulsive Behaviours
					if(yale.getTimeSpentPerforming()!=null && !yale.getTimeSpentPerforming().equals("")){
						row.addProperty("timeSpentTask",yale.getTimeSpentPerforming());
					}else{
						row.addProperty("timeSpentTask","");
					}
					//Interface Due To Compulsive Behaviour
					if(yale.getInterferenceCompulsive()!=null && !yale.getInterferenceCompulsive().equals("")){
						row.addProperty("compulsiveTask",yale.getInterferenceCompulsive());
					}else{
						row.addProperty("compulsiveTask","");
					}
					//Distress Associated With Compulsive Behavior
					if(yale.getDistressCompulsive()!=null && !yale.getDistressCompulsive().equals("") ){
						row.addProperty("distressCompulsiveTask",yale.getDistressCompulsive());
					}else{
						row.addProperty("distressCompulsiveTask","");
					}
					//Resistance Againt Compulsions
					if(yale.getResistanceCompulsions()!=null && !yale.getResistanceCompulsions().equals("") ){
						row.addProperty("resistanceCompulsionsTask",yale.getResistanceCompulsions());
					}else{
						row.addProperty("resistanceCompulsionsTask","");
					}
					//Degree of Control Over Compulsive Behaviour
					if(yale.getDegreeControlCompulsive()!=null && !yale.getDegreeControlCompulsive().equals("") ){
						row.addProperty("degreeControlTask",yale.getDegreeControlCompulsive());
					}else{
						row.addProperty("degreeControlTask","");
					}
					//Total
					if(yale.getTotalScore()!=null && !yale.getTotalScore().equals("")){
						row.addProperty("totalScore",yale.getTotalScore());
					}else{
						row.addProperty("totalScore","");
					}
					//SignOff
					if(yale.getSignOff()!=null){
						row.addProperty("signOff",yale.getSignOff());
					}else{
						row.addProperty("signOff","");
					}
					//genDate
					if(yale.getGeneratedBy()!=null && !yale.getGeneratedBy().equals("")){
						row.addProperty("generatedBy",yale.getGeneratedBy());
					}else{
						row.addProperty("generatedBy","");
					}
					//genTime
					if(yale.getGeneratedDateTime()!=null){
						row.addProperty("generatedDate",sdft.format(yale.getGeneratedDateTime()));
					}else{
						row.addProperty("generatedDate","");
					}
					
					array.add(row);
				}
				response.setContentType("text/html");
				response.getWriter().print("{\"yaleBrownScale\":"+array.toString()+"}");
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
		/**
		 * @author Spandana
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return message
		 */
		public ActionForward saveCognitiveFab(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			log.info("---: saveCognitiveFab method :---");
				try{
					String message			    = "failure";
					String patientId 		    = "";
					String episodeId 		    = "";
					Integer cognitiveId		= null;
					SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
					PatientDetailsTbl pat 		= null;
					EpisodeDetailsTbl episode 	= null;
					cognitiveId = dao.getCognitiveFab(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(cognitiveId!=null && cognitiveId!=0){
						//Update scenerio
						//System.out.println("****************Update scenario*********");
						CognitiveFabAtBedsideTbl fab = (CognitiveFabAtBedsideTbl) form;
						if(request.getParameter("cognitiveId")!=null && !request.getParameter("cognitiveId").equals("")){
							fab.setCognitiveId(Integer.parseInt(request.getParameter("cognitiveId")));
						}else{
							fab.setCognitiveId(cognitiveId);
						}
						if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
							patientId = request.getParameter("patientId");
							pat = new PatientDetailsTbl();
							pat.setPatientId(patientId);
						}
						fab.setPatientDetailsTbl(pat);
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episodeId = request.getParameter("episodeId");
							episode = new EpisodeDetailsTbl();
							episode.setEpisodeId(episodeId);
						}
						fab.setEpisodeDetailsTbl(episode);
						if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
							fab.setSignOff("1");
						}else{
							fab.setSignOff("0");
						}
						
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						fab.setGeneratedBy(genBy);
						fab.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
						boolean updateFlag = util.update(fab);
						if(updateFlag){
							message= "Note Recorded Successfully..";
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
						//System.out.println("****************saving scenario*********");
						CognitiveFabAtBedsideTbl fab = (CognitiveFabAtBedsideTbl) form;
						if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
							patientId = request.getParameter("patientId");
							pat = new PatientDetailsTbl();
							pat.setPatientId(patientId);
						}
						fab.setPatientDetailsTbl(pat);
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episodeId = request.getParameter("episodeId");
							episode = new EpisodeDetailsTbl();
							episode.setEpisodeId(episodeId);
						}
						fab.setEpisodeDetailsTbl(episode);
						
						if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
							fab.setSignOff("1");
						}else{
							fab.setSignOff("0");
						}
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						fab.setGeneratedBy(genBy);
						fab.setGeneratedDateTime(new Date(System.currentTimeMillis()));
						boolean saveFlag = false;
						synchronized (this) {
							cognitiveId = dao.getCognitiveFab(request.getParameter("patientId"),request.getParameter("episodeId"));
							
							if(cognitiveId!=null && cognitiveId>0){
								message = " Note saved already by another person";
							}else{
								saveFlag = util.save(fab);
								if(saveFlag){
									message ="Note Recorded successfully";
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
			
	public ActionForward getCognitiveFab(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getCognitiveFab Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer cognitiveId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			CognitiveFabAtBedsideTbl  fab = (CognitiveFabAtBedsideTbl)util.getObjectWithTwoConditions("CognitiveFabAtBedsideTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(fab!=null){
				row = new JsonObject();
				//PatientId
				if(fab.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",fab.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(fab.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",fab.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}

				if(fab.getCognitiveId()!= 0){
					row.addProperty("cognitiveId",fab.getCognitiveId());
				}else{
					row.addProperty("cognitiveId","");
				}

				if(fab.getSimilaritiesScore()!=null && !fab.getSimilaritiesScore().equals("")){
					row.addProperty("similaritiesTask",fab.getSimilaritiesScore());
				}else{
					row.addProperty("similaritiesTask","");
				}
					
				if(fab.getLexicalFluency()!=null && !fab.getLexicalFluency().equals("") ){
					row.addProperty("lexicalTask",fab.getLexicalFluency());
				}else{
					row.addProperty("lexicalTask","");
				}
	
				if(fab.getMotorSeries()!=null && !fab.getMotorSeries().equals("")){
					row.addProperty("motorSeriesTask",fab.getMotorSeries());
				}else{
					row.addProperty("motorSeriesTask","");
				}
	
				if(fab.getConflictingInstructions()!=null && !fab.getConflictingInstructions().equals("")){
					row.addProperty("conflictingTask",fab.getConflictingInstructions());
				}else{
					row.addProperty("conflictingTask","");
				}
		
				if(fab.getGoNoGo()!=null && !fab.getGoNoGo().equals("")){
					row.addProperty("goNoGoTask",fab.getGoNoGo());
				}else{
					row.addProperty("goNoGoTask","");
				}
				
				if(fab.getPrehensionBehaviour()!=null && !fab.getPrehensionBehaviour().equals("")){
					row.addProperty("prehensionTask",fab.getPrehensionBehaviour());
				}else{
					row.addProperty("prehensionTask","");
				}
			
				//Total
				if(fab.getTotalScore()!=null && !fab.getTotalScore().equals("")){
					row.addProperty("totalScore",fab.getTotalScore());
				}else{
					row.addProperty("totalScore","");
				}
				//SignOff
				if(fab.getSignOff()!=null){
					row.addProperty("signOff",fab.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(fab.getGeneratedBy()!=null && !fab.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",fab.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(fab.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(fab.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"cognitiveFabScale\":"+array.toString()+"}");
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
	public ActionForward saveSimpsonAngus(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveSimpsonAngus method :---");
			try{
				String message			    = "failure";
				String patientId 		    = "";
				String episodeId 		    = "";
				Integer simpsonId		= null;
				SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
				PatientDetailsTbl pat 		= null;
				EpisodeDetailsTbl episode 	= null;
				simpsonId = dao.getsimpsonAngus(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(simpsonId!=null && simpsonId!=0){
					//Update scenerio
					//System.out.println("****************Update scenario*********");
					SimpsonAngusExtraPyramidalTbl angus = (SimpsonAngusExtraPyramidalTbl) form;
					if(request.getParameter("simpsonId")!=null && !request.getParameter("simpsonId").equals("")){
						angus.setSimpsonId(Integer.parseInt(request.getParameter("simpsonId")));
					}else{
						angus.setSimpsonId(simpsonId);
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					angus.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					angus.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						angus.setSignOff("1");
					}else{
						angus.setSignOff("0");
					}
					
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					angus.setGeneratedBy(genBy);
					angus.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
					boolean updateFlag = util.update(angus);
					if(updateFlag){
						message= "Simpson Angus Note Recorded Successfully..";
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
					//System.out.println("****************saving scenario*********");
					SimpsonAngusExtraPyramidalTbl angus = (SimpsonAngusExtraPyramidalTbl) form;
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					angus.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					angus.setEpisodeDetailsTbl(episode);
					
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						angus.setSignOff("1");
					}else{
						angus.setSignOff("0");
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					angus.setGeneratedBy(genBy);
					angus.setGeneratedDateTime(new Date(System.currentTimeMillis()));
					boolean saveFlag = false;
					synchronized (this) {
						simpsonId = dao.getsimpsonAngus(request.getParameter("patientId"),request.getParameter("episodeId"));
						
						if(simpsonId!=null && simpsonId>0){
							message = "Simpson Angus Note  saved already by another person";
						}else{
							saveFlag = util.save(angus);
							if(saveFlag){
								message = "Simpson Angus Note Recorded successfully";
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
		
	public ActionForward getSimpsonAngus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: getSimpsonAngus Method :-----");
			try {
				String episodeId 		= request.getParameter("episodeId");
				String patientId 		= request.getParameter("patientId");
				Integer simpsonId     = null;
				SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
				JsonArray array 		= 	new JsonArray();
				SimpsonAngusExtraPyramidalTbl  angus = (SimpsonAngusExtraPyramidalTbl)util.getObjectWithTwoConditions("SimpsonAngusExtraPyramidalTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
				JsonObject row = null;
				if(angus!=null){
					row = new JsonObject();
					//PatientId
					if(angus.getPatientDetailsTbl()!=null){
						row.addProperty("patientId",angus.getPatientDetailsTbl().getPatientId());
					}else{
						row.addProperty("patientId","");
					}
					//EpisodeId
					if(angus.getEpisodeDetailsTbl()!=null){
						row.addProperty("episodeId",angus.getEpisodeDetailsTbl().getEpisodeId());
					}else{
						row.addProperty("episodeId","");
					}
				
					if(angus.getSimpsonId()!= 0){
						row.addProperty("simpsonId",angus.getSimpsonId());
					}else{
						row.addProperty("simpsonId","");
					}
					
					if(angus.getGaitScore()!=null && !angus.getGaitScore().equals("")){
						row.addProperty("gaitTask",angus.getGaitScore());
					}else{
						row.addProperty("gaitTask","");
					}
						
					if(angus.getArmDropping()!=null && !angus.getArmDropping().equals("") ){
						row.addProperty("armDroppingTask",angus.getArmDropping());
					}else{
						row.addProperty("armDroppingTask","");
					}
			
					if(angus.getShoulderShaking()!=null && !angus.getShoulderShaking().equals("")){
						row.addProperty("shoulderShakingTask",angus.getShoulderShaking());
					}else{
						row.addProperty("shoulderShakingTask","");
					}
				
					if(angus.getElbowRigidity()!=null && !angus.getElbowRigidity().equals("")){
						row.addProperty("elbowTask",angus.getElbowRigidity());
					}else{
						row.addProperty("elbowTask","");
					}
				
					if(angus.getWristFixation()!=null && !angus.getWristFixation().equals("")){
						row.addProperty("wristFixationTask",angus.getWristFixation());
					}else{
						row.addProperty("wristFixationTask","");
					}
					
					if(angus.getLegPendulous()!=null && !angus.getLegPendulous().equals("")){
						row.addProperty("legPendulousTask",angus.getLegPendulous());
					}else{
						row.addProperty("legPendulousTask","");
					}
				
					if(angus.getHeadDropping()!=null && !angus.getHeadDropping().equals("")){
						row.addProperty("headDroppingTask",angus.getHeadDropping());
					}else{
						row.addProperty("headDroppingTask","");
					}
					
					if(angus.getGlabellaTap()!=null && !angus.getGlabellaTap().equals("") ){
						row.addProperty("glabellaTapTask",angus.getGlabellaTap());
					}else{
						row.addProperty("glabellaTapTask","");
					}
					if(angus.getTremorScore()!=null && !angus.getTremorScore().equals("") ){
						row.addProperty("tremorTask",angus.getTremorScore());
					}else{
						row.addProperty("tremorTask","");
					}
					
					if(angus.getSalivationScore()!=null && !angus.getSalivationScore().equals("") ){
						row.addProperty("salivationTask",angus.getSalivationScore());
					}else{
						row.addProperty("salivationTask","");
					}
					//Total
					if(angus.getTotalScore()!=null && !angus.getTotalScore().equals("")){
						row.addProperty("totalScore",angus.getTotalScore());
					}else{
						row.addProperty("totalScore","");
					}
					//SignOff
					if(angus.getSignOff()!=null){
						row.addProperty("signOff",angus.getSignOff());
					}else{
						row.addProperty("signOff","");
					}
					//genDate
					if(angus.getGeneratedBy()!=null && !angus.getGeneratedBy().equals("")){
						row.addProperty("generatedBy",angus.getGeneratedBy());
					}else{
						row.addProperty("generatedBy","");
					}
					//genTime
					if(angus.getGeneratedDateTime()!=null){
						row.addProperty("generatedDate",sdft.format(angus.getGeneratedDateTime()));
					}else{
						row.addProperty("generatedDate","");
					}
					
					array.add(row);
				}
				response.setContentType("text/html");
				response.getWriter().print("{\"simpsonAngusScale\":"+array.toString()+"}");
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
	public ActionForward saveBehavioralApp(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveBehavioralApp :---");
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer behavioralId		= null;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			behavioralId = dao.getBehavioralApp(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(behavioralId!=null && behavioralId!=0){
				//Update scenerio
				//System.out.println("****************Update scenario*********");
				BehavioralApproachSystemTbl app = (BehavioralApproachSystemTbl) form;
				if(request.getParameter("behavioralId")!=null && !request.getParameter("behavioralId").equals("")){
					app.setBehavioralId(Integer.parseInt(request.getParameter("behavioralId")));
				}else{
					app.setBehavioralId(behavioralId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				app.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				app.setEpisodeDetailsTbl(episode);
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					app.setSignOff("1");
				}else{
					app.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				app.setGeneratedBy(genBy);
				app.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(app);
				if(updateFlag){
					message= "Behavioral Approach Note Recorded Successfully..";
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
				//System.out.println("****************saving scenario*********");
				BehavioralApproachSystemTbl app = (BehavioralApproachSystemTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				app.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				app.setEpisodeDetailsTbl(episode);
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					app.setSignOff("1");
				}else{
					app.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				app.setGeneratedBy(genBy);
				app.setGeneratedDateTime(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					behavioralId = dao.getBehavioralApp(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(behavioralId!=null && behavioralId>0){
						message = "Behavioral Approach Note saved already by another person";
					}else{
						saveFlag = util.save(app);
						if(saveFlag){
							message = "Behavioral Approach Recorded successfully";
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
	public ActionForward getBehavioralApp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getBehavioralApp Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer behavioralId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			BehavioralApproachSystemTbl  app = (BehavioralApproachSystemTbl)util.getObjectWithTwoConditions("BehavioralApproachSystemTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			//BriefPyschiarticTbl  app = (BriefPyschiarticTbl)util.getObjectWithTwoConditions("BriefPyschiarticTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(app!=null){
				row = new JsonObject();
				//PatientId
				if(app.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",app.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(app.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",app.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				//behavioralId
				if(app.getBehavioralId() != 0){
					row.addProperty("behavioralId",app.getBehavioralId());
				}else{
					row.addProperty("behavioralId","");
				}
				if(app.getFamilyImp()!=null && !app.getFamilyImp().equals("")){
					row.addProperty("familyTask",app.getFamilyImp());
				}else{
					row.addProperty("familyTask","");
				}
				if(app.getExperienceFear()!=null && !app.getExperienceFear().equals("") ){
					row.addProperty("experienceTask",app.getExperienceFear());
				}else{
					row.addProperty("experienceTask","");
				}
				if(app.getGetThings()!=null && !app.getGetThings().equals("")){
					row.addProperty("getThingsTask",app.getGetThings());
				}else{
					row.addProperty("getThingsTask","");
				}
				if(app.getDoingWell()!=null && !app.getDoingWell().equals("")){
					row.addProperty("doingWellTask",app.getDoingWell());
				}else{
					row.addProperty("doingWellTask","");
				}
				if(app.getSomethingNew()!=null && !app.getSomethingNew().equals("")){
					row.addProperty("somethingNewTask",app.getSomethingNew());
				}else{
					row.addProperty("somethingNewTask","");
				}
				if(app.getDressImportant()!=null && !app.getDressImportant().equals("")){
					row.addProperty("dressImportantTask",app.getDressImportant());
				}else{
					row.addProperty("dressImportantTask","");
				}
				if(app.getExictedEnergized()!=null && !app.getExictedEnergized().equals("")){
					row.addProperty("exictedTask",app.getExictedEnergized());
				}else{
					row.addProperty("exictedTask","");
				}
				if(app.getCriticismScore()!=null && !app.getCriticismScore().equals("") ){
					row.addProperty("criticismTask",app.getCriticismScore());
				}else{
					row.addProperty("criticismTask","");
				}
				if(app.getAllOut()!=null && !app.getAllOut().equals("") ){
					row.addProperty("allOutTask",app.getAllOut());
				}else{
					row.addProperty("allOutTask","");
				}
				if(app.getOtherReason()!=null && !app.getOtherReason().equals("") ){
					row.addProperty("otherReasonTask",app.getOtherReason());
				}else{
					row.addProperty("otherReasonTask","");
				}
				if(app.getGetHaircut()!=null && !app.getGetHaircut().equals("")){
					row.addProperty("getHaircutTask",app.getGetHaircut());
				}else{
					row.addProperty("getHaircutTask","");
				}
				if(app.getRightWay()!=null && !app.getRightWay().equals("")){
					row.addProperty("rightWayTask",app.getRightWay());
				}else{
					row.addProperty("rightWayTask","");
				}
				if(app.getPrettyWorried()!=null && !app.getPrettyWorried().equals("")){
					row.addProperty("prettyWorriedTask",app.getPrettyWorried());
				}else{
					row.addProperty("prettyWorriedTask","");
				}
				if(app.getOpportunityScore()!=null && !app.getOpportunityScore().equals("")){
					row.addProperty("opportunityTask",app.getOpportunityScore());
				}else{
					row.addProperty("opportunityTask","");
				}
				if(app.getSpurmoment()!=null && !app.getSpurmoment().equals("")){
					row.addProperty("spurmomentTask",app.getSpurmoment());
				}else{
					row.addProperty("spurmomentTask","");
				}
				if(app.getWorkedUp()!=null && !app.getWorkedUp().equals("")){
					row.addProperty("workedUpTask",app.getWorkedUp());
				}else{
					row.addProperty("workedUpTask","");
				}
				if(app.getWonderPeople()!=null && !app.getWonderPeople().equals("")){
					row.addProperty("wonderPeopleTask",app.getWonderPeople());
				}else{
					row.addProperty("wonderPeopleTask","");
				}
				if(app.getGoodThings()!=null && !app.getGoodThings().equals("")){
					row.addProperty("goodThingsTask",app.getGoodThings());
				}else{
					row.addProperty("goodThingsTask","");
				}
				if(app.getPoorlyImportant()!=null && !app.getPoorlyImportant().equals("")){
					row.addProperty("poorlyTask",app.getPoorlyImportant());
				}else{
					row.addProperty("poorlyTask","");
				}
				if(app.getNewSensations()!=null && !app.getNewSensations().equals("")){
					row.addProperty("newSensationsTask",app.getNewSensations());
				}else{
					row.addProperty("newSensationsTask","");
				}
				if(app.getNoHoldsBarred()!=null && !app.getNoHoldsBarred().equals("")){
					row.addProperty("noHoldsBarredTask",app.getNoHoldsBarred());
				}else{
					row.addProperty("noHoldsBarredTask","");
				}
				if(app.getFearsCompared()!=null && !app.getFearsCompared().equals("")){
					row.addProperty("fearsComparedTask",app.getFearsCompared());
				}else{
					row.addProperty("fearsComparedTask","");
				}
				if(app.getWinContest()!=null && !app.getWinContest().equals("")){
					row.addProperty("winContestTask",app.getWinContest());
				}else{
					row.addProperty("winContestTask","");
				}
				if(app.getMakingMistakes()!=null && !app.getMakingMistakes().equals("")){
					row.addProperty("makingTask",app.getMakingMistakes());
				}else{
					row.addProperty("makingTask","");
				}
				//total
				if(app.getTotalScore()!=null && !app.getTotalScore().equals("")){
					row.addProperty("totalScore",app.getTotalScore());
				}else{
					row.addProperty("totalScore","");
				}
				//SignOff
				if(app.getSignOff()!=null){
					row.addProperty("signOff",app.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(app.getGeneratedBy()!=null && !app.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",app.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(app.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(app.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				if(app.getGeneratedBy()!= null){
					row.addProperty("generatedBy",app.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//generated date
				if(app.getGeneratedDateTime()!= null){
					row.addProperty("generatedDate",sdft.format(app.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"behavoralApproach\":"+array.toString()+"}");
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
	public ActionForward saveAbnormalMovement(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveAbnormalMovement :---");
		try{
			String message			    = "failure";
			String patientId 		    = "";
			String episodeId 		    = "";
			Integer abnormalId		=   null;
			String currentProblems      ="";
			String denturesScore		= "";
			String edentiaScore		= "";
			String movementsDisappear		= null;
			SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
			PatientDetailsTbl pat 		= null;
			EpisodeDetailsTbl episode 	= null;
			abnormalId = dao.getAbnormalMovement(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			if(abnormalId!=null && abnormalId!=0){
				//Update scenerio
				//System.out.println("****************Update scenario*********");
				AbnormalInvoluntaryMovementTbl normal = (AbnormalInvoluntaryMovementTbl) form;
				if(request.getParameter("abnormalId")!=null && !request.getParameter("abnormalId").equals("")){
					normal.setAbnormalId(Integer.parseInt(request.getParameter("abnormalId")));
				}else{
					normal.setAbnormalId(abnormalId);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				normal.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				normal.setEpisodeDetailsTbl(episode);
				
				if(request.getParameter("currentProblems")!=null && !request.getParameter("currentProblems").equals("")){
					currentProblems= request.getParameter("currentProblems");
				}
				if(request.getParameter("denturesScore")!=null && !request.getParameter("denturesScore").equals("")){
					denturesScore = request.getParameter("denturesScore");
				}
				if(request.getParameter("edentiaScore")!=null && !request.getParameter("edentiaScore").equals("")){
					edentiaScore = request.getParameter("edentiaScore");
				}
				if(request.getParameter("movementsDisappear")!=null && !request.getParameter("movementsDisappear").equals("")){
					movementsDisappear = request.getParameter("movementsDisappear");
				}
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					normal.setSignOff("1");
				}else{
					normal.setSignOff("0");
				}
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				normal.setGeneratedBy(genBy);
				normal.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
				boolean updateFlag = util.update(normal);
				if(updateFlag){
					message= " Abnormal Involuntary Recorded Successfully..";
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
				//System.out.println("****************saving scenario*********");
				AbnormalInvoluntaryMovementTbl normal = (AbnormalInvoluntaryMovementTbl) form;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				normal.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				normal.setEpisodeDetailsTbl(episode);
				
				
				if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
					normal.setSignOff("1");
				}else{
					normal.setSignOff("0");
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				normal.setGeneratedBy(genBy);
				normal.setGeneratedDateTime(new Date(System.currentTimeMillis()));
				boolean saveFlag = false;
				synchronized (this) {
					abnormalId = dao.getAbnormalMovement(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(abnormalId!=null && abnormalId>0){
						message = " Abnormal InvoluntaryNote saved already by another person";
					}else{
						saveFlag = util.save(normal);
						if(saveFlag){
							message = "Abnormal Involuntary Note Recorded successfully";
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
	
	public ActionForward getAbnormalMovement(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getAbnormalMovement Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer abnormalId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			AbnormalInvoluntaryMovementTbl  normal = (AbnormalInvoluntaryMovementTbl)util.getObjectWithTwoConditions("AbnormalInvoluntaryMovementTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(normal!=null){
				row = new JsonObject();
				//PatientId
				if(normal.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",normal.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(normal.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",normal.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}
				if(normal.getAbnormalId() != 0){
					row.addProperty("abnormalId",normal.getAbnormalId());
				}else{
					row.addProperty("abnormalId","");
				}
				if(normal.getFaceExpression()!=null && !normal.getFaceExpression().equals("")){
					row.addProperty("faceExpressionTask",normal.getFaceExpression());
				}else{
					row.addProperty("faceExpressionTask","");
				}
				if(normal.getArmPerioalArea()!=null && !normal.getArmPerioalArea().equals("") ){
					row.addProperty("armPerioalTask",normal.getArmPerioalArea());
				}else{
					row.addProperty("armPerioalTask","");
				}
				if(normal.getJawScore()!=null && !normal.getJawScore().equals("")){
					row.addProperty("jawTask",normal.getJawScore());
				}else{
					row.addProperty("jawTask","");
				}
				if(normal.getTongueScore()!=null && !normal.getTongueScore().equals("")){
					row.addProperty("tongueTask",normal.getTongueScore());
				}else{
					row.addProperty("tongueTask","");
				}
				if(normal.getUpperScore()!=null && !normal.getUpperScore().equals("")){
					row.addProperty("upperTask",normal.getUpperScore());
				}else{
					row.addProperty("upperTask","");
				}
				if(normal.getLowerScore()!=null && !normal.getLowerScore().equals("")){
					row.addProperty("lowerTask",normal.getLowerScore());
				}else{
					row.addProperty("lowerTask","");
				}
				if(normal.getNeckShoulders()!=null && !normal.getNeckShoulders().equals("")){
					row.addProperty("neckShouldersTask",normal.getNeckShoulders());
				}else{
					row.addProperty("neckShouldersTask","");
				}
				if(normal.getAbnormalMovements()!=null && !normal.getAbnormalMovements().equals("") ){
					row.addProperty("abnormalTask",normal.getAbnormalMovements());
				}else{
					row.addProperty("abnormalTask","");
				}
				if(normal.getIncapacitationScore()!=null && !normal.getIncapacitationScore().equals("") ){
					row.addProperty("incapacitationTask",normal.getIncapacitationScore());
				}else{
					row.addProperty("incapacitationTask","");
				}
				if(normal.getPatientAwareness()!=null && !normal.getPatientAwareness().equals("") ){
					row.addProperty("patientTask",normal.getPatientAwareness());
				}else{
					row.addProperty("patientTask","");
				}
				if(normal.getCurrentProblems()!=null && !normal.getCurrentProblems().equals("")){
					row.addProperty("currentTask",normal.getCurrentProblems());
				}else{
					row.addProperty("currentTask","");
				}
				if(normal.getDenturesScore()!=null && !normal.getDenturesScore().equals("") ){
					row.addProperty("denturesTask",normal.getDenturesScore());
				}else{
					row.addProperty("denturesTask","");
				}
				if(normal.getEdentiaScore()!=null && !normal.getEdentiaScore().equals("") ){
					row.addProperty("edentiaTask",normal.getEdentiaScore());
				}else{
					row.addProperty("edentiaTask","");
				}
				if(normal.getMovementsDisappear()!=null && !normal.getMovementsDisappear().equals("")){
					row.addProperty("movementsTask",normal.getMovementsDisappear());
				}else{
					row.addProperty("movementsTask","");
				}
				if(normal.getTotalScore()!=null && !normal.getTotalScore().equals("")){
					row.addProperty("totalScore",normal.getTotalScore());
				}else{
					row.addProperty("totalScore","");
				}
				//SignOff
				if(normal.getSignOff()!=null){
					row.addProperty("signOff",normal.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(normal.getGeneratedBy()!=null && !normal.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",normal.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(normal.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(normal.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"abnormalMovementScale\":"+array.toString()+"}");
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
	public ActionForward saveMontrealCognitive(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: saveMontrealCognitive method :---");
			try{
				String message			    = "failure";
				String patientId 		    = "";
				String episodeId 		    = "";
				Integer montrealId		= null;
				SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
				PatientDetailsTbl pat 		= null;
				EpisodeDetailsTbl episode 	= null;
				montrealId = dao.getMontrealCognitive(request.getParameter("patientId"),request.getParameter("episodeId"));
				
				if(montrealId!=null && montrealId!=0){
					//Update scenerio
					//System.out.println("****************Update scenario*********");
					MontrealCognitiveAssessmentTbl montreal = (MontrealCognitiveAssessmentTbl) form;
					if(request.getParameter("montrealId")!=null && !request.getParameter("montrealId").equals("")){
						montreal.setMontrealId(Integer.parseInt(request.getParameter("montrealId")));
					}else{
						montreal.setMontrealId(montrealId);
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					montreal.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					montreal.setEpisodeDetailsTbl(episode);
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						montreal.setSignOff("1");
					}else{
						montreal.setSignOff("0");
					}
					
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					montreal.setGeneratedBy(genBy);
					montreal.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
					boolean updateFlag = util.update(montreal);
					if(updateFlag){
						message= "mantomery montreal DepressionNote Recorded Successfully..";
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
					//System.out.println("****************saving scenario*********");
					MontrealCognitiveAssessmentTbl mont = (MontrealCognitiveAssessmentTbl) form;
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId = request.getParameter("patientId");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					mont.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId = request.getParameter("episodeId");
						episode = new EpisodeDetailsTbl();
						episode.setEpisodeId(episodeId);
					}
					mont.setEpisodeDetailsTbl(episode);
					
					if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
						mont.setSignOff("1");
					}else{
						mont.setSignOff("0");
					}
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					mont.setGeneratedBy(genBy);
					mont.setGeneratedDateTime(new Date(System.currentTimeMillis()));
					boolean saveFlag = false;
					synchronized (this) {
						montrealId = dao.getMontrealCognitive(request.getParameter("patientId"),request.getParameter("episodeId"));
						
						if(montrealId!=null && montrealId>0){
							message = " Montreal Cognitive Assessment Note saved already by another person";
						}else{
							saveFlag = util.save(mont);
							if(saveFlag){
								message = "Montreal Cognitive Assessment Note Recorded successfully";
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
		/**
		 * @author Spandana
		 * @param mapping
		 * @param form
		 * @param request
		 * @param response
		 * @return Message
		 */
		public ActionForward getMontrealCognitive(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: getmantgomeryAsberg Method :-----");
			try {
				String episodeId 		= request.getParameter("episodeId");
				String patientId 		= request.getParameter("patientId");
				Integer montrealId     = null;
				SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
				JsonArray array 		= 	new JsonArray();
				MontrealCognitiveAssessmentTbl  mont = (MontrealCognitiveAssessmentTbl)util.getObjectWithTwoConditions("MontrealCognitiveAssessmentTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
				JsonObject row = null;
				if(mont!=null){
					row = new JsonObject();
					//PatientId
					if(mont.getPatientDetailsTbl()!=null){
						row.addProperty("patientId",mont.getPatientDetailsTbl().getPatientId());
					}else{
						row.addProperty("patientId","");
					}
					//EpisodeId
					if(mont.getEpisodeDetailsTbl()!=null){
						row.addProperty("episodeId",mont.getEpisodeDetailsTbl().getEpisodeId());
					}else{
						row.addProperty("episodeId","");
					}
					if(mont.getMontrealId()!= 0){
						row.addProperty("montrealId",mont.getMontrealId());
					}else{
						row.addProperty("montrealId","");
					}
					if(mont.getVisuospatialScore()!=null && !mont.getVisuospatialScore().equals("")){
						row.addProperty("visuospatialTask",mont.getVisuospatialScore());
					}else{
						row.addProperty("visuospatialTask","");
					}	
					if(mont.getNamingScore()!=null && !mont.getNamingScore().equals("") ){
						row.addProperty("namingTask",mont.getNamingScore());
					}else{
						row.addProperty("namingTask","");
					}
					if(mont.getDigitList()!=null && !mont.getDigitList().equals("")){
						row.addProperty("digitListTask",mont.getDigitList());
					}else{
						row.addProperty("digitListTask","");
					}
					if(mont.getLettersList()!=null && !mont.getLettersList().equals("")){
						row.addProperty("lettersListTask",mont.getLettersList());
					}else{
						row.addProperty("lettersListTask","");
					}
					if(mont.getSubtractionScore()!=null && !mont.getSubtractionScore().equals("")){
						row.addProperty("subtractionTask",mont.getSubtractionScore());
					}else{
						row.addProperty("subtractionTask","");
					}
					if(mont.getHelpToday()!=null && !mont.getHelpToday().equals("")){
						row.addProperty("helpTodayTask",mont.getHelpToday());
					}else{
						row.addProperty("helpTodayTask","");
					}
					if(mont.getMaximumNumbers()!=null && !mont.getMaximumNumbers().equals("")){
						row.addProperty("numbersTask",mont.getMaximumNumbers());
					}else{
						row.addProperty("numbersTask","");
					}
					if(mont.getAbstractionScore()!=null && !mont.getAbstractionScore().equals("") ){
						row.addProperty("abstractionTask",mont.getAbstractionScore());
					}else{
						row.addProperty("abstractionTask","");
					}
					if(mont.getDelayedRecall()!=null && !mont.getDelayedRecall().equals("") ){
						row.addProperty("delayedRecallTask",mont.getDelayedRecall());
					}else{
						row.addProperty("delayedRecallTask","");
					}
					if(mont.getOrientationScore()!=null && !mont.getOrientationScore().equals("") ){
						row.addProperty("orientationTask",mont.getOrientationScore());
					}else{
						row.addProperty("orientationTask","");
					}
					//Total
					if(mont.getTotalScore()!=null && !mont.getTotalScore().equals("")){
						row.addProperty("totalScore",mont.getTotalScore());
					}else{
						row.addProperty("totalScore","");
					}
					//SignOff
					if(mont.getSignOff()!=null){
						row.addProperty("signOff",mont.getSignOff());
					}else{
						row.addProperty("signOff","");
					}
					//genDate
					if(mont.getGeneratedBy()!=null && !mont.getGeneratedBy().equals("")){
						row.addProperty("generatedBy",mont.getGeneratedBy());
					}else{
						row.addProperty("generatedBy","");
					}
					//genTime
					if(mont.getGeneratedDateTime()!=null){
						row.addProperty("generatedDate",sdft.format(mont.getGeneratedDateTime()));
					}else{
						row.addProperty("generatedDate","");
					}
					
					array.add(row);
				}
				response.setContentType("text/html");
				response.getWriter().print("{\"montralCognitiveScale\":"+array.toString()+"}");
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
		public ActionForward saveInternational(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			log.info("---: saveInternational method :---");
				try{
					String message			    = "failure";
					String patientId 		    = "";
					String episodeId 		    = "";
					Integer demantiaId		= null;
					SimpleDateFormat sdf 		= new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat time 		= new SimpleDateFormat("HH:mm");
					PatientDetailsTbl pat 		= null;
					EpisodeDetailsTbl episode 	= null;
					demantiaId = dao.getInternational(request.getParameter("patientId"),request.getParameter("episodeId"));
					
					if(demantiaId!=null && demantiaId!=0){
						//Update scenerio
						//System.out.println("****************Update scenario*********");
						InternationalHivDementiaTbl hiv = (InternationalHivDementiaTbl) form;
						if(request.getParameter("demantiaId")!=null && !request.getParameter("demantiaId").equals("")){
							hiv.setDemantiaId(Integer.parseInt(request.getParameter("demantiaId")));
						}else{
							hiv.setDemantiaId(demantiaId);
						}
						if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
							patientId = request.getParameter("patientId");
							pat = new PatientDetailsTbl();
							pat.setPatientId(patientId);
						}
						hiv.setPatientDetailsTbl(pat);
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episodeId = request.getParameter("episodeId");
							episode = new EpisodeDetailsTbl();
							episode.setEpisodeId(episodeId);
						}
						hiv.setEpisodeDetailsTbl(episode);
						if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
							hiv.setSignOff("1");
						}else{
							hiv.setSignOff("0");
						}
						
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						hiv.setGeneratedBy(genBy);
						hiv.setGeneratedDateTime(new Date(System.currentTimeMillis()));			
						boolean updateFlag = util.update(hiv);
						if(updateFlag){
							message= "Note Recorded Successfully..";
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
						//System.out.println("****************saving scenario*********");
						InternationalHivDementiaTbl hiv = (InternationalHivDementiaTbl) form;
						if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
							patientId = request.getParameter("patientId");
							pat = new PatientDetailsTbl();
							pat.setPatientId(patientId);
						}
						hiv.setPatientDetailsTbl(pat);
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episodeId = request.getParameter("episodeId");
							episode = new EpisodeDetailsTbl();
							episode.setEpisodeId(episodeId);
						}
						hiv.setEpisodeDetailsTbl(episode);
						
						if(request.getParameter("signOff")!=null && !request.getParameter("signOff").equals("") && request.getParameter("signOff").equals("yes") ){
							hiv.setSignOff("1");
						}else{
							hiv.setSignOff("0");
						}
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null){
							genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						hiv.setGeneratedBy(genBy);
						hiv.setGeneratedDateTime(new Date(System.currentTimeMillis()));
						boolean saveFlag = false;
						synchronized (this) {
							demantiaId = dao.getInternational(request.getParameter("patientId"),request.getParameter("episodeId"));
							
							if(demantiaId!=null && demantiaId>0){
								message = " Note saved already by another person";
							}else{
								saveFlag = util.save(hiv);
								if(saveFlag){
									message ="Note Recorded successfully";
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
			
	public ActionForward getInternational(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getInternational Method :-----");
		try {
			String episodeId 		= request.getParameter("episodeId");
			String patientId 		= request.getParameter("patientId");
			Integer demantiaId     = null;
			SimpleDateFormat sdf 	= new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft	= new SimpleDateFormat("dd/MM/yyyy HH:mm");
			JsonArray array 		= 	new JsonArray();
			InternationalHivDementiaTbl  hiv = (InternationalHivDementiaTbl)util.getObjectWithTwoConditions("InternationalHivDementiaTbl", "episodeDetailsTbl.episodeId", episodeId,"patientDetailsTbl.patientId",patientId);
			JsonObject row = null;
			if(hiv!=null){
				row = new JsonObject();
				//PatientId
				if(hiv.getPatientDetailsTbl()!=null){
					row.addProperty("patientId",hiv.getPatientDetailsTbl().getPatientId());
				}else{
					row.addProperty("patientId","");
				}
				//EpisodeId
				if(hiv.getEpisodeDetailsTbl()!=null){
					row.addProperty("episodeId",hiv.getEpisodeDetailsTbl().getEpisodeId());
				}else{
					row.addProperty("episodeId","");
				}

				if(hiv.getDemantiaId()!= 0){
					row.addProperty("demantiaId",hiv.getDemantiaId());
				}else{
					row.addProperty("demantiaId","");
				}
				if(hiv.getMotorSpeed()!=null && !hiv.getMotorSpeed().equals("")){
					row.addProperty("motorSpeedTask",hiv.getMotorSpeed());
				}else{
					row.addProperty("motorSpeedTask","");
				}
	
				if(hiv.getPsychomotorSpeed()!=null && !hiv.getPsychomotorSpeed().equals("")){
					row.addProperty("psychomotorTask",hiv.getPsychomotorSpeed());
				}else{
					row.addProperty("psychomotorTask","");
				}
		
				if(hiv.getMemoryRecall()!=null && !hiv.getMemoryRecall().equals("")){
					row.addProperty("memoryRecallTask",hiv.getMemoryRecall());
				}else{
					row.addProperty("memoryRecallTask","");
				}
				//Total
				if(hiv.getTotalScore()!=null && !hiv.getTotalScore().equals("")){
					row.addProperty("totalScore",hiv.getTotalScore());
				}else{
					row.addProperty("totalScore","");
				}
				//SignOff
				if(hiv.getSignOff()!=null){
					row.addProperty("signOff",hiv.getSignOff());
				}else{
					row.addProperty("signOff","");
				}
				//genDate
				if(hiv.getGeneratedBy()!=null && !hiv.getGeneratedBy().equals("")){
					row.addProperty("generatedBy",hiv.getGeneratedBy());
				}else{
					row.addProperty("generatedBy","");
				}
				//genTime
				if(hiv.getGeneratedDateTime()!=null){
					row.addProperty("generatedDate",sdft.format(hiv.getGeneratedDateTime()));
				}else{
					row.addProperty("generatedDate","");
				}
				
				array.add(row);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"internationalScale\":"+array.toString()+"}");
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
}
