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
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.Stage3MaternalDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes"})

public class MaternityStageThreeDBAction extends DispatchAction{
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log			=	Logger.getLogger(MaternityStageThreeDBAction.class);
	MaternityStageThreeDAO dao			=	new MaternityStageThreeDAO();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			Stage3MaternalDetailsTbl bean	=	null;
			PatientDetailsTbl patBean 		= 	null;
			String pid	=	request.getParameter("patientId");
			EpisodeDetailsTbl epiBean = null;
			String eId = request.getParameter("episodeId");
			if(pid!=null && !pid.equals("") && eId!=null && !eId.equals("")){
				patBean = 	new PatientDetailsTbl();
				epiBean = new EpisodeDetailsTbl();
				bean	=	new Stage3MaternalDetailsTbl();
				patBean.setPatientId(pid);
				bean.setPatientDetailsTbl(patBean);
				epiBean.setEpisodeId(eId);
				bean.setEpisodeDetailsTbl(epiBean);
				bean=dao.fetchDetails(bean);
			}
			boolean patientstage2Check = false,patientstage3Check	=	false;
			if(bean!=null && bean.getEpisodeDetailsTbl()!=null){
				patientstage2Check	=	dao.checkPatientStage2Completed(bean);
				if(!patientstage2Check){
					request.setAttribute("status","Please Do Stage2 First");
				}else{
					patientstage3Check	=	dao.checkPatientStage3Completed(bean);
					if(patientstage3Check){
						request.setAttribute("status","Maternity Stage-3 Already Done");
					}else{
						request.setAttribute("stag3Bean",bean);	
						request.setAttribute("Banner","Stage3Banner");
						ArrayList bannerList = util.getBannerDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
						javax.servlet.http.HttpSession sess = request.getSession(true);
						sess.setAttribute("BannerList",bannerList);
					}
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
		 
		 
		try {
			Stage3MaternalDetailsTbl bean	=	(Stage3MaternalDetailsTbl)form;
			PatientDetailsTbl pat			=	null;
			EpisodeDetailsTbl episode		=	null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat			=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode		=	new EpisodeDetailsTbl();
				episode.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(episode);
			}
			boolean patientstage2Check = false,patientstage3Check	=	false;
			patientstage2Check	=	dao.checkPatientStage2Completed(bean);
			if(patientstage2Check){
				patientstage3Check	=	dao.checkPatientStage3Completed(bean);
				if(!patientstage3Check){
					if(request.getParameter("placentalCondition")!=null && !request.getParameter("placentalCondition").equals("")){
						bean.setPlacentalCondition(request.getParameter("placentalCondition"));
					}
					if(request.getParameter("placentalDelivaryType")!=null && !request.getParameter("placentalDelivaryType").equals("")){
						bean.setPlacentalDeliveryType(request.getParameter("placentalDelivaryType"));
					}
					if(request.getParameter("manualPlacentalDelivary")!=null && !request.getParameter("manualPlacentalDelivary").equals("")){
						bean.setManualPlacentalDelivery(request.getParameter("manualPlacentalDelivary"));
					}
					if(request.getParameter("sutureType")!=null && !request.getParameter("sutureType").equals("")){
						bean.setSutureType(request.getParameter("sutureType"));
					}
					if(request.getParameter("placentalAnamoly")!=null && request.getParameter("placentalAnamoly").equalsIgnoreCase("yes")){
						bean.setPlacentalAnomaly((byte)1);
					}else{
						bean.setPlacentalAnomaly((byte)0);
					}
					if(request.getParameter("placentalAnamolyType")!=null && !request.getParameter("placentalAnamolyType").equals("")){
						bean.setPlacentalAnomalyType(request.getParameter("placentalAnamolyType"));
					}
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						bean.setDeliveryNotes(request.getParameter("remarks"));				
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
					String id = util.getCurrentRunningNumber(1098,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					boolean saveflag	=	false;
					if(id!=null && !id.equals("")) {
						bean.setStage3Id(id);
						saveflag = util.save(bean);	
					}
					if(saveflag){
						util.updateCurrentRunningNumber(1098,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("status", "Maternity Stage-3 Done Successfully");
					}else{
						request.setAttribute("status", "Failed To Create Maternity Stage-3");
					}
				}else{
					request.setAttribute("status","Maternity Stage-3 Already Done");
				}
			}else{
				request.setAttribute("status","Please Do Stage2 First");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Stage3MaternalDetailsTbl bean	=	(Stage3MaternalDetailsTbl)form;
		try{
			PatientDetailsTbl pat	  =   null;
			EpisodeDetailsTbl episode =   null;
			
			if(request.getParameter("stage3Id")!=null && !request.getParameter("stage3Id").equals("")){
				bean.setStage3Id(request.getParameter("stage3Id"));
			}						
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat	  =   new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode =   new EpisodeDetailsTbl();
				episode.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(episode);
			}
			if(request.getParameter("placentalCondition")!=null && !request.getParameter("placentalCondition").equals("")){
				bean.setPlacentalCondition(request.getParameter("placentalCondition"));
			}
			if(request.getParameter("placentalDelivaryType")!=null && !request.getParameter("placentalDelivaryType").equals("")){
				bean.setPlacentalDeliveryType(request.getParameter("placentalDelivaryType"));
			}
			if(request.getParameter("manualPlacentalDelivary")!=null ){
				bean.setManualPlacentalDelivery(request.getParameter("manualPlacentalDelivary"));
			}
			if(request.getParameter("sutureType")!=null && !request.getParameter("sutureType").equals("")){
				bean.setSutureType(request.getParameter("sutureType"));
			}
			if(request.getParameter("placentalAnamoly")!=null && request.getParameter("placentalAnamoly").equalsIgnoreCase("yes")){
				bean.setPlacentalAnomaly((byte)1);
			}else{
				bean.setPlacentalAnomaly((byte)0);
			}
			if(request.getParameter("placentalAnamolyType")!=null ){
				bean.setPlacentalAnomalyType(request.getParameter("placentalAnamolyType"));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				bean.setDeliveryNotes(request.getParameter("remarks"));				
			}
			HttpSession session1		=	request.getSession(false);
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
			bean.setGeneratedBy(genBy);
			Date date=new Date();
			Calendar cal = Calendar.getInstance();
			cal.getTime();
			bean.setGeneratedDate(date);
			bean.setGeneratedTime(cal.getTime());
			boolean updateflag = util.update(bean);
			if(updateflag){
				request.setAttribute("status"," Maternity Stage-3 Updated Successfully");				
			}else{
				request.setAttribute("status"," Maternity Stage-3 failed to Update");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	
}
