package com.cgsl.neura.clinical;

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

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBabyPositionTbl;
import com.cgsl.neura.bean.MasterBabyPresentationTbl;
import com.cgsl.neura.bean.MasterDegreeTearTbl;
import com.cgsl.neura.bean.MasterDeliveryMethodTbl;
import com.cgsl.neura.bean.MasterEpisiotomyTypeTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.Stage2FoetusDetailsTbl;
import com.cgsl.neura.bean.Stage2HeaderTbl;
import com.cgsl.neura.bean.Stage2MaternalDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

/**
 * @author 
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"rawtypes"})

public class MaternityStageTwoDBAction extends DispatchAction {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log = Logger.getLogger(MaternityStageTwoDBAction.class);
	MaternityStageTwoDAO dao	=	new MaternityStageTwoDAO();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			Stage2HeaderTbl bean	  =	   (Stage2HeaderTbl)form;
			PatientDetailsTbl patBean = 	new PatientDetailsTbl();
			EpisodeDetailsTbl epiBean = new EpisodeDetailsTbl();
			String pid=request.getParameter("patientId");
			String eId = request.getParameter("episodeid");
			if(pid!=null && !pid.equals("") && eId!=null && !eId.equals("")){
				patBean.setPatientId(pid);
				bean.setPatientDetailsTbl(patBean);
				epiBean.setEpisodeId(eId);
				bean.setEpisodeDetailsTbl(epiBean);
				bean=dao.fetchDetails(bean);
			}
			boolean patientstage2Check 	=	 false;
			boolean laborCheckListStage1Flag	=	 false;
			if(bean!=null && bean.getEpisodeDetailsTbl()!=null){
				laborCheckListStage1Flag	=	dao.laborCheckListStage1Checking(bean);
				if(laborCheckListStage1Flag){
					patientstage2Check	=	dao.checkPatientStage2Completed(bean);
					if(patientstage2Check){
						request.setAttribute("status","This Patient Stage2 Already Done");
					}else{
						request.setAttribute("stag2Bean",bean);	
						request.setAttribute("Banner","Stage1Banner");
						ArrayList bannerList = util.getBannerDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
						javax.servlet.http.HttpSession sess = request.getSession(true);
						sess.setAttribute("BannerList",bannerList);
					}
				}else{
					request.setAttribute("status","LaborCheckList/Stage-1 Not Done");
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
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{ 
		
		Stage2HeaderTbl 	bean		=	(Stage2HeaderTbl)form;	
		try{
			Stage2MaternalDetailsTbl	maternalBean	=	null;
			Stage2FoetusDetailsTbl      foetusBean		=	null;
			PatientDetailsTbl 			patient 		=	new PatientDetailsTbl();
			EpisodeDetailsTbl 			episode			=	new EpisodeDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeid")!=null && !request.getParameter("episodeid").equals("")){
				episode.setEpisodeId(request.getParameter("episodeid"));
				bean.setEpisodeDetailsTbl(episode);
			}
			boolean patientstage2Check	=	dao.checkPatientStage2Completed(bean);
			if(patientstage2Check){
				request.setAttribute("status","This Patient Stage2 Already Done");
			}else {
			
				if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
					bean.setPlurality(request.getParameter("plurality"));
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
				String id = util.getCurrentRunningNumber(1097,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				boolean saveflag 	=	 false;
				if(id!=null && id!="") {
					bean.setStage2Id(id);
					saveflag	= 	util.save(bean);	
				}
				if(saveflag){
					util.updateCurrentRunningNumber(1097,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					request.setAttribute("status", "Maternity Stage-2 Done Successfully");
					int matenalRows		=	0;	
					if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
						matenalRows	=	Integer.parseInt(request.getParameter("tablelength"));
						
					}
					MasterDeliveryMethodTbl	deliver	=	null;
					MasterEpisiotomyTypeTbl	episiotomy	=	null;
					MasterBabyPresentationTbl present 	=	null;
					MasterBabyPositionTbl position		=	null;
					MasterDegreeTearTbl	deg				=	null;
					for(int i=1;i<=matenalRows;i++){
						maternalBean	=	new Stage2MaternalDetailsTbl();
						deliver	=	new MasterDeliveryMethodTbl();
						if(request.getParameter("deliveryType"+i)!=null && !request.getParameter("deliveryType"+i).equals("")){
							deliver.setDeliveryMethodId(Integer.parseInt(request.getParameter("deliveryType"+i)));
							maternalBean.setMasterDeliveryMethodTbl(deliver);
						}
						episiotomy	=	new MasterEpisiotomyTypeTbl();
						if(request.getParameter("episotomyid"+i)!=null && !request.getParameter("episotomyid"+i).equals("")){
							episiotomy.setEpisiotomyTypeId(Integer.parseInt(request.getParameter("episotomyid"+i)));
							maternalBean.setMasterEpisiotomyTypeTbl(episiotomy);
						}
						if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
							maternalBean.setPlurality(request.getParameter("plurality"));
						}
						if(request.getParameter("recordno"+i)!=null && !request.getParameter("recordno"+i).equals("")){
							maternalBean.setRecordNo(Integer.parseInt(request.getParameter("recordno"+i)));
						}
						present	 =		new	MasterBabyPresentationTbl();
						if(request.getParameter("babypresent"+i)!=null && !request.getParameter("babypresent"+i).equals("")){
							present.setBabyPresentationId(Integer.parseInt(request.getParameter("babypresent"+i)));
							maternalBean.setMasterBabyPresentationTbl(present);
						}
						position	=	new MasterBabyPositionTbl();
						if(request.getParameter("babyposition"+i)!=null && !request.getParameter("babyposition"+i).equals("")){
							position.setBabyPositionId(Integer.parseInt(request.getParameter("babyposition"+i)));
							maternalBean.setMasterBabyPositionTbl(position);
						}
						if(request.getParameter("cordaroundneck"+i)!=null && request.getParameter("cordaroundneck"+i).equalsIgnoreCase("Yes")){
							maternalBean.setCordAroundNeck((byte)1);
						}else{
							maternalBean.setCordAroundNeck((byte)0);
						}
						if(request.getParameter("outcome"+i)!=null && !request.getParameter("outcome"+i).equals("")){
							maternalBean.setOutcomeOfPregnancy(request.getParameter("outcome"+i));
						}
						if(request.getParameter("perTear"+i)!=null && !request.getParameter("perTear"+i).equals("")){
							maternalBean.setPerinaelTear(request.getParameter("perTear"+i));
						}
						deg	=	new MasterDegreeTearTbl();
						if(request.getParameter("degreeTear"+i)!=null && !request.getParameter("degreeTear"+i).equals("")){
							deg.setDegreeTearId(Integer.parseInt(request.getParameter("degreeTear"+i)));
							maternalBean.setMasterDegreeTearTbl(deg);
						}	
						maternalBean.setStage2HeaderTbl(bean);
					    util.save(maternalBean);
						
					}
					int foetusRows		=	0;	
					if(request.getParameter("tablelengthfoetus")!=null && !request.getParameter("tablelengthfoetus").equals("")){
						foetusRows	=	Integer.parseInt(request.getParameter("tablelengthfoetus"));
					}
					MasterGenderTbl genderf	=	null;
					for(int i=1;i<=foetusRows;i++){
						foetusBean	=	new Stage2FoetusDetailsTbl();
						if(request.getParameter("gender"+i)!=null && !request.getParameter("gender"+i).equals("")){
							genderf	=	new MasterGenderTbl();
							genderf.setGenderId(Integer.parseInt(request.getParameter("gender"+i)));
							foetusBean.setMasterGenderTbl(genderf);
						}
						if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
							foetusBean.setPlurality(request.getParameter("plurality"));
						}
						if(request.getParameter("recordnof"+i)!=null && !request.getParameter("recordnof"+i).equals("")){
							foetusBean.setRecordNo(Integer.parseInt(request.getParameter("recordnof"+i)));
						}
						if(request.getParameter("dob"+i)!=null && !request.getParameter("dob"+i).equals("")){
							foetusBean.setDateOfBirth(util.convertStringToDateFormat((request.getParameter("dob"+i))));
						}
						if(request.getParameter("thour"+i)!=null && !request.getParameter("thour"+i).equals("")){
							foetusBean.setBHours(Integer.parseInt(request.getParameter("thour"+i)));
						}
						if(request.getParameter("tminit"+i)!=null && !request.getParameter("tminit"+i).equals("")){
							foetusBean.setBMin(Integer.parseInt(request.getParameter("tminit"+i)));
						}
						if(request.getParameter("tsecs"+i)!=null && !request.getParameter("tsecs"+i).equals("")){
							foetusBean.setBSec(Integer.parseInt(request.getParameter("tsecs"+i)));
						}
						if(request.getParameter("apgarScore"+i)!=null && !request.getParameter("apgarScore"+i).equals("")){
							foetusBean.setApgarScore(Integer.parseInt(request.getParameter("apgarScore"+i)));
						}
						if(request.getParameter("appearance"+i)!=null && !request.getParameter("appearance"+i).equals("")){
							foetusBean.setAppearance(request.getParameter("appearance"+i));
						}
						if(request.getParameter("appearScore"+i)!=null && !request.getParameter("appearScore"+i).equals("")){
							foetusBean.setAppearanceScore(Integer.parseInt(request.getParameter("appearScore"+i)));
						}
						if(request.getParameter("pulse"+i)!=null && !request.getParameter("pulse"+i).equals("")){
							foetusBean.setPulse(request.getParameter("pulse"+i));
						}
						if(request.getParameter("pulseScore"+i)!=null && !request.getParameter("pulseScore"+i).equals("")){
							foetusBean.setPulseScore(Integer.parseInt(request.getParameter("pulseScore"+i)));
						}
						if(request.getParameter("grimace"+i)!=null && !request.getParameter("grimace"+i).equals("")){
							foetusBean.setGrimace(request.getParameter("grimace"+i));
						}
						if(request.getParameter("grimaceScore"+i)!=null && !request.getParameter("grimaceScore"+i).equals("")){
							foetusBean.setGrimaceScore(Integer.parseInt(request.getParameter("grimaceScore"+i)));
						}
						if(request.getParameter("activity"+i)!=null && !request.getParameter("activity"+i).equals("")){
							foetusBean.setActivity(request.getParameter("activity"+i));
						}
						if(request.getParameter("activityScore"+i)!=null && !request.getParameter("activityScore"+i).equals("")){
							foetusBean.setActivityScore(Integer.parseInt(request.getParameter("activityScore"+i)));
						}
						if(request.getParameter("respiration"+i)!=null && !request.getParameter("respiration"+i).equals("")){
							foetusBean.setRespiration(request.getParameter("respiration"+i));
						}
						if(request.getParameter("respirationScore"+i)!=null && !request.getParameter("respirationScore"+i).equals("")){
							foetusBean.setRespirationScore(Integer.parseInt(request.getParameter("respirationScore"+i)));
						}
						if(request.getParameter("totalscore"+i)!=null && !request.getParameter("totalscore"+i).equals("")){
							foetusBean.setTotalScore(Integer.parseInt(request.getParameter("totalscore"+i)));
						}
						foetusBean.setStage2HeaderTbl(bean);
						 util.save(foetusBean);
						
					}
				}else{
					request.setAttribute("status", "Failed to create Stage-2");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{ 
		
		Stage2HeaderTbl 	bean		=	(Stage2HeaderTbl)form;	
		try{
			Stage2MaternalDetailsTbl	maternalBean	=	null;
			Stage2FoetusDetailsTbl      foetusBean		=	null;
			PatientDetailsTbl 			patient 		=	new PatientDetailsTbl();
			EpisodeDetailsTbl 			episode			=	new EpisodeDetailsTbl();
			
			if(request.getParameter("stage2Id")!=null && !request.getParameter("stage2Id").equals("")){
				bean.setStage2Id(request.getParameter("stage2Id"));
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeid")!=null && !request.getParameter("episodeid").equals("")){
				episode.setEpisodeId(request.getParameter("episodeid"));
				bean.setEpisodeDetailsTbl(episode);
			}
			if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
				bean.setPlurality(request.getParameter("plurality"));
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
			boolean updateflag 	=	 false;
			updateflag	= 	util.update(bean);	
			if(updateflag){
				request.setAttribute("status", "Maternity Stage-2 Updated Successfully with ID "+bean.getStage2Id());
				int matenalRows		=	0;	
				if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
					matenalRows	=	Integer.parseInt(request.getParameter("tablelength"));
					if(matenalRows>0){
						util.deleteFromTable("Stage2MaternalDetailsTbl", "stage2HeaderTbl.stage2Id", bean.getStage2Id(), 0);
					}
				}
				MasterDeliveryMethodTbl	deliver	=	null;
				MasterEpisiotomyTypeTbl	episiotomy	=	null;
				MasterBabyPresentationTbl present 	=	null;
				MasterBabyPositionTbl position		=	null;
				MasterDegreeTearTbl	deg				=	null;
				for(int i=1;i<=matenalRows;i++){
					maternalBean	=	new Stage2MaternalDetailsTbl();
					
					deliver	=	new MasterDeliveryMethodTbl();
					if(request.getParameter("deliveryType"+i)!=null && !request.getParameter("deliveryType"+i).equals("")){
						deliver.setDeliveryMethodId(Integer.parseInt(request.getParameter("deliveryType"+i)));
						maternalBean.setMasterDeliveryMethodTbl(deliver);
					}
					episiotomy	=	new MasterEpisiotomyTypeTbl();
					if(request.getParameter("episotomyid"+i)!=null && !request.getParameter("episotomyid"+i).equals("")){
						episiotomy.setEpisiotomyTypeId(Integer.parseInt(request.getParameter("episotomyid"+i)));
						maternalBean.setMasterEpisiotomyTypeTbl(episiotomy);
					}
					if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
						maternalBean.setPlurality(request.getParameter("plurality"));
					}
					if(request.getParameter("recordno"+i)!=null && !request.getParameter("recordno"+i).equals("")){
						maternalBean.setRecordNo(Integer.parseInt(request.getParameter("recordno"+i)));
					}
					present	 =		new	MasterBabyPresentationTbl();
					if(request.getParameter("babypresent"+i)!=null && !request.getParameter("babypresent"+i).equals("")){
						present.setBabyPresentationId(Integer.parseInt(request.getParameter("babypresent"+i)));
						maternalBean.setMasterBabyPresentationTbl(present);
					}
					position	=	new MasterBabyPositionTbl();
					if(request.getParameter("babyposition"+i)!=null && !request.getParameter("babyposition"+i).equals("")){
						position.setBabyPositionId(Integer.parseInt(request.getParameter("babyposition"+i)));
						maternalBean.setMasterBabyPositionTbl(position);
					}
					if(request.getParameter("cordaroundneck"+i)!=null && request.getParameter("cordaroundneck"+i).equalsIgnoreCase("Yes")){
						maternalBean.setCordAroundNeck((byte)1);
					}else{
						maternalBean.setCordAroundNeck((byte)0);
					}
					if(request.getParameter("outcome"+i)!=null && !request.getParameter("outcome"+i).equals("")){
						maternalBean.setOutcomeOfPregnancy(request.getParameter("outcome"+i));
					}
					if(request.getParameter("perTear"+i)!=null && !request.getParameter("perTear"+i).equals("")){
						maternalBean.setPerinaelTear(request.getParameter("perTear"+i));
					}
					deg	=	new MasterDegreeTearTbl();
					if(request.getParameter("degreeTear"+i)!=null && !request.getParameter("degreeTear"+i).equals("")){
						deg.setDegreeTearId(Integer.parseInt(request.getParameter("degreeTear"+i)));
						maternalBean.setMasterDegreeTearTbl(deg);
					}
					maternalBean.setStage2HeaderTbl(bean);
					util.update(maternalBean);
					
				}
				int foetusRows		=	0;	
				if(request.getParameter("tablelengthfoetus")!=null && !request.getParameter("tablelengthfoetus").equals("")){
					foetusRows	=	Integer.parseInt(request.getParameter("tablelengthfoetus"));
					if(foetusRows>0){
						util.deleteFromTable("Stage2FoetusDetailsTbl", "stage2HeaderTbl.stage2Id", bean.getStage2Id(), 0);
					}
				}
				MasterGenderTbl genderf	=	null;
				for(int i=1;i<=foetusRows;i++){
					foetusBean	=	new Stage2FoetusDetailsTbl();
					
					if(request.getParameter("gender"+i)!=null && !request.getParameter("gender"+i).equals("")){
						genderf	=	new MasterGenderTbl();
						genderf.setGenderId(Integer.parseInt(request.getParameter("gender"+i)));
						foetusBean.setMasterGenderTbl(genderf);
					}
					if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
						foetusBean.setPlurality(request.getParameter("plurality"));
					}
					if(request.getParameter("recordnof"+i)!=null && !request.getParameter("recordnof"+i).equals("")){
						foetusBean.setRecordNo(Integer.parseInt(request.getParameter("recordnof"+i)));
					}
					if(request.getParameter("dob"+i)!=null && !request.getParameter("dob"+i).equals("")){
						foetusBean.setDateOfBirth(util.convertStringToDateFormat((request.getParameter("dob"+i))));
					}
					if(request.getParameter("thour"+i)!=null && !request.getParameter("thour"+i).equals("")){
						foetusBean.setBHours(Integer.parseInt(request.getParameter("thour"+i)));
					}
					if(request.getParameter("tminit"+i)!=null && !request.getParameter("tminit"+i).equals("")){
						foetusBean.setBMin(Integer.parseInt(request.getParameter("tminit"+i)));
					}
					if(request.getParameter("tsecs"+i)!=null && !request.getParameter("tsecs"+i).equals("")){
						foetusBean.setBSec(Integer.parseInt(request.getParameter("tsecs"+i)));
					}
					if(request.getParameter("apgarScore"+i)!=null && !request.getParameter("apgarScore"+i).equals("")){
						foetusBean.setApgarScore(Integer.parseInt(request.getParameter("apgarScore"+i)));
					}
					if(request.getParameter("appearance"+i)!=null && !request.getParameter("appearance"+i).equals("")){
						foetusBean.setAppearance(request.getParameter("appearance"+i));
					}
					if(request.getParameter("appearScore"+i)!=null && !request.getParameter("appearScore"+i).equals("")){
						foetusBean.setAppearanceScore(Integer.parseInt(request.getParameter("appearScore"+i)));
					}
					if(request.getParameter("pulse"+i)!=null && !request.getParameter("pulse"+i).equals("")){
						foetusBean.setPulse(request.getParameter("pulse"+i));
					}
					if(request.getParameter("pulseScore"+i)!=null && !request.getParameter("pulseScore"+i).equals("")){
						foetusBean.setPulseScore(Integer.parseInt(request.getParameter("pulseScore"+i)));
					}
					if(request.getParameter("grimace"+i)!=null && !request.getParameter("grimace"+i).equals("")){
						foetusBean.setGrimace(request.getParameter("grimace"+i));
					}
					if(request.getParameter("grimaceScore"+i)!=null && !request.getParameter("grimaceScore"+i).equals("")){
						foetusBean.setGrimaceScore(Integer.parseInt(request.getParameter("grimaceScore"+i)));
					}
					if(request.getParameter("activity"+i)!=null && !request.getParameter("activity"+i).equals("")){
						foetusBean.setActivity(request.getParameter("activity"+i));
					}
					if(request.getParameter("activityScore"+i)!=null && !request.getParameter("activityScore"+i).equals("")){
						foetusBean.setActivityScore(Integer.parseInt(request.getParameter("activityScore"+i)));
					}
					if(request.getParameter("respiration"+i)!=null && !request.getParameter("respiration"+i).equals("")){
						foetusBean.setRespiration(request.getParameter("respiration"+i));
					}
					if(request.getParameter("respirationScore"+i)!=null && !request.getParameter("respirationScore"+i).equals("")){
						foetusBean.setRespirationScore(Integer.parseInt(request.getParameter("respirationScore"+i)));
					}
					if(request.getParameter("totalscore"+i)!=null && !request.getParameter("totalscore"+i).equals("")){
						foetusBean.setTotalScore(Integer.parseInt(request.getParameter("totalscore"+i)));
					}
					foetusBean.setStage2HeaderTbl(bean);
					util.update(foetusBean);
					
				}
			}else{
				request.setAttribute("status", "Failed to create Stage-2");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
}


