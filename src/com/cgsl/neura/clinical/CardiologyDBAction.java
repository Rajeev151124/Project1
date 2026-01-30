package com.cgsl.neura.clinical;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;

import com.cgsl.neura.administration.CashierWorkListDAO;
import com.cgsl.neura.bean.CardiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.CardiologyPatientResultAuthorizationTbl;
import com.cgsl.neura.bean.CardiologyPatientResultTbl;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterAmtContrastTbl;
import com.cgsl.neura.bean.MasterCancerHistoryTbl;
import com.cgsl.neura.bean.MasterCardiologyTestTypeTbl;
import com.cgsl.neura.bean.MasterContrastTypeTbl;
import com.cgsl.neura.bean.MasterFilmSizeTbl;
import com.cgsl.neura.bean.MasterFilmTypeTbl;
import com.cgsl.neura.bean.MasterPostProcedureComplicationsTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.RadiologyUploadImagesTbl;
import com.cgsl.neura.bean.UploadVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked"})
public class CardiologyDBAction extends DispatchAction {
	org.apache.log4j.Logger log					=	Logger.getLogger(CardiologyDBAction.class);	
	CardiologyDAO   radioDao                     =	new CardiologyDAO();
	Utility util								=	Utility.getInstance();
	public ActionForward searchAcknowledge(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			ArrayList<CardiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
			ArrayList<CardiologyPatientAcknowledgementTbl> sampleradiologyListExt	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
			ArrayList<CardiologyPatientAcknowledgementTbl> sampleradiologyRejList=new ArrayList<CardiologyPatientAcknowledgementTbl>();
			String patID	=	"";
			Date fDate	=	null;
			Date tDate	=	null;
			String testTypeID	=	"";
			String episodeType = "";
			String testName = "";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("testTypeID")!=null && !request.getParameter("testTypeID").equals("")){
				testTypeID		=	request.getParameter("testTypeID");
			}
			if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
				episodeType		=	request.getParameter("episodeType");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
			if(status.equalsIgnoreCase("Pending")){
				sampleradiologyList	=	radioDao.searchCardilogyPending(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Acknowledged")){
				sampleradiologyList  =	radioDao.searchCardiologyAcknowledge(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Outsourced")){
				sampleradiologyList  =	radioDao.searchCardiologyAckOutSouce(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Rejected")){
				sampleradiologyList  =	radioDao.searchCardiologyAckRejSearch(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}
			else if(status.equalsIgnoreCase("All")){
				sampleradiologyList  =	radioDao.searchCardiologyAckAll(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyListExt	=		radioDao.searchCardilogyPendingFiltered(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyRejList  =	radioDao.searchCardiologyAckRejSearch(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyList.addAll(sampleradiologyListExt);
				sampleradiologyList.addAll(sampleradiologyRejList);
				
			}
			
			if(sampleradiologyList!=null && sampleradiologyList.size()>0){
				request.setAttribute("radiologySampList", sampleradiologyList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("radiologyfromDate",fDate);
			request.setAttribute("radiologytoDate", tDate);
			request.setAttribute("radiologyepisodeType", episodeType);
			request.setAttribute("testName", testName);
			request.setAttribute("statusType", request.getParameter("status"));
			request.setAttribute("ACK","ACK");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward cardioauthsearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList<CardiologyPatientResultTbl> radioAuthList	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl> sampleradiologyListExt	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl> sampleradiologyListExt1	=	new ArrayList<CardiologyPatientResultTbl>();
		try{
			String patID	=	"";
			Date fDate		=	null;
			Date tDate		=	null;
			String deptID	=	"";
			String testName = 	"";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				deptID		=	request.getParameter("deptId");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
				if(status.equalsIgnoreCase("ResultEntered")){
					radioAuthList 			         =  radioDao.cardioauthsearch(patID,fDate,tDate,deptID,testName,status);
			 	}
				if(status.equalsIgnoreCase("Authorized")){
	 				  radioAuthList 		=	radioDao.cardioauthrejsearch(patID,fDate,tDate,deptID,testName,status);
				}
				if(status.equalsIgnoreCase("De-Authorized")){
					radioAuthList 	=  radioDao.cardiodeauthrejsearch(patID,fDate,tDate,deptID,testName,status);
		 		}
				if(status.equalsIgnoreCase("All")){
					radioAuthList 			         =  radioDao.cardioauthsearch(patID,fDate,tDate,deptID,testName,status);
					sampleradiologyListExt           =  radioDao.cardioauthrejsearch(patID,fDate,tDate,deptID,testName,status);
					for(CardiologyPatientResultTbl rprTbl:sampleradiologyListExt)
					{
						radioAuthList.add(rprTbl);
					}
					sampleradiologyListExt1          =  radioDao.cardiodeauthrejsearch(patID,fDate,tDate,deptID,testName,status);
					for(CardiologyPatientResultTbl rprTbl:sampleradiologyListExt1)
					{
						radioAuthList.add(rprTbl);
					}
		 		}
		 		if(radioAuthList.size()!=0){
		 				request.setAttribute("radioAuthList",radioAuthList);
		 		}else{
		 			request.setAttribute("Message","No result found");
		 		}
		 		request.setAttribute("PatId",patID);
				request.setAttribute("radiologyfromDate",fDate);
				request.setAttribute("radiologytoDate", tDate);
				request.setAttribute("radiologytestName", testName);
				request.setAttribute("statusType", request.getParameter("status"));
				request.setAttribute("AUTH","AUTH");
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
			}
			return mapping.findForward("success");
	}
	/*
*//***
 *  ******************************************		Cardiology Test Pring Details Start  **************************
 */
	public ActionForward cardioPrintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList<CardiologyPatientResultTbl>	radioPrintSearch	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl>	radioPrintSearch3	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl>	radioPrintSearch2	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl>	radioPrintSearch1	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl>	risPrintSearch	    =	new ArrayList<CardiologyPatientResultTbl>();
		try{
			String patID	=	"";
			Date fDate		=	null;
			Date tDate		=	null;
			String deptID	=	"";
			String testName =	"";
			String status	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patID		=	request.getParameter("patientID");
			}
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				deptID		=	request.getParameter("deptId");
			}
			if(request.getParameter("testNameID")!=null && !request.getParameter("testNameID").equals("")){
				testName		=	request.getParameter("testNameID");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
			if(status.equals("Printable")){
				radioPrintSearch 				= 	radioDao.radioPrintSearch(patID,fDate,tDate,deptID,testName,status);
		    }else{
			   radioPrintSearch 			= 	radioDao.cardioackpendingsearch(patID,fDate,tDate,deptID,testName,status,request);
			   radioPrintSearch3 			= 	radioDao.cardioresultacksearch(patID,fDate,tDate,deptID,testName,status);
			   for(CardiologyPatientResultTbl rprTbl:radioPrintSearch3)
				   radioPrintSearch.add(rprTbl);
			   radioPrintSearch2 			=	radioDao.cardioauthsearch(patID,fDate,tDate,deptID,testName,status);
			   for(CardiologyPatientResultTbl rprTbl:radioPrintSearch2)
				   radioPrintSearch.add(rprTbl);
			   radioPrintSearch1 			= 	radioDao.cardiodeauthrejsearch(patID,fDate,tDate,deptID,testName,status);
			   for(CardiologyPatientResultTbl rprTbl:radioPrintSearch1)
				   radioPrintSearch.add(rprTbl);
			}
			if(radioPrintSearch!=null && radioPrintSearch.size()>0){
				request.setAttribute("radioPrintSearch", radioPrintSearch);
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("radiologyfromDate",fDate);
			request.setAttribute("radiologytoDate", tDate);
			request.setAttribute("radiologydeptID", deptID);
			request.setAttribute("radiologytestName", testName);
			//request.setAttribute("radioPrintSearch",radioPrintSearch);
			request.setAttribute("risPrintSearch",risPrintSearch);
			request.setAttribute("SC",status);
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	 }
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		CardiologyPatientResultTbl bean	=  null;
		if(request.getParameter("patientResultId")	 != null && !request.getParameter("patientResultId").equals("")) {
		   bean	 =	(CardiologyPatientResultTbl) util.getObject("CardiologyPatientResultTbl","patientResultId", "", Integer.parseInt(request.getParameter("patientResultId")), 0);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward saveCardiologyAknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		boolean saveAckflag	=	false;
		int       j         =   0;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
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
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					
					CardiologyPatientAcknowledgementTbl rpaTbl=new CardiologyPatientAcknowledgementTbl();
					//EncounterId					
					EpisodeDetailsTbl edTbl=null;
					if(request.getParameter("episodeId"+i)!=null && !request.getParameter("episodeId"+i).equals("")){
						edTbl		=	new EpisodeDetailsTbl();
						edTbl.setEpisodeId(request.getParameter("episodeId"+i));
					}
					rpaTbl.setEpisodeDetailsTbl(edTbl);	
					//Patient Id
					PatientDetailsTbl pdTbl=null;
					if(request.getParameter("patientId"+i)!=null && !request.getParameter("patientId"+i).equals("")){	
						pdTbl=new PatientDetailsTbl();
						pdTbl.setPatientId(request.getParameter("patientId"+i));
					}
					rpaTbl.setPatientDetailsTbl(pdTbl);
					
					//History Id
					MasterCancerHistoryTbl mchTbl=null;
					if(request.getParameter("historyID"+i)!=null && !request.getParameter("historyID"+i).equals("")){
						mchTbl=new MasterCancerHistoryTbl();
						mchTbl.setCancerId(Integer.parseInt(request.getParameter("historyID"+i)));
					}
					rpaTbl.setMasterCancerHistoryTbl(mchTbl);
					//ServiceRenderedId
					EpisodeServiceRenderedTbl esTbl=null;
					if(request.getParameter("serviceRenderedID"+i)!=null && !request.getParameter("serviceRenderedID"+i).equals("")){
						esTbl=	new EpisodeServiceRenderedTbl();
						esTbl.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderedID"+i)));
					}
					rpaTbl.setEpisodeServiceRenderedTbl(esTbl);
					MsMatServiceHeaderSpTbl ms=null;
					if(request.getParameter("serviceName"+i)!=null && !request.getParameter("serviceName"+i).equals("")){
						ms=	new MsMatServiceHeaderSpTbl();
						ms.setMaterialServiceSpId(request.getParameter("serviceName"+i));
					}
					rpaTbl.setMsMatServiceHeaderSpTbl(ms);
					//TestTypeId
					
					MasterCardiologyTestTypeTbl mt=null;
					if(request.getParameter("testType"+i)!=null && !request.getParameter("testType"+i).equals("")){
						mt=	new MasterCardiologyTestTypeTbl();
						mt.setTestTypeId(Integer.parseInt(request.getParameter("testType"+i)));
					}
					rpaTbl.setMasterRadiologyTestTypeTbl(mt);
					//VendorId
					MasterVendorTbl mvTbl=null;
					if(request.getParameter("vendorID"+i)!=null && !request.getParameter("vendorID"+i).equals("")){
						
						mvTbl=	new MasterVendorTbl();
						mvTbl.setVendorId(request.getParameter("vendorID"+i));					
					}
					rpaTbl.setMasterVendorTbl(mvTbl);
					//acknowledgementID
					if(request.getParameter("acknowledgementID"+i)!=null && !request.getParameter("acknowledgementID"+i).equals("")){	
						rpaTbl.setAckStatus(request.getParameter("acknowledgementID"+i));
					}
					if(request.getParameter("outSouuce"+i)!=null && request.getParameter("outSouuce"+i).equalsIgnoreCase("on")){
						rpaTbl.setIsOutsourced((byte)1);
					}else{
						rpaTbl.setIsOutsourced((byte)0);
					}
					rpaTbl.setAcknRejected((byte)0);
					rpaTbl.setIsInstructed((byte)0);
					rpaTbl.setIsResultEntered((byte)0);
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					rpaTbl.setGeneratedDate(resultdate);
					rpaTbl.setGeneratedBy(genBy);
					rpaTbl.setGeneratedTime(resultdate);
			    	int year = Calendar.getInstance().get(Calendar.YEAR);
			    	synchronized (this) {
			    		String id = util.getCurrentRunningNumber(2617,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							rpaTbl.setPatientAcknowledgementId(id);
							saveAckflag=radioDao.save(rpaTbl);
							if(saveAckflag){
								util.updateCurrentRunningNumber(2617, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								radioDao.updateEpisodeServiceRendered(request.getParameter("serviceRenderedID"+i),"Acknowledged");
								request.setAttribute("SRID"+i, request.getParameter("serviceRenderedID"+i));
							}
						}
			    	}
			    	j=i;
				}
			}
			if(saveAckflag){
				request.setAttribute("status","Acknowledgement Done Successfully");
				request.setAttribute("size",j);
			}else{
				request.setAttribute("status","Waiting State");
			}
			Date fDate		=	null;
			Date tDate		=	null;
			if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
				fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			}
			if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
				tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
			}
			ArrayList<CardiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
			sampleradiologyList	=	radioDao.searchCardilogyPending("", fDate, tDate, "","","", "Pending");
			if(sampleradiologyList!=null && sampleradiologyList.size()>0){
				request.setAttribute("radiologySampList", sampleradiologyList);
				request.setAttribute("statusType", "Pending");
				request.setAttribute("radiologyfromDate",fDate);
				request.setAttribute("radiologytoDate", tDate);
			}else{
				request.setAttribute("status","No Records Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/***
	 *  ******************************************		Cardiology Test Result  Authorization method starts  **************************
	 */
	
	
	public ActionForward cardioauthsave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	   
		UserProfilesTbl user=null;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			 user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(userSession.getAttribute("LoginUser") != null) {
			}
			if(userSession.getAttribute("LoginDetails") != null) {
				user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			}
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
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("authCheckId"+i)!=null && request.getParameter("authCheckId"+i).equalsIgnoreCase("on")){
					CardiologyPatientResultAuthorizationTbl  bean    =   new CardiologyPatientResultAuthorizationTbl();
					CardiologyPatientResultTbl   rpr                 =   new CardiologyPatientResultTbl();
					rpr.setPatientResultId(request.getParameter("resultId"+i));
					bean.setRadiologyPatientResultTbl(rpr);
					bean.setIsAuthorised(true);
					if(request.getParameter("finalCmt"+i)!=null){
						bean.setFinalComment(request.getParameter("finalCmt"+i));
					}
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					bean.setUserProfilesTbl(user);
					int year = Calendar.getInstance().get(Calendar.YEAR);
					synchronized (this) {
						String id 			=	util.getCurrentRunningNumber(1033,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							bean.setId(id);
						    boolean saveflag	=	util.save(bean);
						    if(saveflag){
							   util.updateCurrentRunningNumber(1033,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							   request.setAttribute("Message","Result successfully Authorised");
							   String epiSerRenID = util.getIDFromDesc("patientResultId", "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", "CardiologyPatientResultTbl",request.getParameter("resultId"+i));
								if(epiSerRenID!=null){
								 radioDao.updateEpisodeServiceRendered(epiSerRenID,"Authorised");
								}
						   }else{
								request.setAttribute("Message","Waiting State");
						   }
					   }
					}	
					
				}
			}
		}catch (Exception e) {
			   util.printStackTraceMessage(e);
			   request.setAttribute("Message","Transaction Failed");
				log.error(e);
			   e.printStackTrace();
		   }

	   request.setAttribute("statusType", request.getParameter("status"));
	   return mapping.findForward("success");
	}   
	
	public ActionForward resultDeauthorised(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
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
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("authCheckId"+i)!=null && request.getParameter("authCheckId"+i).equalsIgnoreCase("on")){
					CardiologyPatientResultAuthorizationTbl  bean    =   new CardiologyPatientResultAuthorizationTbl();
					CardiologyPatientResultTbl   rpr                 =   new CardiologyPatientResultTbl();
					rpr.setPatientResultId(request.getParameter("resultId"+i));
					bean.setRadiologyPatientResultTbl(rpr);
					if(request.getParameter("reasonDeAuth"+i)!=null){
						bean.setReasonDeAuthorised(request.getParameter("reasonDeAuth"+i));
					}
					if(request.getParameter("finalCmt"+i)!=null){
						bean.setFinalComment(request.getParameter("finalCmt"+i));
					}
					if(request.getParameter("status").equalsIgnoreCase("ResultEntered")){
						bean.setIsAuthorised(false);
						long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedBy(genBy);
						bean.setGeneratedTime(resultdate);
						int year = Calendar.getInstance().get(Calendar.YEAR);
						synchronized (this) {
							String id 			=	util.getCurrentRunningNumber(1033,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							if(id!=null && !id.equals("")){
								bean.setId(id);
							    boolean saveflag	=	util.save(bean);
							    if(saveflag){
								   util.updateCurrentRunningNumber(1033,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								   request.setAttribute("Message","Result successfully De-Authorised");
								   
								   String epiSerRenID = util.getIDFromDesc("patientResultId", "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", "CardiologyPatientResultTbl",request.getParameter("resultId"+i));
									if(epiSerRenID!=null){
									 radioDao.updateEpisodeServiceRendered(epiSerRenID,"De-Authorised");
									}
							   }else{
									request.setAttribute("Message","Waiting State");
							   }
						   }
						}
					}else{
						if(radioDao.updateAuthorisation(bean)){
						    request.setAttribute("Message","Result successfully De-Authorised");
						    String epiSerRenID = util.getIDFromDesc("patientResultId", "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", "CardiologyPatientResultTbl",request.getParameter("resultId"+i));
							if(epiSerRenID!=null){
							 radioDao.updateEpisodeServiceRendered(epiSerRenID,"De-Authorised");
							}
						}else{
							request.setAttribute("Message","Waiting State");
						}
				   } 
				}
			}		
	    }catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		    request.setAttribute("statusType", request.getParameter("status"));
			return mapping.findForward("success");
	     }
		
 
 public ActionForward search1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException{
	 
	 try{
		 CashierWorkListDAO cdao					  =	new CashierWorkListDAO();
		 CashierWorkListVO cvo						  =	new CashierWorkListVO();
		 cvo.setFromDate(request.getParameter("dateFrom"));
		 cvo.setToDate(request.getParameter("dateTo"));
		 if(request.getParameter("episodeType")!=null){
			 cvo.setEpisodeType(request.getParameter("episodeType"));
		 }
		 CashierWorkListVO cwvo						  =	new CashierWorkListVO();
		 CashierWorkListVO cwvo1					  =	new CashierWorkListVO();
		 CashierWorkListVO cwv						  =	new CashierWorkListVO();
		 ArrayList caList							  =	new ArrayList();
		 ArrayList list2							  =	new ArrayList();
		 CashierWorkListVO cash						  =	new CashierWorkListVO();
		 ArrayList cashierList						  =	new ArrayList();	
		 ArrayList<CashierWorkListVO> patientList  =	new ArrayList<CashierWorkListVO>();
		 if(request.getParameter("serviceGroup")!=null && !request.getParameter("serviceGroup").equalsIgnoreCase("")){
			 cvo.setServiceGroup(request.getParameter("serviceGroup")); 
		 }
		 if(request.getParameter("department")!=null && !request.getParameter("department").equalsIgnoreCase("")){
			 cvo.setDepartment(request.getParameter("department"));
		 } 
		 ArrayList list1							 =	new ArrayList();
		 String dd									 =	"";
		 String mm									 =	"";
		 ArrayList list								 =	new ArrayList();
		 ArrayList paymentList						 =	new ArrayList();
		 request.setAttribute("cashierbean",cvo);
		 patientList								 =	radioDao.getPateintDetails(cvo);
		 for(CashierWorkListVO cashier:patientList){
			 
			 
			 if(!cashier.getPatientID().equalsIgnoreCase(cash.getPatientID())){
				 list								 =	cdao.getServiceRender(cashier) ;     
				 cash.setPatientID(cashier.getPatientID()) ;
				 cashierList.add(cash);
				 Iterator it									=	list.iterator();
				 while(it.hasNext()){
					 double totalamount=0,creditLimit=0,amount1=0,payerAmount=0,amount2=0;
					 CashierWorkListVO cvo1					=	(CashierWorkListVO)it.next();
					 if((!cwvo.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))&& (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))){
						 totalamount							=	cdao.getPayment1(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getConfirmedQty(),cvo1.getMinAmount());
						 
						 amount1								=	amount1+totalamount;
						 cwvo.setPatientID(cvo1.getPatientID());
						 list1.add(cwvo);
					 }
					 if((!cwvo1.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))&& (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))){
						 creditLimit							=	cdao.getCreditLimt1(cvo1.getPatientID(),cvo1.getEpisodeID());
						 
						 amount1							    =	amount1+creditLimit;
						 cwvo1.setPatientID(cvo1.getPatientID());
						 list2.add(cwvo1);
					 }
					 if(cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())){
						 amount1								=	cwv.getTotalAmount();
					 }
					 double amountpaid=0,amount=0;
					 if(!cwv.getServiceRenderId().equalsIgnoreCase(cvo1.getServiceRenderId())){
						 payerAmount							=	cdao.getPayerContribution(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceRenderId());
						  
						 amountpaid							=	amountpaid+payerAmount;
						 cvo1.setAmountPaid(amountpaid);
					 }
					 dd										=	cdao.getDiscountHeader(cvo1.getPatientID(),cvo1.getEpisodeID());
					 if(!dd.equalsIgnoreCase("")){
						 String temp[]					    =	dd.split(",");
						 if(temp[1].equalsIgnoreCase("0")){
							 if(!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())){
								 amount1						=	amount1+Double.parseDouble(temp[0]);
							 }
						 } else if(temp[1].equalsIgnoreCase("1")){
							 if(!cwv.getServiceID().equalsIgnoreCase(cvo1.getServiceID())){
								 double sda					=	cdao.getDiscountDetailed(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceID());
								 amountpaid					=	amountpaid+sda;
								 cvo1.setAmountPaid(amountpaid);
							 }
						 }
					 }
					 mm										=	cdao.getRefundHeader(cvo1.getPatientID(),cvo1.getEpisodeID());
					 if(!mm.equalsIgnoreCase("")){
						 String ff[]							=	mm.split(",");
						 if(ff[1].equalsIgnoreCase("0")){
							 if(!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())){
								 amount1						=	amount1+Double.parseDouble(ff[0]);
							 }
						 }else if(ff[1].equalsIgnoreCase("1")){
							 double srm						=	cdao.getRefundDetailed(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceRenderId());
							 amountpaid						=	amountpaid+srm;
							 cvo1.setAmountPaid(amountpaid);
						 }
					 }
					 if(cvo1.getEpisodeType().equalsIgnoreCase("ipd") ||(cvo1.getEpisodeType().equalsIgnoreCase("amb")) ||(cvo1.getEpisodeType().equalsIgnoreCase("emg")) ){
						 if(cvo1.getConfirmedQty()>=1){
							 amount1						=	amount1-cvo1.getMinAmount();
							 amount2						=	cvo1.getMinAmount();
							 cvo1.setAmountPaid(cvo1.getMinAmount());
						 }
						 if(cvo1.getMinAmount()>cvo1.getAmountPaid()){
							 amount								=	cvo1.getMinAmount()-cvo1.getAmountPaid();
							 if(amount < amount1){
								 
								 amount1							=	amount1-amount;
								 amount2							=	amount+cvo1.getAmountPaid();
								 cvo1.setBalance(amount2);
							 }else if(amount >=amount1 && amount1!=0){
								 amount2							=	amount1+cvo1.getAmountPaid();
								 amount1							=	0;
							 } else if(amount1==0 && amount!=0){
								 amount2							=	cvo1.getAmountPaid();
							 }
						 }
						 if(cvo1.getMinAmount()<=cvo1.getAmountPaid()){
							 amount2=cvo1.getMinAmount();
						 }
						 cvo1.setAmountPaid(amount2);
						 paymentList.add(cvo1);
						 cwv.setTotalAmount(amount1);
						 cwv.setPatientID(cvo1.getPatientID());
						 cwv.setServiceRenderId(cvo1.getServiceRenderId());
						 cwv.setServiceID(cvo1.getServiceID());
						 caList.add(cwv);
					 }else if(cvo1.getEpisodeType().equalsIgnoreCase("opd")){
						 if(cvo1.getConfirmedQty()>=1){
							 cvo1.setAmountPaid(cvo1.getServicePrice());
							 amount2								=	cvo1.getServicePrice();
							 amount1								=	amount1-cvo1.getServicePrice();
						 }
						 if(cvo1.getServicePrice()>cvo1.getAmountPaid()){
							 amount								=	cvo1.getServicePrice()-cvo1.getAmountPaid();
							 if(amount<amount1){
								 amount1							=	amount1-amount;
								 amount2							=	amount+cvo1.getAmountPaid();
							 } else if(amount >=amount1 && amount1!=0){
								 amount2				=	amount1+cvo1.getAmountPaid();
								 amount1				=	0;
							 } else if(amount1==0 && amount!=0){
								 amount2				=	cvo1.getAmountPaid();
							 }
						 }
						 if(cvo1.getServicePrice()<=cvo1.getAmountPaid()){
							 cvo1.setAmountPaid(cvo1.getServicePrice());
						 }
						 cvo1.setAmountPaid(amount2);
						 paymentList.add(cvo1);
						 cwv.setTotalAmount(amount1);
						 cwv.setPatientID(cvo1.getPatientID());
						 cwv.setServiceRenderId(cvo1.getServiceRenderId());
						 cwv.setServiceID(cvo1.getServiceID());
						 caList.add(cwv);
					 }
					 
				 }
				
			 }
		 }
		 if (paymentList.size() != 0) {
				request.setAttribute("cashierlist", paymentList);
			} else {
				request.setAttribute("status", "No Record Found ");
			}
	 }catch (Exception e) {
		 e.printStackTrace();
		 log.error(e);
	 }	
	 return null;
 }	// end of method
 	
 public ActionForward upload(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	 	
	 try{
			String a[]			=	request.getParameter("id").split("_");
	 		String pid			=	a[0];
	 		String eid			=	a[1];
	 		String tid			=	a[2];
	 		String fname        =   "";
	 		String extension    =   "";
	 		String name	        =   "";
	 		int no				=	radioDao.selectImage(pid,eid,tid);
	 		no					=	no+1;
	 		UploadVO myRequestForm = (UploadVO) form;
	 		FormFile f 			= 	myRequestForm.getMyRequestFile();
	 		fname               =   f.getFileName();
	 		int i = fname.lastIndexOf('.');
	 		if (i > 0) {
	 			extension = fname.substring(i+1);
	 		}
	 		byte buf[] 			=	new byte[1024 * 4];
	 		Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
					e.printStackTrace();    
			} 
	 		String jboss_home	=	System.getenv("JBOSS_HOME");
	 		String imgPath						=	jboss_home+imgProperty.getProperty("imagePath");
			File master			=	new File(imgPath);
			if(!master.exists()) {
				master.mkdir();
			}
			String imagePath						=	imgPath+"/RadiologyImages";
			File dir			=	new File(imagePath);
			if(!dir.exists()) {
				dir.mkdir();
			}
			if(extension.equalsIgnoreCase("JPG")||extension.equalsIgnoreCase("JPEG")){
	 		   name			=	request.getParameter("id")+"_"+no+".jpg";
			}else if(extension.equalsIgnoreCase("PNG")){
			   name			=	request.getParameter("id")+"_"+no+".png";
			}else if(extension.equalsIgnoreCase("WEBM")){
				name			=	request.getParameter("id")+"_"+no+".webm";
			}else if(extension.equalsIgnoreCase("MP4")){
				name			=	request.getParameter("id")+"_"+no+".mp4";
			}else if(extension.equalsIgnoreCase("OGG")){
				name			=	request.getParameter("id")+"_"+no+".ogg";
			}
	 		String path			=	name;
	 		File file 			=	new File(dir,name);
	 		FileOutputStream output = new FileOutputStream(file);
	 		try {
	 			InputStream input =	f.getInputStream();
	 			try {
	 				while (true) {
	 					int count = input.read(buf);
	 					if (count == -1)
	 						break;
	 					output.write(buf, 0, count);
	 				}
	 			} finally {
	 				input.close();
	 			}
	 		} finally {
	 			output.close();
	 		}
	 		RadiologyUploadImagesTbl rad		=	new RadiologyUploadImagesTbl();
	 		PatientDetailsTbl pat				=	new PatientDetailsTbl();
	 		pat.setPatientId(pid);
	 		EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
	 		epd.setEpisodeId(eid);
	 		MsMatServiceHeaderSpTbl mat	=	new MsMatServiceHeaderSpTbl();
	 		mat.setMaterialServiceSpId(tid);
	 		rad.setPatientDetailsTbl(pat);
	 		rad.setEpisodeDetailsTbl(epd);
	 		rad.setMsMatServiceHeaderSpTbl(mat);
	 		rad.setImageId(no);
	 		rad.setPath(path);
	 		rad.setPatientAcknowledgementId(request.getParameter("uniqueID"));
	 		boolean flag						=	util.save(rad);
	 		if(flag){
	 			request.setAttribute("status","Image upload successfully");
	 		}else{
	 			request.setAttribute("status","Image upload Failed");
	 		}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
 public ActionForward resultSave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
		try{
			CardiologyPatientResultTbl radioVO 	=	(CardiologyPatientResultTbl)form;
			EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			CardiologyPatientAcknowledgementTbl radAck=new CardiologyPatientAcknowledgementTbl();
			MasterFilmTypeTbl fType				=	new MasterFilmTypeTbl();
			MasterFilmSizeTbl fSize				=	new MasterFilmSizeTbl();
			MasterAmtContrastTbl amtCon			=	new MasterAmtContrastTbl();
			MasterContrastTypeTbl cons			=	new MasterContrastTypeTbl();
			EmpDetailsTbl tEmp					=	new EmpDetailsTbl();
			EmpDetailsTbl aEmp					=	new EmpDetailsTbl();
			CardiologyPatientResultAuthorizationTbl  bean    =   new CardiologyPatientResultAuthorizationTbl();
			MasterPostProcedureComplicationsTbl proc=new MasterPostProcedureComplicationsTbl();
			HttpSession session=request.getSession(false);
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(session.getAttribute("LoginDetails") != null) {
				user=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			}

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
			int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				pat.setPatientId(request.getParameter("patientID"));
				radioVO.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				epd.setEpisodeId(request.getParameter("episodeID"));
				radioVO.setEpisodeDetailsTbl(epd);
			}
			if(request.getParameter("acknowledgementID")!=null && !request.getParameter("acknowledgementID").equals("")){
				radAck.setPatientAcknowledgementId(request.getParameter("acknowledgementID"));
				radioVO.setRadiologyPatientAcknowledgementTbl(radAck);
			}
			if(request.getParameter("filmUsed")!=null && !request.getParameter("filmUsed").equals("")){
				fType.setFilmTypeId(Integer.parseInt(request.getParameter("filmUsed")));
				radioVO.setMasterFilmTypeTbl(fType);
			}
			if(request.getParameter("filmSize")!=null && !request.getParameter("filmSize").equals("")){
				fSize.setFilmSizeId(Integer.parseInt(request.getParameter("filmSize")));
				radioVO.setMasterFilmSizeTbl(fSize);
			}
			if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
				amtCon.setId(Integer.parseInt(request.getParameter("amount")));
				radioVO.setMasterAmtContrastTbl(amtCon);
			}
			if(request.getParameter("contrastType")!=null && !request.getParameter("contrastType").equals("")){
				cons.setContrastId(Integer.parseInt(request.getParameter("contrastType")));
				radioVO.setMasterContrastTypeTbl(cons);
			}
			if(request.getParameter("techID")!=null && !request.getParameter("techID").equals("")){
				tEmp.setEmployeeId(Long.parseLong(request.getParameter("techID")));
				radioVO.setEmpDetailsTblByTechnicianId(tEmp);
			}
			if(request.getParameter("anesthetistID")!=null && !request.getParameter("anesthetistID").equals("")){
				aEmp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistID")));
				radioVO.setEmpDetailsTblByAnesthesistId(aEmp);
			}
			if(request.getParameter("postProcedural")!=null && !request.getParameter("postProcedural").equals("")){
				proc.setComplicationId(Integer.parseInt(request.getParameter("postProcedural")));
				radioVO.setMasterPostProcedureComplicationsTbl(proc);
			}
			if(request.getParameter("report")!=null && !request.getParameter("report").equals("")){
				radioVO.setImpression(request.getParameter("report"));
			}
			if(request.getParameter("contrast")!=null && !request.getParameter("contrast").equals(""))
				radioVO.setContrastUsed(true);
			else
				radioVO.setContrastUsed(false);
			if(request.getParameter("sensitive")!=null && !request.getParameter("sensitive").equals(""))
				radioVO.setSensitiveResult(true);
			else
				radioVO.setSensitiveResult(false);
			if(request.getParameter("voice")!=null && !request.getParameter("voice").equals(""))
				radioVO.setIsVoiceRecorded(true);
			else
				radioVO.setIsVoiceRecorded(false);
			radioVO.setGeneratedBy(genBy);
			radioVO.setGeneratedDate(new Date());
			radioVO.setGeneratedTime(new Date());
			bean.setUserProfilesTbl(user);
			if(!request.getParameter("resultID").equals("") && request.getParameter("resultID")!=null){
				
				radioVO.setUniqueID(request.getParameter("resultID"));
				radioVO.setPatientResultId(request.getParameter("resultID"));
				radioDao.updateRadioResultAuthorization(radioVO,bean);
				boolean flag=util.update(radioVO);
	
				if (flag){
					request.setAttribute("saved","saved");
					request.setAttribute("Message","Result ID "+radioVO.getUniqueID()+" successfully updated for Patient ID "+radioVO.getPatientDetailsTbl().getPatientId());
					String epiSerRenID = util.getIDFromDesc("patientAcknowledgementId", "episodeServiceRenderedTbl.serviceRenderedId", "CardiologyPatientAcknowledgementTbl", request.getParameter("acknowledgementID"));
					if(epiSerRenID!=null){
					 radioDao.updateEpisodeServiceRendered(epiSerRenID,"Authorised");
					}
				}else{
					request.setAttribute("Message","Result not saved");
				}
			}else{
				CardiologyPatientAcknowledgementTbl rackVO = new CardiologyPatientAcknowledgementTbl();
				Byte b=1;
				rackVO.setIsResultEntered(b);
				rackVO.setPatientAcknowledgementId(request.getParameter("acknowledgementID"));
				String id 					= 	util.getCurrentRunningNumber(2614,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && id!=""){
					radioVO.setPatientResultId(id);
					boolean flag=util.save(radioVO);
					if(flag){
						util.updateCurrentRunningNumber(2614,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("Message","Result ID "+radioVO.getUniqueID()+" successfully generated for Patient ID "+radioVO.getPatientDetailsTbl().getPatientId());
						request.setAttribute("saved","saved");
						radioDao.updateAckknowledgement(rackVO);
						String epiSerRenID = util.getIDFromDesc("patientAcknowledgementId", "episodeServiceRenderedTbl.serviceRenderedId", "CardiologyPatientAcknowledgementTbl", request.getParameter("acknowledgementID"));
						if(epiSerRenID!=null){
							radioDao.updateEpisodeServiceRendered(epiSerRenID,"ResultEntered");
						}
					}else{
						request.setAttribute("Message","Result not saved");
					}
				}
				
			}
			session.setAttribute("radioResultEntryList",null);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
 public ActionForward updateResult(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			CardiologyPatientResultTbl radioVO 	=	(CardiologyPatientResultTbl)form;
			EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			CardiologyPatientAcknowledgementTbl radAck=new CardiologyPatientAcknowledgementTbl();
			MasterFilmTypeTbl fType				=	new MasterFilmTypeTbl();
			MasterFilmSizeTbl fSize				=	new MasterFilmSizeTbl();
			MasterAmtContrastTbl amtCon			=	new MasterAmtContrastTbl();
			MasterContrastTypeTbl cons			=	new MasterContrastTypeTbl();
			EmpDetailsTbl tEmp					=	new EmpDetailsTbl();
			EmpDetailsTbl aEmp					=	new EmpDetailsTbl();
			MasterPostProcedureComplicationsTbl proc=new MasterPostProcedureComplicationsTbl();
			HttpSession session=request.getSession(false);
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				pat.setPatientId(request.getParameter("patientID"));
				radioVO.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				epd.setEpisodeId(request.getParameter("episodeID"));
				radioVO.setEpisodeDetailsTbl(epd);
			}
			if(request.getParameter("acknowledgementID")!=null && !request.getParameter("acknowledgementID").equals("")){
				radAck.setPatientAcknowledgementId(request.getParameter("acknowledgementID"));
				radioVO.setRadiologyPatientAcknowledgementTbl(radAck);
			}
			if(request.getParameter("filmUsed")!=null && !request.getParameter("filmUsed").equals("")){
				fType.setFilmTypeId(Integer.parseInt(request.getParameter("filmUsed")));
				radioVO.setMasterFilmTypeTbl(fType);
			}
			if(request.getParameter("filmSize")!=null && !request.getParameter("filmSize").equals("")){
				fSize.setFilmSizeId(Integer.parseInt(request.getParameter("filmSize")));
				radioVO.setMasterFilmSizeTbl(fSize);
			}
			if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
				amtCon.setId(Integer.parseInt(request.getParameter("amount")));
				radioVO.setMasterAmtContrastTbl(amtCon);
			}
			if(request.getParameter("contrastType")!=null && !request.getParameter("contrastType").equals("")){
				cons.setContrastId(Integer.parseInt(request.getParameter("contrastType")));
				radioVO.setMasterContrastTypeTbl(cons);
			}
			if(request.getParameter("techID")!=null && !request.getParameter("techID").equals("")){
				tEmp.setEmployeeId(Long.parseLong(request.getParameter("techID")));
				radioVO.setEmpDetailsTblByTechnicianId(tEmp);
			}
			if(request.getParameter("anesthetistID")!=null && !request.getParameter("anesthetistID").equals("")){
				aEmp.setEmployeeId(Long.parseLong(request.getParameter("anesthetistID")));
				radioVO.setEmpDetailsTblByAnesthesistId(aEmp);
			}
			if(request.getParameter("postProcedural")!=null && !request.getParameter("postProcedural").equals("")){
				proc.setComplicationId(Integer.parseInt(request.getParameter("postProcedural")));
				radioVO.setMasterPostProcedureComplicationsTbl(proc);
			}
			if(request.getParameter("report")!=null && !request.getParameter("report").equals("")){
				radioVO.setResult(request.getParameter("report"));
			}
			if(request.getParameter("contrast")!=null && !request.getParameter("contrast").equals(""))
				radioVO.setContrastUsed(true);
			else
				radioVO.setContrastUsed(false);
			if(request.getParameter("sensitive")!=null && !request.getParameter("sensitive").equals(""))
				radioVO.setSensitiveResult(true);
			else
				radioVO.setSensitiveResult(false);
			if(request.getParameter("voice")!=null && !request.getParameter("voice").equals(""))
				radioVO.setIsVoiceRecorded(true);
			else
				radioVO.setIsVoiceRecorded(false);
			radioVO.setGeneratedBy(genBy);
			radioVO.setGeneratedDate(new Date());
			radioVO.setGeneratedTime(new Date());
			if(!request.getParameter("resultID").equals("") && request.getParameter("resultID")!=null){
				radioVO.setUniqueID(request.getParameter("resultID"));
				radioVO.setPatientResultId(request.getParameter("resultID"));
				boolean flag=util.update(radioVO);
				if (flag){
					request.setAttribute("saved","saved");
					request.setAttribute("Message","Result ID "+radioVO.getUniqueID()+" successfully updated for Patient ID "+radioVO.getPatientDetailsTbl().getPatientId());
				}else{
					request.setAttribute("Message","Result not updated");
				}
			}
			session.setAttribute("radioResultEntryList",null);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
 public ActionForward delete(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	
	 try{
			System.out.print(request.getParameter("path"));
	 		boolean flag		=	radioDao.delete(request.getParameter("path"));
	 		if(flag){
	 			request.setAttribute("status","Image deleted successfully");
	 		}else{
	 			request.setAttribute("status","Image deletion failed");
	 		}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	} 
	
//added by venky :Cardiology Rejection
	public ActionForward rejectAknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		String patID	=	"";
		Date	 fDate	=	null;
		Date 	tDate	=	null;
		String deptID	=	"";
		if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			patID		=	request.getParameter("patientID");
		}
		if(request.getParameter("dateFrom")!=null && !request.getParameter("dateFrom").equals("")){
			fDate		=	util.convertStringToDateFormat(request.getParameter("dateFrom"));
			
		}
		if(request.getParameter("dateTo")!=null && !request.getParameter("dateTo").equals("")){
			tDate		=	util.convertStringToDateFormat(request.getParameter("dateTo"));
		}
		if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
			deptID		=	request.getParameter("deptId");
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
		}
		
		boolean saveRejflag	=	false;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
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
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					
					if(request.getParameter("acknowledgementID"+i)!=null && request.getParameter("acknowledgementID"+i).equalsIgnoreCase("Acknowledge")){
						saveRejflag	=	radioDao.updateRejAckmnt(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i),request.getParameter("outSouuce"+i),request.getParameter("vendorID"+i),genBy,request.getParameter("rejectionID"+i));
					}
					if(saveRejflag){
					   radioDao.updateEpisodeServiceRenderedForRej(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i));
					}
				}
			}
			if(saveRejflag){
				request.setAttribute("status","Sample Rejected Successfully");
			}else{
				request.setAttribute("status","Waiting State");
			}
			ArrayList<CardiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
			sampleradiologyList  =	radioDao.searchCardiologyAcknowledge("", fDate, tDate, "","","", "Acknowledged");
			if(sampleradiologyList!=null && sampleradiologyList.size()>0){
				request.setAttribute("radiologySampList", sampleradiologyList);
				request.setAttribute("statusType", "Acknowledged");
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("radiologyfromDate",fDate);
			request.setAttribute("radiologytoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("statusType", request.getParameter("status"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	

}