package com.cgsl.neura.clinical;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterAllergenTbl;
import com.cgsl.neura.bean.MasterAllergyCategoryTbl;
import com.cgsl.neura.bean.MasterAllergyReactionsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})

public class PatientAllergyDBAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(PatientAllergyDBAction.class);	
	ArrayList all							=	new ArrayList();
	PatientAllergyDAO   dao                 =   new PatientAllergyDAO();
	Utility util							=	Utility.getInstance();
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		ArrayList<AllergyDetailsTbl> list      =   new ArrayList<AllergyDetailsTbl>(); 
		try{
			AllergyDetailsTbl bean				=	(AllergyDetailsTbl)form;
			PatientDetailsTbl  pdt             =    null;
			EpisodeDetailsTbl epd				=	null;
			if(request.getParameter("patId")!= null && request.getParameter("patId")!= "") {
				pdt             =    new PatientDetailsTbl();
				pdt.setPatientId(request.getParameter("patId"));
			}
			bean.setPatientDetailsTbl(pdt);
			if(request.getParameter("epdId")!= null && request.getParameter("epdId")!= "") {
				epd=new EpisodeDetailsTbl();	
				epd.setEpisodeId(request.getParameter("epdId"));
			}
			bean.setEpisodeDetailsTbl(epd);
			list								=	dao.getPreviousAllergies1(bean);
			if(list.size()!=0){
				request.setAttribute("PatientAllergySearchList",list);
				request.setAttribute("patientAllergySearchBean", bean); 
				/*Iterator iterator				 =	list.iterator();
				while (iterator.hasNext()) {
					AllergyDetailsTbl bean1		 = (AllergyDetailsTbl) iterator.next();
					request.setAttribute("patientAllergySearchBean", bean1);			
				}*/
				request.setAttribute("noAllergy","");
				request.setAttribute("Display","udpate");
			}else{
				String isUnknownAllergy	=	dao.getUnkownAllergyStatus(pdt.getPatientId(),epd.getEpisodeId());
				if(isUnknownAllergy!=null && !isUnknownAllergy.equals("") && isUnknownAllergy.equals("1")){
					request.setAttribute("noAllergy","yes");
				}else{
					String s					 =	"Record Not Found";
					request.setAttribute("PatientAllergyStatus",s);
				}
				request.setAttribute("patientAllergySearchBean", bean);
			}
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
		}
		return mapping.findForward("success");
	}
public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			AllergyDetailsTbl bean				=	(AllergyDetailsTbl)form;
			HttpSession userSession				=	request.getSession(false);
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
			
			PatientDetailsTbl  pdt             =    null;
			if(request.getParameter("patId")!= null && !request.getParameter("patId").equalsIgnoreCase("")) {
				pdt             =    new PatientDetailsTbl();
				pdt.setPatientId(request.getParameter("patId"));
			}
			bean.setPatientDetailsTbl(pdt);
			EpisodeDetailsTbl epd				=	null;
			if(request.getParameter("epdId")!= null && !request.getParameter("epdId").equalsIgnoreCase("")) {
				epd             =    new EpisodeDetailsTbl();
				epd.setEpisodeId(request.getParameter("epdId"));
			}
			bean.setEpisodeDetailsTbl(epd);
			Date date								=	new Date();
			Calendar cal 							=	Calendar.getInstance();
			cal.getTime();
			bean.setRecordedTime(cal.getTime().toString());
			bean.setRecordedDate(date);
			int length=0;
			if(request.getParameter("tablelength1")!= null && request.getParameter("tablelength1")!= "") {
				length                          = Integer.parseInt(request.getParameter("tablelength1"));
			}
			int dispCount=0;
			if(request.getParameter("displayLength")!= null && request.getParameter("displayLength")!= "") {
				dispCount 						=	Integer.parseInt( request.getParameter("displayLength"));
			}
			
			
			boolean flage    					=	false;
			if(request.getParameter("noAllergy")!=null && request.getParameter("noAllergy").equalsIgnoreCase("on")){
				if(request.getParameter("epdId")!=null && !request.getParameter("epdId").equalsIgnoreCase("")){
					EpisodeDetailsTbl episode	=	(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("epdId"), 0, 0);
					episode.setIsUnknownAllergy("1");
					flage					=	util.update(episode);
				}
			}else{
				if(dispCount!=0){
					for(int i=1; i<=dispCount;i++){
						 if(request.getParameter("nar"+i)!=null && !request.getParameter("nar"+i).equals("")) {
							
						String status = request.getParameter("status"+i);
						bean.setStatus(status);
						bean.setItemId((Integer.parseInt(request.getParameter("itemID"+i))));
						flage=dao.update(bean);
						 }
					}
				}
				int count 							=	dao.getItemCount(bean);
				SimpleDateFormat Dateformate 		= 	new SimpleDateFormat("dd/MM/yyyy");
				for(int i=dispCount+1;i<=length;i++){
					if(request.getParameter("nar"+i)!=null){
						if(request.getParameter("nar"+i).equals("on")){
							MasterAllergyCategoryTbl mbean 		=	null;
							MasterAllergenTbl        mabean 	=	null;
							MasterAllergyReactionsTbl  marbean  =	null;
							
							bean.setItemId(++count);
							bean.setRecordedBy(genBy);
							if(request.getParameter("allergycategoryId"+i)!=null && !request.getParameter("allergycategoryId"+i).equalsIgnoreCase("") && !request.getParameter("allergycategoryId"+i).equalsIgnoreCase("others")){
								mbean		=	new MasterAllergyCategoryTbl();
								mbean.setAllergyCategoryId(Integer.parseInt(request.getParameter("allergycategoryId"+i)));
							}else{
								if(request.getParameter("allergycategory"+i)!=null && !request.getParameter("allergycategory"+i).equals("")){
									bean.setAllergyCategoryRemarks(request.getParameter("allergycategory"+i));
								}
							}bean.setMasterAllergyCategoryTbl(mbean);
							
							if(request.getParameter("allergenId"+i)!=null && !request.getParameter("allergenId"+i).equalsIgnoreCase("") && !request.getParameter("allergenId"+i).equalsIgnoreCase("others") ){	  	
								mabean		=	new MasterAllergenTbl();
								mabean.setAllergenId(Integer.parseInt(request.getParameter("allergenId"+i)));
							}else{
								if(request.getParameter("allergen"+i)!=null && !request.getParameter("allergen"+i).equals("")){
									bean.setAllergenRemarks(request.getParameter("allergen"+i));
								}
							}bean.setMasterAllergenTbl(mabean);
							
							if(request.getParameter("reactionId"+i)!=null && !request.getParameter("reactionId"+i).equalsIgnoreCase("") && !request.getParameter("reactionId"+i).equalsIgnoreCase("others") ){
								marbean		=	new MasterAllergyReactionsTbl();
								marbean.setReactionId(Integer.parseInt(request.getParameter("reactionId"+i)));
							}else{
								if(request.getParameter("reaction"+i)!=null && !request.getParameter("reaction"+i).equals("")){
									bean.setAllergyReactionRemarks(request.getParameter("reaction"+i));
								}
							}bean.setMasterAllergyReactionsTbl(marbean);
							
							if(request.getParameter("status"+i)!=null && !request.getParameter("status"+i).equalsIgnoreCase("") ) {
								bean.setStatus(request.getParameter("status"+i));
							}
							if(request.getParameter("datee"+i)!=null){
								String xdate=request.getParameter("datee"+i);
								bean.setRecordedDate(Dateformate.parse(xdate));
							}
							if(request.getParameter("timee"+i)!=null && !request.getParameter("timee"+i).equalsIgnoreCase("") ) {
								bean.setRecordedTime(request.getParameter("timee"+i));
							}
							if(request.getParameter("remarkss"+i)!=null && !request.getParameter("remarkss"+i).equalsIgnoreCase("") ) {//Added by spandana for remarks field
								bean.setRemarks(request.getParameter("remarkss"+i));
							}else {
								bean.setRemarks("");
							}
							flage		 			=	dao.chekAvailable(bean);
						}
					}
				}
			}//close of else	
		/*	if(flage==false){   
				request.setAttribute("PatientAllergyStatus","This Patient Allergy Record already exist");						
			}else{*/
				if(dispCount!=0){
					request.setAttribute("PatientAllergyStatus","Patient Allergy Updated Successfully for " + bean.getPatientDetailsTbl().getPatientId());
				}else{
					request.setAttribute("PatientAllergyStatus","Patient Allergy Created Successfully for " + bean.getPatientDetailsTbl().getPatientId());
				}
			//}//else block close.
			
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
		}
		return mapping.findForward("success");	
	}
	
	
	public ActionForward delete(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info(":  ------------------- start delete Execution  ------------------------------     : ");
		int itemId								=	0;
		boolean flag                            =	false;
		try{
			AllergyDetailsTbl bean				=	(AllergyDetailsTbl)form;
			int length=0;
			if(request.getParameter("tablelength1")!= null && request.getParameter("tablelength1")!= "") {
				length                          = Integer.parseInt(request.getParameter("tablelength1"));
			}
			for(int i=1;i<=length;i++){
				log.info("i val----"+request.getParameter("nar"+i)+"ival----"+i);
				if(request.getParameter("nar"+i)==null ){
					if(request.getParameter("itemID"+i)!=null){
						itemId					= 	Integer.parseInt(request.getParameter("itemID"+i));
						flag						=	dao.getDeletePatientAllergy(bean.getPatientDetailsTbl(). getPatientId(),itemId);
					}
				}
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		String s								=	"";
		if(flag==false){   
			s="This Patient Allergy Record Not Deleted "+itemId;
			request.setAttribute("PatientAllergyStatus",s);						
		}else{
			s="Allergy Record Deleted Successfully "+itemId;						  
			request.setAttribute("PatientAllergyStatus",s);	
		}
		if(request.getParameter("clinicalRecord")!=null && !request.getParameter("clinicalRecord").equalsIgnoreCase("")){
			if(request.getParameter("clinicalRecord").equalsIgnoreCase("clinicalRecord")){
				request.setAttribute("purpose", "clinicalRecord");
				return mapping.findForward("success1");
			}
		}
		return mapping.findForward("success");
	}
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		return mapping.findForward("success");
	}
}