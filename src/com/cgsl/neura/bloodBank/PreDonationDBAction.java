package com.cgsl.neura.bloodBank;

import java.awt.Color;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DonorRegTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PreDonorDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","deprecation"})
public class PreDonationDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(PreDonationDBAction.class);
	Utility util						=	Utility.getInstance();
	PreDonationDAO dao						=	new PreDonationDAO();
	PreDonationServiceAction  service		=	new PreDonationServiceAction();
	SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");	
	SimpleDateFormat sdf2				=	new SimpleDateFormat(util.getDateFormat());	
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			PreDonorDetailsTbl bean             = 	(PreDonorDetailsTbl)form;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			DonorRegTbl donorBean               =	null;
			PatientDetailsTbl patBean			=	null;
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				if(request.getParameter("donorId")!=null && !request.getParameter("donorId").equals("")){
					donorBean	=	new DonorRegTbl();
					donorBean.setDonorId(request.getParameter("donorId"));
				}
				bean.setDonorRegTbl(donorBean);
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patBean 	=	new PatientDetailsTbl();
					patBean.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(patBean);
				if(request.getParameter("isWellToday1")!=null && request.getParameter("isWellToday1").equals("yes")){
					bean.setIsWellToday1("1");
				}else{
					bean.setIsWellToday1("0");
				}
				if(request.getParameter("isSomethingEat2")!=null && request.getParameter("isSomethingEat2").equals("yes")){
					bean.setIsSomethingEat2("1");
				}else{
					bean.setIsSomethingEat2("0");
				}
				if(request.getParameter("pregnant11")!=null && request.getParameter("pregnant11").equals("yes")){
					bean.setPregnant11("1");
				}else{
					bean.setPregnant11("0");
				}
				if(request.getParameter("menstruation11")!=null && request.getParameter("menstruation11").equals("yes")){
					bean.setMenstruation11("1");
				}else{
					bean.setMenstruation11("0");
				}
				if(request.getParameter("abnormalTests12")!=null && request.getParameter("abnormalTests12").equals("yes")){
					bean.setAbnormalTests12("1");
				}else{
					bean.setAbnormalTests12("0");
				}
				if(request.getParameter("steriods8")!=null && request.getParameter("steriods8").equals("yes")){
					bean.setSteriods8("1");
				}else{
					bean.setSteriods8("0");
				}
				if(request.getParameter("major10")!=null && request.getParameter("major10").equals("yes")){
					bean.setMajor10("1");
				}else{
					bean.setMajor10("0");
				}
				if(request.getParameter("isSleepWell3")!=null && request.getParameter("isSleepWell3").equals("yes")){
					bean.setIsSleepWell3("1");
				}else{
					bean.setIsSleepWell3("0");
				}if(request.getParameter("isAnyReasonEffctd4")!=null && request.getParameter("isAnyReasonEffctd4").equals("yes")){
					bean.setIsAnyReasonEffctd4("1");
				}else{
					bean.setIsAnyReasonEffctd4("0");
				}
				if(request.getParameter("unExpWghtLoss5")!=null && request.getParameter("unExpWghtLoss5").equals("yes")){
					bean.setUnExpWghtLoss5("1");
				}else{
					bean.setUnExpWghtLoss5("0");
				}
				if(request.getParameter("swollenGlnds5")!=null && request.getParameter("swollenGlnds5").equals("yes")){
					bean.setSwollenGlnds5("1");
				}else{
					bean.setSwollenGlnds5("0");
				}
				if(request.getParameter("repDiarrhoa5")!=null && request.getParameter("repDiarrhoa5").equals("yes")){
					bean.setRepDiarrhoa5("1");
				}else{
					bean.setRepDiarrhoa5("0");
				}
				if(request.getParameter("contLowFever5")!=null && request.getParameter("contLowFever5").equals("yes")){
					bean.setContLowFever5("1");
				}else{
					bean.setContLowFever5("0");
				}
				if(request.getParameter("none5")!=null && request.getParameter("none5").equals("yes")){
					bean.setNone5("1");
				}else{
					bean.setNone5("0");
				}
				if(request.getParameter("heart7")!=null && request.getParameter("heart7").equals("yes")){
					bean.setHeart7("1");
				}else{
					bean.setHeart7("0");
				}
				if(request.getParameter("lung7")!=null && request.getParameter("lung7").equals("yes")){
					bean.setLung7("1");
				}else{
					bean.setLung7("0");
				}
				if(request.getParameter("kidney7")!=null && request.getParameter("kidney7").equals("yes")){
					bean.setKidney7("1");
				}else{
					bean.setKidney7("0");
				}
				if(request.getParameter("cancer7")!=null && request.getParameter("cancer7").equals("yes")){
					bean.setCancer7("1");
				}else{
					bean.setCancer7("0");
				}
				if(request.getParameter("typhoid7")!=null && request.getParameter("typhoid7").equals("yes")){
					bean.setTyphoid7("1");
				}else{
					bean.setTyphoid7("0");
				}
				if(request.getParameter("epilepsy7")!=null && request.getParameter("epilepsy7").equals("yes")){
					bean.setEpilepsy7("1");
				}else{
					bean.setEpilepsy7("0");
				}
				if(request.getParameter("diabates7")!=null && request.getParameter("diabates7").equals("yes")){
					bean.setDiabates7("1");
				}else{
					bean.setDiabates7("0");
				}
				if(request.getParameter("tuber7")!=null && request.getParameter("tuber7").equals("yes")){
					bean.setTuber7("1");
				}else{
					bean.setTuber7("0");
				}
				if(request.getParameter("faint7")!=null && request.getParameter("faint7").equals("yes")){
					bean.setFaint7("1");
				}else{
					bean.setFaint7("0");
				}
				if(request.getParameter("abBleed7")!=null && request.getParameter("abBleed7").equals("yes")){
					bean.setAbBleed7("1");
				}else{
					bean.setAbBleed7("0");
				}
				if(request.getParameter("sexTrans7")!=null && request.getParameter("sexTrans7").equals("yes")){
					bean.setSexTrans7("1");
				}else{
					bean.setSexTrans7("0");
				}
				if(request.getParameter("hepititis7")!=null && request.getParameter("hepititis7").equals("yes")){
					bean.setHepititis7("1");
				}else{
					bean.setHepititis7("0");
				}
				if(request.getParameter("allergic7")!=null && request.getParameter("allergic7").equals("yes")){
					bean.setAllergic7("1");
				}else{
					bean.setAllergic7("0");
				}
				if(request.getParameter("juandice7")!=null && request.getParameter("juandice7").equals("yes")){
					bean.setJuandice7("1");
				}else{
					bean.setJuandice7("0");
				}
				if(request.getParameter("malaria7")!=null && request.getParameter("malaria7").equals("yes")){
					bean.setMalaria7("1");
				}else{
					bean.setMalaria7("0");
				}
				
				if(request.getParameter("chronic7")!=null && request.getParameter("chronic7").equals("yes")){
					bean.setChronic7("1");
				}else{
					bean.setChronic7("0");
				}
				if(request.getParameter("polycyt7")!=null && request.getParameter("polycyt7").equals("yes")){
					bean.setPolycyt7("1");
				}else{
					bean.setPolycyt7("0");
				}
				if(request.getParameter("asthma7")!=null && request.getParameter("asthma7").equals("yes")){
					bean.setAsthma7("1");
				}else{
					bean.setAsthma7("0");
				}
				if(request.getParameter("leprocy7")!=null && request.getParameter("leprocy7").equals("yes")){
					bean.setLeprocy7("1");
				}else{
					bean.setLeprocy7("0");
				}
				if(request.getParameter("schizop7")!=null && request.getParameter("schizop7").equals("yes")){
					bean.setSchizop7("1");
				}else{
					bean.setSchizop7("0");
				}
				if(request.getParameter("endocrine7")!=null && request.getParameter("endocrine7").equals("yes")){
					bean.setEndocrine7("1");
				}else{
					bean.setEndocrine7("0");
				}
				if(request.getParameter("g6pd7")!=null && request.getParameter("g6pd7").equals("yes")){
					bean.setG6pd7("1");
				}else{
					bean.setG6pd7("0");
				}
				
				
				
				
				if(request.getParameter("aspirin8")!=null && request.getParameter("aspirin8").equals("yes")){
					bean.setAspirin8("1");
				}else{
					bean.setAspirin8("0");
				}
				if(request.getParameter("antibiotic8")!=null && request.getParameter("antibiotic8").equals("yes")){
					bean.setAntibiotic8("1");
				}else{
					bean.setAntibiotic8("0");
				}
				if(request.getParameter("minor10")!=null && request.getParameter("minor10").equals("yes")){
					bean.setMinor10("1");
				}else{
					bean.setMinor10("0");
				}
				if(request.getParameter("steriods8")!=null && request.getParameter("steriods8").equals("yes")){
					bean.setSteriods8("1");
				}else{
					bean.setSteriods8("0");
				}
				
				if(request.getParameter("dogBiteRabis")!=null && request.getParameter("dogBiteRabis").equals("yes")){
					bean.setDogBiteRabis("1");
				}else{
					bean.setDogBiteRabis("0");
				}
				if(request.getParameter("syphilis")!=null && request.getParameter("syphilis").equals("yes")){
					bean.setSyphilis("1");
				}else{
					bean.setSyphilis("0");
				}
				if(request.getParameter("blood10")!=null && request.getParameter("blood10").equals("yes")){
					bean.setBlood10("1");
				}else{
					bean.setBlood10("0");
				}
				if(request.getParameter("abortion11")!=null && request.getParameter("abortion11").equals("yes")){
					bean.setAbortion11("1");
				}else{
					bean.setAbortion11("0");
				}
				if(request.getParameter("steriods8")!=null && request.getParameter("steriods8").equals("yes")){
					bean.setSteriods8("1");
				}else{
					bean.setSteriods8("0");
				}
				if(request.getParameter("child11")!=null && request.getParameter("child11").equals("yes")){
					bean.setChild11("1");
				}else{
					bean.setChild11("0");
				}
				if(request.getParameter("donAccptDonate")!=null && request.getParameter("donAccptDonate").equals("yes")){
					bean.setDonAccptDonate("1");
				}else{
					bean.setDonAccptDonate("0");
				}
				if(request.getParameter("tatooing6")!=null && request.getParameter("tatooing6").equals("Tatooing")){
					bean.setTatooing6("1");
				}else{
					bean.setTatooing6("0");
				}
				if(request.getParameter("earPiecing6")!=null && request.getParameter("earPiecing6").equals("EarPiercing")){
					bean.setEarPiecing6("1");
				}else{
					bean.setEarPiecing6("0");
				}
				if(request.getParameter("dentalExtraction6")!=null && request.getParameter("dentalExtraction6").equals("DentalExtraction")){
					bean.setDentalExtraction6("1");
				}else{
					bean.setDentalExtraction6("0");
				}
				if(request.getParameter("none6")!=null && request.getParameter("none6").equals("Noneofthese")){
					bean.setNone6("1");
				}else{
					bean.setNone6("0");
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl());
		    	String id			    =	"";
		    	boolean saveflag	=	false;
			    synchronized (this) {
			    	int year 							=	 Calendar.getInstance().get(Calendar.YEAR);
			    	int month							=    (Calendar.getInstance().get(Calendar.MONTH))+1;
					long serverTime 					=	 System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	 new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					if(request.getParameter("typeOfBloodCollect")!=null && request.getParameter("typeOfBloodCollect")!=""){
						//String bloodType=request.getParameter("typeOfBloodCollect").toLowerCase();
						String bloodType=request.getParameter("typeOfBloodCollect");
						if(bloodType.toLowerCase().contains(("WHO").toLowerCase())){							
							id =service.getCurrentRunningNumberPreDonorRegistration(2475,year,month,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							}
						else if(bloodType.toLowerCase().contains(("single").toLowerCase())){
							id =service.getCurrentRunningNumberPreDonorRegistration(2475,year,month,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							//id =service.getCurrentRunningNumberPreDonorRegistration(2474,year,month,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							}
					}
					if(id!=null && !id.equals("")){
						bean.setPreDonorId(id);
						saveflag	=	dao.save(bean);
						if(saveflag){
							String prDnId = printPreDonorWl(bean, request);
							request.setAttribute("prDnId",prDnId);
							request.setAttribute("status","Successfully Generated  PreDonationID "+id);
							request.setAttribute("preDonationId", id);
						}else{
							request.setAttribute("status","Failed to do PreDonationID");
						}
					}else{
						request.setAttribute("status","Failed to generate PreDonationID");
					}
			    }//syncronize.....
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
     }
	 
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {
			PreDonorDetailsTbl bean             = 	(PreDonorDetailsTbl)form;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DonorRegTbl donorBean               =	null;
				PatientDetailsTbl patBean			=	null;
				HttpSession session				=	request.getSession(false);
				if(request.getParameter("preDonorId")!=null && !request.getParameter("preDonorId").equals("")){
					bean.setPreDonorId(request.getParameter("preDonorId"));
				}
				if(request.getParameter("donorId")!=null && !request.getParameter("donorId").equals("")){
					donorBean	=	new DonorRegTbl();
					donorBean.setDonorId(request.getParameter("donorId"));
				}
				bean.setDonorRegTbl(donorBean);
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patBean 	=	new PatientDetailsTbl();
					patBean.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(patBean);
				if(request.getParameter("isWellToday1")!=null && request.getParameter("isWellToday1").equals("yes")){
					bean.setIsWellToday1("1");
				}else{
					bean.setIsWellToday1("0");
				}
				if(request.getParameter("isSomethingEat2")!=null && request.getParameter("isSomethingEat2").equals("yes")){
					bean.setIsSomethingEat2("1");
				}else{
					bean.setIsSomethingEat2("0");
				}
				if(request.getParameter("pregnant11")!=null && request.getParameter("pregnant11").equals("yes")){
					bean.setPregnant11("1");
				}else{
					bean.setPregnant11("0");
				}
				if(request.getParameter("menstruation11")!=null && request.getParameter("menstruation11").equals("yes")){
					bean.setMenstruation11("1");
				}else{
					bean.setMenstruation11("0");
				}
				if(request.getParameter("abnormalTests12")!=null && request.getParameter("abnormalTests12").equals("yes")){
					bean.setAbnormalTests12("1");
				}else{
					bean.setAbnormalTests12("0");
				}
				if(request.getParameter("steriods8")!=null && request.getParameter("steriods8").equals("yes")){
					bean.setSteriods8("1");
				}else{
					bean.setSteriods8("0");
				}
				if(request.getParameter("major10")!=null && request.getParameter("major10").equals("yes")){
					bean.setMajor10("1");
				}else{
					bean.setMajor10("0");
				}
				if(request.getParameter("isSleepWell3")!=null && request.getParameter("isSleepWell3").equals("yes")){
					bean.setIsSleepWell3("1");
				}else{
					bean.setIsSleepWell3("0");
				}if(request.getParameter("isAnyReasonEffctd4")!=null && request.getParameter("isAnyReasonEffctd4").equals("yes")){
					bean.setIsAnyReasonEffctd4("1");
				}else{
					bean.setIsAnyReasonEffctd4("0");
				}
				if(request.getParameter("unExpWghtLoss5")!=null && request.getParameter("unExpWghtLoss5").equals("yes")){
					bean.setUnExpWghtLoss5("1");
				}else{
					bean.setUnExpWghtLoss5("0");
				}
				if(request.getParameter("swollenGlnds5")!=null && request.getParameter("swollenGlnds5").equals("yes")){
					bean.setSwollenGlnds5("1");
				}else{
					bean.setSwollenGlnds5("0");
				}
				if(request.getParameter("repDiarrhoa5")!=null && request.getParameter("repDiarrhoa5").equals("yes")){
					bean.setRepDiarrhoa5("1");
				}else{
					bean.setRepDiarrhoa5("0");
				}
				if(request.getParameter("contLowFever5")!=null && request.getParameter("contLowFever5").equals("yes")){
					bean.setContLowFever5("1");
				}else{
					bean.setContLowFever5("0");
				}
				if(request.getParameter("none5")!=null && request.getParameter("none5").equals("yes")){
					bean.setNone5("1");
				}else{
					bean.setNone5("0");
				}
				if(request.getParameter("heart7")!=null && request.getParameter("heart7").equals("yes")){
					bean.setHeart7("1");
				}else{
					bean.setHeart7("0");
				}
				if(request.getParameter("lung7")!=null && request.getParameter("lung7").equals("yes")){
					bean.setLung7("1");
				}else{
					bean.setLung7("0");
				}
				if(request.getParameter("kidney7")!=null && request.getParameter("kidney7").equals("yes")){
					bean.setKidney7("1");
				}else{
					bean.setKidney7("0");
				}
				if(request.getParameter("cancer7")!=null && request.getParameter("cancer7").equals("yes")){
					bean.setCancer7("1");
				}else{
					bean.setCancer7("0");
				}
				if(request.getParameter("typhoid7")!=null && request.getParameter("typhoid7").equals("yes")){
					bean.setTyphoid7("1");
				}else{
					bean.setTyphoid7("0");
				}
				if(request.getParameter("epilepsy7")!=null && request.getParameter("epilepsy7").equals("yes")){
					bean.setEpilepsy7("1");
				}else{
					bean.setEpilepsy7("0");
				}
				if(request.getParameter("diabates7")!=null && request.getParameter("diabates7").equals("yes")){
					bean.setDiabates7("1");
				}else{
					bean.setDiabates7("0");
				}
				if(request.getParameter("tuber7")!=null && request.getParameter("tuber7").equals("yes")){
					bean.setTuber7("1");
				}else{
					bean.setTuber7("0");
				}
				if(request.getParameter("faint7")!=null && request.getParameter("faint7").equals("yes")){
					bean.setFaint7("1");
				}else{
					bean.setFaint7("0");
				}
				if(request.getParameter("abBleed7")!=null && request.getParameter("abBleed7").equals("yes")){
					bean.setAbBleed7("1");
				}else{
					bean.setAbBleed7("0");
				}
				if(request.getParameter("sexTrans7")!=null && request.getParameter("sexTrans7").equals("yes")){
					bean.setSexTrans7("1");
				}else{
					bean.setSexTrans7("0");
				}
				if(request.getParameter("hepititis7")!=null && request.getParameter("hepititis7").equals("yes")){
					bean.setHepititis7("1");
				}else{
					bean.setHepititis7("0");
				}
				if(request.getParameter("allergic7")!=null && request.getParameter("allergic7").equals("yes")){
					bean.setAllergic7("1");
				}else{
					bean.setAllergic7("0");
				}
				if(request.getParameter("juandice7")!=null && request.getParameter("juandice7").equals("yes")){
					bean.setJuandice7("1");
				}else{
					bean.setJuandice7("0");
				}
				if(request.getParameter("malaria7")!=null && request.getParameter("malaria7").equals("yes")){
					bean.setMalaria7("1");
				}else{
					bean.setMalaria7("0");
				}
				
				
				
				if(request.getParameter("chronic7")!=null && request.getParameter("chronic7").equals("yes")){
					bean.setChronic7("1");
				}else{
					bean.setChronic7("0");
				}
				if(request.getParameter("polycyt7")!=null && request.getParameter("polycyt7").equals("yes")){
					bean.setPolycyt7("1");
				}else{
					bean.setPolycyt7("0");
				}
				if(request.getParameter("asthma7")!=null && request.getParameter("asthma7").equals("yes")){
					bean.setAsthma7("1");
				}else{
					bean.setAsthma7("0");
				}
				if(request.getParameter("leprocy7")!=null && request.getParameter("leprocy7").equals("yes")){
					bean.setLeprocy7("1");
				}else{
					bean.setLeprocy7("0");
				}
				if(request.getParameter("schizop7")!=null && request.getParameter("schizop7").equals("yes")){
					bean.setSchizop7("1");
				}else{
					bean.setSchizop7("0");
				}
				if(request.getParameter("endocrine7")!=null && request.getParameter("endocrine7").equals("yes")){
					bean.setEndocrine7("1");
				}else{
					bean.setEndocrine7("0");
				}
				if(request.getParameter("g6pd7")!=null && request.getParameter("g6pd7").equals("yes")){
					bean.setG6pd7("1");
				}else{
					bean.setG6pd7("0");
				}
				if(request.getParameter("aspirin8")!=null && request.getParameter("aspirin8").equals("yes")){
					bean.setAspirin8("1");
				}else{
					bean.setAspirin8("0");
				}
				if(request.getParameter("antibiotic8")!=null && request.getParameter("antibiotic8").equals("yes")){
					bean.setAntibiotic8("1");
				}else{
					bean.setAntibiotic8("0");
				}
				if(request.getParameter("minor10")!=null && request.getParameter("minor10").equals("yes")){
					bean.setMinor10("1");
				}else{
					bean.setMinor10("0");
				}
				if(request.getParameter("steriods8")!=null && request.getParameter("steriods8").equals("yes")){
					bean.setSteriods8("1");
				}else{
					bean.setSteriods8("0");
				}
				
				if(request.getParameter("dogBiteRabis")!=null && request.getParameter("dogBiteRabis").equals("yes")){
					bean.setDogBiteRabis("1");
				}else{
					bean.setDogBiteRabis("0");
				}
				if(request.getParameter("syphilis")!=null && request.getParameter("syphilis").equals("yes")){
					bean.setSyphilis("1");
				}else{
					bean.setSyphilis("0");
				}
				
				if(request.getParameter("blood10")!=null && request.getParameter("blood10").equals("yes")){
					bean.setBlood10("1");
				}else{
					bean.setBlood10("0");
				}
				if(request.getParameter("abortion11")!=null && request.getParameter("abortion11").equals("yes")){
					bean.setAbortion11("1");
				}else{
					bean.setAbortion11("0");
				}
				if(request.getParameter("steriods8")!=null && request.getParameter("steriods8").equals("yes")){
					bean.setSteriods8("1");
				}else{
					bean.setSteriods8("0");
				}
				if(request.getParameter("child11")!=null && request.getParameter("child11").equals("yes")){
					bean.setChild11("1");
				}else{
					bean.setChild11("0");
				}
				if(request.getParameter("donAccptDonate")!=null && request.getParameter("donAccptDonate").equals("yes")){
					bean.setDonAccptDonate("1");
				}else{
					bean.setDonAccptDonate("0");
				}
				if(request.getParameter("tatooing6")!=null && request.getParameter("tatooing6").equals("Tatooing")){
					bean.setTatooing6("1");
				}else{
					bean.setTatooing6("0");
				}
				if(request.getParameter("earPiecing6")!=null && request.getParameter("earPiecing6").equals("EarPiercing")){
					bean.setEarPiecing6("1");
				}else{
					bean.setEarPiecing6("0");
				}
				if(request.getParameter("dentalExtraction6")!=null && request.getParameter("dentalExtraction6").equals("DentalExtraction")){
					bean.setDentalExtraction6("1");
				}else{
					bean.setDentalExtraction6("0");
				}
				if(request.getParameter("none6")!=null && request.getParameter("none6").equals("Noneofthese")){
					bean.setNone6("1");
				}else{
					bean.setNone6("0");
				}
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdf1.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					bean.setGeneratedTime(sdf.parse(request.getParameter("genTime")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl());
				String id			    =	"";
		    	boolean updateflag	=	false;
		    	long serverTime 					=	 System.currentTimeMillis(); // Get current server time.
		    	java.util.Date resultdate 			=	 new java.util.Date(serverTime);
		    	bean.setUpdatedBy(genBy);
		    	bean.setUpdatedTime(resultdate);
		    	updateflag	= util.update(bean);
		    	if(updateflag){
		    		String prDnId = printPreDonorWl(bean, request);
					request.setAttribute("prDnId",prDnId);
		    		request.setAttribute("status","Successfully Updated PreDonationID "+bean.getPreDonorId());
		    	//	request.setAttribute("preDonationId", id);
		    	}else{
		    		request.setAttribute("status","Failed to Update PreDonationID");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
     }
	
	public ActionForward searchPreDonor(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPreDonor(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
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
			int k=1;
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//donor Id
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//donor name
				String donorName="";
				if(ed[1]!=null){
					donorName =ed[1].toString();
				}
				if(ed[2]!=null){
					if(donorName.equalsIgnoreCase("")){
						donorName=ed[2].toString();
					}else{
						donorName=donorName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(donorName));
				// pre donor id
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[4]!=null){
					String age = util.convertDatetoAge(sdf2.format((Date)ed[4]));
					row.add(new JsonPrimitive(age));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient gender
				if(ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//blood group
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//generated by
				if(ed[7] !=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// generated date
				if(ed[8] != null && !ed[8].equals("")) {
					row.add(new JsonPrimitive(sdf1.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				k++;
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
	 
	 public ActionForward displayPreDonation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				DonorRegTbl dreg              	=	new DonorRegTbl();
				if(request.getParameter("donorId")!=null && !request.getParameter("donorId").equals("")){
					dreg		=	(DonorRegTbl) util.getObject("DonorRegTbl", "donorId", request.getParameter("donorId"), 0, 0);
				}
				request.setAttribute("donorBean", dreg);
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
			return mapping.findForward("display");
	 }
	 
	 public ActionForward displayDonor(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				PreDonorDetailsTbl dreg              	=	new PreDonorDetailsTbl();
				if(request.getParameter("preDonorId")!=null && !request.getParameter("preDonorId").equals("")){
					dreg		=	(PreDonorDetailsTbl) util.getObject("PreDonorDetailsTbl", "preDonorId", request.getParameter("preDonorId"), 0, 0);
				}
				request.setAttribute("preBean", dreg);
				request.setAttribute("buttonText","update");
			}catch(Exception e){
				log.error(e);
				return mapping.findForward("success");
			}
			return mapping.findForward("display");
	 }
	 
	 public ActionForward searchPreDonorRegWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1		=	request.getParameter("fromDate");
			String toDate1			=	request.getParameter("toDate");
			Date fromDate			=	null;
			Date toDate				=	null;
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchPreDonorRegWl(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
			list					=	ep.getObjects();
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
				int k=1;
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					//donor Id
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//donor name
					String donorName="";
					if(ed[1]!=null){
						donorName =ed[1].toString();
					}
					if(ed[2]!=null){
						if(donorName.equalsIgnoreCase("")){
							donorName=ed[2].toString();
						}else{
							donorName=donorName+" "+ed[2].toString();
						}
					}
					row.add(new JsonPrimitive(donorName));
					//patient age
					if(ed[3]!=null){
						String age = util.convertDatetoAge(sdf2.format((Date)ed[3]));
						row.add(new JsonPrimitive(age));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient gender
					if(ed[4]!=null){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed[5]!=null){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//blood group
					if(ed[6] !=null){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated by
					if(ed[7] !=null){
						row.add(new JsonPrimitive(sdf1.format((Date)ed[7])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// generated date
					if(ed[8] != null) {
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed[9] !=null){
						row.add(new JsonPrimitive(sdf1.format((Date)ed[9])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					k++;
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
	 //Added By Divya
	 public String printPreDonorWl(PreDonorDetailsTbl bean, HttpServletRequest request) throws DocumentException, FileNotFoundException {
			String preDonorId = "";
			String isWellToday1="";
			String isSomethingEat2="";
			String isSleepWell3 ="";
			String isAnyReasonEffctd4="";
			String unExpWghtLoss5="";
			String swollenGlnds5="";
			String repdiarrhoa5="";
			String conLowFever5="";
			String tatooing6="";
			String earPiecing6="";
			String dentalExtraction6="";
			String heart7="";
			String lung7="";
			String kidney7="";
			String cancer7="";
			String typhoid7="";
			String epilepsy7="";
			String diabates7="";
			String tuber7="";
			String faint7="";
			String abBleed7="";
			String sexTrans7="";
			String hepititis7="";
			String allergic7="";
			String juandice7="";
			String malaria7="";
			
			//Added By Dharani
			String chronic7="";
			String polycyt7="";
			String asthma7="";
			String leprocy7="";
			String schizop7="";
			String endocrine7="";
			String g6pd7="";
			
			
			String antiBiotic8="";
			String aspirin8="";
			String alcohol8="";
			String steriods8="";
	    	String major10="";
			String minor10="";
			String blood10="";
			String vaccinations="";
			String abnormalTests12="";
			String pregnant11="";
			String abortion11="";
			String child11="";
			try {
				preDonorId = bean.getPreDonorId();
				DonorRegTbl donorDetailBean=new DonorRegTbl();
				if(bean.getDonorRegTbl()!=null&&bean.getDonorRegTbl().getDonorId()!=null&&!bean.getDonorRegTbl().getDonorId().equals("")){
				    donorDetailBean	=(DonorRegTbl) dao.getDonorRegTbl("DonorRegTbl", "donorId", bean.getDonorRegTbl().getDonorId());
				}
				if(bean.getIsWellToday1().equals("1")){
					isWellToday1="Yes";
				}
				else{
					isWellToday1="No";
				}
				
				if(bean.getSwollenGlnds5().equals("1")){
					swollenGlnds5="Yes";
				}else{
					swollenGlnds5="No";
				}
				if(bean.getIsSomethingEat2().equals("1")){
					isSomethingEat2="Yes";
				}else{
					isSomethingEat2="No";
				}
				if(bean.getIsSleepWell3().equals("1")){
					isSleepWell3="Yes";
				}else{
					isSleepWell3="No";
				}
				if(bean.getIsAnyReasonEffctd4().equals("1")){
					isAnyReasonEffctd4="Yes";
				}else{
					isAnyReasonEffctd4="No";
				}
				if(bean.getUnExpWghtLoss5().equals("1")){
					unExpWghtLoss5="Yes";
				}else{
					unExpWghtLoss5="No";
				}
				if(bean.getRepDiarrhoa5().equals("1")){
					repdiarrhoa5="Yes";
				}else{
					repdiarrhoa5="No";
				}
				if(bean.getContLowFever5().equals("1")){
					conLowFever5="Yes";
				}else{
					conLowFever5="No";
				}
				if(bean.getNone5().equals("1")){
				}else{
				}
				if(bean.getTatooing6().equals("1")){
					tatooing6="Yes";
				}else{
					tatooing6="No";
				}
				if(bean.getEarPiecing6().equals("1")){
					earPiecing6="Yes";
				}else{
					earPiecing6="No";
				}
				if(bean.getDentalExtraction6().equals("1")){
					dentalExtraction6="Yes";
				}else{
					dentalExtraction6="No";
				}
				if(bean.getNone6().equals("1")){
				}else{
				}
				if(bean.getHeart7().equals("1")){
					heart7="Yes";
				}else{
					heart7="No";
				}
				if(bean.getLung7().equals("1")){
					lung7="Yes";
				}else{
					lung7="No";
				}
				if(bean.getKidney7().equals("1")){
					kidney7="Yes";
				}else{
					kidney7="No";
				}
				if(bean.getCancer7().equals("1")){
					cancer7="Yes";
				}else{
					cancer7="No";
				}
				if(bean.getTyphoid7().equals("1")){
					typhoid7="Yes";
				}else{
					typhoid7="No";
				}
				if(bean.getEpilepsy7().equals("1")){
					epilepsy7="Yes";
				}else{
					epilepsy7="No";
				}
				if(bean.getDiabates7().equals("1")){
					diabates7="Yes";
				}else{
					diabates7="No";
				}
				if(bean.getTuber7().equals("1")){
					tuber7="Yes";
				}else{
					tuber7="No";
				}
				
				if(bean.getFaint7().equals("1")){
					faint7="Yes";
				}else{
					faint7="No";
				}
				if(bean.getAbBleed7().equals("1")){
					abBleed7="Yes";
				}else{
					abBleed7="No";
				}
				if(bean.getSexTrans7().equals("1")){
					sexTrans7="Yes";
				}else{
					sexTrans7="No";
				}
				if(bean.getHepititis7().equals("1")){
					hepititis7="Yes";
				}else{
					hepititis7="No";
				}
				if(bean.getAllergic7().equals("1")){
					allergic7="Yes";
				}else{
					allergic7="No";
				}
				if(bean.getJuandice7().equals("1")){
					juandice7="Yes";
				}else{
					juandice7="No";
				}
				
				if(bean.getMalaria7().equals("1")){
					malaria7="Yes";
				}else{
					malaria7="No";
				}
				
				if(bean.getChronic7().equals("1")){
					chronic7="Yes";
				}else{
					chronic7="No";
				}
				if(bean.getPolycyt7().equals("1")){
					polycyt7="Yes";
				}else{
					polycyt7="No";
				}
				if(bean.getAsthma7().equals("1")){
					asthma7="Yes";
				}else{
					asthma7="No";
				}
				if(bean.getLeprocy7().equals("1")){
					leprocy7="Yes";
				}else{
					leprocy7="No";
				}
				if(bean.getSchizop7().equals("1")){
					schizop7="Yes";
				}else{
					schizop7="No";
				}
				if(bean.getEndocrine7().equals("1")){
					endocrine7="Yes";
				}else{
					endocrine7="No";
				}
				if(bean.getG6pd7().equals("1")){
					g6pd7="Yes";
				}else{
					g6pd7="No";
				}
				
				if(bean.getAntibiotic8().equals("1")){
					antiBiotic8="Yes";
				}else{
					antiBiotic8="No";
				}
				if(bean.getAspirin8().equals("1")){
					aspirin8="Yes";
				}else{
					aspirin8="No";
				}
				if(bean.getAlcohol8()!=null && bean.getAlcohol8().equals("1")){
					alcohol8="Yes";
				}else{
					alcohol8="No";
				}
				if(bean.getSteriods8()!=null && bean.getSteriods8().equals("1")){
					steriods8="Yes";
				}else{
					steriods8="No";
				}
			/*	if(bean.getImmensedVacinated9()!=null && bean.getImmensedVacinated9().equals("1")){
					immensedVacinated9="Yes";
				}else{
					immensedVacinated9="No";
				}*/
				if(bean.getDogBiteRabis().equals("1")){
				}else{
				}
				if(bean.getSyphilis().equals("1")){
				}else{
				}
				if(bean.getMajor10().equals("1")){
					major10="Yes";
				}else{
					major10="No";
				}
				if(bean.getMinor10().equals("1")){
					minor10="Yes";
				}else{
					minor10="No";
				}
				if(bean.getBlood10().equals("1")){
					blood10="Yes";
				}else{
					blood10="No";
				}
				if(bean.getPregnant11().equals("1")){
					pregnant11="Yes";
				}else{
					pregnant11="No";
				}
				if(bean.getAbortion11().equals("1")){
					abortion11="Yes";
				}else{
					abortion11="No";
				}
				
			    if(bean.getChild11().equals("1")){
					child11="Yes";
				}else{
					child11="No";
				}
			    
			    if(bean.getMenstruation11().equals("1")){
				}else{
				}
			    if(bean.getAbnormalTests12().equals("1")){
			    	abnormalTests12="Yes";
				}else{
					abnormalTests12="No";
				}
			  
				Utility util = Utility.getInstance();
			    String bloodGrp = "";
			    if(donorDetailBean.getMasterBloodGroupTbl()!=null){
			    	bloodGrp = donorDetailBean.getMasterBloodGroupTbl().getBloodGroupDesc();
			    }
			    String age = "";
			    if(donorDetailBean.getDob()!=null){
			    	age =  util.convertDatetoAge(sdf2.format(new SimpleDateFormat("yyyy-MM-dd").parse(donorDetailBean.getDob().toString())));
			    }
			    String gender = "";
			    if(donorDetailBean.getMasterGenderTbl()!=null){
			    	gender = donorDetailBean.getMasterGenderTbl().getGenderDesc();
			    }
			    String donorType= "";
			    if(bean.getDonorType()!=null){
			    	donorType = bean.getDonorType();
			    }
				Document document = new Document(PageSize.A4, 7, 7, 10, 10);
				String str = request.getSession().getServletContext().getRealPath("/");
				str = str+"/Prints/PatientBloodChallan"+preDonorId+".pdf";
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
				Paragraph pForm			=	new Paragraph("Annexure - VII",FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
				Paragraph pForm1			=	new Paragraph("Blood Donor Questionnaire  & Consent Form" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm1);
				document.add(new Paragraph("\n"));
				int a[] = {200};
				PdfPTable headerTable = new PdfPTable(1);
				headerTable.setWidths(a);
				headerTable.setWidthPercentage(90);
				headerTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				PdfPCell a0 =	new PdfPCell(new Paragraph("Name and address of the Blood Bank :- \t \t \t \t \t \t  Drug License No - DL-002-MB/SLA/CLAA/WB/HQ\n "+util.getHospitalFullName()+"HOSPITALS BLOOD CENTRE "+util.getStreetAddress()+"; "+util.getMainAddress()+"  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				headerTable.addCell(a0);
				document.add(headerTable);
				document.add(new Paragraph("\n"));
				
				float[] widths={0.28f,0.35f,0.25f,0.35f,0.25f,0.20f};
				PdfPTable table = new PdfPTable(widths);
				table.setWidthPercentage(90);
				Paragraph a1 =	new Paragraph("Donor Id :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph a2 =	new  Paragraph(""+donorDetailBean.getDonorId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph a3 =	new Paragraph("Donor Name:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph a4 =	new  Paragraph(""+donorDetailBean.getFirstName().toUpperCase()+" "+ donorDetailBean.getLastName().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph a5 =	new Paragraph("Blood Group:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph a6 =	new  Paragraph(""+bloodGrp,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				table.addCell(a5);
				table.addCell(a6);
				Paragraph b1 =new  Paragraph("Age :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph b2 =new  Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph b3 =new  Paragraph("Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph b4 =new  Paragraph(""+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph b5 =new  Paragraph("Donor Type :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph b6 =new  Paragraph(""+donorType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table.addCell(b1);
				table.addCell(b2);
				table.addCell(b3);
				table.addCell(b4);
				table.addCell(b5);
				table.addCell(b6);
				Paragraph c1 =new  Paragraph("Pre Donor Id :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c2 =new  Paragraph(""+preDonorId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c3 =new  Paragraph("Blood Unit No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c4 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c5 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c6 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table.addCell(c1);
				table.addCell(c2);
				table.addCell(c3);
				table.addCell(c4);
				table.addCell(c5);
				table.addCell(c6);
				document.add(table);
				float[] widths1={0.60f,0.10f,0.25f};
				PdfPTable table1 = new PdfPTable(widths1);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				Paragraph f1 =new  Paragraph("1.Do you feel well today?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph f2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph f3 =new  Paragraph(""+isWellToday1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(f1);
				table1.addCell(f2);
				table1.addCell(f3);
				
				Paragraph g1 =new  Paragraph("2.Do you have something to eat in the 4th hour?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph g2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph g3 =new  Paragraph(""+isSomethingEat2,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(g1);
				table1.addCell(g2);
				table1.addCell(g3);
				
				Paragraph h1 =new  Paragraph("3.Did you sleep well last night?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph h2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph h3 =new  Paragraph(""+isSleepWell3,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(h1);
				table1.addCell(h2);
				table1.addCell(h3);
				
				Paragraph j1 =new  Paragraph("4.Have you any reason to believe that you may be infected?By either of Hepatitis,Malaria,HIV/AIDS,and/or venereal diseases?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph j2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph j3 =new  Paragraph(""+isAnyReasonEffctd4,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(j1);
				table1.addCell(j2);
				table1.addCell(j3);
				
				Paragraph k1 =new  Paragraph("5.In the last 6 months do you had  any history of the following",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph k2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph k21 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(k1);
				table1.addCell(k2);
				table1.addCell(k21);
				Paragraph ab3 =new  Paragraph("a) Unexpected weight  loss",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ab22 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ab4 =new  Paragraph(""+unExpWghtLoss5,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ab3);
				table1.addCell(ab22);
				table1.addCell(ab4);
				
				Paragraph bc5 =new  Paragraph("b) Swollen glands",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph bc23 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph bc6 =new  Paragraph(""+swollenGlnds5,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(bc5);
				table1.addCell(bc23);
				table1.addCell(bc6);
				
				Paragraph cd7 =new  Paragraph("c) Repeated Diarrhoea",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph cd24 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph cd8 =new  Paragraph(""+repdiarrhoa5,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(cd7);
				table1.addCell(cd24);
				table1.addCell(cd8);
				
				Paragraph de9 =new  Paragraph("d) Continuous low grade fever",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph de25 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph de10 =new  Paragraph(""+conLowFever5,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(de9);
				table1.addCell(de25);
				table1.addCell(de10);
				
				Paragraph ef1 =new  Paragraph("6.In the last 6 months have you had any ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef21 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ef1);
				table1.addCell(ef2);
				table1.addCell(ef21);
				Paragraph ef3 =new  Paragraph("a)Tattooing",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef22 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef4 =new  Paragraph(""+tatooing6,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ef3);
				table1.addCell(ef22);
				table1.addCell(ef4);
				
				Paragraph ef5 =new  Paragraph("b) Ear Piercing",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef23 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef6 =new  Paragraph(""+earPiecing6,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ef5);
				table1.addCell(ef23);
				table1.addCell(ef6);
				
				Paragraph ef7 =new  Paragraph("c)  Dental Extraction",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef24 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ef8 =new  Paragraph(""+dentalExtraction6,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ef7);
				table1.addCell(ef24);
				table1.addCell(ef8);
			
				
				Paragraph l1 =new  Paragraph("7.Do you suffer from or have any of the following diseases?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph l51 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph l58 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(l1);
				table1.addCell(l51);
				table1.addCell(l58);
				
				
				Paragraph lm3 =new  Paragraph("Heart Disease",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lm52 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lm4 =new  Paragraph(""+heart7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lm3);
				table1.addCell(lm52);
				table1.addCell(lm4);
				
				Paragraph lo5 =new  Paragraph("Lung Disease",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lo53 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lo6 =new  Paragraph(""+lung7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lo5);
				table1.addCell(lo53);
				table1.addCell(lo6);
				
				Paragraph lp7 =new  Paragraph("Kidney  Disease(last 6 months)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lp54 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lp8 =new  Paragraph(""+kidney7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lp7);
				table1.addCell(lp54);
				table1.addCell(lp8);
				
				Paragraph la9 =new  Paragraph("Cancer/Malignant Disease",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph la55 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph la10 =new  Paragraph(""+cancer7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(la9);
				table1.addCell(la55);
				table1.addCell(la10);
				
				Paragraph lb11 =new  Paragraph("Typhoid(last 15 days)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lb56 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lb12 =new  Paragraph(""+typhoid7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lb11);
				table1.addCell(lb56);
				table1.addCell(lb12);
				
				Paragraph lc13 =new  Paragraph("Epilepsy",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lc57 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lc14 =new  Paragraph(""+epilepsy7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lc13);
				table1.addCell(lc57);
				table1.addCell(lc14);
				

				Paragraph ld15 =new  Paragraph("Diabetes",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ld58 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ld16 =new  Paragraph(""+diabates7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ld15);
				table1.addCell(ld58);
				table1.addCell(ld16);
				
				Paragraph le17=new  Paragraph("Tuberculosis",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph le59 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph le18 =new  Paragraph(""+tuber7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(le17);
				table1.addCell(le59);
				table1.addCell(le18);
				
				Paragraph lf19 =new  Paragraph("Fainting  Spells",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lf60 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lf20 =new  Paragraph(""+faint7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));

				table1.addCell(lf19);
				table1.addCell(lf60);
				table1.addCell(lf20);
				
				Paragraph lg21 =new  Paragraph("Abnormal Bleeding tendency",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lg61 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lg22 =new  Paragraph(""+abBleed7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lg21);
				table1.addCell(lg61);
				table1.addCell(lg22);
				
				Paragraph lh23 =new  Paragraph("Sexually Trans. Diseases      ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lh62 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lh24=new  Paragraph(""+sexTrans7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lh23);
				table1.addCell(lh62);
				table1.addCell(lh24);
				
				Paragraph lj25=new  Paragraph("Hepatitis B/C(last 1 yr)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lj63 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lj26=new  Paragraph(""+hepititis7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lj25);
				table1.addCell(lj63);
				table1.addCell(lj26);
				
				Paragraph lk27 =new  Paragraph("Allergic Disease",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lk64 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lk28 =new  Paragraph(""+allergic7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(lk27);
				table1.addCell(lk64);
				table1.addCell(lk28);
				
				Paragraph ll29=new  Paragraph("Jaundice(Last 1 yr.)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ll65 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ll30=new  Paragraph(""+juandice7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ll29);
				table1.addCell(ll65);
				table1.addCell(ll30);
				
				Paragraph lm31=new  Paragraph("Malaria (3 Months)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lm66 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lm32=new  Paragraph(""+malaria7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(lm31);
				table1.addCell(lm66);
				table1.addCell(lm32);
				
				Paragraph ln33=new  Paragraph("Chronic Liver Disease",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ln67 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ln34=new  Paragraph(""+chronic7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(ln33);
				table1.addCell(ln67);
				table1.addCell(ln34);
				
				Paragraph lo35=new  Paragraph("Polycythemia Vera",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lo68 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lo36=new  Paragraph(""+polycyt7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(lo35);
				table1.addCell(lo68);
				table1.addCell(lo36);
				
				Paragraph lp37=new  Paragraph("Asthma",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lp69 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lp38=new  Paragraph(""+asthma7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(lp37);
				table1.addCell(lp69);
				table1.addCell(lp38);
				
				Paragraph lq39=new  Paragraph("Leprosy",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lq70=new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lq40=new  Paragraph(""+leprocy7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(lq39);
				table1.addCell(lq70);
				table1.addCell(lq40);
				
				Paragraph lr41=new  Paragraph("Schizophrenia",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lr71=new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lr42=new  Paragraph(""+schizop7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(lr41);
				table1.addCell(lr71);
				table1.addCell(lr42);
				
				Paragraph ls43=new  Paragraph("Endocrine Disorders",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ls72 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ls44=new  Paragraph(""+endocrine7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(ls43);
				table1.addCell(ls72);
				table1.addCell(ls44);
				
				Paragraph lt45=new  Paragraph("G6PD Deficiency",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lt73 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph lt46=new  Paragraph(""+g6pd7,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table1.addCell(lt45);
				table1.addCell(lt73);
				table1.addCell(lt46);
				
				document.add(table1);
			
				document.add(pForm);
				document.add(new Paragraph("\n"));
				document.add(pForm1);
				document.add(new Paragraph("\n"));
				document.add(headerTable);
				document.add(new Paragraph("\n"));
				document.add(table);
				
				float[] widths2={0.60f,0.10f,0.25f};
				PdfPTable table2 = new PdfPTable(widths2);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				document.add(new Paragraph("\n"));

				Paragraph ma1 =new  Paragraph("8.Are you taking or have taken any of these in the past 72 hours?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ma2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ma21 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(ma1);
				table2.addCell(ma2);
				table2.addCell(ma21);
				
				Paragraph mb3 =new  Paragraph("Antibiotics",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mb22 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mb4 =new  Paragraph(""+antiBiotic8,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(mb3);
				table2.addCell(mb22);
				table2.addCell(mb4);
				
				
				Paragraph mc5 =new  Paragraph("Aspirin",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mc6 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mc23 =new  Paragraph(""+aspirin8,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(mc5);
				table2.addCell(mc6);
				table2.addCell(mc23);
				
				Paragraph me7 =new  Paragraph("Alcohol",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph me24 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph me8 =new  Paragraph(""+alcohol8,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(me7);
				table2.addCell(me24);
				table2.addCell(me8);
				
				Paragraph mf9 =new  Paragraph(" Steroids",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mf25 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mf10 =new  Paragraph(""+steriods8,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table2.addCell(mf9);
				table2.addCell(mf25);
				table2.addCell(mf10);
				Paragraph mg10 =new  Paragraph(" Vaccinations(last 15 days) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mg26 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mg11 =new  Paragraph(""+vaccinations,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table2.addCell(mg10);
				table2.addCell(mg26);
				table2.addCell(mg11);
				
				Paragraph mh12 =new  Paragraph(" Syphilis ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mh27 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mh13 =new  Paragraph(""+vaccinations,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table2.addCell(mh12);
				table2.addCell(mh27);
				table2.addCell(mh13);
				
				Paragraph na1 =new  Paragraph("9.Is there any history of surgery or blood transfusion in the past 6 months?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph na2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph na21 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(na1);
				table2.addCell(na2);
				table2.addCell(na21);
				Paragraph nb3 =new  Paragraph("Major",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph nb22 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph nb4 =new  Paragraph(""+major10,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(nb3);
				table2.addCell(nb22);
				table2.addCell(nb4);
				
				Paragraph nc5 =new  Paragraph("Minor",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph nc23 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph nc6 =new  Paragraph(""+minor10,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(nc5);
				table2.addCell(nc23);
				table2.addCell(nc6);
				
				Paragraph nd7 =new  Paragraph("Blood Transfusion",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph nd24 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph nd8 =new  Paragraph(""+blood10,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table2.addCell(nd7);
				table2.addCell(nd24);
				table2.addCell(nd8);

				Paragraph mn1 =new  Paragraph("10.For Women Donors?  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mn2 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph mn21 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(mn1);
				table2.addCell(mn2);
				table2.addCell(mn21);
				Paragraph ee3 =new  Paragraph("a) Are you pregnant?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ee22 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ee4 =new  Paragraph(""+pregnant11,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(ee3);
				table2.addCell(ee22);
				table2.addCell(ee4);
				
				Paragraph ff5 =new  Paragraph("b) Have you had any abortion in the last 3 months?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ff23 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ff6 =new  Paragraph(""+abortion11,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(ff5);
				table2.addCell(ff23);
				table2.addCell(ff6);
				
				Paragraph pq7 =new  Paragraph("c) Do you have a child less than 1 year old?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph pq24 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph pq8 =new  Paragraph(""+child11,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table2.addCell(pq7);
				table2.addCell(pq24);
				table2.addCell(pq8);
				
			
				Paragraph ne9 =new  Paragraph("11.Would you like to be informed about any abnormal test at the address furnished by you?",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ne25 =new  Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ne10 =new  Paragraph(""+abnormalTests12,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				
				table2.addCell(ne9);
				table2.addCell(ne25);
				table2.addCell(ne10);
				document.add(table2);
				
				Paragraph pForm2 =	new Paragraph("I understand that :-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm1.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm3 =	new Paragraph("a). Blood donation is totally voluntary act and no inducement or remuneration has been offered." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm3.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm4 =	new Paragraph("b). Donation of blood/components is a medical procedure and that by donating voluntarily ,I accept the risk associated with this procedure" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm4.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm5 =	new Paragraph("c). My Blood will be tested for Hepatitis B,Hepatitis C,Malarial parasite ,HIV/AIDS and venereal diseases in addition to any other screening tests required to ensure blood safety." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm5.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm6 =	new Paragraph("d).I have read and understood all the information presented and have answered all the questions truthfully .I understand that any incorrect statement or concealment may affect my health or may harm the receipt" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm6.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm7 =	new Paragraph("I prohibited my information provided by me or about my donation to be disclosed to any individual or government agency without my prior permission." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm7.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm8 =	new Paragraph("Date: \n Time:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm8.setAlignment(Paragraph.ALIGN_LEFT);
				Paragraph pForm9 =	new Paragraph("                                                                                                                           Donor's Signature" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				pForm9.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(new Paragraph("\n"));
				document.add(pForm2);
				document.add(new Paragraph("\n"));
				document.add(pForm3);
				document.add(pForm4);
				document.add(pForm5);
				document.add(pForm6);
				document.add(new Paragraph("\n"));
				document.add(pForm7);
				document.add(new Paragraph("\n"));
				document.add(pForm8);
				document.add(pForm9);
					document.close();
					request.setAttribute("preDonorId",preDonorId);
					
				} catch (Exception e) { 
					log.error(e);
				}
			return preDonorId;
			
		}
	 
}
