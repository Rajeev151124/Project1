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

import com.cgsl.neura.bean.BirthRegistrationTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterDeathPlaceTbl;
import com.cgsl.neura.bean.MasterDeliveryMethodTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterNotifiedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"rawtypes","unchecked"})

public class BirthRegistrationDBAction extends DispatchAction {
	org.apache.log4j.Logger	log	=	Logger.getLogger(BirthRegistrationDBAction.class);
	Utility util 	=	Utility.getInstance();
	DateFormat sdfTime 			= 	 new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf 		=	 new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	 new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
	
	BirthRegistrationDAO dao	=	new BirthRegistrationDAO();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			BirthRegistrationTbl bean 			=	new BirthRegistrationTbl();
			PatientDetailsTbl	 patient		=	new PatientDetailsTbl();
			EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(episode);
			}
			
			if(bean!=null && bean.getPatientDetailsTbl()!=null){
				bean	=	dao.fetchDetails(bean);
				String plurality	=	dao.getPlurality(bean);
				if(plurality!=null && !plurality.equals("")){
					bean.setPlurality(plurality);
					request.setAttribute("birthBean",bean);
					request.setAttribute("Banner","Stage1Banner");
					ArrayList bannerList = util.getBannerDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
					
					javax.servlet.http.HttpSession sess = request.getSession(true);
					sess.setAttribute("BannerList",bannerList);
				}else{
					request.setAttribute("status","No Plurarity Information For This Patient");
				}
			}else{
				request.setAttribute("status","There is No Episode for The Patient");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{ 
		
		BirthRegistrationTbl 	bean			=	null;	
		SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat 		sdf				=	new SimpleDateFormat("HH:mm:ss");
		PatientDetailsTbl 		patient 		=	null;
		EpisodeDetailsTbl 		episode			=	null;
		MasterGenderTbl 		gender			=	new MasterGenderTbl();
		MasterDeliveryMethodTbl delivery		=	new MasterDeliveryMethodTbl();
		MasterNotifiedTbl		notify			=	new MasterNotifiedTbl();
		MasterDeathPlaceTbl		deathPlace		=	new MasterDeathPlaceTbl();
		boolean 				flag 			=	false;
		String 					msg				=	"";
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String patientId 	= 	"";
				short recordNo		=	0;
				int maternalRows		=	0;
				int i;
				String episodeId ="";
				if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
					maternalRows	=	Integer.parseInt(request.getParameter("tablelength"));
				}
				for(i=1;i<=maternalRows;i++){
					bean	=	new BirthRegistrationTbl();
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patient		=	new PatientDetailsTbl();
						patientId	=	request.getParameter("patientId");
						patient.setPatientId(request.getParameter("patientId"));
						bean.setPatientDetailsTbl(patient);
					}
					if(request.getParameter("recordno"+i)!=null && !request.getParameter("recordno"+i).equals("")){
						recordNo	=	Short.parseShort(request.getParameter("recordno"+i));
						bean.setRecordNo(Short.parseShort(request.getParameter("recordno"+i)));
					}
					if(!patientId.equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						flag 	= 	dao.checkRecordAvailable(patientId,episodeId,recordNo);
					}
					if(!flag){
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episode		=	new EpisodeDetailsTbl();
							episode.setEpisodeId(request.getParameter("episodeId"));
							bean.setEpisodeDetailsTbl(episode);
						}
						if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
							bean.setPlurality(request.getParameter("plurality"));
						}
						if(request.getParameter("stillBirth"+i)!=null && !request.getParameter("stillBirth"+i).equals("")){
							if(request.getParameter("stillBirth"+i).equalsIgnoreCase("Still Birth")){
								bean.setIsStillBirth((byte)1);
								if(request.getParameter("dateOfDeath"+i)!=null && !request.getParameter("dateOfDeath"+i).equals("")){
									bean.setDateBirthDeath(formatter.parse(request.getParameter("dateOfDeath"+i)));
								}
								if(request.getParameter("timeOfDeath"+i)!=null && !request.getParameter("timeOfDeath"+i).equals("")){
									bean.setTimeBirthDeath(request.getParameter("timeOfDeath"+i));
								}
								if(request.getParameter("reasonForEstimationDeath"+i)!=null && !request.getParameter("reasonForEstimationDeath"+i).equals("")){
									bean.setReasonEstimationDeath(request.getParameter("reasonForEstimationDeath"+i));
								}
								if(request.getParameter("placeOfDeath"+i)!=null && !request.getParameter("placeOfDeath"+i).equals("")){
								   	deathPlace.setDeathPlaceId(Integer.parseInt(request.getParameter("placeOfDeath"+i)));
									bean.setMasterDeathPlaceTbl(deathPlace);
								}
								if(request.getParameter("notifiedBy"+i)!=null && !request.getParameter("notifiedBy"+i).equals("")){
								   	notify.setNotifiedId(Integer.parseInt(request.getParameter("notifiedBy"+i)));
									bean.setMasterNotifiedTbl(notify);
								}
								if(request.getParameter("notifiedDate"+i)!=null && !request.getParameter("notifiedDate"+i).equals("")){
									bean.setNotifiedDate(util.convertStringToDateFormat(request.getParameter("notifiedDate"+i)));
								}
								if(request.getParameter("notifiedTime"+i)!=null && !request.getParameter("notifiedTime"+i).equals("")){
									bean.setNotifiedTime(request.getParameter("notifiedTime"+i));
								}
							}
							else{//IT is Live birth
								bean.setIsStillBirth((byte)0);
								if(request.getParameter("dateOfBirth"+i)!=null && !request.getParameter("dateOfBirth"+i).equals("")){
									bean.setDateOfBirth(formatter.parse(request.getParameter("dateOfBirth"+i)));
								}
								if(request.getParameter("timeOfBirth"+i)!=null && !request.getParameter("timeOfBirth"+i).equals("")){
									bean.setTimeOfBirth(sdf.parse(request.getParameter("timeOfBirth"+i)));
								}
								if(request.getParameter("reasonForEstimation"+i)!=null && !request.getParameter("reasonForEstimation"+i).equals("")){
									bean.setReasonEstimation(request.getParameter("reasonForEstimation"+i));
								}
								if(request.getParameter("residence"+i)!=null && !request.getParameter("residence"+i).equals(""))
									bean.setIsResidenceAddress((byte)1);
								else
									bean.setIsResidenceAddress((byte)0);
								if(request.getParameter("religion"+i)!=null && !request.getParameter("religion"+i).equals(""))
									bean.setIsReligion((byte)1);
								else
									bean.setIsReligion((byte)0);
								if(request.getParameter("contact"+i)!=null && !request.getParameter("contact"+i).equals(""))
									bean.setIsContactDetails((byte)1);
								else
									bean.setIsContactDetails((byte)0); 
								if(request.getParameter("transfer"+i).equalsIgnoreCase("Yes")){
									bean.setIsTransferDetails((byte)1);
								}else{
									bean.setIsTransferDetails((byte)0);
								}
							}
						}
						if(request.getParameter("genderId"+i)!=null && !request.getParameter("genderId"+i).equals("")){
							gender.setGenderId(Integer.parseInt(request.getParameter("genderId"+i)));
							bean.setMasterGenderTbl(gender);
						}
						if(request.getParameter("deliveryId"+i)!=null && !request.getParameter("deliveryId"+i).equals("")){
							delivery.setDeliveryMethodId(Integer.parseInt(request.getParameter("deliveryId"+i)));
							bean.setMasterDeliveryMethodTbl(delivery);
						}
						if(request.getParameter("babyWeight"+i)!=null && !request.getParameter("babyWeight"+i).equals("")){
							bean.setBabyWeight(request.getParameter("babyWeight"+i));
						}
						if(request.getParameter("estimation"+i).equalsIgnoreCase("Yes"))
							bean.setIsEstimation((byte)1);
						else
							bean.setIsEstimation((byte)0);
						if(request.getParameter("comment"+i)!=null && !request.getParameter("comment"+i).equals("")){
							bean.setComments(request.getParameter("comment"+i));
						}
						
						HttpSession session			=	request.getSession(false);
						int year 					= 	Calendar.getInstance().get(Calendar.YEAR);
						UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
						String id = util.getCurrentRunningNumber(2118,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						boolean saveflag = false;
						if(id!=null && !id.equals("")) {
							bean.setBirthRegistrationId(id);
							saveflag	= 	util.save(bean);
							
						}
						if(saveflag){
							util.updateCurrentRunningNumber(2118,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							if(msg.length()>0) {
								msg=msg+" & "+bean.getBirthRegistrationId();
							}else {
								msg=bean.getBirthRegistrationId();
							}
						}else{
							request.setAttribute("status", "Failed To Create Birth Registeration");
						}
					}else{
						request.setAttribute("status", "Birth Registeration already done for Patient-"+patientId);
					}
				}
				if(msg!=null && !msg.equals("")){
					request.setAttribute("status", "Birth Registeration Successfully Done with id:"+msg);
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
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{ 
		
		//Need to be created if needed..Modifications are required...
		BirthRegistrationTbl 	bean			=	null;	
		SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat 		sdf				=	new SimpleDateFormat("HH:mm:ss");
		PatientDetailsTbl 		patient 		=	null;
		EpisodeDetailsTbl 		episode			=	null;
		MasterGenderTbl 		gender			=	new MasterGenderTbl();
		MasterDeliveryMethodTbl delivery		=	new MasterDeliveryMethodTbl();
		MasterNotifiedTbl		notify			=	new MasterNotifiedTbl();
		MasterDeathPlaceTbl		deathPlace		=	new MasterDeathPlaceTbl();
		boolean 				flag 			=	false;
		String 					msg				=	"";
		boolean updateFlag 						=	false;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String patientId 	= 	"";
				short recordNo		=	0;
				int maternalRows		=	0;
				int i;
				if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
					maternalRows	=	Integer.parseInt(request.getParameter("tablelength"));
				}
				for(i=1;i<=maternalRows;i++){
					bean	=	new BirthRegistrationTbl();
					if(request.getParameter("birthID")!=null && !request.getParameter("birthID").equals("")){
						bean.setBirthRegistrationId(request.getParameter("birthID"));
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patient		=	new PatientDetailsTbl();
						patientId	=	request.getParameter("patientId");
						patient.setPatientId(request.getParameter("patientId"));
						bean.setPatientDetailsTbl(patient);
					}
					if(request.getParameter("recordno"+i)!=null && !request.getParameter("recordno"+i).equals("")){
						recordNo	=	Short.parseShort(request.getParameter("recordno"+i));
						bean.setRecordNo(Short.parseShort(request.getParameter("recordno"+i)));
					}
					if(!patientId.equals("") && recordNo>0){
						flag 	= 	dao.checkRecordAvailable(patientId,request.getParameter("episodeId"),recordNo);
					}
					if(!flag){
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							episode		=	new EpisodeDetailsTbl();
							episode.setEpisodeId(request.getParameter("episodeId"));
							bean.setEpisodeDetailsTbl(episode);
						}
						if(request.getParameter("plurality")!=null && !request.getParameter("plurality").equals("")){
							bean.setPlurality(request.getParameter("plurality"));
						}
						if(request.getParameter("stillBirth"+i)!=null && !request.getParameter("stillBirth"+i).equals("")){
							if(request.getParameter("stillBirth"+i).equalsIgnoreCase("Still Birth")){
								bean.setIsStillBirth((byte)1);
								if(request.getParameter("dateOfDeath"+i)!=null && !request.getParameter("dateOfDeath"+i).equals("")){
									bean.setDateBirthDeath(formatter.parse(request.getParameter("dateOfDeath"+i)));
								}
								if(request.getParameter("timeOfDeath"+i)!=null && !request.getParameter("timeOfDeath"+i).equals("")){
									bean.setTimeBirthDeath(request.getParameter("timeOfDeath"+i));
								}
								if(request.getParameter("reasonForEstimationDeath"+i)!=null && !request.getParameter("reasonForEstimationDeath"+i).equals("")){
									bean.setReasonEstimationDeath(request.getParameter("reasonForEstimationDeath"+i));
								}
								if(request.getParameter("placeOfDeath"+i)!=null && !request.getParameter("placeOfDeath"+i).equals("")){
								   	deathPlace.setDeathPlaceId(Integer.parseInt(request.getParameter("placeOfDeath"+i)));
									bean.setMasterDeathPlaceTbl(deathPlace);
								}
								if(request.getParameter("notifiedBy"+i)!=null && !request.getParameter("notifiedBy"+i).equals("")){
								   	notify.setNotifiedId(Integer.parseInt(request.getParameter("notifiedBy"+i)));
									bean.setMasterNotifiedTbl(notify);
								}
								if(request.getParameter("notifiedDate"+i)!=null && !request.getParameter("notifiedDate"+i).equals("")){
									bean.setNotifiedDate(util.convertStringToDateFormat(request.getParameter("notifiedDate"+i)));
								}
								if(request.getParameter("notifiedTime"+i)!=null && !request.getParameter("notifiedTime"+i).equals("")){
									bean.setNotifiedTime(request.getParameter("notifiedTime"+i));
								}
							}
							else{//IT is Live birth
								bean.setIsStillBirth((byte)0);
								if(request.getParameter("dateOfBirth"+i)!=null && !request.getParameter("dateOfBirth"+i).equals("")){
									bean.setDateOfBirth(formatter.parse(request.getParameter("dateOfBirth"+i)));
								}
								if(request.getParameter("timeOfBirth"+i)!=null && !request.getParameter("timeOfBirth"+i).equals("")){
									bean.setTimeOfBirth(sdf.parse(request.getParameter("timeOfBirth"+i)));
								}
								if(request.getParameter("reasonForEstimation"+i)!=null && !request.getParameter("reasonForEstimation"+i).equals("")){
									bean.setReasonEstimation(request.getParameter("reasonForEstimation"+i));
								}
								if(request.getParameter("residence"+i)!=null && !request.getParameter("residence"+i).equals(""))
									bean.setIsResidenceAddress((byte)1);
								else
									bean.setIsResidenceAddress((byte)0);
								if(request.getParameter("religion"+i)!=null && !request.getParameter("religion"+i).equals(""))
									bean.setIsReligion((byte)1);
								else
									bean.setIsReligion((byte)0);
								if(request.getParameter("contact"+i)!=null && !request.getParameter("contact"+i).equals(""))
									bean.setIsContactDetails((byte)1);
								else
									bean.setIsContactDetails((byte)0); 
								if(request.getParameter("transfer"+i).equalsIgnoreCase("Yes")){
									bean.setIsTransferDetails((byte)1);
								}else{
									bean.setIsTransferDetails((byte)0);
								}
							}
						}
						if(request.getParameter("genderId"+i)!=null && !request.getParameter("genderId"+i).equals("")){
							gender.setGenderId(Integer.parseInt(request.getParameter("genderId"+i)));
							bean.setMasterGenderTbl(gender);
						}
						if(request.getParameter("deliveryId"+i)!=null && !request.getParameter("deliveryId"+i).equals("")){
							delivery.setDeliveryMethodId(Integer.parseInt(request.getParameter("deliveryId"+i)));
							bean.setMasterDeliveryMethodTbl(delivery);
						}
						if(request.getParameter("babyWeight"+i)!=null && !request.getParameter("babyWeight"+i).equals("")){
							bean.setBabyWeight(request.getParameter("babyWeight"+i));
						}
						if(request.getParameter("estimation"+i).equalsIgnoreCase("Yes"))
							bean.setIsEstimation((byte)1);
						else
							bean.setIsEstimation((byte)0);
						if(request.getParameter("comment"+i)!=null && !request.getParameter("comment"+i).equals("")){
							bean.setComments(request.getParameter("comment"+i));
						}
						
						HttpSession session			=	request.getSession(false);
						int year 					= 	Calendar.getInstance().get(Calendar.YEAR);
						UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
						String id = util.getCurrentRunningNumber(2118,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						boolean saveflag = false;
						if(id!=null && !id.equals("")) {
							bean.setBirthRegistrationId(id);
							saveflag	= 	util.save(bean);
							
						}
						if(saveflag){
							util.updateCurrentRunningNumber(2118,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							msg=msg+bean.getBirthRegistrationId();
						}else{
							request.setAttribute("status", "Failed To Create Birth Registeration");
						}
					}else{
						request.setAttribute("status", "Birth Registeration already done for Patient-"+patientId);
					}
				}
				if(msg!=null && !msg.equals("")){
					request.setAttribute("status", "Birth Registeration Successfully Done with id:"+msg);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		
				updateFlag	= 	util.update(bean);
				
				if(updateFlag){
					request.setAttribute("status", "Birth Registeration Successfully Updated for id:"+bean.getBirthRegistrationId());
				}else{
					request.setAttribute("status", "Failed To Update Birth Registeration for id:"+bean.getBirthRegistrationId());
				}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchBirthCertification(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<BirthRegistrationTbl> list	=	new ArrayList<BirthRegistrationTbl>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		String patientId		=	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
			patientId			=	request.getParameter("patientId");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBirthRegistration(fromDate, toDate,patientId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(BirthRegistrationTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getBirthRegistrationId()));
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				// Episode Id
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.getMasterDeliveryMethodTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterDeliveryMethodTbl().getDeliveryMethodDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(ed.getIsStillBirth()==0){
					if(ed.getDateOfBirth()!=null){
						String dob=util.convertDateFormat(ed.getDateOfBirth());
						row.add(new JsonPrimitive(dob));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}else{
					if(ed.getDateBirthDeath()!=null){
						String dod=util.convertDateFormat(ed.getDateBirthDeath());
						row.add(new JsonPrimitive(dod));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}
				if(ed.getIsStillBirth()==1){
					if(ed.getTimeBirthDeath()!=null){
						row.add(new JsonPrimitive(ed.getTimeBirthDeath()));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}else{
					if(ed.getTimeOfBirth()!=null){
						row.add(new JsonPrimitive(sdfTime.format(ed.getTimeOfBirth())));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}
				if(ed.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if((byte)ed.getIsStillBirth()==1){
					row.add(new JsonPrimitive("Yes"));
				} else {
					row.add(new JsonPrimitive("No"));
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}	
	
	public ActionForward searchBirthRegistration(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<BirthRegistrationTbl> list	=	new ArrayList<BirthRegistrationTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
		Date fromDate							=	null;
		Date toDate								=	null;
		String patientId						=	"";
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
		EntityWithPageCount ep	=	dao.searchBirthRegistration(fromDate, toDate,patientId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(BirthRegistrationTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getBirthRegistrationId()));
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				// Episode Id
				if(ed.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//Delivery Method
				if(ed.getMasterDeliveryMethodTbl()!=null){
					row.add(new JsonPrimitive(ed.getMasterDeliveryMethodTbl().getDeliveryMethodDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//Date of Birth
				if(ed.getIsStillBirth()==0){
					if(ed.getDateOfBirth()!=null){
						String dob=util.convertDateFormat(ed.getDateOfBirth());
						row.add(new JsonPrimitive(dob));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}else{//Date of death
					if(ed.getDateBirthDeath()!=null){
						String dod=util.convertDateFormat(ed.getDateBirthDeath());
						row.add(new JsonPrimitive(dod));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}
				//Time of Death
				if(ed.getIsStillBirth()==1){
					if(ed.getTimeBirthDeath()!=null && ed.getTimeBirthDeath().length()>7){
						row.add(new JsonPrimitive((ed.getTimeBirthDeath())));
					} else if(ed.getTimeBirthDeath()!=null){
						row.add(new JsonPrimitive(ed.getTimeBirthDeath()));
					} else{
						row.add(new JsonPrimitive(""));
					}
				}else{//Time of Birth
					if(ed.getTimeOfBirth()!=null){
						row.add(new JsonPrimitive(sdfTime.format(ed.getTimeOfBirth())));
					} else {
						row.add(new JsonPrimitive(""));
					}
				}
				//Gender
				if(ed.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//StillBirth
				if((byte)ed.getIsStillBirth()==1){
					row.add(new JsonPrimitive("Yes"));
				} else {
					row.add(new JsonPrimitive("No"));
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String babyId									=	 request.getParameter("babyId");
		if(babyId != null && babyId != "") {
			ArrayList<BirthRegistrationTbl> list		=	dao.display(babyId);
			Iterator<BirthRegistrationTbl> it			=	list.iterator();
			while(it.hasNext()) {
				BirthRegistrationTbl vo					=	(BirthRegistrationTbl) it.next();
				request.setAttribute("birthBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
}
