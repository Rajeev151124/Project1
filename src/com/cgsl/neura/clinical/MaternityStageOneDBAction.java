
package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.BirthRegistrationTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MaternityStagesSearchVO;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.Stage1AbdominalExaminationDetailsTbl;
import com.cgsl.neura.bean.Stage1FhrDetailsTbl;
import com.cgsl.neura.bean.Stage1HeaderTbl;
import com.cgsl.neura.bean.Stage1VaginalExaminationDetailsTbl;
import com.cgsl.neura.bean.Stage2FoetusDetailsTbl;
import com.cgsl.neura.bean.Stage2HeaderTbl;
import com.cgsl.neura.bean.Stage2MaternalDetailsTbl;
import com.cgsl.neura.bean.Stage3MaternalDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})

public class MaternityStageOneDBAction extends DispatchAction {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger	log	=	Logger.getLogger(MaternityStageOneDAO.class);
	MaternityStageOneDAO dao	=	new MaternityStageOneDAO();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			Stage1HeaderTbl bean	  =	   (Stage1HeaderTbl)form;
			PatientDetailsTbl patBean = 	new PatientDetailsTbl();
			String pid=request.getParameter("patientId");
			EpisodeDetailsTbl epiBean = new EpisodeDetailsTbl();
			String eId = request.getParameter("episodeid");
			if(pid!=null && !pid.equals("") && eId!=null && !eId.equals("")){
				patBean.setPatientId(pid);
				bean.setPatientDetailsTbl(patBean);
				epiBean.setEpisodeId(eId);
				bean.setEpisodeDetailsTbl(epiBean);
				bean=dao.fetchDetails(bean);
			}
			boolean patientstageCheck = false;
			if(bean!=null && bean.getEpisodeDetailsTbl()!=null){
				patientstageCheck	=	dao.checkPatientStageCompleted(bean);
				if(patientstageCheck){
					request.setAttribute("status","This Patient Stage1 Already Done");
				}else{
					request.setAttribute("stag1Bean",bean);	
					request.setAttribute("Banner","Stage1Banner");
					ArrayList bannerList = util.getBannerDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					javax.servlet.http.HttpSession sess = request.getSession(true);
					sess.setAttribute("BannerList",bannerList);
				}
			}else {
				request.setAttribute("status","There is No Episode for The Patient");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	
		

	//	  save data into database.
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{ 
				
		Stage1HeaderTbl 	bean		=	(Stage1HeaderTbl)form;	
		try{
			Stage1FhrDetailsTbl	sfhrBean	=	new Stage1FhrDetailsTbl();
			Stage1AbdominalExaminationDetailsTbl abdominalBean	=	new   Stage1AbdominalExaminationDetailsTbl();
			Stage1VaginalExaminationDetailsTbl  vaginalBean		=	new   Stage1VaginalExaminationDetailsTbl();
			PatientDetailsTbl 	patient 	=	new PatientDetailsTbl();
			EpisodeDetailsTbl episode		=	new EpisodeDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeid")!=null && !request.getParameter("episodeid").equals("")){
				episode.setEpisodeId(request.getParameter("episodeid"));
				bean.setEpisodeDetailsTbl(episode);
			}
			
			boolean patientstageCheck	=	dao.checkPatientStageCompleted(bean);
			if(patientstageCheck){
				request.setAttribute("status","This Patient Stage1 Already Done");
			}else {
				if(request.getParameter("timepicker1")!=null && !request.getParameter("timepicker1").equals("")){
					bean.setTime(request.getParameter("timepicker1"));
				}
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					bean.setDate(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("abdominal")!=null && "abdominal".equalsIgnoreCase(request.getParameter("abdominal"))){
					bean.setIsAbdExamination((byte)1);
				}else{
					bean.setIsAbdExamination((byte)0);
				}
				if(request.getParameter("vaginal")!=null && "vaginal".equalsIgnoreCase(request.getParameter("vaginal"))){
					bean.setIsVegExamination((byte)1);
				}else{
					bean.setIsVegExamination((byte)0);
				}
				if(request.getParameter("foetal")!=null && "foetal".equalsIgnoreCase(request.getParameter("foetal"))){
					bean.setIsFhr((byte)1);
				}else{
					bean.setIsFhr((byte)0);
				}
				HttpSession session			=	request.getSession(false);
				int year = Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedDate(date);
				bean.setGeneratedTime(cal.getTime());
				bean.setGeneratedBy(genBy);
				
				
				String id = util.getCurrentRunningNumber(1096,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && id!="") {
					bean.setStage1Id(id);
				}
				boolean saveflag = util.save(bean);	
				int abdtotRows		=	0;	
				int vaginaltotRows	=	0;	
				int fhrtotRows		=	0;	
				if(saveflag){
					util.updateCurrentRunningNumber(1096,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					request.setAttribute("status", "Maternity Stage-1 Done Successfully with ID : "+id);
					
					//Abdominal
					if(request.getParameter("abdominal")!=null && "abdominal".equalsIgnoreCase(request.getParameter("abdominal"))){
						//Table length details started for add row 
						if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
							abdtotRows	=	Integer.parseInt(request.getParameter("tablelength"));
						}
						
						for(int i=1;i<=abdtotRows;i++){
							abdominalBean	=	new Stage1AbdominalExaminationDetailsTbl();
							if(request.getParameter("ucnumber"+i)!=null && !request.getParameter("ucnumber"+i).equals("")){
								abdominalBean.setUterineContractionNumber(Integer.parseInt(request.getParameter("ucnumber"+i)));
							}
							if(request.getParameter("ucduration"+i)!=null && !request.getParameter("ucduration"+i).equals("")){
								abdominalBean.setUterineContractionDuration(Integer.parseInt(request.getParameter("ucduration"+i)));
							}
							if(request.getParameter("ucgrip"+i)!=null && !request.getParameter("ucgrip"+i).equals("")){
								abdominalBean.setUmbilicalLateralGrip(request.getParameter("ucgrip"+i));
							}
							if(request.getParameter("fpart"+i)!=null && request.getParameter("fpart"+i).equalsIgnoreCase("Yes")){
								abdominalBean.setFoetalPartPalpable((byte)1);
							}else{
								abdominalBean.setFoetalPartPalpable((byte)0);
							}
							if(request.getParameter("fmovement"+i)!=null && !request.getParameter("fmovement"+i).equals("")){
								abdominalBean.setFoetalMovement(request.getParameter("fmovement"+i));
							}
							if(request.getParameter("fgrip"+i)!=null && !request.getParameter("fgrip"+i).equals("")){
								abdominalBean.setFundalGrip(request.getParameter("fgrip"+i));
							}
							if(request.getParameter("head"+i)!=null && !request.getParameter("head"+i).equals("")){
								abdominalBean.setHead(request.getParameter("head"+i));
							}
							if(request.getParameter("attitude"+i)!=null && !request.getParameter("attitude"+i).equals("")){
								abdominalBean.setAttitude(request.getParameter("attitude"+i));
							}
							if(request.getParameter("engaged"+i)!=null && request.getParameter("engaged"+i).equalsIgnoreCase("Yes")){
								abdominalBean.setEngaged((byte)1);
							}else if(request.getParameter("engaged"+i)!=null && request.getParameter("engaged"+i).equalsIgnoreCase("No")){
								abdominalBean.setEngaged((byte)0);
							}else{
								abdominalBean.setEngaged(null);
							}
							abdominalBean.setStage1HeaderTbl(bean);
							 util.save(abdominalBean);
						}
					}
					//Vaginal
					
					if(request.getParameter("vaginal")!=null && "vaginal".equalsIgnoreCase(request.getParameter("vaginal"))){
						if(!request.getParameter("tablelength1").equals("")){
							vaginaltotRows	=	Integer.parseInt(request.getParameter("tablelength1"));
						}
						
						for(int i=1;i<=vaginaltotRows;i++){
							vaginalBean	=	new   Stage1VaginalExaminationDetailsTbl();
							if(request.getParameter("cervix"+i)!=null && !request.getParameter("cervix"+i).equals("")){
								vaginalBean.setDilationOfCervix(Integer.parseInt(request.getParameter("cervix"+i)));
							}
							if(request.getParameter("station"+i)!=null && !request.getParameter("station"+i).equals("")){
								vaginalBean.setHeadStation(Integer.parseInt(request.getParameter("station"+i)));
							}
							if(request.getParameter("degreeofcervix"+i)!=null && !request.getParameter("degreeofcervix"+i).equals("")){
								vaginalBean.setDegreeOfEffOfCervix(Integer.parseInt(request.getParameter("degreeofcervix"+i)));
							}
							if(request.getParameter("membranestatus"+i)!=null && !request.getParameter("membranestatus"+i).equals("")){
								vaginalBean.setStatusOfMembrance(request.getParameter("membranestatus"+i));
							}
							if(request.getParameter("colour"+i)!=null && !request.getParameter("colour"+i).equals("")){
								vaginalBean.setColourOfLiquor(request.getParameter("colour"+i));
							}
							if(request.getParameter("colour"+i)!=null && !request.getParameter("colour"+i).equals("")){
								vaginalBean.setColourOfLiquor(request.getParameter("colour"+i));
							}
							vaginalBean.setStage1HeaderTbl(bean);
							util.save(vaginalBean);
						}
					}
					//Foetal
					
					if(request.getParameter("foetal")!=null && "foetal".equalsIgnoreCase(request.getParameter("foetal"))){
						if(request.getParameter("tablelength2")!=null && !request.getParameter("tablelength2").equals("")){
							fhrtotRows	=	Integer.parseInt(request.getParameter("tablelength2"));
						}
						
						for(int i=1;i<=fhrtotRows;i++){
							sfhrBean	=	new Stage1FhrDetailsTbl();
							if(request.getParameter("fhr"+i)!=null && !request.getParameter("fhr"+i).equals("")){
								sfhrBean.setFhr(Integer.parseInt(request.getParameter("fhr"+i)));
							}
							if(request.getParameter("mould"+i)!=null && !request.getParameter("mould"+i).equals("")){
								sfhrBean.setDegreeOfMoulding(request.getParameter("mould"+i));
							}
							if(request.getParameter("caput"+i)!=null && request.getParameter("caput"+i).equalsIgnoreCase("Yes")){
								sfhrBean.setCaputFormation((byte)1);
							}else{
								sfhrBean.setCaputFormation((byte)0);
							}
							if(request.getParameter("distress"+i)!=null && request.getParameter("distress"+i).equalsIgnoreCase("Yes")){
								sfhrBean.setDistressEvidence((byte)1);
							}else{
								sfhrBean.setDistressEvidence((byte)0);
							}
							if(request.getParameter("foetalmovements"+i)!=null && request.getParameter("foetalmovements"+i).equalsIgnoreCase("Yes")){
								sfhrBean.setExcessiveFoetalMovements((byte)1);
							}else{
								sfhrBean.setExcessiveFoetalMovements((byte)0);
							}
							if(request.getParameter("meconium"+i)!=null && request.getParameter("meconium"+i).equalsIgnoreCase("Yes")){
								sfhrBean.setMeconiumStainedLiquor((byte)1);
							}else{
								sfhrBean.setMeconiumStainedLiquor((byte)0);
							}
							if(request.getParameter("foetalrate"+i)!=null && !request.getParameter("foetalrate"+i).equals("")){
								sfhrBean.setFoetalHeartRate(request.getParameter("foetalrate"+i));
							}
							if(request.getParameter("dry"+i)!=null && request.getParameter("dry"+i).equalsIgnoreCase("on")){
								sfhrBean.setDryTongue((byte)1);
							}else{
								sfhrBean.setDryTongue((byte)0);
							}
							if(request.getParameter("acetone"+i)!=null && request.getParameter("acetone"+i).equalsIgnoreCase("on")){
								sfhrBean.setAcetoneSmellInBreath((byte)1);
							}else{
								sfhrBean.setAcetoneSmellInBreath((byte)0);
							}
							if(request.getParameter("tachycardia"+i)!=null && request.getParameter("tachycardia"+i).equalsIgnoreCase("on")){
								sfhrBean.setTachycardia((byte)1);
							}else{
								sfhrBean.setTachycardia((byte)0);
							}
							if(request.getParameter("hotvagina"+i)!=null && request.getParameter("hotvagina"+i).equalsIgnoreCase("on")){
								sfhrBean.setHotVaginaOffensiveDischarge((byte)1);
							}else{
								sfhrBean.setHotVaginaOffensiveDischarge((byte)0);
							}
							sfhrBean.setStage1HeaderTbl(bean);
							util.save(sfhrBean);
						}
					}
				}else{
					request.setAttribute("status", "Failed to create Stage-1");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	//	  Update data into database.
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{ 
				
		Stage1HeaderTbl 	bean		=	(Stage1HeaderTbl)form;	
		try{
			Stage1FhrDetailsTbl	sfhrBean	=	new Stage1FhrDetailsTbl();
			Stage1AbdominalExaminationDetailsTbl abdominalBean	=	new   Stage1AbdominalExaminationDetailsTbl();
			Stage1VaginalExaminationDetailsTbl  vaginalBean		=	new   Stage1VaginalExaminationDetailsTbl();
			PatientDetailsTbl 	patient 	=	new PatientDetailsTbl();
			EpisodeDetailsTbl episode		=	new EpisodeDetailsTbl();
			
			if(request.getParameter("stage1Id")!=null && !request.getParameter("stage1Id").equals("")){
				bean.setStage1Id(request.getParameter("stage1Id"));
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeid")!=null && !request.getParameter("episodeid").equals("")){
				episode.setEpisodeId(request.getParameter("episodeid"));
				bean.setEpisodeDetailsTbl(episode);
			}
			if(request.getParameter("timepicker1")!=null && !request.getParameter("timepicker1").equals("")){
				bean.setTime(request.getParameter("timepicker1"));
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				bean.setDate(util.convertStringToDateFormat(request.getParameter("fromDate")));
			}
			if(request.getParameter("abdominal")!=null && "abdominal".equalsIgnoreCase(request.getParameter("abdominal"))){
				bean.setIsAbdExamination((byte)1);
			}else{
				bean.setIsAbdExamination((byte)0);
			}
			if(request.getParameter("vaginal")!=null && "vaginal".equalsIgnoreCase(request.getParameter("vaginal"))){
				bean.setIsVegExamination((byte)1);
			}else{
				bean.setIsVegExamination((byte)0);
			}
			if(request.getParameter("foetal")!=null && "foetal".equalsIgnoreCase(request.getParameter("foetal"))){
				bean.setIsFhr((byte)1);
			}else{
				bean.setIsFhr((byte)0);
			}
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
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
			bean.setGeneratedDate(date);
			bean.setGeneratedTime(cal.getTime());
			bean.setGeneratedBy(genBy);
			boolean updateflag = util.update(bean);	
			int abdtotRows		=	0;	
			int vaginaltotRows	=	0;	
			int fhrtotRows		=	0;	
			if(updateflag){
				request.setAttribute("status", "Maternity Stage-1 Updated Successfully");
				
				//Abdominal
				if(request.getParameter("abdominal")!=null && "abdominal".equalsIgnoreCase(request.getParameter("abdominal"))){
					//Table length details started for add row 
					if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
						abdtotRows	=	Integer.parseInt(request.getParameter("tablelength"));
						util.deleteFromTable("Stage1AbdominalExaminationDetailsTbl", "stage1HeaderTbl.stage1Id", bean.getStage1Id(), 0);
					}
					
					for(int i=1;i<=abdtotRows;i++){
						abdominalBean	=	new Stage1AbdominalExaminationDetailsTbl();
						if(request.getParameter("abd_id"+i)!=null && !request.getParameter("abd_id"+i).equals("")){
							abdominalBean.setAbdExaminationId(Long.parseLong(request.getParameter("abd_id"+i)));
						}
						if(request.getParameter("ucnumber"+i)!=null && !request.getParameter("ucnumber"+i).equals("")){
							abdominalBean.setUterineContractionNumber(Integer.parseInt(request.getParameter("ucnumber"+i)));
						}
						if(request.getParameter("ucduration"+i)!=null && !request.getParameter("ucduration"+i).equals("")){
							abdominalBean.setUterineContractionDuration(Integer.parseInt(request.getParameter("ucduration"+i)));
						}
						if(request.getParameter("ucgrip"+i)!=null && !request.getParameter("ucgrip"+i).equals("")){
							abdominalBean.setUmbilicalLateralGrip(request.getParameter("ucgrip"+i));
						}
						if(request.getParameter("fpart"+i)!=null && request.getParameter("fpart"+i).equalsIgnoreCase("Yes")){
							abdominalBean.setFoetalPartPalpable((byte)1);
						}else{
							abdominalBean.setFoetalPartPalpable((byte)0);
						}
						if(request.getParameter("fmovement"+i)!=null && !request.getParameter("fmovement"+i).equals("")){
							abdominalBean.setFoetalMovement(request.getParameter("fmovement"+i));
						}
						if(request.getParameter("fgrip"+i)!=null && !request.getParameter("fgrip"+i).equals("")){
							abdominalBean.setFundalGrip(request.getParameter("fgrip"+i));
						}
						if(request.getParameter("head"+i)!=null && !request.getParameter("head"+i).equals("")){
							abdominalBean.setHead(request.getParameter("head"+i));
						}
						if(request.getParameter("attitude"+i)!=null && !request.getParameter("attitude"+i).equals("")){
							abdominalBean.setAttitude(request.getParameter("attitude"+i));
						}
						if(request.getParameter("engaged"+i)!=null && request.getParameter("engaged"+i).equalsIgnoreCase("Yes")){
							abdominalBean.setEngaged((byte)1);
						}else if(request.getParameter("engaged"+i)!=null && request.getParameter("engaged"+i).equalsIgnoreCase("No")){
							abdominalBean.setEngaged((byte)0);
						}else{
							abdominalBean.setEngaged(null);
						}
						abdominalBean.setStage1HeaderTbl(bean);
						if(abdominalBean.getAbdExaminationId()!=null){
							 util.update(abdominalBean);
						}else{
							 util.save(abdominalBean);
						}
					}
				}
				//Vaginal
				
				if(request.getParameter("vaginal")!=null && "vaginal".equalsIgnoreCase(request.getParameter("vaginal"))){
					if(!request.getParameter("tablelength1").equals("")){
						vaginaltotRows	=	Integer.parseInt(request.getParameter("tablelength1"));
						util.deleteFromTable("Stage1VaginalExaminationDetailsTbl", "stage1HeaderTbl.stage1Id", bean.getStage1Id(), 0);
					}
					
					for(int i=1;i<=vaginaltotRows;i++){
						vaginalBean	=	new   Stage1VaginalExaminationDetailsTbl();
						if(request.getParameter("vaginal_id"+i)!=null && !request.getParameter("vaginal_id"+i).equals("")){
							vaginalBean.setVaginalExaminationId(Long.parseLong(request.getParameter("vaginal_id"+i)));
						}
						if(request.getParameter("cervix"+i)!=null && !request.getParameter("cervix"+i).equals("")){
							vaginalBean.setDilationOfCervix(Integer.parseInt(request.getParameter("cervix"+i)));
						}
						if(request.getParameter("station"+i)!=null && !request.getParameter("station"+i).equals("")){
							vaginalBean.setHeadStation(Integer.parseInt(request.getParameter("station"+i)));
						}
						if(request.getParameter("degreeofcervix"+i)!=null && !request.getParameter("degreeofcervix"+i).equals("")){
							vaginalBean.setDegreeOfEffOfCervix(Integer.parseInt(request.getParameter("degreeofcervix"+i)));
						}
						if(request.getParameter("membranestatus"+i)!=null && !request.getParameter("membranestatus"+i).equals("")){
							vaginalBean.setStatusOfMembrance(request.getParameter("membranestatus"+i));
						}
						if(request.getParameter("colour"+i)!=null && !request.getParameter("colour"+i).equals("")){
							vaginalBean.setColourOfLiquor(request.getParameter("colour"+i));
						}
						if(request.getParameter("colour"+i)!=null && !request.getParameter("colour"+i).equals("")){
							vaginalBean.setColourOfLiquor(request.getParameter("colour"+i));
						}
						vaginalBean.setStage1HeaderTbl(bean);
						if(vaginalBean.getVaginalExaminationId()!=null){
							 util.update(vaginalBean);
						}else{
							util.save(vaginalBean);
						}
					}
				}
				//Foetal
				
				if(request.getParameter("foetal")!=null && "foetal".equalsIgnoreCase(request.getParameter("foetal"))){
					if(request.getParameter("tablelength2")!=null && !request.getParameter("tablelength2").equals("")){
						fhrtotRows	=	Integer.parseInt(request.getParameter("tablelength2"));
						util.deleteFromTable("Stage1FhrDetailsTbl", "stage1HeaderTbl.stage1Id", bean.getStage1Id(), 0);
					}
					
					for(int i=1;i<=fhrtotRows;i++){
						sfhrBean	=	new Stage1FhrDetailsTbl();
						if(request.getParameter("fhr_id"+i)!=null && !request.getParameter("fhr_id"+i).equals("")){
							sfhrBean.setFhrId(Long.parseLong(request.getParameter("fhr_id"+i)));
						}
						if(request.getParameter("fhr"+i)!=null && !request.getParameter("fhr"+i).equals("")){
							sfhrBean.setFhr(Integer.parseInt(request.getParameter("fhr"+i)));
						}
						if(request.getParameter("mould"+i)!=null && !request.getParameter("mould"+i).equals("")){
							sfhrBean.setDegreeOfMoulding(request.getParameter("mould"+i));
						}
						if(request.getParameter("caput"+i)!=null && request.getParameter("caput"+i).equalsIgnoreCase("Yes")){
							sfhrBean.setCaputFormation((byte)1);
						}else{
							sfhrBean.setCaputFormation((byte)0);
						}
						if(request.getParameter("distress"+i)!=null && request.getParameter("distress"+i).equalsIgnoreCase("Yes")){
							sfhrBean.setDistressEvidence((byte)1);
						}else{
							sfhrBean.setDistressEvidence((byte)0);
						}
						if(request.getParameter("foetalmovements"+i)!=null && request.getParameter("foetalmovements"+i).equalsIgnoreCase("Yes")){
							sfhrBean.setExcessiveFoetalMovements((byte)1);
						}else{
							sfhrBean.setExcessiveFoetalMovements((byte)0);
						}
						if(request.getParameter("meconium"+i)!=null && request.getParameter("meconium"+i).equalsIgnoreCase("Yes")){
							sfhrBean.setMeconiumStainedLiquor((byte)1);
						}else{
							sfhrBean.setMeconiumStainedLiquor((byte)0);
						}
						if(request.getParameter("foetalrate"+i)!=null && !request.getParameter("foetalrate"+i).equals("")){
							sfhrBean.setFoetalHeartRate(request.getParameter("foetalrate"+i));
						}
						if(request.getParameter("dry"+i)!=null && request.getParameter("dry"+i).equalsIgnoreCase("on")){
							sfhrBean.setDryTongue((byte)1);
						}else{
							sfhrBean.setDryTongue((byte)0);
						}
						if(request.getParameter("acetone"+i)!=null && request.getParameter("acetone"+i).equalsIgnoreCase("on")){
							sfhrBean.setAcetoneSmellInBreath((byte)1);
						}else{
							sfhrBean.setAcetoneSmellInBreath((byte)0);
						}
						if(request.getParameter("tachycardia"+i)!=null && request.getParameter("tachycardia"+i).equalsIgnoreCase("on")){
							sfhrBean.setTachycardia((byte)1);
						}else{
							sfhrBean.setTachycardia((byte)0);
						}
						if(request.getParameter("hotvagina"+i)!=null && request.getParameter("hotvagina"+i).equalsIgnoreCase("on")){
							sfhrBean.setHotVaginaOffensiveDischarge((byte)1);
						}else{
							sfhrBean.setHotVaginaOffensiveDischarge((byte)0);
						}
						sfhrBean.setStage1HeaderTbl(bean);
						if(sfhrBean.getFhrId()!=null){
							util.update(sfhrBean);
						}else{
							util.save(sfhrBean);
						}
					}
				}
			}else{
				request.setAttribute("status", "Failed to Update Stage-1");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward searchStages(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MaternityStagesSearchVO vo	=	new MaternityStagesSearchVO();
			String pid=request.getParameter("patientId");
			String episodeID=request.getParameter("episodeId");
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			int pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			vo.setPatientID(pid);
			vo.setEpisodeID(episodeID);
			vo	=	dao.searchStages(vo);
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	pageNo;//list.size();
			iTotalDisplayRecords 	= 	pageNo;
			try {
				JsonObject jsonResponse	 		= 	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				JsonArray row 				= 	new JsonArray();
				//patient Id
				if(vo.getPatientID()!=null){
					row.add(new JsonPrimitive(vo.getPatientID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(vo.getEpisodeID()!=null){
					row.add(new JsonPrimitive(vo.getEpisodeID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(vo.getStage1ID()!=null){
					row.add(new JsonPrimitive(vo.getStage1ID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(vo.getStage2ID()!=null){
					row.add(new JsonPrimitive(vo.getStage2ID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(vo.getStage3ID()!=null){
					row.add(new JsonPrimitive(vo.getStage3ID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out 			= 	response.getWriter();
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
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	
	public ActionForward displayStage1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String stage1Id	="",epiStatus="";
			Stage1HeaderTbl	stag1Bean	=	 null;
			ArrayList<Stage1AbdominalExaminationDetailsTbl> abdominalList	=	new ArrayList<Stage1AbdominalExaminationDetailsTbl>();
			ArrayList<Stage1VaginalExaminationDetailsTbl>   vaginalList		=	new ArrayList<Stage1VaginalExaminationDetailsTbl>();
			ArrayList<Stage1FhrDetailsTbl> 					fhrList			=	new ArrayList<Stage1FhrDetailsTbl>();
			
			if(request.getParameter("stage1Id")!=null && !request.getParameter("stage1Id").equals("")){
				stage1Id	=	request.getParameter("stage1Id");
				stag1Bean=	(Stage1HeaderTbl)util.getObject("Stage1HeaderTbl", "stage1Id", stage1Id, 0, 0);	
				abdominalList	=	util.tableDetails("Stage1AbdominalExaminationDetailsTbl", "stage1HeaderTbl.stage1Id",stage1Id );
				vaginalList		=	util.tableDetails("Stage1VaginalExaminationDetailsTbl", "stage1HeaderTbl.stage1Id",stage1Id );
				fhrList			=	util.tableDetails("Stage1FhrDetailsTbl", "stage1HeaderTbl.stage1Id",stage1Id );
			}
			if( stag1Bean!=null && stag1Bean.getEpisodeDetailsTbl()!=null ){
				EpisodeDetailsTbl epdt=(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", stag1Bean.getEpisodeDetailsTbl().getEpisodeId().toString(), 0, 0l);
				epiStatus  =epdt.getStatus();
			}
			request.setAttribute("stag1Bean",stag1Bean);
			request.setAttribute("abdominalList",abdominalList);
			request.setAttribute("vaginalList",vaginalList);
			request.setAttribute("fhrList",fhrList);
			request.setAttribute("epiStatus",epiStatus);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display1");
	}
	
	public ActionForward displayStage2(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String stage2Id	="",epiStatus="";
			Stage2HeaderTbl	stag2Bean	=	 null;
			ArrayList<Stage2MaternalDetailsTbl> maternalList	=	null;
			ArrayList<Stage2FoetusDetailsTbl> foetusList		=	null;
			if(request.getParameter("stage2Id")!=null && !request.getParameter("stage2Id").equals("")){
				stage2Id	=	request.getParameter("stage2Id");
				stag2Bean=	(Stage2HeaderTbl)util.getObject("Stage2HeaderTbl", "stage2Id", stage2Id, 0, 0);	
				maternalList	=	util.tableDetails("Stage2MaternalDetailsTbl", "stage2HeaderTbl.stage2Id",stage2Id );
				foetusList		=	util.tableDetails("Stage2FoetusDetailsTbl", "stage2HeaderTbl.stage2Id",stage2Id );
			}
			if( stag2Bean!=null && stag2Bean.getEpisodeDetailsTbl()!=null ){
				EpisodeDetailsTbl epdt=(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", stag2Bean.getEpisodeDetailsTbl().getEpisodeId().toString(), 0, 0l);
				epiStatus  =epdt.getStatus();
				BirthRegistrationTbl bb =(BirthRegistrationTbl)util.getObjectWithOneResult("BirthRegistrationTbl", "episodeDetailsTbl.episodeId", epdt.getEpisodeId(), 0, 0l);
				if(bb!=null)
					epiStatus="close";
			}
			request.setAttribute("epiStatus",epiStatus);
			request.setAttribute("stag2Bean",stag2Bean);
			request.setAttribute("maternalList",maternalList);
			request.setAttribute("foetusList",foetusList);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display2");
	}
		
	public ActionForward displayStage3(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String stage3Id	="",epiStatus="";
			Stage3MaternalDetailsTbl	stag3Bean	=	 null;
			if(request.getParameter("stage3Id")!=null && !request.getParameter("stage3Id").equals("")){
				stage3Id	=	request.getParameter("stage3Id");
				
				stag3Bean=	(Stage3MaternalDetailsTbl)util.getObject("Stage3MaternalDetailsTbl", "stage3Id", stage3Id, 0, 0);	
			}
			if( stag3Bean!=null && stag3Bean.getEpisodeDetailsTbl()!=null ){
				EpisodeDetailsTbl epdt=(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", stag3Bean.getEpisodeDetailsTbl().getEpisodeId().toString(), 0, 0l);
				epiStatus  =epdt.getStatus();
			}
			request.setAttribute("epiStatus",epiStatus);
			request.setAttribute("stag3Bean",stag3Bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display3");
	}	
	
}
